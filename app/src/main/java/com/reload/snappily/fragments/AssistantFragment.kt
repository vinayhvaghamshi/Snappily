package com.reload.snappily.fragments

import ai.api.AIServiceException
import ai.api.RequestExtras
import ai.api.android.AIConfiguration
import ai.api.android.AIDataService
import ai.api.model.*
import ai.api.ui.AIDialog
import android.annotation.SuppressLint
import android.os.AsyncTask
import android.os.Bundle
import android.text.TextUtils
import android.util.Log
import com.google.android.material.floatingactionbutton.FloatingActionButton
import androidx.appcompat.widget.Toolbar
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AnimationUtils
import android.widget.*
import androidx.recyclerview.widget.RecyclerView
import cn.jzvd.JZMediaManager
import cn.jzvd.Jzvd
import cn.jzvd.JzvdMgr
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.bumptech.glide.request.RequestOptions
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.gson.Gson
import com.reload.snappily.MainActivity
import com.reload.snappily.R
import com.reload.snappily.adapters.LiveChatAdapter
import com.reload.snappily.adapters.LiveChatMessageSuggestionAdapter
import com.reload.snappily.configs.AppConfig
import com.reload.snappily.databases.DataProvider
import com.reload.snappily.libs.HideShowScrollListener
import com.reload.snappily.libs.TTS
import com.reload.snappily.models.AppMessageSuggestion
import com.reload.snappily.models.AppMessages
import com.reload.snappily.models.AppPosts
import com.reload.snappily.models.GalleryWishesPost
import org.json.JSONObject
import java.lang.Exception
import java.util.*

class AssistantFragment : androidx.fragment.app.Fragment {
    private var contactsName: String = ""
    private var contactsNumber: String = ""
    private lateinit var ourContext: MainActivity

    companion object {
        @SuppressLint("StaticFieldLeak")
        private var ourInstance: AssistantFragment? = null

        public lateinit var mAdapter: LiveChatAdapter

        @SuppressLint("StaticFieldLeak")
        public lateinit var uImgSuggestionWaiting: ImageView

        @SuppressLint("StaticFieldLeak")
        public lateinit var uReviewMessageSuggestion: androidx.recyclerview.widget.RecyclerView

        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param contactsName Parameter 1.
         * @param contactsNumber Parameter 2.
         * @param ourContext Parameter 3.
         * @return A new instance of fragment AssistantFragment.
         */

        @JvmStatic
        fun newInstance(contactsName: String, contactsNumber: String, ourContext: MainActivity): AssistantFragment {
            /*if (ourInstance == null) {
                synchronized(AssistantFragment::class.java) {
                    if (ourInstance == null) {
                        ourInstance = AssistantFragment(contactsName, contactsNumber, ourContext)
                    }
                }
            }
            return ourInstance!!*/
            return AssistantFragment(contactsName, contactsNumber, ourContext)
        }
    }

    constructor() {
        // Required empty public constructor
    }

    @SuppressLint("ValidFragment")
    constructor(contactsName: String, contactsNumber: String, ourContext: MainActivity) {
        this.contactsName = contactsName
        this.contactsNumber = contactsNumber
        this.ourContext = ourContext
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        retainInstance = true
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_assistant, container, false)
    }

    private lateinit var mReviewLiveChatMessages: androidx.recyclerview.widget.RecyclerView

    private lateinit var mSendText: ImageView

    private lateinit var mEdtTextMessage: EditText

    private lateinit var mTxtChatLastSeen: TextView

    private lateinit var mFabDownMessage: FloatingActionButton

    private lateinit var mChatName: TextView

    private lateinit var mBtnMicVoiceFromHuman: ImageView

    private lateinit var aiDialog: AIDialog

    private var mFullNewStateForAllVideoPlayer: Int = RecyclerView.SCROLL_STATE_SETTLING

    private lateinit var mToolbar: Toolbar

    private lateinit var uImgAssistantLogo: ImageView

    @SuppressLint("SetTextI18n")
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        mToolbar = view.findViewById<Toolbar>(R.id.toolbar)

        mChatName = view.findViewById<View>(R.id.uChatName) as TextView

        uImgAssistantLogo = view.findViewById<View>(R.id.uImgAssistantLogo) as ImageView

        uImgSuggestionWaiting = view.findViewById<View>(R.id.uImgSuggestionWaiting) as ImageView
        uReviewMessageSuggestion = view.findViewById<View>(R.id.uReviewMessageSuggestion) as androidx.recyclerview.widget.RecyclerView

        mReviewLiveChatMessages = view.findViewById<View>(R.id.uReviewLiveChatMessages) as androidx.recyclerview.widget.RecyclerView
        mBtnMicVoiceFromHuman = view.findViewById<View>(R.id.uBtnMicVoiceFromHuman) as ImageView
        mSendText = view.findViewById<View>(R.id.uActionSendMessageText) as ImageView
        mEdtTextMessage = view.findViewById<View>(R.id.uEdtTextMessage) as EditText
        mTxtChatLastSeen = view.findViewById<View>(R.id.uTxtChatLastSeen) as TextView
        mFabDownMessage = view.findViewById<View>(R.id.fab) as FloatingActionButton

        mFabDownMessage.hide()
    }

    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        mToolbar.navigationIcon = MainActivity.ourContext.resources.getDrawable(R.drawable.ic_arrow_back_black_24dp)
        mToolbar.setNavigationOnClickListener {
            MainActivity.ourContext.customBackPressForAssistantFragment()
        }

        DataProvider.getInstance().clearDataProvider()

        DataProvider.key_from_remote_jid = contactsName
        mChatName.text = DataProvider.key_from_remote_jid
        DataProvider.key_from_remote_jid_name = contactsNumber
        mTxtChatLastSeen.text = "Online"

        initService()

        TTS.init(context)

        val requestOptions = RequestOptions()
                .diskCacheStrategy(DiskCacheStrategy.ALL)
                .skipMemoryCache(false)
                .circleCrop()

        Glide.with(MainActivity.ourContext)
                .load("https://firebasestorage.googleapis.com/v0/b/snappily.appspot.com/o/uploads%2Ficons%2Fimg_snappily_bot.png?alt=media&token=663bc31a-096b-4337-a421-3dea227d3022")
                .into(uImgAssistantLogo)

        setUpRecyclerView()

        setUpActionText()

        DataProvider.getInstance().setUpDataProvider()

        setFocusOnEdtTextMessage()

        mBtnMicVoiceFromHuman.setOnClickListener {
            mBtnMicVoiceFromHuman.startAnimation(AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.anim_for_all_click))

            /*val messageItem = AppMessages()
            messageItem.key_remote_jid = DataProvider.key_from_remote_jid
            messageItem.key_from_me = AppConfig.key_received_from_me
            messageItem.key_id = AppConfig.simpleData
            messageItem.status = AppConfig.message_for_picture
            messageItem.needs_push = 0
            messageItem.data = "Hello"
            messageItem.timestamp = DateUtils.getCurrentTimeSpan()
            messageItem.media_url = "https://resize.indiatvnews.com/en/resize/newbucket/715_-/2018/02/propose-1517999844.jpg"
            messageItem.media_mime_type = ""
            messageItem.place_id = ""
            messageItem.latitude = 0.0
            messageItem.longitude = 0.0

            DataProvider.getInstance().sendMessageRemote(DataProvider.key_from_remote_jid, mEdtTextMessage.text.trim().toString(), messageItem, DataProvider.ListOfMessages)*/

//            mAdapter.notifyDataSetChanged()
//            mAdapter.notifyItemInserted(mAdapter.itemCount)
//            mAdapter.notifyItemChanged(mAdapter.itemCount)

            aiDialog.showAndListen()
        }

        mFabDownMessage.setOnClickListener(object : View.OnClickListener {
            override fun onClick(v: View?) {
                mReviewLiveChatMessages.smoothScrollToPosition(mAdapter.itemCount - 1)
                mFabDownMessage.hide()
            }
        })

        mReviewLiveChatMessages.addOnScrollListener(object : HideShowScrollListener() {
            override fun onHide() {
                mFabDownMessage.hide()
            }

            override fun onShow() {
                mFabDownMessage.show()
            }
        })

        mReviewLiveChatMessages.addOnScrollListener(object : RecyclerView.OnScrollListener() {
            override fun onScrollStateChanged(recyclerView: RecyclerView, newState: Int) {
                mFullNewStateForAllVideoPlayer = if (newState == RecyclerView.SCROLL_STATE_IDLE) {
                    RecyclerView.SCROLL_STATE_IDLE
                } else {
                    RecyclerView.SCROLL_STATE_SETTLING
                }
            }
        })

        mReviewLiveChatMessages.addOnChildAttachStateChangeListener(object : RecyclerView.OnChildAttachStateChangeListener {
            override fun onChildViewAttachedToWindow(view: View) {
            }

            override fun onChildViewDetachedFromWindow(view: View) {
                if (mFullNewStateForAllVideoPlayer != RecyclerView.SCROLL_STATE_IDLE) {
                    mFullNewStateForAllVideoPlayer = RecyclerView.SCROLL_STATE_SETTLING

                    val jzvd = view.findViewById<Jzvd>(R.id.uJzvdStdPostVideoPlayer)
                    if (jzvd != null && jzvd.jzDataSource.containsTheUrl(JZMediaManager.getCurrentUrl())) {
                        val currentJzvd = JzvdMgr.getCurrentJzvd()
                        if (currentJzvd != null && currentJzvd.currentScreen != Jzvd.SCREEN_WINDOW_FULLSCREEN) {
                            Jzvd.releaseAllVideos()
                        }
                    }
                }
            }
        })
    }

    private fun initService() {
        val config = AIConfiguration("28e51c3cadb146009e232d7d84c750e0", ai.api.AIConfiguration.SupportedLanguages.English, AIConfiguration.RecognitionEngine.System)

        aiDataService = AIDataService(ourContext, config)

        aiDialog = AIDialog(ourContext, config)
        aiDialog.setResultsListener(object : AIDialog.AIDialogListener {
            override fun onResult(response: AIResponse) {
                val result = response.result
                sendAIMessage(result.resolvedQuery)

                //                onAIResult(response);
            }

            override fun onError(error: AIError) {

            }

            override fun onCancelled() {

            }
        })
    }

    private fun setUpRecyclerView() {
        mAdapter = LiveChatAdapter.getInstance(MainActivity.ourContext, contactsName)

        mReviewLiveChatMessages.setHasFixedSize(true)

        val mLayoutManager = androidx.recyclerview.widget.LinearLayoutManager(MainActivity.ourContext)
        mLayoutManager.stackFromEnd = true
//        mLayoutManager.reverseLayout = true

        mReviewLiveChatMessages.layoutManager = mLayoutManager

        mReviewLiveChatMessages.isNestedScrollingEnabled = false
        mReviewLiveChatMessages.setHasFixedSize(false)

        mReviewLiveChatMessages.adapter = mAdapter

        mAdapter.registerAdapterDataObserver(object : androidx.recyclerview.widget.RecyclerView.AdapterDataObserver() {
            override fun onItemRangeInserted(positionStart: Int, itemCount: Int) {
                mReviewLiveChatMessages.smoothScrollToPosition(mAdapter.itemCount)
            }
        })
        mReviewLiveChatMessages.adapter = mAdapter

        mAdapter.setOnBottomReachedListener { _ ->
            mReviewLiveChatMessages.smoothScrollToPosition(mAdapter.itemCount - 1)
        }

        /* val gp1 = AppMessageSuggestion()
         gp1._id = 1
         gp1.suggestion = "Hello miss me!"
         gp1.timeStamp = Date().time
         gp1.orderBy = -1 * Date().time
         gp1.type = AppConfig.suggestion_message_for_chat_type_text
         FirebaseDatabase.getInstance().reference.child("ChatSuggestion").ref.push().setValue(gp1) { error, reference ->
             if (error != null) {
                 Toast.makeText(
                         MainActivity.ourContext,
                         reference.key + " and " + error.toString() + " and " + error.toException(),
                         Toast.LENGTH_SHORT
                 ).show()
             } else {
                 Toast.makeText(MainActivity.ourContext, "Added", Toast.LENGTH_SHORT).show()
             }
         }*/


//        val liveChatMessageSuggestionAdapter = LiveChatMessageSuggestionAdapter.getInstance(MainActivity.ourContext, contactsName)

        /*uImgSuggestionWaiting.visibility = ImageView.VISIBLE

        val liveChatMessageSuggestionAdapter = LiveChatMessageSuggestionAdapter.newAdapter(this)
        uReviewMessageSuggestion.setHasFixedSize(true)

        uReviewMessageSuggestion.layoutManager = androidx.recyclerview.widget.LinearLayoutManager(MainActivity.ourContext, androidx.recyclerview.widget.LinearLayoutManager.HORIZONTAL, false)

//        val storyAdapter = liveChatMessageSuggestionAdapter.newAdapter()

        uReviewMessageSuggestion.adapter = liveChatMessageSuggestionAdapter
        liveChatMessageSuggestionAdapter.notifyDataSetChanged()*/
    }

    private lateinit var mMessageItemData: String

    private fun setUpActionText() {
        mSendText.setOnClickListener {
            mSendText.startAnimation(AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.anim_for_all_click))

            mMessageItemData = mEdtTextMessage.text.trim().toString()

//            MainActivity.ourContext.setDataOnDatabase(mMessageItemData, "developer.glokz@gmail.com", "9921880475", "asdasdasd_asdasd_11asd1_dasd", "sdasfasf_asd", "sasfsfsdfdfsd111sda", "photo.jpg", "5555162161161", 1);

            if (mMessageItemData != "") {
                if (mMessageItemData == "1") {
                    addFullScreenStatusPost()

                } else if (mMessageItemData == "2") {
                    addTrendingPost()

                } else if (mMessageItemData == "3") {
                    addHomePost()

                } else if (mMessageItemData == "4") {
                    addMessageSuggestion()

                } else if (mMessageItemData == "5") {
                    addHomeSuggestion()

                } else {
                    sendAIMessage(mMessageItemData)
                }

            } else {
                val toast = Toast.makeText(MainActivity.ourContext, "Can't send empty message", Toast.LENGTH_SHORT)
                toast.setGravity(Gravity.CENTER, 0, 0)
                toast.show()
            }

            mEdtTextMessage.setText("")
            setFocusOnEdtTextMessage()
        }
    }

    private fun addHomeSuggestion() {
        val gp1 = AppMessageSuggestion()
        gp1._id = 1
        gp1.suggestion = "Home"
        gp1.timeStamp = Date().time
        gp1.orderBy = -1 * Date().time
        gp1.type = AppConfig.suggestion_message_for_chat_type_text
        FirebaseDatabase.getInstance().reference.child("ChatSuggestion").ref.push().setValue(gp1) { error, reference ->
            if (error != null) {
                Toast.makeText(
                        MainActivity.ourContext,
                        reference.key + " and " + error.toString() + " and " + error.toException(),
                        Toast.LENGTH_SHORT
                ).show()
            } else {
                Toast.makeText(MainActivity.ourContext, "Added", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun addMessageSuggestion() {
        val gp1 = AppMessageSuggestion()
        gp1._id = 1
        gp1.suggestion = "Hello miss me!"
        gp1.timeStamp = Date().time
        gp1.orderBy = -1 * Date().time
        gp1.type = AppConfig.suggestion_message_for_chat_type_text
        FirebaseDatabase.getInstance().reference.child("ChatSuggestion").ref.push().setValue(gp1) { error, reference ->
            if (error != null) {
                Toast.makeText(
                        MainActivity.ourContext,
                        reference.key + " and " + error.toString() + " and " + error.toException(),
                        Toast.LENGTH_SHORT
                ).show()
            } else {
                Toast.makeText(MainActivity.ourContext, "Added", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun addHomePost() {
        val gp1 = AppPosts()
        gp1._id = 1
        gp1.reference_key = ""
        gp1.table_key = "Home"
        gp1.publisher_name = "Nitish verma"
        gp1.publisher_for_what = "For you"
        gp1.data = "fweewt"
        gp1.message = "Message"
        gp1.media_thumbnail_url = "https://www.gettyimages.in/gi-resources/images/CreativeLandingPage/HP_Sept_24_2018/CR3_GettyImages-159018836.jpg"
//            gp1.media_thumbnail_url = "http://hips.telemerge.services/e_videos/How%20Digital%20Marketing%20Will%20Change%20in%202019.mp4"
        gp1.media_url = "https://www.gettyimages.in/gi-resources/images/CreativeLandingPage/HP_Sept_24_2018/CR3_GettyImages-159018836.jpg"
        gp1.media_base_url = "https://www.gettyimages.in/"
        gp1.media_sort_url = "gi-resources/images/CreativeLandingPage/HP_Sept_24_2018/CR3_GettyImages-159018836.jpg"
        gp1.media_mime_type_int = AppConfig.media_mime_type_jpg
        gp1.media_mime_type = ".jpg"

        val otherMediaUrl = OtherMediaUrl()
        val ad = ArrayList<OtherMediaUrl>()
        otherMediaUrl.media_url = "https://www.gettyimages.in/gi-resources/images/CreativeLandingPage/HP_Sept_24_2018/CR3_GettyImages-159018836.jpg"
        otherMediaUrl.media_base_url = "https://www.gettyimages.in/"
        otherMediaUrl.media_sort_url = "gi-resources/images/CreativeLandingPage/HP_Sept_24_2018/CR3_GettyImages-159018836.jpg"
        otherMediaUrl.media_thumbnail_url = "https://www.gettyimages.in/gi-resources/images/CreativeLandingPage/HP_Sept_24_2018/CR3_GettyImages-159018836.jpg"
        otherMediaUrl.media_mime_type_int = AppConfig.media_mime_type_jpg
        otherMediaUrl.media_mime_type = ".jpg"
        otherMediaUrl.size = 0
        otherMediaUrl.count_downloads = 10
        otherMediaUrl.count_likes = 20
        otherMediaUrl.count_shares = 30
        otherMediaUrl.count_comments = 40
        otherMediaUrl.count_copies = 50
        otherMediaUrl.type = AppConfig.POST_BOARD_TEXT_WITH_MULTIPLE_IMAGE_TYPE_ITEM

        ad.add(otherMediaUrl)
        ad.add(otherMediaUrl)
        ad.add(otherMediaUrl)
        ad.add(otherMediaUrl)
//        ad.add(otherMediaUrl)
//        ad.add(otherMediaUrl)
//        ad.add(otherMediaUrl)

        gp1.other_media_url = ad
        //                gp1.likes;
        gp1.time_stamp = Date().time
        gp1.date = Date().toString()
        gp1.count_downloads = 10
        gp1.count_likes = 20
        gp1.count_shares = 30
        gp1.count_comments = 40
        gp1.count_copies = 50
        gp1.height = 1200
        gp1.width = 800
        gp1.status = 1
        gp1.type = 10
        gp1.order_by = -1 * Date().time

        FirebaseDatabase.getInstance().reference.child("Home").ref.push().setValue(gp1) { error, reference ->
            if (error == null) {
//                Log.d(hashTag, reference.key + " and " + reference.ref)
                reference.ref.child("reference_key").setValue(reference.key.toString(), DatabaseReference.CompletionListener { _, _ -> })
            } else {
                Log.d(hashTag, error.message + " AND " + error.toString())
            }
        }
    }

    private fun addTrendingPost() {
        val gp1 = AppPosts()
        gp1._id = 1
        gp1.reference_key = ""
        gp1.table_key = "Trending"
        gp1.publisher_name = "Nitish verma"
        gp1.publisher_for_what = "For you"
        gp1.data = "fweewt"
        gp1.message = "Message"
        gp1.media_thumbnail_url = "https://www.gettyimages.in/gi-resources/images/CreativeLandingPage/HP_Sept_24_2018/CR3_GettyImages-159018836.jpg"
//            gp1.media_thumbnail_url = "http://hips.telemerge.services/e_videos/How%20Digital%20Marketing%20Will%20Change%20in%202019.mp4"
        gp1.media_url = "https://www.gettyimages.in/gi-resources/images/CreativeLandingPage/HP_Sept_24_2018/CR3_GettyImages-159018836.jpg"
        gp1.media_base_url = "https://www.gettyimages.in/"
        gp1.media_sort_url = "gi-resources/images/CreativeLandingPage/HP_Sept_24_2018/CR3_GettyImages-159018836.jpg"
        gp1.media_mime_type_int = AppConfig.media_mime_type_jpg
        gp1.media_mime_type = ".jpg"

        val otherMediaUrl = OtherMediaUrl()
        val ad = ArrayList<OtherMediaUrl>()
        otherMediaUrl.media_url = "https://www.gettyimages.in/gi-resources/images/CreativeLandingPage/HP_Sept_24_2018/CR3_GettyImages-159018836.jpg"
        otherMediaUrl.media_base_url = "https://www.gettyimages.in/"
        otherMediaUrl.media_sort_url = "gi-resources/images/CreativeLandingPage/HP_Sept_24_2018/CR3_GettyImages-159018836.jpg"
        otherMediaUrl.media_thumbnail_url = "https://www.gettyimages.in/gi-resources/images/CreativeLandingPage/HP_Sept_24_2018/CR3_GettyImages-159018836.jpg"
        otherMediaUrl.media_mime_type_int = AppConfig.media_mime_type_jpg
        otherMediaUrl.media_mime_type = ".jpg"
        otherMediaUrl.size = 0
        otherMediaUrl.count_downloads = 10
        otherMediaUrl.count_likes = 20
        otherMediaUrl.count_shares = 30
        otherMediaUrl.count_comments = 40
        otherMediaUrl.count_copies = 50
        otherMediaUrl.type = AppConfig.POST_BOARD_TEXT_WITH_MULTIPLE_IMAGE_TYPE_ITEM

        ad.add(otherMediaUrl)
        ad.add(otherMediaUrl)
        ad.add(otherMediaUrl)
        ad.add(otherMediaUrl)
        ad.add(otherMediaUrl)
        ad.add(otherMediaUrl)
        ad.add(otherMediaUrl)

        gp1.other_media_url = ad
        //                gp1.likes;
        gp1.time_stamp = Date().time
        gp1.date = Date().toString()
        gp1.count_downloads = 10
        gp1.count_likes = 20
        gp1.count_shares = 30
        gp1.count_comments = 40
        gp1.count_copies = 50
        gp1.height = 1200
        gp1.width = 800
        gp1.status = 1
        gp1.type = AppConfig.POST_BOARD_TEXT_WITH_SINGLE_IMAGE_TYPE
        gp1.order_by = -1 * Date().time

        FirebaseDatabase.getInstance().reference.child("Trending").ref.push().setValue(gp1) { error, reference ->
            if (error == null) {
//                Log.d(hashTag, reference.key + " and " + reference.ref)
                reference.ref.child("reference_key").setValue(reference.key.toString(), DatabaseReference.CompletionListener { _, _ -> })
            } else {
                Log.d(hashTag, error.message + " AND " + error.toString())
            }
        }
    }

    private fun addFullScreenStatusPost() {
        val gp1 = GalleryWishesPost.Result()
        gp1._id = 1
        gp1.reference_key = "sfsdgsgsd"
        gp1.table_key = "FullScreenStatus"
        gp1.publisher_name = "hello"
        gp1.publisher_for_what = "hello"
        gp1.message = "hello"
        gp1.time_stamp = Date().time
        gp1.order_by = -1 * Date().time
        gp1.message = "hmasfsd"
        gp1.media_url = "http://hips.telemerge.services/e_videos/How%20Digital%20Marketing%20Will%20Change%20in%202019.mp4"
        gp1.media_base_url = "http://hips.telemerge.services/"
        gp1.media_short_url = "e_videos/How%20Digital%20Marketing%20Will%20Change%20in%202019.mp4"
        gp1.media_thumbnail_url = "https://www.gettyimages.in/gi-resources/images/CreativeLandingPage/HP_Sept_24_2018/CR3_GettyImages-159018836.jpg"
        gp1.media_mime_type = ".mp4"
        gp1.media_mime_type_int = 111
        gp1.width = 1090
        gp1.height = 1200
        gp1.count_downloads = 20
        gp1.count_likes = 40
        gp1.count_shares = 50
        gp1.count_copies = 1200
        gp1.type = AppConfig.gallery_post_description_with_single_image

        FirebaseDatabase.getInstance().reference.child("FullScreenStatus").ref.push().setValue(gp1) { error, reference ->
            if (error != null) {
                Toast.makeText(MainActivity.ourContext, reference.key + " and " + error.toString() + " and " + error.toException(), Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(MainActivity.ourContext, "Added", Toast.LENGTH_SHORT).show()
            }
        }
    }

    public fun sendAIMessage(mMessageItemData: String) {
        DataProvider.getInstance().sendMessageAssistant(contactsNumber, DataProvider.key_from_remote_jid, mMessageItemData)
        sendRequest(mMessageItemData)
        mEdtTextMessage.setText("")
        setFocusOnEdtTextMessage()
    }

    private var aiDataService: AIDataService? = null

    @SuppressLint("StaticFieldLeak")
    private fun sendRequest(queryString: String) {
        val eventString: String? = null
        val contextString = ""

        if (TextUtils.isEmpty(queryString)) {
            onError(AIError(getString(R.string.error_empty_message)))
            return
        }

        object : AsyncTask<String, Void, AIResponse>() {
            private var aiError: AIError? = null

            override fun doInBackground(vararg params: String): AIResponse? {
                val request = AIRequest()
                val query = params[0]
                val event = params[1]

                if (!TextUtils.isEmpty(query))
                    request.setQuery(query)
                if (!TextUtils.isEmpty(event))
                    request.setEvent(AIEvent(event))
                val contextString = params[2]

                var requestExtras: RequestExtras? = null
                if (!TextUtils.isEmpty(contextString)) {
                    val contexts = listOf(AIContext(contextString))
                    requestExtras = RequestExtras(contexts, null)
                }

                try {
                    return aiDataService!!.request(request, requestExtras)
                } catch (e: AIServiceException) {
                    aiError = AIError(e)
                    return null
                }

            }

            override fun onPostExecute(response: AIResponse?) {
                response?.let { onAIResult(it) } ?: onError(aiError!!)
            }
        }.execute(queryString, eventString, contextString)

    }

    private fun onAIResult(response: AIResponse) {
        Thread(Runnable {
            try {
                val jsonObject = JSONObject(response.result.fulfillment.speech)
                if (jsonObject.has("type")) {
                    val type = jsonObject.getInt("type")
                    if (type == AppConfig.message_for_multiple_picture_western) {
                        val appMessages = Gson().fromJson(jsonObject.toString(), AppMessages::class.java)
                        appMessages.other_media_url_for_message = jsonObject.getString("otherMediaUrlForMessage").toString()

                        DataProvider.getInstance().putMessageAssistant(DataProvider.key_from_remote_jid, response, appMessages)
                        TTS.speak(appMessages.speak)

                    } else if (type == AppConfig.message_for_picture) {
                        val appMessages = Gson().fromJson(jsonObject.toString(), AppMessages::class.java)
                        appMessages.other_media_url_for_message = jsonObject.getString("otherMediaUrlForMessage").toString()

                        DataProvider.getInstance().putMessageAssistant(DataProvider.key_from_remote_jid, response, appMessages)
                        TTS.speak(appMessages.speak)

                    } else if (type == AppConfig.message_for_video) {
                        val appMessages = Gson().fromJson(jsonObject.toString(), AppMessages::class.java)
                        appMessages.other_media_url_for_message = jsonObject.getString("otherMediaUrlForMessage").toString()

                        DataProvider.getInstance().putMessageAssistant(DataProvider.key_from_remote_jid, response, appMessages)
                        TTS.speak(appMessages.speak)
                    } else {
                        val appMessages = Gson().fromJson(jsonObject.toString(), AppMessages::class.java)
                        appMessages.other_media_url_for_message = jsonObject.getString("otherMediaUrlForMessage").toString()

                        DataProvider.getInstance().putMessageAssistant(DataProvider.key_from_remote_jid, response, appMessages)
                        TTS.speak(appMessages.speak)
                    }
                }
            } catch (ex: Exception) {
                if (response.result.fulfillment.speech.length <= 100) {
                    DataProvider.getInstance().putMessageAssistant(DataProvider.key_from_remote_jid, response)
                    TTS.speak(response.result.fulfillment.speech)
                } else {

                }
            }
        }).start()
    }

    private val hashTag: String? = AssistantFragment::class.java.simpleName

    private fun onError(error: AIError) {
        Thread(Runnable {
            //            Log.e(hashTag, error.message + " And " + error.toString())
        }).start()
    }

    private fun setFocusOnEdtTextMessage() {
        mEdtTextMessage.isCursorVisible = true
        mEdtTextMessage.isFocusableInTouchMode = true
        mEdtTextMessage.isFocusable = true
        mEdtTextMessage.requestFocus()
    }
}
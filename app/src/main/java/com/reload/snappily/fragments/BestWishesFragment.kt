package com.reload.snappily.fragments

import android.annotation.SuppressLint
import android.content.pm.PackageManager
import android.os.*
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AnimationUtils
import android.widget.Toast
import androidx.cardview.widget.CardView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.videoplayer.*
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.reload.snappily.MainActivity
import com.reload.snappily.R
import com.reload.snappily.adapters.MainPostBoardAdapter
import com.reload.snappily.adapters.StoryAdapter
import com.reload.snappily.configs.ApiConfig
import com.reload.snappily.configs.AppConfig
import com.reload.snappily.configs.AppRegister
import com.reload.snappily.connections.RetrofitConnection
import com.reload.snappily.databases.DataProvider
import com.reload.snappily.libs.recyclerview.AdvRecyclerView
import com.reload.snappily.models.BestWishesPost
import com.reload.snappily.models.Stories
import com.reload.snappily.services.Permissions
import com.reload.snappily.session.SessionManager
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.io.File
import java.util.*
import kotlin.collections.ArrayList
import kotlin.collections.HashMap

/**
 * A simple [Fragment] subclass.
 * Use the [BestWishesFragment.newInstance] factory method to
 * create an instance of this fragment.
 *
 */
class BestWishesFragment : androidx.fragment.app.Fragment {
    private lateinit var returnHashMap: HashMap<Long, Int>
    private lateinit var mFabMakeAndUploadNewVideo: FloatingActionButton
    private var contactsName: String = ""
    private var typeOfFragment: Int = 0
    private lateinit var ourContext: MainActivity

    companion object {
        @SuppressLint("StaticFieldLeak")
        public var ourInstance: BestWishesFragment? = null

        @SuppressLint("StaticFieldLeak")
        lateinit var mSwipeRefreshLayoutBestWishes: androidx.swiperefreshlayout.widget.SwipeRefreshLayout

        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param contactsName Parameter 1.
         * @param typeOfFragment Parameter 2.
         * @return A new instance of fragment BestWishesFragment.
         */

        @JvmStatic
        fun newInstance(contactsName: String, typeOfFragment: Int, ourContext: MainActivity): BestWishesFragment {
            /*if (ourInstance == null) {
                synchronized(BestWishesFragment::class.java) {
                    if (ourInstance == null) {
                        ourInstance = BestWishesFragment(contactsName, typeOfFragment, ourContext)
                    }
                }
            }
            return ourInstance!!*/
            return BestWishesFragment(contactsName, typeOfFragment, ourContext)
        }
    }

    constructor() {
        //https://drive.google.com/file/d/1OafC_tAC9VGaHcHUxAj6EyUh7OVXzO2G/view?usp=sharing
        // Required empty public constructor
    }

    @SuppressLint("ValidFragment")
    constructor(contactsName: String, typeOfFragment: Int, ourContext: MainActivity) {
        this.contactsName = contactsName
        this.typeOfFragment = typeOfFragment
        this.ourContext = ourContext
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_best_wishes, container, false)
    }

    private lateinit var mRecyclerBestWishes: AdvRecyclerView

    private lateinit var mRecyclerViewStories: RecyclerView

    private val hashTag: String? = BestWishesFragment::class.java.simpleName

    private lateinit var mConstraintLayoutWhatsAppStatus: ConstraintLayout

    private lateinit var mConstraintWhatsAppScanner: ConstraintLayout

    private lateinit var mBtnWhatsAppScanner: CardView

    @SuppressLint("RestrictedApi")
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        AsyncTask.execute {
            MainActivity.ourContext.runOnUiThread {
                mRecyclerBestWishes = view.findViewById<View>(R.id.uRecyclerBestWishes) as AdvRecyclerView

                mSwipeRefreshLayoutBestWishes = view.findViewById(R.id.uSwipeRefreshLayoutBestWishes) as androidx.swiperefreshlayout.widget.SwipeRefreshLayout

                mRecyclerViewStories = view.findViewById(R.id.RecyclerViewStories) as RecyclerView

                mConstraintLayoutWhatsAppStatus = view.findViewById(R.id.uConstraintLayoutWhatsAppStatus) as ConstraintLayout

                mConstraintWhatsAppScanner = view.findViewById<View>(R.id.uConstraintWhatsAppScanner) as ConstraintLayout
                mBtnWhatsAppScanner = view.findViewById<View>(R.id.uBtnWhatsAppScanner) as CardView
                mFabMakeAndUploadNewVideo = view.findViewById<View>(R.id.uFabMakeAndUploadNewVideo) as FloatingActionButton
                if (AppRegister.isARMV8()) {
                    mFabMakeAndUploadNewVideo.visibility = FloatingActionButton.GONE
                }
            }
        }
    }

    private lateinit var mainPostBoardAdapter: MainPostBoardAdapter

    private var mFullNewStateForAllVideoPlayer: Int = RecyclerView.SCROLL_STATE_SETTLING

    @SuppressLint("SetTextI18n")
    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        AsyncTask.execute {
            MainActivity.ourContext.runOnUiThread {
                mSwipeRefreshLayoutBestWishes.isRefreshing = true

                // SessionManager.getInstance(MainActivity.ourContext).createSessionForWhatsAppScan(Permissions().onlyCheckReadExternalStorage())

                onAttachRecyclerForStories()
                setAllWishesPostIntoRecycler()

                mSwipeRefreshLayoutBestWishes.setOnRefreshListener {
                    onAttachAllWishesPostIntoRecycler("Home")
                    singleSectionItems()
                }

                mRecyclerBestWishes.addOnScrollListener(object : RecyclerView.OnScrollListener() {
                    override fun onScrollStateChanged(recyclerView: RecyclerView, newState: Int) {
                        mFullNewStateForAllVideoPlayer = if (newState == RecyclerView.SCROLL_STATE_IDLE) {
                            RecyclerView.SCROLL_STATE_IDLE
                        } else {
                            RecyclerView.SCROLL_STATE_SETTLING
                        }
                    }
                })

                mRecyclerBestWishes.addOnChildAttachStateChangeListener(object : RecyclerView.OnChildAttachStateChangeListener {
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

                mFabMakeAndUploadNewVideo.setOnClickListener(object : View.OnClickListener {
                    private var mLastClickTime: Long = 0
                    override fun onClick(v: View) {
                        val currentClickTime = SystemClock.uptimeMillis()
                        val elapsedTime = (currentClickTime - mLastClickTime).toInt()
                        mLastClickTime = currentClickTime

                        if (elapsedTime <= 2000)
                            return

                        Jzvd.goOnPlayOnPause()

                        /*val blankFragment1 = MorePostFragment.newInstance("Assistant", "")
                        val fragmentTransaction = MainActivity.ourContext.supportFragmentManager.beginTransaction()
                        fragmentTransaction.setCustomAnimations(R.anim.fragment_animation_enter_from_left, 0, 0, R.anim.fragment_animation_exit_to_left)
                        fragmentTransaction.add(Window.ID_ANDROID_CONTENT, blankFragment1, blankFragment1.tag)
        //                fragmentTransaction.add(R.id.uMainFragment, blankFragment1);
        //                    fragmentTransaction.replace(R.id.uMainFragment, blankFragment1, blankFragment1.tag)
        //                    supportFragmentManager.popBackStack()
                        fragmentTransaction.addToBackStack(null)
                        fragmentTransaction.commit()*/

//                StartVideoEditor().startCameraAndMediaAndEdit(MainActivity.ourContext, v)
//                StartVideoEditor().startSelectMediaAndEdit(MainActivity.ourContext,v)

//                InterstitialAdsFacebook.getInstance(MainActivity.ourContext)

                        if (Permissions().checkStorageForBestWishesMakerPermission(activity!!, this@BestWishesFragment)) {
                            if (!AppRegister.isARMV8()) {
                                com.snappily.core_of_snappily.StartVideoEditor().startSelectMediaAndEdit(mFabMakeAndUploadNewVideo, activity)
                            } else {
                                Log.d("Hidden", "Not supported CPU architecture! - 64bit")
                            }
                        } else {
                            Permissions().RequestStorageForBestWishesMakerPermission(activity!!, this@BestWishesFragment)
                        }
                    }
                })
            }
        }
    }

    @Synchronized
    private fun setAllWishesPostIntoRecycler() {
        mSwipeRefreshLayoutBestWishes.isRefreshing = true
        Thread(Runnable {
            mRecyclerBestWishes.post {
                mainPostBoardAdapter = MainPostBoardAdapter.getInstance(MainActivity.ourContext, "justName")
                mainPostBoardAdapter.bestWishesPostResults = ArrayList<BestWishesPost.Result>()

                mRecyclerBestWishes.setHasFixedSize(true)
                mRecyclerBestWishes.layoutManager = androidx.recyclerview.widget.LinearLayoutManager(MainActivity.ourContext)

                mRecyclerBestWishes.adapter = mainPostBoardAdapter
                mainPostBoardAdapter.NotifyDataSetChanged()
                mRecyclerBestWishes.setRecycledViewPool(RecyclerView.RecycledViewPool())

//                CardSnapHelper().attachToRecyclerView(mRecyclerBestWishes)

                setLocalDataToMainPostBoardAdapter()

                requestForReloadBestWishesData(com.snappily.configs.ApiConfig.api_server_remote_url, "100")
            }
        }).start()
    }

    private fun setLocalDataToMainPostBoardAdapter() {
        mainPostBoardAdapter.bestWishesPostResults.addAll(DataProvider.getInstance().getOnlyOneBestWishesPostDataRecordToDatabaseHelper())

        for (j in mainPostBoardAdapter.bestWishesPostResults.indices) {
            if (mainPostBoardAdapter.bestWishesPostResults[j].type == AppConfig.POST_BOARD_TEXT_WITH_WHATS_APP_STORIES_TYPE) {
                postBoardTextWithWhatsAppStoriesType(j, AppConfig.POST_BOARD_TEXT_WITH_WHATS_APP_STORIES_TYPE)
            }

            if (mainPostBoardAdapter.bestWishesPostResults[j].type == AppConfig.POST_BOARD_TEXT_WITH_WHATS_APP_STORIES_WESTERN_TYPE) {
                postBoardTextWithWhatsAppStoriesType(j, AppConfig.POST_BOARD_TEXT_WITH_WHATS_APP_STORIES_WESTERN_TYPE)
            }

            addLikesInDataModelOfMainPostBoardAdapter(j)
        }

        mainPostBoardAdapter.NotifyDataSetChanged()
    }

    private lateinit var mLayoutManager: GridLayoutManager

    private lateinit var storyAdapter: StoryAdapter

    @Synchronized
    private fun onAttachRecyclerForStories() {
        Thread(Runnable {
            mRecyclerViewStories.post {
                val mediaScanner = SessionManager.getInstance(MainActivity.ourContext).sessionForMediaScan

                if (mediaScanner[AppConfig.whats_app_scan] == true) {
                    mRecyclerViewStories.visibility = ConstraintLayout.VISIBLE
                    mConstraintWhatsAppScanner.visibility = ConstraintLayout.GONE

                    storyAdapter = StoryAdapter(MainActivity.ourContext)
                    storyAdapter.stories = ArrayList<Stories>()
                    storyAdapter.stories.clear()
                    storyAdapter.whatsAppStoriesSize = 0

                    mRecyclerViewStories.setHasFixedSize(true)

                    mLayoutManager = GridLayoutManager(MainActivity.ourContext, 1)
                    val params = mConstraintLayoutWhatsAppStatus.layoutParams as ConstraintLayout.LayoutParams
                    params.height = resources.getDimension(R.dimen.dimen_home_whats_app_status_stories_5).toInt()
                    mConstraintLayoutWhatsAppStatus.requestLayout()
                    mLayoutManager.orientation = androidx.recyclerview.widget.LinearLayoutManager.HORIZONTAL
                    mRecyclerViewStories.layoutManager = mLayoutManager

                    mRecyclerViewStories.adapter = storyAdapter
                    storyAdapter.notifyDataSetChanged()

                    singleSectionItems()
                } else {
                    val params = mConstraintLayoutWhatsAppStatus.layoutParams as ConstraintLayout.LayoutParams
                    params.height = resources.getDimension(R.dimen.dimen_home_whats_app_status_stories_5).toInt()
                    mConstraintLayoutWhatsAppStatus.requestLayout()

                    mConstraintWhatsAppScanner.visibility = ConstraintLayout.VISIBLE
                    mRecyclerViewStories.visibility = ConstraintLayout.GONE

                    mBtnWhatsAppScanner.setOnClickListener {
                        mBtnWhatsAppScanner.startAnimation(AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.anim_for_click_for_scan_whats_app))

                        AppConfig.storage_permission_for_whatsapp_stories = true

                        if (Permissions().FragmentForRequestReadExternalStorage(activity!!, this)) {
                            SessionManager.getInstance(MainActivity.ourContext).createSessionForWhatsAppScan(true)
                            onAttachRecyclerForStories()
                        }
                    }
                }
            }
        }).start()
    }

    private fun setLayoutManagerForWhatsAppStatusStories() {
        if (storyAdapter.stories.size != storyAdapter.whatsAppStoriesSize) {
            if (storyAdapter.stories.size <= 10) {
                if (storyAdapter.whatsAppStoriesSize >= 10) {
                    mLayoutManager = GridLayoutManager(MainActivity.ourContext, 1)
                    val params = mConstraintLayoutWhatsAppStatus.layoutParams as ConstraintLayout.LayoutParams
                    params.height = resources.getDimension(R.dimen.dimen_home_whats_app_status_stories_5).toInt()
                    mConstraintLayoutWhatsAppStatus.requestLayout()

                    mLayoutManager.orientation = androidx.recyclerview.widget.LinearLayoutManager.HORIZONTAL
                    mRecyclerViewStories.layoutManager = mLayoutManager

                } else if (storyAdapter.stories.size <= 0) {
                    mLayoutManager = GridLayoutManager(MainActivity.ourContext, 2)
                    val params = mConstraintLayoutWhatsAppStatus.layoutParams as ConstraintLayout.LayoutParams
                    params.height = resources.getDimension(R.dimen.dimen_home_whats_app_status_stories_0).toInt()
                    mConstraintLayoutWhatsAppStatus.requestLayout()

                    mLayoutManager.orientation = androidx.recyclerview.widget.LinearLayoutManager.HORIZONTAL
                    mRecyclerViewStories.layoutManager = mLayoutManager

                }
            } else {
                if (storyAdapter.whatsAppStoriesSize <= 10) {
                    mLayoutManager = GridLayoutManager(MainActivity.ourContext, 2)
                    val params = mConstraintLayoutWhatsAppStatus.layoutParams as ConstraintLayout.LayoutParams
                    params.height = resources.getDimension(R.dimen.dimen_home_whats_app_status_stories_10).toInt()
                    mConstraintLayoutWhatsAppStatus.requestLayout()

                    mLayoutManager.orientation = androidx.recyclerview.widget.LinearLayoutManager.HORIZONTAL
                    mRecyclerViewStories.layoutManager = mLayoutManager

                } else if (storyAdapter.stories.size <= 0) {
                    mLayoutManager = GridLayoutManager(MainActivity.ourContext, 2)
                    val params = mConstraintLayoutWhatsAppStatus.layoutParams as ConstraintLayout.LayoutParams
                    params.height = resources.getDimension(R.dimen.dimen_home_whats_app_status_stories_0).toInt()
                    mConstraintLayoutWhatsAppStatus.requestLayout()

                    mLayoutManager.orientation = androidx.recyclerview.widget.LinearLayoutManager.HORIZONTAL
                    mRecyclerViewStories.layoutManager = mLayoutManager

                }
            }
        } else if (storyAdapter.stories.size == 0) {
            mLayoutManager = GridLayoutManager(MainActivity.ourContext, 2)
            val params = mConstraintLayoutWhatsAppStatus.layoutParams as ConstraintLayout.LayoutParams
            params.height = resources.getDimension(R.dimen.dimen_home_whats_app_status_stories_0).toInt()
            mConstraintLayoutWhatsAppStatus.requestLayout()

            mLayoutManager.orientation = androidx.recyclerview.widget.LinearLayoutManager.HORIZONTAL
            mRecyclerViewStories.layoutManager = mLayoutManager
        }

        storyAdapter.whatsAppStoriesSize = storyAdapter.stories.size

        storyAdapter.notifyDataSetChanged()
    }

    private fun singleSectionItems() {
        val mediaScanner = SessionManager.getInstance(MainActivity.ourContext).sessionForMediaScan

        if (mediaScanner[AppConfig.whats_app_scan] == true) {
            try {
                storyAdapter.stories.clear()

//        /storage/emulated/0/WhatsApp/Media/.Statuses/e1f201c138134dddbc9683567e3743dd.jpg

//        val fileDirectory = File(Environment.getDataDirectory().toString() + "/YourDirectory/")
                val fileDirectory = File(com.snappily.utils.FileUtils().getRootDirForWhatsApp(MainActivity.ourContext).toString() + "/Media/.Statuses/")
//                val fileDirectory1 = File("/storage/emulated/0/WhatsApp/Media/.Statuses/")

//                val fileDirectory = File("/storage/emulated/0/WhatsApp/Media/Statuses/")
                if (fileDirectory.exists()) {
                    val dirFiles = fileDirectory.listFiles()

                    if (dirFiles.isNotEmpty()) {
                        for (ii in dirFiles.indices) {
                            if (!dirFiles[ii].isDirectory) {
                                val fileOutput = dirFiles[ii].toString()
                                if (fileOutput.substring(fileOutput.length - 4) == ".jpg" || fileOutput.substring(fileOutput.length - 4) == ".JPG") {
                                    storyAdapter.stories.add(Stories("", fileOutput, ".jpg", getDateAndTimeForStories(Date(dirFiles[ii].lastModified())), AppConfig.story_for_picture))
                                } else if (fileOutput.substring(fileOutput.length - 4) == ".mp4") {
                                    storyAdapter.stories.add(Stories("", fileOutput, ".mp4", getDateAndTimeForStories(Date(dirFiles[ii].lastModified())), AppConfig.story_for_video))
                                }
                            }
                        }
                        setLayoutManagerForWhatsAppStatusStories()
                    } else {
                        if (storyAdapter.stories.size == 0) {
                            mLayoutManager = GridLayoutManager(MainActivity.ourContext, 2)
                            val params = mConstraintLayoutWhatsAppStatus.layoutParams as ConstraintLayout.LayoutParams
                            params.height = resources.getDimension(R.dimen.dimen_home_whats_app_status_stories_0).toInt()
                            mConstraintLayoutWhatsAppStatus.requestLayout()

                            mLayoutManager.orientation = androidx.recyclerview.widget.LinearLayoutManager.HORIZONTAL
                            mRecyclerViewStories.layoutManager = mLayoutManager
                        }
                    }
                } else {
                    Log.d("WhatsAppStatus", "WhatsApp/Media/.Statuses is not found!!")

                    SessionManager.getInstance(MainActivity.ourContext).createSessionForWhatsAppScan(false)

                    val params = mConstraintLayoutWhatsAppStatus.layoutParams as ConstraintLayout.LayoutParams
                    params.height = resources.getDimension(R.dimen.dimen_home_whats_app_status_stories_5).toInt()
                    mConstraintLayoutWhatsAppStatus.requestLayout()

                    mConstraintWhatsAppScanner.visibility = ConstraintLayout.VISIBLE
                    mRecyclerViewStories.visibility = ConstraintLayout.GONE

                    mBtnWhatsAppScanner.setOnClickListener {
                        mBtnWhatsAppScanner.startAnimation(AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.anim_for_click_for_scan_whats_app))

                        Toast.makeText(MainActivity.ourContext, "WhatsApp is not active!!", Toast.LENGTH_LONG).show()
                    }
                }
            } catch (ex: Exception) {
                Log.d(hashTag, ex.message + " AND " + ex.toString())
                SessionManager.getInstance(MainActivity.ourContext).createSessionForWhatsAppScan(Permissions().onlyCheckReadExternalStorage())
                onAttachRecyclerForStories()
            }
            storyAdapter.notifyDataSetChanged()
        } else {
            mConstraintWhatsAppScanner.visibility = ConstraintLayout.VISIBLE
            mRecyclerViewStories.visibility = ConstraintLayout.GONE

            mBtnWhatsAppScanner.setOnClickListener {
                mBtnWhatsAppScanner.startAnimation(AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.anim_for_click_for_scan_whats_app))

                AppConfig.storage_permission_for_whatsapp_stories = true

                if (Permissions().FragmentForRequestReadExternalStorage(activity!!, this)) {
                    SessionManager.getInstance(MainActivity.ourContext).createSessionForWhatsAppScan(true)
                    onAttachRecyclerForStories()
                }
            }
        }
    }

    private fun getDateAndTimeForStories(fileDate: Date): String {
        var different = Date().time - fileDate.time

        val secondsInMilli = 1000
        val minutesInMilli = secondsInMilli * 60
        val hoursInMilli = minutesInMilli * 60
        val daysInMilli = hoursInMilli * 24

        val elapsedDays = different / daysInMilli
        different %= daysInMilli

        val elapsedHours = different / hoursInMilli;
        different %= hoursInMilli

        val elapsedMinutes = different / minutesInMilli
        different %= minutesInMilli

        val elapsedSeconds = different / secondsInMilli

        if ("$elapsedDays" != "0") {
            if ("$elapsedDays" == "1") {
                return "$elapsedDays day ago"
            } else {
                return "$elapsedDays days ago"
            }
        } else if ("$elapsedHours" != "0") {
            if ("$elapsedHours" == "1") {
                return "$elapsedHours hr ago"
            } else {
                return "$elapsedHours hrs ago"
            }
        } else if ("$elapsedMinutes" != "0") {
            if ("$elapsedMinutes" == "1") {
                return "$elapsedMinutes min ago"
            } else {
                return "$elapsedMinutes mins ago"
            }
        } else if ("$elapsedSeconds" != "0") {
            if ("$elapsedSeconds" == "1") {
                return "$elapsedSeconds sec ago"
            } else {
                return "$elapsedSeconds secs ago"
            }
        } else {
            return "Just minute ago"
        }
    }

    private lateinit var suggestionTitle: String

    @Synchronized
    fun onAttachAllWishesPostIntoRecycler(suggestionTitle: String) {
        this@BestWishesFragment.suggestionTitle = suggestionTitle
        mSwipeRefreshLayoutBestWishes.isRefreshing = true

        Handler(Looper.getMainLooper()).post {
            requestForReloadBestWishesData(com.snappily.configs.ApiConfig.api_server_remote_url, "111")
        }
    }

    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>, grantResults: IntArray) {
        when (requestCode) {
            AppConfig.request_Permission_storage_for_best_wishes -> {
                if (Permissions().checkStorageForBestWishesMakerPermission(activity!!, this@BestWishesFragment)) {
                    if (!AppRegister.isARMV8()) {
                        AppRegister.initializeSdk(MainActivity.ourContext)
                        com.snappily.core_of_snappily.StartVideoEditor().startSelectMediaAndEdit(mFabMakeAndUploadNewVideo, activity)
                    } else {
                        Log.d("Hidden", "Not supported CPU architecture! - 64bit")
                    }
                }
                return
            }
            AppConfig.request_Permission_read_external_storage -> {
                if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                    if (AppConfig.storage_permission_for_whatsapp_stories == true) {
                        SessionManager.getInstance(MainActivity.ourContext).createSessionForWhatsAppScan(Permissions().onlyCheckReadExternalStorage())
                        onAttachRecyclerForStories()
                        AppConfig.storage_permission_for_whatsapp_stories = false
                    } else {
                        Toast.makeText(MainActivity.ourContext, "Not perform any action", Toast.LENGTH_LONG).show()
                    }
                } else {
                    if (AppConfig.storage_permission_for_whatsapp_stories == true) {
                        SessionManager.getInstance(MainActivity.ourContext).createSessionForWhatsAppScan(Permissions().onlyCheckReadExternalStorage())
                        onAttachRecyclerForStories()
                        AppConfig.storage_permission_for_whatsapp_stories = false
                    }
                }
                return
            }
            else -> super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        }
    }

    private fun requestForReloadBestWishesData(serverBasedUrl: String, serverPassParameter: String) {
        RetrofitConnection(serverBasedUrl).getBestWishesDataFromServer(serverPassParameter).enqueue(object : Callback<BestWishesPost> {
            @SuppressLint("StaticFieldLeak")
            override fun onResponse(call: Call<BestWishesPost>, response: Response<BestWishesPost>) {
                object : Thread() {
                    override fun run() {
                        if (response.isSuccessful) {
                            mainPostBoardAdapter.bestWishesPostResults = response.body()!!.result as ArrayList<BestWishesPost.Result>

                            for (j in mainPostBoardAdapter.bestWishesPostResults.indices) {
                                if (mainPostBoardAdapter.bestWishesPostResults[j].type == AppConfig.POST_BOARD_TEXT_WITH_WHATS_APP_STORIES_TYPE) {
                                    postBoardTextWithWhatsAppStoriesType(j, AppConfig.POST_BOARD_TEXT_WITH_WHATS_APP_STORIES_TYPE)
                                }

                                if (mainPostBoardAdapter.bestWishesPostResults[j].type == AppConfig.POST_BOARD_TEXT_WITH_WHATS_APP_STORIES_WESTERN_TYPE) {
                                    postBoardTextWithWhatsAppStoriesType(j, AppConfig.POST_BOARD_TEXT_WITH_WHATS_APP_STORIES_WESTERN_TYPE)
                                }

                                addLikesInDataModelOfMainPostBoardAdapter(j)
                            }

                            MainActivity.ourContext.runOnUiThread(Runnable {
                                mainPostBoardAdapter.notifyDataSetChanged()
                                mSwipeRefreshLayoutBestWishes.isRefreshing = false
                            })


                            setDataListInLocalDatabase(mainPostBoardAdapter.bestWishesPostResults)

                        } else {
                            MainActivity.ourContext.runOnUiThread(Runnable {
                                mainPostBoardAdapter.notifyDataSetChanged()
                                mSwipeRefreshLayoutBestWishes.isRefreshing = false
                            })
                        }
                    }
                }.start()
            }

            override fun onFailure(call: Call<BestWishesPost>, t: Throwable) {
                Log.d(hashTag, t.message + " and " + t.toString() + " and " + call.toString())
                mSwipeRefreshLayoutBestWishes.isRefreshing = false
            }
        })
    }

    private fun setDataListInLocalDatabase(bestWishesPostResults: java.util.ArrayList<BestWishesPost.Result>) {
        if (bestWishesPostResults.size >= 13) {
            val tempBestWishesPostResults = ArrayList<BestWishesPost.Result>()
            tempBestWishesPostResults.addAll(bestWishesPostResults.subList(0, 13))
            DataProvider.getInstance().setOnlyOneBestWishesPostDataRecordToDatabaseHelper(tempBestWishesPostResults)
        } else {
            val tempBestWishesPostResults = ArrayList<BestWishesPost.Result>()
            tempBestWishesPostResults.addAll(bestWishesPostResults.subList(0, bestWishesPostResults.size))
            DataProvider.getInstance().setOnlyOneBestWishesPostDataRecordToDatabaseHelper(tempBestWishesPostResults)
        }
    }

    private fun postBoardTextWithWhatsAppStoriesType(j: Int, type: Int) {
        try {
            if (SessionManager.getInstance(MainActivity.ourContext).sessionForMediaScan[AppConfig.whats_app_scan] == true) {
                if (storyAdapter.stories != null) {
                    if (storyAdapter.stories.size > 0) {
                        mainPostBoardAdapter.bestWishesPostResults[j].stories = ArrayList<Stories>()
                        mainPostBoardAdapter.bestWishesPostResults[j].stories.clear()

                        for (i in storyAdapter.stories.indices) {
                            if (storyAdapter.stories[i].type == AppConfig.story_for_picture) {
                                mainPostBoardAdapter.bestWishesPostResults[j].stories.add(Stories(storyAdapter.stories[i].media_name, storyAdapter.stories[i].media_url, storyAdapter.stories[i].media_mime_type, storyAdapter.stories[i].media_creation_date, AppConfig.best_wishes_story_for_picture))
                            } else if (storyAdapter.stories[i].type == AppConfig.story_for_video) {
                                mainPostBoardAdapter.bestWishesPostResults[j].stories.add(Stories(storyAdapter.stories[i].media_name, storyAdapter.stories[i].media_url, storyAdapter.stories[i].media_mime_type, storyAdapter.stories[i].media_creation_date, AppConfig.best_wishes_story_for_video))
                            }
                        }

                        mainPostBoardAdapter.bestWishesPostResults[j].to_scroll = 1
                        mainPostBoardAdapter.bestWishesPostResults[j].type = type
                    } else {
                        mainPostBoardAdapter.bestWishesPostResults[j].type = AppConfig.POST_BOARD_NO_LAYOUT
                    }
                } else {
                    mainPostBoardAdapter.bestWishesPostResults[j].type = AppConfig.POST_BOARD_NO_LAYOUT
                }
            } else {
                mainPostBoardAdapter.bestWishesPostResults[j].type = AppConfig.POST_BOARD_NO_LAYOUT
            }
        } catch (Ex: Exception) {
            mainPostBoardAdapter.bestWishesPostResults[j].type = AppConfig.POST_BOARD_NO_LAYOUT
        }
    }

    private fun addLikesInDataModelOfMainPostBoardAdapter(j: Int) {
        try {
            returnHashMap = DataProvider.getInstance().getRecordForBestWishesPostFromDatabaseHelper()

            if (returnHashMap.containsKey(mainPostBoardAdapter.bestWishesPostResults[j]._id)) {
                if (returnHashMap[mainPostBoardAdapter.bestWishesPostResults[j]._id] == 1) {
                    mainPostBoardAdapter.bestWishesPostResults[j].is_liked = true
                } else {
                    mainPostBoardAdapter.bestWishesPostResults[j].is_liked = false
                }
            } else {
                mainPostBoardAdapter.bestWishesPostResults[j].is_liked = false
            }
        } catch (ex: Exception) {

        }
    }
}
package com.reload.snappily.fragments

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Intent
import android.os.AsyncTask
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.transition.TransitionInflater
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.content.res.AppCompatResources.getDrawable
import androidx.core.app.SharedElementCallback
import androidx.recyclerview.widget.RecyclerView
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import com.google.android.material.appbar.AppBarLayout
import com.videoplayer.*
import com.reload.snappily.MainActivity
import com.reload.snappily.R
import com.reload.snappily.adapters.GalleryAdapter
import com.reload.snappily.call_backs.GalleryFragmentScrollCallBacks
import com.reload.snappily.configs.ApiConfig
import com.reload.snappily.configs.AppConfig
import com.reload.snappily.connections.RetrofitConnection
import com.reload.snappily.databases.DataProvider
import com.reload.snappily.libs.recyclerview.AdvRecyclerView
import com.reload.snappily.libs.recyclerview.ItemDecoration
import com.reload.snappily.models.GalleryWishesPost
import com.reload.snappily.session.SessionManager
import de.hdodenhof.circleimageview.CircleImageView
import kotlinx.android.synthetic.main.fragment_gallery.*
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.*
import kotlin.collections.HashMap

class GalleryFragment : Fragment {
    private lateinit var returnHashMap: HashMap<Long, Int>
    private lateinit var mImgUserProfilePicture: CircleImageView
    private val hashTag: String? = GalleryFragment::class.java.simpleName
    private var contactsName: String = ""
    private var contactsNumber: String = ""
    private lateinit var ourContext: MainActivity

    @SuppressLint("StaticFieldLeak")
    private lateinit var mRecyclerViewGallery: AdvRecyclerView

    @SuppressLint("StaticFieldLeak")
    private lateinit var uAppBarLayout: AppBarLayout

    companion object {
        @SuppressLint("StaticFieldLeak")
        private var ourInstance: GalleryFragment? = null

        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param contactsName Parameter 1.
         * @param contactsNumber Parameter 2.
         * @param ourContext Parameter 3.
         * @return A new instance of fragment GalleryFragment.
         */

        @JvmStatic
        fun newInstance(contactsName: String, contactsNumber: String, ourContext: MainActivity): GalleryFragment {
            /*if (ourInstance == null) {
                synchronized(GalleryFragment::class.java) {
                    if (ourInstance == null) {
                        ourInstance = GalleryFragment(contactsName, contactsNumber, ourContext)
                    }
                }
            }
            return ourInstance!!*/
            return GalleryFragment(contactsName, contactsNumber, ourContext)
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
        return inflater.inflate(R.layout.fragment_gallery, container, false)
    }

    private lateinit var mSwipeRefreshLayoutForGallery: SwipeRefreshLayout

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        AsyncTask.execute {
            MainActivity.ourContext.runOnUiThread {
                uAppBarLayout = view.findViewById<View>(R.id.mAppBarLayout) as AppBarLayout

                mImgUserProfilePicture = view.findViewById<View>(R.id.uImgUserProfilePicture) as CircleImageView
                mRecyclerViewGallery = view.findViewById<View>(R.id.uRecyclerViewGallery) as AdvRecyclerView
                mSwipeRefreshLayoutForGallery = view.findViewById(R.id.uSwipeRefreshLayoutForGallery) as SwipeRefreshLayout
                mSwipeRefreshLayoutForGallery.isRefreshing = true
            }
        }
    }

    private lateinit var mGalleryAdapter: GalleryAdapter

    private var mFullNewStateForAllVideoPlayer: Int = RecyclerView.SCROLL_STATE_SETTLING

    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        AsyncTask.execute {
            MainActivity.ourContext.runOnUiThread {

                onAttachAllNewTrendingPostIntoRecycler()

                if (SessionManager.getInstance(MainActivity.ourContext).isLoggedIn || SessionManager.getInstance(MainActivity.ourContext).profilePhotoUrl != "") {
                    mImgUserProfilePicture.setImageDrawable(getDrawable(MainActivity.ourContext, R.drawable.img_user_picture_full_scale))
                } else {
                    mImgUserProfilePicture.setImageDrawable(getDrawable(MainActivity.ourContext, R.drawable.img_user_picture_full_scale))
                }

                mSwipeRefreshLayoutForGallery.setOnRefreshListener {
                    onSwipeRefreshLayoutForTileGallery()
                }


                mRecyclerViewGallery.addOnScrollListener(object : RecyclerView.OnScrollListener() {
                    override fun onScrollStateChanged(recyclerView: RecyclerView, newState: Int) {
                        mFullNewStateForAllVideoPlayer = if (newState == RecyclerView.SCROLL_STATE_IDLE) {
                            RecyclerView.SCROLL_STATE_IDLE
                        } else {
                            RecyclerView.SCROLL_STATE_SETTLING
                        }
                    }
                })

                mRecyclerViewGallery.addOnChildAttachStateChangeListener(object : RecyclerView.OnChildAttachStateChangeListener {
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

                GalleryFragmentScrollCallBacks.setOnScrollListener { position, expanded, animate, smoothScroll, _id, message ->
                    uAppBarLayout.setExpanded(expanded, animate)
                    if (smoothScroll) {
                        for (i in mGalleryAdapter.galleryPostArrayList.indices) {
                            if (mGalleryAdapter.galleryPostArrayList[i]._id == _id) {
                                mRecyclerViewGallery.smoothScrollToPosition(i)
                            }
                        }
                    } else {
                        for (i in mGalleryAdapter.galleryPostArrayList.indices) {
                            if (mGalleryAdapter.galleryPostArrayList[i]._id == _id) {
                                mRecyclerViewGallery.scrollToPosition(i)
                            }
                        }
                    }
                }
            }
        }
    }

    @Synchronized
    private fun onSwipeRefreshLayoutForTileGallery() {
        mSwipeRefreshLayoutForGallery.isRefreshing = true
        Handler(Looper.getMainLooper()).post {
            requestForReloadStaggeredGridGalleryData(com.snappily.configs.ApiConfig.api_server_remote_url, "111")
        }
    }

    @Synchronized
    private fun onAttachAllNewTrendingPostIntoRecycler() {
        mSwipeRefreshLayoutForGallery.isRefreshing = true
        Thread(Runnable {
            mRecyclerViewGallery.post {
                mGalleryAdapter = GalleryAdapter.getInstance(MainActivity.ourContext, activity!!, this, "justName");
//                mGalleryAdapter.setHasStableIds(true)
                mGalleryAdapter.galleryPostArrayList = ArrayList<GalleryWishesPost.Result>()
                mGalleryAdapter.galleryPostArrayList.clear()

                mRecyclerViewGallery.setHasFixedSize(true)
                mRecyclerViewGallery.layoutManager = androidx.recyclerview.widget.StaggeredGridLayoutManager(2, androidx.recyclerview.widget.StaggeredGridLayoutManager.VERTICAL)

                mRecyclerViewGallery.adapter = mGalleryAdapter
                mGalleryAdapter.notifyDataSetChanged()

                mRecyclerViewGallery.setPadding(resources.getDimension(R.dimen.dimen_padding_for_gallery).toInt(), 0, resources.getDimension(R.dimen.dimen_padding_for_gallery).toInt(), 0)
//                mRecyclerViewGallery.addItemDecoration(ItemDecoration(20))
                mRecyclerViewGallery.isNestedScrollingEnabled = true

                mGalleryAdapter.galleryPostArrayList.addAll(DataProvider.getInstance().getOnlyOneGalleryWishesPostDataRecordToDatabaseHelper())

                mGalleryAdapter.notifyDataSetChanged()
                mRecyclerViewGallery.setItemViewCacheSize(20)
                mRecyclerViewGallery.setRecycledViewPool(RecyclerView.RecycledViewPool())

                requestForReloadStaggeredGridGalleryData(com.snappily.configs.ApiConfig.api_server_remote_url, "100")

                prepareTransitions()
                postponeEnterTransition()
//                scrollToPosition()
            }
        }).start()
    }

    private fun prepareTransitions() {
        exitTransition = TransitionInflater.from(context).inflateTransition(R.transition.grid_exit_transition)

        setExitSharedElementCallback(
                object : SharedElementCallback() {
                    override fun onMapSharedElements(names: List<String>, sharedElements: MutableMap<String, View>) {
                        val selectedViewHolder: RecyclerView.ViewHolder? = mRecyclerViewGallery.findViewHolderForAdapterPosition(AppConfig.currentPosition)
                        if (selectedViewHolder == null || selectedViewHolder.itemView == null) {
                            return
                        }
                        sharedElements[names[0]] = selectedViewHolder.itemView.findViewById(R.id.uImgGalleryPostPicture)
                    }
                })
    }

    private fun requestForReloadStaggeredGridGalleryData(serverBasedUrl: String, serverPassParameter: String) {
        returnHashMap = DataProvider.getInstance().getRecordForGalleryWishesPostFromDatabaseHelper()

        RetrofitConnection(serverBasedUrl).getStaggeredGridGalleryDataFromServer(serverPassParameter).enqueue(object : Callback<GalleryWishesPost> {
            @SuppressLint("StaticFieldLeak")
            override fun onResponse(call: Call<GalleryWishesPost>, response: Response<GalleryWishesPost>) {
                if (response.isSuccessful) {
                    mGalleryAdapter.galleryPostArrayList = response.body()!!.result as ArrayList<GalleryWishesPost.Result>

                    addLikesInDataModelOfGalleryAdapter()

                    mGalleryAdapter.notifyDataSetChanged()
                    mSwipeRefreshLayoutForGallery.isRefreshing = false

                    setDataListInLocalDatabase(mGalleryAdapter.galleryPostArrayList)
                } else {
                    MainActivity.ourContext.runOnUiThread(Runnable {
                        mGalleryAdapter.notifyDataSetChanged()
                        mSwipeRefreshLayoutForGallery.isRefreshing = false
                    })
                }
            }

            override fun onFailure(call: Call<GalleryWishesPost>, t: Throwable) {
                mSwipeRefreshLayoutForGallery.isRefreshing = false
                Log.d(hashTag, t.message + " and " + t.toString() + " and " + call.toString())
            }
        })
    }

    private fun setDataListInLocalDatabase(galleryPostArrayList: ArrayList<GalleryWishesPost.Result>) {
        if (galleryPostArrayList.size >= 18) {
            val tempGalleryPostArrayList = ArrayList<GalleryWishesPost.Result>()
            tempGalleryPostArrayList.addAll(galleryPostArrayList.subList(0, 18))
            DataProvider.getInstance().setOnlyOneGalleryWishesPostDataRecordToDatabaseHelper(tempGalleryPostArrayList)
        } else {
            val tempGalleryPostArrayList = ArrayList<GalleryWishesPost.Result>()
            tempGalleryPostArrayList.addAll(galleryPostArrayList.subList(0, galleryPostArrayList.size))
            DataProvider.getInstance().setOnlyOneGalleryWishesPostDataRecordToDatabaseHelper(tempGalleryPostArrayList)
        }
    }

    private fun addLikesInDataModelOfGalleryAdapter() {
        for (j in mGalleryAdapter.galleryPostArrayList.indices) {

            mGalleryAdapter.galleryPostArrayList[j]._id = j.toLong()

            if (returnHashMap.containsKey(mGalleryAdapter.galleryPostArrayList[j]._id)) {
                if (returnHashMap[mGalleryAdapter.galleryPostArrayList[j]._id] == 1) {
                    mGalleryAdapter.galleryPostArrayList[j].is_liked = true
                } else {
                    mGalleryAdapter.galleryPostArrayList[j].is_liked = false
                }
            } else {
                mGalleryAdapter.galleryPostArrayList[j].is_liked = false
            }
        }
    }
}

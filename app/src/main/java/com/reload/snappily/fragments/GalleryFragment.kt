package com.reload.snappily.fragments

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Intent
import android.os.AsyncTask
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.content.res.AppCompatResources.getDrawable
import androidx.recyclerview.widget.RecyclerView
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import com.google.android.material.appbar.AppBarLayout
import com.videoplayer.*
import com.reload.snappily.MainActivity
import com.reload.snappily.R
import com.reload.snappily.adapters.GalleryAdapter
import com.reload.snappily.call_backs.GalleryFragmentScrollCallBacks
import com.reload.snappily.configs.ApiConfig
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

        /*@JvmStatic
        fun onScrollToPosition(result: Int) {
            if (result >= 5) {
                uAppBarLayout.setExpanded(false, true)
//                mRecyclerViewGallery.scrollToPosition(result)
                mRecyclerViewGallery.smoothScrollToPosition(result)
            }
        }*/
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
//        getWindow(activity).setFlags(WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS, WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS);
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

                /* val mToolbar = view.findViewById<View>(R.id.toolbar) as Toolbar
                 val toggle = ActionBarDrawerToggle(MainActivity.ourContext, MainActivity.drawer, mToolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close)
                 MainActivity.drawer.addDrawerListener(toggle)
                 toggle.syncState()*/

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
//            TestAsync().execute();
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

                GalleryFragmentScrollCallBacks.setOnScrollListener { position, expanded, animate, smoothScroll, message ->
                    //                    uAppBarLayout.setExpanded(false, true)
                    uAppBarLayout.setExpanded(expanded, animate)
//                mRecyclerViewGallery.scrollToPosition(result)
                    if (smoothScroll) {
                        mRecyclerViewGallery.smoothScrollToPosition(position)
                    } else {
                        mRecyclerViewGallery.scrollToPosition(position)
                    }

                    /*uAppBarLayout.setExpanded(false, true)
        //                mRecyclerViewGallery.scrollToPosition(result)
                    mRecyclerViewGallery.smoothScrollToPosition(position)*/

                    /*for (i in mGalleryAdapter.galleryPostArrayList.indices) {
                        if (mGalleryAdapter.galleryPostArrayList.get(i).message != null) {
                            if (mGalleryAdapter.galleryPostArrayList.get(i).message.equals(message)) {
                                uAppBarLayout.setExpanded(false, true)
                                mRecyclerViewGallery.scrollToPosition(i)
                            }
                        }
                    }*/
                }
            }
        }
    }

    @Synchronized
    private fun onSwipeRefreshLayoutForTileGallery() {
        mSwipeRefreshLayoutForGallery.isRefreshing = true

        Handler(Looper.getMainLooper()).post {
            requestForReloadStaggeredGridGalleryData(com.snappily.configs.ApiConfig.api_server_remote_url, "111")

            //val queryAllPost = FirebaseDatabase.getInstance().reference.child("FullScreenStatus").orderByChild("orderBy")

            /*queryAllPost.addListenerForSingleValueEvent(object : ValueEventListener {
                override fun onDataChange(dataSnapshot: DataSnapshot) {
                    mGalleryAdapter.galleryPostArrayList.clear()

                    for (userSnapshot in dataSnapshot.children) {
                        mGalleryAdapter.galleryPostArrayList.add(userSnapshot.getValue(GalleryWishesPost::class.java))
                    }
                    mRecyclerViewGallery.scrollToPosition(0)

                    mGalleryAdapter.notifyDataSetChanged()
                    mSwipeRefreshLayoutForGallery.isRefreshing = false

                    mGalleryAdapter.NotifyDataSetChanged()
                    mSwipeRefreshLayoutForGallery.isRefreshing = false
                }

                override fun onCancelled(databaseError: DatabaseError) {
                    mSwipeRefreshLayoutForGallery.isRefreshing = false
                }
            })*/

//        mGalleryAdapter.notifyDataSetChanged()
        }

        /*Thread(Runnable {
            mRecyclerViewGallery.postDelayed({
                val queryAllPost = FirebaseDatabase.getInstance().reference.child("FullScreenStatus").orderByChild("orderBy")

                queryAllPost.addListenerForSingleValueEvent(object : ValueEventListener {
                    override fun onDataChange(dataSnapshot: DataSnapshot) {
                       *//* mGalleryAdapter.galleryPostArrayList.clear()

                        for (userSnapshot in dataSnapshot.children) {
                            mGalleryAdapter.galleryPostArrayList.add(userSnapshot.getValue(GalleryWishesPost::class.java))
                        }
                        mRecyclerViewGallery.scrollToPosition(0)

                        mGalleryAdapter.notifyDataSetChanged()
                        mSwipeRefreshLayoutForGallery.isRefreshing = false*//*
                    }

                    override fun onCancelled(databaseError: DatabaseError) {
                        mSwipeRefreshLayoutForGallery.isRefreshing = false
                    }
                })

                mGalleryAdapter.notifyDataSetChanged()
            }, 500)
        }).start()*/

//        mGalleryAdapter.notifyDataSetChanged()
    }

    @Synchronized
    private fun onAttachAllNewTrendingPostIntoRecycler() {
        mSwipeRefreshLayoutForGallery.isRefreshing = true
        Thread(Runnable {
            mRecyclerViewGallery.post {
                mGalleryAdapter = GalleryAdapter.getInstance(MainActivity.ourContext, activity!!, "justName")
                mGalleryAdapter.setHasStableIds(true)
                mGalleryAdapter.galleryPostArrayList = ArrayList<GalleryWishesPost.Result>()
                mGalleryAdapter.galleryPostArrayList.clear()

                mRecyclerViewGallery.setHasFixedSize(true)
                mRecyclerViewGallery.layoutManager = androidx.recyclerview.widget.StaggeredGridLayoutManager(2, androidx.recyclerview.widget.StaggeredGridLayoutManager.VERTICAL)

                mRecyclerViewGallery.adapter = mGalleryAdapter
                mGalleryAdapter.notifyDataSetChanged()

                mRecyclerViewGallery.setPadding(resources.getDimension(R.dimen.dimen_padding_for_gallery).toInt(), 0, resources.getDimension(R.dimen.dimen_padding_for_gallery).toInt(), 0)
//                mRecyclerViewGallery.addItemDecoration(ItemDecoration(20))
                mRecyclerViewGallery.isNestedScrollingEnabled = true

//                mGalleryAdapter.setHasStableIds(true)

                mGalleryAdapter.galleryPostArrayList.addAll(DataProvider.getInstance().getOnlyOneGalleryWishesPostDataRecordToDatabaseHelper())

                mGalleryAdapter.notifyDataSetChanged()
                mRecyclerViewGallery.setItemViewCacheSize(20)
                mRecyclerViewGallery.setRecycledViewPool(RecyclerView.RecycledViewPool())

                requestForReloadStaggeredGridGalleryData(com.snappily.configs.ApiConfig.api_server_remote_url, "100")

                /*val queryAllPost = FirebaseDatabase.getInstance().reference.child("FullScreenStatus").orderByChild("orderBy")

                queryAllPost.addListenerForSingleValueEvent(object : ValueEventListener {
                    override fun onDataChange(dataSnapshot: DataSnapshot) {
                        mGalleryAdapter.galleryPostArrayList.clear()

                        for (userSnapshot in dataSnapshot.children) {
                            mGalleryAdapter.galleryPostArrayList.add(userSnapshot.getValue(GalleryWishesPost::class.java))
                        }

                        mRecyclerViewGallery.scrollToPosition(0)

                        mGalleryAdapter.notifyDataSetChanged()
                        mSwipeRefreshLayoutForGallery.isRefreshing = false
                    }

                    override fun onCancelled(databaseError: DatabaseError) {
                        mSwipeRefreshLayoutForGallery.isRefreshing = false
                    }
                })*/

                /*val galleryPost = GalleryWishesPost()
                galleryPost.type=AppConfig.gallery_post_description_with_single_native_ads_facebook
                mGalleryAdapter.galleryPostArrayList.add(galleryPost)*/


                /*val galleryPost1 = GalleryWishesPost()
                galleryPost1.type=AppConfig.gallery_post_description_with_single_wide_skyscraper_ads_google*/
//                mGalleryAdapter.galleryPostArrayList.add(galleryPost1)
//                mGalleryAdapter.galleryPostArrayList.add(galleryPost)
//                mGalleryAdapter.galleryPostArrayList.add(galleryPost1)
//                mGalleryAdapter.galleryPostArrayList.add(galleryPost)
//                mGalleryAdapter.galleryPostArrayList.add(galleryPost1)
//                mGalleryAdapter.galleryPostArrayList.add(galleryPost)


                /* val galleryPost2 = GalleryWishesPost()
                 galleryPost2.type=AppConfig.gallery_post_description_with_single_image_native_ads
                 mGalleryAdapter.galleryPostArrayList.add(galleryPost2)*/
//                mGalleryAdapter.galleryPostArrayList.add(galleryPost)


                /*val galleryPost3 = GalleryWishesPost()
                galleryPost3.type=AppConfig.gallery_post_description_with_single_medium_rectangle_ads_google*/
//                mGalleryAdapter.galleryPostArrayList.add(galleryPost3)
//                mGalleryAdapter.galleryPostArrayList.add(galleryPost3)
//                mGalleryAdapter.galleryPostArrayList.add(galleryPost3)
//                mGalleryAdapter.galleryPostArrayList.add(galleryPost3)
            }
        }).start()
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

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        if (requestCode == 1001 && resultCode == Activity.RESULT_OK) {
//            val result = data!!.getIntExtra("result", 0)
//            val _id = data.getLongExtra("_id", 0)
//            if (result >= 0) {
            /*for (i in mGalleryAdapter.galleryPostArrayList.indices) {
                if (mGalleryAdapter.galleryPostArrayList.get(i)._id == _id) {
                    mRecyclerViewGallery.postDelayed(Runnable {
                        mAppBarLayout.setExpanded(false, true)
                        mRecyclerViewGallery.smoothScrollToPosition(i)
                    }, 200)
                }
            }*/

            /*mRecyclerViewGallery.postDelayed(Runnable {
                mAppBarLayout.setExpanded(false, true)
                mRecyclerViewGallery.smoothScrollToPosition(result)
            }, 200)*/
//                mAppBarLayout.setExpanded(false, true)
//            }
        } else {
            super.onActivityResult(requestCode, resultCode, data)
        }
    }
}

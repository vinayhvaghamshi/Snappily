package com.reload.snappily.fragments

import android.annotation.SuppressLint
import android.os.AsyncTask
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import com.reload.snappily.MainActivity

import com.reload.snappily.R
import com.reload.snappily.adapters.DownloadedPostBoardAdapter
import com.reload.snappily.databases.DataProvider
import com.reload.snappily.libs.recyclerview.AdvRecyclerView
import com.snappily.call_backs.DownloadCallBacks
import com.videoplayer.JZMediaManager
import com.videoplayer.Jzvd
import com.videoplayer.JzvdMgr

class DownloadedFragment : androidx.fragment.app.Fragment {
    private var contactsName: String = ""
    private var contactsNumber: String = ""
    private lateinit var ourContext: MainActivity

    companion object {
        /*@SuppressLint("StaticFieldLeak")
        var ourInstance: DownloadedFragment? = null*/

        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param contactsName Parameter 1.
         * @param contactsNumber Parameter 2.
         * @param ourContext Parameter 3.
         * @return A new instance of fragment DownloadedFragment.
         */

        @JvmStatic
        fun newInstance(contactsName: String, contactsNumber: String, ourContext: MainActivity): DownloadedFragment {
            /*if (ourInstance == null) {
                synchronized(DownloadedFragment::class.java) {
                    if (ourInstance == null) {
                        ourInstance = DownloadedFragment(contactsName, contactsNumber, ourContext)
                    }
                }
            }
            return ourInstance!!*/
            return DownloadedFragment(contactsName, contactsNumber, ourContext)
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
        return inflater.inflate(R.layout.fragment_download, container, false)
    }

    private lateinit var mRecyclerViewDownload: AdvRecyclerView

    private lateinit var mSwipeRefreshLayoutForDownload: SwipeRefreshLayout

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        /*val mToolbar = view.findViewById<View>(R.id.toolbar) as Toolbar
        val toggle = ActionBarDrawerToggle(MainActivity.ourContext, MainActivity.drawer, mToolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close)
        MainActivity.drawer.addDrawerListener(toggle)
        toggle.syncState()*/

        mRecyclerViewDownload = view.findViewById<View>(R.id.uRecyclerViewDownload) as AdvRecyclerView
        mSwipeRefreshLayoutForDownload = view.findViewById(R.id.uSwipeRefreshLayoutForDownload) as SwipeRefreshLayout
    }

    private var mFullNewStateForAllVideoPlayer: Int = RecyclerView.SCROLL_STATE_SETTLING

    private lateinit var downloadedPostBoardAdapter: DownloadedPostBoardAdapter

    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)

        onAttachAllDownloadedPostIntoRecyclerMain()

        mSwipeRefreshLayoutForDownload.setOnRefreshListener {
            onAttachAllDownloadedPostIntoRecycler()
        }

        mRecyclerViewDownload.addOnScrollListener(object : RecyclerView.OnScrollListener() {
            override fun onScrollStateChanged(recyclerView: RecyclerView, newState: Int) {
                mFullNewStateForAllVideoPlayer = if (newState == RecyclerView.SCROLL_STATE_IDLE) {
                    RecyclerView.SCROLL_STATE_IDLE
                } else {
                    RecyclerView.SCROLL_STATE_SETTLING
                }
            }
        })

        mRecyclerViewDownload.addOnChildAttachStateChangeListener(object : RecyclerView.OnChildAttachStateChangeListener {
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

        DownloadCallBacks.setOnDownloadedListener {
            onAttachAllDownloadedPostIntoRecycler()
        }
    }

    @Synchronized
    private fun onAttachAllDownloadedPostIntoRecyclerMain() {
        mSwipeRefreshLayoutForDownload.isRefreshing = true
        Thread(Runnable {
            mRecyclerViewDownload.post {
                downloadedPostBoardAdapter = DownloadedPostBoardAdapter.getInstance(MainActivity.ourContext, "justName")

//                mRecyclerViewDownload.setHasFixedSize(true)
                mRecyclerViewDownload.layoutManager = LinearLayoutManager(MainActivity.ourContext)
//                mRecyclerViewDownload.layoutManager = androidx.recyclerview.widget.StaggeredGridLayoutManager(2, androidx.recyclerview.widget.StaggeredGridLayoutManager.VERTICAL)

                mRecyclerViewDownload.adapter = downloadedPostBoardAdapter
                downloadedPostBoardAdapter.NotifyDataSetChanged()

//                mRecyclerViewDownload.isNestedScrollingEnabled = false

                downloadedPostBoardAdapter.NotifyDataSetChanged()

                onAttachAllDownloadedPostIntoRecycler()
            }
        }).start()

        DataProvider.getInstance().setOnBottomReachedListener(object : DataProvider.OnBottomReachedListener {
            override fun onBottomReached(position: Int) {
                DataProvider.getInstance().clearDataForDownloadFromDataProvider()
                DataProvider.getInstance().getDataForDownloadedFromDatabaseHelper()
                downloadedPostBoardAdapter.NotifyDataSetChanged()
            }
        })
    }

    private fun onAttachAllDownloadedPostIntoRecycler() {
        mSwipeRefreshLayoutForDownload.isRefreshing = true
        AsyncTask.execute {
            Thread(Runnable {
                DataProvider.getInstance().clearDataForDownloadFromDataProvider()
                DataProvider.getInstance().getDataForDownloadedFromDatabaseHelper()
                downloadedPostBoardAdapter.NotifyDataSetChanged()

                MainActivity.ourContext.runOnUiThread {
                    mSwipeRefreshLayoutForDownload.isRefreshing = false
                }
            }).start()
        }
    }
}

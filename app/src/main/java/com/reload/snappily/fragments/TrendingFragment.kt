package com.reload.snappily.fragments

import android.annotation.SuppressLint
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import cn.jzvd.JZMediaManager
import cn.jzvd.Jzvd
import cn.jzvd.JzvdMgr
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.reload.snappily.MainActivity
import com.reload.snappily.R
import com.reload.snappily.adapters.MainPostBoardAdapter
import com.reload.snappily.configs.AppConfig
import com.reload.snappily.models.AppPosts
import com.reload.snappily.models.BestWishesPost
import java.util.*

class TrendingFragment : Fragment {

    private var contactsName: String = ""
    private var contactsNumber: String = ""
    private lateinit var ourContext: MainActivity

    companion object {
        @SuppressLint("StaticFieldLeak")
        private var ourInstance: TrendingFragment? = null

        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param contactsName Parameter 1.
         * @param contactsNumber Parameter 2.
         * @param ourContext Parameter 3.
         * @return A new instance of fragment TrendingFragment.
         */

        @JvmStatic
        fun newInstance(contactsName: String, contactsNumber: String, ourContext: MainActivity): TrendingFragment {
            /*if (ourInstance == null) {
                synchronized(TrendingFragment::class.java) {
                    if (ourInstance == null) {
                        ourInstance = TrendingFragment(contactsName, contactsNumber, ourContext)
                    }
                }
            }
            return ourInstance!!*/
            return TrendingFragment(contactsName, contactsNumber, ourContext)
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
        return inflater.inflate(R.layout.fragment_trending, container, false)
    }

    private lateinit var mRecyclerViewTrending: RecyclerView

    private lateinit var mSwipeRefreshLayoutForTrending: SwipeRefreshLayout

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val mToolbar = view.findViewById<View>(R.id.toolbar) as Toolbar
        val toggle = ActionBarDrawerToggle(MainActivity.ourContext, MainActivity.drawer, mToolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close)
        MainActivity.drawer.addDrawerListener(toggle)
        toggle.syncState()

        mRecyclerViewTrending = view.findViewById<View>(R.id.uRecyclerViewTrending) as androidx.recyclerview.widget.RecyclerView
        mSwipeRefreshLayoutForTrending = view.findViewById(R.id.uSwipeRefreshLayoutForTrending) as SwipeRefreshLayout
    }

    private lateinit var mainPostBoardAdapter: MainPostBoardAdapter

    private var mFullNewStateForAllVideoPlayer: Int = RecyclerView.SCROLL_STATE_SETTLING


    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        mainPostBoardAdapter = MainPostBoardAdapter.getInstance(MainActivity.ourContext, "justName")
        mainPostBoardAdapter.bestWishesPostResults = java.util.ArrayList<BestWishesPost.Result>()
        mainPostBoardAdapter.bestWishesPostResults.clear()

        mRecyclerViewTrending.setHasFixedSize(true)
        mRecyclerViewTrending.layoutManager = androidx.recyclerview.widget.LinearLayoutManager(MainActivity.ourContext)

        mRecyclerViewTrending.adapter = mainPostBoardAdapter
        mainPostBoardAdapter.notifyDataSetChanged()

        onAttachAllNewTrendingPostIntoRecycler()

        mSwipeRefreshLayoutForTrending.setOnRefreshListener {
            onAttachAllNewTrendingPostIntoRecycler()
        }


        mRecyclerViewTrending.addOnScrollListener(object : RecyclerView.OnScrollListener() {
            override fun onScrollStateChanged(recyclerView: RecyclerView, newState: Int) {
                mFullNewStateForAllVideoPlayer = if (newState == RecyclerView.SCROLL_STATE_IDLE) {
                    RecyclerView.SCROLL_STATE_IDLE
                } else {
                    RecyclerView.SCROLL_STATE_SETTLING
                }
            }
        })

        mRecyclerViewTrending.addOnChildAttachStateChangeListener(object : RecyclerView.OnChildAttachStateChangeListener {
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

    private fun onAttachAllNewTrendingPostIntoRecycler() {
        mSwipeRefreshLayoutForTrending.isRefreshing = true

        /*FirebaseDatabase.getInstance().reference.child("Trending").orderByChild("order_by").addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(dataSnapshot: DataSnapshot) {
                mainPostBoardAdapter.appPosts.clear()

                for (userSnapshot in dataSnapshot.children) {
                    mainPostBoardAdapter.appPosts.add(userSnapshot.getValue(AppPosts::class.java))
                }

                mRecyclerViewTrending.scrollToPosition(0)

                mainPostBoardAdapter.notifyDataSetChanged()
                mSwipeRefreshLayoutForTrending.isRefreshing = false
            }

            override fun onCancelled(databaseError: DatabaseError) {
            }
        })*/

        mainPostBoardAdapter.notifyDataSetChanged()
    }
}

package com.reload.snappily.fragments

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.google.firebase.database.*
import com.reload.snappily.MainActivity
import com.reload.snappily.R
import com.reload.snappily.adapters.MainPostBoardAdapter
import com.reload.snappily.configs.AppConfig
import com.reload.snappily.models.AppPosts
import com.reload.snappily.models.BestWishesPost
import java.util.*

/**
 * A simple [Fragment] subclass.
 * Use the [BirthdayFragment.newInstance] factory method to
 * create an instance of this fragment.
 *
 */
class BirthdayFragment : androidx.fragment.app.Fragment {
    private var contactsName: String = ""
    private var typeOfFragment: Int = 0
    private lateinit var ourContext: MainActivity

    companion object {
        @SuppressLint("StaticFieldLeak")
        private var ourInstance: BirthdayFragment? = null

        @SuppressLint("StaticFieldLeak")
        lateinit var mSwipeRefreshLayoutBestWishes: androidx.swiperefreshlayout.widget.SwipeRefreshLayout

        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param contactsName Parameter 1.
         * @param typeOfFragment Parameter 2.
         * @return A new instance of fragment BirthdayFragment.
         */

        @JvmStatic
        fun newInstance(contactsName: String, typeOfFragment: Int, ourContext: MainActivity): BirthdayFragment {
            if (ourInstance == null) {
                synchronized(BirthdayFragment::class.java) {
                    if (ourInstance == null) {
                        ourInstance = BirthdayFragment(contactsName, typeOfFragment, ourContext)
                    }
                }
            }
            return ourInstance!!
        }
    }

    constructor() {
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

    private lateinit var mRecyclerBestWishes: androidx.recyclerview.widget.RecyclerView

    private val hashTag: String? = BirthdayFragment::class.java.simpleName

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        mRecyclerBestWishes = view.findViewById<View>(R.id.uRecyclerBestWishes) as androidx.recyclerview.widget.RecyclerView

        mSwipeRefreshLayoutBestWishes = view.findViewById(R.id.uSwipeRefreshLayoutBestWishes) as androidx.swiperefreshlayout.widget.SwipeRefreshLayout
//        mSwipeRefreshLayoutBestWishes.isRefreshing = true
    }

    private lateinit var mainPostBoardAdapter: MainPostBoardAdapter

    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)
        mainPostBoardAdapter = MainPostBoardAdapter.getInstance(MainActivity.ourContext, "justName")
        mainPostBoardAdapter.bestWishesPostResults = java.util.ArrayList<BestWishesPost.Result>()

        onAttachAllWishesPostIntoRecycler()

        mRecyclerBestWishes.setHasFixedSize(true)
        mRecyclerBestWishes.layoutManager = androidx.recyclerview.widget.LinearLayoutManager(MainActivity.ourContext)

        mRecyclerBestWishes.adapter = mainPostBoardAdapter
        mainPostBoardAdapter.notifyDataSetChanged()

        mSwipeRefreshLayoutBestWishes.setOnRefreshListener {
            onAttachAllWishesPostIntoRecycler()
        }

        mainPostBoardAdapter.setOnBottomReachedListener {
            onAttachRecyclerForGalleryLoadMore()
        }
    }

    private fun onAttachRecyclerForGalleryLoadMore() {
        mSwipeRefreshLayoutBestWishes.isRefreshing = true

        val randomAppPosts: ArrayList<AppPosts> = java.util.ArrayList<AppPosts>()
        randomAppPosts.clear()

        /*queryForBestWishes(getRandomFragmentType()).addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(dataSnapshot: DataSnapshot) {
                for (userSnapshot in dataSnapshot.children) {
                    randomAppPosts.add(userSnapshot.getValue(AppPosts::class.java)!!)
                }

                for (i in 0..9) {
                    mainPostBoardAdapter.bestWishesPostResults.add(randomAppPosts[getRandomForAppPost(randomAppPosts.size)])
                }

                mainPostBoardAdapter.notifyDataSetChanged()
                mSwipeRefreshLayoutBestWishes.isRefreshing = false
            }

            override fun onCancelled(databaseError: DatabaseError) {
//                mSwipeRefreshLayoutBestWishes.isRefreshing = false
            }
        })*/

        mRecyclerBestWishes.post(Runnable { mainPostBoardAdapter.notifyDataSetChanged() })

    }

    private fun getRandomForAppPost(size: Int): Int {
        return (Math.random() * (size - 1) + 0).toInt()
    }

    private fun getRandomFragmentType(): Int {
        return Random().nextInt(AppConfig.typeOfFragmentSize - 1 + 1) + 1
    }

    private fun onAttachAllWishesPostIntoRecycler() {
        mSwipeRefreshLayoutBestWishes.isRefreshing = true

        /*queryForBestWishes(typeOfFragment).addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(dataSnapshot: DataSnapshot) {
                mainPostBoardAdapter.appPosts.clear()
                for (userSnapshot in dataSnapshot.children) {
                    mainPostBoardAdapter.appPosts.add(userSnapshot.getValue(AppPosts::class.java))
                }
                mainPostBoardAdapter.notifyDataSetChanged()
                mSwipeRefreshLayoutBestWishes.isRefreshing = false
            }

            override fun onCancelled(databaseError: DatabaseError) {
//                mSwipeRefreshLayoutBestWishes.isRefreshing = false
            }
        })*/

        mainPostBoardAdapter.notifyDataSetChanged()
    }

    private fun queryForBestWishes(typeOfFragment: Int): Query {
        return when (typeOfFragment) {
            AppConfig.fragment_best_wishes -> FirebaseDatabase.getInstance().reference.child("BestWishes").orderByChild("order_by")

            AppConfig.fragment_birthday -> FirebaseDatabase.getInstance().reference.child("BestWishes").orderByChild("order_by")

            else -> FirebaseDatabase.getInstance().reference.child("BestWishes").orderByChild("order_by")
        }
    }

    /*private fun newAdapter(): androidx.recyclerview.widget.RecyclerView.Adapter<*> {
        val options = FirebaseRecyclerOptions.Builder<AppPosts>()
                .setQuery(queryBestWishes, AppPosts::class.java)
                .setLifecycleOwner(this)
                .build()

        return object : FirebaseRecyclerAdapter<AppPosts, androidx.recyclerview.widget.RecyclerView.ViewHolder>(options) {
            override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): androidx.recyclerview.widget.RecyclerView.ViewHolder {
                when (viewType) {
                    AppConfig.POST_BOARD_TEXT_WITH_MULTIPLE_IMAGE_WESTERN_TYPE -> return AllTypeOfViews.textWithMultipleImageWesternStylePostBoardHolder(LayoutInflater.from(MainActivity.ourContext).inflate(R.layout.layout_post_board_text_with_multiple_image_western_style, parent, false))

                    AppConfig.POST_BOARD_TEXT_WITH_MULTIPLE_IMAGE_OLD_TYPE -> return AllTypeOfViews.textWithMultipleImageOldStylePostBoardHolder(LayoutInflater.from(MainActivity.ourContext).inflate(R.layout.layout_post_board_text_with_multiple_image_old_style, parent, false))

                    AppConfig.POST_BOARD_TEXT_WITH_SINGLE_IMAGE_TYPE -> return AllTypeOfViews.textWithSingleImagePostBoardHolder(LayoutInflater.from(MainActivity.ourContext).inflate(R.layout.layout_post_board_text_with_single_image, parent, false))

                    AppConfig.POST_BOARD_ONLY_TEXT_TYPE -> return AllTypeOfViews.textOnlyPostBoardHolder(LayoutInflater.from(MainActivity.ourContext).inflate(R.layout.layout_post_board_text_only, parent, false))

                    AppConfig.POST_BOARD_TEXT_WITH_SINGLE_VIDEO_TYPE -> return AllTypeOfViews.textWithSingleVideoPostBoardHolder(LayoutInflater.from(MainActivity.ourContext).inflate(R.layout.layout_post_board_text_with_single_video, parent, false))

                    else -> return AllTypeOfViews.textWithMultipleImageWesternStylePostBoardHolder(LayoutInflater.from(MainActivity.ourContext).inflate(R.layout.layout_post_board_text_with_multiple_image_western_style, parent, false))
                }
            }

            override fun onBindViewHolder(viewHolder: androidx.recyclerview.widget.RecyclerView.ViewHolder, position: Int, appPosts: AppPosts) {
                when (appPosts.type) {
                    AppConfig.POST_BOARD_TEXT_WITH_MULTIPLE_IMAGE_WESTERN_TYPE -> (viewHolder as AllTypeOfViews.textWithMultipleImageWesternStylePostBoardHolder).onBindView(appPosts, getRef(position).ref, position)

                    AppConfig.POST_BOARD_TEXT_WITH_MULTIPLE_IMAGE_OLD_TYPE -> (viewHolder as AllTypeOfViews.textWithMultipleImageOldStylePostBoardHolder).onBindView(appPosts, getRef(position).ref, position)

                    AppConfig.POST_BOARD_TEXT_WITH_SINGLE_IMAGE_TYPE -> (viewHolder as AllTypeOfViews.textWithSingleImagePostBoardHolder).onBindView(appPosts, getRef(position).ref, position)

                    AppConfig.POST_BOARD_ONLY_TEXT_TYPE -> (viewHolder as AllTypeOfViews.textOnlyPostBoardHolder).onBindView(appPosts, getRef(position).ref, position)

                    AppConfig.POST_BOARD_TEXT_WITH_SINGLE_VIDEO_TYPE -> (viewHolder as AllTypeOfViews.textWithSingleVideoPostBoardHolder).onBindView(appPosts, getRef(position).ref, position)

                    else -> (viewHolder as AllTypeOfViews.textWithMultipleImageWesternStylePostBoardHolder).onBindView(appPosts, getRef(position).ref, position)
                }
                mSwipeRefreshLayoutBestWishes.isRefreshing = false
            }

            override fun getItemViewType(position: Int): Int {
                val appPosts = getItem(position)
                when (appPosts.type) {
                    AppConfig.POST_BOARD_TEXT_WITH_MULTIPLE_IMAGE_WESTERN_TYPE -> return AppConfig.POST_BOARD_TEXT_WITH_MULTIPLE_IMAGE_WESTERN_TYPE

                    AppConfig.POST_BOARD_TEXT_WITH_MULTIPLE_IMAGE_OLD_TYPE -> return AppConfig.POST_BOARD_TEXT_WITH_MULTIPLE_IMAGE_OLD_TYPE

                    AppConfig.POST_BOARD_TEXT_WITH_SINGLE_IMAGE_TYPE -> return AppConfig.POST_BOARD_TEXT_WITH_SINGLE_IMAGE_TYPE

                    AppConfig.POST_BOARD_ONLY_TEXT_TYPE -> return AppConfig.POST_BOARD_ONLY_TEXT_TYPE

                    AppConfig.POST_BOARD_TEXT_WITH_SINGLE_VIDEO_TYPE -> return AppConfig.POST_BOARD_TEXT_WITH_SINGLE_VIDEO_TYPE

                    else -> return AppConfig.POST_BOARD_TEXT_WITH_MULTIPLE_IMAGE_WESTERN_TYPE
                }
            }
        }
    }*/
}

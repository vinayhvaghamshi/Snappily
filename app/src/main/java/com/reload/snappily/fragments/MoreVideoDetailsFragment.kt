package com.reload.snappily.fragments


import android.annotation.SuppressLint
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.reload.snappily.MainActivity
import com.reload.snappily.R
import com.reload.snappily.adapters.MoreVideoDetailsAdapter

/**
 * A simple [Fragment] subclass.
 * Use the [MoreVideoDetailsFragment.newInstance] factory method to
 * create an instance of this fragment.
 *
 */
class MoreVideoDetailsFragment : Fragment {
    private var contactsName: String = ""
    private lateinit var ourContext: MainActivity

    companion object {
        @SuppressLint("StaticFieldLeak")
        private var ourInstance: MoreVideoDetailsFragment? = null

        @SuppressLint("StaticFieldLeak")
        lateinit var mSwipeRefreshLayoutBestWishes: androidx.swiperefreshlayout.widget.SwipeRefreshLayout

        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param contactsName Parameter 1.
         * @param typeOfFragment Parameter 2.
         * @return A new instance of fragment MoreVideoDetailsFragment.
         */

        @JvmStatic
        fun newInstance(contactsName: String, ourContext: MainActivity): MoreVideoDetailsFragment {
            if (ourInstance == null) {
                synchronized(MoreVideoDetailsFragment::class.java) {
                    if (ourInstance == null) {
                        ourInstance = MoreVideoDetailsFragment(contactsName, ourContext)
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
    constructor(contactsName: String, ourContext: MainActivity) {
        this.contactsName = contactsName
        this.ourContext = ourContext
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_more_video_details, container, false)
    }

    private lateinit var mReviewMoreVideoDetails: RecyclerView

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        mReviewMoreVideoDetails = view.findViewById<View>(R.id.uReviewMoreVideoDetails) as androidx.recyclerview.widget.RecyclerView
    }

    private lateinit var moreVideoDetailsAdapter: MoreVideoDetailsAdapter

    override fun onActivityCreated(savedInstanceState: Bundle?) {
        super.onActivityCreated(savedInstanceState)

        /*moreVideoDetailsAdapter = MoreVideoDetailsAdapter.getInstance(MainActivity.ourContext, "justName")
        moreVideoDetailsAdapter.appPosts = java.util.ArrayList<AppPosts>()

//        onAttachAllWishesPostIntoRecycler()

        mReviewMoreVideoDetails.setHasFixedSize(true)
        mReviewMoreVideoDetails.layoutManager = androidx.recyclerview.widget.LinearLayoutManager(MainActivity.ourContext)

        mReviewMoreVideoDetails.adapter = moreVideoDetailsAdapter
        moreVideoDetailsAdapter.notifyDataSetChanged()*/
    }

}

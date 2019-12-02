package com.reload.snappily.fragments

import android.annotation.SuppressLint
import android.os.Bundle
import com.google.android.material.appbar.AppBarLayout
import com.google.android.material.appbar.CollapsingToolbarLayout
import com.google.android.material.tabs.TabLayout
import androidx.fragment.app.Fragment
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.widget.Toolbar
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.reload.snappily.MainActivity

import com.reload.snappily.R
import com.reload.snappily.adapters.MainBoardViewPagerAdapter
import com.reload.snappily.configs.AppConfig
import com.reload.snappily.models.AppPosts
import java.util.*

/**
 * A simple [Fragment] subclass.
 * Use the [BlankFragment.newInstance] factory method to
 * create an instance of this fragment.
 *
 */
class BlankFragment : androidx.fragment.app.Fragment {
    private var contactsName: String = ""
    private var contactsNumber: String = ""
    private lateinit var ourContext: MainActivity

    constructor() {
        // Required empty public constructor
    }

    @SuppressLint("ValidFragment")
    constructor(contactsName: String, contactsNumber: String, ourContext: MainActivity) {
        this.contactsName = contactsName
        this.contactsNumber = contactsNumber
        this.ourContext = ourContext
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_main, container, false)
    }

    companion object {
        @SuppressLint("StaticFieldLeak")
        private var ourInstance: BlankFragment? = null

        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param contactsName Parameter 1.
         * @param contactsNumber Parameter 2.
         * @param ourContext Parameter 3.
         * @return A new instance of fragment BlankFragment.
         */

        @JvmStatic
        fun newInstance(contactsName: String, contactsNumber: String, ourContext: MainActivity): BlankFragment {
            if (ourInstance == null) {
                ourInstance = BlankFragment(contactsName, contactsNumber, ourContext)
            }
            return ourInstance!!
//            return BlankFragment(contactsName, contactsNumber, ourContext)
        }
    }

    private lateinit var mAppBarLayoutForMainPostBoard: AppBarLayout

    private lateinit var mTabLayoutForPost: TabLayout

    private lateinit var mViewPagerForPost: androidx.viewpager.widget.ViewPager

    private var params: CollapsingToolbarLayout.LayoutParams? = null
    private var originalBottom = 0
    private var collapsedTop = 0
    private var pinDistance = 0

    private lateinit var mToolbar: Toolbar

    /* override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
         super.onViewCreated(view, savedInstanceState)

         mToolbar = view.findViewById<View>(R.id.toolbar) as Toolbar
         val drawer = MainActivity.ourContext.findViewById<View>(R.id.drawer_layout) as androidx.drawerlayout.widget.DrawerLayout
         val toggle = ActionBarDrawerToggle(MainActivity.ourContext, drawer, mToolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close)
         drawer.addDrawerListener(toggle)
         toggle.syncState()

         mAppBarLayoutForMainPostBoard = view.findViewById<View>(R.id.uAppBarLayoutForMainPostBoard) as AppBarLayout

         mTabLayoutForPost = view.findViewById<View>(R.id.uTabLayoutForPost) as TabLayout

         mViewPagerForPost = view.findViewById<View>(R.id.uViewPagerForPost) as androidx.viewpager.widget.ViewPager

         initView()

         view.viewTreeObserver.addOnWindowFocusChangeListener {
             if (!it) return@addOnWindowFocusChangeListener
             if (params != null) return@addOnWindowFocusChangeListener

             params = mTabLayoutForPost.layoutParams as? CollapsingToolbarLayout.LayoutParams
             originalBottom = params?.bottomMargin ?: 0
             collapsedTop = -mAppBarLayoutForMainPostBoard.totalScrollRange
             pinDistance = -mTabLayoutForPost.top + 100
         }

         val uFabAddNewPost = view.findViewById<View>(R.id.uFabAddNewPost) as FloatingActionButton
         uFabAddNewPost.setOnClickListener {
             val gp1 = AppPosts()
             gp1._id = 1
             gp1.reference_key = ""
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

             FirebaseDatabase.getInstance().reference.child("BestWishes").ref.push().setValue(gp1) { error, reference ->
                 if (error == null) {
                     Log.d(hashTag, reference.key + " and " + reference.ref)
                     reference.ref.child("reference_key").setValue(reference.key.toString(), DatabaseReference.CompletionListener { _, _ -> })
                 } else {
                     Log.d(hashTag, error.message + " AND " + error.toString())
                 }
             }
         }
     }*/

    private val hashTag = BlankFragment::class.java.simpleName

    private fun initView() {
        val title = arrayOf(getString(R.string.TAB_First), getString(R.string.TAB_Second))
        val mFragments = arrayOf<androidx.fragment.app.Fragment>(BestWishesFragment("Assistant", AppConfig.fragment_best_wishes, MainActivity.ourContext), BirthdayFragment("Assistant", AppConfig.fragment_best_wishes, MainActivity.ourContext))
        val mPagerAdapter = MainBoardViewPagerAdapter(childFragmentManager, title, mFragments)
        mViewPagerForPost.adapter = mPagerAdapter
        mPagerAdapter.notifyDataSetChanged()
        mTabLayoutForPost.setupWithViewPager(mViewPagerForPost)


        /*val pagerAdapter = PagerAdapter(childFragmentManager)
        mViewPagerForPost.adapter = pagerAdapter
        pagerAdapter.notifyDataSetChanged()

        mTabLayoutForPost.setupWithViewPager(mViewPagerForPost)
        mTabLayoutForPost.addOnTabSelectedListener(object : TabLayout.ViewPagerOnTabSelectedListener(mViewPagerForPost) {
            override fun onTabReselected(tab: TabLayout.Tab?) {
                super.onTabReselected(tab)
            }

            override fun onTabSelected(tab: TabLayout.Tab) {
                super.onTabSelected(tab)
            }
        })*/

        mAppBarLayoutForMainPostBoard.addOnOffsetChangedListener(AppBarLayout.OnOffsetChangedListener { _, verticalOffset ->
            if (params == null)
                return@OnOffsetChangedListener

            /*Log.d(hashTag, " and1 " + collapsedTop)
            Log.d(hashTag, " and2 " + verticalOffset)
            Log.d(hashTag, " and3 " + (collapsedTop - verticalOffset))
            Log.d(hashTag, " and4 " + pinDistance)
            Log.d(hashTag, " and5 " + ((collapsedTop - verticalOffset) / pinDistance))
            Log.d(hashTag, " and6 " + (originalBottom * (collapsedTop - verticalOffset) / pinDistance))*/

//            if (verticalOffset >= -630) {
//            Log.d(hashTag, " and2 $verticalOffset")
            val oldBottom = params?.bottomMargin

            var newBottom = originalBottom * (collapsedTop - verticalOffset) / pinDistance

            if (newBottom > originalBottom)
                newBottom = originalBottom

            if (newBottom < 0)
                newBottom = 0

            if (newBottom != oldBottom) {
//                if (newBottom < (mToolbar.height - 55)) {
                /*if (newBottom < 110) {
//                    params?.bottomMargin = newBottom - ((newBottom * 20) / 110)
                    params?.bottomMargin = 0
                } else {*/
//                Log.d(hashTag, " and $newBottom")
//                    Log.d(hashTag, " and2 " + newBottom)

                params?.bottomMargin = newBottom
//                }
                mTabLayoutForPost.layoutParams = params

            }
//            }

//            Log.d(hashTag, " mToolbar " + mToolbar.height)
//            Log.d(hashTag, " and $pinDistance")
//            Log.d(hashTag, " and $collapsedTop")
//            Log.d(hashTag, " and $originalBottom")
//            Log.d(hashTag, " and $oldBottom")
        })
    }
}

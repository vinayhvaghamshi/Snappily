package com.reload.snappily

import android.annotation.SuppressLint
import android.app.Activity
import android.app.PendingIntent.getActivity
import android.content.*
import android.content.pm.ActivityInfo
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.os.CountDownTimer
import android.os.Handler
import android.transition.ChangeBounds
import android.transition.TransitionManager
import android.util.Log
import android.view.*
import android.view.animation.Animation
import android.view.animation.AnimationUtils
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import android.view.animation.OvershootInterpolator
import android.view.animation.TranslateAnimation
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.constraintlayout.widget.ConstraintSet
import androidx.localbroadcastmanager.content.LocalBroadcastManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInAccount
import com.google.android.gms.common.api.ApiException
import com.google.android.gms.security.ProviderInstaller
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.iid.FirebaseInstanceId
import com.google.firebase.messaging.FirebaseMessaging
import com.rd.lib.ui.RotateRelativeLayout
import com.reload.snappily.adapters.GooglePlusFragmentPageAdapter
import com.reload.snappily.ads.BackgroundRewardedAdsFacebook
import com.reload.snappily.ads.RewardedAdsFacebook
import com.reload.snappily.call_backs.GalleryFragmentScrollCallBacks
import com.reload.snappily.configs.AppConfig
import com.reload.snappily.configs.AppRegister
import com.reload.snappily.connections.RetrofitConnection
import com.reload.snappily.core_of_snappily.StartVideoEditor
import com.reload.snappily.databases.DataProvider
import com.reload.snappily.fragments.*
import com.reload.snappily.libs.FullScreenViewPager
import com.reload.snappily.libs.listener.OnTouchMultipleTapListener
import com.reload.snappily.models.AppUser
import com.reload.snappily.services.Permissions
import com.reload.snappily.session.SessionManager
import com.snappily.call_backs.StoreVideoToLocalCallBacks
import com.snappily.core_of_snappily.SDKUtils
import com.snappily.databases.DatabaseHelper
import com.videoplayer.*
import kotlinx.android.synthetic.main.activity_main.*
import kotlinx.android.synthetic.main.layout_gallery_post_single_native_ads_native_advanced_google.*
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.*

class MainActivity : AppCompatActivity() {

    companion object {
        @SuppressLint("StaticFieldLeak")
        @JvmStatic
        lateinit var ourContext: MainActivity

        @SuppressLint("StaticFieldLeak")
        lateinit var mMainContainer: FrameLayout

        lateinit var mNavigationAdapter: NavigationAdapter

        @SuppressLint("StaticFieldLeak")
        lateinit var drawer: androidx.drawerlayout.widget.DrawerLayout
    }

    private lateinit var bottomSheetDialogForCamera: BottomSheetDialog
    private var onRecordingVideo: Boolean = false

    private lateinit var uRootLayout: ConstraintLayout
    private lateinit var uRootNavigationDarkNess: RelativeLayout

    lateinit var mRlFilterList: RelativeLayout
    lateinit var fuLayout: LinearLayout
    lateinit var filter_parent_layout: LinearLayout
    lateinit var fuLayout_parent: LinearLayout
    lateinit var camare_filter_layout: RotateRelativeLayout
    lateinit var camare_filter_s: RadioGroup
    lateinit var mRecyclerViewFilter: RecyclerView

    private var firebaseAuth: FirebaseAuth? = null
    lateinit var dialog: BottomSheetDialog
    private lateinit var googlePlusFragmentPageAdapter: GooglePlusFragmentPageAdapter
    private lateinit var viewPager: FullScreenViewPager

    private var selectedView: View? = null

    private var mLastClickTime: Long = 0
    private lateinit var mRecyclerNavigation: androidx.recyclerview.widget.RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        window.addFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS)

        /*object : CountDownTimer(30000, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                if (millisUntilFinished / 1000 % 5 == 0L) {
                    Toast.makeText(this@MainActivity, "seconds remaining: " + millisUntilFinished / 1000, Toast.LENGTH_SHORT).show()
                    Log.d(hashTag, "seconds remaining: " + millisUntilFinished / 1000)
                }
            }
            override fun onFinish() {
                Toast.makeText(this@MainActivity, "Done!", Toast.LENGTH_SHORT).show()
                Log.d(hashTag, "done!")
            }
        }.start()*/

        ourContext = this@MainActivity
//        Handler().postDelayed({ onCustomCreate() }, 700)
//        Thread.sleep(1000)
        onCustomCreate()
    }

    private fun onCustomCreate() {
        //BackgroundRewardedAdsFacebook.getInstance(this)

        //        startActivity(Intent(this@MainActivity, SplashScreenActivity::class.java))

//        val intent1 = Intent(this@MainActivity, GalleryWishesFullScreenOnlyVideoActivity::class.java)
//        startActivity(intent1)

        /*val contentView = findViewById<View>(Window.ID_ANDROID_CONTENT)
        contentView.setBackgroundColor(resources.getColor(R.color.blue))
        contentView.background = ColorDrawable(resources.getColor(R.color.blue))
//        val contentViewTop = contentView.top + contentView.paddingTop

        val blankFragment1 = SplashScreenFragment.newInstance("Assistant", "", this@MainActivity)
        val fragmentTransaction = supportFragmentManager.beginTransaction()
//        fragmentTransaction.setCustomAnimations(R.anim.fragment_animation_enter_from_left, 0, 0, R.anim.fragment_animation_exit_to_left)
        fragmentTransaction.add(Window.ID_ANDROID_CONTENT, blankFragment1, blankFragment1.tag)
//        fragmentTransaction.add(R.id.uMainFragment, blankFragment1);
//                    fragmentTransaction.replace(R.id.uMainFragment, blankFragment1, blankFragment1.tag)
//                    supportFragmentManager.popBackStack()
        fragmentTransaction.addToBackStack(null)
        fragmentTransaction.commit()*/

        setContentView(R.layout.activity_main)

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            window.navigationBarColor = this.resources.getColor(R.color.colorNavigationBar)
            window.statusBarColor = this.resources.getColor(R.color.colorStatusBar)
        }

        setReadyForCamera()

        viewPager = findViewById<FullScreenViewPager>(R.id.view_pager)

        var mDatabaseHelper = DatabaseHelper.getInstance(this)

        googlePlusFragmentPageAdapter = GooglePlusFragmentPageAdapter(supportFragmentManager)
        viewPager.adapter = googlePlusFragmentPageAdapter
        viewPager.offscreenPageLimit = googlePlusFragmentPageAdapter.count - 1

        setCustomBottomNavigation()

        /*val blankFragment1 = AssistantFragment.newInstance("Assistant", "", this@MainActivity)
        val fragmentTransaction = supportFragmentManager.beginTransaction()
        fragmentTransaction.setCustomAnimations(R.anim.fragment_animation_enter_from_left, 0, 0, R.anim.fragment_animation_exit_to_left)
//                    fragmentTransaction.add(Window.ID_ANDROID_CONTENT, blankFragment1, blankFragment1.tag)
        fragmentTransaction.add(R.id.uMainFragment, blankFragment1);
//                    fragmentTransaction.replace(R.id.uMainFragment, blankFragment1, blankFragment1.tag)
//                    supportFragmentManager.popBackStack()
        fragmentTransaction.addToBackStack(null)
        fragmentTransaction.commit()*/

        /*val uNavigation = findViewById<BottomNavigationView>(R.id.navigation)

//        uNavigation.selectedItemId = R.id.navigation_home
//        viewPager.currentItem = 1

        uNavigation.menu.findItem(R.id.navigation_home).isChecked = true;
        uNavigation.selectedItemId = R.id.navigation_home
        viewPager.currentItem = 1

        uNavigation.setOnNavigationItemSelectedListener(BottomNavigationView.OnNavigationItemSelectedListener { item ->
            when (item.itemId) {
                R.id.navigation_snappily_chat -> {

                    val currentClickTime = SystemClock.uptimeMillis()
                    val elapsedTime = currentClickTime - mLastClickTime
                    mLastClickTime = currentClickTime

                    if (elapsedTime <= 1500)
                        return@OnNavigationItemSelectedListener false

                    Jzvd.goOnPlayOnPause()
                    val blankFragment1 = AssistantFragment.newInstance("Assistant", "", this@MainActivity)
                    val fragmentTransaction = supportFragmentManager.beginTransaction()
                    fragmentTransaction.setCustomAnimations(R.anim.fragment_animation_enter_from_left, 0, 0, R.anim.fragment_animation_exit_to_left)
//                    fragmentTransaction.add(Window.ID_ANDROID_CONTENT, blankFragment1, blankFragment1.tag)
                    fragmentTransaction.add(R.id.uMainFragment, blankFragment1);
//                    fragmentTransaction.replace(R.id.uMainFragment, blankFragment1, blankFragment1.tag)
//                    supportFragmentManager.popBackStack()
                    fragmentTransaction.addToBackStack(null)
                    fragmentTransaction.commit()

                    return@OnNavigationItemSelectedListener false
                }
                R.id.navigation_downloads -> {
                    Jzvd.goOnPlayOnPause()
                    viewPager.currentItem = 0
                    return@OnNavigationItemSelectedListener true
                }
                R.id.navigation_home -> {
                    Jzvd.goOnPlayOnPause()
                    viewPager.currentItem = 1
                    return@OnNavigationItemSelectedListener true
                }
                R.id.navigation_full_screen_video_status -> {
                    Jzvd.goOnPlayOnPause()
                    viewPager.currentItem = 2
                    return@OnNavigationItemSelectedListener true
                }
            }
            false
        })
        uNavigation.itemIconTintList = null*/

//        LocalDownloadManager().startDownload()
//        LocalDownloadManager().startDownload()
//        LocalDownloadManager().startDownload()
//        AppConfig.start(MainActivity.ourContext);

//        SDKUtils.onVideoExport(this@MainActivity,"/storage/emulated/0/Snappily/Media/My Creation/VIDEO_20190725_042756.mp4")
//        SDKUtils.onPlayVideo(this@MainActivity, "/storage/emulated/0/WhatsApp/Media/.Statuses/VIDEO_20191013_110016.mp4")

        firebaseAuth = FirebaseAuth.getInstance()
    }

//    Xiaomi Redmi Y2 Android 8.1.0, API 27

    @SuppressLint("InflateParams")
    private fun setReadyForCamera() {
        if (!AppRegister.isARMV8()) {
            StartVideoEditor().readyCameraAndMediaAndEdit(this@MainActivity)

            val view = LayoutInflater.from(this).inflate(R.layout.camera_filter_more_layout, null)
            bottomSheetDialogForCamera = BottomSheetDialog(this, R.style.BottomSheetDialogForCameraFilterMoreLayout)

            val mBtncloseFilterList = view.findViewById<View>(com.rd.veuisdk.R.id.btncloseFilterList) as ImageView
            mBtncloseFilterList.setOnClickListener { onFilterListCtrlClick() }

            mRlFilterList = view.findViewById<View>(com.rd.veuisdk.R.id.rlFilterList) as RelativeLayout
            mRecyclerViewFilter = view.findViewById<View>(com.rd.veuisdk.R.id.recyclerViewFilter) as RecyclerView
            camare_filter_s = view.findViewById<View>(R.id.camare_filter_s) as RadioGroup
            camare_filter_layout = view.findViewById<View>(R.id.camare_filter_layout) as com.rd.lib.ui.RotateRelativeLayout
            fuLayout_parent = view.findViewById<View>(R.id.fuLayout_parent) as LinearLayout
            filter_parent_layout = view.findViewById<View>(R.id.filter_parent_layout) as LinearLayout
            fuLayout = view.findViewById<View>(R.id.fuLayout) as LinearLayout

            bottomSheetDialogForCamera.setOnShowListener {
                MainCameraFragment.bShowFitlerListLayout = true
            }
            bottomSheetDialogForCamera.setOnDismissListener {
                MainCameraFragment.bShowFitlerListLayout = false
            }

            bottomSheetDialogForCamera.setContentView(view)
        }
    }

    @SuppressLint("WrongConstant")
    fun onFilterListCtrlClick() {
        if (null != MainCameraFragment.faceUnityHandler) {
            MainCameraFragment.faceUnityHandler.This(MainCameraFragment.tempOrientation)
        }

        if (MainCameraFragment.bShowFitlerListLayout) {
            bottomSheetDialogForCamera.dismiss()
        } else {
            bottomSheetDialogForCamera.show()
        }
        MainCameraFragment.onOrientationFilter()

        /*if (null != MainCameraFragment.faceUnityHandler) {
            MainCameraFragment.faceUnityHandler.This(MainCameraFragment.tempOrientation)
        }

        val var2 = this.mRlFilterList.layoutParams
        if (var2.height == 0) {
            if (!MainCameraFragment.mBtnBottomLeft.isEnabled) {
                return
            }

            var2.height = -2
            this.mRlFilterList.layoutParams = var2
            MainCameraFragment.bShowFitlerListLayout = true

            uRelativeLayoutCameraFilters.isClickable = true
            uRelativeLayoutCameraFilters.setOnClickListener {
                if (MainCameraFragment.bShowFitlerListLayout) {
                    onFilterListCtrlClick()
                }
            }
        } else {
            MainCameraFragment.bShowFitlerListLayout = false

            uRelativeLayoutCameraFilters.setOnClickListener(null)
            uRelativeLayoutCameraFilters.isClickable = false
        }

        val var1: TranslateAnimation?
        if (!MainCameraFragment.bShowFitlerListLayout) {
            var1 = TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, 1.0f)
        } else {
            var1 = TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.0f, 1, 0.0f)
        }

        var1.setAnimationListener(object : Animation.AnimationListener {
            override fun onAnimationStart(var1: Animation) {
                if (MainCameraFragment.bShowFitlerListLayout) {
                    MainCameraFragment.mCameraEffectHandler.This(MainCameraFragment.faceUnityHandler.This())
                }

            }

            override fun onAnimationRepeat(var1: Animation) {}

            override fun onAnimationEnd(var1: Animation) {
                if (!MainCameraFragment.bShowFitlerListLayout) {
                    var2.height = 0
                    mRlFilterList.layoutParams = var2
                }

            }
        })
        var1.duration = 300L
        this.mRlFilterList.clearAnimation()
        var1.isFillEnabled = true
        var1.fillAfter = true
        this.mRlFilterList.startAnimation(var1)

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            if (!MainCameraFragment.bShowFitlerListLayout) {
                window.navigationBarColor = this.resources.getColor(R.color.colorNavigationBar)
            } else {
                window.navigationBarColor = this.resources.getColor(R.color.edit_menu_bg)
            }
        }

        MainCameraFragment.onOrientationFilter()*/
    }

    @SuppressLint("ClickableViewAccessibility")
    private fun setCustomBottomNavigation() {
        selectedView = null

        updateConstraints(R.layout.layout_custom_navigation_home)

        Jzvd.releaseAllVideos()
        viewPager.currentItem = 2

        val uImgNavigationDownload = findViewById<ConstraintLayout>(R.id.uImgNavigationChgDownload1)
        uImgNavigationDownload.setOnClickListener {
            if (selectedView !== uImgNavigationDownload) {
                updateConstraints(R.layout.layout_custom_navigation_chat)

                Jzvd.releaseAllVideos()
                viewPager.currentItem = 0

                selectedView = uImgNavigationDownload
            } else {
                toDefault()
            }
        }

        val uImgNavigationHome = findViewById<ConstraintLayout>(R.id.uImgNavigationChgHome1)
        uImgNavigationHome.setOnClickListener {
            if (selectedView !== uImgNavigationHome) {
                updateConstraints(R.layout.layout_custom_navigation_download)

                Jzvd.releaseAllVideos()
                viewPager.currentItem = 1

                selectedView = uImgNavigationHome
            } else {
                toDefault()
            }
        }

        val uImgNavigationCamera = findViewById<ConstraintLayout>(R.id.uImgNavigationChgCamera1)
        uImgNavigationCamera.setOnClickListener {
            if (selectedView !== uImgNavigationCamera) {
                updateConstraints(R.layout.layout_custom_navigation_home)

                Jzvd.releaseAllVideos()
                viewPager.currentItem = 2

                selectedView = uImgNavigationCamera
            } else {
                toDefault()
            }
        }

        val uImgNavigationTileGallery = findViewById<ConstraintLayout>(R.id.uImgNavigationChgTileGallery1)
        uImgNavigationTileGallery.setOnTouchListener(object : View.OnTouchListener {
            private val gestureDetector = GestureDetector(MainActivity.ourContext, object : GestureDetector.SimpleOnGestureListener() {
                override fun onDoubleTap(e: MotionEvent): Boolean {
                    Handler().post {
                        uImgNavigationChgTileGallery.startAnimation(AnimationUtils.loadAnimation(this@MainActivity, R.anim.anim_for_all_click))
                        GalleryFragmentScrollCallBacks.onScrollListener.onScroll(0, true, true, false, "No Message..!")
                    }
                    return super.onDoubleTap(e)
                }
            })

            override fun onTouch(v: View, event: MotionEvent): Boolean {
                if (selectedView !== uImgNavigationTileGallery) {
                    updateConstraints(R.layout.layout_custom_navigation_tile_gallery)

                    Jzvd.releaseAllVideos()
                    viewPager.currentItem = 3

                    selectedView = uImgNavigationTileGallery
                } else {
                    toDefault()
                }
                gestureDetector.onTouchEvent(event)
                return true
            }
        })

        /*uImgNavigationTileGallery.setOnTouchListener(object : OnTouchMultipleTapListener() {
            override fun onMultipleTapEvent(e: MotionEvent, numberOfTaps: Int) {
                if(numberOfTaps==1){
                    if (selectedView !== uImgNavigationTileGallery) {
                        updateConstraints(R.layout.layout_custom_navigation_tile_gallery)

                        Jzvd.releaseAllVideos()
                        viewPager.currentItem = 3

                        selectedView = uImgNavigationTileGallery
                    } else {
                        toDefault()
                    }
                }else if(numberOfTaps==2){
                    Handler().post {
                        uImgNavigationChgTileGallery.startAnimation(AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.anim_for_all_click))
                        GalleryFragmentScrollCallBacks.onScrollListener.onScroll(0, true, true, false, "No Message..!")
                    }
                }else if(numberOfTaps==3){
                    Toast.makeText(MainActivity.ourContext,"Heello",Toast.LENGTH_LONG).show()
                }
            }
        })*/

        /*uImgNavigationTileGallery.setOnClickListener {
            if (selectedView !== uImgNavigationTileGallery) {
                updateConstraints(R.layout.layout_custom_navigation_tile_gallery)

                Jzvd.releaseAllVideos()
                viewPager.currentItem = 3

                selectedView = uImgNavigationTileGallery
            } else {
                toDefault()
            }
        }*/

        ActivateAllBottomNavigationItems()
    }

    fun updateConstraintsFromFragment() {
        if (!AppRegister.isARMV8()) {
            if (!Permissions().checkCameraAllPermission(this@MainActivity)) {
                uImgNavigationChgCamera.postDelayed(Runnable {
                    uImgNavigationChgCamera.visibility = ImageView.VISIBLE
                }, 100)
            } else {
                uImgNavigationChgCamera.visibility = ImageView.GONE
            }
        }
    }

    private fun updateConstraints(id: Int) {
        val uImgNavigationChgCamera = findViewById<ImageView>(R.id.uImgNavigationChgCamera)

        uRootNavigationDarkNess = findViewById<RelativeLayout>(R.id.rootNavigationDarkNess)
        uRootLayout = findViewById<ConstraintLayout>(R.id.rootNavigation)
        val newConstraintSet = ConstraintSet()
        newConstraintSet.clone(this, id)
        newConstraintSet.applyTo(uRootLayout)
        val transition = ChangeBounds()
        transition.interpolator = OvershootInterpolator()
        TransitionManager.beginDelayedTransition(uRootLayout, transition)

        if (R.layout.layout_custom_navigation_home == id) {
            updateConstraintsFromFragment()
        } else {
            uImgNavigationChgCamera.visibility = ImageView.VISIBLE
        }
    }

    private fun toDefault() {

    }

    private fun setRecyclerNavigation() {
        mNavigationAdapter = NavigationAdapter.getInstance(getAdapterModel(), this@MainActivity)

        mRecyclerNavigation.setHasFixedSize(true)

        val mLayoutManager = androidx.recyclerview.widget.LinearLayoutManager(this)
        //mLayoutManager.orientation = androidx.recyclerview.widget.LinearLayoutManager.VERTICAL
        mLayoutManager.orientation = RecyclerView.VERTICAL

        mRecyclerNavigation.layoutManager = mLayoutManager
        mRecyclerNavigation.adapter = mNavigationAdapter
        mNavigationAdapter.notifyDataSetChanged()
    }

    private lateinit var appNavigation: ArrayList<AppNavigation>

    private fun getAdapterModel(): ArrayList<AppNavigation>? {
        appNavigation = ArrayList<AppNavigation>()
        appNavigation.add(AppNavigation("Header", "imageUrl", "", 1, AppConfig.navigation_type_header))
        appNavigation.add(AppNavigation("Home", "https://firebasestorage.googleapis.com/v0/b/bestwishes-e2021.appspot.com/o/upload%2FIcons%2Fimg_home_drawer.jpg?alt=media&token=0ed81397-0668-43e1-ad22-4f902d29e64d", AppConfig.navigation_media_mime_type_jpg, AppConfig.navigation_home, AppConfig.navigation_type_main_content))
        appNavigation.add(AppNavigation("Ask me!", "https://firebasestorage.googleapis.com/v0/b/bestwishes-e2021.appspot.com/o/upload%2FIcons%2Fimg_assistant_drawer.gif?alt=media&token=0ed81397-0668-43e1-ad22-4f902d29e64d", AppConfig.navigation_media_mime_type_gif, AppConfig.navigation_assistant, AppConfig.navigation_type_main_content))
        appNavigation.add(AppNavigation("Full screen status", "https://firebasestorage.googleapis.com/v0/b/bestwishes-e2021.appspot.com/o/upload%2FIcons%2Fimg_full_screen_status_drawer.jpg?alt=media&token=0ed81397-0668-43e1-ad22-4f902d29e64d", AppConfig.navigation_media_mime_type_jpg, AppConfig.navigation_gallery_walls, AppConfig.navigation_type_main_content))
        appNavigation.add(AppNavigation("Trending", "https://firebasestorage.googleapis.com/v0/b/bestwishes-e2021.appspot.com/o/upload%2FIcons%2Fimg_trending_drawer.jpg?alt=media&token=0ed81397-0668-43e1-ad22-4f902d29e64d", AppConfig.navigation_media_mime_type_jpg, AppConfig.navigation_trending, AppConfig.navigation_type_main_content))
        appNavigation.add(AppNavigation("My Download", "https://firebasestorage.googleapis.com/v0/b/bestwishes-e2021.appspot.com/o/upload%2FIcons%2Fimg_downloaded_drawer.jpg?alt=media&token=0ed81397-0668-43e1-ad22-4f902d29e64d", AppConfig.navigation_media_mime_type_jpg, AppConfig.navigation_downloaded, AppConfig.navigation_type_main_content))
        appNavigation.add(AppNavigation("Send feedback!", "https://firebasestorage.googleapis.com/v0/b/bestwishes-e2021.appspot.com/o/upload%2FIcons%2Fimg_send_feedback_drawer.jpg?alt=media&token=0ed81397-0668-43e1-ad22-4f902d29e64d", AppConfig.navigation_media_mime_type_jpg, AppConfig.navigation_contact_us, AppConfig.navigation_type_main_content))
//        appNavigation.add(AppNavigation("Send feedbac1!", "https://firebasestorage.googleapis.com/v0/b/bestwishes-e2021.appspot.com/o/upload%2FIcons%2Fimg_send_feedback_drawer.jpg?alt=media&token=0ed81397-0668-43e1-ad22-4f902d29e64d", AppConfig.navigation_media_mime_type_jpg, AppConfig.navigation_contact_us, AppConfig.navigation_type_main_content))
//        appNavigation.add(AppNavigation("About us", "imageUrl", "", AppConfig.navigation_about_us, AppConfig.navigation_type_main_content))
//        appNavigation.add(AppNavigation("My Download", "https://firebasestorage.googleapis.com/v0/b/bestwishes-e2021.appspot.com/o/upload%2FIcons%2Fimg_downloaded_drawer.jpg?alt=media&token=0ed81397-0668-43e1-ad22-4f902d29e64d", AppConfig.navigation_media_mime_type_jpg, AppConfig.navigation_trending, AppConfig.navigation_type_main_content))
        appNavigation.add(AppNavigation("Rate this app", "https://firebasestorage.googleapis.com/v0/b/bestwishes-e2021.appspot.com/o/upload%2FIcons%2Fimg_rate_this_app_drawer.jpg?alt=media&token=0ed81397-0668-43e1-ad22-4f902d29e64d", AppConfig.navigation_media_mime_type_jpg, AppConfig.navigation_rate_us, AppConfig.navigation_type_main_content))
//        appNavigation.add(AppNavigation("Logout", "imageUrl", "", AppConfig.navigation_logout, AppConfig.navigation_type_main_content))
        appNavigation.add(AppNavigation("Divider", "imageUrl", "", 1, AppConfig.navigation_type_divider))
        appNavigation.add(AppNavigation("Sharing is caring!", "https://firebasestorage.googleapis.com/v0/b/bestwishes-e2021.appspot.com/o/upload%2FIcons%2Fimg_sharing_is_caring_drawer.jpg?alt=media&token=0ed81397-0668-43e1-ad22-4f902d29e64d", AppConfig.navigation_media_mime_type_jpg, AppConfig.navigation_share, AppConfig.navigation_type_small_main_content))
        appNavigation.add(AppNavigation("titleName", "imageUrl", "", 1, AppConfig.navigation_type_footer))
        return appNavigation
    }

    override fun onBackPressed() {
        customBackPress()
    }

    override fun onStop() {
        super.onStop()
        Jzvd.backPress()
    }

    private val hashTag: String? = MainActivity::class.java.simpleName

    override fun onPause() {
        super.onPause()
        Jzvd.goOnPlayOnPause()
    }

    override fun onStart() {
        super.onStart()
        ourContext = this@MainActivity

        registerReceiver()

        if (Build.VERSION.SDK_INT == 19) {
            try {
                ProviderInstaller.installIfNeeded(this@MainActivity)
            } catch (ex: Exception) {
                Log.d(hashTag, ex.message + " and " + ex.toString())
            }
        }

        Jzvd.FULLSCREEN_ORIENTATION = ActivityInfo.SCREEN_ORIENTATION_SENSOR
        Jzvd.NORMAL_ORIENTATION = ActivityInfo.SCREEN_ORIENTATION_PORTRAIT

        Jzvd.releaseAllVideos()
        Jzvd.goOnPlayOnPause()

        subscribeToTopic()

//        InterstitialAds.getInstance(this@MainActivity)

        StoreVideoToLocalCallBacks.setOnStoreVideoToLocalCallBacksListener { download -> DataProvider.getInstance().addToDatabaseNewDownload(download) }
    }

    override fun onResume() {
        super.onResume()
        ourContext = this@MainActivity
    }

    override fun onRestart() {
        super.onRestart()
        ourContext = this@MainActivity
    }

    private fun registerReceiver() {
        val bManager = LocalBroadcastManager.getInstance(this)
        val intentFilter = IntentFilter()
        intentFilter.addAction(AppConfig.post_board_download_action_intent)
        bManager.registerReceiver(object : BroadcastReceiver() {
            override fun onReceive(context: Context?, intent: Intent?) {
                if (intent!!.action == AppConfig.post_board_download_action_intent) {
                    val downloadComplete = intent.getBooleanExtra("downloadComplete", false)
                    if (downloadComplete) {
                        Toast.makeText(applicationContext, "File download completed", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }, intentFilter)
    }

    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>, grantResults: IntArray) {
        if (requestCode == AppConfig.request_Permission_read_external_storage) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                //                    mayRequestLocation();
            } else {
                Permissions().RequestReadExternalStorage()
            }
            return
        } else if (requestCode == AppConfig.request_Permission_camera_camera_and_all) {
//            if (Permissions().checkCameraAllPermission(this@MainActivity)) {
//                this@MainActivity.recreate()
            for (fragment in supportFragmentManager.fragments) {
                fragment.onRequestPermissionsResult(requestCode, permissions, intArrayOf())
            }
            /*if (!AppRegister.isARMV8()) {
                if (Permissions().checkCameraAllPermission(this@MainActivity)) {
                    googlePlusFragmentPageAdapter.notifyDataSetChanged()
                    updateConstraintsFromFragment()
                }
            } else {
                googlePlusFragmentPageAdapter.notifyDataSetChanged()
            }*/
//            }
            return
        } else if (requestCode == AppConfig.request_Permission_storage_for_best_wishes) {
            for (fragment in supportFragmentManager.fragments) {
                fragment.onRequestPermissionsResult(requestCode, permissions, intArrayOf())
            }
        } else {
            super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        }
    }

    /*override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>, grantResults: IntArray) {
        when (requestCode) {
            AppConfig.request_Permission_read_external_storage -> {
                if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                    //                    mayRequestLocation();
                } else {
                    Toast.makeText(MainActivity.ourContext, "Hello", Toast.LENGTH_LONG).show()

                    Permissions().RequestReadExternalStorage()
                }
                return
            }
            else -> super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        }
    }*/

    fun customBackPress() {
        if ((System.currentTimeMillis() - Jzvd.CLICK_QUIT_FULLSCREEN_TIME) < Jzvd.FULL_SCREEN_NORMAL_DELAY) {
            return
        }
        if (JzvdMgr.getSecondFloor() != null) {
            Jzvd.CLICK_QUIT_FULLSCREEN_TIME = System.currentTimeMillis()
            if (JzvdMgr.getFirstFloor().jzDataSource.containsTheUrl(JZMediaManager.getDataSource().currentUrl)) {
                val jzvd = JzvdMgr.getSecondFloor()
                jzvd.onEvent(if (jzvd.currentScreen == JzvdStd.SCREEN_WINDOW_FULLSCREEN)
                    JZUserAction.ON_QUIT_FULLSCREEN
                else
                    JZUserAction.ON_QUIT_TINYSCREEN)
                JzvdMgr.getFirstFloor().playOnThisJzvd()
            } else {
                Jzvd.quitFullscreenOrTinyWindow()
            }
        } else if (JzvdMgr.getFirstFloor() != null && (JzvdMgr.getFirstFloor().currentScreen == Jzvd.SCREEN_WINDOW_FULLSCREEN || JzvdMgr.getFirstFloor().currentScreen == Jzvd.SCREEN_WINDOW_TINY)) {
            Jzvd.CLICK_QUIT_FULLSCREEN_TIME = System.currentTimeMillis()
            Jzvd.quitFullscreenOrTinyWindow()
        } else {
            Jzvd.goOnPlayOnPause()
            if (Jzvd.backPress()) {
                return
            }

            if (onRecordingVideo) {
                return
            } else if (MainCameraFragment.bShowFitlerListLayout) {
                onFilterListCtrlClick()
                return

            } else if (selectedView !== uImgNavigationChgCamera) {
                updateConstraints(R.layout.layout_custom_navigation_download)

                Jzvd.goOnPlayOnPause()
                viewPager.currentItem = 1

                selectedView = uImgNavigationChgCamera
            } else {
                AlertDialog.Builder(this@MainActivity)
                        .setMessage("Are you sure you want to exit?")
                        .setCancelable(true)
                        .setPositiveButton("Yes") { dialog, id ->
                            dialog.dismiss()
//                            super.onBackPressed()
                            val intent_1 = Intent(Intent.ACTION_MAIN)
                            intent_1.addCategory(Intent.CATEGORY_HOME)
                            intent_1.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                            intent_1.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                            startActivity(intent_1)
//                            System.exit(0)
                        }
                        .setNegativeButton("No", null)
                        .show()
            }
        }
    }

    fun customBackPressForAssistantFragment() {
        if (viewPager.currentItem == 0) {
            updateConstraints(R.layout.layout_custom_navigation_download)

        } else if (viewPager.currentItem == 1) {
            updateConstraints(R.layout.layout_custom_navigation_home)

        } else if (viewPager.currentItem == 2) {
            updateConstraints(R.layout.layout_custom_navigation_tile_gallery)
        }
        customBackPress()
    }

    private fun subscribeToTopic() {
        FirebaseMessaging.getInstance().isAutoInitEnabled = true

        FirebaseMessaging.getInstance().subscribeToTopic("updates")
                .addOnCompleteListener { task ->
                    if (!task.isSuccessful) {
                        Log.d("Hidden", "Error into subscribeToTopic")
                    } else {
                        Log.d("Hidden", "Done!! into subscribeToTopic")
                    }
                }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        if (requestCode == AppConfig.RC_SIGN_IN_GOOGLE) {
            try {
                val task = GoogleSignIn.getSignedInAccountFromIntent(data)
                val account = task.getResult(ApiException::class.java)
                firebaseAuthWithGoogle(account!!)
            } catch (e: ApiException) {
                Log.w(hashTag, "Google sign in failed", e)
                setDataOnDatabase("GloAkz developer", "developer.glokz@gmail.com", "9921880475", "asdasdasd_asdasd_11asd1_dasd", "sdasfasf_asd", "sasfsfsdfdfsd111sda", "", Date().toString(), 1)
            }
        } else if (requestCode == 1001 && resultCode == Activity.RESULT_OK) {
            for (fragment in supportFragmentManager.fragments) {
                fragment.onActivityResult(requestCode, resultCode, data)
            }
        } else if (resultCode == com.snappily.configs.AppConfig.back_press_of_video_edit_activity) {
            for (fragment in supportFragmentManager.fragments) {
                fragment.onActivityResult(requestCode, resultCode, data)
            }
        } else if (resultCode == com.snappily.configs.AppConfig.back_press_of_video_player_activity) {
            for (fragment in supportFragmentManager.fragments) {
                fragment.onActivityResult(requestCode, resultCode, data)
            }
        }/*else if (resultCode == 1010) {
            StartVideoEditor().startSelectMediaAndEdit(this@MainActivity, viewPager);
        } else if (resultCode == Activity.RESULT_OK && null != data) {

            Log.d("Hidden", " and "+requestCode )
            Log.d("Hidden", " and " + resultCode + " and " + data.toString())
            Log.d("Hidden", " and " + data.toString())

            val mediaPath = data.getStringExtra(SdkEntry.EDIT_RESULT)
            if (mediaPath != null) {
                val destinationFile = FileUtils().getRealPathOfFile(AppConfig.post_board_download_action_my_creation, File(mediaPath).name + "", this)

                if (FileUtils().copyFileFromSourceToDestination(this@MainActivity,File(mediaPath), destinationFile, true)) {
                    SDKUtils.onVideoExport(this@MainActivity, destinationFile.toString())
                    SDKUtils.onPlayVideo(this@MainActivity, destinationFile.toString())
                } else {
                    Log.d("Hidden", "Error 1")
                }
            } else {
                Log.d("Hidden", "Error 2")
            }
        } */ else {
            super.onActivityResult(requestCode, resultCode, data)
        }
    }

    private fun firebaseAuthWithGoogle(googleSignInAccount: GoogleSignInAccount) {
        val mAuth = FirebaseAuth.getInstance()
        val credential = GoogleAuthProvider.getCredential(googleSignInAccount.idToken, null)
        mAuth.signInWithCredential(credential)
                .addOnCompleteListener(this) { task ->
                    if (task.isSuccessful) {
                        Log.d("Hidden", "signInWithCredential:success")
                        val account = mAuth.currentUser
                        FirebaseInstanceId.getInstance().instanceId.addOnCompleteListener { taskInstanceIdResult ->
                            if (taskInstanceIdResult.isSuccessful) {
                                setDataOnDatabase(account!!.displayName!! + "", account.email!! + "", account.phoneNumber!! + "", taskInstanceIdResult.result!!.token + "", taskInstanceIdResult.result!!.id + "", account.uid + "", account.photoUrl!!.toString() + "", Date().toString() + "", 1)
                            } else {
                                setDataOnDatabase(account!!.displayName!! + "", account.email!! + "", account.phoneNumber!! + "", taskInstanceIdResult.result!!.token + "", taskInstanceIdResult.result!!.id + "", account.uid + "", account.photoUrl!!.toString() + "", Date().toString() + "", 1)
                            }
                        }

                    } else {
                        Log.w("Hidden", "signInWithCredential:failure", task.exception)
                    }
                }
    }

    private fun setDataOnDatabase(display_name: String, email_id: String, phone_number: String, firebase_token_id: String, firebase_instance_id: String, user_uid: String, photo_url: String, timestamp: String, status: Int) {
        val appUserResult = AppUser.Result()
        appUserResult.display_name = display_name
        appUserResult.email_id = email_id
        appUserResult.phone_number = phone_number
        appUserResult.firebase_token_id = firebase_token_id
        appUserResult.firebase_instance_id = firebase_instance_id
        appUserResult.user_uid = user_uid
        appUserResult.photo_url = photo_url
        appUserResult.timestamp = timestamp
        appUserResult.status = status

        RetrofitConnection(com.snappily.configs.ApiConfig.api_server_remote_url).userCreateOrUpdate(appUserResult).enqueue(object : Callback<AppUser.Result> {
            @SuppressLint("StaticFieldLeak")
            override fun onResponse(call: Call<AppUser.Result>, response: Response<AppUser.Result>) {
                object : Thread() {
                    override fun run() {
                        if (response.isSuccessful) {
                            SessionManager.getInstance(GalleryWishesFullScreenOnlyVideoActivity.ourContext).createLoginSession(0, appUserResult.display_name, appUserResult.phone_number, appUserResult.email_id, appUserResult.user_uid, appUserResult.photo_url)
                            MainActivity.ourContext.dialog.dismiss()
                            Log.d("Hidden", "Save Data successfully")
                        }
                    }
                }.start()
            }

            override fun onFailure(call: Call<AppUser.Result>, t: Throwable) {
                Log.d("Hidden", t.message + "and " + t.toString() + " and " + call.toString())
            }
        })
    }

    fun ActivateAllBottomNavigationItems() {
        onRecordingVideo = false

        uRootLayout.visibility = ConstraintLayout.VISIBLE
        uRootNavigationDarkNess.visibility = RelativeLayout.VISIBLE
    }

    fun DeactivateAllBottomNavigationItems() {
        onRecordingVideo = true

        uRootLayout.visibility = ConstraintLayout.GONE
        uRootNavigationDarkNess.visibility = RelativeLayout.GONE
    }
}

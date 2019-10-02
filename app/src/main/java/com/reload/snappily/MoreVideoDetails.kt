package com.reload.snappily

import android.annotation.SuppressLint
import android.content.pm.ActivityInfo
import android.os.Build
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.view.View
import android.view.animation.AnimationUtils
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.videoplayer.*
import com.bumptech.glide.Glide
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.reload.snappily.adapters.MoreVideoDetailsAdapter
import com.reload.snappily.configs.AppConfig
import com.reload.snappily.libs.AdvTextView
import com.reload.snappily.libs.OnTapListener
import com.reload.snappily.services.FileShareWithinNativeDialogBox
import com.reload.snappily.services.Permissions
import com.sackcentury.shinebuttonlib.ShineButton

class MoreVideoDetails : AppCompatActivity() {

    private lateinit var mReviewMoreVideoDetails: RecyclerView

    private lateinit var moreVideoDetailsAdapter: MoreVideoDetailsAdapter

    private var mFullNewStateForAllVideoPlayer: Int = RecyclerView.SCROLL_STATE_SETTLING

    private lateinit var mJzvdStdPostVideoPlayer: JzvdStd

    companion object {
        @SuppressLint("StaticFieldLeak")
        lateinit var ourContext: MoreVideoDetails
    }

    private lateinit var mTxtPostLikes: TextView

    private lateinit var mImgPostComments: ImageView

    private lateinit var mTxtPostComments: TextView

    private lateinit var mImgPostShares: ImageView

    private lateinit var mTxtPostShares: TextView

    private lateinit var mTxtPostMessage: AdvTextView

    private lateinit var mImgPostLike: ShineButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.fragment_more_video_details)

        ourContext = this@MoreVideoDetails

        moreVideoDetailsAdapter = MoreVideoDetailsAdapter.getInstance(MainActivity.ourContext, "justName")

        if (moreVideoDetailsAdapter.appPosts.size == 0) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                finishAfterTransition()
            } else {
                finish()
            }
        } else {

            Jzvd.FULLSCREEN_ORIENTATION = ActivityInfo.SCREEN_ORIENTATION_SENSOR
            Jzvd.NORMAL_ORIENTATION = ActivityInfo.SCREEN_ORIENTATION_PORTRAIT

            mReviewMoreVideoDetails = findViewById<androidx.recyclerview.widget.RecyclerView>(R.id.uReviewMoreVideoDetails)

            mJzvdStdPostVideoPlayer = findViewById<JzvdStd>(R.id.uJzvdStdPostVideoPlayer)

            mReviewMoreVideoDetails.setHasFixedSize(true)
            mReviewMoreVideoDetails.layoutManager = androidx.recyclerview.widget.LinearLayoutManager(MainActivity.ourContext)

            mReviewMoreVideoDetails.adapter = moreVideoDetailsAdapter
            moreVideoDetailsAdapter.notifyDataSetChanged()

            /*mReviewMoreVideoDetails.addOnScrollListener(object : RecyclerView.OnScrollListener() {
                override fun onScrollStateChanged(recyclerView: RecyclerView, newState: Int) {
                    mFullNewStateForAllVideoPlayer = if (newState == RecyclerView.SCROLL_STATE_IDLE) {
                        RecyclerView.SCROLL_STATE_IDLE
                    } else {
                        RecyclerView.SCROLL_STATE_SETTLING
                    }
                }
            })

            mReviewMoreVideoDetails.addOnChildAttachStateChangeListener(object : RecyclerView.OnChildAttachStateChangeListener {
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
            })*/

            mTxtPostLikes = findViewById<TextView>(R.id.uTxtPostLikes)
            mImgPostLike = findViewById<ShineButton>(R.id.uImgPostLike)

            mImgPostComments = findViewById<ImageView>(R.id.uImgPostComments)
            mTxtPostComments = findViewById<TextView>(R.id.uTxtPostComments)

            mImgPostShares = findViewById<ImageView>(R.id.uImgPostShares)
            mTxtPostShares = findViewById<TextView>(R.id.uTxtPostShares)

            mTxtPostMessage = findViewById<AdvTextView>(R.id.uTxtPostMessage)

            setVideoSetupForMoreDetail(0)
        }
    }

    @SuppressLint("SetTextI18n")
    fun setVideoSetupForMoreDetail(position: Int) {
        Jzvd.releaseAllVideos()
        Jzvd.goOnPlayOnPause()

        moreVideoDetailsAdapter.notifyDataSetChanged()

        mTxtPostLikes.text = "" + moreVideoDetailsAdapter.appPosts[position].count_likes

        mTxtPostComments.text = "0"

        mTxtPostShares.text = "" + moreVideoDetailsAdapter.appPosts[position].count_shares

        mTxtPostMessage.setText(moreVideoDetailsAdapter.appPosts[position].message)

        mJzvdStdPostVideoPlayer.setUp(moreVideoDetailsAdapter.appPosts[position].media_url, "", Jzvd.SCREEN_WINDOW_NORMAL)

        mJzvdStdPostVideoPlayer.thumbImageView.scaleType = ImageView.ScaleType.FIT_XY

        Glide.with(MainActivity.ourContext)
                .load(moreVideoDetailsAdapter.appPosts[position].media_thumbnail_url)
                .into(mJzvdStdPostVideoPlayer.thumbImageView)

        mImgPostLike.setOnCheckStateChangeListener(ShineButton.OnCheckedChangeListener { _, checked ->
            if (!checked) {
                moreVideoDetailsAdapter.appPosts[position].is_liked = false
                moreVideoDetailsAdapter.appPosts[position].count_likes = moreVideoDetailsAdapter.appPosts[position].count_likes - 1
                moreVideoDetailsAdapter.notifyDataSetChanged()

                mTxtPostLikes.text = "" + moreVideoDetailsAdapter.appPosts[position].count_likes

            } else {
                moreVideoDetailsAdapter.appPosts[position].is_liked = true
                moreVideoDetailsAdapter.appPosts[position].count_likes = moreVideoDetailsAdapter.appPosts[position].count_likes + 1
                moreVideoDetailsAdapter.notifyDataSetChanged()

                mTxtPostLikes.text = "" + moreVideoDetailsAdapter.appPosts[position].count_likes

                if (!moreVideoDetailsAdapter.appPosts[position].is_like_updated) {
                    FirebaseDatabase.getInstance().reference.child("BestWishes").child(moreVideoDetailsAdapter.appPosts[position].reference_key).child("count_likes").addValueEventListener(object : ValueEventListener {
                        override fun onDataChange(snapshot: DataSnapshot) {
                            if (!moreVideoDetailsAdapter.appPosts[position].is_like_updated) {
                                val value = snapshot.value as Long?
                                FirebaseDatabase.getInstance().reference.child("BestWishes").child(moreVideoDetailsAdapter.appPosts[position].reference_key).child("count_likes").setValue(value!! + 1)
                                moreVideoDetailsAdapter.appPosts[position].is_like_updated = true
                                mTxtPostLikes.text = "" + moreVideoDetailsAdapter.appPosts[position].count_likes
                            }
                        }

                        override fun onCancelled(databaseError: DatabaseError) {}
                    })
                    mTxtPostLikes.text = "" + moreVideoDetailsAdapter.appPosts[position].count_likes
                }
            }
        })

        mImgPostShares.setOnClickListener(object : OnTapListener() {
            override fun onTapClick(v: View) {
                v.startAnimation(AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.anim_for_all_click))

                if (Permissions().RequestReadExternalStorage()) {
                    mTxtPostShares.text = "" + moreVideoDetailsAdapter.appPosts[position].count_shares

                    FileShareWithinNativeDialogBox().InitRetrofitForDownloadingAndAfterShareTheFile(AppConfig.post_board_download_action_image, moreVideoDetailsAdapter.appPosts[position].media_base_url, moreVideoDetailsAdapter.appPosts[position].media_short_url, moreVideoDetailsAdapter.appPosts[position].media_mime_type, moreVideoDetailsAdapter.appPosts[position].message, MainActivity.ourContext)

                    if (!moreVideoDetailsAdapter.appPosts[position].is_share_updated) {
                        FirebaseDatabase.getInstance().reference.child("BestWishes").child(moreVideoDetailsAdapter.appPosts[position].reference_key).child("count_shares").addValueEventListener(object : ValueEventListener {
                            override fun onDataChange(snapshot: DataSnapshot) {
                                if (!moreVideoDetailsAdapter.appPosts[position].is_share_updated) {

                                    moreVideoDetailsAdapter.appPosts[position].count_shares = moreVideoDetailsAdapter.appPosts[position].count_shares + 1
                                    moreVideoDetailsAdapter.notifyDataSetChanged()

                                    val value = snapshot.value as Long?
                                    FirebaseDatabase.getInstance().reference.child("BestWishes").child(moreVideoDetailsAdapter.appPosts[position].reference_key).child("count_shares").setValue(value!! + 1)
                                    moreVideoDetailsAdapter.appPosts[position].is_share_updated = true

                                    mTxtPostShares.text = "" + moreVideoDetailsAdapter.appPosts[position].count_shares

                                }
                            }

                            override fun onCancelled(databaseError: DatabaseError) {}
                        })
                        //                    appPost.is_share_updated = true;
                    }

                }
                mTxtPostShares.text = "" + moreVideoDetailsAdapter.appPosts[position].count_shares
            }
        })

        moreVideoDetailsAdapter.notifyDataSetChanged()
    }

    override fun onBackPressed() {
        customBackPress()
    }

    private fun customBackPress() {
        Log.i(Jzvd.TAG, "backPress");
        if ((System.currentTimeMillis() - Jzvd.CLICK_QUIT_FULLSCREEN_TIME) < Jzvd.FULL_SCREEN_NORMAL_DELAY) {
            return;
        }
        if (JzvdMgr.getSecondFloor() != null) {
            Jzvd.CLICK_QUIT_FULLSCREEN_TIME = System.currentTimeMillis();
            if (JzvdMgr.getFirstFloor().jzDataSource.containsTheUrl(JZMediaManager.getDataSource().currentUrl)) {
                val jzvd = JzvdMgr.getSecondFloor()
                jzvd.onEvent(if (jzvd.currentScreen == JzvdStd.SCREEN_WINDOW_FULLSCREEN)
                    JZUserAction.ON_QUIT_FULLSCREEN
                else
                    JZUserAction.ON_QUIT_TINYSCREEN)
                JzvdMgr.getFirstFloor().playOnThisJzvd()
            } else {
                Jzvd.quitFullscreenOrTinyWindow();
            }
        } else if (JzvdMgr.getFirstFloor() != null && (JzvdMgr.getFirstFloor().currentScreen == Jzvd.SCREEN_WINDOW_FULLSCREEN || JzvdMgr.getFirstFloor().currentScreen == Jzvd.SCREEN_WINDOW_TINY)) {
            Jzvd.CLICK_QUIT_FULLSCREEN_TIME = System.currentTimeMillis();
            Jzvd.quitFullscreenOrTinyWindow();
        } else {
            Jzvd.goOnPlayOnPause();
            if (Jzvd.backPress()) {
                return;
            }
            super.onBackPressed();
        }
    }
}

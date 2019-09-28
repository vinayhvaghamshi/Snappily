package com.reload.snappily;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.VideoView;

import com.dingmouren.layoutmanagergroup.viewpager.OnViewPagerListener;
import com.dingmouren.layoutmanagergroup.viewpager.ViewPagerLayoutManager;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.GoogleAuthProvider;
import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.iid.InstanceIdResult;
import com.reload.snappily.adapters.GalleryWishesFullScreenOnlyVideoAdapter;
import com.reload.snappily.configs.ApiConfig;
import com.reload.snappily.configs.AppConfig;
import com.reload.snappily.connections.RetrofitConnection;
import com.reload.snappily.libs.AdvTextView;
import com.reload.snappily.libs.OnTapListener;
import com.reload.snappily.models.AppUser;
import com.reload.snappily.session.SessionManager;
import com.snappily.utils.DateUtils;

import org.jetbrains.annotations.NotNull;

import java.util.Date;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class GalleryWishesFullScreenOnlyVideoActivity extends AppCompatActivity {
    public BottomSheetDialog dialog;
    private RecyclerView uRecycleViewGalleryWishesFullScreenOnlyVideo;
    @SuppressLint("StaticFieldLeak")
    public static GalleryWishesFullScreenOnlyVideoActivity ourContext;
    private ViewPagerLayoutManager mLayoutManager;
    private VideoView videoView;
    private RelativeLayout imgPlay;
    boolean isPlaying = true;
    private ProgressBar uProgressBarHorizontalFullScreenVideoView;
    private int onPageSelected = 0;
    private int returnValue;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);

        setContentView(R.layout.activity_gallery_wishes_full_screen_only_video);

        ourContext = GalleryWishesFullScreenOnlyVideoActivity.this;

        uRecycleViewGalleryWishesFullScreenOnlyVideo = (RecyclerView) findViewById(R.id.uRecycleViewGalleryWishesFullScreenOnlyVideo);

        initRecyclerViewAdapter();

        initListener();

        ((ConstraintLayout) findViewById(R.id.uConstraintLayoutBackButtonForGalleryWishesFullScreenOnlyVideo)).setOnClickListener(new OnTapListener() {
            @Override
            public void onTapClick(View v) {
                setBackPressed();
            }
        });

        uProgressBarHorizontalFullScreenVideoView = (ProgressBar) findViewById(R.id.uProgressBarHorizontalFullScreenVideoView);
    }

    private void initRecyclerViewAdapter() {
        GalleryWishesFullScreenOnlyVideoAdapter galleryWishesFullScreenOnlyVideoAdapter = GalleryWishesFullScreenOnlyVideoAdapter.getInstance(GalleryWishesFullScreenOnlyVideoActivity.ourContext, AppConfig.appGalleryWishesFullScreenPosts, "justName");
        uRecycleViewGalleryWishesFullScreenOnlyVideo.setHasFixedSize(true);
        mLayoutManager = new ViewPagerLayoutManager(this, RecyclerView.VERTICAL);
        uRecycleViewGalleryWishesFullScreenOnlyVideo.setLayoutManager(mLayoutManager);
        uRecycleViewGalleryWishesFullScreenOnlyVideo.setAdapter(galleryWishesFullScreenOnlyVideoAdapter);
        galleryWishesFullScreenOnlyVideoAdapter.notifyDataSetChanged();
        uRecycleViewGalleryWishesFullScreenOnlyVideo.setNestedScrollingEnabled(false);
        uRecycleViewGalleryWishesFullScreenOnlyVideo.scrollToPosition(getIntent().getIntExtra("position", 0));
    }

    private void initListener() {
        mLayoutManager.setOnViewPagerListener(new OnViewPagerListener() {
            @Override
            public void onInitComplete() {
                playVideo(0);
            }

            @Override
            public void onPageRelease(boolean isNext, int position) {
                returnValue = position;
                int index = 0;
                if (isNext) {
                    index = 0;
                } else {
                    index = 1;
                }
                releaseVideo(index);
            }

            @Override
            public void onPageSelected(int position, boolean isBottom) {
                returnValue = position;
                playVideo(position);
            }
        });
    }

    private void playVideo(int position) {
        View itemView = uRecycleViewGalleryWishesFullScreenOnlyVideo.getChildAt(0);
        videoView = (VideoView) itemView.findViewById(R.id.video_view);
        imgPlay = (RelativeLayout) itemView.findViewById(R.id.img_play);
        final ImageView uImgFullScreenSingleVideoThumbnail = (ImageView) itemView.findViewById(R.id.uImgFullScreenSingleVideoThumbnail);
        AdvTextView uTxtMusicAlbumName = (AdvTextView) itemView.findViewById(R.id.uTxtMusicAlbumName);

        if (videoView != null) {
            videoView.start();

            uProgressBarHorizontalFullScreenVideoView.setVisibility(ProgressBar.VISIBLE);

            if (videoView.isPlaying()) {
                uProgressBarHorizontalFullScreenVideoView.setVisibility(ProgressBar.GONE);
            }

            videoView.setOnInfoListener(new MediaPlayer.OnInfoListener() {
                @Override
                public boolean onInfo(MediaPlayer mp, int what, int extra) {
                    mp.setLooping(true);
                    uImgFullScreenSingleVideoThumbnail.animate().alpha(0).setDuration(200).start();
                    switch (what) {
                        case MediaPlayer.MEDIA_INFO_VIDEO_RENDERING_START: {
                            uProgressBarHorizontalFullScreenVideoView.setVisibility(ProgressBar.GONE);
                            return true;
                        }
                        case MediaPlayer.MEDIA_INFO_BUFFERING_START: {
                            uProgressBarHorizontalFullScreenVideoView.setVisibility(ProgressBar.VISIBLE);
                            return true;
                        }
                        case MediaPlayer.MEDIA_INFO_BUFFERING_END: {
                            uProgressBarHorizontalFullScreenVideoView.setVisibility(ProgressBar.GONE);
                            return true;
                        }
                        case MediaPlayer.MEDIA_INFO_BAD_INTERLEAVING: {
                            uProgressBarHorizontalFullScreenVideoView.setVisibility(ProgressBar.VISIBLE);
                            return true;
                        }
                        case MediaPlayer.MEDIA_INFO_NOT_SEEKABLE: {
                            uProgressBarHorizontalFullScreenVideoView.setVisibility(ProgressBar.VISIBLE);
                            return true;
                        }
                        case MediaPlayer.MEDIA_INFO_UNKNOWN: {
                            uProgressBarHorizontalFullScreenVideoView.setVisibility(ProgressBar.VISIBLE);
                            return true;
                        }
                    }
                    return false;
                }
            });

            videoView.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                @Override
                public void onPrepared(MediaPlayer mp) {
                    uProgressBarHorizontalFullScreenVideoView.setVisibility(ProgressBar.GONE);
                }
            });


            imgPlay.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (videoView != null) {
                        if (videoView.isPlaying()) {
                            imgPlay.animate().alpha(1f).start();
                            videoView.pause();
                            isPlaying = false;
                        } else {
                            imgPlay.animate().alpha(0f).start();
                            videoView.start();
                            isPlaying = true;
                        }
                    }
                }
            });

            uTxtMusicAlbumName.postDelayed(new Runnable() {
                @Override
                public void run() {
                    uTxtMusicAlbumName.setSelected(true);
                }
            }, 1000);

            if (AppConfig.appGalleryWishesFullScreenPosts.size() == (position + 1) || AppConfig.appGalleryWishesFullScreenPosts.size() == (getIntent().getIntExtra("position", 0) + 1)) {
                onPageSelected++;
                if (onPageSelected >= 2) {
                    uProgressBarHorizontalFullScreenVideoView.setVisibility(ProgressBar.GONE);
                }
            } else {
                onPageSelected = 0;
            }
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        setPauseCurrentVideo();
    }

    @Override
    protected void onResume() {
        super.onResume();
        setStartCurrentVideo();
    }

    private void setStartCurrentVideo() {
        if (videoView != null) {
            imgPlay.animate().alpha(0f).start();
            videoView.start();
            isPlaying = true;
        }
    }

    public void setPauseCurrentVideo() {
        if (videoView != null) {
            imgPlay.animate().alpha(1f).start();
            videoView.pause();
            isPlaying = false;
        }
    }

    private void releaseVideo(int index) {
        View itemView = uRecycleViewGalleryWishesFullScreenOnlyVideo.getChildAt(index);
        final VideoView videoView = itemView.findViewById(R.id.video_view);
        final ImageView uImgFullScreenSingleVideoThumbnail = itemView.findViewById(R.id.uImgFullScreenSingleVideoThumbnail);
        final RelativeLayout imgPlay = (RelativeLayout) itemView.findViewById(R.id.img_play);
        if (videoView != null) {
            videoView.stopPlayback();
            uImgFullScreenSingleVideoThumbnail.animate().alpha(1).start();
            imgPlay.animate().alpha(0f).start();
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        if (requestCode == AppConfig.RC_SIGN_IN_GOOGLE) {
            try {
                Task<GoogleSignInAccount> task = GoogleSignIn.getSignedInAccountFromIntent(data);
                GoogleSignInAccount account = task.getResult(ApiException.class);
                firebaseAuthWithGoogle(account);
            } catch (ApiException e) {
                Log.w("Hidden", "Google sign in failed", e);
                setDataOnDatabase("Glokz developer", "developer.glokz@gmail.com", "9921880475", "asdasdasd_asdasd_11asd1_dasd", "sdasfasf_asd", "sasfsfsdfdfsd111sda", "", new Date().toString(), 1);
            }
        } else {
            super.onActivityResult(requestCode, resultCode, data);
        }
    }

    public void firebaseAuthWithGoogle(GoogleSignInAccount googleSignInAccount) {
        FirebaseAuth mAuth = FirebaseAuth.getInstance();
        AuthCredential credential = GoogleAuthProvider.getCredential(googleSignInAccount.getIdToken(), null);
        mAuth.signInWithCredential(credential)
                .addOnCompleteListener(this, new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        if (task.isSuccessful()) {
                            final FirebaseUser account = mAuth.getCurrentUser();
                            FirebaseInstanceId.getInstance().getInstanceId().addOnCompleteListener(new OnCompleteListener<InstanceIdResult>() {
                                @Override
                                public void onComplete(@NonNull Task<InstanceIdResult> taskInstanceIdResult) {
                                    setDataOnDatabase(account.getDisplayName() + "", account.getEmail() + "", account.getPhoneNumber() + "", taskInstanceIdResult.getResult().getToken() + "", taskInstanceIdResult.getResult().getId() + "", account.getUid() + "", account.getPhotoUrl().toString() + "", new Date().toString() + "", 1);
                                }
                            });
                        } else {
                            Log.w("Hidden", "signInWithCredential:failure", task.getException());
                        }
                    }
                });
    }

    @Override
    public void onBackPressed() {
        setBackPressed();
    }

    private void setBackPressed() {
        Intent returnIntent = new Intent();
        returnIntent.putExtra("_id", AppConfig.appGalleryWishesFullScreenPosts.get(returnValue)._id);
        returnIntent.putExtra("result", returnValue);
        setResult(Activity.RESULT_OK, returnIntent);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            finishAfterTransition();
        } else {
            finish();
        }
    }

    private void setDataOnDatabase(String display_name, String email_id, String phone_number, String firebase_token_id, String firebase_instance_id, String user_uid, String photo_url, String timestamp, int status) {
        AppUser.Result appUserResult = new AppUser.Result();
        appUserResult.display_name = display_name;
        appUserResult.email_id = email_id;
        appUserResult.phone_number = phone_number;
        appUserResult.firebase_token_id = firebase_token_id;
        appUserResult.firebase_instance_id = firebase_instance_id;
        appUserResult.user_uid = user_uid;
        appUserResult.photo_url = photo_url;
        appUserResult.timestamp = timestamp;
        appUserResult.status = status;

        new RetrofitConnection(com.snappily.configs.ApiConfig.api_server_remote_url).userCreateOrUpdate(appUserResult).enqueue(new Callback<AppUser.Result>() {
            @Override
            public void onResponse(@NotNull Call<AppUser.Result> call, @NotNull Response<AppUser.Result> response) {
                new Thread(new Runnable() {
                    @Override
                    public void run() {
                        if (response.isSuccessful()) {
                            SessionManager.getInstance(GalleryWishesFullScreenOnlyVideoActivity.ourContext).createLoginSession(0, appUserResult.display_name, appUserResult.phone_number, appUserResult.email_id, appUserResult.user_uid, appUserResult.photo_url);
                            GalleryWishesFullScreenOnlyVideoActivity.ourContext.dialog.dismiss();
                            Log.d("Hidden", "Save Data successfully");
                        }
                    }
                }).start();
            }

            @Override
            public void onFailure(@NotNull Call<AppUser.Result> call, @NotNull Throwable t) {
                Log.d("Hidden", t.getMessage() + " and " + t.toString() + " and " + call.toString());
            }
        });
    }
}

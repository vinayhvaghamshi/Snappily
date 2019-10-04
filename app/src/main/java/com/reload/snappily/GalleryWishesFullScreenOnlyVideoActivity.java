package com.reload.snappily;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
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
import com.rd.downfile.utils.DownLoadUtils;
import com.rd.downfile.utils.IDownListener;
import com.rd.http.MD5;
import com.rd.lib.utils.CoreUtils;
import com.rd.veuisdk.AEPreviewActivity;
import com.rd.veuisdk.SelectMediaActivity;
import com.rd.veuisdk.ae.doo;
import com.rd.veuisdk.ae.model.AETemplateInfo;
import com.rd.veuisdk.ui.forr;
import com.rd.veuisdk.utils.importt;
import com.rd.veuisdk.utils.returnn;
import com.rd.veuisdk.utils.voidd;
import com.reload.snappily.adapters.GalleryWishesFullScreenOnlyVideoAdapter;
import com.reload.snappily.call_backs.GalleryFragmentScrollCallBacks;
import com.reload.snappily.configs.ApiConfig;
import com.reload.snappily.configs.AppConfig;
import com.reload.snappily.connections.RetrofitConnection;
import com.reload.snappily.fragments.GalleryFragment;
import com.reload.snappily.libs.AdvTextView;
import com.reload.snappily.libs.OnTapListener;
import com.reload.snappily.models.AppUser;
import com.reload.snappily.services.Permissions;
import com.reload.snappily.session.SessionManager;
import com.snappily.utils.DateUtils;

import org.jetbrains.annotations.NotNull;
import org.json.JSONException;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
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
    protected boolean isRunning = false;
    private DownLoadUtils V;
    private forr Tempest;
    private AETemplateInfo mine;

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
                playVideo(getIntent().getIntExtra("position", 0));
            }

            @Override
            public void onPageRelease(boolean isNext, int position) {
                GalleryFragmentScrollCallBacks.onScrollListener.onScroll(position);
//                GalleryFragmentScrollCallBacks.OnScrollListener(position);
//                GalleryFragment.onScrollToPosition(position);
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

        if (videoView != null) {

            videoView.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                @Override
                public void onPrepared(MediaPlayer mp) {
                    videoView.start();
                    uProgressBarHorizontalFullScreenVideoView.setVisibility(ProgressBar.GONE);
                }
            });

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

            if (AppConfig.appGalleryWishesFullScreenPosts.get(position).type == AppConfig.gallery_post_description_with_single_video) {
                try {
                    AdvTextView uTxtMusicAlbumName = (AdvTextView) itemView.findViewById(R.id.uTxtMusicAlbumName);

                    uTxtMusicAlbumName.postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            uTxtMusicAlbumName.setSelected(true);
                        }
                    }, 1000);
                } catch (Exception ignored) {
                }
            } else if (AppConfig.appGalleryWishesFullScreenPosts.get(position).type == AppConfig.gallery_post_description_with_single_mv) {
                mine = new AETemplateInfo();
                mine.I(AppConfig.appGalleryWishesFullScreenPosts.get(position).media_file_base_url + AppConfig.appGalleryWishesFullScreenPosts.get(position).media_file_short_url);
                mine.mine(AppConfig.appGalleryWishesFullScreenPosts.get(position).media_thumbnail_base_url + AppConfig.appGalleryWishesFullScreenPosts.get(position).media_thumbnail_short_url);
                mine.acknowledge(AppConfig.appGalleryWishesFullScreenPosts.get(position).message);
                mine.darkness("1569320358");
                mine.This((float) AppConfig.appGalleryWishesFullScreenPosts.get(position).width / (float) AppConfig.appGalleryWishesFullScreenPosts.get(position).height);
                mine.thing(AppConfig.appGalleryWishesFullScreenPosts.get(position).media_base_url + AppConfig.appGalleryWishesFullScreenPosts.get(position).media_short_url);
                mine.This(AppConfig.appGalleryWishesFullScreenPosts.get(position).picture_need, AppConfig.appGalleryWishesFullScreenPosts.get(position).text_need, AppConfig.appGalleryWishesFullScreenPosts.get(position).video_need);

//                TextView aeMedia = (TextView) itemView.findViewById(R.id.aeMedia);

                String var2 = This(mine);
                if (voidd.isExist(var2)) {
                    mine = this.thing(var2);
                }
//                this.This(aeMedia);

                com.rd.lib.ui.ExtButton btnPreview = (com.rd.lib.ui.ExtButton) itemView.findViewById(R.id.btnPreview);
                btnPreview.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View var1) {
                        if (new Permissions().checkCameraAllPermission(GalleryWishesFullScreenOnlyVideoActivity.this)) {
                            thing(mine);
                        } else {
                            new Permissions().RequestCameraAllPermission(GalleryWishesFullScreenOnlyVideoActivity.this);
                        }
                    }
                });
            }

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
        if (null != this.V) {
            this.V.setCancel();
        }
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

    protected void onToast(String var1) {
        returnn.This(this, (String) null, var1, 0);
    }

    private void thing(final AETemplateInfo var1) {
        if (TextUtils.isEmpty(var1.i())) {
            if (CoreUtils.checkNetworkInfo(this) == 0) {
                this.onToast(this.getString(R.string.please_check_network));
            } else {
                String var2 = This(var1);
                this.getWindow().addFlags(128);
                this.V = new DownLoadUtils(this, (long) var1.From().hashCode(), var1.From(), var2);
                this.Tempest = returnn.This(this, R.string.dialog_download_ing, false, false, new DialogInterface.OnCancelListener() {
                    public void onCancel(DialogInterface var1) {
                        if (null != GalleryWishesFullScreenOnlyVideoActivity.this.V) {
                            GalleryWishesFullScreenOnlyVideoActivity.this.V.setCancel();
                            GalleryWishesFullScreenOnlyVideoActivity.this.V = null;
                        }

                        GalleryWishesFullScreenOnlyVideoActivity.this.Tempest = null;
                    }
                });
                this.Tempest.This(100);
                this.Tempest.thing(1);
                this.V.DownFile(new IDownListener() {
                    public void onFailed(long var1x, int var3) {
                        if (null != GalleryWishesFullScreenOnlyVideoActivity.this.Tempest) {
                            GalleryWishesFullScreenOnlyVideoActivity.this.Tempest.dismiss();
                            GalleryWishesFullScreenOnlyVideoActivity.this.Tempest = null;
                        }

                        GalleryWishesFullScreenOnlyVideoActivity.this.V = null;
                        if (var3 == -1) {
                            GalleryWishesFullScreenOnlyVideoActivity.this.onToast(GalleryWishesFullScreenOnlyVideoActivity.this.getString(R.string.please_check_network));
                        } else {
                            GalleryWishesFullScreenOnlyVideoActivity.this.onToast(GalleryWishesFullScreenOnlyVideoActivity.this.getString(R.string.download_failed));
                        }

                    }

                    public void Canceled(long var1x) {
                        if (null != GalleryWishesFullScreenOnlyVideoActivity.this.Tempest) {
                            GalleryWishesFullScreenOnlyVideoActivity.this.Tempest.dismiss();
                            GalleryWishesFullScreenOnlyVideoActivity.this.Tempest = null;
                        }

                        GalleryWishesFullScreenOnlyVideoActivity.this.V = null;
                        if (GalleryWishesFullScreenOnlyVideoActivity.this.isRunning) {
                            GalleryWishesFullScreenOnlyVideoActivity.this.onToast(GalleryWishesFullScreenOnlyVideoActivity.this.getString(R.string.download_failed));
                        }

                    }

                    public void onProgress(long var1x, int var3) {
                        if (null != GalleryWishesFullScreenOnlyVideoActivity.this.Tempest) {
                            GalleryWishesFullScreenOnlyVideoActivity.this.Tempest.thing(var3);
                        }

                    }

                    public void Finished(long var1x, String var3) {
                        if (null != GalleryWishesFullScreenOnlyVideoActivity.this.Tempest) {
                            GalleryWishesFullScreenOnlyVideoActivity.this.Tempest.thing(100);
                            GalleryWishesFullScreenOnlyVideoActivity.this.Tempest.dismiss();
                            GalleryWishesFullScreenOnlyVideoActivity.this.Tempest = null;
                        }

                        GalleryWishesFullScreenOnlyVideoActivity.this.V = null;
                        File var4 = new File(GalleryWishesFullScreenOnlyVideoActivity.This(var1));
                        if (var4.exists()) {
                            GalleryWishesFullScreenOnlyVideoActivity.this.mine = GalleryWishesFullScreenOnlyVideoActivity.this.thing(var4.getAbsolutePath());
                            if (GalleryWishesFullScreenOnlyVideoActivity.this.isRunning) {
                                GalleryWishesFullScreenOnlyVideoActivity.this.thing(GalleryWishesFullScreenOnlyVideoActivity.this.mine);
                            }
                        }

                    }
                });
            }
        } else if (var1.of() == 0 && var1.I() == 0) {
            AEPreviewActivity.This(this, var1, (ArrayList) null, 600);
        } else {
            SelectMediaActivity.This(this, var1.of(), var1.darkness(), var1.I(), 601);
        }
    }

    private AETemplateInfo thing(String var1) {
        AETemplateInfo var2 = null;

        try {
            var2 = doo.This(var1);
            var2.acknowledge(this.mine.Tempest());
            var2.mine(this.mine.V());
            var2.This(var1);
            var2.This(this.mine.This());
            var2.This(this.mine.of(), this.mine.darkness(), this.mine.I());
            var2.thing(this.mine.thing());
            var2.I(this.mine.From());
            var2.darkness(this.mine.mine());
            return var2;
        } catch (JSONException var4) {
            var4.printStackTrace();
        } catch (IOException var5) {
            var5.printStackTrace();
        }

        return null;
    }

    private void This(TextView aeMedia) {
        int var1 = 1;
        StringBuffer var2 = new StringBuffer();
        if (this.mine.darkness() > 0) {
            var2.append(var1 + ". " + this.getString(com.rd.veuisdk.R.string.ae_media_word, new Object[]{this.mine.darkness()}) + " \n");
            ++var1;
        }

        if (this.mine.of() > 0) {
            var2.append(var1 + ". " + this.getString(com.rd.veuisdk.R.string.ae_media_image, new Object[]{this.mine.of()}) + " \n");
            ++var1;
        }

        if (this.mine.I() > 0) {
            var2.append(var1 + ". " + this.getString(com.rd.veuisdk.R.string.ae_mode_media, new Object[]{this.mine.I()}) + " \n");
            ++var1;
        }

        aeMedia.setText(var2.toString());
    }

    static String This(AETemplateInfo var0) {
        return importt.V() + "/" + MD5.getMD5(var0.From()) + var0.mine() + ".zip";
    }
}

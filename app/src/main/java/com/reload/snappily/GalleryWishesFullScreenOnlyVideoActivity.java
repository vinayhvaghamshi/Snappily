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
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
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
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.DefaultLoadControl;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.ExoPlayerFactory;
import com.google.android.exoplayer2.LoadControl;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.SimpleExoPlayer;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.ProgressiveMediaSource;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.ads.AdsMediaSource;
import com.google.android.exoplayer2.source.dash.DashMediaSource;
import com.google.android.exoplayer2.source.hls.HlsMediaSource;
import com.google.android.exoplayer2.source.smoothstreaming.SsMediaSource;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.trackselection.TrackSelector;
import com.google.android.exoplayer2.ui.PlayerView;
import com.google.android.exoplayer2.upstream.BandwidthMeter;
import com.google.android.exoplayer2.upstream.DefaultAllocator;
import com.google.android.exoplayer2.upstream.DefaultBandwidthMeter;
import com.google.android.exoplayer2.upstream.DefaultDataSourceFactory;
import com.google.android.exoplayer2.util.RepeatModeUtil;
import com.google.android.exoplayer2.util.Util;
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
import com.reload.snappily.ads.DownloadInterstitialAds;
import com.reload.snappily.ads.DownloadInterstitialAdsFacebook;
import com.reload.snappily.call_backs.GalleryFragmentScrollCallBacks;
import com.reload.snappily.configs.ApiConfig;
import com.reload.snappily.configs.AppConfig;
import com.reload.snappily.configs.AppRegister;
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
    private int returnValue;
    protected boolean isRunning = false;
    private DownLoadUtils V;
    private forr Tempest;
    private AETemplateInfo mine;
    private PlayerView playerView;
    private RelativeLayout imgPlay;
    private SimpleExoPlayer player;
    private DefaultDataSourceFactory dataSourceFactory;
    private ProgressBar uProgressBarHorizontalFullScreenVideoView;
    private ImageView uImgFullScreenSingleVideoThumbnail;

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

            }

            @Override
            public void onPageRelease(boolean isNext, int position) {
            }

            @Override
            public void onPageSelected(int position, boolean isBottom) {
                if (returnValue == 0) {
                    returnValue = position;
                    setUpExoPlayer(position);
                    GalleryFragmentScrollCallBacks.onScrollListener.onScroll(position, false, true, true, AppConfig.appGalleryWishesFullScreenPosts.get(position).message);
                } else if (returnValue != position) {
                    returnValue = position;
                    setUpExoPlayer(position);
                    GalleryFragmentScrollCallBacks.onScrollListener.onScroll(position, false, true, true, AppConfig.appGalleryWishesFullScreenPosts.get(position).message);
                }
            }
        });

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                setUpExoPlayer(getIntent().getIntExtra("position", 0));
            }
        }, 500);
    }

    private void setUpExoPlayer(int position) {
        if (uProgressBarHorizontalFullScreenVideoView != null) {
            uProgressBarHorizontalFullScreenVideoView.setVisibility(ProgressBar.VISIBLE);
        }
        if (uImgFullScreenSingleVideoThumbnail != null) {
            uImgFullScreenSingleVideoThumbnail.setAlpha(1f);
        }
        releasePlayer();

        if (AppConfig.appGalleryWishesFullScreenPosts.get(position).type == AppConfig.gallery_post_description_with_single_video || AppConfig.appGalleryWishesFullScreenPosts.get(position).type == AppConfig.gallery_post_description_with_single_mv) {

            View itemView = uRecycleViewGalleryWishesFullScreenOnlyVideo.getChildAt(0);
            playerView = (PlayerView) itemView.findViewById(R.id.playerView);
            imgPlay = (RelativeLayout) itemView.findViewById(R.id.img_play);
            imgPlay.setAlpha(0f);

            uProgressBarHorizontalFullScreenVideoView = (ProgressBar) findViewById(R.id.uProgressBarHorizontalFullScreenVideoView);
            uProgressBarHorizontalFullScreenVideoView.setVisibility(ProgressBar.VISIBLE);

            uImgFullScreenSingleVideoThumbnail = (ImageView) itemView.findViewById(R.id.uImgFullScreenSingleVideoThumbnail);
            uImgFullScreenSingleVideoThumbnail.setAlpha(1f);

            if (playerView != null) {
                if (player == null) {
//            String adTag = GalleryWishesFullScreenOnlyVideoActivity.this.getString(R.string.ad_tag_url);
                    //adsLoader = new ImaAdsLoader(context, Uri.parse(adTag));
                    dataSourceFactory = new DefaultDataSourceFactory(GalleryWishesFullScreenOnlyVideoActivity.this, Util.getUserAgent(GalleryWishesFullScreenOnlyVideoActivity.this, GalleryWishesFullScreenOnlyVideoActivity.this.getString(R.string.app_name)));

                    player = ExoPlayerFactory.newSimpleInstance(GalleryWishesFullScreenOnlyVideoActivity.this);
                    //adsLoader.setPlayer(player);
                    playerView.setPlayer(player);
//                    playerView.setRepeatToggleModes(RepeatModeUtil.REPEAT_TOGGLE_MODE_ONE);
                    player.setRepeatMode(Player.REPEAT_MODE_ONE);

                    // This is the MediaSource representing the content media (i.e. not the ad).
//                String contentUrl = "http://192.168.15.231/openapi/based/video/gallerywishes/3/bolo-har-har-11119(FullScreen_Video_Status).mp4";
                    MediaSource contentMediaSource = buildMediaSource(Uri.parse(ApiConfig.parseUrl(AppConfig.appGalleryWishesFullScreenPosts.get(position).media_base_url + "" + AppConfig.appGalleryWishesFullScreenPosts.get(position).media_short_url)));
//                    MediaSource contentMediaSource = buildMediaSource(Uri.parse(ApiConfig.parseUrl("http://192.168.15.231/" + AppConfig.appGalleryWishesFullScreenPosts.get(position).media_short_url)));

                    // Compose the content media source into a new AdsMediaSource with both ads and content.
//            MediaSource mediaSourceWithAds = new AdsMediaSource(contentMediaSource, /* adMediaSourceFactory= */ this, adsLoader, playerView);

                    // Prepare the player with the source.
                    player.seekTo(player.getContentPosition());
//            player.prepare(mediaSourceWithAds);
                    player.prepare(contentMediaSource);
                    player.setPlayWhenReady(true);

                    player.addListener(new Player.EventListener() {
                        @Override
                        public void onTimelineChanged(Timeline timeline, @Nullable Object manifest, int reason) {

                        }

                        @Override
                        public void onTracksChanged(TrackGroupArray trackGroups, TrackSelectionArray trackSelections) {

                        }

                        @Override
                        public void onLoadingChanged(boolean isLoading) {

                        }

                        @Override
                        public void onPlayerStateChanged(boolean playWhenReady, int playbackState) {
                            switch (playbackState) {
                                case Player.STATE_BUFFERING:
                                    uImgFullScreenSingleVideoThumbnail.setAlpha(0.5f);
                                    uProgressBarHorizontalFullScreenVideoView.setVisibility(ProgressBar.VISIBLE);
                                    break;

                                case Player.STATE_ENDED:
//                                    player.seekTo(0);
                                    /* player.setPlayWhenReady(true);*/
//                                    resumePlayer();
                                    /*imgPlay.animate().alpha(0f).start();
                                    player.setPlayWhenReady(true);
                                    player.getPlaybackState();*/
                                    break;

                                case Player.STATE_IDLE:
                                    break;

                                case Player.STATE_READY:
//                                uImgFullScreenSingleVideoThumbnail.animate().alpha(0f).start();
                                    uImgFullScreenSingleVideoThumbnail.animate().alpha(0).setDuration(200).start();
                                    uProgressBarHorizontalFullScreenVideoView.setVisibility(ProgressBar.GONE);
                                    break;

                                default:
                                    // status = PlaybackStatus.IDLE;
                                    break;
                            }
                        }

                        @Override
                        public void onIsPlayingChanged(boolean isPlaying) {

                        }

                        @Override
                        public void onRepeatModeChanged(int repeatMode) {

                        }

                        @Override
                        public void onShuffleModeEnabledChanged(boolean shuffleModeEnabled) {

                        }

                        @Override
                        public void onPlayerError(ExoPlaybackException error) {

                        }

                        @Override
                        public void onPositionDiscontinuity(int reason) {

                        }

                        @Override
                        public void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {

                        }

                        @Override
                        public void onSeekProcessed() {

                        }
                    });

                    imgPlay.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            if (player.isPlaying()) {
                                imgPlay.animate().alpha(1f).start();
                                player.setPlayWhenReady(false);
                            } else {
                                imgPlay.animate().alpha(0f).start();
                                player.setPlayWhenReady(true);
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
                                setPauseCurrentVideo();
                                if (new Permissions().checkStorageForMVTemplatesPermission(GalleryWishesFullScreenOnlyVideoActivity.this)) {
                                    thing(mine);

                                    if (1 == AppConfig.RandomNumberGenerate(1, 2)) {
                                        DownloadInterstitialAdsFacebook.getInstance(GalleryWishesFullScreenOnlyVideoActivity.this);
                                    } else {
                                        DownloadInterstitialAds.getInstance(GalleryWishesFullScreenOnlyVideoActivity.this).showInterstitialAd();
                                    }
                                } else {
                                    new Permissions().RequestStorageForMVTemplatesPermission(GalleryWishesFullScreenOnlyVideoActivity.this);
                                }
                            }
                        });
                    }
                }
            }
        } else if (AppConfig.appGalleryWishesFullScreenPosts.get(position).type == AppConfig.gallery_post_description_with_single_native_ads_native_facebook) {
            //uProgressBarHorizontalFullScreenVideoView.setVisibility(ProgressBar.GONE);
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        if (requestCode == AppConfig.request_Permission_storage_for_mv_templates) {
            AppRegister.initializeSdk(GalleryWishesFullScreenOnlyVideoActivity.this);
            thing(mine);
        } else {
            super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        }
    }

    private MediaSource buildMediaSource(Uri uri) {
        /*@C.ContentType int type = Util.inferContentType(uri);
        switch (type) {
            case C.TYPE_DASH:
                return new DashMediaSource.Factory(dataSourceFactory).createMediaSource(uri);
            case C.TYPE_SS:
                return new SsMediaSource.Factory(dataSourceFactory).createMediaSource(uri);
            case C.TYPE_HLS:
                return new HlsMediaSource.Factory(dataSourceFactory).createMediaSource(uri);
            case C.TYPE_OTHER:
                return new ProgressiveMediaSource.Factory(dataSourceFactory).createMediaSource(uri);
            default:
                throw new IllegalStateException("Unsupported type: " + type);
        }*/
        return new ProgressiveMediaSource.Factory(dataSourceFactory).createMediaSource(uri);
    }

    private void releasePlayer() {
        if (player != null) {
            player.release();
            player = null;
            playerView = null;
//            adsLoader.setPlayer(null);
        }
    }

    public void setPauseCurrentVideo() {
        if (player != null) {
            imgPlay.animate().alpha(1f).start();
            player.setPlayWhenReady(false);
        }
    }

    private void pausePlayer() {
        if (player != null) {
            imgPlay.setAlpha(1f);
            player.setPlayWhenReady(false);
            player.getPlaybackState();
        }
    }

    private void resumePlayer() {
        if (player != null) {
            imgPlay.animate().alpha(0f).start();
            player.setPlayWhenReady(true);
            player.getPlaybackState();
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        pausePlayer();
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        resumePlayer();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        releasePlayer();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        switch (requestCode) {
            case 600:
                /*if (resultCode == -1) {
                    String var6 = data.getStringExtra("edit_result");
                    Intent var5 = new Intent();
                    var5.putExtra("edit_result", var6);
                    this.setResult(-1, var5);
                    this.finish();
                }*/
                break;
            case 601:
                /*if (resultCode == -1) {
                    ArrayList var4 = data.getParcelableArrayListExtra("extra_media_list");
                    AEPreviewActivity.This(this, this.mine, var4, 600);
                }*/
                break;
            case AppConfig.RC_SIGN_IN_GOOGLE:
                try {
                    Task<GoogleSignInAccount> task = GoogleSignIn.getSignedInAccountFromIntent(data);
                    GoogleSignInAccount account = task.getResult(ApiException.class);
                    firebaseAuthWithGoogle(account);
                } catch (ApiException e) {
                    Log.w("Hidden", "Google sign in failed", e);
                    setDataOnDatabase("Glokz developer", "developer.glokz@gmail.com", "9921880475", "asdasdasd_asdasd_11asd1_dasd", "sdasfasf_asd", "sasfsfsdfdfsd111sda", "", new Date().toString(), 1);
                }
                break;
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
        returnn.This(this, "", var1, 0);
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

                        SelectMediaActivity.This(GalleryWishesFullScreenOnlyVideoActivity.this, var1.of(), var1.darkness(), var1.I(), GalleryWishesFullScreenOnlyVideoActivity.this.mine, 601);
                    }
                });
            }
        } else if (var1.of() == 0 && var1.I() == 0) {
            AEPreviewActivity.This(this, var1, (ArrayList) null, 600);
        } else {
            SelectMediaActivity.This(this, var1.of(), var1.darkness(), var1.I(), this.mine, 601);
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

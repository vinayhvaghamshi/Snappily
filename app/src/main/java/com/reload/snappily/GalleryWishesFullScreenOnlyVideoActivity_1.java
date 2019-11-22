package com.reload.snappily;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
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
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager.widget.ViewPager;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.ExoPlayerFactory;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.SimpleExoPlayer;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.ext.ima.ImaAdsLoader;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.ProgressiveMediaSource;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.ads.AdsMediaSource;
import com.google.android.exoplayer2.source.dash.DashMediaSource;
import com.google.android.exoplayer2.source.hls.HlsMediaSource;
import com.google.android.exoplayer2.source.smoothstreaming.SsMediaSource;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.ui.PlayerView;
import com.google.android.exoplayer2.upstream.DefaultDataSourceFactory;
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
import com.rd.lib.ui.ExtButton;
import com.rd.lib.utils.CoreUtils;
import com.rd.veuisdk.AEPreviewActivity;
import com.rd.veuisdk.SelectMediaActivity;
import com.rd.veuisdk.ae.doo;
import com.rd.veuisdk.ae.model.AETemplateInfo;
import com.rd.veuisdk.ui.forr;
import com.rd.veuisdk.utils.importt;
import com.rd.veuisdk.utils.returnn;
import com.rd.veuisdk.utils.voidd;
import com.reload.snappily.adapters.GalleryWishesFullScreenOnlyVideoAdapter_1;
import com.reload.snappily.ads.DownloadInterstitialAds;
import com.reload.snappily.ads.DownloadInterstitialAdsFacebook;
import com.reload.snappily.call_backs.GalleryFragmentScrollCallBacks;
import com.reload.snappily.configs.ApiConfig;
import com.reload.snappily.configs.AppConfig;
import com.reload.snappily.configs.AppRegister;
import com.reload.snappily.connections.RetrofitConnection;
import com.reload.snappily.libs.AdvTextView;
import com.reload.snappily.libs.OnTapListener;
import com.reload.snappily.models.AppUser;
import com.reload.snappily.services.Permissions;
import com.reload.snappily.session.SessionManager;

import org.jetbrains.annotations.NotNull;
import org.json.JSONException;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;

import fr.castorflex.android.verticalviewpager.VerticalViewPager;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class GalleryWishesFullScreenOnlyVideoActivity_1 extends AppCompatActivity {

    public BottomSheetDialog dialog;

    @SuppressLint("StaticFieldLeak")
    public static GalleryWishesFullScreenOnlyVideoActivity_1 ourContext;

    private VerticalViewPager uRecycleViewGalleryWishesFullScreenOnlyVideo;
    private ProgressBar uProgressBarHorizontalFullScreenVideoView;
    private ImageView uImgFullScreenSingleVideoThumbnail;
    protected boolean isRunning = false;
    private DownLoadUtils V;
    private forr Tempest;
    private AETemplateInfo mine;
    private PlayerView playerView;
    private RelativeLayout imgPlay;
    private SimpleExoPlayer player;
    private DefaultDataSourceFactory dataSourceFactory;

    private int returnValue;
//    private ImaAdsLoader adsLoader;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);

        setContentView(R.layout.activity_gallery_wishes_full_screen_only_video_1);

        ourContext = GalleryWishesFullScreenOnlyVideoActivity_1.this;

        uRecycleViewGalleryWishesFullScreenOnlyVideo = (VerticalViewPager) findViewById(R.id.uRecycleViewGalleryWishesFullScreenOnlyVideo);

        initViewPagerAdapter();

        initListener();

        ((ConstraintLayout) findViewById(R.id.uConstraintLayoutBackButtonForGalleryWishesFullScreenOnlyVideo)).setOnClickListener(new OnTapListener() {
            @Override
            public void onTapClick(View v) {
                setBackPressed();
            }
        });
    }

    private void initViewPagerAdapter() {
        GalleryWishesFullScreenOnlyVideoAdapter_1 galleryWishesFullScreenOnlyVideoAdapter = GalleryWishesFullScreenOnlyVideoAdapter_1.getInstance(GalleryWishesFullScreenOnlyVideoActivity_1.ourContext, AppConfig.appGalleryWishesFullScreenPosts, "justName");

        uRecycleViewGalleryWishesFullScreenOnlyVideo.setAdapter(galleryWishesFullScreenOnlyVideoAdapter);

        galleryWishesFullScreenOnlyVideoAdapter.notifyDataSetChanged();

        uRecycleViewGalleryWishesFullScreenOnlyVideo.setCurrentItem(getIntent().getIntExtra("position", 0));
    }

    private void initListener() {
        uRecycleViewGalleryWishesFullScreenOnlyVideo.setOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            //        uRecycleViewGalleryWishesFullScreenOnlyVideo.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {

            }

            @Override
            public void onPageSelected(int position) {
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

            @Override
            public void onPageScrollStateChanged(int state) {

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
        try {
            if (uProgressBarHorizontalFullScreenVideoView != null) {
                uProgressBarHorizontalFullScreenVideoView.setVisibility(ProgressBar.GONE);
            }
            if (uImgFullScreenSingleVideoThumbnail != null) {
                uImgFullScreenSingleVideoThumbnail.setAlpha(1f);
            }
            releasePlayer();

            if (AppConfig.appGalleryWishesFullScreenPosts.get(position).type == AppConfig.gallery_post_description_with_single_video || AppConfig.appGalleryWishesFullScreenPosts.get(position).type == AppConfig.gallery_post_description_with_single_mv) {
                View itemView = (View) uRecycleViewGalleryWishesFullScreenOnlyVideo.findViewWithTag("myview" + uRecycleViewGalleryWishesFullScreenOnlyVideo.getCurrentItem());

                playerView = (PlayerView) itemView.findViewById(R.id.playerView);
                imgPlay = (RelativeLayout) itemView.findViewById(R.id.img_play);
                imgPlay.setAlpha(0f);

                uProgressBarHorizontalFullScreenVideoView = (ProgressBar) itemView.findViewById(R.id.uProgressBarHorizontalFullScreenVideoView);
                uProgressBarHorizontalFullScreenVideoView.setVisibility(ProgressBar.VISIBLE);

                uImgFullScreenSingleVideoThumbnail = (ImageView) itemView.findViewById(R.id.uImgFullScreenSingleVideoThumbnail);
                uImgFullScreenSingleVideoThumbnail.setAlpha(1f);

                if (playerView != null) {
                    if (player == null) {
//                    String adTag = "https://scontent.xx.fbcdn.net/v/t42.9040-4/76115019_2406619746243505_2325353709904592896_n.mp4?_nc_cat=104&efg=eyJ2ZW5jb2RlX3RhZyI6InN2ZV9zZCJ9&_nc_oc=AQmOZNP-wcIGgXtz7b9ltSjNFIUmLP55sA0HGjNMTOwNoQfxqaHPtf8NH4rJ2nlf4iY&_nc_ht=scontent.xx&oh=96d415febec9f82b7c604775f1359e04&oe=5DD0F46B";
//                    adsLoader = new ImaAdsLoader(GalleryWishesFullScreenOnlyVideoActivity_1.this, Uri.parse(adTag));
                        dataSourceFactory = new DefaultDataSourceFactory(GalleryWishesFullScreenOnlyVideoActivity_1.this, Util.getUserAgent(GalleryWishesFullScreenOnlyVideoActivity_1.this, GalleryWishesFullScreenOnlyVideoActivity_1.this.getString(R.string.app_name)));

                        player = ExoPlayerFactory.newSimpleInstance(GalleryWishesFullScreenOnlyVideoActivity_1.this);
//                    adsLoader.setPlayer(player);
                        playerView.setPlayer(player);
                        player.setRepeatMode(Player.REPEAT_MODE_ONE);

                        String contentUrl = ApiConfig.parseUrl(AppConfig.appGalleryWishesFullScreenPosts.get(position).media_base_url + "" + AppConfig.appGalleryWishesFullScreenPosts.get(position).media_short_url);
                        MediaSource contentMediaSource = buildMediaSource(Uri.parse(contentUrl));

                    /*MediaSource mediaSourceWithAds = new AdsMediaSource(contentMediaSource, new AdsMediaSource.MediaSourceFactory() {
                        @Override
                        public MediaSource createMediaSource(Uri uri) {
                            return buildMediaSource(uri);
                        }

                        @Override
                        public int[] getSupportedTypes() {
                            return new int[]{C.TYPE_DASH, C.TYPE_HLS, C.TYPE_OTHER};
                        }
                    }, adsLoader, playerView);*/

                        player.seekTo(player.getContentPosition());
//                    player.prepare(mediaSourceWithAds);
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
                                        break;

                                    case Player.STATE_IDLE:
                                        break;

                                    case Player.STATE_READY:
                                        uImgFullScreenSingleVideoThumbnail.animate().alpha(0).setDuration(200).start();
                                        uProgressBarHorizontalFullScreenVideoView.setVisibility(ProgressBar.GONE);
                                        break;

                                    default:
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

                            String var2 = This(mine);
                            if (voidd.isExist(var2)) {
                                mine = this.thing(var2);
                            }

                            ExtButton btnPreview = (ExtButton) itemView.findViewById(R.id.btnPreview);
                            btnPreview.setOnClickListener(new View.OnClickListener() {
                                public void onClick(View var1) {
                                    setPauseCurrentVideo();
                                    if (new Permissions().checkStorageForMVTemplatesPermission(GalleryWishesFullScreenOnlyVideoActivity_1.this)) {
                                        thing(mine);

                                        if (1 == AppConfig.RandomNumberGenerate(1, 2)) {
                                            DownloadInterstitialAdsFacebook.getInstance(GalleryWishesFullScreenOnlyVideoActivity_1.this);
                                        } else {
                                            DownloadInterstitialAds.getInstance(GalleryWishesFullScreenOnlyVideoActivity_1.this).showInterstitialAd();
                                        }
                                    } else {
                                        new Permissions().RequestStorageForMVTemplatesPermission(GalleryWishesFullScreenOnlyVideoActivity_1.this);
                                    }
                                }
                            });
                        }
                    }
                }
            } else if (AppConfig.appGalleryWishesFullScreenPosts.get(position).type == AppConfig.gallery_post_description_with_single_native_ads_native_facebook) {
                //uProgressBarHorizontalFullScreenVideoView.setVisibility(ProgressBar.GONE);
            }
        } catch (Exception ex) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                finishAfterTransition();
            } else {
                finish();
            }
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        if (requestCode == AppConfig.request_Permission_storage_for_mv_templates) {
            AppRegister.initializeSdk(GalleryWishesFullScreenOnlyVideoActivity_1.this);
            thing(mine);
        } else {
            super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        }
    }

    private MediaSource buildMediaSource(Uri uri) {
        @C.ContentType int type = Util.inferContentType(uri);
        switch (type) {
            case C.TYPE_DASH:
                return new DashMediaSource.Factory(dataSourceFactory).createMediaSource(uri);
            case C.TYPE_SS:
                return new SsMediaSource.Factory(dataSourceFactory).createMediaSource(uri);
            case C.TYPE_HLS:
                return new HlsMediaSource.Factory(dataSourceFactory).createMediaSource(uri);
            case C.TYPE_OTHER:
                Log.d("HIdden", "Others...");
                return new ProgressiveMediaSource.Factory(dataSourceFactory).createMediaSource(uri);
            default:
                throw new IllegalStateException("Unsupported type: " + type);
        }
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
                            SessionManager.getInstance(GalleryWishesFullScreenOnlyVideoActivity_1.ourContext).createLoginSession(0, appUserResult.display_name, appUserResult.phone_number, appUserResult.email_id, appUserResult.user_uid, appUserResult.photo_url);
                            GalleryWishesFullScreenOnlyVideoActivity_1.ourContext.dialog.dismiss();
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
                        if (null != GalleryWishesFullScreenOnlyVideoActivity_1.this.V) {
                            GalleryWishesFullScreenOnlyVideoActivity_1.this.V.setCancel();
                            GalleryWishesFullScreenOnlyVideoActivity_1.this.V = null;
                        }

                        GalleryWishesFullScreenOnlyVideoActivity_1.this.Tempest = null;
                    }
                });
                this.Tempest.This(100);
                this.Tempest.thing(1);
                this.V.DownFile(new IDownListener() {
                    public void onFailed(long var1x, int var3) {
                        if (null != GalleryWishesFullScreenOnlyVideoActivity_1.this.Tempest) {
                            GalleryWishesFullScreenOnlyVideoActivity_1.this.Tempest.dismiss();
                            GalleryWishesFullScreenOnlyVideoActivity_1.this.Tempest = null;
                        }

                        GalleryWishesFullScreenOnlyVideoActivity_1.this.V = null;
                        if (var3 == -1) {
                            GalleryWishesFullScreenOnlyVideoActivity_1.this.onToast(GalleryWishesFullScreenOnlyVideoActivity_1.this.getString(R.string.please_check_network));
                        } else {
                            GalleryWishesFullScreenOnlyVideoActivity_1.this.onToast(GalleryWishesFullScreenOnlyVideoActivity_1.this.getString(R.string.download_failed));
                        }

                    }

                    public void Canceled(long var1x) {
                        if (null != GalleryWishesFullScreenOnlyVideoActivity_1.this.Tempest) {
                            GalleryWishesFullScreenOnlyVideoActivity_1.this.Tempest.dismiss();
                            GalleryWishesFullScreenOnlyVideoActivity_1.this.Tempest = null;
                        }

                        GalleryWishesFullScreenOnlyVideoActivity_1.this.V = null;
                        if (GalleryWishesFullScreenOnlyVideoActivity_1.this.isRunning) {
                            GalleryWishesFullScreenOnlyVideoActivity_1.this.onToast(GalleryWishesFullScreenOnlyVideoActivity_1.this.getString(R.string.download_failed));
                        }

                    }

                    public void onProgress(long var1x, int var3) {
                        if (null != GalleryWishesFullScreenOnlyVideoActivity_1.this.Tempest) {
                            GalleryWishesFullScreenOnlyVideoActivity_1.this.Tempest.thing(var3);
                        }

                    }

                    public void Finished(long var1x, String var3) {
                        if (null != GalleryWishesFullScreenOnlyVideoActivity_1.this.Tempest) {
                            GalleryWishesFullScreenOnlyVideoActivity_1.this.Tempest.thing(100);
                            GalleryWishesFullScreenOnlyVideoActivity_1.this.Tempest.dismiss();
                            GalleryWishesFullScreenOnlyVideoActivity_1.this.Tempest = null;
                        }

                        GalleryWishesFullScreenOnlyVideoActivity_1.this.V = null;
                        File var4 = new File(GalleryWishesFullScreenOnlyVideoActivity_1.This(var1));
                        if (var4.exists()) {
                            GalleryWishesFullScreenOnlyVideoActivity_1.this.mine = GalleryWishesFullScreenOnlyVideoActivity_1.this.thing(var4.getAbsolutePath());
                            if (GalleryWishesFullScreenOnlyVideoActivity_1.this.isRunning) {
                                GalleryWishesFullScreenOnlyVideoActivity_1.this.thing(GalleryWishesFullScreenOnlyVideoActivity_1.this.mine);
                            }
                        }

                        SelectMediaActivity.This(GalleryWishesFullScreenOnlyVideoActivity_1.this, var1.of(), var1.darkness(), var1.I(), GalleryWishesFullScreenOnlyVideoActivity_1.this.mine, 601);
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

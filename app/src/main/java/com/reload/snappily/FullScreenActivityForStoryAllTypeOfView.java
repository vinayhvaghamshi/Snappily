package com.reload.snappily;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.transition.Fade;
import android.transition.TransitionManager;
import android.util.Log;
import android.view.Gravity;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.dingmouren.layoutmanagergroup.viewpager.OnViewPagerListener;
import com.dingmouren.layoutmanagergroup.viewpager.ViewPagerLayoutManager;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.ExoPlayerFactory;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.SimpleExoPlayer;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.extractor.DefaultExtractorsFactory;
import com.google.android.exoplayer2.source.ExtractorMediaSource;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.ui.PlayerView;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.FileDataSource;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.reload.snappily.adapters.FullScreenActivityForAllTypeOfViewRecyclerViewAdapter;
import com.reload.snappily.ads.StoryGoogleInterstitialAds;
import com.reload.snappily.configs.AppConfig;
import com.reload.snappily.databases.DataProvider;
import com.snappily.core_of_snappily.SDKUtils;
import com.snappily.models.AppDownload;
import com.reload.snappily.models.AppFullScreenTypeOfView;
import com.reload.snappily.services.FileShareWithinNativeDialogBox;
import com.reload.snappily.services.Permissions;
import com.snappily.utils.FileUtils;

import java.io.File;
import java.util.ArrayList;
import java.util.Date;

public class FullScreenActivityForStoryAllTypeOfView extends AppCompatActivity {
    private RecyclerView mFullScreenViewPager;
    private ArrayList<AppFullScreenTypeOfView> mImages;
    private int setCurrentItem;
    private TextView mChatName;
    private TextView mChatLastSeen;
    private String mDisplayName;

    @SuppressLint("StaticFieldLeak")
    public static FullScreenActivityForStoryAllTypeOfView ourContext;
    private FullScreenActivityForAllTypeOfViewRecyclerViewAdapter fullScreenActivityForAllTypeOfViewAdapter;
    private RecyclerView mRecyclerView;
    private String hashTag = FullScreenActivityForStoryAllTypeOfView.class.getSimpleName();
    private int setPageNumber = 0;
    private FloatingActionButton uFabForStorySave;
    private ArrayList<AppFullScreenTypeOfView> appFullScreenTypeOfViews;
    private SimpleExoPlayer exoPlayer;
    private int uMediaPositionForTheSaveAndOtherOperation;
    private Uri uMediaURIlForTheSaveAndOtherOperation;
    private int onPageSelected;
    private Fade transition;
    private Toolbar toolbar;
    private ArrayList<AppDownload> ListOfDownloads;
    private FloatingActionButton uFabForStoryShare;
    private int isSavedPosition;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ourContext = FullScreenActivityForStoryAllTypeOfView.this;

        // Some time error is occurring
        appFullScreenTypeOfViews = AppConfig.appFullScreenTypeOfViews;
        if (appFullScreenTypeOfViews.size() == 0) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                finishAfterTransition();
            } else {
                finish();
            }
        } else {

            setContentView(R.layout.activity_full_screen_for_story_all_type_of_view);

            setCurrentItem = getIntent().getIntExtra("position", 0);

//            mLayoutManager.setSmoothScrollbarEnabled(true);
//            mRecyclerView.smoothScrollToPosition(setPageNumber++);

            /*Intent intent = getIntent();
            Bundle b = intent.getBundleExtra("LoadingForImg");
            mDisplayName = b.getString("mDisplayName");
            int position = b.getInt("position");
            String key_remote_jid = b.getString("key_remote_jid");
            int key_from_me = b.getInt("key_from_me");
            String key_id = b.getString("key_id");
            final String timestamp = b.getString("timestamp");
            String data = b.getString("data");
            String media_mime_type = b.getString("media_mime_type");
            String media_url = b.getString("media_url");*/

           /* mChatName = (TextView) findViewById(R.id.uChatName);
            mChatLastSeen = (TextView) findViewById(R.id.uChatLastSeen);
            Date date12 = new Date(timestamp);
            mChatLastSeen.setText(DateUtils.getdd_MM_MMHHmmDateFormat().format(date12));*/

            for (int i = 0; i < appFullScreenTypeOfViews.size(); i++) {
                if ((i % 4) == 0) {
                    appFullScreenTypeOfViews.add(i, new AppFullScreenTypeOfView(1000, RandomNumberGenerate(AppConfig.story_for_medium_rectangle_ads_google, AppConfig.story_for_wide_skyscraper_ads_google)));
                }
            }

            ListOfDownloads = DataProvider.Companion.getListOfDownloads();

            uFabForStorySave = (FloatingActionButton) findViewById(R.id.uFabForStorySave);
            uFabForStorySave.hide();
            uFabForStoryShare = (FloatingActionButton) findViewById(R.id.uFabForStoryShare);
            uFabForStoryShare.hide();

            mFullScreenViewPager = (RecyclerView) findViewById(R.id.uFullScreenViewPager);
            ViewPagerLayoutManager mLayoutManager = new ViewPagerLayoutManager(this, OrientationHelper.HORIZONTAL);
            mFullScreenViewPager.setLayoutManager(mLayoutManager);
            fullScreenActivityForAllTypeOfViewAdapter = FullScreenActivityForAllTypeOfViewRecyclerViewAdapter.getInstance(FullScreenActivityForStoryAllTypeOfView.this, appFullScreenTypeOfViews);
            mFullScreenViewPager.setAdapter(fullScreenActivityForAllTypeOfViewAdapter);

            mFullScreenViewPager.setSystemUiVisibility(View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION);

            mFullScreenViewPager.addOnScrollListener(new RecyclerView.OnScrollListener() {
                @Override
                public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {

//                    if (newState == RecyclerView.SCROLL_STATE_SETTLING) {
//                    fullScreenActivityForAllTypeOfViewAdapter.notifyDataSetChanged();
//                    }

                    /*View itemView0 = mFullScreenViewPager.getChildAt(0);
                    if (itemView0 != null) {
                        toolbar = (Toolbar) itemView0.findViewById(R.id.toolbar);
                        show();
                    }

                    View itemView1 = mFullScreenViewPager.getChildAt(1);
                    if (itemView1 != null) {
                        toolbar = (Toolbar) itemView1.findViewById(R.id.toolbar);
                        show();
                    }

                    View itemView2 = mFullScreenViewPager.getChildAt(-1);
                    if (itemView2 != null) {
                        toolbar = (Toolbar) itemView2.findViewById(R.id.toolbar);
                        show();
                    }*/
//show();

                    mFullScreenViewPager.setSystemUiVisibility(View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION);
                    new Handler().removeCallbacks(mHidePart2Runnable);
                }

                @Override
                public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                    super.onScrolled(recyclerView, dx, dy);
                }
            });

            uFabForStorySave.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    new Permissions().onlyCheckWriteExternalStorage(FullScreenActivityForStoryAllTypeOfView.ourContext);

                    if (new Permissions().onlyCheckWriteExternalStorage(FullScreenActivityForStoryAllTypeOfView.ourContext)) {
                        if (appFullScreenTypeOfViews.get(uMediaPositionForTheSaveAndOtherOperation).type == AppConfig.story_for_picture) {
                            if ((Uri.fromFile(new File(appFullScreenTypeOfViews.get(uMediaPositionForTheSaveAndOtherOperation).media_url))).equals(uMediaURIlForTheSaveAndOtherOperation)) {
                                saveStoriesForPermanent(new File(appFullScreenTypeOfViews.get(uMediaPositionForTheSaveAndOtherOperation).media_url), uMediaURIlForTheSaveAndOtherOperation, uMediaPositionForTheSaveAndOtherOperation, AppConfig.story_for_picture);
                                readyAllViewForNewAction(onPageSelected, false);
                            } else {
                                Toast toast = Toast.makeText(FullScreenActivityForStoryAllTypeOfView.ourContext, getResources().getString(R.string.try_again_later), Toast.LENGTH_SHORT);
                                toast.setGravity(Gravity.CENTER, 0, 0);
                                toast.show();
                            }
                        } else if (appFullScreenTypeOfViews.get(uMediaPositionForTheSaveAndOtherOperation).type == AppConfig.story_for_video) {
                            if ((Uri.fromFile(new File(appFullScreenTypeOfViews.get(uMediaPositionForTheSaveAndOtherOperation).media_url))).equals(uMediaURIlForTheSaveAndOtherOperation)) {
                                saveStoriesForPermanent(new File(appFullScreenTypeOfViews.get(uMediaPositionForTheSaveAndOtherOperation).media_url), uMediaURIlForTheSaveAndOtherOperation, uMediaPositionForTheSaveAndOtherOperation, AppConfig.story_for_video);
                                readyAllViewForNewAction(onPageSelected, false);
                            } else {
                                Toast toast = Toast.makeText(FullScreenActivityForStoryAllTypeOfView.ourContext, getResources().getString(R.string.try_again_later), Toast.LENGTH_SHORT);
                                toast.setGravity(Gravity.CENTER, 0, 0);
                                toast.show();
                            }
                        }
                    }
                }
            });

            uFabForStoryShare.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    new FileShareWithinNativeDialogBox().ShareWithinTextAndVideoMessageFromDownloaded(ListOfDownloads.get(isSavedPosition), isSavedPosition, FullScreenActivityForStoryAllTypeOfView.this);
                }
            });

            mLayoutManager.setOnViewPagerListener(new OnViewPagerListener() {
                private int bigAdsShow = 0;

                @Override
                public void onInitComplete() {

                }

                @Override
                public void onPageRelease(boolean isNext, int position) {
                }

                @Override
                public void onPageSelected(int position, boolean isBottom) {
                    if (onPageSelected != position) {
                        readyAllViewForNewAction(position, true);
                    }
                    if (appFullScreenTypeOfViews.size() == (position + 1)) {
                        bigAdsShow++;
                        if (bigAdsShow >= 2) {
                            StoryGoogleInterstitialAds.ourInstance.showInterstitialAd();
                        } else {
                            StoryGoogleInterstitialAds.getInstance(FullScreenActivityForStoryAllTypeOfView.this);
                        }
                    }
                    onPageSelected = position;
                }
            });

            for (int i = 0; i < appFullScreenTypeOfViews.size(); i++) {
                if (appFullScreenTypeOfViews.get(i)._id == setCurrentItem) {
                    mFullScreenViewPager.scrollToPosition(i);
                    onPageSelected = i;
                    readyAllViewForNewAction(onPageSelected, true);
                }
            }
        }
    }

    public static int RandomNumberGenerate(int min, int max) {
        return min + (int) (Math.random() * ((max - min) + 1));
    }

    private void saveStoriesForPermanent(File sourceFileName, Uri uMediaURIlForTheSaveAndOtherOperation, int uMediaPositionForTheSaveAndOtherOperation, int story_for) {
        if (story_for == AppConfig.story_for_picture) {
            File destinationFile = new FileUtils().getRealPathOfFile(AppConfig.action_download_image, sourceFileName.getName() + "", this);
            if (new FileUtils().copyFileFromSourceToDestination(FullScreenActivityForStoryAllTypeOfView.ourContext, sourceFileName, destinationFile, false)) {
//                Log.d("Hidden", file.toString() + " AND " + destinationFile);

                AppDownload appDownload = new AppDownload();
                appDownload.publisher_name = "WhatsApp status";
                appDownload.publisher_for_what = "Saved by you.!";
                appDownload.data = sourceFileName.toString();
                appDownload.message = "";
                appDownload.media_mime_type = AppConfig.media_mime_type;
                appDownload.media_mime_type_int = AppConfig.media_mime_type_jpg;
                appDownload.width = 250;
                appDownload.height = 250;
                appDownload.status = 1;
                appDownload.media_url = destinationFile.toString();
                appDownload.time_stamp = new Date().toString();
                appDownload.type = AppConfig.post_board_downloaded_image;
                DataProvider.Companion.getInstance().addToDatabaseNewDownload(appDownload);

                Toast toast = Toast.makeText(FullScreenActivityForStoryAllTypeOfView.ourContext, "WhatsApp Image status saved...", Toast.LENGTH_SHORT);
                toast.setGravity(Gravity.CENTER, 0, 0);
                toast.show();

                SDKUtils.onVideoExport(FullScreenActivityForStoryAllTypeOfView.ourContext, destinationFile.toString());
            }
        } else if (story_for == AppConfig.story_for_video) {
            File destinationFile = new FileUtils().getRealPathOfFile(AppConfig.action_download_video, sourceFileName.getName() + "", this);
            if (new FileUtils().copyFileFromSourceToDestination(FullScreenActivityForStoryAllTypeOfView.ourContext, sourceFileName, destinationFile, false)) {
//                Log.d("Hidden", file.toString() + " AND " + destinationFile);

                AppDownload appDownload = new AppDownload();
                appDownload.publisher_name = "WhatsApp status";
                appDownload.publisher_for_what = "Saved by me.!";
                appDownload.data = sourceFileName.toString();
                appDownload.message = "";
                appDownload.media_mime_type = AppConfig.media_mime_type;
                appDownload.media_mime_type_int = AppConfig.media_mime_type_jpg;
                appDownload.width = 250;
                appDownload.height = 250;
                appDownload.status = 1;
                appDownload.media_url = destinationFile.toString();
                appDownload.time_stamp = new Date().toString();
                appDownload.type = AppConfig.post_board_downloaded_video;
                DataProvider.Companion.getInstance().addToDatabaseNewDownload(appDownload);

                Toast toast = Toast.makeText(FullScreenActivityForStoryAllTypeOfView.ourContext, "WhatsApp Video status saved...", Toast.LENGTH_SHORT);
                toast.setGravity(Gravity.CENTER, 0, 0);
                toast.show();

                SDKUtils.onVideoExport(FullScreenActivityForStoryAllTypeOfView.ourContext, destinationFile.toString());
            }
        } else {
            Toast toast = Toast.makeText(FullScreenActivityForStoryAllTypeOfView.ourContext, getResources().getString(R.string.try_again_later), Toast.LENGTH_SHORT);
            toast.setGravity(Gravity.CENTER, 0, 0);
            toast.show();
        }
    }

    @SuppressLint("RestrictedApi")
    private void readyAllViewForNewAction(int position, boolean isRefactor) {
        boolean isSaved = false;
        uMediaPositionForTheSaveAndOtherOperation = position;

        if (isRefactor) {
            releasePlayer();
        }

        if (appFullScreenTypeOfViews.get(position).type == AppConfig.story_for_picture) {
            uMediaURIlForTheSaveAndOtherOperation = Uri.fromFile(new File(appFullScreenTypeOfViews.get(position).media_url));

            if (ListOfDownloads.size() == 0) {
                uFabForStoryShare.hide();
                uFabForStorySave.show();
            }
            for (int i = 0; i < ListOfDownloads.size(); i++) {
                if (ListOfDownloads.get(i).data.equals(new File(appFullScreenTypeOfViews.get(position).media_url).toString())) {
                    isSaved = true;
                    isSavedPosition = i;
                }
            }
            if (!isSaved) {
                uFabForStoryShare.hide();
                uFabForStoryShare.postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        uFabForStorySave.show();
                    }
                }, 100);
            } else {
                uFabForStorySave.hide();
                uFabForStorySave.postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        uFabForStoryShare.show();
                    }
                }, 100);
            }

        } else if (appFullScreenTypeOfViews.get(position).type == AppConfig.story_for_video) {
            if (isRefactor) {
                uMediaURIlForTheSaveAndOtherOperation = Uri.fromFile(new File(appFullScreenTypeOfViews.get(position).media_url));
                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        prepareExoPlayerFromFileUri(uMediaURIlForTheSaveAndOtherOperation);
                    }
                }, 500);
            }

            if (ListOfDownloads.size() == 0) {
                uFabForStoryShare.hide();
                uFabForStorySave.show();
            }
            for (int i = 0; i < ListOfDownloads.size(); i++) {
                if (ListOfDownloads.get(i).data.equals(new File(appFullScreenTypeOfViews.get(position).media_url).toString())) {
                    isSaved = true;
                    isSavedPosition = i;
                }
            }
            if (!isSaved) {
                uFabForStoryShare.hide();
                uFabForStoryShare.postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        uFabForStorySave.show();
                    }
                }, 100);
            } else {
                uFabForStorySave.hide();
                uFabForStorySave.postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        uFabForStoryShare.show();
                    }
                }, 100);
            }

        } else if (appFullScreenTypeOfViews.get(position).type == AppConfig.story_for_interstitial_ad_google) {
            uFabForStorySave.hide();
            uFabForStoryShare.hide();

        } else if (appFullScreenTypeOfViews.get(position).type == AppConfig.story_for_interstitial_ad_facebook) {
            uFabForStorySave.hide();
            uFabForStoryShare.hide();

        } else {
            uFabForStorySave.hide();
            uFabForStoryShare.hide();
        }
    }

    private void hide() {
        new Handler().postDelayed(mHidePart2Runnable, 300);
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP) {
            transition = new Fade();
        } else {
            transition = new Fade();
        }
        transition.setDuration(500);
        transition.addTarget(R.id.toolbar);
        TransitionManager.beginDelayedTransition(toolbar, transition);
        toolbar.setVisibility(Toolbar.GONE);
        toolbar.postDelayed(mHidePart2Runnable, 1);
    }

    @SuppressLint("InlinedApi")
    private void show() {
        if (toolbar != null) {
            /*new Handler().postDelayed(new Runnable() {
                @Override
                public void run() {*/
//                    toolbar.setSystemUiVisibility(View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION);
//                    new Handler().removeCallbacks(mHidePart2Runnable);
                /*}
            },500);*/

            /*new Handler().postDelayed(new Runnable() {
                @Override
                public void run() {*/
            toolbar.setSystemUiVisibility(View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION);
            new Handler().removeCallbacks(mHidePart2Runnable);
            /*    }
            },300);*/

            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP) {
                transition = new Fade();
            } else {
                transition = new Fade();
            }

            transition.setDuration(500);
            transition.addTarget(R.id.toolbar);
            TransitionManager.beginDelayedTransition(toolbar, transition);
            toolbar.setVisibility(Toolbar.VISIBLE);
        }
    }

    private final Runnable mHidePart2Runnable = new Runnable() {
        @SuppressLint("InlinedApi")
        @Override
        public void run() {
            toolbar.setSystemUiVisibility(View.SYSTEM_UI_FLAG_LOW_PROFILE | View.SYSTEM_UI_FLAG_FULLSCREEN | View.SYSTEM_UI_FLAG_LAYOUT_STABLE | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION);
        }
    };

    private void showToolbarForBackPressAndOtherDetails(int position) {
        View itemView = mFullScreenViewPager.getChildAt(0);
        Toolbar toolbar = (Toolbar) itemView.findViewById(R.id.toolbar);
       /* Fade transition;
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP) {
//                            transition = new Slide(Gravity.TOP);
            transition = new Fade();
        } else {
            transition = new Fade();
        }
        transition.setDuration(1000);
        transition.addTarget(R.id.toolbar);
        TransitionManager.beginDelayedTransition((ViewGroup) itemView, transition);*/
        toolbar.setVisibility(Toolbar.VISIBLE);
    }

    private void prepareExoPlayerFromFileUri(Uri fromFile) {
        View itemView = mFullScreenViewPager.getChildAt(0);
        PlayerView uVidViewFullScreenStoryForVideo = (PlayerView) itemView.findViewById(R.id.uVidViewFullScreenStoryForVideo);
        ImageView uImgFullScreenStoryForVideoThumbnail = (ImageView) itemView.findViewById(R.id.uImgFullScreenStoryForVideoThumbnail);

        if (uVidViewFullScreenStoryForVideo != null) {
            exoPlayer = ExoPlayerFactory.newSimpleInstance(FullScreenActivityForStoryAllTypeOfView.ourContext);

            DataSpec dataSpec = new DataSpec(fromFile);
            final FileDataSource fileDataSource = new FileDataSource();

            try {
                fileDataSource.open(dataSpec);
            } catch (FileDataSource.FileDataSourceException e) {
                e.printStackTrace();
            }

            DataSource.Factory factory = new DataSource.Factory() {
                @Override
                public DataSource createDataSource() {
                    return fileDataSource;
                }
            };

            MediaSource audioSource = new ExtractorMediaSource(fileDataSource.getUri(), factory, new DefaultExtractorsFactory(), null, null);
            uVidViewFullScreenStoryForVideo.setPlayer(exoPlayer);
            exoPlayer.prepare(audioSource);
            exoPlayer.setPlayWhenReady(true);
            exoPlayer.seekTo(0);

            exoPlayer.addListener(new Player.EventListener() {
                @Override
                public void onTimelineChanged(Timeline timeline, Object manifest, int reason) {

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
                            uVidViewFullScreenStoryForVideo.setAlpha(0.5f);
                            Log.e(hashTag, "onPlayerStateChanged: Buffering ");
                            uImgFullScreenStoryForVideoThumbnail.setVisibility(ImageView.VISIBLE);
                            break;

                        case Player.STATE_ENDED:
                            exoPlayer.seekTo(0);
                            exoPlayer.setPlayWhenReady(true);
                            break;

                        case Player.STATE_IDLE:
                            break;

                        case Player.STATE_READY:
                            Log.e(hashTag, "onPlayerStateChanged: Ready ");
                            uVidViewFullScreenStoryForVideo.setVisibility(PlayerView.VISIBLE);
                            uVidViewFullScreenStoryForVideo.setAlpha(1);
                            uImgFullScreenStoryForVideoThumbnail.setVisibility(ImageView.GONE);
                            break;

                        default:
                            break;
                    }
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
        } else {
            Log.d(hashTag, "On a null object reference");
        }
    }

    public void releasePlayer() {
        if (exoPlayer != null) {
            exoPlayer.seekTo(0);
            exoPlayer.stop();
            exoPlayer.retry();
            exoPlayer.clearVideoSurface();
            exoPlayer.clearAuxEffectInfo();
            exoPlayer.stop(false);
            exoPlayer.setVolume(0);
            exoPlayer.release();
            exoPlayer = null;
        }
    }


            /*mFullScreenViewPager.setCurrentItem(setCurrentItem);
            fullScreenActivityForAllTypeOfViewAdapter.notifyDataSetChanged();

            mFullScreenViewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
                @Override
                public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {

                }

                @Override
                public void onPageSelected(int position) {
                    Log.d(hashTag, position + " onPageSelected ");
                    fullScreenActivityForAllTypeOfViewAdapter.releasePlayer();
                    readyAllViewForNewAction(position);

                    if (appFullScreenTypeOfViews.size() == (position + 1)) {
                        Toast.makeText(FullScreenActivityForStoryAllTypeOfView.ourContext, "Big ads", Toast.LENGTH_SHORT).show();
                    }

                }

                @Override
                public void onPageScrollStateChanged(int state) {

                }
            });*/

            /*uFabForStorySave.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
//                    fullScreenActivityForAllTypeOfViewAdapter.releasePlayerStart();
                }
            });

            for (int i = 0; i < appFullScreenTypeOfViews.size(); i++) {
                if (appFullScreenTypeOfViews.get(i)._id == setCurrentItem) {
                    mFullScreenViewPager.setCurrentItem(i);
                }
            }*/

            /*mFullScreenViewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
                private int bigAdsShow = 0;

                @Override
                public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {

                }

                @Override
                public void onPageSelected(int position) {
                    releasePlayer();

                    if (appFullScreenTypeOfViews.size() == (position + 1)) {
                        bigAdsShow++;
                        if (bigAdsShow >= 2) {
                            Toast.makeText(FullScreenActivityForStoryAllTypeOfView.this, "Big ads", Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onPageScrollStateChanged(int state) {

                }
            });*/

            /*mFullScreenViewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
                private int bigAdsShow = 0;

                @Override
                public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {

                }

                @Override
                public void onPageSelected(int position) {
                    releasePlayer();
                    playVideo(position);

                    if (appFullScreenTypeOfViews.size() == (position + 1)) {
                        bigAdsShow++;
                        if (bigAdsShow >= 2) {
                            Toast.makeText(FullScreenActivityForStoryAllTypeOfView.this, "Big ads", Toast.LENGTH_SHORT).show();
                        }
                    }
                }

                @Override
                public void onPageScrollStateChanged(int state) {

                }
            });

            mFullScreenViewPager.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {

                }
            });*/

            /*mRecyclerView = (RecyclerView) findViewById(R.id.uFullScreenViewPager);
            ViewPagerLayoutManager mLayoutManager = new ViewPagerLayoutManager(this, OrientationHelper.HORIZONTAL);

            mRecyclerView.setLayoutManager(mLayoutManager);
            mRecyclerView.setAdapter(fullScreenActivityForAllTypeOfViewAdapter);
            fullScreenActivityForAllTypeOfViewAdapter.notifyDataSetChanged();*/

            /*mRecyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() {
                @Override
                public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
                    if (newState == RecyclerView.SCROLL_STATE_IDLE) {
                        fullScreenActivityForAllTypeOfViewAdapter.notifyDataSetChanged();
                    }
                }

                @Override
                public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                    super.onScrolled(recyclerView, dx, dy);
                }
            });

            for (int i = 0; i < fullScreenActivityForAllTypeOfViewAdapter.appFullScreenTypeOfViews.size(); i++) {
                if ((i % 4) == 0) {
                    fullScreenActivityForAllTypeOfViewAdapter.appFullScreenTypeOfViews.add(i, new AppFullScreenTypeOfView(1000, AppConfig.story_for_interstitial_ad_facebook));
                    fullScreenActivityForAllTypeOfViewAdapter.notifyDataSetChanged();
                }
            }

            for (int i = 0; i < fullScreenActivityForAllTypeOfViewAdapter.appFullScreenTypeOfViews.size(); i++) {
                if (fullScreenActivityForAllTypeOfViewAdapter.appFullScreenTypeOfViews.get(i)._id == setCurrentItem) {
                    Log.d("Hidden", fullScreenActivityForAllTypeOfViewAdapter.appFullScreenTypeOfViews.get(i)._id + " _id " + setCurrentItem + " setCurrentItem " + i);
                    mRecyclerView.scrollToPosition(i);
                    playVideo(i);
                }
            }

            mRecyclerView.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public boolean onLongClick(View v) {
                    fullScreenActivityForAllTypeOfViewAdapter.notifyDataSetChanged();
                    return false;
                }
            });

            mLayoutManager.setOnViewPagerListener(new OnViewPagerListener() {
                private int bigAdsShow = 0;

                @Override
                public void onInitComplete() {
                    releasePlayer();
//                    playVideo(0);
                }

                @Override
                public void onPageRelease(boolean b, int position) {

                }

                @Override
                public void onPageSelected(int position, boolean b) {
                    releasePlayer();
                    playVideo(position);

                    if (fullScreenActivityForAllTypeOfViewAdapter.appFullScreenTypeOfViews.size() == (position + 1)) {
                        bigAdsShow++;
                        if (bigAdsShow >= 2) {
                            Toast.makeText(FullScreenActivityForStoryAllTypeOfView.this, "Big ads", Toast.LENGTH_SHORT).show();
                        }
                    }
                }
            });*/
//        }
//    }

    /*private void readyAllViewForNewAction(int position) {
        if (appFullScreenTypeOfViews.get(position).type == AppConfig.story_for_picture) {
            uFabForStorySave.show();

        } else if (appFullScreenTypeOfViews.get(position).type == AppConfig.story_for_video) {
            new Handler().postDelayed(new Runnable() {
                @Override
                public void run() {
                    fullScreenActivityForAllTypeOfViewAdapter.prepareExoPlayerFromFileUri(Uri.fromFile(new File(appFullScreenTypeOfViews.get(position).media_url)));
                }
            }, 1000);

            *//*new Handler(Looper.getMainLooper()).post(new Runnable() {
                @Override
                public void run() {
                }
            });*//*
            uFabForStorySave.show();

        } else if (appFullScreenTypeOfViews.get(position).type == AppConfig.story_for_interstitial_ad_google) {
            uFabForStorySave.hide();

        } else if (appFullScreenTypeOfViews.get(position).type == AppConfig.story_for_interstitial_ad_facebook) {
            uFabForStorySave.hide();

        } else {

        }
    }*/

   /* @SuppressLint("SetTextI18n")
    private void playVideo(int position) {
        fullScreenActivityForAllTypeOfViewAdapter.notifyDataSetChanged();

        if (fullScreenActivityForAllTypeOfViewAdapter.appFullScreenTypeOfViews.get(position).type == AppConfig.story_for_picture) {
            *//*fullScreenActivityForAllTypeOfViewAdapter.notifyDataSetChanged();
            new Handler(Looper.getMainLooper()).post(new Runnable() {
                @Override
                public void run() {
                    fullScreenActivityForAllTypeOfViewAdapter.notifyDataSetChanged();
                }
            });*//*
            uFabForStorySave.show();

        } else if (fullScreenActivityForAllTypeOfViewAdapter.appFullScreenTypeOfViews.get(position).type == AppConfig.story_for_video) {
            new Handler(Looper.getMainLooper()).post(new Runnable() {
                @Override
                public void run() {
                    prepareExoPlayerFromFileUri(Uri.fromFile(new File(fullScreenActivityForAllTypeOfViewAdapter.appFullScreenTypeOfViews.get(position).media_url)));
                }
            });
            uFabForStorySave.show();

        } else if (fullScreenActivityForAllTypeOfViewAdapter.appFullScreenTypeOfViews.get(position).type == AppConfig.story_for_interstitial_ad_google) {
//            Toast.makeText(ourContext, "Ads", Toast.LENGTH_SHORT).show();
            uFabForStorySave.hide();

        } else {

        }
    }*/

    /*private void prepareExoPlayerFromFileUri(Uri uri) {
        try {
//            View itemView = mFullScreenViewPager.getChildAt(0);
//            PlayerView uVidViewFullScreenStoryForVideo = (PlayerView) itemView.findViewById(R.id.uVidViewFullScreenStoryForVideo);
//            ImageView uImgFullScreenStoryForVideoThumbnail = (ImageView) itemView.findViewById(R.id.uImgFullScreenStoryForVideoThumbnail);

            *//*Glide.with(FullScreenActivityForStoryAllTypeOfView.ourContext)
                    .load(uri).apply(new RequestOptions().optionalCenterCrop())
                    .into(uImgFullScreenStoryForVideoThumbnail);*//*

            exoPlayer = ExoPlayerFactory.newSimpleInstance(FullScreenActivityForStoryAllTypeOfView.ourContext);

//            exoPlayer.addListener(eventListener);
//            exoPlayer.release();
//            exoPlayer = null;

            DataSpec dataSpec = new DataSpec(uri);
            final FileDataSource fileDataSource = new FileDataSource();
            try {
                fileDataSource.open(dataSpec);
            } catch (FileDataSource.FileDataSourceException e) {
                e.printStackTrace();
            }

            DataSource.Factory factory = new DataSource.Factory() {
                @Override
                public DataSource createDataSource() {
                    return fileDataSource;
                }
            };

            MediaSource audioSource = new ExtractorMediaSource(fileDataSource.getUri(), factory, new DefaultExtractorsFactory(), null, null);
            fullScreenActivityForAllTypeOfViewAdapter.uVidViewFullScreenStoryForVideo.setPlayer(exoPlayer);
            exoPlayer.prepare(audioSource);
            exoPlayer.setPlayWhenReady(true);
            exoPlayer.seekTo(0);

            exoPlayer.addListener(new Player.EventListener() {
                @Override
                public void onTimelineChanged(Timeline timeline, Object manifest, int reason) {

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
                            fullScreenActivityForAllTypeOfViewAdapter.uVidViewFullScreenStoryForVideo.setAlpha(0.5f);
                            Log.e(hashTag, "onPlayerStateChanged: Buffering ");
                            fullScreenActivityForAllTypeOfViewAdapter.uImgFullScreenStoryForVideoThumbnail.setVisibility(ImageView.VISIBLE);
                            break;

                        case Player.STATE_ENDED:
                            exoPlayer.seekTo(0);
                            exoPlayer.setPlayWhenReady(true);
                            break;

                        case Player.STATE_IDLE:
                            break;

                        case Player.STATE_READY:
                            Log.e(hashTag, "onPlayerStateChanged: Ready ");
                            fullScreenActivityForAllTypeOfViewAdapter.uVidViewFullScreenStoryForVideo.setVisibility(PlayerView.VISIBLE);
                            fullScreenActivityForAllTypeOfViewAdapter.uVidViewFullScreenStoryForVideo.setAlpha(1);
                            fullScreenActivityForAllTypeOfViewAdapter.uImgFullScreenStoryForVideoThumbnail.setVisibility(ImageView.GONE);
                            break;

                        default:
                            break;
                    }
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
        } catch (Exception ex) {
            Log.d(hashTag, ex.getMessage() + " AND " + ex.toString());
            new Handler(Looper.getMainLooper()).post(new Runnable() {
                @Override
                public void run() {
                    prepareExoPlayerFromFileUri(uri);
                }
            });
        }
    }*/

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        switch (item.getItemId()) {
            case android.R.id.home:
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                    finishAfterTransition();
                } else {
                    finish();
                }
            default:
                return super.onOptionsItemSelected(item);
        }
    }

    private boolean isPlaying() {
        return exoPlayer != null
                && exoPlayer.getPlaybackState() != Player.STATE_ENDED
                && exoPlayer.getPlaybackState() != Player.STATE_IDLE
                && exoPlayer.getPlayWhenReady();
    }

    private void pausePlayer() {
//        if (isPlaying()) {
        if (exoPlayer != null) {
            exoPlayer.setPlayWhenReady(false);
            exoPlayer.getPlaybackState();
        }
//        }
    }

    private void startPlayer() {
//        if (isPlaying()) {
        if (exoPlayer != null) {
            exoPlayer.setPlayWhenReady(true);
            exoPlayer.getPlaybackState();
        }
//        }
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        startPlayer();
    }

    @Override
    protected void onStop() {
        super.onStop();
        pausePlayer();
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        releasePlayer();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        releasePlayer();
    }
}

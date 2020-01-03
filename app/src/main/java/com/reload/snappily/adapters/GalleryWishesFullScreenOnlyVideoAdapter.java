package com.reload.snappily.adapters;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Debug;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager.widget.PagerAdapter;

import com.bumptech.glide.Glide;
import com.facebook.ads.Ad;
import com.facebook.ads.AdError;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.MediaView;
import com.facebook.ads.NativeAd;
import com.facebook.ads.NativeAdBase;
import com.facebook.ads.NativeAdLayout;
import com.facebook.ads.NativeAdListener;
import com.google.android.exoplayer2.DefaultLoadControl;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.google.android.exoplayer2.ExoPlayerFactory;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.SimpleExoPlayer;
import com.google.android.exoplayer2.database.DatabaseProvider;
import com.google.android.exoplayer2.database.ExoDatabaseProvider;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.trackselection.TrackSelector;
import com.google.android.exoplayer2.ui.PlayerView;
import com.google.android.exoplayer2.upstream.DefaultHttpDataSourceFactory;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.upstream.cache.CacheDataSourceFactory;
import com.google.android.exoplayer2.upstream.cache.LeastRecentlyUsedCacheEvictor;
import com.google.android.exoplayer2.upstream.cache.SimpleCache;
import com.google.android.exoplayer2.util.Util;
import com.rd.veuisdk.ae.model.AETemplateInfo;
import com.reload.snappily.MainActivity;
import com.reload.snappily.MainActivity;
import com.reload.snappily.R;
import com.reload.snappily.ads.DownloadInterstitialAds;
import com.reload.snappily.ads.DownloadInterstitialAdsFacebook;
import com.reload.snappily.configs.ApiConfig;
import com.reload.snappily.configs.AppConfig;
import com.reload.snappily.connections.RetrofitConnection;
import com.reload.snappily.databases.DataProvider;
import com.reload.snappily.layouts.AllTypeOfViews;
import com.reload.snappily.libs.AdvTextView;
import com.reload.snappily.libs.OnTapListener;
import com.reload.snappily.models.GalleryWishesPost;
import com.reload.snappily.services.FileDownloaderWithinNativeNotificationIntentService;
import com.reload.snappily.services.FileShareWithinNativeDialogBox;
import com.reload.snappily.services.Permissions;
import com.reload.snappily.session.SessionManager;
import com.sackcentury.shinebuttonlib.ShineButton;
import com.snappily.models.AppDownload;
import com.snappily.utils.AppUtils;
import com.videoplayer.Jzvd;
import com.videoplayer.JzvdStd;

import org.jetbrains.annotations.NotNull;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class GalleryWishesFullScreenOnlyVideoAdapter extends PagerAdapter {
    private final MainActivity ourContext;
    private final ArrayList<GalleryWishesPost.Result> appGalleryWishesFullScreenPosts;
    private View inflate;
    private String hashTag = GalleryWishesFullScreenOnlyVideoAdapter.class.getSimpleName();

    public static GalleryWishesFullScreenOnlyVideoAdapter getInstance(MainActivity ourContext, ArrayList<GalleryWishesPost.Result> appGalleryWishesFullScreenPosts, String justName) {
        return new GalleryWishesFullScreenOnlyVideoAdapter(ourContext, appGalleryWishesFullScreenPosts, justName);
    }

    private GalleryWishesFullScreenOnlyVideoAdapter(MainActivity ourContext, ArrayList<GalleryWishesPost.Result> appGalleryWishesFullScreenPosts, String justName) {
        this.ourContext = ourContext;
        this.appGalleryWishesFullScreenPosts = appGalleryWishesFullScreenPosts;
    }

    @NonNull
    @Override
    public Object instantiateItem(@NonNull ViewGroup container, int position) {
        LayoutInflater layoutInflater = (LayoutInflater) MainActivity.ourContext.getSystemService(Context.LAYOUT_INFLATER_SERVICE);

        GalleryWishesPost.Result result = appGalleryWishesFullScreenPosts.get(position);

        if (result.type == AppConfig.gallery_post_description_with_single_video) {
            assert layoutInflater != null;
            inflate = layoutInflater.inflate(R.layout.layout_gallery_wishes_full_screen_single_video, container, false);

            AdvTextView uTxtMusicAlbumName = (AdvTextView) inflate.findViewById(R.id.uTxtMusicAlbumName);
            ImageView uImgFullScreenSingleVideoThumbnail = (ImageView) inflate.findViewById(R.id.uImgFullScreenSingleVideoThumbnail);
            AdvTextView uTxtPostMessage = (AdvTextView) inflate.findViewById(R.id.uTxtPostMessage);
            ShineButton uImgGalleryPostLike = (ShineButton) inflate.findViewById(R.id.uImgGalleryPostLike);
            AdvTextView uTxtGalleryPostLike = (AdvTextView) inflate.findViewById(R.id.uTxtGalleryPostLike);
            LinearLayout uLinearLayoutGalleryPostDownload = (LinearLayout) inflate.findViewById(R.id.uLinearLayoutGalleryPostDownload);
            ImageView uImgGalleryPostDownload = (ImageView) inflate.findViewById(R.id.uImgGalleryPostDownload);
            AdvTextView uTxtGalleryPostDownload = (AdvTextView) inflate.findViewById(R.id.uTxtGalleryPostDownload);
            ImageView uImgGalleryPostShare = (ImageView) inflate.findViewById(R.id.uImgGalleryPostShare);
            LinearLayout uLinearLayoutGalleryPostShare = (LinearLayout) inflate.findViewById(R.id.uLinearLayoutGalleryPostShare);
            AdvTextView uTxtGalleryPostShare = (AdvTextView) inflate.findViewById(R.id.uTxtGalleryPostShare);
            AdvTextView uTxtGalleryPostComment = (AdvTextView) inflate.findViewById(R.id.uTxtGalleryPostComment);
            PlayerView playerView = (PlayerView) inflate.findViewById(R.id.playerView);

            try {
                if (MainActivity.ourContext != null) {
                    Glide.with(MainActivity.ourContext)
                            .load(ApiConfig.parseUrl(result.media_thumbnail_base_url + result.media_thumbnail_short_url))
                            .into(uImgFullScreenSingleVideoThumbnail);
                }
            } catch (Exception ignored) {

            }

            uTxtPostMessage.setEmojiText(result.message + "", 16, 17);

            uImgGalleryPostLike.setChecked(result.is_liked);


            /*Cache cache = AppConfig.getCache();
            DefaultRenderersFactory defaultRenderersFactory = new DefaultRenderersFactory(MainActivity.ourContext);
            TrackSelector trackSelector = new DefaultTrackSelector();
            DefaultLoadControl loadControl = new DefaultLoadControl.Builder().setBufferDurationsMs(AppConfig.MIN_BUFFER_DURATION, AppConfig.MAX_BUFFER_DURATION, AppConfig.MIN_PLAYBACK_START_BUFFER, AppConfig.MIN_PLAYBACK_RESUME_BUFFER).createDefaultLoadControl();
            SimpleExoPlayer player = ExoPlayerFactory.newSimpleInstance(MainActivity.ourContext, defaultRenderersFactory, trackSelector, loadControl);
//                        player = ExoPlayerFactory.newSimpleInstance(MainActivity.ourContext, trackSelector, loadControl);
//                        player = ExoPlayerFactory.newSimpleInstance(MainActivity.ourContext, new DefaultTrackSelector());
            playerView.setPlayer(player);
            player.setVolume(0f);
            player.setPlayWhenReady(true);
            player.setRepeatMode(Player.REPEAT_MODE_ALL);

            String contentUrl = ApiConfig.parseUrl(AppConfig.appGalleryWishesFullScreenPosts.get(position).media_base_url + "" + AppConfig.appGalleryWishesFullScreenPosts.get(position).media_short_url);
            playVideoFromUrl(player, contentUrl);*/


            if (result.count_likes > 0) {
                uTxtGalleryPostLike.setEmojiText(new AppUtils().getConvertDecimalFormat(result.count_likes) + "", 16, 17);
            } else {
                uTxtGalleryPostLike.setEmojiText("Like", 16, 17);
            }

            if (result.count_downloads > 0) {
                uTxtGalleryPostDownload.setEmojiText(new AppUtils().getConvertDecimalFormat(result.count_downloads) + "", 16, 17);
            } else {
                uTxtGalleryPostDownload.setEmojiText("Download", 12, 12);
            }

            if (result.count_shares > 0) {
                uTxtGalleryPostShare.setEmojiText(new AppUtils().getConvertDecimalFormat(result.count_shares) + "", 16, 17);

            } else {
                uTxtGalleryPostShare.setEmojiText("Share", 16, 17);
            }

            if (result.count_comments > 0) {
                uTxtGalleryPostComment.setEmojiText(new AppUtils().getConvertDecimalFormat(result.count_comments) + "", 16, 17);
            } else {
                uTxtGalleryPostComment.setEmojiText("Comment", 12, 12);
            }

            uTxtMusicAlbumName.setTextForMarquee(result.music_album_name + "");
            try {
                uTxtMusicAlbumName.postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        uTxtMusicAlbumName.setSelected(true);
                    }
                }, 1000);
            } catch (Exception ignored) {
            }

            uImgGalleryPostDownload.setOnClickListener(new OnTapListener() {
                @Override
                public void onTapClick(View v) {
                    uLinearLayoutGalleryPostDownload.startAnimation(AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.anim_for_all_click));

                    if (new Permissions().onlyCheckWriteExternalStorage(MainActivity.ourContext)) {
                        if (!result.is_download_updated) {
                            result.count_downloads = result.count_downloads + 1;
                            if (result.count_downloads > 0) {
                                uTxtGalleryPostDownload.setTextSize(17);
                                uTxtGalleryPostDownload.setText(new AppUtils().getConvertDecimalFormat(result.count_downloads) + "");
                            } else {
                                uTxtGalleryPostDownload.setEmojiText("Download", 12, 12);
                            }
                        }

                        AppDownload appDownload = new AppDownload();
                        appDownload.publisher_name = result.publisher_name;
                        appDownload.publisher_for_what = result.publisher_for_what;
                        appDownload.data = result.data;
                        appDownload.message = result.message;
                        appDownload.media_mime_type = result.media_mime_type;
                        appDownload.media_mime_type_int = result.media_mime_type_int;
                        appDownload.width = result.width;
                        appDownload.height = result.height;
                        appDownload.status = result.status;
                        appDownload.type = AppConfig.post_board_downloaded_video;

                        FileDownloaderWithinNativeNotificationIntentService.startDownloadIntentServiceForGalleryWishes(MainActivity.ourContext, appDownload, AppConfig.post_board_download_action_video, result.media_base_url, result.media_short_url, result.media_mime_type, result.message);

                        Toast toast = Toast.makeText(MainActivity.ourContext, "Please, Wait.. Its downloading.", Toast.LENGTH_LONG);
                        toast.setGravity(Gravity.CENTER, 0, 0);
                        toast.show();

                        AsyncTask.execute(new Runnable() {
                            @Override
                            public void run() {
                                if (!result.is_download_updated) {
                                    result.is_download_updated = true;
                                    new RetrofitConnection(com.snappily.configs.ApiConfig.api_server_remote_url).getGalleryWishesIncreaseDownloadValue(result._id).enqueue(new Callback<ResponseBody>() {
                                        @Override
                                        public void onResponse(@NotNull Call<ResponseBody> call, @NotNull Response<ResponseBody> response) {
                                            if (response.isSuccessful() && response.body() != null) {
                                                Log.d("Hidden", "Download...");
                                                result.is_download_updated = true;
                                            }
                                        }

                                        @Override
                                        public void onFailure(@NotNull Call<ResponseBody> call, @NotNull Throwable t) {
                                            Log.d(hashTag, call.toString() + " AND " + t.getMessage() + " and " + t.toString());
                                        }
                                    });
                                }
                            }
                        });
                    }

                    if (1 == AppConfig.RandomNumberGenerate(1, 2)) {
                        DownloadInterstitialAdsFacebook.getInstance(MainActivity.ourContext);
                    } else {
                        DownloadInterstitialAds.getInstance(MainActivity.ourContext).showInterstitialAd();
                    }
                }
            });

            uImgGalleryPostShare.setOnClickListener(new OnTapListener() {
                @Override
                public void onTapClick(View v) {
                    uLinearLayoutGalleryPostShare.startAnimation(AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.anim_for_all_click));

                    if (new Permissions().onlyCheckWriteExternalStorage(MainActivity.ourContext)) {
                        if (!result.is_share_updated) {
                            result.count_shares = result.count_shares + 1;
                            uTxtGalleryPostShare.setText(new AppUtils().getConvertDecimalFormat(result.count_shares) + "");
                        }

                        new FileShareWithinNativeDialogBox().InitRetrofitForDownloadingAndAfterShareTheFile(AppConfig.post_board_download_action_video, result.media_base_url, result.media_short_url, result.media_mime_type, result.message, MainActivity.ourContext);

                        Toast toast = Toast.makeText(MainActivity.ourContext, "Please, Wait.. Its being prepared for share.", Toast.LENGTH_LONG);
                        toast.setGravity(Gravity.CENTER, 0, 0);
                        toast.show();

                        AsyncTask.execute(new Runnable() {
                            @Override
                            public void run() {
                                if (!result.is_share_updated) {
                                    result.is_share_updated = true;
                                    new RetrofitConnection(com.snappily.configs.ApiConfig.api_server_remote_url).getGalleryWishesIncreaseShareValue(result._id).enqueue(new Callback<ResponseBody>() {
                                        @Override
                                        public void onResponse(@NotNull Call<ResponseBody> call, @NotNull Response<ResponseBody> response) {
                                            if (response.isSuccessful() && response.body() != null) {
                                                Log.d("Hidden", "Shared...");
                                                result.is_share_updated = true;
                                            }
                                        }

                                        @Override
                                        public void onFailure(@NotNull Call<ResponseBody> call, @NotNull Throwable t) {
                                            Log.d(hashTag, call.toString() + " AND " + t.getMessage() + " and " + t.toString());
                                        }
                                    });
                                }
                            }
                        });
                    }
                }
            });

            uImgGalleryPostLike.setOnCheckStateChangeListener(new ShineButton.OnCheckedChangeListener() {
                @Override
                public void onCheckedChanged(View view, boolean checked) {
                    if (SessionManager.getInstance(MainActivity.ourContext).isLoggedIn()) {
                        if (!checked) {
                            result.is_liked = false;
                            result.count_likes = result.count_likes - 1;
                            uTxtGalleryPostLike.setText(new AppUtils().getConvertDecimalFormat(result.count_likes) + "");
                            DataProvider.Companion.getInstance().setRecordForGalleryWishesPostFromDatabaseHelper(result);

//                        fullScreenVideoViewAdapter.notifyDataSetChanged();

                        } else {
                            result.is_liked = true;
                            result.count_likes = result.count_likes + 1;
                            uTxtGalleryPostLike.setText(new AppUtils().getConvertDecimalFormat(result.count_likes) + "");
                            DataProvider.Companion.getInstance().setRecordForGalleryWishesPostFromDatabaseHelper(result);
//                        fullScreenVideoViewAdapter.notifyDataSetChanged();

                            AsyncTask.execute(new Runnable() {
                                @Override
                                public void run() {
                                    if (!result.is_like_updated) {
                                        new RetrofitConnection(com.snappily.configs.ApiConfig.api_server_remote_url).getGalleryWishesIncreaseLikeValue(result._id).enqueue(new Callback<ResponseBody>() {
                                            @Override
                                            public void onResponse(@NotNull Call<ResponseBody> call, @NotNull Response<ResponseBody> response) {
                                                if (response.isSuccessful() && response.body() != null) {
                                                    Log.d("Hidden", "Liked...");
                                                    result.is_like_updated = true;
                                                }
                                            }

                                            @Override
                                            public void onFailure(@NotNull Call<ResponseBody> call, @NotNull Throwable t) {
                                                Log.d(hashTag, call.toString() + " AND " + t.getMessage() + " and " + t.toString());
                                            }
                                        });
                                    }
                                }
                            });
                        }
                    } else {
                        Jzvd.goOnPlayOnPause();
                        result.is_liked = false;
                        uImgGalleryPostLike.setChecked(result.is_liked);
                        AppConfig.startLoginForMainActivity();
                        //MainActivity.ourContext.setPauseCurrentVideo();
                    }
                }
            });

            inflate.setTag("myview" + position);
            container.addView(inflate);
            return inflate;

        } else if (result.type == AppConfig.gallery_post_description_with_single_mv) {
            assert layoutInflater != null;
            inflate = layoutInflater.inflate(R.layout.layout_gallery_wishes_full_screen_single_mv, container, false);

            TextView aeTvTitle = (TextView) inflate.findViewById(R.id.aeTvTitle);
            ImageView uImgFullScreenSingleVideoThumbnail = (ImageView) inflate.findViewById(R.id.uImgFullScreenSingleVideoThumbnail);
            TextView aeMedia = (TextView) inflate.findViewById(R.id.aeMedia);

            AETemplateInfo var17 = new AETemplateInfo();
            var17.I(result.media_file_base_url + result.media_file_short_url);
            var17.mine(result.media_thumbnail_base_url + result.media_thumbnail_short_url);
            var17.acknowledge(result.message);
            var17.darkness("1569320358");
            var17.This((float) result.width / (float) result.height);
            var17.thing(result.media_base_url + result.media_short_url);
            var17.This(result.picture_need, result.text_need, result.video_need);

            aeTvTitle.setText(result.message);

            This(aeMedia, var17);

            Glide.with(MainActivity.ourContext)
                    .load(ApiConfig.parseUrl(result.media_thumbnail_base_url + result.media_thumbnail_short_url))
                    .into(uImgFullScreenSingleVideoThumbnail);

            inflate.setTag("myview" + position);
            container.addView(inflate);
            return inflate;

        } else if (result.type == AppConfig.gallery_post_description_with_single_native_ads_native_facebook) {
            assert layoutInflater != null;
            inflate = layoutInflater.inflate(R.layout.layout_gallery_wishes_full_screen_single_native_ads_facebook_1, container, false);


            CardView uCardViewMainForGalleryPost = (CardView) inflate.findViewById(R.id.uCardViewMainForGalleryPost);

            LinearLayout adChoicesContainer = (LinearLayout) inflate.findViewById(R.id.ad_choices_container);

            MediaView nativeAdIcon = (MediaView) inflate.findViewById(R.id.native_ad_icon);
            AdvTextView nativeAdTitle = (AdvTextView) inflate.findViewById(R.id.native_ad_title);
            AdvTextView nativeAdBody = (AdvTextView) inflate.findViewById(R.id.uTxtPostMessage);
            MediaView nativeAdMedia = (MediaView) inflate.findViewById(R.id.native_ad_media);
            TextView sponsoredLabel = (TextView) inflate.findViewById(R.id.native_ad_sponsored_label);

            NativeAdLayout nativeAdLayout = (NativeAdLayout) inflate.findViewById(R.id.native_ad_container);

            TextView nativeAdSocialContext = (TextView) inflate.findViewById(R.id.native_ad_social_context);
            Button nativeAdCallToAction = (Button) inflate.findViewById(R.id.native_ad_call_to_action);


            NativeAd nativeAd = new NativeAd(MainActivity.ourContext, MainActivity.ourContext.getResources().getString(R.string.ads_for_gallery_tile_facebook_native_ads_native_1_2));

            nativeAd.setAdListener(new NativeAdListener() {
                @Override
                public void onMediaDownloaded(Ad ad) {
                    if (nativeAd == ad) {
                    }
                }

                @Override
                public void onError(Ad ad, AdError adError) {
                }

                @Override
                public void onAdLoaded(Ad ad) {
                    if (nativeAd == null || nativeAd != ad) {
                        return;
                    }

                    nativeAd.unregisterView();

                    if (adChoicesContainer != null) {
                        AdOptionsView adOptionsView = new AdOptionsView(MainActivity.ourContext, nativeAd, nativeAdLayout);
                        adChoicesContainer.removeAllViews();
                        adChoicesContainer.addView(adOptionsView, 0);
                    }

                    nativeAdSocialContext.setText(nativeAd.getAdSocialContext());
                    nativeAdCallToAction.setText(nativeAd.getAdCallToAction());
                    nativeAdCallToAction.setVisibility(Button.VISIBLE);
                    nativeAdCallToAction.setVisibility(nativeAd.hasCallToAction() ? View.VISIBLE : View.INVISIBLE);
                    nativeAdTitle.setEmojiText(nativeAd.getAdvertiserName(), 17, 18);
                    nativeAdBody.setEmojiText(nativeAd.getAdBodyText(), 14, 15);
                    sponsoredLabel.setText(nativeAd.getSponsoredTranslation());

                    List<View> clickableViews = new ArrayList<>();
                    clickableViews.add(nativeAdIcon);
                    clickableViews.add(nativeAdMedia);
                    clickableViews.add(nativeAdCallToAction);

                    nativeAd.registerViewForInteraction(
                            nativeAdLayout,
                            nativeAdMedia,
                            nativeAdIcon,
                            clickableViews);

                    NativeAdBase.NativeComponentTag.tagView(nativeAdIcon, NativeAdBase.NativeComponentTag.AD_ICON);
                    NativeAdBase.NativeComponentTag.tagView(nativeAdTitle, NativeAdBase.NativeComponentTag.AD_TITLE);
                    NativeAdBase.NativeComponentTag.tagView(nativeAdBody, NativeAdBase.NativeComponentTag.AD_BODY);
                    NativeAdBase.NativeComponentTag.tagView(nativeAdSocialContext, NativeAdBase.NativeComponentTag.AD_SOCIAL_CONTEXT);
                    NativeAdBase.NativeComponentTag.tagView(nativeAdCallToAction, NativeAdBase.NativeComponentTag.AD_CALL_TO_ACTION);

                    nativeAd.setOnTouchListener(new View.OnTouchListener() {
                        @SuppressLint("ClickableViewAccessibility")
                        @Override
                        public boolean onTouch(View view, MotionEvent event) {
                            if (event.getAction() == MotionEvent.ACTION_DOWN) {
                                int i = view.getId();
                                if (i == R.id.native_ad_call_to_action) {
                                } else if (i == R.id.native_ad_media) {
                                } else {
                                }
                            }
                            return false;
                        }
                    });
                }

                @Override
                public void onAdClicked(Ad ad) {
                }

                @Override
                public void onLoggingImpression(Ad ad) {
                }
            });

            nativeAd.loadAd();

            inflate.setTag("myview" + position);
            container.addView(inflate);
            return inflate;

        } else {
            assert layoutInflater != null;
            inflate = layoutInflater.inflate(R.layout.layout_gallery_post_no_layout, container, false);


            inflate.setTag("myview" + position);
            container.addView(inflate);
            return inflate;
        }
    }

    private void playVideoFromUrl(SimpleExoPlayer player, String contentUrl) {
        MediaSource contentMediaSource = AppConfig.buildMediaSource(Uri.parse(contentUrl));
        player.seekTo(player.getContentPosition());
        player.prepare(contentMediaSource);
    }

    private String getUserAgent() {
        try {
            PackageManager packageManager = MainActivity.ourContext.getPackageManager();
            PackageInfo info = packageManager.getPackageInfo(MainActivity.ourContext.getPackageName(), 0);
            String appName = info.applicationInfo.loadLabel(packageManager).toString();
            return Util.getUserAgent(MainActivity.ourContext, appName);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
        return Util.getUserAgent(MainActivity.ourContext, "Snappily");
    }

    private void This(TextView aeMedia, AETemplateInfo mine) {
        int var1 = 1;
        StringBuilder var2 = new StringBuilder();
        if (mine.darkness() > 0) {
            var2.append(var1).append(". ").append(MainActivity.ourContext.getString(com.rd.veuisdk.R.string.ae_media_word, new Object[]{mine.darkness()})).append(" \n");
            ++var1;
        }

        if (mine.of() > 0) {
            var2.append(var1).append(". ").append(MainActivity.ourContext.getString(com.rd.veuisdk.R.string.ae_media_image, new Object[]{mine.of()})).append(" \n");
            ++var1;
        }

        if (mine.I() > 0) {
            var2.append(var1).append(". ").append(MainActivity.ourContext.getString(com.rd.veuisdk.R.string.ae_mode_media, new Object[]{mine.I()})).append(" \n");
            ++var1;
        }

        aeMedia.setText(var2.toString());
    }

    @Override
    public int getCount() {
        return appGalleryWishesFullScreenPosts.size();
    }


    @Override
    public boolean isViewFromObject(@NonNull View view, @NonNull Object obj) {
        return view == obj;
    }


    @Override
    public void destroyItem(@NonNull ViewGroup container, int position, @NonNull Object object) {
        View view = (View) object;
        container.removeView(view);
    }
}

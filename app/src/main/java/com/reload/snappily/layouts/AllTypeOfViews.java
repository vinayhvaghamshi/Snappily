package com.reload.snappily.layouts;

/*
 * Created by Administer on 24 December 2018.
 *
 * Copyright (C) 2018 Reload Inc.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

import android.annotation.SuppressLint;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.net.Uri;

import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.app.ActivityOptionsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.appcompat.app.AlertDialog;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.exoplayer2.offline.Download;
import com.reload.snappily.GalleryWishesFullScreenOnlyVideoActivity_1;
import com.reload.snappily.adapters.MainPostNewOnTimePostAdapter;
import com.reload.snappily.ads.BackgroundInterstitialAds;
import com.reload.snappily.ads.BackgroundInterstitialAdsFacebook;
import com.reload.snappily.ads.DownloadInterstitialAds;
import com.reload.snappily.ads.DownloadInterstitialAdsFacebook;
import com.reload.snappily.libs.constraintlayout.IAdvRecyclerView;
import com.videoplayer.*;

import de.hdodenhof.circleimageview.CircleImageView;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import android.os.AsyncTask;
import android.os.Build;
import android.os.Handler;
import android.transition.Fade;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.util.Log;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.*;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions;
import com.bumptech.glide.request.RequestOptions;
import com.dingmouren.layoutmanagergroup.skidright.SkidRightLayoutManager;
import com.facebook.ads.Ad;
import com.facebook.ads.AdChoicesView;
import com.facebook.ads.AdError;
import com.facebook.ads.AdListener;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.AdSize;
import com.facebook.ads.AdView;
import com.facebook.ads.InstreamVideoAdListener;
import com.facebook.ads.InstreamVideoAdView;
import com.facebook.ads.MediaView;
import com.facebook.ads.MediaViewListener;
import com.facebook.ads.NativeAd;
import com.facebook.ads.NativeAdBase;
import com.facebook.ads.NativeAdLayout;
import com.facebook.ads.NativeAdListener;
import com.facebook.ads.NativeAdScrollView;
import com.facebook.ads.NativeAdView;
import com.facebook.ads.NativeAdsManager;
import com.github.chrisbanes.photoview.PhotoView;
import com.google.android.exoplayer2.ui.PlayerView;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.VideoController;
import com.google.android.gms.ads.VideoOptions;
import com.google.android.gms.ads.formats.NativeAdOptions;
import com.google.android.gms.ads.formats.UnifiedNativeAd;
import com.google.android.gms.ads.formats.UnifiedNativeAdView;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.rd.veuisdk.ae.model.AETemplateInfo;
import com.reload.snappily.FullScreenActivityForStoryAllTypeOfView;
import com.reload.snappily.GalleryWishesFullScreenOnlyVideoActivity;
import com.reload.snappily.adapters.FullScreenActivityForAllTypeOfViewRecyclerViewAdapter;
import com.reload.snappily.adapters.GalleryWishesFullScreenOnlyVideoAdapter;
import com.reload.snappily.adapters.MainPostWhatsAppStoriesAdapter;
import com.reload.snappily.adapters.MainPostWhatsAppStoriesWesternAdapter;
import com.reload.snappily.adapters.MorePostAdapter;
import com.reload.snappily.connections.RetrofitConnection;
import com.reload.snappily.databases.DataProvider;
import com.reload.snappily.libs.AdvImageView;
import com.reload.snappily.libs.recyclerview.AdvRecyclerView;
import com.reload.snappily.libs.recyclerview.CardSliderLayoutManager;
import com.reload.snappily.libs.recyclerview.CardSnapHelper;
import com.reload.snappily.models.AppFullScreenTypeOfView;
import com.reload.snappily.BuildConfig;
import com.reload.snappily.adapters.DashBoardTitleSuggestionAdapter;
import com.reload.snappily.fragments.BestWishesFragment;
import com.reload.snappily.fragments.DownloadedFragment;
import com.reload.snappily.fragments.TrendingFragment;
import com.reload.snappily.services.FileDownloaderWithinNativeNotificationIntentService;
import com.reload.snappily.FullScreenPictureViewActivity;
import com.reload.snappily.MainActivity;
import com.reload.snappily.MoreVideoDetails;
import com.reload.snappily.R;
import com.reload.snappily.adapters.LiveChatMultiplePictureAdapter;
import com.reload.snappily.adapters.MainPostBoardAdapter;
import com.reload.snappily.adapters.MoreVideoDetailsAdapter;
import com.reload.snappily.adapters.OtherMultiplePictureWithOldStyleSliderPagerAdapter;
import com.reload.snappily.configs.*;
import com.reload.snappily.fragments.AboutUsFragment;
import com.reload.snappily.fragments.AppNavigation;
import com.reload.snappily.fragments.AssistantFragment;
import com.reload.snappily.fragments.ContactUsFragment;
import com.reload.snappily.fragments.GalleryFragment;
import com.reload.snappily.libs.AdvTextView;
import com.reload.snappily.libs.AdvViewPager;
import com.reload.snappily.models.GalleryWishesPost;
import com.reload.snappily.libs.OnTapListener;
import com.reload.snappily.models.*;
import com.reload.snappily.services.FileShareWithinNativeDialogBox;
import com.reload.snappily.services.Permissions;
import com.reload.snappily.session.SessionManager;
import com.snappily.models.AppDownload;
import com.snappily.utils.AppUtils;
import com.snappily.utils.DateUtils;

import com.sackcentury.shinebuttonlib.ShineButton;

import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;


public class AllTypeOfViews {
    private static final String hashTag = AllTypeOfViews.class.getSimpleName();

    private static MainActivity getOurContext() {
        return MainActivity.ourContext;
    }

    public static class adsLiveChatMessageHolder extends RecyclerView.ViewHolder {
        public adsLiveChatMessageHolder(View inflate) {
            super(inflate);
        }

        public void onBindView(AppMessages appMessages, int position) {

        }
    }

    public static class ChgDateLiveChatMessageHolder extends RecyclerView.ViewHolder {
        private final TextView mTvNxTDateTime;
//        private final ShineButton po_image1;

        public ChgDateLiveChatMessageHolder(View inflate) {
            super(inflate);
            mTvNxTDateTime = inflate.findViewById(R.id.uTvNxTDateTime);
//            po_image1 = (ShineButton) inflate.findViewById(R.id.po_image1);
        }

        public void onBindView(AppMessages appMessages, int position) {
            Date mDate = new Date(appMessages.timestamp);
            mTvNxTDateTime.setText(DateUtils.getdd_MMMMDateFormat().format(mDate));

            mTvNxTDateTime.setOnClickListener(new OnTapListener() {
                @Override
                public void onTapClick(View v) {

                }
            });
        }
    }

    public static class PictureLiveChatMessageHolder extends RecyclerView.ViewHolder {
        private final ImageView mImgImGMessage;
        private final FrameLayout mImageLeft;
        private final FrameLayout mImageRight;
        private final TextView mTvTimeMessage;
        private final LinearLayout mLL_Message_list_row;
        private final ConstraintLayout mConstraintLayout;
        private final ConstraintLayout uConstraintChatItemShare;
        private final ImageView uImgChatItemShare;
        private final ConstraintLayout uRelativeLayout;

        public PictureLiveChatMessageHolder(View inflate) {
            super(inflate);
            uRelativeLayout = inflate.findViewById(R.id.uRelativeLayout);

            mImgImGMessage = inflate.findViewById(R.id.uImgImGMessage);
            mTvTimeMessage = inflate.findViewById(R.id.uTvTimeMessage);

            mLL_Message_list_row = inflate.findViewById(R.id.LL_Message_list_row);
            mConstraintLayout = inflate.findViewById(R.id.constraintLayout);

            mImageLeft = inflate.findViewById(R.id.uImageLeft);
            mImageRight = inflate.findViewById(R.id.uImageRight);

            uConstraintChatItemShare = inflate.findViewById(R.id.uConstraintChatItemShare);
            uImgChatItemShare = inflate.findViewById(R.id.uImgChatItemShare);
        }

        public void onBindView(final AppMessages appMessages, final int position) {
            if (appMessages.key_from_me == AppConfig.key_send_from_me) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) mLL_Message_list_row.getLayoutParams();
                layoutParams.gravity = Gravity.END;
                mImageRight.setVisibility(ImageView.VISIBLE);
                mImageLeft.setVisibility(ImageView.GONE);
                mConstraintLayout.setBackgroundResource(R.drawable.xml_live_chat_background_message_send);

            } else {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) mLL_Message_list_row.getLayoutParams();
                layoutParams.gravity = Gravity.START;
                mImageRight.setVisibility(ImageView.GONE);
                mImageLeft.setVisibility(ImageView.VISIBLE);
                mConstraintLayout.setBackgroundResource(R.drawable.xml_live_chat_background_message_from);
            }

            Date date12 = new Date(appMessages.timestamp);
            mTvTimeMessage.setText(DateUtils.getHHmmDateFormat().format(date12));

            Glide.with(MainActivity.ourContext)
                    .load(appMessages.media_url)
                    .into(mImgImGMessage);

            uConstraintChatItemShare.setOnClickListener(new OnTapListener() {
                @Override
                public void onTapClick(View v) {
                    uImgChatItemShare.startAnimation(AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.anim_for_all_click));

                    AppDownload appDownload = new AppDownload();
                    appDownload.publisher_name = MainActivity.ourContext.getResources().getString(R.string.assistant_name);
                    appDownload.publisher_for_what = MainActivity.ourContext.getResources().getString(R.string.assistant_for_what);
                    appDownload.data = "No data";
                    appDownload.message = "No message";
                    appDownload.media_mime_type = appMessages.media_mime_type;
                    appDownload.media_mime_type_int = appMessages.media_mime_type_int;
                    appDownload.width = 1200;
                    appDownload.height = 800;
                    appDownload.status = 1;
                    appDownload.type = AppConfig.post_board_downloaded_image;

                    FileDownloaderWithinNativeNotificationIntentService.startDownloadIntentService(appDownload, AppConfig.post_board_download_action_image, appMessages.media_base_url, appMessages.media_sort_url, appMessages.media_mime_type, "", MainActivity.ourContext);
                }
            });

            mImgImGMessage.setOnClickListener(new OnTapListener() {
                @Override
                public void onTapClick(View v) {
//                    mImgImGMessage.startAnimation(AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.anim_for_all_click));
                    if (Build.VERSION.SDK_INT < 21) {
                        Intent intent = new Intent(MainActivity.ourContext, FullScreenPictureViewActivity.class);
                        intent.putExtra("imageUrl", appMessages.media_url);
                        intent.putExtra("imageBaseUrl", appMessages.media_base_url);
                        intent.putExtra("imageSortUrl", appMessages.media_sort_url);
                        MainActivity.ourContext.startActivity(intent);
                    } else {
                        Intent intent = new Intent(MainActivity.ourContext, FullScreenPictureViewActivity.class);
                        intent.putExtra("imageUrl", appMessages.media_url);
                        intent.putExtra("imageBaseUrl", appMessages.media_base_url);
                        intent.putExtra("imageSortUrl", appMessages.media_sort_url);
                        ActivityOptionsCompat options = ActivityOptionsCompat.makeSceneTransitionAnimation(MainActivity.ourContext, v, MainActivity.ourContext.getString(R.string.transition_test));
                        MainActivity.ourContext.startActivity(intent, options.toBundle());
                    }
                }
            });
        }
    }

    public static class LocationLiveChatMessageHolder extends RecyclerView.ViewHolder {
        public LocationLiveChatMessageHolder(View inflate) {
            super(inflate);
        }

        public void onBindView(AppMessages appMessages, int position) {

        }
    }

    public static class LiveLocationLiveChatMessageHolder extends RecyclerView.ViewHolder {
        public LiveLocationLiveChatMessageHolder(View inflate) {
            super(inflate);
        }

        public void onBindView(AppMessages appMessages, int position) {

        }
    }

    public static class ToTextLiveChatMessageHolder extends RecyclerView.ViewHolder {
        private final AdvTextView mTvTxTMessage1;
        private final AdvTextView mTvTxTMessage2;
        private final TextView mTvTimeMessage;
        private final LinearLayout mLL_Message_list_row;
        private final FrameLayout mImageLeft;
        private final FrameLayout mImageRight;
        private final ConstraintLayout mConstraintLayout;
        private final ConstraintLayout mConstraintLongPress;
        private final ConstraintLayout mConstraintLongSelection;

        public ToTextLiveChatMessageHolder(View inflate) {
            super(inflate);
            mTvTxTMessage1 = inflate.findViewById(R.id.uTvTxTMessage1);
            mTvTxTMessage2 = inflate.findViewById(R.id.uTvTxTMessage2);
            mTvTimeMessage = inflate.findViewById(R.id.uTvTimeMessage);

            mLL_Message_list_row = inflate.findViewById(R.id.LL_Message_list_row);
            mConstraintLayout = inflate.findViewById(R.id.constraintLayout);
            mConstraintLongPress = inflate.findViewById(R.id.uConstraintLongPress);
            mConstraintLongSelection = inflate.findViewById(R.id.uConstraintLongSelection);

            mImageLeft = inflate.findViewById(R.id.uImageLeft);
            mImageRight = inflate.findViewById(R.id.uImageRight);
        }

        public void onBindView(final AppMessages appMessages, int position) {
            if (appMessages.key_from_me == AppConfig.key_send_from_me) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) mLL_Message_list_row.getLayoutParams();
                layoutParams.gravity = Gravity.END;
                mImageRight.setVisibility(ImageView.VISIBLE);
                mImageLeft.setVisibility(ImageView.GONE);
                mConstraintLayout.setBackgroundResource(R.drawable.xml_live_chat_background_message_send);

            }

            if (appMessages.status == AppConfig.message_for_text_to) {
                if (appMessages.data.length() <= 25) {
                    mTvTxTMessage1.setVisibility(TextView.VISIBLE);
                    mTvTxTMessage1.setText(appMessages.data);
                    mTvTxTMessage2.setVisibility(TextView.GONE);
                } else {
                    mTvTxTMessage2.setVisibility(TextView.VISIBLE);
                    mTvTxTMessage2.setText(appMessages.data);
                    mTvTxTMessage1.setVisibility(TextView.GONE);
                }
            }
            mConstraintLayout.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Log.d(hashTag, appMessages.data + "");
                }
            });

            Date date12 = new Date(appMessages.timestamp);
            mTvTimeMessage.setText(DateUtils.getHHmmDateFormat().format(date12));

            /*mConstraintLayout.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public boolean onLongClick(View v) {
                    mConstraintLongSelection.setBackgroundResource(R.color.colorChatListLongSelection);
                    return false;
                }
            });

            mConstraintLongPress.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public boolean onLongClick(View v) {
                    mConstraintLongSelection.setBackgroundResource(R.color.colorChatListLongSelection);
                    return false;
                }
            });*/
        }
    }

    public static class FromTextLiveChatMessageHolder extends RecyclerView.ViewHolder {
        private final AdvTextView mTvTxTMessage1;
        private final AdvTextView mTvTxTMessage2;
        private final TextView mTvTimeMessage;
        private final LinearLayout mLL_Message_list_row;
        private final FrameLayout mImageLeft;
        private final FrameLayout mImageRight;
        private final ConstraintLayout mConstraintLayout;
        private final ConstraintLayout mConstraintLongPress;
        private final ConstraintLayout mConstraintLongSelection;

        public FromTextLiveChatMessageHolder(View inflate) {
            super(inflate);
            mTvTxTMessage1 = inflate.findViewById(R.id.uTvTxTMessage1);
            mTvTxTMessage2 = inflate.findViewById(R.id.uTvTxTMessage2);
            mTvTimeMessage = inflate.findViewById(R.id.uTvTimeMessage);

            mLL_Message_list_row = inflate.findViewById(R.id.LL_Message_list_row);
            mConstraintLayout = inflate.findViewById(R.id.constraintLayout);
            mConstraintLongPress = inflate.findViewById(R.id.uConstraintLongPress);
            mConstraintLongSelection = inflate.findViewById(R.id.uConstraintLongSelection);

            mImageLeft = inflate.findViewById(R.id.uImageLeft);
            mImageRight = inflate.findViewById(R.id.uImageRight);
        }

        public void onBindView(final AppMessages appMessages, int position) {
            if (appMessages.key_from_me == AppConfig.key_received_from_me) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) mLL_Message_list_row.getLayoutParams();
                layoutParams.gravity = Gravity.START;
                mImageRight.setVisibility(ImageView.GONE);
                mImageLeft.setVisibility(ImageView.VISIBLE);
                mConstraintLayout.setBackgroundResource(R.drawable.xml_live_chat_background_message_from);
            }

            if (appMessages.status == AppConfig.message_for_text_from) {
                if (appMessages.data.length() <= 25) {
                    mTvTxTMessage1.setVisibility(TextView.VISIBLE);
                    mTvTxTMessage1.setText(appMessages.data);
                    mTvTxTMessage2.setVisibility(TextView.GONE);
                } else {
                    mTvTxTMessage2.setVisibility(TextView.VISIBLE);
                    mTvTxTMessage2.setText(appMessages.data);
                    mTvTxTMessage1.setVisibility(TextView.GONE);
                }
            }
            mConstraintLayout.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Log.d(hashTag, appMessages.data + "");
                }
            });

            Date date12 = new Date(appMessages.timestamp);
            mTvTimeMessage.setText(DateUtils.getHHmmDateFormat().format(date12));

           /* mConstraintLayout.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public boolean onLongClick(View v) {
                    mConstraintLongSelection.setBackgroundResource(R.color.colorChatListLongSelection);
                    return false;
                }
            });

            mConstraintLongPress.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public boolean onLongClick(View v) {
                    mConstraintLongSelection.setBackgroundResource(R.color.colorChatListLongSelection);
                    return false;
                }
            });*/
        }
    }

    public static class MultiplePictureLiveChatMessageHolder extends RecyclerView.ViewHolder {
        private final RecyclerView uReviewLiveChatMessageForMultiplePicture;
        private final FrameLayout mImageLeft;
        private final FrameLayout mImageRight;
        private final TextView mTvTimeMessage;
        private final LinearLayout mLL_Message_list_row;
        private final ConstraintLayout mConstraintLayout;
        private SkidRightLayoutManager skidRightLayoutManager;

        public MultiplePictureLiveChatMessageHolder(View inflate) {
            super(inflate);
            mTvTimeMessage = inflate.findViewById(R.id.uTvTimeMessage);

            mLL_Message_list_row = inflate.findViewById(R.id.LL_Message_list_row);
            mConstraintLayout = inflate.findViewById(R.id.constraintLayout);

            mImageLeft = inflate.findViewById(R.id.uImageLeft);
            mImageRight = inflate.findViewById(R.id.uImageRight);

            uReviewLiveChatMessageForMultiplePicture = inflate.findViewById(R.id.uReviewLiveChatMessageForMultiplePicture);
        }

        public void onBindView(AppMessages appMessages, int position) {
            if (appMessages.key_from_me == AppConfig.key_send_from_me) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) mLL_Message_list_row.getLayoutParams();
                layoutParams.gravity = Gravity.END;
                mImageRight.setVisibility(ImageView.VISIBLE);
                mImageLeft.setVisibility(ImageView.GONE);
                mConstraintLayout.setBackgroundResource(R.drawable.xml_live_chat_background_message_send);

            } else {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) mLL_Message_list_row.getLayoutParams();
                layoutParams.gravity = Gravity.START;
                mImageRight.setVisibility(ImageView.GONE);
                mImageLeft.setVisibility(ImageView.VISIBLE);
                mConstraintLayout.setBackgroundResource(R.drawable.xml_live_chat_background_message_from);
            }

            Date date12 = new Date(appMessages.timestamp);
            mTvTimeMessage.setText(DateUtils.getHHmmDateFormat().format(date12));

            ArrayList<MultiplePictureMessage> multiplePictureMessages = new ArrayList<>();

            try {
                JSONObject jsonObject = new JSONObject("{\"images\": [\"https://www.w3schools.com/w3images/fjords.jpg\",\"https://www.w3schools.com/w3images/fjords.jpg\",\"http://profilepicturesdp.com/wp-content/uploads/2018/06/alone-girl-in-rain-images-for-whatsapp-dp-9.jpg\",\"https://images.indianexpress.com/2018/07/whatsapp_759_new4.jpg\"]}");

                JSONArray images = jsonObject.getJSONArray("images");
//                for (int i = 0; i < images.length(); i++) {
                for (int i = 0; i < images.length(); i++) {
                    multiplePictureMessages.add(new MultiplePictureMessage(images.get(i).toString(), 25, AppConfig.message_for_multiple_picture));
                }

                skidRightLayoutManager = new SkidRightLayoutManager(1.20f, 0.85f);

                final LiveChatMultiplePictureAdapter liveChatMultiplePictureAdapter = new LiveChatMultiplePictureAdapter(multiplePictureMessages, MainActivity.ourContext);
                uReviewLiveChatMessageForMultiplePicture.setLayoutManager(skidRightLayoutManager);
                uReviewLiveChatMessageForMultiplePicture.setAdapter(liveChatMultiplePictureAdapter);

                uReviewLiveChatMessageForMultiplePicture.setOnFlingListener(null);
//                }

                //                final MultiplePictureLiveChatMessageAdapter multiplePictureLiveChatMessageAdapter = new MultiplePictureLiveChatMessageAdapter(multiplePictureMessages, MainActivity.ourContext);
//                uViewPagerForMultiplePicture.setAdapter(multiplePictureLiveChatMessageAdapter);
//                multiplePictureLiveChatMessageAdapter.notifyDataSetChanged();

            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }


    //For PostBoard....
    //text With Multiple Image Western Style Post Board Holder
    public static class textWithMultipleImageWesternStylePostBoardHolder extends RecyclerView.ViewHolder {
        private final RecyclerView uReviewPostBoardTextWithMultiplePicture;
        private final TextView uTxtPostLikes;
        private final ShineButton uImgPostLike;
        private final ConstraintLayout uConstraintLayoutPostBoardMultiplePictureNext;
        private final ConstraintLayout uConstraintLayoutPostBoardMultiplePicturePrevious;
        private final ImageView uImgPostComments;
        private final TextView uTxtPostComments;
        private final ImageView uImgPostShares;
        private final TextView uTxtPostShares;
        private final AdvTextView uTxtPostMessage;
        private final AdvTextView uTxtPostUpName;
        private final AdvTextView uTxtPostUpForWhat;

        public textWithMultipleImageWesternStylePostBoardHolder(View inflate) {
            super(inflate);
            uTxtPostLikes = inflate.findViewById(R.id.uTxtPostLikes);
            uImgPostLike = inflate.findViewById(R.id.uImgPostLike);

            uImgPostComments = inflate.findViewById(R.id.uImgPostComments);
            uTxtPostComments = inflate.findViewById(R.id.uTxtPostComments);

            uImgPostShares = inflate.findViewById(R.id.uImgPostShares);
            uTxtPostShares = inflate.findViewById(R.id.uTxtPostShares);

            uTxtPostMessage = inflate.findViewById(R.id.uTxtPostMessage);

            uTxtPostUpName = inflate.findViewById(R.id.uTxtPostUpName);
            uTxtPostUpForWhat = inflate.findViewById(R.id.uTxtPostUpForWhat);

            uConstraintLayoutPostBoardMultiplePictureNext = inflate.findViewById(R.id.uConstraintLayoutPostBoardMultiplePictureNext);
            uConstraintLayoutPostBoardMultiplePicturePrevious = inflate.findViewById(R.id.uConstraintLayoutPostBoardMultiplePicturePrevious);

            uReviewPostBoardTextWithMultiplePicture = inflate.findViewById(R.id.uReviewPostBoardTextWithMultiplePicture);
        }

        public void onBindView(MainPostBoardAdapter mainPostBoardAdapter, ArrayList<BestWishesPost.Result> fullAppPosts, BestWishesPost.Result appPost, int position) {
            // For Likes
            setForLikesForUpdatedPostForUser(mainPostBoardAdapter, fullAppPosts, appPost, position, uImgPostLike, uTxtPostLikes);

            // For Comments
            setForCommentsForUpdatedPostForUser(mainPostBoardAdapter, fullAppPosts, appPost, position, uImgPostComments, uTxtPostComments);

            // For Shares
            setForSharesForUpdatedPostForUser(mainPostBoardAdapter, fullAppPosts, appPost, position, uImgPostShares, uTxtPostShares);

            // For Message
            uTxtPostMessage.setText(appPost.message);

            uTxtPostUpName.setText(appPost.publisher_name);
            uTxtPostUpForWhat.setText(appPost.publisher_for_what);

            uReviewPostBoardTextWithMultiplePicture.setHasFixedSize(false);
            final OtherMultiplePictureAdapter otherMultiplePictureAdapter = new OtherMultiplePictureAdapter(appPost, MainActivity.ourContext);
//            final OtherMultiplePictureAdapter otherMultiplePictureAdapter = new OtherMultiplePictureAdapter(appPost,appPost.other_media_url, MainActivity.ourContext);

            otherMultiplePictureAdapter.OtherMediaUrls = new java.util.ArrayList<BestWishesPost.Result.OtherMediaUrl>();
            otherMultiplePictureAdapter.OtherMediaUrls.clear();

            otherMultiplePictureAdapter.OtherMediaUrls = appPost.other_media_url;

            SkidRightLayoutManager skidRightLayoutManager = new SkidRightLayoutManager(1.20f, 0.85f);
            uReviewPostBoardTextWithMultiplePicture.setLayoutManager(skidRightLayoutManager);
            uReviewPostBoardTextWithMultiplePicture.setAdapter(otherMultiplePictureAdapter);
            uReviewPostBoardTextWithMultiplePicture.setOnFlingListener(null);
            otherMultiplePictureAdapter.notifyDataSetChanged();

            uReviewPostBoardTextWithMultiplePicture.setNestedScrollingEnabled(false);

            new Handler().post(new Runnable() {
                @Override
                public void run() {
                    skidRightLayoutManager.scrollToPosition(appPost.to_scroll);
                }
            });

            uConstraintLayoutPostBoardMultiplePictureNext.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (appPost.to_scroll < (appPost.other_media_url.size() - 1)) {
                        ++appPost.to_scroll;
                        skidRightLayoutManager.scrollToPosition(appPost.to_scroll);
                    }
                }
            });

            uConstraintLayoutPostBoardMultiplePicturePrevious.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (appPost.to_scroll > 0) {
                        --appPost.to_scroll;
                        skidRightLayoutManager.scrollToPosition(appPost.to_scroll);
                    }
                }
            });
        }
    }

    //text With Multiple Image Old Style Post Board Holder
    public static class textWithMultipleImageOldStylePostBoardHolder extends RecyclerView.ViewHolder {
        private final TextView uTxtPostLikes;
        private final ShineButton uImgPostLike;
        private final AdvViewPager uAdvViewPagerPostBoardTextWithMultiplePictureWithOldStyle;
        private final ConstraintLayout uConstraintLayoutPostBoardMultiplePictureNext;
        private final ConstraintLayout uConstraintLayoutPostBoardMultiplePicturePrevious;
        private final ImageView uImgPostComments;
        private final TextView uTxtPostComments;
        private final ImageView uImgPostShares;
        private final TextView uTxtPostShares;
        private final AdvTextView uTxtPostMessage;
        private final AdvTextView uTxtPostUpName;
        private final AdvTextView uTxtPostUpForWhat;

        public textWithMultipleImageOldStylePostBoardHolder(View inflate) {
            super(inflate);
            uTxtPostLikes = inflate.findViewById(R.id.uTxtPostLikes);
            uImgPostLike = inflate.findViewById(R.id.uImgPostLike);

            uImgPostComments = inflate.findViewById(R.id.uImgPostComments);
            uTxtPostComments = inflate.findViewById(R.id.uTxtPostComments);

            uImgPostShares = inflate.findViewById(R.id.uImgPostShares);
            uTxtPostShares = inflate.findViewById(R.id.uTxtPostShares);

            uTxtPostMessage = inflate.findViewById(R.id.uTxtPostMessage);

            uTxtPostUpName = inflate.findViewById(R.id.uTxtPostUpName);
            uTxtPostUpForWhat = inflate.findViewById(R.id.uTxtPostUpForWhat);

            uConstraintLayoutPostBoardMultiplePictureNext = inflate.findViewById(R.id.uConstraintLayoutPostBoardMultiplePictureNext);
            uConstraintLayoutPostBoardMultiplePicturePrevious = inflate.findViewById(R.id.uConstraintLayoutPostBoardMultiplePicturePrevious);

            uAdvViewPagerPostBoardTextWithMultiplePictureWithOldStyle = inflate.findViewById(R.id.uAdvViewPagerPostBoardTextWithMultiplePictureWithOldStyle);
        }

        public void onBindView(MainPostBoardAdapter mainPostBoardAdapter, ArrayList<BestWishesPost.Result> fullAppPosts, BestWishesPost.Result appPost, int position) {
            // For Likes
            setForLikesForUpdatedPostForUser(mainPostBoardAdapter, fullAppPosts, appPost, position, uImgPostLike, uTxtPostLikes);

            // For Comments
            setForCommentsForUpdatedPostForUser(mainPostBoardAdapter, fullAppPosts, appPost, position, uImgPostComments, uTxtPostComments);

            // For Shares
            setForSharesForUpdatedPostForUser(mainPostBoardAdapter, fullAppPosts, appPost, position, uImgPostShares, uTxtPostShares);

            // For Message
            uTxtPostMessage.setText(appPost.message);
            uTxtPostUpName.setText(appPost.publisher_name);
            uTxtPostUpForWhat.setText(appPost.publisher_for_what);

            final OtherMultiplePictureWithOldStyleSliderPagerAdapter otherMultiplePictureWithOldStyleSliderPagerAdapter = new OtherMultiplePictureWithOldStyleSliderPagerAdapter(appPost, appPost.other_media_url, MainActivity.ourContext);

            uAdvViewPagerPostBoardTextWithMultiplePictureWithOldStyle.setAdapter(otherMultiplePictureWithOldStyleSliderPagerAdapter);
            uAdvViewPagerPostBoardTextWithMultiplePictureWithOldStyle.addOnPageChangeListener(new AdvViewPager.OnPageChangeListener() {
                @Override
                public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {

                }

                @Override
                public void onPageSelected(int position) {
                    appPost.to_scroll = position;
                }

                @Override
                public void onPageScrollStateChanged(int state) {

                }
            });

            otherMultiplePictureWithOldStyleSliderPagerAdapter.notifyDataSetChanged();

            uAdvViewPagerPostBoardTextWithMultiplePictureWithOldStyle.setCurrentItem(appPost.to_scroll);

            uConstraintLayoutPostBoardMultiplePictureNext.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (uAdvViewPagerPostBoardTextWithMultiplePictureWithOldStyle.getCurrentItem() < (otherMultiplePictureWithOldStyleSliderPagerAdapter.getCount() - 1)) {
                        uAdvViewPagerPostBoardTextWithMultiplePictureWithOldStyle.setCurrentItem(uAdvViewPagerPostBoardTextWithMultiplePictureWithOldStyle.getCurrentItem() + 1);
                    }
                }
            });

            uConstraintLayoutPostBoardMultiplePicturePrevious.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (uAdvViewPagerPostBoardTextWithMultiplePictureWithOldStyle.getCurrentItem() > 0) {
                        uAdvViewPagerPostBoardTextWithMultiplePictureWithOldStyle.setCurrentItem(uAdvViewPagerPostBoardTextWithMultiplePictureWithOldStyle.getCurrentItem() - 1);
                    }
                }
            });
        }
    }

    //text With Single Image Post Board Holder
    public static class textWithSingleImagePostBoardHolder extends RecyclerView.ViewHolder {
        private final PhotoView uImgPostImageOrDetail;
        private final ConstraintLayout uConstraintPostImageOrDetail;
        private final ConstraintSet set;
        private final TextView uTxtPostLikes;
        private final ShineButton uImgPostLike;
        private final ImageView uImgPostComments;
        private final TextView uTxtPostComments;
        private final ImageView uImgPostShares;
        private final TextView uTxtPostShares;
        private final AdvTextView uTxtPostMessage;
        private final ConstraintLayout uConstraintPostImageDownload;
        private final ImageView uConstraintPostImageDownloadImage;
        private final AdvTextView uTxtPostUpName;
        private final AdvTextView uTxtPostUpForWhat;

        public textWithSingleImagePostBoardHolder(View inflate) {
            super(inflate);
            uTxtPostLikes = inflate.findViewById(R.id.uTxtPostLikes);
            uImgPostLike = inflate.findViewById(R.id.uImgPostLike);

            uImgPostComments = inflate.findViewById(R.id.uImgPostComments);
            uTxtPostComments = inflate.findViewById(R.id.uTxtPostComments);

            uImgPostShares = inflate.findViewById(R.id.uImgPostShares);
            uTxtPostShares = inflate.findViewById(R.id.uTxtPostShares);

            uTxtPostMessage = inflate.findViewById(R.id.uTxtPostMessage);

            uTxtPostUpName = inflate.findViewById(R.id.uTxtPostUpName);
            uTxtPostUpForWhat = inflate.findViewById(R.id.uTxtPostUpForWhat);

            uConstraintPostImageOrDetail = inflate.findViewById(R.id.uConstraintPostImageOrDetail);
            uImgPostImageOrDetail = inflate.findViewById(R.id.uImgPostImageOrDetail);

            uConstraintPostImageDownload = inflate.findViewById(R.id.uConstraintPostImageDownload);
            uConstraintPostImageDownloadImage = inflate.findViewById(R.id.uConstraintPostImageDownloadImage);

            set = new ConstraintSet();
        }

        public void onBindView(MainPostBoardAdapter mainPostBoardAdapter, ArrayList<BestWishesPost.Result> fullAppPosts, BestWishesPost.Result appPost, int position) {
            // For Likes
            setForLikesForUpdatedPostForUser(mainPostBoardAdapter, fullAppPosts, appPost, position, uImgPostLike, uTxtPostLikes);

            // For Comments
            setForCommentsForUpdatedPostForUser(mainPostBoardAdapter, fullAppPosts, appPost, position, uImgPostComments, uTxtPostComments);

            // For Shares
            setForSharesForUpdatedPostForUser(mainPostBoardAdapter, fullAppPosts, appPost, position, uImgPostShares, uTxtPostShares);

            // For Message
            uTxtPostMessage.setText(appPost.message);

            uTxtPostUpName.setText(appPost.publisher_name);
            uTxtPostUpForWhat.setText(appPost.publisher_for_what);

            Glide.with(MainActivity.ourContext)
                    .load(appPost.media_url)
                    .into(uImgPostImageOrDetail);

            String posterRatio = String.format(Locale.ENGLISH, "%d:%d", appPost.width, appPost.height);
            set.clone(uConstraintPostImageOrDetail);
            set.setDimensionRatio(uImgPostImageOrDetail.getId(), posterRatio);
            set.applyTo(uConstraintPostImageOrDetail);

            uImgPostImageOrDetail.setOnClickListener(new OnTapListener() {
                @Override
                public void onTapClick(View v) {
                    uConstraintPostImageOrDetail.startAnimation(AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.anim_for_all_click));
                    if (Build.VERSION.SDK_INT < 21) {
                        Intent intent = new Intent(MainActivity.ourContext, FullScreenPictureViewActivity.class);
                        intent.putExtra("imageUrl", appPost.media_url);
                        intent.putExtra("imageBaseUrl", appPost.media_base_url);
                        intent.putExtra("imageSortUrl", appPost.media_short_url);
                        MainActivity.ourContext.startActivity(intent);
                    } else {
                        Intent intent = new Intent(MainActivity.ourContext, FullScreenPictureViewActivity.class);
                        intent.putExtra("imageUrl", appPost.media_url);
                        intent.putExtra("imageBaseUrl", appPost.media_base_url);
                        intent.putExtra("imageSortUrl", appPost.media_short_url);
                        ActivityOptionsCompat options = ActivityOptionsCompat.makeSceneTransitionAnimation(MainActivity.ourContext, v, MainActivity.ourContext.getString(R.string.transition_test));
                        MainActivity.ourContext.startActivity(intent, options.toBundle());
                    }
                }
            });

            uConstraintPostImageDownload.setOnClickListener(new OnTapListener() {
                @Override
                public void onTapClick(View v) {
                    uConstraintPostImageDownloadImage.startAnimation(AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.anim_for_all_click));

                    AppDownload appDownload = new AppDownload();
                    appDownload.publisher_name = appPost.publisher_name;
                    appDownload.publisher_for_what = appPost.publisher_for_what;
                    appDownload.data = appPost.data;
                    appDownload.message = appPost.message;
                    appDownload.media_mime_type = appPost.media_mime_type;
                    appDownload.media_mime_type_int = appPost.media_mime_type_int;
                    appDownload.width = appPost.width;
                    appDownload.height = appPost.height;
                    appDownload.status = appPost.status;
                    appDownload.type = AppConfig.post_board_downloaded_image;

                    FileDownloaderWithinNativeNotificationIntentService.startDownloadIntentService(appDownload, AppConfig.post_board_download_action_image, appPost.media_base_url, appPost.media_short_url, appPost.media_mime_type, appPost.message, MainActivity.ourContext);
                }
            });
        }
    }

    public static class textOnlyPostBoardHolder extends RecyclerView.ViewHolder {
        private final AdvTextView uTxtPostMessage;
        private final TextView uTxtPostLikes;
        private final ShineButton uImgPostLike;
        private final ImageView uImgPostComments;
        private final TextView uTxtPostComments;
        private final ImageView uImgPostShares;
        private final TextView uTxtPostShares;
        private final AdvTextView uTxtPostUpName;
        private final AdvTextView uTxtPostUpForWhat;

        public textOnlyPostBoardHolder(View inflate) {
            super(inflate);
            uTxtPostLikes = inflate.findViewById(R.id.uTxtPostLikes);
            uImgPostLike = inflate.findViewById(R.id.uImgPostLike);

            uImgPostComments = inflate.findViewById(R.id.uImgPostComments);
            uTxtPostComments = inflate.findViewById(R.id.uTxtPostComments);

            uImgPostShares = inflate.findViewById(R.id.uImgPostShares);
            uTxtPostShares = inflate.findViewById(R.id.uTxtPostShares);

            uTxtPostMessage = inflate.findViewById(R.id.uTxtPostMessage);
            uTxtPostUpName = inflate.findViewById(R.id.uTxtPostUpName);
            uTxtPostUpForWhat = inflate.findViewById(R.id.uTxtPostUpForWhat);
        }

        public void onBindView(MainPostBoardAdapter mainPostBoardAdapter, ArrayList<BestWishesPost.Result> fullAppPosts, BestWishesPost.Result appPost, int position) {
            // For Likes
            setForLikesForUpdatedPostForUser(mainPostBoardAdapter, fullAppPosts, appPost, position, uImgPostLike, uTxtPostLikes);

            // For Comments
            setForCommentsForUpdatedPostForUser(mainPostBoardAdapter, fullAppPosts, appPost, position, uImgPostComments, uTxtPostComments);

            // For Shares
            setForSharesForUpdatedPostForUser(mainPostBoardAdapter, fullAppPosts, appPost, position, uImgPostShares, uTxtPostShares);

            uTxtPostMessage.setText(appPost.message);

            uTxtPostUpName.setText(appPost.publisher_name);
            uTxtPostUpForWhat.setText(appPost.publisher_for_what);
        }
    }

    //text With Single Video Post Board Holder
    public static class textWithSingleVideoPostBoardHolder extends RecyclerView.ViewHolder {
        private final AdvTextView uTxtPostMessage;
        private final TextView uTxtPostLikes;
        private final ShineButton uImgPostLike;
        private final JzvdStd uJzvdStdPostVideoPlayer;
        private final ConstraintLayout uConstraintPostImageDownload;
        private final ImageView uConstraintPostImageDownloadImage;
        private final ImageView uImgPostComments;
        private final TextView uTxtPostComments;
        private final ImageView uImgPostShares;
        private final TextView uTxtPostShares;
        private final AdvTextView uTxtPostUpName;
        private final AdvTextView uTxtPostUpForWhat;
        private final ViewGroup parent;

        public textWithSingleVideoPostBoardHolder(View inflate, ViewGroup parent) {
            super(inflate);
            this.parent = parent;
            uTxtPostLikes = inflate.findViewById(R.id.uTxtPostLikes);
            uImgPostLike = inflate.findViewById(R.id.uImgPostLike);

            uImgPostComments = inflate.findViewById(R.id.uImgPostComments);
            uTxtPostComments = inflate.findViewById(R.id.uTxtPostComments);

            uImgPostShares = inflate.findViewById(R.id.uImgPostShares);
            uTxtPostShares = inflate.findViewById(R.id.uTxtPostShares);

            uTxtPostMessage = inflate.findViewById(R.id.uTxtPostMessage);
            uTxtPostUpName = inflate.findViewById(R.id.uTxtPostUpName);
            uTxtPostUpForWhat = inflate.findViewById(R.id.uTxtPostUpForWhat);

            uJzvdStdPostVideoPlayer = inflate.findViewById(R.id.uJzvdStdPostVideoPlayer);


            uConstraintPostImageDownload = inflate.findViewById(R.id.uConstraintPostImageDownload);
            uConstraintPostImageDownloadImage = inflate.findViewById(R.id.uConstraintPostImageDownloadImage);
        }

        @SuppressLint("SetTextI18n")
        public void onBindView(MainPostBoardAdapter mainPostBoardAdapter, ArrayList<BestWishesPost.Result> fullAppPosts, BestWishesPost.Result appPost, int position) {

            // For Likes
            setForLikesForUpdatedPostForUser(mainPostBoardAdapter, fullAppPosts, appPost, position, uImgPostLike, uTxtPostLikes);

            // For Comments
            setForCommentsForUpdatedPostForUser(mainPostBoardAdapter, fullAppPosts, appPost, position, uImgPostComments, uTxtPostComments);

            // For Shares
            setForSharesForUpdatedPostForUser(mainPostBoardAdapter, fullAppPosts, appPost, position, uImgPostShares, uTxtPostShares);

//            uTxtPostMessage.setText(appPost.message);setEmojiText(result.message + "", 16, 20);
            uTxtPostMessage.setEmojiText(appPost.message + "", 16, 17);

            uTxtPostUpName.setText(appPost.publisher_name);
            uTxtPostUpForWhat.setText(appPost.publisher_for_what);

            uJzvdStdPostVideoPlayer.setUp(ApiConfig.parseUrl(appPost.media_base_url + appPost.media_short_url), "", Jzvd.SCREEN_WINDOW_NORMAL);

            uJzvdStdPostVideoPlayer.thumbImageView.setScaleType(ImageView.ScaleType.FIT_XY);

            Glide.with(MainActivity.ourContext)
                    .asBitmap()
                    .load(ApiConfig.parseUrl(appPost.media_thumbnail_base_url + appPost.media_thumbnail_short_url))
                    .into(uJzvdStdPostVideoPlayer.thumbImageView);

            uConstraintPostImageDownload.setOnClickListener(new OnTapListener() {
                @Override
                public void onTapClick(View v) {
                    uConstraintPostImageDownloadImage.startAnimation(AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.anim_for_all_click));

                    if (new Permissions().onlyCheckWriteExternalStorage(MainActivity.ourContext)) {
                        if (!appPost.is_download_updated) {
                            appPost.count_downloads = appPost.count_downloads + 1;
//                            uTxtGalleryPostDownload.setText(new AppUtils().getConvertDecimalFormat(result.count_downloads) + "");
                        }

                        AppDownload appDownload = new AppDownload();
                        appDownload.publisher_name = appPost.publisher_name;
                        appDownload.publisher_for_what = appPost.publisher_for_what;
                        appDownload.data = appPost.data;
                        appDownload.message = appPost.message;
                        appDownload.media_mime_type = appPost.media_mime_type;
                        appDownload.media_mime_type_int = appPost.media_mime_type_int;
                        appDownload.width = appPost.width;
                        appDownload.height = appPost.height;
                        appDownload.status = appPost.status;
                        appDownload.type = AppConfig.post_board_downloaded_video;

                        FileDownloaderWithinNativeNotificationIntentService.startDownloadIntentServiceForBestWishes(MainActivity.ourContext, appDownload, AppConfig.post_board_download_action_video, appPost.media_base_url, appPost.media_short_url, appPost.media_mime_type, appPost.message);

                        Toast toast = Toast.makeText(MainActivity.ourContext, "Please, Wait.. Its downloading.", Toast.LENGTH_LONG);
                        toast.setGravity(Gravity.CENTER, 0, 0);
                        toast.show();

                        AsyncTask.execute(new Runnable() {
                            @Override
                            public void run() {
                                if (!appPost.is_download_updated) {
                                    appPost.is_download_updated = true;
                                    new RetrofitConnection(com.snappily.configs.ApiConfig.api_server_remote_url).getGalleryWishesIncreaseDownloadValue(appPost._id).enqueue(new Callback<ResponseBody>() {
                                        @Override
                                        public void onResponse(@NotNull Call<ResponseBody> call, @NotNull Response<ResponseBody> response) {
                                            if (response.isSuccessful() && response.body() != null) {
                                                Log.d("Hidden", "Download...");
                                                appPost.is_download_updated = true;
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

                        if (1 == AppConfig.RandomNumberGenerate(1, 2)) {
                            DownloadInterstitialAdsFacebook.getInstance(MainActivity.ourContext);
                        } else {
                            DownloadInterstitialAds.getInstance(MainActivity.ourContext).showInterstitialAd();
                        }
                    }
                }
            });
        }
    }

    @SuppressLint("SetTextI18n")
    private static void setForSharesForUpdatedPostForUser(MainPostBoardAdapter mainPostBoardAdapter, ArrayList<BestWishesPost.Result> fullAppPosts, BestWishesPost.Result appPost, int position, ImageView uImgPostShares, TextView uTxtPostShares) {

        uTxtPostShares.setText(new AppUtils().getConvertDecimalFormat(appPost.count_shares) + "");

        uImgPostShares.setOnClickListener(new OnTapListener() {
            @Override
            public void onTapClick(View v) {
                uImgPostShares.startAnimation(AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.anim_for_all_click));
                if (new Permissions().onlyCheckWriteExternalStorage(MainActivity.ourContext)) {

                    if (!appPost.is_share_updated) {
                        appPost.count_shares = appPost.count_shares + 1;
                        uTxtPostShares.setText(new AppUtils().getConvertDecimalFormat(appPost.count_shares) + "");
                    }

                    if (appPost.type == AppConfig.POST_BOARD_TEXT_WITH_MULTIPLE_IMAGE_WESTERN_TYPE) {
                        new FileShareWithinNativeDialogBox().ShareWithinTextMessageOnly(appPost.message, MainActivity.ourContext);
                    } else if (appPost.type == AppConfig.POST_BOARD_TEXT_WITH_MULTIPLE_IMAGE_OLD_TYPE) {
                        new FileShareWithinNativeDialogBox().ShareWithinTextMessageOnly(appPost.message, MainActivity.ourContext);
                    } else if (appPost.type == AppConfig.POST_BOARD_TEXT_WITH_SINGLE_IMAGE_TYPE) {
                        new FileShareWithinNativeDialogBox().InitRetrofitForDownloadingAndAfterShareTheFile(AppConfig.post_board_download_action_image, appPost.media_base_url, appPost.media_short_url, appPost.media_mime_type, appPost.message, MainActivity.ourContext);
                        Toast toast = Toast.makeText(MainActivity.ourContext, "Please, Wait.. Its being prepared for share.", Toast.LENGTH_LONG);
                        toast.setGravity(Gravity.CENTER, 0, 0);
                        toast.show();
                    } else if (appPost.type == AppConfig.POST_BOARD_TEXT_ONLY_TYPE) {
                        AppDownload appDownload = new AppDownload();
                        appDownload.publisher_name = appPost.publisher_name;
                        appDownload.publisher_for_what = appPost.publisher_for_what;
                        appDownload.data = appPost.data;
                        appDownload.message = appPost.message;
                        appDownload.media_url = appPost.media_url;
                        appDownload.media_mime_type = appPost.media_mime_type;
                        appDownload.media_mime_type_int = appPost.media_mime_type_int;
                        appDownload.width = appPost.width;
                        appDownload.height = appPost.height;
                        appDownload.status = appPost.status;
                        appDownload.type = AppConfig.post_board_downloaded_text;

                        new FileShareWithinNativeDialogBox().ShareWithinTextMessageOnly(appDownload, appPost.message, MainActivity.ourContext);
                    } else if (appPost.type == AppConfig.POST_BOARD_TEXT_WITH_SINGLE_VIDEO_TYPE) {
                        new FileShareWithinNativeDialogBox().InitRetrofitForDownloadingAndAfterShareTheFile(AppConfig.post_board_download_action_video, appPost.media_base_url, appPost.media_short_url, appPost.media_mime_type, appPost.message, MainActivity.ourContext);
                        Toast toast = Toast.makeText(MainActivity.ourContext, "Please, Wait.. Its being prepared for share.", Toast.LENGTH_LONG);
                        toast.setGravity(Gravity.CENTER, 0, 0);
                        toast.show();
                    } else {
                        new FileShareWithinNativeDialogBox().ShareWithinTextMessageOnly(appPost.message, MainActivity.ourContext);
                    }

                    AsyncTask.execute(new Runnable() {
                        @Override
                        public void run() {
                            if (!appPost.is_share_updated) {
                                appPost.is_share_updated = true;
                                new RetrofitConnection(com.snappily.configs.ApiConfig.api_server_remote_url).getBestWishesIncreaseShareValue(appPost._id).enqueue(new Callback<ResponseBody>() {
                                    @Override
                                    public void onResponse(@NotNull Call<ResponseBody> call, @NotNull Response<ResponseBody> response) {
                                        if (response.isSuccessful() && response.body() != null) {
                                            Log.d("Hidden", "Shared...");
                                            appPost.is_share_updated = true;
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
    }

    @SuppressLint("SetTextI18n")
    private static void setForCommentsForUpdatedPostForUser(MainPostBoardAdapter mainPostBoardAdapter, ArrayList<BestWishesPost.Result> fullAppPosts, BestWishesPost.Result appPost, int position, ImageView uImgPostComments, TextView uTxtPostComments) {
        uTxtPostComments.setText(new AppUtils().getConvertDecimalFormat(appPost.count_comments) + "");
    }

    @SuppressLint("SetTextI18n")
    private static void setForLikesForUpdatedPostForUser(MainPostBoardAdapter mainPostBoardAdapter, ArrayList<BestWishesPost.Result> fullAppPosts, BestWishesPost.Result appPost, int position, ShineButton uImgPostLike, TextView uTxtPostLikes) {
        uImgPostLike.setChecked(appPost.is_liked);
        uTxtPostLikes.setText(new AppUtils().getConvertDecimalFormat(appPost.count_likes) + "");

        uImgPostLike.setOnCheckStateChangeListener(new ShineButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(View view, boolean checked) {
                if (SessionManager.getInstance(MainActivity.ourContext).isLoggedIn()) {
                    if (!checked) {
                        appPost.is_liked = false;
                        appPost.count_likes = appPost.count_likes - 1;
//                        mainPostBoardAdapter.notifyDataSetChanged();
                        uTxtPostLikes.setText(new AppUtils().getConvertDecimalFormat(appPost.count_likes) + "");
                        DataProvider.Companion.getInstance().setRecordForBestWishesPostFromDatabaseHelper(appPost);
                    } else {
                        appPost.is_liked = true;
                        appPost.count_likes = appPost.count_likes + 1;
//                        mainPostBoardAdapter.notifyDataSetChanged();
                        uTxtPostLikes.setText(new AppUtils().getConvertDecimalFormat(appPost.count_likes) + "");
                        DataProvider.Companion.getInstance().setRecordForBestWishesPostFromDatabaseHelper(appPost);

                        AsyncTask.execute(new Runnable() {
                            @Override
                            public void run() {
                                if (!appPost.is_like_updated) {
                                    new RetrofitConnection(com.snappily.configs.ApiConfig.api_server_remote_url).getBestWishesIncreaseLikeValue(appPost._id).enqueue(new Callback<ResponseBody>() {
                                        @Override
                                        public void onResponse(@NotNull Call<ResponseBody> call, @NotNull Response<ResponseBody> response) {
                                            if (response.isSuccessful() && response.body() != null) {
                                                Log.d("Hidden", "Liked...");
                                                appPost.is_like_updated = true;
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
                    appPost.is_liked = false;
                    uImgPostLike.setChecked(appPost.is_liked);
                    AppConfig.startLoginForMainActivity();
                }
            }
        });
    }

    public static class adsForGalleryHolder extends RecyclerView.ViewHolder {
        public adsForGalleryHolder(View inflate) {
            super(inflate);
        }

        public void onBindView(Stories story, int position) {

        }
    }

    public static class storyForGalleryHolder extends RecyclerView.ViewHolder {
        private final TextView mTitle;
        private final ConstraintLayout uConstraintLayoutStory;
        private final CircleImageView uImgWhatsAppStatus;

        public storyForGalleryHolder(View inflate) {
            super(inflate);
            uImgWhatsAppStatus = inflate.findViewById(R.id.uImgWhatsAppStatus);
            uConstraintLayoutStory = inflate.findViewById(R.id.uConstraintLayoutStory);
            mTitle = inflate.findViewById(R.id.uTitle);
        }

        @SuppressLint("SetTextI18n")
        public void onBindView(ArrayList<Stories> stories, Stories story, int position) {
            uConstraintLayoutStory.setOnClickListener(new OnTapListener() {
                @Override
                public void onTapClick(View v) {
                    uConstraintLayoutStory.startAnimation(AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.anim_for_all_click));

                    AppConfig.appFullScreenTypeOfViews.clear();

                    for (int i = 0; i < stories.size(); i++) {
                        AppConfig.appFullScreenTypeOfViews.add(new AppFullScreenTypeOfView(i, stories.get(i).media_name, stories.get(i).media_url, stories.get(i).media_mime_type, stories.get(i).media_creation_date, stories.get(i).type));
                    }

                    if (Build.VERSION.SDK_INT < 21) {
                        Intent intent = new Intent(MainActivity.ourContext, FullScreenActivityForStoryAllTypeOfView.class);
//                        intent.putExtra("imageUrl", appMessages.media_url);
                        intent.putExtra("position", position);
//                        intent.putExtra("imageBaseUrl", appMessages.media_base_url);
//                        intent.putExtra("imageSortUrl", appMessages.media_sort_url);

//                        AppFullScreenTypeOfView.getInstance().setAppFullScreenTypeOfView(appFullScreenTypeOfViews);
                        MainActivity.ourContext.startActivity(intent);
                    } else {
                        Intent intent = new Intent(MainActivity.ourContext, FullScreenActivityForStoryAllTypeOfView.class);
//                        intent.putExtra("imageUrl", appMessages.media_url);
//                        intent.putExtra("imageBaseUrl", appMessages.media_base_url);
//                        intent.putExtra("imageSortUrl", appMessages.media_sort_url);
                        intent.putExtra("position", position);
//                        fullScreenActivityForAllTypeOfViewAdapter.position = position;
                        ActivityOptionsCompat options = ActivityOptionsCompat.makeSceneTransitionAnimation(MainActivity.ourContext, v, MainActivity.ourContext.getString(R.string.transition_test));
                        MainActivity.ourContext.startActivity(intent, options.toBundle());

//                        AppFullScreenTypeOfView.getInstance().setAppFullScreenTypeOfView(appFullScreenTypeOfViews);
//                        MainActivity.ourContext.startActivity(intent);
                    }
                }
            });
            mTitle.setText(story.media_creation_date + "");

            Glide.with(MainActivity.ourContext)
                    .load(story.media_url)
                    .into(uImgWhatsAppStatus);
        }
    }

    //Description With Single Image Post Gallery Holder
    public static class DescriptionWithSingleImagePostGalleryHolder extends RecyclerView.ViewHolder {
        private final PhotoView uImgGalleryPostPicture;
        //        private final TextView uTxtGalleryPostDescription;
        private final ConstraintLayout uConstraintLayoutGalleryPost;
        private final ConstraintSet set;
        private final CardView uCardViewMainForGalleryPost;

        public DescriptionWithSingleImagePostGalleryHolder(View inflate) {
            super(inflate);
            uCardViewMainForGalleryPost = (CardView) inflate.findViewById(R.id.uCardViewMainForGalleryPost);
//            uTxtGalleryPostDescription = (TextView) inflate.findViewById(R.id.uTxtGalleryPostDescription);
            uImgGalleryPostPicture = inflate.findViewById(R.id.uImgGalleryPostPicture);
            uConstraintLayoutGalleryPost = inflate.findViewById(R.id.uConstraintLayoutGalleryPost);
            set = new ConstraintSet();
        }

        @SuppressLint({"SetTextI18n", "DefaultLocale"})
        public void onBindView(FragmentActivity activity, GalleryWishesPost.Result galleryPost, int position) {
            uCardViewMainForGalleryPost.setCardBackgroundColor(galleryPost.color_code);

//            uTxtGalleryPostDescription.setText(galleryPost.description + "");

            uImgGalleryPostPicture.setScaleType(ImageView.ScaleType.FIT_XY);

            Glide.with(MainActivity.ourContext)
                    .asBitmap()
                    .load(galleryPost.media_url)
                    .into(uImgGalleryPostPicture);

            String posterRatio = String.format("%d:%d", galleryPost.width, galleryPost.height);
            set.clone(uConstraintLayoutGalleryPost);
            set.setDimensionRatio(uImgGalleryPostPicture.getId(), posterRatio);
            set.applyTo(uConstraintLayoutGalleryPost);

            uImgGalleryPostPicture.setOnClickListener(new OnTapListener() {
                @Override
                public void onTapClick(View v) {
                    uImgGalleryPostPicture.startAnimation(AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.anim_for_click_for_gallery_item));
                    uCardViewMainForGalleryPost.startAnimation(AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.anim_for_click_for_gallery_item));

                    if (Build.VERSION.SDK_INT < 21) {
                        Intent intent = new Intent(MainActivity.ourContext, FullScreenPictureViewActivity.class);
                        intent.putExtra("imageUrl", galleryPost.media_url);
                        intent.putExtra("imageBaseUrl", galleryPost.media_base_url);
                        intent.putExtra("imageSortUrl", galleryPost.media_short_url);
                        MainActivity.ourContext.startActivity(intent);
                    } else {
                        Intent intent = new Intent(MainActivity.ourContext, FullScreenPictureViewActivity.class);
                        intent.putExtra("imageUrl", galleryPost.media_url);
                        intent.putExtra("imageBaseUrl", galleryPost.media_base_url);
                        intent.putExtra("imageSortUrl", galleryPost.media_short_url);
                        ActivityOptionsCompat options = ActivityOptionsCompat.makeSceneTransitionAnimation(MainActivity.ourContext, v, MainActivity.ourContext.getString(R.string.transition_test));
                        MainActivity.ourContext.startActivity(intent, options.toBundle());

                        /*MoreVideoDetailsFragment fragment = MoreVideoDetailsFragment.newInstance("Assistant", MainActivity.ourContext);
                        FragmentTransaction fragmentTransaction = MainActivity.ourContext.getSupportFragmentManager().beginTransaction();
                        //            ourContext.supportFragmentManager.popBackStack()
                        fragmentTransaction.replace(R.id.uMainFragment, fragment, fragment.getTag());
                        fragmentTransaction.addToBackStack(null);
                        fragmentTransaction.commit();*/

                        /*MoreVideoDetailsFragment fragment = MoreVideoDetailsFragment.newInstance("Assistant", MainActivity.ourContext);
                        FragmentTransaction fragmentTransaction = activity.getSupportFragmentManager().beginTransaction();
//                        activity.getSupportFragmentManager().popBackStack();
                        fragmentTransaction.replace(MainActivity.mMainContainer.getId(), fragment);
                        fragmentTransaction.addToBackStack(null);
                        fragmentTransaction.detach(fragment).attach(fragment).commit();*/

                        /*Fragment fragment = MoreVideoDetailsFragment.newInstance("Assistant", MainActivity.ourContext);
                        android.app.FragmentTransaction transaction = activity.getFragmentManager().beginTransaction();
                        transaction.replace(MainActivity.mMainContainer.getId(), fragment); // give your fragment container id in first parameter
                        transaction.addToBackStack(null);  // if written, this transaction will be added to backstack
                        transaction.commit();*/
                    }
                }
            });

            uConstraintLayoutGalleryPost.setOnClickListener(new OnTapListener() {
                @Override
                public void onTapClick(View v) {
                    uImgGalleryPostPicture.startAnimation(AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.anim_for_click_for_gallery_item));
                    uCardViewMainForGalleryPost.startAnimation(AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.anim_for_click_for_gallery_item));

                    if (Build.VERSION.SDK_INT < 21) {
                        Intent intent = new Intent(MainActivity.ourContext, FullScreenPictureViewActivity.class);
                        intent.putExtra("imageUrl", galleryPost.media_url);
                        intent.putExtra("imageBaseUrl", galleryPost.media_base_url);
                        intent.putExtra("imageSortUrl", galleryPost.media_short_url);
                        MainActivity.ourContext.startActivity(intent);
                    } else {
                        Intent intent = new Intent(MainActivity.ourContext, FullScreenPictureViewActivity.class);
                        intent.putExtra("imageUrl", galleryPost.media_url);
                        intent.putExtra("imageBaseUrl", galleryPost.media_base_url);
                        intent.putExtra("imageSortUrl", galleryPost.media_short_url);
                        ActivityOptionsCompat options = ActivityOptionsCompat.makeSceneTransitionAnimation(MainActivity.ourContext, v, MainActivity.ourContext.getString(R.string.transition_test));
                        MainActivity.ourContext.startActivity(intent, options.toBundle());
                    }
                }
            });
        }
    }

    // Navigation Header Holder
    public static class navigationHeaderHolder extends RecyclerView.ViewHolder {
        private final TextView uTxtNavigationHeaderAppVersionName;

        public navigationHeaderHolder(View inflate) {
            super(inflate);
            uTxtNavigationHeaderAppVersionName = inflate.findViewById(R.id.uTxtNavigationHeaderAppVersionName);
        }

        @SuppressLint("SetTextI18n")
        public void onBindView(AppNavigation mTempModel, int position) {
            uTxtNavigationHeaderAppVersionName.setText("v" + BuildConfig.VERSION_NAME);
        }
    }

    public static class navigationMainContentHolder extends RecyclerView.ViewHolder {
        private final TextView uTxtSectionTitleName;
        private final CardView uCardViewSection;
        private final ImageView uImgSectionImage;
        private Fragment blankFragment;
        private int previousSelected;

        public navigationMainContentHolder(View inflate) {
            super(inflate);
            uImgSectionImage = inflate.findViewById(R.id.uImgSectionImage);
            uTxtSectionTitleName = inflate.findViewById(R.id.uTxtSectionTitleName);
            uCardViewSection = inflate.findViewById(R.id.uCardViewSection);
        }

        public void onBindView(final ArrayList<AppNavigation> appNavigation, final AppNavigation mTempModel, int position) {
            uTxtSectionTitleName.setText(mTempModel.titleName);

            RequestOptions requestOptions = new RequestOptions()
                    .diskCacheStrategy(DiskCacheStrategy.ALL)
                    .skipMemoryCache(false)
                    .circleCrop();

            if (mTempModel.mimeType.equals(AppConfig.navigation_media_mime_type_jpg)) {
                Glide.with(MainActivity.ourContext)
                        .load(mTempModel.imageUrl)
                        .apply(requestOptions)
                        .transition(DrawableTransitionOptions.withCrossFade())
                        .into(uImgSectionImage);

            } else if (mTempModel.mimeType.equals(AppConfig.navigation_media_mime_type_gif)) {
                Glide.with(MainActivity.ourContext)
                        .asGif()
                        .apply(requestOptions)
                        .transition(DrawableTransitionOptions.withCrossFade())
                        .load(mTempModel.imageUrl)
                        .into(uImgSectionImage);
            }

            uCardViewSection.setOnClickListener(new OnTapListener() {
                @Override
                public void onTapClick(View v) {
                    for (int i = 0; i < appNavigation.size(); i++) {
                        if (appNavigation.get(i).forUpdateType == 1) {
                            previousSelected = i;
                        }
                        appNavigation.get(i).forUpdateType = 0;
                    }

                    mTempModel.forUpdateType = 1;
//                    MainActivity.mNavigationAdapter.notifyDataSetChanged();

                    if (mTempModel.status == AppConfig.navigation_home) {
//                        MainActivity.ourContext.getSupportFragmentManager().popBackStack();

                        blankFragment = BestWishesFragment.newInstance("Assistant", 11, MainActivity.ourContext);
                        FragmentTransaction fragmentTransaction = MainActivity.ourContext.getSupportFragmentManager().beginTransaction();
                        MainActivity.ourContext.getSupportFragmentManager().popBackStack();
                        fragmentTransaction.show(blankFragment);
                        fragmentTransaction.commit();

                    } else if (mTempModel.status == AppConfig.navigation_assistant) {
                       /* blankFragment = AssistantFragment.newInstance("My Snappily", "9876543210", MainActivity.ourContext);
                        FragmentTransaction fragmentTransaction = MainActivity.ourContext.getSupportFragmentManager().beginTransaction();

                        fragmentTransaction.setCustomAnimations(android.R.anim.slide_in_left, android.R.anim.slide_out_right);

                        MainActivity.ourContext.getSupportFragmentManager().popBackStack();
                        fragmentTransaction.replace(R.id.uMainFragment, blankFragment, blankFragment.getTag());
                        fragmentTransaction.addToBackStack(null);
                        fragmentTransaction.commit();*/

                        /*Animation animation = AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.editor_preview_slide_in);
                        MainActivity.mMainContainer.startAnimation(animation);

                        animation.setAnimationListener(new Animation.AnimationListener() {
                            @Override
                            public void onAnimationStart(Animation animation) {
                                blankFragment = AssistantFragment.newInstance("My Snappily", "9876543210", MainActivity.ourContext);
                                FragmentTransaction fragmentTransaction = MainActivity.ourContext.getSupportFragmentManager().beginTransaction();
                                MainActivity.ourContext.getSupportFragmentManager().popBackStack();
                                fragmentTransaction.replace(R.id.uMainFragment, blankFragment, blankFragment.getTag());
                                fragmentTransaction.addToBackStack(null);
                                fragmentTransaction.commit();
                            }

                            @Override
                            public void onAnimationEnd(Animation animation) {

                            }

                            @Override
                            public void onAnimationRepeat(Animation animation) {

                            }
                        });*/
                        /*animation.setAnimationListener(new Animation.AnimationListener() {
                            public void onAnimationStart(Animation var1x) {
                            }

                            public void onAnimationRepeat(Animation var1x) {
                            }

                            public void onAnimationEnd(Animation var1x) {
                                FragmentTransaction var2 = VideoEditActivity.this.getSupportFragmentManager().beginTransaction();
                                var2.replace(R.id.fl_fragment_container, var1);
                                var2.commit();
                                Animation var3x = AnimationUtils.loadAnimation(VideoEditActivity.this.getBaseContext(), anim.editor_preview_slide_in);
                                VideoEditActivity.this.findViewById(R.id.rlEditorMenuAndSubLayout).startAnimation(var3x);
                                VideoEditActivity.this.setViewVisibility(R.id.llEditorGroups, var3);
                                VideoEditActivity.this.This(var1);
                            }
                        });*/

                    } else if (mTempModel.status == AppConfig.navigation_gallery_walls) {
                        blankFragment = GalleryFragment.newInstance("Assistant", "9876543210", MainActivity.ourContext);

                    } else if (mTempModel.status == AppConfig.navigation_trending) {
                        blankFragment = TrendingFragment.newInstance("Assistant", "9876543210", MainActivity.ourContext);

                    } else if (mTempModel.status == AppConfig.navigation_downloaded) {
                        blankFragment = DownloadedFragment.newInstance("Assistant", "9876543210", MainActivity.ourContext);

                    } else if (mTempModel.status == AppConfig.navigation_contact_us) {
                        blankFragment = ContactUsFragment.newInstance("Assistant", "9876543210", MainActivity.ourContext);

                    } else if (mTempModel.status == AppConfig.navigation_about_us) {
                        blankFragment = AboutUsFragment.newInstance("Assistant", "9876543210", MainActivity.ourContext);

                    } else if (mTempModel.status == AppConfig.navigation_rate_us) {
                        showRateUsDialog(appNavigation, mTempModel, previousSelected);

                    } else if (mTempModel.status == AppConfig.navigation_logout) {
                        showLogoutDialog(appNavigation, mTempModel, previousSelected);
                    }

                    /*if (blankFragment != null && mTempModel.status != AppConfig.navigation_rate_us) {
                        FragmentTransaction fragmentTransaction = MainActivity.ourContext.getSupportFragmentManager().beginTransaction();
                        MainActivity.ourContext.getSupportFragmentManager().popBackStack();
                        fragmentTransaction.replace(R.id.uMainFragment, blankFragment, blankFragment.getTag());
                        fragmentTransaction.addToBackStack(null);
                        fragmentTransaction.commit();
                    }*/

                    Jzvd.releaseAllVideos();
                    Jzvd.goOnPlayOnPause();

//                    MainActivity.drawer.closeDrawer(GravityCompat.START);
                }
            });

            if (mTempModel.forUpdateType == 1) {
                uCardViewSection.setBackgroundColor(MainActivity.ourContext.getResources().getColor(R.color.colorWhiteLight));
            } else {
                uCardViewSection.setBackgroundColor(MainActivity.ourContext.getResources().getColor(R.color.colorWhite));
            }
        }

        private void showRateUsDialog(final ArrayList<AppNavigation> appNavigation, final AppNavigation mTempModel, final int previousSelected) {
            AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.ourContext);
            builder.setTitle("Rate your application!");
            builder.setMessage("● Please, Rate the app at Google Play Store\n" +
                    "\n" +
                    "● Your smile will be marked in our notes.\n" +
                    "\n" +
                    "● Keep playing!.");

        /*builder.setNeutralButton("Help", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                startActivity(new Intent(MainActivity.ourContext, HelpActivity.class));
                dialog.dismiss();
            }
        });*/

            builder.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    appNavigation.get(previousSelected).forUpdateType = 1;
                    mTempModel.forUpdateType = 0;
//                    MainActivity.mNavigationAdapter.notifyDataSetChanged();

                    dialog.dismiss();
                }
            });

            builder.setPositiveButton("Rate", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    String link = "market://details?id=";
                    try {
                        MainActivity.ourContext.getPackageManager().getPackageInfo("com.android.vending", 0);
                    } catch (PackageManager.NameNotFoundException e) {
                        e.printStackTrace();
                        link = "https://play.google.com/store/apps/details?id=";
                    }

                    appNavigation.get(previousSelected).forUpdateType = 1;
                    mTempModel.forUpdateType = 0;
//                    MainActivity.mNavigationAdapter.notifyDataSetChanged();

                    MainActivity.ourContext.startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(link + MainActivity.ourContext.getPackageName())));
                }
            });
            builder.setCancelable(false);
            builder.show();
        }

        private void showLogoutDialog(ArrayList<AppNavigation> appNavigation, AppNavigation mTempModel, int previousSelected) {

        }
    }

    public static class navigationDividerHolder extends RecyclerView.ViewHolder {
        public navigationDividerHolder(View inflate) {
            super(inflate);
        }

        public void onBindView(AppNavigation mTempModel, int position) {

        }
    }

    public static class navigationSmallMainContentHolder extends RecyclerView.ViewHolder {
        private final TextView uTxtSectionTitleName;
        private final CardView uCardViewSection;
        private final CircleImageView uImgSectionImage;

        public navigationSmallMainContentHolder(View inflate) {
            super(inflate);
            uImgSectionImage = inflate.findViewById(R.id.uImgSectionImage);
            uTxtSectionTitleName = inflate.findViewById(R.id.uTxtSectionTitleName);
            uCardViewSection = inflate.findViewById(R.id.uCardViewSection);
        }

        public void onBindView(final AppNavigation mTempModel, int position) {
            uTxtSectionTitleName.setText(mTempModel.titleName);

            RequestOptions requestOptions = new RequestOptions()
                    .diskCacheStrategy(DiskCacheStrategy.ALL)
                    .skipMemoryCache(false)
                    .circleCrop();

            Glide.with(MainActivity.ourContext)
                    .load(mTempModel.imageUrl)
                    .into(uImgSectionImage);

            uCardViewSection.setOnClickListener(new OnTapListener() {
                @Override
                public void onTapClick(View v) {
                    if (mTempModel.status == AppConfig.navigation_share) {
                        Intent sharingIntent = new Intent(Intent.ACTION_SEND);
                        sharingIntent.setType("text/plain");
                        sharingIntent.putExtra(Intent.EXTRA_TITLE, MainActivity.ourContext.getString(R.string.share_extra_title));
                        sharingIntent.putExtra(Intent.EXTRA_SUBJECT, MainActivity.ourContext.getString(R.string.share_extra_subject));
                        sharingIntent.putExtra(Intent.EXTRA_TEXT, "*Snappily*\n Full screen video App is feature packed & has Stunning 30s status video, Available on Play Store, \nDownload Now: " + "https://play.google.com/store/apps/details?id=" + MainActivity.ourContext.getPackageName());
                        MainActivity.ourContext.startActivity(Intent.createChooser(sharingIntent, "Share with"));
                    }
                }
            });
        }
    }

    public static class navigationFooterContentHolder extends RecyclerView.ViewHolder {
        public navigationFooterContentHolder(View inflate) {
            super(inflate);
        }

        public void onBindView(ArrayList<AppNavigation> appNavigation, AppNavigation mTempModel, int position) {

        }
    }

    //Text For Suggestion Message Holder
    public static class TextForSuggestionMessageHolder extends RecyclerView.ViewHolder {
        private final TextView uTxtSuggestionMessage;
        private final CardView uCardViewSuggestionMessage;

        public TextForSuggestionMessageHolder(View inflate) {
            super(inflate);
            uTxtSuggestionMessage = inflate.findViewById(R.id.uTxtSuggestionMessage);
            uCardViewSuggestionMessage = inflate.findViewById(R.id.uCardViewSuggestionMessage);
        }

        public void onBindView(AssistantFragment assistantFragment, final AppMessageSuggestion appMessageSuggestion, int position) {
            uTxtSuggestionMessage.setText(appMessageSuggestion.getSuggestion());

            uCardViewSuggestionMessage.setOnClickListener(new OnTapListener() {
                @Override
                public void onTapClick(View v) {
                    assistantFragment.sendAIMessage(appMessageSuggestion.getSuggestion());
                    /*AppMessages messageItem = new AppMessages();
                    messageItem.key_remote_jid = DataProvider.key_from_remote_jid;
                    messageItem.key_from_me = AppConfig.key_send_from_me;
                    messageItem.key_id = AppConfig.simpleData;
                    messageItem.status = AppConfig.message_for_text_to;
                    messageItem.needs_push = 0;
                    messageItem.data = appMessageSuggestion.suggestion;
                    messageItem.timestamp = DateUtils.getCurrentTimeSpan();
                    messageItem.media_url = "";
                    messageItem.media_mime_type = "";
                    messageItem.place_id = "";
                    messageItem.latitude = 0.0;
                    messageItem.longitude = 0.0;

                    DataProvider.Companion.getInstance().sendMessageRemote(DataProvider.key_from_remote_jid, appMessageSuggestion.suggestion, messageItem, DataProvider.Companion.getListOfMessages());

                    AssistantFragment.mAdapter.notifyDataSetChanged();
                    AssistantFragment.mAdapter.notifyItemInserted(AssistantFragment.mAdapter.getItemCount());
                    AssistantFragment.mAdapter.notifyItemChanged(AssistantFragment.mAdapter.getItemCount());*/
                }
            });
        }
    }

    //Message For Multiple Picture Holder
    public static class MessageForMultiplePictureHolder extends RecyclerView.ViewHolder {
        private final ImageView uImgChatMultiplePicture;
        private final ConstraintLayout uConstraintChatItemShare;
        private final ImageView uImgChatItemShare;
        private final CardView uCardViewChatMultiplePicture;

        public MessageForMultiplePictureHolder(View inflate) {
            super(inflate);
            uImgChatMultiplePicture = inflate.findViewById(R.id.uImgChatMultiplePicture);
            uCardViewChatMultiplePicture = inflate.findViewById(R.id.uCardViewChatMultiplePicture);

            uConstraintChatItemShare = inflate.findViewById(R.id.uConstraintChatItemShare);
            uImgChatItemShare = inflate.findViewById(R.id.uImgChatItemShare);
        }

        public void onBindView(AppMessages.OtherMediaUrlForMessage otherMediaUrlForMessage, int position) {
            Glide.with(MainActivity.ourContext)
                    .load(otherMediaUrlForMessage.media_url)
                    .into(uImgChatMultiplePicture);

            uConstraintChatItemShare.setOnClickListener(new OnTapListener() {
                @Override
                public void onTapClick(View v) {
                    uImgChatItemShare.startAnimation(AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.anim_for_all_click));

                    AppDownload appDownload = new AppDownload();
                    appDownload.publisher_name = MainActivity.ourContext.getResources().getString(R.string.assistant_name);
                    appDownload.publisher_for_what = MainActivity.ourContext.getResources().getString(R.string.assistant_for_what);
                    appDownload.data = "No data";
                    appDownload.message = "No message";
                    appDownload.media_mime_type = otherMediaUrlForMessage.media_mime_type;
                    appDownload.media_mime_type_int = otherMediaUrlForMessage.media_mime_type_int;
                    appDownload.width = 1200;
                    appDownload.height = 800;
                    appDownload.status = 1;
                    appDownload.type = AppConfig.post_board_downloaded_image;

                    FileDownloaderWithinNativeNotificationIntentService.startDownloadIntentService(appDownload, AppConfig.post_board_download_action_image, otherMediaUrlForMessage.media_base_url, otherMediaUrlForMessage.media_sort_url, otherMediaUrlForMessage.media_mime_type, "", MainActivity.ourContext);
                }
            });

            uImgChatMultiplePicture.setOnClickListener(new OnTapListener() {
                @Override
                public void onTapClick(View v) {
//                    uImgChatMultiplePicture.startAnimation(AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.anim_for_all_click));
                    if (Build.VERSION.SDK_INT < 21) {
                        Intent intent = new Intent(MainActivity.ourContext, FullScreenPictureViewActivity.class);
                        intent.putExtra("imageUrl", otherMediaUrlForMessage.media_url);
                        intent.putExtra("imageBaseUrl", otherMediaUrlForMessage.media_base_url);
                        intent.putExtra("imageSortUrl", otherMediaUrlForMessage.media_sort_url);
                        MainActivity.ourContext.startActivity(intent);
                    } else {
                        Intent intent = new Intent(MainActivity.ourContext, FullScreenPictureViewActivity.class);
                        intent.putExtra("imageUrl", otherMediaUrlForMessage.media_url);
                        intent.putExtra("imageBaseUrl", otherMediaUrlForMessage.media_base_url);
                        intent.putExtra("imageSortUrl", otherMediaUrlForMessage.media_sort_url);
                        ActivityOptionsCompat options = ActivityOptionsCompat.makeSceneTransitionAnimation(MainActivity.ourContext, v, MainActivity.ourContext.getString(R.string.transition_test));
                        MainActivity.ourContext.startActivity(intent, options.toBundle());
                    }
                }
            });
        }
    }

    //Other Media Url Multiple Picture Holder
    public static class OtherMediaUrlMultiplePictureHolder extends RecyclerView.ViewHolder {
        private final PhotoView uImgWesternMultiplePicture;
        private final CardView uCardViewWesternMultiplePicture;

        private final ConstraintLayout uConstraintPostImageDownload;
        private final ImageView uConstraintPostImageDownloadImage;

        public OtherMediaUrlMultiplePictureHolder(View inflate) {
            super(inflate);
            uConstraintPostImageDownload = inflate.findViewById(R.id.uConstraintPostImageDownload);
            uConstraintPostImageDownloadImage = inflate.findViewById(R.id.uConstraintPostImageDownloadImage);

            uImgWesternMultiplePicture = inflate.findViewById(R.id.uImgWesternMultiplePicture);
            uCardViewWesternMultiplePicture = inflate.findViewById(R.id.uCardViewWesternMultiplePicture);
        }

        public void onBindView(BestWishesPost.Result appPost, BestWishesPost.Result.OtherMediaUrl otherMediaUrl, int position, MainActivity ourContext) {
            Glide.with(MainActivity.ourContext)
                    .load(otherMediaUrl.media_url)
                    .into(uImgWesternMultiplePicture);

            uImgWesternMultiplePicture.setOnClickListener(new OnTapListener() {
                @Override
                public void onTapClick(View v) {
                    uCardViewWesternMultiplePicture.startAnimation(AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.anim_for_all_click));
                    if (Build.VERSION.SDK_INT < 21) {
                        Intent intent = new Intent(MainActivity.ourContext, FullScreenPictureViewActivity.class);
                        intent.putExtra("imageUrl", otherMediaUrl.media_url);
                        intent.putExtra("imageBaseUrl", otherMediaUrl.media_base_url);
                        intent.putExtra("imageSortUrl", otherMediaUrl.media_sort_url);
                        MainActivity.ourContext.startActivity(intent);
                    } else {
                        Intent intent = new Intent(MainActivity.ourContext, FullScreenPictureViewActivity.class);
                        intent.putExtra("imageUrl", otherMediaUrl.media_url);
                        intent.putExtra("imageBaseUrl", otherMediaUrl.media_base_url);
                        intent.putExtra("imageSortUrl", otherMediaUrl.media_sort_url);
                        ActivityOptionsCompat options = ActivityOptionsCompat.makeSceneTransitionAnimation(MainActivity.ourContext, v, MainActivity.ourContext.getString(R.string.transition_test));
                        MainActivity.ourContext.startActivity(intent, options.toBundle());
                    }
                }
            });

            uConstraintPostImageDownload.setOnClickListener(new OnTapListener() {
                @Override
                public void onTapClick(View v) {
                    uConstraintPostImageDownloadImage.startAnimation(AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.anim_for_all_click));

                    AppDownload appDownload = new AppDownload();
                    appDownload.publisher_name = appPost.publisher_name;
                    appDownload.publisher_for_what = appPost.publisher_for_what;
                    appDownload.data = appPost.data;
                    appDownload.message = appPost.message;
                    appDownload.media_mime_type = otherMediaUrl.media_mime_type;
                    appDownload.media_mime_type_int = otherMediaUrl.media_mime_type_int;
                    appDownload.width = 1000;
                    appDownload.height = 800;
                    appDownload.status = appPost.status;
                    appDownload.type = AppConfig.post_board_downloaded_image;

                    FileDownloaderWithinNativeNotificationIntentService.startDownloadIntentService(appDownload, AppConfig.post_board_download_action_image, otherMediaUrl.media_base_url, otherMediaUrl.media_sort_url, otherMediaUrl.media_mime_type, "", MainActivity.ourContext);
                }
            });
        }
    }

    public static class MoreVideoDetailsHeader extends RecyclerView.ViewHolder {
        private final AdvTextView uTxtPostMessage;
        private final TextView uTxtPostLikes;
        private final ShineButton uImgPostLike;
        private final ImageView uImgPostComments;
        private final TextView uTxtPostComments;
        private final ImageView uImgPostShares;
        private final TextView uTxtPostShares;

        public MoreVideoDetailsHeader(View inflate) {
            super(inflate);
            uTxtPostLikes = inflate.findViewById(R.id.uTxtPostLikes);
            uImgPostLike = inflate.findViewById(R.id.uImgPostLike);

            uImgPostComments = inflate.findViewById(R.id.uImgPostComments);
            uTxtPostComments = inflate.findViewById(R.id.uTxtPostComments);

            uImgPostShares = inflate.findViewById(R.id.uImgPostShares);
            uTxtPostShares = inflate.findViewById(R.id.uTxtPostShares);

            uTxtPostMessage = inflate.findViewById(R.id.uTxtPostMessage);
        }

        public void onBindView(MoreVideoDetailsAdapter moreVideoDetailsAdapter, ArrayList<BestWishesPost.Result> fullAppPosts, BestWishesPost.Result appPost, int position) {
            // For Likes
            setForLikesForUpdatedPostForUserForMoreVideoDetail(moreVideoDetailsAdapter, fullAppPosts, appPost, position, uImgPostLike, uTxtPostLikes);

            // For Comments
            setForCommentsForUpdatedPostForUserForMoreVideoDetail(moreVideoDetailsAdapter, fullAppPosts, appPost, position, uImgPostComments, uTxtPostComments);

            // For Shares
            setForSharesForUpdatedPostForUserForMoreVideoDetail(moreVideoDetailsAdapter, fullAppPosts, appPost, position, uImgPostShares, uTxtPostShares);

            uTxtPostMessage.setText(appPost.message + "");
            uTxtPostMessage.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    MoreVideoDetails.ourContext.setVideoSetupForMoreDetail(0);
                }
            });
        }

        @SuppressLint("SetTextI18n")
        private void setForSharesForUpdatedPostForUserForMoreVideoDetail(MoreVideoDetailsAdapter moreVideoDetailsAdapter, ArrayList<BestWishesPost.Result> fullAppPosts, BestWishesPost.Result appPost, int position, ImageView uImgPostShares, TextView uTxtPostShares) {
            uTxtPostShares.setText(appPost.count_shares + "");

            uImgPostShares.setOnClickListener(new OnTapListener() {
                @Override
                public void onTapClick(View v) {
                    v.startAnimation(AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.anim_for_all_click));

                    if (new Permissions().RequestReadExternalStorage()) {

                        if (appPost.type == AppConfig.POST_BOARD_TEXT_WITH_MULTIPLE_IMAGE_WESTERN_TYPE) {
                            new FileShareWithinNativeDialogBox().ShareWithinTextMessageOnly(appPost.message, MainActivity.ourContext);
                        } else if (appPost.type == AppConfig.POST_BOARD_TEXT_WITH_MULTIPLE_IMAGE_OLD_TYPE) {
                            new FileShareWithinNativeDialogBox().ShareWithinTextMessageOnly(appPost.message, MainActivity.ourContext);
                        } else if (appPost.type == AppConfig.POST_BOARD_TEXT_WITH_SINGLE_IMAGE_TYPE) {
                            new FileShareWithinNativeDialogBox().InitRetrofitForDownloadingAndAfterShareTheFile(AppConfig.post_board_download_action_image, appPost.media_base_url, appPost.media_short_url, appPost.media_mime_type, appPost.message, MainActivity.ourContext);
                            Toast.makeText(MainActivity.ourContext, "Story image being prepared for share", Toast.LENGTH_LONG).show();
                        } else if (appPost.type == AppConfig.POST_BOARD_TEXT_ONLY_TYPE) {
                            new FileShareWithinNativeDialogBox().ShareWithinTextMessageOnly(appPost.message, MainActivity.ourContext);
                        } else if (appPost.type == AppConfig.POST_BOARD_TEXT_WITH_SINGLE_VIDEO_TYPE) {
                            new FileShareWithinNativeDialogBox().InitRetrofitForDownloadingAndAfterShareTheFile(AppConfig.post_board_download_action_video, appPost.media_base_url, appPost.media_short_url, appPost.media_mime_type, appPost.message, MainActivity.ourContext);
                            Toast.makeText(MainActivity.ourContext, "30s video being prepared for share", Toast.LENGTH_LONG).show();
                        } else {
                            new FileShareWithinNativeDialogBox().ShareWithinTextMessageOnly(appPost.message, MainActivity.ourContext);
                        }
                        if (!appPost.is_share_updated) {
                            FirebaseDatabase.getInstance().getReference().child(appPost.table_key).child(appPost.reference_key).child("count_shares").addValueEventListener(new ValueEventListener() {
                                @Override
                                public void onDataChange(@NotNull DataSnapshot snapshot) {
                                    if (!appPost.is_share_updated) {

                                        appPost.count_shares = appPost.count_shares + 1;
                                        moreVideoDetailsAdapter.notifyDataSetChanged();

                                        Long value = (Long) snapshot.getValue();
                                        FirebaseDatabase.getInstance().getReference().child(appPost.table_key).child(appPost.reference_key).child("count_shares").setValue((value + 1));
                                        appPost.is_share_updated = true;
                                    }
                                }

                                @Override
                                public void onCancelled(@NotNull DatabaseError databaseError) {
                                }
                            });
//                    appPost.is_share_updated = true;
                        }

                    }
                }
            });
        }

        private void setForCommentsForUpdatedPostForUserForMoreVideoDetail(MoreVideoDetailsAdapter moreVideoDetailsAdapter, ArrayList<BestWishesPost.Result> fullAppPosts, BestWishesPost.Result appPost, int position, ImageView uImgPostComments, TextView uTxtPostComments) {

        }

        @SuppressLint("SetTextI18n")
        private void setForLikesForUpdatedPostForUserForMoreVideoDetail(MoreVideoDetailsAdapter moreVideoDetailsAdapter, ArrayList<BestWishesPost.Result> fullAppPosts, BestWishesPost.Result appPost, int position, ShineButton uImgPostLike, TextView uTxtPostLikes) {
            uImgPostLike.setChecked(appPost.is_liked);
            uTxtPostLikes.setText(appPost.count_likes + "");

            uImgPostLike.setOnCheckStateChangeListener(new ShineButton.OnCheckedChangeListener() {
                @Override
                public void onCheckedChanged(View view, boolean checked) {
                    if (!checked) {
                        appPost.is_liked = false;
                        appPost.count_likes = appPost.count_likes - 1;
                        moreVideoDetailsAdapter.notifyDataSetChanged();

                    } else {
                        appPost.is_liked = true;
                        appPost.count_likes = appPost.count_likes + 1;
                        moreVideoDetailsAdapter.notifyDataSetChanged();

                        if (!appPost.is_like_updated) {
                            FirebaseDatabase.getInstance().getReference().child(appPost.table_key).child(appPost.reference_key).child("count_likes").addValueEventListener(new ValueEventListener() {
                                @Override
                                public void onDataChange(@NotNull DataSnapshot snapshot) {
                                    if (!appPost.is_like_updated) {
                                        Long value = (Long) snapshot.getValue();
                                        FirebaseDatabase.getInstance().getReference().child(appPost.table_key).child(appPost.reference_key).child("count_likes").setValue((value + 1));
                                        appPost.is_like_updated = true;
                                    }
                                }

                                @Override
                                public void onCancelled(@NotNull DatabaseError databaseError) {
                                }
                            });
                        }
                    }
                }
            });
        }
    }

    public static class MoreVideoDetailsMainContent extends RecyclerView.ViewHolder {
        private final TextView uTxtPostLikes;
        private final TextView uTxtPostComments;
        private final TextView uTxtPostShares;
        private final AdvTextView uTxtPostMessage;
        private final CardView uCardViewVideoDetailMainContent;
        private final ImageView uImgVideoThumbnail;

        public MoreVideoDetailsMainContent(View inflate) {
            super(inflate);
            uTxtPostLikes = inflate.findViewById(R.id.uTxtPostLikes);

            uTxtPostComments = inflate.findViewById(R.id.uTxtPostComments);

            uTxtPostShares = inflate.findViewById(R.id.uTxtPostShares);

            uTxtPostMessage = inflate.findViewById(R.id.uTxtPostMessage);

            uImgVideoThumbnail = inflate.findViewById(R.id.uImgVideoThumbnail);

            uCardViewVideoDetailMainContent = inflate.findViewById(R.id.uCardViewVideoDetailMainContent);
        }

        @SuppressLint("SetTextI18n")
        public void onBindView(MoreVideoDetailsAdapter moreVideoDetailsAdapter, final ArrayList<BestWishesPost.Result> appPosts, final BestWishesPost.Result appPost, int position) {
            uTxtPostShares.setText(appPost.count_shares + "");
            uTxtPostComments.setText("0");
            uTxtPostLikes.setText(appPost.count_likes + "");
            uTxtPostMessage.setText(appPost.message);

            Glide.with(MainActivity.ourContext)
                    .load(appPost.media_thumbnail_url)
                    .into(uImgVideoThumbnail);

            uTxtPostMessage.setOnClickListener(new OnTapListener() {
                @Override
                public void onTapClick(View v) {
                    MoreVideoDetails.ourContext.setVideoSetupForMoreDetail(position);
                }
            });

            uCardViewVideoDetailMainContent.setOnClickListener(new OnTapListener() {
                @Override
                public void onTapClick(View v) {
                    MoreVideoDetails.ourContext.setVideoSetupForMoreDetail(position);
                }
            });
        }
    }

    // Text For Suggestion Dash Board Holder
    public static class TextForSuggestionDashBoardHolder extends RecyclerView.ViewHolder {
        private final TextView uTxtSuggestionMessage;
        private final CardView uCardViewSuggestionMessage;

        public TextForSuggestionDashBoardHolder(View inflate) {
            super(inflate);
            uTxtSuggestionMessage = inflate.findViewById(R.id.uTxtSuggestionMessage);
            uCardViewSuggestionMessage = inflate.findViewById(R.id.uCardViewSuggestionMessage);
        }

        public void onBindView(ArrayList<AppMessageSuggestion> appMessageSuggestions, AppMessageSuggestion appMessageSuggestion, int position, DashBoardTitleSuggestionAdapter dashBoardTitleSuggestionAdapter, BestWishesFragment bestWishesFragment) {
            uTxtSuggestionMessage.setText(appMessageSuggestion.getSuggestion());

            if (appMessageSuggestion.isSelected()) {
                uCardViewSuggestionMessage.setCardBackgroundColor(MainActivity.ourContext.getResources().getColor(R.color.colorActiveSuggestionRed));
            } else {
                uCardViewSuggestionMessage.setCardBackgroundColor(MainActivity.ourContext.getResources().getColor(R.color.colorWhite));
            }

            uCardViewSuggestionMessage.setOnClickListener(new OnTapListener() {
                @Override
                public void onTapClick(View v) {
                    for (int i = 0; i < appMessageSuggestions.size(); i++) {
                        appMessageSuggestions.get(i).setSelected(false);
                    }
                    appMessageSuggestion.setSelected(true);
                    dashBoardTitleSuggestionAdapter.notifyDataSetChanged();

                    bestWishesFragment.onAttachAllWishesPostIntoRecycler(appMessageSuggestion.getSuggestion());
                }
            });
        }
    }

    public static class DescriptionWithSingleVideoPostGalleryHolder extends RecyclerView.ViewHolder {
        private final AdvImageView uImgGalleryPostPicture;
        private final ConstraintLayout uConstraintLayoutGalleryPost;
        private final ConstraintSet set;
        private final CardView uCardViewMainForGalleryPost;
        private int setPosition;

        public DescriptionWithSingleVideoPostGalleryHolder(View inflate) {
            super(inflate);
            uCardViewMainForGalleryPost = (CardView) inflate.findViewById(R.id.uCardViewMainForGalleryPost);
            uImgGalleryPostPicture = (AdvImageView) inflate.findViewById(R.id.uImgGalleryPostPicture);
            uConstraintLayoutGalleryPost = inflate.findViewById(R.id.uConstraintLayoutGalleryPost);
            set = new ConstraintSet();
        }

        @SuppressLint({"SetTextI18n", "DefaultLocale"})
        public void onBindView(FragmentActivity activity, ArrayList<GalleryWishesPost.Result> galleryPostArrayList, GalleryWishesPost.Result galleryPost, int position) {
            uCardViewMainForGalleryPost.setCardBackgroundColor(galleryPost.color_code);

            uImgGalleryPostPicture.setScaleType(ImageView.ScaleType.FIT_XY);

            Glide.with(MainActivity.ourContext)
                    .load(ApiConfig.parseUrl(galleryPost.media_thumbnail_base_url + galleryPost.media_thumbnail_short_url))
                    .into(uImgGalleryPostPicture);

            String posterRatio = String.format("%d:%d", galleryPost.width, galleryPost.height);
            set.clone(uConstraintLayoutGalleryPost);
            set.setDimensionRatio(uImgGalleryPostPicture.getId(), posterRatio);
            set.applyTo(uConstraintLayoutGalleryPost);

            uImgGalleryPostPicture.setOnClickListener(new OnTapListener() {
                @Override
                public void onTapClick(View v) {
//                    uImgGalleryPostPicture.startAnimation(AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.anim_for_click_for_gallery_item));
                    uCardViewMainForGalleryPost.startAnimation(AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.anim_for_click_for_gallery_item));

                    AppConfig.appGalleryWishesFullScreenPosts.clear();

                    for (int i = 0; i < galleryPostArrayList.size(); i++) {
                        if (galleryPostArrayList.get(i).type == AppConfig.gallery_post_description_with_single_video) {
                            if (i == position) {
                                setPosition = AppConfig.appGalleryWishesFullScreenPosts.size();
                            }
                            AppConfig.appGalleryWishesFullScreenPosts.add(galleryPostArrayList.get(i));
                        } else if (galleryPostArrayList.get(i).type == AppConfig.gallery_post_description_with_single_mv) {
                            if (i == position) {
                                setPosition = AppConfig.appGalleryWishesFullScreenPosts.size();
                            }
                            AppConfig.appGalleryWishesFullScreenPosts.add(galleryPostArrayList.get(i));
                        }

                        if (i % 10 == 0) {
                            GalleryWishesPost.Result result = new GalleryWishesPost.Result();
                            result.type = AppConfig.gallery_post_description_with_single_native_ads_native_facebook;
                            AppConfig.appGalleryWishesFullScreenPosts.add(result);
                        }
                    }

                    if (Build.VERSION.SDK_INT < 21) {
                        Intent intent = new Intent(activity, GalleryWishesFullScreenOnlyVideoActivity_1.class);
                        intent.putExtra("_id", galleryPost._id);
                        intent.putExtra("position", setPosition);
                        activity.startActivityForResult(intent, 1001);
                    } else {
                        Intent intent = new Intent(activity, GalleryWishesFullScreenOnlyVideoActivity_1.class);
                        intent.putExtra("_id", galleryPost._id);
                        intent.putExtra("position", setPosition);
                        ActivityOptionsCompat options = ActivityOptionsCompat.makeSceneTransitionAnimation(activity, uCardViewMainForGalleryPost, activity.getString(R.string.transition_test));
                        activity.startActivityForResult(intent, 1001, options.toBundle());
                    }
                }
            });

            uConstraintLayoutGalleryPost.setOnClickListener(new OnTapListener() {
                @Override
                public void onTapClick(View v) {
//                    uImgGalleryPostPicture.startAnimation(AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.anim_for_click_for_gallery_item));
                    uCardViewMainForGalleryPost.startAnimation(AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.anim_for_click_for_gallery_item));

                    AppConfig.appGalleryWishesFullScreenPosts.clear();

                    for (int i = 0; i < galleryPostArrayList.size(); i++) {
                        if (galleryPostArrayList.get(i).type == AppConfig.gallery_post_description_with_single_video) {
                            if (i == position) {
                                setPosition = AppConfig.appGalleryWishesFullScreenPosts.size();
                            }
                            AppConfig.appGalleryWishesFullScreenPosts.add(galleryPostArrayList.get(i));
                        } else if (galleryPostArrayList.get(i).type == AppConfig.gallery_post_description_with_single_mv) {
                            if (i == position) {
                                setPosition = AppConfig.appGalleryWishesFullScreenPosts.size();
                            }
                            AppConfig.appGalleryWishesFullScreenPosts.add(galleryPostArrayList.get(i));
                        }

                        if (i % 10 == 0) {
                            GalleryWishesPost.Result result = new GalleryWishesPost.Result();
                            result.type = AppConfig.gallery_post_description_with_single_native_ads_native_facebook;
                            AppConfig.appGalleryWishesFullScreenPosts.add(result);
                        }
                    }

                    if (Build.VERSION.SDK_INT < 21) {
                        Intent intent = new Intent(activity, GalleryWishesFullScreenOnlyVideoActivity.class);
                        intent.putExtra("_id", galleryPost._id);
                        intent.putExtra("position", setPosition);
                        activity.startActivity(intent);
                    } else {
                        Intent intent = new Intent(activity, GalleryWishesFullScreenOnlyVideoActivity.class);
                        intent.putExtra("_id", galleryPost._id);
                        intent.putExtra("position", setPosition);
                        ActivityOptionsCompat options = ActivityOptionsCompat.makeSceneTransitionAnimation(activity, v, activity.getString(R.string.transition_test));
                        activity.startActivityForResult(intent, 1001, options.toBundle());
                    }
                }
            });
        }
    }

    public static class DownloadOnlyTextHolder extends RecyclerView.ViewHolder {
        private final AdvTextView uTxtPostMessage;
        private final AdvTextView uTxtPostUpName;
        private final AdvTextView uTxtPostUpForWhat;

        public DownloadOnlyTextHolder(View inflate) {
            super(inflate);
            uTxtPostMessage = inflate.findViewById(R.id.uTxtPostMessage);

            uTxtPostUpName = inflate.findViewById(R.id.uTxtPostUpName);
            uTxtPostUpForWhat = inflate.findViewById(R.id.uTxtPostUpForWhat);
        }

        public void onBindView(AppDownload appDownload, int position) {
            // For Message
            if (appDownload.message.equals("No message") || appDownload.message.equals("") || appDownload.message.isEmpty()) {
                uTxtPostMessage.setVisibility(AdvTextView.GONE);
            } else {
                uTxtPostMessage.setVisibility(AdvTextView.VISIBLE);
                uTxtPostMessage.setText(appDownload.message);
            }

            uTxtPostUpName.setText(appDownload.publisher_name);
            uTxtPostUpForWhat.setText(appDownload.publisher_for_what);
        }
    }

    public static class DownloadTextWithImageHolder extends RecyclerView.ViewHolder {
        private final AdvTextView uTxtPostMessage;
        private final AdvTextView uTxtPostUpName;
        private final AdvTextView uTxtPostUpForWhat;
        private final ConstraintLayout uConstraintPostImageOrDetail;
        private final PhotoView uImgPostImageOrDetail;
        private final ConstraintSet set;
        private final ConstraintLayout uConstraintPostBoardShare;
        private final ImageView uImgPostBoardShare;

        public DownloadTextWithImageHolder(View inflate) {
            super(inflate);
            uTxtPostMessage = inflate.findViewById(R.id.uTxtPostMessage);

            uTxtPostUpName = inflate.findViewById(R.id.uTxtPostUpName);
            uTxtPostUpForWhat = inflate.findViewById(R.id.uTxtPostUpForWhat);

            uConstraintPostImageOrDetail = inflate.findViewById(R.id.uConstraintPostImageOrDetail);
            uImgPostImageOrDetail = inflate.findViewById(R.id.uImgPostImageOrDetail);

            uConstraintPostBoardShare = inflate.findViewById(R.id.uConstraintPostBoardShare);
            uImgPostBoardShare = inflate.findViewById(R.id.uImgPostBoardShare);

            set = new ConstraintSet();
        }

        public void onBindView(AppDownload appDownload, int position) {
            // For Message
            if (appDownload.message.equals("No message") || appDownload.message.equals("") || appDownload.message.isEmpty()) {
                uTxtPostMessage.setVisibility(AdvTextView.GONE);
            } else {
                uTxtPostMessage.setVisibility(AdvTextView.VISIBLE);
                uTxtPostMessage.setText(appDownload.message);
            }

            uTxtPostUpName.setText(appDownload.publisher_name);
            uTxtPostUpForWhat.setText(appDownload.publisher_for_what);

            Glide.with(MainActivity.ourContext)
                    .load(appDownload.media_url)
                    .into(uImgPostImageOrDetail);

            String posterRatio = String.format(Locale.ENGLISH, "%d:%d", appDownload.width, appDownload.height);
            set.clone(uConstraintPostImageOrDetail);
            set.setDimensionRatio(uImgPostImageOrDetail.getId(), posterRatio);
            set.applyTo(uConstraintPostImageOrDetail);

            uConstraintPostBoardShare.setOnClickListener(new OnTapListener() {
                @Override
                public void onTapClick(View v) {
                    uImgPostBoardShare.startAnimation(AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.anim_for_all_click));
                    new FileShareWithinNativeDialogBox().ShareWithinTextAndImageMessageFromDownloaded(appDownload, position, MainActivity.ourContext);
                }
            });

            uImgPostImageOrDetail.setOnClickListener(new OnTapListener() {
                @Override
                public void onTapClick(View v) {
//                    uImgPostImageOrDetail.startAnimation(AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.anim_for_all_click));
                    if (Build.VERSION.SDK_INT < 21) {
                        Intent intent = new Intent(MainActivity.ourContext, FullScreenPictureViewActivity.class);
                        intent.putExtra("imageUrl", appDownload.media_url);
                        intent.putExtra("type", 111);
                        MainActivity.ourContext.startActivity(intent);
                    } else {
                        Intent intent = new Intent(MainActivity.ourContext, FullScreenPictureViewActivity.class);
                        intent.putExtra("imageUrl", appDownload.media_url);
                        intent.putExtra("type", 111);
                        ActivityOptionsCompat options = ActivityOptionsCompat.makeSceneTransitionAnimation(MainActivity.ourContext, v, MainActivity.ourContext.getString(R.string.transition_test));
                        MainActivity.ourContext.startActivity(intent, options.toBundle());
                    }
                }
            });
        }
    }

    public static class DownloadOnlyAdsHolder extends RecyclerView.ViewHolder {
        public DownloadOnlyAdsHolder(View inflate) {
            super(inflate);
        }

        public void onBindView(AppDownload appDownload, int position) {

        }
    }

    public static class DownloadTextWithVideoHolder extends RecyclerView.ViewHolder {
        private final AdvTextView uTxtPostMessage;
        private final AdvTextView uTxtPostUpName;
        private final AdvTextView uTxtPostUpForWhat;
        private final JzvdStd uJzvdStdPostVideoPlayer;
        private final ConstraintLayout uConstraintPostBoardShare;
        private final ImageView uImgPostBoardShare;

        public DownloadTextWithVideoHolder(View inflate) {
            super(inflate);
            uTxtPostMessage = inflate.findViewById(R.id.uTxtPostMessage);
            uTxtPostUpName = inflate.findViewById(R.id.uTxtPostUpName);
            uTxtPostUpForWhat = inflate.findViewById(R.id.uTxtPostUpForWhat);

            uJzvdStdPostVideoPlayer = inflate.findViewById(R.id.uJzvdStdPostVideoPlayer);

            uConstraintPostBoardShare = inflate.findViewById(R.id.uConstraintPostBoardShare);
            uImgPostBoardShare = inflate.findViewById(R.id.uImgPostBoardShare);
        }

        public void onBindView(AppDownload appDownload, int position) {
            // For Message
            if (appDownload.message.equals("No message") || appDownload.message.equals("") || appDownload.message.isEmpty()) {
                uTxtPostMessage.setVisibility(AdvTextView.GONE);
            } else {
                uTxtPostMessage.setVisibility(AdvTextView.VISIBLE);
                uTxtPostMessage.setText(appDownload.message);
            }

            uTxtPostUpName.setText(appDownload.publisher_name);

            if (appDownload.publisher_for_what.equals("No message") || appDownload.publisher_for_what.equals("") || appDownload.publisher_for_what.isEmpty()) {
                uTxtPostUpForWhat.setVisibility(AdvTextView.GONE);
            } else {
                uTxtPostUpForWhat.setVisibility(AdvTextView.VISIBLE);
                uTxtPostUpForWhat.setText(appDownload.publisher_for_what);
            }

            uJzvdStdPostVideoPlayer.setUp(appDownload.media_url, "", Jzvd.SCREEN_WINDOW_NORMAL);

//            uJzvdStdPostVideoPlayer.thumbImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);

            Glide.with(MainActivity.ourContext)
                    .load(appDownload.media_url)
                    .into(uJzvdStdPostVideoPlayer.thumbImageView);

            uConstraintPostBoardShare.setOnClickListener(new OnTapListener() {
                @Override
                public void onTapClick(View v) {
                    uImgPostBoardShare.startAnimation(AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.anim_for_all_click));
                    new FileShareWithinNativeDialogBox().ShareWithinTextAndVideoMessageFromDownloaded(appDownload, position, MainActivity.ourContext);
//                    BackgroundInterstitialAdsFacebook.getInstance(MainActivity.ourContext);
//                    MainActivity.ourContext.startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=app.buzz.share")));

                    /*String playStoreMarketUrl = "market://details?id=";
                    String playStoreWebUrl = "https://play.google.com/store/apps/details?id=";
                    String packageName = MainActivity.ourContext.getPackageName();
                    try {
                        Intent intent =MainActivity.ourContext.getPackageManager()
                                .getLaunchIntentForPackage("com.android.vending");
                        if (intent != null) {
                            ComponentName androidComponent = new ComponentName("com.android.vending",
                                    "com.google.android.finsky.activities.LaunchUrlHandlerActivity");
                            intent.setComponent(androidComponent);
                            intent.setData(Uri.parse(playStoreMarketUrl + packageName));
                        } else {
                            intent = new Intent(Intent.ACTION_VIEW, Uri.parse(playStoreMarketUrl + packageName));
                        }
                        MainActivity.ourContext.startActivity(intent);
                    } catch (ActivityNotFoundException e) {
                        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(playStoreWebUrl + packageName));
                        MainActivity.ourContext.startActivity(intent);
                    }*/

                    /*try {
                        Intent intent = new Intent();
                        String manufacturer = android.os.Build.MANUFACTURER;
                        if ("xiaomi".equalsIgnoreCase(manufacturer)) {
                            intent.setComponent(new ComponentName("com.miui.securitycenter", "com.miui.permcenter.autostart.AutoStartManagementActivity"));
                        } else if ("oppo".equalsIgnoreCase(manufacturer)) {
                            intent.setComponent(new ComponentName("com.coloros.safecenter", "com.coloros.safecenter.permission.startup.StartupAppListActivity"));
                        } else if ("vivo".equalsIgnoreCase(manufacturer)) {
                            intent.setComponent(new ComponentName("com.vivo.permissionmanager", "com.vivo.permissionmanager.activity.BgStartUpManagerActivity"));
                        }

                        List<ResolveInfo> list =  MainActivity.ourContext.getPackageManager().queryIntentActivities(intent, PackageManager.MATCH_DEFAULT_ONLY);
                        if  (list.size() > 0) {
                            MainActivity.ourContext.startActivity(intent);
                        }
                    } catch (Exception e) {
//                        Crashlytics.logException(e);
                    }*/

                }
            });
        }
    }

    public static class MultiplePictureWesternLiveChatMessageHolder extends RecyclerView.ViewHolder {
        private final RecyclerView uReviewLiveChatMessageForMultiplePicture;
        private final FrameLayout mImageLeft;
        private final FrameLayout mImageRight;
        private final TextView mTvTimeMessage;
        private final LinearLayout mLL_Message_list_row;
        private final ConstraintLayout mConstraintLayout;
        private SkidRightLayoutManager skidRightLayoutManager;

        public MultiplePictureWesternLiveChatMessageHolder(View inflate) {
            super(inflate);
            mTvTimeMessage = inflate.findViewById(R.id.uTvTimeMessage);

            mLL_Message_list_row = inflate.findViewById(R.id.LL_Message_list_row);
            mConstraintLayout = inflate.findViewById(R.id.constraintLayout);

            mImageLeft = inflate.findViewById(R.id.uImageLeft);
            mImageRight = inflate.findViewById(R.id.uImageRight);

            uReviewLiveChatMessageForMultiplePicture = inflate.findViewById(R.id.uReviewLiveChatMessageForMultiplePicture);
        }

        public void onBindView(AppMessages appMessages, int position) {
            if (appMessages.key_from_me == AppConfig.key_send_from_me) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) mLL_Message_list_row.getLayoutParams();
                layoutParams.gravity = Gravity.END;
                mImageRight.setVisibility(ImageView.VISIBLE);
                mImageLeft.setVisibility(ImageView.GONE);
                mConstraintLayout.setBackgroundResource(R.drawable.xml_live_chat_background_message_send);

            } else {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) mLL_Message_list_row.getLayoutParams();
                layoutParams.gravity = Gravity.START;
                mImageRight.setVisibility(ImageView.GONE);
                mImageLeft.setVisibility(ImageView.VISIBLE);
                mConstraintLayout.setBackgroundResource(R.drawable.xml_live_chat_background_message_from);
            }

            Date date12 = new Date(appMessages.timestamp);
            mTvTimeMessage.setText(DateUtils.getHHmmDateFormat().format(date12));

            final LiveChatMultiplePictureAdapter liveChatMultiplePictureAdapter = new LiveChatMultiplePictureAdapter(appMessages.otherMediaUrlForMessage, MainActivity.ourContext, "temp");

            skidRightLayoutManager = new SkidRightLayoutManager(1.20f, 0.85f);
            uReviewLiveChatMessageForMultiplePicture.setLayoutManager(skidRightLayoutManager);

            uReviewLiveChatMessageForMultiplePicture.setAdapter(liveChatMultiplePictureAdapter);
            uReviewLiveChatMessageForMultiplePicture.setOnFlingListener(null);
        }
    }

    public static class VideoLiveChatMessageHolder extends RecyclerView.ViewHolder {
        private final FrameLayout mImageLeft;
        private final FrameLayout mImageRight;
        private final TextView mTvTimeMessage;
        private final LinearLayout mLL_Message_list_row;
        private final ConstraintLayout mConstraintLayout;

        private final JzvdStd uJzvdStdPostVideoPlayer;

        private final ConstraintLayout uConstraintChatItemShare;
        private final ImageView uImgChatItemShare;

        public VideoLiveChatMessageHolder(View inflate) {
            super(inflate);
            mTvTimeMessage = (TextView) inflate.findViewById(R.id.uTvTimeMessage);

            mLL_Message_list_row = (LinearLayout) inflate.findViewById(R.id.LL_Message_list_row);
            mConstraintLayout = (ConstraintLayout) inflate.findViewById(R.id.constraintLayout);

            mImageLeft = (FrameLayout) inflate.findViewById(R.id.uImageLeft);
            mImageRight = (FrameLayout) inflate.findViewById(R.id.uImageRight);

            uJzvdStdPostVideoPlayer = (JzvdStd) inflate.findViewById(R.id.uJzvdStdPostVideoPlayer);

            uConstraintChatItemShare = (ConstraintLayout) inflate.findViewById(R.id.uConstraintChatItemShare);
            uImgChatItemShare = (ImageView) inflate.findViewById(R.id.uImgChatItemShare);
        }

        public void onBindView(AppMessages appMessages, int position) {
            if (appMessages.key_from_me == AppConfig.key_send_from_me) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) mLL_Message_list_row.getLayoutParams();
                layoutParams.gravity = Gravity.END;
                mImageRight.setVisibility(ImageView.VISIBLE);
                mImageLeft.setVisibility(ImageView.GONE);
                mConstraintLayout.setBackgroundResource(R.drawable.xml_live_chat_background_message_send);

            } else {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) mLL_Message_list_row.getLayoutParams();
                layoutParams.gravity = Gravity.START;
                mImageRight.setVisibility(ImageView.GONE);
                mImageLeft.setVisibility(ImageView.VISIBLE);
                mConstraintLayout.setBackgroundResource(R.drawable.xml_live_chat_background_message_from);
            }

            Date date12 = new Date(appMessages.timestamp);
            mTvTimeMessage.setText(DateUtils.getHHmmDateFormat().format(date12));

            uJzvdStdPostVideoPlayer.setUp(appMessages.media_url, "", Jzvd.SCREEN_WINDOW_NORMAL);

            uJzvdStdPostVideoPlayer.thumbImageView.setScaleType(ImageView.ScaleType.FIT_XY);

            Glide.with(MainActivity.ourContext)
                    .load(appMessages.media_url)
                    .into(uJzvdStdPostVideoPlayer.thumbImageView);

            uConstraintChatItemShare.setOnClickListener(new OnTapListener() {
                @Override
                public void onTapClick(View v) {
                    uImgChatItemShare.startAnimation(AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.anim_for_all_click));

                    AppDownload appDownload = new AppDownload();
                    appDownload.publisher_name = MainActivity.ourContext.getResources().getString(R.string.assistant_name);
                    appDownload.publisher_for_what = MainActivity.ourContext.getResources().getString(R.string.assistant_for_what);
                    appDownload.data = "No data";
                    appDownload.message = "No message";
                    appDownload.media_mime_type = appMessages.media_mime_type;
                    appDownload.media_mime_type_int = appMessages.media_mime_type_int;
                    appDownload.width = 1200;
                    appDownload.height = 800;
                    appDownload.status = appMessages.status;
                    appDownload.type = AppConfig.post_board_downloaded_video;

                    FileDownloaderWithinNativeNotificationIntentService.startDownloadIntentService(appDownload, AppConfig.post_board_download_action_video, appMessages.media_base_url, appMessages.media_sort_url, appMessages.media_mime_type, "", MainActivity.ourContext);
                    Toast.makeText(MainActivity.ourContext, "30s video being downloaded", Toast.LENGTH_LONG).show();
                }
            });
        }
    }

    public static class AdsForMultiplePictureHolder extends RecyclerView.ViewHolder {
        public AdsForMultiplePictureHolder(View inflate) {
            super(inflate);
        }

        public void onBindView(AppMessages.OtherMediaUrlForMessage otherMediaUrlForMessage, int position) {

        }
    }

    public static class textWithSingleNaiveAdsNativeFacebookPostBoardHolder extends RecyclerView.ViewHolder {
        private final LinearLayout adChoicesContainer;
        private final de.hdodenhof.circleimageview.CircleImageView nativeAdIcon;
        private final AdvTextView nativeAdTitle;
        private final AdvTextView nativeAdBody;
        private final MediaView nativeAdMedia;
        private final TextView sponsoredLabel;
        private final TextView nativeAdSocialContext;
        private final Button nativeAdCallToAction;
        private final View inflate;
        private final LinearLayout uConstraintLayoutAdsUnit;
        private final ProgressBar progressBar;
        private NativeAd nativeAd;
        private AdChoicesView adChoicesView;

        public textWithSingleNaiveAdsNativeFacebookPostBoardHolder(View inflate) {
            super(inflate);
            this.inflate = inflate;

            uConstraintLayoutAdsUnit = (LinearLayout) inflate.findViewById(R.id.uConstraintLayoutAdsUnit);
            adChoicesContainer = inflate.findViewById(R.id.ad_choices_container);

            nativeAdIcon = (de.hdodenhof.circleimageview.CircleImageView) inflate.findViewById(R.id.native_ad_icon);
            nativeAdTitle = inflate.findViewById(R.id.native_ad_title);
            nativeAdBody = inflate.findViewById(R.id.uTxtPostMessage);
            nativeAdMedia = inflate.findViewById(R.id.native_ad_media);
            sponsoredLabel = inflate.findViewById(R.id.native_ad_sponsored_label);

            nativeAdSocialContext = inflate.findViewById(R.id.native_ad_social_context);
            nativeAdCallToAction = inflate.findViewById(R.id.native_ad_call_to_action);
            progressBar = (ProgressBar) inflate.findViewById(R.id.progressBar);
        }

        public void onBindView(MainPostBoardAdapter mainPostBoardAdapter, ArrayList<BestWishesPost.Result> fullAppPosts, BestWishesPost.Result appPost, int position) {
            nativeAd = new NativeAd(MainActivity.ourContext, MainActivity.ourContext.getResources().getString(R.string.ads_for_best_wishes_facebook_native_ads_native_1_3));

            nativeAd.setAdListener(new NativeAdListener() {
                @Override
                public void onMediaDownloaded(Ad ad) {
                    if (nativeAd == ad) {
                        Log.d("Hidden", "onMediaDownloaded");
                    }
                }

                @Override
                public void onError(Ad ad, AdError adError) {
                    //Log.d("Hidden", ad.getPlacementId() + " Ad failed to load: " + adError.getErrorMessage() + " and " + adError.toString());
                }

                @Override
                public void onAdLoaded(Ad ad) {

                    if (nativeAd == null || nativeAd != ad) {
                        return;
                    }

                    nativeAd.unregisterView();

                    if (adChoicesView == null && adChoicesContainer != null) {
                        adChoicesView = new AdChoicesView(MainActivity.ourContext, nativeAd, true);
                        adChoicesContainer.addView(adChoicesView, 0);
                    }
//                    inflateAd(nativeAd, adView, getActivity());

                    nativeAdMedia.setListener(new MediaViewListener() {
                        @Override
                        public void onVolumeChange(MediaView mediaView, float volume) {
                            Log.i("Hidden", "MediaViewEvent: Volume " + volume);
                        }

                        @Override
                        public void onPause(MediaView mediaView) {
                            Log.i("Hidden", "MediaViewEvent: Paused");
                        }

                        @Override
                        public void onPlay(MediaView mediaView) {
                            Log.i("Hidden", "MediaViewEvent: Play");
                        }

                        @Override
                        public void onFullscreenBackground(MediaView mediaView) {
                            Log.i("Hidden", "MediaViewEvent: FullscreenBackground");
                        }

                        @Override
                        public void onFullscreenForeground(MediaView mediaView) {
                            Log.i("Hidden", "MediaViewEvent: FullscreenForeground");
                        }

                        @Override
                        public void onExitFullscreen(MediaView mediaView) {
                            Log.i("Hidden", "MediaViewEvent: ExitFullscreen");
                        }

                        @Override
                        public void onEnterFullscreen(MediaView mediaView) {
                            Log.i("Hidden", "MediaViewEvent: EnterFullscreen");
                        }

                        @Override
                        public void onComplete(MediaView mediaView) {
                            Log.i("Hidden", "MediaViewEvent: Completed");
                        }
                    });

                    nativeAdSocialContext.setText(nativeAd.getAdSocialContext());
                    nativeAdCallToAction.setText(nativeAd.getAdCallToAction());
                    nativeAdCallToAction.setVisibility(nativeAd.hasCallToAction() ? View.VISIBLE : View.INVISIBLE);
                    nativeAdTitle.setText(nativeAd.getAdvertiserName());
                    nativeAdBody.setText(nativeAd.getAdBodyText());
                    sponsoredLabel.setText(nativeAd.getSponsoredTranslation());


                    List<View> clickableViews = new ArrayList<>();
                    clickableViews.add(nativeAdIcon);
                    clickableViews.add(nativeAdMedia);
                    clickableViews.add(nativeAdCallToAction);
                    nativeAd.registerViewForInteraction(inflate, nativeAdMedia, nativeAdIcon, clickableViews);

                    NativeAdBase.NativeComponentTag.tagView(nativeAdIcon, NativeAdBase.NativeComponentTag.AD_ICON);
                    NativeAdBase.NativeComponentTag.tagView(nativeAdTitle, NativeAdBase.NativeComponentTag.AD_TITLE);
                    NativeAdBase.NativeComponentTag.tagView(nativeAdBody, NativeAdBase.NativeComponentTag.AD_BODY);
                    NativeAdBase.NativeComponentTag.tagView(nativeAdSocialContext, NativeAdBase.NativeComponentTag.AD_SOCIAL_CONTEXT);
                    NativeAdBase.NativeComponentTag.tagView(nativeAdCallToAction, NativeAdBase.NativeComponentTag.AD_CALL_TO_ACTION);

                    uConstraintLayoutAdsUnit.setVisibility(LinearLayout.VISIBLE);
                    progressBar.setVisibility(ProgressBar.GONE);

                    nativeAd.setOnTouchListener(new View.OnTouchListener() {
                        @SuppressLint("ClickableViewAccessibility")
                        @Override
                        public boolean onTouch(View view, MotionEvent event) {
                            if (event.getAction() == MotionEvent.ACTION_DOWN) {
                                int i = view.getId();
                                if (i == R.id.native_ad_call_to_action) {
                                    Log.d("Hidden", "Call to action button clicked");
                                } else if (i == R.id.native_ad_media) {
                                    Log.d("Hidden", "Main image clicked");
                                } else {
                                    Log.d("Hidden", "Other ad component clicked");
                                }
                            }
                            return false;
                        }
                    });
                }

                @Override
                public void onAdClicked(Ad ad) {
                    Log.d("Hidden", "onAdClicked");
                }

                @Override
                public void onLoggingImpression(Ad ad) {
                    Log.d("Hidden", "onLoggingImpression");
                }
            });

            nativeAd.loadAd();
        }
    }

    public static class noLayoutPostBoardHolder extends RecyclerView.ViewHolder {
        public noLayoutPostBoardHolder(View inflate) {
            super(inflate);
        }

        public void onBindView(MainPostBoardAdapter mainPostBoardAdapter, ArrayList<BestWishesPost.Result> appPosts, BestWishesPost.Result appPost, int position) {

        }
    }

    public static class DescriptionWithSingleFacebookNativeNativeAdsNativePostGalleryHolder extends RecyclerView.ViewHolder {
        private final LinearLayout adChoicesContainer;
        private final com.facebook.ads.MediaView nativeAdIcon;
        private final AdvTextView nativeAdTitle;
        private final AdvTextView nativeAdBody;
        private final MediaView nativeAdMedia;
        private final TextView sponsoredLabel;
        private final TextView nativeAdSocialContext;
        private final Button nativeAdCallToAction;
        private final View inflate;
        private final LinearLayout uConstraintLayoutAdsUnit;
        private final ProgressBar progressBar;
        private final CardView uCardViewMainForGalleryPost;
        private NativeAd nativeAd;
        private AdOptionsView adOptionsView;
        private NativeAdLayout nativeAdLayout;

        public DescriptionWithSingleFacebookNativeNativeAdsNativePostGalleryHolder(View inflate) {
            super(inflate);
            this.inflate = inflate;
            uCardViewMainForGalleryPost = (CardView) inflate.findViewById(R.id.uCardViewMainForGalleryPost);

            uConstraintLayoutAdsUnit = (LinearLayout) inflate.findViewById(R.id.uConstraintLayoutAdsUnit);
            adChoicesContainer = inflate.findViewById(R.id.ad_choices_container);

            nativeAdIcon = inflate.findViewById(R.id.native_ad_icon);
            nativeAdTitle = inflate.findViewById(R.id.native_ad_title);
            nativeAdBody = inflate.findViewById(R.id.uTxtPostMessage);
            nativeAdMedia = inflate.findViewById(R.id.native_ad_media);
            sponsoredLabel = inflate.findViewById(R.id.native_ad_sponsored_label);

            nativeAdLayout = inflate.findViewById(R.id.native_ad_container);

            nativeAdSocialContext = inflate.findViewById(R.id.native_ad_social_context);
            nativeAdCallToAction = inflate.findViewById(R.id.native_ad_call_to_action);
            progressBar = (ProgressBar) inflate.findViewById(R.id.progressBar);
        }

        public void onBindView(FragmentActivity activity, ArrayList<GalleryWishesPost.Result> galleryPostArrayList, GalleryWishesPost.Result galleryPost, int position) {
//            uCardViewMainForGalleryPost.setCardBackgroundColor(galleryPost.color_code);

            nativeAd = new NativeAd(MainActivity.ourContext, MainActivity.ourContext.getResources().getString(R.string.ads_for_gallery_tile_facebook_native_ads_native_1_2));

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
                        adOptionsView = new AdOptionsView(MainActivity.ourContext, nativeAd, nativeAdLayout);
                        adChoicesContainer.removeAllViews();
                        adChoicesContainer.addView(adOptionsView, 0);
                    }

                    nativeAdSocialContext.setText(nativeAd.getAdSocialContext());
                    nativeAdCallToAction.setText(nativeAd.getAdCallToAction());
                    nativeAdCallToAction.setVisibility(nativeAd.hasCallToAction() ? View.VISIBLE : View.INVISIBLE);
                    nativeAdTitle.setEmojiText(nativeAd.getAdvertiserName(), 15, 16);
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

                    uConstraintLayoutAdsUnit.setVisibility(LinearLayout.VISIBLE);
                    progressBar.setVisibility(ProgressBar.GONE);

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
        }
    }

    public static class DescriptionWithSingleFacebookHScrollNativeAdsNativePostGalleryHolder extends RecyclerView.ViewHolder {
        private final LinearLayout uConstraintLayoutGalleryPost;
        private final CardView uCardViewMainForGalleryPost;
        private NativeAdScrollView scrollView;
        private NativeAdsManager manager;

        public DescriptionWithSingleFacebookHScrollNativeAdsNativePostGalleryHolder(View inflate) {
            super(inflate);
            uCardViewMainForGalleryPost = (CardView) inflate.findViewById(R.id.uCardViewMainForGalleryPost);
            uConstraintLayoutGalleryPost = inflate.findViewById(R.id.uConstraintLayoutGalleryPost);
        }

        public void onBindView(FragmentActivity activity, ArrayList<GalleryWishesPost.Result> galleryPostArrayList, GalleryWishesPost.Result galleryPost, int position) {
//            uCardViewMainForGalleryPost.setCardBackgroundColor(galleryPost.color_code);

            manager = new NativeAdsManager(MainActivity.ourContext, MainActivity.ourContext.getResources().getString(R.string.ads_for_gallery_tile_facebook_h_scroll_native_ads_native_1_1), 5);

            manager.setListener(new NativeAdsManager.Listener() {
                @Override
                public void onAdsLoaded() {
                    if (scrollView != null) {
                        uConstraintLayoutGalleryPost.removeView(scrollView);
                    }

                    if (scrollView == null) {
                        manager = new NativeAdsManager(MainActivity.ourContext, MainActivity.ourContext.getResources().getString(R.string.ads_for_gallery_tile_facebook_h_scroll_native_ads_native_1_1), 5);
                    } else {
                        scrollView = new NativeAdScrollView(MainActivity.ourContext, manager, NativeAdView.Type.HEIGHT_400);
                        uConstraintLayoutGalleryPost.addView(scrollView);
                    }
                }

                @Override
                public void onAdError(AdError adError) {
                    Log.d("Hidden", adError.getErrorMessage() + " And " + adError.toString());
                }
            });

            manager.loadAds(NativeAd.MediaCacheFlag.ALL);
            manager.loadAds();
        }
    }

    public static class textWithSingleHScrollAdsNativeFacebookPostBoardHolder extends RecyclerView.ViewHolder {
        private final LinearLayout uConstraintLayoutGalleryPost;
        private NativeAdScrollView scrollView;
        private NativeAdsManager manager;

        public textWithSingleHScrollAdsNativeFacebookPostBoardHolder(View inflate) {
            super(inflate);
            uConstraintLayoutGalleryPost = inflate.findViewById(R.id.uConstraintLayoutGalleryPost);
        }

        public void onBindView(MainPostBoardAdapter mainPostBoardAdapter, ArrayList<BestWishesPost.Result> appPosts, BestWishesPost.Result appPost, int position) {
            MainActivity.ourContext.runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    manager = new NativeAdsManager(MainActivity.ourContext, MainActivity.ourContext.getResources().getString(R.string.ads_for_best_wishes_facebook_h_scroll_native_ads_native_2_1), 5);
                    manager.loadAds(NativeAd.MediaCacheFlag.ALL);
                    manager.setListener(new NativeAdsManager.Listener() {
                        @Override
                        public void onAdsLoaded() {
                            if (scrollView != null) {
                                uConstraintLayoutGalleryPost.removeView(scrollView);
                            }
                            if (scrollView == null) {
                                manager = new NativeAdsManager(MainActivity.ourContext, MainActivity.ourContext.getResources().getString(R.string.ads_for_best_wishes_facebook_h_scroll_native_ads_native_2_1), 5);

                            } else {
                                scrollView = new NativeAdScrollView(MainActivity.ourContext, manager, 400);
//                                scrollView = new NativeAdScrollView(MainActivity.ourContext, manager, NativeAdView.Type.HEIGHT_400);
                                uConstraintLayoutGalleryPost.addView(scrollView);
                            }
                        }

                        @Override
                        public void onAdError(AdError adError) {
                            Log.d("Hidden", adError.getErrorMessage() + " And " + adError.toString());
                        }
                    });
                    manager.loadAds(NativeAd.MediaCacheFlag.ALL);
                    manager.loadAds();
                }
            });
        }
    }

    public static class storyForVideoHolder extends RecyclerView.ViewHolder {
        private final TextView mTitle;
        private final ConstraintLayout uConstraintLayoutStory;
        private final CircleImageView uImgWhatsAppStatus;

        public storyForVideoHolder(View inflate) {
            super(inflate);
            uImgWhatsAppStatus = inflate.findViewById(R.id.uImgWhatsAppStatus);
            uConstraintLayoutStory = inflate.findViewById(R.id.uConstraintLayoutStory);
            mTitle = inflate.findViewById(R.id.uTitle);
        }

        @SuppressLint("SetTextI18n")
        public void onBindView(ArrayList<Stories> stories, Stories story, int position) {
            uConstraintLayoutStory.setOnClickListener(new OnTapListener() {
                @Override
                public void onTapClick(View v) {
                    uConstraintLayoutStory.startAnimation(AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.anim_for_all_click));

                    AppConfig.appFullScreenTypeOfViews.clear();

                    for (int i = 0; i < stories.size(); i++) {
                        AppConfig.appFullScreenTypeOfViews.add(new AppFullScreenTypeOfView(i, stories.get(i).media_name, stories.get(i).media_url, stories.get(i).media_mime_type, stories.get(i).media_creation_date, stories.get(i).type));
                    }

                    if (Build.VERSION.SDK_INT < 21) {
                        Intent intent = new Intent(MainActivity.ourContext, FullScreenActivityForStoryAllTypeOfView.class);
//                        intent.putExtra("imageUrl", appMessages.media_url);
                        intent.putExtra("position", position);
//                        intent.putExtra("imageBaseUrl", appMessages.media_base_url);
//                        intent.putExtra("imageSortUrl", appMessages.media_sort_url);
                        MainActivity.ourContext.startActivity(intent);
                    } else {
                        Intent intent = new Intent(MainActivity.ourContext, FullScreenActivityForStoryAllTypeOfView.class);
//                        intent.putExtra("imageUrl", appMessages.media_url);
//                        intent.putExtra("imageBaseUrl", appMessages.media_base_url);
//                        intent.putExtra("imageSortUrl", appMessages.media_sort_url);
                        intent.putExtra("position", position);
//                        fullScreenActivityForAllTypeOfViewAdapter.position = position;
                        ActivityOptionsCompat options = ActivityOptionsCompat.makeSceneTransitionAnimation(MainActivity.ourContext, v, MainActivity.ourContext.getString(R.string.transition_test));
                        MainActivity.ourContext.startActivity(intent, options.toBundle());
//                        MainActivity.ourContext.startActivity(intent);

                    }
                }
            });
            mTitle.setText(story.media_creation_date + "");

            Glide.with(MainActivity.ourContext)
                    .load(story.media_url)
                    .into(uImgWhatsAppStatus);
        }
    }

    public static class FullScreenStoryForPictureHolder extends RecyclerView.ViewHolder {
        private final PhotoView uImgFullScreenStoryForPicture;
        private final TextView uTxtStoryUpdatedTime;
        private final CircleImageView uImgStoryThumbnail;
        private final Toolbar toolbar;
        private final ViewGroup parent;
        private final ConstraintLayout uConstraintStoryForPicture;
        private Transition transition;
        private final Handler mHideHandler;

        public FullScreenStoryForPictureHolder(ViewGroup parent, View inflate) {
            super(inflate);
            this.parent = parent;
            toolbar = inflate.findViewById(R.id.toolbar);
            uConstraintStoryForPicture = inflate.findViewById(R.id.uConstraintStoryForPicture);
            uImgFullScreenStoryForPicture = inflate.findViewById(R.id.uImgFullScreenStoryForPicture);
            uTxtStoryUpdatedTime = inflate.findViewById(R.id.uTxtStoryUpdatedTime);
            uImgStoryThumbnail = inflate.findViewById(R.id.uImgStoryThumbnail);
            mHideHandler = new Handler();
        }

        @SuppressLint({"SetTextI18n", "ClickableViewAccessibility"})
        public void onBindView(FullScreenActivityForAllTypeOfViewRecyclerViewAdapter fullScreenActivityForAllTypeOfViewRecyclerViewAdapter, AppFullScreenTypeOfView appFullScreenTypeOfView, int position) {
            toolbar.setNavigationIcon(FullScreenActivityForStoryAllTypeOfView.ourContext.getResources().getDrawable(R.drawable.ic_arrow_back_black_24dp));
            toolbar.setNavigationOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                        FullScreenActivityForStoryAllTypeOfView.ourContext.finishAfterTransition();
                    } else {
                        FullScreenActivityForStoryAllTypeOfView.ourContext.finish();
                    }
                }
            });

            uTxtStoryUpdatedTime.setText(appFullScreenTypeOfView.media_creation_date + "");
            Glide.with(FullScreenActivityForStoryAllTypeOfView.ourContext)
                    .load(appFullScreenTypeOfView.media_url)
                    .into(uImgStoryThumbnail);

            Glide.with(FullScreenActivityForStoryAllTypeOfView.ourContext)
                    .load(appFullScreenTypeOfView.media_url)
                    .into(uImgFullScreenStoryForPicture);
        }
    }

    public static class FullScreenStoryForDefaultAdsHolder extends RecyclerView.ViewHolder {
        private TextView InstreamVideoAdStatusLabel;
        private Button loadInstreamVideoButton;
        private Button showInstreamVideoButton;
        private RelativeLayout mAdViewContainer;

        private InstreamVideoAdView instreamVideoAdView;
        private Button destroyInstreamVideoButton;

        public FullScreenStoryForDefaultAdsHolder(View inflate) {
            super(inflate);
            InstreamVideoAdStatusLabel = inflate.findViewById(R.id.instreamVideoAdStatusLabel);
            loadInstreamVideoButton = inflate.findViewById(R.id.loadInstreamVideoButton);
            showInstreamVideoButton = inflate.findViewById(R.id.showInstreamVideoButton);
            destroyInstreamVideoButton = inflate.findViewById(R.id.destroyInstreamVideoButton);
            mAdViewContainer = inflate.findViewById(R.id.adViewContainer);
        }

        public void onBindView(FullScreenActivityForAllTypeOfViewRecyclerViewAdapter fullScreenActivityForAllTypeOfViewRecyclerViewAdapter, AppFullScreenTypeOfView appFullScreenTypeOfView, int position) {

            loadInstreamVideoButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (instreamVideoAdView != null) {
                        instreamVideoAdView.destroy();
                        mAdViewContainer.removeAllViews();
                    }
                    instreamVideoAdView = new InstreamVideoAdView(
                            MainActivity.ourContext,
                            "YOUR_PLACEMENT_ID",
                            new AdSize(
                                    pxToDP(mAdViewContainer.getMeasuredWidth()),
                                    pxToDP(mAdViewContainer.getMeasuredHeight()))
                    );
                    instreamVideoAdView.setAdListener(new InstreamVideoAdListener() {
                        @Override
                        public void onError(Ad ad, AdError error) {
                            if (ad == instreamVideoAdView) {
                                setStatusLabelText("Instream video ad failed to load: " + error.getErrorMessage());
                            }
                        }

                        @Override
                        public void onAdLoaded(Ad ad) {
                            if (ad == instreamVideoAdView) {
                                setStatusLabelText("Ad loaded. Click show to present!");
                            }
                        }

                        @Override
                        public void onAdClicked(Ad ad) {
                            Toast.makeText(MainActivity.ourContext, "Instream Video Clicked", Toast.LENGTH_SHORT).show();
                        }

                        @Override
                        public void onLoggingImpression(Ad ad) {
                            Log.d(hashTag, "onLoggingImpression");
                        }

                        @Override
                        public void onAdVideoComplete(Ad ad) {
                            Toast.makeText(MainActivity.ourContext, "Instream Video Completed", Toast.LENGTH_SHORT).show();
                            mAdViewContainer.removeView(instreamVideoAdView);
                        }
                    });
                    instreamVideoAdView.loadAd();

                    setStatusLabelText("Loading Instream video ad...");
                }
            });

            showInstreamVideoButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (instreamVideoAdView == null || !instreamVideoAdView.isAdLoaded()) {
                        setStatusLabelText("Ad not loaded. Click load to request an ad.");
                    } else {
                        if (instreamVideoAdView.getParent() != mAdViewContainer) {
                            mAdViewContainer.addView(instreamVideoAdView);
                        }
                        instreamVideoAdView.show();
                        setStatusLabelText("Ad Showing");
                    }
                }
            });

            destroyInstreamVideoButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (instreamVideoAdView == null) {
                        return;
                    }
                    instreamVideoAdView.destroy();
                    instreamVideoAdView = null;
                    mAdViewContainer.removeAllViews();
                    setStatusLabelText("Ad destroyed");
                }
            });

        }

        private void setStatusLabelText(String label) {
            if (InstreamVideoAdStatusLabel != null) {
                InstreamVideoAdStatusLabel.setText(label);
            }
        }

        private int pxToDP(int px) {
            return (int) (px / Resources.getSystem().getDisplayMetrics().density);
        }
    }

    public static class FullScreenStoryForVideoHolder extends RecyclerView.ViewHolder {
        private final ImageView uImgFullScreenStoryForVideoThumbnail;
        private final PlayerView uVidViewFullScreenStoryForVideo;
        private final TextView uTxtStoryUpdatedTime;
        private final CircleImageView uImgStoryThumbnail;
        private final Toolbar toolbar;
        private final ViewGroup parent;
        private Fade transition;
        private final Handler mHideHandler;

        public FullScreenStoryForVideoHolder(ViewGroup parent, View inflate) {
            super(inflate);
            this.parent = parent;
            toolbar = inflate.findViewById(R.id.toolbar);
            uVidViewFullScreenStoryForVideo = inflate.findViewById(R.id.uVidViewFullScreenStoryForVideo);
            uImgFullScreenStoryForVideoThumbnail = inflate.findViewById(R.id.uImgFullScreenStoryForVideoThumbnail);
            uTxtStoryUpdatedTime = inflate.findViewById(R.id.uTxtStoryUpdatedTime);
            uImgStoryThumbnail = inflate.findViewById(R.id.uImgStoryThumbnail);
            mHideHandler = new Handler();
        }

        @SuppressLint("SetTextI18n")
        public void onBindView(FullScreenActivityForAllTypeOfViewRecyclerViewAdapter fullScreenActivityForAllTypeOfViewRecyclerViewAdapter, AppFullScreenTypeOfView appFullScreenTypeOfView, int position) {
            toolbar.setNavigationIcon(FullScreenActivityForStoryAllTypeOfView.ourContext.getResources().getDrawable(R.drawable.ic_arrow_back_black_24dp));

            /*if (toolbar.getVisibility() != Toolbar.VISIBLE) {
                show();
            }*/

            toolbar.setNavigationOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                        FullScreenActivityForStoryAllTypeOfView.ourContext.finishAfterTransition();
                    } else {
                        FullScreenActivityForStoryAllTypeOfView.ourContext.finish();
                    }
                }
            });

            uTxtStoryUpdatedTime.setText(appFullScreenTypeOfView.media_creation_date + "");
            Glide.with(FullScreenActivityForStoryAllTypeOfView.ourContext)
                    .load(appFullScreenTypeOfView.media_url)
                    .into(uImgStoryThumbnail);

            Glide.with(uImgFullScreenStoryForVideoThumbnail.getContext())
                    .load(appFullScreenTypeOfView.media_url)
                    .into(uImgFullScreenStoryForVideoThumbnail);

            /*uVidViewFullScreenStoryForVideo.setOnTouchListener(new View.OnTouchListener() {
                @Override
                public boolean onTouch(View v, MotionEvent event) {
                    if (event.getAction() == MotionEvent.ACTION_DOWN) {
                        hide();

                    } else if (event.getAction() == MotionEvent.ACTION_UP) {
                        show();
                    }
                    return true;
                }
            });*/
        }


        private void hide() {
            mHideHandler.postDelayed(mHidePart2Runnable, 300);
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP) {
                transition = new Fade();
            } else {
                transition = new Fade();
            }
            transition.setDuration(500);
            transition.addTarget(R.id.toolbar);
            TransitionManager.beginDelayedTransition(parent, transition);
            toolbar.setVisibility(Toolbar.GONE);
            toolbar.postDelayed(mHidePart2Runnable, 1);
        }

        @SuppressLint("InlinedApi")
        private void show() {
            toolbar.setSystemUiVisibility(View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION);
            mHideHandler.removeCallbacks(mHidePart2Runnable);
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP) {
                transition = new Fade();
            } else {
                transition = new Fade();
            }
            transition.setDuration(500);
            transition.addTarget(R.id.toolbar);
            TransitionManager.beginDelayedTransition(parent, transition);
            toolbar.setVisibility(Toolbar.VISIBLE);
        }

        private final Runnable mHidePart2Runnable = new Runnable() {
            @SuppressLint("InlinedApi")
            @Override
            public void run() {
                toolbar.setSystemUiVisibility(View.SYSTEM_UI_FLAG_LOW_PROFILE | View.SYSTEM_UI_FLAG_FULLSCREEN | View.SYSTEM_UI_FLAG_LAYOUT_STABLE | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION);
            }
        };
    }

    public static class FullScreenStoryForInterstitialAdsGoogleHolder extends RecyclerView.ViewHolder {
        public FullScreenStoryForInterstitialAdsGoogleHolder(View inflate) {
            super(inflate);
        }

        public void onBindView(FullScreenActivityForAllTypeOfViewRecyclerViewAdapter fullScreenActivityForAllTypeOfViewRecyclerViewAdapter, AppFullScreenTypeOfView object, int position) {

        }
    }

    public static class FullScreenStoryForInterstitialAdsFacebookHolder extends RecyclerView.ViewHolder {
        public FullScreenStoryForInterstitialAdsFacebookHolder(View inflate) {
            super(inflate);
        }

        public void onBindView(FullScreenActivityForAllTypeOfViewRecyclerViewAdapter fullScreenActivityForAllTypeOfViewRecyclerViewAdapter, AppFullScreenTypeOfView object, int position) {

        }
    }

    public static class DescriptionWithSingleFullSizeVerticalAdsGooglePostGalleryHolder extends RecyclerView.ViewHolder {
        private final CardView uCardViewMainForGalleryPost;

        public DescriptionWithSingleFullSizeVerticalAdsGooglePostGalleryHolder(View inflate) {
            super(inflate);
            uCardViewMainForGalleryPost = (CardView) inflate.findViewById(R.id.uCardViewMainForGalleryPost);
        }

        public void onBindView(FragmentActivity activity, ArrayList<GalleryWishesPost.Result> galleryPostArrayList, GalleryWishesPost.Result galleryPost, int position) {
//            uCardViewMainForGalleryPost.setCardBackgroundColor(galleryPost.color_code);
        }
    }

    public static class DescriptionWithSingleMediumRectangleAdsGooglePostGalleryHolder extends RecyclerView.ViewHolder {
        private final CardView uCardViewMainForGalleryPost;

        public DescriptionWithSingleMediumRectangleAdsGooglePostGalleryHolder(View inflate) {
            super(inflate);
            uCardViewMainForGalleryPost = (CardView) inflate.findViewById(R.id.uCardViewMainForGalleryPost);
        }

        public void onBindView(FragmentActivity activity, ArrayList<GalleryWishesPost.Result> galleryPostArrayList, GalleryWishesPost.Result galleryPost, int position) {
//            uCardViewMainForGalleryPost.setCardBackgroundColor(galleryPost.color_code);
        }
    }

    /*public static class MorePostOnlyVideoHeader extends RecyclerView.ViewHolder {
        private final ImageView uImgMoreVideo;
        private final ConstraintLayout uConstraintLayoutForMorePost;
        private boolean isLargeLayout = false;

        private ConstraintSet constraintSet1;
        private ConstraintSet constraintSet2;

        public MorePostOnlyVideoHeader(View inflate) {
            super(inflate);
            uConstraintLayoutForMorePost = (ConstraintLayout) inflate.findViewById(R.id.uConstraintLayoutForMorePost);
            uImgMoreVideo = (ImageView) inflate.findViewById(R.id.uImgMoreVideo);

        }

        public void onBindView(MorePostAdapter morePostAdapter, ArrayList<BestWishesPost.Result> appPosts, BestWishesPost.Result appPost, int position) {

            constraintSet1 = new ConstraintSet();
            constraintSet2 = new ConstraintSet();

            constraintSet2.clone(MainActivity.ourContext, R.layout.layout_more_post_only_video);
//        setContentView(R.layout.activity_movie_rental_1);
            constraintSet1.clone(uConstraintLayoutForMorePost);
            androidx.transition.TransitionManager.beginDelayedTransition(uConstraintLayoutForMorePost);
            constraintSet2.applyTo(uConstraintLayoutForMorePost);


//        setContentView(R.layout.activity_movie_rental_1);

            *//*constraintSet2.clone(MainActivity.ourContext, R.layout.layout_more_post_only_video_more);
            constraintSet1.clone(uConstraintLayoutForMorePost);

            androidx.transition.TransitionManager.beginDelayedTransition(uConstraintLayoutForMorePost);

            constraintSet2.applyTo(uConstraintLayoutForMorePost);*//*
     *//*if(appPost.width==AppConfig.more_post_only_video_more){
                Log.d("Hidden","constraintSet2  ");
            }else {
                constraintSet1.applyTo(uConstraintLayoutForMorePost);
                Log.d("Hidden","constraintSet2  ________");
            }*//*

     *//*Glide.with(MainActivity.ourContext)
                    .load(appPost.media_thumbnail_url)
                    .into(uImgMoreVideo);*//*

     *//*constraintSet2.clone(MainActivity.ourContext, R.layout.fragment_more_post_2);
            constraintSet1.clone(uConstraintLayoutForMorePost);

            uImgMoreVideo.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    TransitionManager.beginDelayedTransition(uConstraintLayoutForMorePost);
                    if (isLargeLayout) {
                        constraintSet1.applyTo(uConstraintLayoutForMorePost);
                    } else {
                        constraintSet2.applyTo(uConstraintLayoutForMorePost);
                    }
                    isLargeLayout = !isLargeLayout;
                }
            });*//*
        }
    }*/

    public static class MorePostOnlyVideoMoreHeader extends RecyclerView.ViewHolder {
        private final ConstraintLayout uConstraintLayoutForMorePost;
        private final ImageView uImgMoreVideo;

        public MorePostOnlyVideoMoreHeader(View inflate) {
            super(inflate);
            uConstraintLayoutForMorePost = (ConstraintLayout) inflate.findViewById(R.id.uConstraintLayoutForMorePost);
            uImgMoreVideo = (ImageView) inflate.findViewById(R.id.uImgMoreVideo);
        }

        public void onBindView(MorePostAdapter morePostAdapter, ArrayList<BestWishesPost.Result> appPosts, BestWishesPost.Result appPost, int position) {
            Glide.with(MainActivity.ourContext)
                    .load(appPost.media_thumbnail_url)
                    .into(uImgMoreVideo);
        }
    }

    public static class MorePostOnlyVideoHeader extends RecyclerView.ViewHolder {
        private final ConstraintLayout constraintLayout;
        private final ImageView posterImageView;
        private ConstraintSet constraintSet1;
        private ConstraintSet constraintSet2;
        private boolean isLargeLayout = false;

        public MorePostOnlyVideoHeader(View inflate) {
            super(inflate);
            constraintLayout = (ConstraintLayout) inflate.findViewById(R.id.uConstraintLayoutForMorePost);
            posterImageView = (ImageView) inflate.findViewById(R.id.uImgMoreVideo);

            constraintSet1 = new ConstraintSet();
            constraintSet2 = new ConstraintSet();

            constraintSet2.clone(MainActivity.ourContext, R.layout.layout_more_post_only_video);
            constraintSet1.clone(constraintLayout);
        }

        public void onBindView(MorePostAdapter morePostAdapter, ArrayList<BestWishesPost.Result> appPosts, BestWishesPost.Result appPost, int position) {
            TransitionManager.beginDelayedTransition(constraintLayout);
            if (appPost.width == AppConfig.more_post_only_type_video_2) {
                constraintSet2.applyTo(constraintLayout);
            } else {
                constraintSet1.applyTo(constraintLayout);
            }

            posterImageView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    TransitionManager.beginDelayedTransition(constraintLayout);
                    if (isLargeLayout) {
                        constraintSet2.applyTo(constraintLayout);
                    } else {
                        constraintSet1.applyTo(constraintLayout);
                    }
                    isLargeLayout = !isLargeLayout;
                }
            });
        }
    }

    public static class DescriptionWithNoLayoutPostGalleryHolder extends RecyclerView.ViewHolder {
        public DescriptionWithNoLayoutPostGalleryHolder(View inflate) {
            super(inflate);
        }

        public void onBindView(int position) {

        }
    }

    public static class textWithSingleMediumRectangleAdsGooglePostBoardHolder extends RecyclerView.ViewHolder {
        public textWithSingleMediumRectangleAdsGooglePostBoardHolder(View inflate) {
            super(inflate);
        }

        public void onBindView(MainPostBoardAdapter mainPostBoardAdapter, ArrayList<BestWishesPost.Result> bestWishesPostResults, BestWishesPost.Result appPost, int position) {

        }
    }

    public static class textWithSingleMediumRectangleAdsGoogleWithBannerAdsFacebookPostBoardHolder extends RecyclerView.ViewHolder {
        private final RelativeLayout bestWishesPostSingleFullBannerFacebookAds;
        private AdView bannerAdView;

        public textWithSingleMediumRectangleAdsGoogleWithBannerAdsFacebookPostBoardHolder(View inflate) {
            super(inflate);
            bestWishesPostSingleFullBannerFacebookAds = (RelativeLayout) inflate.findViewById(R.id.bestWishesPostSingleFullBannerFacebookAds);
        }

        public void onBindView(MainPostBoardAdapter mainPostBoardAdapter, ArrayList<BestWishesPost.Result> bestWishesPostResults, BestWishesPost.Result appPost, int position) {
            if (bannerAdView != null) {
                bannerAdView.destroy();
                bannerAdView = null;
            }

            bannerAdView = new AdView(MainActivity.ourContext, MainActivity.ourContext.getResources().getString(R.string.ads_for_best_wishes_facebook_banner_ads_banner_1_1), AdSize.BANNER_HEIGHT_50);

            bestWishesPostSingleFullBannerFacebookAds.addView(bannerAdView);

            bannerAdView.setAdListener(new AdListener() {
                @Override
                public void onError(Ad ad, AdError adError) {

                }

                @Override
                public void onAdLoaded(Ad ad) {

                }

                @Override
                public void onAdClicked(Ad ad) {

                }

                @Override
                public void onLoggingImpression(Ad ad) {

                }
            });

            bannerAdView.loadAd();
        }
    }

    public static class textWithSingleMediumRectangleAdsFacebookWithBannerAdsFacebookPostBoardHolder extends RecyclerView.ViewHolder {
        private final RelativeLayout bestWishesPostSingleFullBannerFacebookAds;
        private AdView bannerAdView;
        private final RelativeLayout bestWishesPostSingleMediumRectangleFacebookAds;
        private AdView rectangleAdView;

        public textWithSingleMediumRectangleAdsFacebookWithBannerAdsFacebookPostBoardHolder(View inflate) {
            super(inflate);
            bestWishesPostSingleFullBannerFacebookAds = (RelativeLayout) inflate.findViewById(R.id.bestWishesPostSingleFullBannerFacebookAds);
            bestWishesPostSingleMediumRectangleFacebookAds = (RelativeLayout) inflate.findViewById(R.id.bestWishesPostSingleMediumRectangleFacebookAds);
        }

        public void onBindView(MainPostBoardAdapter mainPostBoardAdapter, ArrayList<BestWishesPost.Result> bestWishesPostResults, BestWishesPost.Result appPost, int position) {
            if (bannerAdView != null) {
                bannerAdView.destroy();
                bannerAdView = null;
            }

            bannerAdView = new AdView(MainActivity.ourContext, MainActivity.ourContext.getResources().getString(R.string.ads_for_best_wishes_facebook_banner_ads_banner_1_1), AdSize.BANNER_HEIGHT_50);

            bestWishesPostSingleFullBannerFacebookAds.addView(bannerAdView);

            bannerAdView.setAdListener(new AdListener() {
                @Override
                public void onError(Ad ad, AdError adError) {

                }

                @Override
                public void onAdLoaded(Ad ad) {

                }

                @Override
                public void onAdClicked(Ad ad) {

                }

                @Override
                public void onLoggingImpression(Ad ad) {

                }
            });

            bannerAdView.loadAd();

            if (rectangleAdView != null) {
                rectangleAdView.destroy();
                rectangleAdView = null;
            }
            rectangleAdView = new AdView(MainActivity.ourContext, MainActivity.ourContext.getResources().getString(R.string.ads_for_best_wishes_facebook_medium_rectangle_ads_medium_rectangle_1_1), AdSize.RECTANGLE_HEIGHT_250);

            bestWishesPostSingleMediumRectangleFacebookAds.addView(rectangleAdView);

            rectangleAdView.setAdListener(new AdListener() {
                @Override
                public void onError(Ad ad, AdError adError) {

                }

                @Override
                public void onAdLoaded(Ad ad) {

                }

                @Override
                public void onAdClicked(Ad ad) {

                }

                @Override
                public void onLoggingImpression(Ad ad) {

                }
            });

            rectangleAdView.loadAd();
        }
    }

    public static class DescriptionWithSingleMediumRectangleAdsFacebookPostGalleryHolder extends RecyclerView.ViewHolder {
        private final RelativeLayout galleryPostPostSingleMediumRectangleFacebookAds;
        private final CardView uCardViewMainForGalleryPost;
        private AdView rectangleAdView;

        public DescriptionWithSingleMediumRectangleAdsFacebookPostGalleryHolder(View inflate) {
            super(inflate);
            uCardViewMainForGalleryPost = (CardView) inflate.findViewById(R.id.uCardViewMainForGalleryPost);
            galleryPostPostSingleMediumRectangleFacebookAds = (RelativeLayout) inflate.findViewById(R.id.galleryPostPostSingleMediumRectangleFacebookAds);
        }

        public void onBindView(FragmentActivity activity, ArrayList<GalleryWishesPost.Result> galleryPostArrayList, GalleryWishesPost.Result galleryPost, int position) {
//            uCardViewMainForGalleryPost.setCardBackgroundColor(galleryPost.color_code);

            if (rectangleAdView != null) {
                rectangleAdView.destroy();
                rectangleAdView = null;
            }

            rectangleAdView = new AdView(MainActivity.ourContext, MainActivity.ourContext.getResources().getString(R.string.ads_for_best_wishes_facebook_medium_rectangle_ads_medium_rectangle_1_1), AdSize.RECTANGLE_HEIGHT_250);

            galleryPostPostSingleMediumRectangleFacebookAds.addView(rectangleAdView);

            rectangleAdView.setAdListener(new AdListener() {
                @Override
                public void onError(Ad ad, AdError adError) {

                }

                @Override
                public void onAdLoaded(Ad ad) {

                }

                @Override
                public void onAdClicked(Ad ad) {

                }

                @Override
                public void onLoggingImpression(Ad ad) {

                }
            });

            rectangleAdView.loadAd();
        }
    }

    public static class textWithWhatsAppStoriesPostBoardHolder extends RecyclerView.ViewHolder {
        private final IAdvRecyclerView uRecyclerViewBestWishesPostWhatsAppStories;

        public textWithWhatsAppStoriesPostBoardHolder(View inflate, ViewGroup parent) {
            super(inflate);
            uRecyclerViewBestWishesPostWhatsAppStories = (IAdvRecyclerView) inflate.findViewById(R.id.uRecyclerViewBestWishesPostWhatsAppStories);
        }

        public void onBindView(MainPostBoardAdapter mainPostBoardAdapter, ArrayList<BestWishesPost.Result> bestWishesPostResults, BestWishesPost.Result appPost, int position) {
            MainPostWhatsAppStoriesAdapter storyAdapter = new MainPostWhatsAppStoriesAdapter(MainActivity.ourContext, uRecyclerViewBestWishesPostWhatsAppStories);
            storyAdapter.stories = appPost.stories;

            uRecyclerViewBestWishesPostWhatsAppStories.setHasFixedSize(true);

            CardSliderLayoutManager cardSliderLayoutManager = new CardSliderLayoutManager(MainActivity.ourContext);
            uRecyclerViewBestWishesPostWhatsAppStories.setLayoutManager(cardSliderLayoutManager);

            try {
                new CardSnapHelper().attachToRecyclerView(uRecyclerViewBestWishesPostWhatsAppStories);
            } catch (Exception ex) {
                Log.d("Hidden", ex.getMessage() + " and " + ex.toString());
            }
            uRecyclerViewBestWishesPostWhatsAppStories.setNestedScrollingEnabled(false);

            uRecyclerViewBestWishesPostWhatsAppStories.setAdapter(storyAdapter);
            storyAdapter.notifyDataSetChanged();

            uRecyclerViewBestWishesPostWhatsAppStories.addOnScrollListener(new RecyclerView.OnScrollListener() {
                @Override
                public void onScrollStateChanged(@NotNull RecyclerView recyclerView, int newState) {
                    if (newState == RecyclerView.SCROLL_STATE_IDLE) {
                        final int pos = cardSliderLayoutManager.getActiveCardPosition();
                        if (pos != RecyclerView.NO_POSITION) {
                            appPost.to_scroll = pos;
                        }
                    }
                }
            });

            uRecyclerViewBestWishesPostWhatsAppStories.scrollToPosition(appPost.to_scroll);
        }
    }

    public static class storyForBestWishesPictureHolder extends RecyclerView.ViewHolder {
        private final RecyclerView uRecyclerViewBestWishesPostWhatsAppStories;
        private final CardView uCardViewWhatsAppStatus;
        private final ImageView uImgWhatsAppStatus;

        public storyForBestWishesPictureHolder(View inflate, RecyclerView uRecyclerViewBestWishesPostWhatsAppStories) {
            super(inflate);
            this.uRecyclerViewBestWishesPostWhatsAppStories = uRecyclerViewBestWishesPostWhatsAppStories;
            uCardViewWhatsAppStatus = (CardView) inflate.findViewById(R.id.uCardViewWhatsAppStatus);
            uImgWhatsAppStatus = (ImageView) inflate.findViewById(R.id.uImgWhatsAppStatus);
        }

        public void onBindView(ArrayList<Stories> stories, Stories story, int position) {
            Glide.with(MainActivity.ourContext)
                    .load(story.media_url)
                    .into(uImgWhatsAppStatus);

            uImgWhatsAppStatus.setOnClickListener(new OnTapListener() {
                @Override
                public void onTapClick(View v) {
                    final CardSliderLayoutManager lm = (CardSliderLayoutManager) uRecyclerViewBestWishesPostWhatsAppStories.getLayoutManager();
                    if (lm != null) {
                        if (lm.isSmoothScrolling()) {
                            return;
                        }

                        final int activeCardPosition = lm.getActiveCardPosition();
                        if (activeCardPosition == RecyclerView.NO_POSITION) {
                            return;
                        }

                        if (position == activeCardPosition) {
                            uCardViewWhatsAppStatus.startAnimation(AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.anim_for_all_click));

                            AppConfig.appFullScreenTypeOfViews.clear();

                            for (int i = 0; i < stories.size(); i++) {
                                if (stories.get(i).type == AppConfig.best_wishes_story_for_picture) {
                                    AppConfig.appFullScreenTypeOfViews.add(new AppFullScreenTypeOfView(i, stories.get(i).media_name, stories.get(i).media_url, stories.get(i).media_mime_type, stories.get(i).media_creation_date, AppConfig.full_screen_story_for_picture));
                                } else if (stories.get(i).type == AppConfig.best_wishes_story_for_video) {
                                    AppConfig.appFullScreenTypeOfViews.add(new AppFullScreenTypeOfView(i, stories.get(i).media_name, stories.get(i).media_url, stories.get(i).media_mime_type, stories.get(i).media_creation_date, AppConfig.full_screen_story_for_video));
                                }
                            }

                            if (Build.VERSION.SDK_INT < 21) {
                                Intent intent = new Intent(MainActivity.ourContext, FullScreenActivityForStoryAllTypeOfView.class);
                                intent.putExtra("position", position);
                                MainActivity.ourContext.startActivity(intent);
                            } else {
                                Intent intent = new Intent(MainActivity.ourContext, FullScreenActivityForStoryAllTypeOfView.class);
                                intent.putExtra("position", position);
                                ActivityOptionsCompat options = ActivityOptionsCompat.makeSceneTransitionAnimation(MainActivity.ourContext, v, MainActivity.ourContext.getString(R.string.transition_test));
                                MainActivity.ourContext.startActivity(intent, options.toBundle());
                            }
                        } else if (position > activeCardPosition) {
                            uRecyclerViewBestWishesPostWhatsAppStories.smoothScrollToPosition(position);
                        }
                    } else {
                        uCardViewWhatsAppStatus.startAnimation(AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.anim_for_all_click));

                        AppConfig.appFullScreenTypeOfViews.clear();

                        for (int i = 0; i < stories.size(); i++) {
                            if (stories.get(i).type == AppConfig.best_wishes_story_for_picture) {
                                AppConfig.appFullScreenTypeOfViews.add(new AppFullScreenTypeOfView(i, stories.get(i).media_name, stories.get(i).media_url, stories.get(i).media_mime_type, stories.get(i).media_creation_date, AppConfig.full_screen_story_for_picture));
                            } else if (stories.get(i).type == AppConfig.best_wishes_story_for_video) {
                                AppConfig.appFullScreenTypeOfViews.add(new AppFullScreenTypeOfView(i, stories.get(i).media_name, stories.get(i).media_url, stories.get(i).media_mime_type, stories.get(i).media_creation_date, AppConfig.full_screen_story_for_video));
                            }
                        }

                        if (Build.VERSION.SDK_INT < 21) {
                            Intent intent = new Intent(MainActivity.ourContext, FullScreenActivityForStoryAllTypeOfView.class);
                            intent.putExtra("position", position);
                            MainActivity.ourContext.startActivity(intent);
                        } else {
                            Intent intent = new Intent(MainActivity.ourContext, FullScreenActivityForStoryAllTypeOfView.class);
                            intent.putExtra("position", position);
                            ActivityOptionsCompat options = ActivityOptionsCompat.makeSceneTransitionAnimation(MainActivity.ourContext, v, MainActivity.ourContext.getString(R.string.transition_test));
                            MainActivity.ourContext.startActivity(intent, options.toBundle());
                        }
                    }
                }
            });
        }
    }

    public static class storyForBestWishesVideoHolder extends RecyclerView.ViewHolder {
        private final RecyclerView uRecyclerViewBestWishesPostWhatsAppStories;
        private final CardView uCardViewWhatsAppStatus;
        private final ImageView uImgWhatsAppStatus;

        public storyForBestWishesVideoHolder(View inflate, RecyclerView uRecyclerViewBestWishesPostWhatsAppStories) {
            super(inflate);
            this.uRecyclerViewBestWishesPostWhatsAppStories = uRecyclerViewBestWishesPostWhatsAppStories;
            uCardViewWhatsAppStatus = (CardView) inflate.findViewById(R.id.uCardViewWhatsAppStatus);
            uImgWhatsAppStatus = (ImageView) inflate.findViewById(R.id.uImgWhatsAppStatus);
        }

        public void onBindView(ArrayList<Stories> stories, Stories story, int position) {
            Glide.with(MainActivity.ourContext)
                    .load(story.media_url)
                    .into(uImgWhatsAppStatus);

            uImgWhatsAppStatus.setOnClickListener(new OnTapListener() {
                @Override
                public void onTapClick(View v) {
                    final CardSliderLayoutManager lm = (CardSliderLayoutManager) uRecyclerViewBestWishesPostWhatsAppStories.getLayoutManager();
                    if (lm != null) {
                        if (lm.isSmoothScrolling()) {
                            return;
                        }

                        final int activeCardPosition = lm.getActiveCardPosition();
                        if (activeCardPosition == RecyclerView.NO_POSITION) {
                            return;
                        }

                        if (position == activeCardPosition) {
                            uCardViewWhatsAppStatus.startAnimation(AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.anim_for_all_click));

                            AppConfig.appFullScreenTypeOfViews.clear();

                            for (int i = 0; i < stories.size(); i++) {
                                if (stories.get(i).type == AppConfig.best_wishes_story_for_picture) {
                                    AppConfig.appFullScreenTypeOfViews.add(new AppFullScreenTypeOfView(i, stories.get(i).media_name, stories.get(i).media_url, stories.get(i).media_mime_type, stories.get(i).media_creation_date, AppConfig.full_screen_story_for_picture));
                                } else if (stories.get(i).type == AppConfig.best_wishes_story_for_video) {
                                    AppConfig.appFullScreenTypeOfViews.add(new AppFullScreenTypeOfView(i, stories.get(i).media_name, stories.get(i).media_url, stories.get(i).media_mime_type, stories.get(i).media_creation_date, AppConfig.full_screen_story_for_video));
                                }
                            }

                            if (Build.VERSION.SDK_INT < 21) {
                                Intent intent = new Intent(MainActivity.ourContext, FullScreenActivityForStoryAllTypeOfView.class);
                                MainActivity.ourContext.startActivity(intent);
                            } else {
                                Intent intent = new Intent(MainActivity.ourContext, FullScreenActivityForStoryAllTypeOfView.class);
                                intent.putExtra("position", position);
                                ActivityOptionsCompat options = ActivityOptionsCompat.makeSceneTransitionAnimation(MainActivity.ourContext, v, MainActivity.ourContext.getString(R.string.transition_test));
                                MainActivity.ourContext.startActivity(intent, options.toBundle());
                            }
                        } else if (position > activeCardPosition) {
                            uRecyclerViewBestWishesPostWhatsAppStories.smoothScrollToPosition(position);
                        }
                    } else {
                        uCardViewWhatsAppStatus.startAnimation(AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.anim_for_all_click));

                        AppConfig.appFullScreenTypeOfViews.clear();

                        for (int i = 0; i < stories.size(); i++) {
                            if (stories.get(i).type == AppConfig.best_wishes_story_for_picture) {
                                AppConfig.appFullScreenTypeOfViews.add(new AppFullScreenTypeOfView(i, stories.get(i).media_name, stories.get(i).media_url, stories.get(i).media_mime_type, stories.get(i).media_creation_date, AppConfig.full_screen_story_for_picture));
                            } else if (stories.get(i).type == AppConfig.best_wishes_story_for_video) {
                                AppConfig.appFullScreenTypeOfViews.add(new AppFullScreenTypeOfView(i, stories.get(i).media_name, stories.get(i).media_url, stories.get(i).media_mime_type, stories.get(i).media_creation_date, AppConfig.full_screen_story_for_video));
                            }
                        }

                        if (Build.VERSION.SDK_INT < 21) {
                            Intent intent = new Intent(MainActivity.ourContext, FullScreenActivityForStoryAllTypeOfView.class);
                            MainActivity.ourContext.startActivity(intent);
                        } else {
                            Intent intent = new Intent(MainActivity.ourContext, FullScreenActivityForStoryAllTypeOfView.class);
                            intent.putExtra("position", position);
                            ActivityOptionsCompat options = ActivityOptionsCompat.makeSceneTransitionAnimation(MainActivity.ourContext, v, MainActivity.ourContext.getString(R.string.transition_test));
                            MainActivity.ourContext.startActivity(intent, options.toBundle());
                        }
                    }
                }
            });
        }
    }

    public static class GalleryWishesFullScreenSingleVideoPostHolder extends RecyclerView.ViewHolder {
        private final ImageView uImgFullScreenSingleVideoThumbnail;
        private final AdvTextView uTxtPostMessage;
        private final ShineButton uImgGalleryPostLike;
        private final AdvTextView uTxtGalleryPostLike;
        //        private final VideoView videoView;
//        private final RelativeLayout img_play;
        private final AdvTextView uTxtMusicAlbumName;
        private final ImageView uImgGalleryPostDownload;
        private final AdvTextView uTxtGalleryPostDownload;
        private final ImageView uImgGalleryPostShare;
        private final AdvTextView uTxtGalleryPostShare;
        private final AdvTextView uTxtGalleryPostComment;

        public GalleryWishesFullScreenSingleVideoPostHolder(View inflate) {
            super(inflate);
            uTxtMusicAlbumName = (AdvTextView) inflate.findViewById(R.id.uTxtMusicAlbumName);
            uImgFullScreenSingleVideoThumbnail = (ImageView) inflate.findViewById(R.id.uImgFullScreenSingleVideoThumbnail);
            uTxtPostMessage = (AdvTextView) inflate.findViewById(R.id.uTxtPostMessage);
            uImgGalleryPostLike = (ShineButton) inflate.findViewById(R.id.uImgGalleryPostLike);
            uTxtGalleryPostLike = (AdvTextView) inflate.findViewById(R.id.uTxtGalleryPostLike);
            uImgGalleryPostDownload = (ImageView) inflate.findViewById(R.id.uImgGalleryPostDownload);
            uTxtGalleryPostDownload = (AdvTextView) inflate.findViewById(R.id.uTxtGalleryPostDownload);
            uImgGalleryPostShare = (ImageView) inflate.findViewById(R.id.uImgGalleryPostShare);
            uTxtGalleryPostShare = (AdvTextView) inflate.findViewById(R.id.uTxtGalleryPostShare);
            uTxtGalleryPostComment = (AdvTextView) inflate.findViewById(R.id.uTxtGalleryPostComment);
//            videoView = (VideoView) inflate.findViewById(R.id.video_view);
//            img_play = (RelativeLayout) inflate.findViewById(R.id.img_play);
        }

        @SuppressLint("SetTextI18n")
        public void onBindView(GalleryWishesFullScreenOnlyVideoAdapter galleryWishesFullScreenOnlyVideoAdapter, ArrayList<GalleryWishesPost.Result> appGalleryWishesFullScreenPosts, GalleryWishesPost.Result result, int position) {
            Glide.with(GalleryWishesFullScreenOnlyVideoActivity.ourContext)
                    .load(ApiConfig.parseUrl(result.media_thumbnail_base_url + result.media_thumbnail_short_url))
                    .into(uImgFullScreenSingleVideoThumbnail);

            uTxtPostMessage.setEmojiText(result.message + "", 16, 17);

            uImgGalleryPostLike.setChecked(result.is_liked);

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

//            videoView.setVideoURI(Uri.parse(ApiConfig.parseUrl(result.media_base_url + "" + result.media_short_url)));

            uImgGalleryPostDownload.setOnClickListener(new OnTapListener() {
                @Override
                public void onTapClick(View v) {
                    uImgGalleryPostDownload.startAnimation(AnimationUtils.loadAnimation(GalleryWishesFullScreenOnlyVideoActivity.ourContext, R.anim.anim_for_all_click));

                    if (new Permissions().onlyCheckWriteExternalStorage(GalleryWishesFullScreenOnlyVideoActivity.ourContext)) {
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

                        Toast toast = Toast.makeText(GalleryWishesFullScreenOnlyVideoActivity.ourContext, "Please, Wait.. Its downloading.", Toast.LENGTH_LONG);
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
                        DownloadInterstitialAdsFacebook.getInstance(GalleryWishesFullScreenOnlyVideoActivity.ourContext);
                    } else {
                        DownloadInterstitialAds.getInstance(GalleryWishesFullScreenOnlyVideoActivity.ourContext).showInterstitialAd();
                    }
                }
            });

            uImgGalleryPostShare.setOnClickListener(new OnTapListener() {
                @Override
                public void onTapClick(View v) {
                    uImgGalleryPostShare.startAnimation(AnimationUtils.loadAnimation(GalleryWishesFullScreenOnlyVideoActivity.ourContext, R.anim.anim_for_all_click));

                    if (new Permissions().onlyCheckWriteExternalStorage(GalleryWishesFullScreenOnlyVideoActivity.ourContext)) {
                        if (!result.is_share_updated) {
                            result.count_shares = result.count_shares + 1;
                            uTxtGalleryPostShare.setText(new AppUtils().getConvertDecimalFormat(result.count_shares) + "");
                        }

                        new FileShareWithinNativeDialogBox().InitRetrofitForDownloadingAndAfterShareTheFile(AppConfig.post_board_download_action_video, result.media_base_url, result.media_short_url, result.media_mime_type, result.message, MainActivity.ourContext);

                        Toast toast = Toast.makeText(GalleryWishesFullScreenOnlyVideoActivity.ourContext, "Please, Wait.. Its being prepared for share.", Toast.LENGTH_LONG);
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
                    if (SessionManager.getInstance(GalleryWishesFullScreenOnlyVideoActivity.ourContext).isLoggedIn()) {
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
                        AppConfig.startLoginForGalleryWishesFullScreenOnlyVideoActivity();
                        GalleryWishesFullScreenOnlyVideoActivity.ourContext.setPauseCurrentVideo();
                    }
                }
            });
        }
    }

    public static class textWithSingleNaiveAdsNativeGooglePostBoardHolder extends RecyclerView.ViewHolder {
        private final UnifiedNativeAdView adView;
        private final View inflate;
        private final ProgressBar progressBar;
        private UnifiedNativeAd nativeAd;

        public textWithSingleNaiveAdsNativeGooglePostBoardHolder(View inflate) {
            super(inflate);
            this.inflate = inflate;
            progressBar = (ProgressBar) inflate.findViewById(R.id.progressBar);
            adView = (UnifiedNativeAdView) inflate.findViewById(R.id.ad_unified);
        }

        public void onBindView(MainPostBoardAdapter mainPostBoardAdapter, ArrayList<BestWishesPost.Result> bestWishesPostResults, BestWishesPost.Result appPost, int position) {
            MobileAds.initialize(MainActivity.ourContext, MainActivity.ourContext.getResources().getString(R.string.adMob_app_id));
            AdLoader.Builder builder = new AdLoader.Builder(MainActivity.ourContext, MainActivity.ourContext.getResources().getString(R.string.ads_unit_id_of_best_wishes_native_advanced_google_ads));
            builder.forUnifiedNativeAd(new UnifiedNativeAd.OnUnifiedNativeAdLoadedListener() {
                @Override
                public void onUnifiedNativeAdLoaded(UnifiedNativeAd unifiedNativeAd) {
                    if (nativeAd != null) {
                        nativeAd.destroy();
                    }
                    nativeAd = unifiedNativeAd;
                    populateUnifiedNativeAdView(unifiedNativeAd);
                    adView.setVisibility(UnifiedNativeAdView.VISIBLE);
                    progressBar.setVisibility(ProgressBar.GONE);
                }
            });

            VideoOptions videoOptions = new VideoOptions.Builder()
                    .setStartMuted(true)
                    .build();

            NativeAdOptions adOptions = new NativeAdOptions.Builder()
                    .setVideoOptions(videoOptions)
                    .build();

            builder.withNativeAdOptions(adOptions);

            AdLoader adLoader = builder.withAdListener(new com.google.android.gms.ads.AdListener() {
                @Override
                public void onAdFailedToLoad(int errorCode) {
                }
            }).build();

            adLoader.loadAd(new AdRequest.Builder().build());
        }

        private void populateUnifiedNativeAdView(UnifiedNativeAd nativeAd) {
            com.google.android.gms.ads.formats.MediaView mediaView = inflate.findViewById(R.id.ad_media);
            adView.setMediaView(mediaView);

            adView.setHeadlineView(inflate.findViewById(R.id.ad_headline));
            adView.setBodyView(inflate.findViewById(R.id.ad_body));
            adView.setCallToActionView(inflate.findViewById(R.id.ad_call_to_action));
            adView.setIconView(inflate.findViewById(R.id.ad_app_icon));
            adView.setPriceView(inflate.findViewById(R.id.ad_price));
            adView.setStarRatingView(inflate.findViewById(R.id.ad_stars));
            adView.setStoreView(inflate.findViewById(R.id.ad_store));
            adView.setAdvertiserView(inflate.findViewById(R.id.ad_advertiser));

            ((AdvTextView) adView.getHeadlineView()).setEmojiText(nativeAd.getHeadline(), 16, 17);

            if (nativeAd.getBody() == null) {
                adView.getBodyView().setVisibility(View.INVISIBLE);
            } else {
                adView.getBodyView().setVisibility(View.VISIBLE);
                ((AdvTextView) adView.getBodyView()).setEmojiText(nativeAd.getBody(), 16, 17);
            }

            if (nativeAd.getCallToAction() == null) {
                adView.getCallToActionView().setVisibility(View.INVISIBLE);
            } else {
                adView.getCallToActionView().setVisibility(View.VISIBLE);
                ((Button) adView.getCallToActionView()).setText(nativeAd.getCallToAction());
            }

            if (nativeAd.getIcon() == null) {
                adView.getIconView().setVisibility(View.GONE);
            } else {
                ((ImageView) adView.getIconView()).setImageDrawable(
                        nativeAd.getIcon().getDrawable());
                adView.getIconView().setVisibility(View.VISIBLE);
            }

            if (nativeAd.getPrice() == null) {
                adView.getPriceView().setVisibility(View.INVISIBLE);
            } else {
                adView.getPriceView().setVisibility(View.VISIBLE);
                ((AdvTextView) adView.getPriceView()).setEmojiText(nativeAd.getPrice(), 12, 12);
            }

            if (nativeAd.getStore() == null) {
                adView.getStoreView().setVisibility(View.INVISIBLE);
            } else {
                adView.getStoreView().setVisibility(View.VISIBLE);
                ((AdvTextView) adView.getStoreView()).setEmojiText(nativeAd.getStore(), 12, 12);
            }

            if (nativeAd.getStarRating() == null) {
                adView.getStarRatingView().setVisibility(View.INVISIBLE);
            } else {
                ((RatingBar) adView.getStarRatingView())
                        .setRating(nativeAd.getStarRating().floatValue());
                adView.getStarRatingView().setVisibility(View.VISIBLE);
            }

            if (nativeAd.getAdvertiser() == null) {
                adView.getAdvertiserView().setVisibility(View.INVISIBLE);
            } else {
                ((AdvTextView) adView.getAdvertiserView()).setEmojiText(nativeAd.getAdvertiser(), 12, 12);
                adView.getAdvertiserView().setVisibility(View.VISIBLE);
            }

            adView.setNativeAd(nativeAd);

            VideoController vc = nativeAd.getVideoController();

            if (vc.hasVideoContent()) {
                vc.setVideoLifecycleCallbacks(new VideoController.VideoLifecycleCallbacks() {
                    @Override
                    public void onVideoEnd() {
                        super.onVideoEnd();
                    }
                });
            }
        }
    }

    public static class DescriptionWithSingleGoogleNativeAdvancedAdsPostGalleryHolder extends RecyclerView.ViewHolder {
        private final UnifiedNativeAdView adView;
        private final View inflate;
        private final ProgressBar progressBar;
        private final CardView uCardViewMainForGalleryPost;
        private UnifiedNativeAd nativeAd;

        public DescriptionWithSingleGoogleNativeAdvancedAdsPostGalleryHolder(View inflate) {
            super(inflate);
            this.inflate = inflate;
            uCardViewMainForGalleryPost = (CardView) inflate.findViewById(R.id.uCardViewMainForGalleryPost);
            progressBar = (ProgressBar) inflate.findViewById(R.id.progressBar);
            adView = (UnifiedNativeAdView) inflate.findViewById(R.id.ad_unified);
        }

        public void onBindView(FragmentActivity activity, ArrayList<GalleryWishesPost.Result> galleryPostArrayList, GalleryWishesPost.Result galleryPost, int position) {
//            uCardViewMainForGalleryPost.setCardBackgroundColor(galleryPost.color_code);

            MobileAds.initialize(MainActivity.ourContext, MainActivity.ourContext.getResources().getString(R.string.adMob_app_id));
            AdLoader.Builder builder = new AdLoader.Builder(MainActivity.ourContext, MainActivity.ourContext.getResources().getString(R.string.ads_unit_id_of_best_wishes_native_advanced_google_ads));
            builder.forUnifiedNativeAd(new UnifiedNativeAd.OnUnifiedNativeAdLoadedListener() {
                @Override
                public void onUnifiedNativeAdLoaded(UnifiedNativeAd unifiedNativeAd) {
                    if (nativeAd != null) {
                        nativeAd.destroy();
                    }
                    nativeAd = unifiedNativeAd;
                    populateUnifiedNativeAdView(unifiedNativeAd);
                    adView.setVisibility(UnifiedNativeAdView.VISIBLE);
                    progressBar.setVisibility(ProgressBar.GONE);
                }
            });

            VideoOptions videoOptions = new VideoOptions.Builder()
                    .setStartMuted(true)
                    .build();

            NativeAdOptions adOptions = new NativeAdOptions.Builder()
                    .setVideoOptions(videoOptions)
                    .build();

            builder.withNativeAdOptions(adOptions);

            AdLoader adLoader = builder.withAdListener(new com.google.android.gms.ads.AdListener() {
                @Override
                public void onAdFailedToLoad(int errorCode) {
                }
            }).build();

            adLoader.loadAd(new AdRequest.Builder().build());
        }

        private void populateUnifiedNativeAdView(UnifiedNativeAd nativeAd) {
            com.google.android.gms.ads.formats.MediaView mediaView = inflate.findViewById(R.id.ad_media);
            adView.setMediaView(mediaView);

            adView.setHeadlineView(inflate.findViewById(R.id.ad_headline));
            adView.setBodyView(inflate.findViewById(R.id.ad_body));
            adView.setCallToActionView(inflate.findViewById(R.id.ad_call_to_action));
            adView.setIconView(inflate.findViewById(R.id.ad_app_icon));
            adView.setPriceView(inflate.findViewById(R.id.ad_price));
            adView.setStarRatingView(inflate.findViewById(R.id.ad_stars));
            adView.setStoreView(inflate.findViewById(R.id.ad_store));
            adView.setAdvertiserView(inflate.findViewById(R.id.ad_advertiser));

            ((AdvTextView) adView.getHeadlineView()).setEmojiText(nativeAd.getHeadline(), 15, 16);

            if (nativeAd.getBody() == null) {
                adView.getBodyView().setVisibility(View.INVISIBLE);
            } else {
                adView.getBodyView().setVisibility(View.VISIBLE);
                ((AdvTextView) adView.getBodyView()).setEmojiText(nativeAd.getBody(), 14, 15);
            }

            if (nativeAd.getCallToAction() == null) {
                adView.getCallToActionView().setVisibility(View.INVISIBLE);
            } else {
                adView.getCallToActionView().setVisibility(View.VISIBLE);
                ((Button) adView.getCallToActionView()).setText(nativeAd.getCallToAction());
            }

            if (nativeAd.getIcon() == null) {
                adView.getIconView().setVisibility(View.GONE);
            } else {
                ((ImageView) adView.getIconView()).setImageDrawable(
                        nativeAd.getIcon().getDrawable());
                adView.getIconView().setVisibility(View.VISIBLE);
            }

            if (nativeAd.getPrice() == null) {
                adView.getPriceView().setVisibility(View.INVISIBLE);
            } else {
                adView.getPriceView().setVisibility(View.VISIBLE);
                ((AdvTextView) adView.getPriceView()).setEmojiText(nativeAd.getPrice(), 12, 12);
            }

            if (nativeAd.getStore() == null) {
                adView.getStoreView().setVisibility(View.INVISIBLE);
            } else {
                adView.getStoreView().setVisibility(View.VISIBLE);
                ((AdvTextView) adView.getStoreView()).setEmojiText(nativeAd.getStore(), 12, 12);
            }

            if (nativeAd.getStarRating() == null) {
                adView.getStarRatingView().setVisibility(View.INVISIBLE);
            } else {
                ((RatingBar) adView.getStarRatingView())
                        .setRating(nativeAd.getStarRating().floatValue());
                adView.getStarRatingView().setVisibility(View.VISIBLE);
            }

            if (nativeAd.getAdvertiser() == null) {
                adView.getAdvertiserView().setVisibility(View.INVISIBLE);
            } else {
                ((AdvTextView) adView.getAdvertiserView()).setEmojiText(nativeAd.getAdvertiser(), 12, 12);
                adView.getAdvertiserView().setVisibility(View.VISIBLE);
            }

            adView.setNativeAd(nativeAd);

            VideoController vc = nativeAd.getVideoController();

            if (vc.hasVideoContent()) {
                Log.d("Hidden", "Video status: Ad contains a %.2f:1 video asset.");
                vc.setVideoLifecycleCallbacks(new VideoController.VideoLifecycleCallbacks() {
                    @Override
                    public void onVideoEnd() {
                        Log.d("Hidden", "Video status: Video playback has ended.");
                        super.onVideoEnd();
                    }
                });
            } else {
                Log.d("Hidden", "Video status: Ad does not contain a video asset.");
            }
        }
    }

    public static class DownloadExtraBottomHolder extends RecyclerView.ViewHolder {
        public DownloadExtraBottomHolder(View inflate) {
            super(inflate);
        }

        public void onBindView(AppDownload appDownload, int position) {

        }
    }

    public static class textWithWhatsAppStoriesWesternPostBoardHolder extends RecyclerView.ViewHolder {
        private final IAdvRecyclerView uRecyclerViewBestWishesPostWhatsAppStories;

        public textWithWhatsAppStoriesWesternPostBoardHolder(View inflate, ViewGroup parent) {
            super(inflate);
            uRecyclerViewBestWishesPostWhatsAppStories = (IAdvRecyclerView) inflate.findViewById(R.id.uRecyclerViewBestWishesPostWhatsAppStories);
        }

        public void onBindView(MainPostBoardAdapter mainPostBoardAdapter, ArrayList<BestWishesPost.Result> bestWishesPostResults, BestWishesPost.Result appPost, int position) {
            MainPostWhatsAppStoriesWesternAdapter storyAdapter = new MainPostWhatsAppStoriesWesternAdapter(MainActivity.ourContext, uRecyclerViewBestWishesPostWhatsAppStories);
            storyAdapter.stories = appPost.stories;

            uRecyclerViewBestWishesPostWhatsAppStories.setHasFixedSize(true);

            SkidRightLayoutManager skidRightLayoutManager = new SkidRightLayoutManager(1.5f, 0.85f);
            uRecyclerViewBestWishesPostWhatsAppStories.setLayoutManager(skidRightLayoutManager);
            uRecyclerViewBestWishesPostWhatsAppStories.setAdapter(storyAdapter);
            uRecyclerViewBestWishesPostWhatsAppStories.setOnFlingListener(null);
            storyAdapter.notifyDataSetChanged();
            uRecyclerViewBestWishesPostWhatsAppStories.setNestedScrollingEnabled(false);
        }
    }

    public static class storyForBestWishesWesternPictureHolder extends RecyclerView.ViewHolder {
        private final CardView uCardViewWesternMultiplePicture;
        private final ImageView uImgWesternMultiplePicture;

        public storyForBestWishesWesternPictureHolder(View inflate, RecyclerView uRecyclerViewBestWishesPostWhatsAppStories) {
            super(inflate);
            uCardViewWesternMultiplePicture = (CardView) inflate.findViewById(R.id.uCardViewWesternMultiplePicture);
            uImgWesternMultiplePicture = (ImageView) inflate.findViewById(R.id.uImgWesternMultiplePicture);
        }

        public void onBindView(ArrayList<Stories> stories, Stories story, int position) {
            Glide.with(MainActivity.ourContext)
                    .load(story.media_url)
                    .into(uImgWesternMultiplePicture);

            uImgWesternMultiplePicture.setOnClickListener(new OnTapListener() {
                @Override
                public void onTapClick(View v) {
                    uCardViewWesternMultiplePicture.startAnimation(AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.anim_for_all_click));

                    AppConfig.appFullScreenTypeOfViews.clear();

                    for (int i = 0; i < stories.size(); i++) {
                        if (stories.get(i).type == AppConfig.best_wishes_story_for_picture) {
                            AppConfig.appFullScreenTypeOfViews.add(new AppFullScreenTypeOfView(i, stories.get(i).media_name, stories.get(i).media_url, stories.get(i).media_mime_type, stories.get(i).media_creation_date, AppConfig.full_screen_story_for_picture));
                        } else if (stories.get(i).type == AppConfig.best_wishes_story_for_video) {
                            AppConfig.appFullScreenTypeOfViews.add(new AppFullScreenTypeOfView(i, stories.get(i).media_name, stories.get(i).media_url, stories.get(i).media_mime_type, stories.get(i).media_creation_date, AppConfig.full_screen_story_for_video));
                        }
                    }

                    if (Build.VERSION.SDK_INT < 21) {
                        Intent intent = new Intent(MainActivity.ourContext, FullScreenActivityForStoryAllTypeOfView.class);
                        intent.putExtra("position", position);
                        MainActivity.ourContext.startActivity(intent);
                    } else {
                        Intent intent = new Intent(MainActivity.ourContext, FullScreenActivityForStoryAllTypeOfView.class);
                        intent.putExtra("position", position);
                        ActivityOptionsCompat options = ActivityOptionsCompat.makeSceneTransitionAnimation(MainActivity.ourContext, v, MainActivity.ourContext.getString(R.string.transition_test));
                        MainActivity.ourContext.startActivity(intent, options.toBundle());
                    }
                }
            });
        }
    }

    public static class storyForBestWishesWesternVideoHolder extends RecyclerView.ViewHolder {
        private final CardView uCardViewWesternMultiplePicture;
        private final ImageView uImgWesternMultiplePicture;

        public storyForBestWishesWesternVideoHolder(View inflate, RecyclerView uRecyclerViewBestWishesPostWhatsAppStories) {
            super(inflate);
            uCardViewWesternMultiplePicture = (CardView) inflate.findViewById(R.id.uCardViewWesternMultiplePicture);
            uImgWesternMultiplePicture = (ImageView) inflate.findViewById(R.id.uImgWesternMultiplePicture);
        }

        public void onBindView(ArrayList<Stories> stories, Stories story, int position) {
            Glide.with(MainActivity.ourContext)
                    .load(story.media_url)
                    .into(uImgWesternMultiplePicture);

            uImgWesternMultiplePicture.setOnClickListener(new OnTapListener() {
                @Override
                public void onTapClick(View v) {
                    uCardViewWesternMultiplePicture.startAnimation(AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.anim_for_all_click));

                    AppConfig.appFullScreenTypeOfViews.clear();

                    for (int i = 0; i < stories.size(); i++) {
                        if (stories.get(i).type == AppConfig.best_wishes_story_for_picture) {
                            AppConfig.appFullScreenTypeOfViews.add(new AppFullScreenTypeOfView(i, stories.get(i).media_name, stories.get(i).media_url, stories.get(i).media_mime_type, stories.get(i).media_creation_date, AppConfig.full_screen_story_for_picture));
                        } else if (stories.get(i).type == AppConfig.best_wishes_story_for_video) {
                            AppConfig.appFullScreenTypeOfViews.add(new AppFullScreenTypeOfView(i, stories.get(i).media_name, stories.get(i).media_url, stories.get(i).media_mime_type, stories.get(i).media_creation_date, AppConfig.full_screen_story_for_video));
                        }
                    }

                    if (Build.VERSION.SDK_INT < 21) {
                        Intent intent = new Intent(MainActivity.ourContext, FullScreenActivityForStoryAllTypeOfView.class);
                        MainActivity.ourContext.startActivity(intent);
                    } else {
                        Intent intent = new Intent(MainActivity.ourContext, FullScreenActivityForStoryAllTypeOfView.class);
                        intent.putExtra("position", position);
                        ActivityOptionsCompat options = ActivityOptionsCompat.makeSceneTransitionAnimation(MainActivity.ourContext, v, MainActivity.ourContext.getString(R.string.transition_test));
                        MainActivity.ourContext.startActivity(intent, options.toBundle());
                    }
                }
            });
        }
    }

    public static class textWithSingleTemplateAdsNativeFacebookPostBoardHolder extends RecyclerView.ViewHolder {
        private final LinearLayout mNativeAdContainer;
        private final ProgressBar progressBar;
        private NativeAd mNativeAd;

        public textWithSingleTemplateAdsNativeFacebookPostBoardHolder(View inflate) {
            super(inflate);
            mNativeAdContainer = (LinearLayout) inflate.findViewById(R.id.templateContainer);
            progressBar = (ProgressBar) inflate.findViewById(R.id.progressBar);
        }

        public void onBindView(MainPostBoardAdapter mainPostBoardAdapter, ArrayList<BestWishesPost.Result> bestWishesPostResults, BestWishesPost.Result appPost, int position) {
            mNativeAd = new NativeAd(MainActivity.ourContext, MainActivity.ourContext.getResources().getString(R.string.ads_for_best_wishes_facebook_native_ads_native_1_3));
            mNativeAd.setAdListener(new NativeAdListener() {
                @Override
                public void onMediaDownloaded(Ad ad) {
                    progressBar.setVisibility(ProgressBar.VISIBLE);
                }

                @Override
                public void onError(Ad ad, AdError adError) {
                    progressBar.setVisibility(ProgressBar.VISIBLE);
                }

                @Override
                public void onAdLoaded(Ad ad) {
                    if (mNativeAd != null && mNativeAd.isAdLoaded()) {
                        mNativeAdContainer.removeAllViews();
                        View adView = NativeAdView.render(MainActivity.ourContext, mNativeAd);
                        mNativeAdContainer.addView(adView);
                        progressBar.setVisibility(ProgressBar.GONE);
                    }
                }

                @Override
                public void onAdClicked(Ad ad) {

                }

                @Override
                public void onLoggingImpression(Ad ad) {

                }
            });
            mNativeAd.loadAd();
        }
    }

    public static class FullScreenStoryForMediumRectangleAdsFacebookHolder extends RecyclerView.ViewHolder {
        public FullScreenStoryForMediumRectangleAdsFacebookHolder(View inflate) {
            super(inflate);
        }

        public void onBindView(FullScreenActivityForAllTypeOfViewRecyclerViewAdapter fullScreenActivityForAllTypeOfViewRecyclerViewAdapter, AppFullScreenTypeOfView object, int position) {

        }
    }

    public static class DescriptionWithSingleMVPostGalleryHolder extends RecyclerView.ViewHolder {
        private final AdvImageView uImgGalleryPostPicture;
        private final ConstraintLayout uConstraintLayoutGalleryPost;
        private final ConstraintSet set;
        private final CardView uCardViewMainForGalleryPost;
        private final AdvTextView uTxtDisplayMessage;
        private int setPosition;

        public DescriptionWithSingleMVPostGalleryHolder(View inflate) {
            super(inflate);
            uCardViewMainForGalleryPost = (CardView) inflate.findViewById(R.id.uCardViewMainForGalleryPost);
            uImgGalleryPostPicture = (AdvImageView) inflate.findViewById(R.id.uImgGalleryPostPicture);
            uConstraintLayoutGalleryPost = (ConstraintLayout) inflate.findViewById(R.id.uConstraintLayoutGalleryPost);
            uTxtDisplayMessage = (AdvTextView) inflate.findViewById(R.id.uTxtDisplayMessage);
            set = new ConstraintSet();
        }

        @SuppressLint({"SetTextI18n", "DefaultLocale"})
        public void onBindView(FragmentActivity activity, ArrayList<GalleryWishesPost.Result> galleryPostArrayList, GalleryWishesPost.Result galleryPost, int position) {
            uCardViewMainForGalleryPost.setCardBackgroundColor(galleryPost.color_code);

            uImgGalleryPostPicture.setScaleType(ImageView.ScaleType.FIT_XY);

            Glide.with(MainActivity.ourContext)
                    .load(ApiConfig.parseUrl(galleryPost.media_thumbnail_base_url + galleryPost.media_thumbnail_short_url))
                    .into(uImgGalleryPostPicture);

            uTxtDisplayMessage.setEmojiText(galleryPost.message + "", 20, 21);

            String posterRatio = String.format("%d:%d", galleryPost.width, galleryPost.height);
            set.clone(uConstraintLayoutGalleryPost);
            set.setDimensionRatio(uImgGalleryPostPicture.getId(), posterRatio);
            set.applyTo(uConstraintLayoutGalleryPost);

            uImgGalleryPostPicture.setOnClickListener(new OnTapListener() {
                @Override
                public void onTapClick(View v) {
//                    uImgGalleryPostPicture.startAnimation(AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.anim_for_click_for_gallery_item));
                    uCardViewMainForGalleryPost.startAnimation(AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.anim_for_click_for_gallery_item));

                    AppConfig.appGalleryWishesFullScreenPosts.clear();

                    for (int i = 0; i < galleryPostArrayList.size(); i++) {
                        if (galleryPostArrayList.get(i).type == AppConfig.gallery_post_description_with_single_video) {
                            if (i == position) {
                                setPosition = AppConfig.appGalleryWishesFullScreenPosts.size();
                            }
                            AppConfig.appGalleryWishesFullScreenPosts.add(galleryPostArrayList.get(i));
                        } else if (galleryPostArrayList.get(i).type == AppConfig.gallery_post_description_with_single_mv) {
                            if (i == position) {
                                setPosition = AppConfig.appGalleryWishesFullScreenPosts.size();
                            }
                            AppConfig.appGalleryWishesFullScreenPosts.add(galleryPostArrayList.get(i));
                        }

                        if (i % 10 == 0) {
                            GalleryWishesPost.Result result = new GalleryWishesPost.Result();
                            result.type = AppConfig.gallery_post_description_with_single_native_ads_native_facebook;
                            AppConfig.appGalleryWishesFullScreenPosts.add(result);
                        }
                    }

                    if (Build.VERSION.SDK_INT < 21) {
                        Intent intent = new Intent(activity, GalleryWishesFullScreenOnlyVideoActivity.class);
                        intent.putExtra("_id", galleryPost._id);
                        intent.putExtra("position", setPosition);
                        activity.startActivityForResult(intent, 1001);
                    } else {
                        Intent intent = new Intent(activity, GalleryWishesFullScreenOnlyVideoActivity.class);
                        intent.putExtra("_id", galleryPost._id);
                        intent.putExtra("position", setPosition);
                        ActivityOptionsCompat options = ActivityOptionsCompat.makeSceneTransitionAnimation(activity, uCardViewMainForGalleryPost, activity.getString(R.string.transition_test));
                        activity.startActivityForResult(intent, 1001, options.toBundle());
                    }
                }
            });

            uConstraintLayoutGalleryPost.setOnClickListener(new OnTapListener() {
                @Override
                public void onTapClick(View v) {
//                    uImgGalleryPostPicture.startAnimation(AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.anim_for_click_for_gallery_item));
                    uCardViewMainForGalleryPost.startAnimation(AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.anim_for_click_for_gallery_item));

                    AppConfig.appGalleryWishesFullScreenPosts.clear();

                    for (int i = 0; i < galleryPostArrayList.size(); i++) {
                        if (galleryPostArrayList.get(i).type == AppConfig.gallery_post_description_with_single_video) {
                            if (i == position) {
                                setPosition = AppConfig.appGalleryWishesFullScreenPosts.size();
                            }
                            AppConfig.appGalleryWishesFullScreenPosts.add(galleryPostArrayList.get(i));
                        } else if (galleryPostArrayList.get(i).type == AppConfig.gallery_post_description_with_single_mv) {
                            if (i == position) {
                                setPosition = AppConfig.appGalleryWishesFullScreenPosts.size();
                            }
                            AppConfig.appGalleryWishesFullScreenPosts.add(galleryPostArrayList.get(i));
                        }

                        if (i % 10 == 0) {
                            GalleryWishesPost.Result result = new GalleryWishesPost.Result();
                            result.type = AppConfig.gallery_post_description_with_single_native_ads_native_facebook;
                            AppConfig.appGalleryWishesFullScreenPosts.add(result);
                        }
                    }

                    if (Build.VERSION.SDK_INT < 21) {
                        Intent intent = new Intent(activity, GalleryWishesFullScreenOnlyVideoActivity.class);
                        intent.putExtra("_id", galleryPost._id);
                        intent.putExtra("position", setPosition);
                        activity.startActivity(intent);
                    } else {
                        Intent intent = new Intent(activity, GalleryWishesFullScreenOnlyVideoActivity.class);
                        intent.putExtra("_id", galleryPost._id);
                        intent.putExtra("position", setPosition);
                        ActivityOptionsCompat options = ActivityOptionsCompat.makeSceneTransitionAnimation(activity, v, activity.getString(R.string.transition_test));
                        activity.startActivityForResult(intent, 1001, options.toBundle());
                    }
                }
            });

            /*uImgGalleryPostPicture.setOnClickListener(new OnTapListener() {
                @Override
                public void onTapClick(View v) {
//                    uImgGalleryPostPicture.startAnimation(AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.anim_for_click_for_gallery_item));
                    uCardViewMainForGalleryPost.startAnimation(AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.anim_for_click_for_gallery_item));

                    AETemplateInfo var17 = new AETemplateInfo();
                    var17.I(galleryPost.media_file_base_url + galleryPost.media_file_short_url);
                    var17.mine(galleryPost.media_thumbnail_base_url + galleryPost.media_thumbnail_short_url);
                    var17.acknowledge(galleryPost.message);
                    var17.darkness("1569320358");
                    var17.This((float) galleryPost.width / (float) galleryPost.height);
                    var17.thing(galleryPost.media_base_url + galleryPost.media_short_url);
                    var17.This(galleryPost.picture_need, galleryPost.text_need, galleryPost.video_need);
//                    AEDetailActivity_1.This(MainActivity.ourContext, var17, 700);

                    if (Build.VERSION.SDK_INT < 21) {
                        Intent var3 = new Intent(MainActivity.ourContext, AEDetailActivity_1.class);
                        var3.putExtra("param_ae_info", var17);
                        MainActivity.ourContext.startActivityForResult(var3, 700);
                    } else {
                        Intent intent = new Intent(MainActivity.ourContext, AEDetailActivity_1.class);
                        intent.putExtra("param_ae_info", var17);
                        ActivityOptionsCompat options = ActivityOptionsCompat.makeSceneTransitionAnimation(MainActivity.ourContext, uCardViewMainForGalleryPost, MainActivity.ourContext.getString(R.string.transition_test));
                        MainActivity.ourContext.startActivityForResult(intent, 700, options.toBundle());
                    }
                }
            });

            uConstraintLayoutGalleryPost.setOnClickListener(new OnTapListener() {
                @Override
                public void onTapClick(View v) {
//                    uImgGalleryPostPicture.startAnimation(AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.anim_for_click_for_gallery_item));
                    uCardViewMainForGalleryPost.startAnimation(AnimationUtils.loadAnimation(MainActivity.ourContext, R.anim.anim_for_click_for_gallery_item));

                    AETemplateInfo var17 = new AETemplateInfo();
                    var17.I(galleryPost.media_file_base_url + galleryPost.media_file_short_url);
                    var17.mine(galleryPost.media_thumbnail_base_url + galleryPost.media_thumbnail_short_url);
                    var17.acknowledge(galleryPost.message);
                    var17.darkness("1569320358");
                    var17.This((float) galleryPost.width / (float) galleryPost.height);
                    var17.thing(galleryPost.media_base_url + galleryPost.media_short_url);
                    var17.This(galleryPost.picture_need, galleryPost.text_need, galleryPost.video_need);
//                    AEDetailActivity_1.This(MainActivity.ourContext, var17, 700);

                    if (Build.VERSION.SDK_INT < 21) {
                        Intent var3 = new Intent(MainActivity.ourContext, AEDetailActivity_1.class);
                        var3.putExtra("param_ae_info", var17);
                        MainActivity.ourContext.startActivityForResult(var3, 700);
                    } else {
                        Intent intent = new Intent(MainActivity.ourContext, AEDetailActivity_1.class);
                        intent.putExtra("param_ae_info", var17);
                        ActivityOptionsCompat options = ActivityOptionsCompat.makeSceneTransitionAnimation(MainActivity.ourContext, v, MainActivity.ourContext.getString(R.string.transition_test));
                        MainActivity.ourContext.startActivityForResult(intent, 700, options.toBundle());
                    }
                }
            });*/
        }
    }

    public static class GalleryWishesFullScreenSingleMVPostHolder extends RecyclerView.ViewHolder {
        private final TextView aeTvTitle;
        private final TextView acknowledge;
        private final ImageView uImgFullScreenSingleVideoThumbnail;
        //        private final VideoView videoView;
        private final TextView aeMedia;

        public GalleryWishesFullScreenSingleMVPostHolder(View inflate) {
            super(inflate);
            aeTvTitle = (TextView) inflate.findViewById(R.id.aeTvTitle);
            acknowledge = (TextView) inflate.findViewById(R.id.aeMedia);
            uImgFullScreenSingleVideoThumbnail = (ImageView) inflate.findViewById(R.id.uImgFullScreenSingleVideoThumbnail);
//            videoView = (android.widget.VideoView) inflate.findViewById(R.id.video_view);
            aeMedia = (TextView) inflate.findViewById(R.id.aeMedia);
        }

        public void onBindView(GalleryWishesFullScreenOnlyVideoAdapter galleryWishesFullScreenOnlyVideoAdapter, ArrayList<GalleryWishesPost.Result> appGalleryWishesFullScreenPosts, GalleryWishesPost.Result result, int position) {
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

            Glide.with(GalleryWishesFullScreenOnlyVideoActivity.ourContext)
                    .load(ApiConfig.parseUrl(result.media_thumbnail_base_url + result.media_thumbnail_short_url))
                    .into(uImgFullScreenSingleVideoThumbnail);

//            videoView.setVideoURI(Uri.parse(ApiConfig.parseUrl(result.media_base_url + "" + result.media_short_url)));
        }

        private void This(TextView aeMedia, AETemplateInfo mine) {
            int var1 = 1;
            StringBuilder var2 = new StringBuilder();
            if (mine.darkness() > 0) {
                var2.append(var1).append(". ").append(GalleryWishesFullScreenOnlyVideoActivity.ourContext.getString(com.rd.veuisdk.R.string.ae_media_word, new Object[]{mine.darkness()})).append(" \n");
                ++var1;
            }

            if (mine.of() > 0) {
                var2.append(var1).append(". ").append(GalleryWishesFullScreenOnlyVideoActivity.ourContext.getString(com.rd.veuisdk.R.string.ae_media_image, new Object[]{mine.of()})).append(" \n");
                ++var1;
            }

            if (mine.I() > 0) {
                var2.append(var1).append(". ").append(GalleryWishesFullScreenOnlyVideoActivity.ourContext.getString(com.rd.veuisdk.R.string.ae_mode_media, new Object[]{mine.I()})).append(" \n");
                ++var1;
            }

            aeMedia.setText(var2.toString());
        }
    }

    public static class GalleryWishesFullScreenSingleNativeAdsFacebookPostHolder extends RecyclerView.ViewHolder {
        private final LinearLayout adChoicesContainer;
        private final com.facebook.ads.MediaView nativeAdIcon;
        private final AdvTextView nativeAdTitle;
        private final AdvTextView nativeAdBody;
        private final MediaView nativeAdMedia;
        private final TextView sponsoredLabel;
        private final TextView nativeAdSocialContext;
        private final Button nativeAdCallToAction;
        private final View inflate;
        private final CardView uCardViewMainForGalleryPost;
        private NativeAd nativeAd;
        private AdOptionsView adOptionsView;
        private NativeAdLayout nativeAdLayout;

        public GalleryWishesFullScreenSingleNativeAdsFacebookPostHolder(View inflate) {
            super(inflate);
            this.inflate = inflate;
            uCardViewMainForGalleryPost = (CardView) inflate.findViewById(R.id.uCardViewMainForGalleryPost);

            adChoicesContainer = inflate.findViewById(R.id.ad_choices_container);

            nativeAdIcon = inflate.findViewById(R.id.native_ad_icon);
            nativeAdTitle = inflate.findViewById(R.id.native_ad_title);
            nativeAdBody = inflate.findViewById(R.id.uTxtPostMessage);
            nativeAdMedia = inflate.findViewById(R.id.native_ad_media);
            sponsoredLabel = inflate.findViewById(R.id.native_ad_sponsored_label);

            nativeAdLayout = inflate.findViewById(R.id.native_ad_container);

            nativeAdSocialContext = inflate.findViewById(R.id.native_ad_social_context);
            nativeAdCallToAction = inflate.findViewById(R.id.native_ad_call_to_action);
        }

        public void onBindView(GalleryWishesFullScreenOnlyVideoAdapter galleryWishesFullScreenOnlyVideoAdapter, ArrayList<GalleryWishesPost.Result> appGalleryWishesFullScreenPosts, GalleryWishesPost.Result result, int position) {
            nativeAd = new NativeAd(GalleryWishesFullScreenOnlyVideoActivity.ourContext, GalleryWishesFullScreenOnlyVideoActivity.ourContext.getResources().getString(R.string.ads_for_gallery_tile_facebook_native_ads_native_1_2));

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
                        adOptionsView = new AdOptionsView(GalleryWishesFullScreenOnlyVideoActivity.ourContext, nativeAd, nativeAdLayout);
                        adChoicesContainer.removeAllViews();
                        adChoicesContainer.addView(adOptionsView, 0);
                    }

                    nativeAdSocialContext.setText(nativeAd.getAdSocialContext());
                    nativeAdCallToAction.setText(nativeAd.getAdCallToAction());
                    nativeAdCallToAction.setVisibility(Button.VISIBLE);
                    nativeAdCallToAction.setVisibility(nativeAd.hasCallToAction() ? View.VISIBLE : View.INVISIBLE);
                    nativeAdTitle.setEmojiText(nativeAd.getAdvertiserName(), 15, 16);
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
        }
    }

    public static class NewOnTimePostVideoHolder extends RecyclerView.ViewHolder {
        private final CardView uCardViewWesternMultiplePicture;
        private final AdvImageView uImgWesternMultiplePicture;

        public NewOnTimePostVideoHolder(View inflate) {
            super(inflate);
            uCardViewWesternMultiplePicture = (CardView) inflate.findViewById(R.id.uCardViewWesternMultiplePicture);
            uImgWesternMultiplePicture = (AdvImageView) inflate.findViewById(R.id.uImgWesternMultiplePicture);
        }

        public void onBindView(ArrayList<NewOnTimePost> newOnTimePosts, NewOnTimePost newOnTimePost, int position) {
            Glide.with(MainActivity.ourContext)
                    .load(ApiConfig.parseUrl(newOnTimePost.media_thumbnail_base_url + newOnTimePost.media_thumbnail_short_url))
                    .into(uImgWesternMultiplePicture);
        }
    }

    public static class NewOnTimePostNoLayoutHolder extends RecyclerView.ViewHolder {
        public NewOnTimePostNoLayoutHolder(View inflate) {
            super(inflate);
        }

        public void onBindView(NewOnTimePost newOnTimePost, int position) {

        }
    }

    public static class textWithNewOnTimeVideoPostBoardHolder extends RecyclerView.ViewHolder {
        private final AdvRecyclerView uRecyclerViewBestWishesPostWhatsAppStories;

        public textWithNewOnTimeVideoPostBoardHolder(View inflate, ViewGroup parent) {
            super(inflate);
            uRecyclerViewBestWishesPostWhatsAppStories = (AdvRecyclerView) inflate.findViewById(R.id.uRecyclerViewBestWishesPostWhatsAppStories);
        }

        public void onBindView(MainPostBoardAdapter mainPostBoardAdapter, ArrayList<BestWishesPost.Result> bestWishesPostResults, BestWishesPost.Result appPost, int position) {
            MainPostNewOnTimePostAdapter mainPostNewOnTimePostAdapter = new MainPostNewOnTimePostAdapter(MainActivity.ourContext, uRecyclerViewBestWishesPostWhatsAppStories);
            mainPostNewOnTimePostAdapter.newOnTimePosts = appPost.new_on_time_post;

            uRecyclerViewBestWishesPostWhatsAppStories.setHasFixedSize(true);

            LinearLayoutManager skidRightLayoutManager = new LinearLayoutManager(MainActivity.ourContext, RecyclerView.HORIZONTAL, false);
            uRecyclerViewBestWishesPostWhatsAppStories.setLayoutManager(skidRightLayoutManager);
            uRecyclerViewBestWishesPostWhatsAppStories.setAdapter(mainPostNewOnTimePostAdapter);
            uRecyclerViewBestWishesPostWhatsAppStories.setOnFlingListener(null);
            mainPostNewOnTimePostAdapter.notifyDataSetChanged();
            uRecyclerViewBestWishesPostWhatsAppStories.setNestedScrollingEnabled(false);
        }
    }

    public static class DownloadNotDownloadedAnyHolder extends RecyclerView.ViewHolder {
        public DownloadNotDownloadedAnyHolder(View inflate) {
            super(inflate);
        }

        public void onBindView(AppDownload appDownload, int position) {

        }
    }
}
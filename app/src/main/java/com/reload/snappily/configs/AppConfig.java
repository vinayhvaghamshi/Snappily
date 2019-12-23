package com.reload.snappily.configs;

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
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.method.LinkMovementMethod;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.database.DatabaseProvider;
import com.google.android.exoplayer2.database.ExoDatabaseProvider;
import com.google.android.exoplayer2.source.ExtractorMediaSource;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.ProgressiveMediaSource;
import com.google.android.exoplayer2.source.dash.DashMediaSource;
import com.google.android.exoplayer2.source.hls.HlsMediaSource;
import com.google.android.exoplayer2.source.smoothstreaming.SsMediaSource;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DefaultDataSourceFactory;
import com.google.android.exoplayer2.upstream.DefaultHttpDataSourceFactory;
import com.google.android.exoplayer2.upstream.cache.CacheDataSourceFactory;
import com.google.android.exoplayer2.upstream.cache.LeastRecentlyUsedCacheEvictor;
import com.google.android.exoplayer2.upstream.cache.SimpleCache;
import com.google.android.exoplayer2.util.Util;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.reload.snappily.GalleryWishesFullScreenOnlyVideoActivity;
import com.reload.snappily.GalleryWishesFullScreenOnlyVideoActivity_1;
import com.reload.snappily.MainActivity;
import com.reload.snappily.R;
import com.reload.snappily.connections.RetrofitConnection;
import com.reload.snappily.libs.AdvTextView;
import com.reload.snappily.libs.AdvTextViewUtils;
import com.reload.snappily.libs.FullScreenViewPager;
import com.reload.snappily.libs.OnTapListener;
import com.reload.snappily.models.AppFullScreenTypeOfView;
import com.reload.snappily.models.AppMessageSuggestion;
import com.reload.snappily.models.AppUser;
import com.reload.snappily.models.GalleryWishesPost;
import com.reload.snappily.session.SessionManager;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.io.File;
import java.util.ArrayList;
import java.util.Date;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AppConfig {
    public static final int MIN_BUFFER_DURATION = 1000;
    public static final int MAX_BUFFER_DURATION = 2000;
    public static final int MIN_PLAYBACK_START_BUFFER = 1000;
    public static final int MIN_PLAYBACK_RESUME_BUFFER = 1000;

    //
    public static final String ACCESS_TOKEN_GLOBAL_ASSISTANT = "28e51c3cadb146009e232d7d84c750e0";
    public static final String ACCESS_TOKEN_AMPLIFIER_ASSISTANT = "aa0f77f28e58481793fd9ab78cd39c45";

    //    public static final String file_image_directory = context.getResources().getString(R.string.app_name) + " Images";
    public static final String file_image_directory = "Snappily" + " Images";
    public static final String file_video_directory = "Snappily" + " Videos";
    public static final String file_my_creation = "My" + " Creation";

    public static final String file_image_extension_type = ".jpg";
    public static final String file_image_intro_type = "IMG-";

    public static final String file_video_extension_type = ".mp4";
    public static final String file_video_intro_type = "VID-";


    public static final int suggestion_message_for_chat_type_text = 1111;
    public static final int suggestion_title_for_dash_board_type_text = 2222;

    public static final int navigation_home = 2111;
    public static final int navigation_assistant = 2112;
    public static final int navigation_trending = 2113;
    public static final int navigation_downloaded = 2114;
    public static final int navigation_contact_us = 2115;
    public static final int navigation_about_us = 2116;
    public static final int navigation_rate_us = 2117;
    public static final int navigation_logout = 2118;
    public static final int navigation_share = 2119;
    public static final int navigation_gallery_walls = 2120;

    public static final int navigation_type_header = 1111;
    public static final int navigation_type_main_content = 1112;
    public static final int navigation_type_divider = 1113;
    public static final int navigation_type_small_main_content = 1115;
    public static final int navigation_type_footer = 1116;

    public static final int key_send_from_me = 0;
    public static final int key_received_from_me = 1;

    public static final int message_for_ads = 110;
    public static final int message_for_chg_date = 111;
    public static final int message_for_picture = 112;
    public static final int message_for_location = 113;
    public static final int message_for_live_location = 114;
    public static final int message_for_text_to = 115;
    public static final int message_for_text_from = 116;
    public static final int message_for_multiple_picture_western = 117;
    public static final int message_for_multiple_picture_western_item_image = 1171;
    public static final int message_for_multiple_picture_western_item_ads = 1172;
    public static final int message_for_video = 119;
    public static final int message_for_multiple_picture = 118;

    public static final int full_screen_story_for_picture = 1111;
    public static final int full_screen_story_for_video = 1112;

    public static final int best_wishes_story_for_picture = 2111;
    public static final int best_wishes_story_for_video = 2112;

    public static final int story_for_picture = 1111;
    public static final int story_for_video = 1112;
    public static final int story_for_interstitial_ad_google = 1113;
    public static final int story_for_interstitial_ad_facebook = 1114;
    public static final int story_for_medium_rectangle_ads_google = 1115;
    public static final int story_for_wide_skyscraper_ads_google = 1116;
    public static final int story_for_default_ads = 1116;

    public static final String simpleData = "";

    public static final String _id = "_id";
    public static final String key_remote_jid = "key_remote_jid";
    public static final String key_from_me = "key_from_me";
    public static final String key_id = "key_id";
    public static final String status = "status";
    public static final String needs_push = "needs_push";

    public static final String data = "data";
    public static final String message = "message";
    public static final String speak = "speak";
    public static final String other_media_url_for_message = "other_media_url_for_message";

    public static final String media_url = "media_url";
    public static final String media_base_url = "media_base_url";
    public static final String media_sort_url = "media_sort_url";
    public static final String media_mime_type = "media_mime_type";
    public static final String media_thumbnail_url = "media_thumbnail_url";
    public static final String media_mime_type_int = "media_mime_type_int";
    public static final String size = "size";

    public static final String timestamp = "timestamp";
    public static final String place_id = "place_id";
    public static final String latitude = "latitude";
    public static final String longitude = "longitude";
    public static final String type = "type";

    public static final String navigation_media_mime_type_gif = "gif";
    public static final String navigation_media_mime_type_jpg = "jpg";

    public static final int media_mime_type_jpg = 111;
    public static final int media_mime_type_gif = 222;

    public static final int POST_BOARD_NO_LAYOUT = 1110;
    public static final int POST_BOARD_TEXT_WITH_MULTIPLE_IMAGE_WESTERN_TYPE = 1111;
    public static final int POST_BOARD_TEXT_WITH_MULTIPLE_IMAGE_OLD_TYPE = 1112;
    public static final int POST_BOARD_TEXT_WITH_SINGLE_IMAGE_TYPE = 1113;
    public static final int POST_BOARD_TEXT_ONLY_TYPE = 1114;
    public static final int POST_BOARD_TEXT_WITH_SINGLE_VIDEO_TYPE = 1115;
    public static final int POST_BOARD_TEXT_WITH_WHATS_APP_STORIES_TYPE = 1116;
    public static final int POST_BOARD_TEXT_WITH_WHATS_APP_STORIES_WESTERN_TYPE = 1117;
    public static final int POST_BOARD_TEXT_WITH_SINGLE_NATIVE_ADS_NATIVE_FACEBOOK_TYPE = 1118;
    public static final int POST_BOARD_TEXT_WITH_SINGLE_H_SCROLL_NATIVE_ADS_NATIVE_FACEBOOK_TYPE = 1119;
    public static final int POST_BOARD_TEXT_WITH_SINGLE_MEDIUM_RECTANGLE_ADS_GOOGLE_TYPE = 1120;
    public static final int POST_BOARD_TEXT_WITH_SINGLE_MEDIUM_RECTANGLE_ADS_GOOGLE_WITH_BANNER_ADS_FACEBOOK_TYPE = 1121;
    public static final int POST_BOARD_TEXT_WITH_SINGLE_MEDIUM_RECTANGLE_ADS_FACEBOOK_WITH_BANNER_ADS_FACEBOOK_TYPE = 1122;
    public static final int POST_BOARD_TEXT_WITH_SINGLE_NATIVE_ADS_NATIVE_ADVANCED_GOOGLE_TYPE = 1123;
    public static final int POST_BOARD_TEXT_WITH_SINGLE_TEMPLATE_NATIVE_ADS_NATIVE_FACEBOOK_TYPE = 1124;
    public static final int POST_BOARD_TEXT_WITH_SINGLE_NEW_ON_TIME_VIDEO_TYPE = 1125;

    public static final int post_board_new_on_time_video = 1111;


    //    public static final int POST_BOARD_TEXT_WITH_MULTIPLE_NATIVE_ADS_TYPE = 1117;
//    public static final int POST_BOARD_TEXT_WITH_MULTIPLE_NATIVE_ADS_TYPE = 1117;
    public static final int ADS_SMALL_TYPE = 1115;
    public static final int ADS_BIG_TYPE = 1116;
    public static final int REFERRAL_CODE_TYPE = 10;
    public static final int POST_BOARD_TEXT_WITH_MULTIPLE_IMAGE_TYPE_ITEM = 811;

    public static final int gallery_post_ads = 1110;
    public static final int gallery_post_description_with_single_image = 1111;
    public static final int gallery_post_description_with_single_video = 1112;
    public static final int gallery_post_description_with_single_native_ads_native_facebook = 1113;
    public static final int gallery_post_description_with_single_h_scroll_native_ads_native_facebook = 1114;
    public static final int gallery_post_description_with_single_medium_rectangle_ads_google = 1115;
    public static final int gallery_post_description_with_single_medium_rectangle_ads_facebook = 1116;
    public static final int gallery_post_description_with_single_wide_skyscraper_ads_google = 1117;
    public static final int gallery_post_description_with_single_native_ads_native_advanced_google = 1118;
    public static final int gallery_post_description_with_single_mv = 1119;
    public static final int gallery_post_description_with_no_layout = 1120;

    public static final int fragment_best_wishes = 1111;
    public static final int fragment_birthday = 1112;

    public static final int typeOfFragmentSize = 2;

    public static final int more_video_details_header = 11;
    public static final int more_video_details_title = 12;
    public static final int more_video_details_main_content = 13;
    public static final int more_video_details_footer = 14;

    public static final String post_board_download_action_image = "21";
    public static final String post_board_download_action_video = "22";
    public static final String post_board_download_action_my_creation = "23";

    public static final String action_download_image = "21";
    public static final String action_download_video = "22";

    public static final String post_board_download_action_intent = "1111";


    public static final int request_Permission_read_external_storage = 111;
    public static final int request_Permission_write_external_storage = 112;
    public static final int request_Permission_camera_camera_and_all = 113;
    public static final int request_Permission_camera_camera = 114;
    public static final int request_Permission_camera_audio = 115;
    public static final int request_Permission_storage_for_best_wishes = 116;
    public static final int request_Permission_storage_for_mv_templates = 117;

    public static final ArrayList<AppMessageSuggestion> appMessageSuggestions = new java.util.ArrayList<AppMessageSuggestion>();

    public static final int post_board_downloaded_text = 1111;
    public static final int post_board_downloaded_image = 1112;
    public static final int post_board_downloaded_video = 1113;
    public static final int post_board_downloaded_ads = 1114;
    public static final int post_board_downloaded_extra_bottom = 1115;
    public static final int post_board_downloaded_not_downloaded_any = 1116;

    public static Boolean storage_permission_for_whatsapp_stories = false;

    public static final String whats_app_scan = "whats_app_scan";

    public static final ArrayList<AppFullScreenTypeOfView> appFullScreenTypeOfViews = new ArrayList<>();
    public static final ArrayList<GalleryWishesPost.Result> appGalleryWishesFullScreenPosts = new ArrayList<>();

    public static final int more_post_only_type_video = 111;
    public static final int more_post_only_type_video_1 = 1111;
    public static final int more_post_only_type_video_2 = 2222;

    public static final int NOTIFICATION_IMAGE = 9111;
    public static final int NOTIFICATION_TEXT = 9112;
    public static final int NOTIFICATION_IMAGE_PLAY_STORE = 9113;
    public static final int NOTIFICATION_IMAGE_BROWSER = 9114;
    public static final int NOTIFICATION_FACEBOOK_INTERSTITIAL_ADS = 9115;
    public static final int NOTIFICATION_GOOGLE_INTERSTITIAL_ADS = 9116;
    public static final int NOTIFICATION_FACEBOOK_REWARDED_ADS = 9117;
    public static final int NOTIFICATION_TEXT_AND_IMAGE_CUSTOM_TYPE_NOIZZ = 9118;
    public static final int RC_SIGN_IN_GOOGLE = 10;

    public static final String IS_LOGIN = "IsLoggedIn";
    public static final String KEY_ID = "KEY_ID";
    public static final String KEY_DISPLAY_NAME = "KEY_DISPLAY_NAME";
    public static final String KEY_NUMBER = "KEY_NUMBER";
    public static final String KEY_EMAIL = "KEY_EMAIL";
    public static final String KEY_USER_UID = "KEY_USER_UID";
    public static final String KEY_PHOTO_URL = "KEY_PHOTO_URL";

    @Nullable
    public static FullScreenViewPager viewPager;

    @Nullable
    public static boolean GalleryWishesFullScreenOnlyVideoFragment = false;

    public static int currentPosition = 0;

    private static com.google.android.exoplayer2.upstream.cache.Cache cache;

    public static void startLoginForMainActivity() {
        @SuppressLint("InflateParams")
        View view = LayoutInflater.from(MainActivity.ourContext).inflate(R.layout.layout_login_or_guest_for_users, null);
        MainActivity.ourContext.dialog = new BottomSheetDialog(MainActivity.ourContext, R.style.SheetDialog);

        AdvTextView uTxtTermsCondition = (AdvTextView) view.findViewById(R.id.uTxtTermsCondition);
//        uTxtTermsCondition.setText(context.getResources().getString(R.string.terms_agreement));
        AdvTextViewUtils.stripUnderlines(uTxtTermsCondition);
        uTxtTermsCondition.setMovementMethod(LinkMovementMethod.getInstance());

        ((ConstraintLayout) view.findViewById(R.id.uBtnCloseLoginForUsers)).setOnClickListener(new OnTapListener() {
            @Override
            public void onTapClick(View v) {
                MainActivity.ourContext.dialog.dismiss();
            }
        });

        ((Button) view.findViewById(R.id.uBtnQuickLogin)).setOnClickListener(new OnTapListener() {
            @Override
            public void onTapClick(View v) {
                setDataOnDatabase(MainActivity.ourContext, MainActivity.ourContext.dialog, "GloAkz developer", "activity.main@gmail.com", "9921880475", "asdasdasd_asdasd_11asd1_dasd", "sdasfasf_asd", "sasfsfsdfdfsd111sda", "", new Date().toString(), 1);
            }
        });

        ((ConstraintLayout) view.findViewById(R.id.uConstraintLayoutForLoginButtonPhone)).setOnClickListener(new OnTapListener() {
            @Override
            public void onTapClick(View v) {

            }
        });

        ((ConstraintLayout) view.findViewById(R.id.uConstraintLayoutForLoginButtonGoogle)).setOnClickListener(new OnTapListener() {
            @Override
            public void onTapClick(View v) {
                GoogleSignInOptions gso = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
                        .requestIdToken(MainActivity.ourContext.getResources().getString(R.string.default_web_client_id))
//                        .requestIdToken("579425450157-lgqjs48dj3pkv07giumgcrjpl4li477n.apps.googleusercontent.com")
                        .requestEmail()
                        .build();

                GoogleSignInClient mGoogleSignInClient = GoogleSignIn.getClient(MainActivity.ourContext, gso);

                Intent signInIntent = mGoogleSignInClient.getSignInIntent();
                MainActivity.ourContext.startActivityForResult(signInIntent, AppConfig.RC_SIGN_IN_GOOGLE);
            }
        });

        MainActivity.ourContext.dialog.setContentView(view);
        MainActivity.ourContext.dialog.show();
    }

    public static void startLoginForGalleryWishesFullScreenOnlyVideoActivity() {
        View view = LayoutInflater.from(GalleryWishesFullScreenOnlyVideoActivity.ourContext).inflate(R.layout.layout_login_or_guest_for_users, null);
        GalleryWishesFullScreenOnlyVideoActivity.ourContext.dialog = new BottomSheetDialog(GalleryWishesFullScreenOnlyVideoActivity.ourContext, R.style.SheetDialog);

        AdvTextView uTxtTermsCondition = (AdvTextView) view.findViewById(R.id.uTxtTermsCondition);
        AdvTextViewUtils.stripUnderlines(uTxtTermsCondition);
        uTxtTermsCondition.setMovementMethod(LinkMovementMethod.getInstance());

        ((ConstraintLayout) view.findViewById(R.id.uBtnCloseLoginForUsers)).setOnClickListener(new OnTapListener() {
            @Override
            public void onTapClick(View v) {
                GalleryWishesFullScreenOnlyVideoActivity.ourContext.dialog.dismiss();
            }
        });

        ((Button) view.findViewById(R.id.uBtnQuickLogin)).setOnClickListener(new OnTapListener() {
            @Override
            public void onTapClick(View v) {
                setDataOnDatabase(GalleryWishesFullScreenOnlyVideoActivity.ourContext, GalleryWishesFullScreenOnlyVideoActivity.ourContext.dialog, "GloAkz developer", "activity.GalleryWishesFullScreenOnlyVideo@gmail.com", "9921880475", "asdasdasd_asdasd_11asd1_dasd", "sdasfasf_asd", "sasfsfsdfdfsd111sda", "", new Date().toString(), 1);
            }
        });

        ((ConstraintLayout) view.findViewById(R.id.uConstraintLayoutForLoginButtonPhone)).setOnClickListener(new OnTapListener() {
            @Override
            public void onTapClick(View v) {

            }
        });

        ((ConstraintLayout) view.findViewById(R.id.uConstraintLayoutForLoginButtonGoogle)).setOnClickListener(new OnTapListener() {
            @Override
            public void onTapClick(View v) {
                GoogleSignInOptions gso = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
                        .requestIdToken(GalleryWishesFullScreenOnlyVideoActivity.ourContext.getResources().getString(R.string.default_web_client_id))
//                        .requestIdToken("579425450157-lgqjs48dj3pkv07giumgcrjpl4li477n.apps.googleusercontent.com")
                        .requestEmail()
                        .build();

                GoogleSignInClient mGoogleSignInClient = GoogleSignIn.getClient(GalleryWishesFullScreenOnlyVideoActivity.ourContext, gso);

                Intent signInIntent = mGoogleSignInClient.getSignInIntent();
                GalleryWishesFullScreenOnlyVideoActivity.ourContext.startActivityForResult(signInIntent, AppConfig.RC_SIGN_IN_GOOGLE);
            }
        });

        GalleryWishesFullScreenOnlyVideoActivity.ourContext.dialog.setContentView(view);
        GalleryWishesFullScreenOnlyVideoActivity.ourContext.dialog.show();
    }

    public static void startLoginForGalleryWishesFullScreenOnlyVideoActivity_1() {
        View view = LayoutInflater.from(GalleryWishesFullScreenOnlyVideoActivity_1.ourContext).inflate(R.layout.layout_login_or_guest_for_users, null);
        GalleryWishesFullScreenOnlyVideoActivity_1.ourContext.dialog = new BottomSheetDialog(GalleryWishesFullScreenOnlyVideoActivity_1.ourContext, R.style.SheetDialog);

        AdvTextView uTxtTermsCondition = (AdvTextView) view.findViewById(R.id.uTxtTermsCondition);
        AdvTextViewUtils.stripUnderlines(uTxtTermsCondition);
        uTxtTermsCondition.setMovementMethod(LinkMovementMethod.getInstance());

        ((ConstraintLayout) view.findViewById(R.id.uBtnCloseLoginForUsers)).setOnClickListener(new OnTapListener() {
            @Override
            public void onTapClick(View v) {
                GalleryWishesFullScreenOnlyVideoActivity_1.ourContext.dialog.dismiss();
            }
        });

        ((Button) view.findViewById(R.id.uBtnQuickLogin)).setOnClickListener(new OnTapListener() {
            @Override
            public void onTapClick(View v) {
                setDataOnDatabase(GalleryWishesFullScreenOnlyVideoActivity_1.ourContext, GalleryWishesFullScreenOnlyVideoActivity_1.ourContext.dialog, "GloAkz developer", "activity.GalleryWishesFullScreenOnlyVideo@gmail.com", "9921880475", "asdasdasd_asdasd_11asd1_dasd", "sdasfasf_asd", "sasfsfsdfdfsd111sda", "", new Date().toString(), 1);
            }
        });

        ((ConstraintLayout) view.findViewById(R.id.uConstraintLayoutForLoginButtonPhone)).setOnClickListener(new OnTapListener() {
            @Override
            public void onTapClick(View v) {

            }
        });

        ((ConstraintLayout) view.findViewById(R.id.uConstraintLayoutForLoginButtonGoogle)).setOnClickListener(new OnTapListener() {
            @Override
            public void onTapClick(View v) {
                GoogleSignInOptions gso = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
                        .requestIdToken(GalleryWishesFullScreenOnlyVideoActivity_1.ourContext.getResources().getString(R.string.default_web_client_id))
//                        .requestIdToken("579425450157-lgqjs48dj3pkv07giumgcrjpl4li477n.apps.googleusercontent.com")
                        .requestEmail()
                        .build();

                GoogleSignInClient mGoogleSignInClient = GoogleSignIn.getClient(GalleryWishesFullScreenOnlyVideoActivity_1.ourContext, gso);

                Intent signInIntent = mGoogleSignInClient.getSignInIntent();
                GalleryWishesFullScreenOnlyVideoActivity_1.ourContext.startActivityForResult(signInIntent, AppConfig.RC_SIGN_IN_GOOGLE);
            }
        });

        GalleryWishesFullScreenOnlyVideoActivity_1.ourContext.dialog.setContentView(view);
        GalleryWishesFullScreenOnlyVideoActivity_1.ourContext.dialog.show();
    }

    private static void setDataOnDatabase(AppCompatActivity ourContext, BottomSheetDialog dialog, String display_name, String email_id, String phone_number, String firebase_token_id, String firebase_instance_id, String user_uid, String photo_url, String timestamp, int status) {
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
                            SessionManager.getInstance(ourContext).createLoginSession(0, appUserResult.display_name, appUserResult.phone_number, appUserResult.email_id, appUserResult.user_uid, appUserResult.photo_url);
                            dialog.dismiss();
                            Log.d("Hidden", "Save Data successfully");
                            ourContext.runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    Toast toast = Toast.makeText(ourContext, "You are logged in with Guest user!..", Toast.LENGTH_SHORT);
                                    toast.setGravity(Gravity.CENTER, 0, 0);
                                    toast.show();
                                }
                            });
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

    public static int RandomNumberGenerate(int min, int max) {
        return min + (int) (Math.random() * ((max - min) + 1));
    }


    public static com.google.android.exoplayer2.upstream.cache.Cache getCache() {
        if (cache == null) {
            LeastRecentlyUsedCacheEvictor leastRecentlyUsedCacheEvictor = new LeastRecentlyUsedCacheEvictor((100 * 1024 * 1024));
            DatabaseProvider databaseProvider = new ExoDatabaseProvider(MainActivity.ourContext);
            cache = new SimpleCache(new File(MainActivity.ourContext.getCacheDir(), "media"), leastRecentlyUsedCacheEvictor, databaseProvider);
            return cache;
        } else {
            return cache;
        }
    }

    public static MediaSource buildMediaSource(Uri uri) {
//        DataSource.Factory factory;
//        if (cache != null) {
        CacheDataSourceFactory factory = new CacheDataSourceFactory(cache, new DefaultHttpDataSourceFactory(getUserAgent()));
//        } else {
//            factory = new DefaultDataSourceFactory(MainActivity.ourContext, getUserAgent());
//        }

//        return new ExtractorMediaSource.Factory(factory).createMediaSource(uri);

        @C.ContentType int type = Util.inferContentType(uri);
        switch (type) {
            case C.TYPE_DASH:
                return new DashMediaSource.Factory(factory).createMediaSource(uri);
            case C.TYPE_SS:
                return new SsMediaSource.Factory(factory).createMediaSource(uri);
            case C.TYPE_HLS:
                return new HlsMediaSource.Factory(factory).createMediaSource(uri);
            case C.TYPE_OTHER:
                return new ProgressiveMediaSource.Factory(factory).createMediaSource(uri);
            default:
                throw new IllegalStateException("Unsupported type: " + type);
        }
    }

    private static String getUserAgent() {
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
}

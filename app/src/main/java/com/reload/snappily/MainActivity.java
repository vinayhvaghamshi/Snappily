package com.reload.snappily;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.BroadcastReceiver;
import android.content.ContentValues;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Log;
import android.view.GestureDetector;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.OrientationEventListener;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ProcessLifecycleOwner;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.security.ProviderInstaller;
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
import com.google.firebase.messaging.FirebaseMessaging;
import com.rd.gallery.ImageManager;
import com.rd.lib.ui.PreviewFrameLayout;
import com.rd.lib.ui.PreviewFrameLayout_1;
import com.rd.lib.ui.RotateRelativeLayout;
import com.rd.lib.utils.CoreUtils;
import com.rd.lib.utils.ThreadPoolUtils;
import com.rd.recorder.AudioPlayer;
import com.rd.recorder.ICameraZoomHandler;
import com.rd.recorder.api.IRecorderCallBackShot;
import com.rd.recorder.api.RecorderConfig;
import com.rd.recorder.api.RecorderCore;
import com.rd.vecore.VirtualVideo;
import com.rd.vecore.exception.InvalidArgumentException;
import com.rd.vecore.listener.ExportListener;
import com.rd.vecore.models.MediaObject;
import com.rd.vecore.models.VideoConfig;
import com.rd.vecore.utils.ExportUtils;
import com.rd.veuisdk.MoreMusicActivity;
import com.rd.veuisdk.RecorderConfigActivity;
import com.rd.veuisdk.SdkEntry;
import com.rd.veuisdk.SdkEntryHandler;
import com.rd.veuisdk.ifff.neww;
import com.rd.veuisdk.manager.CameraConfiguration;
import com.rd.veuisdk.manager.FaceuInfo;
import com.rd.veuisdk.manager.VEOSDBuilder;
import com.rd.veuisdk.model.AudioMusicInfo;
import com.rd.veuisdk.ui.GlTouchView;
import com.rd.veuisdk.utils.bytee;
import com.rd.veuisdk.utils.importt;
import com.rd.veuisdk.utils.publicc;
import com.rd.veuisdk.utils.returnn;
import com.rd.veuisdk.utils.switchh;
import com.rd.veuisdk.utils.thisss;
import com.reload.snappily.adapters.GooglePlusFragmentPageAdapter;
import com.reload.snappily.camera_music.MainCameraSelectMusicFragment;
import com.reload.snappily.configs.App;
import com.reload.snappily.configs.AppConfig;
import com.reload.snappily.configs.AppRegister;
import com.reload.snappily.connections.RetrofitConnection;
import com.reload.snappily.databases.DataProvider;
import com.reload.snappily.libs.AdvTextView;
import com.reload.snappily.libs.FullScreenViewPager;
import com.reload.snappily.libs.constraintlayout.AdvConstraintLayout;
import com.reload.snappily.libs.tablayout.SnapTabLayout;
import com.reload.snappily.models.AppUser;
import com.reload.snappily.services.Permissions;
import com.reload.snappily.session.SessionManager;
import com.snappily.MusicForMainCamera;
import com.snappily.OnTapListener;
import com.snappily.TempAppConfig;
import com.snappily.call_backs.ResetCameraCallBacks;
import com.snappily.call_backs.StoreVideoToLocalCallBacks;
import com.snappily.core_of_snappily.StartVideoEditor;
import com.snappily.databases.DatabaseHelper;
import com.snappily.models.AppDownload;
import com.videoplayer.JZMediaManager;
import com.videoplayer.JZUserAction;
import com.videoplayer.Jzvd;
import com.videoplayer.JzvdMgr;
import com.videoplayer.JzvdStd;

import org.jetbrains.annotations.NotNull;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import static com.rd.veuisdk.SdkEntry.editMedia;

public class MainActivity extends AppCompatActivity {
    @SuppressLint("StaticFieldLeak")
    public static MainActivity ourContext;
    public static BottomSheetDialog dialog;
    private DatabaseHelper mDatabaseHelper;
    private SnapTabLayout tabLayout;
    private AdvConstraintLayout uAdvConstraintLayoutCameraDraggable;
    private boolean onAppBackgrounded;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ourContext = MainActivity.this;
        setContentView(R.layout.activity_main);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            getWindow().setNavigationBarColor(MainActivity.this.getResources().getColor(R.color.colorNavigationBar));
            getWindow().setStatusBarColor(MainActivity.this.getResources().getColor(R.color.colorStatusBar));
        }

        mDatabaseHelper = DatabaseHelper.getInstance(MainActivity.this);
        uAdvConstraintLayoutCameraDraggable = findViewById(R.id.uAdvConstraintLayoutCameraDraggable);
        uAdvConstraintLayoutCameraDraggable.setDraggable(true);

        setUpViewPager();
        setUpSnappilyBottomNavigation();

        onViewCreated_1();

        otherSetting();

        ProcessLifecycleOwner.get().getLifecycle().addObserver(new LifecycleObserver() {
            @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
            private void onAppBackgrounded() {
                onAppBackgrounded = true;
                Log.d("MyApp-1", "App in background");
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_START)
            private void onAppForegrounded() {
                onAppBackgrounded = false;
                Log.d("MyApp-1", "App in foreground");
            }
        });
    }

    private void setUpSnappilyBottomNavigation() {
        if (AppConfig.viewPager != null) {
            tabLayout = findViewById(R.id.tabLayout);
            tabLayout.setIndicatorColor(ContextCompat.getColor(MainActivity.this, R.color.colorGrey));
            tabLayout.setVpTransitionBgColors(
                    ContextCompat.getColor(MainActivity.this, R.color.colorPrimary),
                    ContextCompat.getColor(MainActivity.this, R.color.transparent),
                    ContextCompat.getColor(MainActivity.this, R.color.colorPrimary));
            tabLayout.setupWithViewPager(MainActivity.this, uAdvConstraintLayoutCameraDraggable, AppConfig.viewPager);
        } else {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                finishAfterTransition();
            } else {
                finish();
            }
        }
    }

    private void setUpViewPager() {
        AppConfig.viewPager = findViewById(R.id.viewPager_1);
        if (AppConfig.viewPager != null) {
            GooglePlusFragmentPageAdapter googlePlusFragmentPageAdapter = new GooglePlusFragmentPageAdapter(getSupportFragmentManager());
            AppConfig.viewPager.setAdapter(googlePlusFragmentPageAdapter);
            AppConfig.viewPager.setOffscreenPageLimit(googlePlusFragmentPageAdapter.getCount() - 1);
            googlePlusFragmentPageAdapter.notifyDataSetChanged();
        } else {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                finishAfterTransition();
            } else {
                finish();
            }
        }
    }

    private ConstraintLayout uConstraintLayoutForAllCameraPermission;
    private FrameLayout uFrameLayoutForCamera;
    private BottomSheetDialog bottomSheetDialogForCamera;
    private RecyclerView mRecyclerViewFilter;
    private RadioGroup camare_filter_s;
    private RotateRelativeLayout camare_filter_layout;
    private LinearLayout fuLayout_parent;
    private LinearLayout filter_parent_layout;
    private LinearLayout fuLayout;

    private boolean mIsRecording;

    private void onViewCreated_1() {
        uConstraintLayoutForAllCameraPermission = findViewById(R.id.uConstraintLayoutForAllCameraPermission);
        AdvTextView uTxtMessageForCameraPermission = findViewById(R.id.uTxtMessageForCameraPermission);

        uFrameLayoutForCamera = (FrameLayout) findViewById(R.id.uFrameLayoutForCamera);
        TextView uTxtTurnOnCamera = findViewById(R.id.uTxtTurnOnCamera);
        uTxtTurnOnCamera.setOnClickListener(new OnTapListener() {
            @Override
            public void onTapClick(View v) {
                uTxtTurnOnCamera.startAnimation(AnimationUtils.loadAnimation(MainActivity.this, R.anim.anim_for_all_click));
                new Permissions().RequestCameraAllPermission(MainActivity.this);
            }
        });

        if (new Permissions().checkCameraAllPermission(MainActivity.this)) {
            if (!AppRegister.isARMV8()) {
                uFrameLayoutForCamera.setVisibility(FrameLayout.VISIBLE);
                onCreateCameraView();

                uConstraintLayoutForAllCameraPermission.setVisibility(ConstraintLayout.GONE);
            } else {
                uConstraintLayoutForAllCameraPermission.setVisibility(ConstraintLayout.GONE);
                uFrameLayoutForCamera.setVisibility(FrameLayout.GONE);

                findViewById(R.id.uConstraintLayoutForDownloadFromOthersAppStore).setVisibility(ConstraintLayout.VISIBLE);

                findViewById(R.id.uTxtGetAppFromAmazonAppStore).setOnClickListener(new OnTapListener() {
                    @Override
                    public void onTapClick(View v) {
                        v.startAnimation(AnimationUtils.loadAnimation(MainActivity.this, R.anim.anim_for_all_click));
                        startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.amazon.com/dp/B081CX778L/ref=cm_sw_r_wa_awd_xs_AirZDbYZ2EHZG")));

                    }
                });

                findViewById(R.id.uTxtGetAppFromMiAppStore).setOnClickListener(new OnTapListener() {
                    @Override
                    public void onTapClick(View v) {
                        v.startAnimation(AnimationUtils.loadAnimation(MainActivity.this, R.anim.anim_for_all_click));
//                        MainActivity.this.startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=com.instagram.android")));
                        try {
                            Intent launchIntent = MainActivity.this.getPackageManager().getLaunchIntentForPackage("com.xiaomi.mipicks");
                            if (launchIntent != null) {
                                startActivity(launchIntent);
                            } else {
                                Intent launchIntent_1 = MainActivity.this.getPackageManager().getLaunchIntentForPackage("com.xiaomi.market");
                                if (launchIntent_1 != null) {
                                    startActivity(launchIntent_1);
                                } else {
                                    Toast toast = Toast.makeText(MainActivity.this, "Mi App store is not installed..!", Toast.LENGTH_LONG);
                                    toast.setGravity(Gravity.CENTER, 0, 0);
                                    toast.show();
                                }
                            }
                        } catch (Exception ex) {
                            Log.d("Message", ex.getMessage() + " and " + ex.toString());
                        }
                    }
                });

                findViewById(R.id.uTxtGetAppFromApkPureAppStore).setOnClickListener(new OnTapListener() {
                    @Override
                    public void onTapClick(View v) {
                        v.startAnimation(AnimationUtils.loadAnimation(MainActivity.this, R.anim.anim_for_all_click));
                        startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://apkpure.com/snappily-pro-video-status-maker/com.reload.snappily")));
                    }
                });

                findViewById(R.id.uTxtGetAppFromApkMirrorAppStore).setOnClickListener(new OnTapListener() {
                    @Override
                    public void onTapClick(View v) {
                        v.startAnimation(AnimationUtils.loadAnimation(MainActivity.this, R.anim.anim_for_all_click));
                        startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://apkpure.com/snappily-pro-video-status-maker/com.reload.snappily")));
                    }
                });
            }
        } else {
            uConstraintLayoutForAllCameraPermission.setVisibility(ConstraintLayout.VISIBLE);
            uFrameLayoutForCamera.setVisibility(FrameLayout.GONE);
        }
    }

    private final int BUTTON_STATE_START = 0;
    private final int BUTTON_STATE_LIVING = 1;
    private final int BUTTON_STATE_PAUSE = 2;
    private final int REQUEST_CODE_PERMISSIONS = 1;
    private final String LOG_TAG = "RecorderActivity_1";
    private final String TAG = MainActivity.class.getSimpleName();
    static final String ACTION_TO_EDIT = "action_to_edit";
    private forr mOrientationListener;
    private int mOrientationCompensation = 0;
    private ImageView mBtnCancelRecord;
    private ImageView mBtnBeauty;
    private ImageView mBtnSwitchCamera;
    private ConstraintLayout mBtnAddMusic;
    private ImageView mBtnDelMusic;
    private ImageView mBtnConfig;
    private ImageView mBtnFlashModeCtrl;
    private RelativeLayout mRlFilterList;
    private RelativeLayout mTimerTv;
    private ImageView mBtnBottomLeftDelete;
    @SuppressLint("StaticFieldLeak")
    private ImageView mBtnBottomLeft;
    private TextView mTxtBottomLeft;
    private ImageView mBtnRecord;
    private boolean enableFace = true;
    private com.rd.veuisdk.doo mCameraEffectHandler;
    private String mLocalSaveFileNameStr;
    private String mLocalSavePicNameStr;
    private FrameLayout mLayoutBlackScreen;
    private GestureDetector mGdBlackScreen;
    private boolean mUseMediaRecorder = false;
    private ImageView mIvOpenCamAnimTop;
    private ImageView mIvOpenCamAnimBottom;
    private boolean gotoEdit = false;
    private boolean editResult = false;
    private int mLandscapeMode = -1;
    private boolean bCameraPrepared = false;
    private boolean bSelectPhoto;
    private GlTouchView mGlTouchView;
    private com.rd.veuisdk.forr m_hlrCameraZoom;
    private Dialog mDlgCameraFailed;
    private PreviewFrameLayout mFocusFrameLayout;
    private ImageView mBtnWating270;
    private ImageView mBtnBlackScreen270;
    private RelativeLayout mScreenCameraLayout;
    private int m_DisplayWidth;
    private int mTotalWidth = 0;
    private LinearLayout mllAddMusic;
    private ImageView m_btnBottomRight;
    private TextView m_txtBottomRight;
    private ArrayList<MediaObject> mRecordVideoList = new ArrayList<>();
    private iff iListener;
    private int mVideoMaxTime = 0;
    private int mVideoMinTime = 0;
    private int mUIType = 0;
    private int mMVMaxTime = 0;
    private int mMVMinTime = 0;
    private boolean mUseMultiShoot = false;
    private boolean mIsSaveToAlbum = false;
    private boolean enableRecPhotoSwitch = true;
    private int buttonState = 0;
    private boolean hideAlbum = false;
    private boolean isEncryption = false;
    private boolean enableWatermark = false;
    private int trailerTime = 0;
    private int osdHeader = 0;
    private int osdEnd = 0;
    private boolean startTrailer = false;
    private boolean lastEnableBeauty = false;
    private boolean hideMV = false;
    private boolean hideRec = false;
    private boolean hidePhoto = false;
    private final int POSITION_MV = 0;
    private final int POSITION_REC = 1;
    private final int POSITION_PHOTO = 2;
    private int curPosition = 1;
    private CameraConfiguration cameraConfig;
    private boolean enableFrontMirror = false;
    private AudioPlayer mAudioPlayer;
    private AudioMusicInfo mAudioMusic;
    private boolean isPause;
    private TextView mTvMusicNameScreen;
    private int mCurrentEffectIndex = 0;
    private boolean hasJben_MR2 = false;
    private boolean enableLockScreen = false;
    private com.rd.veuisdk.inttt.doo faceUnityHandler;
    private boolean isScreen = true;
    private PreviewFrameLayout_1 cameraPreview;
    private RelativeLayout cameraParent;
    private boolean bOnPrepred = false;
    private int mSquareTitlebarHeight = 0;
    private int mRecordOrientation = 0;

    private Runnable mRunnableEffect = new Runnable() {
        public void run() {
            onCheckEffect();
        }
    };

    private intt istopImp;
    private boolean bShowFitlerListLayout;
    private final int REQUEST_CONFIG = 265;
    private boolean isFrontCamera = true;
    private boolean canBeautiy = false;
    private static int tempOrientation = 0;
    private final int VIDEO_OUT_ORIENTAION = 0;
    private int tempVideoOrientaion = 0;
    private TextView tvTimer;
    private int curTotal;
    private boolean finishWithoutGate = false;
    private int totalTime = 0;
    private Handler handler = new Handler();
    private Runnable runnable = new Runnable() {
        @SuppressLint("WrongConstant")
        public void run() {
            handler.postDelayed(runnable, 500L);
        }
    };
    private int even = 0;
    private View.OnClickListener onSwitchButtonClickListener = new View.OnClickListener() {
        public void onClick(View var1) {
            int var2 = var1.getId();
            switchRecOrPhotoItemLayout();
            switchRecOrPhoto();
        }
    };
    private boolean m_bIsWaiting = false;
    private int step = 5;
    private Handler mHandler = new Handler();
    private Runnable m_runnableWaiting = new Runnable() {
        @SuppressLint("WrongConstant")
        public void run() {
            if (m_bIsWaiting) {
                onToast(step);
                if (step-- < 1) {
                    finishWaitingRecord();
                    synchronized (MainActivity.this) {
                        if (bSelectPhoto) {
                            VirtualVideo.Size var2;
                            var2 = com.rd.veuisdk.utils.intt.of(false);

                            if (null != var2) {
                                RecorderCore.screenshot(true, importt.This(importt.thing(), "PIC", "jpg"), var2.width, var2.height, 100);
                            }
                        } else {
                            onRecordButtonClick();
                        }
                    }
                } else {
                    mHandler.postDelayed(m_runnableWaiting, 1000L);
                }
            }

        }
    };
    private com.rd.veuisdk.ui.GlTouchView.doo glListener = new com.rd.veuisdk.ui.GlTouchView.doo() {
        public void This() {
            if (enableRecPhotoSwitch) {
                if (!mIsRecording && mRecordVideoList.size() == 0) {
                    if (curPosition == 1) {
                        if (hideMV) {
                            return;
                        }

                        curPosition = 0;
                    } else if (curPosition == 2) {
                        if (hideRec) {
                            if (hideMV) {
                                return;
                            }

                            curPosition = 0;
                        } else {
                            curPosition = 1;
                        }
                    }

                    switchRecOrPhotoItemLayout();
                    switchRecOrPhoto();
                }

            }
        }

        public void thing() {
            if (enableRecPhotoSwitch) {
                if (!mIsRecording && mRecordVideoList.size() == 0) {
                    if (curPosition == 1) {
                        if (hidePhoto) {
                            return;
                        }

                        curPosition = 2;
                    } else if (curPosition == 0) {
                        if (hideRec) {
                            if (hidePhoto) {
                                return;
                            }

                            curPosition = 2;
                        } else {
                            curPosition = 1;
                        }
                    }
                    switchRecOrPhotoItemLayout();
                    switchRecOrPhoto();
                }

            }
        }

        public void This(MotionEvent var1) {
            if (null != mRlFilterList && mRlFilterList.getHeight() > 100) {
                onFilterListCtrlClick();
            }

            RecorderCore.cameraAutoFocus();
        }

        public void thing(MotionEvent var1) {
        }

        public void This(boolean var1, double var2) {
            bLeftToRight = var1;
            onSureBg();
        }

        public void thing(boolean var1, double var2) {
            bLeftToRight = var1;
            if (null != mCameraEffectHandler) {
                if (mCameraEffectHandler.thing()) {
                    if (var1) {
                        RecorderCore.setLookupFilter(mCameraEffectHandler.This(mEffectLeftIndex), mCameraEffectHandler.This(mTempCurrentIndex), var2);
                    } else {
                        RecorderCore.setLookupFilter(mCameraEffectHandler.This(mTempCurrentIndex), mCameraEffectHandler.This(mEffectRightIndex), var2);
                    }
                } else if (var1) {
                    RecorderCore.setColorEffect(mCameraEffectHandler.This(mEffectLeftIndex), mCameraEffectHandler.This(mTempCurrentIndex), var2);
                } else {
                    RecorderCore.setColorEffect(mCameraEffectHandler.This(mTempCurrentIndex), mCameraEffectHandler.This(mEffectRightIndex), var2);
                }
            }

        }

        public void of() {
            if (bLeftToRight) {
                mCameraEffectHandler.thing(mEffectLeftIndex);
            } else {
                mCameraEffectHandler.thing(mEffectRightIndex);
            }

            onSureBg();
        }

        public void of(boolean var1, double var2) {
            bLeftToRight = var1;
            if (null != mCameraEffectHandler) {
                if (mCameraEffectHandler.thing()) {
                    if (!var1) {
                        RecorderCore.setLookupFilter(mCameraEffectHandler.This(mEffectLeftIndex), mCameraEffectHandler.This(mTempCurrentIndex), var2);
                    } else {
                        RecorderCore.setLookupFilter(mCameraEffectHandler.This(mTempCurrentIndex), mCameraEffectHandler.This(mEffectRightIndex), var2);
                    }
                } else if (!var1) {
                    RecorderCore.setColorEffect(mCameraEffectHandler.This(mEffectLeftIndex), mCameraEffectHandler.This(mTempCurrentIndex), var2);
                } else {
                    RecorderCore.setColorEffect(mCameraEffectHandler.This(mTempCurrentIndex), mCameraEffectHandler.This(mEffectRightIndex), var2);
                }
            }

        }

        public void darkness() {
            onSureBg();
            mCameraEffectHandler.thing(mTempCurrentIndex);
        }
    };

    private boolean bLeftToRight = false;
    private int mTempCurrentIndex = 0;
    private int mEffectRightIndex;
    private int mEffectLeftIndex;
    private RelativeLayout.LayoutParams photolp;
    private RelativeLayout.LayoutParams reclp;
    private RelativeLayout.LayoutParams mvlp;
    private final int ALBUM_REQUEST_CODE = 11;
    private VEOSDBuilder osd = null;

    private void onCreateCameraView() {
        AppRegister.initializeSdk(MainActivity.this);

        new com.reload.snappily.core_of_snappily.StartVideoEditor().readyCameraAndMediaAndEdit(MainActivity.this);

        setReadyForCamera();

        this.mCurrentEffectIndex = 0;
        this.hasJben_MR2 = CoreUtils.hasJELLY_BEAN_MR2();
        MainActivity.this.getWindow().addFlags(128);
        this.lastEnableBeauty = com.rd.veuisdk.utils.intt.thing();
//        this.lastEnableBeauty = com.rd.veuisdk.utils.intt.thing1(MainActivity.this);
        this.iListener = new iff();
        this.gotoEdit = false;
        this.editResult = false;

        this.cameraConfig = SdkEntry.getSdkService().This();
        this.lastEnableBeauty = this.cameraConfig.enableBeauty;
        this.enableFrontMirror = this.cameraConfig.enableFrontMirror;
        RecorderCore.setPreviewCallBack(null);
        RecorderCore.setTextureCallBack(null);
        RecorderCore.enableFaceU(true);
        this.mVideoMaxTime = this.cameraConfig.videoMaxTime * 1000;
        this.mVideoMinTime = this.cameraConfig.videoMinTime * 1000;
        this.mMVMaxTime = this.cameraConfig.cameraMVMaxTime * 1000;
        if (this.mMVMaxTime == 0) {
            this.mMVMaxTime = 15000;
        }

        this.mMVMinTime = this.cameraConfig.cameraMVMinTime * 1000;
        this.mUIType = this.cameraConfig.cameraUIType;
        this.mUseMultiShoot = this.cameraConfig.useMultiShoot;
        this.mIsSaveToAlbum = this.cameraConfig.isSaveToAlbum;
        this.enableWatermark = this.cameraConfig.enableWatermark;
        this.isFrontCamera = !this.cameraConfig.dafaultRearCamera;

        this.osdHeader = Math.max(0, Math.min(2000, (int) (this.cameraConfig.cameraOsdHeader * 1000.0F)));
        this.osdEnd = Math.max(0, Math.min(2000, (int) (this.cameraConfig.cameraOsdEnd * 1000.0F)));
        this.trailerTime = this.osdEnd;
        this.hideAlbum = !this.cameraConfig.enableAlbum;
        this.isEncryption = this.cameraConfig.enableAntiChange;
        this.enableFace = true;
        byte[] var2 = this.cameraConfig.pack;
        this.hideMV = this.cameraConfig.hideMV;
        this.hideRec = this.cameraConfig.hideRec;
        this.hidePhoto = this.cameraConfig.hidePhoto;
        if (this.hideRec) {
            this.curPosition = 0;
            if (this.hideMV) {
                this.curPosition = 2;
            }
        }

        if (this.editResult) {
            this.mUseMultiShoot = false;
            this.hideAlbum = true;
        }

        this.mOrientationListener = new forr(MainActivity.this);
        if (CoreUtils.hasIceCreamSandwich()) {
            switchh.This(MainActivity.this).setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() {
                @SuppressLint("WrongConstant")
                public void onSystemUiVisibilityChange(int var1) {
                    if (var1 != 2) {
                        mLayoutBlackScreen.setVisibility(8);
                    }
                }
            });
        }

        this.initLayouts();
        this.mRecordOrientation = 0;
        if (this.editResult) {
            //this.mScreenCameraLayout.setVisibility(0);
            this.isScreen = true;
            if (this.mUIType == 0) {
                this.mRecordOrientation = this.cameraConfig.orientation;
            } else if (this.mUIType == 1) {
                this.mRecordOrientation = this.cameraConfig.orientation;
            } else if (this.mUIType == 3) {
                this.mRecordOrientation = this.cameraConfig.orientation;
            }
        } else if (this.mUIType == 0) {
            //this.mScreenCameraLayout.setVisibility(0);
            this.isScreen = true;
            this.mRecordOrientation = this.cameraConfig.orientation;
        } else if (this.mUIType == 1) {
            //this.mScreenCameraLayout.setVisibility(4);
            this.isScreen = false;
            this.mRecordOrientation = this.cameraConfig.orientation;
        } else if (this.mUIType == 2) {
            //this.mScreenCameraLayout.setVisibility(4);
            this.isScreen = false;
        } else if (this.mUIType == 3) {
            //this.mScreenCameraLayout.setVisibility(0);
            this.isScreen = true;
            this.mRecordOrientation = this.cameraConfig.orientation;
        }

        if (!this.hasJben_MR2) {
            //this.mScreenCameraLayout.setVisibility(0);
            this.mUIType = 3;
            this.isScreen = true;
            this.mRecordOrientation = this.cameraConfig.orientation;
        }

        this.goPreviewByCameraSizeMode();
        this.changeLayoutWithOrientation(0);
        if (this.editResult) {
            boolean mGoTakePhotoMode = MainActivity.this.getIntent().getBooleanExtra("default_open_photo_mode", false);

            if (mGoTakePhotoMode) {
                this.glListener.thing();
            }
        }

        faceUnityHandler = new com.rd.veuisdk.inttt.doo(MainActivity.this, camare_filter_s, mRecyclerViewFilter, camare_filter_layout, this.enableFace ? var2 : null, SdkEntry.getSdkService().I(), null, fuLayout, fuLayout_parent, filter_parent_layout, new com.rd.veuisdk.inttt.intt() {
            public void This(boolean var1) {
                if (bCameraPrepared && null != mCameraEffectHandler) {
                    if (mCameraEffectHandler.thing()) {
                        mCameraEffectHandler.This(var1);
                    } else {
                        List var2 = RecorderCore.getSupportedColorEffects();
                        mCameraEffectHandler.This(var1, mRecyclerViewFilter, var2, mCurrentEffectIndex);
                    }
                }

            }
        });

        if (this.hasJben_MR2 && this.enableFace) {
            faceUnityHandler.mine();
        }

        if (this.mUIType == 3 || this.mUIType == 1 || this.mUIType == 0) {
            this.onCheckLock(this.mUIType == 1 || this.mUIType == 2);
        }

        com.rd.veuisdk.utils.intt.This(3000, 3);

        ResetCameraCallBacks.setOnResetCameraListener(position -> resetVideo());
    }

    @SuppressLint("InflateParams")
    private void setReadyForCamera() {
        if (!AppRegister.isARMV8()) {

            View view = LayoutInflater.from(MainActivity.this).inflate(R.layout.camera_filter_more_layout, null);
            bottomSheetDialogForCamera = new BottomSheetDialog(MainActivity.this, R.style.BottomSheetDialogForCameraFilterMoreLayout);

            androidx.constraintlayout.widget.ConstraintLayout mBtncloseFilterList = view.findViewById(com.rd.veuisdk.R.id.btncloseFilterList);
            mBtncloseFilterList.setOnClickListener(new OnTapListener() {
                @Override
                public void onTapClick(View v) {
                    onFilterListCtrlClick();
                }
            });

            mRlFilterList = view.findViewById(com.rd.veuisdk.R.id.rlFilterList);
            mRecyclerViewFilter = view.findViewById(com.rd.veuisdk.R.id.recyclerViewFilter);
            camare_filter_s = view.findViewById(R.id.camare_filter_s);
            camare_filter_layout = view.findViewById(R.id.camare_filter_layout);
            fuLayout_parent = view.findViewById(R.id.fuLayout_parent);
            filter_parent_layout = view.findViewById(R.id.filter_parent_layout);
            fuLayout = view.findViewById(R.id.fuLayout);

            bottomSheetDialogForCamera.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public void onShow(DialogInterface dialog) {
                    bShowFitlerListLayout = true;
                }
            });

            bottomSheetDialogForCamera.setOnDismissListener(new DialogInterface.OnDismissListener() {
                @Override
                public void onDismiss(DialogInterface dialog) {
                    bShowFitlerListLayout = false;
                }
            });

            bottomSheetDialogForCamera.setContentView(view);
        }
    }

    private void onFilterListCtrlClick() {
        if (null != faceUnityHandler) {
            faceUnityHandler.This(tempOrientation);
        }

        if (bShowFitlerListLayout) {
            bottomSheetDialogForCamera.dismiss();
        } else {
            bottomSheetDialogForCamera.show();
        }
        onOrientationFilter();
    }

    private void onCheckLock(boolean var1) {
        this.tempVideoOrientaion = 0;
        if (this.mRecordOrientation == 0) {
            this.enableLockScreen = false;
        } else if (this.mRecordOrientation == 1) {
            this.enableLockScreen = true;
            this.onVerOHor(true);
        } else {
            this.enableLockScreen = true;
            this.onVerOHor(var1);
        }

    }

    private void initCameraLayout() {
        if (null != faceUnityHandler) {
            faceUnityHandler.This(true);
        }

        if (null == this.cameraParent) {
            this.cameraParent = findViewById(com.rd.veuisdk.R.id.cameraParentLayout);
            this.cameraPreview = findViewById(com.rd.veuisdk.R.id.cameraPreviewLayout);
            this.mFocusFrameLayout = findViewById(com.rd.veuisdk.R.id.focus_frame_layout);
            this.mFocusFrameLayout.setAspectRatio(1.2000000476837158D);
            this.mSquareTitlebarHeight = this.getResources().getDimensionPixelSize(com.rd.veuisdk.R.dimen.record_titlebar_height);
        }

        android.widget.FrameLayout.LayoutParams var1 = new android.widget.FrameLayout.LayoutParams(-1, -2);
        VirtualVideo.Size var2;
        RecorderConfig var3;
        if (this.isScreen) {
            var2 = com.rd.veuisdk.utils.intt.of(false);
            var3 = (new RecorderConfig()).setVideoSize(var2.getWidth(), var2.getHeight()).setVideoFrameRate(SdkEntry.getSdkService().This().getRecordVideoFrameRate()).setVideoBitrate(com.rd.veuisdk.utils.intt.yet() * 1000).setEnableFront(this.isFrontCamera).setEnableBeautify(this.canBeautiy).setBeauitifyLevel(5).setKeyFrameTime(SdkEntry.getSdkService().This().recordVideoKeyFrameTime).setEnableFrontMirror(this.enableFrontMirror);
            RecorderCore.setEncoderConfig(var3);
            RecorderCore.enableFaceU(this.enableFace);
            var1.setMargins(0, 0, 0, 0);
            this.cameraPreview.setLayoutParams(var1);
            this.cameraPreview.setAspectRatio(0.0D);
        } else {
            var2 = com.rd.veuisdk.utils.intt.of(true);
            var3 = (new RecorderConfig()).setVideoSize(var2.getWidth(), var2.getHeight()).setVideoFrameRate(SdkEntry.getSdkService().This().getRecordVideoFrameRate()).setVideoBitrate(com.rd.veuisdk.utils.intt.yet() * 1000).setEnableFront(this.isFrontCamera).setEnableBeautify(this.canBeautiy).setBeauitifyLevel(5).setEnableFrontMirror(this.enableFrontMirror).setKeyFrameTime(SdkEntry.getSdkService().This().recordVideoKeyFrameTime).setEnableAutoFocus(true).setEnableAutoFocusRecording(false);
            RecorderCore.setEncoderConfig(var3);
            RecorderCore.enableFaceU(this.enableFace);
            var1.setMargins(0, this.mSquareTitlebarHeight, 0, 0);
            this.cameraPreview.setLayoutParams(var1);
            this.cameraPreview.setAspectRatio(1.0D);
        }

        if (!this.bOnPrepred) {
            this.bOnPrepred = true;
            RecorderCore.recycleCameraView();
            RecorderCore.onPrepare(this.cameraParent, this.iListener);
            RecorderCore.setCameraZoomHandler(this.m_hlrCameraZoom);
            RecorderCore.setMute(this.cameraConfig.audioMute);
        }

        if (null != faceUnityHandler) {
            faceUnityHandler.This(false);
        }

    }

    private void onInitializeScreenRecorder() {
        this.switchRecOrPhotoItemLayout();
        this.switchRecOrPhoto();
        if (RecorderCore.isRegistedOsd()) {
            RecorderCore.registerOSD(null);
        }

        this.isScreen = true;
        this.initCameraLayout();
    }

    private void onRegisterOsd() {
        if (RecorderCore.isRegistedOsd()) {
            RecorderCore.registerOSD(null);
        }

        if (this.enableWatermark) {
            this.osd = SdkEntry.This(MainActivity.this, !this.isScreen);
            if (null != this.osd) {
                this.osd.setOSDState(VEOSDBuilder.OSDState.header);
                RecorderCore.registerOSD(this.osd);
            }
        }
    }

    private void setRecordOSDProgress(int var1) {
        if (null != this.osd && var1 >= this.osdHeader && this.osd.mState != VEOSDBuilder.OSDState.end) {
            if (this.osd.mState != VEOSDBuilder.OSDState.recording) {
                this.osd.setOSDState(VEOSDBuilder.OSDState.recording);
            }

            this.osd.recorderTime = var1;
        }
    }

    private void onInitializeSquareRecorder() {
        this.switchRecOrPhotoItemLayout();
        this.switchRecOrPhoto();
        RecorderCore.registerOSD(null);
        this.isScreen = false;
        this.initCameraLayout();
    }

    @SuppressLint("WrongConstant")
    @Override
    public void onRequestPermissionsResult(int var1, String[] var2, int[] var3) {
        switch (var1) {
            case 1:
                for (int var4 = 0; var4 < var2.length; ++var4) {
                    if (var3[var4] != 0) {
                        if (var2[var4].equals("android.permission.CAMERA")) {
                            this.onAutoToast(null, this.getString(com.rd.veuisdk.R.string.permission_camera_error));
                        } else {
                            this.onAutoToast(null, this.getString(com.rd.veuisdk.R.string.permission_audio_error));
                        }

                        //this.finish();
                        return;
                    }
                    this.onInitializeScreenRecorder();
                }
            case AppConfig.request_Permission_camera_camera_and_all:
                if (!AppRegister.isARMV8()) {
                    if (new Permissions().checkCameraAllPermission(MainActivity.this)) {
                        onViewCreated_1();
//                        getFragmentManager().beginTransaction().detach(this).attach(this).commit();
//                    MainActivity.this.getSupportFragmentManager().beginTransaction().detach(this).attach(this).commit();
//                        MainActivity.this.updateConstraintsFromFragment();
                    }

                /*if (var3.length > 0 && var3[0] == PackageManager.PERMISSION_GRANTED) {
                    getFragmentManager().beginTransaction().detach(this).attach(this).commit();
                    MainActivity.this.updateConstraintsFromFragment();
                } else {
                    //Toast.makeText(LoginActivity.this, "The app was not allowed to get your phone state. Hence, it cannot function properly. Please consider granting it this permission", Toast.LENGTH_LONG).show();
                }*/
                } else {
                    onViewCreated_1();
//                    getFragmentManager().beginTransaction().detach(this).attach(this).commit();
                }

            case AppConfig.request_Permission_storage_for_best_wishes:
                List<Fragment> fragments = getSupportFragmentManager().getFragments();
                for (Fragment fragment : fragments) {
                    fragment.onRequestPermissionsResult(var1, var2, var3);
                }
                /*for (fragment in supportFragmentManager.fragments) {
                    fragment.onRequestPermissionsResult(requestCode, permissions, intArrayOf())
                }*/
            default:
                super.onRequestPermissionsResult(var1, var2, var3);
        }
    }


    private void setOrientationIndicator(int var1) {
        /*this.tempOrientation = var1;
        this.tempVideoOrientaion = var1;
        RecorderCore.setOrientation(var1);
        Rotatable[] var2 = new Rotatable[]{this.mSelectMV1, this.mSelectRec1, this.mSelectPhoto1, this.mBtnBeauty,  this.mBtnSwitchCamera, this.mBtnFlashModeCtrl, this.mBtnBottomLeft, this.mBtnCancelRecord, this.mRlFilterList, this.m_btnBottomRight, this.mTimerTv, this.mBtnWating270, this.mBtnBlackScreen270};
        boolean var3 = var1 == 90 || var1 == 270;

        for (int var4 = 0; var4 < var2.length; ++var4) {
            if (var1 != 180 && var2[var4] != null) {
                var2[var4].setOrientation(var1);
            }
        }

        if (this.mLandscapeMode == -1 || this.mLandscapeMode == 1 != var3) {
            this.mLandscapeMode = var3 ? 1 : 0;
        }

        this.changeLayoutWithOrientation(var1);
        if (null != this.faceUnityHandler) {
            this.faceUnityHandler.This(var1);
        }*/
    }

    @SuppressLint("WrongConstant")
    private void changeLayoutWithOrientation(int var1) {
        int var2 = CoreUtils.dip2px(MainActivity.this, 30.0F);
        RelativeLayout.LayoutParams var3;
        RelativeLayout.LayoutParams var4;
        RelativeLayout.LayoutParams var5;
        RelativeLayout.LayoutParams var6;
        if (var1 == 90) {
            var3 = new RelativeLayout.LayoutParams(-2, -2);
            var3.addRule(11);
            var3.addRule(12);
            var3.bottomMargin = var2;
            var3.leftMargin = 0;
            var3.rightMargin = var2;
            var4 = new RelativeLayout.LayoutParams(CoreUtils.dip2px(MainActivity.this, 45.0F), CoreUtils.dip2px(MainActivity.this, 45.0F));
            var4.addRule(9);
            var4.addRule(12);
            var4.leftMargin = CoreUtils.dip2px(MainActivity.this, 72.0F);
            var4.rightMargin = 0;
            var4.bottomMargin = CoreUtils.dip2px(MainActivity.this, 30.0F);
            var5 = new RelativeLayout.LayoutParams(-2, -2);
            var5.addRule(9);
            var5.addRule(12);
            var5.bottomMargin = var2;
            var5.leftMargin = var2;
            var5.rightMargin = 0;
            var6 = new RelativeLayout.LayoutParams(-2, -2);
            var6.addRule(9);
            var6.topMargin = CoreUtils.dip2px(MainActivity.this, 200.0F);
            var6.rightMargin = CoreUtils.dip2px(MainActivity.this, 0.0F);
            this.mTimerTv.setLayoutParams(var6);
        } else {
            RelativeLayout.LayoutParams var7;
            if (var1 == 270) {
                var3 = new RelativeLayout.LayoutParams(-2, -2);
                var3.addRule(9);
                var3.addRule(12);
                var3.bottomMargin = var2;
                var3.leftMargin = var2;
                var3.rightMargin = 0;
                int var8 = CoreUtils.dip2px(MainActivity.this, 45.0F);
                var5 = new RelativeLayout.LayoutParams(var8, var8);
                var5.addRule(11);
                var5.addRule(12);
                var5.leftMargin = 0;
                var5.rightMargin = CoreUtils.dip2px(MainActivity.this, 72.0F);
                var5.bottomMargin = var2;
                var6 = new RelativeLayout.LayoutParams(-2, -2);
                var6.addRule(11);
                var6.addRule(12);
                var6.bottomMargin = var2;
                var6.leftMargin = 0;
                var6.rightMargin = var2;
                var7 = new RelativeLayout.LayoutParams(-2, -2);
                var7.addRule(11);
                var7.topMargin = CoreUtils.dip2px(MainActivity.this, 200.0F);
                var7.rightMargin = CoreUtils.dip2px(MainActivity.this, 0.0F);
                this.mTimerTv.setLayoutParams(var7);
            } else if (var1 == 0) {
                var3 = new RelativeLayout.LayoutParams(-2, -2);
                var3.addRule(9);
                var3.addRule(12);
                var3.bottomMargin = var2;
                var3.leftMargin = var2;
                var3.rightMargin = 0;
                var4 = new RelativeLayout.LayoutParams(-2, -2);
                var4.addRule(11);
                var4.addRule(12);
                var4.bottomMargin = var2;
                var4.leftMargin = 0;
                var4.rightMargin = var2;

                var5 = new RelativeLayout.LayoutParams(-2, -2);
                var5.addRule(11);
                var5.addRule(12);
                var5.bottomMargin = var2;
                var5.leftMargin = 0;
                var5.rightMargin = CoreUtils.dip2px(MainActivity.this, 72.0F);
                var6 = new RelativeLayout.LayoutParams(-2, -2);
                var6.addRule(11);
                var6.addRule(12);
                var6.bottomMargin = var2;
                var6.leftMargin = 0;
                var6.rightMargin = var2;
                var7 = new RelativeLayout.LayoutParams(-2, -2);
                var7.addRule(9);
                var7.leftMargin = CoreUtils.dip2px(MainActivity.this, 8.0F);
                var7.topMargin = CoreUtils.dip2px(MainActivity.this, 12.0F);
                this.mTimerTv.setLayoutParams(var7);
            }
        }
    }

    private void startOpenCamGate() {
        if (!this.bCameraPrepared) {
            if (null != this.mDlgCameraFailed) {
                this.mDlgCameraFailed.dismiss();
                this.mDlgCameraFailed = null;
            }

            Animation var1 = AnimationUtils.loadAnimation(MainActivity.this, com.rd.veuisdk.R.anim.slide_out_to_top);
            var1.setFillAfter(true);
            Animation var2 = AnimationUtils.loadAnimation(MainActivity.this, com.rd.veuisdk.R.anim.slide_down_out);
            var2.setFillAfter(true);
            this.mIvOpenCamAnimTop.startAnimation(var1);
            this.mIvOpenCamAnimBottom.startAnimation(var2);
            this.bCameraPrepared = true;
        }
    }

    private void finishCamGate() {
        int var1 = MainActivity.this.getWindowManager().getDefaultDisplay().getHeight();
        android.view.ViewGroup.LayoutParams var2 = this.mIvOpenCamAnimBottom.getLayoutParams();
        var2.height = var1 / 2 + 100;
        this.mIvOpenCamAnimBottom.setLayoutParams(var2);
        TranslateAnimation var3 = new TranslateAnimation(0.0F, 0.0F, (float) (-var1 / 2), 0.0F);
        var3.setDuration(400L);
        TranslateAnimation var4 = new TranslateAnimation(0.0F, 0.0F, (float) (var1 / 2), 0.0F);
        var4.setDuration(400L);
        var3.setFillAfter(true);
        var4.setFillAfter(true);
        if (this.bCameraPrepared) {
            this.mIvOpenCamAnimTop.startAnimation(var3);
            this.mIvOpenCamAnimBottom.startAnimation(var4);
        }

        this.mIvOpenCamAnimBottom.postDelayed(new Runnable() {
            public void run() {
                //MainActivity.this.finish();
//                overridePendingTransition(0, 0);
            }
        }, 300L);
    }

    private synchronized void startLiveOrRecordStream() {
        MainActivity.this.runOnUiThread(new Runnable() {
            @SuppressLint("WrongConstant")
            public void run() {
                onRegisterOsd();
                mLocalSaveFileNameStr = importt.thisss();
                RecorderCore.setOrientation(tempVideoOrientaion);

                try {
                    RecorderCore.startRecord(mLocalSaveFileNameStr);
                } catch (Exception var2) {
                    var2.printStackTrace();
                }
            }
        });
    }

    synchronized int pauseLiveRecordStream() {
        this.mIsRecording = false;
        return RecorderCore.onPauseRecord();
    }

    synchronized int continueRecordStream() {
        return RecorderCore.onContinueRecord();
    }

    private void gotoEdit() {
        String var1;
        if (this.curPosition == 1) {
            if (!this.bSelectPhoto && this.isInMin()) {
                var1 = this.getString(com.rd.veuisdk.R.string.camera_min_limit_text, String.valueOf(this.mVideoMinTime / 1000));
                this.onAutoToast("", var1);
                return;
            }
        } else if (this.curPosition == 0 && this.isInMin()) {
            var1 = this.getString(com.rd.veuisdk.R.string.camera_min_limit_text, String.valueOf(this.mMVMinTime / 1000));
            this.onAutoToast("", var1);
            return;
        }

        if ((this.curPosition == 1 || this.curPosition == 0) && this.curTotal < 800) {
            var1 = this.getString(com.rd.veuisdk.R.string.camera_min_limit_text, String.valueOf(0.8D));
            this.onAutoToast("", var1);
        } else {
            if (this.enableWatermark) {
                if (this.startTrailer) {
                    this.saveMedia();
                } else {
                    this.startTrailer = true;
                    if (this.trailerTime > 0 || this.osdEnd > 0) {
                        if (null != this.osd) {
                            this.osd.setOSDState(VEOSDBuilder.OSDState.end);
                        }

                        returnn.This(MainActivity.this, null);
                        this.mLocalSaveFileNameStr = importt.thisss();
                        RecorderCore.setOrientation(this.tempVideoOrientaion);

                        try {
                            RecorderCore.startRecord(this.mLocalSaveFileNameStr);
                        } catch (Exception var2) {
                            var2.printStackTrace();
                        }

                        return;
                    }
                }
            } else {
                this.saveMedia();
            }

        }
    }

    private void gotoEdit(MediaObject var1) {
        Iterator var2 = this.mRecordVideoList.iterator();

        while (var2.hasNext()) {
            MediaObject var3 = (MediaObject) var2.next();
            if (!var3.equals(var1)) {
                switchh.This(var3.getMediaPath());
            }
        }

        ArrayList var4 = new ArrayList();
        var4.add(var1);
        SdkEntry.This(MainActivity.this, var4, MainActivity.this.getIntent());
        //this.finish();
    }

    private void doSaveAndGoEdit() {
        if (this.mRecordVideoList.size() == 1) {
            this.gotoEdit(this.mRecordVideoList.get(0));
        } else {
            this.mLocalSaveFileNameStr = importt.thisss();
            this.fastSave(new doo() {
                public void This(int var1) {
                    returnn.This();
                    onCheckRDEncypt(mLocalSaveFileNameStr);
                    if (var1 >= VirtualVideo.RESULT_SUCCESS) {
                        try {
                            gotoEdit(VirtualVideo.createScene().addMedia(mLocalSaveFileNameStr));
                        } catch (InvalidArgumentException var3) {
                            var3.printStackTrace();
                        }
                    } else {
                        gotoEdit(mRecordVideoList.get(0));
                    }

                }
            });
        }
    }

    private void saveMediaGoEdit() {
        if (this.mRecordVideoList.size() > 0) {
            this.doSaveAndGoEdit();
        } else if (!this.mUseMultiShoot) {
            Intent var1 = new Intent();
            var1.putExtra("intent_key_picture_path", this.mLocalSavePicNameStr);
            MainActivity.this.setResult(-1, var1);
            //this.finish();
        } else {
            //this.onBackPressed();
        }

    }

    private void saveMediaMultiShoot() {
        if (this.mRecordVideoList.size() == 1) {
            this.mLocalSaveFileNameStr = this.mRecordVideoList.get(0).getMediaPath();
            if (!TextUtils.isEmpty(this.mLocalSaveFileNameStr)) {
                try {
                    this.onCheckRDEncypt(this.mLocalSaveFileNameStr);
                    this.doSaveAlbum(this.mLocalSaveFileNameStr);
                    this.onAutoToast("", this.getString(com.rd.veuisdk.R.string.video_save_success));
                } catch (Exception var2) {
                }
            } else {
                this.onAutoToast("", this.getString(com.rd.veuisdk.R.string.video_save_failed));
            }

            this.resetVideo();
        } else if (this.mRecordVideoList.size() > 1) {
            this.onMultiShootVideoSave();
        }

    }

    private void saveMedia() {
        if (this.gotoEdit) {
            this.saveMediaGoEdit();
        } else if (this.mUseMultiShoot) {
            this.saveMediaMultiShoot();
        } else if (this.mRecordVideoList.size() == 1) {
            this.onSingleVideoSavedEndGoResultSize1();
        } else if (this.mRecordVideoList.size() > 1) {
            this.onSingleVideoSavedEndGoResultMore();
        } else {
            this.onSingleVideoSavedEndGoResultSize0();
        }
    }

    private void onMultiShootVideoSave() {
        this.mLocalSaveFileNameStr = importt.thisss();
        this.fastSave(new doo() {
            public void This(int var1) {
                returnn.This();
                onCheckRDEncypt(mLocalSaveFileNameStr);
                Iterator var2;
                MediaObject var3;
                if (var1 >= VirtualVideo.RESULT_SUCCESS) {
                    var2 = mRecordVideoList.iterator();

                    while (var2.hasNext()) {
                        var3 = (MediaObject) var2.next();
                        switchh.This(var3.getMediaPath());
                    }

                    doSaveAlbum(mLocalSaveFileNameStr);
                    if (!TextUtils.isEmpty(mLocalSaveFileNameStr)) {
                        doSaveAlbum(mLocalSaveFileNameStr);
                        onAutoToast("", getString(com.rd.veuisdk.R.string.video_save_success));
                    } else {
                        onAutoToast("", getString(com.rd.veuisdk.R.string.video_save_failed));
                    }
                } else {
                    var2 = mRecordVideoList.iterator();

                    while (var2.hasNext()) {
                        var3 = (MediaObject) var2.next();
                        if (!var3.equals(mRecordVideoList.get(0))) {
                            switchh.This(var3.getMediaPath());
                        }
                    }
                }

                resetVideo();
            }
        });
    }

    private void onSingleVideoSavedEndGoResultSize1() {
        this.finishCamGate();
        this.mLocalSaveFileNameStr = this.mRecordVideoList.get(0).getMediaPath();
        if (!TextUtils.isEmpty(this.mLocalSaveFileNameStr)) {
            this.onSaveSuccessed();
        }
    }

    private void onSingleVideoSavedEndGoResultMore() {
        this.mLocalSaveFileNameStr = importt.thisss();
        this.fastSave(new doo() {
            public void This(int var1) {
                returnn.This();
                onCheckRDEncypt(mLocalSaveFileNameStr);
                if (var1 >= VirtualVideo.RESULT_SUCCESS) {
                    MainActivity.this.runOnUiThread(new Runnable() {
                        public void run() {
                            finishCamGate();
                            Iterator var1 = mRecordVideoList.iterator();

                            while (var1.hasNext()) {
                                MediaObject var2 = (MediaObject) var1.next();
                                switchh.This(var2.getMediaPath());
                            }

                            if (!TextUtils.isEmpty(mLocalSaveFileNameStr)) {
                                onSaveSuccessed();
                            }

                        }
                    });
                } else {
                    Iterator var2 = mRecordVideoList.iterator();

                    while (var2.hasNext()) {
                        MediaObject var3 = (MediaObject) var2.next();
                        if (!var3.equals(mRecordVideoList.get(0))) {
                            switchh.This(var3.getMediaPath());
                        }
                    }

                    onSingleVideoSavedEndGoResultSizeBiggerFailed();
                }

            }
        });
    }

    private void onSaveSuccessed() {
        if (this.editResult) {
            this.goToEditResult();
        } else if (!this.mUseMultiShoot) {
            Intent var1 = new Intent();
            var1.putExtra("intent_key_picture_path", this.mLocalSavePicNameStr);
            var1.putExtra("intent_key_video_path", this.mLocalSaveFileNameStr);
            this.backUseMvEdit(var1);
            this.backBeauty(var1);
            if (this.mIsSaveToAlbum) {
                this.doSaveAlbum(this.mLocalSaveFileNameStr);
            }

            openEditVideoActivity(var1);

            //this.onActivityResult1(MainActivity.this, -1, var1);
            ////this.finish();
        } else {
            SdkEntryHandler.This().This(MainActivity.this, this.mLocalSaveFileNameStr);
        }
    }

    private void openEditVideoActivity(Intent data) {
        FaceuInfo info = data.getParcelableExtra(SdkEntry.INTENT_KEY_FACEU);

        ArrayList<String> arrMediaListPath = new ArrayList<String>();
        String videoPath = data.getStringExtra(SdkEntry.INTENT_KEY_VIDEO_PATH);
        String picPath = data
                .getStringExtra(SdkEntry.INTENT_KEY_PICTURE_PATH);
        arrMediaListPath.add(videoPath);
        arrMediaListPath.add(picPath);
        String logInfo = String.format("Video path：%s,Picture path：%s", videoPath, picPath);

        try {
            editMedia(MainActivity.this, arrMediaListPath, 102);

        } catch (InvalidArgumentException e) {
            e.printStackTrace();
        }
    }

    public void onActivityResult1(Context context, int resultCode, Intent data) {
        FaceuInfo info = data.getParcelableExtra(SdkEntry.INTENT_KEY_FACEU);

        ArrayList<String> arrMediaListPath = new ArrayList<String>();
        String videoPath = data.getStringExtra(SdkEntry.INTENT_KEY_VIDEO_PATH);
        String picPath = data.getStringExtra(SdkEntry.INTENT_KEY_PICTURE_PATH);
        arrMediaListPath.add(videoPath);
        arrMediaListPath.add(picPath);
        String logInfo = String.format("Video path：%s,Picture path：%s", videoPath, picPath);

        try {
            editMedia(context, arrMediaListPath, 102);
        } catch (InvalidArgumentException e) {
            e.printStackTrace();
        }
    }

    private void goToEditResult() {
        Intent var1 = new Intent();
        if (this.bSelectPhoto) {
            var1.putExtra("intent_key_picture_path", this.mLocalSavePicNameStr);
        } else {
            var1.putExtra("intent_key_video_path", this.mLocalSaveFileNameStr);
        }

        this.backBeauty(var1);
        this.backUseMvEdit(var1);
        MainActivity.this.setResult(-1, var1);
        //this.finish();
    }

    private void onSingleVideoSavedEndGoResultSizeBiggerFailed() {
        if (this.editResult) {
            this.goToEditResult();
        } else if (!this.mUseMultiShoot) {
            Intent var1 = new Intent();
            var1.putExtra("intent_key_picture_path", this.mLocalSavePicNameStr);
            var1.putExtra("intent_key_video_path", this.mRecordVideoList.get(0).getMediaPath());
            this.backUseMvEdit(var1);
            this.backBeauty(var1);
//            MainActivity.this.setResult(-1, var1);

            openEditVideoActivity(var1);

            Log.d("Hidddenne", "onSingleVideoSavedEndGoResultSizeBiggerFailed a  a ");
            //this.finish();
        } else {
            //this.onBackPressed();
        }

    }

    private void onSingleVideoSavedEndGoResultSize0() {
        if (this.editResult) {
            this.goToEditResult();
        } else if (!this.mUseMultiShoot) {
            Intent var1 = new Intent();
            var1.putExtra("intent_key_picture_path", this.mLocalSavePicNameStr);
            this.backBeauty(var1);
            MainActivity.this.setResult(-1, var1);
            //this.finish();
        } else {
            //this.onBackPressed();
        }

    }

    @SuppressLint("WrongConstant")
    private void addView_Red() {
        ImageView var1 = new ImageView(MainActivity.this);
        var1.setBackgroundColor(this.getResources().getColor(com.rd.veuisdk.R.color.linear_seekbar_color));
        android.widget.LinearLayout.LayoutParams var2 = new android.widget.LinearLayout.LayoutParams(CoreUtils.dip2px(MainActivity.this, 1.0F), -1);
        var1.setLayoutParams(var2);
    }

    @SuppressLint("WrongConstant")
    private void addView_black() {
        ImageView var1 = new ImageView(MainActivity.this);
        var1.setBackgroundColor(-16777216);
        android.widget.LinearLayout.LayoutParams var2 = new android.widget.LinearLayout.LayoutParams(CoreUtils.dip2px(MainActivity.this, 1.0F), -1);
        var1.setLayoutParams(var2);
    }

    private void onCheckRDEncypt(String var1) {
        if (this.isEncryption && !TextUtils.isEmpty(var1)) {
            File var2 = new File(var1);
            if (var2.exists() && var2.length() > 0L && RecorderCore.apiIsRDEncyptVideo(var1) <= 0) {
                RecorderCore.apiRDVideoEncypt(var1);
            }
        }

    }

    synchronized void stopLiveOrRecordStream(boolean var1) {
        if (null != this.istopImp) {
            this.mHandler.removeCallbacks(this.istopImp);
        }

        this.istopImp = new intt(var1);
        this.mHandler.post(this.istopImp);
    }

    private synchronized void setLiveStreamStatus(final Boolean var1) {
        MainActivity.this.runOnUiThread(new Runnable() {
            @SuppressLint({"WrongConstant", "SetTextI18n"})
            public void run() {
                mIsRecording = var1;
                if (!startTrailer) {
                    if (mIsRecording) {
                        if (SdkEntry.getSdkService().This().enablePlayMusic && !mAudioPlayer.isPlaying() && mAudioMusic != null) {
                            RecorderCore.enableMixAudio(true);
                            if (isPause) {
                                mAudioPlayer.start();
                                isPause = false;
                            } else {
                                mAudioPlayer.seekTo(mAudioMusic.of());
                                mAudioPlayer.start();
                            }
                        }
                    } else if (SdkEntry.getSdkService().This().enablePlayMusic && mAudioPlayer.isPlaying()) {
                        mAudioPlayer.pause();
                        isPause = true;
                    }

                    List var1x;
                    if (mIsRecording) {
                        buttonState = 1;
                        m_btnBottomRight.setBackgroundResource(R.drawable.camera_sure_button);
                        m_txtBottomRight.setText("");
                        mBtnBottomLeftDelete.setVisibility(ImageView.GONE);
                        /*mBtnBottomLeft.setBackgroundResource(R.drawable.camera_face_button);
                        mTxtBottomLeft.setText("Effects");*/
                        onRecordingVideo(true);
                    } else {
                        buttonState = 2;
                        m_btnBottomRight.setBackgroundResource(R.drawable.camera_sure_button);
                        m_txtBottomRight.setText("");
                        mBtnBottomLeftDelete.setVisibility(ImageView.VISIBLE);
                        mBtnBottomLeftDelete.setBackgroundResource(R.drawable.ic_backspace_white);
//                        mTxtBottomLeft.setText("");
                        onRecordingVideo(true);
                    }

                    m_btnBottomRight.setVisibility(0);
                    if (mIsRecording) {
                        mBtnRecord.setBackgroundResource(R.drawable.btn_record_n);
                    } else {
                        mBtnRecord.setBackgroundResource(R.drawable.btn_shutter_stop_record);
                    }

                    mBtnRecord.setEnabled(true);
                    mBtnBottomLeft.setEnabled(true);
                    /*if (mIsRecording) {
                        var1x = RecorderCore.getSupportedColorEffects();
                        mBtnBottomLeft.setEnabled(mUseMediaRecorder && var1x != null && var1x.size() >= 2);
                        if (!mBtnBottomLeft.isEnabled()) {
                            MainActivity.this.onFilterListCtrlClick();
                        }
                    } else {
                        mBtnBottomLeft.setEnabled(true);
                    }*/

                    checkFlashMode();
                    InitBtnBlack();
                    InitBtnShootingRatio();
                }
            }
        });
    }

    private void onRecordingVideo(boolean isRecording) {
        if (mIsRecording) {
            tabLayout.startShooting();
            mBtnCancelRecord.setVisibility(ImageView.VISIBLE);
//            MainActivity.this.DeactivateAllBottomNavigationItems();
        } else {
            tabLayout.endShooting();
            mBtnCancelRecord.setVisibility(ImageView.GONE);
//            MainActivity.this.ActivateAllBottomNavigationItems();
        }
    }

    private void checkFlashMode() {
        if (!RecorderCore.isFaceFront()) {
            this.isFrontCamera = false;
            this.mBtnFlashModeCtrl.setSelected(RecorderCore.getFlashMode());
            this.mBtnFlashModeCtrl.setEnabled(true);
            this.mBtnFlashModeCtrl.setImageResource(com.rd.veuisdk.R.drawable.camera_flash_status);
        } else {
            this.isFrontCamera = true;
            this.mBtnFlashModeCtrl.setEnabled(false);
            this.mBtnFlashModeCtrl.setImageResource(com.rd.veuisdk.R.drawable.camare_flare_un);
        }
    }

    private void initCameraFilterListItems() {
        if (null == mCameraEffectHandler) {
            mCameraEffectHandler = new com.rd.veuisdk.doo(MainActivity.this, this.cameraConfig.fitlerUrl, new com.rd.veuisdk.doo.dooo() {
                public void This(int var1, boolean var2) {
                    mCurrentEffectIndex = var1;
                    onCheckEffect();
                }
            });
        }

        if (mCameraEffectHandler.thing()) {
            mCameraEffectHandler.This(faceUnityHandler.This(), mRecyclerViewFilter, null, this.mCurrentEffectIndex);
        } else {
            List var1 = RecorderCore.getSupportedColorEffects();
            mCameraEffectHandler.This(faceUnityHandler.This(), mRecyclerViewFilter, var1, this.mCurrentEffectIndex);
        }
    }

    private void onCheckEffect() {
        if (null != mCameraEffectHandler) {
            String var1 = mCameraEffectHandler.This(this.mCurrentEffectIndex);
            if (var1.startsWith("/")) {
                RecorderCore.setLookFilter(var1);
            } else {
                RecorderCore.setColorEffect(var1);
            }
        }

    }

    @SuppressLint("WrongConstant")
    private void onRecordButtonClick() {
        mBtnRecord.setEnabled(false);
        if (!bytee.thing(publicc.This())) {
            this.onAutoToast("", this.getString(com.rd.veuisdk.R.string.sd_not_enough_record));
        } else {
            ThreadPoolUtils.execute(new ThreadPoolUtils.ThreadPoolRunnable() {
                public void onBackground() {
                    synchronized (this) {
                        if (!mIsRecording) {
                            startLiveOrRecordStream();
                        } else {
                            stopLiveOrRecordStream(false);
                        }
                    }
                }
            });
        }
    }

    private void onSwitchCameraButtonClick() {
        if (null != faceUnityHandler) {
            faceUnityHandler.of();
        }

        RecorderCore.switchCamera();
        if (null != faceUnityHandler) {
            faceUnityHandler.darkness();
        }

        this.checkFlashMode();
    }

    @SuppressLint("WrongConstant")
    private void onFlashModeClick() {
        boolean var1 = RecorderCore.getFlashMode();
        if (RecorderCore.setFlashMode(!var1)) {
            this.mBtnFlashModeCtrl.setSelected(!var1);
        }
    }

    private void onConfigClick() {
        this.startActivityForResult(new Intent(MainActivity.this, RecorderConfigActivity.class), 265);
    }

    private void goPreviewByCameraSizeMode() {
        this.mTotalWidth = 0;
        this.totalTime = 0;
        this.even = 0;
        this.mRecordVideoList.clear();
        this.mIsRecording = false;
        this.canBeautiy = RecorderCore.isBeautifyEnabled();
        if (null != faceUnityHandler && this.hasJben_MR2 && this.enableFace) {
            faceUnityHandler.thing(true);
            this.canBeautiy = false;
        }

        if (Build.VERSION.SDK_INT >= 23) {
            int var1 = MainActivity.this.checkSelfPermission("android.permission.RECORD_AUDIO");
            ArrayList var2 = new ArrayList();
            if (var1 != 0) {
                var2.add("android.permission.RECORD_AUDIO");
            }

            var1 = MainActivity.this.checkSelfPermission("android.permission.CAMERA");
            if (var1 != 0) {
                var2.add("android.permission.CAMERA");
            }

            if (!var2.isEmpty()) {
                this.requestPermissions((String[]) var2.toArray(new String[var2.size()]), 1);
            } else if (!this.isScreen) {
                this.onInitializeSquareRecorder();
            } else {
                this.onInitializeScreenRecorder();
            }
        } else if (!this.isScreen) {
            this.onInitializeSquareRecorder();
        } else {
            this.onInitializeScreenRecorder();
        }

    }

    @SuppressLint("WrongConstant")
    protected void onChangeCameraSizeModeClick() {
        if (this.mScreenCameraLayout.getVisibility() == 0) {
            this.mScreenCameraLayout.setVisibility(4);
            this.isScreen = false;
            mOrientationCompensation = 0;
            this.onCheckLock(true);
        }
        this.goPreviewByCameraSizeMode();
    }

    private void onVerOHor(boolean var1) {
        this.setOrientationIndicator(var1 ? 0 : 270);
        onOrientationFilter();
    }

    private void ctlTimerCounter(final Boolean var1) {
        MainActivity.this.runOnUiThread(new Runnable() {
            @SuppressLint("WrongConstant")
            public void run() {
                if (!var1) {
                    tvTimer.setVisibility(4);
                } else {
                    tvTimer.setVisibility(0);
                }
            }
        });
    }

    @SuppressLint("WrongConstant")
    private void onQualityOrBlackScreen() {
        if (this.mIsRecording) {
            this.mLayoutBlackScreen.setVisibility(0);
            if (CoreUtils.hasIceCreamSandwich()) {
                switchh.This(MainActivity.this).setSystemUiVisibility(2);
            }

            this.onAutoToast(null, this.getString(com.rd.veuisdk.R.string.exit_black_screen));
        }

    }

    private void onCloseOrPauseRecordClick() {
        if (this.mIsRecording) {
            String var1;
            if (this.curPosition == 1) {
                if (!this.bSelectPhoto && this.isInMin()) {
                    var1 = this.getString(com.rd.veuisdk.R.string.camera_min_limit_text, String.valueOf(this.mVideoMinTime / 1000));
                    this.onAutoToast("", var1);
                    return;
                }
            } else if (this.curPosition == 0 && this.isInMin()) {
                var1 = this.getString(com.rd.veuisdk.R.string.camera_min_limit_text, String.valueOf(this.mMVMinTime / 1000));
                this.onAutoToast("", var1);
                return;
            }

            this.stopLiveOrRecordStream(true);
        } else {
            this.gotoEdit();
        }

    }

    private boolean isInMin() {
        if (this.curPosition == 1) {
            if (this.mVideoMinTime == 0) {
                return false;
            } else if (this.mVideoMaxTime > 0 && Math.abs(this.mVideoMinTime - this.mVideoMaxTime) < 800) {
                return this.curTotal < this.mVideoMinTime - 500;
            } else {
                return this.curTotal < this.mVideoMinTime;
            }
        } else if (this.curPosition == 0) {
            if (this.mMVMinTime == 0) {
                return false;
            } else if (this.mMVMaxTime > 0 && Math.abs(this.mMVMinTime - this.mMVMaxTime) < 800) {
                return this.curTotal < this.mMVMinTime - 500;
            } else {
                return this.curTotal < this.mMVMinTime;
            }
        } else {
            return false;
        }
    }

    /*public void finish() {
        RecorderCore.unRegisterReceiver();
        if (this.finishWithoutGate) {
            super.finish();
        } else {
            this.finishCamGate();
        }
    }*/

    @SuppressLint("SetTextI18n")
    private void initScreenDuration(String var1) {
//        tvTimer.setVisibility(TextView.VISIBLE);
        int var2 = this.mRecordVideoList.size();
        if (var2 > 0) {
            this.tvTimer.setText(var1 + "  " + var2);
        } else {
            this.tvTimer.setText(var1);
        }

    }

    private void deleteVideo() {
        int var1 = 0;
        if (this.curPosition == 0) {
            var1 = this.mMVMaxTime;
        } else if (this.curPosition == 1) {
            var1 = this.mVideoMaxTime;
        }

        MediaObject var2;
        int var3;
        int var4;
        int var5;
        if (!this.isScreen) {
            if (var1 != 0 && this.even % 2 != 0) {
            } else {
                if (this.mRecordVideoList.size() > 0) {
                    var2 = this.mRecordVideoList.remove(this.mRecordVideoList.size() - 1);
                    this.totalTime -= switchh.This(var2.getDuration());
                    importt.This(var2.getMediaPath());
                }

                var5 = 0;

                this.mTotalWidth = var5;
            }

            ++this.even;
        } else {
            if (var1 != 0 && this.even % 2 != 0) {
            } else {
                if (this.mRecordVideoList.size() > 0) {
                    var2 = this.mRecordVideoList.remove(this.mRecordVideoList.size() - 1);
                    this.totalTime -= switchh.This(var2.getDuration());
                    if (var1 != 0) {
                        this.initScreenDuration(switchh.This((long) this.totalTime, false, true));
                    } else {
                        this.initScreenDuration(switchh.This((long) this.totalTime, true, false));
                    }

                    importt.This(var2.getMediaPath());
                }

                var5 = 0;

                this.mTotalWidth = var5;
                this.m_btnBottomRight.postDelayed(new Runnable() {
                    @SuppressLint({"WrongConstant", "SetTextI18n"})
                    public void run() {
                        if (mRecordVideoList.size() > 0) {
                            buttonState = 2;
                            m_btnBottomRight.setBackgroundResource(R.drawable.camera_sure_button);
                            m_txtBottomRight.setText("");
                            mBtnBottomLeftDelete.setVisibility(ImageView.VISIBLE);
                            mBtnBottomLeftDelete.setBackgroundResource(R.drawable.ic_backspace_white);
//                            mTxtBottomLeft.setText("");
                            onRecordingVideo(true);
                        } else {
                            if (hideAlbum) {
                                m_btnBottomRight.setVisibility(8);
                            }

                            m_btnBottomRight.setBackgroundResource(R.drawable.camera_album_button);
                            m_txtBottomRight.setText("Upload");
                            mBtnBottomLeftDelete.setVisibility(ImageView.GONE);
                            /*mBtnBottomLeft.setBackgroundResource(R.drawable.camera_face_button);
                            mTxtBottomLeft.setText("Effects");*/
                            buttonState = 0;
                            onRecordingVideo(false);
                        }

                    }
                }, 100L);
            }

            ++this.even;
        }

        this.InitBtnShootingRatio();
    }

    @SuppressLint("WrongConstant")
    private void resetVideo1() {
        if (mIsRecording) {
            stopLiveOrRecordStream(false);

        } else {
            mBtnRecord.postDelayed(new Runnable() {
                @Override
                public void run() {
                    resetVideo();
                }
            }, 100);
        }
    }

    @SuppressLint("WrongConstant")
    private void resetVideo() {
        this.mLocalSaveFileNameStr = "";
        this.mRecordVideoList.clear();
        this.totalTime = 0;
        this.tvTimer.setVisibility(8);
        this.tvTimer.setText(switchh.This((long) this.totalTime, false, true));
        this.mTotalWidth = 0;
        this.m_btnBottomRight.postDelayed(new Runnable() {
            @SuppressLint({"WrongConstant", "SetTextI18n"})
            public void run() {
                if (mRecordVideoList.size() > 0) {
                    buttonState = 2;
                    m_btnBottomRight.setBackgroundResource(com.rd.veuisdk.R.drawable.camera_sure_button);
                    m_txtBottomRight.setText("");
                    mBtnBottomLeftDelete.setVisibility(ImageView.VISIBLE);
                    mBtnBottomLeftDelete.setBackgroundResource(com.rd.veuisdk.R.drawable.ic_backspace_white);
//                    mTxtBottomLeft.setText("");
                    onRecordingVideo(true);
                } else {
                    if (hideAlbum) {
                        m_btnBottomRight.setVisibility(8);
                    }

                    m_btnBottomRight.setBackgroundResource(com.rd.veuisdk.R.drawable.camera_album_button);
                    m_txtBottomRight.setText("Upload");
                    mBtnBottomLeftDelete.setVisibility(ImageView.GONE);
                    /*mBtnBottomLeft.setBackgroundResource(drawable.camera_face_button);
                    mTxtBottomLeft.setText("Effects");*/
                    buttonState = 0;
                    onRecordingVideo(false);
                }
            }
        }, 100L);

        this.InitBtnShootingRatio();
    }

    private void insertPicToGallery(String var1) {
        Bitmap var2 = BitmapFactory.decodeFile(var1);
        ContentValues var3 = new ContentValues();
        File var4 = new File(var1);
        var3.put("title", "title");
        var3.put("_display_name", var4.getName());
        var3.put("datetaken", System.currentTimeMillis());
        var3.put("mime_type", "image/jpeg");
        var3.put("orientation", 0);
        var3.put("_data", var1);
        var3.put("width", var2.getWidth());
        var3.put("height", var2.getHeight());

        try {
            Uri var5 = MainActivity.this.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, var3);
            if (var5 != null) {
                MainActivity.this.sendBroadcast(new Intent("com.android.camera.NEW_PICTURE", var5));
            }
            this.onAutoToast("", this.getString(com.rd.veuisdk.R.string.photo_save_success));
        } catch (Exception var6) {
            this.onAutoToast("", this.getString(com.rd.veuisdk.R.string.photo_save_fail));
        }
    }

    private void shootSound() {
        try {
            MediaPlayer var1 = null;
            @SuppressLint("WrongConstant") AudioManager var2 = (AudioManager) MainActivity.this.getSystemService("audio");
            int var3 = var2.getStreamVolume(5);
            if (var3 != 0) {
                if (var1 == null) {
                    var1 = MediaPlayer.create(MainActivity.this, Uri.parse("file:///system/media/audio/ui/camera_click.ogg"));
                }

                if (var1 != null) {
                    var1.start();
                }
            }
        } catch (Exception var4) {
        }

    }

    private long thing;

    public void startShooting() {
        if (!bSelectPhoto && SystemClock.uptimeMillis() - this.thing >= 1000L && mTotalWidth < m_DisplayWidth) {
            this.thing = SystemClock.uptimeMillis();
            even = 1;
            onRecordButtonClick();
        }
    }

    @SuppressLint({"ClickableViewAccessibility", "WrongConstant"})
    private void initLayouts() {
        String var1 = this.getString(com.rd.veuisdk.R.string.m_short_mv_no_line, this.mMVMaxTime / 1000);
        this.mIvOpenCamAnimTop = findViewById(com.rd.veuisdk.R.id.ivOpenCamAnimTop);
        this.mIvOpenCamAnimBottom = findViewById(com.rd.veuisdk.R.id.ivOpenCamAnimBottom);
        mBtnRecord = findViewById(com.rd.veuisdk.R.id.btnRecord);
        mBtnRecord.setOnTouchListener(new View.OnTouchListener() {
            private long thing;

            public boolean onTouch(View var1, MotionEvent var2) {
                switch (var2.getAction()) {
                    case 0:
                        mBtnRecord.startAnimation(AnimationUtils.loadAnimation(MainActivity.this, R.anim.anim_for_all_click));


                        break;
                    case 1:
                        mBtnRecord.startAnimation(AnimationUtils.loadAnimation(MainActivity.this, R.anim.anim_for_all_click));

                        if (bSelectPhoto) {
                            VirtualVideo.Size var3 = com.rd.veuisdk.utils.intt.of(false);
                            if (null != var3) {
                                RecorderCore.screenshot(true, importt.This(importt.thing(), "PIC", "jpg"), var3.width, var3.height, 100);
                            }
                        } else if (mIsRecording) {
                            stopLiveOrRecordStream(false);
                        }
                }

                return false;
            }
        });

        this.mBtnFlashModeCtrl = findViewById(com.rd.veuisdk.R.id.btnFlashModeCtrl);
        this.mBtnFlashModeCtrl.setOnClickListener(new View.OnClickListener() {
            public void onClick(View var1) {
                onFlashModeClick();
            }
        });

        this.mBtnConfig = findViewById(com.rd.veuisdk.R.id.btnConfig);
        this.mBtnConfig.setOnClickListener(new View.OnClickListener() {
            public void onClick(View var1) {
                onConfigClick();
            }
        });

        this.mRlFilterList = findViewById(com.rd.veuisdk.R.id.rlFilterList);

        this.mllAddMusic = findViewById(com.rd.veuisdk.R.id.llAddMusic);
        this.mTvMusicNameScreen = findViewById(com.rd.veuisdk.R.id.edit_text_music_name);
        this.mBtnDelMusic = findViewById(com.rd.veuisdk.R.id.btn_edit_text_music_del);
        this.mBtnDelMusic.setOnClickListener(new View.OnClickListener() {
            public void onClick(View var1) {
                deleteSelectMusic();
            }
        });

        this.mBtnAddMusic = findViewById(com.rd.veuisdk.R.id.btnAddMusic);
        this.mBtnAddMusic.setOnClickListener(new View.OnClickListener() {
            public void onClick(View var1) {
//                onMusicYUN();
                MainCameraSelectMusicFragment addPhotoBottomDialogFragment = MainCameraSelectMusicFragment.newInstance(MainActivity.this, 100);
                addPhotoBottomDialogFragment.show(MainActivity.this.getSupportFragmentManager(), "111");
            }
        });

        this.initPlayer();
        this.mllAddMusic.setVisibility(8);
        this.mBtnAddMusic.setVisibility(0);
        this.mTimerTv = findViewById(com.rd.veuisdk.R.id.rrltvTimer);
        this.mBtnSwitchCamera = findViewById(com.rd.veuisdk.R.id.btnSwitchCamera5);
        this.mBtnSwitchCamera.setOnClickListener(new View.OnClickListener() {
            public void onClick(View var1) {
                onSwitchCameraButtonClick();
            }
        });

        mBtnBottomLeftDelete = findViewById(R.id.btnBottomLeftDelete);
        mBtnBottomLeftDelete.setVisibility(ImageView.GONE);
        mBtnBottomLeftDelete.setOnClickListener(new OnTapListener() {
            @Override
            public void onTapClick(View v) {
                if (buttonState == 2) {

                    returnn.This(MainActivity.this, "", "Delete last video clip?                   ", "Cancel", new android.content.DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface var1, int var2) {
                            var1.dismiss();
                        }
                    }, "Delete", new android.content.DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface var1, int var2) {
                            deleteVideo();
                            var1.dismiss();
                        }
                    });

                    /*AlertDialog alertDialog = new AlertDialog.Builder(MainActivity.this, R.style.AlertDialogCustom).create();
                    alertDialog.setTitle("Delete last video clip?");
                    alertDialog.setButton(AlertDialog.BUTTON_POSITIVE, "Delete",
                            new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog, int which) {
                                    deleteVideo();
                                }
                            });
                    alertDialog.setButton(AlertDialog.BUTTON_NEGATIVE, "Cancel",
                            new DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface dialog, int which) {
                                    dialog.dismiss();
                                }
                            });
                    alertDialog.show();*/
                }
            }
        });

        mBtnBottomLeft = findViewById(R.id.btnBottomLeft);
        this.mTxtBottomLeft = findViewById(com.rd.veuisdk.R.id.txtBottomLeft);
//        this.mBtnBottomLeft.setRepeatClickIntervalTime(30);
        mBtnBottomLeft.setOnClickListener(new View.OnClickListener() {
            public void onClick(View var1) {
                if (buttonState == 0) {
                    onFilterListCtrlClick();
                } else if (buttonState == 1) {
                    onFilterListCtrlClick();
                } else {
                    onFilterListCtrlClick();
                }
            }
        });

        this.mLayoutBlackScreen = findViewById(com.rd.veuisdk.R.id.flBlackScreen);
        this.mGdBlackScreen = new GestureDetector(MainActivity.this, new GestureDetector.SimpleOnGestureListener() {
            public boolean onDoubleTap(MotionEvent var1) {
                mLayoutBlackScreen.setVisibility(8);
                return true;
            }
        });

        this.mLayoutBlackScreen.setOnTouchListener(new View.OnTouchListener() {
            public boolean onTouch(View var1, MotionEvent var2) {
                return mGdBlackScreen.onTouchEvent(var2);
            }
        });

        this.tvTimer = findViewById(com.rd.veuisdk.R.id.tvTimer);
        if (!switchh.thing()) {
            this.mUseMediaRecorder = true;
            switchh.This(false);
        } else {
            switchh.This(true);
        }

        this.mBtnBeauty = findViewById(com.rd.veuisdk.R.id.btnbeauty);
        this.mBtnBeauty.setOnClickListener(new View.OnClickListener() {
            public void onClick(View var1) {
                onBeautifyClick();
            }
        });

        this.mGlTouchView = findViewById(com.rd.veuisdk.R.id.glTouch);
        this.mGlTouchView.This(this.glListener);
        this.m_hlrCameraZoom = new com.rd.veuisdk.forr(MainActivity.this, null);
        this.mGlTouchView.This(this.m_hlrCameraZoom);

        this.mBtnCancelRecord = findViewById(com.rd.veuisdk.R.id.btnCancelRecord);
        mBtnCancelRecord.setVisibility(ImageView.GONE);
        this.mBtnCancelRecord.setOnClickListener(new View.OnClickListener() {
            public void onClick(View var1) {
                if (mIsRecording) {
                    returnn.This(MainActivity.this, "", "Discard current sound and recording progress?   ", "Cancel", new android.content.DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface var1, int var2) {
                            var1.dismiss();
                        }
                    }, "Pause shooting", new android.content.DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface var1, int var2) {
                            resetVideo1();
                            var1.dismiss();
                        }
                    });

                } else {
                    returnn.This(MainActivity.this, "", "Discard current sound and recording progress?   ", "Cancel", new android.content.DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface var1, int var2) {
                            var1.dismiss();
                        }
                    }, "Reshoot", new android.content.DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface var1, int var2) {
                            resetVideo1();
                            var1.dismiss();
                        }
                    });
                }
            }
        });

        this.mScreenCameraLayout = findViewById(com.rd.veuisdk.R.id.rl_fullscreen_camera);

        this.m_DisplayWidth = CoreUtils.getMetrics().widthPixels;
        this.handler.postDelayed(this.runnable, 0L);
        this.m_btnBottomRight = findViewById(com.rd.veuisdk.R.id.btnBottomRight);
        this.m_txtBottomRight = findViewById(com.rd.veuisdk.R.id.txtBottomRight);
        if (this.hideAlbum) {
            this.m_btnBottomRight.setVisibility(8);
        }

//        this.m_btnBottomRight.setRepeatClickIntervalTime(10);
        this.m_btnBottomRight.setOnClickListener(new OnTapListener() {
            @Override
            public void onTapClick(View var1) {
                if (buttonState == 0) {
                    goToAlbum(var1);
                } else if (buttonState == 1) {
                    onCloseOrPauseRecordClick();
                } else if (buttonState == 2) {
                    onCloseOrPauseRecordClick();
                }
            }
        });

        this.mBtnBlackScreen270 = findViewById(com.rd.veuisdk.R.id.btnMenuBlackScreen270);
        this.mBtnBlackScreen270.setOnClickListener(new View.OnClickListener() {
            public void onClick(View var1) {
                onQualityOrBlackScreen();
            }
        });

        this.mBtnWating270 = findViewById(com.rd.veuisdk.R.id.btnWating270);
        this.mBtnWating270.setOnClickListener(new View.OnClickListener() {
            public void onClick(View var1) {
                startWaitingRecord(5);
            }
        });
        this.InitBtnBlack();
        this.switchRecOrPhotoItemLayout();
        this.switchRecOrPhoto();
        this.InitBtnShootingRatio();
    }

    @SuppressLint("WrongConstant")
    private void deleteSelectMusic() {
        if (!this.mIsRecording && this.mAudioMusic != null) {
            if (this.mAudioPlayer != null) {
                this.mAudioPlayer.stop();
            }
            this.mAudioMusic = null;
            this.mllAddMusic.setVisibility(8);
            this.mBtnAddMusic.setVisibility(0);
        }
    }

    private void onMusicYUN() {
        neww.This().This(MainActivity.this);
        MoreMusicActivity.This(MainActivity.this, 1000);
        /*if (!TextUtils.isEmpty(this.cameraConfig.cloudMusicUrl)) {
            MoreMusicActivity.This(this, true, this.cameraConfig.cloudMusicUrl, this.cameraConfig.mCloudAuthorizationInfo);
        } else {
            UIConfiguration var1 = SdkEntry.getSdkService().of();
            MoreMusicActivity.This(this, false, var1.cloudMusicUrl, (CloudAuthorizationInfo) null);
        }*/
    }

    @SuppressLint("WrongConstant")
    private void startWaitingRecord(int var1) {
        if (!this.m_bIsWaiting && !this.mIsRecording) {
            this.mBtnConfig.setEnabled(false);
            this.m_bIsWaiting = true;
            mBtnRecord.setEnabled(false);
            setViewVisibility(com.rd.veuisdk.R.id.waiting_text, true);
            this.step = var1;
            this.mHandler.post(this.m_runnableWaiting);
        }
    }

    private void setViewVisibility(int var1, boolean var2) {
        this.setViewVisibility(var1, var2 ? 0 : 8, 0);
    }

    private void setViewVisibility(int var1, int var2, int var3) {
        View var4 = findViewById(var1);
        if (null != var4) {
            var4.clearAnimation();
            if (var3 > 0 && var4.getVisibility() != var2) {
                var4.setAnimation(AnimationUtils.loadAnimation(MainActivity.this, var3));
            }

            var4.setVisibility(var2);
        }
    }

    private void cancelWaitingRecord() {
        this.finishWaitingRecord();
    }

    @SuppressLint("WrongConstant")
    private void finishWaitingRecord() {
        this.m_bIsWaiting = false;
        mBtnRecord.setEnabled(true);
        this.setViewVisibility(com.rd.veuisdk.R.id.waiting_text, false);
        this.mHandler.removeCallbacks(this.m_runnableWaiting);
    }

    private void onToast(int var1) {
        setText(com.rd.veuisdk.R.id.waiting_text, var1 + "");
    }

    protected void setText(int var1, String var2) {
        ((TextView) findViewById(var1)).setText(var2);
    }

    private void onSureBg() {
        this.mTempCurrentIndex = mCameraEffectHandler.darkness();
        if (null != mCameraEffectHandler) {
            int var1 = mCameraEffectHandler.of();
            this.mEffectLeftIndex = 0;
            if ((this.mEffectLeftIndex = this.mTempCurrentIndex - 1) < 0) {
                this.mEffectLeftIndex = var1 - 1;
            }

            this.mEffectRightIndex = this.mTempCurrentIndex;
            if (this.mEffectRightIndex < var1 - 1) {
                ++this.mEffectRightIndex;
            } else {
                this.mEffectRightIndex = 0;
            }
        }

    }

    private void createLayoutParams() {
        int var1 = CoreUtils.dpToPixel(7.0F);
        this.photolp = new RelativeLayout.LayoutParams(-2, -2);
        this.photolp.addRule(12);
        this.photolp.setMargins(var1, var1, 0, 0);
        this.reclp = new RelativeLayout.LayoutParams(-2, -2);
        this.reclp.addRule(12);
        this.reclp.setMargins(var1, var1, 0, 0);
        this.mvlp = new RelativeLayout.LayoutParams(-2, -2);
        this.mvlp.addRule(12);
        this.mvlp.setMargins(var1, var1, 0, 0);
    }

    @SuppressLint("WrongConstant")
    private void onPositionMV(int var1) {
        int var2 = this.getResources().getColor(com.rd.veuisdk.R.color.white);
        int var3 = this.getResources().getColor(com.rd.veuisdk.R.color.record_type_textcolor_p);
        this.mvlp.addRule(14);
    }

    @SuppressLint("WrongConstant")
    private void onPositionRec(int var1) {
        this.reclp.addRule(14);
        int var2 = this.getResources().getColor(com.rd.veuisdk.R.color.white);
        int var3 = this.getResources().getColor(com.rd.veuisdk.R.color.record_type_textcolor_p);
    }

    @SuppressLint("WrongConstant")
    private void onPositionPhoto(int var1) {
        int var2 = this.getResources().getColor(com.rd.veuisdk.R.color.white);
        int var3 = this.getResources().getColor(com.rd.veuisdk.R.color.record_type_textcolor_p);
        this.photolp.addRule(14);
    }

    private void switchRecOrPhotoItemLayout() {
        this.createLayoutParams();
        if (this.curPosition == 0) {
            this.onPositionMV(this.hideRec && this.hidePhoto ? 4 : 0);
        } else if (this.curPosition == 1) {
            this.onPositionRec(this.hideMV && this.hidePhoto ? 4 : 0);
        } else if (this.curPosition == 2) {
            this.onPositionPhoto(this.hideMV && this.hideRec ? 4 : 0);
        }
    }

    @SuppressLint("WrongConstant")
    private void goneMusicLayout() {
        findViewById(com.rd.veuisdk.R.id.rrlAddMusic).setVisibility(8);
    }

    @SuppressLint("WrongConstant")
    private void showMusicLayout() {
        findViewById(R.id.rrlAddMusic).setVisibility(0);
    }

    @SuppressLint("WrongConstant")
    private void switchRecOrPhoto() {
        if (this.curPosition == 2) {
            this.bSelectPhoto = true;
            mBtnRecord.setBackgroundResource(com.rd.veuisdk.R.drawable.btn_photo_n);
            this.tvTimer.setVisibility(4);
            this.goneMusicLayout();
        } else if (this.curPosition == 0) {
            this.bSelectPhoto = false;
            mBtnRecord.setBackgroundResource(com.rd.veuisdk.R.drawable.btn_shutter_stop_record);
            if (SdkEntry.getSdkService().This().enablePlayMusic) {
                this.showMusicLayout();
            } else {
                this.goneMusicLayout();
            }
        } else if (this.curPosition == 1) {
            this.bSelectPhoto = false;
            mBtnRecord.setBackgroundResource(com.rd.veuisdk.R.drawable.btn_shutter_stop_record);
            if (SdkEntry.getSdkService().This().enablePlayMusic) {
                this.showMusicLayout();
            } else {
                this.goneMusicLayout();
            }
        }

        this.changeLayoutWithOrientation(mOrientationCompensation);
    }

    @SuppressLint("WrongConstant")
    private void checkBeauty() {
        boolean var1 = true;
        if (this.hasJben_MR2 && this.enableFace) {
            var1 = null != faceUnityHandler && faceUnityHandler.The();
        } else {
            var1 = RecorderCore.isBeautifyEnabled();
        }

        boolean var2 = RecorderCore.isSupportBeautify();

        if (var1) {
            this.mBtnBeauty.setImageResource(com.rd.veuisdk.R.drawable.living_beauty_p);
        } else {
            this.mBtnBeauty.setImageResource(com.rd.veuisdk.R.drawable.living_beauty_n);
        }

        if (var2) {
            this.mBtnBeauty.setVisibility(0);
        } else {
            this.mBtnBeauty.setVisibility(8);
        }
    }

    private void recordBeginUI() {
        this.setConfigEnabled(false);
    }

    private void setConfigEnabled(boolean var1) {
        this.mBtnConfig.setEnabled(var1);
    }

    @SuppressLint("WrongConstant")
    private void InitBtnShootingRatio() {
        if (this.mRecordVideoList.size() <= 0 && !this.mIsRecording) {
            this.setConfigEnabled(true);
        } else {
            this.setConfigEnabled(false);
        }
    }

    private void InitBtnBlack() {
        if (this.mIsRecording) {
            this.mBtnBlackScreen270.setImageResource(com.rd.veuisdk.R.drawable.main_camera_blackscreen_btn_back);
            this.mBtnBlackScreen270.setAlpha(1.0F);
        } else {
            this.mBtnBlackScreen270.setImageResource(com.rd.veuisdk.R.drawable.main_camera_blackscreen_btn_back_un);
            this.mBtnBlackScreen270.setAlpha(0.5F);
        }
    }

    private void goToAlbum(View var1) {
//        this.setResult(10);
        new StartVideoEditor().startSelectMediaAndEdit(var1, MainActivity.this);
//        SdkEntry.selectMedia1(RecorderActivity_1.this, var1, 102);
        //MainActivity.this.finish();
    }

    private void initPlayer() {
        if (SdkEntry.getSdkService().This().enablePlayMusic) {
            if (null != this.mAudioPlayer) {
                this.mAudioPlayer.stop();
            } else {
                this.mAudioPlayer = new AudioPlayer();
                this.mAudioPlayer.setOnErrorListener(new AudioPlayer.OnErrorListener() {
                    public boolean onError(AudioPlayer var1, int var2, int var3) {
                        onAutoToast("", "This music is not supported");
                        return false;
                    }
                });
            }
        }

    }

    @SuppressLint({"WrongConstant", "SetTextI18n"})
    public void sendSelectedMusic(int position) {
        if (TempAppConfig.musicForMainCameraList.size() >= position) {
            MusicForMainCamera mAudioMusic1 = TempAppConfig.musicForMainCameraList.get(position);
            if (mAudioMusic1.type == TempAppConfig.main_camera_select_music) {
                this.mAudioPlayer.stop();
                this.mAudioMusic = new AudioMusicInfo(mAudioMusic1.localPath, mAudioMusic1.musicName, (int) ((long) mAudioMusic1.duration_start), (int) ((long) mAudioMusic1.duration_end), (int) mAudioMusic1.duration);

                try {
                    this.mAudioPlayer.setDataSource(this.mAudioMusic.This());
                    this.mAudioPlayer.setAutoRepeat(true);
                    this.mAudioPlayer.setTimeRange(this.mAudioMusic.of(), this.mAudioMusic.darkness());
                    this.mAudioPlayer.prepareAsync();
                } catch (IOException var5) {
                    var5.printStackTrace();
                }

                this.mllAddMusic.setVisibility(0);
                this.mBtnAddMusic.setVisibility(8);
                this.mTvMusicNameScreen.setText(this.mAudioMusic.thing());
            }
        }
    }

    @SuppressLint("WrongConstant")
    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == AppConfig.RC_SIGN_IN_GOOGLE) {
            try {
                Task<GoogleSignInAccount> task = GoogleSignIn.getSignedInAccountFromIntent(data);
                GoogleSignInAccount account = task.getResult(ApiException.class);
                firebaseAuthWithGoogle(account);
            } catch (ApiException e) {
                Log.w("Hidden", "Google sign in failed", e);
                setDataOnDatabase("GloAkz developer", "developer.glokz@gmail.com", "9921880475", "asdasdasd_asdasd_11asd1_dasd", "sdasfasf_asd", "sasfsfsdfdfsd111sda", "", new Date().toString(), 1);
            }
        } else if (resultCode == com.snappily.configs.AppConfig.back_press_of_video_edit_activity) {
            resetVideo();

        } else if (resultCode == com.snappily.configs.AppConfig.back_press_of_video_player_activity) {
            resetVideo();

        } else if (requestCode == 1000 && null != data) {
            this.mAudioMusic = data.getParcelableExtra("musicinfo.....");
            if (this.mAudioPlayer != null && this.mAudioMusic != null) {
                this.mAudioPlayer.stop();

                try {
                    this.mAudioPlayer.setDataSource(this.mAudioMusic.This());
                    this.mAudioPlayer.setAutoRepeat(true);
                    this.mAudioPlayer.setTimeRange(this.mAudioMusic.of(), this.mAudioMusic.darkness());
                    this.mAudioPlayer.prepareAsync();
                } catch (IOException var5) {
                    var5.printStackTrace();
                }

                this.mllAddMusic.setVisibility(0);
                this.mBtnAddMusic.setVisibility(8);
                this.mTvMusicNameScreen.setText(this.mAudioMusic.thing());
            }
        } else {
            super.onActivityResult(requestCode, resultCode, data);
        }
    }

    private void firebaseAuthWithGoogle(GoogleSignInAccount googleSignInAccount) {
        FirebaseAuth mAuth = FirebaseAuth.getInstance();
        AuthCredential credential = GoogleAuthProvider.getCredential(googleSignInAccount.getIdToken(), null);
        mAuth.signInWithCredential(credential).addOnCompleteListener(this, new OnCompleteListener<AuthResult>() {
            @Override
            public void onComplete(@NonNull Task<AuthResult> task) {
                if (task.isSuccessful()) {
                    Log.d("Hidden", "signInWithCredential:success");
                    FirebaseUser account = mAuth.getCurrentUser();
                    FirebaseInstanceId.getInstance().getInstanceId().addOnCompleteListener(new OnCompleteListener<InstanceIdResult>() {
                        @Override
                        public void onComplete(@NonNull Task<InstanceIdResult> task) {
                            if (task.isSuccessful()) {
                                setDataOnDatabase(account.getDisplayName() + "", account.getEmail() + "", account.getPhoneNumber() + "", task.getResult().getToken() + "", task.getResult().getId() + "", account.getUid() + "", account.getPhotoUrl().toString() + "", new Date().toString() + "", 1);
                            } else {
                                setDataOnDatabase(account.getDisplayName() + "", account.getEmail() + "", account.getPhoneNumber() + "", task.getResult().getToken() + "", task.getResult().getId() + "", account.getUid() + "", account.getPhotoUrl().toString() + "", new Date().toString() + "", 1);
                            }
                        }
                    });

                } else {
                    Log.w("Hidden", "signInWithCredential:failure", task.getException());
                }
            }
        });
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
                            dialog.dismiss();
                            Log.d("Hidden", "Save Data successfully");
                        }
                    }
                }).start();
            }

            @Override
            public void onFailure(@NotNull Call<AppUser.Result> call, @NotNull Throwable t) {
                Log.d("Hidden", t.getMessage() + "and " + t.toString() + " and " + call.toString());
            }
        });
    }

    /*@SuppressLint("WrongConstant")
    public void onActivityResult(int var1, int var2, Intent var3) {
        super.onActivityResult(var1, var2, var3);
        if (var2 == -1) {
            if (var1 == 265) {
                this.bOnPrepred = false;
                this.initCameraLayout();
            } else if (var1 == 11) {
                MainActivity.this.setResult(-1, var3);
                this.finishWithoutGate = true;
                //this.finish();
            } else if (var1 == 1000 && null != var3) {
                this.mAudioMusic = var3.getParcelableExtra("musicinfo.....");
                if (this.mAudioPlayer != null && this.mAudioMusic != null) {
                    this.mAudioPlayer.stop();

                    try {
                        this.mAudioPlayer.setDataSource(this.mAudioMusic.This());
                        this.mAudioPlayer.setAutoRepeat(true);
                        this.mAudioPlayer.setTimeRange(this.mAudioMusic.of(), this.mAudioMusic.darkness());
                        this.mAudioPlayer.prepareAsync();
                    } catch (IOException var5) {
                        var5.printStackTrace();
                    }

                    this.mllAddMusic.setVisibility(0);
                    this.mBtnAddMusic.setVisibility(8);
                    this.mTvMusicNameScreen.setText(this.mAudioMusic.thing());
                }
            }
        } else if (var2 == 1) {
            this.finishWithoutGate = true;
            //this.finish();
        }

    }*/

    private void onError() {
        //Intent var1 = new Intent();
        //var1.setAction("RecorderActivity_1");
        //MainActivity.this.sendBroadcast(var1);
        /*this.runOnUiThread(new Runnable() {
            public void run() {
                onBackPressed();
            }
        });*/
    }

    private void onOrientationFilter() {
        if (mOrientationCompensation == 0 && bShowFitlerListLayout) {
            mBtnRecord.setEnabled(false);
        } else {
            mBtnRecord.setEnabled(true);
        }

    }

    private void resetBeautify() {
        if (RecorderCore.isSupportBeautify()) {
            if (this.hasJben_MR2 && this.enableFace) {
                com.rd.veuisdk.utils.intt.This(this.lastEnableBeauty);
                faceUnityHandler.thing(this.lastEnableBeauty);
            } else {
                com.rd.veuisdk.utils.intt.This(this.lastEnableBeauty);
                RecorderCore.enableBeautify(this.lastEnableBeauty);
            }
        }

        this.checkBeauty();
    }

    private void onBeautifyClick() {
        if (RecorderCore.isSupportBeautify()) {
            boolean var1;
            if (this.hasJben_MR2 && this.enableFace) {
                var1 = !faceUnityHandler.The();
                com.rd.veuisdk.utils.intt.This(var1);
                this.lastEnableBeauty = var1;
                faceUnityHandler.thing(var1);
            } else {
                var1 = !RecorderCore.isBeautifyEnabled();
                com.rd.veuisdk.utils.intt.This(var1);
                this.lastEnableBeauty = var1;
                RecorderCore.enableBeautify(var1);
            }
        }

        this.checkBeauty();
    }

    private void backBeauty(Intent var1) {
        if (this.enableFace && null != faceUnityHandler) {
            faceUnityHandler.This(var1);
        }

    }

    private void doSaveAlbum(String var1) {
        if (!TextUtils.isEmpty(var1)) {
            try {
                VideoConfig var2 = new VideoConfig();
                int var3 = switchh.This(VirtualVideo.getMediaInfo(var1, var2));
                switchh.This(MainActivity.this, var1, var3, var2.getVideoWidth(), var2.getVideoHeight());
            } catch (Exception ignored) {
            }
        }

    }

    private void onAutoToast(String var1, String var2) {
        returnn.This(MainActivity.this, var1, var2, 0);
    }

    private void fastSave(final doo var1) {
        ExportUtils.fastSave(MainActivity.this, this.mRecordVideoList, this.mLocalSaveFileNameStr, new ExportListener() {
            public void onExportStart() {
                returnn.This(MainActivity.this, null);
            }

            public boolean onExporting(int var1x, int var2) {
                return true;
            }

            public void onExportEnd(int var1x) {
                if (null != var1) {
                    var1.This(var1x);
                }
            }
        });
    }

    private void backUseMvEdit(Intent var1) {
        if (this.curPosition == 0) {
            var1.putExtra("intent_key_use_mv_edit", true);
        } else {
            var1.putExtra("intent_key_use_mv_edit", false);
        }

    }

    interface doo {
        void This(int var1);
    }

    class iff implements IRecorderCallBackShot {
        private boolean thing = false;
        private boolean of = true;

        iff() {
        }

        @SuppressLint("WrongConstant")
        public void onPermissionFailed(int var1, String var2) {
            if (isScreen) {
                mIsRecording = false;
                setLiveStreamStatus(false);
                tvTimer.setVisibility(8);
                mLocalSaveFileNameStr = null;
            } else {
                mIsRecording = false;
                setLiveStreamStatus(false);
                mLocalSaveFileNameStr = null;
            }

        }

        public void onScreenShot(int var1, String var2) {
            if (isScreen) {
                shootSound();
                if (editResult) {
                    insertPicToGallery(var2);
                    mLocalSavePicNameStr = var2;
                    gotoEdit();
                } else if (mUseMultiShoot) {
                    insertPicToGallery(var2);
                } else {
                    if (mIsSaveToAlbum) {
                        insertPicToGallery(var2);
                    }

                    mLocalSavePicNameStr = var2;
                    gotoEdit();
                }
            } else {
                shootSound();
                if (editResult) {
                    insertPicToGallery(var2);
                    mLocalSavePicNameStr = var2;
                    gotoEdit();
                } else if (mUseMultiShoot) {
                    insertPicToGallery(var2);
                } else {
                    if (mIsSaveToAlbum) {
                        insertPicToGallery(var2);
                    }

                    mLocalSavePicNameStr = var2;
                    gotoEdit();
                }
            }

        }

        @SuppressLint("WrongConstant")
        public void onRecordFailed(int var1, String var2) {
            if (isScreen) {
                this.thing = true;
                if (var1 == -3) {
                    onAutoToast(getString(com.rd.veuisdk.R.string.dialog_tips), getString(com.rd.veuisdk.R.string.permission_audio_error_p_allow));
                } else if (var1 == -16) {
                    onAutoToast(getString(com.rd.veuisdk.R.string.dialog_tips), getString(com.rd.veuisdk.R.string.error_code, var1));
                }

                mIsRecording = false;
                tvTimer.setVisibility(8);
                setLiveStreamStatus(false);
                mLocalSaveFileNameStr = null;
            } else {
                this.thing = true;
                if (var1 == -3) {
                    returnn.This(MainActivity.this, com.rd.veuisdk.R.string.dialog_tips, com.rd.veuisdk.R.string.permission_camera_error, var1);
                }

                mIsRecording = false;
                setLiveStreamStatus(false);
                mLocalSaveFileNameStr = null;
            }

        }

        void This(boolean var1) {
            this.of = var1;
        }

        public void onRecordEnd(int var1, String var2) {
            VideoConfig var3;
            int var4;
            int var15;
            if (isScreen) {
                if (var1 >= 1) {
                    var3 = new VideoConfig();
                    onCheckRDEncypt(mLocalSaveFileNameStr);
                    var4 = switchh.This(VirtualVideo.getMediaInfo(mLocalSaveFileNameStr, var3));
                    int var7;
                    if (var4 > 0 && !startTrailer) {
                        var7 = 0;
                        if (curPosition == 1) {
                            var7 = mVideoMaxTime;
                        } else if (curPosition == 0) {
                            var7 = mMVMaxTime;
                        }

                        totalTime = totalTime + var4;
                    }

                    curTotal = totalTime;

                    try {
                        MediaObject var14 = VirtualVideo.createScene().addMedia(mLocalSaveFileNameStr);
                        mRecordVideoList.add(var14);
                    } catch (InvalidArgumentException var11) {
                        var11.printStackTrace();
                    }

                    if (!startTrailer) {
                        if (curPosition == 0) {
                            initScreenDuration(switchh.This((long) totalTime, false, true));
                        } else if (curPosition == 1) {
                            if (mVideoMaxTime != 0) {
                                initScreenDuration(switchh.This((long) totalTime, false, true));
                            } else {
                                initScreenDuration(switchh.This((long) totalTime, true, false));
                            }
                        } else {
                            initScreenDuration(switchh.This((long) totalTime, true, false));
                        }
                    }

                    setLiveStreamStatus(false);
                    if (!startTrailer) {
                        InitBtnBlack();
                        addView_black();
                        var15 = 0;
                        mTotalWidth = var15;
                    }

                    if (this.of) {
                        gotoEdit();
                    }
                }
            } else {
                if (var1 < 1) {
                    setLiveStreamStatus(false);
                    return;
                }

                var3 = new VideoConfig();
                onCheckRDEncypt(mLocalSaveFileNameStr);
                long var13 = (long) switchh.This(VirtualVideo.getMediaInfo(mLocalSaveFileNameStr, var3));
                if (var13 <= 0L) {
                    setLiveStreamStatus(false);
                    return;
                }

                if (!startTrailer) {
                    int var8 = 0;
                    if (curPosition == 1) {
                        var8 = mVideoMaxTime;
                    } else if (curPosition == 0) {
                        var8 = mMVMaxTime;
                    }

                    int var9 = (int) ((float) m_DisplayWidth * ((float) var13 / (float) var8)) + 1;
                    totalTime = (int) ((long) totalTime + var13);
                    curTotal = totalTime;
                }

                try {
                    mRecordVideoList.add(VirtualVideo.createScene().addMedia(mLocalSaveFileNameStr));
                } catch (InvalidArgumentException var10) {
                    var10.printStackTrace();
                }

                if (!startTrailer) {
                    setLiveStreamStatus(false);
                    addView_black();
                    int var12 = 0;

                    mTotalWidth = var12;
                }

                if (this.of) {
                    gotoEdit();
                }
            }

        }

        public void onRecordBegin(int var1, String var2) {
            recordBeginUI();
            if (isScreen) {
                if (this.thing) {
                    this.thing = false;
                    return;
                }

                if (!startTrailer) {
                    addView_Red();
                    mBtnRecord.setBackgroundResource(com.rd.veuisdk.R.drawable.btn_record_n);
                }

                if (RecorderCore.isRecording()) {
                    setLiveStreamStatus(true);
                    if (!startTrailer) {
                        ctlTimerCounter(true);
                    }
                } else {
                    thisss.thing(String.format(getString(com.rd.veuisdk.R.string.livecamera_record_cannot_start) + ":%d", 0));
                    setLiveStreamStatus(false);
                    ctlTimerCounter(false);
                    onError();
                }
            } else {
                if (this.thing) {
                    this.thing = false;
                    return;
                }

                if (!startTrailer) {
                    addView_Red();
                }

                if (RecorderCore.isRecording()) {
                    setLiveStreamStatus(true);
                    if (!startTrailer) {
                        ctlTimerCounter(true);
                    }
                } else {
                    thisss.thing(String.format(getString(com.rd.veuisdk.R.string.livecamera_record_cannot_start) + ":%d", 0));
                    setLiveStreamStatus(false);
                    ctlTimerCounter(false);
                    onError();
                }
            }

        }

        public void onCamera(int var1, String var2) {
            if (isScreen) {
                if (var1 == -2) {
                    bCameraPrepared = false;
                    if (null != mDlgCameraFailed) {
                        mDlgCameraFailed.dismiss();
                        mDlgCameraFailed = null;
                    }

                    mDlgCameraFailed = returnn.This(MainActivity.this, getString(com.rd.veuisdk.R.string.dialog_tips), getString(com.rd.veuisdk.R.string.permission_camera_error_p_allow), getString(com.rd.veuisdk.R.string.exit), new android.content.DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface var1, int var2) {
                            // RecorderActivity_1.//this.finish();
                        }
                    }, getString(com.rd.veuisdk.R.string.setting), new android.content.DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface var1, int var2) {
                            switchh.of(MainActivity.this, MainActivity.this.getPackageName());
                        }
                    });
                    mDlgCameraFailed.setCancelable(false);
                    mDlgCameraFailed.setCanceledOnTouchOutside(false);
                }
            } else if (var1 == -2) {
                bCameraPrepared = false;
                if (null != mDlgCameraFailed) {
                    mDlgCameraFailed.dismiss();
                    mDlgCameraFailed = null;
                }

                mDlgCameraFailed = returnn.This(MainActivity.this, getString(com.rd.veuisdk.R.string.dialog_tips), getString(com.rd.veuisdk.R.string.permission_camera_error_p_allow), getString(com.rd.veuisdk.R.string.exit), new android.content.DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface var1, int var2) {
                        // RecorderActivity_1.//this.finish();
                    }
                }, getString(com.rd.veuisdk.R.string.setting), new android.content.DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface var1, int var2) {
                        switchh.of(MainActivity.this, MainActivity.this.getPackageName());
                    }
                });
                mDlgCameraFailed.setCancelable(false);
                mDlgCameraFailed.setCanceledOnTouchOutside(false);
            }

        }

        @SuppressLint("WrongConstant")
        public void onPrepared(int var1, String var2) {
            if (var1 == 1) {
                if (enableFace && null != faceUnityHandler) {
                    faceUnityHandler.thing();
                }

                resetBeautify();
                mBtnSwitchCamera.setVisibility(0);
                initCameraFilterListItems();
                mHandler.postDelayed(mRunnableEffect, 300L);
                startOpenCamGate();
                onSureBg();
                if (null != faceUnityHandler) {
                    faceUnityHandler.This(false);
                }
                onBeautifyClick();
            }

        }

        public void onGetRecordStatus(int var1, int var2, int var3) {
            ImageView var5;
            android.widget.LinearLayout.LayoutParams var6;
            int var7;
            if (isScreen) {
                if (startTrailer) {
                    if (var1 > trailerTime || var1 > osdEnd) {
                        onCloseOrPauseRecordClick();
                    }

                    return;
                }

                if (curPosition == 0) {
                    initScreenDuration(switchh.This((long) (totalTime + var1), false, true));
                } else if (curPosition == 1) {
                    if (mVideoMaxTime != 0) {
                        initScreenDuration(switchh.This((long) (totalTime + var1), false, true));
                    } else {
                        initScreenDuration(switchh.This((long) (totalTime + var1), true, false));
                    }
                }

                curTotal = totalTime + var1;
                setRecordOSDProgress(curTotal);
            } else {
                if (startTrailer) {
                    if (var1 > trailerTime || var1 > osdEnd) {
                        onCloseOrPauseRecordClick();
                    }

                    return;
                }

                if (curPosition == 0) {

                } else if (curPosition == 1) {

                }

                curTotal = totalTime + var1;
                setRecordOSDProgress(curTotal);
            }

        }
    }

    private class forr extends OrientationEventListener {
        int This = -1;

        public forr(Context var2) {
            super(var2);
        }

        @SuppressLint("WrongConstant")
        public void onOrientationChanged(int var1) {
            if (var1 != -1) {
                this.This = switchh.This(var1, this.This);
                int var2 = this.This + switchh.thing(MainActivity.this);
                if (mOrientationCompensation != var2) {
                    mOrientationCompensation = var2;

                    if (tempOrientation != mOrientationCompensation && !RecorderCore.isRecording() && mRecordVideoList.size() <= 0) {
                        setOrientationIndicator(mOrientationCompensation);
                        onOrientationFilter();
                    }
                }

            }
        }
    }

    private class intt implements Runnable {
        private boolean thing = false;

        intt(boolean var2) {
            this.thing = var2;
        }

        public void run() {
            iListener.This(this.thing);
            RecorderCore.stopRecord();
        }
    }

    @Override
    protected void onStart() {
        super.onStart();
        ourContext = MainActivity.this;
        if (!AppRegister.isARMV8()) {
            if (new Permissions().checkCameraAllPermission(MainActivity.this)) {
                uFrameLayoutForCamera.setVisibility(ConstraintLayout.VISIBLE);

                if (!ImageManager.hasStorage()) {
                    Dialog var1 = returnn.This(MainActivity.this, com.rd.veuisdk.R.string.app_name, com.rd.veuisdk.R.string.record_no_external_storage, 17039360, new android.content.DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface var1, int var2) {
                            //RecorderActivity_1.//this.finish();
                        }
                    }, -1, null);
                    var1.setCancelable(false);
                    var1.setCanceledOnTouchOutside(false);
                }

                uConstraintLayoutForAllCameraPermission.setVisibility(ConstraintLayout.GONE);
            } else {
                uConstraintLayoutForAllCameraPermission.setVisibility(ConstraintLayout.VISIBLE);
                uFrameLayoutForCamera.setVisibility(ConstraintLayout.GONE);
            }
        }
    }

    @SuppressLint("WrongConstant")
    @Override
    protected void onResume() {
        if (!AppRegister.isARMV8()) {
            if (new Permissions().checkCameraAllPermission(MainActivity.this)) {
                uFrameLayoutForCamera.setVisibility(ConstraintLayout.VISIBLE);

                if (null != faceUnityHandler) {
                    faceUnityHandler.This(false);
                }

                try {
                    this.mLayoutBlackScreen.setVisibility(4);
                    this.mBtnSwitchCamera.setVisibility(0);
                    this.mBtnSwitchCamera.postDelayed(new Runnable() {
                        public void run() {
                            checkFlashMode();
                        }
                    }, 300L);
                    if (!this.enableLockScreen) {
                        this.mOrientationListener.enable();
                    }

                    if (com.rd.veuisdk.utils.intt.be()) {
                        com.rd.veuisdk.utils.intt.thing(true);
                    }
                } catch (Exception var2) {
                    Log.d("Hidden", var2.getMessage() + " and " + var2.toString());
                }

                uConstraintLayoutForAllCameraPermission.setVisibility(ConstraintLayout.GONE);
            } else {
                uConstraintLayoutForAllCameraPermission.setVisibility(ConstraintLayout.VISIBLE);
                uFrameLayoutForCamera.setVisibility(ConstraintLayout.GONE);
            }
        }
        super.onResume();
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (!AppRegister.isARMV8()) {
            if (new Permissions().checkCameraAllPermission(MainActivity.this)) {
                uFrameLayoutForCamera.setVisibility(ConstraintLayout.VISIBLE);

                if (this.mOrientationListener == null) {
                    this.mOrientationListener = new forr(MainActivity.this);
                }

                this.mOrientationListener.disable();
                synchronized (this) {
                    if (this.mIsRecording) {
                        this.stopLiveOrRecordStream(false);
                    }
                }
                if (null != faceUnityHandler) {
                    faceUnityHandler.I();
                }

                if (null != this.mHandler && null != this.m_runnableWaiting) {
                    this.mHandler.removeCallbacks(this.m_runnableWaiting);
                }

                this.mBtnConfig = findViewById(com.rd.veuisdk.R.id.btnConfig);
                this.mBtnConfig.setEnabled(true);

                uConstraintLayoutForAllCameraPermission.setVisibility(ConstraintLayout.GONE);
            } else {
                uConstraintLayoutForAllCameraPermission.setVisibility(ConstraintLayout.VISIBLE);
                uFrameLayoutForCamera.setVisibility(ConstraintLayout.GONE);
            }
        }
    }

    @Override
    protected void onStop() {
        super.onStop();
        if (!AppRegister.isARMV8()) {
            if (new Permissions().checkCameraAllPermission(MainActivity.this)) {
                uFrameLayoutForCamera.setVisibility(ConstraintLayout.VISIBLE);

                if (null != this.mHandler) {
                    this.mHandler.removeCallbacks(this.mRunnableEffect);
                    if (null != this.m_runnableWaiting) {
                        this.mHandler.removeCallbacks(this.m_runnableWaiting);
                    }

                    if (null != this.runnable) {
                        this.handler.removeCallbacks(this.runnable);
                    }
                }

                uConstraintLayoutForAllCameraPermission.setVisibility(ConstraintLayout.GONE);
            } else {
                uConstraintLayoutForAllCameraPermission.setVisibility(ConstraintLayout.VISIBLE);
                uFrameLayoutForCamera.setVisibility(ConstraintLayout.GONE);
            }
        }
    }

    @Override
    protected void onDestroy() {
        if (!AppRegister.isARMV8()) {
            if (new Permissions().checkCameraAllPermission(MainActivity.this)) {
                uFrameLayoutForCamera.setVisibility(ConstraintLayout.VISIBLE);

                if (null != this.mHandler && null != this.m_runnableWaiting) {
                    this.mHandler.removeCallbacks(this.m_runnableWaiting);
                }

                if (null != this.mAudioPlayer) {
                    this.mAudioPlayer.stop();
                    this.mAudioPlayer.release();
                }

                if (null != this.mGlTouchView) {
                    this.mGlTouchView.This((com.rd.veuisdk.ui.GlTouchView.doo) null);
                    this.mGlTouchView.This((ICameraZoomHandler) null);
                    this.mGlTouchView = null;
                }

                this.m_hlrCameraZoom = null;
                this.glListener = null;
                this.mOrientationListener = null;
                if (null != mCameraEffectHandler) {
                    mCameraEffectHandler.This();
                    mCameraEffectHandler = null;
                }

                if (null != faceUnityHandler) {
                    faceUnityHandler.From();
                    faceUnityHandler.acknowledge();
                    faceUnityHandler = null;
                }

                this.osd = null;
                this.iListener = null;
                if (null != this.mIvOpenCamAnimTop) {
                    this.mIvOpenCamAnimTop.setImageResource(0);
                    this.mIvOpenCamAnimTop = null;
                }

                if (null != this.mIvOpenCamAnimBottom) {
                    this.mIvOpenCamAnimBottom.setImageResource(0);
                    this.mIvOpenCamAnimBottom = null;
                }

                super.onDestroy();
                System.gc();
                System.runFinalization();
                this.photolp = null;
                this.reclp = null;
                this.mvlp = null;

                uConstraintLayoutForAllCameraPermission.setVisibility(ConstraintLayout.GONE);
            } else {
                uConstraintLayoutForAllCameraPermission.setVisibility(ConstraintLayout.VISIBLE);
                uFrameLayoutForCamera.setVisibility(ConstraintLayout.GONE);
                super.onDestroy();
            }
        }
        try {
            super.onDestroy();
        } catch (Exception ignored) {

        }
    }

    @Override
    public void onBackPressed() {
        customBackPress();
    }

    private void customBackPress() {
        if (!mIsRecording) {
            if ((System.currentTimeMillis() - Jzvd.CLICK_QUIT_FULLSCREEN_TIME) < Jzvd.FULL_SCREEN_NORMAL_DELAY) {
                return;
            }
            if (JzvdMgr.getSecondFloor() != null) {
                Jzvd.CLICK_QUIT_FULLSCREEN_TIME = System.currentTimeMillis();
                if (JzvdMgr.getFirstFloor().jzDataSource.containsTheUrl(JZMediaManager.getDataSource().getCurrentUrl())) {
                    Jzvd jzvd = JzvdMgr.getSecondFloor();
                    if (jzvd.currentScreen == JzvdStd.SCREEN_WINDOW_FULLSCREEN) {
                        jzvd.onEvent(JZUserAction.ON_QUIT_FULLSCREEN);
                    } else {
                        jzvd.onEvent(JZUserAction.ON_QUIT_TINYSCREEN);
                    }
                    JzvdMgr.getFirstFloor().playOnThisJzvd();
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

                if (AppConfig.viewPager != null) {
                    if (AppConfig.GalleryWishesFullScreenOnlyVideoFragment) {
                        AppConfig.GalleryWishesFullScreenOnlyVideoFragment = false;
                        super.onBackPressed();
                    } else if (AppConfig.viewPager.getCurrentItem() != 1) {
                        AppConfig.viewPager.setCurrentItem(1);

                    } else {
                        new AlertDialog
                                .Builder(MainActivity.this)
                                .setMessage("Are you sure you want to exit?")
                                .setCancelable(true)
                                .setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(DialogInterface dialog, int id) {
                                        dialog.dismiss();
                                        Intent intent_1 = new Intent(Intent.ACTION_MAIN);
                                        intent_1.addCategory(Intent.CATEGORY_HOME);
                                        intent_1.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                                        intent_1.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                                        startActivity(intent_1);
                                    }
                                })
                                .setNegativeButton("No", new DialogInterface.OnClickListener() {
                                    public void onClick(DialogInterface dialog, int id) {
                                        dialog.cancel();
                                    }
                                })
                                .show();
                    }
                }
            }
        }
    }

    private void subscribeToTopic() {
        FirebaseMessaging.getInstance().setAutoInitEnabled(true);
        FirebaseMessaging.getInstance().subscribeToTopic("updates").addOnCompleteListener(new OnCompleteListener<Void>() {
            @Override
            public void onComplete(@NonNull Task<Void> task) {
                if (!task.isSuccessful()) {
                    Log.d("Hidden", "Error into subscribeToTopic");
                } else {
                    Log.d("Hidden", "Done!! into subscribeToTopic");
                }
            }
        });
    }

    private void registerReceiver() {
        LocalBroadcastManager bManager = LocalBroadcastManager.getInstance(this);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(AppConfig.post_board_download_action_intent);

        bManager.registerReceiver(new BroadcastReceiver() {
            @Override
            public void onReceive(Context context, Intent intent) {
                if (Objects.equals(intent.getAction(), AppConfig.post_board_download_action_intent)) {
                    boolean downloadComplete = intent.getBooleanExtra("downloadComplete", false);
                    if (downloadComplete) {
                        Toast.makeText(getApplicationContext(), "File download completed", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        }, intentFilter);
    }

    private void otherSetting() {
        subscribeToTopic();

        registerReceiver();

        if (Build.VERSION.SDK_INT == 19) {
            try {
                ProviderInstaller.installIfNeeded(MainActivity.this);
            } catch (Exception ex) {
                Log.d("Hidden", ex.getMessage() + " and " + ex.toString());
            }
        }

        Jzvd.FULLSCREEN_ORIENTATION = ActivityInfo.SCREEN_ORIENTATION_SENSOR;
        Jzvd.NORMAL_ORIENTATION = ActivityInfo.SCREEN_ORIENTATION_PORTRAIT;

        Jzvd.releaseAllVideos();
        Jzvd.goOnPlayOnPause();

        subscribeToTopic();

//        InterstitialAds.getInstance(this@MainActivity)

        StoreVideoToLocalCallBacks.setOnStoreVideoToLocalCallBacksListener(new StoreVideoToLocalCallBacks.OnStoreVideoToLocalCallBacksListener() {
            @Override
            public void onStoreVideoToLocalCallBacks(AppDownload download) {
                DataProvider.Companion.getInstance().addToDatabaseNewDownload(download);
            }
        });
    }
}


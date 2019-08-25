package com.rd.veuisdk;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Dialog;
import android.content.ContentValues;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.os.Build.VERSION;
import android.provider.MediaStore.Images.Media;

import androidx.recyclerview.widget.RecyclerView;

import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.OrientationEventListener;
import android.view.View;
import android.view.GestureDetector.SimpleOnGestureListener;
import android.view.View.OnClickListener;
import android.view.View.OnSystemUiVisibilityChangeListener;
import android.view.View.OnTouchListener;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.TranslateAnimation;
import android.view.animation.Animation.AnimationListener;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.RelativeLayout.LayoutParams;

import com.rd.gallery.ImageManager;
import com.rd.lib.ui.ExtButton;
import com.rd.lib.ui.PreviewFrameLayout;
import com.rd.lib.ui.Rotatable;
import com.rd.lib.ui.RotateImageView;
import com.rd.lib.ui.RotateRelativeLayout;
import com.rd.lib.utils.CoreUtils;
import com.rd.lib.utils.ThreadPoolUtils;
import com.rd.lib.utils.ThreadPoolUtils.ThreadPoolRunnable;
import com.rd.recorder.AudioPlayer;
import com.rd.recorder.ICameraZoomHandler;
import com.rd.recorder.OSDBuilder;
import com.rd.recorder.AudioPlayer.OnErrorListener;
import com.rd.recorder.api.IRecorderCallBackShot;
import com.rd.recorder.api.IRecorderPreivewCallBack;
import com.rd.recorder.api.IRecorderTextureCallBack;
import com.rd.recorder.api.RecorderConfig;
import com.rd.recorder.api.RecorderCore;
import com.rd.vecore.VirtualVideo;
import com.rd.vecore.VirtualVideo.Size;
import com.rd.vecore.exception.InvalidArgumentException;
import com.rd.vecore.listener.ExportListener;
import com.rd.vecore.models.MediaObject;
import com.rd.vecore.models.VideoConfig;
import com.rd.vecore.utils.ExportUtils;
import com.rd.veuisdk.R.anim;
import com.rd.veuisdk.R.color;
import com.rd.veuisdk.R.dimen;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.ifff.neww;
import com.rd.veuisdk.manager.CameraConfiguration;
import com.rd.veuisdk.manager.UIConfiguration;
import com.rd.veuisdk.manager.VEOSDBuilder;
import com.rd.veuisdk.manager.VEOSDBuilder.OSDState;
import com.rd.veuisdk.model.AudioMusicInfo;
import com.rd.veuisdk.model.CloudAuthorizationInfo;
import com.rd.veuisdk.ui.GlTouchView;
import com.rd.veuisdk.ui.ZoomControl;
import com.rd.veuisdk.utils.bytee;
import com.rd.veuisdk.utils.importt;
import com.rd.veuisdk.utils.publicc;
import com.rd.veuisdk.utils.returnn;
import com.rd.veuisdk.utils.switchh;
import com.rd.veuisdk.utils.thisss;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class RecorderActivity extends BaseActivity {
    private final int BUTTON_STATE_START = 0;
    private final int BUTTON_STATE_LIVING = 1;
    private final int BUTTON_STATE_PAUSE = 2;
    private final int REQUEST_CODE_PERMISSIONS = 1;
    private final String LOG_TAG = "RecorderActivity";
    private final String TAG = RecorderActivity.class.toString();
    static final String ACTION_TO_EDIT = "action_to_edit";
    private RecorderActivity.forr mOrientationListener;
    private int mOrientationCompensation = 0;
    private RotateImageView mBtnCancelRecord;
    private RotateImageView mBtnCancelRecord1;
    private RotateImageView mBtnBeauty;
    private RotateImageView mBtnBeauty1;
    private RotateImageView mBtnSwitchCamera;
    private RotateImageView mBtnSwitchCamera1;
    private RotateImageView mBtnBlackScreen1;
    private RotateImageView mBtnAddMusic;
    private RotateImageView mBtnAddMusic1;
    private ImageView mBtnDelMusic;
    private ImageView mBtnDelMusic1;
    private RotateImageView mBtnConfig;
    private RotateImageView mBtnConfig1;
    private RotateImageView mBtnFlashModeCtrl;
    private RotateImageView mBtnFlashModeCtrl1;
    private RotateRelativeLayout mRlFilterList;
    private RotateRelativeLayout mSelectRec1;
    private RotateRelativeLayout mSelectMV1;
    private RotateRelativeLayout mSelectMV2;
    private RotateRelativeLayout mRecordRRL;
    private RotateRelativeLayout mSelectRec2;
    private RotateRelativeLayout mSelectPhoto1;
    private RotateRelativeLayout mSelectPhoto2;
    private RotateRelativeLayout mBtnBottomRightForLandscape;
    private RotateRelativeLayout mBtnBottomRight;
    private RotateRelativeLayout mBtnBottomLeftLayout;
    private RotateRelativeLayout mTimerTv;
    private RotateImageView mBtnShootingRatio;
    private RotateImageView mBtnShootingRatio1;
    private ExtButton mBtnBottomLeft;
    private Button mBtnBottomLeftForSquare;
    private Button mBtnRecord;
    private Button mBtnRecord1;
    private RotateImageView mBtncloseFilterList;
    private boolean enableFace = true;
    protected boolean mIsRecording;
    protected ExtButton mBtnSelectPhoto1;
    protected RotateImageView m_btnBlackScreen;
    private com.rd.veuisdk.doo mCameraEffectHandler;
    private String mLocalSaveFileNameStr;
    private String mLocalSavePicNameStr;
    protected FrameLayout mLayoutBlackScreen;
    protected GestureDetector mGdBlackScreen;
    protected boolean mUseMediaRecorder = false;
    private ImageView mIvOpenCamAnimTop;
    private ImageView mIvOpenCamAnimBottom;
    private boolean gotoEdit = false;
    private boolean editResult = false;
    private boolean mGoTakePhotoMode = false;
    private int mLandscapeMode = -1;
    private boolean bCameraPrepared = false;
    private boolean bSelectPhoto;
    private GlTouchView mGlTouchView;
    private com.rd.veuisdk.forr m_hlrCameraZoom;
    private Dialog mDlgCameraFailed;
    private PreviewFrameLayout mRlframeSquarePreview;
    private PreviewFrameLayout mFocusFrameLayout;
    private RelativeLayout mRecordingCameraMoreBar;
    private RelativeLayout mVideoNewRelative;
    private RelativeLayout mVideoNewRelative1;
    private RelativeLayout mRllivingBar0;
    private LinearLayout mRecordingBar90;
    private LinearLayout mRecordingBar270;
    private RotateImageView mBtnCancelRecord90;
    private RotateImageView mBtnShootingRatio90;
    private RotateImageView mBtnWating90;
    private RotateImageView mBtnCancelRecord270;
    private RotateImageView mBtnShootingRatio270;
    private RotateImageView mBtnWating270;
    private RotateImageView mBtnBlackScreen90;
    private RotateImageView mBtnBlackScreen270;
    private RelativeLayout mSquareCameraLayout;
    private RelativeLayout mScreenCameraLayout;
    private RelativeLayout mLayoutSelectRecOrPhoto1;
    private RelativeLayout mLayoutSelectRecOrPhoto2;
    private int m_DisplayWidth;
    private int mTotalWidth = 0;
    private ImageView mImgFlashMVScreen;
    private ImageView mImgFlashMVSquare;
    private LinearLayout mLinearSeekbar;
    private LinearLayout mLinearSeekbar1;
    private LinearLayout mllAddMusic;
    private LinearLayout mllAddMusic1;
    private ExtButton m_btnBottomRight;
    private ExtButton m_btnBottomRightForSquare;
    private ExtButton m_btnBottomRightForLandscape;
    private ArrayList<MediaObject> mRecordVideoList = new ArrayList();
    private RecorderActivity.iff iListener;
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
    private TextView mTvMusicNameSquare;
    private int mCurrentEffectIndex = 0;
    private boolean hasJben_MR2 = false;
    private boolean enableLockScreen = false;
    private com.rd.veuisdk.inttt.doo faceUnityHandler;
    private boolean isScreen = true;
    private PreviewFrameLayout cameraPreview;
    private RelativeLayout cameraParent;
    private boolean bOnPrepred = false;
    private int mSquareTitlebarHeight = 0;
    private int mRecordOrientation = 0;
    private RecyclerView mRecyclerViewFilter;
    private Runnable mRunnableEffect = new Runnable() {
        public void run() {
            RecorderActivity.this.onCheckEffect();
        }
    };
    private Runnable runnablePause = new Runnable() {
        @SuppressLint("WrongConstant")
        public void run() {
            if (RecorderActivity.this.mSquareCameraLayout.getVisibility() == 0) {
                RecorderActivity.this.mBtnRecord1.setEnabled(true);
                RecorderActivity.this.pauseLiveRecordStream();
                RecorderActivity.this.mBtnRecord1.setBackgroundResource(drawable.btn_shutter_stop_record);
            } else {
                RecorderActivity.this.mBtnRecord.setEnabled(true);
                RecorderActivity.this.pauseLiveRecordStream();
                RecorderActivity.this.mBtnRecord.setBackgroundResource(drawable.btn_shutter_stop_record);
            }

        }
    };
    private Runnable runnableContinue = new Runnable() {
        @SuppressLint("WrongConstant")
        public void run() {
            if (RecorderActivity.this.mSquareCameraLayout.getVisibility() == 0) {
                RecorderActivity.this.mBtnRecord1.setEnabled(true);
                RecorderActivity.this.continueRecordStream();
                RecorderActivity.this.mBtnRecord1.setBackgroundResource(drawable.btn_record_n);
            } else {
                RecorderActivity.this.mBtnRecord.setEnabled(true);
                RecorderActivity.this.continueRecordStream();
                RecorderActivity.this.mBtnRecord.setBackgroundResource(drawable.btn_record_n);
            }

        }
    };
    private RecorderActivity.intt istopImp;
    private boolean bShowFitlerListLayout;
    private final int REQUEST_CONFIG = 265;
    private boolean isFrontCamera = true;
    private boolean canBeautiy = false;
    private int tempOrientation = 0;
    private final int VIDEO_OUT_ORIENTAION = 0;
    private int tempVideoOrientaion = 0;
    private TextView tvTimer;
    private TextView tvTimer1;
    private int curTotal;
    private boolean finishWithoutGate = false;
    private int totalTime = 0;
    private Handler handler = new Handler();
    private Runnable runnable = new Runnable() {
        @SuppressLint("WrongConstant")
        public void run() {
            if (RecorderActivity.this.mSquareCameraLayout.getVisibility() == 0) {
                if (RecorderActivity.this.mImgFlashMVSquare.isShown()) {
                    RecorderActivity.this.mImgFlashMVSquare.setVisibility(8);
                } else {
                    RecorderActivity.this.mImgFlashMVSquare.setVisibility(0);
                }

                RecorderActivity.this.handler.postDelayed(RecorderActivity.this.runnable, 500L);
            } else {
                if (RecorderActivity.this.mImgFlashMVScreen.isShown()) {
                    RecorderActivity.this.mImgFlashMVScreen.setVisibility(8);
                } else {
                    RecorderActivity.this.mImgFlashMVScreen.setVisibility(0);
                }

                RecorderActivity.this.handler.postDelayed(RecorderActivity.this.runnable, 500L);
            }

        }
    };
    private int even = 0;
    private OnClickListener onSwitchButtonClickListener = new OnClickListener() {
        public void onClick(View var1) {
            int var2 = var1.getId();
            if (var2 == id.lvSelectRec1) {
                RecorderActivity.this.curPosition = 1;
            } else if (var2 == id.lvSelectRec2) {
                RecorderActivity.this.curPosition = 1;
            } else if (var2 == id.lvSelectMV1) {
                RecorderActivity.this.curPosition = 0;
            } else if (var2 == id.lvSelectMV2) {
                RecorderActivity.this.curPosition = 0;
            } else if (var2 == id.lvSelectPhoto1) {
                RecorderActivity.this.curPosition = 2;
            } else if (var2 == id.lvSelectPhoto2) {
                RecorderActivity.this.curPosition = 2;
            }

            RecorderActivity.this.switchRecOrPhotoItemLayout();
            RecorderActivity.this.switchRecOrPhoto();
        }
    };
    private RotateImageView m_btnWaiting;
    private RotateImageView m_btnWaiting1;
    private boolean m_bIsWaiting = false;
    private int step = 5;
    private Handler mHandler = new Handler();
    private Runnable m_runnableWaiting = new Runnable() {
        @SuppressLint("WrongConstant")
        public void run() {
            if (RecorderActivity.this.m_bIsWaiting) {
                RecorderActivity.this.onToast(RecorderActivity.this.step);
                if (RecorderActivity.this.step-- < 1) {
                    RecorderActivity.this.finishWaitingRecord();
                    synchronized (RecorderActivity.this) {
                        if (RecorderActivity.this.bSelectPhoto) {
                            Size var2;
                            if (RecorderActivity.this.mSquareCameraLayout.getVisibility() == 0) {
                                var2 = com.rd.veuisdk.utils.intt.of(true);
                            } else {
                                var2 = com.rd.veuisdk.utils.intt.of(false);
                            }

                            if (null != var2) {
                                RecorderCore.screenshot(true, importt.This(importt.thing(), "PIC", "jpg"), var2.width, var2.height, 100);
                            }
                        } else {
                            RecorderActivity.this.onRecordButtonClick();
                        }
                    }
                } else {
                    RecorderActivity.this.mHandler.postDelayed(RecorderActivity.this.m_runnableWaiting, 1000L);
                }
            }

        }
    };
    private com.rd.veuisdk.ui.GlTouchView.doo glListener = new com.rd.veuisdk.ui.GlTouchView.doo() {
        public void This() {
            if (RecorderActivity.this.enableRecPhotoSwitch) {
                if (!RecorderActivity.this.mIsRecording && RecorderActivity.this.mRecordVideoList.size() == 0) {
                    if (RecorderActivity.this.curPosition == 1) {
                        if (RecorderActivity.this.hideMV) {
                            return;
                        }

                        RecorderActivity.this.curPosition = 0;
                    } else if (RecorderActivity.this.curPosition == 2) {
                        if (RecorderActivity.this.hideRec) {
                            if (RecorderActivity.this.hideMV) {
                                return;
                            }

                            RecorderActivity.this.curPosition = 0;
                        } else {
                            RecorderActivity.this.curPosition = 1;
                        }
                    }

                    RecorderActivity.this.switchRecOrPhotoItemLayout();
                    RecorderActivity.this.switchRecOrPhoto();
                }

            }
        }

        public void thing() {
            if (RecorderActivity.this.enableRecPhotoSwitch) {
                if (!RecorderActivity.this.mIsRecording && RecorderActivity.this.mRecordVideoList.size() == 0) {
                    if (RecorderActivity.this.curPosition == 1) {
                        if (RecorderActivity.this.hidePhoto) {
                            return;
                        }

                        RecorderActivity.this.curPosition = 2;
                    } else if (RecorderActivity.this.curPosition == 0) {
                        if (RecorderActivity.this.hideRec) {
                            if (RecorderActivity.this.hidePhoto) {
                                return;
                            }

                            RecorderActivity.this.curPosition = 2;
                        } else {
                            RecorderActivity.this.curPosition = 1;
                        }
                    }

                    RecorderActivity.this.switchRecOrPhotoItemLayout();
                    RecorderActivity.this.switchRecOrPhoto();
                }

            }
        }

        public void This(MotionEvent var1) {
            if (null != RecorderActivity.this.mRlFilterList && RecorderActivity.this.mRlFilterList.getHeight() > 100) {
                RecorderActivity.this.onFilterListCtrlClick();
            }

            RecorderCore.cameraAutoFocus();
        }

        public void thing(MotionEvent var1) {
        }

        public void This(boolean var1, double var2) {
            RecorderActivity.this.bLeftToRight = var1;
            RecorderActivity.this.onSureBg();
        }

        public void thing(boolean var1, double var2) {
            RecorderActivity.this.bLeftToRight = var1;
            if (null != RecorderActivity.this.mCameraEffectHandler) {
                if (RecorderActivity.this.mCameraEffectHandler.thing()) {
                    if (var1) {
                        RecorderCore.setLookupFilter(RecorderActivity.this.mCameraEffectHandler.This(RecorderActivity.this.mEffectLeftIndex), RecorderActivity.this.mCameraEffectHandler.This(RecorderActivity.this.mTempCurrentIndex), var2);
                    } else {
                        RecorderCore.setLookupFilter(RecorderActivity.this.mCameraEffectHandler.This(RecorderActivity.this.mTempCurrentIndex), RecorderActivity.this.mCameraEffectHandler.This(RecorderActivity.this.mEffectRightIndex), var2);
                    }
                } else if (var1) {
                    RecorderCore.setColorEffect(RecorderActivity.this.mCameraEffectHandler.This(RecorderActivity.this.mEffectLeftIndex), RecorderActivity.this.mCameraEffectHandler.This(RecorderActivity.this.mTempCurrentIndex), var2);
                } else {
                    RecorderCore.setColorEffect(RecorderActivity.this.mCameraEffectHandler.This(RecorderActivity.this.mTempCurrentIndex), RecorderActivity.this.mCameraEffectHandler.This(RecorderActivity.this.mEffectRightIndex), var2);
                }
            }

        }

        public void of() {
            if (RecorderActivity.this.bLeftToRight) {
                RecorderActivity.this.mCameraEffectHandler.thing(RecorderActivity.this.mEffectLeftIndex);
            } else {
                RecorderActivity.this.mCameraEffectHandler.thing(RecorderActivity.this.mEffectRightIndex);
            }

            RecorderActivity.this.onSureBg();
        }

        public void of(boolean var1, double var2) {
            RecorderActivity.this.bLeftToRight = var1;
            if (null != RecorderActivity.this.mCameraEffectHandler) {
                if (RecorderActivity.this.mCameraEffectHandler.thing()) {
                    if (!var1) {
                        RecorderCore.setLookupFilter(RecorderActivity.this.mCameraEffectHandler.This(RecorderActivity.this.mEffectLeftIndex), RecorderActivity.this.mCameraEffectHandler.This(RecorderActivity.this.mTempCurrentIndex), var2);
                    } else {
                        RecorderCore.setLookupFilter(RecorderActivity.this.mCameraEffectHandler.This(RecorderActivity.this.mTempCurrentIndex), RecorderActivity.this.mCameraEffectHandler.This(RecorderActivity.this.mEffectRightIndex), var2);
                    }
                } else if (!var1) {
                    RecorderCore.setColorEffect(RecorderActivity.this.mCameraEffectHandler.This(RecorderActivity.this.mEffectLeftIndex), RecorderActivity.this.mCameraEffectHandler.This(RecorderActivity.this.mTempCurrentIndex), var2);
                } else {
                    RecorderCore.setColorEffect(RecorderActivity.this.mCameraEffectHandler.This(RecorderActivity.this.mTempCurrentIndex), RecorderActivity.this.mCameraEffectHandler.This(RecorderActivity.this.mEffectRightIndex), var2);
                }
            }

        }

        public void darkness() {
            RecorderActivity.this.onSureBg();
            RecorderActivity.this.mCameraEffectHandler.thing(RecorderActivity.this.mTempCurrentIndex);
        }
    };
    private boolean bLeftToRight = false;
    private int mTempCurrentIndex = 0;
    private int mEffectRightIndex;
    private int mEffectLeftIndex;
    private LayoutParams photolp;
    private LayoutParams reclp;
    private LayoutParams mvlp;
    private final int ALBUM_REQUEST_CODE = 11;
    private VEOSDBuilder osd = null;

    public RecorderActivity() {
    }

    @SuppressLint("WrongConstant")
    public void onCreate(Bundle var1) {
        CoreUtils.hideVirtualBar(this);
        super.onCreate(var1);
        this.mCurrentEffectIndex = 0;
        this.hasJben_MR2 = CoreUtils.hasJELLY_BEAN_MR2();
        this.getWindow().addFlags(128);
        this.lastEnableBeauty = com.rd.veuisdk.utils.intt.thing();
        this.iListener = new RecorderActivity.iff();
        this.gotoEdit = this.getIntent().getBooleanExtra("action_to_edit", false);
        this.editResult = this.getIntent().getBooleanExtra("edit_camera_way", false);
        this.cameraConfig = SdkEntry.getSdkService().This();
        this.lastEnableBeauty = this.cameraConfig.enableBeauty;
        this.enableFrontMirror = this.cameraConfig.enableFrontMirror;
        RecorderCore.setPreviewCallBack((IRecorderPreivewCallBack) null);
        RecorderCore.setTextureCallBack((IRecorderTextureCallBack) null);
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
        if (this.cameraConfig.dafaultRearCamera) {
            this.isFrontCamera = false;
        } else {
            this.isFrontCamera = true;
        }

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

        this.setContentView(R.layout.main_camera);
        this.mRecyclerViewFilter = (RecyclerView) this.findViewById(id.recyclerViewFilter);
        this.mOrientationListener = new RecorderActivity.forr(this);
        if (CoreUtils.hasIceCreamSandwich()) {
            switchh.This(this).setOnSystemUiVisibilityChangeListener(new OnSystemUiVisibilityChangeListener() {
                @SuppressLint("WrongConstant")
                public void onSystemUiVisibilityChange(int var1) {
                    if (var1 != 2) {
                        RecorderActivity.this.mLayoutBlackScreen.setVisibility(8);
                    }

                }
            });
        }

        this.initLayouts();
        this.mRecordOrientation = 0;
        if (this.editResult) {
            this.mSquareCameraLayout.setVisibility(4);
            this.mScreenCameraLayout.setVisibility(0);
            this.isScreen = true;
            if (this.mUIType == 0) {
                this.mRecordOrientation = this.cameraConfig.orientation;
            } else if (this.mUIType == 1) {
                this.mRecordOrientation = this.cameraConfig.orientation;
            } else if (this.mUIType == 3) {
                this.mRecordOrientation = this.cameraConfig.orientation;
            }
        } else if (this.mUIType == 0) {
            this.mSquareCameraLayout.setVisibility(4);
            this.mScreenCameraLayout.setVisibility(0);
            this.isScreen = true;
            this.mRecordOrientation = this.cameraConfig.orientation;
        } else if (this.mUIType == 1) {
            this.mScreenCameraLayout.setVisibility(4);
            this.mSquareCameraLayout.setVisibility(0);
            this.isScreen = false;
            this.mRecordOrientation = this.cameraConfig.orientation;
        } else if (this.mUIType == 2) {
            this.mScreenCameraLayout.setVisibility(4);
            this.mSquareCameraLayout.setVisibility(0);
            this.mBtnShootingRatio1.setVisibility(8);
            this.isScreen = false;
        } else if (this.mUIType == 3) {
            this.mScreenCameraLayout.setVisibility(0);
            this.mSquareCameraLayout.setVisibility(4);
            this.mBtnShootingRatio.setVisibility(8);
            this.isScreen = true;
            this.mRecordOrientation = this.cameraConfig.orientation;
        }

        if (!this.hasJben_MR2) {
            this.mScreenCameraLayout.setVisibility(0);
            this.mSquareCameraLayout.setVisibility(4);
            this.mUIType = 3;
            this.isScreen = true;
            this.mRecordOrientation = this.cameraConfig.orientation;
        }

        this.goPreviewByCameraSizeMode();
        this.changeLayoutWithOrientation(0);
        if (this.editResult) {
            this.mGoTakePhotoMode = this.getIntent().getBooleanExtra("default_open_photo_mode", false);
            if (this.mGoTakePhotoMode) {
                this.glListener.thing();
            }
        }

        if (!this.hasJben_MR2) {
            this.mBtnShootingRatio.setVisibility(8);
            this.mBtnShootingRatio90.setVisibility(8);
            this.mBtnShootingRatio270.setVisibility(8);
        }

        this.faceUnityHandler = new com.rd.veuisdk.inttt.doo(this, (RadioGroup) this.findViewById(id.camare_filter_s), this.mRecyclerViewFilter, this.findViewById(id.camare_filter_layout), this.enableFace ? var2 : null, SdkEntry.getSdkService().I(), (View) null, (LinearLayout) this.findViewById(id.fuLayout), (LinearLayout) this.findViewById(id.fuLayout_parent), (LinearLayout) this.findViewById(id.filter_parent_layout), new com.rd.veuisdk.inttt.intt() {
            public void This(boolean var1) {
                if (RecorderActivity.this.bCameraPrepared && null != RecorderActivity.this.mCameraEffectHandler) {
                    if (RecorderActivity.this.mCameraEffectHandler.thing()) {
                        RecorderActivity.this.mCameraEffectHandler.This(var1);
                    } else {
                        List var2 = RecorderCore.getSupportedColorEffects();
                        RecorderActivity.this.mCameraEffectHandler.This(var1, RecorderActivity.this.mRecyclerViewFilter, var2, RecorderActivity.this.mCurrentEffectIndex);
                    }
                }

            }
        });

        if (this.hasJben_MR2 && this.enableFace) {
            this.faceUnityHandler.mine();
        }

        if (this.mUIType == 3 || this.mUIType == 1 || this.mUIType == 0) {
            this.onCheckLock(this.mUIType == 1 || this.mUIType == 2);
        }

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

    @SuppressLint("WrongConstant")
    public void setRequestedOrientation(int var1) {
        super.setRequestedOrientation(1);
    }

    private void initCameraLayout() {
        if (null != this.faceUnityHandler) {
            this.faceUnityHandler.This(true);
        }

        if (null == this.cameraParent) {
            this.cameraParent = (RelativeLayout) this.findViewById(id.cameraParentLayout);
            this.cameraPreview = (PreviewFrameLayout) this.findViewById(id.cameraPreviewLayout);
            this.mFocusFrameLayout = (PreviewFrameLayout) this.findViewById(id.focus_frame_layout);
            this.mFocusFrameLayout.setAspectRatio(1.2000000476837158D);
            this.mSquareTitlebarHeight = this.getResources().getDimensionPixelSize(dimen.record_titlebar_height);
        }

        android.widget.FrameLayout.LayoutParams var1 = new android.widget.FrameLayout.LayoutParams(-1, -2);
        Size var2;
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

        if (null != this.faceUnityHandler) {
            this.faceUnityHandler.This(false);
        }

    }

    private void onInitializeScreenRecorder() {
        this.switchRecOrPhotoItemLayout();
        this.switchRecOrPhoto();
        if (RecorderCore.isRegistedOsd()) {
            RecorderCore.registerOSD((OSDBuilder) null);
        }

        this.isScreen = true;
        this.initCameraLayout();
    }

    private void onRegisterOsd() {
        if (RecorderCore.isRegistedOsd()) {
            RecorderCore.registerOSD((OSDBuilder) null);
        }

        if (this.enableWatermark) {
            this.osd = SdkEntry.This(this, !this.isScreen);
            if (null != this.osd) {
                this.osd.setOSDState(OSDState.header);
                RecorderCore.registerOSD(this.osd);
            }
        }

    }

    private void setRecordOSDProgress(int var1) {
        if (null != this.osd && var1 >= this.osdHeader && this.osd.mState != OSDState.end) {
            if (this.osd.mState != OSDState.recording) {
                this.osd.setOSDState(OSDState.recording);
            }

            this.osd.recorderTime = var1;
        }

    }

    private void onInitializeSquareRecorder() {
        this.switchRecOrPhotoItemLayout();
        this.switchRecOrPhoto();
        RecorderCore.registerOSD((OSDBuilder) null);
        this.isScreen = false;
        this.initCameraLayout();
    }

    @SuppressLint("WrongConstant")
    public void onRequestPermissionsResult(int var1, String[] var2, int[] var3) {
        switch (var1) {
            case 1:
                for (int var4 = 0; var4 < var2.length; ++var4) {
                    if (var3[var4] != 0) {
                        if (var2[var4] == "android.permission.CAMERA") {
                            this.onAutoToast((String) null, this.getString(string.permission_camera_error));
                        } else {
                            this.onAutoToast((String) null, this.getString(string.permission_audio_error));
                        }

                        this.finish();
                        return;
                    }

                    if (this.mSquareCameraLayout.getVisibility() == 0) {
                        this.onInitializeSquareRecorder();
                    } else {
                        this.onInitializeScreenRecorder();
                    }
                }
            default:
        }
    }

    protected void onStart() {
        super.onStart();
        if (!ImageManager.hasStorage()) {
            Dialog var1 = returnn.This(this, string.app_name, string.record_no_external_storage, 17039360, new android.content.DialogInterface.OnClickListener() {
                public void onClick(DialogInterface var1, int var2) {
                    RecorderActivity.this.finish();
                }
            }, -1, (android.content.DialogInterface.OnClickListener) null);
            var1.setCancelable(false);
            var1.setCanceledOnTouchOutside(false);
        }

    }

    @SuppressLint("WrongConstant")
    protected void onResume() {
        CoreUtils.hideVirtualBar(this);
        if (null != this.faceUnityHandler) {
            this.faceUnityHandler.This(false);
        }

        try {
            this.mLayoutBlackScreen.setVisibility(4);
            this.mBtnSwitchCamera.setVisibility(0);
            this.mBtnSwitchCamera.postDelayed(new Runnable() {
                public void run() {
                    RecorderActivity.this.checkFlashMode();
                }
            }, 300L);
            if (!this.enableLockScreen) {
                this.mOrientationListener.enable();
            }

            if (com.rd.veuisdk.utils.intt.be()) {
                com.rd.veuisdk.utils.intt.thing(true);
            }
        } catch (Exception var2) {
        }

        super.onResume();
    }

    public void onPause() {
        this.mOrientationListener.disable();
        synchronized (this) {
            if (this.mIsRecording) {
                this.stopLiveOrRecordStream(false);
            }
        }

        super.onPause();
        if (null != this.faceUnityHandler) {
            this.faceUnityHandler.I();
        }

        if (null != this.mHandler && null != this.m_runnableWaiting) {
            this.mHandler.removeCallbacks(this.m_runnableWaiting);
        }

        this.mBtnConfig.setEnabled(true);
        this.mBtnConfig1.setEnabled(true);
    }

    protected void onStop() {
        super.onStop();
        if (null != this.mHandler) {
            this.mHandler.removeCallbacks(this.mRunnableEffect);
            if (null != this.m_runnableWaiting) {
                this.mHandler.removeCallbacks(this.m_runnableWaiting);
            }

            if (null != this.runnable) {
                this.handler.removeCallbacks(this.runnable);
            }
        }

    }

    protected void onDestroy() {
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
        if (null != this.mCameraEffectHandler) {
            this.mCameraEffectHandler.This();
            this.mCameraEffectHandler = null;
        }

        if (null != this.faceUnityHandler) {
            this.faceUnityHandler.From();
            this.faceUnityHandler.acknowledge();
            this.faceUnityHandler = null;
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
    }

    public void onBackPressed() {
        if (this.m_bIsWaiting) {
            this.cancelWaitingRecord();
        } else {
            ThreadPoolUtils.execute(new Runnable() {
                public void run() {
                    RecorderActivity.this.gotoEdit = false;
                    RecorderActivity.this.stopLiveOrRecordStream(false);
                    Iterator var1 = RecorderActivity.this.mRecordVideoList.iterator();

                    while (var1.hasNext()) {
                        MediaObject var2 = (MediaObject) var1.next();
                        switchh.This(var2.getMediaPath());
                    }

                    switchh.This(RecorderActivity.this.mLocalSaveFileNameStr);
                }
            });
            this.finish();
        }
    }

    protected void setOrientationIndicator(int var1) {
        this.tempOrientation = var1;
        this.tempVideoOrientaion = var1;
        RecorderCore.setOrientation(var1);
        Rotatable[] var2 = new Rotatable[]{this.mSelectMV1, this.mSelectRec1, this.mSelectPhoto1, this.mRecordRRL, this.mBtnBeauty, this.m_btnWaiting, this.mBtnSwitchCamera, this.mBtnFlashModeCtrl, this.mBtnBottomLeft, this.mBtnCancelRecord, this.mRlFilterList, this.m_btnBottomRightForLandscape, this.m_btnBottomRight, this.m_btnBlackScreen, this.mTimerTv, this.mBtnCancelRecord90, this.mBtnShootingRatio90, this.mBtnWating90, this.mBtnCancelRecord270, this.mBtnShootingRatio270, this.mBtnWating270, this.mBtnBlackScreen90, this.mBtnBlackScreen270};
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
        }

    }

    @SuppressLint("WrongConstant")
    private void changeLayoutWithOrientation(int var1) {
        int var2 = CoreUtils.dip2px(this, 30.0F);
        LayoutParams var3;
        LayoutParams var4;
        LayoutParams var5;
        LayoutParams var6;
        if (var1 == 90) {
            this.mRecordingCameraMoreBar.setVisibility(4);
            var3 = new LayoutParams(-2, -2);
            var3.addRule(11);
            var3.addRule(12);
            var3.bottomMargin = var2;
            var3.leftMargin = 0;
            var3.rightMargin = var2;
            this.mBtnBottomLeftLayout.setLayoutParams(var3);
            this.mBtnBottomRight.setVisibility(8);
            var4 = new LayoutParams(CoreUtils.dip2px(this, 45.0F), CoreUtils.dip2px(this, 45.0F));
            var4.addRule(9);
            var4.addRule(12);
            var4.leftMargin = CoreUtils.dip2px(this, 72.0F);
            var4.rightMargin = 0;
            var4.bottomMargin = CoreUtils.dip2px(this, 30.0F);
            var5 = new LayoutParams(-2, -2);
            var5.addRule(9);
            var5.addRule(12);
            var5.bottomMargin = var2;
            var5.leftMargin = var2;
            var5.rightMargin = 0;
            this.mBtnBottomRightForLandscape.setLayoutParams(var5);
            this.mBtnBottomRightForLandscape.setVisibility(0);
            this.mRllivingBar0.setVisibility(8);
            this.mRecordingBar90.setVisibility(0);
            this.mRecordingBar270.setVisibility(8);
            var6 = new LayoutParams(-2, -2);
            var6.addRule(9);
            var6.topMargin = CoreUtils.dip2px(this, 200.0F);
            var6.rightMargin = CoreUtils.dip2px(this, 0.0F);
            this.mTimerTv.setLayoutParams(var6);
            ((TextView) this.findViewById(id.tvItembtnSelectMVCaption2)).setText(this.getString(string.m_short_mv, new Object[]{this.mMVMaxTime / 1000}));
            ((TextView) this.findViewById(id.tvItembtnSelectMVCaption1)).setText(this.getString(string.m_short_mv, new Object[]{this.mMVMaxTime / 1000}));
        } else {
            LayoutParams var7;
            if (var1 == 270) {
                this.mRecordingCameraMoreBar.setVisibility(4);
                var3 = new LayoutParams(-2, -2);
                var3.addRule(9);
                var3.addRule(12);
                var3.bottomMargin = var2;
                var3.leftMargin = var2;
                var3.rightMargin = 0;
                this.mBtnBottomLeftLayout.setLayoutParams(var3);
                this.mBtnBottomRight.setVisibility(8);
                int var8 = CoreUtils.dip2px(this, 45.0F);
                var5 = new LayoutParams(var8, var8);
                var5.addRule(11);
                var5.addRule(12);
                var5.leftMargin = 0;
                var5.rightMargin = CoreUtils.dip2px(this, 72.0F);
                var5.bottomMargin = var2;
                var6 = new LayoutParams(-2, -2);
                var6.addRule(11);
                var6.addRule(12);
                var6.bottomMargin = var2;
                var6.leftMargin = 0;
                var6.rightMargin = var2;
                this.mBtnBottomRightForLandscape.setLayoutParams(var6);
                this.mBtnBottomRightForLandscape.setVisibility(0);
                this.mRllivingBar0.setVisibility(8);
                this.mRecordingBar90.setVisibility(8);
                this.mRecordingBar270.setVisibility(0);
                var7 = new LayoutParams(-2, -2);
                var7.addRule(11);
                var7.topMargin = CoreUtils.dip2px(this, 200.0F);
                var7.rightMargin = CoreUtils.dip2px(this, 0.0F);
                this.mTimerTv.setLayoutParams(var7);
                ((TextView) this.findViewById(id.tvItembtnSelectMVCaption2)).setText(this.getString(string.m_short_mv, new Object[]{this.mMVMaxTime / 1000}));
                ((TextView) this.findViewById(id.tvItembtnSelectMVCaption1)).setText(this.getString(string.m_short_mv, new Object[]{this.mMVMaxTime / 1000}));
            } else if (var1 == 0) {
                var3 = new LayoutParams(-2, -2);
                var3.addRule(9);
                var3.addRule(12);
                var3.bottomMargin = var2;
                var3.leftMargin = var2;
                var3.rightMargin = 0;
                this.mBtnBottomLeftLayout.setLayoutParams(var3);
                var4 = new LayoutParams(-2, -2);
                var4.addRule(11);
                var4.addRule(12);
                var4.bottomMargin = var2;
                var4.leftMargin = 0;
                var4.rightMargin = var2;
                this.mBtnBottomRight.setLayoutParams(var4);
                if (this.mLayoutSelectRecOrPhoto1.getVisibility() == 0) {
                }

                this.mBtnBottomRight.setVisibility(0);
                var5 = new LayoutParams(-2, -2);
                var5.addRule(11);
                var5.addRule(12);
                var5.bottomMargin = var2;
                var5.leftMargin = 0;
                var5.rightMargin = CoreUtils.dip2px(this, 72.0F);
                var6 = new LayoutParams(-2, -2);
                var6.addRule(11);
                var6.addRule(12);
                var6.bottomMargin = var2;
                var6.leftMargin = 0;
                var6.rightMargin = var2;
                this.mBtnBottomRightForLandscape.setLayoutParams(var6);
                this.mBtnBottomRightForLandscape.setVisibility(8);
                this.mRllivingBar0.setVisibility(0);
                this.mRecordingBar90.setVisibility(8);
                this.mRecordingBar270.setVisibility(8);
                var7 = new LayoutParams(-2, -2);
                var7.addRule(9);
                var7.leftMargin = CoreUtils.dip2px(this, 8.0F);
                var7.topMargin = CoreUtils.dip2px(this, 12.0F);
                this.mTimerTv.setLayoutParams(var7);
                ((TextView) this.findViewById(id.tvItembtnSelectMVCaption2)).setText(this.getString(string.m_short_mv_no_line, new Object[]{this.mMVMaxTime / 1000}));
                ((TextView) this.findViewById(id.tvItembtnSelectMVCaption1)).setText(this.getString(string.m_short_mv_no_line, new Object[]{this.mMVMaxTime / 1000}));
            }
        }

    }

    private void startOpenCamGate() {
        if (!this.bCameraPrepared) {
            if (null != this.mDlgCameraFailed) {
                this.mDlgCameraFailed.dismiss();
                this.mDlgCameraFailed = null;
            }

            Animation var1 = AnimationUtils.loadAnimation(this, anim.slide_out_to_top);
            var1.setFillAfter(true);
            Animation var2 = AnimationUtils.loadAnimation(this, anim.slide_down_out);
            var2.setFillAfter(true);
            this.mIvOpenCamAnimTop.startAnimation(var1);
            this.mIvOpenCamAnimBottom.startAnimation(var2);
            this.bCameraPrepared = true;
        }
    }

    private void finishCamGate() {
        int var1 = this.getWindowManager().getDefaultDisplay().getHeight();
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
                RecorderActivity.super.finish();
                RecorderActivity.this.overridePendingTransition(0, 0);
            }
        }, 300L);
    }

    synchronized void startLiveOrRecordStream() {
        this.runOnUiThread(new Runnable() {
            @SuppressLint("WrongConstant")
            public void run() {
                RecorderActivity.this.onRegisterOsd();
                if (RecorderActivity.this.mSquareCameraLayout.getVisibility() == 0) {
                    RecorderActivity.this.mLocalSaveFileNameStr = importt.thisss();
                    RecorderCore.setOrientation(RecorderActivity.this.tempVideoOrientaion);

                    try {
                        RecorderCore.startRecord(RecorderActivity.this.mLocalSaveFileNameStr);
                    } catch (Exception var3) {
                        var3.printStackTrace();
                    }
                } else {
                    RecorderActivity.this.mLocalSaveFileNameStr = importt.thisss();
                    RecorderCore.setOrientation(RecorderActivity.this.tempVideoOrientaion);

                    try {
                        RecorderCore.startRecord(RecorderActivity.this.mLocalSaveFileNameStr);
                    } catch (Exception var2) {
                        var2.printStackTrace();
                    }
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
                var1 = this.getString(string.camera_min_limit_text, new Object[]{String.valueOf(this.mVideoMinTime / 1000)});
                this.onAutoToast("", var1);
                return;
            }
        } else if (this.curPosition == 0 && this.isInMin()) {
            var1 = this.getString(string.camera_min_limit_text, new Object[]{String.valueOf(this.mMVMinTime / 1000)});
            this.onAutoToast("", var1);
            return;
        }

        if ((this.curPosition == 1 || this.curPosition == 0) && this.curTotal < 800) {
            var1 = this.getString(string.camera_min_limit_text, new Object[]{String.valueOf(0.8D)});
            this.onAutoToast("", var1);
        } else {
            if (this.enableWatermark) {
                if (this.startTrailer) {
                    this.saveMedia();
                } else {
                    this.startTrailer = true;
                    if (this.trailerTime > 0 || this.osdEnd > 0) {
                        if (null != this.osd) {
                            this.osd.setOSDState(OSDState.end);
                        }

                        returnn.This(this, (String) null);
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
        SdkEntry.This(this, var4, this.getIntent());
        this.finish();
    }

    private void doSaveAndGoEdit() {
        if (this.mRecordVideoList.size() == 1) {
            this.gotoEdit((MediaObject) this.mRecordVideoList.get(0));
        } else {
            this.mLocalSaveFileNameStr = importt.thisss();
            this.fastSave(new RecorderActivity.doo() {
                public void This(int var1) {
                    returnn.This();
                    RecorderActivity.this.onCheckRDEncypt(RecorderActivity.this.mLocalSaveFileNameStr);
                    if (var1 >= VirtualVideo.RESULT_SUCCESS) {
                        try {
                            RecorderActivity.this.gotoEdit(VirtualVideo.createScene().addMedia(RecorderActivity.this.mLocalSaveFileNameStr));
                        } catch (InvalidArgumentException var3) {
                            var3.printStackTrace();
                        }
                    } else {
                        RecorderActivity.this.gotoEdit((MediaObject) RecorderActivity.this.mRecordVideoList.get(0));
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
            this.setResult(-1, var1);
            this.finish();
        } else {
            this.onBackPressed();
        }

    }

    private void saveMediaMultiShoot() {
        if (this.mRecordVideoList.size() == 1) {
            this.mLocalSaveFileNameStr = ((MediaObject) this.mRecordVideoList.get(0)).getMediaPath();
            if (!TextUtils.isEmpty(this.mLocalSaveFileNameStr)) {
                try {
                    this.onCheckRDEncypt(this.mLocalSaveFileNameStr);
                    this.doSaveAlbum(this.mLocalSaveFileNameStr);
                    this.onAutoToast("", this.getString(string.video_save_success));
                } catch (Exception var2) {
                }
            } else {
                this.onAutoToast("", this.getString(string.video_save_failed));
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
        this.fastSave(new RecorderActivity.doo() {
            public void This(int var1) {
                returnn.This();
                RecorderActivity.this.onCheckRDEncypt(RecorderActivity.this.mLocalSaveFileNameStr);
                Iterator var2;
                MediaObject var3;
                if (var1 >= VirtualVideo.RESULT_SUCCESS) {
                    var2 = RecorderActivity.this.mRecordVideoList.iterator();

                    while (var2.hasNext()) {
                        var3 = (MediaObject) var2.next();
                        switchh.This(var3.getMediaPath());
                    }

                    RecorderActivity.this.doSaveAlbum(RecorderActivity.this.mLocalSaveFileNameStr);
                    if (!TextUtils.isEmpty(RecorderActivity.this.mLocalSaveFileNameStr)) {
                        RecorderActivity.this.doSaveAlbum(RecorderActivity.this.mLocalSaveFileNameStr);
                        RecorderActivity.this.onAutoToast("", RecorderActivity.this.getString(string.video_save_success));
                    } else {
                        RecorderActivity.this.onAutoToast("", RecorderActivity.this.getString(string.video_save_failed));
                    }
                } else {
                    var2 = RecorderActivity.this.mRecordVideoList.iterator();

                    while (var2.hasNext()) {
                        var3 = (MediaObject) var2.next();
                        if (!var3.equals(RecorderActivity.this.mRecordVideoList.get(0))) {
                            switchh.This(var3.getMediaPath());
                        }
                    }
                }

                RecorderActivity.this.resetVideo();
            }
        });
    }

    private void onSingleVideoSavedEndGoResultSize1() {
        this.finishCamGate();
        this.mLocalSaveFileNameStr = ((MediaObject) this.mRecordVideoList.get(0)).getMediaPath();
        if (!TextUtils.isEmpty(this.mLocalSaveFileNameStr)) {
            this.onSaveSuccessed();
        }

    }

    private void onSingleVideoSavedEndGoResultMore() {
        this.mLocalSaveFileNameStr = importt.thisss();
        this.fastSave(new RecorderActivity.doo() {
            public void This(int var1) {
                returnn.This();
                RecorderActivity.this.onCheckRDEncypt(RecorderActivity.this.mLocalSaveFileNameStr);
                if (var1 >= VirtualVideo.RESULT_SUCCESS) {
                    RecorderActivity.this.runOnUiThread(new Runnable() {
                        public void run() {
                            RecorderActivity.this.finishCamGate();
                            Iterator var1 = RecorderActivity.this.mRecordVideoList.iterator();

                            while (var1.hasNext()) {
                                MediaObject var2 = (MediaObject) var1.next();
                                switchh.This(var2.getMediaPath());
                            }

                            if (!TextUtils.isEmpty(RecorderActivity.this.mLocalSaveFileNameStr)) {
                                RecorderActivity.this.onSaveSuccessed();
                            }

                        }
                    });
                } else {
                    Iterator var2 = RecorderActivity.this.mRecordVideoList.iterator();

                    while (var2.hasNext()) {
                        MediaObject var3 = (MediaObject) var2.next();
                        if (!var3.equals(RecorderActivity.this.mRecordVideoList.get(0))) {
                            switchh.This(var3.getMediaPath());
                        }
                    }

                    RecorderActivity.this.onSingleVideoSavedEndGoResultSizeBiggerFailed();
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

            this.setResult(-1, var1);
            this.finish();
        } else {
            SdkEntryHandler.This().This(this, this.mLocalSaveFileNameStr);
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
        this.setResult(-1, var1);
        this.finish();
    }

    private void onSingleVideoSavedEndGoResultSizeBiggerFailed() {
        if (this.editResult) {
            this.goToEditResult();
        } else if (!this.mUseMultiShoot) {
            Intent var1 = new Intent();
            var1.putExtra("intent_key_picture_path", this.mLocalSavePicNameStr);
            var1.putExtra("intent_key_video_path", ((MediaObject) this.mRecordVideoList.get(0)).getMediaPath());
            this.backUseMvEdit(var1);
            this.backBeauty(var1);
            this.setResult(-1, var1);
            this.finish();
        } else {
            this.onBackPressed();
        }

    }

    private void onSingleVideoSavedEndGoResultSize0() {
        if (this.editResult) {
            this.goToEditResult();
        } else if (!this.mUseMultiShoot) {
            Intent var1 = new Intent();
            var1.putExtra("intent_key_picture_path", this.mLocalSavePicNameStr);
            this.backBeauty(var1);
            this.setResult(-1, var1);
            this.finish();
        } else {
            this.onBackPressed();
        }

    }

    @SuppressLint("WrongConstant")
    private void addView_Red() {
        ImageView var1 = new ImageView(this);
        var1.setBackgroundColor(this.getResources().getColor(color.linear_seekbar_color));
        android.widget.LinearLayout.LayoutParams var2 = new android.widget.LinearLayout.LayoutParams(CoreUtils.dip2px(this, 1.0F), -1);
        var1.setLayoutParams(var2);
        if (this.mSquareCameraLayout.getVisibility() == 0) {
            this.mLinearSeekbar1.addView(var1);
        } else {
            this.mLinearSeekbar.addView(var1);
        }

    }

    @SuppressLint("WrongConstant")
    private void addView_black() {
        ImageView var1 = new ImageView(this);
        var1.setBackgroundColor(-16777216);
        android.widget.LinearLayout.LayoutParams var2 = new android.widget.LinearLayout.LayoutParams(CoreUtils.dip2px(this, 1.0F), -1);
        var1.setLayoutParams(var2);
        if (this.mSquareCameraLayout.getVisibility() == 0) {
            this.mLinearSeekbar1.addView(var1);
        } else {
            this.mLinearSeekbar.addView(var1);
        }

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

        this.istopImp = new RecorderActivity.intt(var1);
        this.mHandler.post(this.istopImp);
    }

    private synchronized void setLiveStreamStatus(final Boolean var1) {
        this.runOnUiThread(new Runnable() {
            @SuppressLint("WrongConstant")
            public void run() {
                RecorderActivity.this.mIsRecording = var1;
                if (!RecorderActivity.this.startTrailer) {
                    if (RecorderActivity.this.mIsRecording) {
                        if (SdkEntry.getSdkService().This().enablePlayMusic && !RecorderActivity.this.mAudioPlayer.isPlaying() && RecorderActivity.this.mAudioMusic != null) {
                            RecorderCore.enableMixAudio(true);
                            if (RecorderActivity.this.isPause) {
                                RecorderActivity.this.mAudioPlayer.start();
                                RecorderActivity.this.isPause = false;
                            } else {
                                RecorderActivity.this.mAudioPlayer.seekTo(RecorderActivity.this.mAudioMusic.of());
                                RecorderActivity.this.mAudioPlayer.start();
                            }
                        }
                    } else if (SdkEntry.getSdkService().This().enablePlayMusic && RecorderActivity.this.mAudioPlayer.isPlaying()) {
                        RecorderActivity.this.mAudioPlayer.pause();
                        RecorderActivity.this.isPause = true;
                    }

                    List var1x;
                    if (RecorderActivity.this.mSquareCameraLayout.getVisibility() == 0) {
                        if (RecorderActivity.this.mIsRecording) {
                            RecorderActivity.this.buttonState = 1;
                            RecorderActivity.this.m_btnBottomRightForSquare.setBackgroundResource(drawable.camera_sure_button);
                            RecorderActivity.this.mBtnBottomLeftForSquare.setBackgroundResource(drawable.camera_face_button);
                        } else {
                            RecorderActivity.this.buttonState = 2;
                            RecorderActivity.this.m_btnBottomRightForSquare.setBackgroundResource(drawable.camera_sure_button);
                            RecorderActivity.this.mBtnBottomLeftForSquare.setBackgroundResource(drawable.camera_delete_button);
                        }

                        RecorderActivity.this.m_btnBottomRightForSquare.setVisibility(0);
                        if (RecorderActivity.this.mIsRecording) {
                            RecorderActivity.this.mBtnRecord1.setBackgroundResource(drawable.btn_record_n);
                        } else {
                            RecorderActivity.this.mBtnRecord1.setBackgroundResource(drawable.btn_shutter_stop_record);
                        }

                        RecorderActivity.this.mBtnRecord1.setEnabled(true);
                        if (RecorderActivity.this.mIsRecording) {
                            var1x = RecorderCore.getSupportedColorEffects();
                            RecorderActivity.this.mBtnBottomLeftForSquare.setEnabled(RecorderActivity.this.mUseMediaRecorder && var1x != null && var1x.size() >= 2);
                            if (!RecorderActivity.this.mBtnBottomLeftForSquare.isEnabled()) {
                                RecorderActivity.this.onFilterListCtrlClick();
                            }
                        } else {
                            RecorderActivity.this.mBtnBottomLeftForSquare.setEnabled(true);
                        }
                    } else {
                        if (RecorderActivity.this.mIsRecording) {
                            RecorderActivity.this.buttonState = 1;
                            RecorderActivity.this.m_btnBottomRight.setBackgroundResource(drawable.camera_sure_button);
                            RecorderActivity.this.mBtnBottomLeft.setBackgroundResource(drawable.camera_face_button);
                            RecorderActivity.this.m_btnBottomRightForLandscape.setBackgroundResource(drawable.camera_sure_button);
                        } else {
                            RecorderActivity.this.buttonState = 2;
                            RecorderActivity.this.m_btnBottomRight.setBackgroundResource(drawable.camera_sure_button);
                            RecorderActivity.this.mBtnBottomLeft.setBackgroundResource(drawable.camera_delete_button);
                            RecorderActivity.this.m_btnBottomRightForLandscape.setBackgroundResource(drawable.camera_sure_button);
                        }

                        RecorderActivity.this.m_btnBottomRight.setVisibility(0);
                        RecorderActivity.this.m_btnBottomRightForLandscape.setVisibility(0);
                        if (RecorderActivity.this.mIsRecording) {
                            RecorderActivity.this.mBtnRecord.setBackgroundResource(drawable.btn_record_n);
                            RecorderActivity.this.m_btnBlackScreen.setVisibility(0);
                        } else {
                            RecorderActivity.this.mBtnRecord.setBackgroundResource(drawable.btn_shutter_stop_record);
                        }

                        RecorderActivity.this.mBtnRecord.setEnabled(true);
                        if (RecorderActivity.this.mIsRecording) {
                            var1x = RecorderCore.getSupportedColorEffects();
                            RecorderActivity.this.mBtnBottomLeft.setEnabled(RecorderActivity.this.mUseMediaRecorder && var1x != null && var1x.size() >= 2);
                            if (!RecorderActivity.this.mBtnBottomLeft.isEnabled()) {
                                RecorderActivity.this.onFilterListCtrlClick();
                            }
                        } else {
                            RecorderActivity.this.mBtnBottomLeft.setEnabled(true);
                        }
                    }

                    RecorderActivity.this.checkFlashMode();
                    RecorderActivity.this.InitBtnBlack();
                    RecorderActivity.this.InitBtnShootingRatio();
                }
            }
        });
    }

    private void checkFlashMode() {
        if (!RecorderCore.isFaceFront()) {
            this.isFrontCamera = false;
            this.mBtnFlashModeCtrl1.setSelected(RecorderCore.getFlashMode());
            this.mBtnFlashModeCtrl1.setEnabled(true);
            this.mBtnFlashModeCtrl1.setImageResource(drawable.camera_flash_status);
        } else {
            this.isFrontCamera = true;
            this.mBtnFlashModeCtrl1.setEnabled(false);
            this.mBtnFlashModeCtrl1.setImageResource(drawable.camare_flare_un);
        }

        if (!RecorderCore.isFaceFront()) {
            this.isFrontCamera = false;
            this.mBtnFlashModeCtrl.setSelected(RecorderCore.getFlashMode());
            this.mBtnFlashModeCtrl.setEnabled(true);
            this.mBtnFlashModeCtrl.setImageResource(drawable.camera_flash_status);
        } else {
            this.isFrontCamera = true;
            this.mBtnFlashModeCtrl.setEnabled(false);
            this.mBtnFlashModeCtrl.setImageResource(drawable.camare_flare_un);
        }

    }

    private void initCameraFilterListItems() {
        if (null == this.mCameraEffectHandler) {
            this.mCameraEffectHandler = new com.rd.veuisdk.doo(this, this.cameraConfig.fitlerUrl, new com.rd.veuisdk.doo.dooo() {
                public void This(int var1, boolean var2) {
                    RecorderActivity.this.mCurrentEffectIndex = var1;
                    RecorderActivity.this.onCheckEffect();
                }
            });
        }

        if (this.mCameraEffectHandler.thing()) {
            this.mCameraEffectHandler.This(this.faceUnityHandler.This(), this.mRecyclerViewFilter, (List) null, this.mCurrentEffectIndex);
        } else {
            List var1 = RecorderCore.getSupportedColorEffects();
            this.mCameraEffectHandler.This(this.faceUnityHandler.This(), this.mRecyclerViewFilter, var1, this.mCurrentEffectIndex);
        }

    }

    private void onCheckEffect() {
        if (null != this.mCameraEffectHandler) {
            String var1 = this.mCameraEffectHandler.This(this.mCurrentEffectIndex);
            if (var1.startsWith("/")) {
                RecorderCore.setLookFilter(var1);
            } else {
                RecorderCore.setColorEffect(var1);
            }
        }

    }

    @SuppressLint("WrongConstant")
    protected void onFilterListCtrlClick() {
        if (null != this.faceUnityHandler) {
            this.faceUnityHandler.This(this.tempOrientation);
        }

        final android.view.ViewGroup.LayoutParams var2 = this.mRlFilterList.getLayoutParams();
        if (var2.height == 0) {
            if (this.mBtnBottomLeft.getVisibility() != 0 || !this.mBtnBottomLeft.isEnabled()) {
                return;
            }

            var2.height = -2;
            this.mRlFilterList.setLayoutParams(var2);
            this.bShowFitlerListLayout = true;
        } else {
            this.bShowFitlerListLayout = false;
        }

        TranslateAnimation var1;
        if (!this.bShowFitlerListLayout) {
            if (this.mOrientationCompensation == 90) {
                var1 = new TranslateAnimation(1, 0.0F, 1, 1.0F, 1, 0.0F, 1, 0.0F);
            } else if (this.mOrientationCompensation == 270) {
                var1 = new TranslateAnimation(1, 0.0F, 1, -1.0F, 1, 0.0F, 1, 0.0F);
            } else {
                var1 = new TranslateAnimation(1, 0.0F, 1, 0.0F, 1, 0.0F, 1, 1.0F);
            }
        } else if (this.mOrientationCompensation == 90) {
            var1 = new TranslateAnimation(1, 1.0F, 1, 0.0F, 1, 0.0F, 1, 0.0F);
        } else if (this.mOrientationCompensation == 270) {
            var1 = new TranslateAnimation(1, -1.0F, 1, 0.0F, 1, 0.0F, 1, 0.0F);
        } else {
            var1 = new TranslateAnimation(1, 0.0F, 1, 0.0F, 1, 1.0F, 1, 0.0F);
        }

        var1.setAnimationListener(new AnimationListener() {
            public void onAnimationStart(Animation var1) {
                if (RecorderActivity.this.bShowFitlerListLayout) {
                    RecorderActivity.this.mCameraEffectHandler.This(RecorderActivity.this.faceUnityHandler.This());
                }

            }

            public void onAnimationRepeat(Animation var1) {
            }

            public void onAnimationEnd(Animation var1) {
                if (!RecorderActivity.this.bShowFitlerListLayout) {
                    var2.height = 0;
                    RecorderActivity.this.mRlFilterList.setLayoutParams(var2);
                }

            }
        });
        var1.setDuration(800L);
        this.mRlFilterList.clearAnimation();
        var1.setFillEnabled(true);
        var1.setFillAfter(true);
        this.mRlFilterList.startAnimation(var1);
        if (this.bShowFitlerListLayout) {
        }

        var1 = null;
        this.onOrientationFilter();
    }

    @SuppressLint("WrongConstant")
    protected void onRecordButtonClick() {
        if (this.mSquareCameraLayout.getVisibility() == 0) {
            this.mBtnRecord1.setEnabled(false);
            if (!bytee.thing(publicc.This())) {
                this.onAutoToast("", this.getString(string.sd_not_enough_record));
            } else {
                ThreadPoolUtils.execute(new ThreadPoolRunnable() {
                    public void onBackground() {
                        synchronized (this) {
                            if (!RecorderActivity.this.mIsRecording) {
                                RecorderActivity.this.startLiveOrRecordStream();
                            } else {
                                RecorderActivity.this.stopLiveOrRecordStream(false);
                            }

                        }
                    }
                });
            }
        } else {
            this.mBtnRecord.setEnabled(false);
            if (!bytee.thing(publicc.This())) {
                this.onAutoToast("", this.getString(string.sd_not_enough_record));
            } else {
                ThreadPoolUtils.execute(new ThreadPoolRunnable() {
                    public void onBackground() {
                        synchronized (this) {
                            if (!RecorderActivity.this.mIsRecording) {
                                RecorderActivity.this.startLiveOrRecordStream();
                            } else {
                                RecorderActivity.this.stopLiveOrRecordStream(false);
                            }

                        }
                    }
                });
            }
        }

    }

    private void onSwitchCameraButtonClick() {
        if (null != this.faceUnityHandler) {
            this.faceUnityHandler.of();
        }

        RecorderCore.switchCamera();
        if (null != this.faceUnityHandler) {
            this.faceUnityHandler.darkness();
        }

        this.checkFlashMode();
    }

    @SuppressLint("WrongConstant")
    private void onFlashModeClick() {
        boolean var1 = RecorderCore.getFlashMode();
        if (this.mSquareCameraLayout.getVisibility() == 0) {
            if (RecorderCore.setFlashMode(!var1)) {
                this.mBtnFlashModeCtrl1.setSelected(!var1);
            }
        } else if (RecorderCore.setFlashMode(!var1)) {
            this.mBtnFlashModeCtrl.setSelected(!var1);
        }

    }

    private void onConfigClick() {
        this.startActivityForResult(new Intent(this, RecorderConfigActivity.class), 265);
    }

    protected void goPreviewByCameraSizeMode() {
        this.mTotalWidth = 0;
        this.totalTime = 0;
        this.even = 0;
        this.mRecordVideoList.clear();
        this.mLinearSeekbar.removeAllViews();
        this.mLinearSeekbar1.removeAllViews();
        this.mIsRecording = false;
        this.canBeautiy = RecorderCore.isBeautifyEnabled();
        if (null != this.faceUnityHandler && this.hasJben_MR2 && this.enableFace) {
            this.faceUnityHandler.thing(true);
            this.canBeautiy = false;
        }

        if (VERSION.SDK_INT >= 23) {
            int var1 = this.checkSelfPermission("android.permission.RECORD_AUDIO");
            ArrayList var2 = new ArrayList();
            if (var1 != 0) {
                var2.add("android.permission.RECORD_AUDIO");
            }

            var1 = this.checkSelfPermission("android.permission.CAMERA");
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
        if (this.mSquareCameraLayout.getVisibility() == 0) {
            this.mSquareCameraLayout.setVisibility(4);
            this.mScreenCameraLayout.setVisibility(0);
            this.isScreen = true;
            this.onCheckLock(false);
        } else if (this.mScreenCameraLayout.getVisibility() == 0) {
            this.mScreenCameraLayout.setVisibility(4);
            this.mSquareCameraLayout.setVisibility(0);
            this.isScreen = false;
            this.mOrientationCompensation = 0;
            this.onCheckLock(true);
        }

        this.goPreviewByCameraSizeMode();
    }

    protected void onVerOHor(boolean var1) {
        this.setOrientationIndicator(var1 ? 0 : 270);
        this.onOrientationFilter();
    }

    private void ctlTimerCounter(final Boolean var1) {
        this.runOnUiThread(new Runnable() {
            @SuppressLint("WrongConstant")
            public void run() {
                if (RecorderActivity.this.mSquareCameraLayout.getVisibility() == 0) {
                    if (!var1) {
                        RecorderActivity.this.tvTimer1.setVisibility(4);
                    } else {
                        RecorderActivity.this.tvTimer1.setVisibility(0);
                    }
                } else if (!var1) {
                    RecorderActivity.this.tvTimer.setVisibility(4);
                } else {
                    RecorderActivity.this.tvTimer.setVisibility(0);
                }

            }
        });
    }

    @SuppressLint("WrongConstant")
    protected void onQualityOrBlackScreen() {
        if (this.mIsRecording) {
            this.mLayoutBlackScreen.setVisibility(0);
            if (CoreUtils.hasIceCreamSandwich()) {
                switchh.This(this).setSystemUiVisibility(2);
            }

            this.onAutoToast((String) null, this.getString(string.exit_black_screen));
        }

    }

    protected void onCloseOrPauseRecordClick() {
        if (this.mIsRecording) {
            String var1;
            if (this.curPosition == 1) {
                if (!this.bSelectPhoto && this.isInMin()) {
                    var1 = this.getString(string.camera_min_limit_text, new Object[]{String.valueOf(this.mVideoMinTime / 1000)});
                    this.onAutoToast("", var1);
                    return;
                }
            } else if (this.curPosition == 0 && this.isInMin()) {
                var1 = this.getString(string.camera_min_limit_text, new Object[]{String.valueOf(this.mMVMinTime / 1000)});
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

    public void finish() {
        RecorderCore.unRegisterReceiver();
        if (this.finishWithoutGate) {
            super.finish();
        } else {
            this.finishCamGate();
        }
    }

    private void initScreenDuration(String var1) {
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
                if (this.mLinearSeekbar1.getChildCount() > 1) {
                    ((ImageView) this.mLinearSeekbar1.getChildAt(this.mLinearSeekbar1.getChildCount() - 2)).setBackgroundColor(this.getResources().getColor(color.linear_seekbar_color_translucent));
                }
            } else {
                if (this.mLinearSeekbar1.getChildCount() > 1) {
                    this.mLinearSeekbar1.removeViewAt(this.mLinearSeekbar1.getChildCount() - 1);
                    this.mLinearSeekbar1.removeViewAt(this.mLinearSeekbar1.getChildCount() - 1);
                }

                if (this.mRecordVideoList.size() > 0) {
                    var2 = (MediaObject) this.mRecordVideoList.remove(this.mRecordVideoList.size() - 1);
                    this.totalTime -= switchh.This(var2.getDuration());
                    if (var1 != 0) {
                        this.tvTimer1.setText(switchh.This((long) this.totalTime, false, true));
                    } else {
                        this.tvTimer1.setText(switchh.This((long) this.totalTime, true, false));
                    }

                    importt.This(var2.getMediaPath());
                }

                var5 = 0;

                for (var3 = 0; var3 < this.mLinearSeekbar1.getChildCount(); ++var3) {
                    var4 = this.mLinearSeekbar1.getChildAt(var3).getWidth();
                    if (var4 == 0) {
                        var4 = CoreUtils.dpToPixel(1.0F);
                    }

                    var5 += var4;
                }

                this.mTotalWidth = var5;
                this.m_btnBottomRightForSquare.postDelayed(new Runnable() {
                    @SuppressLint("WrongConstant")
                    public void run() {
                        if (RecorderActivity.this.mRecordVideoList.size() > 0) {
                            RecorderActivity.this.buttonState = 2;
                            RecorderActivity.this.m_btnBottomRightForSquare.setBackgroundResource(drawable.camera_sure_button);
                            RecorderActivity.this.mBtnBottomLeftForSquare.setBackgroundResource(drawable.camera_delete_button);
                        } else {
                            if (RecorderActivity.this.hideAlbum) {
                                RecorderActivity.this.m_btnBottomRightForSquare.setVisibility(4);
                            }

                            RecorderActivity.this.m_btnBottomRightForSquare.setBackgroundResource(drawable.camera_album_button);
                            RecorderActivity.this.mBtnBottomLeftForSquare.setBackgroundResource(drawable.camera_face_button);
                            RecorderActivity.this.buttonState = 0;
                        }

                    }
                }, 100L);
            }

            ++this.even;
        } else {
            if (var1 != 0 && this.even % 2 != 0) {
                if (this.mLinearSeekbar.getChildCount() > 1) {
                    ((ImageView) this.mLinearSeekbar.getChildAt(this.mLinearSeekbar.getChildCount() - 2)).setBackgroundColor(this.getResources().getColor(color.linear_seekbar_color_translucent));
                }
            } else {
                if (this.mLinearSeekbar.getChildCount() > 1) {
                    this.mLinearSeekbar.removeViewAt(this.mLinearSeekbar.getChildCount() - 1);
                    this.mLinearSeekbar.removeViewAt(this.mLinearSeekbar.getChildCount() - 1);
                }

                if (this.mRecordVideoList.size() > 0) {
                    var2 = (MediaObject) this.mRecordVideoList.remove(this.mRecordVideoList.size() - 1);
                    this.totalTime -= switchh.This(var2.getDuration());
                    if (var1 != 0) {
                        this.initScreenDuration(switchh.This((long) this.totalTime, false, true));
                    } else {
                        this.initScreenDuration(switchh.This((long) this.totalTime, true, false));
                    }

                    importt.This(var2.getMediaPath());
                }

                var5 = 0;

                for (var3 = 0; var3 < this.mLinearSeekbar.getChildCount(); ++var3) {
                    var4 = this.mLinearSeekbar.getChildAt(var3).getWidth();
                    if (var4 == 0) {
                        var4 = CoreUtils.dpToPixel(1.0F);
                    }

                    var5 += var4;
                }

                this.mTotalWidth = var5;
                this.m_btnBottomRight.postDelayed(new Runnable() {
                    @SuppressLint("WrongConstant")
                    public void run() {
                        if (RecorderActivity.this.mRecordVideoList.size() > 0) {
                            RecorderActivity.this.buttonState = 2;
                            RecorderActivity.this.m_btnBottomRight.setBackgroundResource(drawable.camera_sure_button);
                            RecorderActivity.this.mBtnBottomLeft.setBackgroundResource(drawable.camera_delete_button);
                            RecorderActivity.this.m_btnBottomRightForLandscape.setBackgroundResource(drawable.camera_sure_button);
                        } else {
                            if (RecorderActivity.this.hideAlbum) {
                                RecorderActivity.this.m_btnBottomRight.setVisibility(8);
                                RecorderActivity.this.m_btnBottomRightForLandscape.setVisibility(8);
                            }

                            RecorderActivity.this.m_btnBottomRight.setBackgroundResource(drawable.camera_album_button);
                            RecorderActivity.this.mBtnBottomLeft.setBackgroundResource(drawable.camera_face_button);
                            RecorderActivity.this.m_btnBottomRightForLandscape.setBackgroundResource(drawable.camera_album_button);
                            RecorderActivity.this.buttonState = 0;
                        }

                    }
                }, 100L);
            }

            ++this.even;
        }

        this.InitBtnShootingRatio();
    }

    @SuppressLint("WrongConstant")
    private void resetVideo() {
        this.mLocalSaveFileNameStr = "";
        if (this.mSquareCameraLayout.getVisibility() == 0) {
            this.mLinearSeekbar1.removeAllViews();
            this.mRecordVideoList.clear();
            this.totalTime = 0;
            this.tvTimer1.setText(switchh.This((long) this.totalTime, true, false));
            this.mTotalWidth = 0;
            this.m_btnBottomRightForSquare.postDelayed(new Runnable() {
                @SuppressLint("WrongConstant")
                public void run() {
                    if (RecorderActivity.this.mRecordVideoList.size() > 0) {
                        RecorderActivity.this.buttonState = 2;
                        RecorderActivity.this.m_btnBottomRightForSquare.setBackgroundResource(drawable.camera_sure_button);
                        RecorderActivity.this.mBtnBottomLeftForSquare.setBackgroundResource(drawable.camera_delete_button);
                    } else {
                        if (RecorderActivity.this.hideAlbum) {
                            RecorderActivity.this.m_btnBottomRightForSquare.setVisibility(4);
                        }

                        RecorderActivity.this.m_btnBottomRightForSquare.setBackgroundResource(drawable.camera_album_button);
                        RecorderActivity.this.mBtnBottomLeftForSquare.setBackgroundResource(drawable.camera_face_button);
                        RecorderActivity.this.buttonState = 0;
                    }

                }
            }, 100L);
        } else {
            this.mLinearSeekbar.removeAllViews();
            this.mRecordVideoList.clear();
            this.totalTime = 0;
            this.tvTimer.setText(switchh.This((long) this.totalTime, false, true));
            this.mTotalWidth = 0;
            this.m_btnBottomRight.postDelayed(new Runnable() {
                @SuppressLint("WrongConstant")
                public void run() {
                    if (RecorderActivity.this.mRecordVideoList.size() > 0) {
                        RecorderActivity.this.buttonState = 2;
                        RecorderActivity.this.m_btnBottomRight.setBackgroundResource(drawable.camera_sure_button);
                        RecorderActivity.this.mBtnBottomLeft.setBackgroundResource(drawable.camera_delete_button);
                        RecorderActivity.this.m_btnBottomRightForLandscape.setBackgroundResource(drawable.camera_sure_button);
                    } else {
                        if (RecorderActivity.this.hideAlbum) {
                            RecorderActivity.this.m_btnBottomRight.setVisibility(8);
                            RecorderActivity.this.m_btnBottomRightForLandscape.setVisibility(8);
                        }

                        RecorderActivity.this.m_btnBottomRight.setBackgroundResource(drawable.camera_album_button);
                        RecorderActivity.this.mBtnBottomLeft.setBackgroundResource(drawable.camera_face_button);
                        RecorderActivity.this.m_btnBottomRightForLandscape.setBackgroundResource(drawable.camera_album_button);
                        RecorderActivity.this.buttonState = 0;
                    }

                }
            }, 100L);
        }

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
            Uri var5 = this.getContentResolver().insert(Media.EXTERNAL_CONTENT_URI, var3);
            if (var5 != null) {
                this.sendBroadcast(new Intent("com.android.camera.NEW_PICTURE", var5));
            }

            this.onAutoToast("", this.getString(string.photo_save_success));
        } catch (Exception var6) {
            this.onAutoToast("", this.getString(string.photo_save_fail));
        }

    }

    public void shootSound() {
        try {
            MediaPlayer var1 = null;
            @SuppressLint("WrongConstant") AudioManager var2 = (AudioManager) this.getSystemService("audio");
            int var3 = var2.getStreamVolume(5);
            if (var3 != 0) {
                if (var1 == null) {
                    var1 = MediaPlayer.create(this, Uri.parse("file:///system/media/audio/ui/camera_click.ogg"));
                }

                if (var1 != null) {
                    var1.start();
                }
            }
        } catch (Exception var4) {
        }

    }

    @SuppressLint({"ClickableViewAccessibility", "WrongConstant"})
    private void initLayouts() {
        String var1 = this.getString(string.m_short_mv_no_line, new Object[]{this.mMVMaxTime / 1000});
        ((TextView) this.findViewById(id.tvItembtnSelectMVCaption2)).setText(var1);
        ((TextView) this.findViewById(id.tvItembtnSelectMVCaption1)).setText(var1);
        this.mIvOpenCamAnimTop = (ImageView) this.findViewById(id.ivOpenCamAnimTop);
        this.mIvOpenCamAnimBottom = (ImageView) this.findViewById(id.ivOpenCamAnimBottom);
        this.mRecordRRL = (RotateRelativeLayout) this.findViewById(id.rrlbtnRecord);
        this.mBtnRecord = (Button) this.findViewById(id.btnRecord);
        this.mBtnRecord.setOnTouchListener(new OnTouchListener() {
            private long thing;

            public boolean onTouch(View var1, MotionEvent var2) {
                switch (var2.getAction()) {
                    case 0:
                        if (!RecorderActivity.this.bSelectPhoto && SystemClock.uptimeMillis() - this.thing >= 1000L && RecorderActivity.this.mTotalWidth < RecorderActivity.this.m_DisplayWidth) {
                            this.thing = SystemClock.uptimeMillis();
                            RecorderActivity.this.even = 1;
                            RecorderActivity.this.onRecordButtonClick();
                        }
                        break;
                    case 1:
                        if (RecorderActivity.this.bSelectPhoto) {
                            Size var3 = com.rd.veuisdk.utils.intt.of(false);
                            if (null != var3) {
                                RecorderCore.screenshot(true, importt.This(importt.thing(), "PIC", "jpg"), var3.width, var3.height, 100);
                            }
                        } else if (RecorderActivity.this.mIsRecording) {
                            RecorderActivity.this.stopLiveOrRecordStream(false);
                        }
                }

                return false;
            }
        });
        this.mRllivingBar0 = (RelativeLayout) this.findViewById(id.lrliving_bar0);
        this.mRecordingBar90 = (LinearLayout) this.findViewById(id.llliving_bar90);
        this.mRecordingBar270 = (LinearLayout) this.findViewById(id.llliving_bar270);
        this.mBtnFlashModeCtrl = (RotateImageView) this.findViewById(id.btnFlashModeCtrl);
        this.mBtnFlashModeCtrl.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                RecorderActivity.this.onFlashModeClick();
            }
        });
        this.mBtnConfig = (RotateImageView) this.findViewById(id.btnConfig);
        this.mBtnConfig.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                RecorderActivity.this.onConfigClick();
            }
        });
        this.mBtnConfig1 = (RotateImageView) this.findViewById(id.btnConfig1);
        this.mBtnConfig1.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                RecorderActivity.this.onConfigClick();
            }
        });
        this.mRlFilterList = (RotateRelativeLayout) this.findViewById(id.rlFilterList);
        this.mBtnBottomRightForLandscape = (RotateRelativeLayout) this.findViewById(id.rrlbtnBottomRightForLandscape);
        this.m_btnBottomRightForLandscape = (ExtButton) this.findViewById(id.btnBottomRightForLandscape);
        if (this.hideAlbum) {
            this.m_btnBottomRightForLandscape.setVisibility(8);
        }

        this.m_btnBottomRightForLandscape.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                if (RecorderActivity.this.buttonState == 0) {
                    RecorderActivity.this.goToAlbum();
                } else if (RecorderActivity.this.buttonState == 1) {
                    RecorderActivity.this.onCloseOrPauseRecordClick();
                } else if (RecorderActivity.this.buttonState == 2) {
                    RecorderActivity.this.onCloseOrPauseRecordClick();
                }

            }
        });
        this.mllAddMusic1 = (LinearLayout) this.findViewById(id.llAddMusic1);
        this.mTvMusicNameSquare = (TextView) this.findViewById(id.edit_text_music_name1);
        this.mBtnDelMusic1 = (ImageView) this.findViewById(id.btn_edit_text_music_del1);
        this.mBtnDelMusic1.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                RecorderActivity.this.deleteSelectMusic();
            }
        });
        this.mBtnAddMusic1 = (RotateImageView) this.findViewById(id.btnAddMusic1);
        this.mBtnAddMusic1.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                RecorderActivity.this.onMusicYUN();
            }
        });
        this.mllAddMusic = (LinearLayout) this.findViewById(id.llAddMusic);
        this.mTvMusicNameScreen = (TextView) this.findViewById(id.edit_text_music_name);
        this.mBtnDelMusic = (ImageView) this.findViewById(id.btn_edit_text_music_del);
        this.mBtnDelMusic.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                RecorderActivity.this.deleteSelectMusic();
            }
        });
        this.mBtnAddMusic = (RotateImageView) this.findViewById(id.btnAddMusic);
        this.mBtnAddMusic.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                RecorderActivity.this.onMusicYUN();
            }
        });
        this.initPlayer();
        this.mllAddMusic.setVisibility(8);
        this.mBtnAddMusic.setVisibility(0);
        this.mllAddMusic1.setVisibility(8);
        this.mBtnAddMusic1.setVisibility(0);
        this.mTimerTv = (RotateRelativeLayout) this.findViewById(id.rrltvTimer);
        this.mBtnBottomRight = (RotateRelativeLayout) this.findViewById(id.rrlbtnBottomRight);
        this.mRecordingCameraMoreBar = (RelativeLayout) this.findViewById(id.living_cameramore_bar);
        this.mBtnSelectPhoto1 = (ExtButton) this.findViewById(id.btnSelectPhoto1);
        this.mBtnSwitchCamera = (RotateImageView) this.findViewById(id.btnSwitchCamera5);
        this.mBtnSwitchCamera.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                RecorderActivity.this.onSwitchCameraButtonClick();
            }
        });
        this.m_btnBlackScreen = (RotateImageView) this.findViewById(id.btnMenuBlackScreen);
        this.m_btnBlackScreen.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                RecorderActivity.this.onQualityOrBlackScreen();
            }
        });
        this.mBtnBlackScreen1 = (RotateImageView) this.findViewById(id.btnMenuBlackScreen1);
        this.mBtnBlackScreen1.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                RecorderActivity.this.onQualityOrBlackScreen();
            }
        });
        this.mBtnBottomLeftLayout = (RotateRelativeLayout) this.findViewById(id.rrlbtnBottomLeft);
        this.mBtnBottomLeft = (ExtButton) this.findViewById(id.btnBottomLeft);
        this.mBtnBottomLeft.setRepeatClickIntervalTime(30);
        this.mBtnBottomLeft.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                if (RecorderActivity.this.buttonState == 0) {
                    RecorderActivity.this.onFilterListCtrlClick();
                } else if (RecorderActivity.this.buttonState == 1) {
                    RecorderActivity.this.onFilterListCtrlClick();
                } else if (RecorderActivity.this.buttonState == 2) {
                    RecorderActivity.this.deleteVideo();
                }

            }
        });
        this.mBtncloseFilterList = (RotateImageView) this.findViewById(id.btncloseFilterList);
        this.mBtncloseFilterList.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                RecorderActivity.this.onFilterListCtrlClick();
            }
        });
        this.mLayoutBlackScreen = (FrameLayout) this.findViewById(id.flBlackScreen);
        this.mGdBlackScreen = new GestureDetector(this, new SimpleOnGestureListener() {
            public boolean onDoubleTap(MotionEvent var1) {
                RecorderActivity.this.mLayoutBlackScreen.setVisibility(8);
                return true;
            }
        });
        this.mLayoutBlackScreen.setOnTouchListener(new OnTouchListener() {
            public boolean onTouch(View var1, MotionEvent var2) {
                return RecorderActivity.this.mGdBlackScreen.onTouchEvent(var2);
            }
        });
        this.tvTimer = (TextView) this.findViewById(id.tvTimer);
        if (!switchh.thing()) {
            this.mUseMediaRecorder = true;
            switchh.This(false);
        } else {
            switchh.This(true);
        }

        this.mBtnBeauty = (RotateImageView) this.findViewById(id.btnbeauty);
        this.mBtnBeauty.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                RecorderActivity.this.onBeautifyClick();
            }
        });
        this.mGlTouchView = (GlTouchView) this.findViewById(id.glTouch);
        this.mGlTouchView.This(this.glListener);
        this.m_hlrCameraZoom = new com.rd.veuisdk.forr(this, (ZoomControl) null);
        this.mGlTouchView.This(this.m_hlrCameraZoom);
        this.m_btnWaiting = (RotateImageView) this.findViewById(id.btnWating);
        this.m_btnWaiting.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                RecorderActivity.this.startWaitingRecord(5);
            }
        });
        this.mBtnCancelRecord = (RotateImageView) this.findViewById(id.btnCancelRecord);
        this.mBtnCancelRecord.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                RecorderActivity.this.onBackPressed();
            }
        });
        this.mLayoutSelectRecOrPhoto1 = (RelativeLayout) this.findViewById(id.rlSelectRecOrPhoto1);
        this.mLayoutSelectRecOrPhoto2 = (RelativeLayout) this.findViewById(id.rlSelectRecOrPhoto2);
        this.mLayoutSelectRecOrPhoto1.setVisibility(0);
        this.mLayoutSelectRecOrPhoto2.setVisibility(0);
        this.mSelectRec1 = (RotateRelativeLayout) this.findViewById(id.lvSelectRec1);
        this.mSelectRec2 = (RotateRelativeLayout) this.findViewById(id.lvSelectRec2);
        this.mSelectMV1 = (RotateRelativeLayout) this.findViewById(id.lvSelectMV1);
        this.mSelectMV2 = (RotateRelativeLayout) this.findViewById(id.lvSelectMV2);
        this.mSelectPhoto1 = (RotateRelativeLayout) this.findViewById(id.lvSelectPhoto1);
        this.mSelectPhoto2 = (RotateRelativeLayout) this.findViewById(id.lvSelectPhoto2);
        this.mSelectRec1.setOnClickListener(this.onSwitchButtonClickListener);
        this.mSelectRec2.setOnClickListener(this.onSwitchButtonClickListener);
        this.mSelectMV1.setOnClickListener(this.onSwitchButtonClickListener);
        this.mSelectMV2.setOnClickListener(this.onSwitchButtonClickListener);
        this.mSelectPhoto1.setOnClickListener(this.onSwitchButtonClickListener);
        this.mSelectPhoto2.setOnClickListener(this.onSwitchButtonClickListener);
        this.mSquareCameraLayout = (RelativeLayout) this.findViewById(id.rl_square_camera);
        this.mScreenCameraLayout = (RelativeLayout) this.findViewById(id.rl_fullscreen_camera);
        this.mVideoNewRelative = (RelativeLayout) this.findViewById(id.video_new_relative);
        this.mVideoNewRelative1 = (RelativeLayout) this.findViewById(id.video_new_relative1);
        if (this.curPosition == 1) {
            if (this.mVideoMaxTime != 0) {
                this.mVideoNewRelative.setVisibility(0);
            } else {
                this.mVideoNewRelative.setVisibility(4);
            }

            if (this.mVideoMaxTime != 0) {
                this.mVideoNewRelative1.setVisibility(0);
            } else {
                this.mVideoNewRelative1.setVisibility(4);
            }
        } else if (this.curPosition == 0) {
            this.mVideoNewRelative.setVisibility(0);
            this.mVideoNewRelative1.setVisibility(0);
        } else {
            this.mVideoNewRelative.setVisibility(4);
            this.mVideoNewRelative1.setVisibility(4);
        }

        this.mBtnShootingRatio1 = (RotateImageView) this.findViewById(id.btnShootingRatio1);
        this.mBtnShootingRatio1.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                RecorderActivity.this.onChangeCameraSizeModeClick();
            }
        });
        this.mBtnShootingRatio = (RotateImageView) this.findViewById(id.btnShootingRatio);
        this.mBtnShootingRatio.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                RecorderActivity.this.onChangeCameraSizeModeClick();
            }
        });
        this.m_DisplayWidth = CoreUtils.getMetrics().widthPixels;
        this.handler.postDelayed(this.runnable, 0L);
        this.mImgFlashMVScreen = (ImageView) this.findViewById(id.record_progress_flash_screen);
        this.mImgFlashMVSquare = (ImageView) this.findViewById(id.record_progress_flash_square);
        this.mLinearSeekbar = (LinearLayout) this.findViewById(id.video_new_seekbar);
        this.mLinearSeekbar1 = (LinearLayout) this.findViewById(id.video_new_seekbar1);
        this.m_btnBottomRight = (ExtButton) this.findViewById(id.btnBottomRight);
        if (this.hideAlbum) {
            this.m_btnBottomRight.setVisibility(8);
        }

        this.m_btnBottomRight.setRepeatClickIntervalTime(10);
        this.m_btnBottomRight.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                if (RecorderActivity.this.buttonState == 0) {
                    RecorderActivity.this.goToAlbum();
                } else if (RecorderActivity.this.buttonState == 1) {
                    RecorderActivity.this.onCloseOrPauseRecordClick();
                } else if (RecorderActivity.this.buttonState == 2) {
                    RecorderActivity.this.onCloseOrPauseRecordClick();
                }

            }
        });
        this.m_btnBottomRightForSquare = (ExtButton) this.findViewById(id.btnBottomRightForSquare);
        if (this.hideAlbum) {
            this.m_btnBottomRightForSquare.setVisibility(4);
        }

        this.m_btnBottomRightForSquare.setRepeatClickIntervalTime(10);
        this.m_btnBottomRightForSquare.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                if (RecorderActivity.this.buttonState == 0) {
                    RecorderActivity.this.goToAlbum();
                } else if (RecorderActivity.this.buttonState == 1) {
                    RecorderActivity.this.onCloseOrPauseRecordClick();
                } else if (RecorderActivity.this.buttonState == 2) {
                    RecorderActivity.this.onCloseOrPauseRecordClick();
                }

            }
        });
        this.mBtnRecord1 = (Button) this.findViewById(id.btnRecord1);
        this.mBtnRecord1.setOnTouchListener(new OnTouchListener() {
            private long thing;

            public boolean onTouch(View var1, MotionEvent var2) {
                switch (var2.getAction()) {
                    case 0:
                        if (!RecorderActivity.this.bSelectPhoto && SystemClock.uptimeMillis() - this.thing >= 1000L && RecorderActivity.this.mTotalWidth < RecorderActivity.this.m_DisplayWidth) {
                            this.thing = SystemClock.uptimeMillis();
                            RecorderActivity.this.even = 1;
                            RecorderActivity.this.onRecordButtonClick();
                        }
                        break;
                    case 1:
                        if (RecorderActivity.this.bSelectPhoto) {
                            RecorderCore.screenshot(true, importt.This(importt.thing(), "PIC", "jpg"), 480, 480, 90);
                        } else if (RecorderActivity.this.mIsRecording) {
                            RecorderActivity.this.stopLiveOrRecordStream(false);
                        }
                }

                return false;
            }
        });
        this.mBtnFlashModeCtrl1 = (RotateImageView) this.findViewById(id.btnFlashModeCtrl1);
        this.mBtnFlashModeCtrl1.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                RecorderActivity.this.onFlashModeClick();
            }
        });
        this.mBtnSwitchCamera1 = (RotateImageView) this.findViewById(id.btnSwitchCamera1);
        this.mBtnSwitchCamera1.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                RecorderActivity.this.onSwitchCameraButtonClick();
            }
        });
        this.mBtnBottomLeftForSquare = (Button) this.findViewById(id.btnBottomLeftForSquare);
        this.mBtnBottomLeftForSquare.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                if (RecorderActivity.this.buttonState == 0) {
                    RecorderActivity.this.onFilterListCtrlClick();
                } else if (RecorderActivity.this.buttonState == 1) {
                    RecorderActivity.this.onFilterListCtrlClick();
                } else if (RecorderActivity.this.buttonState == 2) {
                    RecorderActivity.this.deleteVideo();
                }

            }
        });
        this.tvTimer1 = (TextView) this.findViewById(id.tvTimer1);
        this.mRlframeSquarePreview = (PreviewFrameLayout) this.findViewById(id.frameSquarePreview);
        this.mRlframeSquarePreview.setAspectRatio(1.0D);
        this.mBtnBeauty1 = (RotateImageView) this.findViewById(id.btnbeauty1);
        this.mBtnBeauty1.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                RecorderActivity.this.onBeautifyClick();
            }
        });
        this.m_btnWaiting1 = (RotateImageView) this.findViewById(id.btnWating1);
        this.m_btnWaiting1.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                RecorderActivity.this.startWaitingRecord(5);
            }
        });
        this.mBtnCancelRecord1 = (RotateImageView) this.findViewById(id.btnCancelRecord1);
        this.mBtnCancelRecord1.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                RecorderActivity.this.onBackPressed();
            }
        });
        this.mBtnCancelRecord90 = (RotateImageView) this.findViewById(id.btnCancelRecord90);
        this.mBtnCancelRecord90.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                RecorderActivity.this.onBackPressed();
            }
        });
        this.mBtnBlackScreen90 = (RotateImageView) this.findViewById(id.btnMenuBlackScreen90);
        this.mBtnBlackScreen90.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                RecorderActivity.this.onQualityOrBlackScreen();
            }
        });
        this.mBtnBlackScreen270 = (RotateImageView) this.findViewById(id.btnMenuBlackScreen270);
        this.mBtnBlackScreen270.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                RecorderActivity.this.onQualityOrBlackScreen();
            }
        });
        this.mBtnShootingRatio90 = (RotateImageView) this.findViewById(id.btnShootingRatio90);
        this.mBtnShootingRatio90.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                RecorderActivity.this.onChangeCameraSizeModeClick();
            }
        });
        this.mBtnWating90 = (RotateImageView) this.findViewById(id.btnWating90);
        this.mBtnWating90.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                RecorderActivity.this.startWaitingRecord(5);
            }
        });
        this.mBtnCancelRecord270 = (RotateImageView) this.findViewById(id.btnCancelRecord270);
        this.mBtnCancelRecord270.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                RecorderActivity.this.onBackPressed();
            }
        });
        this.mBtnShootingRatio270 = (RotateImageView) this.findViewById(id.btnShootingRatio270);
        this.mBtnShootingRatio270.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                RecorderActivity.this.onChangeCameraSizeModeClick();
            }
        });
        this.mBtnWating270 = (RotateImageView) this.findViewById(id.btnWating270);
        this.mBtnWating270.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                RecorderActivity.this.startWaitingRecord(5);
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
            this.mllAddMusic1.setVisibility(8);
            this.mBtnAddMusic1.setVisibility(0);
        }

    }

    private void onMusicYUN() {
        neww.This().This(this);
        MoreMusicActivity.This(this, 1000);
        /*if (!TextUtils.isEmpty(this.cameraConfig.cloudMusicUrl)) {
            MoreMusicActivity.This(this, true, this.cameraConfig.cloudMusicUrl, this.cameraConfig.mCloudAuthorizationInfo);
        } else {
            UIConfiguration var1 = SdkEntry.getSdkService().of();
            MoreMusicActivity.This(this, false, var1.cloudMusicUrl, (CloudAuthorizationInfo) null);
        }*/
    }

    @SuppressLint("WrongConstant")
    protected void startWaitingRecord(int var1) {
        if (!this.m_bIsWaiting && !this.mIsRecording) {
            this.mBtnConfig.setEnabled(false);
            this.mBtnConfig1.setEnabled(false);
            this.m_bIsWaiting = true;
            if (this.mSquareCameraLayout.getVisibility() == 0) {
                this.m_btnWaiting1.setEnabled(false);
                this.mBtnRecord1.setEnabled(false);
                this.setViewVisibility(id.waiting_text, true);
                this.step = var1;
                this.mHandler.post(this.m_runnableWaiting);
            } else {
                this.m_btnWaiting.setEnabled(false);
                this.mBtnRecord.setEnabled(false);
                this.setViewVisibility(id.waiting_text, true);
                this.step = var1;
                this.mHandler.post(this.m_runnableWaiting);
            }

        }
    }

    private void cancelWaitingRecord() {
        this.finishWaitingRecord();
    }

    @SuppressLint("WrongConstant")
    private void finishWaitingRecord() {
        if (this.mSquareCameraLayout.getVisibility() == 0) {
            this.m_bIsWaiting = false;
            this.m_btnWaiting1.setEnabled(true);
            this.mBtnRecord1.setEnabled(true);
            this.setViewVisibility(id.waiting_text, false);
            this.mHandler.removeCallbacks(this.m_runnableWaiting);
        } else {
            this.m_bIsWaiting = false;
            this.m_btnWaiting.setEnabled(true);
            this.mBtnRecord.setEnabled(true);
            this.setViewVisibility(id.waiting_text, false);
            this.mHandler.removeCallbacks(this.m_runnableWaiting);
        }

    }

    private void onToast(int var1) {
        this.setText(id.waiting_text, var1 + "");
    }

    private void onSureBg() {
        this.mTempCurrentIndex = this.mCameraEffectHandler.darkness();
        if (null != this.mCameraEffectHandler) {
            int var1 = this.mCameraEffectHandler.of();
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
        this.photolp = new LayoutParams(-2, -2);
        this.photolp.addRule(12);
        this.photolp.setMargins(var1, var1, 0, 0);
        this.reclp = new LayoutParams(-2, -2);
        this.reclp.addRule(12);
        this.reclp.setMargins(var1, var1, 0, 0);
        this.mvlp = new LayoutParams(-2, -2);
        this.mvlp.addRule(12);
        this.mvlp.setMargins(var1, var1, 0, 0);
    }

    @SuppressLint("WrongConstant")
    private void onPositionMV(int var1) {
        int var2 = this.getResources().getColor(color.white);
        int var3 = this.getResources().getColor(color.record_type_textcolor_p);
        this.mvlp.addRule(14);
        if (!this.isScreen) {
            this.mSelectMV2.setLayoutParams(this.mvlp);
            this.findViewById(id.btnSelectMV2).setVisibility(0);
            this.findViewById(id.lvSelectMV2).setVisibility(var1);
            ((TextView) this.findViewById(id.tvItembtnSelectMVCaption2)).setTextColor(var3);
            if (this.hideRec) {
                this.mSelectRec2.setVisibility(8);
            }

            this.reclp.addRule(1, id.lvSelectMV2);
            this.mSelectRec2.setLayoutParams(this.reclp);
            this.findViewById(id.btnSelectRec2).setVisibility(4);
            ((TextView) this.findViewById(id.tvItembtnSelectRecCaption2)).setTextColor(var2);
            if (this.hideRec) {
                this.photolp.addRule(1, id.lvSelectMV2);
            } else {
                this.photolp.addRule(1, id.lvSelectRec2);
            }

            if (this.hidePhoto) {
                this.mSelectPhoto2.setVisibility(8);
            }

            this.mSelectPhoto2.setLayoutParams(this.photolp);
            this.findViewById(id.btnSelectPhoto2).setVisibility(4);
            ((TextView) this.findViewById(id.tvItembtnSelectPhotoCaption2)).setTextColor(var2);
        } else {
            this.mSelectMV1.setLayoutParams(this.mvlp);
            this.findViewById(id.btnSelectMV1).setVisibility(0);
            this.findViewById(id.lvSelectMV1).setVisibility(var1);
            ((TextView) this.findViewById(id.tvItembtnSelectMVCaption1)).setTextColor(var3);
            if (this.hideRec) {
                this.mSelectRec1.setVisibility(8);
            }

            this.reclp.addRule(1, id.lvSelectMV1);
            this.mSelectRec1.setLayoutParams(this.reclp);
            this.findViewById(id.btnSelectRec1).setVisibility(4);
            ((TextView) this.findViewById(id.tvItembtnSelectRecCaption1)).setTextColor(var2);
            if (this.hideRec) {
                this.photolp.addRule(1, id.lvSelectMV1);
            } else {
                this.photolp.addRule(1, id.lvSelectRec1);
            }

            if (this.hidePhoto) {
                this.mSelectPhoto1.setVisibility(8);
            }

            this.photolp.addRule(1, id.lvSelectRec1);
            this.mSelectPhoto1.setLayoutParams(this.photolp);
            this.findViewById(R.id.btnSelectPhoto1).setVisibility(4);
            ((TextView) this.findViewById(id.tvItembtnSelectPhotoCaption1)).setTextColor(var2);
        }

    }

    @SuppressLint("WrongConstant")
    private void onPositionRec(int var1) {
        this.reclp.addRule(14);
        int var2 = this.getResources().getColor(color.white);
        int var3 = this.getResources().getColor(color.record_type_textcolor_p);
        if (!this.isScreen) {
            this.mSelectRec2.setLayoutParams(this.reclp);
            this.findViewById(id.btnSelectRec2).setVisibility(0);
            this.findViewById(id.lvSelectRec2).setVisibility(var1);
            ((TextView) this.findViewById(id.tvItembtnSelectRecCaption2)).setTextColor(var3);
            if (this.hidePhoto) {
                this.mSelectPhoto2.setVisibility(8);
            }

            this.photolp.addRule(1, id.lvSelectRec2);
            this.mSelectPhoto2.setLayoutParams(this.photolp);
            this.findViewById(id.btnSelectPhoto2).setVisibility(4);
            ((TextView) this.findViewById(id.tvItembtnSelectPhotoCaption2)).setTextColor(var2);
            if (this.hideMV) {
                this.mSelectMV2.setVisibility(8);
            }

            this.mvlp.addRule(0, id.lvSelectRec2);
            this.mSelectMV2.setLayoutParams(this.mvlp);
            this.findViewById(id.btnSelectMV2).setVisibility(4);
            ((TextView) this.findViewById(id.tvItembtnSelectMVCaption2)).setTextColor(var2);
        } else {
            this.mSelectRec1.setLayoutParams(this.reclp);
            this.findViewById(id.btnSelectRec1).setVisibility(0);
            this.findViewById(id.lvSelectRec1).setVisibility(var1);
            ((TextView) this.findViewById(id.tvItembtnSelectRecCaption1)).setTextColor(var3);
            if (this.hidePhoto) {
                this.mSelectPhoto1.setVisibility(8);
            }

            this.photolp.addRule(1, id.lvSelectRec1);
            this.mSelectPhoto1.setLayoutParams(this.photolp);
            this.findViewById(id.btnSelectPhoto1).setVisibility(4);
            ((TextView) this.findViewById(id.tvItembtnSelectPhotoCaption1)).setTextColor(var2);
            if (this.hideMV) {
                this.mSelectMV1.setVisibility(8);
            }

            this.mvlp.addRule(0, id.lvSelectRec1);
            this.mSelectMV1.setLayoutParams(this.mvlp);
            this.findViewById(id.btnSelectMV1).setVisibility(4);
            ((TextView) this.findViewById(id.tvItembtnSelectMVCaption1)).setTextColor(var2);
        }

    }

    @SuppressLint("WrongConstant")
    private void onPositionPhoto(int var1) {
        int var2 = this.getResources().getColor(color.white);
        int var3 = this.getResources().getColor(color.record_type_textcolor_p);
        this.photolp.addRule(14);
        if (!this.isScreen) {
            this.mSelectPhoto2.setLayoutParams(this.photolp);
            this.findViewById(id.btnSelectPhoto2).setVisibility(0);
            this.findViewById(id.lvSelectPhoto2).setVisibility(var1);
            ((TextView) this.findViewById(id.tvItembtnSelectPhotoCaption2)).setTextColor(var3);
            if (this.hideRec) {
                this.mSelectRec2.setVisibility(8);
            }

            this.reclp.addRule(0, id.lvSelectPhoto2);
            this.mSelectRec2.setLayoutParams(this.reclp);
            this.findViewById(id.btnSelectRec2).setVisibility(4);
            ((TextView) this.findViewById(id.tvItembtnSelectRecCaption2)).setTextColor(var2);
            if (this.hideRec) {
                this.mvlp.addRule(0, id.lvSelectPhoto2);
            } else {
                this.mvlp.addRule(0, id.lvSelectRec2);
            }

            if (this.hideMV) {
                this.mSelectMV2.setVisibility(8);
            }

            this.mSelectMV2.setLayoutParams(this.mvlp);
            this.findViewById(id.btnSelectMV2).setVisibility(4);
            ((TextView) this.findViewById(id.tvItembtnSelectMVCaption2)).setTextColor(var2);
        } else {
            this.mSelectPhoto1.setLayoutParams(this.photolp);
            this.findViewById(id.lvSelectPhoto1).setVisibility(0);
            this.findViewById(id.btnSelectPhoto1).setVisibility(var1);
            ((TextView) this.findViewById(id.tvItembtnSelectPhotoCaption1)).setTextColor(var3);
            if (this.hideRec) {
                this.mSelectRec1.setVisibility(8);
            }

            this.reclp.addRule(0, id.lvSelectPhoto1);
            this.mSelectRec1.setLayoutParams(this.reclp);
            this.findViewById(id.btnSelectRec1).setVisibility(4);
            ((TextView) this.findViewById(id.tvItembtnSelectRecCaption1)).setTextColor(var2);
            if (this.hideRec) {
                this.mvlp.addRule(0, id.lvSelectPhoto1);
            } else {
                this.mvlp.addRule(0, id.lvSelectRec1);
            }

            if (this.hideMV) {
                this.mSelectMV1.setVisibility(8);
            }

            this.mvlp.addRule(0, id.lvSelectRec1);
            this.mSelectMV1.setLayoutParams(this.mvlp);
            this.findViewById(id.btnSelectMV1).setVisibility(4);
            ((TextView) this.findViewById(id.tvItembtnSelectMVCaption1)).setTextColor(var2);
        }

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
        this.findViewById(id.rrlAddMusic).setVisibility(8);
        this.findViewById(id.rrlAddMusic1).setVisibility(8);
    }

    @SuppressLint("WrongConstant")
    private void showMusicLayout() {
        this.findViewById(R.id.rrlAddMusic).setVisibility(0);
        this.findViewById(R.id.rrlAddMusic1).setVisibility(0);
    }

    @SuppressLint("WrongConstant")
    private void switchRecOrPhoto() {
        if (this.curPosition == 2) {
            this.bSelectPhoto = true;
            this.mBtnRecord.setBackgroundResource(drawable.btn_photo_n);
            this.mBtnRecord1.setBackgroundResource(drawable.btn_photo_n);
            this.mVideoNewRelative.setVisibility(4);
            this.mVideoNewRelative1.setVisibility(4);
            this.tvTimer.setVisibility(4);
            this.tvTimer1.setVisibility(4);
            this.goneMusicLayout();
        } else if (this.curPosition == 0) {
            this.bSelectPhoto = false;
            this.mBtnRecord.setBackgroundResource(drawable.btn_shutter_stop_record);
            this.mBtnRecord1.setBackgroundResource(drawable.btn_shutter_stop_record);
            this.mVideoNewRelative.setVisibility(0);
            this.mVideoNewRelative1.setVisibility(0);
            if (SdkEntry.getSdkService().This().enablePlayMusic) {
                this.showMusicLayout();
            } else {
                this.goneMusicLayout();
            }
        } else if (this.curPosition == 1) {
            this.bSelectPhoto = false;
            this.mBtnRecord.setBackgroundResource(drawable.btn_shutter_stop_record);
            this.mBtnRecord1.setBackgroundResource(drawable.btn_shutter_stop_record);
            if (this.mVideoMaxTime == 0) {
                this.mVideoNewRelative.setVisibility(4);
                this.mVideoNewRelative1.setVisibility(4);
            } else {
                this.mVideoNewRelative.setVisibility(0);
                this.mVideoNewRelative1.setVisibility(0);
            }

            if (SdkEntry.getSdkService().This().enablePlayMusic) {
                this.showMusicLayout();
            } else {
                this.goneMusicLayout();
            }
        }

        this.changeLayoutWithOrientation(this.mOrientationCompensation);
    }

    @SuppressLint("WrongConstant")
    private void checkBeauty() {
        boolean var1 = true;
        if (this.hasJben_MR2 && this.enableFace) {
            var1 = null != this.faceUnityHandler ? this.faceUnityHandler.The() : false;
        } else {
            var1 = RecorderCore.isBeautifyEnabled();
        }

        boolean var2 = RecorderCore.isSupportBeautify();
        if (var1) {
            this.mBtnBeauty1.setImageResource(drawable.living_beauty_p);
        } else {
            this.mBtnBeauty1.setImageResource(drawable.living_beauty_n);
        }

        if (var2) {
            this.mBtnBeauty1.setVisibility(0);
        } else {
            this.mBtnBeauty1.setVisibility(8);
        }

        if (var1) {
            this.mBtnBeauty.setImageResource(drawable.living_beauty_p);
        } else {
            this.mBtnBeauty.setImageResource(drawable.living_beauty_n);
        }

        if (var2) {
            this.mBtnBeauty.setVisibility(0);
        } else {
            this.mBtnBeauty.setVisibility(8);
        }

    }

    private void recordBeginUI() {
        this.setConfigEnabled(false);
        this.m_btnWaiting.setEnabled(false);
        this.m_btnWaiting1.setEnabled(false);
    }

    private void recordEndUI() {
        this.m_btnWaiting.setEnabled(true);
        this.m_btnWaiting1.setEnabled(true);
    }

    private void setConfigEnabled(boolean var1) {
        this.mBtnConfig.setEnabled(var1);
        this.mBtnConfig1.setEnabled(var1);
    }

    @SuppressLint("WrongConstant")
    private void InitBtnShootingRatio() {
        if (this.mRecordVideoList.size() <= 0 && !this.mIsRecording) {
            this.mLayoutSelectRecOrPhoto1.setVisibility(0);
            this.mLayoutSelectRecOrPhoto2.setVisibility(0);
            this.mBtnShootingRatio1.setEnabled(true);
            this.mBtnShootingRatio1.setImageResource(drawable.btn_shooting_ratio_n);
            this.mBtnShootingRatio.setEnabled(true);
            this.mBtnShootingRatio.setImageResource(drawable.btn_shooting_ratio_n);
            this.mBtnShootingRatio90.setEnabled(true);
            this.mBtnShootingRatio90.setImageResource(drawable.btn_shooting_ratio_n);
            this.mBtnShootingRatio270.setEnabled(true);
            this.mBtnShootingRatio270.setImageResource(drawable.btn_shooting_ratio_n);
            this.setConfigEnabled(true);
        } else {
            this.mBtnShootingRatio1.setEnabled(false);
            this.mBtnShootingRatio.setEnabled(false);
            this.mBtnShootingRatio90.setEnabled(false);
            this.mBtnShootingRatio270.setEnabled(false);
            this.mLayoutSelectRecOrPhoto1.setVisibility(4);
            this.mLayoutSelectRecOrPhoto2.setVisibility(4);
            this.setConfigEnabled(false);
        }

    }

    private void InitBtnBlack() {
        if (this.mIsRecording) {
            this.m_btnBlackScreen.setImageResource(drawable.main_camera_blackscreen_btn_back);
            this.mBtnBlackScreen1.setImageResource(drawable.main_camera_blackscreen_btn_back);
            this.mBtnBlackScreen90.setImageResource(drawable.main_camera_blackscreen_btn_back);
            this.mBtnBlackScreen270.setImageResource(drawable.main_camera_blackscreen_btn_back);
            this.m_btnBlackScreen.setAlpha(1.0F);
            this.mBtnBlackScreen1.setAlpha(1.0F);
            this.mBtnBlackScreen90.setAlpha(1.0F);
            this.mBtnBlackScreen270.setAlpha(1.0F);
        } else {
            this.m_btnBlackScreen.setImageResource(drawable.main_camera_blackscreen_btn_back_un);
            this.mBtnBlackScreen1.setImageResource(drawable.main_camera_blackscreen_btn_back_un);
            this.mBtnBlackScreen90.setImageResource(drawable.main_camera_blackscreen_btn_back_un);
            this.mBtnBlackScreen270.setImageResource(drawable.main_camera_blackscreen_btn_back_un);
            this.m_btnBlackScreen.setAlpha(0.5F);
            this.mBtnBlackScreen1.setAlpha(0.5F);
            this.mBtnBlackScreen90.setAlpha(0.5F);
            this.mBtnBlackScreen270.setAlpha(0.5F);
        }

    }

    private void goToAlbum() {
        this.setResult(10);
        this.finish();
    }

    private void initPlayer() {
        if (SdkEntry.getSdkService().This().enablePlayMusic) {
            if (null != this.mAudioPlayer) {
                this.mAudioPlayer.stop();
            } else {
                this.mAudioPlayer = new AudioPlayer();
                this.mAudioPlayer.setOnErrorListener(new OnErrorListener() {
                    public boolean onError(AudioPlayer var1, int var2, int var3) {
                        //Log.e("RecorderActivity", "AudioPlayer_onerror.." + var2 + "..." + var3);
                        RecorderActivity.this.onAutoToast("", "不支持该音乐");
                        return false;
                    }
                });
            }
        }

    }

    @SuppressLint("WrongConstant")
    protected void onActivityResult(int var1, int var2, Intent var3) {
        super.onActivityResult(var1, var2, var3);
        if (var2 == -1) {
            if (var1 == 265) {
                this.bOnPrepred = false;
                this.initCameraLayout();
            } else if (var1 == 11) {
                this.setResult(-1, var3);
                this.finishWithoutGate = true;
                this.finish();
            } else if (var1 == 1000 && null != var3) {
                this.mAudioMusic = (AudioMusicInfo) var3.getParcelableExtra("musicinfo.....");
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
                    this.mllAddMusic1.setVisibility(0);
                    this.mBtnAddMusic1.setVisibility(8);
                    this.mTvMusicNameSquare.setText(this.mAudioMusic.thing());
                }
            }
        } else if (var2 == 1) {
            this.finishWithoutGate = true;
            this.finish();
        }

    }

    private void onError() {
        Intent var1 = new Intent();
        var1.setAction("RecorderActivity");
        this.sendBroadcast(var1);
        //Log.e("RecorderActivity", "onError called!");
        this.runOnUiThread(new Runnable() {
            public void run() {
                RecorderActivity.this.onBackPressed();
            }
        });
    }

    private void onOrientationFilter() {
        if (this.mOrientationCompensation == 0 && this.bShowFitlerListLayout) {
            this.mBtnRecord.setEnabled(false);
        } else {
            this.mBtnRecord.setEnabled(true);
        }

    }

    private void resetBeautify() {
        if (RecorderCore.isSupportBeautify()) {
            if (this.hasJben_MR2 && this.enableFace) {
                com.rd.veuisdk.utils.intt.This(this.lastEnableBeauty);
                this.faceUnityHandler.thing(this.lastEnableBeauty);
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
                var1 = !this.faceUnityHandler.The();
                com.rd.veuisdk.utils.intt.This(var1);
                this.lastEnableBeauty = var1;
                this.faceUnityHandler.thing(var1);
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
        if (this.enableFace && null != this.faceUnityHandler) {
            this.faceUnityHandler.This(var1);
        }

    }

    private void doSaveAlbum(String var1) {
        if (!TextUtils.isEmpty(var1)) {
            try {
                VideoConfig var2 = new VideoConfig();
                int var3 = switchh.This(VirtualVideo.getMediaInfo(var1, var2));
                switchh.This(this, var1, var3, var2.getVideoWidth(), var2.getVideoHeight());
            } catch (Exception var4) {
            }
        }

    }

    private void onAutoToast(String var1, String var2) {
        returnn.This(this, var1, var2, 0);
    }

    private void fastSave(final RecorderActivity.doo var1) {
        ExportUtils.fastSave(this, this.mRecordVideoList, this.mLocalSaveFileNameStr, new ExportListener() {
            public void onExportStart() {
                returnn.This(RecorderActivity.this, (String) null);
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
            if (RecorderActivity.this.isScreen) {
                RecorderActivity.this.mIsRecording = false;
                RecorderActivity.this.setLiveStreamStatus(false);
                RecorderActivity.this.tvTimer.setVisibility(8);
                RecorderActivity.this.mLocalSaveFileNameStr = null;
            } else {
                RecorderActivity.this.mIsRecording = false;
                RecorderActivity.this.tvTimer1.setVisibility(8);
                RecorderActivity.this.setLiveStreamStatus(false);
                RecorderActivity.this.mLocalSaveFileNameStr = null;
            }

        }

        public void onScreenShot(int var1, String var2) {
            if (RecorderActivity.this.isScreen) {
                RecorderActivity.this.shootSound();
                if (RecorderActivity.this.editResult) {
                    RecorderActivity.this.insertPicToGallery(var2);
                    RecorderActivity.this.mLocalSavePicNameStr = var2;
                    RecorderActivity.this.gotoEdit();
                } else if (RecorderActivity.this.mUseMultiShoot) {
                    RecorderActivity.this.insertPicToGallery(var2);
                } else {
                    if (RecorderActivity.this.mIsSaveToAlbum) {
                        RecorderActivity.this.insertPicToGallery(var2);
                    }

                    RecorderActivity.this.mLocalSavePicNameStr = var2;
                    RecorderActivity.this.gotoEdit();
                }
            } else {
                RecorderActivity.this.shootSound();
                if (RecorderActivity.this.editResult) {
                    RecorderActivity.this.insertPicToGallery(var2);
                    RecorderActivity.this.mLocalSavePicNameStr = var2;
                    RecorderActivity.this.gotoEdit();
                } else if (RecorderActivity.this.mUseMultiShoot) {
                    RecorderActivity.this.insertPicToGallery(var2);
                } else {
                    if (RecorderActivity.this.mIsSaveToAlbum) {
                        RecorderActivity.this.insertPicToGallery(var2);
                    }

                    RecorderActivity.this.mLocalSavePicNameStr = var2;
                    RecorderActivity.this.gotoEdit();
                }
            }

        }

        @SuppressLint("WrongConstant")
        public void onRecordFailed(int var1, String var2) {
            //Log.e("IRecorderListener", "onRecordFailed->" + var1 + "..." + var2);
            if (RecorderActivity.this.isScreen) {
                this.thing = true;
                if (var1 == -3) {
                    RecorderActivity.this.onAutoToast(RecorderActivity.this.getString(string.dialog_tips), RecorderActivity.this.getString(string.permission_audio_error_p_allow));
                } else if (var1 == -16) {
                    RecorderActivity.this.onAutoToast(RecorderActivity.this.getString(string.dialog_tips), RecorderActivity.this.getString(string.error_code, new Object[]{var1}));
                }

                RecorderActivity.this.mIsRecording = false;
                RecorderActivity.this.tvTimer.setVisibility(8);
                RecorderActivity.this.setLiveStreamStatus(false);
                RecorderActivity.this.mLocalSaveFileNameStr = null;
            } else {
                this.thing = true;
                if (var1 == -3) {
                    returnn.This(RecorderActivity.this, string.dialog_tips, string.permission_camera_error, var1);
                }

                RecorderActivity.this.mIsRecording = false;
                RecorderActivity.this.tvTimer1.setVisibility(8);
                RecorderActivity.this.setLiveStreamStatus(false);
                RecorderActivity.this.mLocalSaveFileNameStr = null;
            }

        }

        public void This(boolean var1) {
            this.of = var1;
        }

        public void onRecordEnd(int var1, String var2) {
            RecorderActivity.this.recordEndUI();
            VideoConfig var3;
            int var4;
            int var15;
            if (RecorderActivity.this.isScreen) {
                if (var1 >= 1) {
                    var3 = new VideoConfig();
                    RecorderActivity.this.onCheckRDEncypt(RecorderActivity.this.mLocalSaveFileNameStr);
                    var4 = switchh.This(VirtualVideo.getMediaInfo(RecorderActivity.this.mLocalSaveFileNameStr, var3));
                    int var7;
                    if (var4 > 0 && !RecorderActivity.this.startTrailer) {
                        ImageView var5 = (ImageView) RecorderActivity.this.mLinearSeekbar.getChildAt(RecorderActivity.this.mLinearSeekbar.getChildCount() - 1);
                        android.widget.LinearLayout.LayoutParams var6 = (android.widget.LinearLayout.LayoutParams) var5.getLayoutParams();
                        var7 = 0;
                        if (RecorderActivity.this.curPosition == 1) {
                            var7 = RecorderActivity.this.mVideoMaxTime;
                        } else if (RecorderActivity.this.curPosition == 0) {
                            var7 = RecorderActivity.this.mMVMaxTime;
                        }

                        var6.width = (int) ((float) RecorderActivity.this.m_DisplayWidth * ((float) var4 / (float) var7)) + 1;
                        var5.setLayoutParams(var6);
                        RecorderActivity.this.totalTime = RecorderActivity.this.totalTime + var4;
                    }

                    RecorderActivity.this.curTotal = RecorderActivity.this.totalTime;

                    try {
                        MediaObject var14 = VirtualVideo.createScene().addMedia(RecorderActivity.this.mLocalSaveFileNameStr);
                        RecorderActivity.this.mRecordVideoList.add(var14);
                    } catch (InvalidArgumentException var11) {
                        var11.printStackTrace();
                    }

                    if (!RecorderActivity.this.startTrailer) {
                        if (RecorderActivity.this.curPosition == 0) {
                            RecorderActivity.this.initScreenDuration(switchh.This((long) RecorderActivity.this.totalTime, false, true));
                        } else if (RecorderActivity.this.curPosition == 1) {
                            if (RecorderActivity.this.mVideoMaxTime != 0) {
                                RecorderActivity.this.initScreenDuration(switchh.This((long) RecorderActivity.this.totalTime, false, true));
                            } else {
                                RecorderActivity.this.initScreenDuration(switchh.This((long) RecorderActivity.this.totalTime, true, false));
                            }
                        } else {
                            RecorderActivity.this.initScreenDuration(switchh.This((long) RecorderActivity.this.totalTime, true, false));
                        }
                    }

                    RecorderActivity.this.setLiveStreamStatus(false);
                    if (!RecorderActivity.this.startTrailer) {
                        RecorderActivity.this.InitBtnBlack();
                        RecorderActivity.this.addView_black();
                        var15 = 0;

                        for (int var16 = 0; var16 < RecorderActivity.this.mLinearSeekbar.getChildCount(); ++var16) {
                            var7 = RecorderActivity.this.mLinearSeekbar.getChildAt(var16).getWidth();
                            if (var7 == 0) {
                                var7 = CoreUtils.dpToPixel(1.0F);
                            }

                            var15 += var7;
                        }

                        RecorderActivity.this.mTotalWidth = var15;
                    }

                    if (this.of) {
                        RecorderActivity.this.gotoEdit();
                    }
                }
            } else {
                if (var1 < 1) {
                    RecorderActivity.this.setLiveStreamStatus(false);
                    return;
                }

                var3 = new VideoConfig();
                RecorderActivity.this.onCheckRDEncypt(RecorderActivity.this.mLocalSaveFileNameStr);
                long var13 = (long) switchh.This(VirtualVideo.getMediaInfo(RecorderActivity.this.mLocalSaveFileNameStr, var3));
                if (var13 <= 0L) {
                    RecorderActivity.this.setLiveStreamStatus(false);
                    return;
                }

                if (!RecorderActivity.this.startTrailer) {
                    ImageView var17 = (ImageView) RecorderActivity.this.mLinearSeekbar1.getChildAt(RecorderActivity.this.mLinearSeekbar1.getChildCount() - 1);
                    android.widget.LinearLayout.LayoutParams var18 = (android.widget.LinearLayout.LayoutParams) var17.getLayoutParams();
                    int var8 = 0;
                    if (RecorderActivity.this.curPosition == 1) {
                        var8 = RecorderActivity.this.mVideoMaxTime;
                    } else if (RecorderActivity.this.curPosition == 0) {
                        var8 = RecorderActivity.this.mMVMaxTime;
                    }

                    int var9 = (int) ((float) RecorderActivity.this.m_DisplayWidth * ((float) var13 / (float) var8)) + 1;
                    var18.width = var9;
                    var17.setLayoutParams(var18);
                    RecorderActivity.this.totalTime = (int) ((long) RecorderActivity.this.totalTime + var13);
                    RecorderActivity.this.curTotal = RecorderActivity.this.totalTime;
                }

                try {
                    RecorderActivity.this.mRecordVideoList.add(VirtualVideo.createScene().addMedia(RecorderActivity.this.mLocalSaveFileNameStr));
                } catch (InvalidArgumentException var10) {
                    var10.printStackTrace();
                }

                if (!RecorderActivity.this.startTrailer) {
                    if (RecorderActivity.this.curPosition == 0) {
                        RecorderActivity.this.tvTimer1.setText(switchh.This((long) RecorderActivity.this.totalTime, false, true));
                    } else if (RecorderActivity.this.curPosition == 1) {
                        if (RecorderActivity.this.mVideoMaxTime != 0) {
                            RecorderActivity.this.tvTimer1.setText(switchh.This((long) RecorderActivity.this.totalTime, false, true));
                        } else {
                            RecorderActivity.this.tvTimer1.setText(switchh.This((long) RecorderActivity.this.totalTime, true, false));
                        }
                    } else {
                        RecorderActivity.this.tvTimer1.setText(switchh.This((long) RecorderActivity.this.totalTime, true, false));
                    }
                }

                if (!RecorderActivity.this.startTrailer) {
                    RecorderActivity.this.setLiveStreamStatus(false);
                    RecorderActivity.this.addView_black();
                    int var12 = 0;

                    for (var4 = 0; var4 < RecorderActivity.this.mLinearSeekbar1.getChildCount(); ++var4) {
                        var15 = RecorderActivity.this.mLinearSeekbar1.getChildAt(var4).getWidth();
                        if (var15 == 0) {
                            var15 = CoreUtils.dpToPixel(1.0F);
                        }

                        var12 += var15;
                    }

                    RecorderActivity.this.mTotalWidth = var12;
                }

                if (this.of) {
                    RecorderActivity.this.gotoEdit();
                }
            }

        }

        public void onRecordBegin(int var1, String var2) {
            RecorderActivity.this.recordBeginUI();
            if (RecorderActivity.this.isScreen) {
                if (this.thing) {
                    this.thing = false;
                    return;
                }

                if (!RecorderActivity.this.startTrailer) {
                    if (RecorderActivity.this.mLinearSeekbar.getChildCount() >= 2) {
                        ((ImageView) RecorderActivity.this.mLinearSeekbar.getChildAt(RecorderActivity.this.mLinearSeekbar.getChildCount() - 2)).setBackgroundColor(RecorderActivity.this.getResources().getColor(color.linear_seekbar_color));
                    }

                    RecorderActivity.this.addView_Red();
                    RecorderActivity.this.mBtnRecord.setBackgroundResource(drawable.btn_record_n);
                }

                if (RecorderCore.isRecording()) {
                    RecorderActivity.this.setLiveStreamStatus(true);
                    if (!RecorderActivity.this.startTrailer) {
                        RecorderActivity.this.ctlTimerCounter(true);
                    }
                } else {
                    thisss.thing(String.format(RecorderActivity.this.getString(string.livecamera_record_cannot_start) + ":%d", 0));
                    RecorderActivity.this.setLiveStreamStatus(false);
                    RecorderActivity.this.ctlTimerCounter(false);
                    RecorderActivity.this.onError();
                }
            } else {
                if (this.thing) {
                    this.thing = false;
                    return;
                }

                if (!RecorderActivity.this.startTrailer) {
                    if (RecorderActivity.this.mLinearSeekbar1.getChildCount() >= 2) {
                        ((ImageView) RecorderActivity.this.mLinearSeekbar1.getChildAt(RecorderActivity.this.mLinearSeekbar1.getChildCount() - 2)).setBackgroundColor(RecorderActivity.this.getResources().getColor(color.linear_seekbar_color));
                    }

                    RecorderActivity.this.addView_Red();
                    RecorderActivity.this.mBtnRecord1.setBackgroundResource(drawable.btn_record_n);
                }

                if (RecorderCore.isRecording()) {
                    RecorderActivity.this.setLiveStreamStatus(true);
                    if (!RecorderActivity.this.startTrailer) {
                        RecorderActivity.this.ctlTimerCounter(true);
                    }
                } else {
                    thisss.thing(String.format(RecorderActivity.this.getString(string.livecamera_record_cannot_start) + ":%d", 0));
                    RecorderActivity.this.setLiveStreamStatus(false);
                    RecorderActivity.this.ctlTimerCounter(false);
                    RecorderActivity.this.onError();
                }
            }

        }

        public void onCamera(int var1, String var2) {
            if (RecorderActivity.this.isScreen) {
                if (var1 == -2) {
                    RecorderActivity.this.bCameraPrepared = false;
                    if (null != RecorderActivity.this.mDlgCameraFailed) {
                        RecorderActivity.this.mDlgCameraFailed.dismiss();
                        RecorderActivity.this.mDlgCameraFailed = null;
                    }

                    RecorderActivity.this.mDlgCameraFailed = returnn.This(RecorderActivity.this, RecorderActivity.this.getString(string.dialog_tips), RecorderActivity.this.getString(string.permission_camera_error_p_allow), RecorderActivity.this.getString(string.exit), new android.content.DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface var1, int var2) {
                            RecorderActivity.this.finish();
                        }
                    }, RecorderActivity.this.getString(string.setting), new android.content.DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface var1, int var2) {
                            switchh.of(RecorderActivity.this, RecorderActivity.this.getPackageName());
                        }
                    });
                    RecorderActivity.this.mDlgCameraFailed.setCancelable(false);
                    RecorderActivity.this.mDlgCameraFailed.setCanceledOnTouchOutside(false);
                }
            } else if (var1 == -2) {
                RecorderActivity.this.bCameraPrepared = false;
                if (null != RecorderActivity.this.mDlgCameraFailed) {
                    RecorderActivity.this.mDlgCameraFailed.dismiss();
                    RecorderActivity.this.mDlgCameraFailed = null;
                }

                RecorderActivity.this.mDlgCameraFailed = returnn.This(RecorderActivity.this, RecorderActivity.this.getString(string.dialog_tips), RecorderActivity.this.getString(string.permission_camera_error_p_allow), RecorderActivity.this.getString(string.exit), new android.content.DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface var1, int var2) {
                        RecorderActivity.this.finish();
                    }
                }, RecorderActivity.this.getString(string.setting), new android.content.DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface var1, int var2) {
                        switchh.of(RecorderActivity.this, RecorderActivity.this.getPackageName());
                    }
                });
                RecorderActivity.this.mDlgCameraFailed.setCancelable(false);
                RecorderActivity.this.mDlgCameraFailed.setCanceledOnTouchOutside(false);
            }

        }

        @SuppressLint("WrongConstant")
        public void onPrepared(int var1, String var2) {
            if (var1 == 1) {
                if (RecorderActivity.this.enableFace && null != RecorderActivity.this.faceUnityHandler) {
                    RecorderActivity.this.faceUnityHandler.thing();
                }

                RecorderActivity.this.resetBeautify();
                RecorderActivity.this.mBtnSwitchCamera.setVisibility(0);
                RecorderActivity.this.mBtnSwitchCamera1.setVisibility(0);
                RecorderActivity.this.initCameraFilterListItems();
                RecorderActivity.this.mHandler.postDelayed(RecorderActivity.this.mRunnableEffect, 300L);
                RecorderActivity.this.startOpenCamGate();
                RecorderActivity.this.onSureBg();
                if (null != RecorderActivity.this.faceUnityHandler) {
                    RecorderActivity.this.faceUnityHandler.This(false);
                }
            }

        }

        public void onGetRecordStatus(int var1, int var2, int var3) {
            ImageView var5;
            android.widget.LinearLayout.LayoutParams var6;
            int var7;
            if (RecorderActivity.this.isScreen) {
                if (RecorderActivity.this.startTrailer) {
                    if (var1 > RecorderActivity.this.trailerTime || var1 > RecorderActivity.this.osdEnd) {
                        RecorderActivity.this.onCloseOrPauseRecordClick();
                    }

                    return;
                }

                if (RecorderActivity.this.curPosition == 0) {
                    if (RecorderActivity.this.mLinearSeekbar.getChildCount() > 0 && RecorderActivity.this.mIsRecording) {
                        var5 = (ImageView) RecorderActivity.this.mLinearSeekbar.getChildAt(RecorderActivity.this.mLinearSeekbar.getChildCount() - 1);
                        var6 = (android.widget.LinearLayout.LayoutParams) var5.getLayoutParams();
                        var7 = (int) ((float) RecorderActivity.this.m_DisplayWidth * ((float) var1 / (float) RecorderActivity.this.mMVMaxTime)) + 1;
                        if (RecorderActivity.this.totalTime + var1 > RecorderActivity.this.mMVMaxTime) {
                            RecorderActivity.this.onCloseOrPauseRecordClick();
                            return;
                        }

                        var6.width = var7;
                        var5.setLayoutParams(var6);
                    }

                    RecorderActivity.this.initScreenDuration(switchh.This((long) (RecorderActivity.this.totalTime + var1), false, true));
                } else if (RecorderActivity.this.curPosition == 1) {
                    if (RecorderActivity.this.mVideoMaxTime != 0) {
                        if (RecorderActivity.this.mLinearSeekbar.getChildCount() > 0 && RecorderActivity.this.mIsRecording) {
                            var5 = (ImageView) RecorderActivity.this.mLinearSeekbar.getChildAt(RecorderActivity.this.mLinearSeekbar.getChildCount() - 1);
                            var6 = (android.widget.LinearLayout.LayoutParams) var5.getLayoutParams();
                            if (RecorderActivity.this.totalTime + var1 > RecorderActivity.this.mVideoMaxTime) {
                                RecorderActivity.this.onCloseOrPauseRecordClick();
                                return;
                            }

                            var6.width = (int) ((float) RecorderActivity.this.m_DisplayWidth * ((float) var1 / (float) RecorderActivity.this.mVideoMaxTime)) + 1;
                            var5.setLayoutParams(var6);
                        }

                        RecorderActivity.this.initScreenDuration(switchh.This((long) (RecorderActivity.this.totalTime + var1), false, true));
                    } else {
                        RecorderActivity.this.initScreenDuration(switchh.This((long) (RecorderActivity.this.totalTime + var1), true, false));
                    }
                }

                RecorderActivity.this.curTotal = RecorderActivity.this.totalTime + var1;
                RecorderActivity.this.setRecordOSDProgress(RecorderActivity.this.curTotal);
            } else {
                if (RecorderActivity.this.startTrailer) {
                    if (var1 > RecorderActivity.this.trailerTime || var1 > RecorderActivity.this.osdEnd) {
                        RecorderActivity.this.onCloseOrPauseRecordClick();
                    }

                    return;
                }

                if (RecorderActivity.this.curPosition == 0) {
                    if (RecorderActivity.this.mLinearSeekbar1.getChildCount() > 0 && RecorderActivity.this.mIsRecording) {
                        var5 = (ImageView) RecorderActivity.this.mLinearSeekbar1.getChildAt(RecorderActivity.this.mLinearSeekbar1.getChildCount() - 1);
                        var6 = (android.widget.LinearLayout.LayoutParams) var5.getLayoutParams();
                        var7 = (int) ((float) RecorderActivity.this.m_DisplayWidth * ((float) var1 / (float) RecorderActivity.this.mMVMaxTime)) + 1;
                        if (RecorderActivity.this.totalTime + var1 > RecorderActivity.this.mMVMaxTime) {
                            RecorderActivity.this.onCloseOrPauseRecordClick();
                            return;
                        }

                        var6.width = var7;
                        var5.setLayoutParams(var6);
                    }

                    RecorderActivity.this.tvTimer1.setText(switchh.This((long) (RecorderActivity.this.totalTime + var1), false, true));
                } else if (RecorderActivity.this.curPosition == 1) {
                    if (RecorderActivity.this.mVideoMaxTime != 0) {
                        if (RecorderActivity.this.mLinearSeekbar1.getChildCount() > 0 && RecorderActivity.this.mIsRecording) {
                            var5 = (ImageView) RecorderActivity.this.mLinearSeekbar1.getChildAt(RecorderActivity.this.mLinearSeekbar1.getChildCount() - 1);
                            var6 = (android.widget.LinearLayout.LayoutParams) var5.getLayoutParams();
                            var7 = (int) ((float) RecorderActivity.this.m_DisplayWidth * ((float) var1 / (float) RecorderActivity.this.mVideoMaxTime)) + 1;
                            RecorderActivity.this.curTotal = RecorderActivity.this.totalTime + var1;
                            if (RecorderActivity.this.totalTime + var1 > RecorderActivity.this.mVideoMaxTime) {
                                RecorderActivity.this.onCloseOrPauseRecordClick();
                                return;
                            }

                            var6.width = var7;
                            var5.setLayoutParams(var6);
                        }

                        RecorderActivity.this.tvTimer1.setText(switchh.This((long) (RecorderActivity.this.totalTime + var1), false, true));
                    } else {
                        RecorderActivity.this.tvTimer1.setText(switchh.This((long) (RecorderActivity.this.totalTime + var1), true, false));
                    }
                }

                RecorderActivity.this.curTotal = RecorderActivity.this.totalTime + var1;
                RecorderActivity.this.setRecordOSDProgress(RecorderActivity.this.curTotal);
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
                int var2 = this.This + switchh.thing(RecorderActivity.this);
                if (RecorderActivity.this.mOrientationCompensation != var2) {
                    if (RecorderActivity.this.mSquareCameraLayout.getVisibility() == 0) {
                        RecorderActivity.this.mOrientationCompensation = 0;
                    } else {
                        RecorderActivity.this.mOrientationCompensation = var2;
                    }

                    if (RecorderActivity.this.tempOrientation != RecorderActivity.this.mOrientationCompensation && !RecorderCore.isRecording() && RecorderActivity.this.mRecordVideoList.size() <= 0) {
                        RecorderActivity.this.setOrientationIndicator(RecorderActivity.this.mOrientationCompensation);
                        RecorderActivity.this.onOrientationFilter();
                    }
                }

            }
        }
    }

    private class intt implements Runnable {
        private boolean thing = false;

        public intt(boolean var2) {
            this.thing = var2;
        }

        public void run() {
            RecorderActivity.this.iListener.This(this.thing);
            RecorderCore.stopRecord();
        }
    }
}

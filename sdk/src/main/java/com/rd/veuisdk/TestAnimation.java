package com.rd.veuisdk;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.DialogInterface.OnCancelListener;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import androidx.annotation.Nullable;
import android.util.Log;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.SeekBar.OnSeekBarChangeListener;

import com.rd.lib.ui.PreviewFrameLayout;
import com.rd.lib.utils.CoreUtils;
import com.rd.vecore.Music;
import com.rd.vecore.VirtualVideo;
import com.rd.vecore.VirtualVideoView;
import com.rd.vecore.VirtualVideo.OnInfoListener;
import com.rd.vecore.VirtualVideoView.VideoViewListener;
import com.rd.vecore.exception.InvalidArgumentException;
import com.rd.vecore.exception.InvalidStateException;
import com.rd.vecore.listener.ExportListener;
import com.rd.vecore.models.AspectRatioFitMode;
import com.rd.vecore.models.MediaObject;
import com.rd.vecore.models.MediaType;
import com.rd.vecore.models.PermutationMode;
import com.rd.vecore.models.Scene;
import com.rd.vecore.models.Transition;
import com.rd.vecore.models.TransitionType;
import com.rd.vecore.models.VideoConfig;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.ui.intt;
import com.rd.veuisdk.ui.intt.doo;
import com.rd.veuisdk.utils.charr;
import com.rd.veuisdk.utils.forr;
import com.rd.veuisdk.utils.importt;
import com.rd.veuisdk.utils.returnn;
import com.rd.veuisdk.utils.switchh;
import com.rd.veuisdk.utils.throwss;
import com.rd.veuisdk.utils.voidd;

import java.io.File;
import java.util.ArrayList;

public class TestAnimation extends BaseActivity {
    private PreviewFrameLayout This;
    private VirtualVideo thing;
    private VirtualVideoView of;
    private ImageView darkness;
    private TextView I;
    private TextView acknowledge;
    private SeekBar mine;
    private String From = "TestAnimation";
    private ArrayList<String> The;
    private forr Tempest = null;
    private boolean V = false;
    private final float i = 1.0F;
    private Button Though;
    private boolean thiss = true;
    private String be = null;
    private String madness;
    private OnClickListener yet;
    private int there;
    private Handler is;
    private Dialog method;
    private ExportListener in;
    private OnClickListener t;

    public TestAnimation() {
        TestAnimation.this.yet = new OnClickListener() {
            public void onClick(View var1) {
                if (TestAnimation.this.of.isPlaying()) {
                    TestAnimation.this.thing();
                } else {
                    TestAnimation.this.This();
                }

            }
        };
        TestAnimation.this.there = 6;
        TestAnimation.this.in = new ExportListener() {
            private intt thing = null;
            private Dialog of = null;
            private boolean darkness = false;

            public boolean onExporting(int var1, int var2) {
                if (null != this.thing) {
                    this.thing.thing(var1);
                    this.thing.This(var2);
                }

                return !this.darkness;
            }

            @SuppressLint("WrongConstant")
            public void onExportStart() {
                this.darkness = false;
                if (this.thing == null) {
                    this.thing = returnn.This(TestAnimation.this, TestAnimation.this.getString(string.exporting), false, false, new OnCancelListener() {
                        public void onCancel(DialogInterface var1) {
                            darkness = true;
                            TestAnimation.this.is.obtainMessage(6).sendToTarget();
                        }
                    });
                    this.thing.setCanceledOnTouchOutside(false);
                    this.thing.This(new doo () {
                        public void This () {
                            of = returnn.This(TestAnimation.this, "", TestAnimation.this.getString(string.cancel_export), TestAnimation.this.getString(string.no), new android.content.DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface var1, int var2) {
                                }
                            }, TestAnimation.this.getString(string.yes), new android.content.DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface var1, int var2) {
                                    if (thing != null) {
                                        thing.cancel();
                                    }

                                }
                            });
                        }
                    });
                    TestAnimation.this.setRequestedOrientation(1);
                }

                TestAnimation.this.getWindow().addFlags(128);
            }

            public void onExportEnd(int var1) {
                TestAnimation.this.getWindow().clearFlags(128);
                if (!TestAnimation.this.isFinishing()) {
                    if (this.thing != null) {
                        this.thing.dismiss();
                        this.thing = null;
                    }

                    if (this.of != null) {
                        this.of.dismiss();
                        this.of.cancel();
                        this.of = null;
                    }
                }

                Log.e(TestAnimation.this.From, "onExportEnd: " + var1);
                if (var1 >= VirtualVideo.RESULT_SUCCESS) {
                    Intent var2 = new Intent();
                    var2.putExtra("edit_result", TestAnimation.this.madness);
                    TestAnimation.this.setResult(-1, var2);
                    TestAnimation.this.finish();
                } else {
                    if (null != TestAnimation.this.method) {
                        TestAnimation.this.method.cancel();
                    }

                    (new File(TestAnimation.this.madness)).delete();

                    try {
                        TestAnimation.this.This(TestAnimation.this.thing);
                        TestAnimation.this.This();
                    } catch (InvalidStateException var3) {
                        var3.printStackTrace();
                    } catch (InvalidArgumentException var4) {
                        var4.printStackTrace();
                    }
                }

            }
        };
        TestAnimation.this.t = new OnClickListener() {
            public void onClick(View var1) {
                TestAnimation.this.clickView(var1);
            }
        };
    }

    protected void onCreate(@Nullable Bundle var1) {
        super.onCreate(var1);
        TestAnimation.this.setContentView(layout.activity_test_animation);
        TestAnimation.this.V = false;
        TestAnimation.this.Tempest = new forr () ;

        try {
            TestAnimation.this.be = importt.thing("asset", "huiyi.mp3");
            CoreUtils.assetRes2File(TestAnimation.this.getAssets(), "music/huiyi.mp3", TestAnimation.this.be);
        } catch (Exception var5) {
            TestAnimation.this.be = null;
        }

        TestAnimation.this.This = (PreviewFrameLayout) TestAnimation.this.findViewById(id.rlPreview);
        TestAnimation.this.This.setAspectRatio(1.0D);
        TestAnimation.this.of = (VirtualVideoView) TestAnimation.this.findViewById(id.vvMediaPlayer);
        TestAnimation.this.darkness = (ImageView) TestAnimation.this.findViewById(id.ivPlayerState);
        TestAnimation.this.thiss = TestAnimation.this.getIntent().getBooleanExtra("enableAnim", true);
        TestAnimation.this.The = TestAnimation.this.getIntent().getStringArrayListExtra("videopath");
        if (null == TestAnimation.this.The || TestAnimation.this.The.size() < 1) {
            TestAnimation.this.onBackPressed();
            TestAnimation.this.onToast(TestAnimation.this.getString(string.select_medias));
        }

        TestAnimation.this.I = (TextView) TestAnimation.this.findViewById(id.tvEditorCurrentPos);
        TestAnimation.this.acknowledge = (TextView) TestAnimation.this.findViewById(id.tvEditorDuration);
        TestAnimation.this.mine = (SeekBar) TestAnimation.this.findViewById(id.sbEditor);
        TestAnimation.this.This.setOnClickListener(TestAnimation.this.yet);
        TestAnimation.this.darkness.setOnClickListener(TestAnimation.this.yet);
        TestAnimation.this.Though = (Button) TestAnimation.this.findViewById(id.testAnim);
        TestAnimation.this.Though.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                TestAnimation.this.V = !TestAnimation.this.V;
                if (TestAnimation.this.V) {
                    TestAnimation.this.Though.setText(TestAnimation.this.getString(string.clearanim));
                } else {
                    TestAnimation.this.Though.setText(TestAnimation.this.getString(string.addanim));
                }

                try {
                    returnn.This(TestAnimation.this, string.isloading);
                    TestAnimation.this.of.stop();
                    TestAnimation.this.of.reset();
                    TestAnimation.this.of.setPreviewAspectRatio(1.0F);
                    TestAnimation.this.mine.setProgress(0);
                    TestAnimation.this.I();
                    TestAnimation.this.of.setAspectRatioFitMode(AspectRatioFitMode.IGNORE_ASPECTRATIO);
                    TestAnimation.this.This(TestAnimation.this.thing);
                    TestAnimation.this.thing.build(TestAnimation.this.of);
                } catch (InvalidStateException var3) {
                    var3.printStackTrace();
                } catch (InvalidArgumentException var4) {
                    var4.printStackTrace();
                }

            }
        });
        TestAnimation.this.findViewById(id.export).setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                TestAnimation.this.of();
            }
        });
        TestAnimation.this.mine.setOnSeekBarChangeListener(new OnSeekBarChangeListener() {
            boolean This = false;

            public void onProgressChanged(SeekBar var1, int var2, boolean var3) {
                if (var3) {
                    TestAnimation.this.thing((int) (1000.0D * (0.0D + (double) TestAnimation.this.of.getDuration()) * (double) var2 / (double) var1.getMax()));
                }

            }

            public void onStartTrackingTouch(SeekBar var1) {
                this.This = TestAnimation.this.of.isPlaying();
                TestAnimation.this.thing();
            }

            public void onStopTrackingTouch(SeekBar var1) {
                if (this.This) {
                    TestAnimation.this.This();
                }

            }
        });
        TestAnimation.this.thing = new VirtualVideo();
        TestAnimation.this.acknowledge();

        try {
            returnn.This(TestAnimation.this, string.isloading);
            TestAnimation.this.of.reset();
            TestAnimation.this.of.setPreviewAspectRatio(1.0F);
            TestAnimation.this.of.setAspectRatioFitMode(AspectRatioFitMode.IGNORE_ASPECTRATIO);
            TestAnimation.this.This(TestAnimation.this.thing);
            TestAnimation.this.thing.build(TestAnimation.this.of);
        } catch (InvalidStateException var3) {
            var3.printStackTrace();
        } catch (InvalidArgumentException var4) {
            var4.printStackTrace();
        }

        TestAnimation.this.darkness();
    }

    protected void onDestroy() {
        super.onDestroy();
        if (null != TestAnimation.this.of) {
            TestAnimation.this.of.cleanUp();
            TestAnimation.this.of = null;
        }

        if (null != TestAnimation.this.thing) {
            TestAnimation.this.thing.reset();
            TestAnimation.this.thing.release();
        }

    }

    private void of() {
        TestAnimation.this.of.stop();
        TestAnimation.this.mine.setProgress(0);

        try {
            VirtualVideo var1 = new VirtualVideo();
            TestAnimation.this.This(var1);
            TestAnimation.this.madness = importt.thing((String) null);
            VideoConfig var2 = new VideoConfig();
            short var3 = 720;
            var2.setVideoSize(var3, (int) ((float) var3 / 1.0F));
            var2.setVideoEncodingBitRate(3000000);
            var2.setVideoFrameRate(24);
            var2.setKeyFrameTime(1);
            var2.enableHWDecoder(false);
            var2.enableHWEncoder(true);
            var1.export(TestAnimation.this, TestAnimation.this.madness, var2, TestAnimation.this.in);
        } catch (InvalidStateException var4) {
            var4.printStackTrace();
        } catch (InvalidArgumentException var5) {
            var5.printStackTrace();
        }

    }

    private void darkness() {
        TestAnimation.this.is = new Handler(TestAnimation.this.getMainLooper()) {
            public void handleMessage(Message var1) {
                if (var1.what == 6) {
                    TestAnimation.this.method = returnn.This(TestAnimation.this, TestAnimation.this.getString(string.canceling), false, new OnCancelListener() {
                        public void onCancel(DialogInterface var1) {
                            TestAnimation.this.method = null;
                        }
                    });
                    TestAnimation.this.is.postDelayed(new Runnable() {
                        public void run() {
                            if (null != TestAnimation.this.method) {
                                TestAnimation.this.method.setCancelable(true);
                            }

                        }
                    }, 5000L);
                }

            }
        };
    }

    private void This(VirtualVideo var1) throws InvalidStateException, InvalidArgumentException {
        var1.reset();
        byte var2 = 2;
        float var3 = 0.0F;

        for (int var4 = 0; var4 < var2; ++var4) {
            Scene var5 = VirtualVideo.createScene();
            var5.setPermutationMode(PermutationMode.COMBINATION_MODE);
            int var6 = TestAnimation.this.The.size();

            for (int var7 = 0; var7 < var6; ++var7) {
                MediaObject var8 = new MediaObject(TestAnimation.this, (String) TestAnimation.this.The.get(var7));
                float var9 = 0.0F;
                if (var8.getMediaType() == MediaType.MEDIA_IMAGE_TYPE) {
                    var9 = 15.0F;
                    var8.setIntrinsicDuration(var9);
                    var8.setAlpha(0.5F);
                } else {
                    var8.setIndependentMixFactor(true);
                    var8.setMixFactor(80);
                    var9 = var8.getDuration();
                }

                RectF var10 = new RectF();
                if (var7 < 4) {
                    var10.set(0.25F * (float) var7, 0.1F, 0.25F * (float) (var7 + 1), 0.45F);
                } else {
                    int var11 = var7 - 4;
                    var10.set(0.25F * (float) var11, 0.6F, 0.25F * (float) (var11 + 1), 0.96F);
                }

                if (TestAnimation.this.thiss) {
                    if (TestAnimation.this.V) {
                        var8.setShowRectF(var10);
                        var8.setAnimationList(TestAnimation.this.Tempest.This(var7 + 1, var10, var9));
                    } else {
                        var8.setShowRectF(var10);
                    }

                    var8.setAspectRatioFitMode(AspectRatioFitMode.KEEP_ASPECTRATIO_EXPANDING);
                } else {
                    var8.setAspectRatioFitMode(AspectRatioFitMode.KEEP_ASPECTRATIO);
                    if (TestAnimation.this.V) {
                        var8.setShowRectF(new RectF(0.0F, 0.0F, 1.0F, 1.0F));
                        var8.setAnimationList(TestAnimation.this.Tempest.This(var7 % 2 == 0 ? 102 : 101, var10, var9));
                    } else {
                        var8.setShowPointFs(new PointF(0.2F, 0.3F), new PointF(0.95F, 0.4F), new PointF(0.1F, 0.5F), new PointF(0.8F, 0.8F));
                        var8.setBackgroundVisiable(false);
                    }
                }

                var5.addMedia(var8);
            }

            if (var4 < var2 - 1) {
                Transition var13 = new Transition(TransitionType.TRANSITION_GRAY, "asset:///transition/transition_180.JPG");
                var13.setDuration(2.0F);
                var5.setTransition(var13);
            }

            var1.addScene(var5);
        }

        Log.e(TestAnimation.this.From, "reload: " + var3);
        if (voidd.isExist(TestAnimation.this.be)) {
            Music var12 = VirtualVideo.createMusic(TestAnimation.this.be);
            if (null != var12) {
                var12.setMixFactor(50);
                var1.addMusic(var12);
            }
        }

    }

    protected void onPause() {
        super.onPause();
        TestAnimation.this.thing();
    }

    public void This() {
        TestAnimation.this.of.start();
        TestAnimation.this.darkness.setImageResource(drawable.btn_pause);
        throwss.This(TestAnimation.this, TestAnimation.this.darkness);
    }

    public void thing() {
        if (TestAnimation.this.of.isPlaying()) {
            TestAnimation.this.of.pause();
        }

        TestAnimation.this.I();
    }

    @SuppressLint("WrongConstant")
    private void I() {
        TestAnimation.this.darkness.clearAnimation();
        TestAnimation.this.darkness.setImageResource(drawable.btn_play);
        TestAnimation.this.darkness.setVisibility(0);
    }

    private void acknowledge() {
        TestAnimation.this.of.setOnInfoListener(new OnInfoListener() {
            public boolean onInfo(int var1, int var2, Object var3) {
                return false;
            }
        });
        TestAnimation.this.of.setOnPlaybackListener(new VideoViewListener() {
            public void onPlayerPrepared() {
                returnn.This();
                Log.e(TestAnimation.this.From, "onPlayerPrepared: " + TestAnimation.this.of.getDuration());
                float var1 = (float) TestAnimation.this.of.getVideoWidth() / ((float) TestAnimation.this.of.getVideoHeight() + 0.0F);
                TestAnimation.this.mine.setMax( switchh.This(TestAnimation.this.of.getDuration()));
                TestAnimation.this.I();
            }

            public boolean onPlayerError(int var1, int var2) {
                returnn.This();
                switchh.This(TestAnimation.this, string.preview_error);
                return false;
            }

            public void onPlayerCompletion() {
                TestAnimation.this.mine();
            }

            public void onGetCurrentPosition(float var1) {
                int var2 = switchh.This(var1);
                TestAnimation.this.mine.setProgress(var2);
                TestAnimation.this.I.setText(TestAnimation.this.This(var2));
            }
        });
    }

    private String This(int var1) {
        return charr.This((long) var1, false, true);
    }

    private void thing(int var1) {
        TestAnimation.this.of.seekTo((float) var1 / 1000.0F);
        TestAnimation.this.I.setText(TestAnimation.this.This(var1));
    }

    @SuppressLint("WrongConstant")
    private void mine() {
        TestAnimation.this.thing(0);
        TestAnimation.this.mine.setProgress(0);
        TestAnimation.this.darkness.setImageResource(drawable.btn_play);
        TestAnimation.this.darkness.setVisibility(0);
        TestAnimation.this.I.setText(charr.This(0L, false, true));
        Log.e(TestAnimation.this.From, "onComplete: ");
    }
}

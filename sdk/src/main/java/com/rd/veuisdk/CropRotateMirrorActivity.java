package com.rd.veuisdk;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.DialogInterface.OnCancelListener;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.animation.AnimationUtils;
import android.widget.TextView;

import com.rd.lib.ui.ExtButton;
import com.rd.lib.ui.PreviewFrameLayout;
import com.rd.vecore.VirtualVideo;
import com.rd.vecore.VirtualVideoView;
import com.rd.vecore.VirtualVideo.OnInfoListener;
import com.rd.vecore.VirtualVideoView.VideoViewListener;
import com.rd.vecore.exception.InvalidStateException;
import com.rd.vecore.models.FlipType;
import com.rd.vecore.models.MediaObject;
import com.rd.vecore.models.Scene;
import com.rd.vecore.models.VideoConfig;
import com.rd.vecore.utils.MiscUtils;
import com.rd.veuisdk.R.anim;
import com.rd.veuisdk.R.array;
import com.rd.veuisdk.R.color;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.crop.CropView;
import com.rd.veuisdk.crop.CropView.doo;
import com.rd.veuisdk.model.VideoOb;
import com.rd.veuisdk.utils.returnn;

public class CropRotateMirrorActivity extends BaseActivity {
    private final int This = 2;
    private final int thing = 1;
    private final int of = 0;
    private VirtualVideoView darkness;
    private TextView I;
    private ExtButton acknowledge;
    private ExtButton mine;
    private CropView From;
    private TextView The;
    private PreviewFrameLayout Tempest;
    private Scene V;
    private MediaObject i;
    private VideoOb Though;
    private RectF thiss;
    private RectF be;
    private int madness;
    private double yet;
    private int there;
    private FlipType is;
    private boolean method = true;
    private boolean in;
    private float t = -1.0F;
    private View Hamlet;
    private boolean II = false;
    private boolean ii = false;
    private String What;
    private RectF s = null;
    private boolean a = false;
    private OnInfoListener name;

    public CropRotateMirrorActivity() {
        CropRotateMirrorActivity.this.name = new OnInfoListener() {
            public boolean onInfo(int var1, int var2, Object var3) {
                if (var1 == 2) {
                    returnn.This(CropRotateMirrorActivity.this, string.isloading, false, (OnCancelListener)null);
                }

                return false;
            }
        };
    }

    static void This(Context var0, Scene var1, float var2, boolean var3, int var4) {
        Intent var5 = new Intent();
        var5.setClass(var0, CropRotateMirrorActivity.class);
        var5.putExtra("intent_extra_scene", var1);
        var5.putExtra("show_proportion", false);
        var5.putExtra("media_asp", var2);
        var5.putExtra("hide_mirror", var3);
        ((Activity)var0).startActivityForResult(var5, var4);
    }

    static void This(Context var0, Scene var1, int var2) {
        Intent var3 = new Intent();
        var3.setClass(var0, CropRotateMirrorActivity.class);
        var3.putExtra("intent_extra_scene", var1);
        var3.putExtra("show_proportion", false);
        var3.putExtra("hide_mirror", false);
        var3.putExtra("hide_mirror_menu", true);
        var3.putExtra("hide_cropview", true);
        var3.putExtra("title", var0.getString(string.preview_rotate));
        ((Activity)var0).startActivityForResult(var3, var2);
    }

    @SuppressLint("WrongConstant")
    protected void onCreate(Bundle var1) {
        super.onCreate(var1);
        CropRotateMirrorActivity.this.mStrActivityPageName = CropRotateMirrorActivity.this.getString(string.preview_edit_pic);
        CropRotateMirrorActivity.this.setContentView(layout.activity_video_rotate_crop);
        Intent var2 = CropRotateMirrorActivity.this.getIntent();
        CropRotateMirrorActivity.this.V = (Scene)var2.getParcelableExtra("intent_extra_scene");
        CropRotateMirrorActivity.this.t = var2.getFloatExtra("media_asp", -1.0F);
        CropRotateMirrorActivity.this.method = var2.getBooleanExtra("show_proportion", true);
        boolean var3 = var2.getBooleanExtra("hide_mirror", false);
        CropRotateMirrorActivity.this.ii = var2.getBooleanExtra("hide_cropview", false);
        CropRotateMirrorActivity.this.What = var2.getStringExtra("title");
        if (!var3) {
            CropRotateMirrorActivity.this.II = var2.getBooleanExtra("hide_mirror_menu", false);
            if (CropRotateMirrorActivity.this.II) {
                CropRotateMirrorActivity.this.findViewById(id.ivMirrorLeftright).setVisibility(8);
                CropRotateMirrorActivity.this.findViewById(id.ivMirrorUpdown).setVisibility(8);
            }
        }

        if (!CropRotateMirrorActivity.this.method) {
            CropRotateMirrorActivity.this.findViewById(id.ivProportionLayout).setVisibility(8);
        }

        if (null == CropRotateMirrorActivity.this.V) {
            CropRotateMirrorActivity.this.finish();
        } else {
            CropRotateMirrorActivity.this.i = (MediaObject)CropRotateMirrorActivity.this.V.getAllMedia().get(0);
            CropRotateMirrorActivity.this.Though = (VideoOb)CropRotateMirrorActivity.this.i.getTag();
            if (null == CropRotateMirrorActivity.this.Though) {
                CropRotateMirrorActivity.this.Though = VideoOb.This(CropRotateMirrorActivity.this.i.getMediaPath());
                CropRotateMirrorActivity.this.i.setTag(CropRotateMirrorActivity.this.Though);
            }

            if (-1.0F != CropRotateMirrorActivity.this.t) {
                CropRotateMirrorActivity.this.thiss = new RectF();
                Rect var4 = new Rect();
                MiscUtils.fixClipRect(CropRotateMirrorActivity.this.t, CropRotateMirrorActivity.this.i.getWidth(), CropRotateMirrorActivity.this.i.getHeight(), var4);
                CropRotateMirrorActivity.this.i.setClipRectF(new RectF(var4));
            }

            CropRotateMirrorActivity.this.Hamlet = CropRotateMirrorActivity.this.findViewById(id.llRotateMirror);
            if (var3) {
                CropRotateMirrorActivity.this.Hamlet.setVisibility(8);
            }

            CropRotateMirrorActivity.this.thing();
            CropRotateMirrorActivity.this.I();
        }
    }

    @SuppressLint("WrongConstant")
    protected void onPause() {
        if (CropRotateMirrorActivity.this.From != null) {
            CropRotateMirrorActivity.this.s = CropRotateMirrorActivity.this.From.This();
            if (!CropRotateMirrorActivity.this.a) {
                CropRotateMirrorActivity.this.From.setVisibility(4);
            }
        }

        CropRotateMirrorActivity.this.This();
        super.onPause();
    }

    protected void onResume() {
        if (CropRotateMirrorActivity.this.s != null) {
            RectF var1 = new RectF(CropRotateMirrorActivity.this.s);
            CropRotateMirrorActivity.this.thiss = var1;
            CropRotateMirrorActivity.this.From.This(var1, var1, 0);
        }

        CropRotateMirrorActivity.this.From();
        super.onResume();
    }

    private void This() {
        if (CropRotateMirrorActivity.this.darkness.isPlaying()) {
            CropRotateMirrorActivity.this.darkness.pause();
        }

    }

    protected void onDestroy() {
        if (CropRotateMirrorActivity.this.darkness != null) {
            CropRotateMirrorActivity.this.darkness.cleanUp();
            CropRotateMirrorActivity.this.darkness = null;
        }

        super.onDestroy();
    }

    public void onBackPressed() {
        CropRotateMirrorActivity.this.darkness.stop();
        CropRotateMirrorActivity.this.finish();
        CropRotateMirrorActivity.this.overridePendingTransition(0, 0);
    }

    @SuppressLint("WrongConstant")
    private void thing() {
        CropRotateMirrorActivity.this.darkness = (VirtualVideoView)CropRotateMirrorActivity.this.findViewById(id.vvMediaPlayer);
        CropRotateMirrorActivity.this.I = (TextView)CropRotateMirrorActivity.this.findViewById(id.tvTitle);
        CropRotateMirrorActivity.this.acknowledge = (ExtButton)CropRotateMirrorActivity.this.findViewById(id.btnLeft);
        CropRotateMirrorActivity.this.mine = (ExtButton)CropRotateMirrorActivity.this.findViewById(id.btnRight);
        CropRotateMirrorActivity.this.From = (CropView)CropRotateMirrorActivity.this.findViewById(id.cvVideoCrop);
        CropRotateMirrorActivity.this.The = (TextView)CropRotateMirrorActivity.this.findViewById(id.tvResetAll);
        CropRotateMirrorActivity.this.Tempest = (PreviewFrameLayout)CropRotateMirrorActivity.this.findViewById(id.rlVideoCropFramePreview);
        CropRotateMirrorActivity.this.acknowledge.setVisibility(4);
        CropRotateMirrorActivity.this.mine.setVisibility(4);
        if (!TextUtils.isEmpty(CropRotateMirrorActivity.this.What)) {
            CropRotateMirrorActivity.this.I.setText(CropRotateMirrorActivity.this.What);
        } else {
            CropRotateMirrorActivity.this.I.setText(CropRotateMirrorActivity.this.mStrActivityPageName);
        }

        CropRotateMirrorActivity.this.From.setLayerType(2, (Paint)null);
        CropRotateMirrorActivity.this.From.This(new doo() {
            public void This() {
                if (CropRotateMirrorActivity.this.darkness.isPlaying()) {
                    CropRotateMirrorActivity.this.This();
                    CropRotateMirrorActivity.this.From.This(BitmapFactory.decodeResource(CropRotateMirrorActivity.this.getResources(), drawable.btn_play));
                } else {
                    CropRotateMirrorActivity.this.darkness.start();
                    CropRotateMirrorActivity.this.From.This(BitmapFactory.decodeResource(CropRotateMirrorActivity.this.getResources(), drawable.btn_pause));
                    CropRotateMirrorActivity.this.From.postDelayed(new Runnable() {
                        public void run() {
                            CropRotateMirrorActivity.this.From.This((Bitmap)null);
                        }
                    }, 500L);
                }

            }

            public void thing() {
                if (!CropRotateMirrorActivity.this.The.isClickable() && (CropRotateMirrorActivity.this.From.This().width() != (float)CropRotateMirrorActivity.this.i.getWidth() || CropRotateMirrorActivity.this.From.This().height() != (float)CropRotateMirrorActivity.this.i.getHeight())) {
                    CropRotateMirrorActivity.this.This(true);
                }

            }
        });
        if (CropRotateMirrorActivity.this.of()) {
            CropRotateMirrorActivity.this.Tempest.setAspectRatio((double)CropRotateMirrorActivity.this.i.getHeight() / (double)CropRotateMirrorActivity.this.i.getWidth());
            CropRotateMirrorActivity.this.yet = (double)CropRotateMirrorActivity.this.i.getHeight() / (double)CropRotateMirrorActivity.this.i.getWidth();
        } else {
            CropRotateMirrorActivity.this.yet = (double)CropRotateMirrorActivity.this.i.getWidth() / (double)CropRotateMirrorActivity.this.i.getHeight();
            CropRotateMirrorActivity.this.Tempest.setAspectRatio(CropRotateMirrorActivity.this.yet);
        }

        CropRotateMirrorActivity.this.Tempest.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                if (CropRotateMirrorActivity.this.darkness.isPlaying()) {
                    CropRotateMirrorActivity.this.This();
                    CropRotateMirrorActivity.this.From.This(BitmapFactory.decodeResource(CropRotateMirrorActivity.this.getResources(), drawable.btn_play));
                } else {
                    CropRotateMirrorActivity.this.darkness.start();
                    CropRotateMirrorActivity.this.From.This(BitmapFactory.decodeResource(CropRotateMirrorActivity.this.getResources(), drawable.btn_pause));
                    CropRotateMirrorActivity.this.From.postDelayed(new Runnable() {
                        public void run() {
                            CropRotateMirrorActivity.this.From.This((Bitmap)null);
                        }
                    }, 500L);
                }

            }
        });
    }

    private boolean of() {
        return CropRotateMirrorActivity.this.i.getAngle() % 180 != 0;
    }

    public void clickView(View var1) {
        int var2 = var1.getId();
        if (CropRotateMirrorActivity.this.in) {
            if (var2 == id.tvResetAll) {
                CropRotateMirrorActivity.this.in = false;
                CropRotateMirrorActivity.this.thiss = new RectF(CropRotateMirrorActivity.this.be);
                CropRotateMirrorActivity.this.i.setAngle(CropRotateMirrorActivity.this.madness);
                CropRotateMirrorActivity.this.i.setFlipType(CropRotateMirrorActivity.this.is);
                CropRotateMirrorActivity.this.This(CropRotateMirrorActivity.this.there);
                CropRotateMirrorActivity.this.i.setShowRectF((RectF)null);
                CropRotateMirrorActivity.this.i.setClipRectF((RectF)null);
                CropRotateMirrorActivity.this.Tempest.setAspectRatio(CropRotateMirrorActivity.this.yet);
                CropRotateMirrorActivity.this.This(false);
                CropRotateMirrorActivity.this.acknowledge();
                CropRotateMirrorActivity.this.From();
            } else if (var2 == id.ivRotateCounterClock) {
                CropRotateMirrorActivity.this.in = false;
                CropRotateMirrorActivity.this.thing(false);
                CropRotateMirrorActivity.this.This(true);
            } else if (var2 == id.ivMirrorUpdown) {
                CropRotateMirrorActivity.this.in = false;
                CropRotateMirrorActivity.this.of(true);
                CropRotateMirrorActivity.this.This(true);
            } else if (var2 == id.ivMirrorLeftright) {
                CropRotateMirrorActivity.this.in = false;
                CropRotateMirrorActivity.this.of(false);
                CropRotateMirrorActivity.this.This(true);
            } else if (var2 == id.ivProportion) {
                String[] var3 = CropRotateMirrorActivity.this.getResources().getStringArray(array.crop_menu);
                returnn.This(CropRotateMirrorActivity.this, "", var3, new android.content.DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface var1, int var2) {
                        CropRotateMirrorActivity.this.in = false;
                        if (var2 == 0) {
                            if (CropRotateMirrorActivity.this.method) {
                                CropRotateMirrorActivity.this.thiss.setEmpty();
                            }

                            CropRotateMirrorActivity.this.This(2);
                            CropRotateMirrorActivity.this.This(true);
                        } else if (var2 == 1) {
                            if (CropRotateMirrorActivity.this.method) {
                                CropRotateMirrorActivity.this.thiss.setEmpty();
                            }

                            CropRotateMirrorActivity.this.This(1);
                            CropRotateMirrorActivity.this.This(true);
                        } else if (var2 == 2) {
                            if (CropRotateMirrorActivity.this.method) {
                                CropRotateMirrorActivity.this.thiss.setEmpty();
                            }

                            CropRotateMirrorActivity.this.This(0);
                        }

                    }
                });
            } else if (var2 == id.public_menu_sure) {
                CropRotateMirrorActivity.this.in = false;
                Intent var9 = new Intent();
                RectF var4 = CropRotateMirrorActivity.this.From.This();
                RectF var5;
                if (CropRotateMirrorActivity.this.i.getAngle() != 90 && CropRotateMirrorActivity.this.i.getAngle() != 270 || CropRotateMirrorActivity.this.i.getFlipType() != FlipType.FLIP_TYPE_HORIZONTAL && CropRotateMirrorActivity.this.i.getFlipType() != FlipType.FLIP_TYPE_VERTICAL) {
                    var5 = new RectF(var4.left, var4.top, var4.right, var4.bottom);
                } else {
                    VideoConfig var6 = new VideoConfig();
                    CropRotateMirrorActivity.this.This(var6);
                    int var7 = var6.getVideoWidth();
                    int var8 = var6.getVideoHeight();
                    var5 = new RectF((float)var7 - var4.right, (float)var8 - var4.bottom, (float)var7 - var4.left, (float)var8 - var4.top);
                }

                CropRotateMirrorActivity.this.i.setClipRectF(var5);
                CropRotateMirrorActivity.this.i.setShowRectF((RectF)null);
                var9.putExtra("intent_extra_scene", CropRotateMirrorActivity.this.V);
                CropRotateMirrorActivity.this.setResult(-1, var9);
                CropRotateMirrorActivity.this.a = true;
                CropRotateMirrorActivity.this.onBackPressed();
            } else if (var2 == id.public_menu_cancel) {
                CropRotateMirrorActivity.this.in = false;
                CropRotateMirrorActivity.this.setResult(0);
                CropRotateMirrorActivity.this.a = true;
                CropRotateMirrorActivity.this.onBackPressed();
            }

        }
    }

    private boolean darkness() {
        return (CropRotateMirrorActivity.this.i.getAngle() == 90 || CropRotateMirrorActivity.this.i.getAngle() == 270) && (CropRotateMirrorActivity.this.i.getFlipType() == FlipType.FLIP_TYPE_HORIZONTAL || CropRotateMirrorActivity.this.i.getFlipType() == FlipType.FLIP_TYPE_VERTICAL);
    }

    private void This(VideoConfig var1) {
        VirtualVideo.getMediaInfo(CropRotateMirrorActivity.this.i.getMediaPath(), var1);
        int var2 = var1.getVideoWidth();
        int var3 = var1.getVideoHeight();
        if (CropRotateMirrorActivity.this.i.getAngle() == 90 || CropRotateMirrorActivity.this.i.getAngle() == 270) {
            int var4 = var2;
            var2 = var3;
            var3 = var4;
        }

        var1.setVideoSize(var2, var3);
    }

    @SuppressLint({"ResourceType"})
    private void This(boolean var1) {
        if (var1) {
            CropRotateMirrorActivity.this.The.setClickable(true);
            CropRotateMirrorActivity.this.The.setTextColor(CropRotateMirrorActivity.this.getResources().getColor(drawable.main_orange_button));
        } else {
            CropRotateMirrorActivity.this.The.setTextColor(CropRotateMirrorActivity.this.getResources().getColor(color.border_no_checked));
            CropRotateMirrorActivity.this.The.setClickable(false);
        }

    }

    private void I() {
        CropRotateMirrorActivity.this.darkness.setClearFirst(true);
        CropRotateMirrorActivity.this.darkness.setOnPlaybackListener(new VideoViewListener() {
            @SuppressLint("WrongConstant")
            public void onPlayerPrepared() {
                returnn.This();
                if (!CropRotateMirrorActivity.this.ii) {
                    CropRotateMirrorActivity.this.From.setVisibility(0);
                    CropRotateMirrorActivity.this.From.I();
                }

                CropRotateMirrorActivity.this.mine();
            }

            public boolean onPlayerError(int var1, int var2) {
                returnn.This(CropRotateMirrorActivity.this, 0, string.preview_error, 0);
                return true;
            }

            public void onPlayerCompletion() {
            }

            public void onGetCurrentPosition(float var1) {
            }
        });
        boolean var1 = CropRotateMirrorActivity.this.darkness();
        if (var1) {
            VideoConfig var2 = new VideoConfig();
            CropRotateMirrorActivity.this.This(var2);
            int var3 = var2.getVideoWidth();
            int var4 = var2.getVideoHeight();
            RectF var5 = CropRotateMirrorActivity.this.i.getClipRectF();
            RectF var6 = new RectF((float)var3 - var5.right, (float)var4 - var5.bottom, (float)var3 - var5.left, (float)var4 - var5.top);
            CropRotateMirrorActivity.this.thiss = new RectF(var6);
        } else {
            CropRotateMirrorActivity.this.thiss = new RectF(CropRotateMirrorActivity.this.i.getClipRectF());
        }

        CropRotateMirrorActivity.this.be = new RectF(CropRotateMirrorActivity.this.thiss);
        CropRotateMirrorActivity.this.This(false);
        CropRotateMirrorActivity.this.madness = CropRotateMirrorActivity.this.i.getAngle();
        CropRotateMirrorActivity.this.there = CropRotateMirrorActivity.this.Though.darkness();
        CropRotateMirrorActivity.this.is = CropRotateMirrorActivity.this.i.getFlipType();
        CropRotateMirrorActivity.this.i.setClipRectF((RectF)null);
        CropRotateMirrorActivity.this.i.setShowRectF((RectF)null);
        CropRotateMirrorActivity.this.acknowledge();
        CropRotateMirrorActivity.this.darkness.setAutoRepeat(true);
        CropRotateMirrorActivity.this.darkness.setOnInfoListener(CropRotateMirrorActivity.this.name);
        CropRotateMirrorActivity.this.darkness.start();
    }

    private void acknowledge() {
        CropRotateMirrorActivity.this.darkness.reset();
        Scene var1 = VirtualVideo.createScene();
        var1.addMedia(CropRotateMirrorActivity.this.i);
        CropRotateMirrorActivity.this.darkness.getVirtualVideo().addScene(var1);

        try {
            CropRotateMirrorActivity.this.darkness.build();
        } catch (InvalidStateException var3) {
            var3.printStackTrace();
        }

    }

    @SuppressLint("WrongConstant")
    private void mine() {
        CropRotateMirrorActivity.this.This(CropRotateMirrorActivity.this.Though.darkness());
        if (CropRotateMirrorActivity.this.method) {
        }

        View var1 = CropRotateMirrorActivity.this.findViewById(id.ivVideoConver);
        if (null != var1) {
            var1.startAnimation(AnimationUtils.loadAnimation(CropRotateMirrorActivity.this, anim.alpha_out));
            var1.setVisibility(8);
        }

    }

    private void This(int var1) {
        boolean var2 = false;
        boolean var3 = false;
        int var5;
        int var6;
        if (CropRotateMirrorActivity.this.of()) {
            var5 = CropRotateMirrorActivity.this.i.getHeight();
            var6 = CropRotateMirrorActivity.this.i.getWidth();
        } else {
            var5 = CropRotateMirrorActivity.this.i.getWidth();
            var6 = CropRotateMirrorActivity.this.i.getHeight();
        }

        RectF var4 = new RectF(0.0F, 0.0F, (float)var5, (float)var6);
        CropRotateMirrorActivity.this.Though.This(var1);
        if (CropRotateMirrorActivity.this.thiss.isEmpty()) {
            CropRotateMirrorActivity.this.thiss = var4;
        }

        CropRotateMirrorActivity.this.From.This(CropRotateMirrorActivity.this.thiss, var4, 0);
        CropRotateMirrorActivity.this.in = true;
        if (CropRotateMirrorActivity.this.method) {
            CropRotateMirrorActivity.this.From.This(CropRotateMirrorActivity.this.getText(string.preview_crop).toString());
            if (var1 == 1) {
                CropRotateMirrorActivity.this.From.darkness();
            } else if (var1 == 2) {
                CropRotateMirrorActivity.this.From.This((float)CropRotateMirrorActivity.this.i.getWidth(), (float)CropRotateMirrorActivity.this.i.getHeight());
            } else {
                CropRotateMirrorActivity.this.From.of();
            }
        } else {
            CropRotateMirrorActivity.this.From.This(1.0F, 1.0F / (CropRotateMirrorActivity.this.thiss.width() / CropRotateMirrorActivity.this.thiss.height()));
            CropRotateMirrorActivity.this.From.thing(true);
        }

    }

    private void From() {
        CropRotateMirrorActivity.this.darkness.start();
        CropRotateMirrorActivity.this.From.This(BitmapFactory.decodeResource(CropRotateMirrorActivity.this.getResources(), drawable.btn_pause));
        CropRotateMirrorActivity.this.From.postDelayed(new Runnable() {
            public void run() {
                CropRotateMirrorActivity.this.From.This((Bitmap)null);
            }
        }, 500L);
    }

    @SuppressLint("WrongConstant")
    private void thing(boolean var1) {
        if (CropRotateMirrorActivity.this.i != null) {
            int var2 = CropRotateMirrorActivity.this.i.getAngle();
            CropRotateMirrorActivity.this.i.setShowRectF((RectF)null);
            CropRotateMirrorActivity.this.i.setClipRectF((RectF)null);
            if (var1) {
                var2 += 180;
                CropRotateMirrorActivity.this.i.setAngle(var2);
            } else {
                CropRotateMirrorActivity.this.From.setVisibility(4);
                var2 -= 90;
                CropRotateMirrorActivity.this.i.setAngle(var2);
                CropRotateMirrorActivity.this.thiss = CropRotateMirrorActivity.this.From.This();
                if (CropRotateMirrorActivity.this.Though.darkness() != 2) {
                    if (CropRotateMirrorActivity.this.of()) {
                        CropRotateMirrorActivity.this.thiss.set(CropRotateMirrorActivity.this.thiss.top, (float)CropRotateMirrorActivity.this.i.getWidth() - CropRotateMirrorActivity.this.thiss.right, CropRotateMirrorActivity.this.thiss.bottom, (float)CropRotateMirrorActivity.this.i.getWidth() - CropRotateMirrorActivity.this.thiss.left);
                        if (CropRotateMirrorActivity.this.i.getFlipType() == FlipType.FLIP_TYPE_HORIZONTAL || CropRotateMirrorActivity.this.i.getFlipType() == FlipType.FLIP_TYPE_VERTICAL) {
                            CropRotateMirrorActivity.this.thiss.set((float)CropRotateMirrorActivity.this.i.getHeight() - CropRotateMirrorActivity.this.thiss.right, (float)CropRotateMirrorActivity.this.i.getWidth() - CropRotateMirrorActivity.this.thiss.bottom, (float)CropRotateMirrorActivity.this.i.getHeight() - CropRotateMirrorActivity.this.thiss.left, (float)CropRotateMirrorActivity.this.i.getWidth() - CropRotateMirrorActivity.this.thiss.top);
                        }
                    } else {
                        CropRotateMirrorActivity.this.thiss.set(CropRotateMirrorActivity.this.thiss.top, (float)CropRotateMirrorActivity.this.i.getHeight() - CropRotateMirrorActivity.this.thiss.right, CropRotateMirrorActivity.this.thiss.bottom, (float)CropRotateMirrorActivity.this.i.getHeight() - CropRotateMirrorActivity.this.thiss.left);
                        if (CropRotateMirrorActivity.this.i.getFlipType() == FlipType.FLIP_TYPE_HORIZONTAL || CropRotateMirrorActivity.this.i.getFlipType() == FlipType.FLIP_TYPE_VERTICAL) {
                            CropRotateMirrorActivity.this.thiss.set((float)CropRotateMirrorActivity.this.i.getWidth() - CropRotateMirrorActivity.this.thiss.right, (float)CropRotateMirrorActivity.this.i.getHeight() - CropRotateMirrorActivity.this.thiss.bottom, (float)CropRotateMirrorActivity.this.i.getWidth() - CropRotateMirrorActivity.this.thiss.left, (float)CropRotateMirrorActivity.this.i.getHeight() - CropRotateMirrorActivity.this.thiss.top);
                        }
                    }
                } else {
                    CropRotateMirrorActivity.this.thiss.setEmpty();
                }
            }

            if (CropRotateMirrorActivity.this.of()) {
                CropRotateMirrorActivity.this.Tempest.setAspectRatio((double)CropRotateMirrorActivity.this.i.getHeight() / (double)CropRotateMirrorActivity.this.i.getWidth());
            } else {
                CropRotateMirrorActivity.this.Tempest.setAspectRatio((double)CropRotateMirrorActivity.this.i.getWidth() / (double)CropRotateMirrorActivity.this.i.getHeight());
            }

            CropRotateMirrorActivity.this.acknowledge();
            CropRotateMirrorActivity.this.From();
        }
    }

    private void of(boolean var1) {
        if (var1) {
            if (FlipType.FLIP_TYPE_VERTICAL == CropRotateMirrorActivity.this.i.getFlipType()) {
                CropRotateMirrorActivity.this.i.setFlipType(FlipType.FLIP_TYPE_NONE);
            } else if (FlipType.FLIP_TYPE_HORIZONTAL == CropRotateMirrorActivity.this.i.getFlipType()) {
                CropRotateMirrorActivity.this.i.setFlipType(FlipType.FLIP_TYPE_NONE);
                CropRotateMirrorActivity.this.thing(true);
            } else {
                CropRotateMirrorActivity.this.i.setFlipType(FlipType.FLIP_TYPE_VERTICAL);
            }

            CropRotateMirrorActivity.this.thiss = CropRotateMirrorActivity.this.From.This();
            if (CropRotateMirrorActivity.this.of()) {
                CropRotateMirrorActivity.this.thiss.set(CropRotateMirrorActivity.this.thiss.left, (float)CropRotateMirrorActivity.this.i.getWidth() - CropRotateMirrorActivity.this.thiss.bottom, CropRotateMirrorActivity.this.thiss.right, (float)CropRotateMirrorActivity.this.i.getWidth() - CropRotateMirrorActivity.this.thiss.top);
            } else {
                CropRotateMirrorActivity.this.thiss.set(CropRotateMirrorActivity.this.thiss.left, (float)CropRotateMirrorActivity.this.i.getHeight() - CropRotateMirrorActivity.this.thiss.bottom, CropRotateMirrorActivity.this.thiss.right, (float)CropRotateMirrorActivity.this.i.getHeight() - CropRotateMirrorActivity.this.thiss.top);
            }
        } else {
            if (FlipType.FLIP_TYPE_HORIZONTAL == CropRotateMirrorActivity.this.i.getFlipType()) {
                CropRotateMirrorActivity.this.i.setFlipType(FlipType.FLIP_TYPE_NONE);
            } else if (FlipType.FLIP_TYPE_VERTICAL == CropRotateMirrorActivity.this.i.getFlipType()) {
                CropRotateMirrorActivity.this.i.setFlipType(FlipType.FLIP_TYPE_NONE);
                CropRotateMirrorActivity.this.thing(true);
            } else {
                CropRotateMirrorActivity.this.i.setFlipType(FlipType.FLIP_TYPE_HORIZONTAL);
            }

            CropRotateMirrorActivity.this.thiss = CropRotateMirrorActivity.this.From.This();
            if (CropRotateMirrorActivity.this.of()) {
                CropRotateMirrorActivity.this.thiss.set((float)CropRotateMirrorActivity.this.i.getHeight() - CropRotateMirrorActivity.this.thiss.right, CropRotateMirrorActivity.this.thiss.top, (float)CropRotateMirrorActivity.this.i.getHeight() - CropRotateMirrorActivity.this.thiss.left, CropRotateMirrorActivity.this.thiss.bottom);
            } else {
                CropRotateMirrorActivity.this.thiss.set((float)CropRotateMirrorActivity.this.i.getWidth() - CropRotateMirrorActivity.this.thiss.right, CropRotateMirrorActivity.this.thiss.top, (float)CropRotateMirrorActivity.this.i.getWidth() - CropRotateMirrorActivity.this.thiss.left, CropRotateMirrorActivity.this.thiss.bottom);
            }
        }

        CropRotateMirrorActivity.this.acknowledge();
        CropRotateMirrorActivity.this.From();
    }
}

package com.rd.veuisdk;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.DialogInterface.OnCancelListener;
import android.content.DialogInterface.OnClickListener;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.SeekBar.OnSeekBarChangeListener;

import com.rd.lib.ui.ExtButton;
import com.rd.lib.ui.PreviewFrameLayout;
import com.rd.vecore.Music;
import com.rd.vecore.VirtualVideo;
import com.rd.vecore.VirtualVideoView;
import com.rd.vecore.VirtualVideo.OnInfoListener;
import com.rd.vecore.VirtualVideoView.VideoViewListener;
import com.rd.vecore.exception.InvalidArgumentException;
import com.rd.vecore.exception.InvalidStateException;
import com.rd.vecore.listener.ExportListener;
import com.rd.vecore.models.AEFragmentInfo;
import com.rd.vecore.models.AspectRatioFitMode;
import com.rd.vecore.models.BlendEffectObject;
import com.rd.vecore.models.MediaObject;
import com.rd.vecore.models.MediaType;
import com.rd.vecore.models.Scene;
import com.rd.vecore.models.VideoConfig;
import com.rd.vecore.models.Watermark;
import com.rd.vecore.models.AEFragmentInfo.LayerInfo;
import com.rd.vecore.models.AEFragmentInfo.LayerType;
import com.rd.vecore.utils.AEFragmentUtils;
import com.rd.vecore.utils.AEFragmentUtils.AEFragmentListener;
import com.rd.veuisdk.AETextActivity.AEText;
import com.rd.veuisdk.R.color;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.ae.model.AETemplateInfo;
import com.rd.veuisdk.ae.model.AETextLayerInfo;
import com.rd.veuisdk.ae.model.BackgroundMedia;
import com.rd.veuisdk.ifff.neww;
import com.rd.veuisdk.manager.ExportConfiguration;
import com.rd.veuisdk.manager.TextWatermarkBuilder;
import com.rd.veuisdk.model.AudioMusicInfo;
import com.rd.veuisdk.model.doo;
import com.rd.veuisdk.ui.RdSeekBar;
import com.rd.veuisdk.ui.intt;
import com.rd.veuisdk.utils.charr;
import com.rd.veuisdk.utils.importt;
import com.rd.veuisdk.utils.returnn;
import com.rd.veuisdk.utils.switchh;
import com.rd.veuisdk.utils.throwss;
import com.rd.veuisdk.utils.voidd;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class AEPreviewActivity extends BaseActivity {
    private PreviewFrameLayout This;
    private PreviewFrameLayout thing;
    private ExtButton of;
    private ExtButton darkness;
    private TextView I;
    private VirtualVideoView acknowledge;
    private ImageView mine;
    private TextView From;
    private TextView The;
    private RecyclerView Tempest;
    private AETemplateInfo V;
    private VirtualVideo i;
    private BroadcastReceiver Though;
    private boolean thiss;
    private List<doo> be;
    private RdSeekBar madness;
    private TextView yet;
    private ExportConfiguration there;
    private VirtualVideo is;
    private String method;
    private boolean in;
    private String t;
    private ExportListener Hamlet;
    private Handler II;
    private TextView ii;
    private  int What;
    private  int s;
    private  int a;
    private  int name;
    private  int That;
    private com.rd.veuisdk.dooo.doo which;
    private int we;
    private Music call;
    private int rose;
    private List<MediaObject> By;
    private Dialog any;

    @SuppressLint("HandlerLeak")
    public AEPreviewActivity() {
        AEPreviewActivity.this.Though = new BroadcastReceiver() {
            public void onReceive(Context var1, Intent var2) {
                String var3 = var2.getAction();
                if (TextUtils.equals(var3, "msg_export")) {
                    AEPreviewActivity.this.in = var2.getBooleanExtra("export_with_watermark", true);
                    AEPreviewActivity.this.mine();
                }

            }
        };
        AEPreviewActivity.this.thiss = false;
        AEPreviewActivity.this.in = true;
        AEPreviewActivity.this.Hamlet = new ExportListener() {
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
                    this.thing = returnn.This(AEPreviewActivity.this, AEPreviewActivity.this.getString(string.exporting), false, true, new OnCancelListener() {
                        public void onCancel(DialogInterface var1) {
                            darkness = true;
                        }
                    });
                    this.thing.setCanceledOnTouchOutside(false);
                    this.thing.This(new com.rd.veuisdk.ui.intt.doo() {
                        public void This() {
                            of = returnn.This(AEPreviewActivity.this, "", AEPreviewActivity.this.getString(string.cancel_export), AEPreviewActivity.this.getString(string.no), new OnClickListener() {
                                public void onClick(DialogInterface var1, int var2) {
                                }
                            }, AEPreviewActivity.this.getString(string.yes), new OnClickListener() {
                                public void onClick(DialogInterface var1, int var2) {
                                    if (thing != null) {
                                        thing.cancel();
                                    }

                                }
                            });
                        }
                    });
                    AEPreviewActivity.this.setRequestedOrientation(1);
                }

                AEPreviewActivity.this.getWindow().addFlags(128);
            }

            public void onExportEnd(int var1) {
                if (null != AEPreviewActivity.this.is) {
                    AEPreviewActivity.this.is = null;
                }

                AEPreviewActivity.this.getWindow().clearFlags(128);
                if (!AEPreviewActivity.this.isFinishing()) {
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

                if (var1 >= VirtualVideo.RESULT_SUCCESS) {
                    Intent var2 = new Intent();
                    var2.putExtra("edit_result", AEPreviewActivity.this.method);
                    AEPreviewActivity.this.setResult(-1, var2);
                    AEPreviewActivity.this.finish();
                } else {
                    (new File(AEPreviewActivity.this.method)).delete();
                    if (var1 != VirtualVideo.RESULT_EXPORT_CANCEL) {
                        String var3;
                        if (var1 == -2002) {
                            var3 = AEPreviewActivity.this.getString(string.export_failed);
                            AEPreviewActivity.this.onToast(var3);
                            var3 = AEPreviewActivity.this.getString(string.export_failed_by_appverify);
//                            Log.e(AEPreviewActivity.this.TAG, "onExportEnd:" + var3 + ",result:" + var1);
                        } else {
                            var3 = AEPreviewActivity.this.getString(string.export_failed);
                            if (var1 == VirtualVideo.RESULT_CORE_ERROR_LOW_DISK) {
                                var3 = AEPreviewActivity.this.getString(string.export_failed_no_free_space);
                            }

                            AEPreviewActivity.this.onToast(var3);
//                            Log.e(AEPreviewActivity.this.TAG, var3 + ",result:" + var1);
                        }
                    }

                    AEPreviewActivity.this.darkness();
                }

            }
        };
        AEPreviewActivity.this.II = new Handler() {
            public void handleMessage(Message var1) {
                super.handleMessage(var1);
                switch(var1.what) {
                    default:
                }
            }
        };
        AEPreviewActivity.this.What = 10;
        AEPreviewActivity.this.s = 14;
        AEPreviewActivity.this.a = 16;
        AEPreviewActivity.this.name = 20;
        AEPreviewActivity.this.That = 21;
        AEPreviewActivity.this.we = 0;
        AEPreviewActivity.this.rose = 50;
        AEPreviewActivity.this.By = new ArrayList();
    }

    public static void This(Context var0, AETemplateInfo var1, ArrayList<MediaObject> var2, int var3) {
        Intent var4 = new Intent(var0, AEPreviewActivity.class);
        var4.putExtra("ae_Info", var1);
        var4.putExtra("ae_Info_media", var2);
        ((Activity)var0).startActivityForResult(var4, var3);
    }

    protected void onCreate(@Nullable Bundle var1) {
        super.onCreate(var1);
        AEPreviewActivity.this.TAG = "AEPreviewActivity";
        AEPreviewActivity.this.setContentView(layout.activity_ae_preview_layout);
        AEPreviewActivity.this.V = (AETemplateInfo)AEPreviewActivity.this.getIntent().getParcelableExtra("ae_Info");
        if (null == AEPreviewActivity.this.V) {
            AEPreviewActivity.this.finish();
        } else {
            ArrayList var2 = AEPreviewActivity.this.getIntent().getParcelableArrayListExtra("ae_Info_media");
            AEPreviewActivity.this.i = new VirtualVideo();
            AEPreviewActivity.this.acknowledge();
            IntentFilter var3 = new IntentFilter();
            var3.addAction("msg_export");
            AEPreviewActivity.this.registerReceiver(AEPreviewActivity.this.Though, var3);
            AEPreviewActivity.this.This(AEPreviewActivity.this.acknowledge);
            AEPreviewActivity.this.acknowledge.setOnClickListener(new android.view.View.OnClickListener() {
                public void onClick(View var1) {
                    if (!AEPreviewActivity.this.thiss) {
                        AEPreviewActivity.this.thiss = true;
                        AEPreviewActivity.this.acknowledge.postDelayed(new Runnable() {
                            public void run() {
                                AEPreviewActivity.this.thiss = false;
                            }
                        }, 500L);
                        if (AEPreviewActivity.this.acknowledge.isPlaying()) {
                            AEPreviewActivity.this.thing();
                        } else {
                            AEPreviewActivity.this.This();
                        }
                    }

                }
            });
            returnn.This(AEPreviewActivity.this, string.isloading);
            ArrayList var4 = new ArrayList();
            ArrayList var5 = new ArrayList();
            if (null != var2) {
                int var6 = var2.size();

                for(int var7 = 0; var7 < var6; ++var7) {
                    MediaObject var8 = (MediaObject)var2.get(var7);
                    if (var8.getMediaType() == MediaType.MEDIA_VIDEO_TYPE) {
                        var5.add(var8);
                    } else {
                        var4.add(var8);
                    }
                }
            } else {
                var2 = new ArrayList();
            }

            AEPreviewActivity.this.This(var4, var5, var2);
        }
    }

    private void This(final ArrayList<MediaObject> var1, final ArrayList<MediaObject> var2, final ArrayList<MediaObject> var3) {
        try {
            AEFragmentUtils.load(AEPreviewActivity.this.V.i(), new AEFragmentListener() {
                public void onLoadComplete(AEFragmentInfo var1x) {
                    AEPreviewActivity.this.be.clear();
                    if (var1x != null) {
                        AEPreviewActivity.this.V.This(false, var1x);
                        List var2x = var1x.getLayers();
                        int var3x = var2x.size();
                        int var4 = 0;
                        int var5 = 0;

                        for(int var6 = 0; var6 < var3x; ++var6) {
                            LayerInfo var7 = (LayerInfo)var2x.get(var6);
                            if (var7.getLayerType() == LayerType.EDIT) {
                                String var8 = var7.getName();
                                MediaObject var9;
                                if (var8.startsWith("ReplaceableVideoOrPic")) {
                                    var9 = var5 >= var2.size() ? null : (MediaObject)var2.get(var5);
                                    AEPreviewActivity.this.be.add(new doo(com.rd.veuisdk.model.doo.dooo.thing, var7.getAsp(), var7.getEndTime() - var7.getStartTime(), var9));
                                    ++var5;
                                } else if (var8.startsWith("ReplaceablePic")) {
                                    var9 = var4 >= var1.size() ? null : (MediaObject)var1.get(var4);
                                    AEPreviewActivity.this.be.add(new doo(com.rd.veuisdk.model.doo.dooo.This, var7.getAsp(), var7.getEndTime() - var7.getStartTime(), var9));
                                    ++var4;
                                } else if (var8.startsWith("ReplaceableText")) {
                                    AETextLayerInfo var14 = AEPreviewActivity.this.V.From(var7.getName());
                                    String var10 = AETextActivity.This(var14, var14.darkness(), var14.there());
                                    MediaObject var11 = null;

                                    try {
                                        var11 = new MediaObject(AEPreviewActivity.this, var10);
                                    } catch (InvalidArgumentException var13) {
                                        var13.printStackTrace();
                                    }

                                    doo var12 = new doo(var14, com.rd.veuisdk.model.doo.dooo.of, var7.getAsp(), var7.getEndTime() - var7.getStartTime(), var11);
                                    var12.This(var14.darkness());
                                    AEPreviewActivity.this.be.add(var12);
                                } else {
                                    var9 = var4 >= var3.size() ? null : (MediaObject)var3.get(var4);
                                    AEPreviewActivity.this.be.add(new doo(com.rd.veuisdk.model.doo.dooo.thing, var7.getAsp(), var7.getEndTime() - var7.getStartTime(), var9));
                                    ++var4;
                                }
                            }
                        }

                        AEPreviewActivity.this.The();
                    }

                    AEPreviewActivity.this.darkness();
                }

                public void onLoadFailed(int var1x, String var2x) {
                    android.util.Log.e(AEPreviewActivity.this.TAG, var2x);
                    AEPreviewActivity.this.I();
                }
            });
        } catch (InvalidArgumentException var5) {
            var5.printStackTrace();
        }

    }

    private void darkness() {
        AEPreviewActivity.this.By.clear();
        int var1 = AEPreviewActivity.this.which.getItemCount();

        for(int var2 = 0; var2 < var1; ++var2) {
            MediaObject var3 = AEPreviewActivity.this.which.This(var2).This();
            AEPreviewActivity.this.By.add(var3);
        }

        AEPreviewActivity.this.V.This(AEPreviewActivity.this.By);
        returnn.This(AEPreviewActivity.this, string.isloading);

        try {
            AEFragmentUtils.load(AEPreviewActivity.this.V.i(), new AEFragmentListener() {
                public void onLoadComplete(AEFragmentInfo var1) {
                    if (var1 != null) {
                        AEPreviewActivity.this.V.This(false, var1);
                    }

                    AEPreviewActivity.this.I();
                }

                public void onLoadFailed(int var1, String var2) {
                    android.util.Log.e(AEPreviewActivity.this.TAG, var2);
                    AEPreviewActivity.this.I();
                }
            });
        } catch (InvalidArgumentException var4) {
            var4.printStackTrace();
        }

    }

    public void This() {
        AEPreviewActivity.this.acknowledge.start();
        AEPreviewActivity.this.mine.setImageResource(drawable.btn_pause);
        throwss.This(AEPreviewActivity.this, AEPreviewActivity.this.mine);
    }

    @SuppressLint("WrongConstant")
    public void thing() {
        AEPreviewActivity.this.acknowledge.pause();
        AEPreviewActivity.this.mine.clearAnimation();
        AEPreviewActivity.this.mine.setImageResource(drawable.btn_play);
        AEPreviewActivity.this.mine.setVisibility(0);
    }

    private void This(int var1) {
        AEPreviewActivity.this.From.setText(AEPreviewActivity.this.thing(var1));
        AEPreviewActivity.this.madness.setProgress(var1);
    }

    public boolean of() {
        return AEPreviewActivity.this.acknowledge.isPlaying();
    }

    private void I() {
        AEPreviewActivity.this.i.reset();
        AEPreviewActivity.this.acknowledge.reset();
        AEPreviewActivity.this.acknowledge.setAspectRatioFitMode(AspectRatioFitMode.IGNORE_ASPECTRATIO);
        AEPreviewActivity.this.acknowledge.setPreviewAspectRatio(0.0F);
        returnn.This(AEPreviewActivity.this, string.isloading);
        AEPreviewActivity.this.This(AEPreviewActivity.this.i);

        try {
            AEPreviewActivity.this.i.build(AEPreviewActivity.this.acknowledge);
            AEPreviewActivity.this.This();
        } catch (InvalidStateException var2) {
            var2.printStackTrace();
        }

    }

    private void This(VirtualVideo var1) {
        if (AEPreviewActivity.this.V != null && AEPreviewActivity.this.V.The() != null) {
            if (null == AEPreviewActivity.this.call) {
                try {
                    var1.addMusic(AEPreviewActivity.this.V.Though());
                } catch (InvalidArgumentException var6) {
                }
            } else {
                try {
                    var1.addMusic(AEPreviewActivity.this.call);
                } catch (InvalidArgumentException var5) {
                    var5.printStackTrace();
                }
            }

            Iterator var2 = AEPreviewActivity.this.V.thisss().iterator();

            while(var2.hasNext()) {
                BackgroundMedia var3 = (BackgroundMedia)var2.next();
                MediaObject var4 = var3.This();
                if (var4 != null) {
                    var1.addBackgroundMedia(var4);
                }
            }

            var2 = AEPreviewActivity.this.V.acknowledge().iterator();

            while(var2.hasNext()) {
                BlendEffectObject var8 = (BlendEffectObject)var2.next();
                var1.addMVEffect(var8);
                if (!var8.isSameMediaPath() && var1 == AEPreviewActivity.this.i) {
                    AEPreviewActivity.this.acknowledge.setSWDecoderSize(522240);
                }
            }

            var1.addAEFragment(AEPreviewActivity.this.V.The());
            if (var1 == AEPreviewActivity.this.i) {
                float var7 = (float)AEPreviewActivity.this.V.The().getWidth() / (float)AEPreviewActivity.this.V.The().getHeight();
                AEPreviewActivity.this.This.setAspectRatio((double)var7);
                AEPreviewActivity.this.acknowledge.setPreviewAspectRatio(var7);
            }
        }

    }

    private String thing(int var1) {
        return charr.This((long)var1, true, true);
    }

    @SuppressLint("WrongConstant")
    private void acknowledge() {
        AEPreviewActivity.this.be = new ArrayList();
        AEPreviewActivity.this.From = (TextView)AEPreviewActivity.this.findViewById(id.tvCurTime);
        AEPreviewActivity.this.The = (TextView)AEPreviewActivity.this.findViewById(id.tvTotalTime);
        AEPreviewActivity.this.thing = (PreviewFrameLayout)AEPreviewActivity.this.findViewById(id.contentFrame);
        AEPreviewActivity.this.thing.setAspectRatio(1.0D);
        AEPreviewActivity.this.This = (PreviewFrameLayout)AEPreviewActivity.this.findViewById(id.previewFrame);
        AEPreviewActivity.this.This.setAspectRatio(1.0D);
        AEPreviewActivity.this.of = (ExtButton)AEPreviewActivity.this.findViewById(id.btnRight);
        AEPreviewActivity.this.darkness = (ExtButton)AEPreviewActivity.this.findViewById(id.btnLeft);
        AEPreviewActivity.this.darkness.setOnClickListener(new android.view.View.OnClickListener() {
            public void onClick(View var1) {
                AEPreviewActivity.this.onBackPressed();
            }
        });
        AEPreviewActivity.this.I = (TextView)AEPreviewActivity.this.findViewById(id.tvTitle);
        AEPreviewActivity.this.I.setText(AEPreviewActivity.this.V.Tempest());
        AEPreviewActivity.this.acknowledge = (VirtualVideoView)AEPreviewActivity.this.findViewById(id.player);
        AEPreviewActivity.this.mine = (ImageView)AEPreviewActivity.this.findViewById(id.ivPlayerState);
        AEPreviewActivity.this.of.setText(string.export);
        AEPreviewActivity.this.of.setTextColor(AEPreviewActivity.this.getResources().getColor(color.one_key_make_solid));
        AEPreviewActivity.this.of.setVisibility(0);
        AEPreviewActivity.this.there = SdkEntry.getSdkService().thing();
        AEPreviewActivity.this.of.setOnClickListener(new android.view.View.OnClickListener() {
            public void onClick(View var1) {
                if (AEPreviewActivity.this.there.useCustomExportGuide) {
                    SdkEntryHandler.This().of(AEPreviewActivity.this);
                } else {
                    AEPreviewActivity.this.mine();
                }

            }
        });
        AEPreviewActivity.this.yet = (TextView)AEPreviewActivity.this.findViewById(id.tvMusicFactor);
        AEPreviewActivity.this.madness = (RdSeekBar)AEPreviewActivity.this.findViewById(id.sbEditor);
        AEPreviewActivity.this.madness.setOnSeekBarChangeListener(new OnSeekBarChangeListener() {
            private boolean thing = false;

            public void onProgressChanged(SeekBar var1, int var2, boolean var3) {
                if (var3) {
                    float var4 = switchh.This(var2);
                    AEPreviewActivity.this.acknowledge.seekTo(var4);
                    AEPreviewActivity.this.From.setText(AEPreviewActivity.this.thing(var2));
                }

            }

            public void onStartTrackingTouch(SeekBar var1) {
                if (this.thing = AEPreviewActivity.this.acknowledge.isPlaying()) {
                    this.thing = true;
                    AEPreviewActivity.this.acknowledge.pause();
                }

            }

            public void onStopTrackingTouch(SeekBar var1) {
                if (this.thing) {
                    AEPreviewActivity.this.acknowledge.start();
                }

            }
        });
        RdSeekBar var1 = (RdSeekBar)AEPreviewActivity.this.findViewById(id.sbMusicFactor);
        AEPreviewActivity.this.rose = 50;
        var1.setProgress(AEPreviewActivity.this.rose);
        var1.setOnSeekBarChangeListener(new OnSeekBarChangeListener() {
            public void onProgressChanged(SeekBar var1, int var2, boolean var3) {
                if (var3) {
                    AEPreviewActivity.this.yet.setText(Integer.toString(AEPreviewActivity.this.rose));
                    AEPreviewActivity.this.rose = var2;
                    AEPreviewActivity.this.i.setMusicMixFactor(var2);
                }

            }

            public void onStartTrackingTouch(SeekBar var1) {
            }

            public void onStopTrackingTouch(SeekBar var1) {
            }
        });
        AEPreviewActivity.this.ii = (TextView)AEPreviewActivity.this.findViewById(id.changeMusic);
        AEPreviewActivity.this.ii.setOnClickListener(new android.view.View.OnClickListener() {
            public void onClick(View var1) {
                AEPreviewActivity.this.From();
            }
        });
        AEPreviewActivity.this.Tempest = (RecyclerView)AEPreviewActivity.this.findViewById(id.recyclerView);
        AEPreviewActivity.this.Tempest.setLayoutManager(new LinearLayoutManager(AEPreviewActivity.this, 0, false));
        AEPreviewActivity.this.Tempest.setItemAnimator(new DefaultItemAnimator());
        AEPreviewActivity.this.which = new com.rd.veuisdk.dooo.doo(AEPreviewActivity.this);
        AEPreviewActivity.this.which.This(new com.rd.veuisdk.dooo.doo.dooo() {
            public void This(int var1) {
                AEPreviewActivity.this.This(var1, AEPreviewActivity.this.which.This(var1));
            }
        });
        AEPreviewActivity.this.Tempest.setAdapter(AEPreviewActivity.this.which);
    }

    private void mine() {
        if (AEPreviewActivity.this.acknowledge.isPlaying()) {
            AEPreviewActivity.this.thing();
        }

        AEPreviewActivity.this.is = new VirtualVideo();
        AEPreviewActivity.this.This(AEPreviewActivity.this.is);
        if (AEPreviewActivity.this.in) {
            if (AEPreviewActivity.this.there.enableTextWatermark) {
                AEPreviewActivity.this.t = importt.This(AEPreviewActivity.this.there.saveDir, "png");
                TextWatermarkBuilder var1 = new TextWatermarkBuilder(AEPreviewActivity.this, AEPreviewActivity.this.t);
                var1.setWatermarkContent(AEPreviewActivity.this.there.textWatermarkContent);
                var1.setTextSize(AEPreviewActivity.this.there.textWatermarkSize);
                var1.setTextColor(AEPreviewActivity.this.there.textWatermarkColor);
                var1.setShowRect(AEPreviewActivity.this.there.watermarkShowRectF);
                var1.setTextShadowColor(AEPreviewActivity.this.there.textWatermarkShadowColor);
                AEPreviewActivity.this.is.setWatermark(var1);
            } else if (voidd.isExist(AEPreviewActivity.this, AEPreviewActivity.this.there.watermarkPath)) {
                Watermark var3 = new Watermark(AEPreviewActivity.this.there.watermarkPath);
                if (AEPreviewActivity.this.there.watermarkShowRectF != null) {
                    var3.setShowRect(AEPreviewActivity.this.there.watermarkShowRectF);
                    var3.setUseLayoutRect(false);
                }

                if ((float)AEPreviewActivity.this.acknowledge.getVideoWidth() / (float)AEPreviewActivity.this.acknowledge.getVideoHeight() > 1.0F) {
                    if (AEPreviewActivity.this.there.watermarkLandLayoutRectF != null) {
                        var3.setShowRect(AEPreviewActivity.this.there.watermarkLandLayoutRectF);
                        var3.setUseLayoutRect(true);
                    } else if (AEPreviewActivity.this.there.watermarkPortLayoutRectF != null) {
                        var3.setShowRect(AEPreviewActivity.this.there.watermarkPortLayoutRectF);
                        var3.setUseLayoutRect(true);
                    }
                } else if (AEPreviewActivity.this.there.watermarkPortLayoutRectF != null) {
                    var3.setShowRect(AEPreviewActivity.this.there.watermarkPortLayoutRectF);
                    var3.setUseLayoutRect(true);
                } else if (AEPreviewActivity.this.there.watermarkLandLayoutRectF != null) {
                    var3.setShowRect(AEPreviewActivity.this.there.watermarkLandLayoutRectF);
                    var3.setUseLayoutRect(true);
                }

                var3.setShowMode(AEPreviewActivity.this.there.watermarkShowMode);
                AEPreviewActivity.this.is.setWatermark(var3);
            }
        }

        VideoConfig var4 = new VideoConfig();
        var4.setKeyFrameTime(2);
        if (AEPreviewActivity.this.V != null && AEPreviewActivity.this.V.The() != null) {
            float var2 = (float)AEPreviewActivity.this.V.The().getWidth() / (float)AEPreviewActivity.this.V.The().getHeight();
            var4.setAspectRatio(720, var2);
        }

        AEPreviewActivity.this.method = importt.thing(AEPreviewActivity.this.there.saveDir);
        AEPreviewActivity.this.is.export(AEPreviewActivity.this, AEPreviewActivity.this.method, var4, AEPreviewActivity.this.Hamlet);
    }

    private void From() {
        AEPreviewActivity.this.Tempest();
    }

    private void The() {
        AEPreviewActivity.this.which.This(AEPreviewActivity.this.be);
    }

    private void Tempest() {
        neww.This().This(AEPreviewActivity.this);
        MoreMusicActivity.This(AEPreviewActivity.this, 20);
    }

    private void This(final VirtualVideoView var1) {
        var1.setOnPlaybackListener(new VideoViewListener() {
            public void onPlayerPrepared() {
                float var1x = var1.getDuration();
                int var2 = switchh.This(var1x);
                elsee.This().darkness(var2);
                AEPreviewActivity.this.madness.setMax(var2);
                AEPreviewActivity.this.The.setText(AEPreviewActivity.this.thing(var2));
                AEPreviewActivity.this.This(0);
                returnn.This();
            }

            public boolean onPlayerError(int var1x, int var2) {
//                Log.e(AEPreviewActivity.this.TAG, "mute-onPlayerError: " + var1x + "..." + var2);
                AEPreviewActivity.this.This(0);
                return false;
            }

            public void onPlayerCompletion() {
//                Log.i(AEPreviewActivity.this.TAG, "onPlayerCompletion:  播放完毕-->" + var1.getDuration());
            }

            public void onGetCurrentPosition(float var1x) {
                int var2 = switchh.This(var1x);
                AEPreviewActivity.this.This(var2);
            }
        });
        var1.setOnInfoListener(new OnInfoListener() {
            public boolean onInfo(int var1, int var2, Object var3) {
//                Log.i(AEPreviewActivity.this.TAG, "onInfo: " + var1 + "..." + var2 + "..." + var3);
                return true;
            }
        });
    }

    private void This(int var1, doo var2) {
        AEPreviewActivity.this.we = var1;
        if (var2.thing() == com.rd.veuisdk.model.doo.dooo.thing) {
            SelectMediaActivity.This(AEPreviewActivity.this, true, 0, 1, 10);
        } else if (var2.thing() == com.rd.veuisdk.model.doo.dooo.This) {
            SelectMediaActivity.This(AEPreviewActivity.this, true, 2, 1, 10);
        } else {
            doo var3 = AEPreviewActivity.this.which.This(AEPreviewActivity.this.we);
            String var4 = var3.mine();
            if (TextUtils.isEmpty(var4)) {
                var4 = var3.of().there();
            }

            AETextActivity.This(AEPreviewActivity.this, var3.of(), var3.acknowledge(), var3.From(), var4, 21);
        }

    }

    protected void onActivityResult(int var1, int var2, Intent var3) {
        super.onActivityResult(var1, var2, var3);
        if (var2 == -1) {
            doo var5;
            if (var1 == 21) {
                AEText var4 = AETextActivity.This(var3);
                var5 = AEPreviewActivity.this.which.This(AEPreviewActivity.this.we);
                AETextLayerInfo var6 = var5.of();
                if (null != var6) {
                    var5.This(var4.This());
                    var5.This(var4.thing(), var4.of());
                    String var7 = AETextActivity.This(var6, var4.This(), var5.mine());

                    try {
                        MediaObject var8 = new MediaObject(var7);
                        var5.This(var8);
                        AEPreviewActivity.this.which.This(AEPreviewActivity.this.we, var5);
                    } catch (InvalidArgumentException var10) {
                        var10.printStackTrace();
                    }

                    AEPreviewActivity.this.darkness();
                }
            } else if (var1 == 20) {
                AudioMusicInfo var11 = (AudioMusicInfo)var3.getParcelableExtra("musicinfo.....");
                if (null != var11) {
                    AEPreviewActivity.this.call = VirtualVideo.createMusic(var11.This());
                    AEPreviewActivity.this.call.setTimeRange(switchh.This(var11.of()), switchh.This(var11.darkness()));
                    AEPreviewActivity.this.call.setMixFactor(AEPreviewActivity.this.rose);
                    AEPreviewActivity.this.ii.setText(var11.thing());
                } else {
                    AEPreviewActivity.this.ii.setText(string.ae_preview_change_music);
                    AEPreviewActivity.this.call = null;
                }

                AEPreviewActivity.this.I();
            } else {
                Scene var12;
                if (var1 == 16) {
                    var12 = (Scene)var3.getParcelableExtra("intent_extra_scene");
                    if (null != var12) {
                        var5 = AEPreviewActivity.this.which.This(AEPreviewActivity.this.we);
                        var5.This((MediaObject)var12.getAllMedia().get(0));
                        AEPreviewActivity.this.which.This(AEPreviewActivity.this.we, var5);
                    }

                    AEPreviewActivity.this.darkness();
                } else if (var1 == 10) {
                    ArrayList var13 = var3.getStringArrayListExtra("album_result");
                    if (var13.size() > 0) {
                        Scene var14 = VirtualVideo.createScene();

                        try {
                            MediaObject var15 = var14.addMedia((String)var13.get(0));
                            doo var16 = AEPreviewActivity.this.which.This(AEPreviewActivity.this.we);
                            if (var15.getMediaType() == MediaType.MEDIA_IMAGE_TYPE) {
                                CropRotateMirrorActivity.This(AEPreviewActivity.this, var14, var16.darkness(), true, 16);
                            } else {
                                TrimMediaActivity.This(AEPreviewActivity.this, var14, true, var16.I(), var16.darkness(), 14);
                            }
                        } catch (InvalidArgumentException var9) {
                            var9.printStackTrace();
                        }
                    }
                } else if (var1 == 14) {
                    var12 = (Scene)var3.getParcelableExtra("intent_extra_scene");
                    if (null != var12) {
                        var5 = AEPreviewActivity.this.which.This(AEPreviewActivity.this.we);
                        var5.This((MediaObject)var12.getAllMedia().get(0));
                        AEPreviewActivity.this.which.This(AEPreviewActivity.this.we, var5);
                    }

                    AEPreviewActivity.this.darkness();
                }
            }
        }

    }

    protected void onPause() {
        super.onPause();
        if (AEPreviewActivity.this.of()) {
            AEPreviewActivity.this.thing();
        }

    }

    public void onBackPressed() {
        String var1 = AEPreviewActivity.this.getString(string.quit_edit);
        AEPreviewActivity.this.any = returnn.This(AEPreviewActivity.this, "", var1, AEPreviewActivity.this.getString(string.cancel), new OnClickListener() {
            public void onClick(DialogInterface var1, int var2) {
            }
        }, AEPreviewActivity.this.getString(string.sure), new OnClickListener() {
            public void onClick(DialogInterface var1, int var2) {
                AEPreviewActivity.this.setResult(0);
                AEPreviewActivity.this.finish();
            }
        });
    }

    protected void onDestroy() {
        try {
            AEPreviewActivity.this.unregisterReceiver(AEPreviewActivity.this.Though);
        } catch (Exception ignored) {

        }
        if (!TextUtils.isEmpty(AEPreviewActivity.this.t)) {
            try {
                (new File(AEPreviewActivity.this.t)).delete();
            } catch (Exception var2) {
                var2.printStackTrace();
            }

            AEPreviewActivity.this.t = null;
        }

        if (null != AEPreviewActivity.this.acknowledge) {
            AEPreviewActivity.this.acknowledge.cleanUp();
            AEPreviewActivity.this.acknowledge = null;
        }
        super.onDestroy();
    }
}

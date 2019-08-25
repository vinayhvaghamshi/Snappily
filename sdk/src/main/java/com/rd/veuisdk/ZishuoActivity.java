package com.rd.veuisdk;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.DialogInterface.OnCancelListener;
import android.content.res.AssetManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.SeekBar.OnSeekBarChangeListener;

import com.rd.lib.ui.ExtButton;
import com.rd.lib.ui.PreviewFrameLayout;
import com.rd.lib.utils.CoreUtils;
import com.rd.lib.utils.FileUtils;
import com.rd.lib.utils.ThreadPoolUtils;
import com.rd.vecore.VirtualVideo;
import com.rd.vecore.VirtualVideoView;
import com.rd.vecore.VirtualVideo.OnInfoListener;
import com.rd.vecore.VirtualVideoView.VideoViewListener;
import com.rd.vecore.exception.InvalidArgumentException;
import com.rd.vecore.exception.InvalidStateException;
import com.rd.vecore.listener.ExportListener;
import com.rd.vecore.models.AECustomTextInfo;
import com.rd.vecore.models.AEFragmentInfo;
import com.rd.vecore.models.MediaObject;
import com.rd.vecore.models.Scene;
import com.rd.vecore.models.VideoConfig;
import com.rd.vecore.models.AEFragmentInfo.LayerInfo;
import com.rd.vecore.models.AEFragmentInfo.TimeLine;
import com.rd.vecore.utils.AEFragmentUtils;
//import com.rd.vecore.utils.//LogUtil
import com.rd.veuisdk.AETextActivity.AEText;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.ae.model.AETemplateInfo;
import com.rd.veuisdk.ae.model.AETextLayerInfo;
import com.rd.veuisdk.ifff.gotoo;
import com.rd.veuisdk.model.AETextMediaInfo;
import com.rd.veuisdk.newww.forr;
import com.rd.veuisdk.tryy.doo;
import com.rd.veuisdk.tryyy.charr.iff;
import com.rd.veuisdk.ui.RdSeekBar;
import com.rd.veuisdk.ui.intt;
import com.rd.veuisdk.utils.charr;
import com.rd.veuisdk.utils.importt;
import com.rd.veuisdk.utils.returnn;
import com.rd.veuisdk.utils.switchh;
import com.rd.veuisdk.utils.throwss;
import com.rd.veuisdk.utils.voidd;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.json.JSONException;

public class ZishuoActivity extends BaseActivity {
    private String thing = "ZishuoActivity";
    private PreviewFrameLayout of;
    private ExtButton darkness;
    private ExtButton I;
    private TextView acknowledge;
    private VirtualVideoView mine;
    private ImageView From;
    private RdSeekBar The;
    private TextView Tempest;
    private TextView V;
    private float i;
    private VirtualVideo Though;
    private List<AECustomTextInfo> thiss;
    private String be;
    private VirtualVideo madness;
    private SparseArray<doo> yet = new SparseArray();
    private ArrayList<String> there = new ArrayList();
    com.rd.veuisdk.tryyy.charr.doo This;
    private Handler is;
    private AETemplateInfo method;
    private boolean in;
    private int t;
    private float Hamlet;
    private VirtualVideo II;
    private intt ii;

    public ZishuoActivity() {
        ZishuoActivity.this.is = new Handler(Looper.getMainLooper()) {
            public void handleMessage(Message var1) {
                super.handleMessage(var1);
                ZishuoActivity.this.This(ZishuoActivity.this.This);
            }
        };
        ZishuoActivity.this.in = false;
        ZishuoActivity.this.t = 265;
        ZishuoActivity.this.Hamlet = -1.0F;
    }

    protected void onCreate(Bundle var1) {
        super.onCreate(var1);
        ZishuoActivity.this.there.clear();
        ZishuoActivity.this.getWindow().setFlags(128, 128);
        ZishuoActivity.this.setContentView(layout.activity_zishuo_layout);
        returnn.This(ZishuoActivity.this, string.isloading);
        ThreadPoolUtils.executeEx(new Runnable() {
            public void run() {
                AssetManager var1 = ZishuoActivity.this.getAssets();
                String var2 = importt.thing("zishuotest", ".txt");
                String var3 = importt.thing("zishuo", ".mp4");
                if (!voidd.isExist(var3)) {
                    CoreUtils.assetRes2File(var1, "quik/zishuo.mp4", var3);
                }

                if (!voidd.isExist(var2)) {
                    CoreUtils.assetRes2File(var1, "quik/zishuotest.txt", var2);
                }

                try {
                    ZishuoActivity.this.thiss = new ArrayList();
                    ZishuoActivity.this.be = com.rd.veuisdk.ae.doo.This(var2, ZishuoActivity.this.thiss);
                    Iterator var4 = ZishuoActivity.this.thiss.iterator();

                    while (var4.hasNext()) {
                        AECustomTextInfo var5 = (AECustomTextInfo) var4.next();
                        ZishuoActivity.this.there.add(var5.getText());
                    }
                } catch (JSONException var8) {
                    var8.printStackTrace();
                }

                String var9 = "zishuo.zip";
                if (!TextUtils.isEmpty(var9)) {
                    String var10 = importt.I() + "/" + var9;
                    if (!FileUtils.isExist(var10)) {
                        CoreUtils.assetRes2File(var1, "quik/" + var9, var10);
                    }

                    try {
                        String var6 = voidd.unzip(var10, importt.I());
                    } catch (IOException var7) {
                        var7.printStackTrace();
                    }
                }

                ZishuoActivity.this.This = new com.rd.veuisdk.tryyy.charr.doo(iff.darkness, drawable.qk_boxed, (String) null, "zishuo", true);
                ZishuoActivity.this.is.sendEmptyMessage(0);
            }
        });
        gotoo.This().This(ZishuoActivity.this);
        ZishuoActivity.this.darkness();
        ZishuoActivity.this.acknowledge.setText(string.zishuo);
        ZishuoActivity.this.i = 0.56666666F;
        ZishuoActivity.this.of.setAspectRatio((double) ZishuoActivity.this.i);
        ZishuoActivity.this.mine.setPreviewAspectRatio(ZishuoActivity.this.i);
        ZishuoActivity.this.mine.setAutoRepeat(true);
        ZishuoActivity.this.Though = new VirtualVideo();
        ZishuoActivity.this.Though.setIsZishuo(true);
        ZishuoActivity.this.mine.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                if (ZishuoActivity.this.in) {
                    ZishuoActivity.this.thing();
                } else {
                    ZishuoActivity.this.This();
                }

            }
        });
        ZishuoActivity.this.This(ZishuoActivity.this.mine);
    }

    public void This() {
        ZishuoActivity.this.in = true;
        ZishuoActivity.this.mine.start();
        ZishuoActivity.this.From.setImageResource(drawable.btn_pause);
        throwss.This(ZishuoActivity.this, ZishuoActivity.this.From);
    }

    @SuppressLint("WrongConstant")
    public void thing() {
        ZishuoActivity.this.mine.pause();
        ZishuoActivity.this.From.clearAnimation();
        ZishuoActivity.this.From.setImageResource(drawable.btn_play);
        ZishuoActivity.this.From.setVisibility(0);
        ZishuoActivity.this.in = false;
    }

    private void This(int var1) {
        int var2 = switchh.This(ZishuoActivity.this.mine.getDuration());

        for (int var3 = 0; var3 < ZishuoActivity.this.yet.size(); ++var3) {
            ((doo) ZishuoActivity.this.yet.valueAt(var3)).This(var1, var2);
        }

    }

    @SuppressLint("WrongConstant")
    private void darkness() {
        ZishuoActivity.this.The = (RdSeekBar) ZishuoActivity.this.findViewById(id.sbEditor);
        ZishuoActivity.this.Tempest = (TextView) ZishuoActivity.this.findViewById(id.tvCurTime);
        ZishuoActivity.this.V = (TextView) ZishuoActivity.this.findViewById(id.tvTotalTime);
        ZishuoActivity.this.of = (PreviewFrameLayout) ZishuoActivity.this.findViewById(id.previewFrame);
        ZishuoActivity.this.darkness = (ExtButton) ZishuoActivity.this.findViewById(id.btnRight);
        ZishuoActivity.this.I = (ExtButton) ZishuoActivity.this.findViewById(id.btnLeft);
        ZishuoActivity.this.acknowledge = (TextView) ZishuoActivity.this.findViewById(id.tvTitle);
        ZishuoActivity.this.mine = (VirtualVideoView) ZishuoActivity.this.findViewById(id.player);
        ZishuoActivity.this.From = (ImageView) ZishuoActivity.this.findViewById(id.ivPlayerState);
        ZishuoActivity.this.darkness.setVisibility(0);
        ZishuoActivity.this.darkness.setText(string.export);
        ExtButton var1 = (ExtButton) ZishuoActivity.this.findViewById(id.btnDraft);
        var1.setVisibility(0);
        var1.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                ZishuoActivity.this.acknowledge();
            }
        });
        var1.setText(string.edit);
        ZishuoActivity.this.darkness.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                ZishuoActivity.this.of();
            }
        });
        ZishuoActivity.this.I.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                ZishuoActivity.this.onBackPressed();
            }
        });
        ZishuoActivity.this.The.setOnSeekBarChangeListener(new OnSeekBarChangeListener() {
            private boolean thing = false;

            public void onProgressChanged(SeekBar var1, int var2, boolean var3) {
                if (var3) {
                    float var4 = switchh.This(var2);
                    ZishuoActivity.this.mine.seekTo(var4);
                    ZishuoActivity.this.Tempest.setText(ZishuoActivity.this.thing(var2));
                }

            }

            public void onStartTrackingTouch(SeekBar var1) {
                if (this.thing = ZishuoActivity.this.mine.isPlaying()) {
                    this.thing = true;
                    ZishuoActivity.this.mine.pause();
                }

            }

            public void onStopTrackingTouch(SeekBar var1) {
                if (this.thing) {
                    ZishuoActivity.this.mine.start();
                }

            }
        });
    }

    private String I() {
        StringBuffer var1 = new StringBuffer();
        int var2 = ZishuoActivity.this.there.size();

        for (int var3 = 0; var3 < var2; ++var3) {
            var1.append((String) ZishuoActivity.this.there.get(var3));
            if (var3 != var2 - 1) {
                var1.append("\n");
            }
        }

        return var1.toString();
    }

    private void This(com.rd.veuisdk.tryyy.charr.doo var1) {
        ZishuoActivity.this.method = null;
        if (null != var1) {
            int var5;
            String var9;
            if (null == var1.This()) {
                AETemplateInfo var2 = ZishuoActivity.this.of(var1);
                if (null != var2) {
                    AEFragmentInfo var3 = var2.The();
                    if (null != var3) {
                        ArrayList var4 = new ArrayList();
                        var5 = var3.getLayers().size();
                        int var6 = 0;

                        for (int var7 = 0; var7 < var5; ++var7) {
                            LayerInfo var8 = (LayerInfo) var3.getLayers().get(var7);
                            if (var8.getName().contains("ReplaceableText")) {
                                var9 = var8.getName();
                                AETextMediaInfo var10 = new AETextMediaInfo();
                                AETextLayerInfo var11 = var2.From(var9);
                                var10.This(var11, var8);
                                if (ZishuoActivity.this.thiss != null) {
                                    if (var6 < ZishuoActivity.this.thiss.size()) {
                                        var10.This(((AECustomTextInfo) ZishuoActivity.this.thiss.get(var6)).getText());
                                    } else {
                                        var10.This((String) null);
                                    }
                                } else if (null != var11) {
                                    var10.This(var11.darkness());
                                } else {
                                    var10.This((String) null);
                                }

                                var4.add(var10);
                                ++var6;
                            }
                        }

                        var1.This(var4);
                    }
                }
            }

            List var13 = var1.This();
            if (null != var13) {
                int var14 = var13.size();
                int var15 = 0;

                for (var5 = 0; var5 < var14; ++var5) {
                    AETextMediaInfo var16 = (AETextMediaInfo) var13.get(var5);
                    AETextLayerInfo var17 = var16.thing();
                    if (null != var17) {
                        String var18 = null;
                        if (ZishuoActivity.this.there.size() > 1) {
                            if (var5 < ZishuoActivity.this.there.size()) {
                                var18 = (String) ZishuoActivity.this.there.get(var5);
                            }
                        } else if (ZishuoActivity.this.there.size() == 1) {
                            String[] var19 = ((String) ZishuoActivity.this.there.get(0)).split("\n");
                            if (null != var19 && var15 < var19.length) {
                                var18 = var19[var15];
                            }

                            ++var15;
                        } else {
                            var18 = var16.This();
                        }

                        if (!TextUtils.isEmpty(var18) && !TextUtils.isEmpty(var16.This()) && !var16.This().equals(var18)) {
                            var16.This((MediaObject) null);
                        } else {
                            var18 = var16.This();
                        }

                        if (var16.acknowledge() == null) {
                            if (!TextUtils.isEmpty(var18)) {
                                var9 = AETextActivity.This(var17, var18, var17.there(), var16.of());

                                try {
                                    var16.This(new MediaObject(var9));
                                } catch (InvalidArgumentException var12) {
                                    var12.printStackTrace();
                                }
                            } else {
                                var16.This((MediaObject) null);
                            }
                        }
                    } else {
                        var16.This((MediaObject) null);
                    }

                    var13.set(var5, var16);
                }
            }
        }

        ZishuoActivity.this.This(false);
    }

    public String This(com.rd.veuisdk.tryyy.charr.doo var1, float var2) {
        if (null != var1) {
            String var3 = ZishuoActivity.this.thing(var1) + "/";
            return var3;
        } else {
            return null;
        }
    }

    private String thing(com.rd.veuisdk.tryyy.charr.doo var1) {
        return importt.I() + "/" + var1.I;
    }

    private AETemplateInfo of(com.rd.veuisdk.tryyy.charr.doo var1) {
        String var2 = ZishuoActivity.this.This(var1, ZishuoActivity.this.i);
        AETemplateInfo var3 = null;
        if (!TextUtils.isEmpty(var2)) {
            try {
                var3 = com.rd.veuisdk.ae.doo.of(var2);
                if (null != var3) {
                    AEFragmentInfo var4 = AEFragmentUtils.loadSync(var3.i(), ZishuoActivity.this.thiss);
                    if (null != var4) {
                        HashMap var5 = new HashMap();
                        ArrayList var6 = new ArrayList();
                        if (null != var1 && null != var1.This()) {
                            int var7 = var1.This().size();

                            for (int var8 = 0; var8 < var7; ++var8) {
                                AETextMediaInfo var9 = (AETextMediaInfo) var1.This().get(var8);
                                MediaObject var10 = var9.acknowledge();
                                var5.put(var9.of().getName(), var10);
                                if (null != var10) {
                                    var6.add(var10.getMediaPath());
                                } else {
                                    var6.add((Object) null);
                                }
                            }
                        }

                        var3.thing((List) null);
                        var3.This(var5);
                        var3.This(false, var4);
                    }
                }
            } catch (JSONException var11) {
                var11.printStackTrace();
            } catch (InvalidArgumentException var12) {
                var12.printStackTrace();
            }
        }

        return var3;
    }

    private void This(boolean var1) {
        if (var1) {
            returnn.This(ZishuoActivity.this, string.isloading);
        }

        if (ZishuoActivity.this.mine.isPlaying()) {
            ZishuoActivity.this.thing();
        }

        ZishuoActivity.this.mine.reset();
        ZishuoActivity.this.mine.setPreviewAspectRatio(ZishuoActivity.this.i);
        ZishuoActivity.this.Though.reset();
        ZishuoActivity.this.thing(ZishuoActivity.this.Though);

        try {
            ZishuoActivity.this.Though.build(ZishuoActivity.this.mine);
            ZishuoActivity.this.of(0);
            ZishuoActivity.this.This();
        } catch (InvalidStateException var3) {
            var3.printStackTrace();
        }

    }

    private String thing(int var1) {
        return charr.This((long) var1, true, true);
    }

    private void This(final VirtualVideoView var1) {
        var1.setOnPlaybackListener(new VideoViewListener() {
            public void onPlayerPrepared() {
                returnn.This();
                float var1x = var1.getDuration();
                int var2 = switchh.This(var1x);
                elsee.This().darkness(var2);
                ZishuoActivity.this.The.setMax(var2);
                ZishuoActivity.this.V.setText(ZishuoActivity.this.thing(var2));
                ZishuoActivity.this.of(0);
                var1.setBackgroundColor(-16777216);
                int var3 = ZishuoActivity.this.yet.size();

                for (int var4 = 0; var4 < var3; ++var4) {
                    ((doo) ZishuoActivity.this.yet.valueAt(var4)).This();
                }

            }

            public boolean onPlayerError(int var1x, int var2) {
                ////LogUtile(ZishuoActivity.this.thing, "onPlayerError: " + var1x + "..." + var2);
                if (var2 == -14) {
                    ZishuoActivity.this.This(false);
                }

                return false;
            }

            public void onPlayerCompletion() {
                ////LogUtili(ZishuoActivity.this.thing, "onPlayerCompletion:  播放完毕-->" + var1.getDuration());

                for (int var1x = 0; var1x < ZishuoActivity.this.yet.size(); ++var1x) {
                    ((doo) ZishuoActivity.this.yet.valueAt(var1x)).thing();
                }

            }

            public void onGetCurrentPosition(float var1x) {
                int var2 = switchh.This(var1x);
                ZishuoActivity.this.This(var2);
                ZishuoActivity.this.of(var2);
            }
        });
        var1.setOnInfoListener(new OnInfoListener() {
            public boolean onInfo(int var1, int var2, Object var3) {
                //////LogUtili(ZishuoActivity.this.thing, "onInfo: " + var1 + "..." + var2 + "..." + var3);
                return true;
            }
        });
    }

    private void of(int var1) {
        ZishuoActivity.this.Tempest.setText(ZishuoActivity.this.thing(var1));
        ZishuoActivity.this.The.setProgress(var1);
    }

    private void acknowledge() {
        ZishuoActivity.this.thing();
        if (null != ZishuoActivity.this.method) {
            List var1 = ZishuoActivity.this.method.be();
            if (null != var1 && var1.size() >= 1) {
                AEFragmentInfo var2 = ZishuoActivity.this.method.The();
                List var3 = var2.getLayers();
                int var4 = var3.size();
                ArrayList var5 = new ArrayList();

                for (int var6 = 0; var6 < var4 - 1; ++var6) {
                    AETextMediaInfo var7 = (AETextMediaInfo) ZishuoActivity.this.This.This().get(var6);
                    AETextLayerInfo var8 = var7.thing();
                    if (null != var8) {
                        var5.add(var7);
                    }
                }

                if (var5.size() > 1) {
                    ArrayList var10 = new ArrayList();
                    if (ZishuoActivity.this.there.size() > 1) {
                        var10.addAll(ZishuoActivity.this.there);
                    } else if (ZishuoActivity.this.there.size() == 1) {
                        String[] var12 = ((String) ZishuoActivity.this.there.get(0)).split("\n");
                        if (null != var12) {
                            int var14 = var12.length;

                            for (int var9 = 0; var9 < var14; ++var9) {
                                var10.add(var12[var9]);
                            }
                        }
                    }

                    AETextActivity.This(ZishuoActivity.this, var5, var10, ZishuoActivity.this.be, 265);
                } else if (var5.size() == 1) {
                    AETextMediaInfo var11 = (AETextMediaInfo) var5.get(0);
                    String var13 = null;
                    if (ZishuoActivity.this.there.size() > 0) {
                        var13 = ZishuoActivity.this.I();
                    }

                    if (TextUtils.isEmpty(var13)) {
                        var13 = var11.thing().darkness();
                    }

                    AETextActivity.This(ZishuoActivity.this, var11.thing(), var13, var11.I(), var11.darkness(), 265);
                }
            }
        }

    }

    protected void onActivityResult(int var1, int var2, Intent var3) {
        super.onActivityResult(var1, var2, var3);
        ZishuoActivity.this.Hamlet = -1.0F;
        if (var2 == -1) {
            if (var1 == 265) {
                ZishuoActivity.this.there.clear();

                try {
                    ZishuoActivity.this.thiss.clear();
                    ZishuoActivity.this.be = com.rd.veuisdk.ae.doo.This(importt.thing("zishuotest", ".txt"), ZishuoActivity.this.thiss);
                } catch (JSONException var16) {
                    var16.printStackTrace();
                }

                AETemplateInfo var4 = ZishuoActivity.this.of(ZishuoActivity.this.This);
                int var8;
                if (null != var4) {
                    AEFragmentInfo var5 = var4.The();
                    if (null != var5) {
                        ArrayList var6 = new ArrayList();
                        int var7 = var5.getLayers().size();

                        for (var8 = 0; var8 < var7; ++var8) {
                            LayerInfo var9 = (LayerInfo) var5.getLayers().get(var8);
                            if (var9.getName().contains("ReplaceableText")) {
                                String var10 = var9.getName();
                                AETextMediaInfo var11 = new AETextMediaInfo();
                                AETextLayerInfo var12 = var4.From(var10);
                                var11.This(var12, var9);
                                var6.add(var11);
                            }
                        }

                        ZishuoActivity.this.This.This(var6);
                    }
                }

                AEText var17 = AETextActivity.This(var3);
                List var18 = AETextActivity.thing(var3);
                if (null != var18) {
                    List var19 = ZishuoActivity.this.This.This();
                    boolean var20 = false;
                    if (null != var19 && (var8 = var19.size()) > 0) {
                        for (int var21 = 0; var21 < var8; ++var21) {
                            AETextMediaInfo var22 = (AETextMediaInfo) var19.get(var21);
                            AETextLayerInfo var23 = var22.thing();
                            var17 = (AEText) var18.get(var21);
                            String var24 = "";
                            if (var21 < ZishuoActivity.this.thiss.size()) {
                                var24 = ((AECustomTextInfo) ZishuoActivity.this.thiss.get(var21)).getText();
                            }

                            if (var17 == null) {
                                if (null != var23) {
                                    var22.This("", 0);
                                    var22.This((MediaObject) null);
                                }
                            } else {
                                ZishuoActivity.this.there.add(var24);
                                if (null != var23) {
                                    var22.This(var17.thing(), var17.of());
                                    String var13 = AETextActivity.This(var23, var24, var22.darkness());

                                    try {
                                        var22.This(new MediaObject(var13));
                                    } catch (InvalidArgumentException var15) {
                                        var15.printStackTrace();
                                    }
                                }
                            }
                        }

                        ZishuoActivity.this.This.This(var19);
                    }
                }

                ZishuoActivity.this.This(true);
            }
        } else {
            ZishuoActivity.this.This(true);
        }

    }

    protected void onDestroy() {
        returnn.This();
        forr.This();
        gotoo.This().of();
        if (null != ZishuoActivity.this.mine) {
            ZishuoActivity.this.mine.cleanUp();
            ZishuoActivity.this.mine = null;
        }

        if (ZishuoActivity.this.madness != null) {
            ZishuoActivity.this.madness.release();
            ZishuoActivity.this.madness = null;
        }
        elsee.This().Tempest();
        super.onDestroy();
    }

    protected void onStart() {
        super.onStart();
//        android.util.//Log.e(ZishuoActivity.this.thing, "onStart: " + ZishuoActivity.this.in);
        ZishuoActivity.this.in = false;
    }

    protected void onResume() {
        super.onResume();
//        android.util.//Log.e(ZishuoActivity.this.thing, "onResume: " + ZishuoActivity.this.Hamlet);
        if (ZishuoActivity.this.Hamlet != -1.0F) {
            ZishuoActivity.this.mine.seekTo(ZishuoActivity.this.Hamlet);
            ZishuoActivity.this.of(switchh.This(ZishuoActivity.this.Hamlet));
            ZishuoActivity.this.This();
            ZishuoActivity.this.Hamlet = -1.0F;
        }

    }

    protected void onPause() {
        super.onPause();
        ZishuoActivity.this.Hamlet = -1.0F;
        if (null != ZishuoActivity.this.mine) {
            if (ZishuoActivity.this.mine.isPlaying()) {
                ZishuoActivity.this.mine.pause();
            }

            ZishuoActivity.this.Hamlet = ZishuoActivity.this.mine.getCurrentPosition();
        }

//        android.util.//Log.e(ZishuoActivity.this.thing, "onPause: " + ZishuoActivity.this.Hamlet);
    }

    @SuppressLint("WrongConstant")
    public void onToast(String var1) {
        Toast.makeText(ZishuoActivity.this, var1, 0).show();
    }

    public void onBackPressed() {
        String var1 = ZishuoActivity.this.getString(string.quit_edit);
        returnn.This(ZishuoActivity.this, "", var1, ZishuoActivity.this.getString(string.cancel), new android.content.DialogInterface.OnClickListener() {
            public void onClick(DialogInterface var1, int var2) {
                var1.dismiss();
            }
        }, ZishuoActivity.this.getString(string.sure), new android.content.DialogInterface.OnClickListener() {
            public void onClick(DialogInterface var1, int var2) {
                if (null != ZishuoActivity.this.mine) {
                    ZishuoActivity.this.mine.stop();
                }

                ZishuoActivity.this.finish();
            }
        });
    }

    private void This(VirtualVideo var1) {
        String var2 = ZishuoActivity.this.This(ZishuoActivity.this.This, ZishuoActivity.this.i);
        if (!TextUtils.isEmpty(var2) && ZishuoActivity.this.This.thing()) {
            try {
                ZishuoActivity.this.method = com.rd.veuisdk.ae.doo.of(var2);
                if (ZishuoActivity.this.method.be() != null && ZishuoActivity.this.thiss != null) {
                    int var3 = Math.min(ZishuoActivity.this.thiss.size(), ZishuoActivity.this.method.be().size());

                    for (int var4 = 0; var4 < var3; ++var4) {
                        AETextLayerInfo var5 = (AETextLayerInfo) ZishuoActivity.this.method.be().get(var4);
                        var5.This(((AECustomTextInfo) ZishuoActivity.this.thiss.get(var4)).getText());
                    }
                }

                if (null != ZishuoActivity.this.method) {
                    AEFragmentInfo var14 = AEFragmentUtils.loadSync(ZishuoActivity.this.method.i(), ZishuoActivity.this.thiss);
                    if (null != var14) {
                        HashMap var15 = new HashMap();
                        float var16 = var14.getDuration();
                        List var6 = ZishuoActivity.this.This.This();
                        if (null != var6) {
                            int var7 = var6.size();

                            for (int var8 = 0; var8 < var7; ++var8) {
                                AETextMediaInfo var9 = (AETextMediaInfo) var6.get(var8);
                                MediaObject var10 = var9.acknowledge();
                                List var11 = var9.of().getTimeLine();
                                if (null != var10) {
                                    var15.put(var9.of().getName(), var10);
                                } else {
                                    var15.put(var9.of().getName(), (Object) null);
                                    var16 = ZishuoActivity.this.This(var16, var11);
                                }
                            }
                        }

                        String var17 = importt.thing("zishuo", ".mp4");
                        MediaObject var18 = new MediaObject(var17);
                        var15.put("未标题-1.jpg", var18);
                        ZishuoActivity.this.method.This(var15);
                        ZishuoActivity.this.method.This(false, var14);
                        Scene var19 = VirtualVideo.createScene();
                        var19.addAEFragment(var14, 0.0F, var16);
                        var1.addScene(var19);
                    }
                }
            } catch (JSONException var12) {
                var12.printStackTrace();
            } catch (InvalidArgumentException var13) {
                var13.printStackTrace();
            }
        }

    }

    private float This(float var1, List<TimeLine> var2) {
        int var3 = var2.size();

        for (int var4 = 0; var4 < var3; ++var4) {
            TimeLine var5 = (TimeLine) var2.get(var4);
            var1 = Math.min(var1, var5.getStartTime());
        }

        return var1;
    }

    private boolean thing(VirtualVideo var1) {
        ZishuoActivity.this.This(var1);
        return true;
    }

    protected void of() {
        ZishuoActivity.this.mine();
    }

    private void mine() {
        ZishuoActivity.this.onPause();
        ZishuoActivity.this.II = new VirtualVideo();
        ZishuoActivity.this.thing(ZishuoActivity.this.II);
        ZishuoActivity.this.From();
    }

    private void From() {
        final String var1 = importt.thing((String) null);
        VideoConfig var2 = new VideoConfig();
        if (ZishuoActivity.this.i == 0.56666666F) {
            var2.setVideoSize(544, 960);
        } else if (ZishuoActivity.this.i == 1.7777778F) {
            var2.setVideoSize(544, 306);
        } else {
            var2.setVideoSize(720, 720);
        }

        ZishuoActivity.this.II.export(ZishuoActivity.this, var1, var2, new ExportListener() {
            public void onExportStart() {
                ZishuoActivity.this.ii = returnn.This(ZishuoActivity.this, ZishuoActivity.this.getString(string.exporting), false, false, new OnCancelListener() {
                    public void onCancel(DialogInterface var1x) {
                    }
                });
                ZishuoActivity.this.ii.setCanceledOnTouchOutside(false);
                ZishuoActivity.this.ii.This(new com.rd.veuisdk.ui.intt.doo() {
                    public void This() {
                        returnn.This(ZishuoActivity.this, "", ZishuoActivity.this.getString(string.cancel_export), ZishuoActivity.this.getString(string.no), new android.content.DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface var1x, int var2) {
                            }
                        }, ZishuoActivity.this.getString(string.yes), new android.content.DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface var1x, int var2) {
                                ZishuoActivity.this.ii.cancel();
                                ZishuoActivity.this.ii.dismiss();
                                ZishuoActivity.this.II.cancelExport();
                            }
                        });
                    }
                });
            }

            public boolean onExporting(int var1x, int var2) {
                if (null != ZishuoActivity.this.ii) {
                    ZishuoActivity.this.ii.This(var2);
                    ZishuoActivity.this.ii.thing(var1x);
                }

                return true;
            }

            public void onExportEnd(int var1x) {
                ZishuoActivity.this.II.release();
                if (null != ZishuoActivity.this.ii) {
                    ZishuoActivity.this.ii.cancel();
                    ZishuoActivity.this.ii = null;
                }

                returnn.This();
                if (var1x >= VirtualVideo.RESULT_SUCCESS) {
                    ZishuoActivity.this.II = null;
                    VideoConfig var2 = new VideoConfig();
                    VirtualVideo.getMediaInfo(var1, var2);
                    ZishuoActivity.this.This(var1);
                } else {
                    if (var1x == VirtualVideo.RESULT_EXPORT_CANCEL) {
                        ZishuoActivity.this.This(true);
                    } else {
                        ZishuoActivity.this.onToast(ZishuoActivity.this.getString(string.export_failed));
                    }

                    FileUtils.deleteAll(var1);
                }

            }
        });
    }

    private void This(String var1) {
        SdkEntryHandler.This().of(ZishuoActivity.this, var1);
        Intent var2 = new Intent();
        var2.putExtra("edit_result", var1);
        ZishuoActivity.this.setResult(-1, var2);
        ZishuoActivity.this.finish();
    }
}

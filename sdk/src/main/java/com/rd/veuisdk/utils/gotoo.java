package com.rd.veuisdk.utils;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.widget.CheckBox;

import com.rd.lib.utils.CoreUtils;
import com.rd.vecore.Music;
import com.rd.vecore.VirtualVideo;
import com.rd.vecore.exception.InvalidArgumentException;
import com.rd.vecore.listener.ExportListener;
import com.rd.vecore.models.EffectInfo;
import com.rd.vecore.models.MediaObject;
import com.rd.vecore.models.MusicFilterType;
import com.rd.vecore.models.Scene;
import com.rd.vecore.models.Trailer;
import com.rd.vecore.models.VideoConfig;
import com.rd.vecore.models.VisualFilterConfig;
import com.rd.vecore.models.Watermark;
import com.rd.vecore.models.caption.CaptionLiteObject;
import com.rd.vecore.models.caption.CaptionObject;
import com.rd.veuisdk.IShortVideoInfo;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.R.style;
import com.rd.veuisdk.fragment.AudioInfo;
import com.rd.veuisdk.manager.ExportConfiguration;
import com.rd.veuisdk.manager.TextWatermarkBuilder;
import com.rd.veuisdk.manager.UIConfiguration;
import com.rd.veuisdk.model.ShortVideoInfoImp;
import com.rd.veuisdk.model.StickerInfo;
import com.rd.veuisdk.model.VideoOb;
import com.rd.veuisdk.model.WordInfo;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class gotoo {
    private VirtualVideo This;
    private Context thing;
    private boolean of = true;
    private static int darkness;
    private String I;

    public boolean This() {
        return this.of;
    }

    public void This(boolean var1) {
        this.of = var1;
    }

    public gotoo(Context var1) {
        this.thing = var1;
        this.of = CoreUtils.hasJELLY_BEAN_MR2();
    }

    private void This(VirtualVideo var1, Music var2, List<AudioInfo> var3) {
        if (var2 != null) {
            try {
                var1.addMusic(var2);
            } catch (InvalidArgumentException var8) {
                var8.printStackTrace();
            }
        }

        if (null != var3) {
            int var4 = var3.size();

            for (int var5 = 0; var5 < var4; ++var5) {
                try {
                    var1.addMusic(((AudioInfo) var3.get(var5)).acknowledge());
                } catch (InvalidArgumentException var7) {
                    var7.printStackTrace();
                }
            }
        }

    }

    public static void This(Context var0, final gotoo.doo var1, boolean var2) {
        final Dialog var3 = new Dialog(var0, style.dialog);
        View var4 = LayoutInflater.from(var0).inflate(layout.video_size_dialog, (ViewGroup) null);
        var3.setContentView(var4);
        var3.show();
        final CheckBox var5 = (CheckBox) var4.findViewById(id.cbSaveDraft);
        if (var2) {
            var5.setText(string.draft_still_saved);
        } else {
            var5.setText(string.export_with_draft);
        }

        OnClickListener var6 = new OnClickListener() {
            public void onClick(View var1x) {
                int var2 = var1x.getId();
                if (var2 == id.tv480p) {
                    gotoo.darkness = 480;
                } else if (var2 == id.tv720p) {
                    gotoo.darkness = 720;
                } else if (var2 == id.tv1080p) {
                    gotoo.darkness = 1080;
                }

                var1.This(!var5.isChecked());
                var3.cancel();
            }
        };
        var4.findViewById(id.tv480p).setOnClickListener(var6);
        var4.findViewById(id.tv720p).setOnClickListener(var6);
        var4.findViewById(id.tv1080p).setOnClickListener(var6);
    }

    public String This(VirtualVideo var1, IShortVideoInfo var2, final ExportListener var3, boolean var4) throws InvalidArgumentException {
        ShortVideoInfoImp var5 = (ShortVideoInfoImp) var2;
        if (!var5.s()) {
            throw new InvalidArgumentException("MediaObject is deleted...");
        } else {
            ArrayList var6 = null;
            int var8;
            if (null != var5.From()) {
                int var7 = var5.From().size();
                var6 = new ArrayList();

                for (var8 = 0; var8 < var7; ++var8) {
                    var6.add(((WordInfo) var5.From().get(var8)).there());
                }
            }

            ArrayList var11 = null;
            if (null != var5.The()) {
                var8 = var5.The().size();
                var11 = new ArrayList();

                for (int var9 = 0; var9 < var8; ++var9) {
                    ArrayList var10 = ((StickerInfo) var5.The().get(var9)).ii();
                    if (null != var10) {
                        var11.addAll(var10);
                    }
                }
            }

            this.This = var1;
            return this.This(var1, var5.mine(), var5.yet(), var5.I(), var5.thisss(), var6, var11, var5.Tempest(), var5.there(), var5.be(), var5.darkness(), var5.madness(), var5.This(), new ExportListener() {
                public void onExportStart() {
                    var3.onExportStart();
                }

                public boolean onExporting(int var1, int var2) {
                    return var3.onExporting(var1, var2);
                }

                public void onExportEnd(int var1) {
                    var3.onExportEnd(var1);
                }
            }, var4, var5.is(), MusicFilterType.valueOf(var5.in()));
        }
    }

    public String This(ArrayList<Scene> var1, floatt var2, UIConfiguration var3, List<CaptionObject> var4, List<CaptionLiteObject> var5, Music var6, List<AudioInfo> var7, ExportConfiguration var8, float var9, ExportListener var10, boolean var11, ArrayList<EffectInfo> var12) {
        this.This = new VirtualVideo();
        return this.This(this.This, var1, var2.I(), var2.V(), var3, var4, var5, var6, var7, var8, var2.of(), var2.thing(), var9, var10, var11, var12, MusicFilterType.valueOf(var2.darkness()));
    }

    private String This(VirtualVideo var1, ArrayList<Scene> var2, int var3, boolean var4, UIConfiguration var5, List<CaptionObject> var6, List<CaptionLiteObject> var7, Music var8, List<AudioInfo> var9, ExportConfiguration var10, VisualFilterConfig var11, int var12, float var13, final ExportListener var14, boolean var15, ArrayList<EffectInfo> var16, MusicFilterType var17) {
        if (null != var16 && var16.size() > 0) {
            boolean var22 = This(var1, var16);
            if (!var22) {
                Iterator var24 = var2.iterator();

                while (var24.hasNext()) {
                    Scene var20 = (Scene) var24.next();
                    var1.addScene(var20);
                }
            }
        } else {
            Iterator var18 = var2.iterator();

            while (var18.hasNext()) {
                Scene var19 = (Scene) var18.next();
                var1.addScene(var19);
            }
        }

        if (var3 != 0) {
            var1.setMV(var3);
            var1.removeMVMusic(var4);
        }

        var1.setEnableTitlingAndSpEffectOuter(var5.enableTitlingAndSpecialEffectOuter);
        int var23;
        int var26;
        if (null != var6) {
            var23 = var6.size();

            for (var26 = 0; var26 < var23; ++var26) {
                CaptionObject var29 = (CaptionObject) var6.get(var26);
                var1.addCaption(var29);
            }
        }

        if (null != var7) {
            var23 = var7.size();

            for (var26 = 0; var26 < var23; ++var26) {
                CaptionLiteObject var31 = (CaptionLiteObject) var7.get(var26);
                var1.addSubtitle(var31);
            }
        }

        this.This(var1, var8, var9);
        if (var15) {
            if (var10.enableTextWatermark) {
                this.I = importt.This(var10.saveDir, "png");
                TextWatermarkBuilder var25 = new TextWatermarkBuilder(this.thing, this.I);
                var25.setWatermarkContent(var10.textWatermarkContent);
                var25.setTextSize(var10.textWatermarkSize);
                var25.setTextColor(var10.textWatermarkColor);
                var25.setShowRect(var10.watermarkShowRectF);
                var25.setTextShadowColor(var10.textWatermarkShadowColor);
                var1.setWatermark(var25);
            } else if (voidd.isExist(this.thing, var10.watermarkPath)) {
                Watermark var27 = new Watermark(var10.watermarkPath);
                if (var10.watermarkShowRectF != null) {
                    var27.setShowRect(var10.watermarkShowRectF);
                    var27.setUseLayoutRect(false);
                }

                if (var13 > 1.0F) {
                    if (var10.watermarkLandLayoutRectF != null) {
                        var27.setShowRect(var10.watermarkLandLayoutRectF);
                        var27.setUseLayoutRect(true);
                    } else if (var10.watermarkPortLayoutRectF != null) {
                        var27.setShowRect(var10.watermarkPortLayoutRectF);
                        var27.setUseLayoutRect(true);
                    }
                } else if (var10.watermarkPortLayoutRectF != null) {
                    var27.setShowRect(var10.watermarkPortLayoutRectF);
                    var27.setUseLayoutRect(true);
                } else if (var10.watermarkLandLayoutRectF != null) {
                    var27.setShowRect(var10.watermarkLandLayoutRectF);
                    var27.setUseLayoutRect(true);
                }

                var27.setShowMode(var10.watermarkShowMode);
                var1.setWatermark(var27);
            }
        }

        if (voidd.isExist(var10.trailerPath)) {
            Trailer var28 = new Trailer(var10.trailerPath, var10.trailerDuration, var10.trailerFadeDuration);
            var1.setTrailer(var28);
        }

        if (null != var11) {
            try {
                var1.changeFilter(var11);
            } catch (InvalidArgumentException var21) {
                var21.printStackTrace();
            }
        } else {
            var1.changeFilter(var12);
        }

        This(var2);
        var1.setMusicFilter(var17);
        VideoConfig var30 = new VideoConfig();
        var30.setVideoEncodingBitRate(var10.getVideoBitratebps());
        var30.setVideoFrameRate(var10.exportVideoFrameRate);
        var30.enableHWEncoder(this.of);
        var30.enableHWDecoder(this.of);
        if (darkness != 480 && darkness != 720 && darkness != 1080) {
            var30.setAspectRatio(var10.getVideoMaxWH(), var13);
        } else if (var13 > 1.0F) {
            var30.setVideoSize((int) ((float) darkness * var13), darkness);
        } else {
            var30.setVideoSize(darkness, (int) ((float) darkness / var13));
        }

        String var32 = importt.thing(var10.saveDir);
        if (var10.exportVideoDuration != 0.0F) {
            var1.setExportDuration(var10.exportVideoDuration);
        }

        var1.export(this.thing, var32, var30, new ExportListener() {
            public void onExportStart() {
                var14.onExportStart();
            }

            public boolean onExporting(int var1, int var2) {
                return var14.onExporting(var1, var2);
            }

            public void onExportEnd(int var1) {
                gotoo.darkness = 0;
                voidd.deleteAll(gotoo.this.I);
                gotoo.this.I = null;
                gotoo.this.thing();
                var14.onExportEnd(var1);
            }
        });
        return var32;
    }

    public static void This(ArrayList<Scene> var0) {
        Iterator var1 = var0.iterator();

        while (true) {
            List var3;
            do {
                if (!var1.hasNext()) {
                    return;
                }

                Scene var2 = (Scene) var1.next();
                var3 = var2.getAllMedia();
            } while (null == var3);

            int var4 = var3.size();

            for (int var5 = 0; var5 < var4; ++var5) {
                MediaObject var6 = (MediaObject) var3.get(var5);
                Object var7 = var6.getTag();
                if (null != var7 && var7 instanceof VideoOb) {
                    VideoOb var8 = (VideoOb) var7;
                    if (null != var8) {
                        IMediaParamImp var9 = var8.This();
                        if (null != var9) {
                            try {
                                var6.changeFilterList(switchh.This(var9));
                            } catch (InvalidArgumentException var11) {
                                var11.printStackTrace();
                            }
                        }
                    }
                }
            }
        }
    }

    private void thing() {
        if (null != this.This) {
            this.This.release();
            this.This = null;
        }

    }

    public static boolean This(VirtualVideo var0, ArrayList<EffectInfo> var1) {
        if (null != var1 && var1.size() > 0) {
            try {
                Iterator var2 = var1.iterator();

                while (var2.hasNext()) {
                    EffectInfo var3 = (EffectInfo) var2.next();
                    var0.addEffect(var3);
                }
            } catch (InvalidArgumentException var4) {
                var4.printStackTrace();
            }
        }

        return false;
    }

    public interface doo {
        void This(boolean var1);
    }
}

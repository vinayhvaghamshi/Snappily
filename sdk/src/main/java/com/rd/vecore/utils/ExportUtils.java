package com.rd.vecore.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.Log;

import com.rd.lib.utils.CoreUtils;
import com.rd.lib.utils.FileUtils;
import com.rd.vecore.VirtualVideo;
import com.rd.vecore.listener.ExportListener;
import com.rd.vecore.models.MediaObject;
import com.rd.vecore.models.MediaType;
import com.rd.vecore.models.VideoConfig;
import com.rd.vecore.utils.dooo.gotoo;
import com.rd.xpk.editor.EnhanceVideoEditor;
import com.rd.xpk.editor.EnhanceVideoEditor.bytee;
import com.rd.xpk.editor.EnhanceVideoEditor.neww;
import com.rd.xpk.editor.modal.ImageObject;
import com.rd.xpk.editor.modal.M;
import com.rd.xpk.editor.modal.SEO;
import com.rd.xpk.editor.modal.VideoObject;
import com.rd.xpk.editor.modal.doo;
import com.rd.xpk.editor.modal.tryy;
import com.rd.xpk.editor.modal.M.iff;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

public final class ExportUtils {
    private static EnhanceVideoEditor This;
    private static EnhanceVideoEditor thing;
    private static EnhanceVideoEditor of = null;
    private static EnhanceVideoEditor darkness;

    public ExportUtils() {
    }

    public static void reverseSave(Context var0, String var1, String var2, VideoConfig var3, ExportListener var4) {
        M var5 = EnhanceVideoEditor.createMediaObject(var1);
        if (null != var5 && var5 instanceof VideoObject) {
            This(var0, (VideoObject) var5, var2, var3, var4);
        } else if (var4 != null) {
            var4.onExportEnd(-4);
        }

    }

    public static void reverseSave(Context var0, MediaObject var1, String var2, VideoConfig var3, ExportListener var4) {
        M var5 = EnhanceVideoEditor.createMediaObject(var1.getMediaPath());
        if (null != var5 && var5 instanceof VideoObject) {
            This((VideoObject) var5, var1);
            This(var0, (VideoObject) var5, var2, var3, var4);
        } else if (var4 != null) {
            var4.onExportEnd(-4);
        }

    }

    private static void This(Context var0, final VideoObject var1, String var2, VideoConfig var3, final ExportListener var4) {
        This = new EnhanceVideoEditor(var0);
        This.addDataSource(var1);
        tryy var5 = null;
        if (var3 != null) {
            var5 = var3.getVideoConfiguration();
        } else {
            var5 = new tryy();
            var5.enableHWDecoder(false);
        }

        var5.enableHWEncoder(false);
        This.reverseSave(var2, var5, (doo) null, new neww() {
            private boolean of = false;

            public void onSaveStart(EnhanceVideoEditor var1x) {
                if (null != var4) {
                    var4.onExportStart();
                }

            }

            public void onSaving(EnhanceVideoEditor var1x, int var2, int var3) {
                if (!this.of) {
                    if (null != var4 && !var4.onExporting(var2, var3)) {
                        this.of = true;
                        if (null != ExportUtils.This) {
                            ExportUtils.This.cancelSave();
                        }
                    }

                }
            }

            public void onSavePost(EnhanceVideoEditor var1x, int var2) {
                if (null != ExportUtils.This) {
                    ExportUtils.This.release();
                    ExportUtils.This = null;
                }

                if (null != var4) {
                    var4.onExportEnd(var2);
                }

                var1.recycle();
            }
        }, var3.getAspectRatio());
    }

    public static void fastReverseSave(Context var0, MediaObject var1, String var2, ExportListener var3) {
        VideoObject var4 = (VideoObject) EnhanceVideoEditor.createMediaObject(var1.getMediaPath());
        if (null != var4) {
            This(var4, var1);
            This(var0, var4, var2, var3);
        } else if (var3 != null) {
            var3.onExportEnd(-4);
        }

    }

    public static void fastReverseSave(Context var0, String var1, String var2, ExportListener var3) {
        M var4 = EnhanceVideoEditor.createMediaObject(var1);
        if (null != var4) {
            This(var0, var4, var2, var3);
        } else if (var3 != null) {
            var3.onExportEnd(-4);
        }

    }

    private static void This(Context var0, M var1, String var2, final ExportListener var3) {
        thing = new EnhanceVideoEditor(var0);
        thing.addDataSource(var1);
        thing.fastReverseSave(var2, new neww() {
            private boolean thing = false;

            public void onSaveStart(EnhanceVideoEditor var1) {
                if (var3 != null) {
                    var3.onExportStart();
                }

            }

            public void onSaving(EnhanceVideoEditor var1, int var2, int var3x) {
                if (!this.thing) {
                    if (var3 != null && !var3.onExporting(var2, var3x)) {
                        this.thing = true;
                        if (null != ExportUtils.thing) {
                            ExportUtils.thing.cancelSave();
                        }
                    }

                }
            }

            public void onSavePost(EnhanceVideoEditor var1, int var2) {
                if (null != ExportUtils.thing) {
                    ExportUtils.thing.release();
                    ExportUtils.thing = null;
                }

                if (var3 != null) {
                    var3.onExportEnd(var2);
                }

            }
        });
    }

    public static void fastSave(Context var0, String var1, ExportListener var2, MediaObject... var3) {
        fastSave(var0, new ArrayList(Arrays.asList(var3)), var1, var2);
    }

    public static void fastSave(Context var0, ArrayList<MediaObject> var1, String var2, final ExportListener var3) {
        of = new EnhanceVideoEditor(var0);
        final ArrayList var4 = new ArrayList();
        if (null != var1 && var1.size() != 0) {
            Iterator var5 = var1.iterator();

            while (var5.hasNext()) {
                MediaObject var6 = (MediaObject) var5.next();
                if (var6.getMediaType() == MediaType.MEDIA_VIDEO_TYPE) {
                    VideoObject var7 = new VideoObject(var6.getMediaPath(), (int) (var6.getIntrinsicDuration() * 1000.0F), var6.getWidth(), var6.getHeight(), var6.isHasAudio());
                    of.addDataSource(var7);
                    var4.add(var7);
                }
            }

            if (TextUtils.isEmpty(var2)) {
                throw new NullPointerException("The file name invalid while call fastSave..");
            } else {
                of.fastSave(var2, new neww() {
                    private boolean of;

                    public void onSaveStart(EnhanceVideoEditor var1) {
                        if (var3 != null) {
                            var3.onExportStart();
                        }

                    }

                    public void onSaving(EnhanceVideoEditor var1, int var2, int var3x) {
                        if (!this.of) {
                            if (var3 != null && !var3.onExporting(var2, var3x)) {
                                this.of = true;
                                if (null != ExportUtils.of) {
                                    ExportUtils.of.cancelSave();
                                }
                            }

                        }
                    }

                    public void onSavePost(EnhanceVideoEditor var1, int var2) {
                        if (null != ExportUtils.of) {
                            ExportUtils.of.release();
                            ExportUtils.of = null;
                        }

                        if (var3 != null) {
                            var3.onExportEnd(var2);
                        }

                        Iterator var3x = var4.iterator();

                        while (var3x.hasNext()) {
                            VideoObject var4x = (VideoObject) var3x.next();
                            var4x.recycle();
                        }

                    }
                });
            }
        } else {
            var3.onExportEnd(VirtualVideo.RESULT_EDITOR_NO_MEDIA);
        }
    }

    private static void This(VideoObject var0, MediaObject var1) {
        var0.setTimeRange((int) (var1.getTrimStart() * 1000.0F), (int) (var1.getTrimEnd() * 1000.0F));
    }

    public static void compressVideo(Context var0, final String var1, final String var2, final ExportUtils.CompressConfig var3, final ExportUtils.CompressVideoListener var4) {
        darkness = new EnhanceVideoEditor(var0);
        M var5 = EnhanceVideoEditor.createMediaObject(var1);
        if (var5 == null) {
            var4.onCompressError(-1);
        } else {
            darkness.addDataSource(var5);
            float var6;
            if (var3.videoHeight != 0 && var3.videoWidth != 0) {
                var6 = (float) var3.videoWidth / (float) var3.videoHeight;
            } else {
                var6 = 0.0F;
            }

            ArrayList var7 = new ArrayList();
            var7.add(var5);
            bytee var8 = new bytee(0, 0);
            EnhanceVideoEditor.getMediaObjectOutSize(var7, var6, var8);
            int var11;
            if (var3.enableWatermark) {
                String var9;
                if (var3.watermarkPath != null) {
                    var9 = var3.watermarkPath;
                } else {
                    var9 = This(var0, "watermark.png");
                }

                if (var9 != null) {
                    ImageObject var10 = (ImageObject) EnhanceVideoEditor.createMediaObject(var9);
                    if (var10 != null) {
                        var11 = var10.getWidth();
                        int var12 = var10.getHeight();
                        int var13 = var8.width;
                        int var14 = var8.height;
                        Rect var15 = new Rect();
                        int var16 = 0;
                        int var17 = 0;
                        float var18 = (float) var13 / 1242.0F;
                        float var19 = (float) var14 / 2208.0F;
                        float var20 = var18 < var19 ? var18 : var19;
                        var11 = (int) ((float) var11 * var20);
                        var12 = (int) ((float) var12 * var20);
                        if (var3.compressWatermarkRectF != null) {
                            var11 = (int) ((float) var11 * var3.compressWatermarkRectF.right);
                            var12 = (int) ((float) var12 * var3.compressWatermarkRectF.bottom);
                            var16 = (int) ((float) (var13 - var11) * var3.compressWatermarkRectF.left);
                            var17 = (int) ((float) (var14 - var12) * var3.compressWatermarkRectF.top);
                        } else if (var3.watermarkPosition == 0) {
                            var16 = 0;
                            var17 = var14 - var12;
                        } else if (var3.watermarkPosition == 1) {
                            var16 = 0;
                            var17 = 0;
                        } else if (var3.watermarkPosition == 3) {
                            var16 = var13 - var11;
                            var17 = 0;
                        } else if (var3.watermarkPosition == 2) {
                            var16 = var13 - var11;
                            var17 = var14 - var12;
                        }

                        var15.set(var16, var17, var16 + var11, var17 + var12);
                        SEO var21 = new SEO(var9, var11, var12);
                        var21.setShowRectangle(var15, var15, var11, var12);
                        var21.setAnimationType(iff.MO_ANIMATION_TYPE_STATIC);
                        var21.setTimelineRange(-var5.getDuration(), 0);
                        var21.setLayoutMode(0);
                        darkness.addDataSource(var21);
                        var10.recycle();
                        var10 = null;
                    }
                }
            }

            tryy var22 = new tryy();
            if (var3.bitRate != -1.0D) {
                var22.setVideoEncodingBitRate((int) (var3.bitRate * 1000000.0D));
            }

            var22.enableHWEncoder(var3.enableHWCode);
            var22.enableHWDecoder(true);
            boolean var23 = false;
            boolean var25 = false;
            int var24;
            if (var3.videoWidth == 0) {
                var24 = var8.width;
            } else {
                var24 = var3.videoWidth;
            }

            if (var3.videoHeight == 0) {
                var11 = var8.height;
            } else {
                var11 = var3.videoHeight;
            }

            var22.setVideoSize(var24, var11);
            darkness.save(var2, var22, (doo) null, new neww() {
                public void onSaving(EnhanceVideoEditor var1x, int var2x, int var3x) {
                    var4.onProgress(var2x, var3x);
                }

                public void onSaveStart(EnhanceVideoEditor var1x) {
                    var4.onCompressStart();
                }

                public void onSavePost(EnhanceVideoEditor var1x, int var2x) {
                    if (var2x >= 0) {
                        var4.onCompressComplete(var2);
                        (new File(var1)).delete();
                    } else {
                        (new File(var2)).delete();
                        if (var2x != -8) {
                            if (var2x == -264 && var3.enableHWCode) {
                                var4.onCompressError(var2x);
                            } else {
                                var4.onCompressError(var2x);
                            }
                        }
                    }

                    if (null != ExportUtils.darkness) {
                        ExportUtils.darkness.release();
                        ExportUtils.darkness = null;
                    }

                }
            }, var6);
        }
    }

    public static void cancelCompress() {
        if (null != darkness) {
            darkness.cancelSave();
        }

    }

    private static String This(Context var0, String var1) {
        Resources var2 = var0.getResources();
        String var3 = gotoo.thing("", var1);

        try {
            File var4 = new File(var3);
            if (var4.exists()) {
                long var5 = CoreUtils.getAssetResourceLen(var2.getAssets(), var1);
                if (var5 != var4.length()) {
                    CoreUtils.assetRes2File(var2.getAssets(), var1, var4.getAbsolutePath());
                }
            } else {
                CoreUtils.assetRes2File(var2.getAssets(), var1, var4.getAbsolutePath());
            }

            return var4.exists() ? var3 : null;
        } catch (IOException var7) {
            var7.printStackTrace();
            return null;
        }
    }

    public static void compressVideoWebp(Context var0, String var1, final String var2, final VideoConfig var3, float var4, float var5, final ExportUtils.CompressVideoListener var6) {
        final EnhanceVideoEditor var7 = new EnhanceVideoEditor(var0);
        M var8 = EnhanceVideoEditor.createMediaObject(var1);
        var8.setTimeRange((int) (var4 * 1000.0F), (int) (var5 * 1000.0F));
        if (var8 == null) {
            var6.onCompressError(-1);
        } else {
            var7.addDataSource(var8);
            float var9;
            if (var3.getVideoHeight() != 0 && var3.getVideoWidth() != 0) {
                var9 = (float) var3.getVideoWidth() / (float) var3.getVideoHeight();
            } else {
                var9 = 0.0F;
            }

            ArrayList var10 = new ArrayList();
            var10.add(var8);
            bytee var11 = new bytee(0, 0);
            EnhanceVideoEditor.getMediaObjectOutSize(var10, var9, var11);
            tryy var12 = new tryy();
            var12.setVideoSize(var3.getVideoWidth(), var3.getVideoHeight());
            if (var3.getVideoEncodingBitRate() != -1) {
                var12.setVideoEncodingBitRate(var3.getVideoEncodingBitRate());
            }

            var12.enableHWEncoder(false);
            var12.enableHWDecoder(false);
            boolean var13 = false;
            boolean var14 = false;
            int var15;
            if (var3.getVideoWidth() == 0) {
                var15 = var11.width;
            } else {
                var15 = var3.getVideoWidth();
            }

            int var16;
            if (var3.getVideoHeight() == 0) {
                var16 = var11.height;
            } else {
                var16 = var3.getVideoHeight();
            }

            var12.setVideoSize(var15, var16);
            var7.save(var2, var12, (doo) null, new neww() {
                private final int acknowledge = 8000;
                private long mine = 0L;
                int This = 0;

                public void onSaving(EnhanceVideoEditor var1, int var2x, int var3x) {
                    if (var2x == this.This && System.currentTimeMillis() - this.mine > 8000L) {
                        Log.e("EnhanceVideoEditor", "onSaving: " + var2x + "/" + var3x);
                        var7.cancelSave();
                    } else {
                        if (var2x > this.This) {
                            this.This = var2x;
                            this.mine = System.currentTimeMillis();
                        }

                        var6.onProgress(var2x, var3x);
                    }

                }

                public void onSaveStart(EnhanceVideoEditor var1) {
                    this.This = 0;
                    this.mine = System.currentTimeMillis();
                    var6.onCompressStart();
                }

                public void onSavePost(EnhanceVideoEditor var1, int var2x) {
                    if (var2x >= 0) {
                        var6.onCompressComplete(var2);
                    } else {
                        FileUtils.deleteAll(var2);
                        if (var2x != -8) {
                            if (var2x == -264 && var3.isEnableHWEncoder()) {
                                var6.onCompressError(var2x);
                            } else {
                                var6.onCompressError(var2x);
                            }
                        } else {
                            var6.onCompressError(var2x);
                        }
                    }

                    if (null != var7) {
                        var7.release();
                    }

                }
            }, var9);
        }
    }

    public interface CompressVideoListener {
        int OPEN_VIDEO_FAILED = -1;

        void onCompressStart();

        void onProgress(int var1, int var2);

        void onCompressComplete(String var1);

        void onCompressError(int var1);
    }

    public static class CompressConfig {
        public static final int WATERMARK_LEFT_BOTTOM = 0;
        public static final int WATERMARK_LEFT_TOP = 1;
        public static final int WATERMARK_RIGHT_BOTTOM = 2;
        public static final int WATERMARK_RIGHT_TOP = 3;
        public double bitRate = 4.0D;
        public boolean enableWatermark = false;
        public boolean enableHWCode = true;
        public int watermarkPosition = 0;
        public int videoWidth = 0;
        public int videoHeight = 0;
        public RectF compressWatermarkRectF = null;
        public String watermarkPath;

        public CompressConfig(double var1, boolean var3, boolean var4, int var5, int var6, int var7, RectF var8) {
            this.bitRate = var1;
            this.enableWatermark = var3;
            this.enableHWCode = var4;
            this.watermarkPosition = var5;
            this.videoWidth = var6;
            this.videoHeight = var7;
            this.compressWatermarkRectF = var8;
        }
    }
}

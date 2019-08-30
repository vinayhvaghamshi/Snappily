package com.rd.xpk.editor;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.BitmapFactory.Options;
import android.media.ExifInterface;
import android.media.MediaMetadataRetriever;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.PowerManager;
import android.os.StatFs;
import android.os.Build.VERSION;
import android.os.PowerManager.WakeLock;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;

import com.rd.vecore.graphics.Canvas;
import com.rd.vecore.graphics.Paint;
import com.rd.vecore.graphics.RenderNode;
import com.rd.vecore.graphics.PorterDuff.Mode;
import com.rd.xpk.editor.modal.AudioObject;
import com.rd.xpk.editor.modal.CustomDrawM;
import com.rd.xpk.editor.modal.ImageObject;
import com.rd.xpk.editor.modal.M;
import com.rd.xpk.editor.modal.MGroup;
import com.rd.xpk.editor.modal.ParticleEffect;
import com.rd.xpk.editor.modal.SEO;
import com.rd.xpk.editor.modal.VideoObject;
import com.rd.xpk.editor.modal.VisualM;
import com.rd.xpk.editor.utils.EditorUtils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

public final class EnhanceVideoEditor implements com.rd.xpk.editor.doo {
    private Context This;
    private EnhanceVideoEditor.elsee thing;
    private long m_lNativeContext;
    private EnhanceVideoEditor.neww of;
    private EnhanceVideoEditor.charr darkness;
    private int I = 640;
    private int acknowledge = 360;
    private double mine;
    private int From = -16777216;
    private boolean The = false;
    private Bitmap Tempest;
    private WakeLock V;
    private int i = 640;
    private boolean Though;
    private RenderNode thiss;
    private BroadcastReceiver be = null;
    public static final int RESULT_SUCCESS = 0;
    public static final int RESULT_SUCCESS_AND_ALL_KEY_FRAMES = 2;
    public static final int RESULT_CORE_API_CALL_FAILED = -7;
    public static final int RESULT_INVALID_PARAM = -4;
    public static final int RESULT_SAVE_CANCEL = -8;
    public static final int RESULT_CORE_ERROR_UNKNOWN = -257;
    public static final int RESULT_CORE_ERROR_OPEN_VIDEO_ENCODER = -260;
    public static final int RESULT_CORE_ERROR_OPEN_AUDIO_ENCODER = -261;
    public static final int RESULT_CORE_ERROR_OPEN_VIDEO_DECODER = -262;
    public static final int RESULT_CORE_ERROR_OPEN_AUDIO_DECODER = -263;
    public static final int RESULT_CORE_ERROR_ENCODE_VIDEO = -264;
    public static final int RESULT_CORE_ERROR_ENCODE_AUDIO = -265;
    public static final int RESULT_CORE_ERROR_DECODE_VIDEO = -266;
    public static final int RESULT_CORE_ERROR_DECODE_AUDIO = -267;
    public static final int RESULT_CORE_ERROR_LOAD_IMAGE = -274;
    public static final int RESULT_CORE_ERROR_LOAD_VIDEO = -275;
    public static final int RESULT_CORE_ERROR_LOW_DISK = -281;
    private static SparseArray<com.rd.xpk.dooo.dooo.doo> madness = new SparseArray();
    private static SparseArray<com.rd.xpk.dooo.dooo.doo> yet = new SparseArray();
    private int there = -1;
    public static final int MEDIA_INFO_GET_VIDEO_HIGHTLIGHTS = 201;
    public static final int MEDIA_INFO_RESTART_WHILE_AUTO_REPEAT = 202;
    private EnhanceVideoEditor.intt is;
    private EnhanceVideoEditor.doo method;
    private EnhanceVideoEditor.iff in;
    private EnhanceVideoEditor.forr t;
    private EnhanceVideoEditor.tryy Hamlet;
    private Options II;
    private Rect ii;
    private Rect What;
    private com.rd.xpk.editor.modal.tryy s = new com.rd.xpk.editor.modal.tryy();
    private int a;
    private int name;

    public int getMaximumWH() {
        return EnhanceVideoEditor.this.i;
    }

    public void setMaximumWH(int var1) {
        EnhanceVideoEditor.this.i = Math.max(var1, 112);
    }

    public boolean isSnapshotExMode() {
        return EnhanceVideoEditor.this.Though;
    }

    public EnhanceVideoEditor setSnapshotExMode(boolean var1) {
        EnhanceVideoEditor.this.Though = var1;
        return EnhanceVideoEditor.this;
    }

    public EnhanceVideoEditor(Context var1) {
        if (null == var1) {
            throw new IllegalArgumentException("Context is null");
        } else {
            EnhanceVideoEditor.this.This = var1;
            EnhanceVideoEditor.this.darkness = new EnhanceVideoEditor.charr();
            EnhanceVideoEditor.this.thiss = RenderNode.create("Root", (View) null);
            if (Canvas.isAvailable()) {
                EnhanceVideoEditor.this.thiss.setLayerType(2);
                EnhanceVideoEditor.this.thiss.setLayerPaint((Paint) null);
            }

            EnhanceVideoEditor.this.acknowledge();
            EnhanceVideoEditor.this.of();
        }
    }

    public Context getContext() {
        return EnhanceVideoEditor.this.This;
    }

    public void setDisplay(SurfaceRenderer var1) {
        EnhanceVideoEditor.this.native_setRenderer(var1);
    }

    public boolean addDataSource(M var1) {
        if (var1 == null) {
            com.rd.xpk.editor.utils.iff.w("EnhanceVideoEditor", "Data source invlid");
            return false;
        } else if (var1 instanceof VisualM && ((VisualM) var1).getParentGroup() != null) {
            com.rd.xpk.editor.utils.iff.w("EnhanceVideoEditor", "Add Group child source id:" + var1.getId());
            return false;
        } else if (EnhanceVideoEditor.this.darkness.This(var1.getId()) != null) {
            com.rd.xpk.editor.utils.iff.w("EnhanceVideoEditor", "Duplicate addDataSource id:" + var1.getId());
            return false;
        } else if (EnhanceVideoEditor.this.darkness.add(var1)) {
            return EnhanceVideoEditor.this.native_addDataSource(var1) >= 0;
        } else {
            return false;
        }
    }

    public boolean addAudioSource(AudioObject var1, boolean var2) {
        return EnhanceVideoEditor.this.native_addAudioSource(var1, var2) >= 0;
    }

    boolean This(M var1, M var2, boolean var3) {
        EnhanceVideoEditor.this.darkness.remove(var1);
        if (var2 != null && var2 instanceof com.rd.xpk.editor.modal.intt) {
            ((com.rd.xpk.editor.modal.intt) var2).applyOutputRectangle(EnhanceVideoEditor.this.I, EnhanceVideoEditor.this.acknowledge, EnhanceVideoEditor.this);
        }

        boolean var4;
        try {
            var4 = EnhanceVideoEditor.this.native_updateDataSource(var1, var2, var3) >= 0;
        } finally {
            EnhanceVideoEditor.this.darkness.add(var2);
        }

        return var4;
    }

    boolean This() {
        return EnhanceVideoEditor.this.native_refresh() >= 0;
    }

    public int getWidth() {
        return EnhanceVideoEditor.this.I;
    }

    public int getHeight() {
        return EnhanceVideoEditor.this.acknowledge;
    }

    public M getMediaObjectById(int var1) {
        return EnhanceVideoEditor.this.darkness.This(var1);
    }

    public boolean prepare() {
        return EnhanceVideoEditor.this.prepare(false);
    }

    /**
     * @deprecated
     */
    @Deprecated
    public boolean prepare(boolean var1) {
        return EnhanceVideoEditor.this.prepare(var1, 0.0F, false, false, false, -16777216);
    }

    public boolean prepare(boolean var1, float var2) {
        return EnhanceVideoEditor.this.prepare(var1, var2, false, false, false, -16777216);
    }

    public boolean prepare(boolean var1, float var2, boolean var3, boolean var4, boolean var5, int var6) {
        int var7 = var1 ? 1 : 0;
        EnhanceVideoEditor.this.This(var2, var4, var5);
        if (var1) {
            com.rd.xpk.editor.modal.tryy var8 = new com.rd.xpk.editor.modal.tryy();
            var8.enableHWDecoder(var3);
            var8.setBackgroundColor(var6);
            EnhanceVideoEditor.this.native_setSaveParam(var8.getConfiguration(), (int[]) null, EnhanceVideoEditor.this.mine, EnhanceVideoEditor.gotoo.SAVE_MODE_NORMAL.ordinal());
            if (EnhanceVideoEditor.this.Though) {
                var7 |= 2;
            }
        }

        int var9 = EnhanceVideoEditor.this.native_prepare(EnhanceVideoEditor.this.I, EnhanceVideoEditor.this.acknowledge, EnhancePlaybackView.This(), var7);
        return var9 >= 0;
    }

    void This(boolean var1, float var2, int var3, int var4, boolean var5, boolean var6) {
        EnhanceVideoEditor.this.This(var2, var5, var6);
        EnhanceVideoEditor.this.native_prepareAsync(EnhanceVideoEditor.this.I, EnhanceVideoEditor.this.acknowledge, var3, var4, var1);
    }

    private void This(float var1, boolean var2, boolean var3) {
        EnhanceVideoEditor.bytee var4 = new EnhanceVideoEditor.bytee(0, 0);
        EnhanceVideoEditor.this.mine = (double) getMediaObjectOutSize(EnhanceVideoEditor.this.darkness, var1, EnhanceVideoEditor.this.getMaximumWH(), var4, var2, var3);
        EnhanceVideoEditor.this.I = var4.width;
        EnhanceVideoEditor.this.acknowledge = var4.height;

        for (int var5 = 0; var5 < EnhanceVideoEditor.this.darkness.size(); ++var5) {
            if (EnhanceVideoEditor.this.darkness.get(var5) instanceof com.rd.xpk.editor.modal.intt) {
                ((com.rd.xpk.editor.modal.intt) EnhanceVideoEditor.this.darkness.get(var5)).applyOutputRectangle(EnhanceVideoEditor.this.I, EnhanceVideoEditor.this.acknowledge, EnhanceVideoEditor.this);
            }
        }

    }

    /**
     * @deprecated
     */
    @Deprecated
    public static float getMediaObjectOutSize(List<M> var0, float var1, EnhanceVideoEditor.bytee var2) {
        return getMediaObjectOutSize(var0, var1, 640, var2, true, true);
    }

    /**
     * @deprecated
     */
    @Deprecated
    public static float getMediaObjectOutSize(List<M> var0, float var1, int var2, EnhanceVideoEditor.bytee var3, boolean var4, boolean var5) {
        ArrayList var6 = new ArrayList();

        try {
            Iterator var7 = var0.iterator();

            while (var7.hasNext()) {
                M var8 = (M) var7.next();
                if (var8 instanceof VideoObject || var8 instanceof MGroup || var8 instanceof ImageObject && !(var8 instanceof SEO)) {
                    var6.add((com.rd.xpk.editor.modal.forr) var8);
                }
            }

            float var12 = getMediaObjectOutSize(var6, var3, var1, var2, var4, var5);
            return var12;
        } finally {
            var6.clear();
            var6 = null;
        }
    }

    public static float getMediaObjectOutSize(List<com.rd.xpk.editor.modal.forr> var0, EnhanceVideoEditor.bytee var1, float var2, int var3, boolean var4, boolean var5) {
        EnhanceVideoEditor.casee var6 = new EnhanceVideoEditor.casee();
        boolean var7 = false;
        boolean var8 = false;
        if (var2 <= 0.0F && var0 != null && var0.size() > 0) {
            Iterator var9 = var0.iterator();

            while (var9.hasNext()) {
                com.rd.xpk.editor.modal.forr var10 = (com.rd.xpk.editor.modal.forr) var9.next();
                if (!This(var10, var6, var2)) {
                    break;
                }
            }

            if (!var6.sameAspectRatio && var6.mediaCount > 1 && var6.outAspectRatio != 1.0F) {
                if (var6.outAspectRatio > 1.0F) {
                    var6.outAspectRatio = 1.7777778F;
                } else {
                    var6.outAspectRatio = 0.5625F;
                }
            }
        } else {
            var6.outAspectRatio = var2 > 0.0F ? var2 : 1.7777778F;
        }

        int var11;
        int var12;
        if (var6.outAspectRatio >= 1.0F) {
            if (var6.outAspectRatio == 1.0F) {
                if (var5) {
                    var12 = (int) ((float) var3 / 1.7777778F);
                    var12 = This(var12, 2);
                    var11 = (int) Math.floor(Math.pow((double) (var3 * var12), 0.5D));
                    var11 = This(var11, var4 ? 16 : 2);
                    var12 = var11;
                } else {
                    var11 = This(var3, var4 ? 16 : 2);
                    var12 = var11;
                }
            } else {
                var11 = This(var3, var4 ? 16 : 2);
                var12 = This((int) ((float) var11 / var6.outAspectRatio), 2);
            }
        } else {
            if (var6.outAspectRatio <= 0.0F) {
                var6.outAspectRatio = 1.7777778F;
            }

            var12 = This(var3, 2);
            var11 = This((int) ((float) var12 * var6.outAspectRatio), var4 ? 16 : 2);
        }

        if (var1 != null) {
            var1.width = var11;
            var1.height = var12;
        }

        return var6.outAspectRatio;
    }

    private static int This(int var0, int var1) {
        return var0 + (var1 - 1) & ~(var1 - 1);
    }

    private static boolean This(com.rd.xpk.editor.modal.forr var0, EnhanceVideoEditor.casee var1, float var2) {
        ++var1.mediaCount;
        if (var1.outAspectRatio == 0.0F) {
            var1.outAspectRatio = var0.getDisAspectRatio(var2);
        } else {
            if (var1.outAspectRatio == 1.0F || var0.getDisAspectRatio(var2) == 1.0F || var1.outAspectRatio > 1.0F && var0.getDisAspectRatio(var2) < 1.0F || var1.outAspectRatio < 1.0F && var0.getDisAspectRatio(var2) > 1.0F) {
                var1.outAspectRatio = 1.0F;
                var1.sameAspectRatio = false;
                return false;
            }

            var1.sameAspectRatio = var1.outAspectRatio == var0.getDisAspectRatio(var2);
        }

        return true;
    }

    public boolean setAutoRepeat(boolean var1) {
        return EnhanceVideoEditor.this.native_setAutoRepeat(var1) >= 0;
    }

    public void reset() {
        if (EnhanceVideoEditor.this.The) {
            EnhanceVideoEditor.this.resetSnapshot();
        }

        EnhanceVideoEditor.this.darkness.clear();
        EnhanceVideoEditor.this.native_reset();
    }

    public void start() {
        EnhanceVideoEditor.this.native_start();
    }

    public void pause() {
        EnhanceVideoEditor.this.native_pause();
    }

    public void stop() {
        EnhanceVideoEditor.this.native_stop();
    }

    public void seekTo(int var1) {
        EnhanceVideoEditor.this.seekTo(var1, 0);
    }

    public void seekTo(int var1, int var2) {
        var1 = Math.max(Math.min(var1, EnhanceVideoEditor.this.getDuration()), 0);
        EnhanceVideoEditor.this.native_seekTo(var1, var2);
    }

    public boolean setFilterType(int var1) {
        return EnhanceVideoEditor.this.setFilterType(var1, (com.rd.xpk.editor.modal.VisualM.doo) null);
    }

    public boolean setFilterType(int var1, com.rd.xpk.editor.modal.VisualM.doo var2) {
        if (var1 >= 0) {
            for (int var3 = 0; var3 < EnhanceVideoEditor.this.darkness.size(); ++var3) {
                M var4 = (M) EnhanceVideoEditor.this.darkness.get(var3);
                if (var4 instanceof VisualM) {
                    ((VisualM) var4).setFilterType(var1, var2);
                }
            }

            return true;
        } else {
            return false;
        }
    }

    public void release() {
        if (null != EnhanceVideoEditor.this.darkness) {
            EnhanceVideoEditor.this.darkness.clear();
            EnhanceVideoEditor.this.darkness = null;
        }

        if (null != EnhanceVideoEditor.this.thiss) {
            EnhanceVideoEditor.this.thiss.destroy();
        }

        EnhanceVideoEditor.this.thing();
        EnhanceVideoEditor.this.method = null;
        EnhanceVideoEditor.this.in = null;
        EnhanceVideoEditor.this.t = null;
        EnhanceVideoEditor.this.is = null;
        EnhanceVideoEditor.this.of = null;
        EnhanceVideoEditor.this.Hamlet = null;
        EnhanceVideoEditor.this.This = null;
        if (EnhanceVideoEditor.this.thing != null) {
            EnhanceVideoEditor.this.thing.removeCallbacksAndMessages((Object) null);
            EnhanceVideoEditor.this.thing = null;
        }

        EnhanceVideoEditor.this.s = null;
        if (EnhanceVideoEditor.this.m_lNativeContext != 0L) {
            EnhanceVideoEditor.this.native_release();
        }

        EnhanceVideoEditor.this.I();
        EnhanceVideoEditor.this.II = null;
        EnhanceVideoEditor.this.What = null;
        EnhanceVideoEditor.this.ii = null;
    }

    private void thing() {
        if (null != EnhanceVideoEditor.this.be) {
            try {
                EnhanceVideoEditor.this.getContext().unregisterReceiver(EnhanceVideoEditor.this.be);
            } catch (Exception var5) {
            } finally {
                EnhanceVideoEditor.this.be = null;
            }
        }

    }

    public int getCurrentPostion() {
        return EnhanceVideoEditor.this.native_getCurrentPosition();
    }

    public int getDuration() {
        return EnhanceVideoEditor.this.native_getDuration();
    }

    public boolean isPlaying() {
        return EnhanceVideoEditor.this.native_isPlaying();
    }

    public int fastSave(String var1, EnhanceVideoEditor.neww var2) {
        return EnhanceVideoEditor.this.This(var1, (com.rd.xpk.editor.modal.tryy) null, (com.rd.xpk.editor.modal.doo) null, var2, 0.0F, EnhanceVideoEditor.gotoo.SAVE_MODE_FASTJOIN, (String) null);
    }

    public int save(String var1, com.rd.xpk.editor.modal.tryy var2, com.rd.xpk.editor.modal.doo var3, boolean var4, EnhanceVideoEditor.neww var5) {
        return EnhanceVideoEditor.this.save(var1, (String) null, var2, var3, var4, var5);
    }

    public int save(String var1, String var2, com.rd.xpk.editor.modal.tryy var3, com.rd.xpk.editor.modal.doo var4, boolean var5, EnhanceVideoEditor.neww var6) {
        if (var3 == null) {
            var3 = new com.rd.xpk.editor.modal.tryy();
        }

        return EnhanceVideoEditor.this.This(var1, var3, var4, var6, -1.0F, var3.HWEncoderEnabled(), var5, EnhanceVideoEditor.gotoo.SAVE_MODE_NORMAL, var2);
    }

    /**
     * @deprecated
     */
    @Deprecated
    public int save(String var1, com.rd.xpk.editor.modal.tryy var2, com.rd.xpk.editor.modal.doo var3, EnhanceVideoEditor.neww var4, float var5) {
        return EnhanceVideoEditor.this.This(var1, var2, var3, var4, var5, EnhanceVideoEditor.gotoo.SAVE_MODE_NORMAL, (String) null);
    }

    /**
     * @deprecated
     */
    @Deprecated
    public int save(String var1, com.rd.xpk.editor.modal.tryy var2, com.rd.xpk.editor.modal.doo var3, EnhanceVideoEditor.neww var4, float var5, boolean var6) {
        return EnhanceVideoEditor.this.This(var1, var2, var3, var4, var5, var6, true, EnhanceVideoEditor.gotoo.SAVE_MODE_NORMAL, (String) null);
    }

    public int convert(String var1, com.rd.xpk.editor.modal.tryy var2, com.rd.xpk.editor.modal.doo var3, EnhanceVideoEditor.neww var4) {
        return EnhanceVideoEditor.this.This(var1, var2, var3, var4, 0.0F, EnhanceVideoEditor.gotoo.SAVE_MODE_CONVERT, (String) null);
    }

    public int fastReverseSave(String var1, EnhanceVideoEditor.neww var2) {
        return EnhanceVideoEditor.this.This(var1, (com.rd.xpk.editor.modal.tryy) null, (com.rd.xpk.editor.modal.doo) null, var2, 0.0F, EnhanceVideoEditor.gotoo.SAVE_MODE_FAST_REVERSE, (String) null);
    }

    public int reverseSave(String var1, com.rd.xpk.editor.modal.tryy var2, com.rd.xpk.editor.modal.doo var3, EnhanceVideoEditor.neww var4, float var5) {
        return EnhanceVideoEditor.this.reverseSave(var1, (String) null, var2, var3, var4, var5);
    }

    public int reverseSave(String var1, String var2, com.rd.xpk.editor.modal.tryy var3, com.rd.xpk.editor.modal.doo var4, EnhanceVideoEditor.neww var5, float var6) {
        return EnhanceVideoEditor.this.This(var1, var3, var4, var5, var6, EnhanceVideoEditor.gotoo.SAVE_MODE_REVERSE, var2);
    }

    private int This(String var1, com.rd.xpk.editor.modal.tryy var2, com.rd.xpk.editor.modal.doo var3, EnhanceVideoEditor.neww var4, float var5, EnhanceVideoEditor.gotoo var6, String var7) {
        if (var2 == null) {
            var2 = new com.rd.xpk.editor.modal.tryy();
        }

        return EnhanceVideoEditor.this.This(var1, var2, var3, var4, var5, var2.HWEncoderEnabled(), true, var6, var7);
    }

    private int This(String var1, com.rd.xpk.editor.modal.tryy var2, com.rd.xpk.editor.modal.doo var3, EnhanceVideoEditor.neww var4, float var5, boolean var6, boolean var7, EnhanceVideoEditor.gotoo var8, String var9) {
        boolean var10 = false;
        int[] var11 = null;
        if (var2 == null) {
            var2 = new com.rd.xpk.editor.modal.tryy();
        }

        EnhanceVideoEditor.this.setMaximumWH(Math.max(var2.getVideoWidth(), var2.getVideoHeight()));
        if (var2.getVideoWidth() == var2.getVideoHeight()) {
            var7 = false;
        }

        if (var5 == -1.0F) {
            var5 = (float) var2.getVideoWidth() / (float) var2.getVideoHeight();
        }

        EnhanceVideoEditor.this.This(var5, var6, var7);
        var2.setVideoSize(EnhanceVideoEditor.this.I, EnhanceVideoEditor.this.acknowledge);
        if (var3 != null) {
            var11 = var3.getConfiguration();
        }

        if (var8 == EnhanceVideoEditor.gotoo.SAVE_MODE_REVERSE) {
            var2.calcMaxInputBufferSize(1200000);
        }

        int var15 = EnhanceVideoEditor.this.native_setSaveParam(var2.getConfiguration(), var11, EnhanceVideoEditor.this.mine, var8.ordinal());
        if (var15 <= 0) {
            return var15;
        } else {
            EnhanceVideoEditor.this.of = var4;
            @SuppressLint("WrongConstant") PowerManager var12 = (PowerManager) EnhanceVideoEditor.this.getContext().getSystemService("power");
            EnhanceVideoEditor.this.V = var12.newWakeLock(1, "rdve:VideoEditorSave");

            try {
                EnhanceVideoEditor.this.V.acquire();
            } catch (Exception var14) {
                EnhanceVideoEditor.this.V = null;
                if (EnhanceVideoEditor.this.be == null) {
                    EnhanceVideoEditor.this.be = new BroadcastReceiver() {
                        public void onReceive(Context var1, Intent var2) {
                            EnhanceVideoEditor.this.cancelSave();
                        }
                    };
                }

                EnhanceVideoEditor.this.getContext().registerReceiver(EnhanceVideoEditor.this.be, new IntentFilter("android.intent.action.SCREEN_OFF"));
            }

            return EnhanceVideoEditor.this.native_save(var1, var9, EnhanceVideoEditor.this.This(var1));
        }
    }

    private double This(String var1) {
        File var2 = new File(var1);
        if (!var2.exists() || var2.isFile()) {
            var2 = var2.getParentFile();
        }

        if (!var2.exists()) {
            var2 = Environment.getExternalStorageDirectory();
        }

        StatFs var3 = new StatFs(var2.getAbsolutePath());

        double var8;
        try {
            long var4 = EditorUtils.hasJellyBeanMR2() ? var3.getBlockSizeLong() : (long) var3.getBlockSize();
            long var6 = (EditorUtils.hasJellyBeanMR2() ? var3.getAvailableBlocksLong() : (long) var3.getAvailableBlocks()) - 4L;
            var8 = (double) var6 * (double) var4 / 1024.0D / 1024.0D;
        } finally {
            var3 = null;
        }

        return var8;
    }

    public boolean cancelSave() {
        return EnhanceVideoEditor.this.native_cancelSave() >= 0;
    }

    public boolean getSnapshot(int var1, Bitmap var2) {
        return EnhanceVideoEditor.this.getSnapshot(var1, var2, true);
    }

    public boolean getSnapshot(int var1, Bitmap var2, boolean var3) {
        int var4 = 0;
        if (var3) {
            var4 |= 4;
        }

        if (!EnhanceVideoEditor.this.The && EnhanceVideoEditor.this.native_getSnapshot(var4, 0, (Bitmap) null) >= 0) {
            EnhanceVideoEditor.this.The = true;
        }

        if (EnhanceVideoEditor.this.The) {
            android.graphics.Canvas var5 = new android.graphics.Canvas(var2);
            var5.drawColor(-16777216);
            return EnhanceVideoEditor.this.native_getSnapshot(1, var1, var2) >= 0;
        } else {
            return false;
        }
    }

    public boolean resetSnapshot() {
        if (EnhanceVideoEditor.this.native_getSnapshot(2, 0, (Bitmap) null) >= 0) {
            EnhanceVideoEditor.this.The = false;
            return true;
        } else {
            return false;
        }
    }

    public static com.rd.xpk.editor.modal.iff createCustomFilter() {
        return new com.rd.xpk.dooo.dooo.doo();
    }

    public static int registerCustomFilterGlobal(Context var0, String var1) {
        Object var2 = null;

        byte var3;
        try {
            if (!TextUtils.isEmpty(var1)) {
                if (var1.startsWith("asset://") && var0 != null) {
                    String var22;
                    if (var1.startsWith("asset:///")) {
                        var22 = var1.replace("asset:///", "");
                    } else {
                        var22 = var1.replace("asset://", "");
                    }

                    var2 = var0.getAssets().open(var22);
                } else {
                    var2 = new FileInputStream(var1);
                }

                if (((InputStream) var2).available() > 0 && yet.size() < 256) {
                    int var23 = 256 + yet.size();
                    com.rd.xpk.dooo.dooo.doo var4 = new com.rd.xpk.dooo.dooo.doo();
                    var4.This(var23);
                    var4.This(1, var1);
                    yet.put(var23, var4);
                    int var5 = var23;
                    return var5;
                }

                return -1;
            }

            var3 = -1;
        } catch (FileNotFoundException var19) {
            return -1;
        } catch (IOException var20) {
            return -1;
        } finally {
            if (null != var2) {
                try {
                    ((InputStream) var2).close();
                } catch (IOException var18) {
                }
            }

        }

        return var3;
    }

    public static int registerCustomFilterGlobal(final com.rd.xpk.editor.modal.iff if1) {
        if (!(if1 instanceof com.rd.xpk.dooo.dooo.doo)) {
            return -1;
        }
        final com.rd.xpk.dooo.dooo.doo do1 = (com.rd.xpk.dooo.dooo.doo) if1;
        if (do1.getId() == -1) {
            do1.This(512 + EnhanceVideoEditor.madness.size());
            EnhanceVideoEditor.madness.put(do1.getId(), (com.rd.xpk.dooo.dooo.doo) do1);
            return do1.getId();
        }
        return do1.getId();
    }

    public static boolean unregisterCustomFilter(int var0) {
        com.rd.xpk.editor.modal.iff var1;
        if ((var1 = (com.rd.xpk.editor.modal.iff) madness.get(var0)) != null) {
            ((com.rd.xpk.dooo.dooo.doo) var1).This(-1);
            madness.remove(var0);
            return true;
        } else if ((var1 = (com.rd.xpk.editor.modal.iff) yet.get(var0)) != null) {
            yet.remove(var0);
            ((com.rd.xpk.dooo.dooo.doo) var1).This(-1);
            return true;
        } else {
            return false;
        }
    }

    public static boolean unregisterAllCustomFilters() {
        yet.clear();
        madness.clear();
        return true;
    }

    private void of() {
        try {
            int var1;
            com.rd.xpk.dooo.dooo.doo var2;
            for (var1 = 0; var1 < yet.size(); ++var1) {
                var2 = (com.rd.xpk.dooo.dooo.doo) yet.valueAt(var1);
                EnhanceVideoEditor.this.native_customFilter(0, var2.This());
            }

            for (var1 = 0; var1 < madness.size(); ++var1) {
                var2 = (com.rd.xpk.dooo.dooo.doo) madness.valueAt(var1);
                EnhanceVideoEditor.this.native_customFilter(0, var2.This());
            }
        } catch (Exception var3) {
            com.rd.xpk.editor.utils.iff.w("EnhanceVideoEditor", "Register custom filter failed." + var3.getMessage());
        }

    }

    public int registerCustomFilter(com.rd.xpk.editor.modal.iff var1) {
        if (registerCustomFilterGlobal(var1) != -1) {
            com.rd.xpk.dooo.dooo.doo var2 = (com.rd.xpk.dooo.dooo.doo) var1;
            int var3 = EnhanceVideoEditor.this.native_customFilter(0, var2.This());
            return var3 >= 0 ? var1.getId() : var3;
        } else {
            return -1;
        }
    }

    public boolean setAudioNsLevel(int var1) {
        EnhanceVideoEditor.this.there = var1;
        return EnhanceVideoEditor.this.native_setAudioNsLevel(var1) >= 0;
    }

    public int getAudioNsLevel() {
        return EnhanceVideoEditor.this.there;
    }

    public static int getMediaInfo(String var0, com.rd.xpk.editor.modal.tryy var1, com.rd.xpk.editor.modal.doo var2) {
        return getMediaInfo(var0, var1, var2, false);
    }

    public static int getMediaInfo(String var0, com.rd.xpk.editor.modal.tryy var1, com.rd.xpk.editor.modal.doo var2, boolean var3) {
        return getMediaInfo(var0, var1, var2, (String[]) null, var3);
    }

    public static int getMediaInfo(String var0, com.rd.xpk.editor.modal.tryy var1, com.rd.xpk.editor.modal.doo var2, String[] var3, boolean var4) {
        try {
            int var5 = -1;
            if (!var4) {
                var5 = This(var0, var1);
            }

            if (var5 == -1) {
                if (var1 == null) {
                    var1 = new com.rd.xpk.editor.modal.tryy();
                }

                if (var2 == null) {
                    var2 = new com.rd.xpk.editor.modal.doo();
                }

                var2.setInvalidConfig();
                var5 = native_getMediaInfo(var0, var1.getConfiguration(), var2.getConfiguration(), var3);
                var1.setHasAudio(var2.isValid());
            }

            if (null != var1) {
                var1.calcMaxInputBufferSize(1200000);
            }

            return var5;
        } catch (Exception var6) {
            return 0;
        }
    }

    private static synchronized int This(String var0, com.rd.xpk.editor.modal.tryy var1) {
        MediaMetadataRetriever var2 = new MediaMetadataRetriever();

        byte var4;
        try {
            var2.setDataSource(var0);
            if (var1 != null) {
                if (VERSION.SDK_INT >= 17) {
                    var1.setVideoRotate(Integer.parseInt(var2.extractMetadata(24)));
                }

                boolean var3 = var1.getVideoRotate() % 180 != 0;
                int var12 = Integer.parseInt(var2.extractMetadata(var3 ? 19 : 18));
                int var5 = Integer.parseInt(var2.extractMetadata(var3 ? 18 : 19));
                var1.setHasAudio("yes".equals(var2.extractMetadata(16)));
                var1.setVideoSize(var12, var5);
            }

            int var11 = Integer.parseInt(var2.extractMetadata(9));
            return var11;
        } catch (Exception var9) {
            var4 = -1;
        } finally {
            var2.release();
            var2 = null;
        }

        return var4;
    }

    public static M createMediaObject(String var0) {
        return createMediaObject((Context) null, var0);
    }

    public static M createMediaObject(Context var0, String var1) {
        return createMediaObject(var0, var1, false);
    }

    public static M createMediaObject(Context var0, String var1, boolean var2) {
        if (TextUtils.isEmpty(var1)) {
            return null;
        } else {
            String var3 = EditorUtils.getMimeType(var1);
            Object var4 = null;
            if (var3.contains("video")) {
                com.rd.xpk.editor.modal.tryy var5 = new com.rd.xpk.editor.modal.tryy();
                int var6 = getMediaInfo(var1, var5, (com.rd.xpk.editor.modal.doo) null);
                if (var2 && var5.hasAudio()) {
                    var4 = new AudioObject(var1, var6);
                } else {
                    var4 = new VideoObject(var1, var6, var5.getVideoWidth(), var5.getVideoHeight(), var5.hasAudio());
                }
            } else if (var3.contains("audio")) {
                int var21 = getMediaInfo(var1, (com.rd.xpk.editor.modal.tryy) null, (com.rd.xpk.editor.modal.doo) null);
                var4 = new AudioObject(var1, var21);
            } else if (var3.contains("image")) {
                Options var22 = new Options();
                var22.inJustDecodeBounds = true;
                InputStream var23 = null;

                try {
                    var23 = This(var0, var1);
                    BitmapFactory.decodeStream(var23, (Rect) null, var22);
                } catch (IOException var19) {
                    var19.printStackTrace();
                } finally {
                    if (null != var23) {
                        try {
                            var23.close();
                        } catch (IOException var17) {
                        }

                        var23 = null;
                    }

                }

                if (var22.outWidth > 0 && var22.outHeight > 0) {
                    ImageObject var7 = new ImageObject(var1, 0, var22.outWidth, var22.outHeight);
                    var4 = var7;
                    if (var3.contains("jpeg")) {
                        try {
                            ExifInterface var8 = new ExifInterface(var1);
                            int var9 = var8.getAttributeInt("Orientation", 0);
                            short var10 = 0;
                            switch (var9) {
                                case 3:
                                    var10 = 180;
                                    break;
                                case 6:
                                    var10 = 90;
                                    break;
                                case 8:
                                    var10 = 270;
                            }

                            var8 = null;
                            var7.setAngle(var10);
                        } catch (IOException var18) {
                        }
                    }
                }
            }

            return (M) var4;
        }
    }

    public static boolean getSnapshot(String var0, Bitmap var1, int var2, boolean var3) {
        return native_getSnapshot(var0, var1, var2, var3) >= 0;
    }

    public static List<M> createDataSources() {
        return new EnhanceVideoEditor.charr();
    }

    public static void sortDataSources(List<M> var0) {
        if (var0.size() > 1 && var0 instanceof EnhanceVideoEditor.charr) {
            Collections.sort(var0, (EnhanceVideoEditor.charr) var0);
        }

    }

    private void This(Message var1) {
        Handler var2 = var1.getTarget();
        switch (var1.what) {
            case 1:
                if (EnhanceVideoEditor.this.is != null) {
                    EnhanceVideoEditor.this.is.onPrepared(EnhanceVideoEditor.this);
                }

                return;
            case 2:
                if (EnhanceVideoEditor.this.method != null) {
                    EnhanceVideoEditor.this.method.onCompletion(EnhanceVideoEditor.this);
                }

                return;
            case 5:
                if (EnhanceVideoEditor.this.Hamlet != null) {
                    EnhanceVideoEditor.this.Hamlet.onVideoSizeChanged(EnhanceVideoEditor.this, var1.arg1, var1.arg2);
                }

                return;
            case 100:
                com.rd.xpk.editor.utils.iff.e("EnhanceVideoEditor", "Error (" + var1.arg1 + "," + var1.arg2 + ")");
                if (EnhanceVideoEditor.this.in != null) {
                    EnhanceVideoEditor.this.in.onError(EnhanceVideoEditor.this, var1.arg1, var1.arg2);
                }

                return;
            case 200:
                if (var1.arg1 >= 101 && var1.arg1 <= 103) {
                    if (var1.arg1 == 102) {
                        if (null != EnhanceVideoEditor.this.V) {
                            EnhanceVideoEditor.this.V.release();
                            EnhanceVideoEditor.this.V = null;
                        } else {
                            EnhanceVideoEditor.this.thing();
                        }
                    }

                    if (EnhanceVideoEditor.this.of != null) {
                        switch (var1.arg1) {
                            case 102:
                                EnhanceVideoEditor.this.of.onSavePost(EnhanceVideoEditor.this, var1.arg2);
                                var2.removeMessages(200);
                                break;
                            case 103:
                                EnhanceVideoEditor.this.of.onSaving(EnhanceVideoEditor.this, EnhanceVideoEditor.this.native_getSavingProgress(), 1000);
                            case 101:
                                if (var1.arg1 == 101) {
                                    EnhanceVideoEditor.this.of.onSaveStart(EnhanceVideoEditor.this);
                                }

                                var2.sendMessageDelayed(var2.obtainMessage(200, 103, 0), 100L);
                        }
                    }

                    return;
                }

                if (EnhanceVideoEditor.this.t != null) {
                    EnhanceVideoEditor.this.t.onInfo(EnhanceVideoEditor.this, var1.arg1, var1.arg2, var1.obj);
                }

                return;
            default:
                com.rd.xpk.editor.utils.iff.e("EnhanceVideoEditor", "Unknown message type " + var1.what);
            case 0:
        }
    }

    public void setOnPreparedListener(EnhanceVideoEditor.intt var1) {
        EnhanceVideoEditor.this.is = var1;
    }

    public void setOnCompletionListener(EnhanceVideoEditor.doo var1) {
        EnhanceVideoEditor.this.method = var1;
    }

    public void setOnErrorListener(EnhanceVideoEditor.iff var1) {
        EnhanceVideoEditor.this.in = var1;
    }

    public void setOnInfoListener(EnhanceVideoEditor.forr var1) {
        EnhanceVideoEditor.this.t = var1;
    }

    public void setOnVideoSizeChangedListener(EnhanceVideoEditor.tryy var1) {
        EnhanceVideoEditor.this.Hamlet = var1;
    }

    private static Object postEventFromNative(Object var0, int var1, int var2, int var3, Object var4) {
        EnhanceVideoEditor var5 = (EnhanceVideoEditor) ((WeakReference) var0).get();
        if (var5 == null) {
            return null;
        } else if (var1 >= 300 && var1 <= 301) {
            try {
                return var1 == 300 ? var5.This(var2, var3, (String) var4) : var5.This((String) var4, var2, var3);
            } catch (Exception var7) {
                return null;
            }
        } else if (400 == var1) {
            return var5.thing((String) var4);
        } else {
            if (var1 >= 500 && var1 < 599) {
                if (var1 == 501) {
                    var5.thing(var2, var3);
                } else if (var1 == 500) {
                    var5.This(var2, var3, var4);
                }
            } else {
                if (var1 == 600) {
                    return var5.This(var2);
                }

                if (var5.thing != null) {
                    Message var6 = var5.thing.obtainMessage(var1, var2, var3, var4);
                    var5.thing.sendMessage(var6);
                }
            }

            return null;
        }
    }

    private void darkness() {
        if (null == EnhanceVideoEditor.this.II) {
            EnhanceVideoEditor.this.II = new Options();
        }

        if (null == EnhanceVideoEditor.this.ii) {
            EnhanceVideoEditor.this.ii = new Rect();
        }

        if (null == EnhanceVideoEditor.this.What) {
            EnhanceVideoEditor.this.What = new Rect();
        }

    }

    private synchronized Rect This(String var1, int var2, int var3) {
        InputStream var4 = null;

        Rect var6;
        try {
            EnhanceVideoEditor.this.darkness();
            var4 = This(EnhanceVideoEditor.this.getContext(), var1);
            EnhanceVideoEditor.this.II.inSampleSize = 0;
            EnhanceVideoEditor.this.II.inJustDecodeBounds = true;
            BitmapFactory.decodeStream(var4, (Rect) null, EnhanceVideoEditor.this.II);
            if (EnhanceVideoEditor.this.II.outWidth > 0 && EnhanceVideoEditor.this.II.outHeight > 0) {
                if (var2 <= 0 || var3 <= 0) {
                    var2 = EnhanceVideoEditor.this.I;
                    var3 = EnhanceVideoEditor.this.acknowledge;
                }

                int var19 = EditorUtils.calculateInSampleSize(EnhanceVideoEditor.this.II, var2, var3);
                var2 = EnhanceVideoEditor.this.II.outWidth / var19;
                var3 = EnhanceVideoEditor.this.II.outHeight / var19;
                EnhanceVideoEditor.this.ii.set(var2, var3, EnhanceVideoEditor.this.II.outWidth, EnhanceVideoEditor.this.II.outHeight);
                var6 = EnhanceVideoEditor.this.ii;
                return var6;
            }

            Object var5 = null;
            return (Rect) var5;
        } catch (Exception var17) {
            com.rd.xpk.editor.utils.iff.e("EnhanceVideoEditor", "loadImageBounds unable to decode stream: " + var17);
            var6 = null;
        } finally {
            if (null != var4) {
                try {
                    var4.close();
                } catch (IOException var16) {
                }
            }

        }

        return var6;
    }

    private static InputStream This(Context var0, String var1) throws IOException, FileNotFoundException {
        Object var2;
        if (var1.startsWith("asset://") && var0 != null) {
            if (var1.startsWith("asset:///")) {
                var1 = var1.replace("asset:///", "");
            } else {
                var1 = var1.replace("asset://", "");
            }

            var2 = var0.getAssets().open(var1);
        } else {
            var2 = new FileInputStream(var1);
        }

        return (InputStream) var2;
    }

    private synchronized Bitmap This(int var1, int var2, String var3) {
        EnhanceVideoEditor.this.I();
        EnhanceVideoEditor.this.darkness();
        if (var1 <= 0 || var2 <= 0) {
            var1 = EnhanceVideoEditor.this.I;
            var2 = EnhanceVideoEditor.this.acknowledge;
        }

        if (EnhanceVideoEditor.this.This(var3, true)) {
            int var4 = EditorUtils.calculateInSampleSize(EnhanceVideoEditor.this.II, var1, var2);
            EnhanceVideoEditor.this.II.inJustDecodeBounds = false;
            EnhanceVideoEditor.this.II.inSampleSize = var4;
            return EnhanceVideoEditor.this.This(var3, false) ? EnhanceVideoEditor.this.Tempest : null;
        } else {
            return null;
        }
    }

    private boolean This(String var1, boolean var2) {
        InputStream var3 = null;

        boolean var5;
        try {
            var3 = This(EnhanceVideoEditor.this.This, var1);
            EnhanceVideoEditor.this.II.inSampleSize = 0;
            EnhanceVideoEditor.this.II.inJustDecodeBounds = var2;
            EnhanceVideoEditor.this.Tempest = BitmapFactory.decodeStream(var3, EnhanceVideoEditor.this.What, EnhanceVideoEditor.this.II);
            boolean var4;
            if (!var2) {
                var4 = EnhanceVideoEditor.this.Tempest != null;
                return var4;
            }

            var4 = true;
            return var4;
        } catch (IOException var16) {
            com.rd.xpk.editor.utils.iff.e("EnhanceVideoEditor", "decodeBitmap while unable to decode stream: " + var16);
            var5 = false;
        } finally {
            if (null != var3) {
                try {
                    var3.close();
                } catch (IOException var15) {
                }

                var3 = null;
            }

        }

        return var5;
    }

    private synchronized void I() {
        if (null != EnhanceVideoEditor.this.Tempest) {
            EnhanceVideoEditor.this.Tempest.recycle();
            EnhanceVideoEditor.this.Tempest = null;
        }

    }

    private synchronized int[] thing(String var1) {
        int var2 = This(var1, EnhanceVideoEditor.this.s);
        if (var2 >= 0) {
            EnhanceVideoEditor.this.s.setDuration(var2);
            EnhanceVideoEditor.this.s.calcMaxInputBufferSize(1200000);
            return EnhanceVideoEditor.this.s.getConfiguration();
        } else {
            return null;
        }
    }

    private void thing(int var1, int var2) {
        EnhanceVideoEditor.this.a = var1;
        EnhanceVideoEditor.this.name = var2;
    }

    private void This(int var1, int var2, Object var3) {
        M var4 = EnhanceVideoEditor.this.getMediaObjectById(var1);
        if (var4 != null && var4 instanceof CustomDrawM) {
            CustomDrawM var5 = (CustomDrawM) var4;
            Canvas var6 = EnhanceVideoEditor.this.thiss.start(EnhanceVideoEditor.this.a, EnhanceVideoEditor.this.name);

            try {
                int var7 = var6.save();
                var6.insertReorderBarrier();
                var6.drawColor(0, Mode.CLEAR);
                var5.onDraw(var6, var2);
                var6.insertInorderBarrier();
                var6.restoreToCount(var7);
            } finally {
                EnhanceVideoEditor.this.thiss.end(var6);
            }
        }

    }

    private M This(int var1) {
        M var2 = EnhanceVideoEditor.this.getMediaObjectById(var1);
        return var2 != null && var2 instanceof ParticleEffect ? var2 : null;
    }

    private void acknowledge() {
        Looper var1;
        if ((var1 = Looper.myLooper()) != null) {
            EnhanceVideoEditor.this.thing = new EnhanceVideoEditor.elsee(EnhanceVideoEditor.this, var1);
        } else if ((var1 = Looper.getMainLooper()) != null) {
            EnhanceVideoEditor.this.thing = new EnhanceVideoEditor.elsee(EnhanceVideoEditor.this, var1);
        } else {
            EnhanceVideoEditor.this.thing = null;
        }

        EnhanceVideoEditor.this.native_setup(new WeakReference(EnhanceVideoEditor.this), EnhanceVideoEditor.this.This.getAssets(), EnhanceVideoEditor.this.thiss);
    }

    public static void initialize(Context var0, String var1, String var2, String var3, String var4) {
        String[] var5 = new String[]{var1, var3, var0.getPackageName() + "-" + var2, EditorUtils.getFormatPackageSizeInfo(var0), var4};
        native_init(EditorUtils.getDebuggable(), EditorUtils.getFileLogPath(), var5, var0.getAssets());
        ExSurfaceTexture.native_init();
        Canvas.nativeInit();
    }

    private static native void native_init(boolean var0, String var1, String[] var2, Object var3);

    private native void native_setup(Object var1, Object var2, Object var3);

    private native void native_finalize();

    private native void native_release();

    private native int native_addDataSource(M var1);

    private native int native_updateDataSource(M var1, M var2, boolean var3);

    private native int native_refresh();

    private native int native_addAudioSource(M var1, boolean var2);

    private native void native_setRenderer(SurfaceRenderer var1);

    private native void native_prepareAsync(int var1, int var2, int var3, int var4, boolean var5);

    private native int native_setAutoRepeat(boolean var1);

    private native int native_prepare(int var1, int var2, int var3, int var4);

    private native void native_reset();

    private native void native_start();

    private native void native_pause();

    private native void native_stop();

    private native void native_seekTo(int var1, int var2);

    private native boolean native_isPlaying();

    private native int native_getCurrentPosition();

    private native int native_getDuration();

    private native int native_save(String var1, String var2, double var3);

    private native int native_cancelSave();

    private native int native_getSavingProgress();

    private native int native_setSaveParam(int[] var1, int[] var2, double var3, int var5);

    private native int native_getSnapshot(int var1, int var2, Bitmap var3);

    private native int native_customFilter(int var1, byte[] var2);

    private native int native_setAudioNsLevel(int var1);

    private static native int native_getMediaInfo(String var0, int[] var1, int[] var2, String[] var3);

    private static native int native_getSnapshot(String var0, Bitmap var1, int var2, boolean var3);

    static {
        com.rd.xpk.editor.utils.doo.loadLibrary();
    }

    public interface tryy {
        void onVideoSizeChanged(EnhanceVideoEditor var1, int var2, int var3);
    }

    public interface forr {
        boolean onInfo(EnhanceVideoEditor var1, int var2, int var3, Object var4);
    }

    public interface iff {
        boolean onError(EnhanceVideoEditor var1, int var2, int var3);
    }

    public interface doo {
        void onCompletion(EnhanceVideoEditor var1);
    }

    public interface intt {
        void onPrepared(EnhanceVideoEditor var1);
    }

    private static class elsee extends Handler {
        private EnhanceVideoEditor This;

        public elsee(EnhanceVideoEditor var1, Looper var2) {
            super(var2);
            this.This = var1;
        }

        public void handleMessage(Message var1) {
            if (this.This != null && this.This.m_lNativeContext != 0L) {
                this.This.This(var1);
            } else {
                com.rd.xpk.editor.utils.iff.w("EnhanceVideoEditor", "EnhanceVideoEditor went away with unhandled events");
            }
        }
    }

    static class charr extends ArrayList<M> implements Comparator<M> {
        private SparseArray<M> This = new SparseArray();

        public charr() {
        }

        M This(int var1) {
            return (M) this.This.get(var1);
        }

        public boolean add(M var1) {
            if (null != var1) {
                if (var1 instanceof VisualM && ((VisualM) var1).getParentGroup() != null) {
                    return false;
                }

                if (this.This.get(var1.getId()) != null) {
                    return false;
                }

                boolean var2 = super.add(var1);
                if (var2) {
                    this.This.append(var1.getId(), var1);
                    if (var1.isDefaultSortWeight()) {
                        var1.setSortWeight(this.size());
                    }

                    return true;
                }
            }

            return false;
        }

        public boolean addAll(Collection<? extends M> var1) {
            ArrayList var2 = new ArrayList();
            Iterator var3 = var1.iterator();

            M var4;
            while (var3.hasNext()) {
                var4 = (M) var3.next();
                if (this.This.get(var4.getId()) == null) {
                    var2.add(var4);
                    this.This.append(var4.getId(), var4);
                }
            }

            for (int var5 = 0; var5 < var2.size(); ++var5) {
                var4 = (M) var2.get(var5);
                if (var4.isDefaultSortWeight()) {
                    var4.setSortWeight(this.size() + var5);
                }
            }

            return super.addAll(var1);
        }

        public boolean addAll(int var1, Collection<? extends M> var2) {
            throw new NoSuchMethodError();
        }

        public void add(int var1, M var2) {
            throw new NoSuchMethodError();
        }

        public boolean remove(M var1) {
            if (var1 != null) {
                super.remove(var1);
                M var2 = (M) this.This.get(var1.getId());
                if (var2 == null) {
                    return false;
                } else {
                    this.This.remove(var1.getId());
                    super.remove(var2);
                    return true;
                }
            } else {
                return false;
            }
        }

        public int compare(M var1, M var2) {
            if (var1 != null && var2 != null) {
                if (var1.getSortWeight() < var2.getSortWeight()) {
                    return -1;
                } else {
                    return var1.getSortWeight() > var2.getSortWeight() ? 1 : 0;
                }
            } else {
                return 0;
            }
        }

        public void resetSortWeight() {
            Iterator var1 = this.iterator();

            while (var1.hasNext()) {
                M var2 = (M) var1.next();
                var2.resetSortWeight();
            }

        }

        public void clear() {
            this.This.clear();
            super.clear();
        }
    }

    public interface neww {
        void onSaveStart(EnhanceVideoEditor var1);

        void onSaving(EnhanceVideoEditor var1, int var2, int var3);

        void onSavePost(EnhanceVideoEditor var1, int var2);
    }

    private static enum gotoo {
        SAVE_MODE_NORMAL,
        SAVE_MODE_FASTJOIN,
        SAVE_MODE_REVERSE,
        SAVE_MODE_FAST_REVERSE,
        SAVE_MODE_GIF,
        SAVE_MODE_WEBP,
        SAVE_MODE_CONVERT;

        private gotoo() {
        }
    }

    public static class bytee {
        public int width;
        public int height;

        public bytee() {
        }

        public bytee(int var1, int var2) {
            this.width = var1;
            this.height = var2;
        }

        public boolean equals(Object var1) {
            if (!(var1 instanceof EnhanceVideoEditor.bytee)) {
                return false;
            } else {
                EnhanceVideoEditor.bytee var2 = (EnhanceVideoEditor.bytee) var1;
                return this.width == var2.width && this.height == var2.height;
            }
        }

        public int hashCode() {
            return this.width * 32713 + this.height;
        }
    }

    private static class casee {
        public int mediaCount;
        public float outAspectRatio;
        public boolean sameAspectRatio;

        private casee() {
            this.mediaCount = 0;
            this.outAspectRatio = 0.0F;
            this.sameAspectRatio = false;
        }
    }
}

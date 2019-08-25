package com.rd.xpk.editor.modal;

import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Parcel;

import com.rd.xpk.editor.EnhanceVideoEditor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

public abstract class VisualM extends M implements com.rd.xpk.editor.modal.forr, com.rd.xpk.editor.modal.intt {
    public static final int FILTER_TYPE_NORMAL = 0;
    public static final int FILTER_TYPE_GRAY = 1;
    public static final int FILTER_TYPE_SEPIA = 2;
    public static final int FILTER_TYPE_COLD = 3;
    public static final int FILTER_TYPE_WARM = 4;
    public static final int CUSTOM_ACV_FILTER_ID_START = 256;
    public static final int FILTER_TYPE_CUSTOM_START = 512;
    protected static final int FILTER_ID_EXTRA_BASE = 65536;
    public static final int FILTER_TYPE_LOOKUP = 65537;
    public static final int FILTER_TYPE_DARK = 65547;
    public static final int FILTER_TYPE_GAUSSIAN_BLUR = 65548;
    public static final int FILTER_TYPE_BEAUTIFY = 65549;
    protected static final int FILTER_TYPE_SKIN_BEAUTIFY = 65550;
    public static final int FILTER_TYPE_COLOR_SEPARATION = 65551;
    public static final int FILTER_TYPE_SPOT_LIGHTS = 65552;
    public static final int FILTER_TYPE_VIGNETTE = 65553;
    public static final int FILTER_TYPE_PIXELATION = 65554;
    public static final int FILTER_TYPE_ECHO = 65557;
    public static final int FILTER_TYPE_DEWATERMARK = 65558;
    public static final int FILTER_TYPE_PENCIL_SKETCH = 65559;
    protected static final int EP_INDEX_LAYOUT_MODE = 1;
    protected static final int EP_INDEX_GRAY_COLOR_RANGE = 2;
    protected static final int EP_INDEX_GRAY_CLIP = 3;
    protected static final int EP_INDEX_BACKGROUND_FILTER_CONFIG = 4;
    protected static final int EP_INDEX_BLEND_PARAMETERS = 5;
    protected static final int EP_INDEX_MAX = 5;
    protected static final long EP_FLAG_FILTER_DISABLE = 1L;
    protected static final long EP_FLAG_AUDIO_MUTE = 4L;
    protected static final long EP_FLAG_REPEAT = 8L;
    protected static final long EP_FLAG_FORCE_SW = 16L;
    protected static final long EP_FLAG_PRELOADING = 32L;
    protected static final long EP_FLAG_VISIBILITY = 64L;
    protected static final long EP_FLAG_BLEND_ONE_MODE = 128L;
    protected static final long EP_FLAG_BACKGROUND_VISIABLE = 256L;
    public static final long EP_FLAG_BLEND_ENABLED = 512L;
    protected static final long EP_FLAG_MERGE_MEDIA_LOAD = 1024L;
    protected static final int EP_FLAG_SHIFT_VISUALM = 10;
    private int This = 1;
    private boolean thing = true;
    private MGroup of;
    private List<Integer> darkness = new ArrayList();

    public VisualM() {
        this.setMediaFilePath((String) null);
        this.setVisibility(true);
        this.setLayoutMode(this.getLayoutMode());
        this.setShowAngle(0, 0);
        this.setFilterDisable(false);
        this.setExternalProperty(2, 0L);
        this.setExternalProperty(3, 0L);
        this.setExternalProperty(4, 0L);
        this.setExternalProperty(5, 0L);
        this.setBackgroundVisiable(true);
        this.setBackgroundFilterType(65547, 0.45F);
    }

    public VisualM(M var1) {
        super(var1);
        this.setLayoutMode(this.getLayoutMode());
    }

    void This(T var1) {
        this.native_setData(11, var1.getId());
    }

    int This() {
        return this.native_getInteger(11);
    }

    void thing(T var1) {
        this.native_setData(12, var1.getId());
    }

    int thing() {
        return this.native_getInteger(12);
    }

    public void setAnimationType(com.rd.xpk.editor.modal.M.iff var1) {
        this.setAnimationType(var1, com.rd.xpk.editor.modal.M.doo.LINER);
    }

    public void setAnimationType(com.rd.xpk.editor.modal.M.iff var1, com.rd.xpk.editor.modal.M.doo var2) {
        long var3 = (long) var2.ordinal() << 32 | (long) var1.ordinal();
        this.native_setData(13, var3);
    }

    public com.rd.xpk.editor.modal.M.iff getAnimationType() {
        return com.rd.xpk.editor.modal.M.iff.valueOf(this.native_getInteger(13) & '\uffff');
    }

    public com.rd.xpk.editor.modal.M.doo getAnimationInterpolation() {
        long var1 = this.native_getLong(13);
        return com.rd.xpk.editor.modal.M.doo.valueOf((int) (var1 >> 32));
    }

    public int getIntrinsicWidth() {
        return super.getWidth();
    }

    public int getWidth() {
        return this.getAngle() % 180 == 0 ? this.getIntrinsicWidth() : this.getIntrinsicHeight();
    }

    public int getIntrinsicHeight() {
        return super.getHeight();
    }

    public int getHeight() {
        return this.getAngle() % 180 == 0 ? this.getIntrinsicHeight() : this.getIntrinsicWidth();
    }

    public int getAngle() {
        return this.native_getInteger(20);
    }

    public void setAngle(int var1) {
        var1 = var1 / 90 * 90;
        long var2 = this.native_getLong(20);
        var2 &= -4294967296L;
        var2 |= (long) var1;
        this.native_setData(20, var2);
    }

    public VisualM setVisibility(boolean var1) {
        if (var1) {
            this.appendFlag(64L);
        } else {
            this.removeFlag(64L);
        }

        return this;
    }

    public boolean isVisibility() {
        return this.existsFlag(64L);
    }

    public void setBlendOneMode(boolean var1) {
        if (var1) {
            this.appendFlag(128L);
        } else {
            this.removeFlag(128L);
        }

    }

    public void setBlendEnabled(boolean var1) {
        if (var1) {
            this.appendFlag(512L);
        } else {
            this.removeFlag(512L);
        }

    }

    public boolean isBlendEnabled() {
        return this.existsFlag(512L);
    }

    public void setShowRectangle(Rect var1, Rect var2) {
        super.setShowRectangle(var1, var2);
    }

    /**
     * @deprecated
     */
    @Deprecated
    public void setShowRectangle(Rect var1, Rect var2, int var3, int var4) {
        this.setShowRectangle(var1, var2);
    }

    public Rect getShowRectangleStart() {
        return this.longToRect(this.native_getLong(14));
    }

    public Rect getShowRectangleEnd() {
        return this.longToRect(this.native_getLong(15));
    }

    public void setShowRectangle(RectF var1, RectF var2) {
        super.setShowRectangle(var1, var2);
    }

    /**
     * @deprecated
     */
    @Deprecated
    public void setShowRectangle(RectF var1, RectF var2, int var3, int var4) {
        this.setShowRectangle(var1, var2);
    }

    public void setShowQuad2(com.rd.xpk.editor.modal.neww var1) {
        this.removeShowQuad2List();
        this.addShowQuad2AndTime(var1, -1, 0);
    }

    public void addShowQuad2AndTime(com.rd.xpk.editor.modal.neww var1, int var2) {
        this.addShowQuad2AndTime(var1, var2, 0);
    }

    public void addShowQuad2AndTime(com.rd.xpk.editor.modal.neww var1, int var2, int var3) {
        if (null != var1) {
            this.native_setArrayData(5, -1, var1.getTopLeftRange());
            this.native_setArrayData(5, -1, var1.getTopRightRange());
            this.native_setArrayData(5, -1, var1.getButtomLeftRange());
            this.native_setArrayData(5, -1, var1.getButtomRightRange());
        } else {
            this.native_setArrayData(5, -1, 0L);
            this.native_setArrayData(5, -1, 0L);
            this.native_setArrayData(5, -1, 0L);
            this.native_setArrayData(5, -1, 0L);
        }

        if (var2 >= 0) {
            long var4 = (long) var3 << 32 | (long) var2;
            this.native_setArrayData(6, -1, var4);
        }

    }

    public boolean removeShowQuad2List() {
        boolean var1 = this.native_removeArrayData(5) >= 0;
        boolean var2 = this.native_removeArrayData(6) >= 0;
        return var1 && var2;
    }

    public void setShowAngle(int var1) {
        this.setShowAngle(var1, new PointF(0.5F, 0.5F));
    }

    public void setShowAngle(int var1, PointF var2) {
        this.setShowAngle(var1, var1, var2);
    }

    public void setShowAngle(int var1, int var2) {
        this.setShowAngle(var1, var2, new PointF(0.5F, 0.5F));
    }

    public void setShowAngle(int var1, int var2, PointF var3) {
        long var4 = 327685000L;
        if (var3.x >= 0.0F && var3.x <= 1.0F && var3.y >= 0.0F && var3.y <= 1.0F) {
            var4 = (long) (var3.x * 10000.0F) << 16 | (long) (var3.y * 10000.0F);
        } else if (var3.x <= 4999.0F && var3.y <= 4999.0F && var3.x >= 0.0F && var3.y >= 0.0F) {
            var4 = (long) var3.x << 16 | (long) var3.y;
        }

        if (var1 < 0) {
            var1 += 65535;
        }

        if (var2 < 0) {
            var2 += 65535;
        }

        long var6 = var4 << 32 | (long) (var1 << 16) | (long) var2;
        this.native_setData(22, var6);
    }

    public int getShowAngleStart() {
        long var1 = this.native_getLong(22);
        int var3 = (int) (var1 >> 16 & 65535L);
        if (var3 > 32767) {
            var3 -= 65535;
        }

        return var3;
    }

    public int getShowAngleEnd() {
        long var1 = this.native_getLong(22);
        int var3 = (int) (var1 & 65535L);
        if (var3 > 32767) {
            var3 -= 65535;
        }

        return var3;
    }

    public PointF getShowAnchorPoint() {
        long var1 = this.native_getLong(22);
        var1 >>= 32;
        PointF var3 = new PointF((float) (var1 >> 16 & 65535L), (float) (var1 & 65535L));
        if (var3.x >= 5000.0F || var3.y >= 5000.0F) {
            var3.x /= 10000.0F;
            var3.y /= 10000.0F;
        }

        return var3;
    }

    public void setClipRectangle(Rect var1, Rect var2) {
        this.native_setData(16, var1 != null ? this.rectToLong(var1) : 0L);
        if (this.getAnimationType().ordinal() > com.rd.xpk.editor.modal.M.iff.MO_ANIMATION_TYPE_STATIC.ordinal() && var1 != null && !var1.isEmpty() && (var2 == null || var2.isEmpty())) {
            var2 = new Rect(var1);
        }

        this.native_setData(17, var2 != null ? this.rectToLong(var2) : 0L);
    }

    public Rect getClipRectangleStart() {
        return this.longToRect(this.native_getLong(16));
    }

    public Rect getClipRectangeEnd() {
        return this.longToRect(this.native_getLong(17));
    }

    public float getDisAspectRatio(float var1) {
        Rect var2 = this.getShowRectangleStart();
        return this.getLayoutMode() == 0 && !var2.isEmpty() ? (float) var2.width() / (float) var2.height() : this.getClipAspectRatio();
    }

    public float getClipAspectRatio() {
        Rect var1 = this.getValidClipRectangleStart();
        return var1.isEmpty() ? (float) this.getWidth() / (float) this.getHeight() : (float) var1.width() / (float) var1.height();
    }

    protected Rect getValidClipRectangleStart() {
        return this.getClipRectangleStart();
    }

    public int getLayoutMode() {
        return this.This;
    }

    public void setLayoutMode(int var1) {
        this.This = var1;
        this.setExternalProperty(1, (long) var1);
    }

    public void setAPNGMediaFilePath(String var1) {
        this.setMediaSourcePath(1, 0L, var1);
    }

    public void setGrayMediaFilePath(String var1, int var2, int var3, Rect var4) {
        this.setMediaSourcePath(1, 0L, var1);
        long var5 = 4294967296L | (long) (var2 << 8 & '\uff00') | (long) (var3 & 255);
        this.setExternalProperty(2, var5);
        this.setExternalProperty(3, this.rectToLong(var4));
    }

    protected String getGrayOrAPNGMediaFilePath() {
        return this.getMediaSourcePath(1);
    }

    protected void readFromParcel(Parcel var1) {
        super.readFromParcel(var1);
        this.setLayoutMode(var1.readInt());
    }

    public void writeToParcel(Parcel var1, int var2) {
        super.writeToParcel(var1, var2);
        var1.writeInt(this.This);
    }

    public void applyOutputRectangle(int var1, int var2, EnhanceVideoEditor var3) {
        this.addFilterTypeFinished();
        this.native_setArrayData(2, 0, this.of == null ? 0L : this.of.m_lNativeHandle);
    }

    public void setFilterDisable(boolean var1) {
        if (var1) {
            this.appendFlag(1L);
        } else {
            this.removeFlag(1L);
        }

    }

    public boolean isFitlerDisabled() {
        return this.existsFlag(1L);
    }

    protected int getFilterType() {
        long var1 = this.native_getLong(4);
        return (int) (var1 & 4294967295L);
    }

    public void setFilterType(int var1) {
        this.setFilterType(var1, (VisualM.doo) null);
    }

    public void setFilterType(int var1, VisualM.doo var2) {
        this.addFilterType(var1, var2, true);
        this.addFilterTypeFinished();
    }

    private int This(int var1, VisualM.doo var2, boolean var3) {
        com.rd.xpk.dooo.dooo.iff var4 = com.rd.xpk.dooo.dooo.iff.This();

        int var9;
        try {
            if (var3) {
                this.native_setData(201, (byte[]) null);
            } else {
                byte[] var5 = this.native_getByteArray(201);
                if (var5 != null && var5.length > 0) {
                    var4.This(var5, 0, var5.length);
                }
            }

            var9 = this.This(var1, var2, var4, var3, false);
        } finally {
            this.native_setData(201, var4.of());
            var4.thing();
        }

        return var9;
    }

    private int This(int var1, VisualM.doo var2, com.rd.xpk.dooo.dooo.iff var3, boolean var4, boolean var5) {
        int var6;
        label48:
        {
            var6 = var1;
            if (var4) {
                this.darkness.clear();
                if (!this.thing || var1 < 512) {
                    break label48;
                }

                VisualM.doo var7 = null;
                if (var2 != null) {
                    var7 = var2.of();
                    var7.thing();
                }

                this.This(0, var7, var3, true, var1 > 512);
                var6 = 0;
            }

            if (var1 < 0) {
                var1 = 0;
            }

            var3.This(var1);
            this.darkness.add(var1);
        }

        if (null == var2) {
            var2 = new VisualM.doo();
        }

        if (var1 > 512) {
            var2.This();
        }

        var2.writeToParcel(var3);
        if (var1 < 512 && !var5 && var2.This("default") > 0.0F) {
            this.This(65555, var2, var3, false, true);
            var2.remove("default");
        }

        return var6;
    }

    public void addFilterType(int var1) {
        this.addFilterType(var1, (VisualM.doo) null, false);
    }

    public void addFilterType(int var1, boolean var2) {
        this.addFilterType(var1, (VisualM.doo) null, var2);
    }

    public void addFilterType(int var1, VisualM.doo var2) {
        this.addFilterType(var1, var2, false);
    }

    public void addFilterType(int var1, VisualM.doo var2, boolean var3) {
        if (this.isFitlerDisabled()) {
            var1 = 0;
        }

        var1 = this.This(var1, var2, var3);
        if (var3) {
            this.darkness.add(0, var1);
        }

    }

    public void addFilterTypeFinished() {
        if (this.native_getArrayDataSize(5) > 0) {
            boolean var1 = this.native_getByteArray(201) == null;
            if (var1 || this.darkness.size() > 0 && (Integer) this.darkness.get(this.darkness.size() - 1) != 65556) {
                this.addFilterType(65556, (VisualM.doo) null, this.darkness.size() == 0);
            }
        }

        long var3 = this.native_getLong(4);
        var3 &= -4294967296L;
        var3 |= this.darkness.size() > 0 ? (long) (Integer) this.darkness.get(0) : 0L;
        this.native_setData(4, var3);
    }

    public void setBackgroundVisiable(boolean var1) {
        if (var1) {
            this.appendFlag(256L);
        } else {
            this.removeFlag(256L);
        }

    }

    public boolean setBackgroundFilterType(int var1, float var2) {
        if (this.existsFlag(256L) && (var1 == 65547 || var1 == 65548)) {
            long var3 = 0L;
            if (Float.isNaN(var2)) {
                var2 = 0.45F;
            }

            var3 = (long) (var2 * 100.0F) << 32 | (long) var1;
            this.setExternalProperty(4, var3);
            long var5 = this.native_getLong(4);
            var5 &= -4294967296L;
            var5 |= (long) this.getFilterType();
            this.native_setData(4, var5);
            return true;
        } else {
            return false;
        }
    }

    public boolean isNeedAppendNormalFilter() {
        return this.thing;
    }

    public VisualM setNeedAppendNormalFilter(boolean var1) {
        this.thing = var1;
        return this;
    }

    protected VisualM setParentGroup(MGroup var1) {
        this.of = var1;
        this.native_setArrayData(2, 0, this.of == null ? 0L : this.of.m_lNativeHandle);
        return this;
    }

    public MGroup getParentGroup() {
        return this.of;
    }

    public void recycle() {
        if (this.of != null) {
            this.of.removeChild(this);
        }

        super.recycle();
    }

    private static class bytee extends VisualM.forr<Point> {
        bytee(Point var1, Point var2, com.rd.xpk.editor.modal.M.doo var3) {
            super(var1, var2, var3);
        }
    }

    private static class tryy extends VisualM.forr<PointF> {
        tryy(PointF var1, PointF var2, com.rd.xpk.editor.modal.M.doo var3) {
            super(var1, var2, var3);
        }
    }

    private static class casee extends VisualM.forr<RectF> {
        casee(RectF var1, RectF var2, com.rd.xpk.editor.modal.M.doo var3) {
            super(var1, var2, var3);
        }
    }

    private static class iff extends VisualM.forr<Rect> {
        iff(Rect var1, Rect var2, com.rd.xpk.editor.modal.M.doo var3) {
            super(var1, var2, var3);
        }
    }

    private static class intt extends VisualM.forr<Integer> {
        intt(int var1, int var2, com.rd.xpk.editor.modal.M.doo var3) {
            super(var1, var2, var3);
        }
    }

    private static class neww extends VisualM.forr<Float> {
        neww(float var1, float var2, com.rd.xpk.editor.modal.M.doo var3) {
            super(var1, var2, var3);
        }
    }

    private static class forr<T> {
        private T This;
        private T thing;
        private com.rd.xpk.editor.modal.M.doo of;

        forr(T var1, T var2, com.rd.xpk.editor.modal.M.doo var3) {
            this.of = var3;
            this.This = var1;
            this.thing = var2;
        }

        public void writeToParcel(com.rd.xpk.dooo.dooo.iff var1) {
            var1.This(this.This);
            var1.This(this.thing);
            var1.This(this.of != null ? this.of.ordinal() : 0);
        }

        public T getValue() {
            return this.This;
        }
    }

    public static final class doo {
        public static final float DEFAULT_SHARPEN_VALUE = 0.0F;
        public static final float DEFAULT_BRIGHTNESS_VALUE = 0.0F;
        public static final float DEFAULT_CONTRAST_VALUE = 1.0F;
        public static final float DEFAULT_EXPOSURE_VALUE = 0.0F;
        public static final float DEFAULT_SATURATION_VALUE = 1.0F;
        public static final float DEFAULT_WHITEBLANCE_VALUE = 0.0F;
        private HashMap<String, VisualM.forr> This;
        private HashMap<String, String> thing;
        public static final String KEY_BRIGHTNESS = "brightness";
        public static final String KEY_CONTRAST = "contrast";
        public static final String KEY_EXPOSURE = "exposure";
        public static final String KEY_SATURATION = "saturation";
        public static final String KEY_WHITEBLANCE = "whiteblance";
        public static final String KEY_FEATHER_X = "feather";
        public static final String KEY_DEFAULT_OR_SHARPEN = "default";
        public static final String KEY_PATH_ACV = "acvfitlerpath";
        public static final String KEY_PATH_LOOKUP = "lookupfilterpath";
        public static final String KEY_PATH_RESOURCE = "path_resource";
        public static final String KEY_STRING_SHADER = "stringshader";
        public static final String KEY_PENCIL_HATCHINGSIZE = "hatchingSize";
        public static final String KEY_PENCIL_LINESIZE = "lineSize";
        public static final String KEY_PENCIL_TYPE = "pencilType";
        public static final String KEY_PENCIL_CHROMA = "chroma";
        private int of;
        private int darkness;

        public doo() {
            this(-1.0F);
        }

        public doo(float var1) {
            this(var1, var1, com.rd.xpk.editor.modal.M.doo.LINER);
        }

        public doo(Rect var1) {
            this.This = new HashMap();
            this.thing = new HashMap();
            this.put("default", var1);
        }

        public doo(RectF var1) {
            this.This = new HashMap();
            this.thing = new HashMap();
            this.put("default", var1);
        }

        public doo(Point var1) {
            this.This = new HashMap();
            this.thing = new HashMap();
            this.put("default", var1);
        }

        public doo(PointF var1) {
            this.This = new HashMap();
            this.thing = new HashMap();
            this.put("default", var1);
        }

        public doo(float var1, float var2, com.rd.xpk.editor.modal.M.doo var3) {
            this.This = new HashMap();
            this.thing = new HashMap();
            if (var1 >= 0.0F) {
                this.setDefaultValue(var1, var2, var3);
            }

        }

        public doo(VisualM.doo var1) {
            this();
            this.This.putAll(var1.This);
            this.thing.putAll(var1.thing);
        }

        public VisualM.doo reset() {
            this.This.clear();
            this.thing.clear();
            this.of = 0;
            this.darkness = 0;
            return this;
        }

        public VisualM.doo setTimelineRange(int var1, int var2) {
            this.of = var1;
            this.darkness = var2;
            return this;
        }

        void This() {
            HashMap var1 = new HashMap();
            Iterator var2 = this.This.keySet().iterator();

            while (var2.hasNext()) {
                String var3 = (String) var2.next();
                if (!var3.equals("brightness") && !var3.equals("contrast") && !var3.equals("exposure") && !var3.equals("saturation") && !var3.equals("whiteblance") && !var3.equals("feather")) {
                    var1.put(var3, this.This.get(var3));
                }
            }

            this.This = var1;
        }

        void thing() {
            HashMap var1 = new HashMap();
            Iterator var2 = this.This.keySet().iterator();

            while (true) {
                String var3;
                do {
                    if (!var2.hasNext()) {
                        this.This = var1;
                        this.thing.clear();
                        return;
                    }

                    var3 = (String) var2.next();
                } while (!var3.equals("brightness") && !var3.equals("contrast") && !var3.equals("exposure") && !var3.equals("saturation") && !var3.equals("whiteblance") && !var3.equals("feather"));

                var1.put(var3, this.This.get(var3));
            }
        }

        public VisualM.doo setDefaultValue(float var1) {
            return this.setDefaultValue(var1, var1, com.rd.xpk.editor.modal.M.doo.LINER);
        }

        public VisualM.doo setDefaultValue(float var1, float var2, com.rd.xpk.editor.modal.M.doo var3) {
            return this.put("default", var1, var2, var3);
        }

        public VisualM.doo put(String var1, float var2) {
            return this.put(var1, var2, var2, com.rd.xpk.editor.modal.M.doo.LINER);
        }

        public VisualM.doo put(String var1, float var2, float var3) {
            return this.put(var1, var2, var3, com.rd.xpk.editor.modal.M.doo.LINER);
        }

        public VisualM.doo put(String var1, float var2, float var3, com.rd.xpk.editor.modal.M.doo var4) {
            if (!Float.isNaN(var2)) {
                if (Float.isNaN(var3)) {
                    var3 = var2;
                }

                this.This.put(var1, new VisualM.neww(var2, var3, var4));
            }

            return this;
        }

        public VisualM.doo put(String var1, int var2) {
            return this.put(var1, var2, var2, com.rd.xpk.editor.modal.M.doo.LINER);
        }

        public VisualM.doo put(String var1, int var2, int var3) {
            return this.put(var1, var2, var3, com.rd.xpk.editor.modal.M.doo.LINER);
        }

        public VisualM.doo put(String var1, int var2, int var3, com.rd.xpk.editor.modal.M.doo var4) {
            this.This.put(var1, new VisualM.intt(var2, var3, var4));
            return this;
        }

        public VisualM.doo put(String var1, Rect var2) {
            return this.put(var1, (Rect) var2, (Rect) null, com.rd.xpk.editor.modal.M.doo.LINER);
        }

        public VisualM.doo put(String var1, Rect var2, Rect var3) {
            return this.put(var1, var2, var3, com.rd.xpk.editor.modal.M.doo.LINER);
        }

        public VisualM.doo put(String var1, Rect var2, Rect var3, com.rd.xpk.editor.modal.M.doo var4) {
            this.This.put(var1, new VisualM.iff(var2, var3, var4));
            return this;
        }

        public VisualM.doo put(String var1, RectF var2) {
            return this.put(var1, (RectF) var2, (RectF) null, com.rd.xpk.editor.modal.M.doo.LINER);
        }

        public VisualM.doo put(String var1, RectF var2, RectF var3) {
            return this.put(var1, var2, var3, com.rd.xpk.editor.modal.M.doo.LINER);
        }

        public VisualM.doo put(String var1, RectF var2, RectF var3, com.rd.xpk.editor.modal.M.doo var4) {
            this.This.put(var1, new VisualM.casee(var2, var3, var4));
            return this;
        }

        public VisualM.doo put(String var1, Point var2) {
            return this.put(var1, (Point) var2, (Point) null, com.rd.xpk.editor.modal.M.doo.LINER);
        }

        public VisualM.doo put(String var1, Point var2, Point var3) {
            return this.put(var1, var2, var3, com.rd.xpk.editor.modal.M.doo.LINER);
        }

        public VisualM.doo put(String var1, Point var2, Point var3, com.rd.xpk.editor.modal.M.doo var4) {
            this.This.put(var1, new VisualM.bytee(var2, var3, var4));
            return this;
        }

        public VisualM.doo put(String var1, PointF var2) {
            return this.put(var1, (PointF) var2, (PointF) null, com.rd.xpk.editor.modal.M.doo.LINER);
        }

        public VisualM.doo put(String var1, PointF var2, PointF var3) {
            return this.put(var1, var2, var3, com.rd.xpk.editor.modal.M.doo.LINER);
        }

        public VisualM.doo put(String var1, PointF var2, PointF var3, com.rd.xpk.editor.modal.M.doo var4) {
            this.This.put(var1, new VisualM.tryy(var2, var3, var4));
            return this;
        }

        public VisualM.doo put(String var1, String var2) {
            this.thing.put(var1, var2);
            return this;
        }

        public VisualM.doo remove(String var1) {
            this.This.remove(var1);
            this.thing.remove(var1);
            return this;
        }

        private float This(String var1) {
            return this.This.containsKey(var1) && this.This.get(var1) instanceof VisualM.neww ? (Float) ((VisualM.neww) this.This.get(var1)).getValue() : -1.0F / 0.0F;
        }

        private String darkness() {
            if (this.thing.containsKey("acvfitlerpath")) {
                return (String) this.thing.get("acvfitlerpath");
            } else if (this.thing.containsKey("lookupfilterpath")) {
                return (String) this.thing.get("lookupfilterpath");
            } else if (this.thing.containsKey("path_resource")) {
                return (String) this.thing.get("path_resource");
            } else {
                return this.thing.containsKey("stringshader") ? (String) this.thing.get("stringshader") : null;
            }
        }

        public void writeToParcel(com.rd.xpk.dooo.dooo.iff var1) {
            var1.This(this.of);
            var1.This(this.darkness);
            var1.This(this.This.size());
            Iterator var2 = this.This.keySet().iterator();

            while (var2.hasNext()) {
                String var3 = (String) var2.next();
                VisualM.forr var4 = (VisualM.forr) this.This.get(var3);
                if (var4 != null) {
                    var1.This(var3);
                    var4.writeToParcel(var1);
                } else {
                    var1.This((String) null);
                    (new VisualM.neww(0.0F, 0.0F, com.rd.xpk.editor.modal.M.doo.LINER)).writeToParcel(var1);
                }
            }

            var1.This(this.darkness());
        }

        VisualM.doo of() {
            return new VisualM.doo(this);
        }
    }
}

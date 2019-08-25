package com.rd.vecore.models.caption;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import android.text.TextUtils;
import com.rd.lib.utils.FileUtils;
import com.rd.vecore.exception.InvalidArgumentException;
import com.rd.vecore.models.AnimationObject;
import com.rd.vecore.models.VisualFilterConfig;
import com.rd.vecore.models.VisualFilterInterface;
import com.rd.xpk.editor.EnhanceVideoEditor;
import com.rd.xpk.editor.modal.M;
import com.rd.xpk.editor.modal.VisualM;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class CaptionLiteObject implements Parcelable, VisualFilterInterface {
    private CaptionAnimation thing;
    protected String This;
    private int of;
    private int darkness;
    private float I;
    private float acknowledge;
    private RectF mine;
    private float From;
    private float The;
    private List<VisualFilterConfig> Tempest;
    private Object V;
    private Object i;
    private boolean Though;
    private boolean thiss;
    private PointF be;
    private PointF madness;
    private PointF yet;
    private PointF there;
    public static final Creator<CaptionLiteObject> CREATOR = new Creator<CaptionLiteObject>() {
        public CaptionLiteObject createFromParcel(Parcel var1) {
            return new CaptionLiteObject(var1);
        }

        public CaptionLiteObject[] newArray(int var1) {
            return new CaptionLiteObject[var1];
        }
    };
    private List<AnimationObject> is;

    public String toString() {
        return "CaptionLiteObject{mCaptionAnimation=" + CaptionLiteObject.this.thing + ", mPath='" + CaptionLiteObject.this.This + '\'' + ", width=" + CaptionLiteObject.this.of + ", height=" + CaptionLiteObject.this.darkness + ", mStartTimeline=" + CaptionLiteObject.this.I + ", mEndTimeline=" + CaptionLiteObject.this.acknowledge + ", showRectF=" + CaptionLiteObject.this.mine + ", mFadeIn=" + CaptionLiteObject.this.From + ", mFadeOut=" + CaptionLiteObject.this.The + ", mFilterList=" + CaptionLiteObject.this.Tempest + ", mTagObject=" + CaptionLiteObject.this.V + ", mBindInternalObject=" + CaptionLiteObject.this.i + ", mAppliedByMask=" + CaptionLiteObject.this.Though + ", mShowByRectF=" + CaptionLiteObject.this.thiss + ", mLt=" + CaptionLiteObject.this.be + ", mRt=" + CaptionLiteObject.this.madness + ", mLb=" + CaptionLiteObject.this.yet + ", mRb=" + CaptionLiteObject.this.there + ", mAnimationObjectList=" + CaptionLiteObject.this.is + '}';
    }

    public boolean isShowByRectF() {
        return CaptionLiteObject.this.thiss;
    }

    public PointF getLt() {
        return CaptionLiteObject.this.be;
    }

    public PointF getRt() {
        return CaptionLiteObject.this.madness;
    }

    public PointF getLb() {
        return CaptionLiteObject.this.yet;
    }

    public PointF getRb() {
        return CaptionLiteObject.this.there;
    }

    public CaptionLiteObject(String var1, int var2, int var3) {
        CaptionLiteObject.this.From = 0.0F;
        CaptionLiteObject.this.The = 0.0F;
        CaptionLiteObject.this.V = null;
        CaptionLiteObject.this.i = null;
        CaptionLiteObject.this.thiss = true;
        if (!TextUtils.isEmpty(var1) && (var1.startsWith("asset") || (new File(var1)).exists())) {
            CaptionLiteObject.this.This = var1;
            CaptionLiteObject.this.of = var2;
            CaptionLiteObject.this.darkness = var3;
        } else {
            throw new IllegalArgumentException("Invalid subtitle path.");
        }
    }

    public CaptionLiteObject(String var1, int var2, int var3, boolean var4, int var5) throws InvalidArgumentException {
        this(var1, var2, var3);
        CaptionLiteObject.this.Though = var4;
        CaptionLiteObject.this.changeFilter(var5, 0.2F);
    }

    public CaptionLiteObject(Context var1, String var2) {
        CaptionLiteObject.this.From = 0.0F;
        CaptionLiteObject.this.The = 0.0F;
        CaptionLiteObject.this.V = null;
        CaptionLiteObject.this.i = null;
        CaptionLiteObject.this.thiss = true;
        M var3 = EnhanceVideoEditor.createMediaObject(var1, var2);
        if (var3 != null && var3 instanceof VisualM) {
            CaptionLiteObject.this.This = var2;
            CaptionLiteObject.this.of = ((VisualM)var3).getWidth();
            CaptionLiteObject.this.darkness = ((VisualM)var3).getHeight();
            var3.recycle();
        } else {
            throw new IllegalArgumentException("Invalid subtitle.");
        }
    }

    public CaptionLiteObject(CaptionLiteObject var1) {
        CaptionLiteObject.this.From = 0.0F;
        CaptionLiteObject.this.The = 0.0F;
        CaptionLiteObject.this.V = null;
        CaptionLiteObject.this.i = null;
        CaptionLiteObject.this.thiss = true;
        CaptionLiteObject.this.This = var1.getPath();
        CaptionLiteObject.this.of = var1.getWidth();
        CaptionLiteObject.this.darkness = var1.getHeight();
        CaptionLiteObject.this.I = var1.getTimelineStart();
        CaptionLiteObject.this.acknowledge = var1.getTimelineEnd();
        CaptionLiteObject.this.mine = var1.getShowRectF();
        CaptionLiteObject.this.From = var1.getFadeInTime();
        CaptionLiteObject.this.The = var1.getFadeOutTime();
        CaptionLiteObject.this.thing = var1.getCaptionAnimation();
        CaptionLiteObject.this.is = var1.getAnimationList();
        CaptionLiteObject.this.thiss = var1.isShowByRectF();
        if (null != var1.be) {
            CaptionLiteObject.this.be = new PointF(var1.be.x, var1.be.y);
        }

        if (null != var1.madness) {
            CaptionLiteObject.this.madness = new PointF(var1.madness.x, var1.madness.y);
        }

        if (null != var1.yet) {
            CaptionLiteObject.this.yet = new PointF(var1.yet.x, var1.yet.y);
        }

        if (null != var1.there) {
            CaptionLiteObject.this.there = new PointF(var1.there.x, var1.there.y);
        }

        CaptionLiteObject.this.Though = var1.isAppliedByMask();

        try {
            CaptionLiteObject.this.changeFilterList(var1.getFilterList());
        } catch (InvalidArgumentException var3) {
            var3.printStackTrace();
        }

    }

    public int describeContents() {
        return 0;
    }

    public CaptionLiteObject setTimelineRange(float var1, float var2) {
        CaptionLiteObject.this.I = var1;
        CaptionLiteObject.this.acknowledge = var2;
        return CaptionLiteObject.this;
    }

    public CaptionLiteObject setShowRectangle(RectF var1) {
        CaptionLiteObject.this.mine = var1;
        return CaptionLiteObject.this;
    }

    public CaptionLiteObject setShowPointFs(PointF var1, PointF var2, PointF var3, PointF var4) {
        CaptionLiteObject.this.be = var1;
        CaptionLiteObject.this.madness = var2;
        CaptionLiteObject.this.yet = var3;
        CaptionLiteObject.this.there = var4;
        CaptionLiteObject.this.thiss = false;
        return CaptionLiteObject.this;
    }

    public CaptionLiteObject setFadeInOut(float var1, float var2) {
        CaptionLiteObject.this.From = var1;
        CaptionLiteObject.this.The = var2;
        return CaptionLiteObject.this;
    }

    public CaptionLiteObject setCaptionAnimation(CaptionAnimation var1) {
        CaptionLiteObject.this.thing = var1;
        return CaptionLiteObject.this;
    }

    public String getPath() {
        return CaptionLiteObject.this.This;
    }

    public int getWidth() {
        return CaptionLiteObject.this.of;
    }

    public int getHeight() {
        return CaptionLiteObject.this.darkness;
    }

    public float getTimelineStart() {
        return CaptionLiteObject.this.I;
    }

    public float getTimelineEnd() {
        return CaptionLiteObject.this.acknowledge;
    }

    public RectF getShowRectF() {
        return CaptionLiteObject.this.mine;
    }

    public float getFadeInTime() {
        return CaptionLiteObject.this.From;
    }

    public float getFadeOutTime() {
        return CaptionLiteObject.this.The;
    }

    public CaptionAnimation getCaptionAnimation() {
        return CaptionLiteObject.this.thing;
    }

    public boolean isAppliedByMask() {
        return CaptionLiteObject.this.Though;
    }

    public CaptionLiteObject setAppliedByMask(boolean var1) {
        CaptionLiteObject.this.Though = var1;
        return CaptionLiteObject.this;
    }

    public void changeFilterList(List<VisualFilterConfig> var1) throws InvalidArgumentException {
        if (null == CaptionLiteObject.this.Tempest) {
            CaptionLiteObject.this.Tempest = new ArrayList();
        } else {
            CaptionLiteObject.this.Tempest.clear();
        }

        if (null != var1 && var1.size() > 0) {
            CaptionLiteObject.this.Tempest.addAll(var1);
        }

    }

    public void changeFilter(int var1, float... var2) throws InvalidArgumentException {
        if (null == CaptionLiteObject.this.Tempest) {
            CaptionLiteObject.this.Tempest = new ArrayList();
        } else {
            CaptionLiteObject.this.Tempest.clear();
        }

        CaptionLiteObject.this.Tempest.add(new VisualFilterConfig(var1, var2));
    }

    public void changeFilter(VisualFilterConfig var1) throws InvalidArgumentException {
        if (null == CaptionLiteObject.this.Tempest) {
            CaptionLiteObject.this.Tempest = new ArrayList();
        } else {
            CaptionLiteObject.this.Tempest.clear();
        }

        if (null != var1) {
            CaptionLiteObject.this.Tempest.add(var1);
        }

    }

    public List<VisualFilterConfig> getFilterList() {
        return CaptionLiteObject.this.Tempest;
    }

    public void setTag(Object var1) {
        CaptionLiteObject.this.V = var1;
    }

    public Object getTag() {
        return CaptionLiteObject.this.V;
    }

    public void bindInternalObject(Object var1) {
        CaptionLiteObject.this.i = var1;
    }

    public Object getBindInternalObject() {
        return CaptionLiteObject.this.i;
    }

    public List<AnimationObject> getAnimationList() {
        return CaptionLiteObject.this.is;
    }

    public void setAnimationList(List<AnimationObject> var1) {
        CaptionLiteObject.this.is = var1;
    }

    public void writeToParcel(Parcel var1, int var2) {
        var1.writeString("180724SubObj");
        var1.writeInt(1);
        var1.writeString(CaptionLiteObject.this.This);
        var1.writeInt(CaptionLiteObject.this.of);
        var1.writeInt(CaptionLiteObject.this.darkness);
        var1.writeFloat(CaptionLiteObject.this.I);
        var1.writeFloat(CaptionLiteObject.this.acknowledge);
        var1.writeParcelable(CaptionLiteObject.this.mine, var2);
        var1.writeFloat(CaptionLiteObject.this.From);
        var1.writeFloat(CaptionLiteObject.this.The);
        var1.writeParcelable(CaptionLiteObject.this.thing, var2);
        var1.writeTypedList(CaptionLiteObject.this.Tempest);
        var1.writeByte((byte)(CaptionLiteObject.this.Though ? 1 : 0));
        var1.writeByte((byte)(CaptionLiteObject.this.thiss ? 1 : 0));
        var1.writeParcelable(CaptionLiteObject.this.be, var2);
        var1.writeParcelable(CaptionLiteObject.this.madness, var2);
        var1.writeParcelable(CaptionLiteObject.this.yet, var2);
        var1.writeParcelable(CaptionLiteObject.this.there, var2);
        var1.writeTypedList(CaptionLiteObject.this.is);
    }

    protected CaptionLiteObject(Parcel var1) {
        CaptionLiteObject.this.From = 0.0F;
        CaptionLiteObject.this.The = 0.0F;
        CaptionLiteObject.this.V = null;
        CaptionLiteObject.this.i = null;
        CaptionLiteObject.this.thiss = true;
        int var2 = var1.dataPosition();
        String var3 = var1.readString();
        if ("180724SubObj".equals(var3)) {
            int var4 = var1.readInt();
            CaptionLiteObject.this.This = var1.readString();
            CaptionLiteObject.this.of = var1.readInt();
            CaptionLiteObject.this.darkness = var1.readInt();
            CaptionLiteObject.this.I = var1.readFloat();
            CaptionLiteObject.this.acknowledge = var1.readFloat();
            CaptionLiteObject.this.mine = (RectF)var1.readParcelable(RectF.class.getClassLoader());
            CaptionLiteObject.this.From = var1.readFloat();
            CaptionLiteObject.this.The = var1.readFloat();
            CaptionLiteObject.this.thing = (CaptionAnimation)var1.readParcelable(CaptionAnimation.class.getClassLoader());
            CaptionLiteObject.this.Tempest = var1.createTypedArrayList(VisualFilterConfig.CREATOR);
            CaptionLiteObject.this.Though = var1.readByte() != 0;
            CaptionLiteObject.this.thiss = var1.readByte() != 0;
            CaptionLiteObject.this.be = (PointF)var1.readParcelable(PointF.class.getClassLoader());
            CaptionLiteObject.this.madness = (PointF)var1.readParcelable(PointF.class.getClassLoader());
            CaptionLiteObject.this.yet = (PointF)var1.readParcelable(PointF.class.getClassLoader());
            CaptionLiteObject.this.there = (PointF)var1.readParcelable(PointF.class.getClassLoader());
            CaptionLiteObject.this.is = var1.createTypedArrayList(AnimationObject.CREATOR);
        } else {
            var1.setDataPosition(var2);
            CaptionLiteObject.this.This(var1);
        }

    }

    /** @deprecated */
    @Deprecated
    private void This(Parcel var1) {
        CaptionLiteObject.this.This = var1.readString();
        CaptionLiteObject.this.of = var1.readInt();
        CaptionLiteObject.this.darkness = var1.readInt();
        CaptionLiteObject.this.I = var1.readFloat();
        CaptionLiteObject.this.acknowledge = var1.readFloat();
        CaptionLiteObject.this.mine = (RectF)var1.readParcelable(RectF.class.getClassLoader());
        CaptionLiteObject.this.From = var1.readFloat();
        CaptionLiteObject.this.The = var1.readFloat();
        int var2 = var1.readInt();
        int var3 = var1.readInt();
        CaptionLiteObject.this.thing = (CaptionAnimation)var1.readParcelable(CaptionAnimation.class.getClassLoader());
    }

    public CaptionLiteObject moveToDraft(String var1) {
        if (FileUtils.isExist(var1)) {
            if (!CaptionLiteObject.this.getPath().contains(var1)) {
                File var5 = new File(CaptionLiteObject.this.getPath());
                File var3 = new File(var1, var5.getName());
                var5.renameTo(var3);
                CaptionLiteObject var4 = new CaptionLiteObject(CaptionLiteObject.this);
                var4.This = var3.getAbsolutePath();
                return var4;
            } else {
                CaptionLiteObject var2 = new CaptionLiteObject(CaptionLiteObject.this);
                return var2;
            }
        } else {
            return null;
        }
    }
}

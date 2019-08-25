package com.rd.vecore.models;

import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import java.util.ArrayList;
import java.util.List;

public class AnimationObject implements Parcelable {
    private float This;
    private PointF thing;
    private int of;
    private List<VisualFilterConfig> darkness;
    private RectF I = null;
    private Rect acknowledge = null;
    private float mine = 1.0F;
    private AnimationObject.AnimationInterpolation From;
    private PointF The;
    private PointF Tempest;
    private PointF V;
    private PointF i;
    private boolean Though = true;
    private final int thiss = 1;
    public static final Creator<AnimationObject> CREATOR = new Creator<AnimationObject>() {
        public AnimationObject createFromParcel(Parcel var1) {
            return new AnimationObject(var1);
        }

        public AnimationObject[] newArray(int var1) {
            return new AnimationObject[var1];
        }
    };

    public AnimationObject(float var1) {
        AnimationObject.this.This = var1;
    }

    public AnimationObject setAtTime(float var1) {
        AnimationObject.this.This = var1;
        return AnimationObject.this;
    }

    public String toString() {
        return "AnimationObject{atTime=" + AnimationObject.this.This + ", anchorPoint=" + AnimationObject.this.thing + ", rotate=" + AnimationObject.this.of + ", mVisualFilterConfigList=" + AnimationObject.this.darkness + ", mShowRectF=" + AnimationObject.this.I + ", mClipRect=" + AnimationObject.this.acknowledge + ", mAlpha=" + AnimationObject.this.mine + ", mAnimationInterpolation=" + AnimationObject.this.From + ", mLt=" + AnimationObject.this.The + ", mRt=" + AnimationObject.this.Tempest + ", mLb=" + AnimationObject.this.V + ", mRb=" + AnimationObject.this.i + ", mShowByRectF=" + AnimationObject.this.Though + '}';
    }

    public void addVisualFilterConfig(VisualFilterConfig var1) {
        if (null != var1) {
            if (null == AnimationObject.this.darkness) {
                AnimationObject.this.darkness = new ArrayList();
            }

            AnimationObject.this.darkness.add(var1);
        }

    }

    public List<VisualFilterConfig> getVisualFilterConfigList() {
        return AnimationObject.this.darkness;
    }

    public AnimationObject setClipRect(Rect var1) {
        AnimationObject.this.acknowledge = new Rect(var1);
        return AnimationObject.this;
    }

    public boolean clipIsValid() {
        return AnimationObject.this.acknowledge != null && !AnimationObject.this.acknowledge.isEmpty();
    }

    public Rect getClipRect() {
        return AnimationObject.this.acknowledge;
    }

    public float getAlpha() {
        return AnimationObject.this.mine;
    }

    public void setAlpha(float var1) {
        AnimationObject.this.mine = Math.min(1.0F, Math.max(0.0F, var1));
    }

    public AnimationObject.AnimationInterpolation getAnimationInterpolation() {
        return AnimationObject.this.From;
    }

    public AnimationObject setAnimationInterpolation(AnimationObject.AnimationInterpolation var1) {
        AnimationObject.this.From = var1;
        return AnimationObject.this;
    }

    public float getAtTime() {
        return AnimationObject.this.This;
    }

    public PointF getAnchorPoint() {
        return AnimationObject.this.thing;
    }

    public AnimationObject setAnchorPoint(PointF var1) {
        AnimationObject.this.thing = var1;
        return AnimationObject.this;
    }

    public int getRotate() {
        return AnimationObject.this.of;
    }

    public AnimationObject setRotate(int var1) {
        AnimationObject.this.of = var1;
        return AnimationObject.this;
    }

    public RectF getRectPosition() {
        return AnimationObject.this.I;
    }

    public AnimationObject setRectPosition(RectF var1) {
        AnimationObject.this.I = new RectF(var1);
        AnimationObject.this.Though = true;
        return AnimationObject.this;
    }

    public AnimationObject() {
    }

    public AnimationObject setShowPointFs(PointF var1, PointF var2, PointF var3, PointF var4) {
        AnimationObject.this.The = var1;
        AnimationObject.this.Tempest = var2;
        AnimationObject.this.V = var3;
        AnimationObject.this.i = var4;
        AnimationObject.this.Though = false;
        return AnimationObject.this;
    }

    public PointF getLt() {
        return AnimationObject.this.The;
    }

    public PointF getRt() {
        return AnimationObject.this.Tempest;
    }

    public PointF getLb() {
        return AnimationObject.this.V;
    }

    public PointF getRb() {
        return AnimationObject.this.i;
    }

    public boolean isShowByRectF() {
        return AnimationObject.this.Though;
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel var1, int var2) {
        var1.writeString("180724AnimObj");
        var1.writeInt(1);
        var1.writeFloat(AnimationObject.this.This);
        var1.writeParcelable(AnimationObject.this.thing, var2);
        var1.writeInt(AnimationObject.this.of);
        var1.writeParcelable(AnimationObject.this.I, var2);
        var1.writeFloat(AnimationObject.this.mine);
        var1.writeInt(AnimationObject.this.From == null ? -1 : AnimationObject.this.From.ordinal());
        var1.writeParcelable(AnimationObject.this.The, var2);
        var1.writeParcelable(AnimationObject.this.Tempest, var2);
        var1.writeParcelable(AnimationObject.this.V, var2);
        var1.writeParcelable(AnimationObject.this.i, var2);
        var1.writeByte((byte)(AnimationObject.this.Though ? 1 : 0));
        var1.writeTypedList(AnimationObject.this.darkness);
        var1.writeParcelable(AnimationObject.this.acknowledge, var2);
    }

    protected AnimationObject(Parcel var1) {
        int var2 = var1.dataPosition();
        String var3 = var1.readString();
        if ("180724AnimObj".equals(var3)) {
            int var4 = var1.readInt();
            AnimationObject.this.This = var1.readFloat();
            AnimationObject.this.thing = (PointF)var1.readParcelable(PointF.class.getClassLoader());
            AnimationObject.this.of = var1.readInt();
            AnimationObject.this.I = (RectF)var1.readParcelable(RectF.class.getClassLoader());
            AnimationObject.this.mine = var1.readFloat();
            int var5 = var1.readInt();
            AnimationObject.this.From = var5 != -1 && var5 < AnimationObject.AnimationInterpolation.values().length ? AnimationObject.AnimationInterpolation.values()[var5] : null;
            AnimationObject.this.The = (PointF)var1.readParcelable(PointF.class.getClassLoader());
            AnimationObject.this.Tempest = (PointF)var1.readParcelable(PointF.class.getClassLoader());
            AnimationObject.this.V = (PointF)var1.readParcelable(PointF.class.getClassLoader());
            AnimationObject.this.i = (PointF)var1.readParcelable(PointF.class.getClassLoader());
            AnimationObject.this.Though = var1.readByte() != 0;
            AnimationObject.this.darkness = var1.createTypedArrayList(VisualFilterConfig.CREATOR);
            AnimationObject.this.acknowledge = (Rect)var1.readParcelable(Rect.class.getClassLoader());
        } else {
            var1.setDataPosition(var2);
            AnimationObject.this.This(var1);
        }

    }

    /** @deprecated */
    @Deprecated
    private void This(Parcel var1) {
        AnimationObject.this.This = var1.readFloat();
        AnimationObject.this.thing = (PointF)var1.readParcelable(PointF.class.getClassLoader());
        AnimationObject.this.of = var1.readInt();
        AnimationObject.this.I = (RectF)var1.readParcelable(RectF.class.getClassLoader());
        AnimationObject.this.mine = var1.readFloat();
        int var2 = var1.readInt();
        AnimationObject.this.From = var2 == -1 ? null : AnimationObject.AnimationInterpolation.values()[var2];
        AnimationObject.this.The = (PointF)var1.readParcelable(PointF.class.getClassLoader());
        AnimationObject.this.Tempest = (PointF)var1.readParcelable(PointF.class.getClassLoader());
        AnimationObject.this.V = (PointF)var1.readParcelable(PointF.class.getClassLoader());
        AnimationObject.this.i = (PointF)var1.readParcelable(PointF.class.getClassLoader());
        AnimationObject.this.Though = var1.readByte() != 0;
    }

    public static enum AnimationInterpolation {
        LINER,
        ACCELERATE_DECELERATE,
        ACCELERATE,
        DECELERATE,
        CYCLE;

        private AnimationInterpolation() {
        }

        public static AnimationObject.AnimationInterpolation valueOf(int var0) {
            return values()[var0];
        }
    }
}

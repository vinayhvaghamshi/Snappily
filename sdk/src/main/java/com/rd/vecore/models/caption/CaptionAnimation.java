package com.rd.vecore.models.caption;

import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;

public final class CaptionAnimation implements Parcelable {
    private boolean This = true;
    private float thing = 0.0F;
    private float of = 0.0F;
    private CaptionAnimation.CaptionAnimationType darkness;
    private PointF I;
    private PointF acknowledge;
    private float mine;
    private float From;
    private float The;
    private float Tempest;
    public static final Creator<CaptionAnimation> CREATOR = new Creator<CaptionAnimation>() {
        public CaptionAnimation createFromParcel(Parcel var1) {
            return new CaptionAnimation(var1);
        }

        public CaptionAnimation[] newArray(int var1) {
            return new CaptionAnimation[var1];
        }
    };

    public float getFadeIn() {
        return this.thing;
    }

    public float getFadeOut() {
        return this.of;
    }

    public void setMove(PointF var1, float var2, PointF var3, float var4) {
        if (null != var1) {
            this.I = new PointF(var1.x, var1.y);
        }

        this.From = var2;
        if (null != var3) {
            this.acknowledge = new PointF(var3.x, var3.y);
        }

        this.The = var4;
    }

    public void setZoom(float var1, float var2, float var3, float var4) {
        this.mine = Math.min(3.0F, Math.max(0.01F, var1));
        this.Tempest = Math.min(3.0F, Math.max(0.01F, var3));
        this.From = var2;
        this.The = var4;
    }

    public void setFadeInOut(boolean var1, float var2, float var3) {
        this.This = var1;
        this.thing = var2;
        this.of = var3;
    }

    public void setExpand(float var1, float var2) {
        this.From = Math.max(0.0F, var1);
        this.The = Math.max(0.0F, var2);
    }

    public boolean isFade() {
        return this.This;
    }

    public PointF getPushStartPointF() {
        return this.I;
    }

    public PointF getPushEndPointF() {
        return this.acknowledge;
    }

    public CaptionAnimation.CaptionAnimationType getAnimationType() {
        return this.darkness;
    }

    public void setAnimationType(CaptionAnimation.CaptionAnimationType var1) {
        this.darkness = var1;
    }

    public float getZoomIn() {
        return this.mine;
    }

    public float getZoomOut() {
        return this.Tempest;
    }

    public CaptionAnimation(CaptionAnimation.CaptionAnimationType var1) {
        this.darkness = CaptionAnimation.CaptionAnimationType.MO_ANIMATION_TYPE_FADE;
        this.mine = 1.0F;
        this.From = 0.001F;
        this.The = 0.001F;
        this.Tempest = 1.0F;
        this.darkness = var1;
    }

    public float getInDuration() {
        return this.From;
    }

    public float getOutDuration() {
        return this.The;
    }

    public CaptionAnimation(CaptionAnimation var1) {
        this.darkness = CaptionAnimation.CaptionAnimationType.MO_ANIMATION_TYPE_FADE;
        this.mine = 1.0F;
        this.From = 0.001F;
        this.The = 0.001F;
        this.Tempest = 1.0F;
        if (null != var1) {
            this.setFadeInOut(var1.This, var1.thing, var1.of);
            this.darkness = var1.darkness;
            if (null != var1.I) {
                this.I = new PointF(var1.I.x, var1.I.y);
            }

            if (null != var1.acknowledge) {
                this.acknowledge = new PointF(var1.acknowledge.x, var1.acknowledge.y);
            }

            this.From = var1.From;
            this.The = var1.The;
            this.mine = var1.mine;
            this.Tempest = var1.Tempest;
        }

    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel var1, int var2) {
        var1.writeByte((byte)(this.This ? 1 : 0));
        var1.writeFloat(this.thing);
        var1.writeFloat(this.of);
        var1.writeInt(this.darkness == null ? -1 : this.darkness.ordinal());
        var1.writeParcelable(this.I, var2);
        var1.writeParcelable(this.acknowledge, var2);
        var1.writeFloat(this.mine);
        var1.writeFloat(this.From);
        var1.writeFloat(this.The);
        var1.writeFloat(this.Tempest);
    }

    protected CaptionAnimation(Parcel var1) {
        this.darkness = CaptionAnimation.CaptionAnimationType.MO_ANIMATION_TYPE_FADE;
        this.mine = 1.0F;
        this.From = 0.001F;
        this.The = 0.001F;
        this.Tempest = 1.0F;
        this.This = var1.readByte() != 0;
        this.thing = var1.readFloat();
        this.of = var1.readFloat();
        int var2 = var1.readInt();
        this.darkness = var2 == -1 ? null : CaptionAnimation.CaptionAnimationType.values()[var2];
        this.I = (PointF)var1.readParcelable(PointF.class.getClassLoader());
        this.acknowledge = (PointF)var1.readParcelable(PointF.class.getClassLoader());
        this.mine = var1.readFloat();
        this.From = var1.readFloat();
        this.The = var1.readFloat();
        this.Tempest = var1.readFloat();
    }

    public static enum CaptionAnimationType {
        MO_ANIMATION_TYPE_MOVE,
        MO_ANIMATION_TYPE_ZOOM,
        MO_ANIMATION_TYPE_EXPAND,
        MO_ANIMATION_TYPE_FADE;

        private CaptionAnimationType() {
        }
    }
}

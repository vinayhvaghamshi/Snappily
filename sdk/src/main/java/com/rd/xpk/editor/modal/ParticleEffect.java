package com.rd.xpk.editor.modal;

import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable.Creator;

public final class ParticleEffect extends M {
    private Rect This;
    public static final Creator<ParticleEffect> CREATOR = new Creator<ParticleEffect>() {
        public ParticleEffect createFromParcel(Parcel var1) {
            return new ParticleEffect(var1);
        }

        public ParticleEffect[] newArray(int var1) {
            return new ParticleEffect[var1];
        }
    };

    protected ParticleEffect() {
        this.This = new Rect();
    }

    public ParticleEffect(String var1) {
        this();
        this.setMediaFilePath(var1);
    }

    public ParticleEffect setPostion(PointF var1) {
        return this.setPostion(var1.x, var1.y);
    }

    public ParticleEffect setPostion(float var1, float var2) {
        this.This.left = Math.round(var1 * 10000.0F);
        this.This.top = Math.round(var2 * 10000.0F);
        this.This.right = this.This.left + 1;
        this.This.bottom = this.This.top + 1;
        this.setShowRectangle(this.This, (Rect)null);
        return this;
    }

    public ParticleEffect(ParticleEffect var1) {
        super(var1);
        this.This = new Rect();
    }

    protected int getMediaObjectType() {
        this.setId(this.hashCode());
        return 9;
    }

    public ParticleEffect enableEmit(boolean var1) {
        if (var1) {
            this.appendFlag(1L);
        } else {
            this.removeFlag(1L);
        }

        return this;
    }

    public ParticleEffect setTotalParticles(int var1) {
        return this;
    }

    public boolean setTimeRange(int var1, int var2) {
        return false;
    }

    protected void readFromParcel(Parcel var1) {
        super.readFromParcel(var1);
        byte[] var2 = var1.createByteArray();
        this.native_setData(0, var2);
    }

    public void writeToParcel(Parcel var1, int var2) {
        super.writeToParcel(var1, var2);
        byte[] var3 = this.native_getByteArray(0);
        var1.writeByteArray(var3);
    }

    public M clone() {
        return new ParticleEffect(this);
    }

    private ParticleEffect(Parcel var1) {
        this.This = new Rect();
        this.readFromParcel(var1);
    }
}

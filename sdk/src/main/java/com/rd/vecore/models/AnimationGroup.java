package com.rd.vecore.models;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class AnimationGroup implements Parcelable {
    private float This = 0.0F;
    private float thing = 0.0F;
    private float of = 0.0F;
    private float darkness = 0.0F;
    private List<AnimationObject> I;
    private boolean acknowledge = false;
    public static final Creator<AnimationGroup> CREATOR = new Creator<AnimationGroup>() {
        public AnimationGroup createFromParcel(Parcel var1) {
            return new AnimationGroup(var1);
        }

        public AnimationGroup[] newArray(int var1) {
            return new AnimationGroup[var1];
        }
    };

    public float getTrimStart() {
        return this.of;
    }

    public float getTrimEnd() {
        return this.darkness;
    }

    public boolean isAudioMute() {
        return this.acknowledge;
    }

    public void setAudioMute(boolean var1) {
        this.acknowledge = var1;
    }

    public String toString() {
        return "AnimationGroup{lineFrom=" + this.This + ", lineTo=" + this.thing + ", trimStart=" + this.of + ", trimEnd=" + this.darkness + ", mAudioMute=" + this.acknowledge + '}';
    }

    public AnimationGroup clone() {
        ArrayList var1 = new ArrayList();
        if (this.isValid()) {
            var1.addAll(this.I);
        }

        AnimationGroup var2 = new AnimationGroup(this.getLineFrom(), this.getLineTo(), this.getTrimStart(), this.getTrimEnd(), var1);
        var2.setAudioMute(this.acknowledge);
        return var2;
    }

    public AnimationGroup(List<AnimationObject> var1) {
        this.I = var1;
    }

    public boolean isValid() {
        return null != this.I && this.I.size() > 0;
    }

    public AnimationGroup(float var1, float var2, List<AnimationObject> var3) {
        this.This = var1;
        this.thing = var2;
        this.I = var3;
    }

    public AnimationGroup(float var1, float var2, float var3, float var4, List<AnimationObject> var5) {
        this.This = var1;
        this.thing = var2;
        this.of = var3;
        this.darkness = var4;
        this.I = var5;
    }

    public float getLineFrom() {
        return this.This;
    }

    public float getLineTo() {
        return this.thing;
    }

    public float getLineDuration() {
        float var1 = this.thing - this.This;
        BigDecimal var2 = new BigDecimal((double)var1);
        return var2.setScale(3, 4).floatValue();
    }

    public List<AnimationObject> getAnimationObjectList() {
        return this.I;
    }

    public void writeToParcel(Parcel var1, int var2) {
        var1.writeFloat(this.This);
        var1.writeFloat(this.thing);
        var1.writeFloat(this.of);
        var1.writeFloat(this.darkness);
        var1.writeTypedList(this.I);
        var1.writeInt(this.acknowledge ? 1 : 0);
    }

    public int describeContents() {
        return 0;
    }

    protected AnimationGroup(Parcel var1) {
        this.This = var1.readFloat();
        this.thing = var1.readFloat();
        this.of = var1.readFloat();
        this.darkness = var1.readFloat();
        this.I = var1.createTypedArrayList(AnimationObject.CREATOR);
        this.acknowledge = var1.readByte() == 1;
    }
}

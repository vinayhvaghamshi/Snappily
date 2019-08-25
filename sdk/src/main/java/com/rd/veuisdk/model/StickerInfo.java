package com.rd.veuisdk.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.text.TextUtils;
import com.rd.vecore.models.caption.CaptionLiteObject;
import com.rd.veuisdk.utils.switchh;
import java.util.ArrayList;
import java.util.Arrays;

public class StickerInfo extends ISubStickerInfo {
    private long thiss;
    private long be;
    public static final Creator<StickerInfo> CREATOR = new Creator<StickerInfo>() {
        public StickerInfo createFromParcel(Parcel var1) {
            return new StickerInfo(var1);
        }

        public StickerInfo[] newArray(int var1) {
            return new StickerInfo[var1];
        }
    };
    private int madness;
    private float yet;
    private String there;
    private String is;
    private String method = null;
    private float in = 1.0F;
    private ArrayList<CaptionLiteObject> t = new ArrayList();

    protected StickerInfo(Parcel var1) {
        StickerInfo.this.This = var1.readInt();
        StickerInfo.this.thing = var1.readInt();
        StickerInfo.this.of = var1.readDouble();
        StickerInfo.this.darkness = var1.readDouble();
        StickerInfo.this.I = var1.readDouble();
        StickerInfo.this.acknowledge = var1.readDouble();
        StickerInfo.this.mine = var1.readInt();
        StickerInfo.this.From = var1.readInt();
        StickerInfo.this.The = var1.createFloatArray();
        StickerInfo.this.there = var1.readString();
        StickerInfo.this.V = var1.readInt();
        StickerInfo.this.i = var1.readInt();
        StickerInfo.this.Though = var1.readByte() != 0;
        StickerInfo.this.thiss = var1.readLong();
        StickerInfo.this.be = var1.readLong();
        StickerInfo.this.madness = var1.readInt();
        StickerInfo.this.yet = var1.readFloat();
        StickerInfo.this.there = var1.readString();
        StickerInfo.this.is = var1.readString();
        StickerInfo.this.method = var1.readString();
        StickerInfo.this.in = var1.readFloat();
        StickerInfo.this.t = var1.createTypedArrayList(CaptionLiteObject.CREATOR);
    }

    public void writeToParcel(Parcel var1, int var2) {
        var1.writeInt(StickerInfo.this.This);
        var1.writeInt(StickerInfo.this.thing);
        var1.writeDouble(StickerInfo.this.of);
        var1.writeDouble(StickerInfo.this.darkness);
        var1.writeDouble(StickerInfo.this.I);
        var1.writeDouble(StickerInfo.this.acknowledge);
        var1.writeInt(StickerInfo.this.mine);
        var1.writeInt(StickerInfo.this.From);
        var1.writeFloatArray(StickerInfo.this.The);
        var1.writeString(StickerInfo.this.there);
        var1.writeInt(StickerInfo.this.V);
        var1.writeInt(StickerInfo.this.i);
        var1.writeByte((byte)(StickerInfo.this.Though ? 1 : 0));
        var1.writeLong(StickerInfo.this.thiss);
        var1.writeLong(StickerInfo.this.be);
        var1.writeInt(StickerInfo.this.madness);
        var1.writeFloat(StickerInfo.this.yet);
        var1.writeString(StickerInfo.this.there);
        var1.writeString(StickerInfo.this.is);
        var1.writeString(StickerInfo.this.method);
        var1.writeFloat(StickerInfo.this.in);
        var1.writeTypedList(StickerInfo.this.t);
    }

    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "StickerInfo{TAG='StickerInfo', width=" + StickerInfo.this.This + ", height=" + StickerInfo.this.thing + ", widthx=" + StickerInfo.this.of + ", heighty=" + StickerInfo.this.darkness + ", left=" + StickerInfo.this.I + ", top=" + StickerInfo.this.acknowledge + ", id=" + StickerInfo.this.mine + ", styleId=" + StickerInfo.this.From + ", centerxy=" + (null != StickerInfo.this.The ? Arrays.toString(StickerInfo.this.The) : "null") + ", mInputTextColor=" + StickerInfo.this.V + ", mTextColor=" + StickerInfo.this.i + ", mInputText='" + StickerInfo.this.there + '\'' + ", mText='" + StickerInfo.this.is + '\'' + ", mInputTTF='" + StickerInfo.this.method + '\'' + ", mArrayList=" + StickerInfo.this.t + ", changed=" + StickerInfo.this.Though + '}';
    }

    public StickerInfo there() {
        return new StickerInfo(StickerInfo.this);
    }

    public void This(StickerInfo var1) {
        StickerInfo.this.This = var1.This;
        StickerInfo.this.thing = var1.thing;
        StickerInfo.this.of = var1.of;
        StickerInfo.this.darkness = var1.darkness;
        StickerInfo.this.I = var1.I;
        StickerInfo.this.acknowledge = var1.acknowledge;
        StickerInfo.this.mine = var1.mine;
        StickerInfo.this.From = var1.From;
        StickerInfo.this.thing(var1.II());
        StickerInfo.this.thing(var1.i());
        StickerInfo.this.This(var1.method());
        StickerInfo.this.This((float[])var1.mine());
        StickerInfo.this.acknowledge(var1.Though());
        StickerInfo.this.mine(var1.thisss());
    }

    public int is() {
        return StickerInfo.this.madness;
    }

    public void From(int var1) {
        StickerInfo.this.madness = var1;
        StickerInfo.this.be();
    }

    public long From() {
        return StickerInfo.this.thiss;
    }

    public void This(long var1) {
        StickerInfo.this.thiss = var1;
        StickerInfo.this.be();
    }

    public long The() {
        return StickerInfo.this.be;
    }

    public void thing(long var1) {
        StickerInfo.this.be = var1;
        StickerInfo.this.be();
    }

    public void of(int var1) {
        super.of(var1);
        if (null != StickerInfo.this.t) {
            int var2 = StickerInfo.this.t.size();
            if (var2 > 0) {
                for(int var3 = 0; var3 < var2; ++var3) {
                    CaptionLiteObject var4 = (CaptionLiteObject)StickerInfo.this.t.get(var3);
                    float var5 = switchh.This(var1);
                    float var6 = var4.getTimelineStart() + var5;
                    float var7 = var4.getTimelineEnd() + var5;
                    var4.setTimelineRange(var6, var7);
                }
            }
        }

    }

    public void This(long var1, long var3) {
        StickerInfo.this.thiss = var1;
        StickerInfo.this.be = var3;
        StickerInfo.this.be();
    }

    public void This(float var1) {
        StickerInfo.this.yet = var1;
        StickerInfo.this.be();
    }

    public String method() {
        return StickerInfo.this.is;
    }

    public void This(String var1) {
        StickerInfo.this.is = var1;
        StickerInfo.this.be();
    }

    public String i() {
        return StickerInfo.this.there;
    }

    public void thing(String var1) {
        StickerInfo.this.there = var1;
        StickerInfo.this.This(var1);
    }

    public int Though() {
        return StickerInfo.this.V;
    }

    public void acknowledge(int var1) {
        StickerInfo.this.V = var1;
        StickerInfo.this.mine(StickerInfo.this.V);
    }

    public int in() {
        return 0;
    }

    public void The(int var1) {
        StickerInfo.this.be();
    }

    public StickerInfo() {
    }

    public boolean equals(Object var1) {
        if (null != var1 && var1 instanceof StickerInfo) {
            StickerInfo var2 = (StickerInfo)var1;
            return TextUtils.equals(StickerInfo.this.method(), var2.method()) && StickerInfo.this.From() == var2.From() && StickerInfo.this.The() == var2.The() && StickerInfo.this.V() == var2.V() && TextUtils.equals(StickerInfo.this.Hamlet(), var2.Hamlet()) && StickerInfo.this.in() == var2.in() && StickerInfo.this.t() == var2.t() && StickerInfo.this.thisss() == var2.thisss() && StickerInfo.this.II() == var2.II() && StickerInfo.this.mine() == var2.mine() && StickerInfo.this.Tempest() == var2.Tempest();
        } else {
            return false;
        }
    }

    public StickerInfo(StickerInfo var1) {
        StickerInfo.this.This = var1.This;
        StickerInfo.this.thing = var1.thing;
        StickerInfo.this.of = var1.of;
        StickerInfo.this.darkness = var1.darkness;
        StickerInfo.this.I = var1.I;
        StickerInfo.this.acknowledge = var1.acknowledge;
        StickerInfo.this.mine = var1.mine;
        StickerInfo.this.The = var1.The;
        StickerInfo.this.darkness(var1.Tempest());
        ArrayList var2 = var1.ii();
        int var3 = var2.size();

        for(int var4 = 0; var4 < var3; ++var4) {
            StickerInfo.this.t.add(new CaptionLiteObject((CaptionLiteObject)var2.get(var4)));
        }

        StickerInfo.this.thing(var1.II());
        StickerInfo.this.is = var1.method();
        StickerInfo.this.there = var1.i();
        StickerInfo.this.method = var1.Hamlet();
        StickerInfo.this.V = var1.Though();
        StickerInfo.this.i = var1.thisss();
    }

    public float t() {
        return StickerInfo.this.yet;
    }

    public String Hamlet() {
        return StickerInfo.this.method;
    }

    public void of(String var1) {
        StickerInfo.this.method = var1;
        StickerInfo.this.be();
    }

    public float II() {
        return StickerInfo.this.in;
    }

    public void thing(float var1) {
        StickerInfo.this.in = var1;
        StickerInfo.this.be();
    }

    public ArrayList<CaptionLiteObject> ii() {
        return StickerInfo.this.t;
    }

    public void What() {
        StickerInfo.this.t.clear();
    }

    public void This(CaptionLiteObject var1) {
        StickerInfo.this.t.add(var1);
    }

    public void darkness(String var1) {
        int var2 = StickerInfo.this.t.size();

        for(int var3 = 0; var3 < var2; ++var3) {
            CaptionLiteObject var4 = ((CaptionLiteObject)StickerInfo.this.t.get(var3)).moveToDraft(var1);
            if (null != var4) {
                StickerInfo.this.t.set(var3, var4);
            }
        }

    }
}

package com.rd.veuisdk.model;

import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.text.TextUtils;
import com.rd.vecore.models.caption.CaptionAnimation;
import com.rd.vecore.models.caption.CaptionObject;
import com.rd.veuisdk.utils.switchh;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class WordInfo extends ISubStickerInfo {
    private CaptionObject thiss;
    public static final Creator<WordInfo> CREATOR = new Creator<WordInfo>() {
        public WordInfo createFromParcel(Parcel var1) {
            return new WordInfo(var1);
        }

        public WordInfo[] newArray(int var1) {
            return new WordInfo[var1];
        }
    };
    private List<PointF> be;
    private CaptionAnimation madness;
    private int yet;
    private int there = -1;
    private int is;
    private float method = 1.0F;
    private float in = 1.0F;
    private float t = 2.0F;
    private boolean Hamlet = false;
    private boolean II = false;
    private boolean ii = false;
    private String What;
    private String s;
    private String a = null;

    protected WordInfo(Parcel var1) {
        WordInfo.this.This = var1.readInt();
        WordInfo.this.thing = var1.readInt();
        WordInfo.this.of = var1.readDouble();
        WordInfo.this.darkness = var1.readDouble();
        WordInfo.this.I = var1.readDouble();
        WordInfo.this.acknowledge = var1.readDouble();
        WordInfo.this.mine = var1.readInt();
        WordInfo.this.From = var1.readInt();
        WordInfo.this.The = var1.createFloatArray();
        WordInfo.this.What = var1.readString();
        WordInfo.this.there = var1.readInt();
        WordInfo.this.is = var1.readInt();
        WordInfo.this.Though = var1.readByte() != 0;
        WordInfo.this.thiss = (CaptionObject)var1.readParcelable(CaptionObject.class.getClassLoader());
        WordInfo.this.be = var1.createTypedArrayList(PointF.CREATOR);
        WordInfo.this.madness = (CaptionAnimation)var1.readParcelable(CaptionAnimation.class.getClassLoader());
        WordInfo.this.yet = var1.readInt();
        WordInfo.this.there = var1.readInt();
        WordInfo.this.is = var1.readInt();
        WordInfo.this.method = var1.readFloat();
        WordInfo.this.in = var1.readFloat();
        WordInfo.this.t = var1.readFloat();
        WordInfo.this.Hamlet = var1.readByte() != 0;
        WordInfo.this.II = var1.readByte() != 0;
        WordInfo.this.ii = var1.readByte() != 0;
        WordInfo.this.What = var1.readString();
        WordInfo.this.s = var1.readString();
        WordInfo.this.a = var1.readString();
    }

    public void writeToParcel(Parcel var1, int var2) {
        var1.writeInt(WordInfo.this.This);
        var1.writeInt(WordInfo.this.thing);
        var1.writeDouble(WordInfo.this.of);
        var1.writeDouble(WordInfo.this.darkness);
        var1.writeDouble(WordInfo.this.I);
        var1.writeDouble(WordInfo.this.acknowledge);
        var1.writeInt(WordInfo.this.mine);
        var1.writeInt(WordInfo.this.From);
        var1.writeFloatArray(WordInfo.this.The);
        var1.writeString(WordInfo.this.What);
        var1.writeInt(WordInfo.this.there);
        var1.writeInt(WordInfo.this.is);
        var1.writeByte((byte)(WordInfo.this.Though ? 1 : 0));
        var1.writeParcelable(WordInfo.this.thiss, var2);
        var1.writeTypedList(WordInfo.this.be);
        var1.writeParcelable(WordInfo.this.madness, var2);
        var1.writeInt(WordInfo.this.yet);
        var1.writeInt(WordInfo.this.there);
        var1.writeInt(WordInfo.this.is);
        var1.writeFloat(WordInfo.this.method);
        var1.writeFloat(WordInfo.this.in);
        var1.writeFloat(WordInfo.this.t);
        var1.writeByte((byte)(WordInfo.this.Hamlet ? 1 : 0));
        var1.writeByte((byte)(WordInfo.this.II ? 1 : 0));
        var1.writeByte((byte)(WordInfo.this.ii ? 1 : 0));
        var1.writeString(WordInfo.this.What);
        var1.writeString(WordInfo.this.s);
        var1.writeString(WordInfo.this.a);
    }

    public int describeContents() {
        return 0;
    }

    public CaptionObject there() {
        return WordInfo.this.thiss;
    }

    public String toString() {
        return "WordInfo{TAG='WordInfo', width=" + WordInfo.this.This + ", height=" + WordInfo.this.thing + ", widthx=" + WordInfo.this.of + ", heighty=" + WordInfo.this.darkness + ", left=" + WordInfo.this.I + ", top=" + WordInfo.this.acknowledge + ", id=" + WordInfo.this.mine + ", mCaptionObject=" + WordInfo.this.thiss + ", mList=" + WordInfo.this.be + ", styleId=" + WordInfo.this.From + ", centerxy=" + (null != WordInfo.this.The ? Arrays.toString(WordInfo.this.The) : "null") + ", mCaptionAnimation=" + WordInfo.this.madness + ", checkId=" + WordInfo.this.yet + ", mInputTextColor=" + WordInfo.this.there + ", mTextColor=" + WordInfo.this.is + ", mInputTextColorAlpha=" + WordInfo.this.method + ", mInputTextStrokeAlpha=" + WordInfo.this.in + ", mInputTextStrokeWidth=" + WordInfo.this.t + ", mIsBold=" + WordInfo.this.Hamlet + ", mIsItalic=" + WordInfo.this.II + ", mIsShadow=" + WordInfo.this.ii + ", mInputText='" + WordInfo.this.What + '\'' + ", mText='" + WordInfo.this.s + '\'' + ", mInputTTF='" + WordInfo.this.a + '\'' + ", changed=" + WordInfo.this.Though + '}';
    }

    public void This(List<PointF> var1) {
        if (null == WordInfo.this.be) {
            WordInfo.this.be = new ArrayList();
        } else {
            WordInfo.this.be.clear();
        }

        if (null != var1) {
            Iterator var2 = var1.iterator();

            while(var2.hasNext()) {
                PointF var3 = (PointF)var2.next();
                WordInfo.this.be.add(var3);
            }
        }

    }

    public List<PointF> is() {
        return WordInfo.this.be;
    }

    public WordInfo method() {
        return new WordInfo(WordInfo.this);
    }

    public void This(WordInfo var1) {
        WordInfo.this.This = var1.This;
        WordInfo.this.thing = var1.thing;
        WordInfo.this.of = var1.of;
        WordInfo.this.darkness = var1.darkness;
        WordInfo.this.I = var1.I;
        WordInfo.this.acknowledge = var1.acknowledge;
        WordInfo.this.mine = var1.mine;
        WordInfo.this.The = var1.The;
        WordInfo.this.From = var1.From;
        WordInfo.this.thiss = new CaptionObject(var1.there());
        WordInfo.this.From(var1.rose());
        WordInfo.this.thing(var1.i());
        WordInfo.this.This(var1.Hamlet());
        WordInfo.this.This((float[])var1.mine());
        WordInfo.this.acknowledge(var1.Though());
        WordInfo.this.mine(var1.thisss());
        WordInfo.this.thing(var1.II());
        WordInfo.this.of(var1.ii());
        WordInfo.this.darkness(var1.What());
        WordInfo.this.This(var1.be);
        WordInfo.this.yet = var1.yet;
    }

    public int in() {
        return WordInfo.this.thiss.getShadowColor();
    }

    public void From(int var1) {
        WordInfo.this.thiss.setShadowColor(var1);
        WordInfo.this.be();
    }

    public int t() {
        return WordInfo.this.yet;
    }

    public void This(CaptionAnimation var1, int var2) {
        WordInfo.this.yet = var2;
        WordInfo.this.madness = var1;
        WordInfo.this.there().setImageAnim(WordInfo.this.madness);
        WordInfo.this.there().setTextAnim(WordInfo.this.madness);
    }

    public long From() {
        return (long)switchh.This(WordInfo.this.thiss.getTimelineStart());
    }

    public void This(long var1) {
        WordInfo.this.thiss.setTimelineRange(switchh.This(var1), WordInfo.this.thiss.getTimelineEnd());
        WordInfo.this.be();
    }

    public long The() {
        return (long)switchh.This(WordInfo.this.thiss.getTimelineEnd());
    }

    public void thing(long var1) {
        WordInfo.this.thiss.setTimelineRange(WordInfo.this.thiss.getTimelineStart(), switchh.This(var1));
        WordInfo.this.be();
    }

    public void This(long var1, long var3) {
        WordInfo.this.thiss.setTimelineRange(switchh.This(var1), switchh.This(var3));
        WordInfo.this.be();
    }

    public void This(float var1) {
        WordInfo.this.thiss.rotateCaption(var1);
        WordInfo.this.be();
    }

    public String Hamlet() {
        return WordInfo.this.s;
    }

    public void This(String var1) {
        WordInfo.this.s = var1;
        WordInfo.this.thiss.setText(var1);
        WordInfo.this.be();
    }

    public String i() {
        return WordInfo.this.What;
    }

    public void thing(String var1) {
        WordInfo.this.What = var1;
        WordInfo.this.This(var1);
    }

    public int Though() {
        return WordInfo.this.there;
    }

    public void acknowledge(int var1) {
        WordInfo.this.there = var1;
        WordInfo.this.mine(WordInfo.this.there);
    }

    public float II() {
        return WordInfo.this.method;
    }

    public float ii() {
        return WordInfo.this.in;
    }

    public float What() {
        return WordInfo.this.t;
    }

    public void thing(float var1) {
        WordInfo.this.method = var1;
        WordInfo.this.I(WordInfo.this.method);
    }

    public void of(float var1) {
        WordInfo.this.in = var1;
        WordInfo.this.acknowledge(WordInfo.this.in);
    }

    public void darkness(float var1) {
        WordInfo.this.t = var1;
        WordInfo.this.mine(WordInfo.this.t);
    }

    public boolean s() {
        return WordInfo.this.Hamlet;
    }

    public void This(boolean var1) {
        WordInfo.this.Hamlet = var1;
        WordInfo.this.thiss.setBold(WordInfo.this.Hamlet);
    }

    public boolean a() {
        return WordInfo.this.II;
    }

    public void thing(boolean var1) {
        WordInfo.this.II = var1;
        WordInfo.this.thiss.setItalic(WordInfo.this.II);
    }

    public boolean name() {
        return WordInfo.this.ii;
    }

    public void of(boolean var1) {
        WordInfo.this.ii = var1;
        WordInfo.this.thiss.setShadow(WordInfo.this.ii);
    }

    public int That() {
        return 0;
    }

    public WordInfo() {
        WordInfo.this.thiss = new CaptionObject();
    }

    public boolean equals(Object var1) {
        if (null != var1 && var1 instanceof WordInfo) {
            WordInfo var2 = (WordInfo)var1;
            return TextUtils.equals(WordInfo.this.Hamlet(), var2.Hamlet()) && WordInfo.this.From() == var2.From() && WordInfo.this.The() == var2.The() && WordInfo.this.V() == var2.V() && TextUtils.equals(WordInfo.this.call(), var2.call()) && WordInfo.this.That() == var2.That() && WordInfo.this.which() == var2.which() && WordInfo.this.thisss() == var2.thisss() && WordInfo.this.rose() == var2.rose() && WordInfo.this.The == var2.mine() && WordInfo.this.Tempest() == var2.Tempest();
        } else {
            return false;
        }
    }

    public WordInfo(WordInfo var1) {
        WordInfo.this.This = var1.This;
        WordInfo.this.thing = var1.thing;
        WordInfo.this.of = var1.of;
        WordInfo.this.darkness = var1.darkness;
        WordInfo.this.I = var1.I;
        WordInfo.this.acknowledge = var1.acknowledge;
        WordInfo.this.mine = var1.mine;
        WordInfo.this.The = var1.The;
        WordInfo.this.darkness(var1.Tempest());
        WordInfo.this.thiss = new CaptionObject(var1.there());
        WordInfo.this.From(var1.rose());
        WordInfo.this.s = var1.Hamlet();
        WordInfo.this.What = var1.i();
        WordInfo.this.a = var1.we();
        WordInfo.this.there = var1.Though();
        WordInfo.this.is = var1.thisss();
        WordInfo.this.method = var1.II();
        WordInfo.this.in = var1.ii();
        WordInfo.this.t = var1.What();
        WordInfo.this.Hamlet = var1.s();
        WordInfo.this.II = var1.a();
        WordInfo.this.ii = var1.name();
        WordInfo.this.Though = var1.madness();
        if (null != var1.madness) {
            WordInfo.this.madness = new CaptionAnimation(var1.madness);
        }

        WordInfo.this.This(var1.be);
        WordInfo.this.yet = var1.yet;
    }

    public float which() {
        return WordInfo.this.thiss.getRotateCaption();
    }

    public int thisss() {
        return WordInfo.this.is;
    }

    public void mine(int var1) {
        WordInfo.this.is = var1;
        WordInfo.this.thiss.setTextColor(var1);
        WordInfo.this.be();
    }

    public void I(float var1) {
        WordInfo.this.thiss.setTextColorAlpha((int)(var1 * 255.0F));
        WordInfo.this.be();
    }

    public void acknowledge(float var1) {
        WordInfo.this.thiss.setTextStrokeAlpha((int)(var1 * 255.0F));
        WordInfo.this.be();
    }

    public void mine(float var1) {
        WordInfo.this.thiss.setTextStrokeWidth(var1);
        WordInfo.this.be();
    }

    public String we() {
        return WordInfo.this.a;
    }

    public void of(String var1) {
        WordInfo.this.a = var1;
        WordInfo.this.darkness(WordInfo.this.a);
    }

    public String call() {
        return WordInfo.this.thiss.getFontFilePath();
    }

    public void darkness(String var1) {
        WordInfo.this.thiss.setFontByFilePath(var1);
        WordInfo.this.be();
    }

    public float rose() {
        return WordInfo.this.thiss.getScale();
    }

    public void From(float var1) {
        WordInfo.this.thiss.setScale(var1);
        WordInfo.this.be();
    }

    public void By() {
        if (null != WordInfo.this.thiss) {
            WordInfo.this.thiss.recycle();
        }

    }
}

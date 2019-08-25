package com.rd.veuisdk.ae.model;

import android.graphics.Color;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class AETextLayerInfo implements Parcelable {
    public static final Creator<AETextLayerInfo> CREATOR = new Creator<AETextLayerInfo>() {
        public AETextLayerInfo createFromParcel(Parcel var1) {
            return new AETextLayerInfo(var1);
        }

        public AETextLayerInfo[] newArray(int var1) {
            return new AETextLayerInfo[var1];
        }
    };
    private String thing;
    private int of;
    private int darkness;
    private String I;
    private String acknowledge;
    private String mine;
    private int From;
    private int The;
    private String Tempest;
    private int V;
    private float i;
    private boolean Though;
    private Rect thiss = new Rect();
    private boolean be;
    private boolean madness;
    private int yet;
    private int there;
    private int is;
    private int method = 0;
    String This;

    protected AETextLayerInfo(Parcel var1) {
        AETextLayerInfo.this.thing = var1.readString();
        AETextLayerInfo.this.of = var1.readInt();
        AETextLayerInfo.this.darkness = var1.readInt();
        AETextLayerInfo.this.mine = var1.readString();
        AETextLayerInfo.this.I = var1.readString();
        AETextLayerInfo.this.acknowledge = var1.readString();
        AETextLayerInfo.this.From = var1.readInt();
        AETextLayerInfo.this.The = var1.readInt();
        AETextLayerInfo.this.Tempest = var1.readString();
        AETextLayerInfo.this.V = var1.readInt();
        AETextLayerInfo.this.i = var1.readFloat();
        AETextLayerInfo.this.Though = var1.readByte() != 0;
        AETextLayerInfo.this.thiss = (Rect)var1.readParcelable(Rect.class.getClassLoader());
        AETextLayerInfo.this.be = var1.readByte() != 0;
        AETextLayerInfo.this.yet = var1.readInt();
        AETextLayerInfo.this.there = var1.readInt();
        AETextLayerInfo.this.is = var1.readInt();
        AETextLayerInfo.this.This = var1.readString();
    }

    public String toString() {
        return "AETextLayerInfo{name='" + AETextLayerInfo.this.thing + '\'' + ", width=" + AETextLayerInfo.this.of + ", height=" + AETextLayerInfo.this.darkness + ", textFont='" + AETextLayerInfo.this.I + '\'' + ", fontSrc='" + AETextLayerInfo.this.acknowledge + '\'' + ", textContent='" + AETextLayerInfo.this.mine + '\'' + ", maxNum=" + AETextLayerInfo.this.From + ", lineNum=" + AETextLayerInfo.this.The + ", alignment='" + AETextLayerInfo.this.Tempest + '\'' + ", textColor=" + AETextLayerInfo.this.V + ", alpha=" + AETextLayerInfo.this.i + ", vertical=" + AETextLayerInfo.this.Though + ", padding=" + AETextLayerInfo.this.thiss + ", bold=" + AETextLayerInfo.this.be + ", italic=" + AETextLayerInfo.this.madness + ", strokeColor=" + AETextLayerInfo.this.yet + ", strokeWidth=" + AETextLayerInfo.this.there + ", shadowColor=" + AETextLayerInfo.this.is + ", fontSize=" + AETextLayerInfo.this.method + ", ttfPath='" + AETextLayerInfo.this.This + '\'' + '}';
    }

    public void writeToParcel(Parcel var1, int var2) {
        var1.writeString(AETextLayerInfo.this.thing);
        var1.writeInt(AETextLayerInfo.this.of);
        var1.writeInt(AETextLayerInfo.this.darkness);
        var1.writeString(AETextLayerInfo.this.mine);
        var1.writeString(AETextLayerInfo.this.I);
        var1.writeString(AETextLayerInfo.this.acknowledge);
        var1.writeInt(AETextLayerInfo.this.From);
        var1.writeInt(AETextLayerInfo.this.The);
        var1.writeString(AETextLayerInfo.this.Tempest);
        var1.writeInt(AETextLayerInfo.this.V);
        var1.writeFloat(AETextLayerInfo.this.i);
        var1.writeByte((byte)(AETextLayerInfo.this.Though ? 1 : 0));
        var1.writeParcelable(AETextLayerInfo.this.thiss, var2);
        var1.writeByte((byte)(AETextLayerInfo.this.be ? 1 : 0));
        var1.writeInt(AETextLayerInfo.this.yet);
        var1.writeInt(AETextLayerInfo.this.there);
        var1.writeInt(AETextLayerInfo.this.is);
        var1.writeString(AETextLayerInfo.this.This);
    }

    public int describeContents() {
        return 0;
    }

    public String This() {
        return AETextLayerInfo.this.thing;
    }

    public int thing() {
        return AETextLayerInfo.this.of;
    }

    public int of() {
        return AETextLayerInfo.this.darkness;
    }

    public String darkness() {
        return AETextLayerInfo.this.mine;
    }

    public String I() {
        return AETextLayerInfo.this.acknowledge;
    }

    public int acknowledge() {
        return AETextLayerInfo.this.From;
    }

    public int mine() {
        return AETextLayerInfo.this.The;
    }

    public String From() {
        return AETextLayerInfo.this.Tempest;
    }

    public int The() {
        return AETextLayerInfo.this.V;
    }

    public float Tempest() {
        return AETextLayerInfo.this.i;
    }

    public boolean V() {
        return AETextLayerInfo.this.Though;
    }

    public Rect i() {
        return AETextLayerInfo.this.thiss;
    }

    public boolean Though() {
        return AETextLayerInfo.this.be;
    }

    public int thisss() {
        return AETextLayerInfo.this.there;
    }

    public int be() {
        return AETextLayerInfo.this.is;
    }

    public void This(String var1) {
        AETextLayerInfo.this.mine = var1;
    }

    public boolean madness() {
        return AETextLayerInfo.this.madness;
    }

    public int yet() {
        return AETextLayerInfo.this.method;
    }

    public String there() {
        return AETextLayerInfo.this.This;
    }

    public void thing(String var1) {
        AETextLayerInfo.this.This = var1;
    }

    public AETextLayerInfo(JSONObject var1, boolean var2) throws JSONException {
        AETextLayerInfo.this.thing = var1.optString("name");
        AETextLayerInfo.this.of = var1.optInt("width");
        AETextLayerInfo.this.darkness = var1.optInt("height");
        if (var2) {
            AETextLayerInfo.this.mine = "世界那么大\n因为有你而与众不同";
        } else if (var1.has("textContent")) {
            AETextLayerInfo.this.mine = var1.optString("textContent");
        } else {
            AETextLayerInfo.this.mine = var1.optString("suggestion");
        }

        AETextLayerInfo.this.I = var1.optString("textFont");
        AETextLayerInfo.this.acknowledge = var1.optString("fontSrc");
        AETextLayerInfo.this.From = var1.optInt("maxNum", 200);
        AETextLayerInfo.this.The = var1.getInt("lineNum");
        AETextLayerInfo.this.Tempest = var1.optString("alignment");
        JSONArray var3 = var1.optJSONArray("textColor");
        if (null != var3 && var3.length() == 3) {
            AETextLayerInfo.this.V = Color.rgb(var3.getInt(0), var3.getInt(1), var3.getInt(2));
        }

        AETextLayerInfo.this.i = (float)var1.optDouble("alpha", 1.0D);
        AETextLayerInfo.this.Though = var1.optInt("vertical") == 1;
        JSONArray var4 = var1.optJSONArray("textPadding");
        if (null != var4 && var4.length() == 4) {
            AETextLayerInfo.this.thiss.set(var4.getInt(0), var4.getInt(1), var4.getInt(2), var4.getInt(3));
        }

        AETextLayerInfo.this.be = var1.optInt("bold") == 1;
        AETextLayerInfo.this.madness = var1.optInt("italic") == 1;
        JSONArray var5 = var1.optJSONArray("strokeColor");
        if (null != var5 && var5.length() == 3) {
            AETextLayerInfo.this.yet = Color.rgb(var5.getInt(0), var5.getInt(1), var5.getInt(2));
        }

        AETextLayerInfo.this.there = var1.optInt("strokeWidth");
        JSONArray var6 = var1.optJSONArray("shadowColor");
        if (null != var6 && var6.length() == 3) {
            AETextLayerInfo.this.is = Color.rgb(var6.getInt(0), var6.getInt(1), var6.getInt(2));
        }

        if (var2) {
            AETextLayerInfo.this.method = 0;
        } else {
            AETextLayerInfo.this.method = var1.optInt("fontSize", 0);
        }

    }
}

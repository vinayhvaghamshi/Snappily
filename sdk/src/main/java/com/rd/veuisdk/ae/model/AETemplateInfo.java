package com.rd.veuisdk.ae.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import android.text.TextUtils;
import com.rd.vecore.Music;
import com.rd.vecore.models.AEFragmentInfo;
import com.rd.vecore.models.BlendEffectObject;
import com.rd.vecore.models.MediaObject;
import com.rd.vecore.models.AEFragmentInfo.LayerInfo;
import com.rd.vecore.models.AEFragmentInfo.LayerType;
import com.rd.veuisdk.utils.voidd;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

public class AETemplateInfo implements Parcelable {
    public static final Creator<AETemplateInfo> CREATOR = new Creator<AETemplateInfo>() {
        public AETemplateInfo createFromParcel(Parcel var1) {
            return new AETemplateInfo(var1);
        }

        public AETemplateInfo[] newArray(int var1) {
            return new AETemplateInfo[var1];
        }
    };
    private float This = 1.0F;
    private String thing;
    private AEFragmentInfo of;
    private ArrayList<BlendEffectObject> darkness = new ArrayList();
    private String I;
    private String acknowledge;
    private ArrayList<String> mine = new ArrayList();
    private int From;
    private int The;
    private String Tempest;
    private String V;
    private int i;
    private int Though;
    private int thiss;
    private Music be;
    private ArrayList<BackgroundMedia> madness = new ArrayList();
    private boolean yet = false;
    private List<MediaObject> there = new ArrayList();
    private HashMap<String, MediaObject> is = new HashMap();
    private List<String> method = new ArrayList();
    private List<DefaultMedia> in = new ArrayList();
    private String t;
    private String Hamlet;
    private List<AETextLayerInfo> II;

    public AETemplateInfo() {
    }

    protected AETemplateInfo(Parcel var1) {
        AETemplateInfo.this.This = var1.readFloat();
        AETemplateInfo.this.thing = var1.readString();
        AETemplateInfo.this.darkness = var1.createTypedArrayList(BlendEffectObject.CREATOR);
        AETemplateInfo.this.I = var1.readString();
        AETemplateInfo.this.acknowledge = var1.readString();
        AETemplateInfo.this.mine = var1.createStringArrayList();
        AETemplateInfo.this.From = var1.readInt();
        AETemplateInfo.this.The = var1.readInt();
        AETemplateInfo.this.Tempest = var1.readString();
        AETemplateInfo.this.V = var1.readString();
        AETemplateInfo.this.i = var1.readInt();
        AETemplateInfo.this.Though = var1.readInt();
        AETemplateInfo.this.thiss = var1.readInt();
        AETemplateInfo.this.be = (Music)var1.readParcelable(Music.class.getClassLoader());
        AETemplateInfo.this.madness = var1.createTypedArrayList(BackgroundMedia.CREATOR);
        AETemplateInfo.this.yet = var1.readByte() != 0;
        AETemplateInfo.this.there = var1.createTypedArrayList(MediaObject.CREATOR);
        AETemplateInfo.this.method = var1.createStringArrayList();
        AETemplateInfo.this.in = var1.createTypedArrayList(DefaultMedia.CREATOR);
        AETemplateInfo.this.t = var1.readString();
        AETemplateInfo.this.Hamlet = var1.readString();
        AETemplateInfo.this.II = var1.createTypedArrayList(AETextLayerInfo.CREATOR);
    }

    public void writeToParcel(Parcel var1, int var2) {
        var1.writeFloat(AETemplateInfo.this.This);
        var1.writeString(AETemplateInfo.this.thing);
        var1.writeTypedList(AETemplateInfo.this.darkness);
        var1.writeString(AETemplateInfo.this.I);
        var1.writeString(AETemplateInfo.this.acknowledge);
        var1.writeStringList(AETemplateInfo.this.mine);
        var1.writeInt(AETemplateInfo.this.From);
        var1.writeInt(AETemplateInfo.this.The);
        var1.writeString(AETemplateInfo.this.Tempest);
        var1.writeString(AETemplateInfo.this.V);
        var1.writeInt(AETemplateInfo.this.i);
        var1.writeInt(AETemplateInfo.this.Though);
        var1.writeInt(AETemplateInfo.this.thiss);
        var1.writeParcelable(AETemplateInfo.this.be, var2);
        var1.writeTypedList(AETemplateInfo.this.madness);
        var1.writeByte((byte)(AETemplateInfo.this.yet ? 1 : 0));
        var1.writeTypedList(AETemplateInfo.this.there);
        var1.writeStringList(AETemplateInfo.this.method);
        var1.writeTypedList(AETemplateInfo.this.in);
        var1.writeString(AETemplateInfo.this.t);
        var1.writeString(AETemplateInfo.this.Hamlet);
        var1.writeTypedList(AETemplateInfo.this.II);
    }

    public int describeContents() {
        return 0;
    }

    public float This() {
        return AETemplateInfo.this.This;
    }

    public void This(float var1) {
        AETemplateInfo.this.This = var1;
    }

    public String toString() {
        return "AETemplateInfo{coverAsp=" + AETemplateInfo.this.This + ", zipFile='" + AETemplateInfo.this.thing + '\'' + ", mAEFragmentInfo=" + AETemplateInfo.this.of + ", mListBlendEffectObject=" + AETemplateInfo.this.darkness + ", mAEDataPath='" + AETemplateInfo.this.I + '\'' + ", mAEName='" + AETemplateInfo.this.acknowledge + '\'' + ", mListAENoneEditPath=" + AETemplateInfo.this.mine + ", width=" + AETemplateInfo.this.From + ", height=" + AETemplateInfo.this.The + ", iconPath='" + AETemplateInfo.this.Tempest + '\'' + ", videoUrl='" + AETemplateInfo.this.V + '\'' + ", music=" + AETemplateInfo.this.be + ", mListBgMedia=" + AETemplateInfo.this.madness + ", bUsedHashMap=" + AETemplateInfo.this.yet + ", mMediaObjects=" + AETemplateInfo.this.there + ", mHashMapMediaObject=" + AETemplateInfo.this.is + ", mListPath=" + AETemplateInfo.this.method + ", mListDefaultMeida=" + AETemplateInfo.this.in + ", url='" + AETemplateInfo.this.t + '\'' + ", updatetime='" + AETemplateInfo.this.Hamlet + '\'' + ", mAETextLayerInfos=" + AETemplateInfo.this.II + '}';
    }

    public void This(String var1) {
        AETemplateInfo.this.thing = var1;
    }

    public String thing() {
        return AETemplateInfo.this.V;
    }

    public void thing(String var1) {
        AETemplateInfo.this.V = var1;
    }

    public int of() {
        return AETemplateInfo.this.i;
    }

    public int darkness() {
        return AETemplateInfo.this.Though;
    }

    public int I() {
        return AETemplateInfo.this.thiss;
    }

    public void This(int var1, int var2, int var3) {
        AETemplateInfo.this.i = var1;
        AETemplateInfo.this.Though = var2;
        AETemplateInfo.this.thiss = var3;
    }

    public void of(String var1) {
        AETemplateInfo.this.I = var1;
    }

    public void This(int var1) {
        AETemplateInfo.this.From = var1;
    }

    public void thing(int var1) {
        AETemplateInfo.this.The = var1;
    }

    public ArrayList<BlendEffectObject> acknowledge() {
        return AETemplateInfo.this.darkness;
    }

    public String mine() {
        return AETemplateInfo.this.Hamlet;
    }

    public void darkness(String var1) {
        AETemplateInfo.this.Hamlet = var1;
    }

    public String From() {
        return AETemplateInfo.this.t;
    }

    public void I(String var1) {
        AETemplateInfo.this.t = var1;
    }

    public AEFragmentInfo The() {
        return AETemplateInfo.this.of;
    }

    public AETemplateInfo This(boolean var1, AEFragmentInfo var2) {
        var2.setUseAllScene(var1);
        if (var1) {
            AETemplateInfo.this.This((List)null);
            AETemplateInfo.this.thing((List)null);
            AETemplateInfo.this.This((HashMap)null);
        }

        AETemplateInfo.this.of = var2;
        AETemplateInfo.this.I(AETemplateInfo.this.of.getLayers());
        return AETemplateInfo.this;
    }

    private void I(List<LayerInfo> var1) {
        ArrayList var2 = new ArrayList();
        ArrayList var3 = new ArrayList();
        Iterator var4 = var1.iterator();

        while(var4.hasNext()) {
            LayerInfo var5 = (LayerInfo)var4.next();
            if (var5.getLayerType() == LayerType.NONE_EDIT) {
                var2.add(var5);
            } else {
                var3.add(var5);
            }
        }

        Collections.sort(var3, new Comparator<LayerInfo>() {
            @Override
            public int compare(LayerInfo o1, LayerInfo o2) {
                return 0;
            }

            public int This(LayerInfo var1, LayerInfo var2) {
                return (new Float(var1.getStartTime())).compareTo(var2.getStartTime());
            }
        });
        boolean var9 = false;
        boolean var11 = false;
        int var6;
        int var10;
        if (AETemplateInfo.this.yet) {
            var6 = AETemplateInfo.this.is.size();
            if (var6 > 0) {
                var11 = true;
                var10 = var6;
            } else {
                var11 = false;
                var10 = AETemplateInfo.this.method.size();
            }
        } else {
            var6 = AETemplateInfo.this.there.size();
            if (var6 > 0) {
                var11 = true;
                var10 = var6;
            } else {
                var11 = false;
                var10 = AETemplateInfo.this.method.size();
            }
        }

        LayerInfo var7;
        for(var6 = 0; var6 < var3.size(); ++var6) {
            var7 = (LayerInfo)var3.get(var6);
            if (var6 < var10) {
                if (var11) {
                    MediaObject var8 = AETemplateInfo.this.yet ? (MediaObject)AETemplateInfo.this.is.get(var7.getName()) : (MediaObject)AETemplateInfo.this.there.get(var6);
                    if (var8 == null) {
                        AETemplateInfo.this.This(var7);
                    } else {
                        var7.setMediaObject(var8);
                    }
                } else {
                    String var12 = (String)AETemplateInfo.this.method.get(var6);
                    if (!TextUtils.isEmpty(var12)) {
                        var7.setPath(var12);
                    } else {
                        AETemplateInfo.this.This(var7);
                    }
                }
            } else {
                AETemplateInfo.this.This(var7);
            }
        }

        var10 = Math.min(var2.size(), AETemplateInfo.this.mine.size());

        for(var6 = 0; var6 < var10; ++var6) {
            var7 = (LayerInfo)var2.get(var6);
            var7.setPath(AETemplateInfo.this.The(var7.getName()));
        }

    }

    private void This(LayerInfo var1) {
        String var2 = (new File(AETemplateInfo.this.I)).getParent();
        Iterator var3 = AETemplateInfo.this.in.iterator();

        while(var3.hasNext()) {
            DefaultMedia var4 = (DefaultMedia)var3.next();
            if (var1.getRefId().equals(var4.This())) {
                if (voidd.isExist(var4.thing())) {
                    var1.setPath(var4.thing());
                } else {
                    var1.setPath((new File(var2, var1.getName())).getAbsolutePath());
                }
                break;
            }
        }

    }

    private String The(String var1) {
        String var2 = null;
        int var3 = AETemplateInfo.this.mine.size();

        for(int var4 = 0; var4 < var3; ++var4) {
            String var5 = (String)AETemplateInfo.this.mine.get(var4);
            if (var5.contains(var1)) {
                var2 = var5;
                break;
            }
        }

        return var2;
    }

    public void This(ArrayList<BlendEffectObject> var1) {
        AETemplateInfo.this.darkness.clear();
        AETemplateInfo.this.darkness.addAll(var1);
    }

    public void thing(ArrayList<BackgroundMedia> var1) {
        AETemplateInfo.this.madness.clear();
        AETemplateInfo.this.madness.addAll(var1);
    }

    public void of(ArrayList<String> var1) {
        AETemplateInfo.this.mine.clear();
        AETemplateInfo.this.mine.addAll(var1);
    }

    public void This(Music var1) {
        AETemplateInfo.this.be = var1;
    }

    public String Tempest() {
        return AETemplateInfo.this.acknowledge;
    }

    public void acknowledge(String var1) {
        AETemplateInfo.this.acknowledge = var1;
    }

    public String V() {
        return AETemplateInfo.this.Tempest;
    }

    public void mine(String var1) {
        AETemplateInfo.this.Tempest = var1;
    }

    public void This(List<MediaObject> var1) {
        AETemplateInfo.this.yet = false;
        AETemplateInfo.this.there.clear();
        if (null != var1) {
            AETemplateInfo.this.there.addAll(var1);
        }

    }

    public void This(HashMap<String, MediaObject> var1) {
        AETemplateInfo.this.yet = true;
        AETemplateInfo.this.is.clear();
        if (null != var1) {
            AETemplateInfo.this.is.putAll(var1);
        }

    }

    public void thing(List<String> var1) {
        AETemplateInfo.this.method.clear();
        if (null != var1 && var1.size() > 0) {
            AETemplateInfo.this.method.addAll(var1);
        }

    }

    public void of(List<DefaultMedia> var1) {
        AETemplateInfo.this.in.clear();
        AETemplateInfo.this.in.addAll(var1);
    }

    public String i() {
        return AETemplateInfo.this.I;
    }

    public Music Though() {
        return AETemplateInfo.this.be;
    }

    public List<BackgroundMedia> thisss() {
        return AETemplateInfo.this.madness;
    }

    public List<AETextLayerInfo> be() {
        return AETemplateInfo.this.II;
    }

    public void darkness(List<AETextLayerInfo> var1) {
        AETemplateInfo.this.II = var1;
    }

    public AETextLayerInfo From(String var1) {
        AETextLayerInfo var2 = null;
        if (!TextUtils.isEmpty(var1) && null != AETemplateInfo.this.II && AETemplateInfo.this.II.size() > 0) {
            int var3 = AETemplateInfo.this.II.size();

            for(int var4 = 0; var4 < var3; ++var4) {
                AETextLayerInfo var5 = (AETextLayerInfo)AETemplateInfo.this.II.get(var4);
                if (null != var5 && var5.This().equals(var1)) {
                    var2 = var5;
                    break;
                }
            }

            return var2;
        } else {
            return null;
        }
    }
}

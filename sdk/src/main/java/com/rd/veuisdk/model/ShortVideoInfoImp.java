package com.rd.veuisdk.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;

import com.rd.vecore.Music;
import com.rd.vecore.models.EffectInfo;
import com.rd.vecore.models.MediaObject;
import com.rd.vecore.models.MusicFilterType;
import com.rd.vecore.models.Scene;
import com.rd.vecore.models.VisualFilterConfig;
import com.rd.veuisdk.IShortVideoInfo;
import com.rd.veuisdk.fragment.AudioInfo;
import com.rd.veuisdk.manager.ExportConfiguration;
import com.rd.veuisdk.manager.UIConfiguration;
import com.rd.veuisdk.utils.elsee;
import com.rd.veuisdk.utils.importt;
import com.rd.veuisdk.utils.voidd;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class ShortVideoInfoImp implements Parcelable, IShortVideoInfo {
    public static final Creator<ShortVideoInfoImp> CREATOR = new Creator<ShortVideoInfoImp>() {
        public ShortVideoInfoImp createFromParcel(Parcel var1) {
            return new ShortVideoInfoImp(var1);
        }

        public ShortVideoInfoImp[] newArray(int var1) {
            return new ShortVideoInfoImp[var1];
        }
    };
    private int This = 0;
    private float thing = 0.0F;
    private String of = null;
    private String darkness = null;
    private long I;
    private float acknowledge;
    private String mine;
    private int From = 0;
    private boolean The = false;
    private ArrayList<Scene> Tempest;
    private ArrayList<WordInfo> V;
    private ArrayList<StickerInfo> i;
    private ArrayList<EffectInfo> Though;
    private Music thiss;
    private int be;
    private int madness;
    private int yet;
    private int there;
    private String is;
    private UIConfiguration method;
    private ExportConfiguration in;
    private int t;
    private int Hamlet;
    private VisualFilterConfig II;
    private int ii;
    private boolean What;
    private ArrayList<AudioInfo> s;
    private int a;

    public ShortVideoInfoImp(long var1, float var3) {
        ShortVideoInfoImp.this.yet = MusicFilterType.MUSIC_FILTER_NORMAL.ordinal();
        ShortVideoInfoImp.this.there = 1;
        ShortVideoInfoImp.this.t = 0;
        ShortVideoInfoImp.this.Hamlet = 0;
        ShortVideoInfoImp.this.II = null;
        ShortVideoInfoImp.this.ii = 0;
        ShortVideoInfoImp.this.What = false;
        ShortVideoInfoImp.this.a = -1;
        ShortVideoInfoImp.this.I = var1;
        ShortVideoInfoImp.this.acknowledge = var3;
    }

    protected ShortVideoInfoImp(Parcel var1) {
        ShortVideoInfoImp.this.yet = MusicFilterType.MUSIC_FILTER_NORMAL.ordinal();
        ShortVideoInfoImp.this.there = 1;
        ShortVideoInfoImp.this.t = 0;
        ShortVideoInfoImp.this.Hamlet = 0;
        ShortVideoInfoImp.this.II = null;
        ShortVideoInfoImp.this.ii = 0;
        ShortVideoInfoImp.this.What = false;
        ShortVideoInfoImp.this.a = -1;
        int var2 = var1.dataPosition();
        String var3 = var1.readString();
        int var4 = -100;
        if ("181218shortInfoImp".equals(var3)) {
            var4 = var1.readInt();
            if (var4 >= 3) {
                ShortVideoInfoImp.this.yet = var1.readInt();
            }

            ArrayList var5;
            if (var4 >= 2) {
                ShortVideoInfoImp.this.is = var1.readString();
                if (var4 >= 4) {
                    ShortVideoInfoImp.this.Though = var1.createTypedArrayList(EffectInfo.CREATOR);
                } else {
                    var5 = var1.createTypedArrayList(EffectInfo.CREATOR);
                    ShortVideoInfoImp.this.Though = null;
                }
            } else {
                var5 = var1.createTypedArrayList(EffectInfo.CREATOR);
                ShortVideoInfoImp.this.Though = null;
            }
        } else {
            ShortVideoInfoImp.this.Though = null;
            var1.setDataPosition(var2);
        }

        ShortVideoInfoImp.this.This = var1.readInt();
        ShortVideoInfoImp.this.thing = var1.readFloat();
        ShortVideoInfoImp.this.of = var1.readString();
        ShortVideoInfoImp.this.darkness = var1.readString();
        ShortVideoInfoImp.this.I = var1.readLong();
        ShortVideoInfoImp.this.acknowledge = var1.readFloat();
        ShortVideoInfoImp.this.mine = var1.readString();
        ShortVideoInfoImp.this.From = var1.readInt();
        ShortVideoInfoImp.this.The = var1.readByte() != 0;
        ShortVideoInfoImp.this.Tempest = var1.createTypedArrayList(Scene.CREATOR);
        int var10;
        if (var4 < 4) {
            var10 = ShortVideoInfoImp.this.Tempest.size();

            for (int var6 = 0; var6 < var10; ++var6) {
                List var7 = ((Scene) ShortVideoInfoImp.this.Tempest.get(var6)).getAllMedia();
                int var8 = var7.size();

                for (int var9 = 0; var9 < var8; ++var9) {
                    ((MediaObject) var7.get(var9)).setEffectInfos((ArrayList) null);
                }
            }
        }

        ShortVideoInfoImp.this.V = var1.createTypedArrayList(WordInfo.CREATOR);
        ShortVideoInfoImp.this.i = var1.createTypedArrayList(StickerInfo.CREATOR);
        ShortVideoInfoImp.this.thiss = (Music) var1.readParcelable(Music.class.getClassLoader());
        ShortVideoInfoImp.this.be = var1.readInt();
        ShortVideoInfoImp.this.madness = var1.readInt();
        ShortVideoInfoImp.this.there = var1.readInt();
        ShortVideoInfoImp.this.method = (UIConfiguration) var1.readParcelable(UIConfiguration.class.getClassLoader());
        ShortVideoInfoImp.this.in = (ExportConfiguration) var1.readParcelable(ExportConfiguration.class.getClassLoader());
        ShortVideoInfoImp.this.t = var1.readInt();
        ShortVideoInfoImp.this.Hamlet = var1.readInt();
        ShortVideoInfoImp.this.II = (VisualFilterConfig) var1.readParcelable(VisualFilterConfig.class.getClassLoader());
        ShortVideoInfoImp.this.ii = var1.readInt();
        ShortVideoInfoImp.this.What = var1.readByte() != 0;
        ShortVideoInfoImp.this.s = var1.createTypedArrayList(AudioInfo.CREATOR);
        if (var4 == -100) {
            var10 = var1.readInt();
        }

        ShortVideoInfoImp.this.a = var1.readInt();
    }

    public void writeToParcel(Parcel var1, int var2) {
        var1.writeString("181218shortInfoImp");
        var1.writeInt(4);
        var1.writeInt(ShortVideoInfoImp.this.yet);
        var1.writeString(ShortVideoInfoImp.this.is);
        var1.writeTypedList(ShortVideoInfoImp.this.Though);
        var1.writeInt(ShortVideoInfoImp.this.This);
        var1.writeFloat(ShortVideoInfoImp.this.thing);
        var1.writeString(ShortVideoInfoImp.this.of);
        var1.writeString(ShortVideoInfoImp.this.darkness);
        var1.writeLong(ShortVideoInfoImp.this.I);
        var1.writeFloat(ShortVideoInfoImp.this.acknowledge);
        var1.writeString(ShortVideoInfoImp.this.mine);
        var1.writeInt(ShortVideoInfoImp.this.From);
        var1.writeByte((byte) (ShortVideoInfoImp.this.The ? 1 : 0));
        var1.writeTypedList(ShortVideoInfoImp.this.Tempest);
        var1.writeTypedList(ShortVideoInfoImp.this.V);
        var1.writeTypedList(ShortVideoInfoImp.this.i);
        var1.writeParcelable(ShortVideoInfoImp.this.thiss, var2);
        var1.writeInt(ShortVideoInfoImp.this.be);
        var1.writeInt(ShortVideoInfoImp.this.madness);
        var1.writeInt(ShortVideoInfoImp.this.there);
        var1.writeParcelable(ShortVideoInfoImp.this.method, var2);
        var1.writeParcelable(ShortVideoInfoImp.this.in, var2);
        var1.writeInt(ShortVideoInfoImp.this.t);
        var1.writeInt(ShortVideoInfoImp.this.Hamlet);
        var1.writeParcelable(ShortVideoInfoImp.this.II, var2);
        var1.writeInt(ShortVideoInfoImp.this.ii);
        var1.writeByte((byte) (ShortVideoInfoImp.this.What ? 1 : 0));
        var1.writeTypedList(ShortVideoInfoImp.this.s);
        var1.writeInt(ShortVideoInfoImp.this.a);
    }

    public int describeContents() {
        return 0;
    }

    public float This() {
        return ShortVideoInfoImp.this.thing;
    }

    public int thing() {
        return ShortVideoInfoImp.this.This;
    }

    public int of() {
        return ShortVideoInfoImp.this.t;
    }

    public VisualFilterConfig darkness() {
        return ShortVideoInfoImp.this.II;
    }

    public boolean I() {
        return ShortVideoInfoImp.this.What;
    }

    public void This(int var1, float var2) {
        ShortVideoInfoImp.this.This = var1;
        ShortVideoInfoImp.this.thing = var2;
    }

    public void This(int var1, int var2, VisualFilterConfig var3) {
        ShortVideoInfoImp.this.t = var1;
        ShortVideoInfoImp.this.Hamlet = var2;
        ShortVideoInfoImp.this.II = var3;
    }

    public void This(int var1, boolean var2) {
        ShortVideoInfoImp.this.ii = var1;
        ShortVideoInfoImp.this.What = var2;
    }

    public String acknowledge() {
        return ShortVideoInfoImp.this.darkness;
    }

    public void This(long var1) {
        ShortVideoInfoImp.this.I = var1;
    }

    public void This(float var1) {
        ShortVideoInfoImp.this.acknowledge = var1;
    }

    public void This(String var1) {
        ShortVideoInfoImp.this.mine = var1;
    }

    public ArrayList<Scene> mine() {
        return ShortVideoInfoImp.this.Tempest;
    }

    public void This(ArrayList<Scene> var1) {
        ShortVideoInfoImp.this.Tempest = var1;
    }

    public ArrayList<WordInfo> From() {
        return ShortVideoInfoImp.this.V;
    }

    public void thing(ArrayList<WordInfo> var1) {
        ShortVideoInfoImp.this.V = var1;
    }

    public ArrayList<StickerInfo> The() {
        return ShortVideoInfoImp.this.i;
    }

    public void of(ArrayList<StickerInfo> var1) {
        ShortVideoInfoImp.this.i = var1;
    }

    public Music Tempest() {
        return ShortVideoInfoImp.this.thiss;
    }

    public void This(int var1, int var2, boolean var3, int var4, Music var5, String var6) {
        ShortVideoInfoImp.this.madness = var1;
        ShortVideoInfoImp.this.be = var2;
        ShortVideoInfoImp.this.The = var3;
        ShortVideoInfoImp.this.there = var4;
        ShortVideoInfoImp.this.thiss = var5;
        ShortVideoInfoImp.this.is = var6;
    }

    public int V() {
        return ShortVideoInfoImp.this.be;
    }

    public boolean i() {
        return ShortVideoInfoImp.this.The;
    }

    public int Though() {
        return ShortVideoInfoImp.this.there;
    }

    public UIConfiguration thisss() {
        return ShortVideoInfoImp.this.method;
    }

    public void This(UIConfiguration var1) {
        ShortVideoInfoImp.this.method = var1;
    }

    public ExportConfiguration be() {
        return ShortVideoInfoImp.this.in;
    }

    public void This(ExportConfiguration var1) {
        ShortVideoInfoImp.this.in = var1;
    }

    public int madness() {
        return ShortVideoInfoImp.this.Hamlet;
    }

    public int yet() {
        return ShortVideoInfoImp.this.ii;
    }

    public ArrayList<AudioInfo> there() {
        return ShortVideoInfoImp.this.s;
    }

    public void darkness(ArrayList<AudioInfo> var1) {
        ShortVideoInfoImp.this.s = var1;
    }

    public ArrayList<EffectInfo> is() {
        if (null == ShortVideoInfoImp.this.Though) {
            ShortVideoInfoImp.this.Though = new ArrayList();
        }

        return ShortVideoInfoImp.this.Though;
    }

    public void I(ArrayList<EffectInfo> var1) {
        ShortVideoInfoImp.this.Though = var1;
    }

    public int method() {
        return ShortVideoInfoImp.this.madness;
    }

    public int in() {
        return ShortVideoInfoImp.this.yet;
    }

    public void This(int var1) {
        ShortVideoInfoImp.this.yet = var1;
    }

    public String t() {
        return ShortVideoInfoImp.this.is;
    }

    public int Hamlet() {
        return 0;
    }

    public int getId() {
        return ShortVideoInfoImp.this.a;
    }

    public void thing(int var1) {
        ShortVideoInfoImp.this.a = var1;
    }

    public long getCreateTime() {
        return ShortVideoInfoImp.this.I;
    }

    public float getDuration() {
        return ShortVideoInfoImp.this.acknowledge;
    }

    public String getCover() {
        return ShortVideoInfoImp.this.mine;
    }

    public void II() {
        if (ShortVideoInfoImp.this.From != 1) {
            ShortVideoInfoImp.this.From = 1;
            ShortVideoInfoImp.this.darkness = importt.of(UUID.randomUUID().toString());
        }

        ShortVideoInfoImp.this.a();
    }

    private void This(MediaObject var1) {
        ArrayList var2 = var1.getEffectInfos();
        if (null != var2 && var2.size() > 0) {
            for (int var3 = 0; var3 < var2.size(); ++var3) {
                EffectInfo var4 = (EffectInfo) var2.get(var3);
                if (var4.getFilterId() != -1) {
                    var4.setTag(elsee.This().This(var4.getFilterId()));
                } else {
                    var4.setTag((Object) null);
                }
            }
        }

    }

    private void a() {
        File var2 = new File(ShortVideoInfoImp.this.darkness);
        if (!var2.exists()) {
            var2.mkdirs();
        }

        int var3 = ShortVideoInfoImp.this.Tempest.size();

        int var4;
        for (var4 = 0; var4 < var3; ++var4) {
            List var5 = ((Scene) ShortVideoInfoImp.this.Tempest.get(var4)).getAllMedia();
            if (null != var5 && var5.size() > 0) {
                int var6 = var5.size();

                for (int var7 = 0; var7 < var6; ++var7) {
                    MediaObject var8 = (MediaObject) var5.get(var7);
                    ShortVideoInfoImp.this.This(var8);
                    Object var9 = var8.getTag();
                    if (var9 instanceof VideoOb) {
                        VideoOb var10 = (VideoOb) var9;
                        if (var10.thing() != null) {
                            if (var10.thing().thing) {
                                MediaObject var11 = var8.moveToDraft(ShortVideoInfoImp.this.darkness);
                                var5.set(var7, var11);
                            } else {
                                ((VideoOb) var9).thing(ShortVideoInfoImp.this.darkness);
                            }
                        }
                    }
                }
            }
        }

        if (null != ShortVideoInfoImp.this.V && ShortVideoInfoImp.this.V.size() > 0) {
            var3 = ShortVideoInfoImp.this.V.size();

            for (var4 = 0; var4 < var3; ++var4) {
                WordInfo var12 = (WordInfo) ShortVideoInfoImp.this.V.get(var4);
                var12.there().moveToDraft(ShortVideoInfoImp.this.darkness);
            }
        }

        int var14;
        if (null != ShortVideoInfoImp.this.i && ShortVideoInfoImp.this.i.size() > 0) {
            var3 = ShortVideoInfoImp.this.i.size();

            for (var14 = 0; var14 < var3; ++var14) {
                StickerInfo var13 = (StickerInfo) ShortVideoInfoImp.this.i.get(var14);
                if (null != var13) {
                    var13.darkness(ShortVideoInfoImp.this.darkness);
                }
            }
        }

        if (null != ShortVideoInfoImp.this.s && ShortVideoInfoImp.this.s.size() > 0) {
            var3 = ShortVideoInfoImp.this.s.size();

            for (var14 = 0; var14 < var3; ++var14) {
                AudioInfo var15 = (AudioInfo) ShortVideoInfoImp.this.s.get(var14);
                if (null != var15) {
                    var15.This(ShortVideoInfoImp.this.darkness);
                }
            }
        }

    }

    public String toString() {
        return "ShortVideoInfoImp{basePath='" + ShortVideoInfoImp.this.darkness + '\'' + ", nCreateTime=" + ShortVideoInfoImp.this.I + ", nDuration=" + ShortVideoInfoImp.this.acknowledge + ", mCover='" + ShortVideoInfoImp.this.mine + '\'' + ", nVideoType=" + ShortVideoInfoImp.this.From + ", mSceneList=" + ShortVideoInfoImp.this.Tempest + ", mWordInfoList=" + ShortVideoInfoImp.this.V + ", mRSpecialInfos=" + ShortVideoInfoImp.this.i + ", mMusic=" + ShortVideoInfoImp.this.thiss + ", mMusicFactor=" + ShortVideoInfoImp.this.be + ", mMusicIndex=" + ShortVideoInfoImp.this.there + ", mUIConfiguration=" + ShortVideoInfoImp.this.method + ", mExportConfiguration=" + ShortVideoInfoImp.this.in + ", filterId=" + ShortVideoInfoImp.this.Hamlet + ", nMVId=" + ShortVideoInfoImp.this.ii + ", mAudioInfos=" + ShortVideoInfoImp.this.s + ", nId=" + ShortVideoInfoImp.this.a + '}';
    }

    public String ii() {
        Parcel var1 = Parcel.obtain();
        var1.setDataPosition(0);
        ShortVideoInfoImp.this.writeToParcel(var1, 0);
        byte[] var2 = var1.marshall();
        var1.recycle();
        return null != var2 ? Base64.encodeToString(var2, 0) : null;
    }

    public static ShortVideoInfoImp thing(String var0) {
        return TextUtils.isEmpty(var0) ? null : This(Base64.decode(var0, 0));
    }

    private static ShortVideoInfoImp This(byte[] var0) {
        if (var0 != null && var0.length != 0) {
            Parcel var1 = null;

            Object var3;
            try {
                var1 = Parcel.obtain();
                var1.unmarshall(var0, 0, var0.length);
                var1.setDataPosition(0);
                ShortVideoInfoImp var2 = (ShortVideoInfoImp) CREATOR.createFromParcel(var1);
                return var2;
            } catch (Exception var7) {
                var7.printStackTrace();
                var3 = null;
            } finally {
                if (null != var1) {
                    var1.recycle();
                }

            }

            return (ShortVideoInfoImp) var3;
        } else {
            return null;
        }
    }

    public void What() {
        voidd.deleteAll(ShortVideoInfoImp.this.darkness);
    }

    public boolean s() {
        boolean var1 = true;
        if (null != ShortVideoInfoImp.this.Tempest) {
            int var2 = ShortVideoInfoImp.this.Tempest.size();

            for (int var3 = 0; var3 < var2; ++var3) {
                Scene var4 = (Scene) ShortVideoInfoImp.this.Tempest.get(var3);
                if (null != var4) {
                    int var5 = var4.getAllMedia().size();

                    for (int var6 = 0; var6 < var5; ++var6) {
                        MediaObject var7 = (MediaObject) var4.getAllMedia().get(var6);
                        if (var7 != null) {
                            if (!voidd.isExist(var7.getMediaPath())) {
                                var1 = false;
                                Log.e("ShortVideoInfoImp", "isExit: " + var7.getMediaPath());
                                break;
                            }

                            Object var8 = var7.getTag();
                            if (null != var8 && var8 instanceof VideoOb) {
                                VideoOb var9 = (VideoOb) var8;
                                VideoObjectPack var10 = var9.thing();
                                if (var10 != null) {
                                    MediaObject var11 = var10.This;
                                    if (null != var11 && !voidd.isExist(var11.getMediaPath())) {
                                        Log.e("ShortVideoInfoImp", "isExit:revsereMedia: " + var11.getMediaPath());
                                        var1 = false;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        return var1;
    }
}

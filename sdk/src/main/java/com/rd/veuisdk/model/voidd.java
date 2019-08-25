package com.rd.veuisdk.model;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.database.Cursor;
import android.media.MediaMetadataRetriever;
import android.media.MediaPlayer;
import android.provider.MediaStore.Audio.Media;
import android.text.TextUtils;
import android.util.Log;

import com.rd.lib.utils.CoreUtils;
import com.rd.veuisdk.ifff.casee;
import com.rd.veuisdk.utils.importt;
import com.rd.veuisdk.utils.neww;
import com.rd.veuisdk.utils.publicc;

import java.io.File;
import java.io.IOException;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@SuppressLint({"NewApi", "DefaultLocale"})
public class voidd extends ArrayList<thisss> {
    private long This;
    private String thing;
    private Context of;
    private Object darkness;
    private Resources I;
    private HashSet<String> acknowledge;
    private String[] mine;
    private int From;
    private int The;
    private int Tempest;
    private boolean V;
    private String i;
    private File Though;
    private catchh thiss;

    public voidd() {
        voidd.this.This = 1L;
        voidd.this.thing = "MusicItems";
        voidd.this.acknowledge = new HashSet();
        voidd.this.mine = new String[]{"/ttpod/", "/qqmusic/", "/Baidu_music/", "/DUOMI/", "/kgmusic/"};
        voidd.this.From = 1;
        voidd.this.The = 2;
        voidd.this.Tempest = 3;
        voidd.this.Though = new File(publicc.This());
    }

    public voidd(Context var1) {
        this();
        voidd.this.of = var1;
    }

    @SuppressLint({"DefaultLocale"})
    public HashMap<Character, Integer> This(int var1, ArrayList<String> var2) {
        if (var1 == 1 && casee.This().of().size() <= 0) {
            voidd.this.This();
        } else {
            int var3;
            if (var1 == 2) {
                voidd.this.This();

                for (var3 = 0; var3 < voidd.this.mine.length; ++var3) {
                    voidd.this.This(new File(voidd.this.Though, voidd.this.mine[var3]));
                }
            } else if (var1 == 3) {
                for (var3 = 0; var3 < var2.size() && !voidd.this.V; ++var3) {
                    try {
                        File var4 = (new File((String) var2.get(var3))).getCanonicalFile();
                        if (!voidd.this.thing(var4.getAbsolutePath()) && !var4.getAbsolutePath().equals(voidd.this.i) && (!voidd.this.Though.getParentFile().equals(var4.getParentFile()) || voidd.this.Though.equals(var4))) {
                            voidd.this.i = var4.getAbsolutePath();
                            voidd.this.This(var4);
                        }
                    } catch (IOException var7) {
                        Log.w("MusicItems", "扫描路径异常：" + var7.getMessage());
                    }
                }
            }
        }

        if (!voidd.this.V) {
            ArrayList var8 = casee.This().of();
            Iterator var9 = var8.iterator();

            while (var9.hasNext()) {
                thisss var5 = (thisss) var9.next();
                var5.I(com.rd.veuisdk.utils.catchh.thing(var5.I()));
                if (voidd.this.of(var5.mine())) {
                    voidd.this.This(var5);
                }
            }
        }

        if (voidd.this.thiss != null) {
            voidd.this.thiss.This(voidd.this.V ? 0 : casee.This().thing());
        }

        Collections.sort(voidd.this, new voidd.doo());
        HashMap var10 = new HashMap();

        for (int var11 = 0; var11 < voidd.this.size(); ++var11) {
            Character var12 = ((thisss) voidd.this.get(var11)).From();
            Character var6 = var11 - 1 >= 0 ? ((thisss) voidd.this.get(var11 - 1)).From() : ' ';
            if (!var6.equals(var12)) {
                var10.put(var12, var11);
            }
        }

        return var10;
    }

    private void This() {
        Cursor var1 = voidd.this.of.getContentResolver().query(Media.EXTERNAL_CONTENT_URI, new String[]{"title", "duration", "artist", "_id", "_display_name", "_data"}, (String) null, (String[]) null, "title_key");
        voidd.this.darkness = new MediaMetadataRetriever();

        while (var1.moveToNext() && !voidd.this.V) {
            thisss var2 = new thisss();
            var2.This(var1.getInt(3));
            var2.darkness(var1.getString(0));
            var2.acknowledge(var1.getString(5));
            String var3 = var1.getString(2);
            if (!TextUtils.isEmpty(var3) && var3.contains("<unknown>")) {
                var3 = "";
            }

            var2.This(var3);
            var2.This(var1.getLong(1));
            if (var2.thing() == 0L) {
                voidd.this.This(var2, (File) null, false);
            }

            var2.This(true);
            if (voidd.this.of(var2.mine()) && var2.thing() >= 1000L) {
                casee.This().This(var2);
            }
        }

        var1.close();
    }

    private void This(File var1) {
        if (var1.exists() && !voidd.this.V) {
            if (var1.isFile() && !var1.isHidden()) {
                String var8 = null;

                try {
                    var8 = var1.getCanonicalPath().toLowerCase(Locale.getDefault());
                } catch (IOException var7) {
                    var7.printStackTrace();
                }

                if (voidd.this.thiss != null) {
                    voidd.this.thiss.This(var8);
                }

                if (voidd.this.of(var8)) {
                    thisss var3 = new thisss();
                    var3.darkness(var1.getName());
                    var3.acknowledge(var1.getAbsolutePath());
                    var3.This("");
                    voidd.this.This(var3, var1, false);
                    if (var3.thing() >= 1000L) {
                        casee.This().This(var3);
                    }
                }
            } else if (var1.isDirectory()) {
                File[] var2 = var1.listFiles();
                new File(var1, ".nomedia");
                if (var2 != null) {
                    for (int var4 = 0; var4 < var2.length; ++var4) {
                        if (voidd.this.V) {
                            return;
                        }

                        if (!voidd.this.thing(var2[var4].getAbsolutePath().toLowerCase()) && (!voidd.this.Though.getParentFile().equals(var2[var4].getParentFile()) || voidd.this.Though.equals(var2[var4]))) {
                            try {
                                File var5 = new File(var2[var4].getCanonicalPath());
                                if (!var5.getAbsolutePath().equals(voidd.this.i)) {
                                    voidd.this.i = var5.getAbsolutePath();
                                    voidd.this.This(var5);
                                }
                            } catch (IOException var6) {
                                Log.w("MusicItems", "扫描路径异常：" + var6.getMessage());
                            }
                        }
                    }
                }
            }

        }
    }

    private boolean thing(String var1) {
        return var1.indexOf(publicc.This() + "data/") != -1 || var1.indexOf("/sys/") != -1;
    }

    private void This(thisss var1, File var2, boolean var3) {
        if (null == var2) {
            var2 = new File(var1.mine());
        }

        if (var2.exists()) {
            try {
                if (null != voidd.this.darkness && var2.exists()) {
                    ((MediaMetadataRetriever) voidd.this.darkness).setDataSource(var2.getAbsolutePath());
                    if (!var3) {
                        var1.darkness(((MediaMetadataRetriever) voidd.this.darkness).extractMetadata(7));
                        var1.darkness(voidd.this.This(var1.I()));
                    }

                    var1.This((long) Integer.parseInt(((MediaMetadataRetriever) voidd.this.darkness).extractMetadata(9)));
                    return;
                }
            } catch (Exception var5) {
            }

            if (!var3) {
                try {
                    if (var2.getName().indexOf(46) >= 0) {
                        try {
                            String[] var4 = var2.getName().split(".");
                            if (null != var4 && var4.length > 0) {
                                var1.darkness(var4[0]);
                            } else {
                                var1.darkness(var2.getName());
                            }
                        } catch (Exception var6) {
                            var6.printStackTrace();
                            var1.darkness(var2.getName());
                        }
                    } else {
                        var1.darkness(var2.getName());
                    }
                } catch (Exception var7) {
                    var7.printStackTrace();
                    var1.darkness(var2.getName());
                }
            }

            var1.This((long) voidd.this.darkness(var2.getAbsolutePath()));
        }
    }

    public String This(String var1) {
        try {
            if (var1.equals(new String(var1.getBytes("ISO-8859-1"), "ISO-8859-1"))) {
                return new String(var1.getBytes("ISO-8859-1"), "GBK");
            }
        } catch (Exception var3) {
        }

        return var1;
    }

    private boolean of(String var1) {
        if (TextUtils.isEmpty(var1)) {
            return false;
        } else {
            File var2 = new File(var1);
            return com.rd.veuisdk.model.thisss.thing(var1) && var2.exists();
        }
    }

    private int darkness(String var1) {
        MediaPlayer var2 = new MediaPlayer();

        byte var4;
        try {
            var2.setDataSource(var1);
            var2.prepare();
            int var3 = var2.getDuration();
            return var3;
        } catch (Exception var8) {
            var4 = 0;
        } finally {
            var2.release();
            var2 = null;
        }

        return var4;
    }

    public voidd This(Context var1) {
        voidd.this.of = var1;
        String var2 = neww.This(voidd.this.of.getAssets(), "soundtrack/soundtrack.json");
        if (!TextUtils.isEmpty(var2)) {
            try {
                JSONArray var3 = new JSONArray(var2);
                int var4 = var3.length();

                for (int var6 = 0; var6 < var4; ++var6) {
                    JSONObject var5 = var3.getJSONObject(var6);
                    voidd.this.This("kxp", voidd.this, var5.getString("Caption"), "soundtrack/" + var5.getString("AssetName"), var6 + 1);
                }
            } catch (JSONException var7) {
                var7.printStackTrace();
                Log.e("MusicItems", "loadAssetsMusic->Json格式异常");
            }
        } else {
            Log.e("MusicItems", "解析内置音乐失败");
            voidd.this.This("kxp", voidd.this, "悦动", "soundtrack/1.mp3", 1);
            voidd.this.This("kxp", voidd.this, "励志", "soundtrack/3.mp3", 2);
            voidd.this.This("kxp", voidd.this, "浪漫", "soundtrack/5.mp3", 3);
            voidd.this.This("kxp", voidd.this, "旅行", "soundtrack/6.mp3", 4);
            voidd.this.This("kxp", voidd.this, "小清新", "soundtrack/9.mp3", 5);
            voidd.this.This("kxp", voidd.this, "小资", "soundtrack/10.mp3", 6);
            voidd.this.This("kxp", voidd.this, "时尚", "soundtrack/4.mp3", 7);
            voidd.this.This("kxp", voidd.this, "回忆", "soundtrack/7.mp3", 8);
            voidd.this.This("kxp", voidd.this, "轻松", "soundtrack/2.mp3", 9);
            voidd.this.This("kxp", voidd.this, "乡村", "soundtrack/8.mp3", 10);
            voidd.this.This("kxp", voidd.this, "悠闲", "soundtrack/11.mp3", 11);
        }

        return voidd.this;
    }

    private void This(String var1, voidd var2, String var3, String var4, int var5) {
        voidd.this.I = voidd.this.of.getResources();
        String var6 = var4;
        if (var4.contains("/")) {
            var6 = var4.substring(var4.lastIndexOf("/") + 1, var4.length());
        }

        String var7 = importt.thing(var1, var6);

        try {
            File var8 = new File(var7);
            if (var8.exists()) {
                long var9 = CoreUtils.getAssetResourceLen(voidd.this.I.getAssets(), var4);
                if (var9 != var8.length()) {
                    CoreUtils.assetRes2File(voidd.this.I.getAssets(), var4, var8.getAbsolutePath());
                }
            } else {
                CoreUtils.assetRes2File(voidd.this.I.getAssets(), var4, var8.getAbsolutePath());
            }

            if (var8.exists()) {
                thisss var12 = new thisss();
                var12.of(var4);
                var12.This((long) voidd.this.darkness(var8.getAbsolutePath()));
                if (var12.thing() < 0L) {
                    var12.This(0L);
                }

                var12.acknowledge(var8.getAbsolutePath());
                var12.darkness(var3);
                var2.This(var12);
            }
        } catch (IOException var11) {
            var11.printStackTrace();
        }

    }

    public boolean This(thisss var1) {
        return voidd.this.acknowledge.add(var1.mine()) ? super.add(var1) : false;
    }

    public void clear() {
        voidd.this.acknowledge.clear();
        super.clear();
    }

    public thisss This(int var1) {
        thisss var2 = (thisss) super.remove(var1);
        voidd.this.acknowledge.remove(var2.mine());
        return var2;
    }

    public void This(boolean var1) {
        voidd.this.V = var1;
    }

    public void This(catchh var1) {
        voidd.this.thiss = var1;
    }

    public static class doo implements Comparator<thisss> {
        private final Collator This = Collator.getInstance();

        public doo() {
        }

        public int This(thisss var1, thisss var2) {
            String var3 = var1.acknowledge();
            String var4 = var2.acknowledge();
            return this.This.compare(var3, var4);
        }

        @Override
        public int compare(thisss obj1, thisss obj2) {
            if (obj1 == obj2) {
                return 0;
            }
            if (obj1 == null) {
                return -1;
            }
            if (obj2 == null) {
                return 1;
            }
            return 0;
        }
    }
}

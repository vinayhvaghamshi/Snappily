package com.rd.veuisdk.ifff;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;

import com.rd.veuisdk.model.thisss;
import com.rd.veuisdk.utils.publicc;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;

public class casee {
    private static casee This = null;
    private int thing;
    private int of;
    private doo darkness;

    private casee() {
    }

    public static casee This() {
        if (null == This) {
            This = new casee();
        }

        return This;
    }

    public int thing() {
        return this.thing;
    }

    public void This(Context var1) {
        this.darkness = new doo(var1.getApplicationContext());
    }

    public static void This(SQLiteDatabase var0) {
        String var1 = "CREATE TABLE sd_music_list (_id INTEGER PRIMARY KEY ,_title TEXT NOT NULL,_art TEXT NOT NULL,_duration TEXT,_play_path TEXT NOT NULL)";
        var0.execSQL("DROP TABLE IF EXISTS sd_music_list");
        var0.execSQL(var1);
    }

    public boolean This(thisss var1) {
        if (null == this.darkness) {
            return false;
        } else if (this.thing(var1)) {
            return false;
        } else {
            SQLiteDatabase var2 = this.darkness.getWritableDatabase();
            ContentValues var3 = new ContentValues();
            String var4 = var1.I();
            if (var4.lastIndexOf(".") != -1) {
                var4 = var4.substring(0, var4.lastIndexOf("."));
            }

            int var5 = var1.mine().hashCode();
            var3.put("_id", var5);
            var3.put("_title", var4);
            var3.put("_art", var1.This());
            var3.put("_duration", var1.thing() + "");
            var3.put("_play_path", var1.mine());
            boolean var6 = var2.replace("sd_music_list", "_id = " + var5, var3) > 0L;
            if (var6) {
                ++this.thing;
            }

            return var6;
        }
    }

    public boolean This(int var1) {
        SQLiteDatabase var2 = this.darkness.getWritableDatabase();
        String var3 = "_id=?";
        String[] var4 = new String[]{String.valueOf(var1)};
        boolean var5 = var2.delete("sd_music_list", "_id=?", var4) > 0;
        return var5;
    }

    public boolean thing(thisss var1) {
        SQLiteDatabase var2 = this.darkness.getWritableDatabase();
        Cursor var3 = var2.query("sd_music_list", (String[]) null, "_play_path = ?", new String[]{String.valueOf(var1.mine())}, (String) null, (String) null, (String) null);
        boolean var4 = var3.getCount() > 0;
        var3.close();
        return var4;
    }

    public ArrayList<thisss> of() {
        SQLiteDatabase var1 = this.darkness.getReadableDatabase();
        Cursor var2 = var1.query("sd_music_list", (String[]) null, (String) null, (String[]) null, (String) null, (String) null, (String) null);
        ArrayList var3 = new ArrayList();
        if (var2 != null) {
            while (true) {
                if (!var2.moveToNext()) {
                    var2.close();
                    this.thing = var3.size() - this.of;
                    if (this.thing < 0) {
                        this.thing = 0;
                    }

                    this.of = var3.size();
                    break;
                }

                thisss var4 = new thisss();
                var4.This(var2.getInt(0));
                var4.darkness(var2.getString(1));
                String var5 = var2.getString(2);
                if (!TextUtils.isEmpty(var5) && var5.contains("<unknown>")) {
                    var5 = "";
                }

                var4.This(var5);
                var4.This(var2.getLong(3));
                var4.acknowledge(var2.getString(4));
                if (this.of(var4)) {
                    var3.add(var4);
                }
            }
        }

        return var3;
    }

    private boolean of(thisss var1) {
        if (var1 != null && var1.mine() != null) {
            File var2 = new File(var1.mine());
            if (!var2.exists() || var2.length() == 0L) {
                if (var2.exists() && var2.length() == 0L) {
                    var2.delete();
                }

                int var3 = publicc.This().length();
                if (var1.mine().length() > var3) {
                    String var4 = var1.mine().substring(0, var3);
                    String var5 = var1.mine().substring(var3);
                    var4 = var4.endsWith("/") ? var4 : var4 + "/";
                    var5 = var5.startsWith("/") ? var5.substring(0, var5.length() - 1) : var5;
                    Iterator var6 = publicc.thing().iterator();

                    while (var6.hasNext()) {
                        String var7 = (String) var6.next();
                        String var8 = var7.endsWith("/") ? var7 : var7 + "/";
                        if (!var4.equals(var8)) {
                            var2 = new File(var8, var5);
                            break;
                        }
                    }
                }

                if (!var2.exists() || var2.length() == 0L) {
                    this.This(var1.darkness());
                    return false;
                }

                if (!this.This((long) var1.darkness(), var2.getAbsolutePath()) || var1.thing() < 1000L) {
                    return false;
                }

                var1.This(var2.getAbsolutePath().hashCode());
                var1.acknowledge(var2.getAbsolutePath());
            }

            return true;
        } else {
            return false;
        }
    }

    private boolean This(long var1, String var3) {
        SQLiteDatabase var4 = this.darkness.getWritableDatabase();
        ContentValues var5 = new ContentValues();
        var5.put("_id", var3.hashCode());
        var5.put("_play_path", var3);

        try {
            boolean var6 = var4.update("sd_music_list", var5, "_id = ? ", new String[]{String.valueOf(var1)}) > 0;
            return var6;
        } catch (Exception var7) {
            var7.printStackTrace();
            return false;
        }
    }

    public void darkness() {
        if (null != this.darkness) {
            this.darkness.close();
            this.darkness = null;
        }

        This = null;
    }
}

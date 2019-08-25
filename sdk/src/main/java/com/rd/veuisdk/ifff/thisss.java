package com.rd.veuisdk.ifff;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;

import com.rd.veuisdk.model.nativee;

import java.io.File;
import java.util.ArrayList;

public class thisss {
    private static thisss This = null;
    private doo thing;

    private thisss() {
    }

    public static thisss This() {
        if (null == This) {
            This = new thisss();
        }

        return This;
    }

    public static void This(SQLiteDatabase var0) {
        try {
            var0.execSQL("DROP TABLE IF EXISTS web_music_list");
            String var1 = "CREATE TABLE web_music_list (_m_id LONG PRIMARY KEY,_url TEXT ,_localpath  TEXT ,_art TEXT ,_musicname TEXT ,_download_time LONG DEFAULT  0 ,_duration LONG DEFAULT  0)";
            var0.execSQL(var1);
        } catch (Exception var2) {
            var2.printStackTrace();
        }

    }

    public void This(Context var1) {
        this.thing = new doo(var1.getApplicationContext());
    }

    public boolean This(long var1) {
        if (null == this.thing) {
            return false;
        } else {
            SQLiteDatabase var3 = this.thing.getWritableDatabase();
            if (null == var3) {
                return false;
            } else {
                boolean var4 = var3.delete("web_music_list", "_m_id = ? ", new String[]{Long.toString(var1)}) > 0;
                return var4;
            }
        }
    }

    public ArrayList<nativee> thing() {
        ArrayList var1 = new ArrayList();
        if (null == this.thing) {
            return var1;
        } else {
            SQLiteDatabase var2 = this.thing.getWritableDatabase();
            if (null == var2) {
                return var1;
            } else {
                Cursor var3 = var2.query("web_music_list", (String[]) null, (String) null, (String[]) null, (String) null, (String) null, "_download_time desc ");
                if (var3 != null) {
                    while (var3.moveToNext()) {
                        nativee var4 = new nativee();
                        this.This(var4, var3);
                        if (this.This(var4)) {
                            var1.add(var4);
                        }
                    }

                    var3.close();
                }

                return var1;
            }
        }
    }

    private void This(nativee var1, Cursor var2) {
        var1.This(var2.getLong(0));
        var1.thing(var2.getString(1));
        var1.of(var2.getString(2));
        var1.darkness(var2.getString(3));
        var1.This(var2.getString(4));
        var1.thing(var2.getLong(6));
    }

    public boolean This(nativee var1) {
        if (var1 != null && !TextUtils.isEmpty(var1.darkness())) {
            File var2 = new File(var1.darkness());
            if ((!var2.exists() || var2.length() == 0L) && var2.exists() && var2.length() == 0L) {
                var2.delete();
                this.This(var1.This());
                return false;
            } else {
                return true;
            }
        } else {
            return false;
        }
    }

    public void of() {
        if (null != this.thing) {
            this.thing.close();
        }

        This = null;
    }
}

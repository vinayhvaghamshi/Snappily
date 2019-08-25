package com.rd.veuisdk.ifff;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;

import com.rd.veuisdk.model.importt;

import java.io.File;
import java.util.HashMap;

public class intt {
    private doo This;
    private static intt thing = null;
    private HashMap<String, String> of = new HashMap();

    private intt() {
    }

    public static void This(SQLiteDatabase var0) {
        String var1 = "CREATE TABLE filterInfo (_index INTEGER PRIMARY KEY,_url TEXT  ,_LOCAL TEXT ,_name TEXT ,_timeunix LONG  )";
        var0.execSQL("DROP TABLE IF EXISTS filterInfo");
        var0.execSQL(var1);
    }

    public static intt This() {
        if (null == thing) {
            thing = new intt();
        }

        return thing;
    }

    public void This(Context var1) {
        this.This = new doo(var1.getApplicationContext());
    }

    public long This(importt var1) {
        SQLiteDatabase var2 = this.This.getWritableDatabase();

        try {
            this.This(var2, var1.of());
            ContentValues var3 = new ContentValues();
            var3.put("_url", var1.of());
            var3.put("_LOCAL", var1.From());
            var3.put("_name", var1.darkness());
            var3.put("_timeunix", var1.mine());
            long var4 = var2.replace("filterInfo", "_url =  " + var1.of(), var3);
            var2.close();
            return var4;
        } catch (Exception var6) {
            var6.printStackTrace();
            return -1L;
        }
    }

    public synchronized importt This(String var1) {
        if (this.This == null) {
            return null;
        } else {
            SQLiteDatabase var2 = this.This.getWritableDatabase();
            Cursor var3 = var2.query("filterInfo", (String[]) null, "_url = ? ", new String[]{var1}, (String) null, (String) null, (String) null);

            try {
                importt var4 = null;
                if (null != var3 && !var3.isClosed()) {
                    if (var3.moveToFirst()) {
                        var4 = new importt(var3.getString(var3.getColumnIndex("_url")), "", var3.getString(var3.getColumnIndex("_name")), var3.getString(var3.getColumnIndex("_LOCAL")), var3.getLong(var3.getColumnIndex("_timeunix")));
                        if (!TextUtils.isEmpty(var4.From())) {
                            File var5 = new File(var4.From());
                            if (null == var5 || !var5.exists()) {
                                var4.of("");
                            }
                        }
                    }

                    var3.close();
                }

                var2.close();
                return var4;
            } catch (Exception var6) {
                var6.printStackTrace();
                return null;
            }
        }
    }

    private int This(SQLiteDatabase var1, String var2) {
        return var1.delete("filterInfo", "_url = ?", new String[]{var2});
    }

    public int thing(String var1) {
        SQLiteDatabase var2 = this.This.getWritableDatabase();
        int var3 = this.This(var2, var1);
        var2.close();
        return var3;
    }

    public void thing() {
        if (null != this.This) {
            this.This.close();
            this.This = null;
        }

        thing = null;
        this.of.clear();
    }
}

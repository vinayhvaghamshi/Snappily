package com.rd.veuisdk.ifff;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;

import com.rd.veuisdk.model.floatt;
import com.rd.veuisdk.utils.voidd;

import java.util.ArrayList;

public class charr {
    private doo This;
    private static charr thing = null;

    private charr() {
    }

    public static void This(SQLiteDatabase var0) {
        String var1 = "CREATE TABLE special (_index INTEGER PRIMARY KEY,_code TEXT NOT NULL,_caption TEXT   ,_local TEXT ,_timeunix LONG  ,_customApi INTEGER ,_icon TEXT )";
        var0.execSQL("DROP TABLE IF EXISTS special");
        var0.execSQL(var1);
    }

    public static charr This() {
        if (null == thing) {
            thing = new charr();
        }

        return thing;
    }

    public void This(Context var1) {
        this.This = new doo(var1.getApplicationContext());
    }

    public void This(floatt var1) {
        SQLiteDatabase var2 = this.This.getWritableDatabase();
        this.This(var1, var2);
    }

    private void This(floatt var1, SQLiteDatabase var2) {
        ContentValues var3 = new ContentValues();
        var3.put("_caption", var1.of);
        var3.put("_code", var1.thing);
        var3.put("_index", var1.This);
        var3.put("_customApi", var1.thing() ? 1 : 0);
        var3.put("_timeunix", var1.acknowledge);
        var3.put("_icon", var1.darkness);
        if (!TextUtils.isEmpty(var1.I)) {
            var3.put("_local", var1.I);
        }

        var2.replace("special", "_index =  " + var1.This, var3);
    }

    public void This(ArrayList<floatt> var1) {
        int var2 = var1.size();
        SQLiteDatabase var3 = this.This.getWritableDatabase();
        var3.beginTransaction();

        for (int var4 = 0; var4 < var2; ++var4) {
            this.This((floatt) var1.get(var4), var3);
        }

        var3.setTransactionSuccessful();
        var3.endTransaction();
    }

    public ArrayList<floatt> This(boolean var1) {
        ArrayList var2 = new ArrayList();
        SQLiteDatabase var3 = this.This.getReadableDatabase();
        Cursor var4 = var3.query("special", (String[]) null, "_customApi = ? ", new String[]{Integer.toString(var1 ? 1 : 0)}, (String) null, (String) null, "_index asc");
        if (null != var4) {
            floatt var5 = null;

            while (var4.moveToNext()) {
                var5 = new floatt(var1, false);
                var5.This = var4.getInt(var4.getColumnIndex("_index"));
                var5.thing = var4.getString(var4.getColumnIndex("_code"));
                var5.of = var4.getString(var4.getColumnIndex("_caption"));
                var5.I = var4.getString(var4.getColumnIndex("_local"));
                var5.acknowledge = var4.getLong(var4.getColumnIndex("_timeunix"));
                var5.darkness = var4.getString(var4.getColumnIndex("_icon"));
                var5.would = com.rd.veuisdk.utils.casee.doo.thing;
                if (!TextUtils.isEmpty(var5.I)) {
                    if (voidd.isExist(var5.I)) {
                        var5.mine = true;
                        var2.add(var5);
                    } else {
                        var5.mine = false;
                        var5.I = "";
                        var2.add(var5);
                    }
                } else {
                    var2.add(var5);
                }
            }

            var4.close();
        }

        return var2;
    }

    private int This(String var1, long var2) {
        SQLiteDatabase var4 = this.This.getWritableDatabase();
        return this.This(var4, var1, var2);
    }

    private int This(SQLiteDatabase var1, String var2, long var3) {
        return var1.delete("special", "_caption = ? and _timeunix = ? ", new String[]{var2, Long.toString(var3)});
    }

    public boolean This(floatt var1, floatt var2) {
        if (null != var1 && null != var2 && var1.of.equals(var2.of) && var1.acknowledge > var2.acknowledge) {
            return this.This(var1.of, var2.acknowledge) > 0;
        } else {
            return false;
        }
    }

    public void thing() {
        if (null != this.This) {
            this.This.close();
            this.This = null;
        }

        thing = null;
    }
}

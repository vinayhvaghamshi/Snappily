package com.rd.veuisdk.ifff;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import android.util.Log;

import com.rd.veuisdk.model.floatt;
import com.rd.veuisdk.utils.voidd;

import java.util.ArrayList;

public class elsee {
    private doo This;
    private static elsee thing = null;
    private Context of;

    private elsee() {
    }

    public static void This(SQLiteDatabase var0) {
        String var1 = "CREATE TABLE sub (_index INTEGER PRIMARY KEY,_code TEXT NOT NULL,_caption TEXT  ,_LOCAL TEXT ,_timeunix LONG ,_customApi INTEGER ,_icon TEXT  )";
        var0.execSQL("DROP TABLE IF EXISTS sub");
        var0.execSQL(var1);
    }

    public static elsee This() {
        if (null == thing) {
            thing = new elsee();
        }

        return thing;
    }

    public void This(Context var1) {
        this.of = var1;
        this.This = new doo(this.of.getApplicationContext());
    }

    public SQLiteDatabase thing() {
        if (null == this.This) {
            this.This = new doo(this.of.getApplicationContext());
        }

        return this.This.getWritableDatabase();
    }

    public void This(floatt var1) {
        SQLiteDatabase var2 = this.thing();
        this.This(var1, var2);
    }

    private void This(floatt var1, SQLiteDatabase var2) {
        ContentValues var3 = new ContentValues();
        var3.put("_caption", var1.of);
        var3.put("_code", var1.thing);
        var3.put("_timeunix", var1.acknowledge);
        var3.put("_customApi", var1.thing() ? 1 : 0);
        var3.put("_index", var1.This);
        var3.put("_icon", var1.darkness);
        if (!TextUtils.isEmpty(var1.I)) {
            var3.put("_LOCAL", var1.I);
        }

        var2.replace("sub", "_index =  " + var1.This, var3);
    }

    public void This(ArrayList<floatt> var1) {
        int var2 = var1.size();
        SQLiteDatabase var3 = this.thing();
        var3.beginTransaction();

        for (int var4 = 0; var4 < var2; ++var4) {
            this.This((floatt) var1.get(var4), var3);
        }

        var3.setTransactionSuccessful();
        var3.endTransaction();
    }

    public ArrayList<floatt> This(boolean var1) {
        ArrayList var2 = new ArrayList();
        SQLiteDatabase var3 = this.thing();
        Cursor var4 = var3.query("sub", (String[]) null, "_customApi = ? ", new String[]{Integer.toString(var1 ? 1 : 0)}, (String) null, (String) null, "_index asc ");
        if (null != var4) {
            while (var4.moveToNext()) {
                floatt var5 = new floatt(var1, true);
                var5.This = var4.getInt(0);
                var5.thing = var4.getString(1);
                var5.of = var4.getString(2);
                var5.I = var4.getString(3);
                var5.acknowledge = var4.getLong(4);
                var5.darkness = var4.getString(6);

//                Log.d("Secret",var5.This+" and "+var5.thing+" and "+var5.of+" and "+var5.I+" and "+var5.acknowledge+" and "+var5.darkness+" ");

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
        }

        return var2;
    }

    private int This(String var1, long var2) {
        SQLiteDatabase var4 = this.thing();
        return this.This(var4, var1, var2);
    }

    private int This(SQLiteDatabase var1, String var2, long var3) {
        return var1.delete("sub", "_caption = ? and _timeunix = ? ", new String[]{var2, Long.toString(var3)});
    }

    public boolean This(floatt var1, floatt var2) {
        if (null != var1 && null != var2 && var1.of.equals(var2.of) && var1.acknowledge > var2.acknowledge) {
            return this.This(var1.of, var2.acknowledge) > 0;
        } else {
            return false;
        }
    }

    public void of() {
        if (null != this.This) {
            this.This.close();
            this.This = null;
        }

        thing = null;
    }
}

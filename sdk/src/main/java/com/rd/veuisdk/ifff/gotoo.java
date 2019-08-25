package com.rd.veuisdk.ifff;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;

import com.rd.veuisdk.model.doublee;
import com.rd.veuisdk.utils.voidd;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;

public class gotoo {
    private doo This;
    private static gotoo thing = null;
    private HashMap<String, String> of = new HashMap();

    private gotoo() {
    }

    public static void This(SQLiteDatabase var0) {
        String var1 = "CREATE TABLE font (_index INTEGER PRIMARY KEY,_code TEXT NOT NULL,_url TEXT  ,_LOCAL TEXT ,_timeunix LONG ,_customApi INTEGER ,_icon TEXT )";
        var0.execSQL("DROP TABLE IF EXISTS font");
        var0.execSQL(var1);
    }

    public static gotoo This() {
        if (null == thing) {
            thing = new gotoo();
        }

        return thing;
    }

    public void This(Context var1) {
        if (null == this.This) {
            this.This = new doo(var1.getApplicationContext());
        }

    }

    public doo thing() {
        return this.This;
    }

    public void This(ArrayList<doublee> var1) {
        SQLiteDatabase var2 = this.This.getWritableDatabase();
        var2.beginTransaction();
        int var3 = var1.size();

        for (int var5 = 0; var5 < var3; ++var5) {
            doublee var4 = (doublee) var1.get(var5);
            ContentValues var6 = new ContentValues();
            var6.put("_url", var4.thing);
            var6.put("_code", var4.This);
            var6.put("_icon", var4.darkness);
            var6.put("_customApi", var4.From ? 1 : 0);
            var6.put("_index", var4.mine);
            var6.put("_LOCAL", var4.of);
            var6.put("_timeunix", var4.acknowledge);
            var2.replace("font", "_url =  " + var4.thing, var6);
        }

        var2.setTransactionSuccessful();
        var2.endTransaction();
    }

    public long This(doublee var1) {
        SQLiteDatabase var2 = this.This.getWritableDatabase();
        ContentValues var3 = new ContentValues();
        var3.put("_url", var1.thing);
        var3.put("_code", var1.This);
        var3.put("_index", var1.mine);
        var3.put("_icon", var1.darkness);
        var3.put("_customApi", var1.From ? 1 : 0);
        var3.put("_timeunix", var1.acknowledge);
        var3.put("_LOCAL", var1.of);
        return var2.replace("font", "_url =  " + var1.thing, var3);
    }

    public ArrayList<doublee> This(boolean var1) {
        ArrayList var2 = new ArrayList();
        if (this.This == null) {
            return null;
        } else {
            SQLiteDatabase var3 = this.This.getReadableDatabase();
            Cursor var4 = var3.query("font", (String[]) null, "_customApi = ? ", new String[]{Integer.toString(var1 ? 1 : 0)}, (String) null, (String) null, "_index asc ");
            if (null != var4) {
                doublee var5 = null;

                while (var4.moveToNext()) {
                    var5 = new doublee();
                    var5.This = var4.getString(var4.getColumnIndex("_code"));
                    var5.thing = var4.getString(var4.getColumnIndex("_url"));
                    var5.acknowledge = var4.getLong(var4.getColumnIndex("_timeunix"));
                    var5.mine = var4.getInt(var4.getColumnIndex("_index"));
                    var5.of = var4.getString(var4.getColumnIndex("_LOCAL"));
                    var5.darkness = var4.getString(var4.getColumnIndex("_icon"));
                    var5.From = var4.getInt(var4.getColumnIndex("_customApi")) == 1;
                    if (voidd.isExist(var5.of)) {
                        var2.add(var5);
                    } else {
                        var5.of = "";
                        var2.add(var5);
                    }
                }

                var4.close();
            }

            return var2;
        }
    }

    public synchronized String This(String var1) {
        if (this.of.containsKey(var1)) {
            return (String) this.of.get(var1);
        } else {
            String var2 = null;
            if (this.This == null) {
                return null;
            } else if (TextUtils.isEmpty(var1)) {
                return null;
            } else {
                SQLiteDatabase var3 = this.This.getWritableDatabase();
                Cursor var4 = var3.query("font", new String[]{"_LOCAL"}, "_code = ? ", new String[]{var1}, (String) null, (String) null, (String) null);

                try {
                    if (null != var4 && !var4.isClosed()) {
                        if (var4.moveToFirst()) {
                            var2 = var4.getString(0);
                        }

                        var4.close();
                    }

                    var3.close();
                } catch (Exception var6) {
                    var6.printStackTrace();
                }

                if (!TextUtils.isEmpty(var2) && !voidd.isExist(var2)) {
                    var2 = null;
                }

                this.of.put(var1, var2);
                return var2;
            }
        }
    }

    private int This(SQLiteDatabase var1, String var2) {
        return var1.delete("font", "_url = ?", new String[]{var2});
    }

    private int thing(String var1) {
        SQLiteDatabase var2 = this.This.getWritableDatabase();
        return this.This(var2, var1);
    }

    public boolean This(doublee var1, doublee var2) {
        if (null != var1 && null != var2 && var1.thing.equals(var2.thing) && var1.acknowledge > var2.acknowledge) {
            if (!TextUtils.isEmpty(var2.of)) {
                File var3 = new File(var2.of);
                if (voidd.isExist(var3.getAbsolutePath())) {
                    voidd.deleteAll(var3);
                }
            }

            return this.thing(var1.thing) > 0;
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
        this.of.clear();
    }
}

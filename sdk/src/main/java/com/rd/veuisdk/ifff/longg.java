package com.rd.veuisdk.ifff;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;

import com.rd.veuisdk.model.whilee;

import java.io.File;
import java.util.HashMap;

public class longg {
    private doo This;
    private static longg thing = null;
    private HashMap<String, String> of = new HashMap();

    private longg() {
    }

    public static void This(SQLiteDatabase var0) {
        String var1 = "CREATE TABLE transitionInfo (_index INTEGER PRIMARY KEY,_url TEXT   ,_LOCAL TEXT ,_name TEXT ,_timeunix LONG  )";
        var0.execSQL("DROP TABLE IF EXISTS transitionInfo");
        var0.execSQL(var1);
    }

    public static longg This() {
        if (null == thing) {
            thing = new longg();
        }

        return thing;
    }

    public void This(Context var1) {
        this.This = new doo(var1.getApplicationContext());
    }

    public long This(whilee var1) {
        SQLiteDatabase var2 = this.This.getWritableDatabase();
        ContentValues var3 = new ContentValues();
        var3.put("_url", var1.of());
        var3.put("_LOCAL", var1.From());
        var3.put("_name", var1.darkness());
        var3.put("_timeunix", var1.mine());

        try {
            var2.delete("transitionInfo", "_url = ? ", new String[]{var1.of()});
            return var2.replace("transitionInfo", "_url =  " + var1.of(), var3);
        } catch (Exception var5) {
            var5.printStackTrace();
            return -1L;
        }
    }

    public synchronized whilee This(String var1) {
        if (this.This == null) {
            return null;
        } else {
            SQLiteDatabase var2 = this.This.getWritableDatabase();
            Cursor var3 = var2.query("transitionInfo", (String[]) null, "_url = ? ", new String[]{var1}, (String) null, (String) null, (String) null);

            try {
                whilee var4 = null;
                if (null != var3 && !var3.isClosed()) {
                    if (var3.moveToFirst()) {
                        var4 = new whilee(var3.getString(var3.getColumnIndex("_url")), "", var3.getString(var3.getColumnIndex("_name")), var3.getString(var3.getColumnIndex("_LOCAL")), var3.getLong(var3.getColumnIndex("_timeunix")));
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

    public void thing() {
        if (null != this.This) {
            this.This.close();
            this.This = null;
        }

        thing = null;
        this.of.clear();
    }
}

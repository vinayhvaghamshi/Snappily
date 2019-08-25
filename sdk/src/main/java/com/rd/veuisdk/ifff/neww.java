package com.rd.veuisdk.ifff;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

public class neww {
    private static neww This = null;
    private doo thing;

    private neww() {
    }

    public static neww This() {
        if (null == This) {
            This = new neww();
        }

        return This;
    }

    public static void This(SQLiteDatabase var0) {
        try {
            var0.execSQL("DROP TABLE IF EXISTS music_history_cloud");
            String var1 = "CREATE TABLE music_history_cloud (_m_id LONG ,_musicname TEXT ,_duration LONG DEFAULT  0, _localpath text  PRIMARY KEY)";
            var0.execSQL(var1);
        } catch (Exception var2) {
            var2.printStackTrace();
        }

    }

    public void This(Context var1) {
        if (null == this.thing) {
            this.thing = new doo(var1.getApplicationContext());
        }

    }

    public boolean This(String var1, String var2, long var3) {
        SQLiteDatabase var5 = this.thing.getWritableDatabase();
        String var6 = "select  _m_id from music_history_cloud   order by _m_id desc limit 0,9";
        Cursor var7 = var5.rawQuery(var6, (String[]) null);
        long var8 = 0L;
        if (var7 != null) {
            if (var7.moveToLast()) {
                var8 = var7.getLong(0);
            }

            var7.close();
            if (var8 != 0L) {
                var5.delete("music_history_cloud", "_m_id < " + var8, (String[]) null);
            }
        }

        ContentValues var10 = new ContentValues();
        var10.put("_m_id", System.currentTimeMillis());
        var10.put("_localpath", var1);
        var10.put("_musicname", var2);
        var10.put("_duration", var3);
        boolean var11 = var5.replace("music_history_cloud", (String) null, var10) > 0L;
        return var11;
    }

    public void thing() {
        if (null != this.thing) {
            this.thing.close();
            this.thing = null;
        }

        This = null;
    }
}

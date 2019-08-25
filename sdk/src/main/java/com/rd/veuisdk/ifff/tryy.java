package com.rd.veuisdk.ifff;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;

import com.rd.veuisdk.model.longg;
import com.rd.veuisdk.utils.thisss;

import java.io.File;
import java.util.ArrayList;

public class tryy {
    private static tryy This = null;
    private doo thing;

    private tryy() {
    }

    public static tryy This() {
        if (null == This) {
            This = new tryy();
        }

        return This;
    }

    public static void This(SQLiteDatabase var0) {
        try {
            var0.execSQL("DROP TABLE IF EXISTS music_history");
            String var1 = "CREATE TABLE music_history (_m_id LONG ,_musicname TEXT ,_duration LONG DEFAULT  0, _localpath text  PRIMARY KEY)";
            var0.execSQL(var1);
        } catch (Exception var2) {
            var2.printStackTrace();
        }

    }

    public boolean This(long var1) {
        SQLiteDatabase var3 = this.thing.getWritableDatabase();
        return var3.delete("music_history", "_m_id = ? ", new String[]{Long.toString(var1)}) > 0;
    }

    public ArrayList<com.rd.veuisdk.model.tryy> thing() {
        ArrayList var1 = new ArrayList();

        try {
            SQLiteDatabase var2 = this.thing.getReadableDatabase();
            Cursor var3 = var2.query("music_history", (String[]) null, (String) null, (String[]) null, (String) null, (String) null, "_m_id desc ");
            if (var3 != null) {
                while (var3.moveToNext()) {
                    longg var4 = new longg();
                    this.This(var4, var3);
                    if (this.This((com.rd.veuisdk.model.tryy) var4)) {
                        var1.add(var4);
                    }
                }

                var3.close();
            }
        } catch (Exception var5) {
            thisss.thing(this.toString() + "queryAll:" + var5.getMessage());
        }

        return var1;
    }

    private void This(longg var1, Cursor var2) {
        var1.This(var2.getLong(0));
        var1.thing(var2.getString(1));
        var1.This(var2.getInt(2));
        var1.This(var2.getString(3));
    }

    public boolean This(com.rd.veuisdk.model.tryy var1) {
        if (var1 != null && !TextUtils.isEmpty(var1.This())) {
            File var2 = new File(var1.This());
            boolean var3 = var2.exists();
            long var4 = 0L;
            if (var3 && (var4 = var2.length()) != 0L) {
                return true;
            } else {
                if (var3 && var4 == 0L) {
                    var2.delete();
                    this.This(var1.darkness());
                }

                return false;
            }
        } else {
            return false;
        }
    }

    public void of() {
        if (null != this.thing) {
            this.thing.close();
            this.thing = null;
        }

        This = null;
    }
}

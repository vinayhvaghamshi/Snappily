package com.rd.veuisdk.ifff;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.rd.veuisdk.model.iff;
import com.rd.veuisdk.model.neww;
import com.rd.veuisdk.utils.voidd;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class forr {
    private doo This;
    private static volatile forr thing = null;
    private HashMap<String, String> of = new HashMap();

    private forr() {
    }

    public static void This(SQLiteDatabase var0) {
        String var1 = "CREATE TABLE effectinfo (_index INTEGER PRIMARY KEY,_url TEXT  ,_local TEXT ,_name TEXT ,_timeunix LONG  )";
        var0.execSQL("DROP TABLE IF EXISTS effectinfo");
        var0.execSQL(var1);
    }

    public static forr This() {
        if (null == thing) {
            Class var0 = forr.class;
            synchronized (forr.class) {
                if (null == thing) {
                    thing = new forr();
                }
            }
        }

        return thing;
    }

    public void This(Context var1) {
        this.This = new doo(var1.getApplicationContext());
    }

    public long This(neww var1) {
        SQLiteDatabase var2 = this.This.getWritableDatabase();

        try {
            this.This(var2, var1.I());
            ContentValues var3 = new ContentValues();
            var3.put("_url", var1.I());
            var3.put("_local", var1.From());
            var3.put("_name", var1.darkness());
            var3.put("_timeunix", var1.mine());
            long var4 = var2.replace("effectinfo", "_url =  " + var1.I(), var3);
            var2.close();
            return var4;
        } catch (Exception var6) {
            var6.printStackTrace();
            return -1L;
        }
    }

    private synchronized iff This(Cursor var1) {
        iff var2 = new iff(var1.getString(var1.getColumnIndex("_name")), var1.getString(var1.getColumnIndex("_url")), "", var1.getLong(var1.getColumnIndex("_timeunix")));
        var2.of(var1.getString(var1.getColumnIndex("_local")));
        if (!voidd.isExist(var2.From())) {
            var2.of("");
        }

        return var2;
    }

    public synchronized List<iff> thing() {
        if (this.This == null) {
            return null;
        } else {
            ArrayList var1 = new ArrayList();
            SQLiteDatabase var2 = this.This.getWritableDatabase();
            Cursor var3 = var2.query("effectinfo", (String[]) null, (String) null, (String[]) null, (String) null, (String) null, (String) null);

            try {
                iff var4 = null;
                if (null != var3 && !var3.isClosed()) {
                    while (var3.moveToNext()) {
                        var4 = this.This(var3);
                        var1.add(var4);
                    }

                    var3.close();
                }

                var2.close();
            } catch (Exception var5) {
                var5.printStackTrace();
            }

            return var1;
        }
    }

    private int This(SQLiteDatabase var1, String var2) {
        return var1.delete("effectinfo", "_url = ?", new String[]{var2});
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

package com.rd.veuisdk.ifff;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteDatabase.CursorFactory;

public class doo extends SQLiteOpenHelper {
    public doo(Context var1) {
        super(var1, "veuisdk.db", (CursorFactory) null, 5);
    }

    public void onCreate(SQLiteDatabase var1) {
        gotoo.This(var1);
        elsee.This(var1);
        charr.This(var1);
        casee.This(var1);
        thisss.This(var1);
        tryy.This(var1);
        bytee.This(var1);
        neww.This(var1);
        intt.This(var1);
        longg.This(var1);
        iff.This(var1);
        forr.This(var1);
    }

    public synchronized void close() {
        super.close();
    }

    public void onUpgrade(SQLiteDatabase var1, int var2, int var3) {
        if (var2 < 3 && var3 >= 3) {
            gotoo.This(var1);
            elsee.This(var1);
            charr.This(var1);
            bytee.This(var1);
            intt.This(var1);
            longg.This(var1);
        }

        if (var2 <= 3 && var3 >= 4) {
            iff.This(var1);
        }

        if (var2 <= 4 && var3 >= 5) {
            forr.This(var1);
        }

    }
}

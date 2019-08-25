package com.rd.veuisdk.ifff;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.rd.vecore.models.EffectInfo;
import com.rd.vecore.models.MediaObject;
import com.rd.vecore.models.Scene;
import com.rd.veuisdk.IShortVideoInfo;
import com.rd.veuisdk.model.ShortVideoInfoImp;
import com.rd.veuisdk.utils.elsee;

import java.util.ArrayList;
import java.util.List;

public class iff {
    private doo This;
    private static iff thing = null;

    private iff() {
    }

    public static void This(SQLiteDatabase var0) {
        String var1 = "CREATE TABLE draftInfo (_id INTEGER PRIMARY KEY,_ctime LONG ,_ver INTEGER  ,_data TEXT )";
        var0.execSQL("DROP TABLE IF EXISTS draftInfo");
        var0.execSQL(var1);
    }

    public static iff This() {
        if (null == thing) {
            thing = new iff();
        }

        return thing;
    }

    public void This(Context var1) {
        if (null == this.This) {
            this.This = new doo(var1.getApplicationContext());
        }

    }

    public long This(ShortVideoInfoImp var1) {
        SQLiteDatabase var2 = this.This.getWritableDatabase();

        try {
            ContentValues var3 = new ContentValues();
            var3.put("_ver", var1.Hamlet());
            var3.put("_data", var1.ii());
            var3.put("_ctime", var1.getCreateTime());
            long var4 = var2.insert("draftInfo", (String) null, var3);
            var2.close();
            return var4;
        } catch (Exception var6) {
            var6.printStackTrace();
            return -1L;
        }
    }

    public long thing(ShortVideoInfoImp var1) {
        SQLiteDatabase var2 = this.This.getWritableDatabase();

        try {
            ContentValues var3 = new ContentValues();
            var3.put("_ver", var1.Hamlet());
            var3.put("_data", var1.ii());
            var3.put("_ctime", var1.getCreateTime());
            long var4 = (long) var2.update("draftInfo", var3, "_id = ? ", new String[]{Integer.toString(var1.getId())});
            var2.close();
            return var4;
        } catch (Exception var6) {
            var6.printStackTrace();
            return -1L;
        }
    }

    public ArrayList<IShortVideoInfo> thing() {
        ArrayList var1 = new ArrayList();
        SQLiteDatabase var2 = this.This.getReadableDatabase();
        Cursor var3 = var2.query("draftInfo", (String[]) null, (String) null, (String[]) null, (String) null, (String) null, "_ctime desc ");
        if (null != var3) {
            while (true) {
                if (!var3.moveToNext()) {
                    var3.close();
                    break;
                }

                ShortVideoInfoImp var4 = this.This(var3);
                if (null != var4) {
                    var1.add(var4);
                }
            }
        }

        return var1;
    }

    private ShortVideoInfoImp This(Cursor var1) {
        String var2 = var1.getString(3);
        ShortVideoInfoImp var3 = ShortVideoInfoImp.thing(var2);
        if (null != var3) {
            var3.thing(var1.getInt(0));
            this.of(var3);
        }

        return var3;
    }

    private void of(ShortVideoInfoImp var1) {
        ArrayList var2 = var1.mine();
        if (null != var2 && var2.size() > 0) {
            int var3 = var2.size();

            for (int var4 = 0; var4 < var3; ++var4) {
                List var5 = ((Scene) var2.get(var4)).getAllMedia();
                int var6 = var5.size();

                for (int var7 = 0; var7 < var6; ++var7) {
                    MediaObject var8 = (MediaObject) var5.get(var7);
                    ArrayList var9 = var8.getEffectInfos();
                    boolean var10 = false;
                    int var15;
                    if (null != var9 && (var15 = var9.size()) > 0) {
                        for (int var11 = 0; var11 < var15; ++var11) {
                            EffectInfo var12 = (EffectInfo) var9.get(var11);
                            Object var13 = var12.getTag();
                            if (var13 instanceof String) {
                                String var14 = (String) var13;
                                var12.setFilterId(elsee.This().thing(var14));
                            }
                        }
                    }
                }
            }
        }

    }

    public ShortVideoInfoImp This(int var1) {
        ShortVideoInfoImp var2 = null;
        SQLiteDatabase var3 = this.This.getReadableDatabase();
        Cursor var4 = var3.query("draftInfo", (String[]) null, "_id = ?", new String[]{Integer.toString(var1)}, (String) null, (String) null, (String) null);
        if (null != var4) {
            if (var4.moveToFirst()) {
                var2 = this.This(var4);
            }

            var4.close();
        }

        return var2;
    }

    private int This(SQLiteDatabase var1, int var2) {
        return var1.delete("draftInfo", "_id = ?", new String[]{Integer.toString(var2)});
    }

    public int thing(int var1) {
        if (null != this.This) {
            SQLiteDatabase var2 = this.This.getWritableDatabase();
            int var3 = this.This(var2, var1);
            var2.close();
            return var3;
        } else {
            return -1;
        }
    }

    public void of() {
        if (null != this.This) {
            this.This.close();
        }

        thing = null;
    }
}

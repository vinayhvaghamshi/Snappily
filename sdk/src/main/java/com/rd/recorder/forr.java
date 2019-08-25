package com.rd.recorder;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
//import android.util.//LogUtil

import com.rd.recorder.ifff.doo;

abstract class forr extends BroadcastReceiver {
    private static final String This = forr.class.getSimpleName();

    forr() {
    }

    public void onReceive(Context var1, Intent var2) {
        try {
            if (var2 != null && "com.rd.recorder.RECORDER_MESSAGE".equals(var2.getAction())) {
                int var3 = var2.getIntExtra("com.rd.recorder.messageType", 0);
                int var4 = var2.getIntExtra("result", -1);
                String var5 = var2.getStringExtra("result_info");
                int var6;
                switch (var3) {
                    case 1:
                        this.This(var1);
                        break;
                    case 2:
                        this.thing(var1, var4, var5);
                        break;
                    case 3:
                        var6 = var2.getIntExtra("recordType", 0);
                        if (var6 == 2) {
                            this.of(var1, var4, var5);
                        } else if (var6 == 1) {
                            this.acknowledge(var1, var4, var5);
                        }
                    case 4:
                        break;
                    case 5:
                    case 8:
                    default:
                        //LogUtile(This, "Unknown message type：" + var3);
                        break;
                    case 6:
                        var6 = var2.getIntExtra("recordType", 0);
                        if (var6 == 2) {
                            this.I(var1, var4, var5);
                        } else if (var6 == 1) {
                            this.From(var1, var4, var5);
                        }
                        break;
                    case 7:
                        var6 = var2.getIntExtra("recordType", 0);
                        if (var6 == 2) {
                            this.darkness(var1, var4, var5);
                        } else if (var6 == 1) {
                            this.mine(var1, var4, var5);
                        }
                        break;
                    case 9:
                        this.This(var1, var4, var5);
                        break;
                    case 10:
                        this.This(var4, var5);
                        break;
                    case 11:
                        this.This(var1, var4, var5);
                        break;
                    case 12:
                        this.thing(var4, var5);
                        break;
                    case 13:
                        this.of(var4, var5);
                        break;
                    case 14:
                        this.of(var4, var5);
                        break;
                    case 15:
                        this.This();
                }
            }
        } catch (Exception var7) {
            doo.This(var7);
            var7.printStackTrace();
        }

    }

    public abstract void This(int var1, String var2);

    public abstract void thing(int var1, String var2);

    public abstract void thing(Context var1, int var2, String var3);

    public abstract void This(Context var1);

    public abstract void From(Context var1, int var2, String var3);

    public abstract void mine(Context var1, int var2, String var3);

    public abstract void This(Context var1, int var2, int var3);

    public abstract void I(Context var1, int var2, String var3);

    public abstract void darkness(Context var1, int var2, String var3);

    public abstract void acknowledge(Context var1, int var2, String var3);

    public abstract void of(Context var1, int var2, String var3);

    public abstract void This(Context var1, int var2, String var3);

    public abstract void of(int var1, String var2);

    public abstract void This();

    private static Intent This(int var0) {
        Intent var1 = new Intent("com.rd.recorder.RECORDER_MESSAGE");
        var1.putExtra("com.rd.recorder.messageType", var0);
        return var1;
    }

    static Intent thing() {
        return This(2);
    }

    static Intent This(int var0, int var1) {
        Intent var2 = This(3);
        var2.putExtra("recorderSourceType", var0);
        var2.putExtra("recordType", var1);
        return var2;
    }

    static Intent darkness(int var0, String var1) {
        Intent var2 = This(9);
        var2.putExtra("result", var0);
        var2.putExtra("result_info", var1);
        return var2;
    }

    static Intent This(int var0, int var1, int var2, String var3) {
        Intent var4 = This(7);
        var4.putExtra("recorderSourceType", var0);
        var4.putExtra("recordType", var1);
        var4.putExtra("result", var2);
        var4.putExtra("result_info", var3);
        return var4;
    }

    static Intent This(String var0) {
        Intent var1 = This(10);
        var1.putExtra("result", -2);
        var1.putExtra("result_info", var0);
        return var1;
    }

    static Intent thing(String var0) {
        Intent var1 = This(13);
        var1.putExtra("result", -23);
        var1.putExtra("result_info", var0);
        return var1;
    }

    static Intent of(String var0) {
        Intent var1 = This(14);
        var1.putExtra("result", 2);
        var1.putExtra("result_info", var0);
        return var1;
    }
}

package com.rd.veuisdk.utils;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.DialogInterface.OnCancelListener;
import android.content.DialogInterface.OnClickListener;
import android.content.res.Resources;
import android.content.res.Resources.NotFoundException;
import android.os.Handler;
import android.os.Looper;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import com.rd.lib.utils.ThreadPoolUtils;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.style;
import com.rd.veuisdk.ui.forr;
import com.rd.veuisdk.ui.intt;

import java.lang.ref.SoftReference;

public class returnn {
    private static forr This;
    private static Handler thing = new Handler(Looper.getMainLooper());
    private static SoftReference<Toast> of = null;
    private static Object darkness = new Object();
    private static SoftReference<Toast> I = null;
    private static Object acknowledge = new Object();

    public static forr This(Context var0, String var1) {
        return This(var0, var1, true, new OnCancelListener() {
            public void onCancel(DialogInterface var1) {
                returnn.This();
            }
        });
    }

    public static forr This(Context var0, int var1) {
        return This(var0, var0.getString(var1));
    }

    public static forr This(Context var0, String var1, boolean var2, OnCancelListener var3) {
        if (This == null) {
            This = new forr(var0, style.dialogNoDim);
            This.This(var1);
            This.This(true);
            This.setCanceledOnTouchOutside(false);
            This.setCancelable(var2);
            This.setOnCancelListener(var3);
        }

        try {
            if (null != This) {
                This.show();
            }
        } catch (Exception var5) {
            var5.printStackTrace();
        }

        return This;
    }

    public static forr This(Context var0, int var1, boolean var2, OnCancelListener var3) {
        return This(var0, var0.getString(var1), var2, var3);
    }

    public static synchronized void This() {
        if (This != null) {
            try {
                This.cancel();
            } catch (Exception var1) {
            }

            This = null;
        }

    }

    public static intt This(Context var0, String var1, boolean var2, boolean var3, OnCancelListener var4) {
        intt var5 = new intt(var0);
        var5.This(var1);
        var5.This(var2);
        var5.setCancelable(var3);
        var5.setOnCancelListener(var4);
        var5.show();
        return var5;
    }

    public static forr thing(Context var0, String var1, boolean var2, boolean var3, OnCancelListener var4) {
        forr var5 = new forr(var0);
        var5.This(var1);
        var5.This(var2);
        var5.setCancelable(var3);
        var5.setOnCancelListener(var4);
        var5.show();
        return var5;
    }

    public static forr This(Context var0, int var1, boolean var2, boolean var3, OnCancelListener var4) {
        return thing(var0, var0.getString(var1), var2, var3, var4);
    }

    public static Dialog This(Context var0, int var1, int var2, int var3, OnClickListener var4, int var5, OnClickListener var6) {
        Resources var7 = var0.getResources();
        return This(var0, This(var7, var1), This(var7, var2), This(var7, var3), var4, This(var7, var5), var6);
    }

    public static Dialog This(Context var0, String var1, String var2, String var3, OnClickListener var4, String var5, OnClickListener var6) {
        Dialog var7 = This(var0, var1.equals("") ? "" : var1, var2, var3, var4, var5, var6, true, (OnCancelListener) null);

        try {
            var7.show();
        } catch (Exception var9) {
            var9.printStackTrace();
        }

        return var7;
    }

    public static void This(Context var0, int var1, int var2, int var3) {
        This(var0, var1 == 0 ? "" : var0.getString(var1), var2 == 0 ? "" : var0.getString(var2), var3);
    }

    public static void This(final Context var0, final String var1, final String var2, final int var3) {
        ThreadPoolUtils.executeEx(new Runnable() {
            public void run() {
                returnn.thing.post(new Runnable() {
                    public void run() {
                        synchronized (returnn.darkness) {
                            if (returnn.of != null) {
                                if (VERSION.SDK_INT < 14 && returnn.of.get() != null) {
                                    ((Toast) returnn.of.get()).cancel();
                                }

                                if (returnn.of.get() != null) {
                                    returnn.I(var0, var1, var2, var3);
                                } else {
                                    returnn.darkness(var0, var1, var2, var3);
                                }
                            } else {
                                returnn.darkness(var0, var1, var2, var3);
                            }

                            if (returnn.of.get() != null) {
                                ((Toast) returnn.of.get()).show();
                            }

                        }
                    }
                });
            }
        });
    }

    @SuppressLint({"ShowToast"})
    private static void darkness(Context var0, String var1, String var2, int var3) {
        try {
            Toast var4 = Toast.makeText(var0, var2, var3);
            of = new SoftReference(var4);
            I(var0, var1, var2, var3);
        } catch (Exception var5) {
            var5.printStackTrace();
        }

    }

    @SuppressLint("WrongConstant")
    private static void I(Context var0, String var1, String var2, int var3) {
        @SuppressLint("WrongConstant") LayoutInflater var4 = (LayoutInflater) var0.getSystemService("layout_inflater");
        View var5 = var4.inflate(layout.auto_hide_dialog, (ViewGroup) null);
        TextView var6 = (TextView) var5.findViewById(id.tvMessage);
        var6.setText(var2);
        var6 = (TextView) var5.findViewById(id.tvTitle);
        if (!TextUtils.isEmpty(var1)) {
            var6.setText(var1);
        } else {
            var6.setVisibility(8);
        }

        if (null == of) {
            darkness(var0, var1, var2, var3);
        } else {
            ((Toast) of.get()).setView(var5);
            ((Toast) of.get()).setGravity(17, 0, 0);
            ((Toast) of.get()).setDuration(var3);
        }

    }

    public static Dialog This(Context var0, String var1, String var2, String var3, OnClickListener var4, String var5, OnClickListener var6, boolean var7, OnCancelListener var8) {
        com.rd.veuisdk.utils.doo var9 = new com.rd.veuisdk.utils.doo(var0);
        var9.setTitle(var1);
        var9.This(var2);
        var9.This(var3, var4);
        var9.thing(var5, var6);
        var9.setCancelable(var7);
        var9.setOnCancelListener(var8);
        return var9;
    }

    public static Dialog This(Context var0, String var1, CharSequence[] var2, OnClickListener var3) {
        iff var4 = new iff(var0, var1, var2, var3);
        var4.setCancelable(true);
        var4.setCanceledOnTouchOutside(true);
        var4.show();
        return var4;
    }

    private static String This(Resources var0, int var1) {
        try {
            return var0.getString(var1);
        } catch (NotFoundException var3) {
            return null;
        }
    }

    public interface doo {
        void This();
    }
}

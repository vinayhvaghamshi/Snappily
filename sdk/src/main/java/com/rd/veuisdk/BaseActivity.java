package com.rd.veuisdk;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

import com.rd.veuisdk.manager.ChangeLanguageHelper;
import com.rd.veuisdk.utils.returnn;

import java.util.HashMap;

public abstract class BaseActivity extends FragmentActivity {
    protected boolean isRunning = false;
    protected String mStrActivityPageName = "baseActivity";
    protected String TAG = "baseActivity";
    private HashMap<String, Object> mObjectByTag = new HashMap();

    public BaseActivity() {
    }

    protected void attachBaseContext(Context var1) {
        super.attachBaseContext(ChangeLanguageHelper.attachBaseContext(var1, ChangeLanguageHelper.getAppLanguage(var1)));
    }

    protected void onCreate(@Nullable Bundle var1) {
        super.onCreate(var1);
        this.isRunning = true;
    }

    public Object getObjectByTag(String var1) {
        return this.mObjectByTag.get(var1);
    }

    public void setObjectByTag(String var1, Object var2) {
        this.mObjectByTag.put(var1, var2);
    }

    public void clickView(View var1) {
    }

    protected void setText(int var1, String var2) {
        ((TextView) this.findViewById(var1)).setText(var2);
    }

    protected void setText(int var1, int var2) {
        ((TextView) this.findViewById(var1)).setText(var2);
    }

    public void setViewVisibility(int var1, boolean var2) {
        this.setViewVisibility(var1, var2 ? 0 : 8, 0);
    }

    protected void setImageViewSrc(int var1, int var2) {
        ((ImageView) this.findViewById(var1)).setImageResource(var2);
    }

    protected void setText(View var1, int var2, String var3) {
        ((TextView) var1.findViewById(var2)).setText(var3);
    }

    protected void setViewVisibility(View var1, int var2, boolean var3) {
        this.setViewVisibility(var1, var2, var3, 0);
    }

    @SuppressLint("WrongConstant")
    protected void setViewVisibility(View var1, int var2, boolean var3, int var4) {
        View var5 = var1.findViewById(var2);
        int var6 = var3 ? 0 : 8;
        var5.clearAnimation();
        if (var4 > 0 && var5.getVisibility() != var6) {
            var5.setAnimation(AnimationUtils.loadAnimation(this, var4));
        }

        var5.setVisibility(var6);
    }

    protected void setViewVisibility(int var1, int var2, int var3) {
        View var4 = this.findViewById(var1);
        if (null != var4) {
            var4.clearAnimation();
            if (var3 > 0 && var4.getVisibility() != var2) {
                var4.setAnimation(AnimationUtils.loadAnimation(this, var3));
            }

            var4.setVisibility(var2);
        }

    }

    protected void onResume() {
        super.onResume();
        this.isRunning = true;
    }

    protected void onPause() {
        super.onPause();
    }

    protected void onDestroy() {
        super.onDestroy();
        this.isRunning = false;
        System.gc();
        System.runFinalization();
    }

    protected void changeFragment(int var1, Fragment var2) {
        FragmentTransaction var3 = this.getSupportFragmentManager().beginTransaction();
        var3.replace(var1, var2);
        var3.commit();
    }

    protected void onToast(String var1) {
        returnn.This(this, (String) null, var1, 0);
    }
}

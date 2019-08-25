package com.rd.veuisdk.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;

public class throwss {
    public static void This(final Context var0, final View var1) {
        if (var1.getVisibility() == 0) {
            var1.postDelayed(new Runnable() {
                public void run() {
                    @SuppressLint("ResourceType") Animation var1x = AnimationUtils.loadAnimation(var0, 17432577);
                    var1.clearAnimation();
                    var1.setAnimation(var1x);
                    var1.setVisibility(4);
                }
            }, 500L);
        }

    }
}

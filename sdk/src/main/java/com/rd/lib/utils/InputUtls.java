package com.rd.lib.utils;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;

public final class InputUtls {
    public InputUtls() {
    }

    public static void showInput(View var0) {
        if (null != var0) {
            @SuppressLint("WrongConstant") InputMethodManager var1 = (InputMethodManager) var0.getContext().getSystemService("input_method");
            var0.requestFocus();
            var1.showSoftInput(var0, 0);
        }

    }

    public static void hideKeyboard(View var0) {
        if (null != var0) {
            @SuppressLint("WrongConstant") InputMethodManager var1 = (InputMethodManager) var0.getContext().getSystemService("input_method");
            var1.hideSoftInputFromWindow(var0.getWindowToken(), 0);
            var0.clearFocus();
        }

    }

    public static boolean isSoftInputShow(Activity var0) {
        View var1 = var0.getWindow().peekDecorView();
        if (var1 == null) {
            return false;
        } else {
            @SuppressLint("WrongConstant") InputMethodManager var2 = (InputMethodManager) var0.getSystemService("input_method");
            return var2.isActive() && var0.getWindow().getCurrentFocus() != null;
        }
    }
}

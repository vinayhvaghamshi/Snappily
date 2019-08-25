package com.rd.lib.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils.TruncateAt;
import android.util.AttributeSet;
import android.widget.TextView;

@SuppressLint("AppCompatCustomView")
public class ExtTextView extends TextView {
    public ExtTextView(Context var1, AttributeSet var2) {
        super(var1, var2);
    }

    public boolean isFocused() {
        return this.getEllipsize() == TruncateAt.MARQUEE ? true : super.isFocused();
    }
}

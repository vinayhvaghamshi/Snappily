package com.reload.snappily.libs;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;

@SuppressLint("RestrictedApi")
public class AdvEditText extends androidx.emoji.widget.EmojiExtractEditText {
    public AdvEditText(Context context) {
        super(context);
        init(context);
    }

    public AdvEditText(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public AdvEditText(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    @SuppressLint("NewApi")
    public AdvEditText(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
    }

    private void init(Context context) {
        this.setClickable(true);
        this.setFocusable(true);
    }
}

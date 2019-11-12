package com.reload.snappily.libs.notification;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.util.AttributeSet;
import android.widget.TextView;

import androidx.appcompat.widget.AppCompatTextView;

import java.util.ArrayList;

public class AdvTextView extends AppCompatTextView {

    ArrayList<Character.UnicodeBlock> english = new ArrayList<>();

    public AdvTextView(Context context) {
        super(context);
        init(context, null);
    }

    public AdvTextView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init(context, attrs);
    }

    public AdvTextView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context, attrs);
    }


    private void init(Context context, AttributeSet attrs) {
        english.clear();
        english.add(Character.UnicodeBlock.BASIC_LATIN);
        english.add(Character.UnicodeBlock.LATIN_1_SUPPLEMENT);
        english.add(Character.UnicodeBlock.LATIN_EXTENDED_A);
        english.add(Character.UnicodeBlock.GENERAL_PUNCTUATION);

        final SpannableString ss = new SpannableString(super.getText());
        for (int i = 0; i < super.getText().length(); ++i) {
            Character.UnicodeBlock unicodeBlock = Character.UnicodeBlock.of(super.getText().charAt(i));
            if (english.contains(unicodeBlock)) {
                ss.setSpan(new AbsoluteSizeSpan(18, true), i, i + 1, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
            }
        }
        super.setText(ss);
    }
}

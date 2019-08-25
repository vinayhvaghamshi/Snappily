package com.rd.lib.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.Layout;
import android.text.SpannableString;
import android.text.style.ClickableSpan;
import android.text.style.ScaleXSpan;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import android.widget.TextView.BufferType;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@SuppressLint("AppCompatCustomView")
public class LetterSpaceTextView extends TextView {
    private boolean This = false;
    private float thing = 0.0F;
    private CharSequence of = "";
    private LetterSpaceTextView.TextLinkClickListener darkness;

    public LetterSpaceTextView(Context var1, AttributeSet var2) {
        super(var1, var2);
    }

    public void setOnTextLinkClickListener(LetterSpaceTextView.TextLinkClickListener var1) {
        this.darkness = var1;
    }

    public void setLineSpacing(float var1, float var2) {
        this.This = var1 < 0.0F || var2 < 1.0F;
        super.setLineSpacing(var1, var2);
    }

    protected void onMeasure(int var1, int var2) {
        super.onMeasure(var1, var2);
        if (this.This) {
            Layout var3 = this.getLayout();
            int var4 = var3.getLineDescent(var3.getLineCount() - 1);
            if (var4 < 0) {
                var4 *= -1;
            }

            this.setMeasuredDimension(this.getMeasuredWidth(), this.getMeasuredHeight() + var4);
        }

    }

    public float getLetterSpacing() {
        return this.thing;
    }

    public void setLetterSpacing(float var1) {
        this.thing = var1;
        this.This();
    }

    public void setText(CharSequence var1, BufferType var2) {
        this.of = var1;
        this.This();
    }

    public CharSequence getText() {
        return this.of;
    }

    private void This() {
        StringBuilder var1 = new StringBuilder();

        for(int var2 = 0; var2 < this.of.length(); ++var2) {
            var1.append(this.of.charAt(var2));
            if (var2 + 1 < this.of.length()) {
                var1.append(" ");
            }
        }

        SpannableString var12 = new SpannableString(var1.toString());
        float var3 = this.thing == -1.0F ? 0.1F : this.thing + 1.0F;
        if (var1.toString().length() > 1) {
            for(int var4 = 1; var4 < var1.toString().length(); var4 += 2) {
                var12.setSpan(new ScaleXSpan(var3 / 10.0F), var4, var4 + 1, 33);
            }

            Pattern var13 = Pattern.compile("([Hh][tT][tT][pP][sS]?:\\/\\/[^ ,'\">\\]\\)]*[^\\. ,'\">\\]\\)])", 2);
            Matcher var5 = var13.matcher(this.of);
            var13 = null;

            while(var5.find()) {
                int var6 = var5.start();
                int var7 = var5.end();
                int var8 = var6 == 0 ? 0 : var6 * 2 - 1;
                int var9 = var7 == 0 ? 0 : var7 * 2 - 1;
                CharSequence var10 = var12.subSequence(var8, var9);
                LetterSpaceTextView.InternalURLSpan var11 = new LetterSpaceTextView.InternalURLSpan(var10.toString());
                var12.setSpan(var11, var8, var9, 33);
            }
        }

        super.setText(var12, BufferType.SPANNABLE);
    }

    public class InternalURLSpan extends ClickableSpan {
        private String thing;

        public InternalURLSpan(String var2) {
            this.thing = var2;
        }

        public void onClick(View var1) {
            LetterSpaceTextView.this.darkness.onTextLinkClick(var1, this.thing.replace(" ", ""));
        }
    }

    public interface TextLinkClickListener {
        void onTextLinkClick(View var1, String var2);
    }
}

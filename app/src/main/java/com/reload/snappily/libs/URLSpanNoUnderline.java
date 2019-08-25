package com.reload.snappily.libs;

import android.text.TextPaint;
import android.text.style.URLSpan;

import org.jetbrains.annotations.NotNull;

public class URLSpanNoUnderline extends URLSpan {

    public URLSpanNoUnderline(String p_Url) {
        super(p_Url);
    }

    public void updateDrawState(@NotNull TextPaint p_DrawState) {
        super.updateDrawState(p_DrawState);
        p_DrawState.setUnderlineText(false);
    }

    /*@Override
    public void onClick(View widget) {
        super.onClick(widget);
        widget.setBackground(widget.getContext().getResources().getDrawable(R.drawable.xml_custom_effects));
        Toast.makeText(widget.getContext(), "Okkk", Toast.LENGTH_SHORT).show();
    }*/
}

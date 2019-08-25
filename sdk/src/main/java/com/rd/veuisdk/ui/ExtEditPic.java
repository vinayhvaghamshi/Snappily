package com.rd.veuisdk.ui;

import android.content.Context;
import androidx.appcompat.widget.AppCompatEditText;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import com.rd.veuisdk.R.color;
import java.util.ArrayList;

public class ExtEditPic extends AppCompatEditText {
    private int This = -16777216;
    private int thing;
    private int of;
    private boolean darkness;
    private String I = "";
    private ArrayList<String> acknowledge = new ArrayList();

    public ExtEditPic(Context var1, AttributeSet var2) {
        super(var1, var2);
        this.thing = this.getResources().getColor(color.white);
    }

    public void This(ArrayList<String> var1) {
        this.acknowledge.clear();
        this.acknowledge.addAll(var1);
        this.invalidate();
    }

    public String This() {
        return this.I;
    }

    public void This(String var1) {
        this.I = var1;
    }

    public void setTextColor(int var1) {
        this.thing = var1;
        super.setTextColor(this.thing);
    }

    public void This(int var1) {
        this.This = var1;
        super.setBackgroundColor(this.This);
    }

    public int thing() {
        return this.This;
    }

    public int of() {
        return this.thing;
    }

    public void thing(int var1) {
        this.of = var1;
    }

    public int darkness() {
        return this.of;
    }

    public InputConnection onCreateInputConnection(EditorInfo var1) {
        InputConnection var2 = super.onCreateInputConnection(var1);
        if (this.darkness) {
            int var3 = var1.imeOptions & 255;
            if ((var3 & 6) != 0) {
                var1.imeOptions ^= var3;
                var1.imeOptions |= 6;
            }

            if ((var1.imeOptions & 1073741824) != 0) {
                var1.imeOptions &= -1073741825;
            }
        }

        return var2;
    }
}

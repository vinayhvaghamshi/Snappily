package com.rd.veuisdk.fragment;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.widget.RadioGroup;

import com.rd.veuisdk.bytee;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;

public class throww extends forr {
    private bytee acknowledge;
    private OnClickListener mine = new OnClickListener() {
        public void onClick(View var1) {
            int var2 = var1.getId();
            if (var2 == id.tvProportion169) {
                throww.this.acknowledge.This(1.7777778F);
            } else if (var2 == id.tvProportion) {
                throww.this.acknowledge.This(1.0F);
            } else {
                throww.this.acknowledge.This(0.56666666F);
            }

        }
    };

    public throww() {
    }

    public static throww This() {
        return new throww();
    }

    public void onAttach(Activity var1) {
        super.onAttach(var1);
        this.darkness = var1;
        this.acknowledge = (bytee) var1;
    }

    public View onCreateView(LayoutInflater var1, ViewGroup var2, Bundle var3) {
        this.of = var1.inflate(layout.fragment_quik_setting_layout, (ViewGroup) null);
        RadioGroup var4 = (RadioGroup) this.of.findViewById(id.mProGroup);
        this.of.findViewById(id.tvProportion169).setOnClickListener(this.mine);
        this.of.findViewById(id.tvProportion).setOnClickListener(this.mine);
        this.of.findViewById(id.tvProportion916).setOnClickListener(this.mine);
        if (this.acknowledge.From() == 1.0F) {
            var4.check(id.tvProportion);
        } else if (this.acknowledge.From() == 0.56666666F) {
            var4.check(id.tvProportion916);
        } else {
            var4.check(id.tvProportion169);
        }

        return this.of;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.of = null;
    }

    public int From() {
        return 1;
    }
}

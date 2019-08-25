package com.rd.veuisdk.fragment;

import android.app.Activity;
import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.rd.veuisdk.bytee;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.dooo.thisss;
import com.rd.veuisdk.dooo.thisss.doo;

public class superr extends forr {
    private bytee acknowledge;
    private RecyclerView mine;
    private thisss From;
    private int The = -1;

    public static superr This() {
        return new superr();
    }

    public superr() {
    }

    public void onAttach(Activity var1) {
        super.onAttach(var1);
        this.darkness = var1;
        this.acknowledge = (bytee) var1;
    }

    public void onCreate(Bundle var1) {
        super.onCreate(var1);
    }

    public View onCreateView(LayoutInflater var1, ViewGroup var2, Bundle var3) {
        this.of = var1.inflate(layout.fragment_quik_layout, (ViewGroup) null);
        this.mine = (RecyclerView) this.This(id.recyclerView);
        this.mine.setLayoutManager(new LinearLayoutManager(this.getContext(), 0, false));
        this.From = new thisss(this.getContext());
        this.From.This(new doo() {
            public void This(int var1) {
                superr.this.thing(var1);
            }
        });
        this.From.This(true, this.acknowledge.The().This(), this.The);
        this.mine.setAdapter(this.From);
        if (this.The == -1) {
            this.thing(0);
        }

        return this.of;
    }

    public void onDestroyView() {
        super.onDestroyView();
        if (null != this.From) {
            this.From.This((doo) null);
            this.From = null;
        }

        this.of = null;
    }

    private void of(int var1) {
        this.acknowledge.This(this.From.thing(var1));
    }

    public void thing(int var1) {
        if (this.The != var1) {
            this.of(var1);
            this.The = var1;
            this.From.This(var1);
        }

    }

    public void thing() {
        if (null != this.From) {
            this.From.This(this.acknowledge.The().This());
        }

    }
}

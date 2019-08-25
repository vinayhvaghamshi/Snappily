package com.rd.veuisdk.fragment;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;

import com.rd.vecore.models.VisualFilterConfig;
import com.rd.veuisdk.R;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.dooo.casee;
import com.rd.veuisdk.dooo.casee.doo;
import com.rd.veuisdk.fragment.dooo.neww;
import com.rd.veuisdk.model.importt;
import com.rd.veuisdk.utils.constt;
import com.rd.veuisdk.utils.shortt;

public abstract class elsee extends forr {
    protected neww acknowledge;
    private constt i;
    protected int mine = 0;
    protected int From = 0;
    private int Though = 0;
    protected boolean The = false;
    private RecyclerView thiss;
    protected casee Tempest;
    private CheckBox be;
    protected VisualFilterConfig V = null;

    public elsee() {
    }

    public void This(constt var1) {
        elsee.this.i = var1;
    }

    public void This(boolean var1) {
        elsee.this.The = var1;
    }

    public void onAttach(Context var1) {
        super.onAttach(var1);
        elsee.this.darkness = var1;
        elsee.this.acknowledge = (neww) var1;
        if (var1 instanceof constt) {
            elsee.this.i = (constt) var1;
        } else if (var1 instanceof shortt) {
            elsee.this.i = ((shortt) var1).What();
        }

    }

    public boolean This() {
        if (null != elsee.this.i) {
            elsee.this.i.This(elsee.this.Though);
            elsee.this.i.This(elsee.this.V);
            elsee.this.i.thing(0);
        }

        return elsee.this.be.isChecked();
    }

    public void onCreate(Bundle var1) {
        super.onCreate(var1);
        elsee.this.mine = elsee.this.acknowledge.acknowledge();
    }

    @SuppressLint("WrongConstant")
    public View onCreateView(LayoutInflater var1, ViewGroup var2, Bundle var3) {
        if (null != elsee.this.i) {
            elsee.this.mine = elsee.this.i.This();
            elsee.this.Though = elsee.this.i.This();
            elsee.this.V = elsee.this.i.of();
        }

        elsee.this.of = var1.inflate(R.layout.fragment_video_edit_filter_lookup, (ViewGroup) null);
        elsee.this.be = (CheckBox) elsee.this.This(id.cbApplyToAll);
        elsee.this.thiss = (RecyclerView) elsee.this.This(id.recyclerViewFilter);
        elsee.this.thiss.setLayoutManager(new LinearLayoutManager(elsee.this.getContext(), 0, false));
        elsee.this.thiss.setItemAnimator(new DefaultItemAnimator());
        elsee.this.Tempest = new casee(elsee.this.getContext());
        elsee.this.Tempest.This(new doo() {
            public void This(int var1) {
                elsee.this.thing(var1);
            }
        });
        elsee.this. thiss.setAdapter(elsee.this.Tempest);
        elsee.this.be.setVisibility(elsee.this.The ? 0 : 8);
        return elsee.this.of;
    }

    public VisualFilterConfig thing() {
        return elsee.this.V;
    }

    void of(int var1) {
        elsee.this.Though = var1;
        if (var1 > 0) {
        importt var2 = elsee.this.Tempest.I(var1);
            if (var2 != null) {
                elsee.this.V = new VisualFilterConfig(var2.From());
                elsee.this.acknowledge.This(elsee.this.V, var1);
            } else {
                elsee.this.Though = 0;
                elsee.this.V = new VisualFilterConfig(0);
                elsee.this.acknowledge.This(elsee.this.V, 0);
            }
        } else {
            elsee.this.V = new VisualFilterConfig(0);
            elsee.this.acknowledge.This(elsee.this.V, var1);
        }

    }

    public abstract void thing(int var1);
}

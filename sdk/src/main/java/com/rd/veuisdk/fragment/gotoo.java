package com.rd.veuisdk.fragment;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;
import android.view.View;

import com.rd.veuisdk.fragment.dooo.intt;

public class gotoo extends elsee {
    private intt i;

    public gotoo() {
    }

    public static gotoo of() {
        return new gotoo();
    }

    public void onAttach(Context var1) {
        super.onAttach(var1);
        this.i = new intt(var1);
    }

    public void onViewCreated(View var1, @Nullable Bundle var2) {
        super.onViewCreated(var1, var2);
        this.Tempest.This(true, this.i.This(), this.mine);
        this.Tempest.notifyDataSetChanged();
    }

    public void thing(int var1) {
        this.mine = var1;
        if (var1 >= 1) {
            if (this.From != var1) {
                this.of(var1);
                this.From = var1;
                this.Tempest.This(var1);
            }
        } else {
            this.From = var1;
            this.of(var1);
            this.Tempest.This(this.From);
        }

        if (!this.acknowledge.I()) {
            this.acknowledge.This();
        }

    }
}

package com.rd.veuisdk.dooo;

import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.widget.BaseAdapter;

import com.rd.vecore.models.Scene;

import java.util.ArrayList;

public abstract class classs extends BaseAdapter {
    protected ArrayList<Scene> This = new ArrayList();
    protected LayoutInflater thing;
    private Handler of = new Handler(Looper.getMainLooper());

    public classs(LayoutInflater var1) {
        this.thing = var1;
    }

    public ArrayList<Scene> of() {
        return this.This;
    }

    public boolean thing(Scene var1) {
        return this.This.add(var1);
    }

    public void This(int var1, Scene var2) {
        this.This.add(var1, var2);
    }

    public boolean of(Scene var1) {
        return this.This.remove(var1);
    }

    public void darkness() {
        this.of.post(new Runnable() {
            public void run() {
                classs.this.notifyDataSetChanged();
            }
        });
    }

    public void I() {
        this.This.clear();
        System.gc();
    }

    public int getCount() {
        return this.This.size();
    }

    public Scene of(int var1) {
        return var1 >= 0 && var1 < this.getCount() ? (Scene) this.This.get(var1) : null;
    }

    public long getItemId(int var1) {
        return (long) var1;
    }
}

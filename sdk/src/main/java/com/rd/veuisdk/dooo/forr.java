package com.rd.veuisdk.dooo;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.string;

import java.util.List;

public class forr extends BaseAdapter {
    private Context This;
    private List<String> thing;
    private boolean of;

    public forr(Context var1, List<String> var2, boolean var3) {
        this.This = var1;
        this.thing = var2;
        this.of = var3;
    }

    public int getCount() {
        if (this.thing == null) {
            return 0;
        } else {
            return this.of ? this.thing.size() + 1 : this.thing.size() + 2;
        }
    }

    public Object getItem(int var1) {
        return null;
    }

    public long getItemId(int var1) {
        return 0L;
    }

    public View getView(int var1, View var2, ViewGroup var3) {
        if (var2 == null) {
            var2 = LayoutInflater.from(this.This).inflate(layout.dcimbucket_item, (ViewGroup) null);
        }

        TextView var4 = (TextView) var2.findViewById(id.tvBucketItem);
        if (this.of) {
            if (var1 == 0) {
                var4.setText(string.allvideo);
            } else {
                var4.setText((CharSequence) this.thing.get(var1 - 1));
            }
        } else if (var1 == 0) {
            var4.setText(string.allphoto);
        } else if (var1 == 1) {
            var4.setText(string.album);
        } else {
            var4.setText((CharSequence) this.thing.get(var1 - 2));
        }

        return var2;
    }
}

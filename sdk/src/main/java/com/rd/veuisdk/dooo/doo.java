package com.rd.veuisdk.dooo;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.widget.TextView;

import com.facebook.drawee.view.SimpleDraweeView;
//import com.rd.lib.utils.//LogUtil;
import com.rd.veuisdk.R.color;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.ui.casee;

import java.util.ArrayList;
import java.util.List;

public class doo extends Adapter<com.rd.veuisdk.dooo.doo.forr> {
    private List<com.rd.veuisdk.model.doo> This;
    private String thing = "AEModeAdapter";
    private LayoutInflater of;
    private int darkness = 0;
    private int I;
    private int acknowledge;
    private com.rd.veuisdk.dooo.doo.dooo mine;

    public void This(com.rd.veuisdk.dooo.doo.dooo var1) {
        this.mine = var1;
    }

    public doo(Context var1) {
        Resources var2 = var1.getResources();
        this.I = var2.getColor(color.borderline_color);
        this.acknowledge = var2.getColor(color.main_orange);
        this.This = new ArrayList();
    }

    public void This(int var1, com.rd.veuisdk.model.doo var2) {
        if (var1 >= 0 && null != var2) {
            this.This.set(var1, var2);
        }

        this.notifyDataSetChanged();
    }

    public void This(List<com.rd.veuisdk.model.doo> var1) {
        this.This.clear();
        this.This.addAll(var1);
        this.notifyDataSetChanged();
    }

    @NonNull
    @Override
    public forr onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return This(viewGroup, i);
    }

    @Override
    public void onBindViewHolder(@NonNull forr forr, int i) {
        This(forr, i);
    }

    public int getItemViewType(int var1) {
        return ((com.rd.veuisdk.model.doo) this.This.get(var1)).thing().ordinal();
    }

    public com.rd.veuisdk.dooo.doo.forr This(ViewGroup var1, int var2) {
        if (null == this.of) {
            this.of = LayoutInflater.from(var1.getContext());
        }

        View var3;
        if (var2 == com.rd.veuisdk.model.doo.dooo.This.ordinal()) {
            var3 = this.of.inflate(layout.item_ae_media_image_layout, var1, false);
        } else if (var2 == com.rd.veuisdk.model.doo.dooo.thing.ordinal()) {
            var3 = this.of.inflate(layout.item_ae_media_video_layout, var1, false);
        } else {
            var3 = this.of.inflate(layout.item_ae_media_word_layout, var1, false);
        }

        com.rd.veuisdk.dooo.doo.iff var4 = new com.rd.veuisdk.dooo.doo.iff();
        var3.setOnClickListener(var4);
        var3.setTag(var4);
        com.rd.veuisdk.dooo.doo.forr var5 = new com.rd.veuisdk.dooo.doo.forr(var3);
        return var5;
    }

    @SuppressLint("WrongConstant")
    public void This(com.rd.veuisdk.dooo.doo.forr var1, int var2) {
        com.rd.veuisdk.dooo.doo.iff var3 = (com.rd.veuisdk.dooo.doo.iff) var1.itemView.getTag();
        var3.This(var2);
        com.rd.veuisdk.model.doo var4 = (com.rd.veuisdk.model.doo) this.This.get(var2);
        if (null != var4.This()) {
            int var5 = this.getItemViewType(var2);
            if (var5 == com.rd.veuisdk.model.doo.dooo.of.ordinal()) {
                var1.This.setVisibility(0);
                var1.thing.setVisibility(8);
                if (!TextUtils.isEmpty(var4.acknowledge())) {
                    var1.This.setTextSize(13.0F);
                    var1.This.setText(var4.acknowledge());
                    String var6 = var4.mine();
                    if (TextUtils.isEmpty(var6) || !var6.startsWith("/")) {
                        var6 = var4.of().there();
                    }

                    Typeface var7;
                    try {
                        var7 = Typeface.createFromFile(var6);
                        var1.This.setTypeface(var7);
                    } catch (Exception var9) {
                        var9.printStackTrace();
                    }

                    try {
                        var7 = Typeface.createFromFile(var4.mine());
                        var1.This.setTypeface(var7);
                    } catch (Exception var8) {
                        var8.printStackTrace();
                    }
                }
            } else {
                var1.This.setVisibility(8);
                var1.thing.setVisibility(0);
                casee.This(var1.thing, var4.This().getMediaPath());
            }
        } else {
            var1.This.setVisibility(0);
            var1.thing.setVisibility(8);
        }

    }

    public int getItemCount() {
        return this.This.size();
    }

    public com.rd.veuisdk.model.doo This(int var1) {
        return 0 <= var1 && var1 <= this.getItemCount() - 1 ? (com.rd.veuisdk.model.doo)
                this.This.get(var1) : null;
    }

    class iff implements OnClickListener {
        private int thing;

        iff() {
        }

        public void This(int var1) {
            this.thing = var1;
        }

        public void onClick(View var1) {
//            //LogUtil.i(doo.this.thing, "onClick: >>" + this.thing + " " + doo.this.darkness);
            doo.this.darkness = this.thing;
            if (null != doo.this.mine) {
                doo.this.mine.This(this.thing);
            }

        }
    }

    class forr extends ViewHolder {
        TextView This;
        SimpleDraweeView thing;

        forr(View var2) {
            super(var2);
            this.This = (TextView) var2.findViewById(id.tvMediaType);
            this.thing = (SimpleDraweeView) var2.findViewById(id.ivItemImage);
        }
    }

    public interface dooo {
        void This(int var1);
    }
}

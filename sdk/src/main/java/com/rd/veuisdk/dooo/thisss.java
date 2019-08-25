package com.rd.veuisdk.dooo;

import android.content.Context;
import android.content.res.Resources;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.widget.TextView;

//import com.rd.lib.utils.//LogUtil;
import com.rd.veuisdk.R.color;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.ui.ExtCircleSimpleDraweeView;

import java.util.ArrayList;
import java.util.List;

public class thisss extends Adapter<thisss.forr> {
    private List<com.rd.veuisdk.tryyy.charr.doo> This;
    private String thing = "QuikAdapter";
    private LayoutInflater of;
    private int darkness = 0;
    private int I;
    private int acknowledge;
    private thisss.doo mine;
    private boolean From = true;

    public void This(List<com.rd.veuisdk.tryyy.charr.doo> var1) {
        if (null != var1 && this.This != null) {
            this.This.clear();
            this.This.addAll(var1);
            this.notifyDataSetChanged();
        }

    }

    public void This(thisss.doo var1) {
        this.mine = var1;
    }

    public thisss(
            Context var1) {
        Resources var2 = var1.getResources();
        this.I = var2.getColor(color.borderline_color);
        this.acknowledge = var2.getColor(color.main_orange);
        this.This = new ArrayList();
    }

    public void This(boolean var1, List<com.rd.veuisdk.tryyy.charr.doo> var2, int var3) {
        this.This.clear();
        if (null != var2 && var2.size() > 0) {
            this.This.addAll(var2);
        }

        this.darkness = var3;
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
        return this.From ? 0 : 1;
    }

    public thisss.forr This(ViewGroup var1, int var2) {
        if (null == this.of) {
            this.of = LayoutInflater.from(var1.getContext());
        }

        View var3 = null;
        if (var2 == 0) {
            var3 = this.of.inflate(layout.fresco_list_item, var1, false);
        } else {
            var3 = this.of.inflate(layout.fresco_list_item_land, var1, false);
        }

        thisss.iff var4 = new thisss.iff();
        var3.setOnClickListener(var4);
        var3.setTag(var4);
        thisss.forr var5 = new thisss.forr(var3);
        return var5;
    }

    public void This(thisss.forr var1, int var2) {
        thisss.iff var3 = (thisss.iff) var1.itemView.getTag();
        var3.This(var2);
        com.rd.veuisdk.tryyy.charr.doo var4 = (com.rd.veuisdk.tryyy.charr.doo) this.This.get(var2);
        if (var2 == this.darkness) {
            var1.thing.This(100);
            var1.thing.setChecked(true);
            var1.This.setTextColor(this.acknowledge);
        } else {
            var1.thing.This(0);
            var1.thing.setChecked(false);
            var1.This.setTextColor(this.I);
        }

        var1.thing.setImageResource(var4.thing);
        if (null != var4.This) {
            var1.This.setText(var4.This.name());
        } else {
            var1.This.setText(string.none);
        }

    }

    public void This(int var1) {
        this.darkness = var1;
        this.notifyDataSetChanged();
    }

    public int getItemCount() {
        return this.This.size();
    }

    public com.rd.veuisdk.tryyy.charr.doo thing(int var1) {
        return 0 <= var1 && var1 <= this.getItemCount() - 1 ? (com.rd.veuisdk.tryyy.charr.doo)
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
            //LogUtil.i(thisss.this.thing, "onClick: >>" + this.thing + " " + thisss.this.darkness);
            if (thisss.this.darkness != this.thing) {
                thisss.this.darkness = this.thing;
                thisss.this.notifyDataSetChanged();
                if (null != thisss.this.mine) {
                    thisss.this.mine.This(this.thing);
                }
            }

        }
    }

    class forr extends ViewHolder {
        TextView This;
        ExtCircleSimpleDraweeView thing;

        forr(View var2) {
            super(var2);
            this.This = (TextView) var2.findViewById(id.tvItemCaption);
            this.thing = (ExtCircleSimpleDraweeView) var2.findViewById(id.ivItemImage);
        }
    }

    public interface doo {
        void This(int var1);
    }
}

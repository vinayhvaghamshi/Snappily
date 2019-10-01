package com.rd.veuisdk.dooo;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.widget.TextView;

import com.facebook.drawee.view.SimpleDraweeView;
import com.rd.lib.ui.PreviewFrameLayout;
import com.rd.veuisdk.R;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.ae.model.AETemplateInfo;
import com.rd.veuisdk.ui.casee;

import java.util.ArrayList;
import java.util.List;

public class iff extends Adapter<com.rd.veuisdk.dooo.iff.forr> {
    private List<AETemplateInfo> This = new ArrayList();
    private String thing = "AEModeAdapter";
    private LayoutInflater of;
    private int darkness = 0;
    private com.rd.veuisdk.dooo.iff.doo I;

    public void This(com.rd.veuisdk.dooo.iff.doo var1) {
        this.I = var1;
    }

    public iff(
            Context var1) {
    }

    public void This(List<AETemplateInfo> var1) {
        this.This.clear();
        if (null != var1 && var1.size() > 0) {
            this.This.addAll(var1);
        }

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
        return var1;
    }

    public com.rd.veuisdk.dooo.iff.forr This(ViewGroup var1, int var2) {
        if (null == this.of) {
            this.of = LayoutInflater.from(var1.getContext());
        }

        View var3 = this.of.inflate(R.layout.item_ae_mode_layout, var1, false);
        com.rd.veuisdk.dooo.iff.ifff var4 = new com.rd.veuisdk.dooo.iff.ifff();
        var3.setOnClickListener(var4);
        var3.setTag(var4);
        com.rd.veuisdk.dooo.iff.forr var5 = new com.rd.veuisdk.dooo.iff.forr(var3);
        return var5;
    }

    public void This(com.rd.veuisdk.dooo.iff.forr var1, int var2) {
        com.rd.veuisdk.dooo.iff.ifff var3 = (com.rd.veuisdk.dooo.iff.ifff) var1.itemView.getTag();
        var3.This(var2);
        AETemplateInfo var4 = (AETemplateInfo) this.This.get(var2);
        var1.of.setAspectRatio((double) var4.This());
        casee.This(var1.thing, var4.V());
        var1.This.setText(var4.Tempest());
    }

    public int getItemCount() {
        return this.This.size();
    }

    public AETemplateInfo This(int var1) {
        return 0 <= var1 && var1 <= this.getItemCount() - 1 ? (AETemplateInfo) this.This.get(var1) : null;
    }

    class ifff implements OnClickListener {
        private int thing;

        ifff() {
        }

        public void This(int var1) {
            this.thing = var1;
        }

        public void onClick(View var1) {
            iff.this.darkness = this.thing;
            if (null != iff.this.I) {
                iff.this.I.This(this.thing);
            }

        }
    }

    class forr extends ViewHolder {
        TextView This;
        SimpleDraweeView thing;
        PreviewFrameLayout of;

        forr(View var2) {
            super(var2);
            this.of = (PreviewFrameLayout) var2.findViewById(R.id.previewFrame);
            this.This = (TextView) var2.findViewById(id.tvTitle);
            this.thing = (SimpleDraweeView) var2.findViewById(id.ivItemImage);
        }
    }

    public interface doo {
        void This(int var1);
    }
}

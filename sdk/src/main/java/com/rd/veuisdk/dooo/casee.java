package com.rd.veuisdk.dooo;

import android.content.Context;
import android.content.res.Resources;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.widget.TextView;

import com.rd.veuisdk.R.color;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.model.importt;
import com.rd.veuisdk.ui.ExtCircleSimpleDraweeView;
import com.rd.veuisdk.utils.voidd;

import java.util.ArrayList;
import java.util.List;

public class casee extends Adapter<casee.forr> {
    private List<importt> This;
    private String thing = "FilterAdapter";
    private LayoutInflater of;
    private int darkness = 0;
    private int I;
    private int acknowledge;
    private casee.doo mine;
    private boolean From = true;
    private int The = 100;

    public void This(casee.doo var1) {
        this.mine = var1;
    }

    public casee(Context var1) {
        Resources var2 = var1.getResources();
        this.I = var2.getColor(color.borderline_color);
        this.acknowledge = var2.getColor(color.main_orange);
        this.This = new ArrayList();
    }

    public int This() {
        return this.darkness;
    }

    public void This(boolean var1, List<importt> var2, int var3) {
        this.This(var1);
        this.This.clear();
        if (null != var2 && var2.size() > 0) {
            this.This.addAll(var2);
        }

        this.darkness = var3;
        this.The = 100;
        this.notifyDataSetChanged();
    }

    public void This(boolean var1) {
        this.From = var1;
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

    public casee.forr This(ViewGroup var1, int var2) {
        if (null == this.of) {
            this.of = LayoutInflater.from(var1.getContext());
        }

        View var3 = null;
        if (var2 == 0) {
            var3 = this.of.inflate(layout.fresco_list_item_1, var1, false);
        } else {
            var3 = this.of.inflate(layout.fresco_list_item_land, var1, false);
        }

        casee.iff var4 = new casee.iff();
        var3.setOnClickListener(var4);
        var3.setTag(var4);
        casee.forr var5 = new casee.forr(var3);
        return var5;
    }

    public void This(casee.forr var1, int var2) {
        casee.iff var3 = (casee.iff) var1.itemView.getTag();
        var3.This(var2);
        importt var4 = (importt) this.This.get(var2);
        if (var2 == this.darkness) {
            var1.thing.This(this.The);
            var1.thing.setChecked(true);
            var1.This.setTextColor(this.acknowledge);
        } else {
            var1.thing.This(0);
            var1.thing.setChecked(false);
            var1.This.setTextColor(this.I);
        }

        if (var2 == 0) {
            try {
                var1.thing.setImageResource(Integer.parseInt(var4.acknowledge()));
            } catch (Exception var6) {
                var1.thing.setImageResource(drawable.camera_effect_0);
            }
        } else {
            String var5 = var4.acknowledge();
            if (!TextUtils.isEmpty(var5)) {
                com.rd.veuisdk.ui.casee.This(var1.thing, var5);
            } else {
                var1.thing.setImageResource(var4.This());
            }
        }

        var1.This.setText(var4.darkness());
    }

    public void This(int var1) {
        this.darkness = var1;
        this.notifyDataSetChanged();
    }

    public void thing(int var1) {
        this.darkness = var1;
        this.The = 1;
        this.notifyDataSetChanged();
    }

    public void This(int var1, int var2) {
        this.darkness = var1;
        this.The = var2;
        this.notifyItemChanged(var1);
    }

    public void of(int var1) {
        this.darkness = var1;
        this.The = 100;
        this.notifyDataSetChanged();
    }

    public void darkness(int var1) {
        this.darkness = var1;
        this.The = 0;
        this.notifyDataSetChanged();
    }

    public int getItemCount() {
        return this.This.size();
    }

    public importt I(int var1) {
        return 0 <= var1 && var1 <= this.getItemCount() - 1 ? (importt) this.This.get(var1) : null;
    }

    class iff implements OnClickListener {
        private int thing;

        iff() {
        }

        public void This(int var1) {
            this.thing = var1;
        }

        public void onClick(View var1) {
            if (casee.this.darkness != this.thing) {
                importt var2 = casee.this.I(this.thing);
                if (null != var2) {
                    if (this.thing >= 1) {
                        if (!TextUtils.isEmpty(var2.From()) && voidd.isExist(var2.From())) {
                            casee.this.The = 100;
                        } else {
                            casee.this.The = 1;
                        }
                    } else {
                        casee.this.The = 100;
                    }
                }

                casee.this.darkness = this.thing;
                casee.this.notifyDataSetChanged();
                if (null != casee.this.mine) {
                    casee.this.mine.This(this.thing);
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

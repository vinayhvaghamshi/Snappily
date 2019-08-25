package com.rd.veuisdk.fragment;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.widget.CheckBox;
import android.widget.TextView;

import com.rd.vecore.models.MusicFilterType;
import com.rd.veuisdk.R;
import com.rd.veuisdk.R.color;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.model.gotoo;
import com.rd.veuisdk.ui.ExtCircleSimpleDraweeView;
import com.rd.veuisdk.utils.shortt;

import java.util.ArrayList;
import java.util.List;

public class classs extends com.rd.veuisdk.fragment.forr {
    private shortt acknowledge;
    private classs.doo mine;
    private RecyclerView From;
    private classs.ifff The;
    private CheckBox Tempest;
    private int V = 0;

    public classs() {
    }

    public static classs This() {
        Bundle var0 = new Bundle();
        classs var1 = new classs();
        var1.setArguments(var0);
        return var1;
    }

    public void onAttach(Context var1) {
        super.onAttach(var1);
        this.darkness = var1;
        if (var1 instanceof shortt) {
            this.acknowledge = (shortt) var1;
        }

        if (var1 instanceof classs.doo) {
            this.mine = (classs.doo) var1;
        }

    }

    @SuppressLint("WrongConstant")
    public View onCreateView(LayoutInflater var1, ViewGroup var2, Bundle var3) {
        this.of = var1.inflate(R.layout.fragment_video_edit_filter_lookup, (ViewGroup) null);
        this.Tempest = (CheckBox) this.This(id.cbApplyToAll);
        this.From = (RecyclerView) this.This(id.recyclerViewFilter);
        this.From.setLayoutManager(new LinearLayoutManager(this.getContext(), 0, false));
        this.From.setItemAnimator(new DefaultItemAnimator());
        this.The = new classs.ifff(this.getContext());
        this.The.This(new classs.forr() {
            public void This(gotoo var1) {
                classs.this.This(var1);
            }
        });
        this.From.setAdapter(this.The);
        ArrayList var4 = this.thing();
        if (null != this.acknowledge) {
            int var5 = this.acknowledge.What().darkness();
            this.V = this.This(var4, var5);
        }

        this.The.This(var4, this.V);
        this.Tempest.setVisibility(8);
        return this.of;
    }

    public void onDestroyView() {
        super.onDestroyView();
    }

    private int This(ArrayList<gotoo> var1, int var2) {
        int var3 = 0;
        int var4 = var1.size();

        for (int var5 = 0; var5 < var4; ++var5) {
            if (((gotoo) var1.get(var5)).This() == var2) {
                var3 = var5;
                break;
            }
        }

        return var3;
    }

    private ArrayList<gotoo> thing() {
        ArrayList var1 = new ArrayList();
        String[] var2 = this.getResources().getStringArray(R.array.music_filter_titles);
        var1.add(new gotoo(var2[0], R.drawable.music_effect_0, MusicFilterType.MUSIC_FILTER_NORMAL.ordinal()));
        var1.add(new gotoo(var2[1], R.drawable.music_effect_1, MusicFilterType.MUSIC_FILTER_BOY.ordinal()));
        var1.add(new gotoo(var2[2], drawable.music_effect_2, MusicFilterType.MUSIC_FILTER_GIRL.ordinal()));
        var1.add(new gotoo(var2[3], drawable.music_effect_3, MusicFilterType.MUSIC_FILTER_MONSTER.ordinal()));
        var1.add(new gotoo(var2[4], drawable.music_effect_4, MusicFilterType.MUSIC_FILTER_CARTOON.ordinal()));
        var1.add(new gotoo(var2[5], drawable.music_effect_5, MusicFilterType.MUSIC_FILTER_REVERB.ordinal()));
        var1.add(new gotoo(var2[6], drawable.music_effect_6, MusicFilterType.MUSIC_FILTER_ECHO.ordinal()));
        var1.add(new gotoo(var2[7], drawable.music_effect_7, MusicFilterType.MUSIC_FILTER_ROOM.ordinal()));
        var1.add(new gotoo(var2[8], drawable.music_effect_8, MusicFilterType.MUSIC_FILTER_DANCE.ordinal()));
        var1.add(new gotoo(var2[9], drawable.music_effect_9, MusicFilterType.MUSIC_FILTER_KTV.ordinal()));
        var1.add(new gotoo(var2[10], drawable.music_effect_10, MusicFilterType.MUSIC_FILTER_FACTORY.ordinal()));
        var1.add(new gotoo(var2[11], drawable.music_effect_11, MusicFilterType.MUSIC_FILTER_ARENA.ordinal()));
        var1.add(new gotoo(var2[12], drawable.music_effect_12, MusicFilterType.MUSIC_FILTER_ELECTRI.ordinal()));
        return var1;
    }

    private void This(gotoo var1) {
        this.acknowledge.What().of(var1.This());
        this.mine.is();
    }

    class ifff extends Adapter<classs.ifff.iff> {
        private LayoutInflater of;
        private int darkness = 0;
        private int I;
        private int acknowledge;
        List<gotoo> This = new ArrayList();
        private classs.forr mine;

        public gotoo This(int var1) {
            return (gotoo) this.This.get(var1);
        }

        public void This(classs.forr var1) {
            this.mine = var1;
        }

        public void This(ArrayList<gotoo> var1, int var2) {
            this.This.clear();
            if (null != var1) {
                this.This.addAll(var1);
            }

            this.darkness = var2;
            this.notifyDataSetChanged();
        }

        public ifff(Context var2) {
            Resources var3 = var2.getResources();
            this.I = var3.getColor(color.borderline_color);
            this.acknowledge = var3.getColor(color.main_orange);
        }

        @NonNull
        @Override
        public iff onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
            return This(viewGroup, i);
        }

        @Override
        public void onBindViewHolder(@NonNull iff iff, int i) {
            This(iff, i);
        }

        public int getItemViewType(int var1) {
            return 0;
        }

        public classs.ifff.iff This(ViewGroup var1, int var2) {
            if (null == this.of) {
                this.of = LayoutInflater.from(var1.getContext());
            }

            View var3 = this.of.inflate(R.layout.fresco_list_item, var1, false);
            classs.ifff.doo var4 = new classs.ifff.doo();
            var3.setOnClickListener(var4);
            var3.setTag(var4);
            classs.ifff.iff var5 = new classs.ifff.iff(var3);
            return var5;
        }

        public void This(classs.ifff.iff var1, int var2) {
            classs.ifff.doo var3 = (classs.ifff.doo) var1.itemView.getTag();
            var3.This(var2);
            gotoo var4 = this.This(var2);
            if (var2 == this.darkness) {
                var1.thing.This(100);
                var1.thing.setChecked(true);
                var1.This.setTextColor(this.acknowledge);
            } else {
                var1.thing.This(0);
                var1.thing.setChecked(false);
                var1.This.setTextColor(this.I);
            }

            var1.thing.setImageResource(var4.of());
            var1.This.setText(var4.thing());
        }

        public int getItemCount() {
            return this.This.size();
        }

        class doo implements OnClickListener {
            private int thing;

            doo() {
            }

            public void This(int var1) {
                this.thing = var1;
            }

            public void onClick(View var1) {
                if (ifff.this.darkness != this.thing) {
                    ifff.this.darkness = this.thing;
                    ifff.this.notifyDataSetChanged();
                    if (null != ifff.this.mine) {
                        ifff.this.mine.This((gotoo) ifff.this.This.get(this.thing));
                    }
                }

            }
        }

        class iff extends ViewHolder {
            TextView This;
            ExtCircleSimpleDraweeView thing;

            iff(View var2) {
                super(var2);
                this.This = (TextView) var2.findViewById(id.tvItemCaption);
                this.thing = (ExtCircleSimpleDraweeView) var2.findViewById(id.ivItemImage);
            }
        }
    }

    public interface forr {
        void This(gotoo var1);
    }

    public interface doo {
        void is();
    }
}

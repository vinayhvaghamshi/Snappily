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
import android.widget.HorizontalScrollView;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.RadioGroup.OnCheckedChangeListener;

import com.rd.lib.utils.CoreUtils;
import com.rd.veuisdk.R.color;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.fragment.dooo.neww;
import com.rd.veuisdk.ui.ExtCircleSimpleDraweeView;
import com.rd.veuisdk.utils.constt;
import com.rd.veuisdk.utils.shortt;

import java.util.ArrayList;
import java.util.List;

@SuppressLint({"ValidFragment"})
public class casee extends forr {
    private constt acknowledge;
    private Context mine;
    private neww From;
    private RadioGroup The;
    private boolean Tempest;
    private int V = 0;
    private int i = 0;
    private com.rd.veuisdk.fragment.dooo.forr Though;
    private RecyclerView thiss;
    private casee.dooo be;
    private HorizontalScrollView madness;
    private OnCheckedChangeListener yet;

    public void This(constt var1) {
        casee.this.acknowledge = var1;
        casee.this.V = casee.this.acknowledge.This();
        casee.this.i = casee.this.acknowledge.thing();
    }

    public casee() {
        casee.this.yet = new OnCheckedChangeListener() {
            public void onCheckedChanged(RadioGroup var1, int var2) {
                byte var3 = 0;
                if (var2 == id.rbFliterWuCha) {
                    var3 = 0;
                } else if (var2 == id.rbFliterGeTe) {
                    var3 = 1;
                } else if (var2 == id.rbFliterLemo) {
                    var3 = 2;
                } else if (var2 == id.rbFliterLengdiao) {
                    var3 = 3;
                } else if (var2 == id.rbFliterBomo) {
                    var3 = 4;
                } else if (var2 == id.rbFliterYese) {
                    var3 = 5;
                } else if (var2 == id.rbFliterHuaijiu) {
                    var3 = 6;
                }

                casee.this.be.This(casee.this.Though.This(var3));
            }
        };
    }

    public static casee This() {
        return new casee();
    }

    public void This(boolean var1) {
        casee.this.Tempest = var1;
    }

    public void onAttach(Context var1) {
        super.onAttach(var1);
        casee.this.mine = var1;
        casee.this.Though = new com.rd.veuisdk.fragment.dooo.forr(var1, casee.this.Tempest);
        casee.this.From = (neww) var1;
        if (var1 instanceof constt) {
            casee.this.acknowledge = (constt) var1;
        } else if (var1 instanceof shortt) {
            casee.this.acknowledge = ((shortt) var1).What();
            casee.this.V = casee.this.acknowledge.This();
            casee.this.i = casee.this.acknowledge.thing();
        }

    }

    public int thing() {
        return casee.this.V;
    }

    public int of() {
        return casee.this.i;
    }

    public void onCreate(Bundle var1) {
        super.onCreate(var1);
        casee.this.This = casee.this.getString(string.filter);
    }

    @SuppressLint({"InflateParams"})
    public View onCreateView(LayoutInflater var1, ViewGroup var2, Bundle var3) {
        casee.this.of = var1.inflate(layout.fragment_video_edit_filter, (ViewGroup) null);
        casee.this.thiss = (RecyclerView) casee.this.of.findViewById(id.recyclerViewFilter);
        if (!casee.this.Tempest) {
            casee.this.thiss.setPadding(0, CoreUtils.dpToPixel(15.0F), 0, 0);
        }

        casee.this.thiss.setLayoutManager(new LinearLayoutManager(casee.this.getContext(), 0, false));
        casee.this.thiss.setItemAnimator(new DefaultItemAnimator());
        casee.this.be = new casee.dooo(casee.this.getContext());
        casee.this.thiss.setAdapter(casee.this.be);
        casee.this.This(casee.this.of);
        return casee.this.of;
    }

    @SuppressLint("WrongConstant")
    private void This(View var1) {
        casee.this.madness = (HorizontalScrollView) casee.this.This(id.hsvFilterType);
        casee.this.The = (RadioGroup) var1.findViewById(id.rgFliter);
        casee.this.Though.thing(casee.this.i);
        if (casee.this.Tempest) {
            casee.this.madness.setVisibility(8);
            casee.this.The.setEnabled(false);
            View var2 = var1.findViewById(id.viewMidLine);
            if (null != var2) {
                var2.setVisibility(8);
            }

            ArrayList var3 = casee.this.Though.This(0);
            casee.this.be.This(var3);
        } else {
            casee.this.madness.setVisibility(0);
            casee.this.thing(casee.this.V);
            ArrayList var4 = casee.this.Though.This(casee.this.V);
            casee.this.be.This(var4);
            casee.this.The.setOnCheckedChangeListener(casee.this.yet);
        }

    }

    private void thing(int var1) {
        if (!casee.this.Tempest) {
            if (var1 == 1) {
                casee.this.The.check(id.rbFliterGeTe);
            } else if (var1 == 2) {
                casee.this.The.check(id.rbFliterLemo);
            } else if (var1 == 3) {
                casee.this.The.check(id.rbFliterLengdiao);
            } else if (var1 == 4) {
                casee.this.The.check(id.rbFliterBomo);
            } else if (var1 == 5) {
                casee.this.The.check(id.rbFliterYese);
            } else if (var1 == 6) {
                casee.this.The.check(id.rbFliterHuaijiu);
            } else {
                casee.this.The.check(id.rbFliterWuCha);
            }
        }

    }

    private int darkness() {
        int var1 = casee.this.The.getCheckedRadioButtonId();
        if (var1 == id.rbFliterWuCha) {
            return 0;
        } else if (var1 == id.rbFliterGeTe) {
            return 1;
        } else if (var1 == id.rbFliterLemo) {
            return 2;
        } else if (var1 == id.rbFliterLengdiao) {
            return 3;
        } else if (var1 == id.rbFliterBomo) {
            return 4;
        } else if (var1 == id.rbFliterYese) {
            return 5;
        } else {
            return var1 == id.rbFliterHuaijiu ? 6 : 0;
        }
    }

    private void This(int var1, int var2) {
        if (var2 == 40) {
            var2 = 1;
        } else if (var2 == 41) {
            var2 = 2;
        }

        casee.this.V = var1;
        casee.this.i = var2;
        casee.this.From.This(var1, var2);
    }

    class dooo extends Adapter<casee.dooo.iff> {
        private List<casee.iff> thing;
        private String of = "FilterAdapter";
        private LayoutInflater darkness;
        private int I;
        private int acknowledge;
        private int mine = 100;

        public dooo(Context var2) {
            Resources var3 = var2.getResources();
            this.I = var3.getColor(color.borderline_color);
            this.acknowledge = var3.getColor(color.main_orange);
            this.thing = new ArrayList();
        }

        public void This(List<casee.iff> var1) {
            this.thing.clear();
            if (null != var1 && var1.size() > 0) {
                this.thing.addAll(var1);
            }

            this.mine = 100;
            this.notifyDataSetChanged();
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

        public casee.dooo.iff This(ViewGroup var1, int var2) {
            if (null == this.darkness) {
                this.darkness = LayoutInflater.from(var1.getContext());
            }

            View var3 = this.darkness.inflate(layout.fresco_list_item, var1, false);
            casee.dooo.doo var4 = new casee.dooo.doo();
            var3.setOnClickListener(var4);
            var3.setTag(var4);
            casee.dooo.iff var5 = new casee.dooo.iff(var3);
            return var5;
        }

        public void This(casee.dooo.iff var1, int var2) {
            casee.dooo.doo var3 = (casee.dooo.doo) var1.itemView.getTag();
            var3.This(var2);
            casee.iff var4 = (casee.iff) this.thing.get(var2);
            if (var4.darkness) {
                var1.thing.This(this.mine);
                var1.thing.setChecked(true);
                var1.This.setTextColor(this.acknowledge);
            } else {
                var1.thing.This(0);
                var1.thing.setChecked(false);
                var1.This.setTextColor(this.I);
            }

            var1.thing.setImageResource(var4.This);
            var1.This.setText(var4.of);
        }

        public int getItemCount() {
            return this.thing.size();
        }

        public casee.iff This(int var1) {
            return 0 <= var1 && var1 <= this.getItemCount() - 1 ? (casee.iff) this.thing.get(var1) : null;
        }

        class doo implements OnClickListener {
            private int thing;

            doo() {
            }

            public void This(int var1) {
                this.thing = var1;
            }

            public void onClick(View var1) {
                int var2 = dooo.this.This(this.thing).thing;
                casee.this.Though.thing(var2);
                if (!casee.this.Tempest) {
                    casee.this.This(casee.this.darkness(), var2);
                } else {
                    casee.this.This(this.thing, var2);
                }

                dooo.this.notifyDataSetChanged();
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

    public static class iff {
        int This;
        int thing;
        String of;
        boolean darkness = false;

        public iff(int var1, String var2, int var3) {
            this.This = var1;
            this.of = var2;
            this.thing = var3;
        }

        public int This() {
            return this.thing;
        }

        public void This(boolean var1) {
            this.darkness = var1;
        }
    }
}

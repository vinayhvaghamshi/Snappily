package com.rd.veuisdk.dooo;

import com.rd.vecore.VirtualVideoView;

import android.annotation.SuppressLint;
import android.view.ViewConfiguration;
import android.view.MotionEvent;

import com.rd.veuisdk.utils.voidd;
import com.rd.veuisdk.ui.ExtCircleSimpleDraweeView;

import android.widget.TextView;

import com.rd.downfile.utils.IDownFileListener;

import android.util.Log;

import java.io.IOException;

import com.rd.veuisdk.utils.elsee;
import com.rd.lib.utils.FileUtils;
import com.rd.downfile.utils.IDownListener;
import com.rd.http.MD5;
import com.rd.veuisdk.utils.importt;
import com.rd.veuisdk.utils.switchh;
import com.rd.veuisdk.ui.casee;

import android.view.View;
import android.view.ViewGroup;
import android.content.res.Resources;

import java.util.ArrayList;

import com.rd.veuisdk.R;

import android.os.Message;
import android.os.Handler;

import com.rd.downfile.utils.DownLoadUtils;

import java.util.HashMap;

import android.content.Context;
import android.view.LayoutInflater;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class tryy extends RecyclerView.Adapter<tryy.neww> {
    private List<com.rd.veuisdk.model.iff> This;
    private String thing;
    private LayoutInflater of;
    private int darkness;
    private int I;
    private int acknowledge;
    private iff mine;
    private Context From;
    private boolean The;
    private int Tempest;
    private neww V;
    private HashMap<Long, DownLoadUtils> i;
    private boolean Though;
    private boolean thiss;
    private boolean be;
    private doo madness;
    private final int yet = 650;
    private Handler there;

    @SuppressLint("HandlerLeak")
    public tryy(final Context from) {
        this.thing = "EffectFilterAdapter";
        this.darkness = -1;
        this.The = false;
        this.Tempest = 100;
        this.i = null;
        this.Though = false;
        this.thiss = false;
        this.be = false;
        this.there = new Handler() {
            public void handleMessage(final Message message) {
                super.handleMessage(message);
                switch (message.what) {
                    case 650: {
                        tryy.this.notifyDataSetChanged();
                        break;
                    }
                }
            }
        };
        this.From = from;
        final Resources resources = from.getResources();
        this.I = resources.getColor(R.color.borderline_color);
        this.acknowledge = resources.getColor(R.color.main_orange);
        this.This = new ArrayList<com.rd.veuisdk.model.iff>();
    }

    public void This(final boolean the, final iff mine) {
        this.The = the;
        this.mine = mine;
    }

    public void This(final List<com.rd.veuisdk.model.iff> list, final int darkness) {
        this.This.clear();
        if (null != list && list.size() > 0) {
            this.This.addAll(list);
        }
        if (this.The) {
            this.darkness = -100;
        } else {
            this.darkness = darkness;
        }
        this.Tempest = 100;
        this.notifyDataSetChanged();
    }

    @NonNull
    @Override
    public neww onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return This(parent, viewType);
    }

    @Override
    public void onBindViewHolder(@NonNull neww holder, int position) {
        This(holder, position);
    }

    public int getItemViewType(final int n) {
        if (n >= 1) {
            return 1;
        }
        return 0;
    }

    public neww This(final ViewGroup viewGroup, final int n) {
        if (null == this.of) {
            this.of = LayoutInflater.from(viewGroup.getContext());
        }
        final View inflate = this.of.inflate(R.layout.effect_list_item, viewGroup, false);
        if (this.The) {
            if (n == 1) {
                final forr for1 = new forr();
                inflate.setOnTouchListener((View.OnTouchListener) for1);
                inflate.setTag((Object) for1);
            } else {
                final intt int1 = new intt();
                inflate.setOnClickListener((View.OnClickListener) int1);
                inflate.setTag((Object) int1);
            }
        } else {
            final intt int2 = new intt();
            inflate.setOnClickListener((View.OnClickListener) int2);
            inflate.setTag((Object) int2);
        }
        return new neww(inflate);
    }

    public void This(final neww new1, final int n) {
        if (this.The) {
            new1.thing.setChecked(false);
            new1.This.setTextColor(this.I);
            if (n == 0) {
                casee.This(new1.thing, R.drawable.effect_revoke);
                new1.This.setText(R.string.effect_filter_revoke);
                ((intt) new1.itemView.getTag()).This(n);
            } else if (n == 1) {
                casee.This(new1.thing, R.drawable.effect_eraser);
                new1.This.setText(R.string.effect_filter_eraser);
                ((forr) new1.itemView.getTag()).This(n, new1);
            } else {
                ((forr) new1.itemView.getTag()).This(n, new1);
                final com.rd.veuisdk.model.iff if1 = this.This.get(n - 2);
                casee.This(new1.thing, if1.acknowledge());
                new1.thing.setChecked(false);
                new1.This.setTextColor(this.I);
                new1.This.setText((CharSequence) if1.darkness());
            }
        } else {
            if (n == this.darkness) {
                new1.thing.This(this.Tempest);
                new1.thing.setChecked(true);
                new1.This.setTextColor(this.acknowledge);
            } else {
                new1.thing.This(100);
                new1.thing.setChecked(false);
                new1.This.setTextColor(this.I);
            }
            ((intt) new1.itemView.getTag()).This(n);
            if (n == 0) {
                casee.This(new1.thing, R.drawable.effect_time_none);
                new1.This.setText(R.string.none);
            } else {
                final com.rd.veuisdk.model.iff this2 = this.This(n);
                casee.This(new1.thing, this2.acknowledge());
                new1.This.setText((CharSequence) this2.darkness());
            }
        }
    }

    private void This(final int darkness, final int tempest) {
        this.darkness = darkness;
        this.Tempest = tempest;
        if (!this.The) {
            this.notifyItemChanged(darkness);
        } else if (null != this.V) {
            this.V.thing.This(tempest);
            this.V.thing.setChecked(true);
        }
    }

    private void thing(final int darkness) {
        this.darkness = darkness;
        this.Tempest = 100;
        if (!this.The) {
            this.notifyDataSetChanged();
        } else if (null != this.V) {
            this.V.thing.This(100);
            this.V.thing.setChecked(true);
        }
    }

    private void of(final int darkness) {
        this.darkness = darkness;
        this.Tempest = 0;
        if (!this.The) {
            this.notifyDataSetChanged();
        }
        switchh.This(this.From, R.string.please_check_network);
    }

    public int getItemCount() {
        if (this.The) {
            return this.This.size() + 2;
        }
        return this.This.size() + 1;
    }

    public com.rd.veuisdk.model.iff This(final int n) {
        if (0 <= n && n <= this.getItemCount() - 1) {
            int n2;
            if (this.The) {
                n2 = n - 2;
            } else {
                n2 = n - 1;
            }
            if (n2 >= 0) {
                return this.This.get(n2);
            }
        }
        return null;
    }

    public void This(final boolean though) {
        this.Though = though;
    }

    private String This(final String s) {
        return importt.i() + "/" + MD5.getMD5(s);
    }

    @SuppressLint("UseSparseArrays")
    private void This(final Context context, final int n, final com.rd.veuisdk.model.iff if1, final boolean b) {
        if (null == this.i) {
            this.i = new HashMap<Long, DownLoadUtils>();
        }
        if (!this.i.containsKey((long) n)) {
            final DownLoadUtils value = new DownLoadUtils(context, (long) n, if1.I(), this.This(if1.I()));
            value.setConfig(0L, 50, 100);
            value.DownFile((IDownFileListener) new IDownListener() {
                public void onFailed(final long l, final int n) {
                    if (tryy.this.Though) {
                        tryy.this.of((int) l);
                        if (n == -1) {
                            switchh.This(context, R.string.please_check_network);
                        }
                    }
                    if (null != tryy.this.i) {
                        tryy.this.i.remove(l);
                    }
                }

                public void onProgress(final long n, final int n2) {
                    if (tryy.this.Though) {
                        tryy.this.This((int) n, n2);
                    }
                }

                public void Finished(final long l, final String s) {
                    if (tryy.this.Though) {
                        try {
                            final String unzip = FileUtils.unzip(s, importt.i());
                            final int n = (int) l;
                            tryy.this.i.remove(l);
                            final com.rd.veuisdk.model.iff this2 = tryy.this.This(n);
                            this2.of(unzip);
                            elsee.This().This(context, this2, tryy.this.mine.This());
                            elsee.This().This(this2.I(), this2.This());
                            com.rd.veuisdk.ifff.forr.This().This(this2);
                            elsee.This().This(tryy.this.This);
                            tryy.this.thing(n);
                            if (b) {
                                tryy.this.This(this2);
                            } else {
                                tryy.this.mine.This(n);
                            }
                        } catch (IOException ex) {
                            ex.printStackTrace();
                        }
                    }
                }

                public void Canceled(final long n) {
                    Log.e(tryy.this.thing, "Canceled: xxx" + n);
                    if (tryy.this.Though) {
                        tryy.this.of((int) n);
                    }
                    if (null != tryy.this.i) {
                        tryy.this.i.remove(n);
                    }
                }
            });
            if (this.Though) {
                this.i.put((long) n, value);
            }
        } else {
            Log.e(this.thing, "download " + if1.I() + "  is mDownloading");
        }
    }

    private void This(final com.rd.veuisdk.model.iff if1) {
        this.darkness = -100;
        this.be = true;
        this.mine.This(if1);
    }

    class neww extends RecyclerView.ViewHolder {
        TextView This;
        ExtCircleSimpleDraweeView thing;

        neww(final View view) {
            super(view);
            this.This = (TextView) view.findViewById(R.id.tvItemCaption);
            this.thing = (ExtCircleSimpleDraweeView) view.findViewById(R.id.ivItemImage);
        }
    }

    class intt implements View.OnClickListener {
        private int thing;

        public void This(final int thing) {
            this.thing = thing;
        }

        public void onClick(final View view) {
            if (tryy.this.The) {
                tryy.this.mine.I();
            } else if (tryy.this.darkness != this.thing) {
                tryy.this.darkness = this.thing;
                if (this.thing > 0) {
                    final com.rd.veuisdk.model.iff this2 = tryy.this.This(this.thing);
                    if (voidd.isExist(this2.From())) {
                        tryy.this.notifyDataSetChanged();
                        tryy.this.mine.This(this.thing);
                    } else {
                        tryy.this.This(view.getContext(), this.thing, this2, false);
                    }
                } else {
                    tryy.this.notifyDataSetChanged();
                    tryy.this.mine.This(this.thing);
                }
            }
        }
    }

    private class doo implements Runnable {
        public int This;
        private neww of;

        private doo() {
            this.This = 0;
        }

        public void This(final int this2, final neww of) {
            this.This = this2;
            this.of = of;
        }

        @Override
        public void run() {
            tryy.this.darkness = this.This;
            if (this.This >= 2) {
                final com.rd.veuisdk.model.iff this2 = tryy.this.This(this.This);
                if (voidd.isExist(this2.From())) {
                    tryy.this.This(this2);
                } else {
                    tryy.this.V = this.of;
                    tryy.this.This(tryy.this.From, this.This, this2, true);
                }
            } else if (this.This == 1) {
                tryy.this.be = true;
                tryy.this.mine.of();
            }
        }
    }

    class forr implements View.OnTouchListener {
        private int thing;
        private neww of;

        public void This(final int thing, final neww of) {
            this.thing = thing;
            this.of = of;
        }

        @SuppressLint("ClickableViewAccessibility")
        public boolean onTouch(final View view, final MotionEvent motionEvent) {
            final int action = motionEvent.getAction();
            if (action != 0) {
                if (action == 1 || action == 3) {
                    tryy.this.thiss = false;
                    tryy.this.darkness = -100;
                    if (tryy.this.be) {
                        tryy.this.be = false;
                        if (this.thing >= 2) {
                            tryy.this.mine.thing();
                        } else if (this.thing == 1) {
                            tryy.this.mine.darkness();
                        } else {
                            tryy.this.mine.I();
                        }
                    } else if (null != tryy.this.madness) {
                        tryy.this.there.removeCallbacks((Runnable) tryy.this.madness);
                    }
                    tryy.this.there.sendEmptyMessage(650);
                }
                return false;
            }
            if (tryy.this.thiss) {
                return false;
            }
            tryy.this.be = false;
            tryy.this.thiss = true;
            if (null != tryy.this.madness) {
                tryy.this.there.removeCallbacks((Runnable) tryy.this.madness);
            } else {
                tryy.this.madness = new doo();
            }
            if (this.thing >= 1) {
                tryy.this.madness.This(this.thing, this.of);
                tryy.this.there.postDelayed((Runnable) tryy.this.madness, (long) ViewConfiguration.getLongPressTimeout());
            }
            return true;
        }
    }

    public interface iff {
        VirtualVideoView This();

        void This(final int p0);

        void This(final com.rd.veuisdk.model.iff p0);

        void thing();

        void of();

        void darkness();

        void I();
    }
}

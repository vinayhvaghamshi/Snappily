package com.rd.veuisdk.dooo;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Message;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.view.View.OnTouchListener;
import android.widget.TextView;

import com.rd.downfile.utils.DownLoadUtils;
import com.rd.downfile.utils.IDownListener;
import com.rd.http.MD5;
import com.rd.lib.utils.FileUtils;
import com.rd.vecore.VirtualVideoView;
import com.rd.veuisdk.R.color;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.ui.ExtCircleSimpleDraweeView;
import com.rd.veuisdk.ui.casee;
import com.rd.veuisdk.utils.elsee;
import com.rd.veuisdk.utils.importt;
import com.rd.veuisdk.utils.switchh;
import com.rd.veuisdk.utils.voidd;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class tryy extends Adapter<tryy.neww> {
    private List<com.rd.veuisdk.model.iff> This;
    private String thing = "EffectFilterAdapter";
    private LayoutInflater of;
    private int darkness = -1;
    private int I;
    private int acknowledge;
    private tryy.iff mine;
    private Context From;
    private boolean The = false;
    private int Tempest = 100;
    private tryy.neww V;
    private HashMap<Long, DownLoadUtils> i = null;
    private boolean Though = false;
    private boolean thiss = false;
    private boolean be = false;
    private tryy.doo madness;
    private final int yet = 650;
    private Handler there;

    @SuppressLint("HandlerLeak")
    public tryy(Context var1) {
        tryy.this.there = new Handler() {
            public void handleMessage(Message var1) {
                super.handleMessage(var1);
                switch (var1.what) {
                    case 650:
                        tryy.this.notifyDataSetChanged();
                    default:
                }
            }
        };
        tryy.this.From = var1;
        Resources var2 = var1.getResources();
        tryy.this.I = var2.getColor(color.borderline_color);
        tryy.this.acknowledge = var2.getColor(color.main_orange);
        tryy.this.This = new ArrayList();
    }

    public void This(boolean var1, tryy.iff var2) {
        tryy.this.The = var1;
        tryy.this.mine = var2;
    }

    public void This(List<com.rd.veuisdk.model.iff> var1, int var2) {
        tryy.this.This.clear();
        if (null != var1 && var1.size() > 0) {
            tryy.this.This.addAll(var1);
        }

        if (tryy.this.The) {
            tryy.this.darkness = -100;
        } else {
            tryy.this.darkness = var2;
        }

        tryy.this.Tempest = 100;
        tryy.this.notifyDataSetChanged();
    }

    @NonNull
    @Override
    public neww onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return This(viewGroup, i);
    }

    @Override
    public void onBindViewHolder(@NonNull neww neww, int i) {
        This(neww, i);
    }

    public int getItemViewType(int var1) {
        return var1 >= 1 ? 1 : 0;
    }

    public tryy.neww This(ViewGroup var1, int var2) {
        if (null == tryy.this.of) {
            tryy.this.of = LayoutInflater.from(var1.getContext());
        }

        View var3 = tryy.this.of.inflate(layout.effect_list_item, var1, false);
        tryy.intt var5;
        if (tryy.this.The) {
            if (var2 == 1) {
                tryy.forr var4 = new tryy.forr();
                var3.setOnTouchListener(var4);
                var3.setTag(var4);
            } else {
                var5 = new tryy.intt();
                var3.setOnClickListener(var5);
                var3.setTag(var5);
            }
        } else {
            var5 = new tryy.intt();
            var3.setOnClickListener(var5);
            var3.setTag(var5);
        }

        return new tryy.neww(var3);
    }

    public void This(tryy.neww var1, int var2) {
        tryy.intt var3;
        com.rd.veuisdk.model.iff var4;
        if (tryy.this.The) {
            var1.thing.setChecked(false);
            var1.This.setTextColor(tryy.this.I);
            if (var2 == 0) {
                casee.This(var1.thing, drawable.effect_revoke);
                var1.This.setText(string.effect_filter_revoke);
                var3 = (tryy.intt) var1.itemView.getTag();
                var3.This(var2);
            } else {
                tryy.forr var6;
                if (var2 == 1) {
                    casee.This(var1.thing, drawable.effect_eraser);
                    var1.This.setText(string.effect_filter_eraser);
                    var6 = (tryy.forr) var1.itemView.getTag();
                    var6.This(var2, var1);
                } else {
                    var6 = (tryy.forr) var1.itemView.getTag();
                    var6.This(var2, var1);
                    var4 = (com.rd.veuisdk.model.iff) tryy.this.This.get(var2 - 2);
                    casee.This(var1.thing, var4.acknowledge());
                    var1.thing.setChecked(false);
                    var1.This.setTextColor(tryy.this.I);
                    var1.This.setText(var4.darkness());
                }
            }
        } else {
            if (var2 == tryy.this.darkness) {
                var1.thing.This(tryy.this.Tempest);
                var1.thing.setChecked(true);
                var1.This.setTextColor(tryy.this.acknowledge);
            } else {
                var1.thing.This(100);
                var1.thing.setChecked(false);
                var1.This.setTextColor(tryy.this.I);
            }

            var3 = (tryy.intt) var1.itemView.getTag();
            var3.This(var2);
            if (var2 == 0) {
                casee.This(var1.thing, drawable.effect_time_none);
                var1.This.setText(string.none);
            } else {
                var4 = tryy.this.This(var2);
                String var5 = var4.acknowledge();
                casee.This(var1.thing, var5);
                var1.This.setText(var4.darkness());
            }
        }

    }

    private void This(int var1, int var2) {
        tryy.this.darkness = var1;
        tryy.this.Tempest = var2;
        if (!tryy.this.The) {
            tryy.this.notifyItemChanged(var1);
        } else if (null != tryy.this.V) {
            tryy.this.V.thing.This(var2);
            tryy.this.V.thing.setChecked(true);
        }

    }

    private void thing(int var1) {
        tryy.this.darkness = var1;
        tryy.this.Tempest = 100;
        if (!tryy.this.The) {
            tryy.this.notifyDataSetChanged();
        } else if (null != tryy.this.V) {
            tryy.this.V.thing.This(100);
            tryy.this.V.thing.setChecked(true);
        }

    }

    private void of(int var1) {
        tryy.this.darkness = var1;
        tryy.this.Tempest = 0;
        if (!tryy.this.The) {
            tryy.this.notifyDataSetChanged();
        }

        switchh.This(tryy.this.From, string.please_check_network);
    }

    public int getItemCount() {
        return tryy.this.The ? tryy.this.This.size() + 2 : tryy.this.This.size() + 1;
    }

    public com.rd.veuisdk.model.iff This(int var1) {
        if (0 <= var1 && var1 <= tryy.this.getItemCount() - 1) {
            boolean var2 = false;
            int var3;
            if (tryy.this.The) {
                var3 = var1 - 2;
            } else {
                var3 = var1 - 1;
            }

            if (var3 >= 0) {
                return (com.rd.veuisdk.model.iff) tryy.this.This.get(var3);
            }
        }

        return null;
    }

    public void This(boolean var1) {
        tryy.this.Though = var1;
    }

    private String This(String var1) {
        return importt.i() + "/" + MD5.getMD5(var1);
    }

    private void This(final Context var1, int var2, com.rd.veuisdk.model.iff var3, final boolean var4) {
        if (null == tryy.this.i) {
            tryy.this.i = new HashMap();
        }

        if (!tryy.this.i.containsKey((long) var2)) {
            DownLoadUtils var5 = new DownLoadUtils(var1, (long) var2, var3.I(), tryy.this.This(var3.I()));
            var5.setConfig(0L, 50, 100);
            var5.DownFile(new IDownListener() {
                public void onFailed(long var1x, int var3) {
                    if (tryy.this.Though) {
                        int var4x = (int) var1x;
                        tryy.this.of(var4x);
                        if (var3 == -1) {
                            switchh.This(var1, string.please_check_network);
                        }
                    }

                    if (null != tryy.this.i) {
                        tryy.this.i.remove(var1x);
                    }

                }

                public void onProgress(long var1x, int var3) {
                    if (tryy.this.Though) {
                        tryy.this.This((int) var1x, var3);
                    }

                }

                public void Finished(long var1x, String var3) {
                    if (tryy.this.Though) {
                        try {
                            String var4x = FileUtils.unzip(var3, importt.i());
                            int var5 = (int) var1x;
                            tryy.this.i.remove(var1x);
                            com.rd.veuisdk.model.iff var6 = tryy.this.This(var5);
                            var6.of(var4x);
                            elsee.This().This(var1, var6, tryy.this.mine.This());
                            elsee.This().This(var6.I(), var6.This());
                            com.rd.veuisdk.ifff.forr.This().This(var6);
                            elsee.This().This(tryy.this.This);
                            tryy.this.thing(var5);
                            if (var4) {
                                tryy.this.This(var6);
                            } else {
                                tryy.this.mine.This(var5);
                            }
                        } catch (IOException var7) {
                            var7.printStackTrace();
                        }
                    }

                }

                public void Canceled(long var1x) {
                    Log.e(tryy.this.thing, "Canceled: xxx" + var1x);
                    if (tryy.this.Though) {
                        int var3 = (int) var1x;
                        tryy.this.of(var3);
                    }

                    if (null != tryy.this.i) {
                        tryy.this.i.remove(var1x);
                    }

                }
            });
            if (tryy.this.Though) {
                tryy.this.i.put((long) var2, var5);
            }
        } else {
            Log.e(tryy.this.thing, "download " + var3.I() + "  is mDownloading");
        }

    }

    private void This(com.rd.veuisdk.model.iff var1) {
        tryy.this.darkness = -100;
        tryy.this.be = true;
        tryy.this.mine.This(var1);
    }

    public interface iff {
        VirtualVideoView This();

        void This(int var1);

        void This(com.rd.veuisdk.model.iff var1);

        void thing();

        void of();

        void darkness();

        void I();
    }

    class forr implements OnTouchListener {
        private int thing;
        private tryy.neww of;

        forr() {
        }

        public void This(int var1, tryy.neww var2) {
            this.thing = var1;
            this.of = var2;
        }

        public boolean onTouch(View var1, MotionEvent var2) {
            int var3 = var2.getAction();
            if (var3 == 0) {
                if (tryy.this.thiss) {
                    return false;
                } else {
                    tryy.this.be = false;
                    tryy.this.thiss = true;
                    if (null != tryy.this.madness) {
                        tryy.this.there.removeCallbacks(tryy.this.madness);
                    } else {
                        tryy.this.madness = tryy.this.new doo();
                    }

                    if (this.thing >= 1) {
                        tryy.this.madness.This(this.thing, this.of);
                        tryy.this.there.postDelayed(tryy.this.madness, (long) ViewConfiguration.getLongPressTimeout());
                    }

                    return true;
                }
            } else {
                if (var3 == 1 || var3 == 3) {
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
                        tryy.this.there.removeCallbacks(tryy.this.madness);
                    }

                    tryy.this.there.sendEmptyMessage(650);
                }

                return false;
            }
        }
    }

    private class doo implements Runnable {
        public int This;
        private tryy.neww of;

        private doo() {
            this.This = 0;
        }

        public void This(int var1, tryy.neww var2) {
            this.This = var1;
            this.of = var2;
        }

        public void run() {
            tryy.this.darkness = this.This;
            if (this.This >= 2) {
                com.rd.veuisdk.model.iff var1 = tryy.this.This(this.This);
                if (voidd.isExist(var1.From())) {
                    tryy.this.This(var1);
                } else {
                    tryy.this.V = this.of;
                    tryy.this.This(tryy.this.From, this.This, var1, true);
                }
            } else if (this.This == 1) {
                tryy.this.be = true;
                tryy.this.mine.of();
            }

        }
    }

    class intt implements OnClickListener {
        private int thing;

        intt() {
        }

        public void This(int var1) {
            this.thing = var1;
        }

        public void onClick(View var1) {
            if (tryy.this.The) {
                tryy.this.mine.I();
            } else if (tryy.this.darkness != this.thing) {
                tryy.this.darkness = this.thing;
                if (this.thing > 0) {
                    com.rd.veuisdk.model.iff var2 = tryy.this.This(this.thing);
                    if (voidd.isExist(var2.From())) {
                        tryy.this.notifyDataSetChanged();
                        tryy.this.mine.This(this.thing);
                    } else {
                        tryy.this.This(var1.getContext(), this.thing, var2, false);
                    }
                } else {
                    tryy.this.notifyDataSetChanged();
                    tryy.this.mine.This(this.thing);
                }
            }

        }
    }

    class neww extends ViewHolder {
        TextView This;
        ExtCircleSimpleDraweeView thing;

        neww(View var2) {
            super(var2);
            this.This = (TextView) var2.findViewById(id.tvItemCaption);
            this.thing = (ExtCircleSimpleDraweeView) var2.findViewById(id.ivItemImage);
        }
    }
}

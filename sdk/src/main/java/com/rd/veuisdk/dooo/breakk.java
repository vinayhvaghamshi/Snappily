package com.rd.veuisdk.dooo;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.RelativeLayout.LayoutParams;

import com.rd.cache.ImageResizer;
import com.rd.downfile.utils.DownLoadUtils;
import com.rd.downfile.utils.IDownListener;
import com.rd.lib.utils.CoreUtils;
import com.rd.veuisdk.R.color;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.ifff.gotoo;
import com.rd.veuisdk.model.doublee;
import com.rd.veuisdk.ui.CircleProgressBarView;
import com.rd.veuisdk.utils.importt;
import com.rd.veuisdk.utils.switchh;
import com.rd.veuisdk.utils.voidd;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

public class breakk extends BaseAdapter {
    private ArrayList<doublee> This = new ArrayList();
    private Context thing;
    private LayoutInflater of;
    private ImageResizer darkness;
    private float I;
    private boolean acknowledge = false;
    private int mine;
    private int From;
    private int The = 0;
    private GridView Tempest;
    private int V = 0;
    private HashMap<Long, breakk.doo> i = new HashMap();
    private ArrayList<Integer> Though = new ArrayList();
    private String thiss = "TTFAdapter";

    public breakk(Context var1, ImageResizer var2, boolean var3) {
        breakk.this.acknowledge = var3;
        breakk.this.thing = var1;
        breakk.this.I = breakk.this.thing.getResources().getDisplayMetrics().density;
        breakk.this.This.clear();
        breakk.this.of = LayoutInflater.from(breakk.this.thing);
        breakk.this.darkness = var2;
        breakk.this.mine = breakk.this.thing.getResources().getColor(color.transparent_white);
        breakk.this.From = breakk.this.thing.getResources().getColor(color.main_orange);
    }

    public void This(ArrayList<doublee> var1) {
        breakk.this.This.clear();
        breakk.this.This.addAll(var1);
        breakk.this.i.clear();
        breakk.this.notifyDataSetChanged();
    }

    public void This(int var1) {
        breakk.this.The = var1;
        breakk.this.notifyDataSetChanged();
    }

    public int getCount() {
        return breakk.this.This.size();
    }

    @Override
    public Object getItem(int position) {
        return position;
    }

    public doublee thing(int var1) {
        return (doublee) breakk.this.This.get(var1);
    }

    public long getItemId(int var1) {
        return (long) var1;
    }

    public void This() {
        breakk.this.This(0);
    }

    @SuppressLint("WrongConstant")
    public View getView(int var1, View var2, ViewGroup var3) {
        breakk.iff var4;
        breakk.forr var5;
        if (null == var2) {
            var4 = new breakk.iff();
            var2 = breakk.this.of.inflate(layout.item_ttf_layout, (ViewGroup) null);
            var4.darkness = (TextView) var2.findViewById(id.ttf_tv);
            var4.thing = (ImageView) var2.findViewById(id.ttf_img);
            var4.of = (ImageView) var2.findViewById(id.ttf_state);
            var4.I = (CircleProgressBarView) var2.findViewById(id.ttf_pbar);
            var5 = new breakk.forr();
            var4.of.setOnClickListener(var5);
            var4.of.setTag(var5);
            var2.setTag(var4);
        } else {
            var4 = (breakk.iff) var2.getTag();
            var5 = (breakk.forr) var4.of.getTag();
        }

        if (breakk.this.V != 0) {
            LayoutParams var6 = (LayoutParams) var4.thing.getLayoutParams();
            var6.height = breakk.this.V / 2;
            var4.thing.setLayoutParams(var6);
            var4.darkness.setLayoutParams(var6);
        }

        doublee var8 = breakk.this.thing(var1);
        if (null != var8) {
            if (var1 == 0) {
                var4.darkness.setVisibility(0);
                var4.darkness.setText(var8.of);
                var4.thing.setVisibility(8);
            } else {
                var4.darkness.setText("");
                var4.darkness.setVisibility(8);
                var4.thing.setVisibility(0);
                if (breakk.this.acknowledge) {
                    breakk.this.darkness.loadImage(var8.darkness, var4.thing);
                } else if ((double) breakk.this.I > 2.01D) {
                    breakk.this.darkness.loadImage(importt.of() + "/icon/icon_2_" + var8.This + "_n_@3x.png", var4.thing);
                } else {
                    breakk.this.darkness.loadImage(importt.of() + "/icon/icon_2_" + var8.This + "_n_@2x.png", var4.thing);
                }
            }

            var4.darkness.setTextColor(breakk.this.mine);
            var4.of.setVisibility(8);
            if (!var8.This() && var1 != 0) {
                boolean var7 = breakk.this.i.containsKey((long) var8.I);
                if (var7) {
                    var4.of.setVisibility(8);
                    var4.I.setVisibility(0);
                    var4.I.This(((breakk.doo) breakk.this.i.get((long) var8.I)).thing());
                } else {
                    var4.of.setImageResource(drawable.down_btn);
                    var4.of.setVisibility(0);
                    var4.I.setVisibility(8);
                }

                var5.This(var1, var4.of, var4.I);
            } else {
                var4.I.setVisibility(8);
                if (breakk.this.The == var1) {
                    if (var1 == 0) {
                        if (!breakk.this.acknowledge) {
                            var4.darkness.setTextColor(breakk.this.From);
                        } else {
                            var4.of.setVisibility(0);
                            var4.of.setImageResource(drawable.public_menu_sure);
                        }
                    } else if (!breakk.this.acknowledge) {
                        breakk.this.This(var8.of, var8.This, var4.thing);
                    } else {
                        var4.of.setVisibility(0);
                        var4.of.setImageResource(drawable.public_menu_sure);
                    }
                }
            }
        }

        return var2;
    }

    private void This(String var1, String var2, ImageView var3) {
        try {
            FileInputStream var4;
            if ((double) breakk.this.I > 2.01D) {
                var4 = new FileInputStream(var1.substring(0, var1.lastIndexOf("/")) + "/selected/icon_2_" + var2 + "_s_@3x.png");
            } else {
                var4 = new FileInputStream(var1.substring(0, var1.lastIndexOf("/")) + "/selected/icon_2_" + var2 + "_s_@2x.png");
            }

            Bitmap var5 = BitmapFactory.decodeStream(var4);
            var3.setImageBitmap(var5);
        } catch (FileNotFoundException var6) {
            var6.printStackTrace();
        }

    }

    public void This(GridView var1) {
        breakk.this.Tempest = var1;
        breakk.this.notifyDataSetChanged();
    }

    private View darkness(int var1) {
        try {
            return breakk.this.Tempest.getChildAt(var1 - breakk.this.Tempest.getFirstVisiblePosition());
        } catch (Exception var3) {
            var3.printStackTrace();
            return null;
        }
    }

    public void of(int var1) {
        breakk.this.V = var1;
    }

    @SuppressLint("WrongConstant")
    public void This(final int var1, ImageView var2, CircleProgressBarView var3) {
        if (breakk.this.i.size() <= 3) {
            if (null != breakk.this.thing && CoreUtils.checkNetworkInfo(breakk.this.thing) == 0) {
                switchh.This(breakk.this.thing, string.please_check_network);
            } else {
                Iterator var4 = breakk.this.Though.iterator();

                Integer var5;
                do {
                    if (!var4.hasNext()) {
                        final doublee var7 = breakk.this.thing(var1);
                        breakk.this.Though.add(var1);
                        String var8 = importt.This("temp_" + var7.This, breakk.this.acknowledge ? "zip" : "zipp");
                        DownLoadUtils var6 = new DownLoadUtils(breakk.this.thing, (long) var7.I, var7.thing, var8);
                        var6.setConfig(0L, 10, 500);
                        var6.DownFile(new IDownListener() {
                            public void onFailed(long var1x, int var3) {
                                Log.e(breakk.this.thiss, "onFailed: " + var1x + ">>" + var3);
                                breakk.this.i.remove(var1x);
                                breakk.this.notifyDataSetChanged();
                            }

                            @SuppressLint("WrongConstant")
                            public void onProgress(long var1x, int var3) {
                                breakk.doo var4 = (breakk.doo) breakk.this.i.get(var1x);
                                if (null != var4) {
                                    var4.This(var3);
                                    breakk.this.i.put(var1x, var4);
                                    breakk.doo var5 = (breakk.doo) breakk.this.i.get(var1x);
                                    if (var5 != null) {
                                        View var6 = breakk.this.darkness(var5.This());
                                        if (null != var6) {
                                            View var7x = var6.findViewById(id.ttf_state);
                                            var7x.setVisibility(8);
                                            CircleProgressBarView var8 = (CircleProgressBarView) var6.findViewById(id.ttf_pbar);
                                            var8.This(var5.thing());
                                            var8.setVisibility(0);
                                        }
                                    }
                                }

                            }

                            public void Canceled(long var1x) {
                                Log.e(breakk.this.thiss, "Canceled: " + var1x);
                                breakk.this.i.remove(var1x);
                                breakk.this.notifyDataSetChanged();
                            }

                            public void Finished(long var1x, String var3) {
                                String var4 = null;
                                try{
                                    breakk.this.The = var1;
                                    breakk.this.Though.remove(var1);
                                }catch (Exception ex){
                                    ex.printStackTrace();
                                }

                                try {
                                    var4 = voidd.unzip(var3, importt.of());
                                } catch (IOException var8) {
                                    var8.printStackTrace();
                                }

                                File var5 = new File(var4);
                                String[] var6 = var5.list(new FilenameFilter() {
                                    public boolean accept(File var1x, String var2) {
                                        return var2.toLowerCase().endsWith(".ttf".toLowerCase());
                                    }
                                });
                                if (null != var6 && var6.length > 0 && !TextUtils.isEmpty(var4)) {
                                    var7.of = (new File(var4, var6[0])).getAbsolutePath();
                                }

                                gotoo.This().This(var7);
                                breakk.this.i.remove(var1x);
                                breakk.this.notifyDataSetChanged();
                                if (null != breakk.this.thing) {
                                    Intent var7x = new Intent("action_ttf");
                                    var7x.putExtra("ttf_item", var7.of);
                                    var7x.putExtra("ttf_item_position", var1);
                                    breakk.this.thing.sendBroadcast(var7x);
                                }

                            }
                        });
                        breakk.this.i.put((long) var7.I, new breakk.doo (var1, 0));
                        if (null != var2) {
                            var2.setVisibility(8);
                        }

                        var3.setVisibility(0);
                        var3.This(0);
                        return;
                    }

                    var5 = (Integer) var4.next();
                } while (var5 != var1);

            }
        }
    }

    public void thing() {
        if (null != breakk.this.i && breakk.this.i.size() > 0) {
            breakk.this.i.clear();
            DownLoadUtils.forceCancelAll();
        }

    }

    private class doo {
        private int thing;
        private int of;

        public int This() {
            return this.thing;
        }

        public int thing() {
            return this.of;
        }

        public void This(int var1) {
            this.of = var1;
        }

        public String toString() {
            return "LineProgress [position=" + this.thing + ", progress=" + this.of + "]";
        }

        public doo(int var2, int var3) {
            this.thing = var2;
            this.of = var3;
        }
    }

    private class iff {
        private ImageView thing;
        private ImageView of;
        private TextView darkness;
        private CircleProgressBarView I;

        private iff() {
        }
    }

    private class forr implements OnClickListener {
        private int thing;
        private ImageView of;
        private CircleProgressBarView darkness;

        private forr() {
        }

        public void This(int var1, ImageView var2, CircleProgressBarView var3) {
            this.thing = var1;
            this.of = var2;
            this.darkness = var3;
        }

        public void onClick(View var1) {
            breakk.this.This(this.thing, this.of, this.darkness);
        }
    }
}

package com.rd.veuisdk;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap.CompressFormat;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.LinearLayout.LayoutParams;

import com.rd.cache.GalleryImageFetcher;
import com.rd.cache.HttpImageFetcher;
import com.rd.cache.ImageResizer;
import com.rd.cache.ImageCache.ImageCacheParams;
import com.rd.lib.utils.CoreUtils;
import com.rd.lib.utils.ThreadPoolUtils;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.dooo.breakk;
import com.rd.veuisdk.ifff.gotoo;
import com.rd.veuisdk.model.doublee;
import com.rd.veuisdk.newww.forr;
import com.rd.veuisdk.ui.CircleProgressBarView;
import com.rd.veuisdk.utils.switchh;

import java.util.ArrayList;

public class charr {
    private GridView thing;
    private ImageResizer of;
    public breakk This;
    private Context darkness;
    private boolean I;
    private String acknowledge = null;
    private boolean mine = false;
    private OnItemClickListener From;
    private charr.doo The;
    private ArrayList<doublee> Tempest;
    private int V;
    private Handler i;
    private float Though;
    private String thiss;

    @SuppressLint("HandlerLeak")
    public charr(GridView var1, charr.doo var2, boolean var3, String var4) {
        charr.this.From = new OnItemClickListener() {
            public void onItemClick(AdapterView<?> var1, View var2, int var3, long var4) {
                doublee var6 = charr.this.This.thing(var3);
                if (!var6.This() && var3 != 0) {
                    ImageView var7 = (ImageView) var2.findViewById(R.id.ttf_state);
                    CircleProgressBarView var8 = (CircleProgressBarView) var2.findViewById(id.ttf_pbar);
                    if (null != var7 && null != var8) {
                        charr.this.This.This(var3, var7, var8);
                    } else {
                        switchh.This(var1.getContext(), string.download_error);
                    }
                } else {
                    charr.this.The.This(var6.of, var3);
                    charr.this.This.This(var3);
                }

            }
        };
        charr.this.V = 4;
        charr.this.i = new Handler() {
            public void handleMessage(Message var1) {
                switch (var1.what) {
                    case 4:
                        if (charr.this.Tempest != null) {
                            doublee var2 = new doublee();
                            var2.of = charr.this.darkness.getString(string.default_ttf);
                            var2.This = "defaultttf";
                            charr.this.Tempest.add(var2);

                            for (int var3 = charr.this.Tempest.size() - 2; var3 >= 0; --var3) {
                                charr.this.Tempest.set(var3 + 1, charr.this.Tempest.get(var3));
                            }

                            charr.this.Tempest.set(0, var2);
                            charr.this.This.This(charr.this.Tempest);
                            this.postDelayed(new Runnable() {
                                public void run() {
                                    charr.this.This.This(charr.this.thing);
                                }
                            }, 300L);
                            if (charr.this.I) {
                                charr.this.I();
                            }
                        }
                    default:
                }
            }
        };
        charr.this.Though = 1.7777778F;
        charr.this.thiss = "TTF";
        charr.this.darkness = var1.getContext();
        charr.this.The = var2;
        charr.this.thing = var1;
        charr.this.acknowledge = var4;
        charr.this.mine = !TextUtils.isEmpty(charr.this.acknowledge);
        charr.this.I = var3;
        ImageCacheParams var5 = new ImageCacheParams(charr.this.darkness, (String) null);
        var5.compressFormat = CompressFormat.PNG;
        var5.setMemCacheSizePercent(0.1F);
        if (charr.this.mine) {
            charr.this.of = new HttpImageFetcher(charr.this.darkness, 220, 98);
        } else {
            charr.this.of = new GalleryImageFetcher(charr.this.darkness, 220, 98);
        }

        charr.this.of.addImageCache(charr.this.darkness, var5);
        charr.this.This = new breakk(charr.this.darkness, charr.this.of, charr.this.mine);
        charr.this.thing.setAdapter(charr.this.This);
        charr.this.thing.setOnItemClickListener(charr.this.From);
        charr.this.thing();
    }

    public void This() {
        if (null != charr.this.This) {
            charr.this.This.This();
        }

    }

    public void thing() {
        charr.this.of.setExitTasksEarly(false);
        int var1 = charr.this.This.getCount();
        if (var1 == 0 || var1 == 1) {
            int var2 = CoreUtils.checkNetworkInfo(charr.this.thing.getContext().getApplicationContext());
            gotoo.This().This(charr.this.darkness);
            if (var2 == 0) {
                switchh.This(charr.this.thing.getContext(), string.please_check_network);
                charr.this.Tempest = gotoo.This().This(charr.this.mine);
                charr.this.i.sendEmptyMessage(4);
            } else {
                ThreadPoolUtils.execute(new Runnable() {
                    public void run() {
                        if (charr.this.mine) {
                            charr.this.Tempest = forr.thing(charr.this.acknowledge);
                        } else {
                            charr.this.Tempest = forr.This(charr.this.thing.getContext());
                        }

                        if (null != charr.this.Tempest) {
                            gotoo.This().This(charr.this.Tempest);
                        } else {
                            charr.this.Tempest = gotoo.This().This(charr.this.mine);
                        }

                        charr.this.i.sendEmptyMessage(4);
                    }
                });
            }
        }

    }

    void This(int var1) {
        charr.this.This.This(var1);
    }

    private void I() {
        charr.this.i.postDelayed(new Runnable() {
            @SuppressLint("WrongConstant")
            public void run() {
                DisplayMetrics var1 = CoreUtils.getMetrics();
                float var2 = (float) var1.heightPixels / ((float) var1.widthPixels + 0.0F);
                int var3 = var2 > charr.this.Though ? 3 : 2;
                int var4 = charr.this.This.getCount();
                int var5 = var4 % var3 == 0 ? var4 / var3 : var4 / var3 + 1;
                LayoutParams var6 = new LayoutParams(var5 * var1.widthPixels / 2, -1);
                charr.this.thing.setLayoutParams(var6);
                charr.this.thing.setColumnWidth(var1.widthPixels / 2);
                charr.this.thing.setStretchMode(0);
                if (var4 <= 3) {
                    charr.this.thing.setNumColumns(var4);
                } else {
                    charr.this.thing.setNumColumns(var5);
                }

            }
        }, 1000L);
    }

    public void thing(int var1) {
        charr.this.This.of(var1);
    }

    public void of() {
        if (null != charr.this.of) {
            charr.this.of.setExitTasksEarly(true);
            charr.this.of.flushCache();
        }

        charr.this.This.thing();
    }

    public void darkness() {
        charr.this.of();
        charr.this.of.cleanUpCache();
        charr.this.of = null;
        charr.this.The = null;
    }

    public interface doo {
        void This(String var1, int var2);
    }
}

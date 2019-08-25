package com.rd.veuisdk.dooo;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap.CompressFormat;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.ImageView;

import com.rd.cache.GalleryImageFetcher;
import com.rd.cache.HttpImageFetcher;
import com.rd.cache.ImageResizer;
import com.rd.cache.ImageCache.ImageCacheParams;
import com.rd.downfile.utils.DownLoadUtils;
import com.rd.downfile.utils.IDownFileListener;
import com.rd.http.MD5;
import com.rd.lib.utils.CoreUtils;
import com.rd.lib.utils.FileUtils;
import com.rd.veuisdk.R;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.ifff.charr;
import com.rd.veuisdk.ifff.elsee;
import com.rd.veuisdk.model.floatt;
import com.rd.veuisdk.ui.CircleProgressBarView;
import com.rd.veuisdk.ui.ExtListItemStyle;
import com.rd.veuisdk.utils.booleann;
import com.rd.veuisdk.utils.casee;
import com.rd.veuisdk.utils.importt;
import com.rd.veuisdk.utils.switchh;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

public class voidd extends BaseAdapter {
    private Context thing;
    private LayoutInflater of;
    private String darkness = voidd.class.getName();
    private ArrayList<floatt> I = new ArrayList();
    private ImageResizer acknowledge;
    private boolean mine = false;
    public boolean This = false;
    private int From = 0;
    private HashMap<Long, voidd.doo> The = new HashMap();

    private GridView Tempest;
    private final int V = 2;
    @SuppressLint("HandlerLeak")
    private Handler i = new Handler() {
        @SuppressLint("WrongConstant")
        public void handleMessage(Message var1) {
            switch (var1.what) {
                case 2:
                    voidd.doo
                            var2 = (voidd.doo) voidd.this.The.get(Long.parseLong(var1.obj.toString()));
                    if (null != var2) {
                        View var3 = voidd.this.darkness(var2.This());
                        if (null != var3) {
                            View var4 = var3.findViewById(id.ttf_state);
                            var4.setVisibility(8);
                            CircleProgressBarView var5 = (CircleProgressBarView) var3.findViewById(id.ttf_pbar);
                            var5.This(var2.thing());
                            var5.setVisibility(0);
                        }
                    }
                default:
            }
        }
    };

    public void This(ArrayList<floatt> var1) {
        this.From = 0;
        this.I.clear();
        Iterator var2 = var1.iterator();

        while (var2.hasNext()) {
            floatt var3 = (floatt) var2.next();
            this.I.add(var3);
        }

        this.thing();
        this.notifyDataSetChanged();
    }

    public int This(int var1) {
        int var2 = 0;
        int var3 = this.getCount();

        for (int var5 = 0; var5 < var3; ++var5) {
            floatt var4 = this.thing(var5);
            if (var4.i == var1) {
                var2 = var5;
                break;
            }
        }

        return var2;
    }

    public voidd(Context var1, boolean var2, boolean var3) {
        this.From = 0;
        this.This = var3;
        this.thing = var1;
        this.mine = var2;
        ImageCacheParams var4 = new ImageCacheParams(this.thing, "style_cache_dir");
        var4.setMemCacheSizePercent(0.05F);
        var4.setFormat(CompressFormat.PNG);
        if (var3) {
            this.acknowledge = new HttpImageFetcher(this.thing, 150, 150);
        } else {
            this.acknowledge = new GalleryImageFetcher(this.thing, 150, 150);
        }

        this.acknowledge.addImageCache(this.thing, var4);
        this.acknowledge.setImageFadeIn(true);
        this.of = LayoutInflater.from(this.thing);
    }

    public void This() {
        this.notifyDataSetChanged();
    }

    public void thing() {
        if (null != this.acknowledge) {
            this.acknowledge.setExitTasksEarly(false);
        }

    }

    public void of() {
        if (null != this.acknowledge) {
            this.acknowledge.setExitTasksEarly(true);
            this.acknowledge.flushCache();
        }

    }

    public int getCount() {
        return this.I.size();
    }

    @Override
    public Object getItem(int position) {
        return position;
    }

    public floatt thing(int var1) {
        return var1 >= this.I.size() ? null : (floatt) this.I.get(var1);
    }

    public long getItemId(int var1) {
        return (long) var1;
    }

    public void of(int var1) {
        if (var1 != this.From) {
            this.From = var1;
            this.notifyDataSetChanged();
        }

    }

    public int darkness() {
        return this.From;
    }

    @SuppressLint("WrongConstant")
    public View getView(int var1, View var2, ViewGroup var3) {
        voidd.iff var4;
        voidd.forr var5;
        if (null == var2) {
            var4 = new voidd.iff();
            var2 = this.of.inflate(R.layout.style_item_layout, (ViewGroup) null);
            var4.darkness = (ExtListItemStyle) var2.findViewById(id.style_item_src);
            var4.thing = (ImageView) var2.findViewById(id.ttf_state);
            var4.I = (CircleProgressBarView) var2.findViewById(id.ttf_pbar);
            var4.of = (ImageView) var2.findViewById(R.id.style_src);
            var5 = new voidd.forr();
            var4.thing.setOnClickListener(var5);
            var4.thing.setTag(var5);
            var2.setTag(var4);
        } else {
            var4 = (voidd.iff) var2.getTag();
            var5 = (voidd.forr) var4.thing.getTag();
        }

        var4.darkness.setSelected(this.From == var1);
        floatt var6 = this.thing(var1);
        if (null != var6) {
            if (null != var4.of) {
                if (this.This) {
                    this.acknowledge.loadImage(var6.darkness, var4.of);
                } else {
                    String var7 = "";
                    if (this.mine) {
                        var7 = importt.From() + "/icon/" + var6.thing + ".png";
                    } else {
                        var7 = importt.mine() + "/icon/" + var6.thing + ".png";
                    }

                    File var8 = new File(var7);
                    if (null != var8 && var8.exists()) {
                        this.acknowledge.loadImage(var7, var4.of);
                    }
                }
            }

            if (var6.mine) {
                var4.I.setVisibility(8);
                var4.thing.setVisibility(8);
            } else {
                boolean var9 = this.The.containsKey(var6.i);
                if (var9) {
                    var4.thing.setVisibility(8);
                    var4.I.setVisibility(0);
                    var4.I.This(((voidd.doo) this.The.get(var6.i)).thing());
                } else {
                    var4.thing.setVisibility(0);
                    var4.I.setVisibility(8);
                }

                var5.This(var1, var4.thing, var4.I);
            }
        }

        return var2;
    }

    @SuppressLint("WrongConstant")
    public void This(final int var1, ImageView var2, CircleProgressBarView var3) {
        if (this.The.size() < 3) {
            if (CoreUtils.checkNetworkInfo(this.thing) == 0) {
                switchh.This(this.thing, string.please_check_network);

            } else {
                final floatt var4 = this.thing(var1);
                if (null != var4 && !this.The.containsKey((long) var4.i)) {
                    String var5 = importt.This("temp_" + MD5.getMD5(var4.of), "zip");
                    DownLoadUtils var6 = new DownLoadUtils(this.thing, (long) var4.i, var4.of, var5);
                    var6.setMethod(false);
                    var6.setConfig(0L, 20, 500);
                    var6.DownFile(new IDownFileListener() {
                        public void onProgress(long var1x, int var3) {
                            voidd.doo var4x = (voidd.doo) voidd.this.The.get(var1x);
                            if (null != var4x) {
                                var4x.This(var3);
                                voidd.this.The.put(var1x, var4x);
                                voidd.this.i.obtainMessage(2, var1x).sendToTarget();
                            }

                        }

                        public void Canceled(long var1x) {
                            voidd.this.The.remove(var1x);
                            voidd.this.notifyDataSetChanged();
                            if (voidd.this.The.size() == 0) {
                                voidd.this.This(voidd.this.thing, false);
                            }

                        }

                        public void Finished(long var1x, String var3) {
                            voidd.this.This(var4, var1, var1x, var3);
                        }
                    });
                    this.The.put((long) var4.i, new voidd.doo(var1, 0));
                    var2.setVisibility(8);
                    var3.setVisibility(0);
                    var3.This(0);
                    this.notifyDataSetChanged();
                    this.This(this.thing, true);
                }
            }
        }

    }

    private void This(floatt var1, int var2, long var3, String var5) {
        File var6 = new File(var5);
        if (var6.exists()) {
            try {
                String var7 = null;
                if (this.mine) {
                    var7 = com.rd.veuisdk.utils.voidd.unzip(var6.getAbsolutePath(), importt.From());
                } else {
                    var7 = com.rd.veuisdk.utils.voidd.unzip(var6.getAbsolutePath(), importt.mine());
                }

                if (!TextUtils.isEmpty(var7)) {
                    var1.mine = true;
                    File var18;
                    if (this.mine) {
                        String var8 = var7 + var1.thing + "0.webp";
                        if (FileUtils.isExist(var8)) {
                            String var9 = var7 + var1.thing + "0.png";
                            booleann.This(var8, var9);
                        }
                    } else {
                        var18 = new File(var7);
                        File[] var19 = var18.listFiles();
                        if (null != var19 && var19.length > 0) {
                            File[] var10 = var19;
                            int var11 = var19.length;

                            for (int var12 = 0; var12 < var11; ++var12) {
                                File var13 = var10[var12];
                                if (!var13.isDirectory()) {
                                    String var14 = var13.getName();
                                    if (var14.trim().toLowerCase().endsWith(".webp".toLowerCase())) {
                                        String var15 = var7 + var14;
                                        String var16 = var15.replace("webp", "png");
                                        booleann.This(var15, var16);
                                    }
                                }
                            }
                        }
                    }

                    var18 = new File(var7, "config.json");

                    //Log.d("Secret",var18+" Secret");

                    casee.This(var18, var1);
                    var1.I = var18.getParent();
                    var6.delete();
                    Intent var20;
                    if (this.mine) {
                        var20 = new Intent("sub_downLoaded");
                        elsee.This().This(var1);
                    } else {
                        var20 = new Intent("special_downLoaded");
                        charr.This().This(var1);
                    }

                    var1.mine = true;
                    var20.putExtra("downloaded_item_position", var2);
                    this.thing.sendBroadcast(var20);
                }
            } catch (IOException var17) {
                var17.printStackTrace();
            }

            this.The.remove(var3);
            this.notifyDataSetChanged();
        }

        if (this.The.size() == 0) {
            this.This(this.thing, false);
        }

    }

    public void This(GridView var1) {
        this.Tempest = var1;
    }

    private View darkness(int var1) {
        try {
            return this.Tempest.getChildAt(var1 - this.Tempest.getFirstVisiblePosition());
        } catch (Exception var3) {
            var3.printStackTrace();
            return null;
        }
    }

    public void I() {
        if (null != this.acknowledge) {
            this.acknowledge.cleanUpCache();
            this.acknowledge = null;
        }

        if (null != this.I) {
            this.I.clear();
        }

        this.acknowledge();
    }

    public void acknowledge() {
        if (null != this.The && this.The.size() > 0) {
            this.The.clear();
            DownLoadUtils.forceCancelAll();
        }

        this.This(this.thing, false);
    }

    private void This(Context var1, boolean var2) {
        Intent var3 = new Intent("action_show_right_btn");
        var3.putExtra("item_is_downloading", var2);
        var1.sendBroadcast(var3);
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
            voidd.this.This(this.thing, this.of, this.darkness);
        }
    }

    private class iff {
        private ImageView thing;
        private ImageView of;
        private ExtListItemStyle darkness;
        private CircleProgressBarView I;

        private iff() {
        }
    }
}

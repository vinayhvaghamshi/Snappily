package com.rd.veuisdk.fragment;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface.OnCancelListener;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.AbsListView.OnScrollListener;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.PopupWindow.OnDismissListener;

import com.rd.cache.GalleryImageFetcher;
import com.rd.cache.ImageCache.ImageCacheParams;
import com.rd.gallery.IImageList;
import com.rd.gallery.IVideo;
import com.rd.gallery.ImageManager;
import com.rd.gallery.ImageManager.ImageListParam;
import com.rd.veuisdk.ExtPhotoActivity;
import com.rd.veuisdk.R.color;
import com.rd.veuisdk.R.dimen;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.dooo.elsee;
import com.rd.veuisdk.dooo.elsee.iff;
import com.rd.veuisdk.fragment.shortt.doo;
import com.rd.veuisdk.model.charr;
import com.rd.veuisdk.ui.BounceGridView;
import com.rd.veuisdk.ui.BucketListView;
import com.rd.veuisdk.ui.forr;
import com.rd.veuisdk.utils.returnn;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;

public class importt extends intt {
    private final String I = "VideoSelectFragment";
    private elsee acknowledge;
    private forr mine;
    private IImageList From;
    private GalleryImageFetcher The;
    private ArrayList<charr> Tempest = new ArrayList();
    private ArrayList<String> V = new ArrayList();
    private ArrayList<String> i = new ArrayList();
    private com.rd.veuisdk.dooo.forr Though;
    private doo thiss;
    private BounceGridView be;
    private RelativeLayout madness;
    private TextView yet;
    private ImageView there;
    private thisss is;
    private iff method;
    private OnItemClickListener in;
    private PopupWindow t;
    private View Hamlet;
    private long II;
    private int ii;
    private int What;
    private Handler s;

    public importt() {
        importt.this.in = new OnItemClickListener() {
            public void onItemClick(AdapterView<?> var1, View var2, int var3, long var4) {
                importt.this.thing(var3);
            }
        };
        importt.this.ii = 6;
        importt.this.What = 11;
        importt.this.s = new Handler(Looper.getMainLooper()) {
            @SuppressLint("WrongConstant")
            public void handleMessage(Message var1) {
                switch (var1.what) {
                    case 6:
                        importt.this.madness.setVisibility(importt.this.acknowledge.getCount() > 0 ? 8 : 0);
                        break;
                    case 11:
                        importt.this.t.showAsDropDown(importt.this.Hamlet);
                        importt.this.there.setImageResource(drawable.select_bucket_dropup);
                }

            }
        };
    }

    public void onAttach(Context var1) {
        super.onAttach(var1);
        importt.this.thiss = (doo) var1;
        importt.this.is = (thisss) var1;
        importt.this.method = (iff) var1;
    }

    public void onCreate(Bundle var1) {
        super.onCreate(var1);
        importt.this.This = importt.this.getString(string.select_media_title_video);
        importt.this.of();
    }

    public void This() {
        if (importt.this.acknowledge != null) {
            importt.this.acknowledge.notifyDataSetChanged();
        }

    }

    private void of() {
        ImageCacheParams var1 = new ImageCacheParams(importt.this.getActivity(), "video_thumbnails");
        var1.setMemCacheSizePercent(0.05F);
        importt.this.The = new GalleryImageFetcher(importt.this.getActivity(), importt.this.getResources().getDimensionPixelSize(dimen.video_list_grid_item_width), importt.this.getResources().getDimensionPixelSize(dimen.video_list_grid_item_height));
        importt.this.The.setLoadingImage((Bitmap) null);
        importt.this.The.addImageCache(importt.this.getActivity(), var1);
    }

    public View onCreateView(LayoutInflater var1, ViewGroup var2, Bundle var3) {
        importt.this.thing = var1.inflate(layout.video_select_layout, (ViewGroup) null);
        importt.this.be = (BounceGridView) importt.this.This(id.gridVideosSelector);
        importt.this.madness = (RelativeLayout) importt.this.This(id.rlNoVideos);
        importt.this.yet = (TextView) importt.this.This(id.tvVideoBuckname);
        importt.this.there = (ImageView) importt.this.This(id.ivVideoBucket);
        importt.this.yet.setText(string.all_video);
        LinearLayout var4 = (LinearLayout) importt.this.This(id.llVideoBucket);
        var4.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                importt.this.This(var1);
            }
        });
        importt.this.acknowledge = new elsee(importt.this.getActivity(), importt.this.The, true);
        importt.this.acknowledge.This((iff) importt.this.getActivity());
        importt.this.Though = new com.rd.veuisdk.dooo.forr(importt.this.getActivity(), importt.this.V, true);
        importt.this.be.setOnItemClickListener(importt.this.in);
        importt.this.be.setOnScrollListener(new OnScrollListener() {
            public void onScrollStateChanged(AbsListView var1, int var2) {
                if (var2 == 2) {
                    importt.this.The.setPauseWork(true);
                } else {
                    importt.this.The.setPauseWork(false);
                }

            }

            public void onScroll(AbsListView var1, int var2, int var3, int var4) {
            }
        });
        importt.this.be.setAdapter(importt.this.acknowledge);
        return importt.this.thing;
    }

    private void thing(int var1) {
        if (var1 == 0 && importt.this.method.of() && !importt.this.is.This()) {
            ExtPhotoActivity.This(importt.this.getActivity(), 105);
        } else if (importt.this.acknowledge.getCount() > 0) {
            charr var2 = importt.this.acknowledge.This(var1);
            var2.thing = !var2.thing;
            int var3 = importt.this.thiss.thing(var2);
            if (var3 == 0) {
                importt.this.acknowledge.notifyDataSetChanged();
            } else if (var3 == 2) {
                var2.thing = !var2.thing;
            } else if (var3 == 1) {
                importt.this.thiss.I();
            }

            importt.this. thiss.acknowledge();
        }

    }

    public void onStart() {
        super.onStart();
        if (importt.this.Tempest.size() > 0) {
            importt.this.acknowledge.This(importt.this.Tempest);
        } else {
            importt.this.darkness();
        }

    }

    private void darkness() {
        importt.this.This(false, false, true);
    }

    private void This(boolean var1, boolean var2, boolean var3) {
        if (importt.this.From != null) {
            importt.this.From.close();
            importt.this.From = null;
        }

        if (importt.this.mine != null) {
            importt.this.mine.cancel();
            importt.this.mine = null;
        }

        if (var2) {
            importt.this.mine = returnn.thing(importt.this.getActivity(), importt.this.getResources().getString(string.wait), true, true, (OnCancelListener) null);
        }

        ImageListParam var4 = ImageManager.allVideos(!var1 && !var2, true);
        importt.this.From = ImageManager.makeImageList(importt.this.getActivity().getContentResolver(), var4);
        HashMap var5 = importt.this.From.getBucketIds();
        Iterator var6 = var5.entrySet().iterator();

        while (var6.hasNext()) {
            Entry var7 = (Entry) var6.next();
            String var8 = (String) var7.getKey();
            if (var8 != null && var3) {
                importt.this.i.add(var8);
                importt.this.V.add((String) var5.get(var8));
            }
        }

        importt.this.This(true);
        importt.this.From.close();
    }

    private void This(boolean var1) {
        if (var1) {
            returnn.This(importt.this.getActivity(), string.isloading);
        }

        importt.this.Tempest.clear();
        importt.this.The.setExitTasksEarly(true);
        if (importt.this.From == null) {
            importt.this.The.setExitTasksEarly(false);
        } else {
            for (int var2 = 0; var2 < importt.this.From.getCount(); ++var2) {
                IVideo var3 = (IVideo) importt.this.From.getImageAt(var2);
                if (var3 != null && !TextUtils.isEmpty(var3.getDataPath()) && var3.getId() > 0L && var3.getDuration() >= 1500L) {
                    File var4 = new File(var3.getDataPath());
                    if (var4.exists() && !var4.getName().endsWith(".wmv")) {
                        charr var5 = new charr(var3);
                        importt.this.Tempest.add(var5);
                    }
                }
            }

            importt.this.acknowledge.This(importt.this.Tempest);
            importt.this.The.setExitTasksEarly(false);
            if (var1) {
                returnn.This();
            }

            importt.this.s.sendEmptyMessage(6);
        }
    }

    private void This(View var1) {
        if (SystemClock.uptimeMillis() - importt.this.II >= 1000L) {
            importt.this.II = SystemClock.uptimeMillis();
            View var2 = LayoutInflater.from(importt.this.getActivity()).inflate(layout.popup_window, (ViewGroup) null);
            importt.this.Hamlet = var1;
            final ImageListParam var3 = ImageManager.allVideos(true, true);
            importt.this.From = ImageManager.makeImageList(importt.this.getActivity().getContentResolver(), var3);
            final HashMap var4 = importt.this.From.getBucketIds();
            importt.this.i.clear();
            importt.this.V.clear();
            Thread var5 = new Thread(new Runnable() {
                public void run() {
                    Iterator var1 = var4.entrySet().iterator();

                    while (true) {
                        String var3x;
                        do {
                            if (!var1.hasNext()) {
                                importt.this.s.sendEmptyMessage(11);
                                return;
                            }

                            Entry var2 = (Entry) var1.next();
                            var3x = (String) var2.getKey();
                        } while (var3x == null);

                        var3.mBucketId = var3x;
                        importt.this.From = ImageManager.makeImageList(importt.this.getActivity().getContentResolver(), var3);
                        int var4x = 0;

                        for (int var5 = 0; var5 < importt.this.From.getCount(); ++var5) {
                            IVideo var6 = (IVideo) importt.this.From.getImageAt(var5);
                            if (var6 != null && !TextUtils.isEmpty(var6.getDataPath()) && var6.getId() > 0L && var6.getDuration() >= 1500L && (new File(var6.getDataPath())).exists()) {
                                ++var4x;
                            }
                        }

                        if (var4x >= 1) {
                            importt.this.i.add(var3x);
                            importt.this.V.add((String) var4.get(var3x));
                        }
                    }
                }
            });
            var5.start();
            BucketListView var6 = (BucketListView) ((BucketListView) var2.findViewById(id.lvBucket));
            var6.setAdapter(importt.this.Though);
            importt.this.t = new PopupWindow(var2, -2, -2, true);
            var6.setOnItemClickListener(new OnItemClickListener() {
                public void onItemClick(AdapterView<?> var1, View var2, int var3, long var4) {
                    if (var3 == 0) {
                        importt.this.yet.setText(string.allvideo);
                        importt.this.This(false, false, false);
                    } else {
                        importt.this.yet.setText((CharSequence) importt.this.V.get(var3 - 1));
                        ImageListParam var6 = ImageManager.allVideos(true, false);
                        var6.mBucketId = (String) importt.this.i.get(var3 - 1);
                        importt.this.From = ImageManager.makeImageList(importt.this.getActivity().getContentResolver(), var6);
                        importt.this.This(true);
                    }

                    importt.this.t.dismiss();
                }
            });
            importt.this.t.setTouchable(true);
            ColorDrawable var7 = new ColorDrawable(importt.this.getResources().getColor(color.white));
            importt.this.t.setBackgroundDrawable(var7);
            importt.this.t.setOnDismissListener(new OnDismissListener() {
                public void onDismiss() {
                    importt.this.there.setImageResource(drawable.select_bucket_dropdown);
                }
            });
        }
    }

    public void onDestroyView() {
        super.onDestroyView();
    }

    public void onDestroy() {
        if (null != importt.this.From) {
            importt.this.From.close();
            importt.this.From = null;
        }

        importt.this.be.setAdapter((ListAdapter) null);
        importt.this.The.cleanUpCache();
        importt.this.The = null;
        super.onDestroy();
    }

    public void thing() {
        importt.this.yet.setText(string.all_video);
        importt.this.This(false, false, false);
    }
}

package com.rd.veuisdk.fragment;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.fragment.app.FragmentActivity;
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
import com.rd.gallery.IImage;
import com.rd.gallery.IImageList;
import com.rd.gallery.ImageManager;
import com.rd.gallery.ImageManager.ImageListParam;
import com.rd.lib.utils.ThreadPoolUtils;
import com.rd.veuisdk.ExtPhotoActivity;
import com.rd.veuisdk.R;
import com.rd.veuisdk.R.dimen;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.dooo.elsee;
import com.rd.veuisdk.dooo.forr;
import com.rd.veuisdk.dooo.elsee.iff;
import com.rd.veuisdk.model.charr;
import com.rd.veuisdk.ui.BounceGridView;
import com.rd.veuisdk.ui.BucketListView;
import com.rd.veuisdk.utils.publicc;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;

public class shortt extends intt {
    private final String I = "PhotoSelectFragment";
    private elsee acknowledge;
    private boolean mine;
    private boolean From;
    private GalleryImageFetcher The;
    private ArrayList<charr> Tempest = new ArrayList();
    private IImageList V;
    private ArrayList<String> i = new ArrayList();
    private ArrayList<String> Though = new ArrayList();
    private forr thiss;
    private shortt.doo be;
    private BounceGridView madness;
    private RelativeLayout yet;
    private TextView there;
    private ImageView is;
    private thisss method;
    private iff in;
    private final int t = 5;
    private final int Hamlet = 6;
    private final int II = 11;
    private Handler ii;
    private Runnable What;
    private static Comparator<charr> s = new Comparator<charr>() {
        @Override
        public int compare(charr obj1, charr obj2) {
            if (obj1 == obj2) {
                return 0;
            }
            if (obj1 == null) {
                return -1;
            }
            if (obj2 == null) {
                return 1;
            }
            return 0;
        }

        public int This(charr var1, charr var2) {
            return var1.This.getDateTaken() > var2.This.getDateTaken() ? -1 : 1;
        }
    };
    private OnItemClickListener a;
    private PopupWindow name;
    private View That;

    public shortt() {
        shortt.this.ii = new Handler(Looper.getMainLooper()) {
            @SuppressLint("WrongConstant")
            public void handleMessage(Message var1) {
                switch (var1.what) {
                    case 5:
                        shortt.this.yet.setVisibility(0);
                        if (shortt.this.getActivity() != null) {
                            shortt.this.getActivity().runOnUiThread(shortt.this.What);
                        }
                        break;
                    case 6:
                        shortt.this.yet.setVisibility(8);
                        break;
                    case 11:
                        shortt.this.name.showAsDropDown(shortt.this.That);
                        shortt.this.is.setImageResource(drawable.select_bucket_dropup);
                }

            }
        };
        shortt.this.What = new Runnable() {
            public void run() {
                shortt.this.acknowledge.This(shortt.this.Tempest);
            }
        };
        shortt.this.a = new OnItemClickListener() {
            public void onItemClick(AdapterView<?> var1, View var2, int var3, long var4) {
                shortt.this.thing(var3);
            }
        };
    }

    public void onAttach(Context var1) {
        super.onAttach(var1);
        shortt.this.be = (shortt.doo) var1;
        shortt.this.method = (thisss) var1;
        shortt.this.in = (iff) var1;
    }

    public void onCreate(Bundle var1) {
        super.onCreate(var1);
        shortt.this.This = shortt.this.getString(string.select_media_title_photo);
        shortt.this.I();
    }

    public void This() {
        if (shortt.this.acknowledge != null) {
            shortt.this.acknowledge.notifyDataSetChanged();
        }

    }

    private void I() {
        ImageCacheParams var1 = new ImageCacheParams(shortt.this.getActivity(), "video_thumbnails");
        var1.setMemCacheSizePercent(0.05F);
        shortt.this.The = new GalleryImageFetcher(shortt.this.getActivity(), shortt.this.getResources().getDimensionPixelSize(dimen.video_list_grid_item_width), shortt.this.getResources().getDimensionPixelSize(dimen.video_list_grid_item_height));
        shortt.this.The.setLoadingImage((Bitmap) null);
        shortt.this.The.addImageCache(shortt.this.getActivity(), var1);
    }

    public View onCreateView(LayoutInflater var1, ViewGroup var2, Bundle var3) {
        shortt.this.thing = var1.inflate(R.layout.photo_select_layout, (ViewGroup) null);
        shortt.this.acknowledge = new elsee(shortt.this.getActivity(), shortt.this.The, shortt.this.method.This());
        shortt.this.acknowledge.This(shortt.this.in);
        shortt.this.madness = (BounceGridView) shortt.this.This(id.gridVideosSelector);
        shortt.this.yet = (RelativeLayout) shortt.this.This(id.rlNoVideos);
        shortt.this.there = (TextView) shortt.this.This(id.tvPhotoBuckname);
        shortt.this.is = (ImageView) shortt.this.This(id.ivSelectBucket);
        shortt.this.there.setText(R.string.album);
        LinearLayout var4 = (LinearLayout) shortt.this.thing.findViewById(R.id.llPhotoBucket);
        var4.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                shortt.this.This(var1);
            }
        });
        shortt.this.madness.setOnItemClickListener(shortt.this.a);
        shortt.this.madness.setOnScrollListener(new OnScrollListener() {
            public void onScrollStateChanged(AbsListView var1, int var2) {
                if (var2 == 2) {
                    shortt.this.The.setPauseWork(true);
                } else {
                    shortt.this.The.setPauseWork(false);
                }

            }

            public void onScroll(AbsListView var1, int var2, int var3, int var4) {
            }
        });
        shortt.this.madness.setAdapter(shortt.this.acknowledge);
        shortt.this.thiss = new forr(shortt.this.getActivity(), shortt.this.i, false);
        return shortt.this.thing;
    }

    public void onStart() {
        super.onStart();
        if (shortt.this.Tempest.size() > 0) {
            shortt.this.acknowledge.This(shortt.this.Tempest);
        } else {
            shortt.this.acknowledge();
        }

    }

    private void acknowledge() {
        shortt.this.This(true);
    }

    protected void This(final boolean var1) {
        ThreadPoolUtils.executeEx(new Runnable() {
            public void run() {
                shortt.this.thing(var1);
            }
        });
    }

    protected void thing() {
        synchronized (shortt.this) {
            shortt.this.From = true;
        }
    }

    protected void thing(boolean var1) {
        synchronized (shortt.this) {
            if (shortt.this.mine) {
                return;
            }

            shortt.this.mine = true;
            shortt.this.From = false;
            shortt.this.Tempest.clear();
        }

        if (shortt.this.getActivity() != null) {
            ImageListParam var2 = ImageManager.allPhotos(publicc.This(false), true);
            shortt.this.V = ImageManager.makeImageList(shortt.this.getActivity().getContentResolver(), var2);
            HashMap var3;
            if (var1) {
                var3 = shortt.this.V.getDCIMBucketIds();
            } else {
                var3 = shortt.this.V.getBucketIds();
            }

            shortt.this.V.close();
            Iterator var4 = var3.entrySet().iterator();

            while (var4.hasNext()) {
                Entry var5 = (Entry) var4.next();
                String var6 = (String) var5.getKey();
                if (var6 != null) {
                    shortt.this.This(var6);
                    synchronized (shortt.this) {
                        if (shortt.this.From) {
                            break;
                        }
                    }
                }
            }

            synchronized (shortt.this) {
                shortt.this.mine = false;
            }

            if (null != shortt.this.Tempest && shortt.this.Tempest.size() != 0) {
                shortt.this.ii.sendEmptyMessage(6);
            } else {
                shortt.this.ii.sendEmptyMessage(5);
            }

        }
    }

    protected synchronized void This(String var1) {
        FragmentActivity var2 = shortt.this.getActivity();
        if (var2 != null) {
            ImageListParam var3 = ImageManager.allPhotos(publicc.This(false));
            var3.mBucketId = var1;
            IImageList var4 = ImageManager.makeImageList(var2.getContentResolver(), var3);

            try {
                for (int var5 = 0; var5 < var4.getCount(); ++var5) {
                    IImage var6 = var4.getImageAt(var5);
                    charr var7 = new charr(var6);
                    if (var6.isValid()) {
                        shortt.this.Tempest.add(var7);
                    }

                    synchronized (shortt.this) {
                        if (shortt.this.From || shortt.this.getActivity() == null) {
                            return;
                        }
                    }
                }

                Collections.sort(shortt.this.Tempest, s);
                if (shortt.this.getActivity() != null) {
                    shortt.this.getActivity().runOnUiThread(shortt.this.What);
                }

            } finally {
                var4.close();
            }
        }
    }

    public void of() {
        shortt.this.thing();
    }

    public void onResume() {
        super.onResume();
        shortt.this.The.setExitTasksEarly(false);
    }

    public void onPause() {
        super.onPause();
        shortt.this.thing();
        shortt.this.The.setPauseWork(false);
        shortt.this.The.setExitTasksEarly(true);
        shortt.this.The.flushCache();
    }

    public void onDestroy() {
        shortt.this.madness.setAdapter((ListAdapter) null);
        shortt.this.The.cleanUpCache();
        shortt.this.The = null;
        super.onDestroy();
    }

    private void thing(int var1) {
        if (var1 == 0 && shortt.this.in.of() && !shortt.this.method.This()) {
            ExtPhotoActivity.This(shortt.this.getContext(), 105);
        } else if (shortt.this.acknowledge.getCount() > 0) {
            charr var2 = shortt.this.acknowledge.This(var1);
            if (var2 != null) {
                var2.thing = !var2.thing;
                int var3 = shortt.this.be.thing(var2);
                if (var3 == 0) {
                    shortt.this.acknowledge.notifyDataSetChanged();
                } else if (var3 == 2) {
                    var2.thing = !var2.thing;
                } else if (var3 == 1) {
                    shortt.this.be.I();
                }

                shortt.this.be.acknowledge();
            }
        }

    }

    private void This(View var1) {
        shortt.this.That = var1;
        View var2 = LayoutInflater.from(shortt.this.getActivity()).inflate(layout.popup_window, (ViewGroup) null);
        Thread var3 = new Thread(new Runnable() {
            public void run() {
                if (shortt.this.getActivity() != null) {
                    ImageListParam var1 = ImageManager.allPhotos(publicc.This(false), true);
                    shortt.this.V = ImageManager.makeImageList(shortt.this.getActivity().getContentResolver(), var1);
                    HashMap var2 = shortt.this.V.getBucketIds();
                    shortt.this.V.close();
                    shortt.this.i.clear();
                    shortt.this.Though.clear();
                    Iterator var3 = var2.entrySet().iterator();

                    while (var3.hasNext()) {
                        Entry var4 = (Entry) var3.next();
                        String var5 = (String) var4.getKey();
                        if (var5 != null) {
                            shortt.this.Though.add(var5);
                            shortt.this.i.add((String) var2.get(var5));
                        }
                    }

                    shortt.this.ii.sendEmptyMessage(11);
                }
            }
        });
        var3.start();
        BucketListView var4 = (BucketListView) ((BucketListView) var2.findViewById(id.lvBucket));
        var4.setAdapter(shortt.this.thiss);
        shortt.this.name = new PopupWindow(var2, -2, -2, true);
        var4.setOnItemClickListener(new OnItemClickListener() {
            public void onItemClick(AdapterView<?> var1, View var2, int var3, long var4) {
                if (var3 == 0) {
                    shortt.this.there.setText(string.allphoto);
                    shortt.this.This(false);
                } else if (var3 == 1) {
                    shortt.this.there.setText(string.album);
                    shortt.this.This(true);
                } else {
                    shortt.this.there.setText((CharSequence) shortt.this.i.get(var3 - 2));
                    shortt.this.Tempest.clear();
                    shortt.this.From = false;
                    shortt.this.This((String) shortt.this.Though.get(var3 - 2));
                }

                shortt.this.acknowledge.notifyDataSetChanged();
                if (null != shortt.this.Tempest && shortt.this.Tempest.size() != 0) {
                    shortt.this.ii.sendEmptyMessage(6);
                } else {
                    shortt.this.ii.sendEmptyMessage(5);
                }

                shortt.this.name.dismiss();
            }
        });
        shortt.this.name.setTouchable(true);
        ColorDrawable var5 = new ColorDrawable(shortt.this.getResources().getColor(R.color.white));
        var5.setAlpha(0);
        shortt.this.name.setBackgroundDrawable(var5);
        shortt.this.name.setOnDismissListener(new OnDismissListener() {
            public void onDismiss() {
                shortt.this.is.setImageResource(drawable.select_bucket_dropdown);
            }
        });
    }

    public void darkness() {
        shortt.this.there.setText(R.string.album);
        shortt.this.This(true);
    }

    public interface doo {
        int thing(charr var1);

        void I();

        void acknowledge();
    }
}

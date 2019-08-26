package com.rd.veuisdk.dooo;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.GridView;
import android.widget.ImageView;

import com.rd.cache.ImageResizer;
import com.rd.downfile.utils.DownLoadUtils;
import com.rd.downfile.utils.IDownFileListener;
import com.rd.lib.utils.CoreUtils;
import com.rd.veuisdk.R;
import com.rd.veuisdk.R.color;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.manager.FaceInfo;
import com.rd.veuisdk.ui.CircleImageView;
import com.rd.veuisdk.ui.CircleProgressBarView;
import com.rd.veuisdk.utils.switchh;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

public class bytee extends BaseAdapter {
    private ArrayList<FaceInfo> This;
    private Context thing;
    private LayoutInflater of;
    private ImageResizer darkness;
    private int I = 0;
    private int acknowledge = 0;
    private int mine = 1;
    private com.rd.veuisdk.inttt.iff From;
    private int The = 0;
    private GridView Tempest;
    private HashMap<Long, bytee.doo> V = new HashMap();

    private ArrayList<Integer> i = new ArrayList();
    private final int Though = 2;
    private final int thiss = 3;
    private final int be = 4;
    private long madness = System.currentTimeMillis();
    private Handler yet;

    @SuppressLint("HandlerLeak")
    public bytee(Context var1, ImageResizer var2, ArrayList<FaceInfo> var3, int var4, int var5) {
        bytee.this.yet = new Handler() {
            @SuppressLint("WrongConstant")
            public void handleMessage(Message var1) {
                long var2;
                bytee.doo var4;
                View var5;
                switch (var1.what) {
                    case 2:
                        if (System.currentTimeMillis() - bytee.this.madness > 1500L) {
                            bytee.doo var9 = (bytee.doo) bytee.this.V.get(Long.parseLong(var1.obj.toString()));
                            if (null != var9) {
                                View var3 = bytee.this.darkness(var9.This());
                                if (null != var3) {
                                    FrameLayout var10 = (FrameLayout) var3.findViewById(id.down_item_layout);
                                    if (null != var10) {
                                        ImageView var11 = (ImageView) var3.findViewById(id.down_state);
                                        CircleProgressBarView var14 = (CircleProgressBarView) var3.findViewById(id.down_pbar);
                                        var10.setVisibility(0);
                                        var11.setVisibility(8);
                                        var14.setVisibility(0);
                                        var14.This(var9.thing());
                                    }
                                }
                            }

                            bytee.this.madness = System.currentTimeMillis();
                        }
                        break;
                    case 3:
                        var2 = Long.parseLong(var1.obj.toString());
                        if (bytee.this.V.containsKey(var2)) {
                            var4 = (bytee.doo) bytee.this.V.get(var2);
                            if (null != var4) {
                                var5 = bytee.this.darkness(var4.This());
                                CircleImageView var12 = null;
                                if (null != var5) {
                                    FrameLayout var13 = (FrameLayout) var5.findViewById(id.down_item_layout);
                                    if (null != var13) {
                                        var13.setVisibility(8);
                                    }

                                    var12 = (CircleImageView) var5.findViewById(id.ivItemImage);
                                }

                                bytee.this.This(var12, bytee.this.thing(var4.thing).getPath(), bytee.this.The);
                                bytee.this.notifyDataSetChanged();
                            }

                            bytee.this.V.remove(var2);
                        }
                        break;
                    case 4:
                        var2 = Long.parseLong(var1.obj.toString());
                        if (bytee.this.V.containsKey(var2)) {
                            var4 = (bytee.doo) bytee.this.V.get(var2);
                            if (null != var4) {
                                var5 = bytee.this.darkness(var4.This());
                                if (null != var5) {
                                    FrameLayout var6 = (FrameLayout) var5.findViewById(id.down_item_layout);
                                    if (null != var6) {
                                        var6.setVisibility(0);
                                        ImageView var7 = (ImageView) var5.findViewById(id.down_state);
                                        CircleProgressBarView var8 = (CircleProgressBarView) var5.findViewById(id.down_pbar);
                                        var6.setVisibility(0);
                                        var7.setVisibility(0);
                                        var8.setVisibility(8);
                                    }
                                }

                                bytee.this.notifyDataSetChanged();
                            }

                            bytee.this.V.remove(var2);
                        }
                }

            }
        };
        bytee.this.thing = var1;
        bytee.this.I = bytee.this.thing.getResources().getColor(color.main_orange);
        bytee.this.of = LayoutInflater.from(bytee.this.thing);
        bytee.this.darkness = var2;
        bytee.this.acknowledge = var4;
        bytee.this.mine = var5;
        bytee.this.This = var3;
        bytee.this.V.clear();
    }

    public void This(int var1) {
        bytee.this.The = var1;
        bytee.this.notifyDataSetChanged();
    }

    public void This(com.rd.veuisdk.inttt.iff var1) {
        bytee.this.From = var1;
    }

    public int getCount() {
        return bytee.this.This.size() > (bytee.this.acknowledge + 1) * bytee.this.mine ? bytee.this.mine : bytee.this.This.size() - bytee.this.acknowledge * bytee.this.mine;
    }

    @Override
    public Object getItem(int position) {
        return position;
    }

    public FaceInfo thing(int var1) {
        return (FaceInfo) bytee.this.This.get(var1 + bytee.this.acknowledge * bytee.this.mine);
    }

    public long getItemId(int var1) {
        return (long) (var1 + bytee.this.acknowledge * bytee.this.mine);
    }

    public void This() {
        bytee.this.notifyDataSetChanged();
    }

    @SuppressLint("WrongConstant")
    public View getView(int var1, View var2, ViewGroup var3) {
        bytee.iff var4;
        bytee.intt var5;
        bytee.forr var6;
        if (null == var2) {
            var4 = new bytee.iff();
            var2 = bytee.this.of.inflate(R.layout.face_filter_list_item_jben, (ViewGroup) null);
            var4.darkness = (CircleImageView) var2.findViewById(id.ivItemImage);
            var4.thing = (ImageView) var2.findViewById(id.down_state);
            var4.I = (FrameLayout) var2.findViewById(id.down_item_layout);
            var4.of = (CircleProgressBarView) var2.findViewById(id.down_pbar);
            var5 = new bytee.intt();
            var4.I.setOnClickListener(var5);
            var4.thing.setTag(var5);
            var6 = new bytee.forr();
            var4.darkness.setOnClickListener(var6);
//            var4.darkness.setTag(var6);
            var2.setTag(var4);
        } else {
            var4 = (bytee.iff) var2.getTag();
            var5 = (bytee.intt) var4.thing.getTag();
            var6 = new bytee.forr();
//            var6 = (bytee.forr) var4.darkness.getTag();
        }

        var4.darkness.thing(bytee.this.I);
        var4.darkness.This(4);
        FaceInfo var7 = bytee.this.thing(var1);
        if (null != var7) {
            if (var1 == 0 && var7.getPath().equals("111")) {
                var4.I.setVisibility(8);
                var4.darkness.setImageResource(Integer.parseInt(var7.getIcon()));
            } else {
                if (var7.isExists()) {
                    var4.I.setVisibility(8);
                } else {
                    var4.I.setVisibility(0);
                    var4.thing.setVisibility(0);
                    var4.of.setVisibility(8);
                }

                bytee.this.darkness.loadImage(var7.getIcon(), var4.darkness);
            }

            if (bytee.this.The == bytee.this.of(var1)) {
                var4.darkness.setChecked(true);
            } else {
                var4.darkness.setChecked(false);
            }

            var5.This(var1, var4.thing, var4.of);
            var6.This(var1, var4.darkness);
        }

        return var2;
    }

    private int of(int var1) {
        int var2 = var1 + bytee.this.acknowledge * bytee.this.mine;
        return var2;
    }

    public void This(GridView var1) {
        bytee.this.Tempest = var1;
        bytee.this.notifyDataSetChanged();
    }

    private View darkness(int var1) {
        try {
            return bytee.this.Tempest.getChildAt(var1 - bytee.this.Tempest.getFirstVisiblePosition());
        } catch (Exception var3) {
            var3.printStackTrace();
            return null;
        }
    }

    private void This(CircleImageView var1, String var2, int var3) {
        if (null != var1) {
            var1.setChecked(true);
        }

        if (null != bytee.this.From) {
            bytee.this.From.This(var2, var3);
        }

    }

    @SuppressLint("WrongConstant")
    private void This(final int var1, ImageView var2, CircleProgressBarView var3) {
        if (bytee.this.V.size() <= 3) {
            if (CoreUtils.checkNetworkInfo(var2.getContext()) == 0) {
                switchh.This(var2.getContext(), string.please_check_network);
            } else {
                Iterator var4 = bytee.this.i.iterator();

                int var5;
                do {
                    if (!var4.hasNext()) {
                        final FaceInfo var7 = bytee.this.thing(var1);
                        bytee.this.i.add(var1);
                        var5 = var7.getUrl().hashCode();
                        DownLoadUtils var6 = new DownLoadUtils((long) var5, var7.getUrl(), "");
                        var6.setMethod(false);
                        var6.DownFile(new IDownFileListener() {
                            public void onProgress(long var1x, int var3) {
                                bytee.doo var4 = (bytee.doo) bytee.this.V.get(var1x);
                                if (null != var4) {
                                    var4.This(var3);
                                    bytee.this.V.put(var1x, var4);
                                    bytee.this.yet.obtainMessage(2, var1x).sendToTarget();
                                }

                            }

                            public void Canceled(long var1x) {
                                bytee.this.yet.obtainMessage(4, String.valueOf(var1x)).sendToTarget();
                            }

                            public void Finished(long var1x, String var3) {
                                bytee.this.The = bytee.this.of(var1);
                                try {
                                    bytee.this.i.remove(var1);
                                } catch (Exception ignored) {

                                }
                                File var4 = new File(var3);
                                File var5 = new File(var7.getPath());
                                var4.renameTo(var5);
                                bytee.this.yet.obtainMessage(3, String.valueOf(var1x)).sendToTarget();
                            }
                        });
                        bytee.this.V.put((long) var5, new bytee.doo(var1, 0));
                        var2.setVisibility(8);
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
        if (null != bytee.this.V && bytee.this.V.size() > 0) {
            bytee.this.V.clear();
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
        private CircleProgressBarView of;
        private CircleImageView darkness;
        private FrameLayout I;

        private iff() {
        }
    }

    private class forr implements OnClickListener {
        private int thing;
        private CircleImageView of;

        private forr() {
        }

        public void This(int var1, CircleImageView var2) {
            this.thing = var1;
            this.of = var2;
        }

        public void onClick(View var1) {
            bytee.this.This(this.of, bytee.this.thing(this.thing).getPath(), bytee.this.The);
            bytee.this.The = bytee.this.of(this.thing);
        }
    }

    private class intt implements OnClickListener {
        private int thing;
        private ImageView of;
        private CircleProgressBarView darkness;

        private intt() {
        }

        public void This(int var1, ImageView var2, CircleProgressBarView var3) {
            this.thing = var1;
            this.of = var2;
            this.darkness = var3;
        }

        public void onClick(View var1) {
            bytee.this.This(this.thing, this.of, this.darkness);
        }
    }
}

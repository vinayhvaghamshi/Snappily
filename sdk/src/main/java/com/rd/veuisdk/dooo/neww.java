package com.rd.veuisdk.dooo;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.rd.http.MD5;
import com.rd.vecore.VirtualVideo;
import com.rd.vecore.models.MediaObject;
import com.rd.vecore.models.MediaType;
import com.rd.vecore.models.Scene;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.ui.ExtListItemView;
import com.rd.veuisdk.ui.DraggableGridView.forr;
import com.rd.veuisdk.utils.charr;
import com.rd.veuisdk.utils.staticc;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class neww extends classs implements forr {
    private final String of = "dragAdapter";
    private final int darkness = 8;
    private Context I;
    private neww.doo acknowledge = null;
    private boolean mine = false;
    private HashMap<String, Bitmap> From = new HashMap();
    private int The = -1;
    private ExecutorService Tempest = null;
    private final int V = 6;
    private final int i = 8;
    @SuppressLint("HandlerLeak")
    private Handler Though = new Handler() {
        public void handleMessage(Message var1) {
            switch (var1.what) {
                case 6:
                    ExtListItemView var2 = (ExtListItemView) var1.obj;
                    if (null != var2) {
                        Scene var3 = neww.this.of(var1.arg1);
                        if (var3 != null && neww.this.From != null) {
                            var2.This((Bitmap) neww.this.From.get(neww.this.I(var3)));
                            var2.setSelected(neww.this.The == var1.arg1);
                        }
                    }
                case 8:
                default:
            }
        }
    };

    public neww(Context var1, LayoutInflater var2) {
        super(var2);
        this.I = var1;
    }

    public void This(int var1, int var2) {
        int var3 = this.getCount();
        if (var3 > 0) {
            Scene var4;
            int var5;
            int var6;
            if (var1 < var2) {
                var4 = (Scene) this.This.get(var1);

                for (var5 = var1; var5 < var2; ++var5) {
                    var6 = var5 + 1;
                    if (var6 < var3) {
                        this.This.set(var5, this.This.get(var6));
                    }
                }

                if (var2 < var3) {
                    this.This.set(var2, var4);
                }
            }

            if (var2 < var1) {
                var4 = (Scene) this.This.get(var1);

                for (var5 = var1; var5 > var2; --var5) {
                    var6 = var5 - 1;
                    if (var6 >= var2) {
                        this.This.set(var5, this.This.get(var6));
                    }
                }

                if (var2 < var3) {
                    this.This.set(var2, var4);
                }
            }
        }

    }

    public void This(int var1) {
        this.The = var1;
        this.notifyDataSetChanged();
    }

    @Override
    public Object getItem(int position) {
        return position;
    }

    @SuppressLint("WrongConstant")
    public View getView(final int var1, View var2, ViewGroup var3) {
        View var4;
        if (var2 == null) {
            var4 = this.thing.inflate(layout.item_edit_priview, (ViewGroup) null);
        } else {
            var4 = var2;
        }

        if (this.This != null && this.getCount() != 0) {
            final Scene var5 = (Scene) this.This.get(var1);
            final ExtListItemView var6 = (ExtListItemView) var4.findViewById(id.ivItemExt);
            TextView var7 = (TextView) var4.findViewById(id.tvItemNum1);
            ImageView var8 = (ImageView) var4.findViewById(id.ivItemType);
            TextView var9 = (TextView) var4.findViewById(id.tvDuration);
            RelativeLayout var10 = (RelativeLayout) var4.findViewById(id.rlRemove);
            if (var5 != null) {
                if (!this.This(var6, this.I(var5))) {
                    this.acknowledge().execute(new Runnable() {
                        public void run() {
                            try {
                                neww.this.This(var5, var1, var6);
                                Thread.sleep(200L);
                            } catch (Exception var2) {
                            }

                        }
                    });
                }

                var6.setSelected(this.The == var1);
                var10.setOnClickListener(new OnClickListener() {
                    public void onClick(View var1x) {
                        neww.this.acknowledge.This(var1);
                    }
                });
                var7.setText("" + (var1 + 1));
                var9.setText(charr.This((long) (var5.getDuration() * 1000.0F), true, true));
                if (this.The == var1) {
                    var9.setGravity(1);
                    var10.setVisibility(0);
                } else {
                    var10.setVisibility(4);
                    var9.setGravity(3);
                }

                if (var5.getAllMedia().size() == 1) {
                    MediaObject var11 = (MediaObject) var5.getAllMedia().get(0);
                    if (var11.getMediaType() == MediaType.MEDIA_VIDEO_TYPE) {
                        var8.setImageResource(drawable.edit_item_video);
                    } else if (this.acknowledge != null) {
                        if (this.acknowledge.thing(var1)) {
                            var8.setImageResource(drawable.edit_item_text);
                        } else {
                            var8.setImageResource(drawable.edit_item_image);
                        }
                    }
                }

                if (var1 >= 99) {
                    var7.setTextSize(8.0F);
                }
            } else {
                var6.setBackgroundResource(drawable.edit_add_video_button);
                var7.setVisibility(4);
                var10.setVisibility(4);
            }

            return var4;
        } else {
            return var4;
        }
    }

    private boolean This(ExtListItemView var1, String var2) {
        Bitmap var3 = this.This(var2);
        if (null != var3) {
            var1.This(var3);
            return true;
        } else {
            return false;
        }
    }

    private Bitmap This(String var1) {
        Bitmap var2 = (Bitmap) this.From.get(var1);
        return null != var2 && !var2.isRecycled() ? var2 : null;
    }

    private float darkness(Scene var1) {
        return Math.min(1.0F, var1.getDuration());
    }

    private String I(Scene var1) {
        MediaObject var2 = (MediaObject) var1.getAllMedia().get(0);
        return MD5.getMD5(var2.getMediaPath() + var2.getTrimStart() + "..." + var2.getTrimEnd()) + this.darkness(var1) + "id:" + var2.getId() + "scene:" + var1.getAllMedia().size() + " _" + var1.hashCode();
    }

    public void thing(int var1) {
        this.The = var1;
        this.notifyDataSetChanged();
    }

    private void This(Scene var1, int var2, ExtListItemView var3) {
        float var4 = this.darkness(var1);
        String var5 = this.I(var1);
        if (this.From.containsKey(var5) && !this.mine) {
            this.Though.sendMessage(this.Though.obtainMessage(6, var2, 0));
        } else {
            Bitmap var6 = Bitmap.createBitmap( staticc.thing,staticc.thing, Config.ARGB_8888);
            VirtualVideo var7 = new VirtualVideo();
            var7.addScene(var1);
            if (var7.getSnapshot(this.I, var4, var6, var1.getAllMedia().size() > 1)) {
                if (null != this.From) {
                    this.From.put(var5, var6);
                    this.Though.sendMessage(this.Though.obtainMessage(6, var2, 0, var3));
                } else {
                    var6.recycle();
                }
            } else {
                var6.recycle();
            }

            var7.release();
        }

    }

    private ExecutorService acknowledge() {
        if (this.Tempest == null) {
            Class var1 = ExecutorService.class;
            synchronized (ExecutorService.class) {
                if (this.Tempest == null) {
                    this.Tempest = Executors.newFixedThreadPool(2);
                }
            }
        }

        return this.Tempest;
    }

    public void This(boolean var1) {
        this.mine = var1;
    }

    public void This() {
        if (this.From != null && this.From.size() > 0) {
            Set var1 = this.From.entrySet();

            Bitmap var2;
            for (Iterator var3 = var1.iterator(); var3.hasNext(); var2 = null) {
                Entry var4 = (Entry) var3.next();
                var2 = (Bitmap) var4.getValue();
                if (null != var2 && !var2.isRecycled()) {
                    var2.recycle();
                }
            }

            this.From.clear();
            this.From = null;
            var1.clear();
        }

    }

    public void This(Scene var1) {
        if (this.From != null && this.From.size() > 0 && null != var1) {
            String var2 = this.I(var1);
            Bitmap var3 = (Bitmap) this.From.remove(var2);
            if (null != var3 && !var3.isRecycled()) {
                var3.recycle();
            }

            var3 = null;
        }

    }

    public int thing() {
        return this.This.size();
    }

    public void This(neww.doo var1) {
        this.acknowledge = var1;
    }

    public interface doo {
        void This(int var1);

        boolean thing(int var1);
    }
}

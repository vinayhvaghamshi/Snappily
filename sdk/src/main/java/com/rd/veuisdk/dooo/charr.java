package com.rd.veuisdk.dooo;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.TextView;

import com.facebook.drawee.view.SimpleDraweeView;
import com.rd.lib.ui.PreviewFrameLayout;
import com.rd.lib.utils.ThreadPoolUtils;
import com.rd.lib.utils.ThreadPoolUtils.ThreadPoolRunnable;
import com.rd.vecore.VirtualVideo;
import com.rd.vecore.models.MediaObject;
import com.rd.vecore.models.MediaType;
import com.rd.vecore.models.Scene;
import com.rd.veuisdk.R;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.model.VideoOb;
import com.rd.veuisdk.ui.casee;
import com.rd.veuisdk.utils.importt;
import com.rd.veuisdk.utils.tryy;

import java.util.ArrayList;
import java.util.List;

public class charr extends Adapter<charr.intt> {
    private List<MediaObject> This = new ArrayList();
    private String thing = "MediaCheckedAdapter";
    private LayoutInflater of;
    private boolean darkness = false;
    private boolean I = false;
    private boolean acknowledge = true;
    private charr.doo mine;

    public List<MediaObject> This() {
        return this.This;
    }

    public void This(boolean var1) {
        this.acknowledge = var1;
    }

    public void thing(boolean var1) {
        this.darkness = var1;
    }

    public void of(boolean var1) {
        this.I = var1;
    }

    public void This(charr.doo var1) {
        this.mine = var1;
    }

    public charr(Context var1) {
    }

    public void This(MediaObject var1) {
        this.This.add(var1);
        this.notifyDataSetChanged();
    }

    public void This(int var1, MediaObject var2) {
        if (var1 >= 0 && null != var2) {
            this.This.set(var1, var2);
        }

        this.notifyDataSetChanged();
    }

    @NonNull
    @Override
    public intt onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return This(viewGroup, i);
    }

    @Override
    public void onBindViewHolder(@NonNull intt intt, int i) {
        This(intt, i);
    }

    public int getItemViewType(int var1) {
        return var1;
    }

    public charr.intt This(ViewGroup var1, int var2) {
        if (null == this.of) {
            this.of = LayoutInflater.from(var1.getContext());
        }

        View var3 = this.of.inflate(R.layout.item_media_checked_layout, var1, false);
        charr.intt var4 = new charr.intt(var3);
        charr.forr var5 = new charr.forr();
        var4.This.setOnClickListener(var5);
        var4.This.setTag(var5);
        if (this.acknowledge) {
            charr.iff var6 = new charr.iff();
            var4.thing.setOnClickListener(var6);
            var4.thing.setTag(var6);
        }

        return var4;
    }

    @SuppressLint("WrongConstant")
    public void This(final charr.intt var1, int var2) {
        var1.of.setAspectRatio(1.0D);
        if (this.acknowledge) {
            charr.iff var3 = (charr.iff) var1.thing.getTag();
            var3.This(var2);
        }

        charr.forr var7 = (charr.forr) var1.This.getTag();
        var7.This(var2);
        var1.I.setText(Integer.toString(var2 + 1));
        final MediaObject var4 = this.This(var2);
        if (this.I && this.darkness) {
            var1.mine.setVisibility(8);
        } else {
            var1.mine.setVisibility(0);
            if (this.I) {
                var1.darkness.setVisibility(8);
            } else {
                var1.darkness.setVisibility(0);
                var1.darkness.setText(com.rd.veuisdk.utils.charr.This(var4.getDuration()));
            }

            if (this.darkness) {
                var1.acknowledge.setVisibility(8);
            } else {
                var1.acknowledge.setVisibility(0);
                if (var4.getMediaType() == MediaType.MEDIA_VIDEO_TYPE) {
                    var1.acknowledge.setImageResource(drawable.edit_item_video);
                } else {
                    Object var5 = var4.getTag();
                    VideoOb var6;
                    if (null != var5 && var5 instanceof VideoOb && (var6 = (VideoOb) var5) != null && var6.From == 1) {
                        var1.acknowledge.setImageResource(drawable.edit_item_text);
                    } else {
                        var1.acknowledge.setImageResource(drawable.edit_item_image);
                    }
                }
            }
        }

        if (var4.getAngle() == 0) {
            casee.This(var1.thing, var4.getMediaPath());
        } else {
            ThreadPoolUtils.executeEx(new ThreadPoolRunnable() {
                private String darkness;

                public void onBackground() {
                    VirtualVideo var1x = new VirtualVideo();
                    Scene var2 = VirtualVideo.createScene();
                    var2.addMedia(var4);
                    var1x.addScene(var2);
                    short var3 = 200;
                    int var4x = (int) ((float) var3 / (((float) var4.getWidth() + 0.0F) / (float) var4.getHeight()));
                    Bitmap var5 = Bitmap.createBitmap(var3, var4x, Config.ARGB_8888);
                    if (var1x.getSnapshot(var1.thing.getContext(), 1.0F, var5)) {
                        this.darkness = importt.This("cover", "jpg");
                        tryy.This(var5, this.darkness, false);
                    }

                    var5.recycle();
                    var5 = null;
                }

                public void onEnd() {
                    casee.This(var1.thing, !TextUtils.isEmpty(this.darkness) ? this.darkness : var4.getMediaPath());
                }
            });
        }

    }

    public int getItemCount() {
        return this.This.size();
    }

    public int thing() {
        int var1 = 0;
        int var2 = this.getItemCount();

        for (int var3 = 0; var3 < var2; ++var3) {
            if (this.This(var3).getMediaType() == MediaType.MEDIA_VIDEO_TYPE) {
                ++var1;
            }
        }

        return var1;
    }

    public MediaObject This(int var1) {
        return 0 <= var1 && var1 <= this.getItemCount() - 1 ? (MediaObject) this.This.get(var1) : null;
    }

    class forr implements OnClickListener {
        private int thing;

        forr() {
        }

        public void This(int var1) {
            this.thing = var1;
        }

        public void onClick(View var1) {
            charr.this.This.remove(this.thing);
            charr.this.notifyDataSetChanged();
            if (null != charr.this.mine) {
                charr.this.mine.This(this.thing);
            }

        }
    }

    class iff implements OnClickListener {
        private int thing;

        iff() {
        }

        public void This(int var1) {
            this.thing = var1;
        }

        public void onClick(View var1) {
            if (null != charr.this.mine) {
                charr.this.mine.thing(this.thing);
            }

        }
    }

    class intt extends ViewHolder {
        View This;
        SimpleDraweeView thing;
        PreviewFrameLayout of;
        TextView darkness;
        TextView I;
        ImageView acknowledge;
        View mine;

        intt(View var2) {
            super(var2);
            this.mine = var2.findViewById(id.buttomLayout);
            this.acknowledge = (ImageView) var2.findViewById(id.ivItemType);
            this.of = (PreviewFrameLayout) var2.findViewById(id.previewFrame);
            this.This = var2.findViewById(id.part_delete);
            this.darkness = (TextView) var2.findViewById(id.item_duration);
            this.I = (TextView) var2.findViewById(id.tv_media_num);
            this.thing = (SimpleDraweeView) var2.findViewById(id.cover);
        }
    }

    public interface doo {
        void This(int var1);

        void thing(int var1);
    }
}

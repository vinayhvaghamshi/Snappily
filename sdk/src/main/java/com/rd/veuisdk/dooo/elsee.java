package com.rd.veuisdk.dooo;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.rd.cache.GalleryImageFetcher;
import com.rd.gallery.IVideo;
import com.rd.lib.ui.PreviewFrameLayout;
import com.rd.lib.ui.RotateImageView;
import com.rd.veuisdk.R;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.model.charr;
import com.rd.veuisdk.ui.ExtImageView;

import java.util.ArrayList;

public class elsee extends BaseAdapter {
    private Context This;
    private ArrayList<charr> thing;
    private GalleryImageFetcher of;
    private boolean darkness;
    private elsee.iff I;

    public elsee(Context var1, GalleryImageFetcher var2, boolean var3) {
        this.This = var1;
        this.of = var2;
        this.thing = new ArrayList();
        this.darkness = var3;
    }

    public void This(ArrayList<charr> var1) {
        this.thing.clear();
        if (this.I.of() && !this.darkness) {
            this.thing.add((charr) null);
        }

        this.thing.addAll(var1);
        this.notifyDataSetChanged();
    }

    public int getCount() {
        return null != this.thing ? this.thing.size() : 0;
    }


    @Override
    public Object getItem(int position) {
        return position;
    }

    public charr This(int var1) {
        return this.thing != null ? (charr) this.thing.get(var1) : null;
    }

    public long getItemId(int var1) {
        return 0L;
    }

    @SuppressLint("WrongConstant")
    public View getView(int var1, View var2, ViewGroup var3) {
        elsee.forr var4;
        elsee.doo var5;
        if (null == var2) {
            PreviewFrameLayout var6 = (PreviewFrameLayout) LayoutInflater.from(this.This).inflate(R.layout.select_photo_list_item, (ViewGroup) null);
            var4 = new elsee.forr();
            var4.This = (RotateImageView) var6.findViewById(id.ivPhotoListThumbnail);
            var4.thing = (ExtImageView) var6.findViewById(R.id.part_add);
            var4.thing.This(400);
            var5 = new elsee.doo();
            var4.thing.setOnClickListener(var5);
            var6.setAspectRatio(1.0D);
            var4.thing.setTag(var5);
            var2 = var6;
            var6.setTag(var4);
        } else {
            var4 = (elsee.forr) ((View) var2).getTag();
            var5 = (elsee.doo) var4.thing.getTag();
        }

        var5.This(var1);
        charr var8 = this.This(var1);
        var4.thing.setVisibility(this.I.thing() ? 0 : 8);
        TextView var7 = (TextView) ((View) var2).findViewById(id.ivVideoDur);
        if (null != var8) {
            if (var8.This.isValid()) {
                if (var8.This.equals(var4.This.getTag())) {
                    this.of.loadImage(var8.This, var4.This);
                } else {
                    this.of.loadImage(var8.This, var4.This);
//                    var4.This.setTag(var8.This);
                }
            } else if (var8.This instanceof IVideo) {
                var4.This.setImageResource(drawable.gallery_video_failed);
            } else {
                var4.This.setImageResource(drawable.gallery_image_failed);
            }

            if (var8.This instanceof IVideo) {
                var7.setVisibility(0);
                var7.setText(com.rd.veuisdk.utils.charr.This((long) ((int) ((IVideo) var8.This).getDuration())));
            } else {
                var7.setVisibility(8);
                var7.setText((CharSequence) null);
            }
        } else {
            var4.thing.setVisibility(8);
            var4.This.setImageResource(R.drawable.word_broad);
            var7.setVisibility(8);
        }

        return (View) var2;
    }

    public void This(elsee.iff var1) {
        this.I = var1;
    }

    public interface iff {
        void This(charr var1);

        boolean thing();

        boolean of();
    }

    class doo implements OnClickListener {
        private int thing = 0;

        doo() {
        }

        public void This(int var1) {
            this.thing = var1;
        }

        public void onClick(View var1) {
            if (null != elsee.this.I) {
                elsee.this.I.This(elsee.this.This(this.thing));
            }

        }
    }

    private class forr {
        RotateImageView This;
        ExtImageView thing;

        private forr() {
        }
    }
}

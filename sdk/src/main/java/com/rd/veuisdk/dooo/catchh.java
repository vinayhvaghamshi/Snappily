package com.rd.veuisdk.dooo;

import android.content.Context;
import android.net.Uri;
import androidx.core.content.ContextCompat;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckedTextView;

import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.common.RotationOptions;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.rd.veuisdk.R;
import com.rd.veuisdk.R.color;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.model.whilee;

import java.util.ArrayList;
import java.util.Random;

public class catchh extends BaseAdapter {
    private LayoutInflater This;
    private String thing = "TransitionAdapter";
    private ArrayList<whilee> of;
    private int darkness;
    private int I;
    private final ResizeOptions acknowledge = new ResizeOptions(120, 120);
    private int mine = -1;

    public catchh(Context var1) {
        this.darkness = ContextCompat.getColor(var1, color.main_orange);
        this.I = ContextCompat.getColor(var1, color.transparent_white);
        this.of = new ArrayList();
        this.This = LayoutInflater.from(var1);
    }

    public void This(ArrayList<whilee> var1) {
        this.of.clear();
        if (null != var1) {
            this.of.addAll(var1);
        }

        this.notifyDataSetChanged();
    }

    public int getCount() {
        return this.of.size();
    }

    @Override
    public Object getItem(int position) {
        return position;
    }

    public whilee

    This(int var1) {
        return (whilee) this.of.get(var1);
    }

    public int This() {
        Random var1 = new Random();

        try {
            int var2 = this.getCount();
            ArrayList var3 = new ArrayList();
            byte var4 = 8;

            int var5;
            for (var5 = 0; var5 < 8; ++var5) {
                var3.add(var5);
            }

            for (var5 = var4; var5 < var2; ++var5) {
                whilee var6 = this.This(var5);
                if (var6.The()) {
                    var3.add(var5);
                }
            }

            var5 = var3.size();
            int var9 = var1.nextInt(var5);
            int var7 = (Integer) var3.get(var9);
            return var7;
        } catch (Exception var8) {
            var8.printStackTrace();
            return 0;
        }
    }

    public long getItemId(int var1) {
        return (long) var1;
    }

    public void thing(int var1) {
        this.mine = var1;
        this.notifyDataSetChanged();
    }

    public void thing() {
        ImagePipeline var1 = Fresco.getImagePipeline();
        var1.clearMemoryCaches();
    }

    @Override
    public View getView(int var1, View var2, ViewGroup var3) {
        catchh.doo var4;
        if (null == var2) {
            var2 = this.This.inflate(R.layout.transiton_item_layout, (ViewGroup) null);
            var4 = new catchh.doo();
            var4.This = (SimpleDraweeView) var2.findViewById(id.transition_item_icon);
            var4.thing = (CheckedTextView) var2.findViewById(id.transition_item_text);
            var2.setTag(var4);
        } else {
            var4 = (catchh.doo) var2.getTag();
        }

        whilee var5 = this.This(var1);
        if (null != var5) {
            var4.thing.setText(var5.darkness());
            String var6 = var5.acknowledge();
            ImageRequest var7 = ImageRequestBuilder.newBuilderWithSource(Uri.parse(var6)).setRotationOptions(RotationOptions.autoRotate()).setLocalThumbnailPreviewsEnabled(true).setResizeOptions(this.acknowledge).build();
            AbstractDraweeController var8 = ((PipelineDraweeControllerBuilder) ((PipelineDraweeControllerBuilder) Fresco.newDraweeControllerBuilder().setOldController(var4.This.getController())).setImageRequest(var7)).build();
            var4.This.setController(var8);
        }

        RoundingParams var9 = ((GenericDraweeHierarchy) var4.This.getHierarchy()).getRoundingParams();
        if (this.mine == var1) {
            var9.setBorderColor(this.darkness);
            var4.thing.setChecked(true);
        } else {
            var4.thing.setChecked(false);
            var9.setBorderColor(this.I);
        }

        ((GenericDraweeHierarchy) var4.This.getHierarchy()).setRoundingParams(var9);
        return var2;
    }

    class doo {
        SimpleDraweeView This;
        CheckedTextView thing;

        doo() {
        }
    }
}

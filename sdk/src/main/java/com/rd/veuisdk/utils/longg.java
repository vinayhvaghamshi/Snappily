package com.rd.veuisdk.utils;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;

import com.rd.veuisdk.R.anim;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.R.style;
import com.rd.veuisdk.model.catchh;

public class longg extends Dialog implements catchh {
    private Context thing;
    private ImageView of;
    private TextView darkness;
    private TextView I;
    private Animation acknowledge;
    private android.view.View.OnClickListener mine = new android.view.View.OnClickListener() {
        public void onClick(View var1) {
            if (longg.this.From != null) {
                if (longg.this.I.getText().equals(longg.this.getContext().getString(string.cancel))) {
                    longg.this.From.This();
                } else {
                    longg.this.From.thing();
                }
            }

            longg.this.dismiss();
        }
    };
    @SuppressLint("HandlerLeak")
    Handler This = new Handler() {
        public void handleMessage(Message var1) {
            if (var1.what == 0) {
                longg.this.darkness.setText(var1.obj.toString());
            } else if (var1.what == 1) {
                longg.this.thing((Integer) var1.obj);
            }

        }
    };
    private longg.doo From;

    public longg(Context var1) {
        super(var1, style.dialog);
        this.thing = var1;
    }

    protected void onCreate(Bundle var1) {
        super.onCreate(var1);
        View var2 = LayoutInflater.from(this.thing).inflate(layout.rdveuisdk_scan_media_dialog, (ViewGroup) null);
        this.setContentView(var2);
        this.setCancelable(false);
        this.This();
    }

    public void This() {
        this.of = (ImageView) this.findViewById(id.iv_finishScan);
        this.thing();
        this.darkness = (TextView) this.findViewById(id.tv_mediaPathName);
        this.I = (TextView) this.findViewById(id.tv_cancelScan);
        this.I.setOnClickListener(this.mine);
    }

    public void thing(int var1) {
        if (this.acknowledge != null) {
            this.acknowledge.cancel();
            this.of.clearAnimation();
        }

        this.of.setImageResource(drawable.finish_scan);
        String var2 = null;
        if (var1 > 0) {
            var2 = this.getContext().getString(string.scan_music_file_end_num, new Object[]{var1});
        } else {
            var2 = this.getContext().getString(string.scan_music_file_end_num_0);
        }

        this.darkness.setText(var2);
        this.I.setText(string.sure);
        this.setCancelable(true);
    }

    public void thing() {
        ((Activity) this.thing).runOnUiThread(new Runnable() {
            public void run() {
                longg.this.acknowledge = AnimationUtils.loadAnimation(longg.this.thing, anim.scan_media);
                LinearInterpolator var1 = new LinearInterpolator();
                longg.this.acknowledge.setInterpolator(var1);
                longg.this.of.startAnimation(longg.this.acknowledge);
            }
        });
    }

    public void dismiss() {
        if (this.acknowledge != null) {
            this.acknowledge.cancel();
            this.of.clearAnimation();
        }

        super.dismiss();
    }

    public void This(String var1) {
        Message var2 = this.This.obtainMessage();
        var2.obj = var1;
        var2.what = 0;
        this.This.removeMessages(0);
        this.This.sendMessage(var2);
    }

    public void This(int var1) {
        Message var2 = this.This.obtainMessage();
        var2.obj = var1;
        var2.what = 1;
        this.This.removeMessages(0);
        this.This.sendMessage(var2);
    }

    public void This(longg.doo var1) {
        this.From = var1;
    }

    public interface doo {
        void thing();

        void This();
    }
}

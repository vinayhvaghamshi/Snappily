package com.rd.veuisdk;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Bitmap.Config;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import com.rd.lib.utils.ThreadPoolUtils;
import com.rd.vecore.RdVECoreHelper;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import java.io.IOException;
import java.io.InputStream;

public class ImageTransActivity extends BaseActivity {
    private Handler This;
    private Rect thing = new Rect();
    private Point of = new Point(194, 36);
    private Point darkness = new Point(180, 440);
    private Point I = new Point(641, 205);
    private Point acknowledge = new Point(648, 493);
    private Bitmap mine;
    private Bitmap From;
    private Rect The = new Rect();
    private ImageView Tempest;
    private final int V = 500;

    public ImageTransActivity() {
    }

    protected void onCreate(Bundle var1) {
        super.onCreate(var1);
        this.setContentView(layout.activity_image_trans);
        InputStream var2 = null;

        try {
            var2 = this.getAssets().open("");
            this.mine = BitmapFactory.decodeStream(var2);
            var2.reset();
            var2 = this.getAssets().open("");
            this.From = BitmapFactory.decodeStream(var2);
        } catch (IOException var4) {
            var4.printStackTrace();
        }

        this.Tempest = (ImageView)this.findViewById(id.iv_show_image);
        this.Tempest.setImageBitmap(this.mine);
        this.findViewById(id.sample_text).setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                ThreadPoolUtils.executeEx(new Runnable() {
                    public void run() {
                        Bitmap var1 = ImageTransActivity.this.From;
                        ImageTransActivity.this.thing.left = 0;
                        ImageTransActivity.this.thing.top = 0;
                        ImageTransActivity.this.thing.right = var1.getWidth();
                        ImageTransActivity.this.thing.bottom = var1.getHeight();
                        Bitmap var2 = RdVECoreHelper.imageTransform(var1, ImageTransActivity.this.thing, ImageTransActivity.this.of, ImageTransActivity.this.darkness, ImageTransActivity.this.I, ImageTransActivity.this.acknowledge, ImageTransActivity.this.The);
                        ImageTransActivity.this.This.obtainMessage(500, var2).sendToTarget();
                    }
                });
            }
        });
        this.This = new Handler(Looper.getMainLooper()) {
            public void handleMessage(Message var1) {
                super.handleMessage(var1);
                switch(var1.what) {
                    case 500:
                        Bitmap var2 = (Bitmap)var1.obj;
                        if (var2 != null) {
                            Bitmap var3 = ImageTransActivity.this.This(ImageTransActivity.this.mine, var2, ImageTransActivity.this.The);
                            ImageTransActivity.this.Tempest.setImageBitmap(var3);
                            if (null != var2) {
                                var2.recycle();
                            }
                        } else {
                            String var4 = "libRdVECore.so maybe failed！";
                            ImageTransActivity.this.onToast(var4);
                        }
                    default:
                }
            }
        };
    }

    private Bitmap This(Bitmap var1, Bitmap var2, Rect var3) {
        if (var1 != null && !var1.isRecycled() && var2 != null && !var2.isRecycled()) {
            Bitmap var4 = Bitmap.createBitmap(var1.getWidth(), var1.getHeight(), Config.ARGB_8888);
            Canvas var5 = new Canvas(var4);
            Rect var6 = new Rect(0, 0, var1.getWidth(), var1.getHeight());
            var5.drawBitmap(var1, (Rect)null, var6, (Paint)null);
            var5.drawBitmap(var2, (Rect)null, var3, (Paint)null);
            return var4;
        } else {
            return null;
        }
    }
}

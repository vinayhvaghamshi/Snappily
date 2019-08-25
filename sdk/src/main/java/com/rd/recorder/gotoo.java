package com.rd.recorder;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.hardware.Camera;
import android.hardware.Camera.Parameters;
import android.hardware.Camera.PreviewCallback;
import android.hardware.Camera.Size;
import android.os.Message;
import android.os.Build.VERSION;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.SurfaceHolder.Callback;
import android.widget.FrameLayout.LayoutParams;

import com.rd.lib.utils.BitmapUtils;
//import com.rd.lib.utils.//LogUtil;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.Thread.State;
import java.nio.ByteBuffer;
import java.util.List;

class gotoo extends charr implements PreviewCallback, Callback {
    private final String II = "CameraCoderView";
    private byte[] ii;
    private SurfaceView What;
    private SurfaceHolder s;
    protected ByteBuffer Hamlet;
    private Runnable a = new Runnable() {
        public void run() {
            gotoo.this.V = true;
            gotoo.this.rose();
            gotoo.this.I(gotoo.this.B());
        }
    };
    private gotoo.doo name = null;

    public void Hamlet() {
    }

    public void and() {
    }

    public gotoo(Context var1) {
        super(var1);
        this.V = true;
        LayoutParams var2 = new LayoutParams(-1, -1);
        this.What = new SurfaceView(this.getContext());
        this.addView(this.What, var2);
        this.What.getHolder().addCallback(this);
    }

    protected void any() throws IOException {
        this.s = this.What.getHolder();
        if (null != this.This) {
            this.This.setPreviewDisplay(this.s);
            this.This.addCallbackBuffer(this.ii);
            this.This.setPreviewCallbackWithBuffer(this);
            this.i = this.The();
            this.This.setDisplayOrientation(this.i);
            this.This.startPreview();
            this.method = true;
            if (!this.is) {
                iff.would().This(1, "打开预览成功");
            }
        }

    }

    protected void By() {
        if (null != this.This) {
            this.i = this.The();
            this.This.setDisplayOrientation(this.i);
        }

    }

    protected void onConfigurationChanged(Configuration var1) {
        super.onConfigurationChanged(var1);
        this.postDelayed(this.madness, 50L);
    }

    protected void other() {
        super.other();
        com.rd.recorder.dooo.iff var1 = this.which();
        if (null != var1) {
            this.ii = new byte[(int) ((double) (var1.From() * var1.The()) * 1.5D)];
            this.o();
        }

    }

    public boolean c() {
        this.is = true;
        if (null != this.This) {
            this.This.stopPreview();
            this.method = false;
            this.This.setPreviewCallbackWithBuffer((PreviewCallback) null);
            this.This.release();
            this.This = null;
        }

        this.method = false;
        int var1 = this.call();
        this.thing = (this.thing + 1) % var1;
        return this.This();
    }

    public void onWindowFocusChanged(boolean var1) {
        if (var1) {
            try {
                this.o();
            } catch (Exception var3) {
                //LogUtil.i("CameraCoderView", var3.getMessage());
            }
        }

        super.onWindowFocusChanged(var1);
    }

    protected boolean b() {
        try {
            this.l();
            this.This.addCallbackBuffer(this.ii);
            this.This.setPreviewCallbackWithBuffer(this);
            return true;
        } catch (Exception var2) {
            var2.printStackTrace();
//            //LogUtil.i("CameraCoderView", "doStartVideoRecord error!");
            return false;
        }
    }

    private boolean This() {
        try {
            if (VERSION.SDK_INT > 8) {
                this.This = Camera.open(this.thing);
            } else {
                this.This = Camera.open();
            }

            if (null != this.This) {
                this.word();
                this.darkness.darkness(this.e());
                this.darkness.This(this.which());
                this.any();
                this.l();
                if (null != this.The) {
                    this.The.setMainCamera(this.This);
                    this.The.initializeZoom();
                }

                this.invalidate();
                if (this.of) {
                    this.g();
                }

                this.o();
                boolean var1 = true;
                return var1;
            }
        } catch (Exception var5) {
        } finally {
            this.is = false;
        }

        return false;
    }

    public void surfaceCreated(SurfaceHolder var1) {
//        //LogUtil.e("xxxxxxx" + this.toString(), "surfaceCreated");
        this.postDelayed(this.a, 100L);
    }

    public boolean handleMessage(Message var1) {
        super.handleMessage(var1);
        return var1.what == 1;
    }

    public void surfaceChanged(SurfaceHolder var1, int var2, int var3, int var4) {
        com.rd.recorder.dooo.iff var5 = this.which();
//        //LogUtil.e(this.toString(), var5.From() + "*" + var5.The() + "surfaceChanged" + var3 + "*" + var4 + "---" + this.getWidth() + "*" + this.getHeight());
        var1.setFixedSize(this.getWidth(), this.getHeight());
        this.u();
        this.What();
    }

    public void surfaceDestroyed(SurfaceHolder var1) {
        this.V = false;
        this.removeCallbacks(this.madness);
        this.removeCallbacks(this.a);
        this.w();
        if (!this.darkness.mine()) {
            this.f();
        }

//        //LogUtil.e("surfaceDestroyed" + this.toString(), "surfaceDestroyed222");
    }

    public void q() {
        this.V = false;
        this.w();
        this.f();
//        Log.e("forceDestoryView----", this.toString());
    }

    public void onPreviewFrame(byte[] var1, Camera var2) {
        if (null != this.This) {
            if (this.darkness.From() && this.of && this.darkness.mine()) {
                this.This(var1);
            }

            if (this.z()) {
                this.thing(var1);
            }

            this.This.addCallbackBuffer(this.ii);
        }

    }

    private void This(byte[] var1) {
        this.darkness.This(var1);
    }

    public List<String> n() {
        try {
            Parameters var1 = this.This.getParameters();
            return null != var1 ? var1.getSupportedColorEffects() : null;
        } catch (Exception var2) {
            return null;
        }
    }

    public void r() {
        super.r();
        this.Hamlet = null;
        this.s = null;
        this.What = null;
    }

    private void thing(byte[] var1) {
        if (null == this.name) {
            this.name = new gotoo.doo(var1);
        }

        if (!this.t.This() && this.name != null && this.name.getState() == State.NEW) {
            this.name.start();
        }

    }

    protected void p() {
        if (this.z() && !this.A() && this.name != null) {
            this.name.start();
        }

    }

    public void thing(boolean var1) {
    }

    protected com.rd.recorder.iff.doo i() {
        com.rd.recorder.dooo.iff var1 = this.which();
        int var2 = this.The();
        com.rd.recorder.iff.doo var3;
        if (var2 % 180 != 0) {
            var3 = new com.rd.recorder.iff.doo(var1.I(), var1.darkness());
        } else {
            var3 = new com.rd.recorder.iff.doo(var1.darkness(), var1.I());
        }

        return var3;
    }

    protected void method() {
    }

    protected void t() {
        Log.e("CameraCoderView", "setNewConfig------------------------>");
    }

    private class doo extends Thread {
        public doo(byte[] var2) {
            synchronized (gotoo.this) {
                if (null == gotoo.this.Hamlet) {
                    gotoo.this.Hamlet = ByteBuffer.allocate(var2.length);
                }

                if (gotoo.this.Hamlet.capacity() < var2.length) {
                    gotoo.this.Hamlet = ByteBuffer.allocate(var2.length);
                }

                gotoo.this.Hamlet.rewind();
                gotoo.this.Hamlet.put(var2);
            }
        }

        public void run() {
            Size var1 = null;
            gotoo.this.t.This(true);

            try {
                if (null == gotoo.this.This) {
                    return;
                }

                var1 = gotoo.this.This.getParameters().getPreviewSize();
            } catch (Exception var12) {
                return;
            }

            synchronized (gotoo.this) {
                if (var1 != null && gotoo.this.Hamlet != null) {
                    try {
                        this.This(var1);
                    } catch (Exception var10) {
                        synchronized (gotoo.this) {
                            if (gotoo.this.t.mine) {
                                gotoo.this.getContext().sendBroadcast(com.rd.recorder.forr.darkness(-1, (String) null));
                                gotoo.this.t.mine = false;
                            }
                        }
                    }
                }
            }

            gotoo.this.t.This(false);
            gotoo.this.name = null;
            synchronized (gotoo.this) {
                gotoo.this.From(false);
            }

            System.gc();
        }

        private void This(Size var1) throws IOException, Exception {
            YuvImage var2 = new YuvImage(gotoo.this.Hamlet.array(), 17, var1.width, var1.height, (int[]) null);
            if (var2 != null) {
                ByteArrayOutputStream var3 = new ByteArrayOutputStream();
                var2.compressToJpeg(new Rect(0, 0, var1.width, var1.height), Math.max(80, gotoo.this.t.acknowledge), var3);
                Bitmap var4 = BitmapFactory.decodeByteArray(var3.toByteArray(), 0, var3.size());
                var3.close();
                int var5 = var4.getWidth();
                int var6 = var4.getHeight();
                Matrix var7 = new Matrix();
                if (gotoo.this.d()) {
                    var7.postScale(-1.0F, 1.0F);
                }

                if (gotoo.this.i == 90) {
                    var7.postRotate(90.0F);
                } else {
                    boolean var8 = false;
                    int var18;
                    if ((var18 = (360 - gotoo.this.i) % 360) != 0) {
                        var7.postRotate((float) var18);
                    }
                }

                Bitmap var19 = Bitmap.createBitmap(var4, 0, 0, var5, var6, var7, true);
                double var9 = (double) var19.getWidth() / ((double) var19.getHeight() + 0.0D);
                double var11 = (double) gotoo.this.t.darkness / ((double) gotoo.this.t.I + 0.0D);
                Bitmap var13 = null;
                if (gotoo.this.t.I > 0 && gotoo.this.t.darkness > 0) {
                    if (var9 == var11) {
                        var13 = BitmapUtils.getScaleBitmap(var19, gotoo.this.t.darkness, gotoo.this.t.I);
                    } else {
                        int var14;
                        int var15;
                        if (var9 > var11) {
                            var14 = (int) (var9 * (double) gotoo.this.t.I);
                            var15 = gotoo.this.t.I;
                            var13 = BitmapUtils.getScaleBitmap(var19, var14, var15);
                        } else {
                            var14 = gotoo.this.t.darkness;
                            var15 = (int) ((double) gotoo.this.t.darkness / var9);
                            var13 = BitmapUtils.getScaleBitmap(var19, var14, var15);
                        }
                    }
                }

                String var20 = gotoo.this.x();
                BitmapUtils.saveBitmapToFile(var13, gotoo.this.t.acknowledge, var20);
                if (!var19.isRecycled()) {
                    var19.recycle();
                }

                if (!var13.isRecycled()) {
                    var13.recycle();
                }

                if (!var4.isRecycled()) {
                    var4.recycle();
                }

                var4 = null;
                var13 = null;
                var19 = null;
                synchronized (gotoo.this) {
                    gotoo.this.t.darkness = 0;
                    gotoo.this.t.I = 0;
                    gotoo.this.t.acknowledge = 80;
                    if (gotoo.this.t.mine) {
                        gotoo.this.getContext().sendBroadcast(com.rd.recorder.forr.darkness(1, var20));
                        gotoo.this.t.mine = false;
                    }
                }
            }

            var2 = null;
        }
    }
}

package com.rd.recorder;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.graphics.Bitmap.Config;
import android.graphics.SurfaceTexture.OnFrameAvailableListener;
import android.hardware.Camera;
import android.hardware.Camera.PreviewCallback;
import android.opengl.EGLContext;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.widget.FrameLayout.LayoutParams;

import com.rd.lib.utils.BitmapUtils;
import com.rd.lib.utils.CoreUtils;
import com.rd.lib.utils.FileUtils;
//import com.rd.lib.utils.//LogUtil;
import com.rd.recorder.api.IRecorderPreivewCallBack;
import com.rd.recorder.api.IRecorderTextureCallBack;
import com.rd.recorder.catchh.forr;
import com.rd.recorder.widget.GLSurfaceView;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

class thisss extends charr implements OnFrameAvailableListener, PreviewCallback, com.rd.recorder.GL2Renderer.doo {
    final String Hamlet = "CameraCoderTextureView";
    private GLSurfaceView What;
    private GL2Renderer s;
    private catchh a;
    private ArrayList<String> name;
    private byte[] That;
    boolean II = false;
    private Runnable which = new Runnable() {
        public void run() {
            thisss.this.F();
            thisss.this.G();
        }
    };
    private Runnable we = null;
    private thisss.iff call;
    final int ii = 566;
    private Handler rose = new Handler(Looper.getMainLooper()) {
        public void handleMessage(Message var1) {
            switch (var1.what) {
                case 566:
                    thisss.this.q();
                default:
            }
        }
    };
    private boolean By = false;
    private boolean any = false;
    private boolean other = false;
    private boolean word = false;
    private Runnable would = new Runnable() {
        public void run() {
            thisss.this.J();
            if (null != thisss.this.This) {
                thisss.this.This.addCallbackBuffer(thisss.this.That);
                thisss.this.This.setPreviewCallbackWithBuffer(thisss.this);
                thisss.this.This.startPreview();
            }

            thisss.this.word = false;
            thisss.this.method = true;
        }
    };

    public void darkness(String var1) {
        this.I = var1;
        this.s.This(var1);
        this.thing("256");
    }

    public thisss(Context var1, String var2) {
        super(var1);
        LayoutParams var3 = new LayoutParams(-1, -1);
        this.What = new GLSurfaceView(var1, !TextUtils.isEmpty(var2) && var2.startsWith("/"));
        this.s = new GL2Renderer(this, var2);
        this.What.This(this.s);
        this.addView(this.What, var3);
    }

    protected void any() {
    }

    public void method() {
        if (null != this.be) {
            if (!this.be.isRecycled()) {
                this.be.recycle();
            }

            this.be = null;
        }

    }

    public InputStream This(String var1) throws IOException {
        if (var1.startsWith("filter")) {
            return this.getResources().getAssets().open(var1);
        } else if (var1.startsWith("asset://")) {
            if (var1.startsWith("asset:///")) {
                var1 = var1.replace("asset:///", "");
            } else {
                var1 = var1.replace("asset://", "");
            }

            return this.getResources().getAssets().open(var1);
        } else {
            return new FileInputStream(var1);
        }
    }

    public Map<String, String> in() {
        return com.rd.recorder.iff.would().Romeo();
    }

    public String[] This() throws IOException {
        return this.getResources().getAssets().list("filter");
    }

    protected void By() {
        this.method();
        this.ii();
        this.II = true;
        this.rose.removeCallbacks(this.which);
        this.rose.postDelayed(this.which, 50L);
        this.rose.removeCallbacks(this.Though);
        this.rose.postDelayed(this.Though, 300L);
    }

    protected void onConfigurationChanged(Configuration var1) {
        super.onConfigurationChanged(var1);
        this.postDelayed(this.madness, 50L);
    }

    protected void other() {
        super.other();
        com.rd.recorder.dooo.iff var1 = this.which();
        this.s.This(var1.Tempest());
        this.E();
        this.J();
    }

    private void J() {
        com.rd.recorder.dooo.iff var1 = this.which();
        this.That = new byte[(int) ((double) (var1.From() * var1.The()) * 1.5D)];
    }

    public void Hamlet() {
        if (null != this.s) {
            this.s.From();
        }

    }

    public com.rd.recorder.iff.doo i() {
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

    public IRecorderTextureCallBack Though() {
        return com.rd.recorder.iff.would().rose();
    }

    public IRecorderPreivewCallBack D() {
        return com.rd.recorder.iff.would().By();
    }

    public boolean thisss() {
        return com.rd.recorder.iff.would().acknowledge && this.Though() != null && this.D() != null;
    }

    public Object be() {
        return this.darkness.This;
    }

    public boolean madness() {
        return this.word;
    }

    public int yet() {
        return com.rd.recorder.iff.would().a();
    }

    public float[] there() {
        return com.rd.recorder.iff.would().Tempest;
    }

    public Bitmap is() {
        return this.be;
    }

    public void E() {
        this.G();
        this.What();
        this.F();
        this.would();
    }

    public void F() {
        this.s.acknowledge();
    }

    protected boolean b() {
        return this.of;
    }

    public List<String> n() {
        if (null != this.name) {
            ArrayList var1 = new ArrayList();
            var1.addAll(this.name);
            Collections.sort(var1, new thisss.doo(false));
            return var1;
        } else {
            return null;
        }
    }

    public void I() {
        if (null == this.we) {
            this.we = new Runnable() {
                public void run() {
                    thisss.this.Juliet();
                }
            };
        }

        this.rose.postDelayed(this.we, 300L);
    }

    public void acknowledge() {
        this.rose.removeCallbacks(this.which);
        this.rose.removeCallbacks(this.Though);
        this.rose.post(this.Though);
    }

    public void mine() {
        if (this.other) {
            this.other = false;
            this.rose.removeCallbacks(this.would);
            this.rose.post(this.would);
        }

    }

    public RdMediaPlayer[] From() {
        return com.rd.recorder.iff.would().which();
    }

    public int The() {
        return super.The();
    }

    public void This(GL2Renderer var1) {
        this.rose.removeCallbacks(this.would);
        this.word = false;
        this.rose.obtainMessage(566).sendToTarget();
        this.darkness.uninitializeTransmit();
    }

    public RectF Tempest() {
        return com.rd.recorder.iff.would().From;
    }

    public float V() {
        return com.rd.recorder.iff.would().The;
    }

    public void and() {
        if (null != this.we) {
            this.rose.removeCallbacks(this.we);
            this.we = null;
        }

    }

    public List<String> This(int var1, boolean var2) {
        label14:
        {
            if (this.name == null) {
                this.name = new ArrayList();
            } else {
                if (!var2) {
                    break label14;
                }

                this.name.clear();
            }

            this.thing();
        }

        this.name.add(var1 + "");
        return this.name;
    }

    public void thing() {
        if (this.name == null) {
            this.name = new ArrayList();
        }

        this.name.add("0");
        this.name.add("1");
        this.name.add("2");
        this.name.add("3");
        this.name.add("4");
    }

    public void thing(String var1) {
        if (!TextUtils.isEmpty(var1)) {
            int var2 = 0;

            try {
                var2 = Integer.parseInt(var1);
            } catch (Exception var4) {
            }

            int[] var3;
            if (com.rd.recorder.iff.would().acknowledge() && !com.rd.recorder.iff.would().acknowledge) {
                var3 = new int[]{var2, 65538};
            } else {
                var3 = new int[]{var2};
            }

            if (null != this.s) {
                this.s.This(var3);
            }
        }

    }

    public void This(int var1, int var2, double var3) {
        if (var1 >= 0 && var2 >= 0) {
            int[] var6;
            if (com.rd.recorder.iff.would().acknowledge() && !com.rd.recorder.iff.would().acknowledge) {
                var6 = new int[]{var1, 65538};
            } else {
                var6 = new int[]{var1};
            }

            int[] var7;
            if (com.rd.recorder.iff.would().acknowledge() && !com.rd.recorder.iff.would().acknowledge) {
                var7 = new int[]{var2, 65538};
            } else {
                var7 = new int[]{var2};
            }

            if (null != this.s) {
                this.s.This(var6, var7, var3);
            }
        }

    }

    public void This(String var1, String var2, double var3) {
        short var5 = 256;
        if (TextUtils.isEmpty(var1) || !FileUtils.isExist(var1)) {
            var5 = 0;
        }

        int[] var6;
        if (com.rd.recorder.iff.would().acknowledge() && !com.rd.recorder.iff.would().acknowledge) {
            var6 = new int[]{var5, 65538};
        } else {
            var6 = new int[]{var5};
        }

        var5 = 257;
        if (TextUtils.isEmpty(var2) || !FileUtils.isExist(var2)) {
            var5 = 0;
        }

        int[] var7;
        if (com.rd.recorder.iff.would().acknowledge() && !com.rd.recorder.iff.would().acknowledge) {
            var7 = new int[]{var5, 65538};
        } else {
            var7 = new int[]{var5};
        }

        if (null != this.s) {
            this.s.This(var1, var6, var2, var7, var3);
        }

    }

    public void r() {
        super.r();
        if (null != this.s) {
            this.s.darkness();
            this.s = null;
        }

        if (null != this.name) {
            this.name.clear();
            this.name = null;
        }

        this.That = null;
    }

    public void G() {
        if (null != this.This) {
            int var1 = this.The();
            this.i = var1;
            this.This.setDisplayOrientation(this.i);
        }

    }

    public boolean isBeautifyEnabled() {
        return com.rd.recorder.iff.would().acknowledge();
    }

    public void This(GL2Renderer var1, int var2) {
        this.What.thing(var2);
    }

    public com.rd.recorder.dooo.iff of() {
        return this.which();
    }

    public void This(boolean var1) {
        this.II = var1;
    }

    public boolean darkness() {
        return this.II;
    }

    @SuppressLint({"NewApi"})
    public void This(GL2Renderer var1, SurfaceTexture var2, EGLContext var3, int var4) {
        this.V = true;
        this.darkness.thing(-1);
        this.darkness.darkness(com.rd.recorder.iff.would().is().isEnableHW());
        this.darkness.This(var3);
        this.call = new thisss.iff(var2);
        this.postDelayed(this.call, 100L);
    }

    private void K() {
        this.and();
        if (null != this.call) {
            this.removeCallbacks(this.call);
            this.call = null;
        }

        this.rose.post(new Runnable() {
            public void run() {
                thisss.this.v();
            }
        });
    }

    public void q() {
        this.V = false;
        this.K();
        this.w();
        this.f();
    }

    public void onFrameAvailable(SurfaceTexture var1) {
        try {
            if (this.is) {
                this.s.thing(true);
                this.is = false;
            }

            this.What.This();
        } catch (Exception ignored) {

        }
    }

    protected void p() {
        if (this.z() && this.y()) {
            this.a = new catchh(new catchh.forr() {
                public void This(Bitmap var1) {
                    if (null != var1) {
                        if (null != var1) {
                            Bitmap var2 = thisss.this.This(var1);
                            if (var1 != var2) {
                                var1.recycle();
                            }

                            thisss.this.This(var2, thisss.this.a.thing(), thisss.this.a.This());
                        }

                        if (thisss.this.t.mine) {
                            thisss.this.getContext().sendBroadcast(com.rd.recorder.forr.darkness(1, thisss.this.a.This()));
                            thisss.this.t.mine = false;
                        }
                    } else if (thisss.this.t.mine) {
                        thisss.this.getContext().sendBroadcast(com.rd.recorder.forr.darkness(-1, (String) null));
                        thisss.this.t.mine = false;
                    }

                    thisss.this.t.acknowledge = 80;
                }
            });
            this.postDelayed(new Runnable() {
                public void run() {
                    thisss.this.By = true;
                }
            }, 300L);
        }

    }

    public void This(GL2Renderer var1, EGLContext var2, SurfaceTexture var3, longg var4) {
        if (this.darkness.From() && this.darkness.mine()) {
            long var5 = var3.getTimestamp() == 0L ? System.nanoTime() : var3.getTimestamp();
            this.darkness.This(var5, var4);
        }

        if (this.By) {
            this.By = false;
            if (null != this.This) {
                this.any = this.s.darkness;
                if (null != this.a) {
                    this.a.This(var2, this.s.This, this.s.thing, this.t.of, this.t.acknowledge, var4);
                }
            }
        }

    }

    private Bitmap This(Bitmap var1) {
        Matrix var2 = new Matrix();
        if (this.d()) {
            if (this.i == 90) {
                if (this.any) {
                    return var1;
                }

                var2.postScale(-1.0F, 1.0F);
                var2.postTranslate((float) var1.getWidth(), 0.0F);
            } else if (this.i == 0) {
                if (this.any) {
                    var2.postRotate(180.0F, (float) var1.getWidth() / 2.0F, (float) var1.getHeight() / 2.0F);
                } else {
                    var2.postScale(1.0F, -1.0F);
                    var2.postTranslate(0.0F, (float) var1.getHeight());
                }
            } else if (this.i == 180) {
                if (this.any) {
                    var2.postRotate(180.0F, (float) var1.getWidth() / 2.0F, (float) var1.getHeight() / 2.0F);
                } else {
                    var2.postScale(1.0F, -1.0F);
                    var2.postTranslate(0.0F, (float) var1.getHeight());
                }
            } else if (this.i == 270) {
                if (this.any) {
                    return var1;
                }

                var2.postScale(-1.0F, 1.0F);
                var2.postTranslate((float) var1.getWidth(), 0.0F);
            }
        } else if (this.i == 90) {
            var2.postScale(-1.0F, 1.0F);
            var2.postTranslate((float) var1.getWidth(), 0.0F);
        } else if (this.i == 0) {
            if (this.any) {
                var2.postScale(1.0F, -1.0F);
                var2.postTranslate(0.0F, (float) var1.getHeight());
            } else {
                var2.postRotate(180.0F, (float) var1.getWidth() / 2.0F, (float) var1.getHeight() / 2.0F);
                var2.postScale(-1.0F, 1.0F);
                var2.postTranslate((float) var1.getWidth(), 0.0F);
            }
        } else if (this.i == 180) {
            var2.postScale(1.0F, -1.0F);
            var2.postTranslate(0.0F, (float) var1.getHeight());
        } else if (this.i == 270) {
            if (!this.any) {
                return var1;
            }

            var2.postScale(-1.0F, 1.0F);
            var2.postTranslate((float) var1.getWidth(), 0.0F);
        }

        Paint var3 = new Paint();
        var3.setAntiAlias(true);
        Bitmap var4 = Bitmap.createBitmap(var1.getWidth(), var1.getHeight(), Config.ARGB_8888);
        Canvas var5 = new Canvas(var4);
        var5.drawBitmap(var1, var2, var3);
        var5.save();
        return var4;
    }

    private void This(Bitmap var1, int var2, String var3) {
        int var4 = var1.getWidth();
        int var5 = var1.getHeight();
        double var6 = (double) var4 / ((double) var5 + 0.0D);
        double var8 = (double) this.t.darkness / ((double) this.t.I + 0.0D);
        Bitmap var10 = null;
        if (var8 != var6) {
            var10 = BitmapUtils.getScaleBitmap(var1, this.t.darkness, this.t.I);
        } else {
            var10 = BitmapUtils.getZoomBitmap(var1, this.t.darkness, this.t.I);
        }

        try {
            if (null != var10) {
                BitmapUtils.saveBitmapToFile(var10, var2, var3);
                var10.recycle();
            } else {
                BitmapUtils.saveBitmapToFile(var1, var2, var3);
            }

            var1.recycle();
        } catch (Exception var12) {
            var12.printStackTrace();
        }

    }

    public void t() {
        if (!this.is && !this.darkness.mine() && !this.darkness.The()) {
            this.other = true;
            this.is = true;

            try {
                if (null != this.This) {
                    this.word = true;
                    this.This.stopPreview();
                    this.we();
                    this.method = false;
                    this.other();
                    this.E();
                    this.rose.removeCallbacks(this.would);
                    this.rose.postDelayed(this.would, 500L);
                }
            } catch (Exception var2) {
                var2.printStackTrace();
            }
        }

    }

    public boolean c() {
        if (!this.is) {
            this.is = true;
            if (null != this.This) {
                this.as();
                this.This.setPreviewCallback((PreviewCallback) null);
                this.This.setPreviewCallbackWithBuffer((PreviewCallback) null);
                this.This.stopPreview();
                this.method = false;

                try {
                    this.This.setPreviewTexture((SurfaceTexture) null);
                } catch (IOException var6) {
                    var6.printStackTrace();
                }

                this.This.release();
                this.This = null;
                //LogUtil.i("CameraCoderTextureView", "switchCamera released ..");
            }

            int var1 = this.call();
            this.thing = (this.thing + 1) % var1;

            try {
                if (CoreUtils.hasFroyo()) {
                    this.This = Camera.open(this.thing);
                } else {
                    this.This = Camera.open();
                }

                if (null != this.This) {
                    if (this.The != null) {
                        this.The.setMainCamera(this.This);
                    }

                    this.word();
                    this.darkness.darkness(this.e());
                    this.l();
                    if (this.The != null) {
                        this.The.initializeZoom();
                    }

                    this.s.This(this.which().Tempest());
                    int var2 = this.The();
                    this.i = var2;
                    this.This.setDisplayOrientation(this.i);

                    try {
                        this.J();
                        this.This.addCallbackBuffer(this.That);
                        this.This.setPreviewCallbackWithBuffer(this);
                        this.This.setPreviewTexture(this.s.thing());
                    } catch (IOException var4) {
                        var4.printStackTrace();
                    }

                    this.s.thing(true);
                    this.This.startPreview();
                    //LogUtil.i("CameraCoderTextureView", "switchCamera startPreview ed ..");
                    this.method = true;
                    this.o();
                    thisss.this.postDelayed(this.yet, 1000L);
                    if (this.of) {
                        this.g();
                    }

                    return true;
                }
            } catch (Exception var5) {
                var5.printStackTrace();
            }
        }

        return false;
    }

    protected void thing(boolean var1) {
        if (null != this.s) {
            int[] var2;
            if (com.rd.recorder.iff.would().acknowledge() && !com.rd.recorder.iff.would().acknowledge) {
                var2 = new int[]{this.s.This(), 65538};
            } else {
                var2 = new int[]{this.s.This()};
            }

            this.s.This(var2);
        }

    }

    public boolean handleMessage(Message var1) {
        super.handleMessage(var1);
        return var1.what == 1;
    }

    public void onPreviewFrame(byte[] var1, Camera var2) {
        if (null != this.This && com.rd.recorder.iff.would().acknowledge && com.rd.recorder.iff.would().By() != null) {
            com.rd.recorder.dooo.iff var3 = this.which();
            if (null != var1 && var1.length == this.That.length) {
                com.rd.recorder.iff.would().By().onPreviewFrame(var1, var3.From(), var3.The());
            } else {
                com.rd.recorder.iff.would().By().onPreviewFrame((byte[]) null, 0, 0);
            }

            this.This.addCallbackBuffer(this.That);
        }

    }

    public void H() {
        if (null != this.s) {
            this.s.mine();
        }

    }

    private class iff implements Runnable {
        SurfaceTexture This;

        public iff(SurfaceTexture var2) {
            this.This = var2;
        }

        public void run() {
            if (thisss.this.V) {
                thisss.this.rose();
                if (thisss.this.This != null) {
                    this.This.setOnFrameAvailableListener(thisss.this);

                    try {
                        thisss.this.J();
                        thisss.this.This.addCallbackBuffer(thisss.this.That);
                        thisss.this.This.setPreviewCallbackWithBuffer(thisss.this);
                        thisss.this.This.setPreviewTexture(this.This);
                        int var1 = thisss.this.The();
                        thisss.this.i = var1;
                        thisss.this.This.setDisplayOrientation(thisss.this.i);
                        thisss.this.This.startPreview();
                        thisss.this.method = true;
                        thisss.this.thiss.post(thisss.this.yet);
                        com.rd.recorder.iff.would().This(1, "打开预览成功");
                    } catch (Exception var3) {
                        var3.printStackTrace();
                        //LogUtil.e(com.rd.recorder.iff.would().This, "onSetCameraTexture->-2-msg:->" + var3.getMessage() + "------viewPrepared:" + thisss.this.V);
                        if (thisss.this.V) {
                            RecorderStateException var2 = new RecorderStateException(-2, var3.getMessage());
                            com.rd.recorder.iff.would().This(thisss.this.getContext(), 0, var2);
                        }

                        thisss.this.r();
                    }
                }
            }

            thisss.this.call = null;
        }
    }

    static class doo implements Comparator<String> {
        private boolean This;

        doo(boolean var1) {
            this.This = var1;
        }

        public int This(String var1, String var2) {
            return this.This ? Integer.parseInt(var2) - Integer.parseInt(var1) : Integer.parseInt(var1) - Integer.parseInt(var2);
        }

        @Override
        public int compare(String obj1, String obj2) {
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
    }
}

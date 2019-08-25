package com.rd.recorder;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.opengl.EGLContext;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.Build.VERSION;
import android.os.Handler.Callback;
import com.rd.lib.utils.CoreUtils;
import com.rd.lib.utils.DeviceSupportUtils;
//import com.rd.lib.utils.//LogUtil;
//import com.rd.lib.utils.//LogUtil;
import com.rd.recorder.api.AudioFilter;
import com.rd.recorder.dooo.doo;
import java.security.InvalidParameterException;
import java.util.Locale;

@SuppressLint({"NewApi"})
class Recorder implements Callback {
    private int m_nNativeHandle;
    private Context thing;
    private HandlerThread of;
    private Handler darkness;
    private Handler I;
    private boolean acknowledge;
    private boolean mine;
    private boolean From;
    private int The = 0;
    private int Tempest = 0;
    private String V = null;
    private String i = "";
    private double Though = 1.0D;
    private boolean thiss;
    private int be = 17;
    public final Object This = new Object();
    private boolean madness = false;
    private int yet = 10000;
    private final int there = 10000;
    private final double is = 0.1D;
    private final double method = 10.0D;
    private boolean in = false;
    private static final elsee[] t = new elsee[]{new elsee(2, -8, "打开文件或连接服务器失败！"), new elsee(3, -10, "推送直播数据失败！"), new elsee(4, -11, "打开视频编码器失败！"), new elsee(5, -12, "打开音频编码器失败！"), new elsee(6, -13, "打开视频解码器失败！"), new elsee(7, -14, "打开音频编码器失败！"), new elsee(8, -15, "视频编码失败！"), new elsee(9, -16, "音频编码失败！"), new elsee(10, -17, "视频解码失败！"), new elsee(11, -18, "音频编码失败！"), new elsee(14, -19, "无效参数！"), new elsee(10056, -201, "ImageReader颜色格式不匹配!")};

    void This(int var1) {
        Recorder.this.Tempest = var1;
    }

    Recorder(Context var1, int var2, Handler var3) {
        Recorder.this.thing = var1;
        Recorder.this.The = var2;
        Recorder.this.I = var3;
        Recorder.this.applyFeature(7, new int[]{iff.would().This() ? 1 : 0});
        Recorder.this.of = new HandlerThread("RecorderThread-" + Recorder.this.The);
        Recorder.this.of.start();
        Recorder.this.darkness = new Handler(Recorder.this.of.getLooper(), Recorder.this);
    }

    @SuppressLint({"NewApi"})
    void This() {
        Recorder.this.applyFeature(8, (int[])null);
        if (Recorder.this.darkness != null) {
            Recorder.this.darkness.removeMessages(4);
            Recorder.this.darkness.removeMessages(7);
            Recorder.this.darkness = null;
        }

        if (Recorder.this.of != null) {
            if (CoreUtils.hasJELLY_BEAN_MR2()) {
                Recorder.this.of.quitSafely();
            } else {
                Recorder.this.of.quit();
            }

            Recorder.this.of = null;
        }

        Recorder.this.I = null;
    }

    int thing() {
        return DeviceSupportUtils.getImageReaderFormat();
    }

    int of() {
        return Recorder.this.be;
    }

    void thing(int var1) {
        boolean var2 = var1 == -1 && VERSION.SDK_INT >= 18;
        if (var1 != 17 && !var2) {
            throw new InvalidParameterException("颜色空间不支持");
        } else {
            Recorder.this.be = var1;
        }
    }

    boolean This(EGLContext var1) {
        if (Recorder.this.of() == -1 && CoreUtils.hasJELLY_BEAN_MR2()) {
            long var2;
            if (CoreUtils.hasL()) {
                var2 = var1.getNativeHandle();
            } else {
                var2 = (long)var1.getHandle();
            }

            return Recorder.this.initializeTransmit(var2) >= 0;
        } else {
            return false;
        }
    }

    private native int initializeTransmit(long var1);

    native int uninitializeTransmit();

    void This(int var1, int var2) {
        Recorder.this.applyFeature(11, new int[]{var1, var2});
    }

    boolean darkness() {
        return Recorder.this.applyFeature(12, (int[])null) >= 0;
    }

    boolean I() {
        return Recorder.this.applyFeature(13, (int[])null) >= 0;
    }

    void acknowledge() {
        Recorder.this.applyFeature(14, (int[])null);
    }

    private void mine(boolean var1) {
        synchronized(Recorder.this) {
            Recorder.this.acknowledge = var1;
        }
    }

    boolean mine() {
        synchronized(Recorder.this) {
            return Recorder.this.acknowledge;
        }
    }

    public void This(boolean var1) {
        synchronized(Recorder.this) {
            Recorder.this.From = var1;
        }
    }

    boolean From() {
        synchronized(Recorder.this) {
            return Recorder.this.From;
        }
    }

    boolean The() {
        synchronized(Recorder.this) {
            return Recorder.this.mine;
        }
    }

    void thing(boolean var1) {
        Recorder.this.mine = var1;
    }

    void of(boolean var1) {
        Recorder.this.madness = var1;
    }

    private native int applyFeature(int var1, int[] var2);

    public native void enableMixAudio(boolean var1);

    private native void setMixAudioFactor(double var1);

    public void of(int var1) {
        Recorder.this.setMixAudioFactor((double)var1 / 100.0D);
    }

    private int thisss() {
        return Recorder.this.applyFeature(9, new int[]{iff.would().t()});
    }

    void darkness(boolean var1) {
        Recorder.this.applyFeature(6, new int[]{var1 ? 1 : 0});
    }

    void This(com.rd.recorder.dooo.iff var1) {
        if (var1 != null && 0 != Recorder.this.applyFeature(3, var1.mine())) {
//            //LogUtil.e("Recorder", "配置了无效视频参数！");
        }

        Recorder.this.applyFeature(10, new int[]{iff.would().is().isEnableFrontMirror() ? 1 : 0});
    }

    void This(doo var1) {
        if (var1 != null && 0 != Recorder.this.applyFeature(2, var1.thing())) {
//            //LogUtil.e("Recorder", "配置了无效音频参数！");
        }

    }

    void darkness(int var1) {
        Recorder.this.applyFeature(5, new int[]{var1});
    }

    public native void onBind(RdMediaPlayer[] var1);

    void This(String var1, String var2, double var3) {
        Recorder.this.V = var1;
        Recorder.this.i = var2;
        Recorder.this.Though = Math.max(0.1D, Math.min(10.0D, var3));
    }

    synchronized void Tempest() throws RecorderStateException {
        boolean var2 = false;
        String var3 = null;
        if (Recorder.this.mine()) {
            byte var7 = -4;
            var3 = "录制进行中...";
            throw new RecorderStateException(var7, var3);
        } else {
            synchronized(Recorder.this) {
                String var1;
                if (Recorder.this.Tempest == 2) {
                    var1 = String.format(Locale.getDefault(), "%d|%s|%s|0|%s|%f", Recorder.this.The, iff.would().is().getSourceRTSPUrl(), Recorder.this.V, Recorder.this.i, Recorder.this.Though);
                    Recorder.this.mine = true;
                    Recorder.this.darkness.removeMessages(5);
                    Recorder.this.darkness.obtainMessage(5, var1).sendToTarget();
                } else {
                    if (Recorder.this.Tempest != 1) {
                        Recorder.this.mine = false;
                        com.rd.recorder.ifff.doo.This(Recorder.this.toString() + "Start record  failed,wrong recording type");
                        throw new RecorderStateException(-1, "Start record  failed,wrong recording type!");
                    }

                    var1 = String.format(Locale.getDefault(), "%d|%s|%s|%s", Recorder.this.The, iff.would().is().getSourceRTSPUrl(), Recorder.this.V, iff.would().is().getBufferTime() + "");
                    Recorder.this.mine = true;
                    Recorder.this.darkness.removeMessages(5);
                    Recorder.this.darkness.obtainMessage(5, var1).sendToTarget();
                }

            }
        }
    }

    private void This(String var1) {
        int var2 = 0;
        String var3 = "";

        try {
            if (!Recorder.this.madness) {
                var2 = Recorder.this.startStreamTransmission(var1, Recorder.this.of(), 0L, iff.would().which(), Recorder.this.thing());
                Recorder.this.thisss();
                AudioFilter var4 = iff.would().as();
                if (null != var4) {
                    Recorder.this.setAudioFilter(var4.ordinal());
                }

                int var5 = iff.would().sweet();
                if (var5 > 0) {
                    Recorder.this.setAudioNsLevel(var5);
                }

                boolean var6 = iff.would().we();
                Recorder.this.enableMixAudio(iff.would().we());
                if (var6) {
                    Recorder.this.of(iff.would().call());
                }
            }
        } catch (Exception var11) {
//            //LogUtil.i(Recorder.this.toString(), "onStartRecordException" + var11.getMessage());
            com.rd.recorder.ifff.doo.This(Recorder.this.toString() + "onStartRecord:Exception：" + var3 + "ex-" + var11.toString());
            var11.printStackTrace();
            var3 = var11.getMessage();
        }

        if (var2 != 0) {
            elsee var13 = I(var2);
            if (var13 != null) {
//                //LogUtil.e(Recorder.this.toString(), "onStartRecordException" + var13.of + "-" + var13.This);
                var3 = var13.of;
                var2 = var13.This;
                com.rd.recorder.ifff.doo.This(Recorder.this.toString() + "//11-onStartRecord:" + var2 + "-" + var3);
            } else if (Recorder.this.Tempest == 1) {
                var2 = -8;
            }

            com.rd.recorder.ifff.doo.This(Recorder.this.toString() + "onStartRecord:" + var2);
            synchronized(Recorder.this) {
                Recorder.this.mine = false;
            }

            com.rd.recorder.ifff.doo.This(Recorder.this.toString() + "onStartRecord:" + Recorder.this.mine);
        } else {
            boolean var12 = true;
            Recorder.this.mine(true);
        }

        synchronized(Recorder.this) {
            Recorder.this.mine = false;
        }

        if (Recorder.this.madness) {
            Recorder.this.I(false);
        }

    }

    boolean I(boolean var1) {
        synchronized(Recorder.this) {
            if (Recorder.this.thiss) {
                return false;
            } else {
                Recorder.this.thiss = true;
                if (null != Recorder.this.darkness) {
                    Recorder.this.darkness.removeMessages(9);
                    Recorder.this.darkness.removeMessages(6);
                    Recorder.this.darkness.obtainMessage(6, var1 ? 0 : 1, var1 ? 0 : 1).sendToTarget();
                }

                return true;
            }
        }
    }

    protected void acknowledge(boolean var1) {
        synchronized(Recorder.this) {
            if (!Recorder.this.acknowledge) {
                Recorder.this.thiss = false;
                return;
            }
        }

        String var2 = "";
        Recorder.this.darkness.removeMessages(7);
        Recorder.this.darkness.removeMessages(4);
        int var3 = Recorder.this.stopStreamTransmission(iff.would().which());
        Recorder.this.mine(false);
        if (!var1) {
            if (var3 < 0) {
                elsee var4 = I(var3);
                if (var4 != null) {
                    var2 = var4.of;
                    var3 = var4.This;
                } else {
                    var3 = -1;
                }
            } else if (var3 == 1) {
                var3 = 4;
            } else {
                var3 = 1;
            }

            Recorder.this.thing.sendBroadcast(forr.This(Recorder.this.The, Recorder.this.Tempest, var3, var2));
        }

        Recorder.this.mine = false;
        synchronized(Recorder.this) {
            Recorder.this.thiss = false;
        }
    }

    private native int startStreamTransmission(String var1, int var2, long var3, RdMediaPlayer[] var5, int var6);

    public native int pauseStreamTransmission(RdMediaPlayer[] var1);

    public native int continueStreamTransmission(RdMediaPlayer[] var1);

    private native int stopStreamTransmission(RdMediaPlayer[] var1);

    private native void setCameraPreviewData(byte[] var1);

    private native void setCustomData(Bitmap var1, byte[] var2);

    void This(byte[] var1) {
        synchronized(Recorder.this) {
            if (Recorder.this.From && Recorder.this.acknowledge && Recorder.this.darkness != null) {
                Recorder.this.setCameraPreviewData(var1);
                Recorder.this.darkness.removeMessages(4);
                Recorder.this.darkness.sendEmptyMessage(4);
            }

        }
    }

    public boolean V() {
        synchronized(Recorder.this) {
            return Recorder.this.in;
        }
    }

    int i() {
        if (Recorder.this.mine()) {
            Recorder.this.darkness.removeMessages(4);
            Recorder.this.in = true;
            int var1 = Recorder.this.pauseStreamTransmission(iff.would().which());
            return var1;
        } else {
            return -1;
        }
    }

    int Though() {
        if (Recorder.this.V()) {
            Recorder.this.in = false;
            return Recorder.this.continueStreamTransmission(iff.would().which());
        } else {
            return -1;
        }
    }

    private void This(Message var1) {
        boolean var2 = false;
        if (Recorder.this.mine()) {
            int var9;
            synchronized(Recorder.this.This) {
                if (var1.what == 7) {
                    long var4 = (long)var1.arg1 << 32 | (long)var1.arg2 & 4294967295L;
                    longg var6 = (longg)var1.obj;
                    if (var6 == null) {
                        var9 = Recorder.this.videoTextureEncodeAndTransmit(var4, iff.would().From(), (int[])null, (int[])null, 0.0D, (float[])null, 0, 0, 0, (GL2Renderer)null, iff.would().V);
                    } else {
                        var9 = Recorder.this.videoTextureEncodeAndTransmit(var4, iff.would().From(), var6.This, var6.thing, var6.of, var6.darkness, iff.would().a(), var6.I, var6.acknowledge, var6.mine, iff.would().V);
                    }
                } else {
                    var9 = Recorder.this.videoEncodeAndTransmit();
                }
            }

            Recorder.this.acknowledge(var9);
        }
    }

    private void acknowledge(int var1) {
        String var2 = "";
        if (var1 <= 0) {
            com.rd.recorder.ifff.doo.This("handleVideoEncodeOrNotify--nEcodeResultOrNotifyStaus <= 0:" + var1);
            elsee var3 = I(var1);
            if (var3 != null) {
                var2 = var3.of;
                var1 = var3.This;
                com.rd.recorder.ifff.doo.This("handleVideoEncodeOrNotify->" + var1 + "---kei" + var3.of);
            } else {
                if (Recorder.this.Tempest == 1) {
                    var1 = -10;
                    var2 = "推送直播数据失败！";
                } else if (Recorder.this.Tempest == 2) {
                    var1 = -1;
                    var2 = "本地录制失败！";
                }

                com.rd.recorder.ifff.doo.This("handleVideoEncodeOrNotify-live>" + var1 + "---kei" + var2);
            }

            if (var1 == 0) {
                var1 = -1;
            }

            Recorder.this.acknowledge(true);
            Recorder.this.mine(var1);
            Intent var4 = forr.This(Recorder.this.The, Recorder.this.Tempest);
            var4.putExtra("result", var1);
            var4.putExtra("result_info", var2);
            Recorder.this.thing.sendBroadcast(var4);
        } else if (Recorder.this.Tempest == 1 || Recorder.this.Tempest == 2) {
            iff.would().This(Recorder.this.getRecordUploadedTime(), Recorder.this.getRecordFps());
        }

    }

    private native int videoEncodeAndTransmit();

    void This(long var1, longg var3) {
        synchronized(Recorder.this.This) {
            if (Recorder.this.acknowledge && Recorder.this.darkness != null) {
                Recorder.this.darkness.removeMessages(7);
                Recorder.this.darkness.obtainMessage(7, (int)(var1 >> 32), (int)var1, var3).sendToTarget();
            }

        }
    }

    private native int videoTextureEncodeAndTransmit(long var1, boolean var3, int[] var4, int[] var5, double var6, float[] var8, int var9, int var10, int var11, GL2Renderer var12, boolean var13);

    public native int audioEncodeAndTransmit(short[] var1, int var2);

    public native int setAudioDiscardTime(int var1);

    public native int setAudioFilter(int var1);

    public native int setAudioNsLevel(int var1);

    int thing(byte[] var1) {
        return Recorder.this.nativeAudioBytesEncodeAndTransmit(0, var1, 1.0F, 0, 0);
    }

    int This(int var1, byte[] var2, float var3, int var4, int var5) {
        return var1 > 0 ? Recorder.this.nativeAudioBytesEncodeAndTransmit(var1, var2, var3, var4, var5) : -1;
    }

    private native int nativeAudioBytesEncodeAndTransmit(int var1, byte[] var2, float var3, int var4, int var5);

    public native int updateOSD(Bitmap var1, float var2, float var3, float var4, float var5);

    private native int setCountdownTime(long var1);

    public native int setAudioMute(boolean var1);

    public static native int apiIsRDEncyptVideo(String var0);

    public static native int apiRDVideoEncypt(String var0);

    private native int getRecordUploadedTime();

    private native int getRecordFps();

    public boolean handleMessage(Message var1) {
        try {
            if (Recorder.this.darkness != null) {
                switch(var1.what) {
                    case 4:
                    case 7:
                        Recorder.this.This(var1);
                        break;
                    case 5:
                        Recorder.this.This(String.valueOf(var1.obj));
                        break;
                    case 6:
                        com.rd.recorder.ifff.doo.This("handleMessage->MSG_WHAT_STOP_RECORD6");
                        Recorder.this.acknowledge(var1.arg1 == 1);
                        break;
                    case 8:
                    default:
                        com.rd.recorder.ifff.doo.This(Recorder.this.toString() + "handleMessage-default" + var1.what);
                        break;
                    case 9:
                        com.rd.recorder.ifff.doo.This("handleMessage->MSG_WHAT_READ_LIVE_UPLOADED_TIME9");
                        Recorder.this.acknowledge(1);
                        Recorder.this.darkness.removeMessages(9);
                        if (Recorder.this.mine()) {
                            var1 = Recorder.this.darkness.obtainMessage(9);
                            Recorder.this.darkness.sendMessageDelayed(var1, 20L);
                        }
                }
            }

            return true;
        } catch (Exception var3) {
            com.rd.recorder.ifff.doo.This(Recorder.this.toString() + "Check handler" + var1.what + "," + var3.getMessage());
//            //LogUtil.e("Recorder", "Check handler" + var1.what + "," + var3.getMessage());
            return true;
        }
    }

    private void mine(int var1) {
        if (Recorder.this.I != null) {
            Recorder.this.I.obtainMessage(1, Recorder.this.Tempest, var1).sendToTarget();
        }

    }

    public static elsee I(int var0) {
        int var1 = 0;
        char var2 = '\uffff';
        int var4;
        if (var0 < -var2) {
            var0 = -var0;
            var1 = var0 >> 16;
            var4 = '\uffff' & var0;
        } else {
            var4 = 0;
        }

        for(int var3 = 0; var3 < t.length; ++var3) {
            if (t[var3].thing == var4) {
//                //LogUtil.e("Recorder", String.format("errorLine:%d,errorNo:%d,appResult:%d", var1, t[var3].thing, t[var3].This));
                return t[var3];
            }
        }

        return new elsee(-var4, -var4, "", var1);
    }
}

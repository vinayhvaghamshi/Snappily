package com.rd.recorder;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.media.MediaPlayer;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.Surface;
import android.view.SurfaceHolder;
import java.io.IOException;
import java.lang.ref.WeakReference;

public class RdMediaPlayer {
    private Surface This;
    private SurfaceHolder thing;
    private MediaPlayer of;
    private RdMediaPlayer.EventHandler darkness;
    private long m_nNativeContext;
    private boolean I;
    private boolean acknowledge = false;
    private RdMediaPlayer.OnPreparedListener mine;
    private RdMediaPlayer.OnCompletionListener From;
    private RdMediaPlayer.OnErrorListener The;
    public static final int MEDIA_INFO_UNKNOWN = 1;
    public static final int MEDIA_INFO_VIDEO_TRACK_LAGGING = 700;
    public static final int MEDIA_INFO_BUFFERING_START = 701;
    public static final int MEDIA_INFO_BUFFERING_END = 702;
    public static final int MEDIA_INFO_BAD_INTERLEAVING = 800;
    public static final int MEDIA_INFO_NOT_SEEKABLE = 801;
    public static final int MEDIA_INFO_METADATA_UPDATE = 802;
    private RdMediaPlayer.OnProgressListener Tempest;
    private Runnable V;
    private RdMediaPlayer.OnInfoListener i;
    private RdMediaPlayer.OnVideoSizeChangedListener Though;
    private int thiss;
    private int be;
    private static int madness = 1;
    private boolean yet;

    public RdMediaPlayer() {
        RdMediaPlayer.this.V = new Runnable() {
            public void run() {
                if (null != RdMediaPlayer.this.Tempest) {
                    RdMediaPlayer.this.Tempest.onProgress(RdMediaPlayer.this.getCurrentPosition());
                }

                if (null != RdMediaPlayer.this.darkness) {
                    RdMediaPlayer.this.darkness.removeCallbacks(RdMediaPlayer.this.V);
                    RdMediaPlayer.this.darkness.postDelayed(RdMediaPlayer.this.V, 300L);
                }

            }
        };
        RdMediaPlayer.this.thiss = 1;
        RdMediaPlayer.this.be = 1;
        RdMediaPlayer.this.yet = false;
        native_init();
    }

    public final void setEnableDropFrame(boolean var1) {
        RdMediaPlayer.this.I = var1;
    }

    public final void setDataSource(String var1) throws IOException, IllegalArgumentException, SecurityException, IllegalStateException {
        RdMediaPlayer.this.This(var1, false);
    }

    public final void setAutoRepeat(boolean var1) throws IOException, IllegalArgumentException, SecurityException, IllegalStateException {
        RdMediaPlayer.this.native_setAutoRepeat(var1);
    }

    public final void setTimeRange(int var1, int var2) throws IOException, IllegalArgumentException, SecurityException, IllegalStateException {
        RdMediaPlayer.this.native_setTimeRange(var1, var2);
    }

    private void This(String var1, boolean var2) throws IOException, IllegalArgumentException, SecurityException, IllegalStateException {
        var1 = var1.trim();
        RdMediaPlayer.this.of();
        if (RdMediaPlayer.this.m_nNativeContext != 0L) {
            RdMediaPlayer.this.native_enableDropFrame(RdMediaPlayer.this.I);
            RdMediaPlayer.this.native_setDataSource(var1);
        }

    }

    private void of() {
        Looper var1;
        if ((var1 = Looper.myLooper()) != null) {
            RdMediaPlayer.this.darkness = new RdMediaPlayer.EventHandler(RdMediaPlayer.this, var1);
        } else if ((var1 = Looper.getMainLooper()) != null) {
            RdMediaPlayer.this.darkness = new RdMediaPlayer.EventHandler(RdMediaPlayer.this, var1);
        } else {
            RdMediaPlayer.this.darkness = null;
        }

        RdMediaPlayer.this.native_setup(new WeakReference(RdMediaPlayer.this), iff.would().This());
    }

    public final void setSurface(Surface var1) {
        RdMediaPlayer.this.This = var1;
        if (RdMediaPlayer.this.m_nNativeContext != 0L) {
            RdMediaPlayer.this.native_setVideoSurface(var1);
        } else if (null != RdMediaPlayer.this.of) {
            RdMediaPlayer.this.of.setSurface(var1);
        }

    }

    public final void setDisplay(SurfaceHolder var1) {
        RdMediaPlayer.this.thing = var1;
        if (RdMediaPlayer.this.m_nNativeContext != 0L) {
            if (null == RdMediaPlayer.this.thing) {
                RdMediaPlayer.this.native_setVideoSurface((Surface)null);
            } else {
                RdMediaPlayer.this.native_setVideoSurface(RdMediaPlayer.this.thing.getSurface());
            }
        } else if (null != RdMediaPlayer.this.of) {
            RdMediaPlayer.this.of.setDisplay(RdMediaPlayer.this.thing);
        }

    }

    public final void seekTo(int var1) throws IllegalStateException {
        RdMediaPlayer.this.This("seekTo:" + var1);
        if (RdMediaPlayer.this.m_nNativeContext != 0L) {
            RdMediaPlayer.this.native_seekTo(var1);
        } else if (RdMediaPlayer.this.of != null) {
            RdMediaPlayer.this.of.seekTo(var1);
        }

    }

    public final void setMute(boolean var1) {
        RdMediaPlayer.this.acknowledge = var1;
        RdMediaPlayer.this.native_mute(RdMediaPlayer.this.acknowledge);
    }

    public final void prepareAsync() throws IllegalStateException {
        if (RdMediaPlayer.this.m_nNativeContext != 0L) {
            RdMediaPlayer.this.native_prepareAsync();
        } else if (null != RdMediaPlayer.this.of) {
            RdMediaPlayer.this.of.prepareAsync();
        }

    }

    public final void reset() {
        RdMediaPlayer.this.This("reset");
        RdMediaPlayer.this.yet = false;
        if (null != RdMediaPlayer.this.darkness) {
            RdMediaPlayer.this.darkness.removeCallbacks(RdMediaPlayer.this.V);
        }

        if (RdMediaPlayer.this.m_nNativeContext != 0L) {
            RdMediaPlayer.this.native_reset();
        } else if (null != RdMediaPlayer.this.of) {
            RdMediaPlayer.this.of.reset();
        }

        RdMediaPlayer.this.darkness();
    }

    private final void darkness() {
        RdMediaPlayer.this.thiss = 1;
        RdMediaPlayer.this.be = 1;
    }

    public void release() {
        RdMediaPlayer.this.This("release");
        RdMediaPlayer.this.darkness();
        iff.would().thing(RdMediaPlayer.this);
        RdMediaPlayer.this.yet = false;
        RdMediaPlayer.this.From = null;
        RdMediaPlayer.this.The = null;
        RdMediaPlayer.this.i = null;
        RdMediaPlayer.this.mine = null;
        RdMediaPlayer.this.Though = null;
        RdMediaPlayer.this.Tempest = null;
        if (RdMediaPlayer.this.m_nNativeContext != 0L) {
            RdMediaPlayer.this.native_release();
        } else if (null != RdMediaPlayer.this.of) {
            RdMediaPlayer.this.of.release();
        }

        if (null != RdMediaPlayer.this.darkness) {
            RdMediaPlayer.this.darkness.removeCallbacks(RdMediaPlayer.this.V);
        }

        RdMediaPlayer.this.This = null;
        RdMediaPlayer.this.thing = null;
        System.gc();
    }

    public final boolean isPlaying() {
        if (RdMediaPlayer.this.m_nNativeContext != 0L) {
            return RdMediaPlayer.this.native_isPlaying();
        } else {
            return null != RdMediaPlayer.this.of ? RdMediaPlayer.this.of.isPlaying() : false;
        }
    }

    public final void start() throws IllegalStateException {
        RdMediaPlayer.this.This("start");
        if (RdMediaPlayer.this.m_nNativeContext != 0L) {
            RdMediaPlayer.this.native_start();
            if (null != RdMediaPlayer.this.darkness) {
                RdMediaPlayer.this.darkness.postDelayed(RdMediaPlayer.this.V, 100L);
            }
        } else if (null != RdMediaPlayer.this.of) {
            RdMediaPlayer.this.of.start();
            if (null != RdMediaPlayer.this.darkness) {
                RdMediaPlayer.this.darkness.postDelayed(RdMediaPlayer.this.V, 100L);
            }
        }

    }

    public final void pause() throws IllegalStateException {
        RdMediaPlayer.this.This("pause");
        if (RdMediaPlayer.this.m_nNativeContext != 0L) {
            RdMediaPlayer.this.native_pause();
            if (null != RdMediaPlayer.this.darkness) {
                RdMediaPlayer.this.darkness.removeCallbacks(RdMediaPlayer.this.V);
            }
        } else if (null != RdMediaPlayer.this.of) {
            RdMediaPlayer.this.of.pause();
            if (null != RdMediaPlayer.this.darkness) {
                RdMediaPlayer.this.darkness.removeCallbacks(RdMediaPlayer.this.V);
            }
        }

    }

    public final void stop() throws IllegalStateException {
        RdMediaPlayer.this.This("stop");
        if (RdMediaPlayer.this.m_nNativeContext != 0L) {
            RdMediaPlayer.this.native_stop();
            if (null != RdMediaPlayer.this.darkness) {
                RdMediaPlayer.this.darkness.removeCallbacks(RdMediaPlayer.this.V);
            }
        } else if (null != RdMediaPlayer.this.of) {
            RdMediaPlayer.this.of.stop();
            if (null != RdMediaPlayer.this.darkness) {
                RdMediaPlayer.this.darkness.removeCallbacks(RdMediaPlayer.this.V);
            }
        }

    }

    public final int getCurrentPosition() {
        if (RdMediaPlayer.this.m_nNativeContext != 0L) {
            return RdMediaPlayer.this.native_getCurrentPosition();
        } else {
            return null != RdMediaPlayer.this.of ? RdMediaPlayer.this.of.getCurrentPosition() : -1;
        }
    }

    public final int getDuration() {
        if (RdMediaPlayer.this.m_nNativeContext != 0L) {
            return RdMediaPlayer.this.native_getDuration();
        } else {
            return null != RdMediaPlayer.this.of ? RdMediaPlayer.this.of.getDuration() : 0;
        }
    }

    public final void setRateRange(long var1, long var3, float var5) {
        if (RdMediaPlayer.this.m_nNativeContext != 0L) {
            RdMediaPlayer.this.native_setRateRange(var1, var3, var5);
        }

    }

    public final void setPreparedListener(RdMediaPlayer.OnPreparedListener var1) {
        RdMediaPlayer.this.mine = var1;
    }

    public final void setCompletionListener(RdMediaPlayer.OnCompletionListener var1) {
        RdMediaPlayer.this.From = var1;
    }

    public final void setErrorListener(RdMediaPlayer.OnErrorListener var1) {
        RdMediaPlayer.this.The = var1;
    }

    public final void setProgressListener(RdMediaPlayer.OnProgressListener var1) {
        RdMediaPlayer.this.Tempest = var1;
    }

    public final void setInfoListener(RdMediaPlayer.OnInfoListener var1) {
        RdMediaPlayer.this.i = var1;
    }

    public int getVideoWidth() {
        return RdMediaPlayer.this.thiss;
    }

    public int getVideoHeight() {
        return RdMediaPlayer.this.be;
    }

    private static void postEventFromNative(Object var0, int var1, int var2, int var3, Object var4) {
        RdMediaPlayer var5 = (RdMediaPlayer)((WeakReference)var0).get();
        if (var5 != null) {
            if (var5.darkness != null) {
                Message var6 = var5.darkness.obtainMessage(var1, var2, var3, var4);
                var5.darkness.sendMessage(var6);
            }

        }
    }

    protected void finalize() {
        if (RdMediaPlayer.this.m_nNativeContext != 0L) {
            RdMediaPlayer.this.native_finalize();
        }

    }

    public final void setMixVideoTarget(RectF var1) {
        RdMediaPlayer.this.setMixVideoTarget(var1, false);
    }

    public final void setMixVideoTarget(RectF var1, boolean var2) {
        if (RdMediaPlayer.this.yet) {
            if (null != var1 && var1.width() > 0.0F && var1.height() > 0.0F) {
                RdMediaPlayer.this.native_setVideoMixTarget(true, var1.left, var1.top, var1.width(), var1.height(), var2);
                iff.would().This(RdMediaPlayer.this);
            } else {
                RdMediaPlayer.this.native_setVideoMixTarget(false, 0.0F, 0.0F, 0.0F, 0.0F, false);
                iff.would().thing(RdMediaPlayer.this);
            }
        } else {
            Log.e("RdMediaPlayer", "unprepared, state is " + RdMediaPlayer.this.yet);
        }

    }

    public final void setMixVideoTargetOff(float var1) {
        if (RdMediaPlayer.this.yet) {
            RdMediaPlayer.this.native_setVideoMixTargetOff(var1);
        } else {
            Log.e("RdMediaPlayer", "setMixVideoTargetOff, state is " + RdMediaPlayer.this.yet);
        }

    }

    private void This(String var1) {
        if (iff.would().This()) {
            Log.d("RdMediaPlayer", var1);
        }

    }

    private static final native void native_init();

    private final native void native_setup(Object var1, boolean var2);

    private final native void native_finalize();

    private native void native_release();

    private native void native_setVideoSurface(Surface var1);

    private native void native_setDataSource(String var1);

    private native void native_setTimeRange(int var1, int var2);

    private native void native_setAutoRepeat(boolean var1);

    public void setAudioMixIndex(int var1) {
        RdMediaPlayer.this.native_setAudioMixIndex(var1);
    }

    private native void native_setAudioMixIndex(int var1);

    private native void native_setVideoMixTarget(boolean var1, float var2, float var3, float var4, float var5, boolean var6);

    private native void native_setVideoMixTargetOff(float var1);

    private native void native_prepareAsync();

    private native void native_mute(boolean var1);

    private native void native_start();

    private native void native_pause();

    private native void native_stop();

    private native void native_seekTo(int var1);

    private native boolean native_isPlaying();

    private native int native_getCurrentPosition();

    private native int native_getDuration();

    private native void native_reset();

    private native void native_setRateRange(long var1, long var3, float var5);

    private static synchronized native boolean native_getSnapshot(long var0, Bitmap var2, boolean var3);

    private native void native_enableDropFrame(boolean var1);

    @SuppressLint({"HandlerLeak"})
    private class EventHandler extends Handler {
        private RdMediaPlayer thing;

        public EventHandler(RdMediaPlayer var2, Looper var3) {
            super(var3);
            this.thing = var2;
        }

        public void handleMessage(Message var1) {
            if (this.thing.m_nNativeContext == 0L) {
                Log.w("RdMediaPlayer", "mediaplayer went away with unhandled events");
            } else {
                switch(var1.what) {
                    case 0:
                        break;
                    case 1:
                        RdMediaPlayer.this.thiss = var1.arg1;
                        RdMediaPlayer.this.be = var1.arg2;
                        RdMediaPlayer.this.yet = true;
                        RdMediaPlayer.this.setAudioMixIndex(RdMediaPlayer.madness);
                        RdMediaPlayer.madness++;
                        if (RdMediaPlayer.this.mine != null) {
                            RdMediaPlayer.this.mine.onPrepared(this.thing);
                            iff.would().This(RdMediaPlayer.this);
                        }
                        break;
                    case 2:
                        if (RdMediaPlayer.this.From != null) {
                            RdMediaPlayer.this.From.onCompletion(this.thing);
                        }

                        if (null != RdMediaPlayer.this.darkness) {
                            this.removeCallbacks(RdMediaPlayer.this.V);
                        }
                        break;
                    case 5:
                        RdMediaPlayer.this.thiss = var1.arg1;
                        RdMediaPlayer.this.be = var1.arg2;
                        if (RdMediaPlayer.this.Though != null) {
                            RdMediaPlayer.this.Though.onVideoSizeChanged(this.thing, RdMediaPlayer.this.thiss, RdMediaPlayer.this.be);
                        }
                        break;
                    case 100:
                        Log.e("RdMediaPlayer", RdMediaPlayer.this.m_nNativeContext + "->Error (" + var1.arg1 + "," + var1.arg2 + ")");
                        RdMediaPlayer.this.yet = false;
                        boolean var2 = false;
                        if (RdMediaPlayer.this.The != null) {
                            RdMediaPlayer.this.The.onError(this.thing, var1.arg1, var1.arg2);
                        }

                        if (null != RdMediaPlayer.this.darkness) {
                            this.removeCallbacks(RdMediaPlayer.this.V);
                        }
                        break;
                    case 200:
                        if (var1.arg1 != 700) {
                            Log.i("RdMediaPlayer", "Info (" + var1.arg1 + "," + var1.arg2 + ")");
                        }

                        if (RdMediaPlayer.this.i != null) {
                            RdMediaPlayer.this.i.onInfo(this.thing, var1.arg1, var1.arg2);
                        }
                        break;
                    default:
                        Log.e("RdMediaPlayer", "Unknown message type " + var1.what);
                }

            }
        }
    }

    private interface OnVideoSizeChangedListener {
        void onVideoSizeChanged(RdMediaPlayer var1, int var2, int var3);
    }

    public interface OnProgressListener {
        void onProgress(int var1);
    }

    public interface OnInfoListener {
        boolean onInfo(RdMediaPlayer var1, int var2, int var3);
    }

    public interface OnErrorListener {
        boolean onError(RdMediaPlayer var1, int var2, int var3);
    }

    private interface OnBufferingUpdateListener {
        void onBufferingUpdate(RdMediaPlayer var1, int var2);
    }

    public interface OnCompletionListener {
        void onCompletion(RdMediaPlayer var1);
    }

    public interface OnPreparedListener {
        void onPrepared(RdMediaPlayer var1);
    }
}

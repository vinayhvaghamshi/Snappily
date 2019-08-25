package com.rd.vecore;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.FrameLayout.LayoutParams;
import com.rd.lib.ui.PreviewFrameLayout;
import com.rd.lib.utils.CoreUtils;
import com.rd.vecore.VirtualVideo.OnInfoListener;
import com.rd.vecore.exception.InvalidStateException;
import com.rd.vecore.models.AspectRatioFitMode;
import com.rd.vecore.models.VisualCustomFilter;
import com.rd.vecore.models.caption.CaptionObject;
//import com.rd.vecore.utils.//Log;
import com.rd.xpk.editor.EnhancePlaybackView;
import com.rd.xpk.editor.EnhanceVideoEditor;
import com.rd.xpk.editor.EnhancePlaybackView.doo;
import com.rd.xpk.editor.EnhanceVideoEditor.forr;
import com.rd.xpk.editor.modal.AudioObject;
import com.rd.xpk.editor.modal.M;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

public final class VirtualVideoView extends FrameLayout {
    private final EnhancePlaybackView This;
    private VirtualVideo thing;
    private float of = 0.0F;
    private PreviewFrameLayout darkness;
    private FrameLayout I;
    public static final int SEEK_OPTION_CLOSEST_SYNC = 0;
    public static final int SEEK_OPTION_CLOSEST = 1;
    /** @deprecated */
    @Deprecated
    public static int INFO_WHAT_PLAYBACK_PREPARING = 2;
    /** @deprecated */
    @Deprecated
    public static int MEDIA_INFO_GET_VIDEO_HIGHTLIGHTS = 201;
    private VirtualVideoView.VideoViewListener acknowledge;
    private int mine = 0;
    private List<M> From = new ArrayList();
    private VirtualVideo The = null;
    private String Tempest = "VirtualVideoView1";

    public VirtualVideoView(Context var1, AttributeSet var2) {
        super(var1, var2);
        this.This = new EnhancePlaybackView(var1, var2);
        this.addView(this.This, new LayoutParams(-1, -1));
        this.darkness = new PreviewFrameLayout(var1, (AttributeSet)null);
        this.I = new FrameLayout(var1);
        LayoutParams var3 = new LayoutParams(-1, -2);
        var3.gravity = 17;
        LayoutParams var4 = new LayoutParams(-1, -1);
        this.darkness.addView(this.I, var4);
        this.addView(this.darkness, var3);
    }

    public FrameLayout getWordLayout() {
        return this.I;
    }

    private void This(float var1) {
        int var2 = this.I.getChildCount();

        for(int var3 = 0; var3 < var2; ++var3) {
            View var4 = this.I.getChildAt(var3);
            if (null != var4) {
                Object var5 = var4.getTag();
                if (null != var5) {
                    CaptionObject var6 = (CaptionObject)var5;
                    if (null != var6 && (var6.getTimelineStart() > var1 || var1 > var6.getTimelineEnd())) {
                        var6.quitEditCaptionMode(false);
                    }
                } else {
                    this.I.removeView(var4);
                }
            }
        }

    }

    public void setZOrderOnTop(boolean var1) {
        this.This.setZOrderOnTop(var1);
    }

    public void setZOrderMediaOverlay(boolean var1) {
        this.This.setZOrderMediaOverlay(var1);
    }

    public void setZOrder(boolean var1, boolean var2) {
        this.setZOrderOnTop(var1);
        this.setZOrderMediaOverlay(var2);
    }

    void This(int var1, float var2, boolean var3) {
        if (this.mine <= 0) {
            this.This.setMaximumWH(var1);
        }

        this.This.setFixedAspectRatio(var2);
        this.This.setCalcSquare(var3);
    }

    public void refresh() {
        this.This.refresh();
    }

    public VirtualVideo getVirtualVideo() {
        if (null == this.thing) {
            this.thing = new VirtualVideo();
        }

        return this.thing;
    }

    void This(VirtualVideo var1) {
        this.The = var1;
    }

    public void build() throws InvalidStateException {
        this.This.reset();
        this.getVirtualVideo().build(this);
    }

    protected EnhancePlaybackView This() {
        return this.This;
    }

    protected void This(M var1) {
        this.From.add(var1);
    }

    protected void thing() {
        synchronized(this.This) {
            Iterator var2 = this.From.iterator();

            while(var2.hasNext()) {
                M var3 = (M)var2.next();
                this.This.addDataSource(var3);
            }

        }
    }

    protected boolean This(M var1, M var2) {
        return this.This.updatePreparedSource(var1, var2, true);
    }

    protected boolean This(M var1, M var2, boolean var3) {
        return this.This.updatePreparedSource(var1, var2, var3);
    }

    protected void This(AudioObject var1, boolean var2) {
        this.This.addAudioSource(var1, var2);
    }

    public void setAspectRatioFitMode(AspectRatioFitMode var1) {
        //Log.i(this.Tempest, "AspectRatioFitMode :" + (null != var1 ? var1 : "null"));
        if (var1 == AspectRatioFitMode.IGNORE_ASPECTRATIO) {
            this.This.setLayoutMode(0);
        } else if (var1 == AspectRatioFitMode.KEEP_ASPECTRATIO) {
            this.This.setLayoutMode(1);
        } else if (var1 == AspectRatioFitMode.KEEP_ASPECTRATIO_EXPANDING) {
            this.This.setLayoutMode(2);
        }

    }

    public void setPreviewAspectRatio(float var1) {
        this.setPreviewAspectRatio(0, var1);
    }

    public void setPreviewAspectRatio(int var1, float var2) {
        this.mine = var1;
        this.This.setFixedAspectRatio(var2);
        if (this.mine > 0) {
            this.This.setMaximumWH(var1);
        }

        this.of = var2;
    }

    public int getPreviewMaxWH() {
        return this.mine > 0 ? this.mine : CoreUtils.getMetrics().widthPixels;
    }

    public float getPreviewAspectRatio() {
        return this.of;
    }

    public void setPreviewFrameRate(int var1) {
        this.This.setPreviewFrameRate(Math.min(30, Math.max(0, var1)));
    }

    boolean This(int var1, int var2, String var3) {
        if (null != this.acknowledge) {
            return var1 != -2 && var1 != -4 && var1 != -9 && var1 != -7 && var1 != -10 && var1 != -11 ? this.acknowledge.onPlayerError(-101, var1, var3) : this.acknowledge.onPlayerError(var1, var2, var3);
        } else {
            return false;
        }
    }

    public void setOnPlaybackListener(VirtualVideoView.VideoViewListener var1) {
        if (var1 == null) {
            this.This.setOnPlaybackListener((doo)null);
        } else {
            this.acknowledge = var1;
            this.This.setOnPlaybackListener(new doo() {
                public void onPlayerPrepared(EnhancePlaybackView var1) {
                    if (null != VirtualVideoView.this.darkness) {
                        VirtualVideoView.this.darkness.setAspectRatio((double)VirtualVideoView.this.This.getVideoWidth() / ((double)VirtualVideoView.this.This.getVideoHeight() + 0.0D));
                    }

                    if (null != VirtualVideoView.this.acknowledge) {
                        VirtualVideoView.this.acknowledge.onPlayerPrepared();
                    }

                }

                public boolean onPlayerError(EnhancePlaybackView var1, int var2, int var3) {
                    return VirtualVideoView.this.This(var2, var3, (String)null);
                }

                public void onPlayerCompletion(EnhancePlaybackView var1) {
                    if (null != VirtualVideoView.this.The) {
                        VirtualVideoView.this.The.This();
                    }

                    if (null != VirtualVideoView.this.acknowledge) {
                        VirtualVideoView.this.acknowledge.onPlayerCompletion();
                    }

                }

                public void onGetCurrentPosition(EnhancePlaybackView var1, int var2) {
                    if (null != VirtualVideoView.this.acknowledge) {
                        float var3 = (float)var2 / 1000.0F;
                        VirtualVideoView.this.acknowledge.onGetCurrentPosition(var3);
                        VirtualVideoView.this.This(var3);
                    }

                }
            });
        }

    }

    public void setOnInfoListener(final OnInfoListener var1) {
        if (var1 == null) {
            this.This.setOnInfoListener((forr)null);
        } else {
            this.This.setOnInfoListener(new forr() {
                public boolean onInfo(EnhanceVideoEditor var1x, int var2, int var3, Object var4) {
                    return var1.onInfo(var2, var3, var4);
                }
            });
        }

    }

    public void setClearFirst(boolean var1) {
        //Log.i(this.Tempest, "setClearFirst :" + var1);
        this.This.setClearFirst(var1);
    }

    public void setAutoRepeat(boolean var1) {
        //Log.i(this.Tempest, "setAutoRepeat :" + var1);
        this.This.setAutoRepeat(var1);
    }

    /** @deprecated */
    @Deprecated
    public void setFilterType(int var1) {
    }

    public void setSWDecoderSize(int var1) {
        this.This.setSWDecoderSize(var1);
    }

    public boolean setAudioNsLevel(int var1) {
        if (this.thing != null) {
            this.thing.setAudioNsLevel(var1);
        }

        return this.This.setAudioNsLevel(var1);
    }

    public int getAudioNsLevel() {
        return this.This.getAudioNsLevel();
    }

    public void start() {
        //Log.i(this.Tempest, "start ");
        this.This.start();
    }

    public void pause() {
        //Log.i(this.Tempest, "pause");
        this.This.pause();
    }

    public void stop() {
        //Log.i(this.Tempest, "stop");
        this.This.stop();
    }

    public int getVideoWidth() {
        return this.This.getVideoWidth();
    }

    public int getVideoHeight() {
        return this.This.getVideoHeight();
    }

    public float getDuration() {
        return (float)this.This.getDuration() / 1000.0F;
    }

    public float getCurrentPosition() {
        return (float)this.This.getCurrentPosition() / 1000.0F;
    }

    public void seekTo(float var1) {
        this.seekTo(var1, 0);
    }

    public void seekTo(float var1, int var2) {
        //Log.d(this.Tempest, String.format(Locale.getDefault(), "seekTo:%.4f", var1));
        this.This(var1);
        if (var1 >= 0.0F) {
            var2 = Math.max(0, Math.min(1, var2));
            this.This.seekTo((int)(var1 * 1000.0F), var2);
            if (null != this.The) {
                this.The.This();
            }
        }

    }

    public boolean isPlaying() {
        return this.This.isPlaying();
    }

    public void cleanUp() {
        //Log.i(this.Tempest, "cleanUp ");
        if (null != this.thing) {
            this.getVirtualVideo().release();
        }

        this.From.clear();
        this.This.cleanUp();
        this.acknowledge = null;
        this.The = null;
    }

    public void reset() {
        this.The = null;
        this.This.reset();
        this.From.clear();
        if (this.getVirtualVideo() != null) {
            this.getVirtualVideo().reset();
        }

    }

    public void setBackgroundColor(int var1) {
        this.This.setBackgroundColor(var1);
    }

    public int registerCustomFilter(VisualCustomFilter var1) {
        return this.This.registerCustomFilter(var1.getFilterInternl());
    }

    public abstract static class VideoViewListener {
        public VideoViewListener() {
        }

        public abstract void onPlayerPrepared();

        public boolean onPlayerError(int var1, int var2) {
            return false;
        }

        public boolean onPlayerError(int var1, int var2, String var3) {
            return this.onPlayerError(var1, var2);
        }

        public abstract void onPlayerCompletion();

        public abstract void onGetCurrentPosition(float var1);
    }
}

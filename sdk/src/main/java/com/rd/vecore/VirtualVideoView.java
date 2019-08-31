package com.rd.vecore;

import com.rd.vecore.models.VisualCustomFilter;
import java.util.Locale;
import com.rd.xpk.editor.EnhanceVideoEditor;
import com.rd.lib.utils.CoreUtils;
import com.rd.vecore.utils.Log;
import com.rd.vecore.models.AspectRatioFitMode;
import com.rd.xpk.editor.modal.AudioObject;
import java.util.Iterator;
import com.rd.vecore.exception.InvalidStateException;
import com.rd.vecore.models.caption.CaptionObject;
import android.view.ViewGroup;
import android.view.View;
import java.util.ArrayList;
import android.util.AttributeSet;
import android.content.Context;
import com.rd.xpk.editor.modal.M;
import java.util.List;
import com.rd.lib.ui.PreviewFrameLayout;
import com.rd.xpk.editor.EnhancePlaybackView;
import android.widget.FrameLayout;

public final class VirtualVideoView extends FrameLayout
{
    private final EnhancePlaybackView This;
    private VirtualVideo thing;
    private float of;
    private PreviewFrameLayout darkness;
    private FrameLayout I;
    public static final int SEEK_OPTION_CLOSEST_SYNC = 0;
    public static final int SEEK_OPTION_CLOSEST = 1;
    @Deprecated
    public static int INFO_WHAT_PLAYBACK_PREPARING;
    @Deprecated
    public static int MEDIA_INFO_GET_VIDEO_HIGHTLIGHTS;
    private VideoViewListener acknowledge;
    private int mine;
    private List<M> From;
    private VirtualVideo The;
    private String Tempest;

    public VirtualVideoView(final Context context, final AttributeSet set) {
        super(context, set);
        this.of = 0.0f;
        this.mine = 0;
        this.From = new ArrayList<M>();
        this.The = null;
        this.Tempest = "VirtualVideoView";
        this.addView((View)(this.This = new EnhancePlaybackView(context, set)), (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        this.darkness = new PreviewFrameLayout(context, null);
        this.I = new FrameLayout(context);
        final FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 17;
        this.darkness.addView((View)this.I, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        this.addView((View)this.darkness, (ViewGroup.LayoutParams)layoutParams);
    }

    public FrameLayout getWordLayout() {
        return this.I;
    }

    private void This(final float n) {
        for (int childCount = this.I.getChildCount(), i = 0; i < childCount; ++i) {
            final View child = this.I.getChildAt(i);
            if (null != child) {
                final Object tag = child.getTag();
                if (null != tag) {
                    final CaptionObject captionObject = (CaptionObject)tag;
                    if (null != captionObject) {
                        if (captionObject.getTimelineStart() > n || n > captionObject.getTimelineEnd()) {
                            captionObject.quitEditCaptionMode(false);
                        }
                    }
                }
                else {
                    this.I.removeView(child);
                }
            }
        }
    }

    public void setZOrderOnTop(final boolean zOrderOnTop) {
        this.This.setZOrderOnTop(zOrderOnTop);
    }

    public void setZOrderMediaOverlay(final boolean zOrderMediaOverlay) {
        this.This.setZOrderMediaOverlay(zOrderMediaOverlay);
    }

    public void setZOrder(final boolean zOrderOnTop, final boolean zOrderMediaOverlay) {
        this.setZOrderOnTop(zOrderOnTop);
        this.setZOrderMediaOverlay(zOrderMediaOverlay);
    }

    void This(final int maximumWH, final float fixedAspectRatio, final boolean calcSquare) {
        if (this.mine <= 0) {
            this.This.setMaximumWH(maximumWH);
        }
        this.This.setFixedAspectRatio(fixedAspectRatio);
        this.This.setCalcSquare(calcSquare);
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

    void This(final VirtualVideo the) {
        this.The = the;
    }

    public void build() throws InvalidStateException {
        this.This.reset();
        this.getVirtualVideo().build(this);
    }

    protected EnhancePlaybackView This() {
        return this.This;
    }

    protected void This(final M m) {
        this.From.add(m);
    }

    protected void thing() {
        synchronized (this.This) {
            final Iterator<M> iterator = this.From.iterator();
            while (iterator.hasNext()) {
                this.This.addDataSource(iterator.next());
            }
        }
    }

    protected boolean This(final M m, final M i) {
        return this.This.updatePreparedSource(m, i, true);
    }

    protected boolean This(final M m, final M i, final boolean b) {
        return this.This.updatePreparedSource(m, i, b);
    }

    protected void This(final AudioObject audioObject, final boolean b) {
        this.This.addAudioSource(audioObject, b);
    }

    public void setAspectRatioFitMode(final AspectRatioFitMode aspectRatioFitMode) {
        Log.i(this.Tempest, "AspectRatioFitMode :" + ((null != aspectRatioFitMode) ? aspectRatioFitMode : "null"));
        if (aspectRatioFitMode == AspectRatioFitMode.IGNORE_ASPECTRATIO) {
            this.This.setLayoutMode(0);
        }
        else if (aspectRatioFitMode == AspectRatioFitMode.KEEP_ASPECTRATIO) {
            this.This.setLayoutMode(1);
        }
        else if (aspectRatioFitMode == AspectRatioFitMode.KEEP_ASPECTRATIO_EXPANDING) {
            this.This.setLayoutMode(2);
        }
    }

    public void setPreviewAspectRatio(final float n) {
        this.setPreviewAspectRatio(0, n);
    }

    public void setPreviewAspectRatio(final int n, final float n2) {
        this.mine = n;
        this.This.setFixedAspectRatio(n2);
        if (this.mine > 0) {
            this.This.setMaximumWH(n);
        }
        this.of = n2;
    }

    public int getPreviewMaxWH() {
        if (this.mine > 0) {
            return this.mine;
        }
        return CoreUtils.getMetrics().widthPixels;
    }

    public float getPreviewAspectRatio() {
        return this.of;
    }

    public void setPreviewFrameRate(final int b) {
        this.This.setPreviewFrameRate(Math.min(30, Math.max(0, b)));
    }

    boolean This(final int n, final int n2, final String s) {
        if (null == this.acknowledge) {
            return false;
        }
        if (n == -2 || n == -4 || n == -9 || n == -7 || n == -10 || n == -11) {
            return this.acknowledge.onPlayerError(n, n2, s);
        }
        return this.acknowledge.onPlayerError(-101, n, s);
    }

    public void setOnPlaybackListener(final VideoViewListener acknowledge) {
        if (acknowledge == null) {
            this.This.setOnPlaybackListener(null);
        }
        else {
            this.acknowledge = acknowledge;
            this.This.setOnPlaybackListener(new EnhancePlaybackView.doo() {
                @Override
                public void onPlayerPrepared(final EnhancePlaybackView enhancePlaybackView) {
                    if (null != VirtualVideoView.this.darkness) {
                        VirtualVideoView.this.darkness.setAspectRatio(VirtualVideoView.this.This.getVideoWidth() / (VirtualVideoView.this.This.getVideoHeight() + 0.0));
                    }
                    if (null != VirtualVideoView.this.acknowledge) {
                        VirtualVideoView.this.acknowledge.onPlayerPrepared();
                    }
                }

                @Override
                public boolean onPlayerError(final EnhancePlaybackView enhancePlaybackView, final int n, final int n2) {
                    return VirtualVideoView.this.This(n, n2, null);
                }

                @Override
                public void onPlayerCompletion(final EnhancePlaybackView enhancePlaybackView) {
                    if (null != VirtualVideoView.this.The) {
                        VirtualVideoView.this.The.This();
                    }
                    if (null != VirtualVideoView.this.acknowledge) {
                        VirtualVideoView.this.acknowledge.onPlayerCompletion();
                    }
                }

                @Override
                public void onGetCurrentPosition(final EnhancePlaybackView enhancePlaybackView, final int n) {
                    if (null != VirtualVideoView.this.acknowledge) {
                        final float n2 = n / 1000.0f;
                        VirtualVideoView.this.acknowledge.onGetCurrentPosition(n2);
                        VirtualVideoView.this.This(n2);
                    }
                }
            });
        }
    }

    public void setOnInfoListener(final VirtualVideo.OnInfoListener onInfoListener) {
        if (onInfoListener == null) {
            this.This.setOnInfoListener(null);
        }
        else {
            this.This.setOnInfoListener(new EnhanceVideoEditor.forr() {
                @Override
                public boolean onInfo(final EnhanceVideoEditor enhanceVideoEditor, final int n, final int n2, final Object o) {
                    return onInfoListener.onInfo(n, n2, o);
                }
            });
        }
    }

    public void setClearFirst(final boolean b) {
        Log.i(this.Tempest, "setClearFirst :" + b);
        this.This.setClearFirst(b);
    }

    public void setAutoRepeat(final boolean b) {
        Log.i(this.Tempest, "setAutoRepeat :" + b);
        this.This.setAutoRepeat(b);
    }

    @Deprecated
    public void setFilterType(final int n) {
    }

    public void setSWDecoderSize(final int swDecoderSize) {
        this.This.setSWDecoderSize(swDecoderSize);
    }

    public boolean setAudioNsLevel(final int n) {
        if (this.thing != null) {
            this.thing.setAudioNsLevel(n);
        }
        return this.This.setAudioNsLevel(n);
    }

    public int getAudioNsLevel() {
        return this.This.getAudioNsLevel();
    }

    public void start() {
        Log.i(this.Tempest, "start ");
        this.This.start();
    }

    public void pause() {
        Log.i(this.Tempest, "pause");
        this.This.pause();
    }

    public void stop() {
        Log.i(this.Tempest, "stop");
        this.This.stop();
    }

    public int getVideoWidth() {
        return this.This.getVideoWidth();
    }

    public int getVideoHeight() {
        return this.This.getVideoHeight();
    }

    public float getDuration() {
        return this.This.getDuration() / 1000.0f;
    }

    public float getCurrentPosition() {
        return this.This.getCurrentPosition() / 1000.0f;
    }

    public void seekTo(final float n) {
        this.seekTo(n, 0);
    }

    public void seekTo(final float f, int max) {
        Log.d(this.Tempest, String.format(Locale.getDefault(), "seekTo:%.4f", f));
        this.This(f);
        if (f >= 0.0f) {
            max = Math.max(0, Math.min(1, max));
            this.This.seekTo((int)(f * 1000.0f), max);
            if (null != this.The) {
                this.The.This();
            }
        }
    }

    public boolean isPlaying() {
        return this.This.isPlaying();
    }

    public void cleanUp() {
        Log.i(this.Tempest, "cleanUp ");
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

    public void setBackgroundColor(final int backgroundColor) {
        this.This.setBackgroundColor(backgroundColor);
    }

    public int registerCustomFilter(final VisualCustomFilter visualCustomFilter) {
        return this.This.registerCustomFilter(visualCustomFilter.getFilterInternl());
    }

    static {
        VirtualVideoView.INFO_WHAT_PLAYBACK_PREPARING = 2;
        VirtualVideoView.MEDIA_INFO_GET_VIDEO_HIGHTLIGHTS = 201;
    }

    public abstract static class VideoViewListener
    {
        public abstract void onPlayerPrepared();

        public boolean onPlayerError(final int n, final int n2) {
            return false;
        }

        public boolean onPlayerError(final int n, final int n2, final String s) {
            return this.onPlayerError(n, n2);
        }

        public abstract void onPlayerCompletion();

        public abstract void onGetCurrentPosition(final float p0);
    }
}

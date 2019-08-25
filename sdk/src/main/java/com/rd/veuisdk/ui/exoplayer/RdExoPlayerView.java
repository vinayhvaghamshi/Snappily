//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.rd.veuisdk.ui.exoplayer;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.FrameLayout;
import com.google.android.exoplayer2.DefaultLoadControl;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.ExoPlayerFactory;
import com.google.android.exoplayer2.SimpleExoPlayer;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.SimpleExoPlayer.VideoListener;
import com.google.android.exoplayer2.extractor.DefaultExtractorsFactory;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.Metadata.Entry;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.source.ExtractorMediaSource;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.ExtractorMediaSource.EventListener;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection.Factory;
import com.google.android.exoplayer2.upstream.DefaultBandwidthMeter;
import com.google.android.exoplayer2.upstream.DefaultDataSourceFactory;
import com.google.android.exoplayer2.util.Util;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;

@TargetApi(16)
public class RdExoPlayerView extends FrameLayout {
    private  AspectRatioFrameLayout This;
    private  View thing;
    private  RdPlaybackControlView of;
    private  RdExoPlayerView.doo darkness;
    private SimpleExoPlayer I;
    private boolean acknowledge;
    private boolean mine;
    private Bitmap From;
    private int The;
    private long Tempest;
    private int V;
    private String i;
    private boolean Though;
    private boolean thiss;
    private MediaSource be;

    public RdExoPlayerView(Context var1) {
        this(var1, (AttributeSet)null);
    }

    public RdExoPlayerView(Context var1, AttributeSet var2) {
        this(var1, var2, 0);
    }

    public RdExoPlayerView(Context var1, AttributeSet var2, int var3) {
        super(var1, var2, var3);
        RdExoPlayerView.this.Tempest = 0L;
        RdExoPlayerView.this.V = -1;
        RdExoPlayerView.this.i = "RdExoPlayerView";
        RdExoPlayerView.this.Though = true;
        RdExoPlayerView.this.thiss = false;
        int var4 = layout.rd_exo_simple_player_view;
        boolean var5 = true;
        byte var6 = 1;
        byte var7 = 0;
        short var8 = 1000;
        LayoutInflater.from(var1).inflate(var4, RdExoPlayerView.this);
        RdExoPlayerView.this.darkness = new RdExoPlayerView.doo();
        RdExoPlayerView.this.setDescendantFocusability(262144);
        RdExoPlayerView.this.This = (AspectRatioFrameLayout)RdExoPlayerView.this.findViewById(id.rd_exo_content_frame);
        if (RdExoPlayerView.this.This != null) {
            This(RdExoPlayerView.this.This, var7);
        }

        if (RdExoPlayerView.this.This != null && var6 != 0) {
            LayoutParams var9 = new LayoutParams(-1, -1);
            RdExoPlayerView.this.thing = (View)(var6 == 2 ? new TextureView(var1) : new SurfaceView(var1));
            RdExoPlayerView.this.thing.setLayoutParams(var9);
            RdExoPlayerView.this.This.addView(RdExoPlayerView.this.thing, 0);
        } else {
            RdExoPlayerView.this.thing = null;
        }

        RdExoPlayerView.this.of = new RdPlaybackControlView(var1, var2);
        RdExoPlayerView.this.addView(RdExoPlayerView.this.of);
        RdExoPlayerView.this.The = RdExoPlayerView.this.of != null ? var8 : 0;
        RdExoPlayerView.this.acknowledge = var5 && RdExoPlayerView.this.of != null;
        RdExoPlayerView.this.This();
    }

    private void This(SimpleExoPlayer var1) {
        if (RdExoPlayerView.this.I != var1) {
            if (RdExoPlayerView.this.I != null) {
                RdExoPlayerView.this.I.setVideoListener((VideoListener)null);
                RdExoPlayerView.this.I.removeListener(RdExoPlayerView.this.darkness);
                RdExoPlayerView.this.I.setVideoSurface((Surface)null);
            }

            RdExoPlayerView.this.I = var1;
            if (RdExoPlayerView.this.acknowledge) {
                RdExoPlayerView.this.of.This(var1);
            }

            if (var1 != null) {
                if (RdExoPlayerView.this.thing instanceof TextureView) {
                    var1.setVideoTextureView((TextureView)RdExoPlayerView.this.thing);
                } else if (RdExoPlayerView.this.thing instanceof SurfaceView) {
                    var1.setVideoSurfaceView((SurfaceView)RdExoPlayerView.this.thing);
                }

                var1.setVideoListener(RdExoPlayerView.this.darkness);
                var1.addListener(RdExoPlayerView.this.darkness);
                RdExoPlayerView.this.This(false);
                RdExoPlayerView.this.From();
            } else {
                RdExoPlayerView.this.This();
                RdExoPlayerView.this.The();
            }

        }
    }

    public void This() {
        if (RdExoPlayerView.this.of != null) {
            RdExoPlayerView.this.of.of();
        }

    }

    public boolean onTouchEvent(MotionEvent var1) {
        if (RdExoPlayerView.this.acknowledge && RdExoPlayerView.this.I != null && var1.getActionMasked() == 0) {
            if (RdExoPlayerView.this.of.darkness()) {
                RdExoPlayerView.this.of.of();
            } else {
                RdExoPlayerView.this.This(true);
            }

            return true;
        } else {
            return false;
        }
    }

    public boolean onTrackballEvent(MotionEvent var1) {
        if (RdExoPlayerView.this.acknowledge && RdExoPlayerView.this.I != null) {
            RdExoPlayerView.this.This(true);
            return true;
        } else {
            return false;
        }
    }

    private void This(boolean var1) {
        if (RdExoPlayerView.this.acknowledge && RdExoPlayerView.this.I != null) {
            int var2 = RdExoPlayerView.this.I.getPlaybackState();
            boolean var3 = var2 == 1 || var2 == 4 || !RdExoPlayerView.this.I.getPlayWhenReady();
            boolean var4 = RdExoPlayerView.this.of.darkness() && RdExoPlayerView.this.of.This() <= 0;
            RdExoPlayerView.this.of.This(var3 ? 0 : RdExoPlayerView.this.The);
            if (var1 || var3 || var4) {
                RdExoPlayerView.this.of.thing();
            }

        }
    }

    private void From() {
        if (RdExoPlayerView.this.I != null) {
            TrackSelectionArray var1 = RdExoPlayerView.this.I.getCurrentTrackSelections();

            int var2;
            for(var2 = 0; var2 < var1.length; ++var2) {
                if (RdExoPlayerView.this.I.getRendererType(var2) == 2 && var1.get(var2) != null) {
                    RdExoPlayerView.this.The();
                    return;
                }
            }

            if (RdExoPlayerView.this.mine) {
                for(var2 = 0; var2 < var1.length; ++var2) {
                    TrackSelection var3 = var1.get(var2);
                    if (var3 != null) {
                        for(int var4 = 0; var4 < var3.length(); ++var4) {
                            Metadata var5 = var3.getFormat(var4).metadata;
                            if (var5 != null && RdExoPlayerView.this.This(var5)) {
                                return;
                            }
                        }
                    }
                }

                if (RdExoPlayerView.this.This(RdExoPlayerView.this.From)) {
                    return;
                }
            }

            RdExoPlayerView.this.The();
        }
    }

    private boolean This(Metadata var1) {
        for(int var2 = 0; var2 < var1.length(); ++var2) {
            Entry var3 = var1.get(var2);
            if (var3 instanceof ApicFrame) {
                byte[] var4 = ((ApicFrame)var3).pictureData;
                Bitmap var5 = BitmapFactory.decodeByteArray(var4, 0, var4.length);
                return RdExoPlayerView.this.This(var5);
            }
        }

        return false;
    }

    private boolean This(Bitmap var1) {
        if (var1 != null) {
            int var2 = var1.getWidth();
            int var3 = var1.getHeight();
            if (var2 > 0 && var3 > 0) {
                if (RdExoPlayerView.this.This != null) {
                    RdExoPlayerView.this.This.This((float)var2 / (float)var3);
                }

                return true;
            }
        }

        return false;
    }

    private void The() {
    }

    private static void This(AspectRatioFrameLayout var0, int var1) {
        var0.This(var1);
    }

    private void Tempest() {
        DefaultBandwidthMeter var1 = new DefaultBandwidthMeter();
        Factory var2 = new Factory(var1);
        DefaultTrackSelector var3 = new DefaultTrackSelector(var2);
        DefaultLoadControl var4 = new DefaultLoadControl();
        RdExoPlayerView.this.This(ExoPlayerFactory.newSimpleInstance(RdExoPlayerView.this.getContext(), var3, var4));
    }

    void thing() {
        if (RdExoPlayerView.this.I == null) {
            RdExoPlayerView.this.Tempest();
        }

        boolean var1 = RdExoPlayerView.this.V != -1;
        if (RdExoPlayerView.this.thiss) {
            RdExoPlayerView.this.I.setPlayWhenReady(false);
        } else {
            RdExoPlayerView.this.I.setPlayWhenReady(true);
        }

        if (var1) {
            RdExoPlayerView.this.I.seekTo(RdExoPlayerView.this.V, RdExoPlayerView.this.Tempest);
        }

        RdExoPlayerView.this.I.removeListener(RdExoPlayerView.this.darkness);
        RdExoPlayerView.this.I.addListener(RdExoPlayerView.this.darkness);
        RdExoPlayerView.this.I.prepare(RdExoPlayerView.this.be, !var1, false);
        RdExoPlayerView.this.Though = false;
    }

    public void of() {
        boolean var1 = null == RdExoPlayerView.this.I;
        if (var1) {
            RdExoPlayerView.this.V();
        }

    }

    public boolean darkness() {
        if (RdExoPlayerView.this.I == null) {
            return false;
        } else {
            int var1 = RdExoPlayerView.this.I.getPlaybackState();
            return var1 != 1 && var1 != 4 && RdExoPlayerView.this.I.getPlayWhenReady();
        }
    }

    private void V() {
        boolean var1 = RdExoPlayerView.this.Though || RdExoPlayerView.this.darkness();
        if (var1) {
            RdExoPlayerView.this.thing();
        }

    }

    private void i() {
        if (RdExoPlayerView.this.I != null) {
            RdExoPlayerView.this.V = RdExoPlayerView.this.I.getCurrentWindowIndex();
            RdExoPlayerView.this.Tempest = Math.max(0L, RdExoPlayerView.this.I.getCurrentPosition());
        }

    }

    public void I() {
        RdExoPlayerView.this.Though = true;
        if (RdExoPlayerView.this.I != null) {
            RdExoPlayerView.this.thiss = !RdExoPlayerView.this.I.getPlayWhenReady();
            RdExoPlayerView.this.acknowledge();
        }

    }

    public void acknowledge() {
        RdExoPlayerView.this.i();
        if (RdExoPlayerView.this.I != null) {
            RdExoPlayerView.this.I.removeListener(RdExoPlayerView.this.darkness);
            RdExoPlayerView.this.I.stop();
            RdExoPlayerView.this.I.release();
            RdExoPlayerView.this.I = null;
        }

    }

    public void This(String var1) {
        DefaultBandwidthMeter var2 = new DefaultBandwidthMeter();
        DefaultDataSourceFactory var3 = new DefaultDataSourceFactory(RdExoPlayerView.this.getContext(), Util.getUserAgent(RdExoPlayerView.this.getContext(), RdExoPlayerView.this.getContext().getPackageName()), var2);
        DefaultExtractorsFactory var4 = new DefaultExtractorsFactory();
        RdExoPlayerView.this.be = new ExtractorMediaSource(Uri.parse(var1), var3, var4, (Handler)null, (EventListener)null);
    }

    public void mine() {
        RdExoPlayerView.this.Though = true;
        RdExoPlayerView.this.thiss = false;
        RdExoPlayerView.this.V();
    }

    private final class doo implements com.google.android.exoplayer2.ExoPlayer.EventListener, VideoListener {
        private doo() {
        }

        public void onVideoSizeChanged(int var1, int var2, int var3, float var4) {
            if (RdExoPlayerView.this.This != null) {
                float var5 = var2 == 0 ? 1.0F : (float)var1 * var4 / (float)var2;
                RdExoPlayerView.this.This.This(var5);
            }

        }

        public void onRenderedFirstFrame() {
        }

        public void onTracksChanged(TrackGroupArray var1, TrackSelectionArray var2) {
            RdExoPlayerView.this.From();
        }

        public void onLoadingChanged(boolean var1) {
        }

        public void onPlayerStateChanged(boolean var1, int var2) {
            RdExoPlayerView.this.This(false);
        }

        public void onPlayerError(ExoPlaybackException var1) {
        }

        public void onPositionDiscontinuity() {
        }

        public void onTimelineChanged(Timeline var1, Object var2) {
        }
    }
}

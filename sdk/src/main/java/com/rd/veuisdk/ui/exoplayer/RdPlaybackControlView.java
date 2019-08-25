//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

package com.rd.veuisdk.ui.exoplayer;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.FrameLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.SeekBar.OnSeekBarChangeListener;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.ExoPlayer.EventListener;
import com.google.android.exoplayer2.Timeline.Window;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import java.util.Formatter;
import java.util.Locale;

public class RdPlaybackControlView extends FrameLayout {
    public static final RdPlaybackControlView.iff This = new RdPlaybackControlView.iff() {
        public boolean This(ExoPlayer var1, int var2, long var3) {
            var1.seekTo(var2, var3);
            return true;
        }
    };
    private  RdPlaybackControlView.doo thing;
    private  View of;
    private  View darkness;
    private  TextView I;
    private  TextView acknowledge;
    private  SeekBar mine;
    private  StringBuilder From;
    private  Formatter The;
    private  Window Tempest;
    private ExoPlayer V;
    private RdPlaybackControlView.iff i;
    private RdPlaybackControlView.forr Though;
    private boolean thiss;
    private boolean be;
    private int madness;
    private int yet;
    private int there;
    private long is;
    private  Runnable method;
    private  Runnable in;

    public RdPlaybackControlView(Context var1, AttributeSet var2) {
        this(var1, var2, 0);
    }

    public RdPlaybackControlView(Context var1, AttributeSet var2, int var3) {
        super(var1, var2, var3);
        RdPlaybackControlView.this.method = new Runnable() {
            public void run() {
                RdPlaybackControlView.this.Tempest();
            }
        };
        RdPlaybackControlView.this.in = new Runnable() {
            public void run() {
                RdPlaybackControlView.this.of();
            }
        };
        int var4 = layout.rd_exo_simple_playback_control_layout;
        RdPlaybackControlView.this.madness = 5000;
        RdPlaybackControlView.this.yet = 15000;
        RdPlaybackControlView.this.there = 1000;
        RdPlaybackControlView.this.Tempest = new Window();
        RdPlaybackControlView.this.From = new StringBuilder();
        RdPlaybackControlView.this.The = new Formatter(RdPlaybackControlView.this.From, Locale.getDefault());
        RdPlaybackControlView.this.thing = new RdPlaybackControlView.doo();
        RdPlaybackControlView.this.i = This;
        LayoutInflater.from(var1).inflate(var4, RdPlaybackControlView.this);
        RdPlaybackControlView.this.setDescendantFocusability(262144);
        RdPlaybackControlView.this.I = (TextView)RdPlaybackControlView.this.findViewById(id.rd_exo_duration);
        RdPlaybackControlView.this.acknowledge = (TextView)RdPlaybackControlView.this.findViewById(id.rd_exo_position);
        RdPlaybackControlView.this.mine = (SeekBar)RdPlaybackControlView.this.findViewById(id.rd_exo_progress);
        if (RdPlaybackControlView.this.mine != null) {
            RdPlaybackControlView.this.mine.setOnSeekBarChangeListener(RdPlaybackControlView.this.thing);
            RdPlaybackControlView.this.mine.setMax(1000);
        }

        RdPlaybackControlView.this.of = RdPlaybackControlView.this.findViewById(id.rd_exo_play);
        if (RdPlaybackControlView.this.of != null) {
            RdPlaybackControlView.this.of.setOnClickListener(RdPlaybackControlView.this.thing);
        }

        RdPlaybackControlView.this.darkness = RdPlaybackControlView.this.findViewById(id.rd_exo_pause);
        if (RdPlaybackControlView.this.darkness != null) {
            RdPlaybackControlView.this.darkness.setOnClickListener(RdPlaybackControlView.this.thing);
        }

    }

    public void This(ExoPlayer var1) {
        if (RdPlaybackControlView.this.V != var1) {
            if (RdPlaybackControlView.this.V != null) {
                RdPlaybackControlView.this.V.removeListener(RdPlaybackControlView.this.thing);
            }

            RdPlaybackControlView.this.V = var1;
            if (var1 != null) {
                var1.addListener(RdPlaybackControlView.this.thing);
            }

            RdPlaybackControlView.this.mine();
        }
    }

    public int This() {
        return RdPlaybackControlView.this.there;
    }

    public void This(int var1) {
        RdPlaybackControlView.this.there = var1;
    }

    @SuppressLint("WrongConstant")
    public void thing() {
        if (!RdPlaybackControlView.this.darkness()) {
            RdPlaybackControlView.this.setVisibility(0);
            if (RdPlaybackControlView.this.Though != null) {
                RdPlaybackControlView.this.Though.This(RdPlaybackControlView.this.getVisibility());
            }

            RdPlaybackControlView.this.mine();
            RdPlaybackControlView.this.V();
        }

        RdPlaybackControlView.this.acknowledge();
    }

    @SuppressLint("WrongConstant")
    public void of() {
        if (RdPlaybackControlView.this.darkness()) {
            RdPlaybackControlView.this.setVisibility(8);
            if (RdPlaybackControlView.this.Though != null) {
                RdPlaybackControlView.this.Though.This(RdPlaybackControlView.this.getVisibility());
            }

            RdPlaybackControlView.this.removeCallbacks(RdPlaybackControlView.this.method);
            RdPlaybackControlView.this.removeCallbacks(RdPlaybackControlView.this.in);
            RdPlaybackControlView.this.is = -9223372036854775807L;
        }

    }

    @SuppressLint("WrongConstant")
    public boolean darkness() {
        return RdPlaybackControlView.this.getVisibility() == 0;
    }

    private void acknowledge() {
        RdPlaybackControlView.this.removeCallbacks(RdPlaybackControlView.this.in);
        if (RdPlaybackControlView.this.there > 0) {
            RdPlaybackControlView.this.is = SystemClock.uptimeMillis() + (long)RdPlaybackControlView.this.there;
            if (RdPlaybackControlView.this.thiss) {
                RdPlaybackControlView.this.postDelayed(RdPlaybackControlView.this.in, (long)RdPlaybackControlView.this.there);
            }
        } else {
            RdPlaybackControlView.this.is = -9223372036854775807L;
        }

    }

    private void mine() {
        RdPlaybackControlView.this.From();
        RdPlaybackControlView.this.The();
        RdPlaybackControlView.this.Tempest();
    }

    @SuppressLint("WrongConstant")
    private void From() {
        if (RdPlaybackControlView.this.darkness() && RdPlaybackControlView.this.thiss) {
            boolean var1 = false;
            boolean var2 = RdPlaybackControlView.this.V != null && RdPlaybackControlView.this.V.getPlayWhenReady();
            if (RdPlaybackControlView.this.of != null) {
                var1 |= var2 && RdPlaybackControlView.this.of.isFocused();
                RdPlaybackControlView.this.of.setVisibility(var2 ? 8 : 0);
            }

            if (RdPlaybackControlView.this.darkness != null) {
                var1 |= !var2 && RdPlaybackControlView.this.darkness.isFocused();
                RdPlaybackControlView.this.darkness.setVisibility(!var2 ? 8 : 0);
            }

            if (var1) {
                RdPlaybackControlView.this.V();
            }

        }
    }

    private void The() {
        if (RdPlaybackControlView.this.darkness() && RdPlaybackControlView.this.thiss) {
            Timeline var1 = RdPlaybackControlView.this.V != null ? RdPlaybackControlView.this.V.getCurrentTimeline() : null;
            boolean var2 = var1 != null && !var1.isEmpty();
            boolean var3 = false;
            boolean var4 = false;
            boolean var5 = false;
            if (var2) {
                int var6 = RdPlaybackControlView.this.V.getCurrentWindowIndex();
                var1.getWindow(var6, RdPlaybackControlView.this.Tempest);
                var3 = RdPlaybackControlView.this.Tempest.isSeekable;
                boolean var10000;
                if (var6 <= 0 && !var3 && RdPlaybackControlView.this.Tempest.isDynamic) {
                    var10000 = false;
                } else {
                    var10000 = true;
                }

                if (var6 >= var1.getWindowCount() - 1 && !RdPlaybackControlView.this.Tempest.isDynamic) {
                    var10000 = false;
                } else {
                    var10000 = true;
                }
            }

            if (RdPlaybackControlView.this.mine != null) {
                RdPlaybackControlView.this.mine.setEnabled(var3);
            }

        }
    }

    private void Tempest() {
        if (RdPlaybackControlView.this.darkness() && RdPlaybackControlView.this.thiss) {
            long var1 = RdPlaybackControlView.this.V == null ? 0L : RdPlaybackControlView.this.V.getDuration();
            long var3 = RdPlaybackControlView.this.V == null ? 0L : RdPlaybackControlView.this.V.getCurrentPosition();
            if (RdPlaybackControlView.this.I != null) {
                RdPlaybackControlView.this.I.setText(RdPlaybackControlView.this.This(var1));
            }

            if (RdPlaybackControlView.this.acknowledge != null && !RdPlaybackControlView.this.be) {
                RdPlaybackControlView.this.acknowledge.setText(RdPlaybackControlView.this.This(var3));
            }

            if (RdPlaybackControlView.this.mine != null) {
                if (!RdPlaybackControlView.this.be) {
                    RdPlaybackControlView.this.mine.setProgress(RdPlaybackControlView.this.thing(var3));
                }

                long var5 = RdPlaybackControlView.this.V == null ? 0L : RdPlaybackControlView.this.V.getBufferedPosition();
                RdPlaybackControlView.this.mine.setSecondaryProgress(RdPlaybackControlView.this.thing(var5));
            }

            RdPlaybackControlView.this.removeCallbacks(RdPlaybackControlView.this.method);
            int var8 = RdPlaybackControlView.this.V == null ? 1 : RdPlaybackControlView.this.V.getPlaybackState();
            if (var8 != 1 && var8 != 4) {
                long var6;
                if (RdPlaybackControlView.this.V.getPlayWhenReady() && var8 == 3) {
                    var6 = 1000L - var3 % 1000L;
                    if (var6 < 200L) {
                        var6 += 1000L;
                    }
                } else {
                    var6 = 1000L;
                }

                RdPlaybackControlView.this.postDelayed(RdPlaybackControlView.this.method, var6);
            }

        }
    }

    private void V() {
        boolean var1 = RdPlaybackControlView.this.V != null && RdPlaybackControlView.this.V.getPlayWhenReady();
        if (!var1 && RdPlaybackControlView.this.of != null) {
            RdPlaybackControlView.this.of.requestFocus();
        } else if (var1 && RdPlaybackControlView.this.darkness != null) {
            RdPlaybackControlView.this.darkness.requestFocus();
        }

    }

    private String This(long var1) {
        if (var1 == -9223372036854775807L) {
            var1 = 0L;
        }

        long var3 = (var1 + 500L) / 1000L;
        long var5 = var3 % 60L;
        long var7 = var3 / 60L % 60L;
        long var9 = var3 / 3600L;
        RdPlaybackControlView.this.From.setLength(0);
        return var9 > 0L ? RdPlaybackControlView.this.The.format("%d:%02d:%02d", var9, var7, var5).toString() : RdPlaybackControlView.this.The.format("%02d:%02d", var7, var5).toString();
    }

    private int thing(long var1) {
        long var3 = RdPlaybackControlView.this.V == null ? -9223372036854775807L : RdPlaybackControlView.this.V.getDuration();
        return var3 != -9223372036854775807L && var3 != 0L ? (int)(var1 * 1000L / var3) : 0;
    }

    private long thing(int var1) {
        long var2 = RdPlaybackControlView.this.V == null ? -9223372036854775807L : RdPlaybackControlView.this.V.getDuration();
        return var2 == -9223372036854775807L ? 0L : var2 * (long)var1 / 1000L;
    }

    private void i() {
        Timeline var1 = RdPlaybackControlView.this.V.getCurrentTimeline();
        if (!var1.isEmpty()) {
            int var2 = RdPlaybackControlView.this.V.getCurrentWindowIndex();
            var1.getWindow(var2, RdPlaybackControlView.this.Tempest);
            if (var2 <= 0 || RdPlaybackControlView.this.V.getCurrentPosition() > 3000L && (!RdPlaybackControlView.this.Tempest.isDynamic || RdPlaybackControlView.this.Tempest.isSeekable)) {
                RdPlaybackControlView.this.of(0L);
            } else {
                RdPlaybackControlView.this.This(var2 - 1, -9223372036854775807L);
            }

        }
    }

    private void Though() {
        Timeline var1 = RdPlaybackControlView.this.V.getCurrentTimeline();
        if (!var1.isEmpty()) {
            int var2 = RdPlaybackControlView.this.V.getCurrentWindowIndex();
            if (var2 < var1.getWindowCount() - 1) {
                RdPlaybackControlView.this.This(var2 + 1, -9223372036854775807L);
            } else if (var1.getWindow(var2, RdPlaybackControlView.this.Tempest, false).isDynamic) {
                RdPlaybackControlView.this.This(var2, -9223372036854775807L);
            }

        }
    }

    private void thisss() {
        if (RdPlaybackControlView.this.madness > 0) {
            RdPlaybackControlView.this.of(Math.max(RdPlaybackControlView.this.V.getCurrentPosition() - (long)RdPlaybackControlView.this.madness, 0L));
        }
    }

    private void be() {
        if (RdPlaybackControlView.this.yet > 0) {
            RdPlaybackControlView.this.of(Math.min(RdPlaybackControlView.this.V.getCurrentPosition() + (long)RdPlaybackControlView.this.yet, RdPlaybackControlView.this.V.getDuration()));
        }
    }

    private void of(long var1) {
        RdPlaybackControlView.this.This(RdPlaybackControlView.this.V.getCurrentWindowIndex(), var1);
    }

    private void This(int var1, long var2) {
        boolean var4 = RdPlaybackControlView.this.i.This(RdPlaybackControlView.this.V, var1, var2);
        if (!var4) {
            RdPlaybackControlView.this.Tempest();
        }

    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        RdPlaybackControlView.this.thiss = true;
        if (RdPlaybackControlView.this.is != -9223372036854775807L) {
            long var1 = RdPlaybackControlView.this.is - SystemClock.uptimeMillis();
            if (var1 <= 0L) {
                RdPlaybackControlView.this.of();
            } else {
                RdPlaybackControlView.this.postDelayed(RdPlaybackControlView.this.in, var1);
            }
        }

        RdPlaybackControlView.this.mine();
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        RdPlaybackControlView.this.thiss = false;
        RdPlaybackControlView.this.removeCallbacks(RdPlaybackControlView.this.method);
        RdPlaybackControlView.this.removeCallbacks(RdPlaybackControlView.this.in);
    }

    public boolean dispatchKeyEvent(KeyEvent var1) {
        boolean var2 = RdPlaybackControlView.this.This(var1) || super.dispatchKeyEvent(var1);
        if (var2) {
            RdPlaybackControlView.this.thing();
        }

        return var2;
    }

    public boolean This(KeyEvent var1) {
        int var2 = var1.getKeyCode();
        if (RdPlaybackControlView.this.V != null && of(var2)) {
            if (var1.getAction() == 0) {
                switch(var2) {
                    case 85:
                        RdPlaybackControlView.this.V.setPlayWhenReady(!RdPlaybackControlView.this.V.getPlayWhenReady());
                        break;
                    case 87:
                        RdPlaybackControlView.this.Though();
                        break;
                    case 88:
                        RdPlaybackControlView.this.i();
                        break;
                    case 89:
                        RdPlaybackControlView.this.thisss();
                        break;
                    case 90:
                        RdPlaybackControlView.this.be();
                        break;
                    case 126:
                        RdPlaybackControlView.this.V.setPlayWhenReady(true);
                        break;
                    case 127:
                        RdPlaybackControlView.this.V.setPlayWhenReady(false);
                }
            }

            RdPlaybackControlView.this.thing();
            return true;
        } else {
            return false;
        }
    }

    private static boolean of(int var0) {
        return var0 == 90 || var0 == 89 || var0 == 85 || var0 == 126 || var0 == 127 || var0 == 87 || var0 == 88;
    }

    public void I() {
        if (null != RdPlaybackControlView.this.thing && null != RdPlaybackControlView.this.darkness) {
            RdPlaybackControlView.this.thing.onClick(RdPlaybackControlView.this.darkness);
        }

    }

    private final class doo implements OnClickListener, OnSeekBarChangeListener, EventListener {
        private doo() {
        }

        public void onStartTrackingTouch(SeekBar var1) {
            RdPlaybackControlView.this.removeCallbacks(RdPlaybackControlView.this.in);
            RdPlaybackControlView.this.be = true;
        }

        public void onProgressChanged(SeekBar var1, int var2, boolean var3) {
            if (var3) {
                long var4 = RdPlaybackControlView.this.thing(var2);
                if (RdPlaybackControlView.this.acknowledge != null) {
                    RdPlaybackControlView.this.acknowledge.setText(RdPlaybackControlView.this.This(var4));
                }

                if (RdPlaybackControlView.this.V != null && !RdPlaybackControlView.this.be) {
                    RdPlaybackControlView.this.of(var4);
                }
            }

        }

        public void onStopTrackingTouch(SeekBar var1) {
            RdPlaybackControlView.this.be = false;
            if (RdPlaybackControlView.this.V != null) {
                RdPlaybackControlView.this.of(RdPlaybackControlView.this.thing(var1.getProgress()));
            }

            RdPlaybackControlView.this.acknowledge();
        }

        public void onPlayerStateChanged(boolean var1, int var2) {
            RdPlaybackControlView.this.From();
            RdPlaybackControlView.this.Tempest();
            if (var2 == 4) {
                RdPlaybackControlView.this.I();
                RdPlaybackControlView.this.of(0L);
            }

        }

        public void onPositionDiscontinuity() {
            RdPlaybackControlView.this.The();
            RdPlaybackControlView.this.Tempest();
        }

        public void onTimelineChanged(Timeline var1, Object var2) {
            RdPlaybackControlView.this.The();
            RdPlaybackControlView.this.Tempest();
        }

        public void onLoadingChanged(boolean var1) {
        }

        public void onTracksChanged(TrackGroupArray var1, TrackSelectionArray var2) {
        }

        public void onPlayerError(ExoPlaybackException var1) {
        }

        public void onClick(View var1) {
            if (RdPlaybackControlView.this.V != null) {
                if (RdPlaybackControlView.this.of == var1) {
                    RdPlaybackControlView.this.V.setPlayWhenReady(true);
                } else if (RdPlaybackControlView.this.darkness == var1) {
                    RdPlaybackControlView.this.V.setPlayWhenReady(false);
                }
            }

            RdPlaybackControlView.this.acknowledge();
        }
    }

    public interface iff {
        boolean This(ExoPlayer var1, int var2, long var3);
    }

    public interface forr {
        void This(int var1);
    }
}

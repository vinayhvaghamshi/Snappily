package com.rd.veuisdk;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;

import com.rd.vecore.VirtualVideo;
import com.rd.vecore.VirtualVideoView;
import com.rd.vecore.VirtualVideoView.VideoViewListener;
import com.rd.vecore.exception.InvalidArgumentException;
import com.rd.vecore.exception.InvalidStateException;
import com.rd.vecore.models.Scene;

public class VideoView extends FrameLayout {
    private VirtualVideoView This;
    private VideoView.PlayerListener thing;
    private VideoViewListener of;

    public VideoView(Context var1) {
        super(var1, (AttributeSet) null);
        this.of = new NamelessClass_1();
    }

    public VideoView(Context var1, AttributeSet var2) {
        super(var1, var2);
        this.of = new NamelessClass_1();
        this.This = new VirtualVideoView(var1, var2);
        this.This.setOnPlaybackListener(this.of);
        this.addView(this.This);
    }

    public void cleanUp() {
        this.This.cleanUp();
    }

    public void stop() {
        this.This.stop();
    }

    private void This() {
        this.This.start();
    }

    private void thing() {
        this.This.pause();
    }

    public void setAutoRepeat(boolean var1) {
        this.This.setAutoRepeat(var1);
    }

    public void setVideoPath(String var1) throws InvalidStateException, InvalidArgumentException {
        this.This.reset();
        VirtualVideo var2 = new VirtualVideo();
        Scene var3 = new Scene(var1);
        var2.addScene(var3);
        var2.build(this.This);
        this.start();
    }

    public void start() {
        this.This();
    }

    public void pause() {
        this.thing();
    }

    public boolean isPlaying() {
        return this.This.isPlaying();
    }

    public float getCurrentPosition() {
        return this.This.getCurrentPosition();
    }

    public void seekTo(float var1) {
        this.This.seekTo(var1);
    }

    public float getDuration() {
        return this.This.getDuration();
    }

    public void setPlayerListener(VideoView.PlayerListener var1) {
        this.thing = var1;
    }

    public void setBackgroundColor(int var1) {
        this.This.setBackgroundColor(var1);
    }

    public interface PlayerListener {
        void onPlayerPrepare(VideoView var1);

        boolean onPlayerError(VideoView var1, int var2, int var3);

        void onPlayerCompletion(VideoView var1);

        void onGetCurrentPosition(VideoView var1, float var2);
    }

    private class NamelessClass_1 extends VideoViewListener {

        NamelessClass_1() {
        }

        public void onPlayerPrepared() {
            if (null != VideoView.this.thing) {
                VideoView.this.thing.onPlayerPrepare(VideoView.this);
            }

        }

        public boolean onPlayerError(int var1, int var2) {
            return null != VideoView.this.thing ? VideoView.this.thing.onPlayerError(VideoView.this, var1, var2) : false;
        }

        public void onPlayerCompletion() {
            if (null != VideoView.this.thing) {
                VideoView.this.thing.onPlayerCompletion(VideoView.this);
            }

        }

        public void onGetCurrentPosition(float var1) {
            if (null != VideoView.this.thing) {
                VideoView.this.thing.onGetCurrentPosition(VideoView.this, var1);
            }

        }
    }
}

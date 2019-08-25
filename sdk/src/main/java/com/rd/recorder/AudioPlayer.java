package com.rd.recorder;

import com.rd.recorder.RdMediaPlayer.OnProgressListener;

public final class AudioPlayer extends RdMediaPlayer {
    private AudioPlayer.OnInfoListener This;
    private AudioPlayer.OnPreparedListener thing;
    private AudioPlayer.OnCompletionListener of;
    private AudioPlayer.OnErrorListener darkness;

    public AudioPlayer() {
        this.of();
    }

    public final void release() {
        super.release();
        this.of = null;
        this.darkness = null;
        this.This = null;
        this.thing = null;
    }

    private void of() {
        super.setInfoListener(new com.rd.recorder.RdMediaPlayer.OnInfoListener() {
            public boolean onInfo(RdMediaPlayer var1, int var2, int var3) {
                return null != AudioPlayer.this.This ? AudioPlayer.this.This.onInfo(AudioPlayer.this, var2, var3) : false;
            }
        });
        super.setPreparedListener(new com.rd.recorder.RdMediaPlayer.OnPreparedListener() {
            public void onPrepared(RdMediaPlayer var1) {
                if (null != AudioPlayer.this.thing) {
                    AudioPlayer.this.thing.onPrepared(AudioPlayer.this);
                }

            }
        });
        super.setCompletionListener(new com.rd.recorder.RdMediaPlayer.OnCompletionListener() {
            public void onCompletion(RdMediaPlayer var1) {
                if (null != AudioPlayer.this.of) {
                    AudioPlayer.this.of.onCompletion(AudioPlayer.this);
                }

            }
        });
        super.setErrorListener(new com.rd.recorder.RdMediaPlayer.OnErrorListener() {
            public boolean onError(RdMediaPlayer var1, int var2, int var3) {
                if (null != AudioPlayer.this.darkness) {
                    AudioPlayer.this.darkness.onError(AudioPlayer.this, var2, var3);
                }

                return false;
            }
        });
    }

    public void setOnInfoListener(AudioPlayer.OnInfoListener var1) {
        this.This = var1;
    }

    public final void setOnPreparedListener(AudioPlayer.OnPreparedListener var1) {
        this.thing = var1;
    }

    public final void setOnCompletionListener(AudioPlayer.OnCompletionListener var1) {
        this.of = var1;
    }

    public final void setOnErrorListener(AudioPlayer.OnErrorListener var1) {
        this.darkness = var1;
    }

    public interface OnInfoListener {
        boolean onInfo(AudioPlayer var1, int var2, int var3);
    }

    public interface OnErrorListener {
        boolean onError(AudioPlayer var1, int var2, int var3);
    }

    public interface OnCompletionListener {
        void onCompletion(AudioPlayer var1);
    }

    public interface OnPreparedListener {
        void onPrepared(AudioPlayer var1);
    }

    public interface onProgressListener extends OnProgressListener {
    }
}

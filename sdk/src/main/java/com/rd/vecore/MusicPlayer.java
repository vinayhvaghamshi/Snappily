package com.rd.vecore;

import android.content.Context;

import com.rd.xpk.editor.EnhanceVideoEditor;
import com.rd.xpk.editor.EnhanceVideoEditor.doo;
import com.rd.xpk.editor.EnhanceVideoEditor.forr;
import com.rd.xpk.editor.EnhanceVideoEditor.iff;
import com.rd.xpk.editor.modal.AudioObject;

public class MusicPlayer {
    private EnhanceVideoEditor This;
    private AudioObject thing;

    public MusicPlayer(Context var1) {
        this.This = new EnhanceVideoEditor(var1);
    }

    public void setDataSource(String var1, float var2) {
        if (this.thing != null) {
            this.thing.recycle();
        }

        this.thing = new AudioObject(var1, (int) (var2 * 1000.0F));
        this.This.reset();
        this.This.addDataSource(this.thing);
    }

    public void setDataSource(String var1) {
        if (this.thing != null) {
            this.thing.recycle();
        }

        this.thing = (AudioObject) EnhanceVideoEditor.createMediaObject(var1);
        this.This.reset();
        this.This.addDataSource(this.thing);
    }

    public void setSpeed(float var1) {
        this.thing.setSpeed(var1);
    }

    public boolean setTimeRange(float var1, float var2) {
        if (this.thing != null) {
            this.thing.setTimeRange((int) (var1 * 1000.0F), (int) (var2 * 1000.0F));
            return true;
        } else {
            return false;
        }
    }

    public void seekTo(float var1) {
        if (null != this.This) {
            this.This.seekTo((int) (var1 * 1000.0F));
        }

    }

    public boolean setVolume(float var1) {
        if (this.thing != null) {
            var1 = Math.max(var1, Math.min(1.0F, var1));
            this.thing.setMixFactor((int) (var1 * 100.0F));
            return true;
        } else {
            return false;
        }
    }

    public void setAutoRepeat(boolean var1) {
        this.This.setAutoRepeat(var1);
    }

    public void start() {
        this.This.start();
    }

    public void pause() {
        this.This.pause();
    }

    public void stop() {
        this.This.stop();
    }

    public boolean isPlaying() {
        return this.This.isPlaying();
    }

    public float getCurrentPostion() {
        return (float) this.This.getCurrentPostion() / 1000.0F;
    }

    public void reset() {
        this.This.reset();
        if (null != this.thing) {
            this.thing.recycle();
        }

    }

    public boolean prepare() {
        return this.This.prepare();
    }

    public void release() {
        if (null != this.This) {
            this.This.release();
            this.This = null;
        }

        if (null != this.thing) {
            this.thing.recycle();
            this.thing = null;
        }

    }

    public void setOnCompletionListener(final MusicPlayer.OnCompletionListener var1) {
        this.This.setOnCompletionListener(new doo() {
            public void onCompletion(EnhanceVideoEditor var1x) {
                var1.onCompletion();
            }
        });
    }

    public void setOnErrorListener(final MusicPlayer.OnErrorListener var1) {
        this.This.setOnErrorListener(new iff() {
            public boolean onError(EnhanceVideoEditor var1x, int var2, int var3) {
                return var1.onError(var2, var3);
            }
        });
    }

    public void setOnInfoListener(final MusicPlayer.OnInfoListener var1) {
        this.This.setOnInfoListener(new forr() {
            public boolean onInfo(EnhanceVideoEditor var1x, int var2, int var3, Object var4) {
                return var1.onInfo(var2, var3, var4);
            }
        });
    }

    public interface OnInfoListener {
        boolean onInfo(int var1, int var2, Object var3);
    }

    public interface OnErrorListener {
        boolean onError(int var1, int var2);
    }

    public interface OnCompletionListener {
        void onCompletion();
    }
}

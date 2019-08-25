package com.rd.xpk.editor.modal;

public class doo {
    private int[] This = new int[7];

    public doo() {
        this.setDefaultAACConfiguration();
    }

    public doo(int[] var1) {
        System.arraycopy(var1, 0, this.This, 0, var1.length);
    }

    public boolean equals(doo var1) {
        return this.getInSamplerate() == var1.getInSamplerate() && this.getNumChannels() == var1.getNumChannels();
    }

    public String toString() {
        return String.format("bitrate:%d,sample rate:%d,channels:%d", this.getBitrate(), this.getInSamplerate(), this.getNumChannels());
    }

    public void setDefaultAACConfiguration() {
        this.setInSamplerate(44100);
        this.setBitrate(131072);
        this.setQuality(100);
        this.setNumChannels(2);
        this.setBitPerSample(16);
        this.setMode(0);
    }

    public void setInvalidConfig() {
        this.This[2] = 0;
        this.This[1] = 0;
        this.This[5] = 0;
    }

    public boolean isValid() {
        return this.getNumChannels() > 0 && this.getInSamplerate() > 0 && this.getBitrate() > 0;
    }

    public int[] getConfiguration() {
        return this.This;
    }

    public int getInSamplerate() {
        return this.This[1];
    }

    public void setInSamplerate(int var1) {
        if (var1 > 8000) {
            this.This[1] = var1;
        }

    }

    public int getBitrate() {
        return this.This[5];
    }

    public void setBitrate(int var1) {
        if (var1 > 8192) {
            this.This[5] = var1;
        }

    }

    public int getMode() {
        return this.This[4];
    }

    public void setMode(int var1) {
        this.This[4] = var1;
    }

    public int getNumChannels() {
        return this.This[2];
    }

    public void setNumChannels(int var1) {
        if (var1 > 0) {
            this.This[2] = var1;
        }

    }

    public int getQuality() {
        return this.This[3];
    }

    public void setQuality(int var1) {
        this.This[3] = var1;
    }

    public int getBitPerSample() {
        return this.This[6];
    }

    public void setBitPerSample(int var1) {
        this.This[6] = var1;
    }
}

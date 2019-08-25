package com.rd.vecore.utils;

import com.rd.xpk.recorder.doo;
import java.io.File;
import java.io.IOException;

public class AudioRecorder {
    private doo This;

    public AudioRecorder(File var1) {
        this.This = new doo(var1);
    }

    public void start() throws IOException {
        this.This.This();
    }

    public void stop() {
        if (this.This != null) {
            this.This.thing();
        }

    }
}

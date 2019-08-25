package com.rd.veuisdk.manager;

import android.content.Context;
import com.rd.recorder.OSDBuilder;

public abstract class VEOSDBuilder extends OSDBuilder {
    public VEOSDBuilder.OSDState mState;
    public int recorderTime;

    public VEOSDBuilder(Context var1, Boolean var2) {
        super(var1);
        this.mState = VEOSDBuilder.OSDState.header;
        this.recorderTime = 0;
    }

    public void setOSDState(VEOSDBuilder.OSDState var1) {
        this.mState = var1;
    }

    public static enum OSDState {
        header,
        recording,
        end;

        private OSDState() {
        }
    }
}

package com.rd.xpk.editor.modal;

import com.rd.vecore.graphics.Canvas;
import com.rd.xpk.editor.EnhanceVideoEditor;
import com.rd.xpk.editor.modal.M.iff;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public abstract class CustomDrawM extends ImageObject {
    private final float This = 1000000.0F;

    public CustomDrawM(int var1) {
        ByteBuffer var2 = ByteBuffer.allocate(4);
        var2.order(ByteOrder.LITTLE_ENDIAN);
        var2.rewind();
        var2.putInt(this.getId());
        byte[] var3 = var2.array();
        super.setMediaSourceBytes(var3, 1, 1);
        this.setIntrinsicDuration(var1);
        this.setLayoutMode(0);
        this.setAnimationType(iff.MO_ANIMATION_TYPE_STATIC);
    }

    private CustomDrawM() {
    }

    protected int getMediaObjectType() {
        this.setId(this.hashCode());
        return 8;
    }

    public void applyOutputRectangle(int var1, int var2, EnhanceVideoEditor var3) {
        super.applyOutputRectangle(var1, var2, var3);
        this.setWidth(var1);
        this.setHeight(var2);
    }

    public final void setMediaSourceBytes(byte[] var1, int var2, int var3) {
    }

    protected void finalize() throws Throwable {
        try {
            this.recycle();
        } finally {
            super.finalize();
        }

    }

    public final void onDraw(Canvas var1, int var2) {
        this.draw(var1, (float)var2 / 1000000.0F);
    }

    public abstract void draw(Canvas var1, float var2);
}

package com.rd.vecore.models.ifff;

import com.rd.xpk.editor.EnhanceVideoEditor;
import com.rd.xpk.editor.modal.AudioObject;
import com.rd.xpk.editor.modal.M;
import com.rd.xpk.editor.modal.doo;

class tryy {
    private String This;
    private int thing;
    private int of;

    tryy() {
    }

    public void This(String var1) {
        this.This = var1;
    }

    public void This(int var1) {
        this.thing = var1;
    }

    public void thing(int var1) {
        this.of = var1;
    }

    public String toString() {
        return "ThemeMusicInfo [path=" + this.This + ", begintime=" + this.thing + ", duration=" + this.of + "]";
    }

    public M This(neww var1) {
        com.rd.xpk.editor.modal.tryy var2 = new com.rd.xpk.editor.modal.tryy();
        int var3 = EnhanceVideoEditor.getMediaInfo(this.This, var2, (doo) null);
        if (var3 > 0) {
            AudioObject var4 = new AudioObject(this.This, var3);
            var4.setTimeRange(0, var3);
            if (this.of == -1) {
                var4.setTimelineRange(this.thing, this.thing + var3);
            } else {
                var4.setTimelineRange(this.thing, this.of > 0 ? this.thing + this.of : 0);
            }

            var4.setMixFactor(50);
            return var4;
        } else {
            return null;
        }
    }
}

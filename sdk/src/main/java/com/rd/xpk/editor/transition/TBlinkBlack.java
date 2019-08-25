package com.rd.xpk.editor.transition;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.rd.xpk.editor.modal.T;
import com.rd.xpk.editor.modal.VisualM;

public class TBlinkBlack extends TBlinkWhite {
    public static final Creator<TBlinkBlack> CREATOR = new Creator<TBlinkBlack>() {
        public TBlinkBlack createFromParcel(Parcel var1) {
            TBlinkBlack var2 = new TBlinkBlack();
            var2.readFromParcel(var1);
            return var2;
        }

        public TBlinkBlack[] newArray(int var1) {
            return new TBlinkBlack[var1];
        }
    };

    public TBlinkBlack(VisualM var1, VisualM var2) {
        this(var1, var2, 0);
    }

    public TBlinkBlack(VisualM var1, VisualM var2, int var3) {
        super(var1, var2, var3, -16777216);
    }

    private TBlinkBlack() {
    }

    public T clone(VisualM var1, VisualM var2) {
        return new TBlinkBlack(var1, var2, this.m_nTransitionTime);
    }
}

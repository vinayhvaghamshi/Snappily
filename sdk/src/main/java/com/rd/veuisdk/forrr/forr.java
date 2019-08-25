package com.rd.veuisdk.forrr;

import android.util.SparseArray;

import com.rd.vecore.models.caption.FrameInfo;
import com.rd.vecore.models.caption.TimeArray;
import com.rd.veuisdk.model.intt;
import com.rd.veuisdk.model.superr;

import java.util.ArrayList;

public class forr {
    public static void This(SparseArray<intt> var0, ArrayList<superr> var1, SparseArray<FrameInfo> var2, ArrayList<TimeArray> var3) {
        int var4 = var1.size();

        int var5;
        for (var5 = 0; var5 < var4; ++var5) {
            var3.add(new TimeArray(((superr) var1.get(var5)).This(), ((superr) var1.get(var5)).thing()));
        }

        var4 = var0.size();

        for (var5 = 0; var5 < var4; ++var5) {
            intt var6 = (intt) var0.valueAt(var5);
            var2.append(var5, new FrameInfo(var6.This, var6.stickerPicture));
        }

    }
}

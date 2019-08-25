package com.rd.recorder;

import android.graphics.Bitmap;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

class bytee {
    String This;
    int thing;
    int of;
    String darkness;
    Bitmap I;
    int acknowledge;
    int mine;
    int From;
    double[] The;

    void This() {
        if (null != this.I) {
            if (!this.I.isRecycled()) {
                this.I.recycle();
            }

            this.I = null;
        }

    }

    bytee(JSONObject var1) {
        try {
            this.thing = var1.getInt("width");
            this.of = var1.getInt("height");
            this.This = var1.getString("id");
            this.From = var1.optInt("type", 1);
            if (this.From == 2) {
                this.mine = var1.getInt("pPoint");
            } else if (this.From == 1) {
                this.The = new double[2];
                JSONArray var2 = var1.getJSONArray("position");
                this.The[0] = var2.getDouble(0);
                this.The[1] = var2.getDouble(1);
            }
        } catch (JSONException var3) {
        }

    }
}

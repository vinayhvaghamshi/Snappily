package com.rd.dooo.forrr.forrr;

import android.graphics.Color;
import android.graphics.RectF;

import com.rd.vecore.graphics.Canvas;
import com.rd.vecore.graphics.ColorFilter;
import com.rd.vecore.graphics.Matrix;
import com.rd.vecore.graphics.Paint;
import com.rd.vecore.graphics.Path;
import com.rd.vecore.graphics.Paint.Style;

public class bytee extends doo {
    private final RectF acknowledge = new RectF();
    private final Paint mine = new Paint();
    private final float[] From = new float[8];
    private final Path The = new Path();
    private final intt Tempest;
    private com.rd.dooo.dooo.ifff.doo<ColorFilter, ColorFilter> V;

    bytee(com.rd.dooo.intt var1, intt var2) {
        super(var1, var2);
        this.Tempest = var2;
        this.mine.setAlpha(0);
        this.mine.setStyle(Style.FILL);
        this.mine.setColor(var2.madness());
    }

    public void thing(Canvas var1, Matrix var2, int var3) {
        int var4 = Color.alpha(this.Tempest.madness());
        if (var4 != 0) {
            int var5 = (int) ((float) var3 / 255.0F * ((float) var4 / 255.0F * (float) (Integer) this.darkness.This().I() / 100.0F) * 255.0F);
            this.mine.setAlpha(var5);
            if (this.V != null) {
                this.mine.setColorFilter((ColorFilter) this.V.I());
            }

            if (var5 > 0) {
                this.From[0] = 0.0F;
                this.From[1] = 0.0F;
                this.From[2] = (float) this.Tempest.there();
                this.From[3] = 0.0F;
                this.From[4] = (float) this.Tempest.there();
                this.From[5] = (float) this.Tempest.yet();
                this.From[6] = 0.0F;
                this.From[7] = (float) this.Tempest.yet();
                var2.mapPoints(this.From);
                this.The.reset();
                this.The.moveTo(this.From[0], this.From[1]);
                this.The.lineTo(this.From[2], this.From[3]);
                this.The.lineTo(this.From[4], this.From[5]);
                this.The.lineTo(this.From[6], this.From[7]);
                this.The.lineTo(this.From[0], this.From[1]);
                this.The.close();
                var1.drawPath(this.The, this.mine);
            }

        }
    }

    public void This(RectF var1, Matrix var2) {
        super.This(var1, var2);
        this.acknowledge.set(0.0F, 0.0F, (float) this.Tempest.there(), (float) this.Tempest.yet());
        this.This.mapRect(this.acknowledge);
        var1.set(this.acknowledge);
    }
}

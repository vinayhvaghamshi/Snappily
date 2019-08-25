package com.rd.veuisdk.fragment.dooo;

import android.graphics.PointF;
import android.graphics.RectF;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.CheckedTextView;

import com.rd.vecore.models.caption.CaptionAnimation;
import com.rd.vecore.models.caption.CaptionAnimation.CaptionAnimationType;
import com.rd.veuisdk.R.id;

public class doo {
    private View This;
    private CheckedTextView thing;
    private CheckedTextView of;
    private CheckedTextView darkness;
    private CheckedTextView I;
    private CheckedTextView acknowledge;
    private CheckedTextView mine;
    private CheckedTextView From;
    private CheckedTextView The;
    private CheckedTextView Tempest;

    public doo(View var1) {
        this.This = var1;
        this.thing = (CheckedTextView) var1.findViewById(id.anim_none);
        this.of = (CheckedTextView) var1.findViewById(id.anim_left);
        this.darkness = (CheckedTextView) var1.findViewById(id.anim_right);
        this.I = (CheckedTextView) var1.findViewById(id.anim_top);
        this.acknowledge = (CheckedTextView) var1.findViewById(id.anim_bottom);
        this.mine = (CheckedTextView) var1.findViewById(id.anim_scale_fade_in);
        this.From = (CheckedTextView) var1.findViewById(id.anim_rotate_fade_in);
        this.The = (CheckedTextView) var1.findViewById(id.anim_fade_in_out);
        this.thing.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                doo.this.This(var1);
            }
        });
        this.of.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                doo.this.This(var1);
            }
        });
        this.darkness.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                doo.this.This(var1);
            }
        });
        this.I.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                doo.this.This(var1);
            }
        });
        this.acknowledge.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                doo.this.This(var1);
            }
        });
        this.mine.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                doo.this.This(var1);
            }
        });
        this.From.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                doo.this.This(var1);
            }
        });
        this.The.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                doo.this.This(var1);
            }
        });
    }

    private void This(View var1) {
        if (null != this.Tempest && this.Tempest.getId() != var1.getId()) {
            this.Tempest.setChecked(false);
        }

        if (this.Tempest.getId() != var1.getId()) {
            this.Tempest = (CheckedTextView) var1;
            this.Tempest.setChecked(true);
        }

    }

    public void This(int var1) {
        if (null != this.Tempest) {
            this.Tempest.setChecked(false);
        }

        if (var1 == id.anim_left) {
            this.Tempest = this.of;
        } else if (var1 == id.anim_right) {
            this.Tempest = this.darkness;
        } else if (var1 == id.anim_top) {
            this.Tempest = this.I;
        } else if (var1 == id.anim_bottom) {
            this.Tempest = this.acknowledge;
        } else if (var1 == id.anim_scale_fade_in) {
            this.Tempest = this.mine;
        } else if (var1 == id.anim_rotate_fade_in) {
            this.Tempest = this.From;
        } else if (var1 == id.anim_fade_in_out) {
            this.Tempest = this.The;
        } else {
            this.Tempest = this.thing;
        }

        this.Tempest.setChecked(true);
    }

    public int This() {
        return null != this.Tempest ? this.Tempest.getId() : id.anim_none;
    }

    public CaptionAnimation This(RectF var1) {
        int var2 = null != this.Tempest ? this.Tempest.getId() : id.anim_none;
        return this.This(var1, var2);
    }

    public CaptionAnimation This(RectF var1, int var2) {
        CaptionAnimation var3 = null;
        if (var2 == id.anim_none) {
            var3 = null;
        } else {
            PointF var4;
            if (var2 == id.anim_left) {
                var3 = new CaptionAnimation(CaptionAnimationType.MO_ANIMATION_TYPE_MOVE);
                var4 = new PointF(1.0F + var1.width() / 2.0F, var1.centerY());
                var3.setMove(var4, 2.0F, (PointF) null, 0.0F);
            } else if (var2 == id.anim_right) {
                var3 = new CaptionAnimation(CaptionAnimationType.MO_ANIMATION_TYPE_MOVE);
                var4 = new PointF(-(var1.width() / 2.0F), var1.centerY());
                var3.setMove(var4, 2.0F, (PointF) null, 0.0F);
            } else if (var2 == id.anim_top) {
                var3 = new CaptionAnimation(CaptionAnimationType.MO_ANIMATION_TYPE_MOVE);
                var4 = new PointF(var1.centerX(), 1.0F + var1.height() / 2.0F);
                var3.setMove(var4, 2.0F, (PointF) null, 0.0F);
            } else if (var2 == id.anim_bottom) {
                var3 = new CaptionAnimation(CaptionAnimationType.MO_ANIMATION_TYPE_MOVE);
                var4 = new PointF(var1.centerX(), -(var1.height() / 2.0F));
                var3.setMove(var4, 2.0F, (PointF) null, 0.0F);
            } else if (var2 == id.anim_scale_fade_in) {
                var3 = new CaptionAnimation(CaptionAnimationType.MO_ANIMATION_TYPE_ZOOM);
                var3.setZoom(0.0F, 1.0F, 0.0F, 1.0F);
                var3.setFadeInOut(true, 1.0F, 1.0F);
            } else if (var2 == id.anim_rotate_fade_in) {
                var3 = new CaptionAnimation(CaptionAnimationType.MO_ANIMATION_TYPE_EXPAND);
                var3.setExpand(1.0F, 1.0F);
                var3.setFadeInOut(true, 1.0F, 1.0F);
            } else if (var2 == id.anim_fade_in_out) {
                var3 = new CaptionAnimation(CaptionAnimationType.MO_ANIMATION_TYPE_FADE);
                var3.setFadeInOut(true, 1.0F, 1.0F);
            }
        }

        return var3;
    }
}

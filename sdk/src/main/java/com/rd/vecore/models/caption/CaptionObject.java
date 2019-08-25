package com.rd.vecore.models.caption;

import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import android.text.Layout.Alignment;
import android.util.Log;
import android.util.SparseArray;
import android.widget.FrameLayout;
import com.rd.vecore.VirtualVideo;
import com.rd.vecore.VirtualVideoView;
import com.rd.vecore.exception.InvalidArgumentException;
import com.rd.vecore.ifff.doo;
import com.rd.vecore.utils.dooo.gotoo;
import com.rd.xpk.editor.modal.SEO;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.Map.Entry;

public class CaptionObject implements Parcelable {
    private String This = "CaptionObject";
    public static final int TEXT_ALIGNMENT_LEFT = 0;
    public static final int TEXT_ALIGNMENT_CENTER = 1;
    public static final int TEXT_ALIGNMENT_RIGHT = 2;
    public static final float MAX_SCALE = 2.8F;
    public static final float MIN_SCALE = 0.8F;
    private Object thing;
    private Object of;
    private float darkness;
    private float I;
    private CaptionAnimation acknowledge;
    private CaptionAnimation mine;
    private doo From = null;
    private CaptionObject.CaptionType The;
    private Point Tempest;
    private VirtualVideoView V;
    private RectF i;
    private float Though;
    private RectF thiss;
    private float be;
    private Rect madness;
    private ArrayList<CaptionLiteObject> yet;
    private VirtualVideo there;
    private String is;
    private int method;
    private boolean in;
    private boolean t;
    private boolean Hamlet;
    private int II;
    private int ii;
    private int What;
    private float s;
    private int a;
    private float name;
    private String That;
    private RectF which;
    private SparseArray<FrameInfo> we;
    private ArrayList<TimeArray> call;
    private int rose;
    private boolean By;
    private boolean any;
    private PointF other;
    private Rect word;
    private int would;
    private Rect smell;
    private RectF as;
    private String sweet;
    private int Romeo;
    private boolean and;
    private float Juliet;
    private float b;
    private Point c;
    private boolean d;
    public static final Creator<CaptionObject> CREATOR = new Creator<CaptionObject>() {
        public CaptionObject createFromParcel(Parcel var1) {
            return new CaptionObject(var1);
        }

        public CaptionObject[] newArray(int var1) {
            return new CaptionObject[var1];
        }
    };

    public String toString() {
        return "CaptionObject{mStartTimeline=" + CaptionObject.this.darkness + ", mEndTimeline=" + CaptionObject.this.I + ", mText='" + CaptionObject.this.is + '\'' + ", captionObjectId=" + CaptionObject.this.thing() + '}';
    }

    public Object getTag() {
        return CaptionObject.this.thing;
    }

    public void setTag(Object var1) {
        CaptionObject.this.thing = var1;
    }

    public void bindInternalObject(Object var1) {
        CaptionObject.this.of = var1;
    }

    public Object getBindInternalObject() {
        return CaptionObject.this.of;
    }

    public CaptionObject() {
        CaptionObject.this.The = CaptionObject.CaptionType.sub;
        CaptionObject.this.Tempest = new Point(1, 1);
        CaptionObject.this.i = new RectF();
        CaptionObject.this.Though = 1.0F;
        CaptionObject.this.thiss = new RectF(0.3F, 0.3F, 0.6F, 0.7F);
        CaptionObject.this.be = 1.0F;
        CaptionObject.this.madness = new Rect((int)(CaptionObject.this.thiss.left * 640.0F), (int)(CaptionObject.this.thiss.top * 640.0F), (int)(CaptionObject.this.thiss.right * 640.0F), (int)(CaptionObject.this.thiss.bottom * 640.0F));
        CaptionObject.this.yet = new ArrayList<>();
        CaptionObject.this.method = 1;
        CaptionObject.this.in = false;
        CaptionObject.this.t = false;
        CaptionObject.this.Hamlet = false;
        CaptionObject.this.II = -1;
        CaptionObject.this.ii = 255;
        CaptionObject.this.What = 255;
        CaptionObject.this.s = 2.0F;
        CaptionObject.this.a = 0;
        CaptionObject.this.name = 14.0F;
        CaptionObject.this.which = new RectF(0.01F, 0.01F, 0.99F, 0.99F);
        CaptionObject.this.we = new SparseArray<>();
        CaptionObject.this.call = new ArrayList<>();
        CaptionObject.this.By = false;
        CaptionObject.this.any = false;
        CaptionObject.this.other = new PointF(0.5F, 0.5F);
        CaptionObject.this.word = new Rect();
        CaptionObject.this.smell = new Rect(1, 1, 2, 2);
        CaptionObject.this.as = new RectF(0.1F, 0.1F, 0.99F, 0.99F);
        CaptionObject.this.sweet = null;
        CaptionObject.this.Romeo = 0;
        CaptionObject.this.and = false;
        CaptionObject.this.c = new Point();
        CaptionObject.this.d = false;
    }

    public void setVirtualVideo(VirtualVideo var1, VirtualVideoView var2) throws InvalidArgumentException {
        CaptionObject.this.there = var1;
        CaptionObject.this.V = var2;
        if (null != CaptionObject.this.there && null != CaptionObject.this.V) {
            CaptionObject.this.setParentSize(CaptionObject.this.V.getWordLayout().getWidth(), CaptionObject.this.V.getWordLayout().getHeight());
        } else {
            throw new InvalidArgumentException("setVirtualVideo 参数不能为null");
        }
    }

    public void setParentSize(int var1, int var2) {
        CaptionObject.this.Tempest.set(var1, var2);
    }

    public Point getParentSize() {
        return null != CaptionObject.this.Tempest ? new Point(CaptionObject.this.Tempest) : null;
    }

    public CaptionObject(CaptionObject var1) {
        CaptionObject.this.The = CaptionObject.CaptionType.sub;
        CaptionObject.this.Tempest = new Point(1, 1);
        CaptionObject.this.i = new RectF();
        CaptionObject.this.Though = 1.0F;
        CaptionObject.this.thiss = new RectF(0.3F, 0.3F, 0.6F, 0.7F);
        CaptionObject.this.be = 1.0F;
        CaptionObject.this.madness = new Rect((int)(CaptionObject.this.thiss.left * 640.0F), (int)(CaptionObject.this.thiss.top * 640.0F), (int)(CaptionObject.this.thiss.right * 640.0F), (int)(CaptionObject.this.thiss.bottom * 640.0F));
        CaptionObject.this.yet = new ArrayList<>();
        CaptionObject.this.method = 1;
        CaptionObject.this.in = false;
        CaptionObject.this.t = false;
        CaptionObject.this.Hamlet = false;
        CaptionObject.this.II = -1;
        CaptionObject.this.ii = 255;
        CaptionObject.this.What = 255;
        CaptionObject.this.s = 2.0F;
        CaptionObject.this.a = 0;
        CaptionObject.this.name = 14.0F;
        CaptionObject.this.which = new RectF(0.01F, 0.01F, 0.99F, 0.99F);
        CaptionObject.this.we = new SparseArray<>();
        CaptionObject.this.call = new ArrayList<>();
        CaptionObject.this.By = false;
        CaptionObject.this.any = false;
        CaptionObject.this.other = new PointF(0.5F, 0.5F);
        CaptionObject.this.word = new Rect();
        CaptionObject.this.smell = new Rect(1, 1, 2, 2);
        CaptionObject.this.as = new RectF(0.1F, 0.1F, 0.99F, 0.99F);
        CaptionObject.this.sweet = null;
        CaptionObject.this.Romeo = 0;
        CaptionObject.this.and = false;
        CaptionObject.this.c = new Point();
        CaptionObject.this.d = false;
        if (null != var1) {
            CaptionObject.this.there = var1.there;
            CaptionObject.this.V = var1.V;
            CaptionObject.this.and = var1.and;
            CaptionObject.this.setTextAnim(var1.acknowledge);
            CaptionObject.this.setImageAnim(var1.mine);
            CaptionObject.this.darkness = var1.darkness;
            CaptionObject.this.I = var1.I;
            int var2 = var1.The.ordinal();
            CaptionObject.this.The = var2 == -1 ? null : CaptionObject.CaptionType.values()[var2];
            if (null != var1.yet) {
                CaptionObject.this.yet.addAll(var1.yet);
            }

            CaptionObject.this.Though = var1.Though;
            if (null != var1.thiss) {
                CaptionObject.this.thiss.set(var1.thiss);
            }

            if (null != var1.madness) {
                CaptionObject.this.madness.set(var1.madness);
            }

            CaptionObject.this.is = var1.is;
            CaptionObject.this.method = var1.method;
            CaptionObject.this.in = var1.in;
            CaptionObject.this.t = var1.t;
            CaptionObject.this.Hamlet = var1.Hamlet;
            CaptionObject.this.II = var1.II;
            CaptionObject.this.ii = var1.ii;
            CaptionObject.this.What = var1.What;
            CaptionObject.this.s = var1.s;
            CaptionObject.this.a = var1.a;
            CaptionObject.this.name = var1.name;
            CaptionObject.this.That = var1.That;
            CaptionObject.this.which = new RectF(var1.which);
            CaptionObject.this.we = new SparseArray<>();
            if (null != var1.we) {
                int var3 = var1.we.size();

                for(int var4 = 0; var4 < var3; ++var4) {
                    CaptionObject.this.we.append(var4, var1.we.valueAt(var4));
                }
            }

            CaptionObject.this.call = new ArrayList<>();
            if (null != var1.call) {
                CaptionObject.this.call.addAll(var1.call);
            }

            CaptionObject.this.rose = var1.rose;
            CaptionObject.this.By = var1.By;
            CaptionObject.this.any = var1.any;
            if (null != var1.other) {
                CaptionObject.this.other = new PointF(var1.other.x, var1.other.y);
            }

            if (null != var1.word) {
                CaptionObject.this.word = new Rect(var1.word);
            }

            CaptionObject.this.would = var1.would;
            if (null != var1.smell) {
                CaptionObject.this.smell.set(var1.smell);
            }

            if (null != var1.as) {
                CaptionObject.this.as.set(var1.as);
            }

            CaptionObject.this.sweet = var1.sweet;
            CaptionObject.this.Romeo = var1.Romeo;
            CaptionObject.this.Juliet = var1.Juliet;
            CaptionObject.this.b = var1.b;
            if (null != var1.c) {
                CaptionObject.this.c = new Point(var1.c);
            }

            if (null != var1.i) {
                CaptionObject.this.i.set(var1.i);
            }

            CaptionObject.this.of = var1.of;
            CaptionObject.this.be = var1.be;
        }

    }

    public void setTextAnim(CaptionAnimation var1) {
        CaptionObject.this.acknowledge = null != var1 ? new CaptionAnimation(var1) : null;
        int var2 = CaptionObject.this.yet.size();
        if (var2 >= 2) {
            ((CaptionLiteObject)CaptionObject.this.yet.get(var2 - 1)).setCaptionAnimation(var1);
        }

    }

    public void setImageAnim(CaptionAnimation var1) {
        CaptionObject.this.mine = null != var1 ? new CaptionAnimation(var1) : null;
        int var2 = CaptionObject.this.yet.size();
        if (var2 >= 2) {
            ((CaptionLiteObject)CaptionObject.this.yet.get(0)).setCaptionAnimation(var1);
        }

    }

    public CaptionObject.CaptionType getCaptionType() {
        return CaptionObject.this.The;
    }

    public void setCaptionType(CaptionObject.CaptionType var1) {
        CaptionObject.this.The = var1;
    }

    public boolean isEditing() {
        return null != CaptionObject.this.From;
    }

    public void editCaptionMode() throws InvalidArgumentException {
        if (CaptionObject.this.V != null && CaptionObject.this.there != null) {
            CaptionObject.this.quitEditCaptionMode(false);
            CaptionObject.this.mine();
            if (null == CaptionObject.this.From) {
                CaptionObject.this.c.set((int)((float)CaptionObject.this.Tempest.x * CaptionObject.this.other.x), (int)((float)CaptionObject.this.Tempest.y * CaptionObject.this.other.y));
                float var1 = CaptionObject.this.getScale();
                CaptionObject.this.From = new doo(CaptionObject.this.V.getContext(), 0.0F, CaptionObject.this.getText(), CaptionObject.this.getTextColor(), CaptionObject.this.getFontFilePath(), CaptionObject.this.be, new Point(CaptionObject.this.Tempest), new Point(CaptionObject.this.c), (int)CaptionObject.this.acknowledge(), CaptionObject.this.getShadowColor(), CaptionObject.this.sweet, CaptionObject.this.rose, CaptionObject.this.which, CaptionObject.this.By, CaptionObject.this.any, CaptionObject.this.we, CaptionObject.this.call, CaptionObject.this.The, new PointF(CaptionObject.this.other.x, CaptionObject.this.other.y), CaptionObject.this.word, CaptionObject.this.would, CaptionObject.this.smell, CaptionObject.this.Romeo, CaptionObject.this.I(), new Rect(CaptionObject.this.madness), CaptionObject.this.ii, CaptionObject.this.What, CaptionObject.this.s, CaptionObject.this.t, CaptionObject.this.Hamlet, CaptionObject.this.in);
                CaptionObject.this.From.This(CaptionObject.this.rose, CaptionObject.this.which, CaptionObject.this.we, CaptionObject.this.call, CaptionObject.this.By, CaptionObject.this.any, new PointF(CaptionObject.this.other.x, CaptionObject.this.other.y), CaptionObject.this.word, CaptionObject.this.would, CaptionObject.this.smell, CaptionObject.this.Romeo, CaptionObject.this.madness, CaptionObject.this.be);
                CaptionObject.this.From.thing(CaptionObject.this.getText());
                CaptionObject.this.From.This(CaptionObject.this.I());
                CaptionObject.this.From.This(CaptionObject.this.getTextColor());
                CaptionObject.this.From.thing(var1);
                CaptionObject.this.From.thing(new Point(CaptionObject.this.c));
                CaptionObject.this.From.This(CaptionObject.this.getRotateCaption());
                CaptionObject.this.V.getWordLayout().addView(CaptionObject.this.From);
                CaptionObject.this.From.setTag(CaptionObject.this);
            }

        } else {
            throw new InvalidArgumentException("editCaptionMode   invalid  player. .");
        }
    }

    public void onResume() {
        if (null != CaptionObject.this.From) {
            CaptionObject.this.From.invalidate();
        }

    }

    public List<PointF> getListPoint() {
        return null != CaptionObject.this.From ? CaptionObject.this.From.This() : null;
    }

    public void removeCaption() {
        if (null != CaptionObject.this.there && null != CaptionObject.this.V) {
            CaptionObject.this.there.deleteCaption(CaptionObject.this.V, CaptionObject.this);
        } else {
            Log.e(CaptionObject.this.This, "removeCaption: 没有绑定虚拟视频或播放器");
        }

    }

    public void quitEditCaptionMode(boolean var1) {
        if (null != CaptionObject.this.From) {
            if (null != CaptionObject.this.V) {
                if (null != CaptionObject.this.V.getWordLayout()) {
                    CaptionObject.this.This();
                    CaptionObject.this.other = new PointF(CaptionObject.this.i.centerX(), CaptionObject.this.i.centerY());
                    CaptionObject.this.c.set((int)((float)CaptionObject.this.Tempest.x * CaptionObject.this.other.x), (int)((float)CaptionObject.this.Tempest.y * CaptionObject.this.other.y));
                    CaptionObject.this.Though = CaptionObject.this.From.darkness();
                    CaptionObject.this.a = CaptionObject.this.From.I();
                    CaptionObject.this.is = CaptionObject.this.From.thing();
                    CaptionObject.this.That = CaptionObject.this.From.of();
                    CaptionObject.this.V.getWordLayout().removeView(CaptionObject.this.From);
                } else {
                    Log.e(CaptionObject.this.This, "quitEditCaptionMode: >>wordlayout is null");
                }
            }

            CaptionObject.this.From.acknowledge();
            CaptionObject.this.From = null;
        }

        if (var1) {
            try {
                CaptionObject.this.apply();
                if (null != CaptionObject.this.V) {
                    CaptionObject.this.V.refresh();
                }
            } catch (Exception var3) {
                var3.printStackTrace();
            }
        } else {
            if (CaptionObject.this.there != null) {
                CaptionObject.this.updateCaption(CaptionObject.this.there);
            }

            if (null != CaptionObject.this.V) {
                CaptionObject.this.V.refresh();
            }
        }

    }

    private void This() {
        float var1 = (float)CaptionObject.this.Tempest.x + 0.0F;
        float var2 = (float)CaptionObject.this.Tempest.y + 0.0F;
        if (null != CaptionObject.this.From) {
            float var3 = (float)CaptionObject.this.From.getLeft() / var1;
            float var4 = (float)CaptionObject.this.From.getTop() / var2;
            float var5 = (float)CaptionObject.this.From.getRight() / var1;
            float var6 = (float)CaptionObject.this.From.getBottom() / var2;
            CaptionObject.this.i.set(var3, var4, var5, var6);
        }

    }

    public RectF getCaptionDisplayRectF() {
        CaptionObject.this.This();
        return new RectF(CaptionObject.this.i);
    }

    public float getScale() {
        if (CaptionObject.this.From != null) {
            CaptionObject.this.Though = CaptionObject.this.From.darkness();
            return CaptionObject.this.Though;
        } else {
            return CaptionObject.this.Though;
        }
    }

    public void setScale(float var1) {
        CaptionObject.this.Though = var1;
        if (null != CaptionObject.this.From) {
            CaptionObject.this.From.thing(var1);
        }
    }

    public void offSetScale(float var1) {
        if (var1 != 0.0F && null != CaptionObject.this.From) {
            CaptionObject.this.From.of(var1);
        }
    }

    public void recycle() {
        Object var1 = CaptionObject.this.getBindInternalObject();
        if (null != var1) {
            HashMap var2 = (HashMap)var1;
            Set var3 = var2.entrySet();
            Iterator var4 = var3.iterator();

            label29:
            while(true) {
                Entry var5;
                do {
                    if (!var4.hasNext()) {
                        var2.clear();
                        CaptionObject.this.bindInternalObject((Object)null);
                        break label29;
                    }

                    var5 = (Entry)var4.next();
                } while(null == var5);

                Iterator var6 = ((ArrayList)var5.getValue()).iterator();

                while(var6.hasNext()) {
                    SEO var7 = (SEO)var6.next();
                    if (null != var7) {
                        var7.recycle();
                    }
                }
            }
        }

        CaptionObject.this.yet.clear();
    }

    public void apply() throws InvalidArgumentException {
        CaptionObject.this.apply(true);
    }

    public void apply(boolean var1) throws InvalidArgumentException {
        if (CaptionObject.this.V != null && CaptionObject.this.there != null) {
            CaptionObject.this.and = true;
            int var2 = CaptionObject.this.Tempest.x;
            int var3 = CaptionObject.this.Tempest.y;
            float var4 = CaptionObject.this.getScale();
            Point var5 = new Point((int)((float)var2 * CaptionObject.this.other.x), (int)((float)var3 * CaptionObject.this.other.y));
            doo var6 = new doo(CaptionObject.this.V.getContext(), 0.0F, CaptionObject.this.getText(), CaptionObject.this.getTextColor(), CaptionObject.this.getFontFilePath(), CaptionObject.this.be, new Point(CaptionObject.this.Tempest), new Point(var5), (int)CaptionObject.this.acknowledge(), CaptionObject.this.getShadowColor(), CaptionObject.this.sweet, CaptionObject.this.rose, CaptionObject.this.which, CaptionObject.this.By, CaptionObject.this.any, CaptionObject.this.we, CaptionObject.this.call, CaptionObject.this.The, new PointF(CaptionObject.this.other.x, CaptionObject.this.other.y), CaptionObject.this.word, CaptionObject.this.would, CaptionObject.this.smell, CaptionObject.this.Romeo, CaptionObject.this.I(), new Rect(CaptionObject.this.madness), CaptionObject.this.ii, CaptionObject.this.What, CaptionObject.this.s, CaptionObject.this.t, CaptionObject.this.Hamlet, CaptionObject.this.in);
            var6.This(CaptionObject.this.rose, CaptionObject.this.which, CaptionObject.this.we, CaptionObject.this.call, CaptionObject.this.By, CaptionObject.this.any, new PointF(CaptionObject.this.other.x, CaptionObject.this.other.y), CaptionObject.this.word, CaptionObject.this.would, CaptionObject.this.smell, CaptionObject.this.Romeo, CaptionObject.this.madness, CaptionObject.this.be);
            var6.This(com.rd.vecore.ifff.doo.dooo.STATE_SAVE_BG);
            var6.thing(CaptionObject.this.getText());
            var6.This(CaptionObject.this.I());
            var6.This(CaptionObject.this.getTextColor());
            var6.thing(var4);
            var6.thing(var5);
            var6.This(CaptionObject.this.getRotateCaption());
            int var7 = CaptionObject.this.thing();
            String var8 = gotoo.This("sub_" + var7, "png");
            var6.This(var8);
            Rect var9 = new Rect(var6.getLeft(), var6.getTop(), var6.getRight(), var6.getBottom());
            CaptionObject.this.i.set((float)(((double)var9.left + 0.0D) / (double)var2), (float)(((double)var9.top + 0.0D) / (double)var3), (float)(((double)var9.right + 0.0D) / (double)var2), (float)(((double)var9.bottom + 0.0D) / (double)var3));
            var6.acknowledge();
            var6 = new doo(CaptionObject.this.V.getContext(), 0.0F, CaptionObject.this.getText(), CaptionObject.this.getTextColor(), CaptionObject.this.getFontFilePath(), CaptionObject.this.be, new Point(CaptionObject.this.Tempest), new Point(var5), (int)CaptionObject.this.acknowledge(), CaptionObject.this.getShadowColor(), CaptionObject.this.sweet, CaptionObject.this.rose, CaptionObject.this.which, CaptionObject.this.By, CaptionObject.this.any, CaptionObject.this.we, CaptionObject.this.call, CaptionObject.this.The, new PointF(CaptionObject.this.other.x, CaptionObject.this.other.y), CaptionObject.this.word, CaptionObject.this.would, CaptionObject.this.smell, CaptionObject.this.Romeo, CaptionObject.this.I(), new Rect(CaptionObject.this.madness), CaptionObject.this.ii, CaptionObject.this.What, CaptionObject.this.s, CaptionObject.this.t, CaptionObject.this.Hamlet, CaptionObject.this.in);
            var6.This(CaptionObject.this.rose, CaptionObject.this.which, CaptionObject.this.we, CaptionObject.this.call, CaptionObject.this.By, CaptionObject.this.any, new PointF(CaptionObject.this.other.x, CaptionObject.this.other.y), CaptionObject.this.word, CaptionObject.this.would, CaptionObject.this.smell, CaptionObject.this.Romeo, CaptionObject.this.madness, CaptionObject.this.be);
            var6.This(com.rd.vecore.ifff.doo.dooo.STATE_SAVE_TEXT);
            var6.thing(CaptionObject.this.getText());
            var6.This(CaptionObject.this.I());
            var6.This(CaptionObject.this.getTextColor());
            var6.thing(var4);
            var6.thing(var5);
            var6.This(CaptionObject.this.getRotateCaption());
            String var10 = gotoo.This("sub_text_" + var7, "png");
            var6.This(var10);
            Rect var11 = new Rect(var6.getLeft(), var6.getTop(), var6.getRight(), var6.getBottom());
            var6.acknowledge();
            var6 = null;
            CaptionObject.this.This(CaptionObject.this.This(var8, var9, false), CaptionObject.this.This(var10, var11, true));
            CaptionObject.this.d = true;
            if (var1 && null != CaptionObject.this.there) {
                CaptionObject.this.updateCaption(CaptionObject.this.there);
            }

        } else {
            throw new InvalidArgumentException("apply   invalid  player. .");
        }
    }

    private CaptionLiteObject This(String var1, Rect var2, boolean var3) {
        int var4 = CaptionObject.this.of();
        int var5 = CaptionObject.this.darkness();
        int var6 = CaptionObject.this.V.getVideoWidth();
        int var7 = CaptionObject.this.V.getVideoHeight();
        int var8 = var2.width();
        int var9 = var2.height();
        int var10 = var6 * var8 / var4;
        int var11 = var7 * var9 / var5;
        CaptionLiteObject var12 = new CaptionLiteObject(var1, var10, var11);
        var12.setTimelineRange(CaptionObject.this.getTimelineStart(), CaptionObject.this.getTimelineEnd());
        RectF var13 = new RectF(CaptionObject.this.i);
        if (var3) {
            var12.setCaptionAnimation(CaptionObject.this.acknowledge);
        } else {
            var12.setCaptionAnimation(CaptionObject.this.mine);
        }

        var12.setShowRectangle(var13);
        return var12;
    }

    public ArrayList<CaptionLiteObject> getList() {
        return CaptionObject.this.yet;
    }

    private int thing() {
        return CaptionObject.this.hashCode();
    }

    private void This(CaptionLiteObject var1, CaptionLiteObject var2) {
        CaptionObject.this.yet.clear();
        CaptionObject.this.yet.add(var1);
        CaptionObject.this.yet.add(var2);
    }

    public void moveToDraft(String var1) {
        int var2 = CaptionObject.this.yet.size();

        for(int var3 = 0; var3 < var2; ++var3) {
            CaptionLiteObject var4 = (CaptionLiteObject)CaptionObject.this.yet.get(var3);
            CaptionLiteObject var5 = var4.moveToDraft(var1);
            CaptionObject.this.yet.set(var3, var5);
        }

    }

    private int of() {
        if (null != CaptionObject.this.V) {
            FrameLayout var1 = CaptionObject.this.V.getWordLayout();
            if (null != var1) {
                return var1.getWidth();
            }
        }

        return 0;
    }

    private int darkness() {
        if (null != CaptionObject.this.V) {
            FrameLayout var1 = CaptionObject.this.V.getWordLayout();
            if (null != var1) {
                return var1.getHeight();
            }
        }

        return 0;
    }

    public void setTimelineRange(float var1, float var2) {
        if (CaptionObject.this.darkness != var1 || CaptionObject.this.I != var2) {
            CaptionObject.this.darkness = var1;
            CaptionObject.this.I = var2;
            if (null != CaptionObject.this.yet) {
                int var3 = CaptionObject.this.yet.size();

                for(int var4 = 0; var4 < var3; ++var4) {
                    ((CaptionLiteObject)CaptionObject.this.yet.get(var4)).setTimelineRange(CaptionObject.this.darkness, CaptionObject.this.I);
                }

                CaptionObject.this.updateCaption(CaptionObject.this.there);
            }
        }

    }

    public float getTimelineStart() {
        return CaptionObject.this.darkness;
    }

    public float getTimelineEnd() {
        return CaptionObject.this.I;
    }

    public void setText(String var1) {
        CaptionObject.this.is = null == var1 ? "" : var1;
        if (null != CaptionObject.this.From) {
            CaptionObject.this.From.thing(CaptionObject.this.is);
        }

    }

    public String getText() {
        return CaptionObject.this.is;
    }

    public void setTextAlignment(int var1) {
        CaptionObject.this.method = Math.max(0, Math.min(2, var1));
        if (null != CaptionObject.this.From) {
            CaptionObject.this.From.This(CaptionObject.this.I());
        }

    }

    private Alignment I() {
        Alignment var1 = Alignment.ALIGN_CENTER;
        if (CaptionObject.this.method == 0) {
            var1 = Alignment.ALIGN_NORMAL;
        } else if (CaptionObject.this.method == 2) {
            var1 = Alignment.ALIGN_OPPOSITE;
        }

        return var1;
    }

    public int getTextAlignment() {
        return CaptionObject.this.method;
    }

    public void setShadow(boolean var1) {
        CaptionObject.this.in = var1;
        if (CaptionObject.this.From != null) {
            CaptionObject.this.From.This(CaptionObject.this.in);
        }

    }

    public boolean getShadow() {
        return CaptionObject.this.in;
    }

    public void setBold(boolean var1) {
        CaptionObject.this.t = var1;
        if (CaptionObject.this.From != null) {
            CaptionObject.this.From.of(CaptionObject.this.t);
        }

    }

    public boolean getBold() {
        return CaptionObject.this.t;
    }

    public void setItalic(boolean var1) {
        CaptionObject.this.Hamlet = var1;
        if (CaptionObject.this.From != null) {
            CaptionObject.this.From.thing(CaptionObject.this.Hamlet);
        }

    }

    public boolean getItalic() {
        return CaptionObject.this.Hamlet;
    }

    public void setTextColor(int var1) {
        CaptionObject.this.II = var1;
        if (null != CaptionObject.this.From) {
            CaptionObject.this.From.This(CaptionObject.this.II);
        }

    }

    public void setTextColorAlpha(int var1) {
        CaptionObject.this.ii = var1;
        if (null != CaptionObject.this.From) {
            CaptionObject.this.From.thing(CaptionObject.this.ii);
        }

    }

    public void setTextStrokeAlpha(int var1) {
        CaptionObject.this.What = var1;
        if (null != CaptionObject.this.From) {
            CaptionObject.this.From.of(CaptionObject.this.What);
        }

    }

    public void setTextStrokeWidth(float var1) {
        CaptionObject.this.s = var1;
        if (null != CaptionObject.this.From) {
            CaptionObject.this.From.darkness(CaptionObject.this.s);
        }

    }

    public int getTextColor() {
        return CaptionObject.this.II;
    }

    public int getTextColorAlpha() {
        return CaptionObject.this.ii;
    }

    public int getTextStrokeAlpha() {
        return CaptionObject.this.What;
    }

    public float getTextStrokeWidth() {
        return CaptionObject.this.s;
    }

    public void setShadowColor(int var1) {
        CaptionObject.this.a = var1;
        if (null != CaptionObject.this.From) {
            CaptionObject.this.From.darkness(CaptionObject.this.a);
        }

    }

    public int getShadowColor() {
        return CaptionObject.this.a;
    }

    private float acknowledge() {
        return CaptionObject.this.name;
    }

    public void setFontByFilePath(String var1) {
        CaptionObject.this.That = var1;
        if (null != CaptionObject.this.From) {
            CaptionObject.this.From.of(CaptionObject.this.That);
        }

    }

    public void updateStyleDisf(float var1) {
        CaptionObject.this.be = var1;
    }

    /** @deprecated */
    @Deprecated
    public void setFrameArray(int var1, RectF var2, RectF var3, SparseArray<FrameInfo> var4, ArrayList<TimeArray> var5, boolean var6, RectF var7, boolean var8) throws InvalidArgumentException {
        CaptionObject.this.setFrameArray(var1, var2, var3, var4, var5, var6, var7, var8, CaptionObject.this.be);
    }

    public void setFrameArray(int var1, RectF var2, RectF var3, SparseArray<FrameInfo> var4, ArrayList<TimeArray> var5, boolean var6, RectF var7, boolean var8, float var9) throws InvalidArgumentException {
        if (null != var2 && null != var3 && null != var4 && null != var5) {
            if (!var2.isEmpty() && !var3.isEmpty() && var4.size() != 0 && var5.size() != 0) {
                if (var6 && (null == var7 || var7.isEmpty())) {
                    throw new InvalidArgumentException("setFrameArray 拉伸区域异常");
                } else {
                    CaptionObject.this.Romeo = 0;
                    CaptionObject.this.updateStyleDisf(var9);
                    CaptionObject.this.thiss = new RectF(var2);
                    CaptionObject.this.rose = var1;
                    CaptionObject.this.which = new RectF(var3);
                    CaptionObject.this.as = new RectF(var7);
                    if (null == CaptionObject.this.we) {
                        CaptionObject.this.we = new SparseArray();
                    } else {
                        CaptionObject.this.we.clear();
                    }

                    int var10;
                    int var11;
                    if (null != var4) {
                        var10 = var4.size();

                        for(var11 = 0; var11 < var10; ++var11) {
                            CaptionObject.this.we.append(var11, var4.valueAt(var11));
                        }
                    }

                    if (CaptionObject.this.we.size() > 0) {
                        CaptionObject.this.sweet = ((FrameInfo)CaptionObject.this.we.valueAt(0)).path;
                    }

                    if (null == CaptionObject.this.call) {
                        CaptionObject.this.call = new ArrayList();
                    } else {
                        CaptionObject.this.call.clear();
                    }

                    if (null != var5) {
                        var10 = var5.size();

                        for(var11 = 0; var11 < var10; ++var11) {
                            CaptionObject.this.call.add(var5.get(var11));
                        }
                    }

                    CaptionObject.this.By = var6;
                    CaptionObject.this.any = var8;
                    CaptionObject.this.This();
                    CaptionObject.this.mine();
                    if (null != CaptionObject.this.From) {
                        CaptionObject.this.From.This(CaptionObject.this.rose, CaptionObject.this.which, CaptionObject.this.we, CaptionObject.this.call, CaptionObject.this.By, CaptionObject.this.any, new PointF(CaptionObject.this.other.x, CaptionObject.this.other.y), CaptionObject.this.word, CaptionObject.this.would, CaptionObject.this.smell, CaptionObject.this.Romeo, CaptionObject.this.madness, CaptionObject.this.be);
                        CaptionObject.this.c = new Point((int)((float)CaptionObject.this.Tempest.x * CaptionObject.this.other.x), (int)((float)CaptionObject.this.Tempest.y * CaptionObject.this.other.y));
                        CaptionObject.this.From.thing(new Point(CaptionObject.this.c));
                    }

                }
            } else {
                throw new InvalidArgumentException("setFrameArray 参数异常");
            }
        } else {
            throw new InvalidArgumentException("setFrameArray 参数不能为null");
        }
    }

    public void setShowRectF(RectF var1) {
        CaptionObject.this.thiss = var1;
    }

    private void mine() {
        if (null != CaptionObject.this.V) {
            int var1 = CaptionObject.this.of();
            int var2 = CaptionObject.this.darkness();
            CaptionObject.this.madness = new Rect((int)(CaptionObject.this.thiss.left * (float)var1), (int)(CaptionObject.this.thiss.top * (float)var2), (int)(CaptionObject.this.thiss.right * (float)var1), (int)(CaptionObject.this.thiss.bottom * (float)var2));
            if (CaptionObject.this.and) {
                CaptionObject.this.other = new PointF(CaptionObject.this.i.centerX(), CaptionObject.this.i.centerY());
            } else {
                CaptionObject.this.other = new PointF(CaptionObject.this.thiss.centerX(), CaptionObject.this.thiss.centerY());
            }

            int var3 = CaptionObject.this.madness.width();
            int var4 = CaptionObject.this.madness.height();
            CaptionObject.this.word = new Rect((int)((float)var3 * CaptionObject.this.which.left), (int)((float)var4 * CaptionObject.this.which.top), (int)((float)var3 * (1.0F - CaptionObject.this.which.right)), (int)((float)var4 * (1.0F - CaptionObject.this.which.bottom)));
            CaptionObject.this.would = (int)Math.ceil((double)((float)var4 * CaptionObject.this.which.height()));
            CaptionObject.this.smell = new Rect((int)Math.ceil((double)((float)var3 * CaptionObject.this.as.left)), (int)Math.ceil((double)((float)var4 * CaptionObject.this.as.top)), (int)Math.ceil((double)((float)var3 * (1.0F - CaptionObject.this.as.right))), (int)Math.ceil((double)((float)var4 * (1.0F - CaptionObject.this.as.bottom))));
        }

    }

    public String getFontFilePath() {
        return CaptionObject.this.That;
    }

    public float getRotateCaption() {
        return CaptionObject.this.b;
    }

    public void rotateCaption(float var1) {
        CaptionObject.this.b = var1;
        if (null != CaptionObject.this.From) {
            CaptionObject.this.From.This(CaptionObject.this.b);
        }

    }

    public void setCenter(PointF var1) {
        if (null != var1) {
            int var2 = (int)(var1.x * (float)CaptionObject.this.of());
            int var3 = (int)(var1.y * (float)CaptionObject.this.darkness());
            if (!CaptionObject.this.c.equals(var2, var3)) {
                CaptionObject.this.c.set(var2, var3);
                CaptionObject.this.other.set(var1);
                if (null != CaptionObject.this.From) {
                    CaptionObject.this.and = true;
                    CaptionObject.this.From.thing(new Point(CaptionObject.this.c));
                }
            }
        }

    }

    public void offSetCenter(float var1, float var2) {
        if ((0.0F != var1 || 0.0F != var2) && null != CaptionObject.this.From) {
            CaptionObject.this.and = true;
            CaptionObject.this.From.This((int)(var1 * (float)CaptionObject.this.Tempest.x), (int)((float)CaptionObject.this.Tempest.y * var2));
        }

    }

    public void updateCaption(VirtualVideo var1) {
        CaptionObject.this.there = var1;
        if (CaptionObject.this.d && null != var1 && null != CaptionObject.this.V && !CaptionObject.this.V.isPlaying()) {
            var1.updateCaption(CaptionObject.this.V, CaptionObject.this);
        }

    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel var1, int var2) {
        var1.writeFloat(CaptionObject.this.darkness);
        var1.writeFloat(CaptionObject.this.I);
        var1.writeParcelable(CaptionObject.this.acknowledge, var2);
        var1.writeParcelable(CaptionObject.this.mine, var2);
        var1.writeInt(CaptionObject.this.The == null ? -1 : CaptionObject.this.The.ordinal());
        var1.writeParcelable(CaptionObject.this.Tempest, var2);
        var1.writeParcelable(CaptionObject.this.i, var2);
        var1.writeFloat(CaptionObject.this.Though);
        var1.writeParcelable(CaptionObject.this.thiss, var2);
        var1.writeParcelable(CaptionObject.this.madness, var2);
        var1.writeTypedList(CaptionObject.this.yet);
        var1.writeString(CaptionObject.this.is);
        var1.writeInt(CaptionObject.this.method);
        var1.writeByte((byte)(CaptionObject.this.in ? 1 : 0));
        var1.writeByte((byte)(CaptionObject.this.t ? 1 : 0));
        var1.writeByte((byte)(CaptionObject.this.Hamlet ? 1 : 0));
        var1.writeInt(CaptionObject.this.II);
        var1.writeInt(CaptionObject.this.ii);
        var1.writeInt(CaptionObject.this.What);
        var1.writeFloat(CaptionObject.this.s);
        var1.writeInt(CaptionObject.this.a);
        var1.writeFloat(CaptionObject.this.name);
        var1.writeString(CaptionObject.this.That);
        var1.writeParcelable(CaptionObject.this.which, var2);

//        SparseArray<Object> sd =CaptionObject.this.we;

//        var1.writeSparseArray();
        var1.writeList(CaptionObject.this.call);
        var1.writeInt(CaptionObject.this.rose);
        var1.writeByte((byte)(CaptionObject.this.By ? 1 : 0));
        var1.writeByte((byte)(CaptionObject.this.any ? 1 : 0));
        var1.writeParcelable(CaptionObject.this.other, var2);
        var1.writeParcelable(CaptionObject.this.word, var2);
        var1.writeInt(CaptionObject.this.would);
        var1.writeParcelable(CaptionObject.this.smell, var2);
        var1.writeParcelable(CaptionObject.this.as, var2);
        var1.writeString(CaptionObject.this.sweet);
        var1.writeInt(CaptionObject.this.Romeo);
        var1.writeFloat(CaptionObject.this.Juliet);
        var1.writeFloat(CaptionObject.this.b);
        var1.writeParcelable(CaptionObject.this.c, var2);
        var1.writeByte((byte)(CaptionObject.this.d ? 1 : 0));
        var1.writeByte((byte)(CaptionObject.this.and ? 1 : 0));
        var1.writeFloat(CaptionObject.this.be);
    }

    protected CaptionObject(Parcel var1) {
        CaptionObject.this.The = CaptionObject.CaptionType.sub;
        CaptionObject.this.Tempest = new Point(1, 1);
        CaptionObject.this.i = new RectF();
        CaptionObject.this.Though = 1.0F;
        CaptionObject.this.thiss = new RectF(0.3F, 0.3F, 0.6F, 0.7F);
        CaptionObject.this.be = 1.0F;
        CaptionObject.this.madness = new Rect((int)(CaptionObject.this.thiss.left * 640.0F), (int)(CaptionObject.this.thiss.top * 640.0F), (int)(CaptionObject.this.thiss.right * 640.0F), (int)(CaptionObject.this.thiss.bottom * 640.0F));
        CaptionObject.this.yet = new ArrayList();
        CaptionObject.this.method = 1;
        CaptionObject.this.in = false;
        CaptionObject.this.t = false;
        CaptionObject.this.Hamlet = false;
        CaptionObject.this.II = -1;
        CaptionObject.this.ii = 255;
        CaptionObject.this.What = 255;
        CaptionObject.this.s = 2.0F;
        CaptionObject.this.a = 0;
        CaptionObject.this.name = 14.0F;
        CaptionObject.this.which = new RectF(0.01F, 0.01F, 0.99F, 0.99F);
        CaptionObject.this.we = new SparseArray();
        CaptionObject.this.call = new ArrayList();
        CaptionObject.this.By = false;
        CaptionObject.this.any = false;
        CaptionObject.this.other = new PointF(0.5F, 0.5F);
        CaptionObject.this.word = new Rect();
        CaptionObject.this.smell = new Rect(1, 1, 2, 2);
        CaptionObject.this.as = new RectF(0.1F, 0.1F, 0.99F, 0.99F);
        CaptionObject.this.sweet = null;
        CaptionObject.this.Romeo = 0;
        CaptionObject.this.and = false;
        CaptionObject.this.c = new Point();
        CaptionObject.this.d = false;
        CaptionObject.this.darkness = var1.readFloat();
        CaptionObject.this.I = var1.readFloat();
        CaptionObject.this.acknowledge = (CaptionAnimation)var1.readParcelable(CaptionAnimation.class.getClassLoader());
        CaptionObject.this.mine = (CaptionAnimation)var1.readParcelable(CaptionAnimation.class.getClassLoader());
        int var2 = var1.readInt();
        CaptionObject.this.The = var2 == -1 ? null : CaptionObject.CaptionType.values()[var2];
        CaptionObject.this.Tempest = (Point)var1.readParcelable(Point.class.getClassLoader());
        CaptionObject.this.i = (RectF)var1.readParcelable(RectF.class.getClassLoader());
        CaptionObject.this.Though = var1.readFloat();
        CaptionObject.this.thiss = (RectF)var1.readParcelable(RectF.class.getClassLoader());
        CaptionObject.this.madness = (Rect)var1.readParcelable(Rect.class.getClassLoader());
        CaptionObject.this.yet = var1.createTypedArrayList(CaptionLiteObject.CREATOR);
        CaptionObject.this.is = var1.readString();
        CaptionObject.this.method = var1.readInt();
        CaptionObject.this.in = var1.readByte() != 0;
        CaptionObject.this.t = var1.readByte() != 0;
        CaptionObject.this.Hamlet = var1.readByte() != 0;
        CaptionObject.this.II = var1.readInt();
        CaptionObject.this.ii = var1.readInt();
        CaptionObject.this.What = var1.readInt();
        CaptionObject.this.s = var1.readFloat();
        CaptionObject.this.a = var1.readInt();
        CaptionObject.this.name = var1.readFloat();
        CaptionObject.this.That = var1.readString();
        CaptionObject.this.which = (RectF)var1.readParcelable(RectF.class.getClassLoader());
        CaptionObject.this.we = var1.readSparseArray(FrameInfo.class.getClassLoader());
        CaptionObject.this.call = new ArrayList();
        var1.readList(CaptionObject.this.call, TimeArray.class.getClassLoader());
        CaptionObject.this.rose = var1.readInt();
        CaptionObject.this.By = var1.readByte() != 0;
        CaptionObject.this.any = var1.readByte() != 0;
        CaptionObject.this.other = (PointF)var1.readParcelable(PointF.class.getClassLoader());
        CaptionObject.this.word = (Rect)var1.readParcelable(Rect.class.getClassLoader());
        CaptionObject.this.would = var1.readInt();
        CaptionObject.this.smell = (Rect)var1.readParcelable(Rect.class.getClassLoader());
        CaptionObject.this.as = (RectF)var1.readParcelable(RectF.class.getClassLoader());
        CaptionObject.this.sweet = var1.readString();
        CaptionObject.this.Romeo = var1.readInt();
        CaptionObject.this.Juliet = var1.readFloat();
        CaptionObject.this.b = var1.readFloat();
        CaptionObject.this.c = (Point)var1.readParcelable(Point.class.getClassLoader());
        CaptionObject.this.d = var1.readByte() != 0;
        CaptionObject.this.and = var1.readByte() != 0;
        CaptionObject.this.be = var1.readFloat();
    }

    public static enum CaptionType {
        sub,
        special;

        private CaptionType() {
        }
    }
}

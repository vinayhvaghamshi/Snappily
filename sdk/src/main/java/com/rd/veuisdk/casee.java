package com.rd.veuisdk;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Bitmap.Config;
import android.os.Handler;
import android.os.Message;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.LinearLayout.LayoutParams;

import com.rd.lib.utils.CoreUtils;
import com.rd.vecore.VirtualVideo;
import com.rd.vecore.exception.InvalidStateException;
import com.rd.vecore.models.EffectInfo;
import com.rd.vecore.models.MediaObject;
import com.rd.vecore.models.Scene;
import com.rd.veuisdk.R.dimen;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.model.constt;
import com.rd.veuisdk.model.finall;
import com.rd.veuisdk.ui.AutoView;
import com.rd.veuisdk.ui.DraggedView;
import com.rd.veuisdk.ui.PriviewLayout;
import com.rd.veuisdk.ui.PriviewLinearLayout;
import com.rd.veuisdk.ui.VideoThumbNailView;
import com.rd.veuisdk.ui.DraggedView.iff;
import com.rd.veuisdk.utils.charr;
import com.rd.veuisdk.utils.intt;
import com.rd.veuisdk.utils.staticc;
import com.rd.veuisdk.utils.switchh;
import com.rd.veuisdk.videoeditor.widgets.TimelineHorizontalScrollView;

import java.util.ArrayList;

class casee {
    private String This = "SplitHandler";
    private View thing;
    private LinearLayout of;
    private Context darkness;
    private TimelineHorizontalScrollView I;
    private casee.doo acknowledge;
    private VideoThumbNailView mine;
    private FrameLayout From;
    private DraggedView The;
    private PriviewLinearLayout Tempest;
    private AutoView V;
    private View i;
    private TextView Though;
    private TextView thiss;
    private PriviewLayout be;
    private RelativeLayout madness;
    private int yet = 0;
    private iff there;
    private DisplayMetrics is;
    private com.rd.veuisdk.videoeditor.widgets.iff method;
    private boolean in;
    private int t;
    private OnClickListener Hamlet;
    private boolean II;
    private Scene ii;
    private int What;
    private int s;
    private int a;
    private Handler name;
    private int var10;

    @SuppressLint("HandlerLeak")
    public casee(Context var1, View var2, final casee.doo var3) {
        casee.this.there = new iff() {
            @SuppressLint("WrongConstant")
            public void thing() {
                if (casee.this.From.getVisibility() == 0) {
                    casee.this.From.setVisibility(8);
                }

                casee.this.mine.thing((constt) null);
                casee.this.be.This(false);
                casee.this.Tempest.This(true);
            }

            @SuppressLint("WrongConstant")
            public void This() {
                constt var1 = casee.this.mine.thing();
                if (null != var1) {
                    casee.this.mine.This(var1);
                }

                casee.this.thiss.setText(charr.This((long) casee.this.mine.acknowledge(), true, true));
                if (casee.this.From.getVisibility() == 0) {
                    casee.this.From.setVisibility(8);
                }

                casee.this.be.This(false);
                casee.this.Tempest.This(true);
                if (casee.this.mine.This().size() < 0) {
                    casee.this.thing();
                } else {
                    casee.this.I();
                    casee.this.I.postDelayed(new Runnable() {
                        public void run() {
                            int var1 = casee.this.darkness(casee.this.I.getScrollX());
                            casee.this.acknowledge.This(casee.this.This(), var1);
                            casee.this.thing(casee.this.I.getScrollX());
                        }
                    }, 200L);
                }

            }
        };
        casee.this.is = CoreUtils.getMetrics();
        casee.this.method = new com.rd.veuisdk.videoeditor.widgets.iff() {
            public void This(View var1, int var2, int var3, boolean var4) {
                int[] var5 = new int[2];
                casee.this.V.This().getLocationOnScreen(var5);
                if (var5[0] > 0) {
                    casee.this.V.setTranslationX((float) (-var2));
                }

                if (var2 == 0) {
                    casee.this.V.setTranslationX(0.0F);
                }

                if (!var4 && casee.this.II) {
                    int var6 = casee.this.darkness(var2);
                    casee.this.thing(var2);
                    if (casee.this.in) {
                        casee.this.acknowledge.of(var6);
                    }
                }

            }

            public void thing(View var1, int var2, int var3, boolean var4) {
                if (!var4 && casee.this.II) {
                    int var5 = casee.this.darkness(var2);
                    casee.this.thing(var2);
                    if (casee.this.in) {
                        casee.this.acknowledge.thing(var5);
                    }
                }

            }

            public void of(View var1, int var2, int var3, boolean var4) {
                if (!var4 && casee.this.II) {
                    int var5 = casee.this.darkness(var2);
                    casee.this.thing(var2);
                    if (casee.this.in) {
                        casee.this.acknowledge.This(var5);
                    }
                }

            }
        };
        casee.this.in = false;
        casee.this.t = 400;
        casee.this.Hamlet = new OnClickListener() {
            public void onClick(View var1) {
                casee.this.acknowledge.This(-1);
                int var4;
                if (casee.this.From()) {
                    int var2 = casee.this.I.getScrollX();
                    constt var3 = casee.this.mine.darkness(var2);
                    if (null != var3) {
                        var4 = casee.this.darkness(var2);
                        int var5 = var4 - var3.This();
                        if (var5 < 0) {
                            var5 = 0;
                        }

                        if (var5 > 400 && var3.darkness() - var3.This() - var5 > 400) {
                            var4 = (int) ((double) var3.This() + ((double) (var2 - var3.I().left) + 0.0D) / (double) var3.I().width() * (double) var3.acknowledge());
                            casee.this.mine.This(var4);
                            casee.this.I.thing(casee.this.mine.mine(), true);
                            casee.this.acknowledge.This(casee.this.This(), var4);
                            casee.this.of(0);
                            casee.this.I();
                        } else {
                            casee.this.mine();
                        }
                    }
                } else {
                    long var6 = (long) casee.this.I.of();
                    if (var6 < 400L || (long) casee.this.What - var6 < 400L) {
                        casee.this.mine();
                        return;
                    }

                    var4 = (int) var6;
                    casee.this.mine.This(var4);
                    casee.this.I.thing(casee.this.mine.mine(), true);
                    casee.this.acknowledge.This(casee.this.This(), var4);
                    casee.this.of(0);
                    casee.this.I();
                }

            }
        };
        casee.this.II = false;
        casee.this.s = 6;
        casee.this.a = 0;
        casee.this.name = new Handler() {
            @SuppressLint("WrongConstant")
            public void handleMessage(Message var1) {
                switch (var1.what) {
                    case 6:
                        int var2 = CoreUtils.getMetrics().widthPixels / 2;
                        casee.this.a = var2 - casee.this.yet;
                        casee.this.I.This(casee.this.a);
                        VirtualVideo var3 = new VirtualVideo();
                        var3.addScene(casee.this.ii);

                        try {
                            var3.build(casee.this.darkness);
                        } catch (InvalidStateException var7) {
                            var7.printStackTrace();
                        }

                        casee.this.What = switchh.This(var3.getDuration());
                        int[] var4 = casee.this.mine.This(var3, casee.this.ii);
                        casee.this.I.darkness(var4[0]);
                        casee.this.I.thing(casee.this.What);
                        LayoutParams var5 = new LayoutParams(var4[0], var4[1]);
                        var5.setMargins(casee.this.a, 0, casee.this.a, 0);
                        casee.this.mine.setLayoutParams(var5);
                        android.widget.FrameLayout.LayoutParams var6 = new android.widget.FrameLayout.LayoutParams(var5.width + var5.leftMargin + var5.rightMargin, var5.height);
                        var6.setMargins(0, 10, 0, 0);
                        casee.this.of.setLayoutParams(var6);
                        casee.this.mine.of();
                        if (intt.Though()) {
                            intt.thisss();
                            casee.this.V.This(0);
                            casee.this.V.This(false, 80, string.drag_for_split, true, 0.5D);
                            casee.this.madness.setVisibility(0);
                            casee.this.madness.setOnClickListener(new OnClickListener() {
                                public void onClick(View var1) {
                                    casee.this.madness.setVisibility(8);
                                    casee.this.V.setVisibility(8);
                                }
                            });
                        }
                    default:
                }
            }
        };
        casee.this.II = false;
        casee.this.thing = var2;
        casee.this.darkness = var1;
        casee.this.acknowledge = var3;
        casee.this.of = (LinearLayout) casee.this.thing.findViewById(id.timeline_media);
        casee.this.I = (TimelineHorizontalScrollView) casee.this.thing.findViewById(id.priview_edit_split);
        casee.this.I.This(true);
        casee.this.I.setFadingEdgeLength(0);
        casee.this.yet = casee.this.darkness.getResources().getDimensionPixelSize(dimen.split_thumb_margin);
        casee.this.I.setHorizontalFadingEdgeEnabled(false);
        casee.this.I.setHorizontalScrollBarEnabled(false);
        casee.this.mine = (VideoThumbNailView) casee.this.thing.findViewById(id.split_videoview);
        casee.this.madness = (RelativeLayout) casee.this.thing.findViewById(id.rlSplitScreen);
        casee.this.From = (FrameLayout) casee.this.thing.findViewById(id.thelinearDraggedLayout);
        casee.this.The = (DraggedView) casee.this.thing.findViewById(id.dragged_info_trash_View);
        casee.this.Tempest = (PriviewLinearLayout) casee.this.thing.findViewById(id.the_priview_layout_content);
        casee.this.be = (PriviewLayout) casee.this.thing.findViewById(id.mroot_priview_layout);
        casee.this.i = casee.this.thing.findViewById(id.split_layout);
        casee.this.thiss = (TextView) casee.this.thing.findViewById(id.tvEnd);
        casee.this.Though = (TextView) casee.this.thing.findViewById(id.split_item_progress);
        casee.this.V = (AutoView) casee.this.thing.findViewById(id.split_first_dialog);
        casee.this.thing.findViewById(id.prepare_split).setOnClickListener(casee.this.Hamlet);
        casee.this.thing.findViewById(id.public_menu_sure).setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                ArrayList var2 = casee.this.This();
                if (null != var2 && var2.size() >= 1) {
                    var3.This(var2);
                } else {
                    var3.This();
                }

                casee.this.acknowledge();
            }
        });
        casee.this.thing.findViewById(id.public_menu_cancel).setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                var3.This();
                casee.this.acknowledge();
            }
        });
        casee.this.I.This(casee.this.method);
        casee.this.I.This(new com.rd.veuisdk.videoeditor.widgets.doo() {
            public void This() {
                if (casee.this.in) {
                    var3.thing();
                    casee.this.thing(casee.this.I.getScrollX());
                }

            }

            public void thing() {
                int var1 = casee.this.I.getScrollX();
                casee.this.thing(var1);
                int var2 = casee.this.darkness(var1);
                var3.of(var2);
            }

            public void of() {
                casee.this.thing(casee.this.I.getScrollX());
                casee.this.I.thing();
            }
        });
        casee.this.I.This(new com.rd.veuisdk.videoeditor.widgets.TimelineHorizontalScrollView.doo() {
            @SuppressLint("WrongConstant")
            public void This(int var1, int var2) {
                if (casee.this.From()) {
                    casee.this.The.This(casee.this.there);
                    int var3 = casee.this.mine.This().size();
                    if (var3 <= 1) {
                        switchh.This(casee.this.I.getContext(), string.last_split_cannt_del);
                    } else {
                        casee.this.acknowledge.This(casee.this.I.of());
                        casee.this.Tempest.This(false);
                        casee.this.be.This(true);
                        constt var4 = null;
                        int var5 = var1 - casee.this.I.This();
                        int var6 = var1 - casee.this.I.This();

                        int var7;
                        Rect var9;
                        int var11;
                        for (var7 = 0; var7 < var3; ++var7) {
                            constt var8 = (constt) casee.this.mine.This().get(var7);
                            var9 = var8.I();
                            var10 = var9.left - casee.this.I.getScrollX();
                            var11 = var9.right - casee.this.I.getScrollX();
                            if (var10 < var5 && var6 < var11) {
                                var4 = var8;
                                break;
                            }
                        }

                        if (null != var4) {
                            casee.this.From.setVisibility(0);
                            var7 = -casee.this.I.This() + casee.this.I.getScrollX();
                            Rect var22 = var4.I();
                            var9 = new Rect(var7 - 2, var22.top - 5, CoreUtils.getMetrics().widthPixels + var7 + 2, var22.bottom + 5);
                            boolean var23 = false;
                            var11 = casee.this.mine.This(var4.This(), var4);
                            int var12 = casee.this.is.widthPixels / 3 * 2;
                            int var13 = var4.I().width();
                            if (var13 > var12) {
                                int var14 = casee.this.is.widthPixels / 2;
                                int var15 = casee.this.I.getScrollX() + var1;
                                if (var1 > var14) {
                                    var11 = Math.min(var15, var4.I().right) - var12;
                                } else {
                                    var11 = Math.min(Math.max(var4.I().left, var15 - var12 / 2), var4.I().right - var12);
                                }
                            }

                            final Bitmap var24;
                            if (var9.left < var22.left && var22.right < var9.right) {
                                var10 = var22.left - casee.this.I.getScrollX() + casee.this.I.This();
                                var24 = casee.this.This(var11, var4);
                            } else {
                                var10 = var1 - var11;
                                if (var10 < 0) {
                                    var10 = 0;
                                }

                                var24 = casee.this.This(var11, var4);
                            }

                            int[] var25 = new int[2];
                            casee.this.I.getLocationOnScreen(var25);
                            int[] var16 = new int[2];
                            View var17 = casee.this.thing.findViewById(id.rlPreview);
                            var17.getLocationOnScreen(var16);
                            final int var18 = var25[1] - var16[1];
                            casee.this.mine.thing(var4);
                            final int var21 = var17.getHeight() / 2;
                            casee.this.The.postDelayed(new Runnable() {
                                public void run() {
                                    casee.this.The.This(true);
                                    casee.this.The.This(var21);
                                    casee.this.The.This(var24, var10, var18, var10 + var24.getWidth(), var18 + var24.getHeight());
                                }
                            }, 200L);
                        }

                    }
                }
            }
        });
    }

    private Bitmap This(int var1, constt var2) {
        boolean var3 = false;
        int var4 = staticc.thing;
        ArrayList var5 = var2.mine();
        int var17 = var2.I().width();
        int var6 = casee.this.is.widthPixels / 3 * 2;
        int var7 = Math.min(var6, var17);
        Bitmap var8 = Bitmap.createBitmap(var7, var4, Config.ARGB_8888);
        Canvas var9 = new Canvas(var8);
        Bitmap var10 = null;
        Rect var11 = new Rect();
        int var13 = var5.size();

        for (int var14 = 0; var14 < var13; ++var14) {
            finall var12 = (finall) var5.get(var14);
            var10 = casee.this.mine.This((Integer) var12.This);
            if (null != var10 && !var10.isRecycled()) {
                var11.set(var12.of.left - var1, var12.of.top, var12.of.right - var1, var12.of.bottom);
                if (var11.left < var7) {
                    if (var11.right > var7) {
                        int var15 = var11.right - var7;
                        var11.set(var11.left, var11.top, var11.right - var15, var11.bottom);
                        Rect var16 = new Rect(var12.thing.left, var12.thing.top, var12.thing.right - var15, var12.thing.bottom);
                        var9.drawBitmap(var10, var16, var11, (Paint) null);
                    } else {
                        var9.drawBitmap(var10, var12.thing, var11, (Paint) null);
                    }
                }
            }
        }

        var9.save();
        return var8;
    }

    private void I() {
        Rect var1 = casee.this.mine.I();
        casee.this.I.darkness(var1.right);
        casee.this.I.thing(casee.this.mine.acknowledge());
        LayoutParams var2 = new LayoutParams(var1.right, staticc.thing);
        var2.setMargins(casee.this.a, 0, casee.this.a, 0);
        casee.this.mine.setLayoutParams(var2);
        android.widget.FrameLayout.LayoutParams var3 = new android.widget.FrameLayout.LayoutParams(var2.width + var2.leftMargin + var2.rightMargin, var2.height);
        var3.setMargins(0, 3, 0, 0);
        casee.this.of.setLayoutParams(var3);
    }

    private void thing(int var1) {
        boolean var2 = false;
        int var4;
        if (casee.this.From()) {
            constt var3 = casee.this.mine.darkness(var1);
            if (null != var3) {
                var4 = casee.this.thing(var3, var1);
            } else {
                var4 = 0;
            }
        } else {
            var4 = casee.this.I.of();
        }

        casee.this.of(var4);
    }

    private void of(int var1) {
        casee.this.Though.setText("+" + charr.thing((long) var1));
    }

    private int darkness(int var1) {
        if (casee.this.From()) {
            constt var2 = casee.this.mine.darkness(var1);
            return null != var2 ? casee.this.This(var2, var1) : 0;
        } else {
            return casee.this.I.of();
        }
    }

    private int This(constt var1, int var2) {
        int var3 = casee.this.thing(var1, var2) + var1.This();
        return Math.max(var3, Math.min(var3, var1.darkness()));
    }

    private int thing(constt var1, int var2) {
        int var3 = (int) (((double) (var2 - var1.I().left) + 0.0D) / (double) var1.I().width() * (double) var1.acknowledge());
        return Math.max(var3, Math.min(var3, var1.acknowledge()));
    }

    public ArrayList<MediaObject> This() {
        ArrayList var1 = new ArrayList();
        int var3 = casee.this.mine.This().size();
        MediaObject var4 = (MediaObject) casee.this.ii.getAllMedia().get(0);
        ArrayList var5 = var4.getEffectInfos();
        EffectInfo var6 = var5 != null && var5.size() != 0 ? (EffectInfo) var5.get(0) : null;

        for (int var7 = 0; var7 < var3; ++var7) {
            MediaObject var8 = var4.clone();
            constt var2 = (constt) casee.this.mine.This().get(var7);
            var8.setSpeed(var4.getSpeed());
            float var9 = switchh.This(var2.thing());
            float var10 = switchh.This(var2.of());
            var8.setTimeRange(var9, var10);
            if (null != var6 && var6.getFilterId() != -1) {
                EffectInfo var11 = var6.clone();
                var11.setTimeRange(0.0F, var8.getDuration());
                ArrayList var12 = new ArrayList();
                var12.add(var11);
                var8.setEffectInfos(var12);
            } else {
                var8.setEffectInfos((ArrayList) null);
            }

            var1.add(var8);
        }

        return var1;
    }

    public void This(boolean var1) {
        casee.this.in = var1;
    }

    public boolean thing() {
        casee.this.Tempest.This(true);
        casee.this.acknowledge();
        return true;
    }

    @SuppressLint("WrongConstant")
    private void acknowledge() {
        casee.this.mine.darkness();
        casee.this.i.setVisibility(8);
        casee.this.Tempest.This(true);
        casee.this.I.This(0, true);
        casee.this.II = false;
        System.gc();
        System.runFinalization();
    }

    private void mine() {
        float var1 = 0.4F;
        String var2 = casee.this.darkness.getString(string.split_duration_less_than, new Object[]{var1});
        switchh.thing(casee.this.darkness, var2);
    }

    private boolean From() {
        return casee.this.mine.This().size() >= 1;
    }

    public boolean of() {
        return casee.this.II;
    }

    @SuppressLint("WrongConstant")
    public void This(Scene var1) {
        casee.this.i.setVisibility(0);
        casee.this.ii = var1;
        casee.this.thiss.setText(charr.This((long) switchh.This(casee.this.ii.getDuration()), true, true));
        casee.this.This(true);
        casee.this.II = true;
        casee.this.I.of(true);
        casee.this.of(0);
        casee.this.name.obtainMessage(6).sendToTarget();
    }

    public void This(int var1) {
        if (casee.this.mine.This().size() > 0) {
            constt var2 = casee.this.mine.thing(var1);
            if (null != var2) {
                casee.this.of(Math.max(var1 - var2.This(), 0));
                double var3 = ((double) (var1 - var2.This()) + 0.0D) / (double) var2.acknowledge();
                int var5 = (int) ((double) var2.I().width() * var3);
                int var6 = var2.I().left + var5;
                casee.this.I.This(var6, true);
            }
        } else {
            casee.this.I.of(var1);
            casee.this.of(var1);
        }

    }

    public void darkness() {
        casee.this.I.This(0, true);
        casee.this.of(0);
    }

    interface doo {
        void of(int var1);

        void This(int var1);

        void thing(int var1);

        void This(ArrayList<MediaObject> var1);

        void This();

        void This(ArrayList<MediaObject> var1, int var2);

        void thing();
    }
}

package com.rd.veuisdk.fragment;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.DialogInterface.OnClickListener;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.AdapterView.OnItemClickListener;

import com.rd.vecore.VirtualVideo;
import com.rd.vecore.models.MediaObject;
import com.rd.vecore.models.MediaType;
import com.rd.vecore.models.Scene;
import com.rd.vecore.models.Transition;
import com.rd.vecore.models.TransitionType;
import com.rd.veuisdk.SelectMediaActivity;
import com.rd.veuisdk.SortMediaActivity;
import com.rd.veuisdk.tryy;
import com.rd.veuisdk.R.dimen;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.dooo.neww;
import com.rd.veuisdk.dooo.neww.doo;
import com.rd.veuisdk.manager.UIConfiguration;
import com.rd.veuisdk.model.VideoOb;
import com.rd.veuisdk.ui.DraggableAddGridView;
import com.rd.veuisdk.ui.DraggedTrashLayout;
import com.rd.veuisdk.ui.DraggedView;
import com.rd.veuisdk.ui.ExtListItemView;
import com.rd.veuisdk.ui.PriviewLayout;
import com.rd.veuisdk.ui.DraggableGridView.intt;
import com.rd.veuisdk.ui.DraggedView.iff;
import com.rd.veuisdk.utils.returnn;
import com.rd.veuisdk.utils.switchh;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class floatt extends forr {
    private neww acknowledge;
    private boolean mine;
    private ArrayList<Scene> From = new ArrayList();
    private Scene The;
    private DraggableAddGridView Tempest;
    private tryy V;
    private UIConfiguration i;
    private OnItemClickListener Though;
    private int thiss;
    private intt be;
    private iff madness;
    private PriviewLayout yet;
    private DraggedTrashLayout there;
    private DraggedView is;
    private int method;
    private int in;
    private int t;
    private doo Hamlet;
    private com.rd.veuisdk.ui.DraggableAddGridView.iff II;

    public floatt() {
        floatt.this.Though = new OnItemClickListener() {
            private long thing;

            public void onItemClick(AdapterView<?> var1, View var2, int var3, long var4) {
                if (SystemClock.uptimeMillis() - this.thing >= 1000L) {
                    this.thing = SystemClock.uptimeMillis();
                    if (!floatt.this.mine) {
                        floatt.this.of(var3);
                    }

                    floatt.this.mine = false;
                    floatt.this.This(var3, false);
                }
            }
        };
        floatt.this.thiss = -1;
        floatt.this.be = new intt () {
            @SuppressLint("WrongConstant")
            public void This (int var1, final View var2){
                floatt.this.is.This(( iff)null);
                floatt.this.is.This((com.rd.veuisdk.ui.DraggedView. doo)null);
                floatt.this.mine = true;
                floatt.this.of(var1);
                if (null != floatt.this.V.Though() && floatt.this.V.I()) {
                    floatt.this.V.thing();
                }

                ExtListItemView var3 = (ExtListItemView) var2.findViewById(id.ivItemExt);
                if (null != var3) {
                    floatt.this.thiss = var1;
                    final Bitmap var4 = com.rd.veuisdk.utils. tryy.This(var3.This(), var3.getWidth() + 16, var3.getHeight() + 9);
                    floatt.this.yet.This(true);
                    if (null != var4) {
                        floatt.this.is.This(floatt.this.madness);
                        floatt.this.there.setVisibility(0);
                        final int[] var5 = new int[2];
                        var2.getLocationOnScreen(var5);
                        int[] var6 = new int[2];
                        View var7 = floatt.this.yet.findViewById(id.rlPreviewLayout);
                        var7.getLocationOnScreen(var6);
                        final int var8 = var5[1] - var6[1];
                        final int var9 = var7.getHeight() / 2;
                        floatt.this.is.postDelayed(new Runnable() {
                            public void run() {
                                floatt.this.is.This(var9);
                                floatt.this.is.This(var4, var5[0], var8, var5[0] + var4.getWidth(), var8 + var4.getHeight());
                            }
                        }, 50L);
                        floatt.this.is.This(new com.rd.veuisdk.ui.DraggedView. doo () {
                            public void This ( int var1, int var2x){
                                if (var2x - var9 > 0 && var2x < var8 + var2.getHeight()) {
                                    floatt.this.Tempest.darkness(var1, var2x - var8);
                                }

                            }
                        });
                    }
                }

            }

            public void This () {
            }
        } ;
        floatt.this.madness = new iff () {
            @SuppressLint("WrongConstant")
            public void This () {
                if (floatt.this.thiss != -1) {
                    if (floatt.this.there.getVisibility() == 0) {
                        floatt.this.there.setVisibility(8);
                    }

                    floatt.this.yet.This(false);
                    floatt.this.method = floatt.this.thiss;
                    floatt.this.Tempest.Tempest();
                    floatt.this.yet.post(new Runnable() {
                        public void run() {
                            floatt.this.thiss = -1;
                            floatt.this.of();
                        }
                    });
                }

            }

            @SuppressLint("WrongConstant")
            public void thing () {
                if (floatt.this.there.getVisibility() == 0) {
                    floatt.this.there.setVisibility(8);
                }

                floatt.this.yet.This(false);
                floatt.this.yet.post(new Runnable() {
                    public void run() {
                        floatt.this.Tempest.V();
                        floatt.this.darkness();
                    }
                });
            }
        } ;
        floatt.this.method = 0;
        floatt.this.in = -1;
        floatt.this.t = 13;
        floatt.this.Hamlet = new doo () {
            public void This ( int var1){
                if (floatt.this.acknowledge.getCount() == 1) {
                    int var2 = string.just_only_one_scene;

                    try {
                        Scene var3 = floatt.this.acknowledge.of(0);
                        if (null != var3) {
                            List var4 = var3.getAllMedia();
                            if (null != var4 && var4.size() >= 1) {
                                MediaType var5 = ((MediaObject) var4.get(0)).getMediaType();
                                if (var5 == MediaType.MEDIA_VIDEO_TYPE) {
                                    var2 = string.just_only_one_video;
                                } else if (var5 == MediaType.MEDIA_IMAGE_TYPE) {
                                    var2 = string.just_only_one_image;
                                }
                            }
                        }
                    } catch (Exception var6) {
                        var6.printStackTrace();
                    }

                    returnn.This(floatt.this.getContext(), (String) null, floatt.this.getString(var2), 0);
                } else {
                    floatt.this.thing(3).show();
                }

            }

            public boolean thing ( int var1){
                if (var1 >= floatt.this.From.size()) {
                    return false;
                } else {
                    MediaObject var2 = (MediaObject) ((Scene) floatt.this.From.get(var1)).getAllMedia().get(0);
                    VideoOb var3 = (VideoOb) var2.getTag();
                    if (var3 == null) {
                        return false;
                    } else {
                        return var3.From == 1;
                    }
                }
            }
        } ;
        floatt.this.II = new com.rd.veuisdk.ui.DraggableAddGridView. iff () {
            public void This ( int var1){
                floatt.this.in = var1 + 1;
                floatt.this.This(true);
                floatt.this.acknowledge.thing(-1);
                floatt.this.This(var1, true);
            }

            public void thing ( int var1){
                if (var1 == 1) {
                    floatt.this.in = -1;
                    int var2 = floatt.this.I();
                    if (var2 == 0) {
                        returnn.This(floatt.this.getContext(), (String) null, floatt.this.getString(string.media_un_exceed_num, new Object[]{floatt.this.i.mediaCountLimit}), 0);
                    } else {
                        SelectMediaActivity.This(floatt.this.getContext(), true, true, var2, 2);
                    }
                } else if (var1 == 2) {
                    Intent var3 = new Intent();
                    var3.setClass(floatt.this.getContext(), SortMediaActivity.class);
                    var3.putExtra("intent_extra_scene", floatt.this.From);
                    floatt.this.startActivityForResult(var3, 13);
                }

            }

            public void This (ArrayList < Scene > var1,int var2){
                floatt.this.From = var1;
                floatt.this.of(var2);
            }
        } ;
    }

    public void onAttach(Activity var1) {
        super.onAttach(var1);
        floatt.this.V = ( tryy)var1;
    }

    @Nullable
    public View onCreateView(LayoutInflater var1, @Nullable ViewGroup var2, Bundle var3) {
        floatt.this.of = var1.inflate(layout.fragment_part_edit, (ViewGroup) null);
        floatt.this.thing();
        floatt.this.Tempest.This(floatt.this.From);
        floatt.this.Tempest.of(true);
        floatt.this.I(floatt.this.method);
        return floatt.this.of;
    }

    @SuppressLint("RestrictedApi")
    public void onCreate(Bundle var1) {
        super.onCreate(var1);
        floatt.this.acknowledge = new neww (floatt.this.getContext(), floatt.this.getLayoutInflater(var1));
        floatt.this.acknowledge.This(floatt.this.Hamlet);
        Iterator var2 = floatt.this.From.iterator();

        while (var2.hasNext()) {
            Scene var3 = (Scene) var2.next();
            floatt.this.acknowledge.thing(var3);
        }

        floatt.this.darkness();
    }

    public void This(UIConfiguration var1) {
        floatt.this.i = var1;
    }

    private void This(int var1, boolean var2) {
        float var3 = 0.0F;
        if (var2) {
            ++var1;
        }

        for (int var4 = 0; var4 < var1; ++var4) {
            Scene var5 = (Scene) floatt.this.From.get(var4);
            Transition var6 = var5.getTransition();
            var3 += var5.getDuration();
            if (var6 != null && floatt.this.darkness(var4 + 1)) {
                if (var6.getType() != TransitionType.TRANSITION_NULL && var6.getType() != TransitionType.TRANSITION_BLINK_BLACK && var6.getType() != TransitionType.TRANSITION_BLINK_WHITE) {
                    var3 -= var6.getDuration();
                    if (!var2 && var4 == var1 - 1) {
                        var3 += var6.getDuration();
                    }
                } else if (var4 == var1 - 1) {
                    if (var2) {
                        var3 -= var6.getDuration();
                    } else {
                        var3 += var6.getDuration();
                    }
                }
            }
        }

        if (var2) {
            var3 -= 0.1F;
        } else {
            var3 += 0.1F;
        }

        if (var3 < 0.0F) {
            var3 = 0.0F;
        }

        if (var1 == 0) {
            var3 = 0.0F;
        }

        floatt.this.This(var3);
    }

    private void This(float var1) {
        if (null != floatt.this.V.thisss ()){
            floatt.this.V.thing( switchh.This(var1));
        }

    }

    private void of(int var1) {
        floatt.this.method = var1;
        floatt.this.in = -1;
        floatt.this.Tempest.The();
        floatt.this.acknowledge.thing(floatt.this.method);
        floatt.this.This();
    }

    public void onActivityResult(int var1, int var2, Intent var3) {
        super.onActivityResult(var1, var2, var3);
        ArrayList var4 = var3.getParcelableArrayListExtra("extra_media_list");
        int var5 = var4.size();

        for (int var6 = 0; var6 < var5; ++var6) {
            MediaObject var7 = (MediaObject) var4.get(var6);
            int var8 = floatt.this.From.size();
            Scene var9 = VirtualVideo.createScene();
            var9.addMedia(var7);
            floatt.this.acknowledge.This(var8, var9);
            floatt.this.From.add(var8, var9);
        }

        floatt.this.V.This(false);
        floatt.this.Tempest.post(new Runnable() {
            public void run() {
                floatt.this.I(floatt.this.method);
            }
        });
    }

    private void This() {
        floatt.this.The = floatt.this.acknowledge.of(floatt.this.method);
        if (null == floatt.this.The) {
            Log.e(floatt.this.thing, "onListViewItemSelected:  mCurrentScene is null");
        } else {
            MediaObject var1 = (MediaObject) floatt.this.The.getAllMedia().get(0);
            floatt.this.This(false);
        }
    }

    private void thing() {
        floatt.this.Tempest = (DraggableAddGridView) floatt.this.This(id.gridVideosDstArray);
        floatt.this.Tempest.This(floatt.this.be);
        floatt.this.Tempest.This(floatt.this.Though);
        floatt.this.Tempest.This(floatt.this.II);
        floatt.this.Tempest.This(dimen.priview_item_width_plus, dimen.priview_item_height_plus);
        floatt.this.Tempest.This(true);
    }

    private boolean darkness(int var1) {
        if (var1 >= 1 && var1 <= floatt.this.From.size() - 1) {
            Scene var2 = (Scene) floatt.this.From.get(var1 - 1);
            Scene var3 = (Scene) floatt.this.From.get(var1);
            return var2.getDuration() >= 0.5F && var3.getDuration() >= 0.5F;
        } else {
            return false;
        }
    }

    private void of() {
        Scene var1 = floatt.this.acknowledge.of(floatt.this.method);
        floatt.this.acknowledge.of(var1);
        floatt.this.From.remove(floatt.this.method);
        int var2 = floatt.this.From.size();
        if (floatt.this.method >= var2) {
            floatt.this.method = var2 - 1;
        }

        floatt.this.I(floatt.this.method);
        floatt.this.darkness();
    }

    protected Dialog thing(int var1) {
        Dialog var2 = null;
        String var3 = null;
        if (var1 == 3) {
            var3 = floatt.this.getString(string.remove_item);
            var2 = returnn.This(floatt.this.getContext(), "", var3, floatt.this.getString(string.no), new OnClickListener() {
                public void onClick(DialogInterface var1, int var2) {
                }
            }, floatt.this.getString(string.yes), new OnClickListener() {
                public void onClick(DialogInterface var1, int var2) {
                    floatt.this.of();
                }
            });
        }

        return var2;
    }

    private void I(int var1) {
        floatt.this.Tempest.This(floatt.this.acknowledge);
        floatt.this.The = floatt.this.acknowledge.of(floatt.this.method);
        int var2 = floatt.this.From.size();
        if (floatt.this.in >= var2) {
            floatt.this.in = var2 - 1;
        }

        if (floatt.this.in != -1 && floatt.this.in != 0) {
            floatt.this.Tempest.acknowledge(floatt.this.in - 1);
            floatt.this.This(true);
            floatt.this.acknowledge.thing(-1);
        } else {
            floatt.this.of(var1);
        }

    }

    public void This(ArrayList<Scene> var1) {
        floatt.this.From = var1;
    }

    public void This(View var1) {
        floatt.this.yet = (PriviewLayout) var1;
        floatt.this.there = (DraggedTrashLayout) var1.findViewById(id.thelinearDraggedLayout);
        floatt.this.is = (DraggedView) var1.findViewById(id.dragged_info_trash_View);
    }

    private void darkness() {
        floatt.this.V.This(false);
    }

    private void This(boolean var1) {
    }

    private int I() {
        return floatt.this.i.mediaCountLimit > 0 ? floatt.this.i.mediaCountLimit - floatt.this.From.size() : -1;
    }
}

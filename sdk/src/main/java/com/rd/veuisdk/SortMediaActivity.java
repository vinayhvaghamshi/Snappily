package com.rd.veuisdk;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.DialogInterface.OnClickListener;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.TextView;
import android.widget.AdapterView.OnItemClickListener;
import com.rd.vecore.VirtualVideo;
import com.rd.vecore.exception.InvalidArgumentException;
import com.rd.vecore.models.MediaObject;
import com.rd.vecore.models.MediaType;
import com.rd.vecore.models.Scene;
import com.rd.veuisdk.R.color;
import com.rd.veuisdk.R.dimen;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.dooo.neww;
import com.rd.veuisdk.dooo.neww.doo;
import com.rd.veuisdk.model.ExtPicInfo;
import com.rd.veuisdk.model.VideoOb;
import com.rd.veuisdk.ui.DraggableGridView;
import com.rd.veuisdk.ui.DraggedTrashLayout;
import com.rd.veuisdk.ui.DraggedView;
import com.rd.veuisdk.ui.ExtListItemView;
import com.rd.veuisdk.ui.PriviewLayout;
import com.rd.veuisdk.ui.PriviewLinearLayout;
import com.rd.veuisdk.ui.DraggableGridView.intt;
import com.rd.veuisdk.ui.DraggedView.iff;
import com.rd.veuisdk.utils.returnn;
import com.rd.veuisdk.utils.tryy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class SortMediaActivity extends BaseActivity {
    private neww This;
    private int thing;
    private ArrayList<Scene> of;
    private final int darkness = 1;
    private DraggableGridView I;
    private DraggedView acknowledge;
    private DraggedTrashLayout mine;
    private PriviewLinearLayout From;
    private PriviewLayout The;
    private OnItemClickListener Tempest;
    private doo V;
    private  int i;
    private intt Though;
    private iff thiss;
    private BroadcastReceiver be;

    public SortMediaActivity() {
        SortMediaActivity.this.Tempest = new OnItemClickListener() {
            public void onItemClick(AdapterView<?> var1, View var2, int var3, long var4) {
                if (var3 == SortMediaActivity.this.This.getCount() - 1) {
                    if (SdkEntry.getSdkService().of().useCustomAlbum) {
                        SdkEntryHandler.This().thing(SortMediaActivity.this);
                    } else {
                        int var6 = SdkEntry.getSdkService().of().mediaCountLimit;
                        int var7 = var6 > 0 ? var6 - SortMediaActivity.this.of.size() : -1;
                        if (var7 == 0) {
                            SortMediaActivity.this.onToast(SortMediaActivity.this.getString(string.media_un_exceed_num, new Object[]{var6}));
                        } else {
                            SelectMediaActivity.This(SortMediaActivity.this, false, var7, 1);
                        }
                    }
                } else {
                    SortMediaActivity.this.thing = var3;
                    SortMediaActivity.this.This.thing(var3);
                }

            }
        };
        SortMediaActivity.this.V = new doo() {
            public void This(int var1) {
                if (SortMediaActivity.this.This.getCount() == 2) {
                    Scene var2 = SortMediaActivity.this.This.of(SortMediaActivity.this.thing);
                    int var3 = string.just_only_one_image;
                    List var4 = var2.getAllMedia();
                    if (null != var4 && var4.size() >= 0 && ((MediaObject)var4.get(0)).getMediaType() == MediaType.MEDIA_VIDEO_TYPE) {
                        var3 = string.just_only_one_video;
                    }

                    returnn.This(SortMediaActivity.this, (String)null, SortMediaActivity.this.getString(var3), 0);
                } else {
                    SortMediaActivity.this.thing();
                }

            }

            public boolean thing(int var1) {
                VideoOb var2 = (VideoOb)((MediaObject)SortMediaActivity.this.This.of(var1).getAllMedia().get(0)).getTag();
                return var2.From == 1;
            }
        };
        SortMediaActivity.this.i = 1;
        SortMediaActivity.this.Though = new intt() {
            @SuppressLint("WrongConstant")
            public void This(int var1, View var2) {
                if (var1 != SortMediaActivity.this.This.getCount() - 1) {
                    SortMediaActivity.this.acknowledge.This((iff)null);
                    SortMediaActivity.this.acknowledge.This((com.rd.veuisdk.ui.DraggedView.doo)null);
                    ExtListItemView var3 = (ExtListItemView)var2.findViewById(id.ivItemExt);
                    if (null != var3) {
                        final Bitmap var4 = tryy.This(var3.This(), var3.getWidth() + 16, var3.getHeight() + 9);
                        SortMediaActivity.this.From.This(false);
                        SortMediaActivity.this.The.This(true);
                        if (null != var4) {
                            SortMediaActivity.this.acknowledge.This(SortMediaActivity.this.thiss);
                            SortMediaActivity.this.mine.setVisibility(0);
                            final int[] var5 = new int[2];
                            var2.getLocationOnScreen(var5);
                            int[] var6 = new int[2];
                            SortMediaActivity.this.The.getLocationOnScreen(var6);
                            final int var7 = var5[1] - var6[1];
                            SortMediaActivity.this.acknowledge.postDelayed(new Runnable() {
                                public void run() {
                                    SortMediaActivity.this.acknowledge.This(0);
                                    SortMediaActivity.this.acknowledge.This(var4, var5[0], var7, var5[0] + var4.getWidth(), var7 + var4.getHeight());
                                }
                            }, 50L);
                            SortMediaActivity.this.acknowledge.This(new com.rd.veuisdk.ui.DraggedView.doo() {
                                public void This(int var1, int var2) {
                                    SortMediaActivity.this.I.darkness(var1, var2);
                                }
                            });
                        }

                        SortMediaActivity.this.This.thing(var1);
                    }

                }
            }

            public void This() {
                SortMediaActivity.this.acknowledge.This();
            }
        };
        SortMediaActivity.this.thiss = new iff() {
            public void This() {
            }

            @SuppressLint("WrongConstant")
            public void thing() {
                if (SortMediaActivity.this.mine.getVisibility() == 0) {
                    SortMediaActivity.this.mine.setVisibility(8);
                }

                SortMediaActivity.this.The.This(false);
                SortMediaActivity.this.From.This(true);
                SortMediaActivity.this.The.post(new Runnable() {
                    public void run() {
                        SortMediaActivity.this.I.From();
                    }
                });
            }
        };
        SortMediaActivity.this.be = new BroadcastReceiver() {
            public void onReceive(Context var1, Intent var2) {
                String var3 = var2.getAction();
                if (TextUtils.equals(var3, "album_customize")) {
                    final ArrayList var4 = var2.getStringArrayListExtra("media_path_list");
                    final ArrayList var5 = new ArrayList();
                    SortMediaActivity.this.I.post(new Runnable() {
                        public void run() {
                            Iterator var1 = var4.iterator();

                            while(var1.hasNext()) {
                                String var2 = (String)var1.next();
                                if (!TextUtils.isEmpty(var2)) {
                                    Scene var3 = VirtualVideo.createScene();
                                    MediaObject var4x = null;

                                    try {
                                        var4x = var3.addMedia(var2);
                                        if (var4x != null) {
                                            var4x.setTag(VideoOb.This(var4x.getMediaPath()));
                                            var5.add(var4x);
                                        }
                                    } catch (InvalidArgumentException var6) {
                                        var6.printStackTrace();
                                        SortMediaActivity.this.onToast(SortMediaActivity.this.getString(string.media_exception));
                                    }
                                }
                            }

                            if (var5.size() != 0) {
                                int var7 = var5.size();

                                for(int var8 = 0; var8 < var7; ++var8) {
                                    MediaObject var9 = (MediaObject)var5.get(var8);
                                    Scene var10 = VirtualVideo.createScene();
                                    var10.addMedia(var9);
                                    SortMediaActivity.this.of.add(var8 + SortMediaActivity.this.thing + 1, var10);
                                    SortMediaActivity.this.This.This(var8 + SortMediaActivity.this.thing + 1, var10);
                                }

                                SortMediaActivity.this.I.This(SortMediaActivity.this.This);
                                SortMediaActivity.this.This.thing(SortMediaActivity.this.thing);
                            }
                        }
                    });
                }

            }
        };
    }

    protected void onCreate(Bundle var1) {
        super.onCreate(var1);
        SortMediaActivity.this.mStrActivityPageName = SortMediaActivity.this.getString(string.preview_sort);
        SortMediaActivity.this.setContentView(layout.activity_sort_media);
        SortMediaActivity.this.of = SortMediaActivity.this.getIntent().getParcelableArrayListExtra("intent_extra_scene");
        SortMediaActivity.this.of.remove((Object)null);
        SortMediaActivity.this.This = new neww(SortMediaActivity.this, SortMediaActivity.this.getLayoutInflater());
        Iterator var2 = SortMediaActivity.this.of.iterator();

        while(var2.hasNext()) {
            Scene var3 = (Scene)var2.next();
            SortMediaActivity.this.This.thing(var3);
        }

        SortMediaActivity.this.This.thing((Scene)null);
        SortMediaActivity.this.This.This(SortMediaActivity.this.V);
        SortMediaActivity.this.This.thing(0);
        SortMediaActivity.this.This.This(true);
        SortMediaActivity.this.registerReceiver(SortMediaActivity.this.be, new IntentFilter("album_customize"));
        SortMediaActivity.this.This();
        SortMediaActivity.this.I.This(SortMediaActivity.this.of);
    }

    protected void onPause() {
        super.onPause();
    }

    protected void onResume() {
        super.onResume();
    }

    protected void onDestroy() {
        SortMediaActivity.this.unregisterReceiver(SortMediaActivity.this.be);
        super.onDestroy();
    }

    public void onBackPressed() {
        (new Handler()).post(new Runnable() {
            public void run() {
                SortMediaActivity.this.finish();
                SortMediaActivity.this.overridePendingTransition(0, 0);
            }
        });
    }

    @SuppressLint("WrongConstant")
    private void This() {
        SortMediaActivity.this.I = (DraggableGridView)SortMediaActivity.this.findViewById(id.gridSceneDstArray);
        SortMediaActivity.this.acknowledge = (DraggedView)SortMediaActivity.this.findViewById(id.draggedView);
        SortMediaActivity.this.mine = (DraggedTrashLayout)SortMediaActivity.this.findViewById(id.thelinearDraggedLayout);
        SortMediaActivity.this.From = (PriviewLinearLayout)SortMediaActivity.this.findViewById(id.priviewLayoutContent);
        SortMediaActivity.this.The = (PriviewLayout)SortMediaActivity.this.findViewById(id.rootPriviewLayout);
        SortMediaActivity.this.findViewById(id.titlebar_layout).setBackgroundResource(color.sub_menu_bgcolor);
        SortMediaActivity.this.findViewById(id.btnLeft).setVisibility(4);
        ((TextView)SortMediaActivity.this.findViewById(id.tvTitle)).setText(SortMediaActivity.this.mStrActivityPageName);
        SortMediaActivity.this.I.This(SortMediaActivity.this.Though);
        SortMediaActivity.this.I.This(SortMediaActivity.this.Tempest);
        SortMediaActivity.this.I.This(dimen.priview_item_height_plus, dimen.priview_item_height_plus);
        SortMediaActivity.this.I.This(SortMediaActivity.this.This);
        SortMediaActivity.this.I.darkness(1);
        SortMediaActivity.this.I.thing(true);
    }

    public void clickView(View var1) {
        int var2 = var1.getId();
        if (var2 == id.public_menu_cancel) {
            SortMediaActivity.this.setResult(0);
            SortMediaActivity.this.onBackPressed();
        } else if (var2 == id.public_menu_sure) {
            Intent var3 = new Intent();
            ArrayList var4 = SortMediaActivity.this.This.of();
            var4.remove(var4.size() - 1);
            var3.putExtra("intent_extra_scene", var4);
            SortMediaActivity.this.setResult(-1, var3);
            SortMediaActivity.this.onBackPressed();
        }

    }

    protected Dialog onCreateDialog(int var1) {
        Dialog var2 = null;
        if (var1 == 1) {
            var2 = returnn.This(SortMediaActivity.this, "", SortMediaActivity.this.getString(string.isdelete), SortMediaActivity.this.getString(string.no), new OnClickListener() {
                public void onClick(DialogInterface var1, int var2) {
                }
            }, SortMediaActivity.this.getString(string.yes), new OnClickListener() {
                public void onClick(DialogInterface var1, int var2) {
                    SortMediaActivity.this.thing();
                }
            });
        }

        return var2;
    }

    protected void onActivityResult(int var1, int var2, Intent var3) {
        super.onActivityResult(var1, var2, var3);
        if (var2 == -1 && var1 == 1) {
            ArrayList var4 = var3.getParcelableArrayListExtra("extra_media_list");
            int var5 = var3.getIntExtra("extra_media_objects_ext_isextpic", 0);
            int var6 = var4.size();

            for(int var7 = 0; var7 < var6; ++var7) {
                MediaObject var8 = (MediaObject)var4.get(var7);
                Scene var9 = VirtualVideo.createScene();
                var9.addMedia(var8);
                SortMediaActivity.this.of.add(var7 + SortMediaActivity.this.thing + 1, var9);
                SortMediaActivity.this.This.This(var7 + SortMediaActivity.this.thing + 1, var9);
                if (var5 == 1) {
                    SortMediaActivity.this.This(var8, var5, (ExtPicInfo)var3.getParcelableExtra("extra_ext_pic_info"));
                } else {
                    SortMediaActivity.this.This(var8, var5, (ExtPicInfo)null);
                }
            }

            SortMediaActivity.this.I.post(new Runnable() {
                public void run() {
                    SortMediaActivity.this.I.This(SortMediaActivity.this.This);
                    SortMediaActivity.this.This.thing(SortMediaActivity.this.thing);
                }
            });
        }

    }

    private void This(MediaObject var1, int var2, ExtPicInfo var3) {
        var1.setTag(new VideoOb(var1.getTrimStart(), var1.getTrimEnd(), var1.getTrimStart(), var1.getTrimEnd(), var1.getTrimStart(), var1.getTrimEnd(), var2, var3, 0));
    }

    private void thing() {
        Scene var1 = SortMediaActivity.this.This.of(SortMediaActivity.this.thing);
        SortMediaActivity.this.This.of(var1);
        SortMediaActivity.this.of.remove(SortMediaActivity.this.thing);
        SortMediaActivity.this.I.This(SortMediaActivity.this.This);
        int var2 = SortMediaActivity.this.This.getCount();
        if (SortMediaActivity.this.thing >= var2 - 1) {
            SortMediaActivity.this.thing = var2 - 2;
        }

        SortMediaActivity.this.This.thing(SortMediaActivity.this.thing);
    }
}

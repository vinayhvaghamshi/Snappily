package com.rd.veuisdk;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Build.VERSION;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager.OnPageChangeListener;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.widget.PopupWindow;
import android.widget.RadioButton;
import android.widget.TextView;

import com.rd.lib.utils.CoreUtils;
import com.rd.lib.utils.ThreadPoolUtils;
import com.rd.lib.utils.ThreadPoolUtils.ThreadPoolRunnable;
import com.rd.vecore.VirtualVideo;
import com.rd.vecore.exception.InvalidArgumentException;
import com.rd.vecore.models.MediaObject;
import com.rd.vecore.models.MediaType;
import com.rd.vecore.models.Scene;
import com.rd.vecore.models.VideoConfig;
import com.rd.veuisdk.R.color;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.ae.model.AETemplateInfo;
import com.rd.veuisdk.dooo.charr;
import com.rd.veuisdk.dooo.elsee.iff;
import com.rd.veuisdk.fragment.importt;
import com.rd.veuisdk.fragment.shortt;
import com.rd.veuisdk.fragment.thisss;
import com.rd.veuisdk.manager.UIConfiguration;
import com.rd.veuisdk.model.ExtPicInfo;
import com.rd.veuisdk.model.VideoOb;
import com.rd.veuisdk.ui.ExtViewPagerNoScroll;
import com.rd.veuisdk.utils.returnn;
import com.rd.veuisdk.utils.switchh;

import java.util.ArrayList;
import java.util.List;

public class SelectMediaActivity extends BaseActivity implements iff, com.rd.veuisdk.fragment.shortt.doo, thisss {
    private boolean This = false;
    private importt thing;
    private shortt of;
    private final int darkness = 2;
    private boolean I;
    private RadioButton acknowledge;
    private RadioButton mine;
    private ExtViewPagerNoScroll From;
    private TextView The;
    private int Tempest = 0;
    private boolean V = false;
    private int i;
    private int Though = -1;
    private UIConfiguration thiss;
    private boolean be = true;
    private boolean madness = false;
    private RecyclerView yet;
    private charr there;
    private View is;
    private int method = -1;
    private boolean in = true;
    private final int t = -1;
    private int Hamlet = -1;
    private int II = -1;
    private int ii = -1;
    private boolean What = false;
    private View s;
    private boolean a = false;
    private Runnable name;
    private AETemplateInfo mine_1;

    public SelectMediaActivity() {
    }

    static void This(Context var0, boolean var1, int var2, int var3) {
        This(var0, var1, false, var2, var3);
    }

    public static void This(Context var0, boolean var1, boolean var2, int var3, int var4) {
        Intent var5 = new Intent(var0, SelectMediaActivity.class);
        var5.putExtra("action_append", true);
        var5.putExtra("edit.addmenu.addimage", var1);
        var5.putExtra("append_max", var3);
        var5.putExtra("lottie_image", var2);
        ((Activity) var0).startActivityForResult(var5, var4);
    }

    public static void This(Context var0, boolean var1, int var2, int var3, int var4) {
        Intent var5 = new Intent(var0, SelectMediaActivity.class);
        var5.putExtra("action_append", true);
        var5.putExtra("album_only", var1);
        var5.putExtra("album_format_type", var2);
        var5.putExtra("append_max", var3);
        var5.putExtra("ae_media", true);
        ((Activity) var0).startActivityForResult(var5, var4);
    }

    public static void This(Context var0, int var1, int var2, int var3, int var4) {
        Intent var5 = new Intent(var0, SelectMediaActivity.class);
        var5.putExtra("PARAM_AE_MEDIA_detail", true);
        var5.putExtra("ae_media_pic_num", var1);
        var5.putExtra("ae_media_text_num", var2);
        var5.putExtra("ae_media_video_num", var3);
        ((Activity) var0).startActivityForResult(var5, var4);
    }

    public static void This(Context var0, int var1, int var2, int var3, AETemplateInfo mine, int var4) {
        Intent var5 = new Intent(var0, SelectMediaActivity.class);
        var5.putExtra("PARAM_AE_MEDIA_detail", true);
        var5.putExtra("ae_media_pic_num", var1);
        var5.putExtra("ae_media_text_num", var2);
        var5.putExtra("ae_media_video_num", var3);
        var5.putExtra("ae_Info", mine);
        ((Activity) var0).startActivityForResult(var5, var4);
    }

    private void mine() {
        SelectMediaActivity.this.there = new charr(SelectMediaActivity.this);
        @SuppressLint("WrongConstant") LinearLayoutManager var1 = new LinearLayoutManager(SelectMediaActivity.this, 0, false);
        SelectMediaActivity.this.yet.setLayoutManager(var1);
        SelectMediaActivity.this.is = SelectMediaActivity.this.findViewById(id.tv_media_hint);
        SelectMediaActivity.this.there.This(new com.rd.veuisdk.dooo.charr.doo() {
            @SuppressLint("WrongConstant")
            public void This(int var1) {
                if (SelectMediaActivity.this.there.getItemCount() == 0) {
                    SelectMediaActivity.this.is.setVisibility(0);
                    SelectMediaActivity.this.s.setEnabled(false);
                }

                SelectMediaActivity.this.acknowledge();
            }

            public void thing(int var1) {
                SelectMediaActivity.this.method = var1;
                if (SelectMediaActivity.this.in) {
                    MediaObject var2 = SelectMediaActivity.this.there.This(var1);
                    if (null != var2) {
                        if (var2.getMediaType() == MediaType.MEDIA_VIDEO_TYPE) {
                            TrimMediaActivity.This(SelectMediaActivity.this, var2, 989);
                        } else {
                            Object var3 = var2.getTag();
                            ExtPicInfo var4;
                            if (null != var3 && var3 instanceof VideoOb && (var4 = ((VideoOb) var3).of()) != null) {
                                ExtPhotoActivity.This(SelectMediaActivity.this, var4, 993);
                            } else {
                                Scene var5 = VirtualVideo.createScene();
                                var5.addMedia(var2);
                                CropRotateMirrorActivity.This(SelectMediaActivity.this, var5, 990);
                            }
                        }
                    }
                }

            }
        });
    }

    protected void onCreate(Bundle var1) {
        SelectMediaActivity.this.TAG = "SelectMediaActivity";
        Intent var2 = SelectMediaActivity.this.getIntent();
        SelectMediaActivity.this.What = var2.getBooleanExtra("PARAM_AE_MEDIA_detail", false);
        if (SelectMediaActivity.this.What) {
            SelectMediaActivity.this.Hamlet = var2.getIntExtra("ae_media_pic_num", -1);
            SelectMediaActivity.this.II = var2.getIntExtra("ae_media_text_num", -1);
            SelectMediaActivity.this.ii = var2.getIntExtra("ae_media_video_num", -1);
            SelectMediaActivity.this.mine_1 = (AETemplateInfo) var2.getParcelableExtra("ae_Info");
        }

        SelectMediaActivity.this.This = var2.getBooleanExtra("action_append", false);
        SelectMediaActivity.this.V = var2.getBooleanExtra("album_only", false);
        if (SelectMediaActivity.this.V) {
            SelectMediaActivity.this.in = false;
            SelectMediaActivity.this.a = false;
        } else {
            SelectMediaActivity.this.in = true;
        }

        SelectMediaActivity.this.Though = var2.getIntExtra("append_max", -1);
        SelectMediaActivity.this.thiss = SdkEntry.getSdkService().of();
        super.onCreate(var1);
        SelectMediaActivity.this.setContentView(R.layout.select_media_layout);
        SelectMediaActivity.this.yet = (RecyclerView) SelectMediaActivity.this.findViewById(id.rvCheckedMedia);
        SelectMediaActivity.this.mine();
        SelectMediaActivity.this.mStrActivityPageName = SelectMediaActivity.this.getString(string.select_medias);
        SelectMediaActivity.this.I = var2.getBooleanExtra("edit.addmenu.addimage", false);
        SelectMediaActivity.this.be = CoreUtils.hasJELLY_BEAN_MR2();
        if (var2.getBooleanExtra("ae_media", false)) {
            SelectMediaActivity.this.madness = true;
            SelectMediaActivity.this.Tempest = var2.getIntExtra("album_format_type", 0);
        } else if (var2.getBooleanExtra("lottie_image", false)) {
            SelectMediaActivity.this.Tempest = 2;
        } else if (SelectMediaActivity.this.V) {
            SelectMediaActivity.this.Tempest = var2.getIntExtra("album_format_type", -1);
        } else {
            SelectMediaActivity.this.Tempest = SelectMediaActivity.this.thiss.albumSupportFormatType;
        }

        if (SelectMediaActivity.this.V) {
            SelectMediaActivity.this.there.of(true);
        }

        if (SelectMediaActivity.this.What) {
            SelectMediaActivity.this.there.This(false);
            SelectMediaActivity.this.there.of(true);
            SelectMediaActivity.this.madness = true;
            if (SelectMediaActivity.this.ii == 0) {
                SelectMediaActivity.this.Tempest = 2;
            } else if (SelectMediaActivity.this.Hamlet == 0) {
                SelectMediaActivity.this.Tempest = 1;
            }

            SelectMediaActivity.this.V = false;
            SelectMediaActivity.this.This = true;
            SelectMediaActivity.this.in = true;
            SelectMediaActivity.this.there.of(true);
        } else {
            SelectMediaActivity.this.i = SelectMediaActivity.this.thiss.mediaCountLimit;
            if (SelectMediaActivity.this.Though > -1) {
                SelectMediaActivity.this.i = SelectMediaActivity.this.Though;
            }
        }

        if (SelectMediaActivity.this.Tempest != 0) {
            SelectMediaActivity.this.there.thing(true);
        }

        SelectMediaActivity.this.yet.setAdapter(SelectMediaActivity.this.there);
        Object var3 = SelectMediaActivity.this.getLastCustomNonConfigurationInstance();
        if (var3 != null) {
            SelectMediaActivity.this.I = (Boolean) var3;
        }

        SelectMediaActivity.this.The();
        if (VERSION.SDK_INT >= 23) {
            int var4 = SelectMediaActivity.this.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE");
            ArrayList var5 = new ArrayList();
            if (var4 != 0) {
                var5.add("android.permission.WRITE_EXTERNAL_STORAGE");
            }

            if (!var5.isEmpty()) {
                SelectMediaActivity.this.requestPermissions((String[]) var5.toArray(new String[var5.size()]), 1);
            } else {
                SelectMediaActivity.this.From();
            }
        } else {
            SelectMediaActivity.this.From();
        }

    }

    private void From() {
        SelectMediaActivity.this.From.setAdapter(new SelectMediaActivity.doo(SelectMediaActivity.this.getSupportFragmentManager()));
        if (SelectMediaActivity.this.I) {
            SelectMediaActivity.this.From.post(new Runnable() {
                public void run() {
                    SelectMediaActivity.this.acknowledge.setChecked(false);
                    SelectMediaActivity.this.mine.setChecked(true);
                    SelectMediaActivity.this.From.setCurrentItem(1, false);
                }
            });
        } else {
            SelectMediaActivity.this.acknowledge.setChecked(true);
        }

    }

    public void onRequestPermissionsResult(int var1, String[] var2, int[] var3) {
        switch (var1) {
            case 1:
                for (int var4 = 0; var4 < var2.length; ++var4) {
                    if (var3[var4] == 0) {
                        SelectMediaActivity.this.From();
                    } else {
                        returnn.This(SelectMediaActivity.this, (String) null, SelectMediaActivity.this.getString(string.permission_album_error), 0);
                        SelectMediaActivity.this.finish();
                    }
                }

                return;
            case 2:
                if (var3 != null && var3.length > 0 && SelectMediaActivity.this.name != null && var3[0] == 0) {
                    SelectMediaActivity.this.name.run();
                    SelectMediaActivity.this.name = null;
                } else {
                    returnn.This(SelectMediaActivity.this, (String) null, SelectMediaActivity.this.getString(string.permission_camera_error), 0);
                }
                break;
            default:
                super.onRequestPermissionsResult(var1, var2, var3);
        }

    }

    @SuppressLint("WrongConstant")
    private void This(MediaObject var1) {
        if (0 == SelectMediaActivity.this.is.getVisibility()) {
            SelectMediaActivity.this.is.setVisibility(8);
        }

        SelectMediaActivity.this.s.setEnabled(true);
        SelectMediaActivity.this.there.This(var1);
    }

    protected void onActivityResult(int var1, int var2, Intent var3) {
        super.onActivityResult(var1, var2, var3);
        if (var2 == -1) {
            Scene var4;
            if (var1 == 9991) {
                var4 = (Scene) var3.getParcelableExtra("intent_extra_scene");
                if (null != var4) {
                    SelectMediaActivity.this.This((MediaObject) var4.getAllMedia().get(0));
                }
            } else if (var1 == 992) {
                var4 = (Scene) var3.getParcelableExtra("intent_extra_scene");
                if (null != var4) {
                    SelectMediaActivity.this.This((MediaObject) var4.getAllMedia().get(0));
                }
            } else if (var1 == 989) {
                if (SelectMediaActivity.this.method >= 0) {
                    var4 = (Scene) var3.getParcelableExtra("intent_extra_scene");
                    if (null != var4) {
                        SelectMediaActivity.this.there.This(SelectMediaActivity.this.method, (MediaObject) var4.getAllMedia().get(0));
                    }

                    SelectMediaActivity.this.method = -1;
                }
            } else if (var1 == 990) {
                if (SelectMediaActivity.this.method >= 0) {
                    var4 = (Scene) var3.getParcelableExtra("intent_extra_scene");
                    if (null != var4) {
                        SelectMediaActivity.this.there.This(SelectMediaActivity.this.method, (MediaObject) var4.getAllMedia().get(0));
                    }

                    SelectMediaActivity.this.method = -1;
                }
            } else if (var1 == 993) {
                MediaObject var13 = (MediaObject) var3.getParcelableExtra("extra_media_objects");
                VideoOb var5 = new VideoOb(var13.getTrimStart(), var13.getTrimEnd(), var13.getTrimStart(), var13.getTrimEnd(), var13.getTrimStart(), var13.getTrimEnd(), 1, (ExtPicInfo) var3.getParcelableExtra("extra_ext_pic_info"), 0);
                var13.setTag(var5);
                if (SelectMediaActivity.this.method >= 0) {
                    SelectMediaActivity.this.there.This(SelectMediaActivity.this.method, var13);
                    SelectMediaActivity.this.method = -1;
                }
            } else if (var1 == 105) {
                ArrayList var15 = var3.getParcelableArrayListExtra("extra_media_list");
                int var14 = var3.getIntExtra("extra_media_objects_ext_isextpic", 0);
                ExtPicInfo var6 = (ExtPicInfo) var3.getParcelableExtra("extra_ext_pic_info");
                MediaObject var7 = (MediaObject) var15.get(0);
                if (null != var7) {
                    var7.setTag(new VideoOb(var7.getTrimStart(), var7.getTrimEnd(), var7.getTrimStart(), var7.getTrimEnd(), var7.getTrimStart(), var7.getTrimEnd(), var14, var6, 0));
                    SelectMediaActivity.this.This(var7);
                }
            } else if (var1 == 2) {
                if (var3.hasExtra("intent_key_picture_path")) {
                    if (SelectMediaActivity.this.Tempest == 0) {
                        SelectMediaActivity.this.This(1);
                        SelectMediaActivity.this.From.setCurrentItem(1, true);
                        SelectMediaActivity.this.of.darkness();
                        SelectMediaActivity.this.thing.thing();
                    } else if (SelectMediaActivity.this.Tempest == 2) {
                        SelectMediaActivity.this.of.darkness();
                    } else if (SelectMediaActivity.this.Tempest == 1) {
                        SelectMediaActivity.this.thing.thing();
                    }
                } else {
                    String var17 = var3.getStringExtra("intent_key_video_path");
                    if (!TextUtils.isEmpty(var17)) {
                        try {
                            VideoConfig var16 = new VideoConfig();
                            float var18 = VirtualVideo.getMediaInfo(var17, var16);
                            switchh.This(SelectMediaActivity.this, var17, switchh.This(var18), var16.getVideoWidth(), var16.getVideoHeight());
                        } catch (Exception var11) {
                        } finally {
                            if (SelectMediaActivity.this.Tempest == 0) {
                                SelectMediaActivity.this.This(0);
                                SelectMediaActivity.this.From.setCurrentItem(0, true);
                                SelectMediaActivity.this.of.darkness();
                                SelectMediaActivity.this.thing.thing();
                            } else if (SelectMediaActivity.this.Tempest == 2) {
                                SelectMediaActivity.this.of.darkness();
                            } else if (SelectMediaActivity.this.Tempest == 1) {
                                SelectMediaActivity.this.thing.thing();
                            }

                        }
                    } else {
                        Log.d(SelectMediaActivity.this.TAG, "path  is  null");
                    }
                }
            } else if (var1 == 10) {
                SelectMediaActivity.this.setResult(-1, var3);
                SelectMediaActivity.this.finish();
            }

            SelectMediaActivity.this.acknowledge();
        } else {
            if (var1 == 10) {
                SelectMediaActivity.this.setResult(0);
                SelectMediaActivity.this.finish();
            }

            if (SelectMediaActivity.this.Tempest == 2) {
                SelectMediaActivity.this.of.darkness();
            } else if (SelectMediaActivity.this.Tempest == 1) {
                SelectMediaActivity.this.thing.thing();
            } else {
                SelectMediaActivity.this.of.darkness();
                SelectMediaActivity.this.thing.thing();
            }
        }

    }

    public void finish() {
        super.finish();
        if (null != SelectMediaActivity.this.of) {
            SelectMediaActivity.this.of.of();
        }

    }

    public boolean This() {
        return SelectMediaActivity.this.madness ? SelectMediaActivity.this.madness : SdkEntry.getSdkService().of().isHideText();
    }

    public void This(com.rd.veuisdk.model.charr var1) {
        MediaObject var2 = SelectMediaActivity.this.of(var1);
        if (null != var2 && SelectMediaActivity.this.thisss()) {
            SelectMediaActivity.this.thing(var2);
        }

    }

    private void thing(MediaObject var1) {
        SelectMediaActivity.this.This(var1);
        SelectMediaActivity.this.acknowledge();
    }

    public boolean thing() {
        return SelectMediaActivity.this.a;
    }

    public boolean of() {
        return SelectMediaActivity.this.This;
    }

    private void This(int var1) {
        switch (var1) {
            case 0:
                SelectMediaActivity.this.acknowledge.setChecked(true);
                SelectMediaActivity.this.mine.setChecked(false);
                SelectMediaActivity.this.thing.This();
                break;
            case 1:
                SelectMediaActivity.this.acknowledge.setChecked(false);
                SelectMediaActivity.this.mine.setChecked(true);
                SelectMediaActivity.this.of.This();
        }

    }

    @SuppressLint("WrongConstant")
    private void The() {
        SelectMediaActivity.this.acknowledge = (RadioButton) SelectMediaActivity.this.findViewById(id.rbVideo);
        SelectMediaActivity.this.mine = (RadioButton) SelectMediaActivity.this.findViewById(id.rbPhoto);
        SelectMediaActivity.this.From = (ExtViewPagerNoScroll) SelectMediaActivity.this.findViewById(R.id.mediaViewPager);
        SelectMediaActivity.this.The = (TextView) SelectMediaActivity.this.findViewById(id.import_info_text);
        SelectMediaActivity.this.From.setOnPageChangeListener(new OnPageChangeListener() {
            public void onPageSelected(int var1) {
                SelectMediaActivity.this.This(var1);
            }

            public void onPageScrolled(int var1, float var2, int var3) {
            }

            public void onPageScrollStateChanged(int var1) {
            }
        });
        SelectMediaActivity.this.s = SelectMediaActivity.this.findViewById(id.import_btn);
        SelectMediaActivity.this.s.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                SelectMediaActivity.this.darkness();
            }
        });
        SelectMediaActivity.this.This(0, 0);
        SelectMediaActivity.this.findViewById(id.btnBack).setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                onBackPressed();
            }
        });
        SelectMediaActivity.this.findViewById(id.btnCamera).setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                if (SelectMediaActivity.this.Tempest == 2) {
                    SelectMediaActivity.this.i();
                } else if (SelectMediaActivity.this.Tempest == 1) {
                    SelectMediaActivity.this.Though();
                } else {
                    SelectMediaActivity.this.This(var1);
                }

            }
        });
        if (!SelectMediaActivity.this.thiss.enableAlbumCamera) {
            SelectMediaActivity.this.findViewById(id.btnCamera).setVisibility(4);
        }

        if (!SelectMediaActivity.this.be) {
            SelectMediaActivity.this.findViewById(id.btnCamera).setVisibility(4);
        }

        SelectMediaActivity.this.acknowledge.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                if (SelectMediaActivity.this.From.getCurrentItem() != 0) {
                    SelectMediaActivity.this.This(0);
                    SelectMediaActivity.this.From.setCurrentItem(0, true);
                }

            }
        });

        SelectMediaActivity.this.mine.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                if (SelectMediaActivity.this.From.getCurrentItem() != 1) {
                    SelectMediaActivity.this.This(1);
                    SelectMediaActivity.this.From.setCurrentItem(1, true);
                }

            }
        });
        if (SelectMediaActivity.this.V) {
            SelectMediaActivity.this.a = false;
            if (SelectMediaActivity.this.i == 1) {
                SelectMediaActivity.this.findViewById(id.rlAlbumBottomBar).setVisibility(8);
            } else {
                SelectMediaActivity.this.a = true;
            }
        } else {
            SelectMediaActivity.this.a = true;
        }

        if (SelectMediaActivity.this.Tempest == 2) {
            SelectMediaActivity.this.Tempest();
        } else if (SelectMediaActivity.this.Tempest == 1) {
            SelectMediaActivity.this.V();
        } else {
            SelectMediaActivity.this.From.This(true);
        }

    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        overridePendingTransition(R.anim.activity_stay, R.anim.activity_slide_to_bottom);
    }

    @SuppressLint("WrongConstant")
    private void Tempest() {
        TextView var1 = (TextView) SelectMediaActivity.this.findViewById(id.tvTitle);
        SelectMediaActivity.this.findViewById(id.rgFormat).setVisibility(8);
        var1.setText(string.select_media_title_photo);
        var1.setVisibility(0);
    }

    @SuppressLint("WrongConstant")
    private void V() {
        TextView var1 = (TextView) SelectMediaActivity.this.findViewById(id.tvTitle);
        SelectMediaActivity.this.findViewById(id.rgFormat).setVisibility(8);
        var1.setText(string.select_media_title_video);
        var1.setVisibility(0);
    }

    private void This(Runnable var1) {
        SelectMediaActivity.this.name = var1;
        if (VERSION.SDK_INT >= 23) {
            int var2 = SelectMediaActivity.this.checkSelfPermission("android.permission.CAMERA");
            ArrayList var3 = new ArrayList();
            if (var2 != 0) {
                var3.add("android.permission.CAMERA");
            }

            if (!var3.isEmpty()) {
                SelectMediaActivity.this.requestPermissions((String[]) var3.toArray(new String[var3.size()]), 2);
            } else if (null != SelectMediaActivity.this.name) {
                SelectMediaActivity.this.name.run();
                SelectMediaActivity.this.name = null;
            }
        } else if (null != SelectMediaActivity.this.name) {
            SelectMediaActivity.this.name.run();
            SelectMediaActivity.this.name = null;
        }

    }

    private void This(View var1) {
        View var2 = LayoutInflater.from(SelectMediaActivity.this).inflate(R.layout.camera_popup, (ViewGroup) null);
        final PopupWindow var3 = new PopupWindow(var2, -2, -2, true);
        TextView var4 = (TextView) var2.findViewById(id.tvPhoto);
        TextView var5 = (TextView) var2.findViewById(id.tvVideo);
        var4.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                var3.dismiss();
                SelectMediaActivity.this.i();
            }
        });
        var5.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                var3.dismiss();
                SelectMediaActivity.this.Though();
            }
        });
        var3.setTouchable(true);
        ColorDrawable var6 = new ColorDrawable(SelectMediaActivity.this.getResources().getColor(color.white));
        var3.setBackgroundDrawable(var6);
        var3.showAsDropDown(var1, -75, 10);
    }

    private void i() {
        SelectMediaActivity.this.This(new Runnable() {
            public void run() {
                Intent var1 = new Intent(SelectMediaActivity.this, RecorderActivity.class);
                var1.putExtra("album_format_type", SelectMediaActivity.this.Tempest);
                var1.putExtra("default_open_photo_mode", true);
                var1.putExtra("edit_camera_way", true);
                var1.putExtra("action_to_edit", false);
                SelectMediaActivity.this.startActivityForResult(var1, 2);
            }
        });
    }

    private void Though() {
        SelectMediaActivity.this.This(new Runnable() {
            public void run() {
                Intent var1 = new Intent(SelectMediaActivity.this, RecorderActivity.class);
                var1.putExtra("album_format_type", SelectMediaActivity.this.Tempest);
                var1.putExtra("default_open_photo_mode", false);
                var1.putExtra("edit_camera_way", true);
                var1.putExtra("action_to_edit", false);
                SelectMediaActivity.this.startActivityForResult(var1, 2);
            }
        });
    }

    protected void darkness() {
        if (SelectMediaActivity.this.Tempest == 2 || null != SelectMediaActivity.this.thing) {
            if (SelectMediaActivity.this.there.getItemCount() == 0) {
                returnn.This(SelectMediaActivity.this, SelectMediaActivity.this.getString(string.media_select), SelectMediaActivity.this.getString(string.album_no_all), SelectMediaActivity.this.getString(string.album_dialog_ok), new android.content.DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface var1, int var2) {
                        returnn.This();
                        var1.dismiss();
                    }
                }, (String) null, (android.content.DialogInterface.OnClickListener) null).show();
            } else if (!SelectMediaActivity.this.V) {
                ThreadPoolUtils.executeEx(new ThreadPoolRunnable() {
                    ArrayList<MediaObject> This = new ArrayList();
                    ArrayList<Scene> thing = new ArrayList();

                    public void onStart() {
                        returnn.This(SelectMediaActivity.this, (String) null);
                    }

                    public void onBackground() {
                        List var1 = SelectMediaActivity.this.there.This();
                        if (null != var1) {
                            int var2 = var1.size();

                            for (int var3 = 0; var3 < var2; ++var3) {
                                MediaObject var4 = (MediaObject) var1.get(var3);
                                Scene var5 = VirtualVideo.createScene();
                                var5.addMedia(var4);
                                this.thing.add(var5);
                                this.This.add(var4);
                            }
                        }

                    }

                    public void onEnd() {
                        returnn.This();
                        if (this.This.size() == 0) {
                            returnn.This(SelectMediaActivity.this, SelectMediaActivity.this.getString(string.media_select), SelectMediaActivity.this.getString(string.unsupport_video_o_photo), SelectMediaActivity.this.getString(string.album_dialog_ok), new android.content.DialogInterface.OnClickListener() {
                                public void onClick(DialogInterface var1, int var2) {
                                    returnn.This();
                                    var1.dismiss();
                                }
                            }, (String) null, (android.content.DialogInterface.OnClickListener) null).show();
                        } else {
                            Intent var1 = new Intent();
                            var1.putParcelableArrayListExtra("extra_media_list", this.This);
                            if (SelectMediaActivity.this.This) {
                                SelectMediaActivity.this.setResult(-1, var1);

                                AEPreviewActivity.This(SelectMediaActivity.this, SelectMediaActivity.this.mine_1, this.This, 600);

                                SelectMediaActivity.this.finish();
                            } else {
                                var1.putParcelableArrayListExtra("intent_extra_scene", this.thing);
                                if (SelectMediaActivity.this.getIntent().getBooleanExtra("edit_tow_way", false)) {
                                    UIConfiguration var2 = SdkEntry.getSdkService().of();
                                    if (var2.isEnableWizard() && !var2.isHidePartEdit()) {
                                        var1.setClass(SelectMediaActivity.this, EditPreviewActivity.class);
                                    } else {
                                        var1.setClass(SelectMediaActivity.this, VideoEditActivity.class);
                                    }

                                    var1.putExtra("edit_tow_way", true);
                                    SelectMediaActivity.this.startActivityForResult(var1, 10);
                                } else {
                                    var1.setClass(SelectMediaActivity.this, EditPreviewActivity.class);
                                    SelectMediaActivity.this.startActivity(var1);
                                    SelectMediaActivity.this.finish();
                                }
                            }

                        }
                    }
                });
            } else {
                ArrayList var1 = new ArrayList();
                int var2 = SelectMediaActivity.this.there.getItemCount();

                for (int var3 = 0; var3 < var2; ++var3) {
                    var1.add(SelectMediaActivity.this.there.This(var3).getMediaPath());
                }

                Intent var4 = new Intent();
                var4.putStringArrayListExtra("album_result", var1);
                SelectMediaActivity.this.setResult(-1, var4);
                SelectMediaActivity.this.finish();
            }
        }
    }

    private void This(int var1, int var2) {
        if (SelectMediaActivity.this.What) {
            if (SelectMediaActivity.this.Tempest == 2) {
                SelectMediaActivity.this.The.setText(SelectMediaActivity.this.getString(string.select_ae_picture_limit, new Object[]{var2, SelectMediaActivity.this.Hamlet}));
            } else if (SelectMediaActivity.this.Tempest == 1) {
                SelectMediaActivity.this.The.setText(SelectMediaActivity.this.getString(string.select_ae_video_limit, new Object[]{var1, SelectMediaActivity.this.ii}));
            } else {
                SelectMediaActivity.this.The.setText(SelectMediaActivity.this.getString(string.select_ae_media_limit, new Object[]{var1, SelectMediaActivity.this.ii, var2, SelectMediaActivity.this.Hamlet}));
            }
        } else if (SelectMediaActivity.this.Tempest == -1) {
            if (SelectMediaActivity.this.Tempest == 2) {
                SelectMediaActivity.this.The.setText(SelectMediaActivity.this.getString(string.import_info_photo_only, new Object[]{var2}));
            } else if (SelectMediaActivity.this.Tempest == 1) {
                SelectMediaActivity.this.The.setText(SelectMediaActivity.this.getString(string.import_info_video_only, new Object[]{var1}));
            } else {
                SelectMediaActivity.this.The.setText(SelectMediaActivity.this.getString(string.import_info, new Object[]{var1, var2}));
            }
        } else if (SelectMediaActivity.this.Tempest == 2) {
            SelectMediaActivity.this.The.setText(SelectMediaActivity.this.getString(string.import_info_photo_only, new Object[]{var2}));
        } else if (SelectMediaActivity.this.Tempest == 1) {
            SelectMediaActivity.this.The.setText(SelectMediaActivity.this.getString(string.import_info_video_only, new Object[]{var1}));
        } else {
            SelectMediaActivity.this.The.setText(SelectMediaActivity.this.getString(string.import_info, new Object[]{var1, var2}));
        }

    }

    public void I() {
        SelectMediaActivity.this.darkness();
    }

    public void acknowledge() {
        int var1 = 0;
        int var2 = 0;
        List var3 = SelectMediaActivity.this.there.This();
        if (null != var3) {
            int var4 = var3.size();

            for (int var5 = 0; var5 < var4; ++var5) {
                if (((MediaObject) var3.get(var5)).getMediaType() == MediaType.MEDIA_VIDEO_TYPE) {
                    ++var1;
                }
            }

            var2 = var4 - var1;
        }

        SelectMediaActivity.this.This(var1, var2);
    }

    private boolean thisss() {
        if (SelectMediaActivity.this.i != 0 && SelectMediaActivity.this.there.getItemCount() >= SelectMediaActivity.this.i) {
            returnn.This(SelectMediaActivity.this, (String) null, SelectMediaActivity.this.getString(string.once_un_exceed_num, new Object[]{SelectMediaActivity.this.i}), 0);
            return false;
        } else {
            return true;
        }
    }

    private MediaObject of(com.rd.veuisdk.model.charr var1) {
        MediaObject var2 = null;

        try {
            var2 = new MediaObject(SelectMediaActivity.this, var1.This.getDataPath());
            if (SelectMediaActivity.this.What) {
                int var3 = SelectMediaActivity.this.there.getItemCount();
                int var4 = SelectMediaActivity.this.there.thing();
                if (var2.getMediaType() == MediaType.MEDIA_VIDEO_TYPE) {
                    if (var4 >= SelectMediaActivity.this.ii) {
                        SelectMediaActivity.this.onToast(SelectMediaActivity.this.getString(string.select_video_limit, new Object[]{SelectMediaActivity.this.ii}));
                        return null;
                    }
                } else {
                    int var5 = var3 - var4;
                    if (var5 >= SelectMediaActivity.this.Hamlet) {
                        SelectMediaActivity.this.onToast(SelectMediaActivity.this.getString(string.select_picture_limit, new Object[]{SelectMediaActivity.this.Hamlet}));
                        return null;
                    }
                }
            }

        } catch (Exception var6) {
            Log.d("NoIdea", var6.getMessage() + " and " + var6.toString());
        }

        return var2;
    }

    public int thing(com.rd.veuisdk.model.charr var1) {
        MediaObject var2 = SelectMediaActivity.this.of(var1);
        if (null == var2) {
            return 2;
        } else if (!SelectMediaActivity.this.thisss()) {
            return 2;
        } else if ((SelectMediaActivity.this.V || SelectMediaActivity.this.getIntent().getBooleanExtra("lottie_image", false)) && SelectMediaActivity.this.i == 1) {
            SelectMediaActivity.this.there.This(var2);
            return 1;
        } else {
            if (SelectMediaActivity.this.in) {
                if (null != var2) {
                    if (SelectMediaActivity.this.What) {
                        SelectMediaActivity.this.thing(var2);
                    } else if (var2.getMediaType() == MediaType.MEDIA_VIDEO_TYPE) {
                        TrimMediaActivity.This(SelectMediaActivity.this, var2, 9991);
                    } else {
                        Scene var3 = VirtualVideo.createScene();
                        var3.addMedia(var2);
                        CropRotateMirrorActivity.This(SelectMediaActivity.this, var3, 992);
                    }
                }
            } else {
                try {
                    SelectMediaActivity.this.This(new MediaObject(SelectMediaActivity.this, var1.This.getDataPath()));
                } catch (InvalidArgumentException var4) {
                    var4.printStackTrace();
                }
            }

            return 0;
        }
    }

    private class doo extends FragmentPagerAdapter {
        private ArrayList<Fragment> thing = new ArrayList();

        public doo(FragmentManager var2) {
            super(var2);
            if (var2.getFragments() != null && var2.getFragments().size() > 0) {
                Fragment var3;
                if (SelectMediaActivity.this.Tempest == 2) {
                    var3 = (Fragment) var2.getFragments().get(0);
                    SelectMediaActivity.this.of = (shortt) var3;
                } else if (SelectMediaActivity.this.Tempest == 1) {
                    var3 = (Fragment) var2.getFragments().get(0);
                    SelectMediaActivity.this.thing = (importt) var3;
                } else {
                    for (int var5 = 0; var5 < 2; ++var5) {
                        Fragment var4 = (Fragment) var2.getFragments().get(var5);
                        if (var4 instanceof importt) {
                            SelectMediaActivity.this.thing = (importt) var4;
                        } else if (var4 instanceof shortt) {
                            SelectMediaActivity.this.of = (shortt) var4;
                        }
                    }
                }
            } else if (SelectMediaActivity.this.Tempest == 2) {
                SelectMediaActivity.this.of = new shortt();
            } else if (SelectMediaActivity.this.Tempest == 1) {
                SelectMediaActivity.this.thing = new importt();
            } else {
                SelectMediaActivity.this.thing = new importt();
                SelectMediaActivity.this.of = new shortt();
            }

            if (SelectMediaActivity.this.Tempest == 2) {
                this.thing.add(SelectMediaActivity.this.of);
            } else if (SelectMediaActivity.this.Tempest == 1) {
                this.thing.add(SelectMediaActivity.this.thing);
            } else {
                this.thing.add(SelectMediaActivity.this.thing);
                this.thing.add(SelectMediaActivity.this.of);
            }

        }

        public int getCount() {
            return SelectMediaActivity.this.Tempest == 0 ? 2 : 1;
        }

        public Fragment getItem(int var1) {
            return (Fragment) this.thing.get(var1);
        }
    }
}

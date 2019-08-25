package com.rd.veuisdk;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.Bitmap.CompressFormat;
import android.graphics.Paint.FontMetrics;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.View.OnKeyListener;
import android.widget.GridView;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.FrameLayout.LayoutParams;
import android.widget.RadioGroup.OnCheckedChangeListener;

import com.rd.lib.ui.ExtButton;
import com.rd.lib.ui.PreviewFrameLayout;
import com.rd.lib.utils.CoreUtils;
import com.rd.lib.utils.InputUtls;
import com.rd.vecore.exception.InvalidArgumentException;
import com.rd.vecore.models.MediaObject;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.manager.UIConfiguration;
import com.rd.veuisdk.model.ExtPicInfo;
import com.rd.veuisdk.ui.ExtColorPicker;
import com.rd.veuisdk.ui.ExtEditPic;
import com.rd.veuisdk.ui.ColorPicker.doo;
import com.rd.veuisdk.utils.importt;
import com.rd.veuisdk.utils.intt;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;

public class ExtPhotoActivity extends BaseActivity {
    private ExtEditPic This;
    private RadioGroup thing;
    private RadioGroup of;
    private ExtColorPicker darkness;
    private ExtColorPicker I;
    private GridView acknowledge;
    private ExtPicInfo mine;
    private charr From;
    private IntentFilter The;
    private DisplayMetrics Tempest;
    private int V = 23;
    private final int i = 0;
    private final int Though = 1;
    private final int thiss = 2;
    private int be;
    private int madness;
    private int yet;
    private Rect there = null;
    private BroadcastReceiver is;
    private OnCheckedChangeListener method;
    private OnCheckedChangeListener in;
    private doo t;
    private doo Hamlet;
    private OnClickListener II;
    private com.rd.veuisdk.charr.doo ii;
    private TextWatcher What;
    private OnClickListener s;

    public ExtPhotoActivity() {
        ExtPhotoActivity.this.is = new BroadcastReceiver() {
            public void onReceive(Context var1, Intent var2) {
                String var3 = var2.getStringExtra("ttf_item");
                ExtPhotoActivity.this.be = var2.getIntExtra("ttf_item_position", 0);
                ExtPhotoActivity.this.This(var3);
            }
        };
        ExtPhotoActivity.this.method = new OnCheckedChangeListener() {
            @SuppressLint("WrongConstant")
            public void onCheckedChanged(RadioGroup var1, int var2) {
                ExtPhotoActivity.this.thing();
                if (var2 == id.rbTTF) {
                    ExtPhotoActivity.this.acknowledge.setVisibility(0);
                    ExtPhotoActivity.this.darkness.setVisibility(8);
                    ExtPhotoActivity.this.I.setVisibility(8);
                } else if (var2 == id.rbTextColor) {
                    ExtPhotoActivity.this.darkness.setVisibility(0);
                    ExtPhotoActivity.this.I.setVisibility(8);
                    ExtPhotoActivity.this.acknowledge.setVisibility(8);
                } else if (var2 == id.rbBackgroundColor) {
                    ExtPhotoActivity.this.I.setVisibility(0);
                    ExtPhotoActivity.this.darkness.setVisibility(8);
                    ExtPhotoActivity.this.acknowledge.setVisibility(8);
                }

            }
        };
        ExtPhotoActivity.this.in = new OnCheckedChangeListener() {
            public void onCheckedChanged(RadioGroup var1, int var2) {
                ExtPhotoActivity.this.thing();
                if (var2 == id.rbLeftSide) {
                    ExtPhotoActivity.this.This.setGravity(19);
                    ExtPhotoActivity.this.This.thing(1);
                } else if (var2 == id.rbMidSide) {
                    ExtPhotoActivity.this.This.setGravity(17);
                    ExtPhotoActivity.this.This.thing(0);
                } else if (var2 == id.rbRightSide) {
                    ExtPhotoActivity.this.This.setGravity(21);
                    ExtPhotoActivity.this.This.thing(2);
                }

            }
        };
        ExtPhotoActivity.this.t = new doo() {
            public void This(int var1, int var2) {
                ExtPhotoActivity.this.This.setTextColor(var1);
                ExtPhotoActivity.this.yet = var2;
            }
        };
        ExtPhotoActivity.this.Hamlet = new doo() {
            public void This(int var1, int var2) {
                ExtPhotoActivity.this.This.This(var1);
                ExtPhotoActivity.this.madness = var2;
            }
        };
        ExtPhotoActivity.this.II = new OnClickListener() {
            public void onClick(View var1) {
                ExtPhotoActivity.this.onBackPressed();
            }
        };
        ExtPhotoActivity.this.ii = new com.rd.veuisdk.charr.doo() {
            @SuppressLint("WrongConstant")
            public void This(String var1, int var2) {
                ExtPhotoActivity.this.be = var2;
                if (var1.equals(ExtPhotoActivity.this.getString(string.default_ttf))) {
                    ExtPhotoActivity.this.This.This("");
                    ExtPhotoActivity.this.This.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
                } else {
                    ExtPhotoActivity.this.This.This(var1);
                    ExtPhotoActivity.this.This.setTypeface(Typeface.createFromFile(var1));
                }

            }
        };
        ExtPhotoActivity.this.What = new TextWatcher() {
            public void onTextChanged(CharSequence var1, int var2, int var3, int var4) {
            }

            public void beforeTextChanged(CharSequence var1, int var2, int var3, int var4) {
            }

            public void afterTextChanged(Editable var1) {
                String var2 = ExtPhotoActivity.this.This.getText().toString().trim();
                String[] var3 = var2.split("\n");
                String var4 = "";
                String var5 = "";
                ArrayList var6 = new ArrayList();

                int var7;
                for (var7 = 0; var7 < var3.length; ++var7) {
                    var5 = var3[var7];
                    if (var7 < var3.length - 1) {
                        var6.add(var5);
                    }

                    if (var4.length() < var5.length()) {
                        var4 = var5;
                    }
                }

                ExtPhotoActivity.this.This.This(var6);
                var7 = ExtPhotoActivity.this.This(var4, new Paint(), ExtPhotoActivity.this.This.getWidth(), ExtPhotoActivity.this.This.getHeight() / 6);
                ExtPhotoActivity.this.This.setTextSize(0, (float) var7);
            }
        };
        ExtPhotoActivity.this.s = new OnClickListener() {
            public void onClick(View var1) {
                ExtPhotoActivity.this.darkness();
            }
        };
    }

    public static void This(Context var0, ExtPicInfo var1, int var2) {
        Intent var3 = new Intent(var0, ExtPhotoActivity.class);
        var3.putExtra("extra_ext_pic_info", var1);
        var3.putExtra("extra_media_objects_ext_isedit", true);
        ((Activity) var0).startActivityForResult(var3, var2);
    }

    public static void This(Context var0, int var1) {
        Intent var2 = new Intent(var0, ExtPhotoActivity.class);
        ((Activity) var0).startActivityForResult(var2, var1);
    }

    protected void onCreate(Bundle var1) {
        super.onCreate(var1);
        ExtPhotoActivity.this.mStrActivityPageName = ExtPhotoActivity.this.getString(string.blackboard_text);
        ExtPhotoActivity.this.there = new Rect();
        ExtPhotoActivity.this.setContentView(layout.activity_edit_pic);
        ExtPhotoActivity.this.mine = (ExtPicInfo) ExtPhotoActivity.this.getIntent().getParcelableExtra("extra_ext_pic_info");
        ExtPhotoActivity.this.of();
        PreviewFrameLayout var2 = (PreviewFrameLayout) ExtPhotoActivity.this.findViewById(id.rlPreviewLevel1);
        PreviewFrameLayout var3 = (PreviewFrameLayout) ExtPhotoActivity.this.findViewById(id.rlPreview);
        var3.setAspectRatio((double) EditPreviewActivity.This);
        if (EditPreviewActivity.This > 1.0F) {
            var2.setAspectRatio((double) EditPreviewActivity.This);
        } else {
            var2.setAspectRatio((double) intt.This);
        }

        ExtPhotoActivity.this.This.postDelayed(new Runnable() {
            public void run() {
                if (null != ExtPhotoActivity.this.mine) {
                    ExtPhotoActivity.this.This.setText(ExtPhotoActivity.this.mine.darkness());
                    ExtPhotoActivity.this.This.This(ExtPhotoActivity.this.mine.thing());
                    ExtPhotoActivity.this.This(ExtPhotoActivity.this.mine.From());
                    ExtPhotoActivity.this.This.setTextColor(ExtPhotoActivity.this.mine.This());
                    ExtPhotoActivity.this.This.thing(ExtPhotoActivity.this.mine.of());
                    ExtPhotoActivity.this.This(ExtPhotoActivity.this.mine.of());
                    ExtPhotoActivity.this.be = ExtPhotoActivity.this.mine.I();
                    ExtPhotoActivity.this.madness = ExtPhotoActivity.this.mine.acknowledge();
                    ExtPhotoActivity.this.yet = ExtPhotoActivity.this.mine.mine();
                    ExtPhotoActivity.this.From.This(ExtPhotoActivity.this.be);
                    ExtPhotoActivity.this.darkness.This(ExtPhotoActivity.this.yet);
                    ExtPhotoActivity.this.I.This(ExtPhotoActivity.this.madness);
                    ExtPhotoActivity.this.This.postDelayed(new Runnable() {
                        public void run() {
                            if (!TextUtils.isEmpty(ExtPhotoActivity.this.mine.darkness())) {
                                ExtPhotoActivity.this.This.setSelection(ExtPhotoActivity.this.mine.darkness().length());
                            }

                        }
                    }, 100L);
                }

            }
        }, 100L);
        ExtPhotoActivity.this.Tempest = CoreUtils.getMetrics();
        ExtPhotoActivity.this.The = new IntentFilter("action_ttf");
        ExtPhotoActivity.this.registerReceiver(ExtPhotoActivity.this.is, ExtPhotoActivity.this.The);
        ExtPhotoActivity.this.This();
    }

    private void This(int var1) {
        if (var1 == 1) {
            ExtPhotoActivity.this.of.check(id.rbLeftSide);
        } else if (var1 == 2) {
            ExtPhotoActivity.this.of.check(id.rbRightSide);
        } else if (var1 == 0) {
            ExtPhotoActivity.this.of.check(id.rbMidSide);
        }

    }

    private void This(String var1) {
        try {
            ExtPhotoActivity.this.This.This(var1);
            if (!TextUtils.isEmpty(var1)) {
                ExtPhotoActivity.this.This.setTypeface(Typeface.createFromFile(var1));
            }
        } catch (Exception var3) {
            ExtPhotoActivity.this.This.setTypeface((Typeface) null);
            ExtPhotoActivity.this.This.This("");
        }

    }

    private void This() {
        ExtPhotoActivity.this.This.postDelayed(new Runnable() {
            public void run() {
                View var1 = ExtPhotoActivity.this.findViewById(id.theFrame);
                var1.getLocalVisibleRect(ExtPhotoActivity.this.there);
                int[] var2 = new int[2];
                var1.getLocationInWindow(var2);
                LayoutParams var3 = new LayoutParams(ExtPhotoActivity.this.Tempest.widthPixels, ExtPhotoActivity.this.there.height());
                ExtPhotoActivity.this.darkness.setLayoutParams(var3);
                ExtPhotoActivity.this.I.setLayoutParams(var3);
                ExtPhotoActivity.this.This.postDelayed(new Runnable() {
                    public void run() {
                        InputUtls.showInput(ExtPhotoActivity.this.This);
                    }
                }, 200L);
            }
        }, 200L);
    }

    public void clickView(View var1) {
        int var2 = var1.getId();
        if (var2 == id.public_menu_sure) {
            ExtPhotoActivity.this.darkness();
        } else if (var2 == id.public_menu_cancel) {
            ExtPhotoActivity.this.onBackPressed();
        }

    }

    private void thing() {
        InputUtls.hideKeyboard(ExtPhotoActivity.this.This);
    }

    @SuppressLint("WrongConstant")
    private void of() {
        ExtPhotoActivity.this.This = (ExtEditPic) ExtPhotoActivity.this.findViewById(id.etEditPic);
        ExtPhotoActivity.this.thing = (RadioGroup) ExtPhotoActivity.this.findViewById(id.rgMainType);
        ExtPhotoActivity.this.of = (RadioGroup) ExtPhotoActivity.this.findViewById(id.rgTextSide);
        ExtPhotoActivity.this.darkness = (ExtColorPicker) ExtPhotoActivity.this.findViewById(id.txColorPicker);
        ExtPhotoActivity.this.I = (ExtColorPicker) ExtPhotoActivity.this.findViewById(id.bgColorPicker);
        ExtPhotoActivity.this.acknowledge = (GridView) ExtPhotoActivity.this.findViewById(id.gvTTF);
        ExtPhotoActivity.this.I.This(ExtPhotoActivity.this.Hamlet);
        ExtPhotoActivity.this.I.This(ExtPhotoActivity.this.V);
        ExtPhotoActivity.this.darkness.This(ExtPhotoActivity.this.t);
        ExtButton var1 = (ExtButton) ExtPhotoActivity.this.findViewById(id.btnLeft);
        var1.setCompoundDrawablesWithIntrinsicBounds(drawable.public_menu_cancel, 0, 0, 0);
        var1.setOnClickListener(ExtPhotoActivity.this.II);
        ExtButton var2 = (ExtButton) ExtPhotoActivity.this.findViewById(id.btnRight);
        var2.setText("");
        var2.setCompoundDrawablesWithIntrinsicBounds(0, 0, drawable.public_menu_sure, 0);
        var2.setVisibility(0);
        var2.setOnClickListener(ExtPhotoActivity.this.s);
        TextView var3 = (TextView) ExtPhotoActivity.this.findViewById(id.tvTitle);
        var3.setText(ExtPhotoActivity.this.mStrActivityPageName);
        ExtPhotoActivity.this.thing.setOnCheckedChangeListener(ExtPhotoActivity.this.method);
        ExtPhotoActivity.this.of.setOnCheckedChangeListener(ExtPhotoActivity.this.in);
        ExtPhotoActivity.this.This.addTextChangedListener(ExtPhotoActivity.this.What);
        ExtPhotoActivity.this.This.setOnKeyListener(new OnKeyListener() {
            public boolean onKey(View var1, int var2, KeyEvent var3) {
                return var2 == 66 && ExtPhotoActivity.this.This.getLineCount() >= 6;
            }
        });
        UIConfiguration var4 = SdkEntry.getSdkService().of();
        ExtPhotoActivity.this.From = new charr(ExtPhotoActivity.this.acknowledge, ExtPhotoActivity.this.ii, false, null != var4 ? var4.fontUrl : null);
    }

    protected void onDestroy() {
        ExtPhotoActivity.this.unregisterReceiver(ExtPhotoActivity.this.is);
        ExtPhotoActivity.this.From.darkness();
        super.onDestroy();
    }

    private int This(String var1, Paint var2, int var3, int var4) {
        int var5 = 100;
        var2.setAntiAlias(true);
        var2.setTextSize((float) var5);

        while (true) {
            while (true) {
                var2.setTextSize((float) var5);
                if (var2.measureText(var1) > (float) var3) {
                    var5 -= 2;
                } else {
                    FontMetrics var6 = var2.getFontMetrics();
                    if (Math.abs(var6.leading) + Math.abs(var6.ascent) + Math.abs(var6.descent) <= (float) var4) {
                        return var5;
                    }

                    var5 -= 2;
                }
            }
        }
    }

    private void darkness() {
        ExtPhotoActivity.this.This.setCursorVisible(false);
        String var1 = importt.This("Temp_bmp_", "png");
        int[] var2 = ExtPhotoActivity.this.thing(var1);
        MediaObject var3 = null;

        try {
            var3 = new MediaObject(var1);
            RectF var4 = new RectF(0.0F, 0.0F, (float) var2[0], (float) var2[1]);
            var3.setClipRectF(var4);
            var3.setShowRectF(var4);
        } catch (InvalidArgumentException var6) {
            var6.printStackTrace();
        }

        Intent var7 = new Intent();
        if (null != ExtPhotoActivity.this.mine) {
            ExtPhotoActivity.this.mine.This(ExtPhotoActivity.this.This.getText().toString());
            ExtPhotoActivity.this.mine.I(ExtPhotoActivity.this.This.thing());
            ExtPhotoActivity.this.mine.darkness(ExtPhotoActivity.this.This.of());
            ExtPhotoActivity.this.mine.thing(ExtPhotoActivity.this.This.This());
            ExtPhotoActivity.this.mine.acknowledge(ExtPhotoActivity.this.This.darkness());
            ExtPhotoActivity.this.mine.This(ExtPhotoActivity.this.be);
            ExtPhotoActivity.this.mine.thing(ExtPhotoActivity.this.madness);
            ExtPhotoActivity.this.mine.of(ExtPhotoActivity.this.yet);
        } else {
            ExtPhotoActivity.this.mine = new ExtPicInfo(ExtPhotoActivity.this.This.thing(), ExtPhotoActivity.this.This.of(), ExtPhotoActivity.this.This.getText().toString(), ExtPhotoActivity.this.This.This(), ExtPhotoActivity.this.This.darkness(), ExtPhotoActivity.this.be, ExtPhotoActivity.this.madness, ExtPhotoActivity.this.yet);
        }

        ArrayList var5 = new ArrayList();
        var5.add(var3);
        var7.putParcelableArrayListExtra("extra_media_list", var5);
        var7.putExtra("extra_media_objects", var3);
        var7.putExtra("extra_media_objects_ext_isextpic", 1);
        var7.putExtra("extra_ext_pic_info", ExtPhotoActivity.this.mine);
        ExtPhotoActivity.this.setResult(-1, var7);
        ExtPhotoActivity.this.finish();
    }

    private int[] thing(String var1) {
        int[] var2 = new int[2];
        ExtPhotoActivity.this.This.setDrawingCacheEnabled(true);
        Bitmap var3 = ExtPhotoActivity.this.This.getDrawingCache();
        File var4 = new File(var1);
        if (var4.exists()) {
            try {
                var4.createNewFile();
            } catch (IOException var7) {
                var7.printStackTrace();
            }
        }

        var2[0] = var3.getWidth();
        var2[1] = var3.getHeight();

        try {
            FileOutputStream var5 = new FileOutputStream(var4);
            var3.compress(CompressFormat.PNG, 100, var5);
            var5.flush();
            var5.close();
        } catch (Exception var6) {
            var6.printStackTrace();
        }

        ExtPhotoActivity.this.This.setDrawingCacheEnabled(false);
        var3.recycle();
        var3 = null;
        return var2;
    }
}

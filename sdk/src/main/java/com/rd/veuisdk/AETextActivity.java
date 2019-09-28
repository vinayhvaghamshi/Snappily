package com.rd.veuisdk;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.Bitmap.Config;
import android.graphics.Paint.FontMetrics;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import android.widget.EditText;
import android.widget.GridView;
import android.widget.TextView;

import com.rd.lib.ui.ExtButton;
import com.rd.lib.utils.InputUtls;
import com.rd.lib.utils.PaintUtils;
import com.rd.vecore.models.AEFragmentInfo.LayerInfo;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.ae.model.AETextLayerInfo;
import com.rd.veuisdk.manager.UIConfiguration;
import com.rd.veuisdk.model.AETextMediaInfo;
import com.rd.veuisdk.utils.importt;
import com.rd.veuisdk.utils.tryy;
import com.rd.veuisdk.utils.voidd;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;

public class AETextActivity extends BaseActivity {
    private GridView This;
    private charr thing;
    private IntentFilter of;
    private int darkness = 20;
    private int I = 1;
    private ArrayList<AETextMediaInfo> acknowledge;
    private boolean mine = false;
    private AETextActivity.doo From;
    private TextWatcher The;
    private ViewGroup Tempest;
    private View V;
    private BroadcastReceiver i;
    private OnClickListener Though;
    private EditText thiss;
    private TextView be;
    private boolean madness;
    private String yet;
    private int there;
    private com.rd.veuisdk.charr.doo is;
    private OnClickListener method;

    public AETextActivity() {
        AETextActivity.this.The = new TextWatcher() {
            public void beforeTextChanged(CharSequence var1, int var2, int var3, int var4) {
            }

            public void onTextChanged(CharSequence var1, int var2, int var3, int var4) {
            }

            public void afterTextChanged(Editable var1) {
                String var2 = var1.toString();
                AETextActivity.this.be.setText(AETextActivity.this.getString(string.ae_text_info, new Object[]{var2.length(), AETextActivity.this.darkness, AETextActivity.this.I}));
            }
        };
        AETextActivity.this.i = new BroadcastReceiver() {
            public void onReceive(Context var1, Intent var2) {
                AETextActivity.this.yet = var2.getStringExtra("ttf_item");
                AETextActivity.this.there = var2.getIntExtra("ttf_item_position", 0);

                try {
                    Typeface var3 = Typeface.createFromFile(AETextActivity.this.yet);
                    AETextActivity.this.thiss.setTypeface(var3);
                } catch (Exception var4) {
                    var4.printStackTrace();
                }

                AETextActivity.this.This(AETextActivity.this.yet, AETextActivity.this.there);
            }
        };
        AETextActivity.this.Though = new OnClickListener() {
            public void onClick(View var1) {
                AETextActivity.this.onBackPressed();
            }
        };
        AETextActivity.this.madness = false;
        AETextActivity.this.there = 0;
        AETextActivity.this.is = new com.rd.veuisdk.charr.doo() {
            public void This(String var1, int var2) {
                AETextActivity.this.This(var1, var2);
                AETextActivity.this.thing();
            }
        };
        AETextActivity.this.method = new OnClickListener() {
            public void onClick(View var1) {
                AETextActivity.this.of();
            }
        };
    }

    static void This(Context var0, AETextLayerInfo var1, String var2, int var3, String var4, int var5) {
        Intent var6 = new Intent(var0, AETextActivity.class);
        var6.putExtra("param_text", !TextUtils.isEmpty(var2) ? var2 : var1.darkness());
        var6.putExtra("param_ttf_index", var3);
        var6.putExtra("param_ttf_path", var4);
        var6.putExtra("param_aetext_layer", var1);
        ((Activity)var0).startActivityForResult(var6, var5);
    }

    static void This(Context var0, ArrayList<AETextMediaInfo> var1, ArrayList<String> var2, String var3, int var4) {
        Intent var5 = new Intent(var0, AETextActivity.class);
        var5.putParcelableArrayListExtra("param_text_media_list", var1);
        var5.putStringArrayListExtra("param_text_media_user_text_list", var2);
        var5.putExtra("param_ae_text_content", var3);
        ((Activity)var0).startActivityForResult(var5, var4);
    }

    static void This(Context var0, ArrayList<AETextMediaInfo> var1, ArrayList<String> var2, int var3) {
        This((Context)var0, (ArrayList)var1, (ArrayList)var2, (String)null, var3);
    }

    @SuppressLint("ResourceType")
    protected void onCreate(Bundle var1) {
        super.onCreate(var1);
        AETextActivity.this.setContentView(R.layout.activity_edit_ae_text);
        AETextActivity.this.This();
        AETextActivity.this.of = new IntentFilter("action_ttf");
        AETextActivity.this.registerReceiver(AETextActivity.this.i, AETextActivity.this.of);
        AETextActivity.this.V = AETextActivity.this.findViewById(16908290);
        AETextActivity.this.Tempest = (ViewGroup)AETextActivity.this.findViewById(id.mFrameGroup);
        AETextActivity.this.acknowledge = AETextActivity.this.getIntent().getParcelableArrayListExtra("param_text_media_list");
        String var2 = AETextActivity.this.getIntent().getStringExtra("param_ae_text_content");
        AETextActivity.this.thiss.setText(var2);
        String var3 = null;
        if (null == AETextActivity.this.acknowledge) {
            AETextActivity.this.mine = false;
            AETextLayerInfo var4 = (AETextLayerInfo)AETextActivity.this.getIntent().getParcelableExtra("param_aetext_layer");
            if (null == var4) {
                AETextActivity.this.finish();
                return;
            }

            AETextActivity.this.darkness = var4.acknowledge();
            AETextActivity.this.I = var4.mine();
            AETextActivity.this.there = AETextActivity.this.getIntent().getIntExtra("param_ttf_index", 0);
            String var5 = AETextActivity.this.getIntent().getStringExtra("param_ttf_path");
            var3 = AETextActivity.this.getIntent().getStringExtra("param_text");

            try {
                Typeface var6 = Typeface.createFromFile(var5);
                AETextActivity.this.thiss.setTypeface(var6);
            } catch (Exception var14) {
                var14.printStackTrace();
            }
        } else {
            AETextActivity.this.mine = true;
            int var15 = AETextActivity.this.acknowledge.size();
            if (var15 == 0) {
                AETextActivity.this.finish();
                return;
            }

            ArrayList var17 = AETextActivity.this.getIntent().getStringArrayListExtra("param_text_media_user_text_list");
            StringBuffer var18 = new StringBuffer();
            int var7 = 0;
            int var8 = 0;
            AETextMediaInfo var9 = null;

            for(int var10 = 0; var10 < var15; ++var10) {
                var9 = (AETextMediaInfo)AETextActivity.this.acknowledge.get(var10);
                String var11 = null;
                if (var10 < var17.size()) {
                    var11 = (String)var17.get(var10);
                }

                String var12 = TextUtils.isEmpty(var11) ? var9.thing().darkness() : var11;
                var7 += var9.thing().acknowledge();
                if (var10 == var15 - 1) {
                    var18.append(var12);
                } else {
                    var18.append(var12 + "\n");
                    ++var7;
                }

                ++var8;
            }

            AETextActivity.this.darkness = var7;
            AETextActivity.this.I = var8;
            var3 = var18.toString();

            try {
                Typeface var19 = Typeface.createFromFile(var9.darkness());
                AETextActivity.this.thiss.setTypeface(var19);
            } catch (Exception var13) {
                var13.printStackTrace();
            }
        }

        if (!TextUtils.isEmpty(var3)) {
            AETextActivity.this.be.setText(AETextActivity.this.getString(string.ae_text_info, new Object[]{var3.length(), AETextActivity.this.darkness, AETextActivity.this.I}));
            String var16 = var3.trim();
        } else {
            AETextActivity.this.be.setText(AETextActivity.this.getString(string.ae_text_info, new Object[]{0, AETextActivity.this.darkness, AETextActivity.this.I}));
        }

        AETextActivity.this.thiss.postDelayed(new Runnable() {
            public void run() {
                InputUtls.showInput(AETextActivity.this.thiss);
            }
        }, 300L);
    }

    protected void onResume() {
        AETextActivity.this.From = new AETextActivity.doo(AETextActivity.this.V, AETextActivity.this.Tempest);
        AETextActivity.this.V.getViewTreeObserver().addOnGlobalLayoutListener(AETextActivity.this.From);
        super.onResume();
        AETextActivity.this.thiss.addTextChangedListener(AETextActivity.this.The);
    }

    protected void onPause() {
        super.onPause();
        AETextActivity.this.V.getViewTreeObserver().removeOnGlobalLayoutListener(AETextActivity.this.From);
        AETextActivity.this.thiss.removeTextChangedListener(AETextActivity.this.The);
    }

    public void clickView(View var1) {
        int var2 = var1.getId();
        if (var2 == id.public_menu_sure) {
            AETextActivity.this.of();
        } else if (var2 == id.public_menu_cancel) {
            AETextActivity.this.onBackPressed();
        }

    }

    @SuppressLint("WrongConstant")
    private void This() {
        AETextActivity.this.thiss = (EditText)AETextActivity.this.findViewById(id.etEditPic);
        AETextActivity.this.This = (GridView)AETextActivity.this.findViewById(id.gvTTF);
        AETextActivity.this.be = (TextView)AETextActivity.this.findViewById(id.tv_ae_text_info);
        ExtButton var1 = (ExtButton)AETextActivity.this.findViewById(id.btnLeft);
        var1.setCompoundDrawablesWithIntrinsicBounds(drawable.public_menu_cancel, 0, 0, 0);
        var1.setOnClickListener(AETextActivity.this.Though);
        ExtButton var2 = (ExtButton)AETextActivity.this.findViewById(id.btnRight);
        var2.setText("");
        var2.setCompoundDrawablesWithIntrinsicBounds(0, 0, drawable.public_menu_sure, 0);
        var2.setVisibility(0);
        var2.setOnClickListener(AETextActivity.this.method);
        TextView var3 = (TextView)AETextActivity.this.findViewById(id.tvTitle);
        var3.setText(string.et_subtitle_ttf);
        var3.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                if (!AETextActivity.this.madness) {
                    AETextActivity.this.madness = true;
                    AETextActivity.this.This.setVisibility(0);
                    AETextActivity.this.be.setVisibility(8);
                } else {
                    AETextActivity.this.thing();
                }

            }
        });
        UIConfiguration var4 = SdkEntry.getSdkService().of();
        AETextActivity.this.thing = new charr(AETextActivity.this.This, AETextActivity.this.is, false, null != var4 ? var4.fontUrl : null);
        AETextActivity.this.thing.This(AETextActivity.this.there);
    }

    @SuppressLint("WrongConstant")
    private void thing() {
        AETextActivity.this.madness = false;
        AETextActivity.this.This.setVisibility(8);
        AETextActivity.this.be.setVisibility(0);
    }

    private void This(String var1, int var2) {
        AETextActivity.this.there = var2;
        AETextActivity.this.yet = var1;

        try {
            Typeface var3 = Typeface.createFromFile(AETextActivity.this.yet);
            AETextActivity.this.thiss.setTypeface(var3);
        } catch (Exception var4) {
            var4.printStackTrace();
        }

    }

    public void onBackPressed() {
        if (AETextActivity.this.madness) {
            AETextActivity.this.thing();
        } else {
            super.onBackPressed();
        }
    }

    protected void onDestroy() {
        AETextActivity.this.unregisterReceiver(AETextActivity.this.i);
        AETextActivity.this.thing.darkness();
        super.onDestroy();
    }

    private void This(String var1, String var2) {
        String var3 = var1 + "\r\n";

        try {
            File var4 = new File(var2);
            if (var4.exists()) {
                var4.delete();
                Log.d("TestFile", "Create the file:" + var2);
                var4.getParentFile().mkdirs();
                var4.createNewFile();
            }

            RandomAccessFile var5 = new RandomAccessFile(var4, "rwd");
            var5.seek(var4.length());
            var5.write(var3.getBytes());
            var5.close();
        } catch (Exception var6) {
            Log.e("TestFile", "Error on write File:" + var6);
        }

    }

    private void of() {
        Intent var1 = new Intent();
        if (AETextActivity.this.mine) {
            int var2 = AETextActivity.this.acknowledge.size();
            String var3 = AETextActivity.this.thiss.getText().toString();
            String[] var4 = var3.split("\n");
            ArrayList var5 = new ArrayList();

            for(int var6 = 0; var6 < var2; ++var6) {
                if (var6 < var4.length) {
                    String var7 = var4[var6];
                    AETextActivity.AEText var8 = new AETextActivity.AEText(var7, AETextActivity.this.yet, AETextActivity.this.there);
                    var5.add(var8);
                } else {
                    var5.add((Object)null);
                }
            }

            AETextActivity.this.This(AETextActivity.this.thiss.getText().toString(), importt.thing("zishuotest", ".txt"));
            var1.putExtra("param_ae_result_list", var5);
        } else {
            AETextActivity.AEText var9 = new AETextActivity.AEText(AETextActivity.this.thiss.getText().toString(), AETextActivity.this.yet, AETextActivity.this.there);
            var1.putExtra("param_ae_result", var9);
        }

        AETextActivity.this.setResult(-1, var1);
        AETextActivity.this.finish();
    }

    static AETextActivity.AEText This(Intent var0) {
        AETextActivity.AEText var1 = (AETextActivity.AEText)var0.getParcelableExtra("param_ae_result");
        return var1;
    }

    static List<AETextActivity.AEText> thing(Intent var0) {
        return var0.getParcelableArrayListExtra("param_ae_result_list");
    }

    static String This(AETextLayerInfo var0, String var1, String var2) {
        return This(var0, var1, var2, (LayerInfo)null);
    }

    private static Paint This(AETextLayerInfo var0) {
        Paint var1 = new Paint();
        var1.setAntiAlias(true);
        var1.setStrokeWidth((float)var0.thisss());
        var1.setShadowLayer(0.0F, 0.0F, 0.0F, var0.be());
        var1.setFakeBoldText(var0.Though());
        if (var0.madness()) {
            var1.setTextSkewX(-0.25F);
        }

        return var1;
    }

    private static ArrayList<String> This(Paint var0, String var1, int var2, int var3) {
        String var4 = var1.replace(" ", "").trim();
        ArrayList var5 = new ArrayList();
        int var6 = var4.length();
        if (var6 > 0) {
            int var7 = 0;
            int var8 = var6 - 1;

            while(true) {
                while(var7 < var8) {
                    for(int var9 = var7; var9 < var6; ++var9) {
                        String var10 = var1.substring(var7, var9);
                        int var11 = PaintUtils.getWidth(var0, var10);
                        if (var11 > var2) {
                            var5.add(var1.substring(var7, var9 - 1));
                            var7 = var9 - 1;
                            break;
                        }

                        if (var9 == var8) {
                            var5.add(var1.substring(var7, var6));
                            var7 = var8;
                            break;
                        }
                    }
                }

                return var5;
            }
        } else {
            return var5;
        }
    }

    static String This(AETextLayerInfo var0, String var1, String var2, LayerInfo var3) {
        int var4 = var0.thing();
        int var5 = var0.of();
        boolean var6 = var0.V();
        ArrayList var7 = new ArrayList();
        int var8;
        int var9;
        Paint var28;
        if (var6) {
            var8 = var1.length();

            for(var9 = 0; var9 < var8; ++var9) {
                var7.add(var1.substring(var9, var9 + 1));
            }
        } else if (!var1.contains("\n") && var0.yet() != 0) {
            var8 = var4 - var0.i().left - var0.i().right;
            var9 = var5 - var0.i().top - var0.i().bottom;
            var28 = This(var0);
            var28.setTextSize((float)var0.yet());
            var7.addAll(This(var28, var1, var8, var9));
        } else {
            String[] var25 = var1.split("\n");
            var9 = var25.length;

            for(int var10 = 0; var10 < var9; ++var10) {
                if (!TextUtils.isEmpty(var25[var10])) {
                    var7.add(var25[var10]);
                }
            }
        }

        Bitmap var26 = Bitmap.createBitmap(var4, var5, Config.ARGB_8888);
        Canvas var27 = new Canvas(var26);
        var27.drawColor(0);
        if (var7.size() > 0) {
            Rect var29 = var0.i();
            Paint var11 = This(var0);
            String var12 = var2;
            if (TextUtils.isEmpty(var2) || !var2.startsWith("/")) {
                var12 = var0.there();
            }

            if (!TextUtils.isEmpty(var12) && var12.startsWith("/") && voidd.isExist(var12)) {
                try {
                    Typeface var13 = Typeface.createFromFile(var12);
                    var11.setTypeface(var13);
                } catch (Exception var24) {
                    var24.printStackTrace();
                }
            }

            var11.setColor(var0.The());
            if (var0.yet() > 0) {
                var11.setTextSize((float)var0.yet());
            } else {
                String var31 = This(var7);
                var11.setTextSize(This((String)var31, (Rect)(new Rect(0, 0, var4, var5)), (Rect)var29, (Paint)var11, 1));
            }

            FontMetrics var32 = var11.getFontMetrics();
            int[] var14 = PaintUtils.getHeight(var11);
            int var15 = var7.size();
            int var16 = var5 - var29.top - var29.bottom;
            int var17 = var16 / var15;
            var11.setAlpha((int)(Math.max(0.0F, Math.min(1.0F, var0.Tempest())) * 255.0F));

            for(int var18 = 0; var18 < var15; ++var18) {
                Rect var19 = new Rect();
                String var20 = (String)var7.get(var18);
                var11.getTextBounds(var20, 0, var20.length(), var19);
                int var21 = PaintUtils.getWidth(var11, (String)var7.get(var18));
                float var22 = 0.0F;
                float var23 = (float)(var29.top + var17 * var18) + (float)(var17 / 2) + ((float)(var14[0] / 2) - var32.bottom);
                if (var0.From().equals("left")) {
                    var27.drawText(var20, (float)var29.left, var23, var11);
                } else if (var0.From().equals("right")) {
                    var27.drawText(var20, (float)(var4 - var29.right - var21), var23, var11);
                } else {
                    var22 = (float)(var29.left + (var4 - var29.left - var29.right - var21) / 2);
                    var27.drawText(var20, var22, var23, var11);
                }
            }
        }

        var27.save();
        var28 = null;
        String var30;
        if (null != var3) {
            var30 = importt.This("Temp", var0.This() + ".png");
        } else {
            var30 = importt.This("Temp", var0.This() + ".png");
        }

        tryy.This(var26, var30, true);
        var26.recycle();
        return var30;
    }

    private static String This(ArrayList<String> var0) {
        String var1 = null;
        int var2 = 0;
        int var3 = var0.size();

        for(int var4 = 0; var4 < var3; ++var4) {
            int var5 = This((String)var0.get(var4));
            if (var5 >= var2) {
                var2 = var5;
                var1 = (String)var0.get(var4);
            }
        }

        return var1;
    }

    private static int This(String var0) {
        int var1 = 0;

        for(int var2 = 0; var2 < var0.length(); ++var2) {
            int var3 = Character.codePointAt(var0, var2);
            if (var3 >= 0 && var3 <= 255) {
                ++var1;
            } else {
                var1 += 2;
            }
        }

        return var1;
    }

    private static float This(String var0, Rect var1, Rect var2, Paint var3, int var4) {
        float var5 = 200.0F;
        int var6 = var1.width() - (var2.left + var2.right);
        int var7 = var1.height() - (var2.bottom + var2.top);
        var3.setTextSize(var5);

        while((PaintUtils.getWidth(var3, var0) >= var6 || PaintUtils.getHeight(var3)[0] >= var7 / var4) && var5 >= 3.0F) {
            var5 -= 3.0F;
            var3.setTextSize(var5);
        }

        return var5;
    }

    static class AEText implements Parcelable {
        public static final Creator<AETextActivity.AEText> CREATOR = new Creator<AETextActivity.AEText>() {
            public AETextActivity.AEText createFromParcel(Parcel var1) {
                return new AETextActivity.AEText(var1);
            }

            public AETextActivity.AEText[] newArray(int var1) {
                return new AETextActivity.AEText[var1];
            }
        };
        private String This;
        private String thing;
        private int of;

        public AEText(String var1, String var2, int var3) {
            this.This = var1;
            this.thing = var2;
            this.of = var3;
        }

        protected AEText(Parcel var1) {
            this.This = var1.readString();
            this.thing = var1.readString();
            this.of = var1.readInt();
        }

        public void writeToParcel(Parcel var1, int var2) {
            var1.writeString(this.This);
            var1.writeString(this.thing);
            var1.writeInt(this.of);
        }

        public int describeContents() {
            return 0;
        }

        public String This() {
            return this.This;
        }

        public String thing() {
            return this.thing;
        }

        public int of() {
            return this.of;
        }
    }

    private class doo implements OnGlobalLayoutListener {
        private View thing;
        private View of;
        private int[] darkness = new int[2];

        public doo(View var2, View var3) {
            this.thing = var2;
            this.of = var3;
        }

        public void onGlobalLayout() {
            Rect var1 = new Rect();
            this.thing.getWindowVisibleDisplayFrame(var1);
            int var2 = this.thing.getRootView().getHeight();
            int var3 = var2 - var1.height();
            int var4;
            if (var3 > 100) {
                this.of.getLocationInWindow(this.darkness);
                var4 = var2 - var3 - this.of.getHeight();
                if (this.darkness[1] > var4) {
                    this.of.setY((float)var4);
                }
            } else {
                var4 = var2 - this.of.getHeight();
                this.of.setY((float)var4);
            }

        }
    }
}

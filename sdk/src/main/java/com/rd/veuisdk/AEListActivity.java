package com.rd.veuisdk;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import android.text.TextUtils;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.TextView;

import com.rd.http.MD5;
import com.rd.lib.ui.ExtButton;
import com.rd.lib.utils.CoreUtils;
import com.rd.lib.utils.ThreadPoolUtils;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.ae.model.AETemplateInfo;
import com.rd.veuisdk.dooo.iff;
import com.rd.veuisdk.dooo.iff.doo;
import com.rd.veuisdk.utils.returnn;
import com.rd.veuisdk.utils.superr;
import com.rd.veuisdk.utils.voidd;

import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class AEListActivity extends BaseActivity {
    private String This = "AEListActivity";
    private ExtButton thing;
    private ExtButton of;
    private TextView darkness;
    private RecyclerView I;
    private iff acknowledge;
    private Context mine;
    private String From = "http://d.56show.com/filemanage2/public/filemanage/file/appData";
    private List<AETemplateInfo> The;
    private final int Tempest = 700;
    private boolean V = false;
    private File i;
    private final int Though = 51;
    private final int thiss = 53;
    private final int be = 59;
    private Handler madness = null;

    public AEListActivity() {
    }

    protected void onCreate(@Nullable Bundle var1) {
        super.onCreate(var1);
        AEListActivity.this.The = new ArrayList();
        AEListActivity.this.setContentView(layout.activity_ae_list_layout);
        AEListActivity.this.mine = AEListActivity.this;
        AEListActivity.this.This();
        AEListActivity.this.darkness();
        AEListActivity.this.thing();
    }

    @SuppressLint("WrongConstant")
    private void This() {
        AEListActivity.this.thing = (ExtButton) AEListActivity.this.findViewById(id.btnRight);
        AEListActivity.this.of = (ExtButton) AEListActivity.this.findViewById(id.btnLeft);
        AEListActivity.this.of.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                AEListActivity.this.onBackPressed();
            }
        });
        AEListActivity.this.darkness = (TextView) AEListActivity.this.findViewById(id.tvTitle);
        AEListActivity.this.darkness.setText(string.ae_list);
        AEListActivity.this.thing.setVisibility(8);
        AEListActivity.this.I = (RecyclerView) AEListActivity.this.findViewById(id.recyclerView);
        AEListActivity.this.I.setNestedScrollingEnabled(false);
        StaggeredGridLayoutManager var1 = new StaggeredGridLayoutManager(2, 1);
        AEListActivity.this.I.setLayoutManager(var1);
        AEListActivity.this.I.setItemAnimator(new DefaultItemAnimator());
        AEListActivity.this.acknowledge = new iff(AEListActivity.this);
        AEListActivity.this.acknowledge.This(new doo() {
            public void This(int var1) {
                AEListActivity.this.This(AEListActivity.this.acknowledge.This(var1));
            }
        });
        AEListActivity.this.I.setAdapter(AEListActivity.this.acknowledge);
    }

    protected void onActivityResult(int var1, int var2, Intent var3) {
        super.onActivityResult(var1, var2, var3);
        if (var2 == -1) {
            String var4 = var3.getStringExtra("edit_result");
            Intent var5 = new Intent();
            var5.putExtra("edit_result", var4);
            AEListActivity.this.setResult(-1, var5);
            AEListActivity.this.finish();
        }

    }

    private void This(AETemplateInfo var1) {
        AEDetailActivity.This(AEListActivity.this, var1, 700);
    }

    private void thing() {
        AEListActivity.this.i = AEListActivity.this.mine.getCacheDir();
        if (null != AEListActivity.this.madness) {
            AEListActivity.this.madness.obtainMessage(59).sendToTarget();
        }

        ThreadPoolUtils.execute(new Runnable() {
            public void run() {
                AEListActivity.this.of();
                if (AEListActivity.this.isRunning && null != AEListActivity.this.madness) {
                    AEListActivity.this.madness.obtainMessage(53).sendToTarget();
                }

            }
        });
    }

    private void of() {
        File var1 = new File(AEListActivity.this.i, MD5.getMD5("aelist" + AEListActivity.this.From + "videoae"));
        String var2;
        if (!AEListActivity.this.V && CoreUtils.checkNetworkInfo(AEListActivity.this.mine) != 0) {
            var2 = superr.This(AEListActivity.this.From, "videoae");
            if (!TextUtils.isEmpty(var2)) {
                AEListActivity.this.This(var2);
                String var3 = null;

                try {
                    var3 = URLEncoder.encode(var2, "UTF-8");
                } catch (UnsupportedEncodingException var6) {
                    var6.printStackTrace();
                }

                voidd.writeText2File(var3, var1.getAbsolutePath());
                AEListActivity.this.V = true;
            }
        }

        if (!AEListActivity.this.V && null != var1 && var1.exists()) {
            var2 = voidd.readTxtFile(var1.getAbsolutePath());

            try {
                var2 = URLDecoder.decode(var2, "UTF-8");
                if (!TextUtils.isEmpty(var2)) {
                    AEListActivity.this.This(var2);
                }
            } catch (UnsupportedEncodingException var5) {
                var5.printStackTrace();
            }
        }

    }

    private void This(String var1) {
        JSONObject var2 = null;

        try {
            var2 = new JSONObject(var1);
            if (null != var2 && var2.optInt("code", -1) == 0) {
                JSONArray var3 = var2.optJSONArray("data");
                if (null != var3) {
                    int var4 = var3.length();
                    AEListActivity.this.The.clear();

                    for (int var6 = 0; var6 < var4; ++var6) {
                        JSONObject var5 = var3.getJSONObject(var6);
                        if (null != var5) {
                            String var7 = var5.getString("file");
                            String var8 = var5.getString("name");
                            String var9 = var5.getString("cover");
                            String var10 = var5.getString("updatetime");
                            int var11 = var5.optInt("width", 1);
                            int var12 = var5.optInt("height", 1);
                            String var13 = var5.optString("video");
                            int var14 = var5.optInt("picture_need");
                            int var15 = var5.optInt("text_need");
                            int var16 = var5.optInt("video_need");
                            AETemplateInfo var17 = new AETemplateInfo();
                            var17.I(var7);
                            var17.mine(var9);
                            var17.acknowledge(var8);
                            var17.darkness(var10);
                            var17.This((float) var11 / (float) var12);
                            var17.thing(var13);
                            var17.This(var14, var15, var16);
                            AEListActivity.this.The.add(var17);
                        }
                    }
                }
            }
        } catch (JSONException var18) {
            var18.printStackTrace();
        }

    }

    @SuppressLint("HandlerLeak")
    private void darkness() {
        AEListActivity.this.madness = new Handler() {
            public void handleMessage(Message var1) {
                switch (var1.what) {
                    case 51:
                        returnn.This(AEListActivity.this.mine.getApplicationContext(), string.isloading);
                        break;
                    case 53:
                        returnn.This();
                        AEListActivity.this.acknowledge.This(AEListActivity.this.The);
                    case 59:
                }

            }
        };
    }
}

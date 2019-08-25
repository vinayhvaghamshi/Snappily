package com.rd.veuisdk;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager.widget.ViewPager.OnPageChangeListener;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
//import android.util.//LogUtil
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.HorizontalScrollView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.RadioGroup.LayoutParams;
import android.widget.RadioGroup.OnCheckedChangeListener;

import com.rd.http.MD5;
import com.rd.http.NameValuePair;
import com.rd.lib.ui.ExtButton;
import com.rd.lib.utils.CoreUtils;
//import com.rd.lib.utils.//LogUtil;
import com.rd.lib.utils.ThreadPoolUtils;
import com.rd.net.RdHttpClient;
import com.rd.veuisdk.R.anim;
import com.rd.veuisdk.R.color;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.fragment.finall;
import com.rd.veuisdk.fragment.longg;
import com.rd.veuisdk.fragment.voidd;
import com.rd.veuisdk.ifff.casee;
import com.rd.veuisdk.ifff.neww;
import com.rd.veuisdk.model.AudioMusicInfo;
import com.rd.veuisdk.model.CloudAuthorizationInfo;
import com.rd.veuisdk.model.bytee;
import com.rd.veuisdk.newww.AppConfig;
import com.rd.veuisdk.utils.returnn;
import com.rd.veuisdk.utils.superr;

import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class MoreMusicActivity extends BaseActivity {
    private ViewPager This;
    private RadioGroup thing;
    private HorizontalScrollView of;
    private ExtButton darkness;
    private ExtButton I;
    private TextView acknowledge;
    private IntentFilter mine;
    private MoreMusicActivity.iff From;
    private int The = 1;
    private MoreMusicActivity.doo Tempest;
    private int V = 0;
    private Resources i;
    private int Though = 5;
    private String thiss = "MoreMusicActivity";
    private String be = null;
    private ArrayList<bytee> madness = new ArrayList();
    private File yet;
    private final int there = 568;
    private Handler is;
    private String method;
    private MoreMusicActivity.forr in;
    private finall t;
    private voidd Hamlet;
    private longg II;
    private AudioMusicInfo ii;
    private boolean What;

    @SuppressLint("HandlerLeak")
    public MoreMusicActivity() {
        MoreMusicActivity.this.is = new Handler() {
            public void handleMessage(Message var1) {
                if (var1.what == 568 && MoreMusicActivity.this.isRunning) {
                    int var2 = MoreMusicActivity.this.acknowledge();
                    if (var2 > 0) {
                        int var3 = CoreUtils.dpToPixel(24.0F);
                        LayoutParams var4;
                        if (var2 <= 5) {
                            MoreMusicActivity.this.darkness();
                            var4 = new LayoutParams(0, var3);
                            var4.weight = 1.0F;
                        } else {
                            var4 = new LayoutParams(-2, var3);
                        }

                        int var5 = CoreUtils.dpToPixel(6.0F);
                        var4.leftMargin = var5;
                        var4.rightMargin = var5;
                        MoreMusicActivity.this.Though = var5;

                        for (int var6 = 0; var6 < var2; ++var6) {
                            MoreMusicActivity.this.This(((bytee) MoreMusicActivity.this.madness.get(var6)).This(), var4);
                        }

                        MoreMusicActivity.this.mine();
                        returnn.This();
                    } else {
                        returnn.This();
                        returnn.This(MoreMusicActivity.this, 0, string.load_http_failed, 0);
                    }
                }

            }
        };
        MoreMusicActivity.this.method = "@";
        MoreMusicActivity.this.What = true;
    }

    public static void This(Context var0, boolean var1, String var2, CloudAuthorizationInfo var3) {
        Intent var4 = new Intent(var0, MoreMusicActivity.class);
        var4.putExtra("menu", 2);
        var4.putExtra("_newApi", var1);
        var4.putExtra("param_cloud_authorization", var3);
        var4.putExtra("mCloudMusicUrl", var2);
        ((Activity) var0).startActivityForResult(var4, 1000);
        ((Activity) var0).overridePendingTransition(anim.push_bottom_in, anim.push_top_out);
    }

    public static void This(Context var0, int var1) {
        Intent var2 = new Intent(var0, MoreMusicActivity.class);
        var2.putExtra("menu", 1);
        ((Activity) var0).startActivityForResult(var2, var1);
        ((Activity) var0).overridePendingTransition(anim.push_bottom_in, anim.push_top_out);
    }

    @SuppressLint("ResourceType")
    private void This(String var1, LayoutParams var2) {
        RadioButton var3 = new RadioButton(MoreMusicActivity.this);
        var3.setId(var1.hashCode());
        var3.setText(var1);
        var3.setButtonDrawable(new ColorDrawable(0));
        var3.setBackgroundResource(drawable.more_music_menu_bg);
        var3.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        var3.setTextColor(MoreMusicActivity.this.i.getColor(drawable.radio_music_txcolor));
        var3.setGravity(17);
        var3.setPadding(MoreMusicActivity.this.Though, 0, MoreMusicActivity.this.Though, 0);
        MoreMusicActivity.this.thing.addView(var3, var2);
    }

    private void thing() {
        MoreMusicActivity.this.yet = new File(MoreMusicActivity.this.getCacheDir(), MD5.getMD5(MoreMusicActivity.this.be + "cloud_music_type"));
        ThreadPoolUtils.execute(new Runnable() {
            public void run() {
                boolean var1 = true;
                String var2;
                if (MoreMusicActivity.this.isRunning && CoreUtils.checkNetworkInfo(MoreMusicActivity.this) != 0) {
                    var2 = superr.This(MoreMusicActivity.this.be, "cloud_music_type");
                    if (MoreMusicActivity.this.isRunning && !TextUtils.isEmpty(var2)) {
                        MoreMusicActivity.this.This(var2);
                    }
                }

                if (MoreMusicActivity.this.isRunning && var1 && null != MoreMusicActivity.this.yet && MoreMusicActivity.this.yet.exists()) {
                    var2 = com.rd.veuisdk.utils.voidd.readTxtFile(MoreMusicActivity.this.yet.getAbsolutePath());

                    try {
                        var2 = URLDecoder.decode(var2, "UTF-8");
                        if (!TextUtils.isEmpty(var2)) {
                            MoreMusicActivity.this.This(var2);
                        }
                    } catch (UnsupportedEncodingException var4) {
                        var4.printStackTrace();
                    }
                }

                if (MoreMusicActivity.this.isRunning) {
                    MoreMusicActivity.this.is.obtainMessage(568).sendToTarget();
                }

            }
        });
    }

    private void This(String var1) {
        try {
            JSONObject var2 = new JSONObject(var1);
            if (var2.getInt("code") == 0) {
                JSONArray var3 = var2.getJSONArray("data");
                boolean var4 = false;
                int var7;
                if (null != var3 && (var7 = var3.length()) > 0 && MoreMusicActivity.this.isRunning) {
                    for (int var5 = 0; var5 < var7; ++var5) {
                        MoreMusicActivity.this.madness.add(new bytee(var3.getJSONObject(var5)));
                    }
                }
            }
        } catch (JSONException var6) {
            var6.printStackTrace();
        }

    }

    /**
     * @deprecated
     */
    @Deprecated
    private void of() {
        MoreMusicActivity.this.yet = new File(MoreMusicActivity.this.getCacheDir(), MD5.getMD5("CloudMusicUrl.json"));
        ThreadPoolUtils.execute(new Runnable() {
            public void run() {
                boolean var1 = true;
                String var2;
                if (MoreMusicActivity.this.isRunning && CoreUtils.checkNetworkInfo(MoreMusicActivity.this) != 0) {
                    var2 = RdHttpClient.PostJson(MoreMusicActivity.this.be, new NameValuePair[]{new NameValuePair("type", "android")});
                    AppConfig.setCloudMusic_Music_Url("Hidden", var2);

                    if (MoreMusicActivity.this.isRunning && !TextUtils.isEmpty(var2)) {
                        MoreMusicActivity.this.thing(var2);

                        try {
                            String var3 = URLEncoder.encode(var2, "UTF-8");
                            com.rd.veuisdk.utils.voidd.writeText2File(var3, MoreMusicActivity.this.yet.getAbsolutePath());
                            var1 = false;
                        } catch (UnsupportedEncodingException var5) {
                            var5.printStackTrace();
                        }
                    }
                }

                if (MoreMusicActivity.this.isRunning && var1 && null != MoreMusicActivity.this.yet && MoreMusicActivity.this.yet.exists()) {
                    var2 = com.rd.veuisdk.utils.voidd.readTxtFile(MoreMusicActivity.this.yet.getAbsolutePath());

                    try {
                        var2 = URLDecoder.decode(var2, "UTF-8");
                        if (!TextUtils.isEmpty(var2)) {
                            MoreMusicActivity.this.thing(var2);
                        }
                    } catch (UnsupportedEncodingException var4) {
                        var4.printStackTrace();
                    }
                }

                if (MoreMusicActivity.this.isRunning) {
                    MoreMusicActivity.this.is.obtainMessage(568).sendToTarget();
                }

            }
        });
    }

    /**
     * @deprecated
     */
    @Deprecated
    private void thing(String var1) {
        try {
            JSONObject var2 = new JSONObject(var1);
            if (var2.optBoolean("state", false)) {
                var2 = var2.optJSONObject("result");
                JSONArray var3 = var2.optJSONArray("bgmusic");
                boolean var4 = false;
                int var7;
                if (null != var3 && (var7 = var3.length()) > 0 && MoreMusicActivity.this.isRunning) {
                    for (int var5 = 0; var5 < var7; ++var5) {
                        MoreMusicActivity.this.madness.add(new bytee(var3.getJSONObject(var5)));
                    }
                }
            }
        } catch (JSONException var6) {
            var6.printStackTrace();
        }

    }

    @SuppressLint("WrongConstant")
    protected void onCreate(Bundle var1) {
        super.onCreate(var1);
        MoreMusicActivity.this.i = MoreMusicActivity.this.getResources();
        Intent var2 = MoreMusicActivity.this.getIntent();
        MoreMusicActivity.this.V = var2.getIntExtra("menu", 0);
        MoreMusicActivity.this.be = var2.getStringExtra("mCloudMusicUrl");
        boolean var3 = var2.getBooleanExtra("_newApi", true);
        if (TextUtils.isEmpty(MoreMusicActivity.this.be)) {
            //LogUtile(MoreMusicActivity.this.thiss, "onCreate: mCloudMusicUrl:" + MoreMusicActivity.this.be);
            MoreMusicActivity.this.be = AppConfig.getCloudMusic_Music_Url;
        }

        MoreMusicActivity.this.From = new MoreMusicActivity.iff();
        MoreMusicActivity.this.mine = new IntentFilter();
        MoreMusicActivity.this.mine.addAction("action_right");
        MoreMusicActivity.this.mine.addAction("action_title");
        MoreMusicActivity.this.mine.addAction("webmusicinfo");
        MoreMusicActivity.this.mine.addAction("action_gone_string");
        MoreMusicActivity.this.mine.addAction("item_add");
        casee.This().This(MoreMusicActivity.this);
        com.rd.veuisdk.ifff.thisss.This().This(MoreMusicActivity.this);
        MoreMusicActivity.this.setContentView(R.layout.activity_more_music);
        MoreMusicActivity.this.This = (ViewPager) MoreMusicActivity.this.findViewById(id.vpMusicMain);
        MoreMusicActivity.this.thing = (RadioGroup) MoreMusicActivity.this.findViewById(id.rgMusicGroup);
        MoreMusicActivity.this.of = (HorizontalScrollView) MoreMusicActivity.this.findViewById(id.hsvMenu);
        MoreMusicActivity.this.darkness = (ExtButton) MoreMusicActivity.this.findViewById(id.btnRight);
        MoreMusicActivity.this.I = (ExtButton) MoreMusicActivity.this.findViewById(id.btnLeft);
        MoreMusicActivity.this.acknowledge = (TextView) MoreMusicActivity.this.findViewById(id.tvTitle);
        if (MoreMusicActivity.this.V == 2) {
            MoreMusicActivity.this.This(var3);
            neww.This().This(MoreMusicActivity.this);
            MoreMusicActivity.this.The = 0;
            MoreMusicActivity.this.thing.removeAllViews();
            returnn.This(MoreMusicActivity.this, string.isloading);
            if (var3) {
                MoreMusicActivity.this.thing();
            } else {
                MoreMusicActivity.this.of();
            }

            MoreMusicActivity.this.in = new MoreMusicActivity.forr();
            MoreMusicActivity.this.thing.setOnCheckedChangeListener(MoreMusicActivity.this.in);
        } else if (MoreMusicActivity.this.V == 1) {
            MoreMusicActivity.this.thing.setVisibility(8);
        } else {
            MoreMusicActivity.this.darkness();
            MoreMusicActivity.this.thing.setOnCheckedChangeListener(new OnCheckedChangeListener() {
                public void onCheckedChanged(RadioGroup var1, int var2) {
                    if (var2 == id.rbMyMusic) {
                        MoreMusicActivity.this.This(0);
                    } else if (var2 == id.rbLocalMusic) {
                        MoreMusicActivity.this.This(1);
                    } else if (var2 == id.rbHistoryMusic) {
                        MoreMusicActivity.this.This(2);
                    }

                }
            });
        }

        MoreMusicActivity.this.I();
    }

    @SuppressLint("WrongConstant")
    private void This(boolean var1) {
        if (var1) {
            final CloudAuthorizationInfo var2 = (CloudAuthorizationInfo) MoreMusicActivity.this.getIntent().getParcelableExtra("param_cloud_authorization");
            if (null != var2) {
                MoreMusicActivity.this.findViewById(R.id.sign_layout).setVisibility(0);
                TextView var3 = (TextView) MoreMusicActivity.this.findViewById(id.yun_artist);
                StringBuffer var4 = new StringBuffer();
                if (!TextUtils.isEmpty(var2.This())) {
                    var4.append(var2.This());
                }

                if (!TextUtils.isEmpty(var2.thing())) {
                    if (var4.length() > 0) {
                        var4.append("@");
                    }

                    var4.append(var2.thing());
                }

                String var5 = var4.toString().trim();
                if (var5.contains("@")) {
                    SpannableString var6 = new SpannableString(var5);
                    var6.setSpan(new ClickableSpan() {
                        public void updateDrawState(TextPaint var1) {
                            var1.setColor(MoreMusicActivity.this.getResources().getColor(color.transparent_white));
                            var1.setUnderlineText(true);
                        }

                        public void onClick(View var1) {
                            if (!TextUtils.isEmpty(var2.of())) {
                                Uri var2x = Uri.parse(var2.of());
                                Intent var3 = new Intent("android.intent.action.VIEW", var2x);
                                MoreMusicActivity.this.startActivity(var3);
                            }

                        }
                    }, var5.indexOf("@") + 1, var5.length(), 33);
                    var3.setText(var6);
                    var3.setMovementMethod(LinkMovementMethod.getInstance());
                } else {
                    var3.setText(var5);
                }

                if (!TextUtils.isEmpty(var2.darkness())) {
                    TextView var8 = (TextView) MoreMusicActivity.this.findViewById(id.yun_sign);
                    var5 = var2.darkness();
                    SpannableString var7 = new SpannableString(var5);
                    var7.setSpan(new ClickableSpan() {
                        public void updateDrawState(TextPaint var1) {
                            var1.setColor(MoreMusicActivity.this.getResources().getColor(color.transparent_white));
                            var1.setUnderlineText(true);
                        }

                        public void onClick(View var1) {
                            if (!TextUtils.isEmpty(var2.I())) {
                                MusicSignActivity.This(MoreMusicActivity.this, var2.I());
                            }

                        }
                    }, 0, var5.length(), 33);
                    var8.setText(var7);
                    var8.setMovementMethod(LinkMovementMethod.getInstance());
                }
            }
        }

    }

    private void darkness() {
        int var1 = CoreUtils.getMetrics().widthPixels;
        MoreMusicActivity.this.thing.setLayoutParams(new android.widget.LinearLayout.LayoutParams(var1, CoreUtils.dpToPixel(50.0F)));
    }

    protected void onResume() {
        MoreMusicActivity.this.registerReceiver(MoreMusicActivity.this.From, MoreMusicActivity.this.mine);
        super.onResume();
    }

    protected void onPause() {
        super.onPause();
        MoreMusicActivity.this.unregisterReceiver(MoreMusicActivity.this.From);
    }

    protected void onDestroy() {
        super.onDestroy();
        MoreMusicActivity.this.From = null;
        MoreMusicActivity.this.thing.setOnCheckedChangeListener((OnCheckedChangeListener) null);
        MoreMusicActivity.this.in = null;
        casee.This().darkness();
        com.rd.veuisdk.ifff.thisss.This().of();
        if (null != MoreMusicActivity.this.madness) {
            for (int var1 = 0; var1 < MoreMusicActivity.this.madness.size(); ++var1) {
                ArrayList var2 = ((bytee) MoreMusicActivity.this.madness.get(var1)).thing();
                if (null != var2) {
                    var2.clear();
                    var2 = null;
                }

                MoreMusicActivity.this.madness.remove(var1);
            }

            MoreMusicActivity.this.madness.clear();
        }

    }

    private void This(int var1) {
        switch (var1) {
            case 0:
                MoreMusicActivity.this.acknowledge.setText(string.activity_label_select_music);
                MoreMusicActivity.this.t.This();
                MoreMusicActivity.this.Hamlet.onPause();
                MoreMusicActivity.this.II.onPause();
                break;
            case 1:
                MoreMusicActivity.this.t.onPause();
                MoreMusicActivity.this.II.onPause();
                break;
            case 2:
                MoreMusicActivity.this.t.onPause();
                MoreMusicActivity.this.Hamlet.onPause();
        }

        MoreMusicActivity.this.The = var1;
        if (MoreMusicActivity.this.This.getCurrentItem() != var1) {
            MoreMusicActivity.this.This.setCurrentItem(var1, true);
        }

    }

    private void thing(int var1) {
        if (MoreMusicActivity.this.This.getCurrentItem() != var1) {
            MoreMusicActivity.this.This.setCurrentItem(var1, true);
        }

        if (null != MoreMusicActivity.this.Tempest) {
            MoreMusicActivity.this.Tempest.This(MoreMusicActivity.this.The, var1);
        }

        MoreMusicActivity.this.The = var1;
    }

    @SuppressLint("WrongConstant")
    private void I() {
        MoreMusicActivity.this.acknowledge.setText(string.activity_label_select_music);
        MoreMusicActivity.this.darkness.setBackgroundResource(0);
        MoreMusicActivity.this.darkness.setVisibility(8);
        MoreMusicActivity.this.I.setCompoundDrawablesWithIntrinsicBounds(drawable.public_menu_cancel, 0, 0, 0);
        MoreMusicActivity.this.I.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                MoreMusicActivity.this.onBackPressed();
            }
        });
        MoreMusicActivity.this.darkness.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                MoreMusicActivity.this.This();
            }
        });
        if (MoreMusicActivity.this.V != 2) {
            if (MoreMusicActivity.this.The != 1) {
                MoreMusicActivity.this.mine();
            } else {
                MoreMusicActivity.this.This.post(new Runnable() {
                    public void run() {
                        MoreMusicActivity.this.mine();
                    }
                });
            }
        }

    }

    private int acknowledge() {
        return null != MoreMusicActivity.this.madness ? MoreMusicActivity.this.madness.size() : 0;
    }

    private void mine() {
        if (MoreMusicActivity.this.Tempest == null) {
            MoreMusicActivity.this.Tempest = new MoreMusicActivity.doo(MoreMusicActivity.this.getSupportFragmentManager());
        }

        MoreMusicActivity.this.This.setAdapter(MoreMusicActivity.this.Tempest);
        if (MoreMusicActivity.this.V != 1) {
            if (MoreMusicActivity.this.V == 2) {
                int var1 = MoreMusicActivity.this.acknowledge();
                if (var1 > 0) {
                    MoreMusicActivity.this.This.setOffscreenPageLimit(var1);
                    MoreMusicActivity.this.thing.check(((bytee) MoreMusicActivity.this.madness.get(0)).This().hashCode());
                }

                MoreMusicActivity.this.This.setOnPageChangeListener(new OnPageChangeListener() {
                    public void onPageScrollStateChanged(int var1) {
                    }

                    public void onPageScrolled(int var1, float var2, int var3) {
                    }

                    public void onPageSelected(int var1) {
                        if (MoreMusicActivity.this.acknowledge() > 0) {
                            int var2 = ((bytee) MoreMusicActivity.this.madness.get(var1)).This().hashCode();
                            MoreMusicActivity.this.thing.check(var2);
                        }

                    }
                });
            } else {
                MoreMusicActivity.this.This.setOffscreenPageLimit(3);
                MoreMusicActivity.this.The = 1;
                MoreMusicActivity.this.This.setOnPageChangeListener(new OnPageChangeListener() {
                    public void onPageScrollStateChanged(int var1) {
                    }

                    public void onPageScrolled(int var1, float var2, int var3) {
                    }

                    public void onPageSelected(int var1) {
                        if (var1 == 0) {
                            MoreMusicActivity.this.thing.check(id.rbMidSide);
                        } else if (var1 == 1) {
                            MoreMusicActivity.this.thing.check(id.rbLocalMusic);
                        } else if (var1 == 2) {
                            MoreMusicActivity.this.thing.check(id.rbHistoryMusic);
                        }

                    }
                });
                MoreMusicActivity.this.This.setCurrentItem(MoreMusicActivity.this.The);
                MoreMusicActivity.this.thing.check(id.rbLocalMusic);
            }
        }

    }

    protected void This() {
        Intent var1 = new Intent();
        var1.putExtra("musicinfo.....", MoreMusicActivity.this.ii);
        MoreMusicActivity.this.setResult(-1, var1);
        MoreMusicActivity.this.finish();
    }

    public void clickView(View var1) {
        int var2 = var1.getId();
        if (var2 == id.public_menu_cancel) {
            MoreMusicActivity.this.onBackPressed();
        }

    }

    public void onBackPressed() {
        MoreMusicActivity.this.setResult(0);
        MoreMusicActivity.this.finish();
    }

    @SuppressLint("WrongConstant")
    private class iff extends BroadcastReceiver {
        private iff() {
        }

        public void onReceive(Context var1, Intent var2) {
            String var3 = var2.getAction();
            String var4;
            if (var3.equals("action_title")) {
                var4 = var2.getStringExtra("content_string");
                if (MoreMusicActivity.this.This.getCurrentItem() == 1) {
                    MoreMusicActivity.this.acknowledge.setText(var4);
                } else {
                    MoreMusicActivity.this.acknowledge.setText(string.activity_label_select_music);
                }
            } else if (var3.equals("action_right")) {
                var4 = var2.getStringExtra("content_string");
                MoreMusicActivity.this.darkness.setVisibility(0);
                MoreMusicActivity.this.darkness.setText(var4);
                if (TextUtils.equals(var4, MoreMusicActivity.this.getString(string.right))) {
                    MoreMusicActivity.this.darkness.setTextColor(MoreMusicActivity.this.getResources().getColor(color.edit_rightbtn_textcolor));
                    MoreMusicActivity.this.darkness.setEnabled(true);
                } else {
                    MoreMusicActivity.this.darkness.setTextColor(MoreMusicActivity.this.getResources().getColor(color.transparent_white));
                    MoreMusicActivity.this.darkness.setEnabled(false);
                }
            } else if (var3.equals("webmusicinfo")) {
                MoreMusicActivity.this.ii = (AudioMusicInfo) var2.getParcelableExtra("content_string");
            } else if (var3.equals("action_gone_string")) {
                MoreMusicActivity.this.What = var2.getBooleanExtra("visibible_extra", true);
                MoreMusicActivity.this.thing.setVisibility(MoreMusicActivity.this.What ? 0 : 8);
            } else if (var3.equals("item_add")) {
                MoreMusicActivity.this.ii = (AudioMusicInfo) var2.getParcelableExtra("content_string");
                MoreMusicActivity.this.This();
            } else {
//                ////LogUtiltil.i(MoreMusicActivity.this.thiss, "TitleReceiver" + var2.getAction());
            }

        }
    }

    private class doo extends FragmentPagerAdapter {
        private ArrayList<Fragment> thing = new ArrayList<>();

        public doo(FragmentManager var2) {
            super(var2);
            int var3;
            if (MoreMusicActivity.this.V != 2) {
                if (MoreMusicActivity.this.V == 1) {
                    MoreMusicActivity.this.Hamlet = new voidd();
                } else if (var2.getFragments() != null && var2.getFragments().size() > 0) {
                    for (var3 = 0; var3 < var2.getFragments().size(); ++var3) {
                        Fragment var4 = (Fragment) var2.getFragments().get(var3);
                        if (var4 instanceof finall) {
                            MoreMusicActivity.this.t = (finall) var4;
                        } else if (var4 instanceof voidd) {
                            MoreMusicActivity.this.Hamlet = (voidd) var4;
                        } else if (var4 instanceof longg) {
                            MoreMusicActivity.this.II = (longg) var4;
                        }
                    }
                } else {
                    MoreMusicActivity.this.t = new finall();
                    MoreMusicActivity.this.Hamlet = new voidd();
                    MoreMusicActivity.this.II = new longg();
                }
            }

            if (MoreMusicActivity.this.V == 1) {
                this.thing.add(MoreMusicActivity.this.Hamlet);
            } else if (MoreMusicActivity.this.V == 2) {
                for (var3 = 0; var3 < MoreMusicActivity.this.madness.size(); ++var3) {
                    com.rd.veuisdk.fragment.neww var5 = new com.rd.veuisdk.fragment.neww();
                    var5.This((bytee) MoreMusicActivity.this.madness.get(var3));
                    this.thing.add(var5);
                }
            } else {
                this.thing.add(MoreMusicActivity.this.t);
                this.thing.add(MoreMusicActivity.this.Hamlet);
                this.thing.add(MoreMusicActivity.this.II);
            }

        }

        public void This(int var1, int var2) {
            com.rd.veuisdk.fragment.neww var3 = (com.rd.veuisdk.fragment.neww) this.thing.get(var1);
            if (null != var3) {
                var3.onPause();
            }

            var3 = (com.rd.veuisdk.fragment.neww) this.thing.get(var2);
            if (null != var3) {
                var3.onResume();
            }

        }

        public int getCount() {
            return this.thing.size();
        }

        public Fragment getItem(int var1) {
            return (Fragment) this.thing.get(var1);
        }
    }

    private class forr implements OnCheckedChangeListener {
        int This;
        int thing;
        int of;

        private forr() {
            this.This = 4;
            this.thing = MoreMusicActivity.this.i.getColor(color.white);
            this.of = MoreMusicActivity.this.i.getColor(color.sub_menu_bgcolor);
        }

        public void onCheckedChanged(RadioGroup var1, int var2) {
            int var3 = 0;
            int var4 = MoreMusicActivity.this.acknowledge();
            if (var4 > 0) {
                int var5;
                for (var5 = 0; var5 < var4; ++var5) {
                    if (((bytee) MoreMusicActivity.this.madness.get(var5)).This().hashCode() == var2) {
                        var3 = var5;
                        break;
                    }
                }

                if (var3 > this.This) {
                    MoreMusicActivity.this.of.setScrollX((MoreMusicActivity.this.thing.getChildAt(0).getWidth() + MoreMusicActivity.this.Though * this.This) * (var3 - this.This));
                } else {
                    MoreMusicActivity.this.of.setScrollX(0);
                }

                for (var5 = 0; var5 < MoreMusicActivity.this.thing.getChildCount(); ++var5) {
                    RadioButton var6 = (RadioButton) MoreMusicActivity.this.thing.getChildAt(var5);
                    if (null != var6) {
                        var6.setTextColor(var5 == var3 ? this.of : this.thing);
                    }
                }

                MoreMusicActivity.this.thing(var3);
            }

        }
    }
}

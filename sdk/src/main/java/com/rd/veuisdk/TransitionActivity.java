package com.rd.veuisdk;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.AdapterView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.GridView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.CompoundButton.OnCheckedChangeListener;
import android.widget.SeekBar.OnSeekBarChangeListener;

import com.rd.downfile.utils.DownLoadUtils;
import com.rd.downfile.utils.IDownListener;
import com.rd.http.MD5;
import com.rd.lib.ui.ExtButton;
import com.rd.lib.utils.CoreUtils;
//import com.rd.lib.utils.//LogUtil;
import com.rd.lib.utils.ThreadPoolUtils;
import com.rd.vecore.models.Transition;
import com.rd.vecore.models.TransitionType;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.dooo.catchh;
import com.rd.veuisdk.ifff.longg;
import com.rd.veuisdk.manager.UIConfiguration;
import com.rd.veuisdk.model.whilee;
import com.rd.veuisdk.utils.importt;
import com.rd.veuisdk.utils.returnn;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;

public class TransitionActivity extends BaseActivity {
    private float This;
    private Transition thing;
    private boolean of = false;
    private catchh darkness;
    private int I;
    private GridView acknowledge;
    private CheckBox mine;
    private TextView From;
    private SeekBar The;
    private gotoo Tempest;
    private final int V = 1561;
    String var3 = null;
    @SuppressLint("HandlerLeak")
    private Handler i = new Handler() {
        public void handleMessage(Message var1) {
            super.handleMessage(var1);
            switch (var1.what) {
                case 1561:
                    if (null != TransitionActivity.this.Tempest) {
                        TransitionActivity.this.darkness.This(TransitionActivity.this.Tempest.This());
                    }
                    setMe();
                    returnn.This();
                default:
            }
        }
    };

    private synchronized void setMe() {
        try {
            if (this.thing != null) {
                for (int i = 0; i < darkness.getCount(); i++) {
                    whilee whilee = this.darkness.This(i);
                    if (whilee.darkness().equals(this.thing.getTitle())) {
                        TransitionActivity.this.This(i);
                    }
                }
                //Log.d("NewHidden", this.thing.getTitle() + " and " + this.thing.getType() + " and " + this.thing + " and " + this.I);
            } else {
                Log.d("NewHidden", "OKk error");
            }
        } catch (Exception ex) {
            Log.e("Error", ex.getMessage() + " and " + ex.toString());
        }
    }

    private ArrayList<Long> Though = null;

    public TransitionActivity() {
    }

    protected void onCreate(Bundle var1) {
        super.onCreate(var1);
        longg.This().This(this);
        this.mStrActivityPageName = this.getString(string.transition);
        this.TAG = "TransitionActivity";
        this.setContentView(R.layout.activity_transition_preview);
        this.darkness = new catchh(this);
        this.thing = (Transition) this.getIntent().getParcelableExtra("intent_extra_transition");
        this.I = this.getIntent().getIntExtra("intent_transition_count", 1);

        if (this.thing == null) {
            this.thing = new Transition(TransitionType.TRANSITION_NULL);
        }

        if (TextUtils.isEmpty(this.thing.getTitle())) {
            this.thing.setTitle(this.getString(string.none));
        }

        this.This = this.thing.getDuration();
        this.thing();
        this.acknowledge.setAdapter(this.darkness);
        this.acknowledge.setOnItemClickListener(new OnItemClickListener() {
            public void onItemClick(AdapterView<?> var1, View var2, int var3, long var4) {
                TransitionActivity.this.This(var3);
            }
        });
        this.Tempest = new gotoo(this);
        UIConfiguration var2 = SdkEntry.getSdkService().of();
        if (null != var2) {
            var3 = var2.transitionUrl;
            if (!TextUtils.isEmpty(var3)) {
                this.mine.setChecked(false);
                returnn.This(this, string.isloading);
            }
        }

        ThreadPoolUtils.executeEx(new Runnable() {
            public void run() {
                TransitionActivity.this.Tempest.This(var3);
                TransitionActivity.this.i.removeMessages(1561);
                TransitionActivity.this.i.sendEmptyMessage(1561);
            }
        });
    }

    private void This(int var1) {
        Transition var2 = this.thing(var1);
        if (null != var2) {
            this.thing = var2;
        }

        this.mine.setChecked(false);
    }

    private Transition thing(int var1) {
        whilee var2 = this.darkness.This(var1);
        if (this.Tempest.thing()) {
            if (var1 >= 8 && !var2.The()) {
                if (CoreUtils.checkNetworkInfo(this) == 0) {
                    this.onToast(this.getString(string.please_check_network));
                    return null;
                } else {
                    this.darkness.thing(var1);
                    this.This(var1, var2);
                    return null;
                }
            } else {
                this.darkness.thing(var1);
                return this.This(var2);
            }
        } else {
            this.darkness.thing(var1);
            return this.This(var2);
        }
    }

    private Transition This(whilee var1) {
        String var3 = var1.darkness();
        TransitionType var2;
        if (var3.equals(this.getString(string.none))) {
            var2 = TransitionType.TRANSITION_NULL;
        } else if (var3.equals(this.getString(string.show_style_item_recovery))) {
            var2 = TransitionType.TRANSITION_OVERLAP;
        } else if (var3.equals(this.getString(string.show_style_item_to_up))) {
            var2 = TransitionType.TRANSITION_TO_UP;
        } else if (var3.equals(this.getString(string.show_style_item_to_down))) {
            var2 = TransitionType.TRANSITION_TO_DOWN;
        } else if (var3.equals(this.getString(string.show_style_item_to_left))) {
            var2 = TransitionType.TRANSITION_TO_LEFT;
        } else if (var3.equals(this.getString(string.show_style_item_to_right))) {
            var2 = TransitionType.TRANSITION_TO_RIGHT;
        } else if (var3.equals(this.getString(string.show_style_item_flash_white))) {
            var2 = TransitionType.TRANSITION_BLINK_WHITE;
        } else if (var3.equals(this.getString(string.show_style_item_flash_black))) {
            var2 = TransitionType.TRANSITION_BLINK_BLACK;
        } else {
            var2 = TransitionType.TRANSITION_GRAY;
        }

        Transition var4 = new Transition(var2, var1.From());
        var4.setTitle(var1.darkness());
        return var4;
    }

    protected void onDestroy() {
        this.i.removeMessages(1561);
        this.acknowledge.setOnItemClickListener((OnItemClickListener) null);
        if (null != this.darkness) {
            this.darkness.thing();
        }

        if (null != this.Though) {
            this.Though.clear();
        }

        super.onDestroy();
        if (null != this.Tempest) {
            this.Tempest.darkness();
            this.Tempest = null;
        }

        longg.This().thing();
    }

    public void onBackPressed() {
        this.i.post(new Runnable() {
            public void run() {
                TransitionActivity.this.finish();
                TransitionActivity.this.overridePendingTransition(0, 0);
            }
        });
    }

    private Transition This() {
        Random var1 = new Random();
        int var2;
        if (!this.Tempest.thing()) {
            var2 = var1.nextInt(this.darkness.getCount());
        } else {
            var2 = this.darkness.This();
        }

        return this.thing(var2);
    }

    @SuppressLint("WrongConstant")
    private void thing() {
        this.acknowledge = (GridView) this.findViewById(id.gridview_transition);
        this.mine = (CheckBox) this.findViewById(id.cbRandomTransition);
        this.From = (TextView) this.findViewById(id.tvTransitionDuration);
        this.The = (SeekBar) this.findViewById(id.sbTransitionTime);
        this.mine.setOnCheckedChangeListener(new OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton var1, boolean var2) {
                if (var2) {
                    TransitionActivity.this.darkness.thing(-1);
                }
            }
        });
        ((CheckBox) this.findViewById(id.cbTransitionApplyToAll)).setOnCheckedChangeListener(new OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton var1, boolean var2) {
                TransitionActivity.this.of = var2;
            }
        });
        ExtButton var1 = (ExtButton) this.findViewById(id.btnLeft);
        ExtButton var2 = (ExtButton) this.findViewById(id.btnRight);
        var1.setCompoundDrawablesWithIntrinsicBounds(drawable.public_menu_cancel, 0, 0, 0);
        var2.setText("");
        var2.setCompoundDrawablesWithIntrinsicBounds(0, 0, drawable.public_menu_sure, 0);
        var2.setVisibility(0);
        var2.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                ArrayList<Transition> var2 = new ArrayList<>();
                int var3;
                if (TransitionActivity.this.mine.isChecked()) {
                    if (TransitionActivity.this.of) {
                        for (var3 = 0; var3 < TransitionActivity.this.I; ++var3) {
                            var2.add(TransitionActivity.this.This());
                        }
                    } else {
                        var2.add(TransitionActivity.this.This());
                    }
                } else {
                    if (null == TransitionActivity.this.thing) {
                        TransitionActivity.this.thing = TransitionActivity.this.This(TransitionActivity.this.darkness.This(0));
                    }

                    if (TransitionActivity.this.of) {
                        for (var3 = 0; var3 < TransitionActivity.this.I; ++var3) {
                            var2.add(TransitionActivity.this.thing);
                        }
                    } else {
                        var2.add(TransitionActivity.this.thing);
                    }
                }

                Iterator var5 = var2.iterator();

                while (var5.hasNext()) {
                    Transition var4 = (Transition) var5.next();
                    var4.setDuration(TransitionActivity.this.This);
                }

                Intent var6 = new Intent();
                var6.putExtra("intent_extra_transition", var2);
                var6.putExtra("transition_apply_to_all", TransitionActivity.this.of);
                TransitionActivity.this.setResult(-1, var6);
                TransitionActivity.this.onBackPressed();
            }
        });
        var1.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                TransitionActivity.this.setResult(0);
                TransitionActivity.this.onBackPressed();
            }
        });
        ((TextView) this.findViewById(id.tvTitle)).setText(this.mStrActivityPageName);
        this.The.setOnSeekBarChangeListener(new OnSeekBarChangeListener() {
            public void onStopTrackingTouch(SeekBar var1) {
            }

            public void onStartTrackingTouch(SeekBar var1) {
            }

            public void onProgressChanged(SeekBar var1, int var2, boolean var3) {
                double var4 = (double) (0.3F + (float) var2 / 100.0F);
                DecimalFormat var6 = new DecimalFormat("##0.00");
                String var7 = var6.format(var4);
                TransitionActivity.this.From.setText(TransitionActivity.this.getString(string.long_s, new Object[]{var7}));
                TransitionActivity.this.This = (float) var4;
            }
        });
        double var3 = (double) this.This;
        DecimalFormat var5 = new DecimalFormat("##0.00");
        String var6 = var5.format(var3);
        this.From.setText(this.getString(string.long_s, new Object[]{var6}));
        this.The.setProgress((int) ((var3 - 0.3D) * 100.0D));
    }

    private String thing(whilee var1) {
        return importt.acknowledge() + "/" + MD5.getMD5(var1.of()) + ".jpg";
    }

    private void This(int var1, final whilee var2) {
        if (null == this.Though) {
            this.Though = new ArrayList();
        }

        if (!this.Though.contains((long) var1)) {
            DownLoadUtils var3 = new DownLoadUtils(this, (long) var1, var2.of(), this.thing(var2));
            var3.setConfig(0L, 50, 100);
            //LogUtil.i(this.TAG, "downTransition: " + var1);
            var3.DownFile(new IDownListener() {
                public void onFailed(long var1, int var3) {
                    Log.e(TransitionActivity.this.TAG, "onFailed: " + var1 + var3);
                    if (TransitionActivity.this.isRunning) {
                        TransitionActivity.this.onToast(TransitionActivity.this.getString(string.download_failed));
                    }

                    if (null != TransitionActivity.this.Though) {
                        TransitionActivity.this.Though.remove(var1);
                    }

                }

                public void onProgress(long var1, int var3) {
                    if (TransitionActivity.this.isRunning) {
                    }

                }

                public void Finished(long var1, String var3) {
                    //LogUtil.i(TransitionActivity.this.TAG, "Finished: " + var3);
                    if (TransitionActivity.this.isRunning) {
                        var2.of(var3);
                        longg.This().This(var2);
                        TransitionActivity.this.Though.remove(var1);
                        TransitionActivity.this.This((int) var1);
                    }

                }

                public void Canceled(long var1) {
                    Log.e(TransitionActivity.this.TAG, "Canceled: " + var1);
                    if (TransitionActivity.this.isRunning) {
                        TransitionActivity.this.onToast(TransitionActivity.this.getString(string.download_failed));
                    }

                    if (null != TransitionActivity.this.Though) {
                        TransitionActivity.this.Though.remove(var1);
                    }

                }
            });
            if (this.isRunning) {
                this.Though.add((long) var1);
            }
        } else {
            Log.e(this.TAG, "download " + var2.of() + "  is mDownloading");
        }

    }
}

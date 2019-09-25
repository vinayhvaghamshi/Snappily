package com.rd.veuisdk;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.RadioGroup.OnCheckedChangeListener;
import android.widget.SeekBar.OnSeekBarChangeListener;

import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.string;
import com.rd.lib.ui.ExtImageView;
import com.rd.veuisdk.ui.ExtSeekBar;
import com.rd.veuisdk.utils.intt;

public class RecorderConfigActivity extends BaseActivity {
    private ExtSeekBar mSeekBar;
    private final int MIN_BITRATE = 400;
    private final int MAX_BITRATE = 3000;
    private int max = 2600;
    private RadioGroup radioGroup;
    private RadioButton mRadioButton0;
    private RadioButton mRadioButton1;
    private RadioButton mRadioButton2;
    private RadioButton mRadioButton3;
    private int size_mode = 0;

    public RecorderConfigActivity() {
    }

    protected void onCreate(Bundle var1) {
        super.onCreate(var1);
        this.setContentView(R.layout.activity_record_config);
        ExtImageView var2 = (ExtImageView) this.findViewById(R.id.btnLeft);
        var2.setOnClickListener(new OnClickListener() {
            public void onClick(View var1) {
                RecorderConfigActivity.this.onBackPressed();
            }
        });
        TextView var3 = (TextView) this.findViewById(id.tvTitle);
        var3.setText(string.setting);
        this.mRadioButton0 = (RadioButton) this.findViewById(id.rbSize_0);
        this.mRadioButton1 = (RadioButton) this.findViewById(id.rbSize_1);
        this.mRadioButton2 = (RadioButton) this.findViewById(id.rbSize_2);
        this.mRadioButton3 = (RadioButton) this.findViewById(id.rbSize_3);
        this.mSeekBar = (ExtSeekBar) this.findViewById(id.sbBitrateBar);
        this.mSeekBar.This(400);
        this.mSeekBar.setOnSeekBarChangeListener(new OnSeekBarChangeListener() {
            public void onProgressChanged(SeekBar var1, int var2, boolean var3) {
            }

            public void onStartTrackingTouch(SeekBar var1) {
            }

            public void onStopTrackingTouch(SeekBar var1) {
            }
        });
        this.mSeekBar.setMax(this.max);
        this.mSeekBar.setProgress(intt.yet() - 400);
        this.radioGroup = (RadioGroup) this.findViewById(id.recordSizeRG);
        this.radioGroup.setOnCheckedChangeListener(new OnCheckedChangeListener() {
            public void onCheckedChanged(RadioGroup var1, int var2) {
                RecorderConfigActivity.this.mRadioButton0.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
                RecorderConfigActivity.this.mRadioButton1.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
                RecorderConfigActivity.this.mRadioButton2.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
                RecorderConfigActivity.this.mRadioButton3.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
                if (var2 == id.rbSize_0) {
                    RecorderConfigActivity.this.mSeekBar.setProgress(0);
                    RecorderConfigActivity.this.mRadioButton0.setCompoundDrawablesWithIntrinsicBounds(0, 0, drawable.config_rb_p, 0);
                } else if (var2 == id.rbSize_1) {
                    RecorderConfigActivity.this.mSeekBar.setProgress(450);
                    RecorderConfigActivity.this.mRadioButton1.setCompoundDrawablesWithIntrinsicBounds(0, 0, drawable.config_rb_p, 0);
                } else if (var2 == id.rbSize_2) {
                    RecorderConfigActivity.this.mSeekBar.setProgress(1400);
                    RecorderConfigActivity.this.mRadioButton2.setCompoundDrawablesWithIntrinsicBounds(0, 0, drawable.config_rb_p, 0);
                } else if (var2 == id.rbSize_3) {
                    RecorderConfigActivity.this.mSeekBar.setProgress(RecorderConfigActivity.this.max);
                    RecorderConfigActivity.this.mRadioButton3.setCompoundDrawablesWithIntrinsicBounds(0, 0, drawable.config_rb_p, 0);
                }

            }
        });
        int var4 = intt.there();
        if (var4 == 0) {
            this.mRadioButton0.setCompoundDrawablesWithIntrinsicBounds(0, 0, drawable.config_rb_p, 0);
            this.radioGroup.check(id.rbSize_0);
        } else if (var4 == 1) {
            this.mRadioButton1.setCompoundDrawablesWithIntrinsicBounds(0, 0, drawable.config_rb_p, 0);
            this.radioGroup.check(id.rbSize_1);
        } else if (var4 == 2) {
            this.mRadioButton2.setCompoundDrawablesWithIntrinsicBounds(0, 0, drawable.config_rb_p, 0);
            this.radioGroup.check(id.rbSize_2);
        } else {
            this.mRadioButton3.setCompoundDrawablesWithIntrinsicBounds(0, 0, drawable.config_rb_p, 0);
            this.radioGroup.check(id.rbSize_3);
        }

    }

    public void onBackPressed() {
        int var1 = Math.min(3000, 400 + this.mSeekBar.getProgress());
        int var2 = this.radioGroup.getCheckedRadioButtonId();
        if (var2 == id.rbSize_0) {
            this.size_mode = 0;
        } else if (var2 == id.rbSize_1) {
            this.size_mode = 1;
        } else if (var2 == id.rbSize_2) {
            this.size_mode = 2;
        } else if (var2 == id.rbSize_3) {
            this.size_mode = 3;
        }

        Log.d("Himmde", var1 + " and " + this.size_mode + " and " + this.mSeekBar.getProgress());

        intt.This(var1, this.size_mode);
        this.setResult(-1);
        super.onBackPressed();
    }
}

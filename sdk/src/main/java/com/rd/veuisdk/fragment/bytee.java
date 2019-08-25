
package com.rd.veuisdk.fragment;

import android.content.Context;
import android.content.DialogInterface;
import android.content.DialogInterface.OnClickListener;
import android.os.Bundle;
import androidx.annotation.Nullable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.SeekBar;
import android.widget.SeekBar.OnSeekBarChangeListener;

import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.ui.ExtFilterSeekBar;
import com.rd.veuisdk.utils.IMediaParamImp;
import com.rd.veuisdk.utils.classs;
import com.rd.veuisdk.utils.returnn;

public class bytee extends forr {
    private classs acknowledge;
    private float mine = 0.0F / 0.0F;
    private float From = 0.0F / 0.0F;
    private float The = 0.0F / 0.0F;
    private float Tempest = 0.0F / 0.0F;
    private float V = 0.0F / 0.0F;
    private float i = 0.0F / 0.0F;
    private int Though = -1;
    private ExtFilterSeekBar thiss;
    private ExtFilterSeekBar be;
    private ExtFilterSeekBar madness;
    private ExtFilterSeekBar yet;
    private ExtFilterSeekBar there;
    private ExtFilterSeekBar is;
    private CheckBox method;
    private CheckBox in;
    private CheckBox t;
    private CheckBox Hamlet;
    private CheckBox II;
    private CheckBox ii;
    private CheckBox What;
    private IMediaParamImp s = null;

    public bytee() {
    }

    public void onAttach(Context var1) {
        super.onAttach(var1);
        bytee.this.acknowledge = (classs) bytee.this.getActivity();
    }

    public static bytee This() {
        bytee var0 = new bytee();
        return var0;
    }

    @Nullable
    public View onCreateView(LayoutInflater var1, @Nullable ViewGroup var2, Bundle var3) {
        bytee.this.of = var1.inflate(layout.fragment_fiter_config_layout, var2, false);
        bytee.this.V();
        return bytee.this.of;
    }

    public void onViewCreated(View var1, @Nullable Bundle var2) {
        super.onViewCreated(var1, var2);
        IMediaParamImp var3 = bytee.this.acknowledge.thing();
        if (null != var3) {
            bytee.this.mine = var3.darkness();
            bytee.this.From = var3.I();
            bytee.this.The = var3.acknowledge();
            bytee.this.Tempest = var3.mine();
            bytee.this.i = var3.The();
            bytee.this.V = var3.From();
            bytee.this.Though = var3.Tempest();
            bytee.this.I();
        }

    }

    private void I() {
        bytee.this. thiss.This(50);
        float var1 = (float) bytee.this. thiss.getMax() * (bytee.this.mine - -1.0F) / 2.0F;
        if (Float.isNaN(var1)) {
            var1 = (float) bytee.this. thiss.getMax() / 2.0F;
            bytee.this.method.setChecked(false);
            bytee.this. thiss.This(false);
        } else {
            bytee.this.method.setChecked(true);
            bytee.this. thiss.This(true);
        }

        bytee.this. thiss.setProgress((int) var1);
        bytee.this.be.This(25);
        if (Float.isNaN(bytee.this.From)) {
            bytee.this.be.setProgress((int) ((float) bytee.this.be.getMax() * 1.0F / 4.0F));
            bytee.this.in.setChecked(false);
            bytee.this.be.This(false);
        } else {
            bytee.this.be.This(true);
            bytee.this.in.setChecked(true);
            bytee.this.be.setProgress((int) ((float) bytee.this.be.getMax() * bytee.this.From / 4.0F));
        }

        bytee.this.madness.This(50);
        if (Float.isNaN(bytee.this.The)) {
            bytee.this.t.setChecked(false);
            bytee.this.madness.This(false);
            bytee.this.madness.setProgress((int) ((float) (bytee.this.madness.getMax() * 1) / 2.0F));
        } else {
            bytee.this.t.setChecked(true);
            bytee.this.madness.This(true);
            bytee.this.madness.setProgress((int) ((float) bytee.this.madness.getMax() * bytee.this.The / 2.0F));
        }

        if (Float.isNaN(bytee.this.Tempest)) {
            bytee.this.Hamlet.setChecked(false);
            bytee.this.yet.This(false);
        } else {
            bytee.this.Hamlet.setChecked(true);
            bytee.this.yet.This(true);
        }

        bytee.this.yet.setProgress((int) ((float) bytee.this.yet.getMax() * bytee.this.Tempest));
        if (Float.isNaN(bytee.this.V)) {
            bytee.this.II.setChecked(false);
            bytee.this.there.This(false);
        } else {
            bytee.this.there.This(true);
            bytee.this.II.setChecked(true);
        }

        bytee.this.there.setProgress((int) ((float) bytee.this.there.getMax() * bytee.this.V));
        if (-1 != bytee.this.Though) {
            bytee.this.is.This(true);
            bytee.this.ii.setChecked(true);
        } else {
            bytee.this.is.This(false);
            bytee.this.ii.setChecked(false);
        }

        bytee.this.is.setProgress((int) ((float) bytee.this.is.getMax() * bytee.this.i));
    }

    private void This(float var1) {
        bytee.this.mine();
        bytee.this.acknowledge.This(var1);
    }

    public boolean thing() {
        bytee.this.mine();
        return bytee.this.What.isChecked();
    }

    private void acknowledge() {
        bytee.this.mine();
        bytee.this.acknowledge.of();
    }

    private void mine() {
        IMediaParamImp var1 = bytee.this.acknowledge.thing();
        if (null != var1) {
            var1.This(bytee.this.mine);
            var1.thing(bytee.this.From);
            var1.of(bytee.this.The);
            var1.darkness(bytee.this.Tempest);
            var1.I(bytee.this.V);
            var1.acknowledge(bytee.this.i);
            var1.of(bytee.this.Though);
        }

    }

    private void The() {
        bytee.this.mine = 0.0F / 0.0F;
        bytee.this.From = 0.0F / 0.0F;
        bytee.this.The = 0.0F / 0.0F;
        bytee.this.Tempest = 0.0F / 0.0F;
        bytee.this.i = 0.0F / 0.0F;
        bytee.this.V = 0.0F / 0.0F;
        bytee.this.Though = -1;
        bytee.this.I();
        bytee.this.This(0.0F);
    }

    private void Tempest() {
        String var1 = bytee.this.getString(string.toning_reset_msg);
        returnn.This(bytee.this.getContext(), "", var1, bytee.this.getString(string.cancel), new OnClickListener() {
            public void onClick(DialogInterface var1, int var2) {
            }
        }, bytee.this.getString(string.sure), new OnClickListener() {
            public void onClick(DialogInterface var1, int var2) {
                bytee.this.The();
            }
        });
    }

    private void V() {
        bytee.this.What = (CheckBox) bytee.this.This(id.cbToningAll);
        bytee.this.This(id.reset).setOnClickListener(new android.view.View.OnClickListener() {
            public void onClick(View var1) {
                bytee.this.What.setChecked(false);
                bytee.this.Tempest();
            }
        });
        bytee.this.method = (CheckBox) bytee.this.This(id.tvFilterBrightness);
        bytee.this.in = (CheckBox) bytee.this.This(id.tvFilterContrast);
        bytee.this.t = (CheckBox) bytee.this.This(id.tvFilterSaturation);
        bytee.this.Hamlet = (CheckBox) bytee.this.This(id.tvFilterSharpen);
        bytee.this.II = (CheckBox) bytee.this.This(id.tvFilterTemperature);
        bytee.this.ii = (CheckBox) bytee.this.This(id.tvFiltervignette);
        bytee.this. thiss = (ExtFilterSeekBar) bytee.this.This(id.sbar_brightness);
        bytee.this. thiss.setOnSeekBarChangeListener(new OnSeekBarChangeListener() {
            public void onProgressChanged(SeekBar var1, int var2, boolean var3) {
                if (var3) {
                    bytee.this.mine = 2.0F * (float) var2 / (float) var1.getMax() - 1.0F;
                    bytee.this.This(bytee.this.mine);
                }

            }

            public void onStartTrackingTouch(SeekBar var1) {
                bytee.this.method.setChecked(true);
                bytee.this.acknowledge.This(string.filter_config_brightness, bytee.this.mine);
                bytee.this. thiss.This(true);
            }

            public void onStopTrackingTouch(SeekBar var1) {
                bytee.this.mine = 2.0F * (float) var1.getProgress() / (float) var1.getMax() - 1.0F;
                bytee.this.acknowledge();
            }
        });
        bytee.this.be = (ExtFilterSeekBar) bytee.this.This(id.sbar_contrast);
        bytee.this.be.setOnSeekBarChangeListener(new OnSeekBarChangeListener() {
            public void onProgressChanged(SeekBar var1, int var2, boolean var3) {
                if (var3) {
                    bytee.this.From = 4.0F * (float) var2 / (float) var1.getMax();
                    bytee.this.This(bytee.this.From);
                }

            }

            public void onStartTrackingTouch(SeekBar var1) {
                bytee.this.be.This(true);
                bytee.this.in.setChecked(true);
                bytee.this.acknowledge.This(string.filter_config_contrast, bytee.this.From);
            }

            public void onStopTrackingTouch(SeekBar var1) {
                bytee.this.From = 4.0F * (float) var1.getProgress() / (float) var1.getMax();
                bytee.this.acknowledge();
            }
        });
        bytee.this.madness = (ExtFilterSeekBar) bytee.this.This(id.sbar_saturation);
        bytee.this.madness.setOnSeekBarChangeListener(new OnSeekBarChangeListener() {
            public void onProgressChanged(SeekBar var1, int var2, boolean var3) {
                if (var3) {
                    bytee.this.The = 2.0F * (float) var2 / (float) var1.getMax();
                    bytee.this.This(bytee.this.The);
                }

            }

            public void onStartTrackingTouch(SeekBar var1) {
                bytee.this.t.setChecked(true);
                bytee.this.madness.This(true);
                bytee.this.acknowledge.This(string.filter_config_saturation, bytee.this.The);
            }

            public void onStopTrackingTouch(SeekBar var1) {
                bytee.this.The = 2.0F * (float) var1.getProgress() / (float) var1.getMax();
                bytee.this.acknowledge();
            }
        });
        bytee.this.yet = (ExtFilterSeekBar) bytee.this.This(id.sbar_sharpen);
        bytee.this.yet.setOnSeekBarChangeListener(new OnSeekBarChangeListener() {
            public void onProgressChanged(SeekBar var1, int var2, boolean var3) {
                if (var3) {
                    bytee.this.Tempest = 1.0F * (float) var2 / (float) var1.getMax();
                    bytee.this.This(bytee.this.Tempest);
                }

            }

            public void onStartTrackingTouch(SeekBar var1) {
                bytee.this.Hamlet.setChecked(true);
                bytee.this.yet.This(true);
                bytee.this.acknowledge.This(string.filter_config_sharpness, bytee.this.Tempest);
            }

            public void onStopTrackingTouch(SeekBar var1) {
                bytee.this.Tempest = 1.0F * (float) var1.getProgress() / (float) var1.getMax();
                bytee.this.acknowledge();
            }
        });
        bytee.this.there = (ExtFilterSeekBar) bytee.this.This(id.sbar_temperature);
        bytee.this.there.setOnSeekBarChangeListener(new OnSeekBarChangeListener() {
            public void onProgressChanged(SeekBar var1, int var2, boolean var3) {
                if (var3) {
                    bytee.this.V = 1.0F * (float) var2 / (float) var1.getMax();
                    bytee.this.This(bytee.this.V);
                }

            }

            public void onStartTrackingTouch(SeekBar var1) {
                bytee.this.II.setChecked(true);
                bytee.this.there.This(true);
                bytee.this.acknowledge.This(string.filter_config_white_balance, bytee.this.V);
            }

            public void onStopTrackingTouch(SeekBar var1) {
                bytee.this.V = 1.0F * (float) var1.getProgress() / (float) var1.getMax();
                bytee.this.acknowledge();
            }
        });
        bytee.this.is = (ExtFilterSeekBar) bytee.this.This(id.sbar_vignette);
        bytee.this.is.setOnSeekBarChangeListener(new OnSeekBarChangeListener() {
            public void onProgressChanged(SeekBar var1, int var2, boolean var3) {
                if (var3) {
                    bytee.this.i = 1.0F * (float) var1.getProgress() / (float) var1.getMax();
                    if (bytee.this.i >= 0.0F && bytee.this.i <= 1.0F) {
                        bytee.this.Though = 65553;
                    } else {
                        bytee.this.Though = -1;
                    }

                    bytee.this.This(bytee.this.i);
                }

            }

            public void onStartTrackingTouch(SeekBar var1) {
                bytee.this.ii.setChecked(true);
                bytee.this.is.This(true);
                bytee.this.acknowledge.This(string.filter_config_vignette, bytee.this.i);
            }

            public void onStopTrackingTouch(SeekBar var1) {
                bytee.this.i = 1.0F * (float) var1.getProgress() / (float) var1.getMax();
                if (bytee.this.i >= 0.0F && bytee.this.i <= 1.0F) {
                    bytee.this.Though = 65553;
                } else {
                    bytee.this.Though = -1;
                }

                bytee.this.acknowledge();
            }
        });
    }

    public void of() {
        bytee.this.s = bytee.this.acknowledge.thing().i();
        bytee.this.The();
    }

    public void darkness() {
        if (null != bytee.this.s) {
            bytee.this.mine = bytee.this.s.darkness();
            bytee.this.From = bytee.this.s.I();
            bytee.this.The = bytee.this.s.acknowledge();
            bytee.this.Tempest = bytee.this.s.mine();
            bytee.this.i = bytee.this.s.The();
            bytee.this.V = bytee.this.s.From();
            bytee.this.Though = bytee.this.s.Tempest();
        }

        bytee.this.I();
        bytee.this.acknowledge();
    }
}

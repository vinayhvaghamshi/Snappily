package com.rd.recorder;

import android.annotation.SuppressLint;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.util.Log;

import java.util.Calendar;

class tryy implements SensorEventListener {
    private SensorManager darkness;
    private Sensor I;
    private int acknowledge;
    private int mine;
    private int From;
    private long The = 0L;
    private Calendar Tempest;
    boolean This = false;
    boolean thing = false;
    boolean of = false;
    private int V = 0;
    private tryy.doo i;
    private static tryy Though;
    private int thiss = 1;

    @SuppressLint("WrongConstant")
    private tryy(Context var1) {
        if (null != var1) {
            tryy.this.darkness = (SensorManager) var1.getApplicationContext().getSystemService("sensor");
            tryy.this.I = tryy.this.darkness.getDefaultSensor(1);
        }

    }

    public static tryy This(Context var0) {
        if (Though == null) {
            Though = new tryy(var0);
        }

        return Though;
    }

    public void This() {
        if (null != tryy.this.darkness) {
            tryy.this.of();
        }

        tryy.this.I = null;
        tryy.this.darkness = null;
        Though = null;
        Log.d("SensorControler", "onPause");
    }

    public void This(tryy.doo var1) {
        tryy.this.i = var1;
    }

    public void thing() {
        tryy.this.darkness();
        tryy.this.of = true;
        tryy.this.darkness.registerListener(tryy.this, tryy.this.I, 3);
    }

    public void of() {
        tryy.this.darkness.unregisterListener(tryy.this, tryy.this.I);
        tryy.this.of = false;
    }

    public void onAccuracyChanged(Sensor var1, int var2) {
    }

    public void onSensorChanged(SensorEvent var1) {
        if (var1.sensor != null) {
            if (tryy.this.This) {
                tryy.this.darkness();
            } else {
                if (var1.sensor.getType() == 1) {
                    int var2 = (int) var1.values[0];
                    int var3 = (int) var1.values[1];
                    int var4 = (int) var1.values[2];
                    tryy.this.Tempest = Calendar.getInstance();
                    long var5 = tryy.this.Tempest.getTimeInMillis();
                    int var7 = tryy.this.Tempest.get(13);
                    if (tryy.this.V != 0) {
                        int var8 = Math.abs(tryy.this.acknowledge - var2);
                        int var9 = Math.abs(tryy.this.mine - var3);
                        int var10 = Math.abs(tryy.this.From - var4);
                        double var11 = Math.sqrt((double) (var8 * var8 + var9 * var9 + var10 * var10));
                        if (var11 > 1.4D) {
                            tryy.this.V = 2;
                        } else {
                            if (tryy.this.V == 2) {
                                tryy.this.The = var5;
                                tryy.this.thing = true;
                            }

                            if (tryy.this.thing && var5 - tryy.this.The > 500L && !tryy.this.This) {
                                tryy.this.thing = false;
                                if (tryy.this.i != null) {
                                    tryy.this.i.This();
                                }
                            }

                            tryy.this.V = 1;
                        }
                    } else {
                        tryy.this.The = var5;
                        tryy.this.V = 1;
                    }

                    tryy.this.acknowledge = var2;
                    tryy.this.mine = var3;
                    tryy.this.From = var4;
                }

            }
        }
    }

    private void darkness() {
        tryy.this.V = 0;
        tryy.this.thing = false;
        tryy.this.acknowledge = 0;
        tryy.this.mine = 0;
        tryy.this.From = 0;
    }

    public interface doo {
        void This();
    }
}

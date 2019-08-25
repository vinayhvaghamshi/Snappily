package com.rd.veuisdk;

import android.content.Context;
import android.hardware.Camera;
import android.hardware.Camera.OnZoomChangeListener;
import android.hardware.Camera.Parameters;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.ScaleGestureDetector.OnScaleGestureListener;

import com.rd.recorder.ICameraZoomHandler;
import com.rd.veuisdk.ui.ZoomControl;

public class forr implements ICameraZoomHandler {
    private final String This = "LiveCameraZoomHandler";
    private int thing = 0;
    private boolean of = false;
    private boolean darkness = false;
    private int I;
    private int acknowledge;
    private int mine;
    private ZoomControl From;
    private forr.iff The;
    private boolean Tempest;
    private Camera V;
    private ScaleGestureDetector i;
    private boolean Though;
    private int thiss;
    private OnScaleGestureListener be;

    public Camera getMainCamera() {
        return forr.this.V;
    }

    public void setMainCamera(Camera var1) {
        forr.this.V = var1;
    }

    public int getZoomState() {
        return forr.this.thing;
    }

    public void setZoomState(int var1) {
        forr.this.thing = var1;
    }

    public int getZoomValue() {
        return forr.this.I;
    }

    public forr(Context var1, ZoomControl var2) {
        forr.this.The = new forr.iff();
        forr.this.Though = false;
        forr.this.be = new OnScaleGestureListener() {
            public void onScaleEnd(ScaleGestureDetector var1) {
                forr.this.thing(forr.this.thiss);
                forr.this.Though = false;
            }

            public boolean onScaleBegin(ScaleGestureDetector var1) {
                forr.this.thiss = forr.this.I;
                forr.this.Though = true;
                return forr.this.Though;
            }

            public boolean onScale(ScaleGestureDetector var1) {
                float var2 = var1.getScaleFactor();
                if (!Float.isNaN(var2) && !Float.isInfinite(var2)) {
                    byte var3 = 0;
                    int var4 = forr.this.thiss;
                    forr.this.thiss = Math.round((float) forr.this.thiss * var2);
                    if (var2 != 1.0F) {
                        if (var2 > 1.0F) {
                            var3 = 2;
                        } else {
                            var3 = -2;
                        }
                    }

                    forr.this.thiss = forr.this.thiss + var3;
                    if (forr.this.thiss > forr.this.acknowledge) {
                        forr.this.thiss = forr.this.acknowledge;
                    } else if (forr.this.thiss < 1) {
                        forr.this.thiss = 1;
                    }

                    if (Math.abs(var4 - forr.this.thiss) > 10) {
                        forr.this.thiss = var4;
                    }

                    forr.this.thing(forr.this.thiss);
                    return true;
                } else {
                    return true;
                }
            }
        };
        forr.this.From = var2;
        forr.this.i = new ScaleGestureDetector(var1, forr.this.be);
    }

    public void initializeZoom() {
        if (null != forr.this.V) {
            Parameters var1 = forr.this.V.getParameters();
            forr.this.of = var1.isSmoothZoomSupported();
            forr.this.darkness = var1.isZoomSupported();
            forr.this.acknowledge = var1.getMaxZoom();
            if (null != forr.this.From && forr.this.darkness) {
                forr.this.From.This(forr.this.acknowledge);
                forr.this.From.thing(var1.getZoom());
                forr.this.From.This(forr.this.of);
                forr.this.From.This(new forr.doo());
            }

            forr.this.V.setZoomChangeListener(forr.this.The);
        }

    }

    public boolean onTouch(MotionEvent var1) {
        forr.this.i.onTouchEvent(var1);
        return forr.this.Though;
    }

    private void This(int var1) {
        if (!forr.this.Tempest) {
            if (forr.this.of) {
                if (forr.this.mine != var1 && forr.this.thing != 0) {
                    forr.this.mine = var1;
                    if (forr.this.thing == 1) {
                        forr.this.thing = 2;
                        forr.this.V.stopSmoothZoom();
                    }
                } else if (forr.this.thing == 0 && forr.this.I != var1) {
                    forr.this.mine = var1;
                    forr.this.V.startSmoothZoom(var1);
                    forr.this.thing = 1;
                }
            } else {
                forr.this.thing(var1);
            }

        }
    }

    private void thing(int var1) {
        try {
            Parameters var2 = forr.this.V.getParameters();
            if (forr.this.I != var1 && forr.this.darkness && (var2.isZoomSupported() || var2.isSmoothZoomSupported())) {
                forr.this.I = var1;
                var2.setZoom(forr.this.I);
                forr.this.V.setParameters(var2);
            }
        } catch (Exception var3) {
        }

    }

    private class iff implements OnZoomChangeListener {
        private iff() {
        }

        public void onZoomChange(int var1, boolean var2, Camera var3) {
            forr.this.I = var1;
            forr.this.From.thing(var1);
            forr.this.thing(var1);
            if (var2 && forr.this.thing != 0) {
                if (forr.this.mine != -1 && var1 != forr.this.mine) {
                    forr.this.V.startSmoothZoom(forr.this.mine);
                    forr.this.thing = 1;
                } else {
                    forr.this.thing = 0;
                }
            }

        }
    }

    private class doo implements com.rd.veuisdk.ui.ZoomControl.doo {
        private doo() {
        }

        public void This(int var1) {
            forr.this.This(var1);
        }

        public void thing(int var1) {
            if (!forr.this.Tempest) {
                if (var1 == 0) {
                    forr.this.This(forr.this.acknowledge);
                } else if (var1 == 1) {
                    forr.this.This(0);
                } else {
                    forr.this.mine = -1;
                    if (forr.this.thing == 1) {
                        forr.this.thing = 2;
                        forr.this.V.stopSmoothZoom();
                    }
                }

            }
        }
    }
}

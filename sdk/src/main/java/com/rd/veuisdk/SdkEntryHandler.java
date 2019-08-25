package com.rd.veuisdk;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;

import com.rd.veuisdk.callback.IExportCallBack;
import com.rd.veuisdk.callback.ISdkCallBack;
import com.rd.veuisdk.utils.switchh;

public class SdkEntryHandler {
    private Object This;
    private Object thing;
    private static SdkEntryHandler of;
    private final int darkness = 1;
    private final int I = 2;
    private final int acknowledge = 3;
    private final int mine = 4;
    private final int From = 5;
    private final int The = 6;
    private final int Tempest = 7;
    private final int V = 8;
    private final int i = 9;
    private final int Though = 10;
    private final int thiss = 11;
    private Handler be;

    SdkEntryHandler() {
        SdkEntryHandler.this.be = new Handler(Looper.getMainLooper()) {
            public void handleMessage(Message var1) {
                SdkEntryHandler.IData var2;
                switch (var1.what) {
                    case 1:
                        if (null != SdkEntryHandler.this.This) {
                            var2 = (SdkEntryHandler.IData) var1.obj;
                            if (SdkEntryHandler.this.This instanceof ISdkCallBack) {
                                ((ISdkCallBack) SdkEntryHandler.this.This).onGetVideoPath(var2.This, 3, var2.thing);
                            }
                        }
                        break;
                    case 2:
                        if (null != SdkEntryHandler.this.This) {
                            var2 = (SdkEntryHandler.IData) var1.obj;
                            if (SdkEntryHandler.this.This instanceof ISdkCallBack) {
                                ((ISdkCallBack) SdkEntryHandler.this.This).onGetVideoPath(var2.This, 1, var2.thing);
                            }
                        }
                        break;
                    case 3:
                        if (null != SdkEntryHandler.this.This && SdkEntryHandler.this.This instanceof ISdkCallBack) {
                            ((ISdkCallBack) SdkEntryHandler.this.This).onGetVideoTrimTime((Context) var1.obj, 4, (float) var1.arg1, (float) var1.arg2);
                        }
                        break;
                    case 4:
                        if (null != SdkEntryHandler.this.This && SdkEntryHandler.this.This instanceof ISdkCallBack) {
                            ((ISdkCallBack) SdkEntryHandler.this.This).onGetVideoTrim((Context) var1.obj, var1.arg1);
                        }
                        break;
                    case 5:
                        if (null != SdkEntryHandler.this.This && SdkEntryHandler.this.This instanceof ISdkCallBack) {
                            ((ISdkCallBack) SdkEntryHandler.this.This).onGetPhoto((Context) var1.obj);
                        }
                        break;
                    case 6:
                        if (null != SdkEntryHandler.this.This && SdkEntryHandler.this.This instanceof ISdkCallBack) {
                            ((ISdkCallBack) SdkEntryHandler.this.This).onGetVideo((Context) var1.obj);
                        }
                        break;
                    case 7:
                        if (null != SdkEntryHandler.this.This) {
                            var2 = (SdkEntryHandler.IData) var1.obj;
                            if (SdkEntryHandler.this.This instanceof ISdkCallBack) {
                                ((ISdkCallBack) SdkEntryHandler.this.This).onGetVideoPath(var2.This, 4, var2.thing);
                            }
                        }
                        break;
                    case 8:
                        if (null != SdkEntryHandler.this.This) {
                            var2 = (SdkEntryHandler.IData) var1.obj;
                            if (SdkEntryHandler.this.This instanceof ISdkCallBack) {
                                ((ISdkCallBack) SdkEntryHandler.this.This).onGetVideoPath(var2.This, 5, var2.thing);
                            }
                        }
                        break;
                    case 9:
                        if (null != SdkEntryHandler.this.This) {
                            var2 = (SdkEntryHandler.IData) var1.obj;
                            if (SdkEntryHandler.this.This instanceof ISdkCallBack) {
                                ((ISdkCallBack) SdkEntryHandler.this.This).onGetVideoPath(var2.This, 2, var2.thing);
                            }
                        }
                        break;
                    case 10:
                        if (null != SdkEntryHandler.this.This && SdkEntryHandler.this.This instanceof ISdkCallBack) {
                            ((ISdkCallBack) SdkEntryHandler.this.This).onGetVideoTrimTime((Context) var1.obj, 5,
                                    switchh.This(var1.arg1), switchh.This(var1.arg2));
                        }
                        break;
                    case 11:
                        if (null != SdkEntryHandler.this.thing && SdkEntryHandler.this.thing instanceof IExportCallBack) {
                            ((IExportCallBack) SdkEntryHandler.this.thing).onExport((Context) var1.obj);
                        }
                }

                var1.obj = null;
            }
        };
    }

    public static SdkEntryHandler This() {
        if (null == of) {
            of = new SdkEntryHandler();
        }

        return of;
    }

    void This(ISdkCallBack var1) {
        SdkEntryHandler.this.This = var1;
    }

    void This(IExportCallBack var1) {
        SdkEntryHandler.this.thing = var1;
    }

    public void This(Context var1, String var2) {
        if (null != SdkEntryHandler.this.This) {
            Message var3 = SdkEntryHandler.this.be.obtainMessage(2);
            var3.obj = new SdkEntryHandler.IData(var1, var2);
            var3.sendToTarget();
        }

    }

    void thing(Context var1, String var2) {
        if (null != SdkEntryHandler.this.This) {
            Message var3 = SdkEntryHandler.this.be.obtainMessage(9);
            var3.obj = new SdkEntryHandler.IData(var1, var2);
            var3.sendToTarget();
        }

    }

    void of(Context var1, String var2) {
        if (null != SdkEntryHandler.this.This) {
            Message var3 = SdkEntryHandler.this.be.obtainMessage(1);
            var3.obj = new SdkEntryHandler.IData(var1, var2);
            var3.sendToTarget();
        }

    }

    void darkness(Context var1, String var2) {
        if (null != SdkEntryHandler.this.This) {
            Message var3 = SdkEntryHandler.this.be.obtainMessage(8);
            var3.obj = new SdkEntryHandler.IData(var1, var2);
            var3.sendToTarget();
        }

    }

    void This(Context var1, float var2, float var3) {
        if (null != SdkEntryHandler.this.This) {
            Message var4 = SdkEntryHandler.this.be.obtainMessage(10);
            var4.obj = var1;
            var4.arg1 = switchh.This(var2);
            var4.arg2 = switchh.This(var3);
            var4.sendToTarget();
        }

    }

    void This(Context var1, int var2) {
        if (null != SdkEntryHandler.this.This) {
            Message var3 = SdkEntryHandler.this.be.obtainMessage(4);
            var3.obj = var1;
            var3.arg1 = var2;
            var3.sendToTarget();
        }

    }

    void This(Context var1) {
        if (null != SdkEntryHandler.this.This) {
            Message var2 = SdkEntryHandler.this.be.obtainMessage(5);
            var2.obj = var1;
            var2.sendToTarget();
        }

    }

    void thing(Context var1) {
        if (null != SdkEntryHandler.this.This) {
            Message var2 = SdkEntryHandler.this.be.obtainMessage(6);
            var2.obj = var1;
            var2.sendToTarget();
        }

    }

    void of(Context var1) {
        if (null != SdkEntryHandler.this.thing) {
            Message var2 = SdkEntryHandler.this.be.obtainMessage(11);
            var2.obj = var1;
            var2.sendToTarget();
        }

    }

    private class IData {
        Context This;
        String thing;

        public IData(Context var2, String var3) {
            this.This = var2;
            this.thing = var3;
        }
    }
}

package com.rd.veuisdk;

import android.content.SharedPreferences;
import android.content.SharedPreferences.Editor;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64InputStream;
import android.util.Base64OutputStream;
import com.rd.veuisdk.manager.CameraConfiguration;
import com.rd.veuisdk.manager.CompressConfiguration;
import com.rd.veuisdk.manager.ExportConfiguration;
import com.rd.veuisdk.manager.FaceuConfig;
import com.rd.veuisdk.manager.TrimConfiguration;
import com.rd.veuisdk.manager.UIConfiguration;
import com.rd.veuisdk.manager.ExportConfiguration.Builder;
import com.rd.veuisdk.utils.intt;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

public class SdkService {
    private ExportConfiguration This = (ExportConfiguration)restoreObject(intt.madness(), "export_configuration_key", (new Builder()).get());
    private UIConfiguration thing = (UIConfiguration)restoreObject(intt.madness(), "ui_configuration_key", (new com.rd.veuisdk.manager.UIConfiguration.Builder()).get());
    private CameraConfiguration of = (CameraConfiguration)restoreObject(intt.madness(), "camera_configuration_key", (new com.rd.veuisdk.manager.CameraConfiguration.Builder()).get());
    private CompressConfiguration darkness = (CompressConfiguration)restoreObject(intt.madness(), "compress_configuration_key", (new com.rd.veuisdk.manager.CompressConfiguration.Builder()).get());
    private TrimConfiguration I = (TrimConfiguration)restoreObject(intt.madness(), "trim_configuration_key", (new com.rd.veuisdk.manager.TrimConfiguration.Builder()).get());
    private FaceuConfig acknowledge = (FaceuConfig)restoreObject(intt.madness(), "faceu_configuration_key", new FaceuConfig());

    SdkService() {
    }

    public void initConfiguration(ExportConfiguration var1, UIConfiguration var2, CameraConfiguration var3) {
        saveObject(intt.madness(), "export_configuration_key", var1);
        if (null != var1) {
            this.This = var1;
        }

        saveObject(intt.madness(), "ui_configuration_key", var2);
        if (null != var2) {
            this.thing = var2;
        }

        this.initConfiguration(var3);
    }

    public void initConfiguration(CameraConfiguration var1) {
        saveObject(intt.madness(), "camera_configuration_key", var1);
        if (null != var1) {
            this.of = var1;
        }

    }

    public void initFaceuConfig(FaceuConfig var1) {
        saveObject(intt.madness(), "faceu_configuration_key", var1);
        if (null != var1) {
            this.acknowledge = var1;
        }

    }

    public void initConfiguration(ExportConfiguration var1, UIConfiguration var2) {
        this.initConfiguration(var1, var2, (CameraConfiguration)null);
    }

    public void initCompressConfiguration(CompressConfiguration var1) {
        saveObject(intt.madness(), "compress_configuration_key", var1);
        if (null != var1) {
            this.darkness = var1;
        }

    }

    public void initTrimConfiguration(TrimConfiguration var1) {
        saveObject(intt.madness(), "trim_configuration_key", var1);
        if (null != var1) {
            this.I = var1;
        }

    }

    public CameraConfiguration This() {
        return this.of;
    }

    ExportConfiguration thing() {
        return this.This;
    }

    UIConfiguration of() {
        return this.thing;
    }

    CompressConfiguration darkness() {
        return this.darkness;
    }

    public FaceuConfig I() {
        return this.acknowledge;
    }

    TrimConfiguration acknowledge() {
        return this.I;
    }

    public static <T extends Parcelable> boolean saveObject(SharedPreferences var0, String var1, T var2) {
        try {
            if (var0 == null) {
                return false;
            } else if (var2 == null) {
                var0.edit().remove(var1).commit();
                return false;
            } else {
                Editor var3 = var0.edit();
                var3.putString(var1, This(var2));
                var3.commit();
                return true;
            }
        } catch (IOException var4) {
            return false;
        }
    }

    private static <T extends Parcelable> String This(T var0) throws IOException {
        Parcel var1 = Parcel.obtain();
        var1.writeParcelable(var0, 0);
        byte[] var2 = var1.marshall();
        var1.recycle();
        ByteArrayOutputStream var3 = new ByteArrayOutputStream();
        Base64OutputStream var4 = new Base64OutputStream(var3, 0);
        var4.write(var2);

        String var5;
        try {
            var5 = var3.toString();
        } finally {
            var4.close();
            var3.close();
        }

        return var5;
    }

    public static <T extends Parcelable> T restoreObject(SharedPreferences var0, String var1, T var2) {
        if (var0 == null) {
            return var2;
        } else {
            byte[] var3 = var0.getString(var1, "").getBytes();
            if (var3.length == 0) {
                return var2;
            } else {
                Parcel var4 = null;
                ByteArrayInputStream var5 = new ByteArrayInputStream(var3);
                Base64InputStream var6 = new Base64InputStream(var5, 0);

                Parcelable var9;
                try {
                    Parcelable var8;
                    try {
                        var6.skip(0L);
                        if (var6.available() <= 0) {
                            Parcelable var27 = var2;
                            return (T) var27;
                        }

                        byte[] var7 = new byte[var6.available()];
                        var6.read(var7, 0, var7.length);
                        var4 = Parcel.obtain();
                        var4.unmarshall(var7, 0, var7.length);
                        var4.setDataPosition(0);
                        var8 = var4.readParcelable(SdkService.class.getClassLoader());
                        var9 = var8 != null ? var8 : var2;
                    } catch (Exception var25) {
                        var8 = var2;
                        return (T) var8;
                    }
                } finally {
                    if (var5 != null) {
                        try {
                            var5.close();
                        } catch (IOException var24) {
                        }
                    }

                    if (var6 != null) {
                        try {
                            var6.close();
                        } catch (IOException var23) {
                        }
                    }

                    if (null != var4) {
                        var4.recycle();
                    }

                }

                return (T) var9;
            }
        }
    }

    void mine() {
        saveObject(intt.madness(), "export_configuration_key", (Parcelable)null);
        saveObject(intt.madness(), "ui_configuration_key", (Parcelable)null);
        saveObject(intt.madness(), "camera_configuration_key", (Parcelable)null);
        saveObject(intt.madness(), "compress_configuration_key", (Parcelable)null);
        saveObject(intt.madness(), "trim_configuration_key", (Parcelable)null);
    }
}

package com.rd.vecore;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Log;

import com.rd.ireader.ExImageReader;
import com.rd.lib.utils.CoreUtils;
import com.rd.lib.utils.CpuInfoReader;
import com.rd.lib.utils.FileUtils;
//import com.rd.lib.utils.//LogUtil;
import com.rd.recorder.api.RecorderCore;
import com.rd.vecore.exception.InitializeException;
import com.rd.vecore.models.MVInfo;
import com.rd.vecore.models.VisualCustomFilter;
import com.rd.vecore.models.ifff.casee;
import com.rd.vecore.models.ifff.doo;
import com.rd.vecore.models.ifff.neww;
import com.rd.vecore.utils.dooo.constt;
import com.rd.xpk.editor.EnhanceVideoEditor;
import com.rd.xpk.editor.modal.M;
import com.rd.xpk.editor.utils.EditorUtils;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.json.JSONException;

public final class RdVECore {
    private static String This = "rdVECore";
    private static boolean thing;
    private static boolean of = false;
    private static float darkness = 0.1F;
    private static HashMap<String, String> I = new HashMap<>();
    private static HashMap<String, Typeface> acknowledge = new HashMap<>();
    private static boolean mine = false;
    private static ArrayList<casee> From = new ArrayList<>();
    public static final int DEFAULT_MV_ID = 0;

    public RdVECore() {
    }

    public static boolean isInitialized() {
        return thing;
    }

    public static boolean isForceSWDecoder() {
        return mine;
    }

    public static void initialize(Context context, String mStrCustomPath, String var4, boolean var5, boolean var6) throws InitializeException {
        try {
            CoreUtils.init(context.getApplicationContext());
            if (!of) {
//                //LogUtil.w("Not supported cpu architecture");
            } else if (isInitialized()) {
//                //LogUtil.w("RdVECore be initialized.................");
            } else {
                constt.This(context, mStrCustomPath);
                RecorderCore.setDebugable(var5);
//                //LogUtil.enableDebug(var5);
//                //LogUtil.setTag(This);
                EditorUtils.initialize(context, var5, constt.This());

                RecorderCore.initialize(context, var4, constt.darkness());

                EnhanceVideoEditor.initialize(context, context.getPackageName(), getVersion(), context.getPackageName(), "");
                if (CoreUtils.hasKitKat()) {
                    ExImageReader.native_init();
                }

                From.clear();
                I.clear();
                acknowledge.clear();
                mine = var6;
                thing = true;
            }
        } catch (UnsatisfiedLinkError var8) {
            throw new InitializeException("Library .so load failed.", var8);
        } catch (Exception var9) {
            throw new InitializeException(var9);
        }
    }

    public static void initialize(Context var0, String var1, String var2, String var3, String var4, boolean var5) throws InitializeException {
        initialize(var0, var1, var2, var3, var4, var5, false);
    }

    public static void initialize(Context context, String mStrCustomPath, String APP_KEY, String APP_SECRET, String var4, boolean var5, boolean var6) throws InitializeException {
        try {
            CoreUtils.init(context.getApplicationContext());
            if (!of) {
//                //LogUtil.w("Not supported cpu architecture");
            } else if (isInitialized()) {
//                //LogUtil.w("RdVECore be initialized.................");
            } else if (!TextUtils.isEmpty(APP_KEY) && !TextUtils.isEmpty(APP_SECRET)) {
                constt.This(context, mStrCustomPath);
                RecorderCore.setDebugable(var5);
//                //LogUtil.enableDebug(var5);
//                //LogUtil.setTag(This);
                EditorUtils.initialize(context, var5, constt.This());

                RecorderCore.initialize(context, APP_KEY, APP_SECRET, var4, constt.darkness());

                EnhanceVideoEditor.initialize(context, context.getPackageName(), getVersion(), context.getPackageName(), "");
                if (CoreUtils.hasKitKat()) {
                    ExImageReader.native_init();
                }

                From.clear();
                I.clear();
                acknowledge.clear();
                mine = var6;
                thing = true;
            } else {
//                String var7 = "RdVECore,initialize appKey or appSecret is null";
//                throw new InitializeException(var7);
                Log.d("Hidden", "initialize error...!");
            }
        } catch (UnsatisfiedLinkError var8) {
            Log.d("Hidden", var8.getMessage() + " and " + var8.toString());
        } catch (Exception var9) {
            Log.d("Hidden", var9.getMessage() + " and " + var9.toString());
        }
    }

    static List<M> This(neww var0, boolean var1) {
        if (var1) {
            return null;
        } else {
            return var0 != null ? var0.Though() : null;
        }
    }

    public static neww getCurrentMV(int var0) {
        if (var0 != 0 && null != From) {
            int var1 = From.size();
            casee var2 = null;
            boolean var3 = false;

            for (int var4 = 0; var4 < var1; ++var4) {
                var2 = (casee) From.get(var4);
                if (var2.getId() == var0) {
                    var3 = true;
                    break;
                }
            }

            if (var3 && null != var2) {
                return var2.thing();
            }
        }

        return null;
    }

    public static void recycle() {
        This();
        I.clear();
        acknowledge.clear();
        if (isInitialized()) {
            constt.I();
        }

    }

    private static void This() {
        if (null != From) {
            From.clear();
        }

    }

    public static MVInfo registerMV(String var0) throws JSONException, IOException {
        if (TextUtils.isEmpty(var0)) {
            return null;
        } else {
            casee var1 = null;
            boolean var2 = false;
            String var3 = Integer.toString(var0.hashCode());
            File var4 = new File(constt.thing() + "/" + var3);
            String var5 = null;
            File[] var6;
            if (var4.isDirectory()) {
                var2 = constt.This(var3, var4.lastModified());
                if (var2) {
                    var6 = var4.listFiles();
                    if (null != var6) {
                        var5 = var6[0].getAbsolutePath();
                        var2 = constt.This(var3, var6[0].lastModified());
                    }
                }
            }

            neww var12;
            if (var2) {
                if (!TextUtils.isEmpty(var5)) {
                    var1 = new casee();
                    var1.This(var5);
                    var12 = new neww();
                    var12.thing(var1.This());
                    doo.This().This(var12, var1, var1.This());
                }
            } else {
                FileUtils.deleteAll(var4);
                FileUtils.unzip(var0, var4.getAbsolutePath());
                var6 = var4.listFiles();
                File[] var7 = var6;
                int var8 = var6.length;

                for (int var9 = 0; var9 < var8; ++var9) {
                    File var10 = var7[var9];
                    if (var10.isDirectory()) {
                        var1 = new casee();
                        var1.This(var10.getAbsolutePath());
                        neww var11 = new neww();
                        var11.thing(var1.This());
                        doo.This().This(var11, var1, var1.This());
                        constt.This(var3);
                    }
                }
            }

            if (null != var1) {
                var12 = new neww();
                var12.thing(var1.This());
                var12.This((long) var12.of().hashCode());
                var12.This(var1.getName());
                doo.This().This(var12, var12.of());
                neww var13 = var1.thing();
                if (null != var13) {
                    var1.This((float) var13.V() / 1000.0F);
                    var1.thing((float) var13.i() / 1000.0F);
                }

                var1.This(var12);
                if (From != null && null == getCurrentMV(var1.getId())) {
                    From.add(var1);
                }
            }

            return var1;
        }
    }

    public static void registerTTF(String var0, String var1) throws IOException {
        if (!TextUtils.isEmpty(var0) && !TextUtils.isEmpty(var1)) {
            File var2 = new File(var1);
            if (var2.exists() && var2.length() > 0L) {
                I.put(var0, var1);
            }
        }

    }

    public static String getTTF(String var0) {
        return I.containsKey(var0) ? (String) I.get(var0) : null;
    }

    public static Typeface getTTFace(String var0) {
        if (!acknowledge.containsKey(var0)) {
            if (!TextUtils.isEmpty(var0) && (new File(var0)).exists()) {
                acknowledge.put(var0, Typeface.createFromFile(var0));
                return (Typeface) acknowledge.get(var0);
            } else {
                return null;
            }
        } else {
            return (Typeface) acknowledge.get(var0);
        }
    }

    public static int registerCustomFilter(Context var0, String var1) {
        return EnhanceVideoEditor.registerCustomFilterGlobal(var0, var1);
    }

    public static int registerCustomFilter(Context var0, VisualCustomFilter var1) {
        return EnhanceVideoEditor.registerCustomFilterGlobal(var1.getFilterInternl());
    }

    public static boolean unregisterCustomFilter(int var0) {
        return EnhanceVideoEditor.unregisterCustomFilter(var0);
    }

    public static boolean unregisterAllCustomFilters() {
        return EnhanceVideoEditor.unregisterAllCustomFilters();
    }

    public static void setGlobalFilterFeatherX(float var0) {
        darkness = var0;
    }

    public static float getGlobalFilterFeatherX() {
        return darkness;
    }

    public static String getVersion() {
        return "1.1.1311592(RC)";
    }

    public static int getVersionCode() {
        return 13;
    }

    public static boolean isSupportCPUArch() {
        return of;
    }

    static {
        CpuInfoReader.readCpuAllInfo();
        of = CpuInfoReader.isARMCPU();
    }
}

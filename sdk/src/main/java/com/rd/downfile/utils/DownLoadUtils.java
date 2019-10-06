package com.rd.downfile.utils;

import android.content.Context;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;

import com.rd.http.MD5;
import com.rd.lib.utils.CoreUtils;
import com.rd.lib.utils.HttpUtils;
//import com.rd.lib.utils.//LogUtil;
import com.rd.lib.utils.LogUtil;
import com.rd.lib.utils.ThreadPoolUtils;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;

public class DownLoadUtils {
    public static final int RESULT_NET_UNCONNECTED = -1;
    private String This;
    private int thing;
    private long of;
    private String darkness;
    private String I;
    private Context acknowledge;
    private IDownFileListener mine;
    private int From;
    private int The;
    private int Tempest;
    private int V;
    private Handler i;
    private boolean Though;
    private int thiss;
    private long be;
    private int madness;
    private static boolean yet = false;
    private static boolean there = false;
    private int is;
    private long method;
    private int in;

    /**
     * @deprecated
     */
    @Deprecated
    public DownLoadUtils(long var1, String var3, String var4) {
        this((Context) null, var1, var3, var4);
    }

    public DownLoadUtils(Context var1, long var2, String var4, String var5) {
        DownLoadUtils.this.This = "DownLoadUtils";
        DownLoadUtils.this.thing = 3;
        DownLoadUtils.this.From = 8000;
        DownLoadUtils.this.The = -8000;
        DownLoadUtils.this.Tempest = -8001;
        DownLoadUtils.this.V = 2000;
        DownLoadUtils.this.i = new Handler(Looper.getMainLooper()) {
            public void handleMessage(Message var1) {
                super.handleMessage(var1);
                switch (var1.what) {
                    case -8001:
                        DownLoadUtils.this.mine.Canceled((long) var1.arg1);
                        break;
                    case -8000:
                        ((IDownListener) DownLoadUtils.this.mine).onFailed(DownLoadUtils.this.of, -1);
                        break;
                    case 2000:
                        DownLoadUtils.this.mine.Finished((long) var1.arg1, (String) var1.obj);
                        break;
                    case 8000:
                        DownLoadUtils.this.mine.onProgress((long) var1.arg1, var1.arg2);
                }

            }
        };
        DownLoadUtils.this.Though = false;
        DownLoadUtils.this.thiss = 600;
        DownLoadUtils.this.be = 0L;
        DownLoadUtils.this.madness = 8;
        DownLoadUtils.this.is = 1;
        DownLoadUtils.this.method = 0L;
        DownLoadUtils.this.in = 0;
        DownLoadUtils.this.acknowledge = var1;
        DownLoadUtils.this.of = var2;
        DownLoadUtils.this.darkness = var4;
        DownLoadUtils.this.darkness = DownLoadUtils.this.darkness.replace(" ", "");
        DownLoadUtils.this.darkness.trim();
        DownLoadUtils.this.I = var5;
    }

    public void setMethod(boolean var1) {
        DownLoadUtils.this.Though = var1;
    }

    public void setConfig(long var1, int var3, int var4) {
        DownLoadUtils.this.be = var1;
        if (var3 > 1 && var3 < 100) {
            DownLoadUtils.this.madness = 100 / var3;
        }

        DownLoadUtils.this.thiss = var4;
    }

    public void setInterval(int var1) {
        DownLoadUtils.this.madness = Math.min(20, Math.max(1, var1));
    }

    public void setItemTime(int var1) {
        DownLoadUtils.this.thiss = Math.min(1000, Math.max(50, var1));
    }

    public long getContentLength() {
        return DownLoadUtils.this.method;
    }

    public static void forceCancelAll() {
        there = true;
    }

    public void setCancel() {
        yet = true;
    }

    private void This(File var1) {
        if (!var1.exists()) {
            var1.mkdirs();
        }

        File var2 = new File(var1, ".nomedia");
        if (!var2.exists()) {
            try {
                var2.createNewFile();
            } catch (IOException var4) {
            }
        }

        var2 = null;
    }

    private String This(String var1, String var2) {
        if (!TextUtils.isEmpty(var2) && var2.startsWith("/")) {
            return var2;
        } else if (var1.contains(".zip") && var2.contains(".zip")) {
            File var3 = new File(Environment.getExternalStorageDirectory(), "TempDownLoad/");
            DownLoadUtils.this.This(var3);
            File dir = new File(Environment.getExternalStorageDirectory().getAbsolutePath() + "/Android/data/com.reload.snappily/files/rdve/ae/");
            if (!dir.exists() || !dir.isDirectory()) {
                dir.mkdirs();
            }
            String NewString = var2.replaceAll("null/", "");
            File var4 = new File(dir, NewString);
            return var4.toString();
        } else {
            File var3 = new File(Environment.getExternalStorageDirectory(), "TempDownLoad/");
            DownLoadUtils.this.This(var3);
            File var4 = new File(var3.getAbsolutePath(), String.format("%s_.%s", MD5.getMD5(var1), var2));
            return var4.toString();
        }
    }

    public void DownFile(IDownFileListener var1) {
        DownLoadUtils.this.is = 1;
        yet = false;
        there = false;
        DownLoadUtils.this.mine = var1;
        if (null != DownLoadUtils.this.mine) {
            String var2 = DownLoadUtils.this.darkness.toLowerCase();
            if (!var2.startsWith("http".toLowerCase()) && !var2.startsWith("ftp".toLowerCase())) {
                Log.e(DownLoadUtils.this.This, "DownFile: url is error " + DownLoadUtils.this.darkness);
                DownLoadUtils.this.i.obtainMessage(-8001, (int) DownLoadUtils.this.of, 0).sendToTarget();
            } else {
                ThreadPoolUtils.execute(new Runnable() {
                    public void run() {
                        if (!DownLoadUtils.yet && !DownLoadUtils.there) {
                            DownLoadUtils.this.in = 0;
                            DownLoadUtils.this.of();
                        }

                    }
                });
            }
        }

    }

    private void of() {
//        //LogUtil.i(DownLoadUtils.this.This, "downloadFileTask:" + DownLoadUtils.this.darkness);
        ++DownLoadUtils.this.is;
        FileOutputStream var1 = null;
        InputStream var2 = null;
        HttpURLConnection var3 = null;

        try {
            var3 = HttpUtils.getHttpUrlConnection(DownLoadUtils.this.darkness);
            var3.setDoInput(true);
            var3.setDoOutput(false);
            var3.setUseCaches(false);
            var3.setRequestProperty("Content-type", "application/x-java-serialized-object");
            var3.setRequestMethod(DownLoadUtils.this.Though ? "POST" : "GET");
            var3.setRequestProperty("connection", "Keep-Alive");
            var3.setRequestProperty("Charsert", "UTF-8");
            var3.setChunkedStreamingMode(0);
            var3.setConnectTimeout(100000);
            var3.setReadTimeout(300000);
            var3.connect();
            int var4 = var3.getResponseCode();
            if (var4 >= 200 && var4 < 400) {
                String var5 = DownLoadUtils.this.This(DownLoadUtils.this.darkness, DownLoadUtils.this.I);
                File var6 = new File(var5 + ".io");

                if (var6.exists()) {
                    try {
                        var6.delete();
                        var6.createNewFile();
                    } catch (IOException var32) {
                        var32.printStackTrace();
                    }
                }

                var1 = new FileOutputStream(var6);
                byte[] var7 = new byte[8192];
                long var8 = 0L;
                int var12 = -1;
                long var13 = 0L;
                var2 = var3.getInputStream();
                long var15;
                if (DownLoadUtils.this.be <= 0L) {
                    var15 = (long) var3.getContentLength();
                } else {
                    var15 = DownLoadUtils.this.be;
                }

                int var10;
                while ((var10 = var2.read(var7)) != -1 && !there && !yet) {
                    var8 += (long) var10;
                    var1.write(var7, 0, var10);
                    int var11 = (int) ((float) (100L * var8) / ((float) var15 + 0.0F));
                    if (var11 > var12 + DownLoadUtils.this.madness && System.currentTimeMillis() - var13 > (long) DownLoadUtils.this.thiss && var11 > DownLoadUtils.this.in && DownLoadUtils.this.in < 100) {
                        var12 = var11;
                        DownLoadUtils.this.in = var11;
                        var13 = System.currentTimeMillis();
                        DownLoadUtils.this.i.removeMessages(8000);
                        DownLoadUtils.this.i.obtainMessage(8000, (int) DownLoadUtils.this.of, DownLoadUtils.this.in).sendToTarget();
                    }
                }

                var1.flush();
                if (null != var3) {
                    var3.disconnect();
                    var3 = null;
                }

                if (!yet && !there) {
                    File var17 = new File(var5);
                    if (var17.exists()) {
                        var17.delete();
                    }

                    if (var6.renameTo(var17)) {
                        Message var18 = DownLoadUtils.this.i.obtainMessage(2000, (int) DownLoadUtils.this.of, 0);
                        var18.obj = var17.getAbsolutePath();
                        var18.sendToTarget();
                    } else {
//                        //LogUtil.i(DownLoadUtils.this.This, "renameto failed:" + var6.getAbsolutePath() + "...." + var17.getAbsolutePath());
                        DownLoadUtils.this.This((Exception) null);
                    }
                } else {
                    DownLoadUtils.this.i.removeMessages(-8001);
                    DownLoadUtils.this.i.obtainMessage(-8001, (int) DownLoadUtils.this.of, 0).sendToTarget();
                    var6.delete();
                }
            } else {
                if (var4 == 405) {
                    DownLoadUtils.this.Though = !DownLoadUtils.this.Though;
                } else if (var4 == 411) {
                    DownLoadUtils.this.Though = false;
                } else if (var4 == 404 || var4 == 502) {
                    DownLoadUtils.this.is = 8;
                }

                if (null != var3) {
                    throw new Exception("responscode:" + var4 + "..->" + DownLoadUtils.this.darkness);
                }
            }
        } catch (Exception var33) {
            var33.printStackTrace();
            if (null != var3) {
                var3.disconnect();
                var3 = null;
            }

            DownLoadUtils.this.This(var33);
        } finally {
            try {
                if (var2 != null) {
                    var2.close();
                }
            } catch (IOException var31) {
                var31.printStackTrace();
            }

            try {
                if (var1 != null) {
                    var1.close();
                }
            } catch (IOException var30) {
                var30.printStackTrace();
            }

            if (null != var3) {
                var3.disconnect();
                var3 = null;
            }

        }

    }

    private void This(Exception var1) {
        if (null != DownLoadUtils.this.acknowledge && CoreUtils.checkNetworkInfo(DownLoadUtils.this.acknowledge) == 0) {
            if (DownLoadUtils.this.mine instanceof IDownListener) {
                DownLoadUtils.this.i.obtainMessage(-8000, (int) DownLoadUtils.this.of, -1).sendToTarget();
            } else {
                DownLoadUtils.this.i.obtainMessage(-8001, (int) DownLoadUtils.this.of, 0).sendToTarget();
            }
        } else if (DownLoadUtils.this.is <= 3 && !there && !yet) {
            try {
                Thread.sleep(2000L);
            } catch (InterruptedException var3) {
                var3.printStackTrace();
            }

            DownLoadUtils.this.of();
        } else {
            DownLoadUtils.this.i.obtainMessage(-8001, (int) DownLoadUtils.this.of, 0).sendToTarget();
        }

    }
}

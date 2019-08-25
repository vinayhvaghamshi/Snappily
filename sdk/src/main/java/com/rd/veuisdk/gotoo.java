package com.rd.veuisdk;

import android.content.Context;
import android.text.TextUtils;

import com.rd.http.MD5;
import com.rd.lib.utils.CoreUtils;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.ifff.longg;
import com.rd.veuisdk.model.whilee;
import com.rd.veuisdk.utils.superr;
import com.rd.veuisdk.utils.voidd;

import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

class gotoo {
    private Context This;
    private String thing = "TransitionHandler";
    private ArrayList<whilee> of;
    private boolean darkness = false;
    private boolean I = false;

    public gotoo(Context var1) {
        this.This = var1;
        this.of = new ArrayList();
    }

    public ArrayList<whilee> This() {
        return this.of;
    }

    public boolean thing() {
        return this.darkness;
    }

    public void This(String var1) {
        this.darkness = false;
        if (TextUtils.isEmpty(var1)) {
            this.of();
        } else {
            this.darkness = true;
            this.thing(var1);
        }

    }

    private void thing(String var1) {
        File var2 = this.This.getCacheDir();
        File var3 = new File(var2, MD5.getMD5(var1 + "transition"));
        String var4;
        if (!this.I && CoreUtils.checkNetworkInfo(this.This) != 0) {
            var4 = superr.This(var1, "transition");
            if (!TextUtils.isEmpty(var4)) {
                this.of(var4);

                try {
                    String var5 = URLEncoder.encode(var4, "UTF-8");
                    voidd.writeText2File(var5, var3.getAbsolutePath());
                    this.I = true;
                } catch (UnsupportedEncodingException var7) {
                    var7.printStackTrace();
                }
            }
        }

        if (!this.I && null != var3 && var3.exists()) {
            var4 = voidd.readTxtFile(var3.getAbsolutePath());

            try {
                var4 = URLDecoder.decode(var4, "UTF-8");
                if (!TextUtils.isEmpty(var4)) {
                    this.of(var4);
                }
            } catch (UnsupportedEncodingException var6) {
                var6.printStackTrace();
            }
        }

    }

    private void of(String var1) {
        try {
            this.of.clear();
            byte var2 = 0;
            int var18 = var2 + 1;
            this.of.add(new whilee(var2, this.This.getString(string.none), "asset:///transition/transition_null_normal.png"));
            this.of.add(new whilee(var18++, this.This.getString(string.show_style_item_recovery), "asset:///transition/transition_recovery_normal.png"));
            this.of.add(new whilee(var18++, this.This.getString(string.show_style_item_to_up), "asset:///transition/transition_to_up_normal.png"));
            this.of.add(new whilee(var18++, this.This.getString(string.show_style_item_to_down), "asset:///transition/transition_to_down_normal.png"));
            this.of.add(new whilee(var18++, this.This.getString(string.show_style_item_to_left), "asset:///transition/transition_to_left_normal.png"));
            this.of.add(new whilee(var18++, this.This.getString(string.show_style_item_to_right), "asset:///transition/transition_to_right_normal.png"));
            this.of.add(new whilee(var18++, this.This.getString(string.show_style_item_flash_white), "asset:///transition/transition_flash_white_normal.png"));
            this.of.add(new whilee(var18++, this.This.getString(string.show_style_item_flash_black), "asset:///transition/transition_flash_black_normal.png"));
            JSONObject var3 = new JSONObject(var1);
            if (null != var3 && var3.optInt("code", -1) == 0) {
                JSONArray var4 = var3.optJSONArray("data");
                if (null != var4) {
                    int var5 = var4.length();

                    for (int var7 = 0; var7 < var5; ++var7) {
                        JSONObject var6 = var4.getJSONObject(var7);
                        if (null != var6) {
                            String var8 = var6.getString("file");
                            String var9 = var6.getString("name");
                            String var10 = var6.getString("cover");
                            long var11 = var6.optLong("updatetime", 0L);
                            whilee var13 = longg.This().This(var8);
                            boolean var14 = false;
                            if (null != var13 && var11 != var13.mine()) {
                                voidd.deleteAll(var13.From());
                                var14 = true;
                            }

                            if (var14) {
                                whilee var19 = new whilee(var8, var10, var9, "", var11);
                                this.of.add(var19);
                                longg.This().This(var19);
                            } else if (null != var13) {
                                var13.This(var11);
                                var13.thing(var10);
                                String var15 = var13.From();
                                if (!TextUtils.isEmpty(var15) && voidd.isExist(var15)) {
                                    this.of.add(new whilee(var8, var10, var9, var15, var11));
                                } else {
                                    whilee var16 = new whilee(var8, var10, var9, "", var11);
                                    longg.This().This(var16);
                                    this.of.add(var16);
                                }
                            } else {
                                this.of.add(new whilee(var8, var10, var9, "", var11));
                            }
                        }
                    }
                }
            }
        } catch (JSONException var17) {
            var17.printStackTrace();
        }

    }

    public void of() {
        byte var1 = 0;
        this.of.clear();
        int var2 = var1 + 1;
        this.of.add(new whilee(var1, this.This.getString(string.none), "asset:///transition/transition_null_normal.png"));
        this.of.add(new whilee(var2++, this.This.getString(string.show_style_item_recovery), "asset:///transition/transition_recovery_normal.png"));
        this.of.add(new whilee(var2++, this.This.getString(string.show_style_item_to_up), "asset:///transition/transition_to_up_normal.png"));
        this.of.add(new whilee(var2++, this.This.getString(string.show_style_item_to_down), "asset:///transition/transition_to_down_normal.png"));
        this.of.add(new whilee(var2++, this.This.getString(string.show_style_item_to_left), "asset:///transition/transition_to_left_normal.png"));
        this.of.add(new whilee(var2++, this.This.getString(string.show_style_item_to_right), "asset:///transition/transition_to_right_normal.png"));
        this.of.add(new whilee(var2++, this.This.getString(string.show_style_item_flash_white), "asset:///transition/transition_flash_white_normal.png"));
        this.of.add(new whilee(var2++, this.This.getString(string.show_style_item_flash_black), "asset:///transition/transition_flash_black_normal.png"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_003.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_004.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_005.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_006.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_007.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_008.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_009.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_012.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_014.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_015.JPG"));
        /*this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_016.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_017.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_018.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_019.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_020.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_021.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_022.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_023.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_024.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_025.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_026.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_027.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_028.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_030.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_031.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_032.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_033.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_034.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_035.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_036.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_037.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_038.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_039.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_040.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_041.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_042.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_043.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_044.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_045.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_047.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_048.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_049.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_050.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_051.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_052.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_053.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_054.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_055.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_056.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_057.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_058.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_059.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_060.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_061.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_062.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_063.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_064.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_065.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_066.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_067.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_068.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_069.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_070.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_071.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_072.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_073.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_074.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_075.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_076.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_077.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_078.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_079.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_080.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_081.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_082.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_083.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_084.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_085.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_086.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_087.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_088.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_089.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_090.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_091.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_092.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_093.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_094.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_095.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_096.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_097.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_098.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_099.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_100.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_101.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_102.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_103.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_104.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_105.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_106.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_107.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_108.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_109.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_110.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_111.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_112.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_113.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_114.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_115.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_116.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_117.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_118.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_119.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_120.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_121.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_122.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_123.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_124.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_125.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_126.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_127.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_128.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_129.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_130.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_131.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_132.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_133.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_134.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_135.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_136.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_137.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_138.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_139.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_140.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_141.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_142.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_143.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_144.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_145.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_146.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_147.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_148.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_149.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_150.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_151.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_152.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_153.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_154.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_155.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_156.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_157.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_158.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_159.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_160.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_161.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_162.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_163.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_164.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_165.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_166.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_168.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_169.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_170.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_171.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_172.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_173.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_174.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_175.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_176.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_177.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_178.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_179.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_180.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_181.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_182.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_183.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_184.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_185.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_186.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_187.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_188.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_189.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_190.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_191.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_192.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_193.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_194.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_195.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_196.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_197.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_198.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_199.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_200.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_201.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_202.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_203.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_205.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_207.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_208.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_209.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_210.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_211.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_212.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_213.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_214.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_215.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_216.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_217.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_218.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_219.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_220.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_221.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_222.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_223.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_224.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_225.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_226.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_227.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_228.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_229.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_230.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_231.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_232.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_233.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_234.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_235.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_236.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_237.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_238.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_239.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_240.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_241.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_242.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_243.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_244.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_245.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_246.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_247.JPG"));
        this.of.add(new whilee(var2++, var2 + "", "asset:///transition/transition_248.JPG"));*/
    }

    public void darkness() {
        if (null != this.of) {
            this.of.clear();
        }

    }
}

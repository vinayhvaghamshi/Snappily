package com.rd.veuisdk.model;

import com.rd.http.MD5;
import com.rd.veuisdk.utils.importt;
import java.io.Serializable;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class bytee implements Serializable {
private String This;
private ArrayList<nativee> thing;

public bytee(JSONObject var1) throws JSONException {
        this.This = var1.getString("name");
        JSONArray var2 = var1.getJSONArray("musiclist");
        boolean var3 = false;
        int var8;
        if (null != var2 && (var8 = var2.length()) > 0) {
        this.thing = new ArrayList();
        new StringBuffer();

        for(int var7 = 0; var7 < var8; ++var7) {
        JSONObject var4 = var2.getJSONObject(var7);
nativee var5 = new nativee();
        var5.thing(var4.optString("url"));
        var5.This(var4.optString("name"));
        var5.thing((long)(var4.optInt("times") * 1000));
        StringBuffer var6 = new StringBuffer(100);
        var6.append(importt.Though());
        var6.append("/");
        var6.append(MD5.getMD5(var5.of()));
        var6.append(".mp3");
        var5.of(var6.toString());
        var5.From();
        this.thing.add(var5);
        }
        }

        }

public String This() {
        return this.This;
        }

public ArrayList<nativee> thing() {
        return this.thing;
        }
        }

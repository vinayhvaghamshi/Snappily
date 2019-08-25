package com.rd.http;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.Map.Entry;

public class RdUriRequest {
    private String This;
    private String thing;
    private ArrayList<NameValuePair> of;

    public void setParamStr(String var1) {
        this.thing = var1;
    }

    public void setFormData(ArrayList<NameValuePair> var1) {
        this.of = var1;
    }

    public String getUrl() {
        return this.This;
    }

    public ArrayList<NameValuePair> getParams() {
        return this.of;
    }

    public RdUriRequest(String var1, ArrayList<NameValuePair> var2) {
        this.This = var1;
        this.of = var2;
    }

    public RdUriRequest(String var1, HashMap<String, String> var2) {
        this.This = var1;
        this.of = new ArrayList();
        if (null != var2 && var2.size() > 0) {
            Set var3 = var2.entrySet();
            Iterator var4 = var3.iterator();

            while(var4.hasNext()) {
                Entry var5 = (Entry)var4.next();
                this.of.add(new NameValuePair((String)var5.getKey(), (String)var5.getValue()));
            }
        }

    }

    public RdUriRequest(String var1, NameValuePair... var2) {
        this.This = var1;
        ArrayList var3 = new ArrayList();
        if (null != var2 && var2.length > 0) {
            NameValuePair[] var4 = var2;
            int var5 = var2.length;

            for(int var6 = 0; var6 < var5; ++var6) {
                NameValuePair var7 = var4[var6];
                var3.add(var7);
            }
        }

        this.of = var3;
    }

    public RdUriRequest(String var1, String var2) {
        this.This = var1;
        this.thing = var2;
    }

    public String getParamStr() {
        return this.thing;
    }

    public void recycle() {
        if (this.of != null) {
            this.of.clear();
            this.of = null;
        }

    }
}

/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 */
package com.unity3d.services.banners.properties;

import java.util.HashMap;

public class BannerRefreshInfo {
    private static BannerRefreshInfo instance;
    private HashMap<String, Integer> _refreshRateMap = new HashMap();

    public static BannerRefreshInfo getInstance() {
        if (instance == null) {
            instance = new BannerRefreshInfo();
        }
        return instance;
    }

    public Integer getRefreshRate(String string) {
        BannerRefreshInfo bannerRefreshInfo = this;
        synchronized (bannerRefreshInfo) {
            Integer n2 = (Integer)this._refreshRateMap.get((Object)string);
            return n2;
        }
    }

    public void setRefreshRate(String string, Integer n2) {
        BannerRefreshInfo bannerRefreshInfo = this;
        synchronized (bannerRefreshInfo) {
            this._refreshRateMap.put((Object)string, (Object)n2);
            return;
        }
    }
}


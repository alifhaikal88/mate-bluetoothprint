/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.mediationsdk.IronSource
 *  com.ironsource.mediationsdk.IronSource$AD_UNIT
 *  com.ironsource.mediationsdk.IronSourceBannerLayout
 *  com.ironsource.mediationsdk.d.c
 *  java.lang.Boolean
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.Map
 *  org.json.JSONObject
 */
package com.ironsource.mediationsdk.adunit.adapter.utility;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceBannerLayout;
import com.ironsource.mediationsdk.d.c;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

public class AdData {
    private final Map<String, Object> mAdUnitData;
    private final Map<String, Object> mConfiguration;
    private final String mServerData;

    public AdData(String string2, Map<String, Object> map, Map<String, Object> map2) {
        this.mServerData = string2;
        this.mConfiguration = map;
        this.mAdUnitData = map2;
    }

    public static AdData createAdDataForNetworkAdapter(JSONObject jSONObject, IronSource.AD_UNIT aD_UNIT, String string2) {
        return AdData.createAdDataForNetworkAdapter(jSONObject, aD_UNIT, string2, null);
    }

    public static AdData createAdDataForNetworkAdapter(JSONObject jSONObject, IronSource.AD_UNIT aD_UNIT, String string2, IronSourceBannerLayout ironSourceBannerLayout) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"adUnit", (Object)aD_UNIT);
        if (string2 != null) {
            hashMap.put((Object)"userId", (Object)string2);
        }
        if (ironSourceBannerLayout != null) {
            hashMap.put((Object)"bannerLayout", (Object)ironSourceBannerLayout);
        }
        return new AdData(null, (Map<String, Object>)c.a((JSONObject)jSONObject), (Map<String, Object>)hashMap);
    }

    public Map<String, Object> getAdUnitData() {
        return this.mAdUnitData;
    }

    public Boolean getBoolean(String string2) {
        return (Boolean)this.mConfiguration.get((Object)string2);
    }

    public Map<String, Object> getConfiguration() {
        return this.mConfiguration;
    }

    public Integer getInt(String string2) {
        return (Integer)this.mConfiguration.get((Object)string2);
    }

    public String getServerData() {
        return this.mServerData;
    }

    public String getString(String string2) {
        return (String)this.mConfiguration.get((Object)string2);
    }
}


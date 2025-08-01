/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  org.json.JSONObject
 */
package com.applovin.impl.mediation;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxMediatedNetworkInfo;
import org.json.JSONObject;

public class MaxMediatedNetworkInfoImpl
implements MaxMediatedNetworkInfo {
    private final JSONObject a;

    public MaxMediatedNetworkInfoImpl(JSONObject jSONObject) {
        this.a = jSONObject;
    }

    @Override
    public String getAdapterClassName() {
        return JsonUtils.getString(this.a, "class", "");
    }

    @Override
    public String getAdapterVersion() {
        return JsonUtils.getString(this.a, "version", "");
    }

    @Override
    public String getName() {
        return JsonUtils.getString(this.a, "name", "");
    }

    @Override
    public String getSdkVersion() {
        return JsonUtils.getString(this.a, "sdk_version", "");
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MaxMediatedNetworkInfo{name=");
        stringBuilder.append(this.getName());
        stringBuilder.append(", adapterClassName=");
        stringBuilder.append(this.getAdapterClassName());
        stringBuilder.append(", adapterVersion=");
        stringBuilder.append(this.getAdapterVersion());
        stringBuilder.append(", sdkVersion=");
        stringBuilder.append(this.getSdkVersion());
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}


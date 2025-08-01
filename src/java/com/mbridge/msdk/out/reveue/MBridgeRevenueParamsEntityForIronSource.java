/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.mbridge.msdk.out.reveue.MBridgeRevenueParamsEntity
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  org.json.JSONObject
 */
package com.mbridge.msdk.out.reveue;

import android.text.TextUtils;
import com.mbridge.msdk.out.reveue.MBridgeRevenueParamsEntity;
import org.json.JSONObject;

public class MBridgeRevenueParamsEntityForIronSource
extends MBridgeRevenueParamsEntity {
    public MBridgeRevenueParamsEntityForIronSource(String string, String string2) {
        super(string, string2);
        this.setMediationName("IronSource");
    }

    public void setDspInfo(String string, String string2) {
        super.setDspInfo(string, string2);
    }

    public void setIronSourceImpressionDataString(String string, String string2) {
        if (!TextUtils.isEmpty((CharSequence)string)) {
            this.setMediationUnitId(string);
        }
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("{");
            stringBuilder.append(string2);
            stringBuilder.append("}");
            String string3 = stringBuilder.toString();
            try {
                this.setSourceData(string3, string3);
                JSONObject jSONObject = new JSONObject(string3);
                this.setNetworkName(jSONObject.optString("adNetwork", ""));
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("instanceName", (Object)jSONObject.optString("instanceName", ""));
                jSONObject2.put("instanceId", (Object)jSONObject.optString("instanceId", ""));
                this.setNetworkInfo(jSONObject2);
                this.setAdType(jSONObject.optString("adUnit", ""));
                this.setRevenue(jSONObject.optString("revenue", ""));
                this.setPrecision(jSONObject.optString("precision", ""));
                return;
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }
}


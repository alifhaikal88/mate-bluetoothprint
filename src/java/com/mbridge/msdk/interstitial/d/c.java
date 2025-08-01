/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.mbridge.msdk.foundation.entity.CampaignUnit
 *  com.mbridge.msdk.foundation.same.net.f.a
 *  com.mbridge.msdk.out.Frame
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.util.ArrayList
 *  java.util.List
 *  org.json.JSONObject
 */
package com.mbridge.msdk.interstitial.d;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.same.net.a.a;
import com.mbridge.msdk.foundation.same.net.c.b;
import com.mbridge.msdk.foundation.same.net.f;
import com.mbridge.msdk.foundation.same.net.k;
import com.mbridge.msdk.out.Frame;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

public abstract class c
extends f<JSONObject> {
    private static final String a = "c";
    private int b;

    public abstract void a(List<Frame> var1);

    public abstract void a(List<b> var1, CampaignUnit var2);

    public abstract void b(int var1, String var2);

    @Override
    public void onError(a a2) {
        this.b(a2.a, com.mbridge.msdk.foundation.same.net.f.a.a((a)a2));
    }

    @Override
    public void onPreExecute() {
        super.onPreExecute();
    }

    @Override
    public void onSuccess(k<JSONObject> k2) {
        super.onSuccess(k2);
        if (k2 != null && k2.c != null) {
            int n2 = this.b;
            if (n2 == 0) {
                List<b> list = k2.c.d;
                JSONObject jSONObject = (JSONObject)k2.a;
                int n3 = jSONObject.optInt("status");
                if (1 == n3) {
                    this.calcRequestTime(System.currentTimeMillis());
                    CampaignUnit campaignUnit = "v5".equals((Object)jSONObject.optString("version")) ? CampaignUnit.parseV5CampaignUnit((JSONObject)jSONObject.optJSONObject("data")) : CampaignUnit.parseCampaignUnit((JSONObject)jSONObject.optJSONObject("data"));
                    if (campaignUnit != null && campaignUnit.getAds() != null && campaignUnit.getAds().size() > 0) {
                        this.a(list, campaignUnit);
                        this.saveRequestTime(campaignUnit.getAds().size());
                        return;
                    }
                    String string = null;
                    if (campaignUnit != null) {
                        string = campaignUnit.getMsg();
                    }
                    if (TextUtils.isEmpty(string)) {
                        string = jSONObject.optString("msg");
                    }
                    this.b(n3, string);
                    return;
                }
                this.b(n3, jSONObject.optString("msg"));
                return;
            }
            if (n2 == 1) {
                JSONObject jSONObject = (JSONObject)k2.a;
                int n4 = jSONObject.optInt("status");
                if (1 == n4) {
                    this.calcRequestTime(System.currentTimeMillis());
                    CampaignUnit campaignUnit = "v5".equals((Object)jSONObject.optString("version")) ? CampaignUnit.parseV5CampaignUnit((JSONObject)jSONObject.optJSONObject("data")) : CampaignUnit.parseCampaignUnit((JSONObject)jSONObject.optJSONObject("data"));
                    if (campaignUnit != null && campaignUnit.getListFrames() != null && campaignUnit.getListFrames().size() > 0) {
                        List list = campaignUnit.getListFrames();
                        this.a((List<Frame>)list);
                        this.saveRequestTime(list.size());
                        return;
                    }
                    String string = null;
                    if (campaignUnit != null) {
                        string = campaignUnit.getMsg();
                    }
                    if (TextUtils.isEmpty(string)) {
                        string = jSONObject.optString("msg");
                    }
                    this.b(n4, string);
                    return;
                }
                this.b(n4, jSONObject.optString("msg"));
            }
        }
    }
}


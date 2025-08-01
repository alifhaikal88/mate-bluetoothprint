/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.foundation.same.f.b
 *  com.mbridge.msdk.out.Frame
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.System
 *  java.util.ArrayList
 *  java.util.List
 *  org.json.JSONObject
 */
package com.mbridge.msdk.mbnative.e.a;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.same.net.a.a;
import com.mbridge.msdk.foundation.same.net.e.c;
import com.mbridge.msdk.foundation.same.net.f;
import com.mbridge.msdk.foundation.same.net.k;
import com.mbridge.msdk.out.Frame;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

public abstract class b
extends f<JSONObject> {
    private static final String a = "b";
    private int b;
    private String c;

    public final String a() {
        return this.c;
    }

    public abstract void a(int var1, String var2);

    public final void a(String string2) {
        this.c = string2;
    }

    public abstract void a(List<com.mbridge.msdk.foundation.same.net.c.b> var1, CampaignUnit var2);

    public final int b() {
        return this.b;
    }

    public abstract void b(List<Frame> var1);

    public final void e(int n2) {
        this.b = n2;
    }

    @Override
    public void onError(a a2) {
        this.a(a2.a, com.mbridge.msdk.foundation.same.net.f.a.a(a2));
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
                final List<com.mbridge.msdk.foundation.same.net.c.b> list = k2.c.d;
                final JSONObject jSONObject = (JSONObject)k2.a;
                final int n3 = jSONObject.optInt("status");
                if (1 == n3) {
                    this.calcRequestTime(System.currentTimeMillis());
                    final String string2 = jSONObject.optString("version");
                    Runnable runnable = new Runnable(){

                        public final void run() {
                            final CampaignUnit campaignUnit = "v5".equals((Object)string2) ? CampaignUnit.parseV5CampaignUnit(jSONObject.optJSONObject("data")) : CampaignUnit.parseCampaignUnit(jSONObject.optJSONObject("data"));
                            com.mbridge.msdk.foundation.same.f.b.h().post(new Runnable(){

                                public final void run() {
                                    CampaignUnit campaignUnit2 = campaignUnit;
                                    if (campaignUnit2 != null && campaignUnit2.getAds() != null && campaignUnit.getAds().size() > 0) {
                                        b.this.a((List<com.mbridge.msdk.foundation.same.net.c.b>)list, campaignUnit);
                                        b.this.saveRequestTime(campaignUnit.getAds().size());
                                        return;
                                    }
                                    b.this.a(n3, jSONObject.optString("msg"));
                                }
                            });
                        }

                    };
                    com.mbridge.msdk.foundation.same.f.b.a().execute(runnable);
                    return;
                }
                this.a(n3, jSONObject.optString("msg"));
                return;
            }
            if (n2 == 1) {
                JSONObject jSONObject = (JSONObject)k2.a;
                int n4 = jSONObject.optInt("status");
                if (1 == n4) {
                    this.calcRequestTime(System.currentTimeMillis());
                    CampaignUnit campaignUnit = "v5".equals((Object)jSONObject.optString("version")) ? CampaignUnit.parseV5CampaignUnit(jSONObject.optJSONObject("data")) : CampaignUnit.parseCampaignUnit(jSONObject.optJSONObject("data"));
                    if (campaignUnit != null && campaignUnit.getListFrames() != null && campaignUnit.getListFrames().size() > 0) {
                        this.b(campaignUnit.getListFrames());
                        this.saveRequestTime(campaignUnit.getListFrames().size());
                        return;
                    }
                    this.a(n4, jSONObject.optString("msg"));
                    return;
                }
                this.a(n4, jSONObject.optString("msg"));
            }
        }
    }

}


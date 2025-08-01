/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.sdk.b.c
 *  com.applovin.impl.sdk.o
 *  com.applovin.sdk.AppLovinAdRewardListener
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Collections
 *  java.util.Map
 *  org.json.JSONObject
 */
package com.applovin.impl.sdk.e;

import com.applovin.impl.sdk.ad.d;
import com.applovin.impl.sdk.ad.e;
import com.applovin.impl.sdk.b.c;
import com.applovin.impl.sdk.e.ae;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdRewardListener;
import java.util.Collections;
import java.util.Map;
import org.json.JSONObject;

public class ad
extends ae {
    private final e a;
    private final AppLovinAdRewardListener b;

    public ad(e e2, AppLovinAdRewardListener appLovinAdRewardListener, o o2) {
        super("TaskValidateAppLovinReward", o2);
        this.a = e2;
        this.b = appLovinAdRewardListener;
    }

    @Override
    public String a() {
        return "2.0/vr";
    }

    @Override
    protected void a(int n2) {
        String string;
        super.a(n2);
        if (n2 >= 400 && n2 < 500) {
            this.b.userRewardRejected((AppLovinAd)this.a, Collections.emptyMap());
            string = "rejected";
        } else {
            this.b.validationRequestFailed((AppLovinAd)this.a, n2);
            string = "network_timeout";
        }
        this.a.a(c.a((String)string));
    }

    @Override
    protected void a(c c2) {
        this.a.a(c2);
        String string = c2.b();
        Map map = c2.a();
        if (string.equals((Object)"accepted")) {
            this.b.userRewardVerified((AppLovinAd)this.a, map);
            return;
        }
        if (string.equals((Object)"quota_exceeded")) {
            this.b.userOverQuota((AppLovinAd)this.a, map);
            return;
        }
        if (string.equals((Object)"rejected")) {
            this.b.userRewardRejected((AppLovinAd)this.a, map);
            return;
        }
        this.b.validationRequestFailed((AppLovinAd)this.a, -400);
    }

    @Override
    protected void a(JSONObject jSONObject) {
        JsonUtils.putString(jSONObject, "zone_id", this.a.getAdZone().a());
        String string = this.a.getClCode();
        if (!StringUtils.isValidString(string)) {
            string = "NO_CLCODE";
        }
        JsonUtils.putString(jSONObject, "clcode", string);
    }

    @Override
    protected boolean b() {
        return this.a.aL();
    }
}


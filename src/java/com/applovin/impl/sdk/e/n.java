/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.sdk.o
 *  java.lang.String
 *  org.json.JSONObject
 */
package com.applovin.impl.sdk.e;

import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.ad.b;
import com.applovin.impl.sdk.e.d;
import com.applovin.impl.sdk.e.k;
import com.applovin.impl.sdk.e.s;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.i;
import com.applovin.sdk.AppLovinAdLoadListener;
import org.json.JSONObject;

public class n
extends k {
    private final AppLovinAdLoadListener b;

    public n(com.applovin.impl.sdk.ad.d d2, AppLovinAdLoadListener appLovinAdLoadListener, o o2) {
        this(d2, appLovinAdLoadListener, "TaskFetchNextAd", o2);
    }

    public n(com.applovin.impl.sdk.ad.d d2, AppLovinAdLoadListener appLovinAdLoadListener, String string, o o2) {
        super(d2, string, o2);
        this.b = appLovinAdLoadListener;
    }

    @Override
    protected d a(JSONObject jSONObject) {
        s s2 = new s(jSONObject, this.a, this.h(), this.b, this.f);
        return s2;
    }

    @Override
    protected void a(int n2, String string) {
        super.a(n2, string);
        AppLovinAdLoadListener appLovinAdLoadListener = this.b;
        if (appLovinAdLoadListener instanceof com.applovin.impl.sdk.ad.i) {
            AppLovinError appLovinError = new AppLovinError(n2, string);
            ((com.applovin.impl.sdk.ad.i)this.b).failedToReceiveAdV2(appLovinError);
            return;
        }
        appLovinAdLoadListener.failedToReceiveAd(n2);
    }

    @Override
    protected String b() {
        return i.h(this.f);
    }

    @Override
    protected String c() {
        return i.i(this.f);
    }
}


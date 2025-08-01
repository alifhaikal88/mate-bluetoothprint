/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.o
 *  com.applovin.mediation.MaxAdFormat
 *  java.lang.IllegalArgumentException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.applovin.impl.sdk.e;

import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.ad.b;
import com.applovin.impl.sdk.ad.i;
import com.applovin.impl.sdk.e.d;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.e.t;
import com.applovin.impl.sdk.e.u;
import com.applovin.impl.sdk.e.v;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.y;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdLoadListener;
import org.json.JSONArray;
import org.json.JSONObject;

public class s
extends d
implements i {
    private final JSONObject a;
    private final com.applovin.impl.sdk.ad.d b;
    private final b c;
    private final AppLovinAdLoadListener d;

    public s(JSONObject jSONObject, com.applovin.impl.sdk.ad.d d2, b b2, AppLovinAdLoadListener appLovinAdLoadListener, o o2) {
        super("TaskProcessAdResponse", o2);
        if (jSONObject != null) {
            if (d2 != null) {
                this.a = jSONObject;
                this.b = d2;
                this.c = b2;
                this.d = appLovinAdLoadListener;
                return;
            }
            throw new IllegalArgumentException("No zone specified");
        }
        throw new IllegalArgumentException("No response specified");
    }

    private void a(JSONObject jSONObject) {
        String string = JsonUtils.getString(jSONObject, "type", "undefined");
        if ("applovin".equalsIgnoreCase(string)) {
            if (y.a()) {
                this.h.b(this.g, "Starting task for AppLovin ad...");
            }
            v v2 = new v(jSONObject, this.a, this.c, this, this.f);
            this.f.G().a((d)v2);
            return;
        }
        if ("vast".equalsIgnoreCase(string)) {
            if (y.a()) {
                this.h.b(this.g, "Starting task for VAST ad...");
            }
            u u2 = u.a(jSONObject, this.a, this.c, this, this.f);
            this.f.G().a((d)u2);
            return;
        }
        if ("js_tag".equalsIgnoreCase(string)) {
            if (y.a()) {
                this.h.b(this.g, "Starting task for JS tag ad...");
            }
            t t2 = new t(jSONObject, this.a, this.c, this, this.f);
            this.f.G().a((d)t2);
            return;
        }
        if (y.a()) {
            y y2 = this.h;
            String string2 = this.g;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unable to process ad of unknown type: ");
            stringBuilder.append(string);
            y2.e(string2, stringBuilder.toString());
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unknown ad type: ");
        stringBuilder.append(string);
        this.failedToReceiveAdV2(new AppLovinError(-800, stringBuilder.toString()));
    }

    @Override
    public void adReceived(AppLovinAd appLovinAd) {
        AppLovinAdLoadListener appLovinAdLoadListener = this.d;
        if (appLovinAdLoadListener != null) {
            appLovinAdLoadListener.adReceived(appLovinAd);
        }
    }

    @Override
    public void failedToReceiveAd(int n2) {
        this.failedToReceiveAdV2(new AppLovinError(n2, ""));
    }

    @Override
    public void failedToReceiveAdV2(AppLovinError appLovinError) {
        AppLovinAdLoadListener appLovinAdLoadListener = this.d;
        if (appLovinAdLoadListener == null) {
            return;
        }
        if (appLovinAdLoadListener instanceof i) {
            ((i)appLovinAdLoadListener).failedToReceiveAdV2(appLovinError);
            return;
        }
        appLovinAdLoadListener.failedToReceiveAd(appLovinError.getCode());
    }

    public void run() {
        JSONArray jSONArray = JsonUtils.getJSONArray(this.a, "ads", new JSONArray());
        if (jSONArray.length() > 0) {
            if (y.a()) {
                this.h.b(this.g, "Processing ad...");
            }
            this.a(JsonUtils.getJSONObject(jSONArray, 0, new JSONObject()));
            return;
        }
        if (y.a()) {
            this.h.d(this.g, "No ads were returned from the server");
        }
        w.a(this.b.a(), this.b.b(), this.a, this.f);
        this.failedToReceiveAdV2(AppLovinError.NO_FILL);
    }
}


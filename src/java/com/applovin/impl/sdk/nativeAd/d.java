/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.sdk.AppLovinError
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.nativeAd.AppLovinNativeAdLoadListener
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.w
 *  com.applovin.mediation.MaxAdFormat
 *  java.lang.String
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.applovin.impl.sdk.nativeAd;

import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdLoadListener;
import com.applovin.impl.sdk.nativeAd.e;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.y;
import com.applovin.mediation.MaxAdFormat;
import org.json.JSONArray;
import org.json.JSONObject;

public class d
extends com.applovin.impl.sdk.e.d {
    private final JSONObject a;
    private final AppLovinNativeAdLoadListener b;

    public d(JSONObject jSONObject, AppLovinNativeAdLoadListener appLovinNativeAdLoadListener, o o2) {
        super("TaskProcessNativeAdResponse", o2);
        this.a = jSONObject;
        this.b = appLovinNativeAdLoadListener;
    }

    public void run() {
        JSONArray jSONArray = JsonUtils.getJSONArray(this.a, "ads", new JSONArray());
        if (jSONArray.length() > 0) {
            if (y.a()) {
                this.h.b(this.g, "Processing ad...");
            }
            e e2 = new e(JsonUtils.getJSONObject(jSONArray, 0, new JSONObject()), this.a, this.b, this.f);
            this.f.G().a((com.applovin.impl.sdk.e.d)e2);
            return;
        }
        if (y.a()) {
            this.h.d(this.g, "No ads were returned from the server");
        }
        w.a((String)"native_native", (MaxAdFormat)MaxAdFormat.NATIVE, (JSONObject)this.a, (o)this.f);
        this.b.onNativeAdLoadFailed(AppLovinError.NO_FILL);
    }
}


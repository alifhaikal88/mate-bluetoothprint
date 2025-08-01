/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.e.r$b
 *  com.applovin.impl.sdk.o
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.applovin.impl.sdk.nativeAd;

import android.text.TextUtils;
import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.ad.c;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdLoadListener;
import com.applovin.impl.sdk.nativeAd.b;
import com.applovin.impl.sdk.nativeAd.d;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.i;
import com.applovin.impl.sdk.y;
import org.json.JSONArray;
import org.json.JSONObject;

public class AppLovinNativeAdService {
    private static final String TAG = "AppLovinNativeAdService";
    private final y logger;
    private final o sdk;

    public AppLovinNativeAdService(o o2) {
        this.sdk = o2;
        this.logger = o2.F();
    }

    public void loadNextAdForAdToken(String string2, AppLovinNativeAdLoadListener appLovinNativeAdLoadListener) {
        String string3 = string2 != null ? string2.trim() : null;
        if (TextUtils.isEmpty((CharSequence)string3)) {
            y.j(TAG, "Empty ad token");
            com.applovin.impl.sdk.utils.o.a(appLovinNativeAdLoadListener, new AppLovinError(-8, "Empty ad token"));
            return;
        }
        c c2 = new c(string3, this.sdk);
        if (c2.b() == c.a.b) {
            if (y.a()) {
                y y2 = this.logger;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Loading next ad for token: ");
                stringBuilder.append((Object)c2);
                y2.b(TAG, stringBuilder.toString());
            }
            b b2 = new b(c2, appLovinNativeAdLoadListener, this.sdk);
            this.sdk.G().a((com.applovin.impl.sdk.e.d)b2, r.b.a);
            return;
        }
        if (c2.b() == c.a.c) {
            JSONObject jSONObject = c2.d();
            if (jSONObject != null) {
                i.g(jSONObject, this.sdk);
                i.e(jSONObject, this.sdk);
                i.d(jSONObject, this.sdk);
                i.f(jSONObject, this.sdk);
                if (JsonUtils.getJSONArray(jSONObject, "ads", new JSONArray()).length() > 0) {
                    if (y.a()) {
                        y y3 = this.logger;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Rendering ad for token: ");
                        stringBuilder.append((Object)c2);
                        y3.b(TAG, stringBuilder.toString());
                    }
                    d d2 = new d(jSONObject, appLovinNativeAdLoadListener, this.sdk);
                    this.sdk.G().a((com.applovin.impl.sdk.e.d)d2, r.b.a);
                    return;
                }
                if (y.a()) {
                    y y4 = this.logger;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("No ad returned from the server for token: ");
                    stringBuilder.append((Object)c2);
                    y4.e(TAG, stringBuilder.toString());
                }
                com.applovin.impl.sdk.utils.o.a(appLovinNativeAdLoadListener, AppLovinError.NO_FILL);
                return;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unable to retrieve ad response JSON from token: ");
            stringBuilder.append(c2.a());
            String string4 = stringBuilder.toString();
            AppLovinError appLovinError = new AppLovinError(-8, string4);
            y.j(TAG, string4);
            com.applovin.impl.sdk.utils.o.a(appLovinNativeAdLoadListener, appLovinError);
            return;
        }
        AppLovinError appLovinError = new AppLovinError(-8, "Invalid token type");
        y.j(TAG, "Invalid token type");
        com.applovin.impl.sdk.utils.o.a(appLovinNativeAdLoadListener, appLovinError);
    }
}


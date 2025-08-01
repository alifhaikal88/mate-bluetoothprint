/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.e.r$b
 *  com.applovin.impl.sdk.o
 *  com.applovin.sdk.AppLovinAdType
 *  java.lang.Boolean
 *  java.lang.Object
 *  java.lang.String
 *  org.json.JSONObject
 */
package com.applovin.impl.sdk.e;

import com.applovin.impl.sdk.ad.a;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.e.d;
import com.applovin.impl.sdk.e.g;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import org.json.JSONObject;

public class v
extends d {
    private final JSONObject a;
    private final JSONObject b;
    private final AppLovinAdLoadListener c;
    private final com.applovin.impl.sdk.ad.b d;

    public v(JSONObject jSONObject, JSONObject jSONObject2, com.applovin.impl.sdk.ad.b b2, AppLovinAdLoadListener appLovinAdLoadListener, o o2) {
        super("TaskRenderAppLovinAd", o2);
        this.a = jSONObject;
        this.b = jSONObject2;
        this.d = b2;
        this.c = appLovinAdLoadListener;
    }

    public void run() {
        if (y.a()) {
            this.h.b(this.g, "Rendering ad...");
        }
        a a2 = new a(this.a, this.b, this.d, this.f);
        boolean bl = JsonUtils.getBoolean(this.a, "gs_load_immediately", false);
        boolean bl2 = JsonUtils.getBoolean(this.a, "vs_load_immediately", true);
        g g2 = new g(a2, this.f, this.c);
        g2.b(bl2);
        g2.c(bl);
        r.b b2 = r.b.i;
        if (((Boolean)this.f.a(b.bx)).booleanValue()) {
            if (a2.getSize() == AppLovinAdSize.INTERSTITIAL && a2.getType() == AppLovinAdType.REGULAR) {
                b2 = r.b.f;
            } else if (a2.getSize() == AppLovinAdSize.INTERSTITIAL && a2.getType() == AppLovinAdType.INCENTIVIZED) {
                b2 = r.b.g;
            } else if (a2.getSize() == AppLovinAdSize.NATIVE && a2.getType() == AppLovinAdType.NATIVE) {
                b2 = r.b.h;
            }
        }
        this.f.G().a((d)g2, b2);
    }
}


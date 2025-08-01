/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.SharedPreferences
 *  android.text.TextUtils
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.o
 *  com.applovin.mediation.MaxAdFormat
 *  com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.HashMap
 *  java.util.Locale
 *  java.util.Map
 *  java.util.UUID
 *  org.json.JSONObject
 */
package com.applovin.impl.mediation.b.a;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.applovin.impl.mediation.b.b;
import com.applovin.impl.mediation.b.c;
import com.applovin.impl.sdk.e.d;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.e.x;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.p;
import com.applovin.impl.sdk.q;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.y;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.parameters.MaxAdapterInitializationParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.applovin.sdk.AppLovinAdLoadListener;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;

public class a
extends b {
    private final String d;
    private final String e;
    private final String f;
    private String g;

    public a(String string2, String string3, String string4, o o2) {
        super("NimbusApiService", o2);
        this.d = string2;
        this.g = UUID.randomUUID().toString().toLowerCase(Locale.US);
        o2.F();
        if (y.a()) {
            y y2 = o2.F();
            String string5 = this.b;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Initializing Nimbus with apiKey=");
            stringBuilder.append(string2);
            stringBuilder.append(", pubId=");
            stringBuilder.append(string3);
            stringBuilder.append(", sessionId=");
            stringBuilder.append(this.g);
            y2.b(string5, stringBuilder.toString());
        }
        if (!StringUtils.isValidString(string4)) {
            string4 = "adsbynimbus.com/rta/v1";
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("https://");
        stringBuilder.append(string3);
        stringBuilder.append(".");
        stringBuilder.append(string4);
        this.e = stringBuilder.toString();
        String string6 = (String)o2.b(c.c, null, this.c);
        if (TextUtils.isEmpty((CharSequence)string6)) {
            string6 = UUID.randomUUID().toString();
            o2.a(c.c, (Object)string6, this.c);
        }
        this.f = string6;
        o2.F();
        if (y.a()) {
            y y3 = o2.F();
            String string7 = this.b;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Setting Nimbus instanceId=");
            stringBuilder2.append(string6);
            y3.b(string7, stringBuilder2.toString());
        }
    }

    private void a(MaxAdapterParameters maxAdapterParameters) {
        String string2;
        Object object = maxAdapterParameters.getLocalExtraParameters().get((Object)"session_id");
        if (object instanceof String && StringUtils.isValidString(string2 = (String)object)) {
            this.a.F();
            if (y.a()) {
                y y2 = this.a.F();
                String string3 = this.b;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Updating Nimbus sessionId to ");
                stringBuilder.append(object);
                y2.b(string3, stringBuilder.toString());
            }
            this.g = string2;
        }
    }

    public void a(MaxAdapterInitializationParameters maxAdapterInitializationParameters) {
        this.a((MaxAdapterParameters)maxAdapterInitializationParameters);
    }

    public void a(final MaxAdapterResponseParameters maxAdapterResponseParameters, final MaxAdFormat maxAdFormat, final AppLovinAdLoadListener appLovinAdLoadListener) {
        this.a.F();
        if (y.a()) {
            y y2 = this.a.F();
            String string2 = this.b;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Loading Nimbus ");
            stringBuilder.append(maxAdFormat.getLabel());
            stringBuilder.append(" ad with position: ");
            stringBuilder.append(maxAdapterResponseParameters.getThirdPartyAdPlacementId());
            y2.b(string2, stringBuilder.toString());
        }
        this.a((MaxAdapterParameters)maxAdapterResponseParameters);
        Map<String, Object> map = this.a.M() != null ? this.a.M().b() : this.a.K().d();
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"x-openrtb-version", (Object)"2.5");
        hashMap.put((Object)"Nimbus-Api-Key", (Object)this.d);
        hashMap.put((Object)"Nimbus-Sdkv", (Object)"2.0.0");
        hashMap.put((Object)"Nimbus-Instance-Id", (Object)this.f);
        hashMap.put((Object)"User-Agent", (Object)String.valueOf((Object)map.get((Object)"ua")));
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putString(jSONObject, "session_id", this.g);
        JSONObject jSONObject2 = new JSONObject();
        JsonUtils.putString(jSONObject2, "position", maxAdapterResponseParameters.getThirdPartyAdPlacementId());
        b.a a2 = b.a.a().a(jSONObject).d(this.a()).b(jSONObject2).c(this.b()).a();
        com.applovin.impl.sdk.network.c c2 = this.a(this.e, UUID.randomUUID().toString().toLowerCase(Locale.US), maxAdapterResponseParameters, maxAdFormat, a2, (Map<String, String>)hashMap, true, this.a);
        r r2 = this.a.G();
        x<JSONObject> x2 = new x<JSONObject>(c2, this.a){

            @Override
            public void a(int n2, String string2, JSONObject jSONObject) {
                if (jSONObject != null && "No Bid".equalsIgnoreCase(JsonUtils.getString(jSONObject, "message", null))) {
                    Object object = JsonUtils.getObject(jSONObject, "nbr", null);
                    if (y.a()) {
                        y y2 = this.h;
                        String string3 = this.g;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Nimbus request for ");
                        stringBuilder.append(maxAdapterResponseParameters.getThirdPartyAdPlacementId());
                        stringBuilder.append(" returned with no fill code: ");
                        stringBuilder.append(object);
                        y2.e(string3, stringBuilder.toString());
                    }
                    appLovinAdLoadListener.failedToReceiveAd(204);
                }
                if (y.a()) {
                    y y3 = this.h;
                    String string4 = this.g;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Unable to fetch ");
                    stringBuilder.append(maxAdapterResponseParameters.getThirdPartyAdPlacementId());
                    stringBuilder.append(" Nimbus ad: server returned ");
                    stringBuilder.append(n2);
                    y3.e(string4, stringBuilder.toString());
                }
                appLovinAdLoadListener.failedToReceiveAd(n2);
            }

            @Override
            public void a(JSONObject jSONObject, int n2) {
                if (n2 == 200 && jSONObject != null) {
                    com.applovin.impl.mediation.b.a.b b2 = new com.applovin.impl.mediation.b.a.b(jSONObject, maxAdapterResponseParameters, maxAdFormat, a.this.g, appLovinAdLoadListener, this.f);
                    this.f.G().a((d)b2);
                    return;
                }
                if (y.a()) {
                    y y2 = this.h;
                    String string2 = this.g;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Unable to fetch ");
                    stringBuilder.append(maxAdapterResponseParameters.getThirdPartyAdPlacementId());
                    stringBuilder.append(" Nimbus ad: server returned ");
                    stringBuilder.append(n2);
                    y2.e(string2, stringBuilder.toString());
                }
                appLovinAdLoadListener.failedToReceiveAd(n2);
            }
        };
        r2.a((d)x2);
    }

}


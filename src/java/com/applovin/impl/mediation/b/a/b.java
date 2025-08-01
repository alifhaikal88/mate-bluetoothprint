/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.e.r$b
 *  com.applovin.impl.sdk.e.v
 *  com.applovin.impl.sdk.o
 *  com.applovin.mediation.MaxAdFormat
 *  com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.applovin.impl.mediation.b.a;

import android.text.TextUtils;
import com.applovin.impl.mediation.b.d;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.e.v;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.y;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdLoadListener;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class b
extends d
implements AppLovinAdLoadListener {
    private final String i;
    private final AppLovinAdLoadListener j;
    private String k;
    private JSONObject l;
    private JSONObject m;
    private String n;

    public b(JSONObject jSONObject, MaxAdapterResponseParameters maxAdapterResponseParameters, MaxAdFormat maxAdFormat, String string2, AppLovinAdLoadListener appLovinAdLoadListener, o o2) {
        super("TaskProcessNimbusAd", jSONObject, maxAdapterResponseParameters, maxAdFormat, o2);
        this.i = string2;
        this.j = appLovinAdLoadListener;
    }

    private JSONObject a(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
            try {
                String string2 = jSONArray.getString(i2);
                if (TextUtils.isEmpty((CharSequence)string2)) continue;
                jSONObject.put(string2, (Object)"");
                continue;
            }
            catch (JSONException jSONException) {
                this.d.F();
                if (!y.a()) continue;
                this.d.F().b(this.g, "Failed to retrieve tracking url with a non-String value.", jSONException);
            }
        }
        return jSONObject;
    }

    private JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putString(jSONObject, "Nimbus-Session-Id", this.i);
        return jSONObject;
    }

    @Override
    protected JSONObject a() {
        JSONObject jSONObject = this.a(this.k, this.m, this.l);
        JsonUtils.putString(jSONObject, "cache_prefix", "nimbus");
        JsonUtils.putString(jSONObject, "type", "nimbus");
        JsonUtils.putJSONObject(jSONObject, "http_headers_for_postbacks", this.b());
        return jSONObject;
    }

    @Override
    public void adReceived(AppLovinAd appLovinAd) {
        ((AppLovinAdImpl)appLovinAd).setMaxAdValue("creative_id", this.n);
        this.j.adReceived(appLovinAd);
    }

    @Override
    public void failedToReceiveAd(int n2) {
        this.j.failedToReceiveAd(n2);
    }

    public void run() {
        String string2;
        this.k = string2 = JsonUtils.getString(this.a, "markup", "");
        if (TextUtils.isEmpty((CharSequence)string2)) {
            this.j.failedToReceiveAd(204);
            return;
        }
        String string3 = JsonUtils.getString(this.a, "position", "");
        String string4 = JsonUtils.getString(this.a, "placement_id", "");
        String string5 = JsonUtils.getString(this.a, "auction_id", "");
        if (y.a()) {
            y y2 = this.h;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Processing Nimbus ad (");
            stringBuilder.append(string3);
            stringBuilder.append(") for placement: ");
            stringBuilder.append(string4);
            stringBuilder.append(" with auction id: ");
            stringBuilder.append(string5);
            stringBuilder.append("...");
            y2.b("TaskProcessNimbusAd", stringBuilder.toString());
        }
        this.e = JsonUtils.getString(this.a, "network", "");
        this.n = JsonUtils.getString(this.a, "crid", null);
        JSONObject jSONObject = JsonUtils.getJSONObject(this.a, "trackers", new JSONObject());
        this.m = this.a(JsonUtils.getJSONArray(jSONObject, "click_trackers", null));
        this.l = this.a(JsonUtils.getJSONArray(jSONObject, "impression_trackers", null));
        JSONObject jSONObject2 = this.a();
        JSONObject jSONObject3 = this.a(jSONObject2);
        if (y.a()) {
            y y3 = this.h;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Starting render task for Nimbus ad: ");
            stringBuilder.append(string3);
            stringBuilder.append("...");
            y3.b("TaskProcessNimbusAd", stringBuilder.toString());
        }
        v v2 = new v(jSONObject2, jSONObject3, com.applovin.impl.sdk.ad.b.a, this.j, this.d);
        this.d.G().a((com.applovin.impl.sdk.e.d)v2, r.b.a);
    }
}


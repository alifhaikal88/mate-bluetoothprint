/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.SharedPreferences
 *  android.net.Uri
 *  android.os.Bundle
 *  android.webkit.URLUtil
 *  com.applovin.impl.mediation.b.c
 *  com.applovin.impl.sdk.AppLovinError
 *  com.applovin.impl.sdk.c.d
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.e.x
 *  com.applovin.impl.sdk.nativeAd.AppLovinNativeAdLoadListener
 *  com.applovin.impl.sdk.o
 *  com.applovin.mediation.MaxAdFormat
 *  com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.util.HashMap
 *  java.util.Map
 *  java.util.concurrent.TimeUnit
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.applovin.impl.mediation.b.b;

import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.URLUtil;
import com.applovin.impl.mediation.b.b;
import com.applovin.impl.mediation.b.c;
import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.e.d;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.e.x;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdLoadListener;
import com.applovin.impl.sdk.network.c;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.p;
import com.applovin.impl.sdk.q;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.y;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.parameters.MaxAdapterInitializationParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

public class a
extends b {
    public static final Uri d = Uri.parse((String)"https://api.taboola.com/");
    private final String e;
    private final Uri f;
    private final Map<String, Object> g;
    private String h = "init";
    private String i = "";

    public a(String string2, String string3, String string4, o o2) {
        HashMap hashMap;
        super("TaboolaApiService", o2);
        this.e = string2;
        Uri uri = d;
        if (URLUtil.isValidUrl((String)string4)) {
            uri = Uri.parse((String)string4);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("2.0/json/");
        stringBuilder.append(string3);
        this.f = Uri.withAppendedPath((Uri)uri, (String)stringBuilder.toString());
        this.g = hashMap = new HashMap(3);
        hashMap.put((Object)"type", (Object)"mobile");
        hashMap.put((Object)"apiKey", (Object)string2);
        hashMap.put((Object)"origin", (Object)"SERVER");
    }

    private Integer a(MaxAdapterResponseParameters maxAdapterResponseParameters, String string2, Integer n2) {
        Object object;
        if (maxAdapterResponseParameters.getLocalExtraParameters().containsKey((Object)string2) && (object = maxAdapterResponseParameters.getLocalExtraParameters().get((Object)string2)) instanceof Integer) {
            return (Integer)object;
        }
        return maxAdapterResponseParameters.getCustomParameters().getInt(string2, n2.intValue());
    }

    private String a(MaxAdapterResponseParameters maxAdapterResponseParameters, String string2, String string3) {
        Object object;
        if (maxAdapterResponseParameters.getLocalExtraParameters().containsKey((Object)string2) && (object = maxAdapterResponseParameters.getLocalExtraParameters().get((Object)string2)) instanceof String) {
            return (String)object;
        }
        return maxAdapterResponseParameters.getCustomParameters().getString(string2, string3);
    }

    private JSONObject a(MaxAdapterResponseParameters maxAdapterResponseParameters) {
        Object object;
        Map<String, Object> map = this.a.M() != null ? this.a.M().b() : this.a.K().d();
        String string2 = String.valueOf((Object)map.get((Object)"ua"));
        String string3 = String.valueOf((Object)map.get((Object)"idfa"));
        String string4 = this.h;
        Map map2 = maxAdapterResponseParameters.getLocalExtraParameters();
        if (map2.containsKey((Object)"taboola_session") && (object = map2.get((Object)"taboola_session")) instanceof String) {
            string4 = (String)object;
        }
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putString(jSONObject, "session", string4);
        if (string2 == null) {
            string2 = "";
        }
        JsonUtils.putString(jSONObject, "agent", string2);
        if (string3 == null) {
            string3 = "";
        }
        JsonUtils.putString(jSONObject, "device", string3);
        JsonUtils.putString(jSONObject, "id", this.i);
        JsonUtils.putString(jSONObject, "realip", maxAdapterResponseParameters.getServerParameters().getString("s2s_ip", ""));
        return jSONObject;
    }

    private void a(final com.applovin.impl.mediation.b.b.b b2) {
        HashMap hashMap = new HashMap(2);
        hashMap.put((Object)"app.type", (Object)"mobile");
        hashMap.put((Object)"app.apikey", (Object)this.e);
        c.a a2 = com.applovin.impl.sdk.network.c.a(this.a);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.f.toString());
        stringBuilder.append("/user.sync");
        com.applovin.impl.sdk.network.c<JSONObject> c2 = a2.a(stringBuilder.toString()).b("GET").a((Map<String, String>)hashMap).a(new JSONObject()).d(false).f(false).a();
        this.a.G().a((d)new x<JSONObject>(c2, this.a){

            public void a(int n2, String string2, JSONObject jSONObject) {
                if (y.a()) {
                    y y2 = this.h;
                    String string3 = this.g;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Unable to fetch user id. Server returned ");
                    stringBuilder.append(n2);
                    y2.e(string3, stringBuilder.toString());
                }
                b2.onInitialized(false, string2);
            }

            public void a(JSONObject jSONObject, int n2) {
                if (n2 == 200 && jSONObject != null) {
                    JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "user", new JSONObject());
                    a.this.i = JsonUtils.getString(jSONObject2, "id", "");
                    this.f.a((com.applovin.impl.sdk.c.d)c.a, (Object)a.this.i, a.this.c);
                    this.f.a((com.applovin.impl.sdk.c.d)c.b, (Object)System.currentTimeMillis(), a.this.c);
                    b2.onInitialized(true, null);
                    return;
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to fetch user id. Server returned ");
                stringBuilder.append(n2);
                String string2 = stringBuilder.toString();
                if (y.a()) {
                    this.h.e(this.g, string2);
                }
                b2.onInitialized(false, string2);
            }
        });
    }

    private JSONObject b(MaxAdapterResponseParameters maxAdapterResponseParameters) {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putString(jSONObject, "type", maxAdapterResponseParameters.getCustomParameters().getString("source_type", ""));
        JsonUtils.putString(jSONObject, "id", maxAdapterResponseParameters.getCustomParameters().getString("source_id", ""));
        JsonUtils.putString(jSONObject, "url", maxAdapterResponseParameters.getCustomParameters().getString("source_url", ""));
        return jSONObject;
    }

    private JSONObject c(MaxAdapterResponseParameters maxAdapterResponseParameters) {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putString(jSONObject, "id", this.a(maxAdapterResponseParameters, "taboola_view_id", ""));
        return jSONObject;
    }

    private JSONArray d(MaxAdapterResponseParameters maxAdapterResponseParameters) {
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putString(jSONObject, "name", maxAdapterResponseParameters.getThirdPartyAdPlacementId());
        JsonUtils.putInt(jSONObject, "recCount", 1);
        JsonUtils.putString(jSONObject, "organicType", maxAdapterResponseParameters.getCustomParameters().getString("placement_type", "MIX"));
        Map map = maxAdapterResponseParameters.getLocalExtraParameters();
        if (map.containsKey((Object)"taboola_thumbnail_height") && map.containsKey((Object)"taboola_thumbnail_width")) {
            Integer n2 = this.a(maxAdapterResponseParameters, "taboola_thumbnail_height", 0);
            Integer n3 = this.a(maxAdapterResponseParameters, "taboola_thumbnail_width", 0);
            if (n2 > 0 && n3 > 0) {
                JSONObject jSONObject2 = new JSONObject();
                JsonUtils.putInt(jSONObject2, "width", n2);
                JsonUtils.putInt(jSONObject2, "height", n3);
                JsonUtils.putJSONObject(jSONObject, "thumbnail", jSONObject2);
            }
        }
        jSONArray.put((Object)jSONObject);
        return jSONArray;
    }

    private JSONObject d() {
        JSONObject jSONObject = new JSONObject();
        Map<String, Object> map = this.a.M() != null ? this.a.M().e() : this.a.K().h();
        Object object = map.get((Object)"IABTCF_gdprApplies");
        if (object != null) {
            JsonUtils.putObject(jSONObject, "gdpr_applies", object);
            JsonUtils.putString(jSONObject, "daisyBit", String.valueOf((Object)map.get((Object)"IABTCF_TCString")));
        }
        return jSONObject;
    }

    public void a(MaxAdapterInitializationParameters maxAdapterInitializationParameters, com.applovin.impl.mediation.b.b.b b2) {
        String string2 = (String)this.a.b((com.applovin.impl.sdk.c.d)c.a, null, this.c);
        Long l2 = (Long)this.a.b((com.applovin.impl.sdk.c.d)c.b, null, this.c);
        if (StringUtils.isValidString(string2) && l2 != null) {
            if (maxAdapterInitializationParameters.getServerParameters().getLong("user_id_expiration_millis", TimeUnit.DAYS.toMillis(30L)) - (System.currentTimeMillis() - l2) > TimeUnit.HOURS.toMillis(1L)) {
                this.i = string2;
                b2.onInitialized(true, null);
                return;
            }
            this.a(b2);
            return;
        }
        this.a(b2);
    }

    public void a(final MaxAdapterResponseParameters maxAdapterResponseParameters, final AppLovinNativeAdLoadListener appLovinNativeAdLoadListener) {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putJSONObject(jSONObject, "app", new JSONObject(this.g));
        JsonUtils.putJSONObject(jSONObject, "consent", this.d());
        JsonUtils.putJSONObject(jSONObject, "user", this.a(maxAdapterResponseParameters));
        JsonUtils.putJSONObject(jSONObject, "source", this.b(maxAdapterResponseParameters));
        JsonUtils.putJSONObject(jSONObject, "view", this.c(maxAdapterResponseParameters));
        JsonUtils.putJsonArray(jSONObject, "placements", this.d(maxAdapterResponseParameters));
        c.a a2 = com.applovin.impl.sdk.network.c.a(this.a);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.f.toString());
        stringBuilder.append("/recommendations.get");
        com.applovin.impl.sdk.network.c<JSONObject> c2 = a2.a(stringBuilder.toString()).b("POST").a(jSONObject).a(new JSONObject()).d(false).f(false).a();
        r r2 = this.a.G();
        x<JSONObject> x2 = new x<JSONObject>(c2, this.a){

            public void a(int n2, String string2, JSONObject jSONObject) {
                if (y.a()) {
                    y y2 = this.h;
                    String string3 = this.g;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Unable to fetch ");
                    stringBuilder.append(maxAdapterResponseParameters.getThirdPartyAdPlacementId());
                    stringBuilder.append(" Taboola ad: server returned ");
                    stringBuilder.append(n2);
                    y2.e(string3, stringBuilder.toString());
                }
                AppLovinNativeAdLoadListener appLovinNativeAdLoadListener2 = appLovinNativeAdLoadListener;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Taboola server returned with code: ");
                stringBuilder.append((Object)jSONObject);
                appLovinNativeAdLoadListener2.onNativeAdLoadFailed(new AppLovinError(n2, stringBuilder.toString()));
            }

            public void a(JSONObject jSONObject, int n2) {
                if (n2 == 200 && jSONObject != null) {
                    JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "user", new JSONObject());
                    a.this.h = JsonUtils.getString(jSONObject2, "session", "");
                    com.applovin.impl.mediation.b.b.c c2 = new com.applovin.impl.mediation.b.b.c(jSONObject, maxAdapterResponseParameters, MaxAdFormat.NATIVE, appLovinNativeAdLoadListener, this.f);
                    this.f.G().a((d)c2);
                    return;
                }
                if (y.a()) {
                    y y2 = this.h;
                    String string2 = this.g;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Unable to fetch ");
                    stringBuilder.append(maxAdapterResponseParameters.getThirdPartyAdPlacementId());
                    stringBuilder.append(" Taboola ad: server returned ");
                    stringBuilder.append(n2);
                    y2.e(string2, stringBuilder.toString());
                }
                AppLovinNativeAdLoadListener appLovinNativeAdLoadListener2 = appLovinNativeAdLoadListener;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Taboola server returned with code: ");
                stringBuilder.append((Object)jSONObject);
                appLovinNativeAdLoadListener2.onNativeAdLoadFailed(new AppLovinError(n2, stringBuilder.toString()));
            }
        };
        r2.a((d)x2);
    }

}


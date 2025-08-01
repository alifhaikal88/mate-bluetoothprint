/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Bundle
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.o
 *  com.applovin.mediation.MaxAdFormat
 *  com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters
 *  com.applovin.sdk.AppLovinAdType
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.List
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.applovin.impl.mediation.b;

import android.os.Bundle;
import com.applovin.impl.mediation.b.a;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

public abstract class d
extends com.applovin.impl.sdk.e.d {
    private static JSONObject i;
    private static JSONObject j;
    private static JSONObject k;
    protected final JSONObject a;
    protected final MaxAdapterResponseParameters b;
    protected final MaxAdFormat c;
    protected final o d;
    protected String e;
    private final AppLovinAdSize l;
    private final AppLovinAdType m;

    public d(String string2, JSONObject jSONObject, MaxAdapterResponseParameters maxAdapterResponseParameters, MaxAdFormat maxAdFormat, o o2) {
        super(string2, o2);
        this.a = jSONObject;
        this.b = maxAdapterResponseParameters;
        this.c = maxAdFormat;
        this.d = o2;
        this.l = d.a(maxAdFormat);
        this.m = d.b(maxAdFormat);
    }

    private static AppLovinAdSize a(MaxAdFormat maxAdFormat) {
        if (maxAdFormat.isFullscreenAd()) {
            return AppLovinAdSize.INTERSTITIAL;
        }
        if (MaxAdFormat.BANNER == maxAdFormat) {
            return AppLovinAdSize.BANNER;
        }
        if (MaxAdFormat.LEADER == maxAdFormat) {
            return AppLovinAdSize.LEADER;
        }
        if (MaxAdFormat.MREC == maxAdFormat) {
            return AppLovinAdSize.MREC;
        }
        if (MaxAdFormat.NATIVE == maxAdFormat) {
            return AppLovinAdSize.NATIVE;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unsupported ad format: ");
        stringBuilder.append((Object)maxAdFormat);
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    private static AppLovinAdType b(MaxAdFormat maxAdFormat) {
        if (!maxAdFormat.isAdViewAd() && MaxAdFormat.INTERSTITIAL != maxAdFormat) {
            if (MaxAdFormat.NATIVE == maxAdFormat) {
                return AppLovinAdType.NATIVE;
            }
            if (MaxAdFormat.REWARDED == maxAdFormat) {
                return AppLovinAdType.INCENTIVIZED;
            }
            if (MaxAdFormat.REWARDED_INTERSTITIAL == maxAdFormat) {
                return AppLovinAdType.AUTO_INCENTIVIZED;
            }
            if (MaxAdFormat.APP_OPEN == maxAdFormat) {
                return AppLovinAdType.APP_OPEN;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unsupported ad format: ");
            stringBuilder.append((Object)maxAdFormat);
            throw new IllegalArgumentException(stringBuilder.toString());
        }
        return AppLovinAdType.REGULAR;
    }

    private JSONObject b() {
        JSONObject jSONObject = i;
        if (jSONObject != null) {
            return jSONObject;
        }
        JSONObject jSONObject2 = new JSONObject();
        JsonUtils.putInt(jSONObject2, "ad_id", 0);
        JsonUtils.putString(jSONObject2, "base_url", "file://");
        JsonUtils.putString(jSONObject2, "graphic_background_color", "#000000");
        JsonUtils.putBoolean(jSONObject2, "lock_current_orientation", true);
        JsonUtils.putBoolean(jSONObject2, "omsdk_enabled", false);
        JsonUtils.putBoolean(jSONObject2, "playback_requires_user_action", true);
        JsonUtils.putString(jSONObject2, "presentation_mode", "activity");
        JsonUtils.putBoolean(jSONObject2, "unhide_adview_on_render", true);
        JsonUtils.putJSONObject(jSONObject2, "web_view_settings", d.h());
        i = jSONObject2;
        return jSONObject2;
    }

    private JSONObject b(a a2) {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putJsonArray(jSONObject, "assets", this.c(a2));
        JsonUtils.putJSONObject(jSONObject, "link", this.d(a2));
        JsonUtils.putJsonArray(jSONObject, "eventtrackers", this.e(a2));
        JsonUtils.putString(jSONObject, "ver", a2.b());
        JSONObject jSONObject2 = new JSONObject();
        JsonUtils.putJSONObject(jSONObject2, "native", jSONObject);
        JSONObject jSONObject3 = new JSONObject();
        JsonUtils.putString(jSONObject3, "version", a2.b());
        JsonUtils.putJSONObject(jSONObject3, "value", jSONObject2);
        return jSONObject3;
    }

    private JSONArray c(a a2) {
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putInt(jSONObject, "id", 1);
        JSONObject jSONObject2 = new JSONObject();
        JsonUtils.putString(jSONObject2, "text", a2.c());
        JsonUtils.putJSONObject(jSONObject, "title", jSONObject2);
        jSONArray.put((Object)jSONObject);
        JSONObject jSONObject3 = new JSONObject();
        JsonUtils.putInt(jSONObject3, "id", 8);
        JSONObject jSONObject4 = new JSONObject();
        JsonUtils.putString(jSONObject4, "value", a2.d());
        JsonUtils.putJSONObject(jSONObject3, "data", jSONObject4);
        jSONArray.put((Object)jSONObject3);
        JSONObject jSONObject5 = new JSONObject();
        JsonUtils.putInt(jSONObject5, "id", 4);
        JSONObject jSONObject6 = new JSONObject();
        JsonUtils.putString(jSONObject6, "value", a2.e());
        JsonUtils.putJSONObject(jSONObject5, "data", jSONObject6);
        jSONArray.put((Object)jSONObject5);
        if (StringUtils.isValidString(a2.f())) {
            JSONObject jSONObject7 = new JSONObject();
            JsonUtils.putInt(jSONObject7, "id", 2);
            JSONObject jSONObject8 = new JSONObject();
            JsonUtils.putString(jSONObject8, "url", a2.f());
            JsonUtils.putInt(jSONObject8, "w", a2.g());
            JsonUtils.putInt(jSONObject8, "h", a2.h());
            JsonUtils.putJSONObject(jSONObject7, "img", jSONObject8);
            jSONArray.put((Object)jSONObject7);
        }
        return jSONArray;
    }

    private JSONObject c() {
        JSONObject jSONObject = j;
        if (jSONObject != null) {
            return jSONObject;
        }
        JSONObject jSONObject2 = new JSONObject();
        JsonUtils.putInt(jSONObject2, "ad_id", 0);
        JsonUtils.putBoolean(jSONObject2, "uerp", true);
        JsonUtils.putString(jSONObject2, "presentation_mode", "activity");
        JsonUtils.putJSONObject(jSONObject2, "web_view_settings", d.h());
        j = jSONObject2;
        return jSONObject2;
    }

    private JSONObject d(a a2) {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putString(jSONObject, "url", a2.i());
        JsonUtils.putJsonArray(jSONObject, "clicktrackers", a2.j());
        return jSONObject;
    }

    private JSONArray e(a a2) {
        JSONArray jSONArray = new JSONArray();
        for (String string2 : a2.l()) {
            JSONObject jSONObject = new JSONObject();
            JsonUtils.putString(jSONObject, "url", string2);
            JsonUtils.putInt(jSONObject, "event", 1);
            JsonUtils.putInt(jSONObject, "method", 1);
            jSONArray.put((Object)jSONObject);
        }
        for (String string3 : a2.k()) {
            JSONObject jSONObject = new JSONObject();
            JsonUtils.putString(jSONObject, "url", string3);
            JsonUtils.putInt(jSONObject, "type", 1);
            JsonUtils.putInt(jSONObject, "method", 2);
            jSONArray.put((Object)jSONObject);
        }
        return jSONArray;
    }

    private static JSONObject h() {
        JSONObject jSONObject = k;
        if (jSONObject != null) {
            return jSONObject;
        }
        JSONObject jSONObject2 = new JSONObject();
        JsonUtils.putBoolean(jSONObject2, "allow_file_access", true);
        k = jSONObject2;
        return jSONObject2;
    }

    protected abstract JSONObject a();

    protected JSONObject a(a a2) {
        JSONObject jSONObject = this.c();
        JsonUtils.putAll(jSONObject, JsonUtils.deserialize(this.b.getServerParameters().getString("ad_object")));
        JsonUtils.putJSONObject(jSONObject, "ortb_response", this.b(a2));
        return jSONObject;
    }

    protected JSONObject a(String string2, JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject jSONObject3 = this.b();
        JsonUtils.putAll(jSONObject3, JsonUtils.deserialize(this.b.getServerParameters().getString("ad_object")));
        JsonUtils.putString(jSONObject3, "html", string2);
        JsonUtils.putJSONObject(jSONObject3, "click_tracking_urls", jSONObject);
        JsonUtils.putJSONObject(jSONObject3, "imp_urls", jSONObject2);
        return jSONObject3;
    }

    protected JSONObject a(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        JsonUtils.putString(jSONObject2, "ad_size", this.l.toString());
        JsonUtils.putString(jSONObject2, "ad_type", this.m.toString());
        JsonUtils.putString(jSONObject2, "dsp_name", this.e);
        JsonUtils.putInt(jSONObject2, "status", 200);
        JSONArray jSONArray = new JSONArray();
        jSONArray.put((Object)jSONObject);
        JsonUtils.putJsonArray(jSONObject2, "ads", jSONArray);
        return jSONObject2;
    }
}


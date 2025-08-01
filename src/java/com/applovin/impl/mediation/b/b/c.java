/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  android.text.TextUtils
 *  com.applovin.impl.mediation.b.a
 *  com.applovin.impl.mediation.b.a$a
 *  com.applovin.impl.mediation.b.d
 *  com.applovin.impl.sdk.AppLovinError
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.e.r$b
 *  com.applovin.impl.sdk.nativeAd.AppLovinNativeAdLoadListener
 *  com.applovin.impl.sdk.o
 *  com.applovin.mediation.MaxAdFormat
 *  com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.List
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.applovin.impl.mediation.b.b;

import android.net.Uri;
import android.text.TextUtils;
import com.applovin.impl.mediation.b.a;
import com.applovin.impl.mediation.b.d;
import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdLoadListener;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.y;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

public class c
extends d {
    private final AppLovinNativeAdLoadListener i;
    private final a.a j = a.a();
    private String k = "";
    private String l = "";
    private String m = "";
    private String n = null;

    public c(JSONObject jSONObject, MaxAdapterResponseParameters maxAdapterResponseParameters, MaxAdFormat maxAdFormat, AppLovinNativeAdLoadListener appLovinNativeAdLoadListener, o o2) {
        super("TaskProcessTaboolaAd", jSONObject, maxAdapterResponseParameters, maxAdFormat, o2);
        this.i = appLovinNativeAdLoadListener;
    }

    private String a(Object object, String string2, String string3) {
        if (!(object instanceof JSONObject)) {
            return null;
        }
        JSONObject jSONObject = (JSONObject)object;
        String string4 = JsonUtils.getString(jSONObject, "onEvent", "");
        String string5 = JsonUtils.getString(jSONObject, "type", "");
        if (StringUtils.isValidString(string2) && !string2.equalsIgnoreCase(string4)) {
            return null;
        }
        if (StringUtils.isValidString(string3) && !string3.equalsIgnoreCase(string5)) {
            return null;
        }
        return JsonUtils.getString(jSONObject, "value", null);
    }

    private List<String> a(JSONArray jSONArray, JSONArray jSONArray2) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
                String string2 = this.a(JsonUtils.getObjectAtIndex(jSONArray, i2, null), null, "script");
                if (TextUtils.isEmpty((CharSequence)string2)) continue;
                arrayList.add((Object)Uri.decode((String)string2));
            }
        }
        if (jSONArray2 != null) {
            for (int i3 = 0; i3 < jSONArray2.length(); ++i3) {
                String string3 = this.a(JsonUtils.getObjectAtIndex(jSONArray2, i3, null), null, "script");
                if (TextUtils.isEmpty((CharSequence)string3)) continue;
                arrayList.add((Object)Uri.decode((String)string3));
            }
        }
        return arrayList;
    }

    private List<String> a(JSONObject jSONObject, JSONArray jSONArray, JSONArray jSONArray2) {
        String string2;
        ArrayList arrayList = new ArrayList();
        String string3 = JsonUtils.getString(jSONObject, "available", null);
        if (StringUtils.isValidString(string3)) {
            if (y.a()) {
                y y2 = this.h;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Processed impression URL: ");
                stringBuilder.append(string3);
                y2.b("TaskProcessTaboolaAd", stringBuilder.toString());
            }
            arrayList.add((Object)string3);
        }
        if (StringUtils.isValidString(string2 = JsonUtils.getString(jSONObject, "visible", null))) {
            if (y.a()) {
                y y3 = this.h;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Processed impression URL: ");
                stringBuilder.append(string2);
                y3.b("TaskProcessTaboolaAd", stringBuilder.toString());
            }
            arrayList.add((Object)string2);
        }
        if (jSONArray != null) {
            for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
                Object object = JsonUtils.getObjectAtIndex(jSONArray, i2, null);
                String string4 = this.a(object, "available", "pixel");
                if (!StringUtils.isValidString(string4)) {
                    string4 = this.a(object, "visible", "pixel");
                }
                if (TextUtils.isEmpty((CharSequence)string4)) continue;
                if (y.a()) {
                    y y4 = this.h;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Processed impression URL: ");
                    stringBuilder.append(string4);
                    y4.b("TaskProcessTaboolaAd", stringBuilder.toString());
                }
                arrayList.add((Object)string4);
            }
        }
        if (jSONArray2 != null) {
            for (int i3 = 0; i3 < jSONArray2.length(); ++i3) {
                String string5 = this.a(JsonUtils.getObjectAtIndex(jSONArray2, i3, null), null, "pixel");
                if (TextUtils.isEmpty((CharSequence)string5)) continue;
                if (y.a()) {
                    y y5 = this.h;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Processed impression URL: ");
                    stringBuilder.append(string5);
                    y5.b("TaskProcessTaboolaAd", stringBuilder.toString());
                }
                arrayList.add((Object)string5);
            }
        }
        return arrayList;
    }

    private JSONArray a(JSONObject jSONObject, JSONArray jSONArray) {
        JSONArray jSONArray2 = new JSONArray();
        String string2 = JsonUtils.getString(jSONObject, "click", null);
        if (StringUtils.isValidString(string2)) {
            if (y.a()) {
                y y2 = this.h;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Processed click tracking URL: ");
                stringBuilder.append(string2);
                y2.b("TaskProcessTaboolaAd", stringBuilder.toString());
            }
            jSONArray2.put((Object)string2);
        }
        if (jSONArray != null) {
            for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
                String string3 = this.a(JsonUtils.getObjectAtIndex(jSONArray, i2, null), "click", "pixel");
                if (TextUtils.isEmpty((CharSequence)string3)) continue;
                if (y.a()) {
                    y y3 = this.h;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Processed click tracking URL: ");
                    stringBuilder.append(string3);
                    y3.b("TaskProcessTaboolaAd", stringBuilder.toString());
                }
                jSONArray2.put((Object)string3);
            }
        }
        return jSONArray2;
    }

    protected JSONObject a() {
        JSONObject jSONObject = this.a(this.j.a());
        JsonUtils.putString(jSONObject, "cache_prefix", "taboola_");
        JsonUtils.putString(jSONObject, "type", "taboola");
        JsonUtils.putString(jSONObject, "privacy_url", this.n);
        return jSONObject;
    }

    public void run() {
        JSONObject jSONObject;
        JSONArray jSONArray = JsonUtils.getJSONArray(this.a, "placements", new JSONArray());
        if (jSONArray.length() == 0) {
            if (y.a()) {
                this.h.d("TaskProcessTaboolaAd", "No ads were returned from the server");
            }
            this.i.onNativeAdLoadFailed(AppLovinError.NO_FILL);
            return;
        }
        JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONArray, 0, new JSONObject());
        JSONArray jSONArray2 = JsonUtils.getJSONArray(jSONObject2, "list", new JSONArray());
        String string2 = JsonUtils.getString(jSONObject2, "name", "");
        if (jSONArray2.length() == 0) {
            if (y.a()) {
                this.h.d("TaskProcessTaboolaAd", "No ads were returned from the server");
            }
            this.i.onNativeAdLoadFailed(AppLovinError.NO_FILL);
            return;
        }
        JSONObject jSONObject3 = JsonUtils.getJSONObject(jSONArray2, 0, new JSONObject());
        this.k = JsonUtils.getString(jSONObject3, "id", "");
        if (y.a()) {
            y y2 = this.h;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Processing Taboola ad (");
            stringBuilder.append(this.k);
            stringBuilder.append(") for placement: ");
            stringBuilder.append(string2);
            stringBuilder.append("...");
            y2.b("TaskProcessTaboolaAd", stringBuilder.toString());
        }
        this.l = JsonUtils.getString(jSONObject3, "type", "");
        this.m = JsonUtils.getString(jSONObject3, "origin", "");
        this.n = JsonUtils.getString(jSONObject3, "discloser", null);
        this.j.a("Taboola_2.0");
        this.j.b(JsonUtils.getString(jSONObject3, "name", ""));
        this.j.c(JsonUtils.getString(jSONObject3, "branding", ""));
        this.j.d(JsonUtils.getString(jSONObject3, "description", ""));
        this.j.f(JsonUtils.getString(jSONObject3, "url", null));
        JSONArray jSONArray3 = JsonUtils.getJSONArray(jSONObject3, "thumbnail", new JSONArray());
        if (jSONArray3.length() > 0 && (jSONObject = jSONArray3.optJSONObject(0)) != null) {
            this.j.e(JsonUtils.getString(jSONObject, "url", null));
            this.j.a(JsonUtils.getInt(jSONObject, "width", 0));
            this.j.b(JsonUtils.getInt(jSONObject, "height", 0));
        }
        JSONArray jSONArray4 = JsonUtils.getJSONArray(jSONObject3, "beacons", null);
        JSONObject jSONObject4 = JsonUtils.getJSONObject(jSONObject2, "events", null);
        JSONArray jSONArray5 = JsonUtils.getJSONArray(JsonUtils.getJSONObject(this.a, "user", null), "beacons", null);
        this.j.a(this.a(jSONObject4, jSONArray4));
        this.j.a(this.a(jSONArray4, jSONArray5));
        this.j.b(this.a(jSONObject4, jSONArray4, jSONArray5));
        JSONObject jSONObject5 = this.a(this.a());
        if (y.a()) {
            y y3 = this.h;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Starting render task for Taboola ad: ");
            stringBuilder.append(string2);
            stringBuilder.append("...");
            y3.b("TaskProcessTaboolaAd", stringBuilder.toString());
        }
        com.applovin.impl.sdk.nativeAd.d d2 = new com.applovin.impl.sdk.nativeAd.d(jSONObject5, this.i, this.d);
        this.d.G().a((com.applovin.impl.sdk.e.d)d2, r.b.a);
    }
}


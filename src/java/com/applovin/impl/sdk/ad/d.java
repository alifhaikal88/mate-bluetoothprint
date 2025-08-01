/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.applovin.mediation.MaxAdFormat
 *  com.applovin.sdk.AppLovinAdType
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.HashMap
 *  java.util.LinkedHashSet
 *  java.util.Locale
 *  java.util.Map
 *  java.util.Set
 *  org.json.JSONObject
 */
package com.applovin.impl.sdk.ad;

import android.text.TextUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

public final class d {
    private static final Map<String, d> a = new HashMap();
    private static final Object b = new Object();
    private JSONObject c;
    private final String d;
    private AppLovinAdSize e;
    private AppLovinAdType f;

    private d(AppLovinAdSize appLovinAdSize, AppLovinAdType appLovinAdType, String string2, boolean bl, boolean bl2) {
        String string3;
        if (TextUtils.isEmpty((CharSequence)string2) && (appLovinAdType == null || appLovinAdSize == null)) {
            throw new IllegalArgumentException("No zone identifier or type or size specified");
        }
        this.e = appLovinAdSize;
        this.f = appLovinAdType;
        if (StringUtils.isValidString(string2)) {
            string3 = string2.trim().toLowerCase(Locale.ENGLISH);
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(appLovinAdSize.getLabel());
            stringBuilder.append("_");
            stringBuilder.append(appLovinAdType.getLabel());
            string3 = stringBuilder.toString().toLowerCase(Locale.ENGLISH);
        }
        if (bl) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string3);
            stringBuilder.append("_bidding");
            string3 = stringBuilder.toString();
        }
        if (bl2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string3);
            stringBuilder.append("_direct_sold");
            string3 = stringBuilder.toString();
        }
        this.d = string3;
    }

    public static d a(AppLovinAdSize appLovinAdSize, AppLovinAdType appLovinAdType) {
        return d.a(appLovinAdSize, appLovinAdType, null);
    }

    public static d a(AppLovinAdSize appLovinAdSize, AppLovinAdType appLovinAdType, String string2) {
        return d.a(appLovinAdSize, appLovinAdType, string2, false, false);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static d a(AppLovinAdSize appLovinAdSize, AppLovinAdType appLovinAdType, String string2, boolean bl, boolean bl2) {
        Object object;
        d d2 = new d(appLovinAdSize, appLovinAdType, string2, bl, bl2);
        Object object2 = object = b;
        synchronized (object2) {
            String string3 = d2.d;
            Map<String, d> map = a;
            if (map.containsKey((Object)string3)) {
                return (d)map.get((Object)string3);
            }
            map.put((Object)string3, (Object)d2);
            return d2;
        }
    }

    public static d a(String string2) {
        return d.a(null, null, string2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.has("ad_size")) {
            Object object;
            if (!jSONObject.has("ad_type")) {
                return;
            }
            Object object2 = object = b;
            synchronized (object2) {
                String string2 = JsonUtils.getString(jSONObject, "zone_id", "");
                d d2 = (d)a.get((Object)string2);
                if (d2 != null) {
                    d2.e = AppLovinAdSize.fromString(JsonUtils.getString(jSONObject, "ad_size", ""));
                    d2.f = AppLovinAdType.fromString((String)JsonUtils.getString(jSONObject, "ad_type", ""));
                }
                return;
            }
        }
    }

    public static d b(String string2) {
        return d.a(AppLovinAdSize.INTERSTITIAL, AppLovinAdType.INCENTIVIZED, string2);
    }

    public static Collection<d> f() {
        LinkedHashSet linkedHashSet = new LinkedHashSet(7);
        Object[] arrobject = new d[]{d.g(), d.h(), d.i(), d.j(), d.k(), d.l(), d.m()};
        Collections.addAll((Collection)linkedHashSet, (Object[])arrobject);
        return Collections.unmodifiableSet((Set)linkedHashSet);
    }

    public static d g() {
        return d.a(AppLovinAdSize.BANNER, AppLovinAdType.REGULAR);
    }

    public static d h() {
        return d.a(AppLovinAdSize.MREC, AppLovinAdType.REGULAR);
    }

    public static d i() {
        return d.a(AppLovinAdSize.LEADER, AppLovinAdType.REGULAR);
    }

    public static d j() {
        return d.a(AppLovinAdSize.INTERSTITIAL, AppLovinAdType.REGULAR);
    }

    public static d k() {
        return d.a(AppLovinAdSize.INTERSTITIAL, AppLovinAdType.APP_OPEN);
    }

    public static d l() {
        return d.a(AppLovinAdSize.INTERSTITIAL, AppLovinAdType.INCENTIVIZED);
    }

    public static d m() {
        return d.a(AppLovinAdSize.NATIVE, AppLovinAdType.NATIVE);
    }

    public String a() {
        return this.d;
    }

    public MaxAdFormat b() {
        AppLovinAdSize appLovinAdSize = this.c();
        if (appLovinAdSize == AppLovinAdSize.BANNER) {
            return MaxAdFormat.BANNER;
        }
        if (appLovinAdSize == AppLovinAdSize.LEADER) {
            return MaxAdFormat.LEADER;
        }
        if (appLovinAdSize == AppLovinAdSize.MREC) {
            return MaxAdFormat.MREC;
        }
        if (appLovinAdSize == AppLovinAdSize.CROSS_PROMO) {
            return MaxAdFormat.CROSS_PROMO;
        }
        if (appLovinAdSize == AppLovinAdSize.INTERSTITIAL) {
            if (this.d() == AppLovinAdType.REGULAR) {
                return MaxAdFormat.INTERSTITIAL;
            }
            if (this.d() == AppLovinAdType.APP_OPEN) {
                return MaxAdFormat.APP_OPEN;
            }
            if (this.d() == AppLovinAdType.INCENTIVIZED) {
                return MaxAdFormat.REWARDED;
            }
            if (this.d() == AppLovinAdType.AUTO_INCENTIVIZED) {
                return MaxAdFormat.REWARDED_INTERSTITIAL;
            }
        } else if (appLovinAdSize == AppLovinAdSize.NATIVE) {
            return MaxAdFormat.NATIVE;
        }
        return null;
    }

    public AppLovinAdSize c() {
        if (this.e == null && JsonUtils.valueExists(this.c, "ad_size")) {
            this.e = AppLovinAdSize.fromString(JsonUtils.getString(this.c, "ad_size", null));
        }
        return this.e;
    }

    public AppLovinAdType d() {
        if (this.f == null && JsonUtils.valueExists(this.c, "ad_type")) {
            this.f = AppLovinAdType.fromString((String)JsonUtils.getString(this.c, "ad_type", null));
        }
        return this.f;
    }

    public boolean e() {
        return d.f().contains((Object)this);
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object != null && this.getClass() == object.getClass()) {
            d d2 = (d)object;
            return this.d.equalsIgnoreCase(d2.d);
        }
        return false;
    }

    public int hashCode() {
        return this.d.hashCode();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AdZone{id=");
        stringBuilder.append(this.d);
        stringBuilder.append(", zoneObject=");
        stringBuilder.append((Object)this.c);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}


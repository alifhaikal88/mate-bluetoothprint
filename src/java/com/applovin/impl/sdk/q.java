/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.SystemClock
 *  android.util.Base64
 *  com.applovin.impl.b.a
 *  com.applovin.impl.sdk.AppLovinTargetingDataImpl
 *  com.applovin.impl.sdk.a.f
 *  com.applovin.impl.sdk.af
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.c.d
 *  com.applovin.impl.sdk.d.f
 *  com.applovin.impl.sdk.d.g
 *  com.applovin.impl.sdk.network.b
 *  com.applovin.impl.sdk.network.b$c
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.CollectionUtils
 *  com.applovin.impl.sdk.utils.r
 *  com.applovin.impl.sdk.utils.r$a
 *  com.applovin.impl.sdk.utils.v
 *  com.applovin.impl.sdk.utils.w
 *  com.applovin.sdk.AppLovinSdk
 *  com.applovin.sdk.AppLovinSdkSettings
 *  com.applovin.sdk.AppLovinSdkUtils
 *  com.applovin.sdk.AppLovinUserSegment
 *  java.lang.Boolean
 *  java.lang.Double
 *  java.lang.Float
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.Runtime
 *  java.lang.String
 *  java.lang.System
 *  java.nio.charset.Charset
 *  java.util.HashMap
 *  java.util.Locale
 *  java.util.Map
 *  java.util.UUID
 *  org.json.JSONObject
 */
package com.applovin.impl.sdk;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.util.Base64;
import com.applovin.impl.b.a;
import com.applovin.impl.sdk.AppLovinTargetingDataImpl;
import com.applovin.impl.sdk.SessionTracker;
import com.applovin.impl.sdk.a.f;
import com.applovin.impl.sdk.af;
import com.applovin.impl.sdk.array.ArrayService;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.c.d;
import com.applovin.impl.sdk.d.g;
import com.applovin.impl.sdk.network.b;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.r;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.d;
import com.applovin.impl.sdk.utils.r;
import com.applovin.impl.sdk.utils.v;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.x;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkSettings;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.AppLovinUserSegment;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;

public class q {
    private final o a;
    private final Context b;
    private final r c;
    private final Map<String, Object> d;
    private final Object e = new Object();
    private final Map<String, Object> f;
    private final Object g = new Object();

    protected q(o o2) {
        this.a = o2;
        this.b = o.au();
        this.c = o2.L();
        this.d = this.j();
        this.f = this.l();
    }

    private void a(Map<String, Object> map) {
        if (((Boolean)this.a.a(b.eD)).booleanValue() && w.d((o)this.a)) {
            af.b((o)this.a);
        }
        if (((Boolean)this.a.a(b.ev)).booleanValue() && !map.containsKey((Object)"af")) {
            CollectionUtils.putLongIfValid((String)"af", (Long)this.c.k(), map);
        }
        if (((Boolean)this.a.a(b.ew)).booleanValue() && !map.containsKey((Object)"font")) {
            CollectionUtils.putFloatIfValid((String)"font", (Float)Float.valueOf((float)this.c.l()), map);
        }
        if (((Boolean)this.a.a(b.eC)).booleanValue() && !map.containsKey((Object)"sua")) {
            CollectionUtils.putStringIfValid((String)"sua", (String)System.getProperty((String)"http.agent"), map);
        }
        if (((Boolean)this.a.a(b.ey)).booleanValue() && !map.containsKey((Object)"network_restricted")) {
            CollectionUtils.putBooleanIfValid((String)"network_restricted", (Boolean)this.c.n(), map);
        }
    }

    private Map<String, String> i() {
        return w.a(this.a(null, true, false));
    }

    private Map<String, Object> j() {
        HashMap hashMap = new HashMap(36);
        CollectionUtils.putStringIfValid((String)"kb", (String)this.c.z(), (Map)hashMap);
        CollectionUtils.putBooleanIfValid((String)"gy", (Boolean)this.c.y(), (Map)hashMap);
        CollectionUtils.putDoubleIfValid((String)"tz_offset", (Double)this.c.x(), (Map)hashMap);
        CollectionUtils.putLongIfValid((String)"tm", (Long)this.c.u().d(), (Map)hashMap);
        CollectionUtils.putLongIfValid((String)"tds", (Long)this.c.A(), (Map)hashMap);
        CollectionUtils.putStringIfValid((String)"country_code", (String)this.c.q().b(), (Map)hashMap);
        CollectionUtils.putStringIfValid((String)"carrier", (String)this.c.q().c(), (Map)hashMap);
        CollectionUtils.putStringIfValid((String)"mcc", (String)this.c.q().d(), (Map)hashMap);
        CollectionUtils.putStringIfValid((String)"mnc", (String)this.c.q().e(), (Map)hashMap);
        CollectionUtils.putIntegerIfValid((String)"adnsd", (Integer)this.c.t().c(), (Map)hashMap);
        CollectionUtils.putIntegerIfValid((String)"dx", (Integer)this.c.t().a(), (Map)hashMap);
        CollectionUtils.putIntegerIfValid((String)"dy", (Integer)this.c.t().b(), (Map)hashMap);
        CollectionUtils.putFloatIfValid((String)"adns", (Float)Float.valueOf((float)this.c.t().f()), (Map)hashMap);
        CollectionUtils.putFloatIfValid((String)"xdpi", (Float)Float.valueOf((float)this.c.t().d()), (Map)hashMap);
        CollectionUtils.putFloatIfValid((String)"ydpi", (Float)Float.valueOf((float)this.c.t().e()), (Map)hashMap);
        CollectionUtils.putDoubleIfValid((String)"screen_size_in", (Double)this.c.t().g(), (Map)hashMap);
        CollectionUtils.putStringIfValid((String)"orientation_lock", (String)this.c.w(), (Map)hashMap);
        CollectionUtils.putIntegerIfValid((String)"api_level", (Integer)Build.VERSION.SDK_INT, (Map)hashMap);
        CollectionUtils.putStringIfValid((String)"brand", (String)Build.MANUFACTURER, (Map)hashMap);
        CollectionUtils.putStringIfValid((String)"brand_name", (String)Build.BRAND, (Map)hashMap);
        CollectionUtils.putStringIfValid((String)"hardware", (String)Build.HARDWARE, (Map)hashMap);
        CollectionUtils.putStringIfValid((String)"locale", (String)Locale.getDefault().toString(), (Map)hashMap);
        CollectionUtils.putStringIfValid((String)"model", (String)Build.MODEL, (Map)hashMap);
        CollectionUtils.putStringIfValid((String)"os", (String)Build.VERSION.RELEASE, (Map)hashMap);
        CollectionUtils.putStringIfValid((String)"revision", (String)Build.DEVICE, (Map)hashMap);
        String string = AppLovinSdkUtils.isFireOS((Context)this.b) ? "fireos" : "android";
        CollectionUtils.putStringIfValid((String)"platform", (String)string, (Map)hashMap);
        CollectionUtils.putBooleanIfValid((String)"sim", (Boolean)AppLovinSdkUtils.isEmulator(), (Map)hashMap);
        CollectionUtils.putBooleanIfValid((String)"aida", (Boolean)com.applovin.impl.sdk.utils.d.a(), (Map)hashMap);
        CollectionUtils.putBooleanIfValid((String)"is_tablet", (Boolean)AppLovinSdkUtils.isTablet((Context)this.b), (Map)hashMap);
        CollectionUtils.putBooleanIfValid((String)"tv", (Boolean)AppLovinSdkUtils.isTv((Context)this.b), (Map)hashMap);
        CollectionUtils.putLongIfValid((String)"bt_ms", (Long)(System.currentTimeMillis() - SystemClock.elapsedRealtime()), (Map)hashMap);
        CollectionUtils.putIntegerIfValid((String)"pc", (Integer)Runtime.getRuntime().availableProcessors(), (Map)hashMap);
        this.a((Map<String, Object>)hashMap);
        return hashMap;
    }

    private Map<String, Object> k() {
        if (!this.a.ay().isLocationCollectionEnabled()) {
            return null;
        }
        if (!((Boolean)this.a.a(b.eU)).booleanValue()) {
            return null;
        }
        HashMap hashMap = new HashMap(4);
        x x2 = this.a.ae();
        boolean bl = x2.b();
        CollectionUtils.putBooleanIfValid((String)"loc_services_enabled", (Boolean)bl, (Map)hashMap);
        if (!bl) {
            return hashMap;
        }
        CollectionUtils.putBooleanIfValid((String)"loc_auth", (Boolean)x2.a(), (Map)hashMap);
        if (!this.a.ae().c()) {
            return hashMap;
        }
        CollectionUtils.putStringIfValid((String)"loc_lat", (String)w.a((double)x2.d(), (int)((Integer)this.a.a(b.eW))), (Map)hashMap);
        CollectionUtils.putStringIfValid((String)"loc_long", (String)w.a((double)x2.e(), (int)((Integer)this.a.a(b.eW))), (Map)hashMap);
        return hashMap;
    }

    private Map<String, Object> l() {
        HashMap hashMap = new HashMap(21);
        CollectionUtils.putStringIfValid((String)"app_name", (String)this.c.B().b(), (Map)hashMap);
        CollectionUtils.putStringIfValid((String)"app_version", (String)this.c.B().c(), (Map)hashMap);
        CollectionUtils.putStringIfValid((String)"package_name", (String)this.c.B().d(), (Map)hashMap);
        CollectionUtils.putStringIfValid((String)"vz", (String)this.c.B().e(), (Map)hashMap);
        CollectionUtils.putStringIfValid((String)"installer_name", (String)this.c.B().f(), (Map)hashMap);
        CollectionUtils.putIntegerIfValid((String)"app_version_code", (Integer)this.c.B().i(), (Map)hashMap);
        CollectionUtils.putIntegerIfValid((String)"target_sdk", (Integer)this.c.B().j(), (Map)hashMap);
        CollectionUtils.putLongIfValid((String)"first_install_v3_ms", (Long)this.c.B().g(), (Map)hashMap);
        CollectionUtils.putLongIfValid((String)"ia", (Long)this.c.B().h(), (Map)hashMap);
        CollectionUtils.putLongIfValid((String)"ia_v2", (Long)this.c.B().a(), (Map)hashMap);
        CollectionUtils.putStringIfValid((String)"tg", (String)v.a((o)this.a), (Map)hashMap);
        CollectionUtils.putStringIfValid((String)"sdk_version", (String)AppLovinSdk.VERSION, (Map)hashMap);
        CollectionUtils.putStringIfValid((String)"omid_sdk_version", (String)this.a.ad().c(), (Map)hashMap);
        CollectionUtils.putStringIfValid((String)"api_did", (String)((String)this.a.a(b.ad)), (Map)hashMap);
        CollectionUtils.putBooleanIfValid((String)"debug", (Boolean)w.a((Context)this.b, (o)this.a), (Map)hashMap);
        CollectionUtils.putBooleanIfValid((String)"j8", (Boolean)o.aw(), (Map)hashMap);
        CollectionUtils.putIntegerIfValid((String)"epv", (Integer)w.g(), (Map)hashMap);
        CollectionUtils.putLongIfValid((String)"alts_ms", (Long)o.av(), (Map)hashMap);
        return hashMap;
    }

    protected String a() {
        String string = Base64.encodeToString((byte[])new JSONObject(this.i()).toString().getBytes(Charset.defaultCharset()), (int)2);
        if (((Boolean)this.a.a(b.fz)).booleanValue()) {
            return com.applovin.impl.sdk.utils.r.a((String)string, (long)w.a((o)this.a), (r.a)r.a.a((int)((Integer)this.a.a(b.fA))), (String)this.a.ax(), (o)this.a);
        }
        return string;
    }

    public Map<String, Object> a(Map<String, String> map, boolean bl, boolean bl2) {
        HashMap hashMap;
        Map<String, Object> map2 = this.a(bl);
        Map<String, Object> map3 = this.e();
        Map<String, Object> map4 = this.d();
        Map<String, Object> map5 = this.k();
        Map map6 = this.a.t().getAllData();
        Map<String, Object> map7 = this.f();
        if (bl2) {
            hashMap = new HashMap(19 + map7.size());
            hashMap.put((Object)"device_info", map2);
            hashMap.put((Object)"app_info", map3);
            if (map4 != null) {
                hashMap.put((Object)"connection_info", map4);
            }
            if (map != null) {
                hashMap.put((Object)"ad_info", map);
            }
            if (map5 != null) {
                hashMap.put((Object)"location_info", map5);
            }
            if (map6 != null) {
                hashMap.put((Object)"targeting_data", (Object)map6);
            }
        } else {
            int n2 = 14 + map2.size() + map3.size();
            int n3 = map != null ? map.size() : 0;
            int n4 = n2 + n3;
            int n5 = 0;
            if (map5 != null) {
                n5 = map5.size();
            }
            hashMap = new HashMap(n4 + n5 + map6.size() + map7.size());
            hashMap.putAll(map2);
            hashMap.putAll(map3);
            if (map4 != null) {
                hashMap.putAll(map4);
            }
            if (map != null) {
                hashMap.putAll(map);
            }
            if (map5 != null) {
                hashMap.putAll(map5);
            }
            if (!map6.isEmpty()) {
                hashMap.putAll(map6);
            }
        }
        hashMap.putAll(map7);
        hashMap.put((Object)"accept", (Object)"custom_size,launch_app,video");
        hashMap.put((Object)"format", (Object)"json");
        CollectionUtils.putStringIfValid((String)"mediation_provider", (String)this.a.u(), (Map)hashMap);
        CollectionUtils.putStringIfValid((String)"mediation_provider_v2", (String)this.a.aC(), (Map)hashMap);
        CollectionUtils.putStringIfValid((String)"plugin_version", (String)((String)this.a.a(b.eo)), (Map)hashMap);
        CollectionUtils.putLongIfValid((String)"tssf_ms", (Long)this.a.p(), (Map)hashMap);
        CollectionUtils.putStringIfValid((String)"rid", (String)UUID.randomUUID().toString(), (Map)hashMap);
        if (!((Boolean)this.a.a(b.fx)).booleanValue()) {
            CollectionUtils.putStringIfValid((String)"sdk_key", (String)this.a.ax(), (Map)hashMap);
        }
        if (((Boolean)this.a.a(b.eX)).booleanValue()) {
            g g2 = this.a.J();
            CollectionUtils.putLongIfValid((String)"li", (Long)g2.b(com.applovin.impl.sdk.d.f.b), (Map)hashMap);
            CollectionUtils.putLongIfValid((String)"si", (Long)g2.b(com.applovin.impl.sdk.d.f.e), (Map)hashMap);
            CollectionUtils.putLongIfValid((String)"mad", (Long)g2.b(com.applovin.impl.sdk.d.f.c), (Map)hashMap);
            CollectionUtils.putLongIfValid((String)"msad", (Long)g2.b(com.applovin.impl.sdk.d.f.f), (Map)hashMap);
            CollectionUtils.putLongIfValid((String)"pf", (Long)g2.b(com.applovin.impl.sdk.d.f.j), (Map)hashMap);
            CollectionUtils.putLongIfValid((String)"mpf", (Long)g2.b(com.applovin.impl.sdk.d.f.q), (Map)hashMap);
            CollectionUtils.putLongIfValid((String)"gpf", (Long)g2.b(com.applovin.impl.sdk.d.f.k), (Map)hashMap);
            CollectionUtils.putLongIfValid((String)"asoac", (Long)g2.b(com.applovin.impl.sdk.d.f.o), (Map)hashMap);
        }
        return hashMap;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public Map<String, Object> a(boolean bl) {
        d.a a2;
        ArrayService arrayService;
        Object object;
        Object object2 = object = this.e;
        // MONITORENTER : object2
        Map map = CollectionUtils.map(this.d);
        // MONITOREXIT : object2
        if (bl) {
            a2 = this.c.b();
            if (a2 != null) {
                this.c.e();
            } else if (w.b()) {
                a2 = new d.a();
                map.put((Object)"inc", (Object)true);
            } else {
                a2 = this.a.L().d();
            }
        } else {
            a2 = this.a.L().d();
        }
        CollectionUtils.putBooleanIfValid((String)"huc", (Boolean)a.b().a(this.b), (Map)map);
        CollectionUtils.putBooleanIfValid((String)"aru", (Boolean)a.a().a(this.b), (Map)map);
        CollectionUtils.putBooleanIfValid((String)"dns", (Boolean)a.c().a(this.b), (Map)map);
        CollectionUtils.putBooleanIfValid((String)"dnt", (Boolean)a2.a(), (Map)map);
        CollectionUtils.putStringIfValid((String)"dnt_code", (String)a2.c().a(), (Map)map);
        CollectionUtils.putStringIfValid((String)"idfa", (String)a2.b(), (Map)map);
        r.b b2 = this.c.a();
        if (b2 != null) {
            CollectionUtils.putStringIfValid((String)"idfv", (String)b2.a(), (Map)map);
            CollectionUtils.putIntegerIfValid((String)"idfv_scope", (Integer)b2.b(), (Map)map);
        }
        Integer n2 = bl ? this.c.c() : this.c.r().b();
        CollectionUtils.putIntegerIfValid((String)"volume", (Integer)n2, (Map)map);
        CollectionUtils.putIntegerIfValid((String)"lpm", (Integer)this.c.p().a(), (Map)map);
        CollectionUtils.putIntegerIfValid((String)"sb", (Integer)this.c.j(), (Map)map);
        CollectionUtils.putIntegerIfValid((String)"mute_switch", (Integer)this.c.r().a(), (Map)map);
        CollectionUtils.putLongIfValid((String)"fs", (Long)this.c.g(), (Map)map);
        CollectionUtils.putStringIfValid((String)"network", (String)this.c.f(), (Map)map);
        CollectionUtils.putBooleanIfValid((String)"ma", (Boolean)this.c.r().d(), (Map)map);
        CollectionUtils.putBooleanIfValid((String)"spo", (Boolean)this.c.r().e(), (Map)map);
        if (((Boolean)this.a.a(b.es)).booleanValue()) {
            CollectionUtils.putLongIfValid((String)"fm", (Long)this.c.u().a(), (Map)map);
            CollectionUtils.putLongIfValid((String)"lmt", (Long)this.c.u().b(), (Map)map);
            CollectionUtils.putBooleanIfValid((String)"lm", (Boolean)this.c.u().c(), (Map)map);
        }
        if (((Boolean)this.a.a(b.et)).booleanValue()) {
            CollectionUtils.putIntegerIfValid((String)"rat", (Integer)this.c.q().a(), (Map)map);
        }
        if (((Boolean)this.a.a(b.eq)).booleanValue()) {
            CollectionUtils.putStringIfValid((String)"so", (String)this.c.r().c(), (Map)map);
        }
        if (((Boolean)this.a.a(b.eu)).booleanValue()) {
            CollectionUtils.putBooleanIfValid((String)"vs", (Boolean)this.c.m(), (Map)map);
        }
        if (((Boolean)this.a.a(b.eE)).booleanValue()) {
            CollectionUtils.putFloatIfValid((String)"da", (Float)this.c.h(), (Map)map);
        }
        if (((Boolean)this.a.a(b.eF)).booleanValue()) {
            CollectionUtils.putFloatIfValid((String)"dm", (Float)this.c.i(), (Map)map);
        }
        if (((Boolean)this.a.a(b.ep)).booleanValue()) {
            CollectionUtils.putIntegerIfValid((String)"act", (Integer)this.c.s().b(), (Map)map);
            CollectionUtils.putIntegerIfValid((String)"acm", (Integer)this.c.s().a(), (Map)map);
            CollectionUtils.putBooleanIfValid((String)"sowpie", (Boolean)this.c.s().c(), (Map)map);
        }
        if (((Boolean)this.a.a(b.eA)).booleanValue()) {
            CollectionUtils.putBooleanIfValid((String)"adr", (Boolean)this.c.o(), (Map)map);
        }
        if (((Boolean)this.a.a(b.ex)).booleanValue()) {
            CollectionUtils.putIntegerIfValid((String)"mtl", (Integer)this.a.U().getLastTrimMemoryLevel(), (Map)map);
        }
        if (((Boolean)this.a.a(b.eD)).booleanValue() && w.d((o)this.a)) {
            af.b((o)this.a);
            CollectionUtils.putStringIfValid((String)"ua", (String)af.a(), (Map)map);
        }
        if (!(arrayService = this.a.af()).isAppHubInstalled()) return map;
        if (arrayService.getIsDirectDownloadEnabled() != null) {
            CollectionUtils.putBooleanIfValid((String)"ah_dd_enabled", (Boolean)arrayService.getIsDirectDownloadEnabled(), (Map)map);
        }
        CollectionUtils.putLongIfValid((String)"ah_sdk_version_code", (Long)arrayService.getAppHubVersionCode(), (Map)map);
        CollectionUtils.putStringIfValid((String)"ah_random_user_token", (String)StringUtils.emptyIfNull(arrayService.getRandomUserToken()), (Map)map);
        CollectionUtils.putStringIfValid((String)"ah_sdk_package_name", (String)StringUtils.emptyIfNull(arrayService.getAppHubPackageName()), (Map)map);
        return map;
    }

    public Map<String, Object> b() {
        return this.a(false);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void c() {
        Object object;
        Object object2 = object = this.e;
        synchronized (object2) {
            this.a(this.d);
            return;
        }
    }

    public Map<String, Object> d() {
        b.c c2 = this.a.I().a();
        if (c2 == null) {
            return null;
        }
        HashMap hashMap = new HashMap(4);
        hashMap.put((Object)"lrm_ts_ms", (Object)String.valueOf((long)c2.a()));
        hashMap.put((Object)"lrm_url", (Object)c2.b());
        hashMap.put((Object)"lrm_ct_ms", (Object)String.valueOf((long)c2.d()));
        hashMap.put((Object)"lrm_rs", (Object)String.valueOf((long)c2.c()));
        return hashMap;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Map<String, Object> e() {
        Object object;
        Map map;
        Object object2 = object = this.g;
        synchronized (object2) {
            map = CollectionUtils.map(this.f);
        }
        CollectionUtils.putBooleanIfValid((String)"first_install", (Boolean)this.a.aB(), (Map)map);
        CollectionUtils.putBooleanIfValid((String)"first_install_v2", (Boolean)(true ^ this.a.C()), (Map)map);
        CollectionUtils.putBooleanIfValid((String)"test_ads", (Boolean)this.c.D(), (Map)map);
        CollectionUtils.putBooleanIfValid((String)"muted", (Boolean)this.a.ay().isMuted(), (Map)map);
        CollectionUtils.putStringIfValid((String)"user_segment_name", (String)this.a.az().getName(), (Map)map);
        CollectionUtils.putStringIfValid((String)"IABTCF_TCString", (String)this.c.C().a(), (Map)map);
        Object object3 = this.c.C().b();
        if (object3 != null) {
            map.put((Object)"IABTCF_gdprApplies", object3);
        }
        CollectionUtils.putStringIfValid((String)"IABTCF_AddtlConsent", (String)this.c.C().c(), (Map)map);
        if (((Boolean)this.a.a(b.ee)).booleanValue()) {
            CollectionUtils.putStringIfValid((String)"cuid", (String)this.a.q(), (Map)map);
        }
        if (((Boolean)this.a.a(b.eh)).booleanValue()) {
            CollectionUtils.putStringIfValid((String)"compass_random_token", (String)this.a.r(), (Map)map);
        }
        if (((Boolean)this.a.a(b.ej)).booleanValue()) {
            CollectionUtils.putStringIfValid((String)"applovin_random_token", (String)this.a.s(), (Map)map);
        }
        return map;
    }

    public Map<String, Object> f() {
        HashMap hashMap = new HashMap(5);
        CollectionUtils.putStringIfValid((String)"sc", (String)((String)this.a.a(b.aj)), (Map)hashMap);
        CollectionUtils.putStringIfValid((String)"sc2", (String)((String)this.a.a(b.ak)), (Map)hashMap);
        CollectionUtils.putStringIfValid((String)"sc3", (String)((String)this.a.a(b.al)), (Map)hashMap);
        CollectionUtils.putStringIfValid((String)"server_installed_at", (String)((String)this.a.a(b.am)), (Map)hashMap);
        CollectionUtils.putStringIfValid((String)"persisted_data", (String)((String)this.a.a(d.N)), (Map)hashMap);
        return hashMap;
    }

    public Map<String, Object> g() {
        return this.d;
    }

    public Map<String, Object> h() {
        return this.f;
    }
}


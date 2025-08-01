/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Bundle
 *  android.os.SystemClock
 *  android.view.View
 *  com.applovin.impl.sdk.c.a
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.o
 *  com.applovin.mediation.MaxAd
 *  com.applovin.mediation.MaxAdFormat
 *  com.applovin.mediation.MaxAdWaterfallInfo
 *  com.applovin.mediation.hybridAds.c
 *  com.applovin.mediation.nativeAds.MaxNativeAd
 *  com.applovin.sdk.AppLovinSdkUtils
 *  com.applovin.sdk.AppLovinSdkUtils$Size
 *  java.lang.Boolean
 *  java.lang.IllegalArgumentException
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Map
 *  java.util.Objects
 *  java.util.concurrent.atomic.AtomicBoolean
 *  org.json.JSONObject
 */
package com.applovin.impl.mediation.a;

import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import com.applovin.impl.mediation.a.b;
import com.applovin.impl.mediation.a.c;
import com.applovin.impl.mediation.a.d;
import com.applovin.impl.mediation.a.f;
import com.applovin.impl.mediation.g;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.BundleUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.y;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdWaterfallInfo;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

public abstract class a
extends f
implements MaxAd {
    protected g a;
    private final int c;
    private final AtomicBoolean d = new AtomicBoolean();
    private final AtomicBoolean e = new AtomicBoolean();
    private final String f;
    private MaxAdWaterfallInfo g;
    private long h;
    private String i;
    private String j;
    private com.applovin.mediation.hybridAds.c k;

    protected a(int n2, Map<String, Object> map, JSONObject jSONObject, JSONObject jSONObject2, g g2, o o2) {
        super(map, jSONObject, jSONObject2, o2);
        this.c = n2;
        this.a = g2;
        String string2 = g2 != null ? g2.i() : null;
        this.f = string2;
    }

    private long I() {
        return this.b("load_started_time_ms", 0L);
    }

    public static a a(int n2, Map<String, Object> map, JSONObject jSONObject, JSONObject jSONObject2, o o2) {
        String string2 = JsonUtils.getString(jSONObject2, "ad_format", null);
        MaxAdFormat maxAdFormat = MaxAdFormat.formatFromString((String)string2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Invalid ad format for string: ");
        stringBuilder.append(string2);
        Objects.requireNonNull((Object)maxAdFormat, (String)stringBuilder.toString());
        if (maxAdFormat.isAdViewAd()) {
            b b2 = new b(n2, map, jSONObject, jSONObject2, o2);
            return b2;
        }
        if (maxAdFormat == MaxAdFormat.NATIVE) {
            d d2 = new d(n2, map, jSONObject, jSONObject2, o2);
            return d2;
        }
        if (maxAdFormat.isFullscreenAd()) {
            c c2 = new c(n2, map, jSONObject, jSONObject2, o2);
            return c2;
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("Unsupported ad format: ");
        stringBuilder2.append(string2);
        throw new IllegalArgumentException(stringBuilder2.toString());
    }

    public long A() {
        if (this.I() > 0L) {
            return this.C() - this.I();
        }
        return -1L;
    }

    public void B() {
        this.c("load_started_time_ms", SystemClock.elapsedRealtime());
    }

    public long C() {
        return this.b("load_completed_time_ms", 0L);
    }

    public void D() {
        this.c("load_completed_time_ms", SystemClock.elapsedRealtime());
    }

    public AtomicBoolean E() {
        return this.d;
    }

    public AtomicBoolean F() {
        return this.e;
    }

    public void G() {
        this.a = null;
        this.g = null;
    }

    public int H() {
        return this.c;
    }

    public abstract a a(g var1);

    public String a() {
        return this.b("bcode", "");
    }

    public void a(long l2) {
        this.h = l2;
    }

    public void a(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        if (bundle.containsKey("ad_values")) {
            this.a(BundleUtils.toJSONObject(bundle.getBundle("ad_values")));
        }
        if (bundle.containsKey("creative_id") && !this.c("creative_id")) {
            this.c("creative_id", BundleUtils.getString("creative_id", bundle));
        }
        if (bundle.containsKey("ad_width") && !this.c("ad_width") && bundle.containsKey("ad_height") && !this.c("ad_height")) {
            int n2 = BundleUtils.getInt("ad_width", bundle);
            int n3 = BundleUtils.getInt("ad_height", bundle);
            this.c("ad_width", n2);
            this.c("ad_height", n3);
        }
        if (bundle.containsKey("publisher_extra_info")) {
            this.b(BundleUtils.toJSONObject(bundle.getBundle("publisher_extra_info")));
        }
    }

    public void a(MaxAdWaterfallInfo maxAdWaterfallInfo) {
        this.g = maxAdWaterfallInfo;
    }

    public void a(String string2) {
        this.i = string2;
    }

    public void a(JSONObject jSONObject) {
        if (jSONObject != null) {
            if (jSONObject.length() == 0) {
                return;
            }
            JSONObject jSONObject2 = this.f();
            JsonUtils.putAll(jSONObject2, jSONObject);
            this.a("ad_values", (Object)jSONObject2);
        }
    }

    public long b() {
        return this.b("bwt_ms", (Long)this.b.a(com.applovin.impl.sdk.c.a.X));
    }

    public void b(String string2) {
        this.j = string2;
    }

    public void b(JSONObject jSONObject) {
        if (jSONObject != null) {
            if (jSONObject.length() == 0) {
                return;
            }
            JSONObject jSONObject2 = this.g();
            JsonUtils.putAll(jSONObject2, jSONObject);
            this.a("publisher_extra_info", (Object)jSONObject2);
        }
    }

    public long c() {
        return this.b("twt_ms", (Long)this.b.a(com.applovin.impl.sdk.c.a.Y));
    }

    public String d() {
        return this.i;
    }

    public double e() {
        return this.b("price", -1.0f);
    }

    public JSONObject f() {
        return this.a("ad_values", new JSONObject());
    }

    public JSONObject g() {
        return this.a("publisher_extra_info", new JSONObject());
    }

    public String getAdReviewCreativeId() {
        return this.j;
    }

    public String getAdValue(String string2) {
        return this.getAdValue(string2, null);
    }

    public String getAdValue(String string2, String string3) {
        JSONObject jSONObject = this.f();
        if (jSONObject.has(string2)) {
            return JsonUtils.getString(jSONObject, string2, string3);
        }
        Bundle bundle = this.al();
        if (bundle.containsKey(string2)) {
            return bundle.getString(string2);
        }
        JSONObject jSONObject2 = this.g();
        if (jSONObject2.has(string2)) {
            return JsonUtils.getString(jSONObject2, string2, string3);
        }
        return this.b(string2, string3);
    }

    public String getCreativeId() {
        return this.b("creative_id", (String)null);
    }

    public String getDspId() {
        return this.b("dsp_id", (String)null);
    }

    public String getDspName() {
        return this.b("dsp_name", (String)null);
    }

    public MaxAdFormat getFormat() {
        return MaxAdFormat.formatFromString((String)this.b("ad_format", this.a("ad_format", (String)null)));
    }

    public MaxNativeAd getNativeAd() {
        g g2 = this.a;
        if (g2 != null) {
            return g2.b();
        }
        return null;
    }

    public String getNetworkName() {
        return this.b("network_name", "");
    }

    public String getNetworkPlacement() {
        return StringUtils.emptyIfNull(this.x());
    }

    public long getRequestLatencyMillis() {
        return this.h;
    }

    public double getRevenue() {
        if (((Boolean)this.b.a(com.applovin.impl.sdk.c.a.U)).booleanValue() && this.getFormat().isFullscreenAd() && !this.E().get()) {
            this.b.F();
            if (y.a()) {
                this.b.F().e("MediatedAd", "Attempting to retrieve revenue when not available yet");
            }
            return 0.0;
        }
        return JsonUtils.getDouble(this.a("revenue_parameters", (JSONObject)null), "revenue", -1.0);
    }

    public String getRevenuePrecision() {
        return JsonUtils.getString(this.a("revenue_parameters", (JSONObject)null), "precision", "");
    }

    public AppLovinSdkUtils.Size getSize() {
        int n2 = this.b("ad_width", -3);
        int n3 = this.b("ad_height", -3);
        if (n2 != -3 && n3 != -3) {
            return new AppLovinSdkUtils.Size(n2, n3);
        }
        return this.getFormat().getSize();
    }

    public MaxAdWaterfallInfo getWaterfall() {
        return this.g;
    }

    public JSONObject h() {
        return this.a("revenue_parameters", new JSONObject());
    }

    public String i() {
        return JsonUtils.getString(this.h(), "revenue_event", "");
    }

    public String j() {
        return this.a("event_id", "");
    }

    public String k() {
        return this.b("adomain", (String)null);
    }

    public boolean l() {
        g g2 = this.a;
        boolean bl = false;
        if (g2 != null) {
            boolean bl2 = g2.f();
            bl = false;
            if (bl2) {
                boolean bl3 = this.a.g();
                bl = false;
                if (bl3) {
                    bl = true;
                }
            }
        }
        return bl;
    }

    public g m() {
        return this.a;
    }

    public String n() {
        return this.f;
    }

    public Bundle o() {
        JSONObject jSONObject;
        if (this.c("credentials")) {
            jSONObject = this.a("credentials", new JSONObject());
        } else {
            jSONObject = this.a("server_parameters", new JSONObject());
            JsonUtils.putString(jSONObject, "placement_id", this.x());
        }
        return JsonUtils.toBundle(jSONObject);
    }

    public String p() {
        return this.b("bid_response", (String)null);
    }

    public boolean q() {
        return StringUtils.isValidString(this.p());
    }

    public long r() {
        return this.b("bid_expiration_ms", BundleUtils.getLong("bid_expiration_ms", -1L, this.al()));
    }

    public boolean s() {
        return this.b("is_js_tag_ad", false);
    }

    public MaxAdFormat t() {
        String string2 = this.b("haf", (String)null);
        boolean bl = StringUtils.isValidString(string2);
        MaxAdFormat maxAdFormat = null;
        if (bl) {
            maxAdFormat = MaxAdFormat.formatFromString((String)string2);
        }
        return maxAdFormat;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MediatedAd{thirdPartyAdPlacementId=");
        stringBuilder.append(this.x());
        stringBuilder.append(", adUnitId=");
        stringBuilder.append(this.getAdUnitId());
        stringBuilder.append(", format=");
        stringBuilder.append(this.getFormat().getLabel());
        stringBuilder.append(", networkName='");
        stringBuilder.append(this.getNetworkName());
        stringBuilder.append("'}");
        return stringBuilder.toString();
    }

    public boolean u() {
        return this.t() != null;
    }

    public com.applovin.mediation.hybridAds.c v() {
        com.applovin.mediation.hybridAds.c c2;
        com.applovin.mediation.hybridAds.c c3 = this.k;
        if (c3 != null) {
            return c3;
        }
        this.k = c2 = new com.applovin.mediation.hybridAds.c(this.a("hybrid_ad_config", (JSONObject)null));
        return c2;
    }

    public View w() {
        g g2;
        if (this.l() && (g2 = this.a) != null) {
            return g2.a();
        }
        return null;
    }

    public String x() {
        return this.b("third_party_ad_placement_id", (String)null);
    }

    public String y() {
        return this.a("waterfall_name", "");
    }

    public String z() {
        return this.a("waterfall_test_name", "");
    }
}


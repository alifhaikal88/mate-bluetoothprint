/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Point
 *  android.graphics.PointF
 *  android.net.Uri
 *  android.os.Bundle
 *  com.applovin.impl.adview.j
 *  com.applovin.impl.adview.j$a
 *  com.applovin.impl.sdk.ad.b
 *  com.applovin.impl.sdk.b.c
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.CollectionUtils
 *  com.applovin.impl.sdk.utils.w
 *  com.applovin.sdk.AppLovinAdType
 *  com.applovin.sdk.AppLovinSdkUtils
 *  com.iab.omid.library.applovin.adsession.VerificationScriptResource
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Enum
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Collections
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Locale
 *  java.util.Map
 *  java.util.concurrent.TimeUnit
 *  java.util.concurrent.atomic.AtomicBoolean
 *  java.util.concurrent.atomic.AtomicReference
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.applovin.impl.sdk.ad;

import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.net.Uri;
import android.os.Bundle;
import com.applovin.impl.adview.j;
import com.applovin.impl.adview.u;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.af;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.h;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import com.applovin.sdk.AppLovinSdkSettings;
import com.applovin.sdk.AppLovinSdkUtils;
import com.iab.omid.library.applovin.adsession.VerificationScriptResource;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

public abstract class e
extends AppLovinAdImpl {
    private final List<Uri> a = CollectionUtils.synchronizedList();
    private final AtomicBoolean b = new AtomicBoolean();
    private final AtomicBoolean c = new AtomicBoolean();
    private final AtomicReference<com.applovin.impl.sdk.b.c> d = new AtomicReference();
    private List<com.applovin.impl.sdk.d.a> e;
    private List<com.applovin.impl.sdk.d.a> f;
    private List<com.applovin.impl.sdk.d.a> g;
    private List<com.applovin.impl.sdk.d.a> h;
    private c i;

    public e(JSONObject jSONObject, JSONObject jSONObject2, com.applovin.impl.sdk.ad.b b2, o o2) {
        super(jSONObject, jSONObject2, b2, o2);
    }

    private j.a b(boolean bl) {
        if (bl) {
            return j.a.b;
        }
        return j.a.a;
    }

    private String b(PointF pointF, boolean bl, boolean bl2) {
        String string2 = this.getStringFromAdObject("click_tracking_url", null);
        Map<String, String> map = this.c(pointF, bl, bl2);
        String string3 = null;
        if (string2 != null) {
            string3 = StringUtils.replace(string2, map);
        }
        return string3;
    }

    private List<Integer> b() {
        return this.getIntegerListFromAdObject("multi_close_style", null);
    }

    private String c() {
        String string2 = this.getStringFromAdObject("video_end_url", null);
        String string3 = null;
        if (string2 != null) {
            string3 = string2.replace((CharSequence)"{CLCODE}", (CharSequence)this.getClCode());
        }
        return string3;
    }

    private Map<String, String> c(PointF pointF, boolean bl, boolean bl2) {
        Point point = h.a(o.au());
        HashMap hashMap = new HashMap(7);
        hashMap.put((Object)"{CLCODE}", (Object)this.getClCode());
        hashMap.put((Object)"{CLICK_X}", (Object)String.valueOf((float)pointF.x));
        hashMap.put((Object)"{CLICK_Y}", (Object)String.valueOf((float)pointF.y));
        hashMap.put((Object)"{SCREEN_WIDTH}", (Object)String.valueOf((int)point.x));
        hashMap.put((Object)"{SCREEN_HEIGHT}", (Object)String.valueOf((int)point.y));
        hashMap.put((Object)"{IS_VIDEO_CLICK}", (Object)String.valueOf((boolean)bl));
        hashMap.put((Object)"{IS_INSTALL}", (Object)String.valueOf((boolean)bl2));
        return hashMap;
    }

    public boolean A() {
        return this.getBooleanFromAdObject("html_resources_cached", false);
    }

    public List<Uri> B() {
        return this.a;
    }

    public String C() {
        JSONObject jSONObject = this.getJsonObjectFromAdObject("video_button_properties", null);
        if (jSONObject != null) {
            return JsonUtils.getString(jSONObject, "video_button_html", "");
        }
        return "";
    }

    public u D() {
        return new u(this.getJsonObjectFromAdObject("video_button_properties", null), this.sdk);
    }

    public boolean E() {
        return this.getBooleanFromAdObject("video_clickable", false);
    }

    public boolean F() {
        return this.getBooleanFromAdObject("lock_current_orientation", false);
    }

    public boolean G() {
        return this.getBooleanFromAdObject("bvde", (Boolean)this.sdk.a(com.applovin.impl.sdk.c.b.gv));
    }

    public int H() {
        return this.getIntFromAdObject("countdown_length", 0);
    }

    public int I() {
        return this.getColorFromAdObject("countdown_color", -922746881);
    }

    public a J() {
        String string2 = this.getStringFromAdObject("poststitial_dismiss_type", null);
        if (StringUtils.isValidString(string2)) {
            if ("dismiss".equalsIgnoreCase(string2)) {
                return a.b;
            }
            if ("no_dismiss".equalsIgnoreCase(string2)) {
                return a.c;
            }
        }
        return a.a;
    }

    public List<String> K() {
        String string2 = this.getStringFromAdObject("required_html_resources", null);
        if (string2 != null) {
            return CollectionUtils.explode((String)string2);
        }
        return Collections.emptyList();
    }

    public List<String> L() {
        String string2 = this.getStringFromAdObject("resource_cache_prefix", null);
        if (string2 != null) {
            return CollectionUtils.explode((String)string2);
        }
        return this.sdk.b(com.applovin.impl.sdk.c.b.bE);
    }

    public boolean M() {
        return this.getBooleanFromAdObject("sruifwvc", false);
    }

    public boolean N() {
        return this.getBooleanFromAdObject("require_interaction_for_click", false);
    }

    public String O() {
        return this.getStringFromAdObject("cache_prefix", null);
    }

    public boolean P() {
        return this.getBooleanFromAdObject("sscomt", false);
    }

    public String Q() {
        return this.getStringFromFullResponse("event_id", null);
    }

    public boolean R() {
        return this.getBooleanFromAdObject("progress_bar_enabled", false);
    }

    public int S() {
        return this.getColorFromAdObject("progress_bar_color", -922746881);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public int T() {
        Object object;
        Object object2 = object = this.adObjectLock;
        synchronized (object2) {
            return w.a((JSONObject)this.adObject);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public int U() {
        Object object;
        Object object2 = object = this.adObjectLock;
        synchronized (object2) {
            int n2 = JsonUtils.getInt(this.adObject, "graphic_completion_percent", -1);
            if (n2 >= 0 && n2 <= 100) {
                return n2;
            }
            return 90;
        }
    }

    public int V() {
        return this.getColorFromAdObject("postitial_progress_bar_color", -922746881);
    }

    public long W() {
        return this.getLongFromAdObject("postitial_progress_bar_total_ms", -1L);
    }

    public int X() {
        return this.getIntFromAdObject("poststitial_shown_forward_delay_millis", -1);
    }

    public int Y() {
        return this.getIntFromAdObject("poststitial_dismiss_forward_delay_millis", -1);
    }

    public boolean Z() {
        return this.getBooleanFromAdObject("should_apply_mute_setting_to_poststitial", false);
    }

    protected j.a a(int n2) {
        if (n2 == 1) {
            return j.a.b;
        }
        if (n2 == 2) {
            return j.a.c;
        }
        if (n2 == 3) {
            return j.a.d;
        }
        return j.a.a;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public List<com.applovin.impl.sdk.d.a> a(PointF pointF, boolean bl) {
        List<com.applovin.impl.sdk.d.a> list;
        Object object;
        Object object2 = object = this.adObjectLock;
        synchronized (object2) {
            list = w.a((String)"video_click_tracking_urls", (JSONObject)this.adObject, this.c(pointF, true, bl), null, this.az(), (boolean)this.z(), (o)this.sdk);
        }
        if (!list.isEmpty()) return list;
        return this.a(pointF, true, bl);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public List<com.applovin.impl.sdk.d.a> a(PointF pointF, boolean bl, boolean bl2) {
        Object object;
        Object object2 = object = this.adObjectLock;
        synchronized (object2) {
            return w.a((String)"click_tracking_urls", (JSONObject)this.adObject, this.c(pointF, bl, bl2), (String)this.b(pointF, bl, bl2), this.az(), (boolean)this.z(), (o)this.sdk);
        }
    }

    public abstract void a();

    public void a(com.applovin.impl.sdk.b.c c2) {
        this.d.set((Object)c2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public void a(boolean bl) {
        try {
            Object object;
            Object object2 = object = this.adObjectLock;
            // MONITORENTER : object2
        }
        catch (Throwable throwable) {
            return;
        }
        this.adObject.put("html_resources_cached", bl);
        // MONITOREXIT : object2
    }

    public boolean aA() {
        return this.getBooleanFromAdObject("playback_requires_user_action", true);
    }

    public String aB() {
        String string2 = this.getStringFromAdObject("base_url", "/");
        if ("null".equalsIgnoreCase(string2)) {
            string2 = null;
        }
        return string2;
    }

    public boolean aC() {
        return this.getBooleanFromAdObject("web_contents_debugging_enabled", "com.applovin.apps.test.playables".equals((Object)o.au().getPackageName()));
    }

    public com.applovin.impl.adview.y aD() {
        JSONObject jSONObject = this.getJsonObjectFromAdObject("web_view_settings", null);
        com.applovin.impl.adview.y y2 = null;
        if (jSONObject != null) {
            y2 = new com.applovin.impl.adview.y(jSONObject);
        }
        return y2;
    }

    public int aE() {
        int n2 = w.a((AppLovinAdSize)this.getSize()) ? 1 : ((Boolean)this.sdk.a(com.applovin.impl.sdk.c.b.gn) != false ? 0 : -1);
        return this.getIntFromAdObject("whalt", n2);
    }

    public List<String> aF() {
        return CollectionUtils.explode((String)this.getStringFromAdObject("wls", ""));
    }

    public List<String> aG() {
        return CollectionUtils.explode((String)this.getStringFromAdObject("wlh", null));
    }

    public Uri aH() {
        String string2 = this.getStringFromAdObject("play_image", null);
        if (StringUtils.isValidString(string2)) {
            return Uri.parse((String)string2);
        }
        return null;
    }

    public Uri aI() {
        String string2 = this.getStringFromAdObject("pause_image", null);
        if (StringUtils.isValidString(string2)) {
            return Uri.parse((String)string2);
        }
        return null;
    }

    public Uri aJ() {
        String string2 = this.getStringFromAdObject("mute_image", null);
        if (StringUtils.isValidString(string2)) {
            return Uri.parse((String)string2);
        }
        return null;
    }

    public Uri aK() {
        String string2 = this.getStringFromAdObject("unmute_image", "");
        if (StringUtils.isValidString(string2)) {
            return Uri.parse((String)string2);
        }
        return null;
    }

    public boolean aL() {
        return this.c.get();
    }

    public void aM() {
        this.c.set(true);
    }

    public com.applovin.impl.sdk.b.c aN() {
        return (com.applovin.impl.sdk.b.c)this.d.getAndSet(null);
    }

    public boolean aO() {
        String string2 = (String)this.sdk.ay().getExtraParameters().get((Object)"should_use_exoplayer_if_available");
        if (StringUtils.isValidString(string2)) {
            return Boolean.parseBoolean((String)string2);
        }
        return this.getBooleanFromAdObject("suep", false);
    }

    public boolean aP() {
        return this.getBooleanFromAdObject("rwvbv", false);
    }

    public boolean aQ() {
        return this.getBooleanFromAdObject("upiosp", false);
    }

    public boolean aR() {
        return this.getBooleanFromAdObject("web_video", false);
    }

    public d aS() {
        String string2 = this.getStringFromAdObject("video_gravity", null);
        if ("top".equals((Object)string2)) {
            return d.b;
        }
        if ("bottom".equals((Object)string2)) {
            return d.c;
        }
        if ("left".equals((Object)string2)) {
            return d.d;
        }
        if ("right".equals((Object)string2)) {
            return d.e;
        }
        return d.a;
    }

    public boolean aa() {
        return this.getBooleanFromAdObject("should_forward_close_button_tapped_to_poststitial", false);
    }

    public boolean ab() {
        return this.getBooleanFromAdObject("forward_lifecycle_events_to_webview", false);
    }

    public c ac() {
        if (this.i == null) {
            this.i = new c();
        }
        return this.i;
    }

    public int ad() {
        return this.getIntFromAdObject("close_button_size", (Integer)this.sdk.a(com.applovin.impl.sdk.c.b.cB));
    }

    public int ae() {
        return this.getIntFromAdObject("close_button_top_margin", (Integer)this.sdk.a(com.applovin.impl.sdk.c.b.cC));
    }

    public int af() {
        return this.getIntFromAdObject("close_button_horizontal_margin", (Integer)this.sdk.a(com.applovin.impl.sdk.c.b.cA));
    }

    public boolean ag() {
        return this.getBooleanFromAdObject("lhs_close_button", (Boolean)this.sdk.a(com.applovin.impl.sdk.c.b.cz));
    }

    public boolean ah() {
        return this.getBooleanFromAdObject("lhs_skip_button", (Boolean)this.sdk.a(com.applovin.impl.sdk.c.b.cM));
    }

    public long ai() {
        long l2 = this.getLongFromAdObject("report_reward_duration", -1L);
        if (l2 >= 0L) {
            return TimeUnit.SECONDS.toMillis(l2);
        }
        return -1L;
    }

    public int aj() {
        return this.getIntFromAdObject("report_reward_percent", -1);
    }

    public boolean ak() {
        return this.getBooleanFromAdObject("report_reward_percent_include_close_delay", true);
    }

    public AtomicBoolean al() {
        return this.b;
    }

    public boolean am() {
        return this.getBooleanFromAdObject("show_nia", false);
    }

    public String an() {
        return this.getStringFromAdObject("nia_title", "");
    }

    public String ao() {
        return this.getStringFromAdObject("nia_message", "");
    }

    public String ap() {
        return this.getStringFromAdObject("nia_button_title", "");
    }

    public boolean aq() {
        return this.getBooleanFromAdObject("avoms", false);
    }

    public boolean ar() {
        boolean bl = AppLovinAdType.AUTO_INCENTIVIZED == this.getType();
        return this.getBooleanFromAdObject("show_rewarded_interstitial_overlay_alert", bl);
    }

    public String as() {
        return this.getStringFromAdObject("text_rewarded_inter_alert_title", "Watch a video to earn a reward!");
    }

    public String at() {
        return this.getStringFromAdObject("text_rewarded_inter_alert_body", "");
    }

    public String au() {
        return this.getStringFromAdObject("text_rewarded_inter_alert_ok_action", "OK!");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public List<com.applovin.impl.sdk.d.a> av() {
        Object object;
        List<com.applovin.impl.sdk.d.a> list = this.e;
        if (list != null) {
            return list;
        }
        Object object2 = object = this.adObjectLock;
        synchronized (object2) {
            List list2;
            this.e = list2 = w.a((String)"video_end_urls", (JSONObject)this.adObject, (String)this.getClCode(), (String)this.c(), (o)this.sdk);
            return list2;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public List<com.applovin.impl.sdk.d.a> aw() {
        Object object;
        List<com.applovin.impl.sdk.d.a> list = this.f;
        if (list != null) {
            return list;
        }
        Object object2 = object = this.adObjectLock;
        synchronized (object2) {
            List list2;
            this.f = list2 = w.a((String)"ad_closed_urls", (JSONObject)this.adObject, (String)this.getClCode(), null, (o)this.sdk);
            return list2;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public List<com.applovin.impl.sdk.d.a> ax() {
        Object object;
        List<com.applovin.impl.sdk.d.a> list = this.g;
        if (list != null) {
            return list;
        }
        Object object2 = object = this.adObjectLock;
        synchronized (object2) {
            List list2;
            this.g = list2 = w.a((String)"app_killed_urls", (JSONObject)this.adObject, (String)this.getClCode(), null, (o)this.sdk);
            return list2;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public List<com.applovin.impl.sdk.d.a> ay() {
        Object object;
        List<com.applovin.impl.sdk.d.a> list = this.h;
        if (list != null) {
            return list;
        }
        Object object2 = object = this.adObjectLock;
        synchronized (object2) {
            List list2;
            this.h = list2 = w.a((String)"imp_urls", (JSONObject)this.adObject, (String)this.getClCode(), null, null, this.az(), (boolean)this.z(), (o)this.sdk);
            return list2;
        }
    }

    public Map<String, String> az() {
        HashMap hashMap;
        block3 : {
            hashMap = new HashMap();
            try {
                hashMap.putAll(JsonUtils.toStringMap(this.getJsonObjectFromAdObject("http_headers_for_postbacks", new JSONObject())));
            }
            catch (JSONException jSONException) {
                this.sdk.F();
                if (!y.a()) break block3;
                this.sdk.F().b("DirectAd", "Failed to retrieve http headers forx postbacks", jSONException);
            }
        }
        if (this.getBooleanFromAdObject("use_webview_ua_for_postbacks", false)) {
            hashMap.put((Object)"User-Agent", (Object)af.a());
        }
        return hashMap;
    }

    public void b(Uri uri) {
        this.a.add((Object)uri);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void c(Uri uri) {
        Object object;
        Object object2 = object = this.adObjectLock;
        synchronized (object2) {
            JsonUtils.putString(this.adObject, "play_image", uri.toString());
            return;
        }
    }

    public abstract String d();

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void d(Uri uri) {
        Object object;
        Object object2 = object = this.adObjectLock;
        synchronized (object2) {
            JsonUtils.putString(this.adObject, "pause_image", uri.toString());
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void e(Uri uri) {
        Object object;
        Object object2 = object = this.adObjectLock;
        synchronized (object2) {
            JsonUtils.putString(this.adObject, "mute_image", uri.toString());
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void f(Uri uri) {
        Object object;
        Object object2 = object = this.adObjectLock;
        synchronized (object2) {
            JsonUtils.putObject(this.adObject, "unmute_image", (Object)uri);
            return;
        }
    }

    public boolean f() {
        this.sdk.F();
        if (y.a()) {
            this.sdk.F().e("DirectAd", "Attempting to invoke isVideoStream() from base ad class");
        }
        return false;
    }

    public Bundle getDirectDownloadParameters() {
        JSONObject jSONObject = this.getJsonObjectFromAdObject("ah_parameters", null);
        Bundle bundle = null;
        if (jSONObject != null) {
            bundle = JsonUtils.toBundle(jSONObject);
        }
        return bundle;
    }

    public String getDirectDownloadToken() {
        return this.getStringFromAdObject("ah_dd_token", null);
    }

    @Override
    public String getOpenMeasurementContentUrl() {
        return this.getStringFromAdObject("omid_content_url", null);
    }

    @Override
    public String getOpenMeasurementCustomReferenceData() {
        return this.getStringFromAdObject("omid_custom_ref_data", "");
    }

    /*
     * Exception decompiling
     */
    @Override
    public List<VerificationScriptResource> getOpenMeasurementVerificationScriptResources() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 6[FORLOOP]
        // org.benf.cfr.reader.b.a.a.j.a(Op04StructuredStatement.java:432)
        // org.benf.cfr.reader.b.a.a.j.d(Op04StructuredStatement.java:484)
        // org.benf.cfr.reader.b.a.a.i.a(Op03SimpleStatement.java:607)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:692)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    public Uri h() {
        this.sdk.F();
        if (y.a()) {
            this.sdk.F().e("DirectAd", "Attempting to invoke getVideoUri() from base ad class");
        }
        return null;
    }

    public boolean isDirectDownloadEnabled() {
        return StringUtils.isValidString(this.getDirectDownloadToken());
    }

    @Override
    public abstract boolean isOpenMeasurementEnabled();

    public Uri j() {
        this.sdk.F();
        if (y.a()) {
            this.sdk.F().e("DirectAd", "Attempting to invoke getClickDestinationUri() from base ad class");
        }
        return null;
    }

    public Uri k() {
        this.sdk.F();
        if (y.a()) {
            this.sdk.F().e("DirectAd", "Attempting to invoke getVideoClickDestinationUri() from base ad class");
        }
        return null;
    }

    public abstract com.applovin.impl.sdk.a.b o();

    public b p() {
        String string2 = this.getStringFromAdObject("ad_target", b.a.toString()).toUpperCase(Locale.ENGLISH);
        if ("ACTIVITY_PORTRAIT".equalsIgnoreCase(string2)) {
            return b.b;
        }
        if ("ACTIVITY_LANDSCAPE".equalsIgnoreCase(string2)) {
            return b.c;
        }
        return b.a;
    }

    public boolean q() {
        return this.getBooleanFromAdObject("iopmsdc", false);
    }

    public long r() {
        return this.getLongFromAdObject("close_delay", 0L);
    }

    public long s() {
        return TimeUnit.SECONDS.toMillis(this.getLongFromAdObject("close_delay_max_buffering_time_seconds", 5L));
    }

    public long t() {
        List<Integer> list = this.u();
        long l2 = 0L;
        long l3 = list != null && list.size() > 0 ? (long)((Integer)list.get(0)).intValue() : l2;
        long l4 = this.getLongFromAdObject("close_delay_graphic", l3);
        if (l4 != -1L) {
            if (l4 == -2L) {
                return l2;
            }
            l2 = l4;
        }
        return l2;
    }

    public List<Integer> u() {
        return this.getIntegerListFromAdObject("multi_close_delay_graphic", null);
    }

    public j.a v() {
        List<Integer> list = this.b();
        int n2 = list != null && list.size() > 0 ? (Integer)list.get(0) : -1;
        int n3 = this.getIntFromAdObject("close_style", n2);
        if (n3 == -1) {
            return this.b(this.hasVideoUrl());
        }
        return this.a(n3);
    }

    public List<j.a> w() {
        List<Integer> list = this.b();
        if (list != null) {
            ArrayList arrayList = new ArrayList(list.size());
            Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                arrayList.add((Object)this.a((Integer)iterator.next()));
            }
            return arrayList;
        }
        return null;
    }

    public j.a x() {
        int n2 = this.getIntFromAdObject("skip_style", -1);
        if (n2 == -1) {
            return this.v();
        }
        return this.a(n2);
    }

    public boolean y() {
        return this.getBooleanFromAdObject("dismiss_on_skip", false);
    }

    public boolean z() {
        return this.getBooleanFromAdObject("fire_postbacks_from_webview", false);
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a;
        public static final /* enum */ a b;
        public static final /* enum */ a c;
        private static final /* synthetic */ a[] d;

        static {
            a a2;
            a a3;
            a a4;
            a = a3 = new a();
            b = a4 = new a();
            c = a2 = new a();
            d = new a[]{a3, a4, a2};
        }

        public static a valueOf(String string2) {
            return (a)Enum.valueOf(a.class, (String)string2);
        }

        public static a[] values() {
            return (a[])d.clone();
        }
    }

    public static final class b
    extends Enum<b> {
        public static final /* enum */ b a;
        public static final /* enum */ b b;
        public static final /* enum */ b c;
        private static final /* synthetic */ b[] d;

        static {
            b b2;
            b b3;
            b b4;
            a = b4 = new b();
            b = b3 = new b();
            c = b2 = new b();
            d = new b[]{b4, b3, b2};
        }

        public static b valueOf(String string2) {
            return (b)Enum.valueOf(b.class, (String)string2);
        }

        public static b[] values() {
            return (b[])d.clone();
        }
    }

    public class c {
        public final int a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;

        private c() {
            this.a = AppLovinSdkUtils.dpToPx((Context)o.au(), (int)e.this.ad());
            this.b = AppLovinSdkUtils.dpToPx((Context)o.au(), (int)e.this.ae());
            this.c = AppLovinSdkUtils.dpToPx((Context)o.au(), (int)e.this.af());
            this.d = AppLovinSdkUtils.dpToPx((Context)o.au(), (int)((Integer)e.this.sdk.a(com.applovin.impl.sdk.c.b.bY)));
            this.e = AppLovinSdkUtils.dpToPx((Context)o.au(), (int)((Integer)e.this.sdk.a(com.applovin.impl.sdk.c.b.bX)));
        }
    }

    public static final class d
    extends Enum<d> {
        public static final /* enum */ d a;
        public static final /* enum */ d b;
        public static final /* enum */ d c;
        public static final /* enum */ d d;
        public static final /* enum */ d e;
        private static final /* synthetic */ d[] f;

        static {
            d d2;
            d d3;
            d d4;
            d d5;
            d d6;
            a = d3 = new d();
            b = d5 = new d();
            c = d2 = new d();
            d = d4 = new d();
            e = d6 = new d();
            f = new d[]{d3, d5, d2, d4, d6};
        }

        public static d valueOf(String string2) {
            return (d)Enum.valueOf(d.class, (String)string2);
        }

        public static d[] values() {
            return (d[])f.clone();
        }
    }

}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Bundle
 *  android.text.TextUtils
 *  android.view.View
 *  com.applovin.communicator.AppLovinCommunicator
 *  com.applovin.communicator.AppLovinCommunicatorPublisher
 *  com.applovin.communicator.AppLovinCommunicatorSubscriber
 *  com.applovin.impl.communicator.CommunicatorMessageImpl
 *  com.applovin.impl.mediation.MediationServiceImpl
 *  com.applovin.impl.mediation.a.a
 *  com.applovin.impl.mediation.a.b
 *  com.applovin.impl.mediation.a.d
 *  com.applovin.impl.mediation.a.e
 *  com.applovin.impl.mediation.d.c
 *  com.applovin.impl.sdk.AppLovinAdServiceImpl
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.e.r$b
 *  com.applovin.impl.sdk.network.c
 *  com.applovin.impl.sdk.network.c$a
 *  com.applovin.impl.sdk.network.j
 *  com.applovin.impl.sdk.network.j$a
 *  com.applovin.impl.sdk.network.k
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.CollectionUtils
 *  com.applovin.impl.sdk.utils.JsonUtils
 *  com.applovin.impl.sdk.utils.w
 *  com.applovin.mediation.MaxAdFormat
 *  com.applovin.mediation.adapter.MaxAdapter
 *  com.applovin.mediation.adapter.MaxAdapter$InitializationStatus
 *  com.applovin.mediation.nativeAds.MaxNativeAdView
 *  com.applovin.sdk.AppLovinSdkConfiguration
 *  com.applovin.sdk.AppLovinSdkUtils
 *  com.applovin.sdk.AppLovinUserSegment
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.List
 *  java.util.Map
 *  java.util.concurrent.TimeUnit
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.applovin.impl.sdk;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorMessagingService;
import com.applovin.communicator.AppLovinCommunicatorPublisher;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.communicator.CommunicatorMessageImpl;
import com.applovin.impl.mediation.MediationServiceImpl;
import com.applovin.impl.mediation.a.e;
import com.applovin.impl.sdk.AppLovinAdServiceImpl;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.e.d;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.network.a;
import com.applovin.impl.sdk.network.c;
import com.applovin.impl.sdk.network.j;
import com.applovin.impl.sdk.network.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.p;
import com.applovin.impl.sdk.q;
import com.applovin.impl.sdk.utils.BundleUtils;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.y;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.AppLovinUserSegment;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

public class l
implements AppLovinCommunicatorPublisher,
AppLovinCommunicatorSubscriber {
    private final o a;
    private final AppLovinCommunicator b;

    l(o o2) {
        AppLovinCommunicator appLovinCommunicator;
        this.a = o2;
        this.b = appLovinCommunicator = AppLovinCommunicator.getInstance((Context)o.au());
        if (!o2.e() && ((Boolean)o2.a(b.ha)).booleanValue()) {
            appLovinCommunicator.a(o2);
            appLovinCommunicator.subscribe((AppLovinCommunicatorSubscriber)this, com.applovin.impl.communicator.c.a);
        }
    }

    private Bundle b(com.applovin.impl.mediation.a.a a2) {
        Bundle bundle = new Bundle();
        bundle.putString("id", a2.j());
        bundle.putString("network_name", a2.ac());
        bundle.putString("max_ad_unit_id", a2.getAdUnitId());
        bundle.putString("third_party_ad_placement_id", a2.x());
        bundle.putString("ad_format", a2.getFormat().getLabel());
        BundleUtils.putStringIfValid("creative_id", a2.getCreativeId(), bundle);
        BundleUtils.putStringIfValid("adomain", a2.k(), bundle);
        BundleUtils.putStringIfValid("dsp_name", a2.getDspName(), bundle);
        if (a2.u()) {
            BundleUtils.putStringIfValid("hybrid_ad_format", a2.t().getLabel(), bundle);
        }
        if (a2.s()) {
            bundle.putString("custom_js_network_name", a2.getNetworkName());
        } else if ("CUSTOM_NETWORK_SDK".equalsIgnoreCase(a2.ac())) {
            bundle.putString("custom_sdk_network_name", a2.getNetworkName());
        }
        bundle.putAll(JsonUtils.toBundle((JSONObject)a2.f()));
        if (a2 instanceof e) {
            Object object;
            String string;
            if (a2 instanceof com.applovin.impl.mediation.a.b) {
                object = ((com.applovin.impl.mediation.a.b)a2).w();
            } else {
                boolean bl = a2 instanceof com.applovin.impl.mediation.a.d;
                object = null;
                if (bl) {
                    com.applovin.impl.mediation.a.d d2 = (com.applovin.impl.mediation.a.d)a2;
                    object = d2.L() ? null : d2.I();
                }
            }
            if (object != null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(object.getClass().getName());
                stringBuilder.append('@');
                stringBuilder.append(Integer.toHexString((int)object.hashCode()));
                string = stringBuilder.toString();
            } else {
                string = "N/A";
            }
            bundle.putString("ad_view", string);
        }
        return bundle;
    }

    public void a() {
        if (!((Boolean)this.a.a(b.ha)).booleanValue()) {
            return;
        }
        if (!this.b.hasSubscriber("privacy_setting_updated")) {
            return;
        }
        this.a(new Bundle(), "privacy_setting_updated");
    }

    public void a(Bundle bundle, String string) {
        if (!((Boolean)this.a.a(b.ha)).booleanValue()) {
            return;
        }
        if (!this.b.hasSubscriber(string)) {
            return;
        }
        if (this.a.e()) {
            return;
        }
        AppLovinCommunicatorMessage appLovinCommunicatorMessage = CommunicatorMessageImpl.create((Bundle)bundle, (String)string, (AppLovinCommunicatorPublisher)this);
        this.b.getMessagingService().publish(appLovinCommunicatorMessage);
    }

    public void a(com.applovin.impl.mediation.a.a a2) {
        if (!((Boolean)this.a.a(b.ha)).booleanValue()) {
            return;
        }
        if (!this.b.hasSubscriber("max_revenue_events")) {
            return;
        }
        Bundle bundle = this.b(a2);
        bundle.putAll(JsonUtils.toBundle((JSONObject)a2.h()));
        bundle.putString("country_code", this.a.aD().getCountryCode());
        BundleUtils.putStringIfValid("user_segment", this.a.az().getName(), bundle);
        this.a(bundle, "max_revenue_events");
    }

    public void a(com.applovin.impl.mediation.a.a a2, String string) {
        if (!((Boolean)this.a.a(b.ha)).booleanValue()) {
            return;
        }
        if (!this.b.hasSubscriber("max_ad_events")) {
            return;
        }
        Bundle bundle = this.b(a2);
        bundle.putString("type", string);
        this.a.F();
        if (y.a()) {
            y y2 = this.a.F();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Sending \"max_ad_events\" message: ");
            stringBuilder.append((Object)bundle);
            y2.b("CommunicatorService", stringBuilder.toString());
        }
        this.a(bundle, "max_ad_events");
    }

    public void a(MaxAdapter.InitializationStatus initializationStatus, String string) {
        if (!((Boolean)this.a.a(b.ha)).booleanValue()) {
            return;
        }
        if (!this.b.hasSubscriber("adapter_initialization_status")) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("adapter_class", string);
        bundle.putInt("init_status", initializationStatus.getCode());
        this.a(bundle, "adapter_initialization_status");
    }

    public void a(String string) {
        if (!((Boolean)this.a.a(b.ha)).booleanValue()) {
            return;
        }
        if (!this.b.hasSubscriber("live_network_updated")) {
            return;
        }
        if (TextUtils.isEmpty((CharSequence)string)) {
            this.a(Bundle.EMPTY, "live_network_updated");
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("live_network", string);
        this.a(bundle, "live_network_updated");
    }

    public void a(String string, String string2) {
        if (!((Boolean)this.a.a(b.ha)).booleanValue()) {
            return;
        }
        if (!this.b.hasSubscriber("user_info")) {
            return;
        }
        Bundle bundle = new Bundle(2);
        bundle.putString("user_id", StringUtils.emptyIfNull(string));
        bundle.putString("applovin_random_token", string2);
        this.a(bundle, "user_info");
    }

    public void a(String string, String string2, int n2, Object object, String string3, boolean bl) {
        if (!((Boolean)this.a.a(b.ha)).booleanValue()) {
            return;
        }
        if (!this.b.hasSubscriber("receive_http_response")) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("id", string);
        bundle.putString("url", string2);
        bundle.putInt("code", n2);
        bundle.putBundle("body", JsonUtils.toBundle((Object)object));
        bundle.putBoolean("success", bl);
        BundleUtils.putString("error_message", string3, bundle);
        this.a(bundle, "receive_http_response");
    }

    public void a(String string, String string2, String string3) {
        if (!((Boolean)this.a.a(b.ha)).booleanValue()) {
            return;
        }
        if (!this.b.hasSubscriber("responses")) {
            return;
        }
        String string4 = JsonUtils.maybeConvertToIndentedString((String)string3, (int)2);
        String string5 = JsonUtils.maybeConvertToIndentedString((String)string, (int)2);
        Bundle bundle = new Bundle();
        bundle.putString("request_url", string2);
        bundle.putString("request_body", string4);
        bundle.putString("response", string5);
        this.a(bundle, "responses");
    }

    public void a(JSONObject jSONObject, boolean bl) {
        if (!((Boolean)this.a.a(b.ha)).booleanValue()) {
            return;
        }
        if (!this.b.hasSubscriber("safedk_init")) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("sdk_key", this.a.ax());
        bundle.putString("applovin_random_token", this.a.s());
        bundle.putString("compass_random_token", this.a.r());
        String string = AppLovinSdkUtils.isTablet((Context)o.au()) ? "tablet" : "phone";
        bundle.putString("device_type", string);
        bundle.putString("init_success", String.valueOf((boolean)bl));
        bundle.putParcelableArrayList("installed_mediation_adapters", JsonUtils.toBundle((JSONArray)com.applovin.impl.mediation.d.c.a((o)this.a)));
        JSONObject jSONObject2 = JsonUtils.getJSONObject((JSONObject)jSONObject, (String)"communicator_settings", null);
        Bundle bundle2 = (Bundle)bundle.clone();
        bundle2.putString("user_id", this.a.q());
        bundle2.putBundle("settings", JsonUtils.toBundle((JSONObject)JsonUtils.getJSONObject((JSONObject)jSONObject2, (String)"safedk_settings")));
        this.a.F();
        if (y.a()) {
            y y2 = this.a.F();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Sending \"safedk_init\" message: ");
            stringBuilder.append((Object)bundle);
            y2.b("CommunicatorService", stringBuilder.toString());
        }
        this.a(bundle2, "safedk_init");
    }

    public void b(com.applovin.impl.mediation.a.a a2, String string) {
        if (!((Boolean)this.a.a(b.ha)).booleanValue()) {
            return;
        }
        if (!this.b.hasSubscriber("ad_callback_blocked_after_hidden")) {
            return;
        }
        Bundle bundle = this.b(a2);
        bundle.putString("callback_name", string);
        this.a(bundle, "ad_callback_blocked_after_hidden");
    }

    public void b(String string) {
        if (!((Boolean)this.a.a(b.ha)).booleanValue()) {
            return;
        }
        if (!this.b.hasSubscriber("test_mode_network_updated")) {
            return;
        }
        if (TextUtils.isEmpty((CharSequence)string)) {
            this.a(Bundle.EMPTY, "test_mode_network_updated");
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("test_mode_network", string);
        this.a(bundle, "test_mode_network_updated");
    }

    public void b(String string, String string2) {
        if (!((Boolean)this.a.a(b.ha)).booleanValue()) {
            return;
        }
        if (!this.b.hasSubscriber("network_sdk_version_updated")) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("adapter_class", string2);
        bundle.putString("sdk_version", string);
        this.a(bundle, "network_sdk_version_updated");
    }

    public boolean c(String string) {
        return com.applovin.impl.communicator.c.a.contains((Object)string);
    }

    public String getCommunicatorId() {
        return "applovin_sdk";
    }

    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        if (!((Boolean)this.a.a(b.ha)).booleanValue()) {
            return;
        }
        if ("send_http_request".equalsIgnoreCase(appLovinCommunicatorMessage.getTopic())) {
            Bundle bundle = appLovinCommunicatorMessage.getMessageData();
            Map<String, String> map = BundleUtils.toStringMap(bundle.getBundle("query_params"));
            Map<String, Object> map2 = BundleUtils.toMap(bundle.getBundle("post_body"));
            Map<String, String> map3 = BundleUtils.toStringMap(bundle.getBundle("headers"));
            String string = bundle.getString("id", "");
            if (!map2.containsKey((Object)"sdk_key")) {
                map2.put((Object)"sdk_key", (Object)this.a.ax());
            }
            j j2 = new j.a().c(bundle.getString("url")).d(bundle.getString("backup_url")).a(map).c(map2).b(map3).a(((Boolean)this.a.a(b.fx)).booleanValue()).a(string).a();
            this.a.ai().a(j2);
            return;
        }
        if ("send_http_request_v2".equalsIgnoreCase(appLovinCommunicatorMessage.getTopic())) {
            int n2;
            Map<String, Object> map;
            Bundle bundle = appLovinCommunicatorMessage.getMessageData();
            String string = bundle.getString("http_method", "POST");
            long l2 = bundle.containsKey("timeout_sec") ? TimeUnit.SECONDS.toMillis(bundle.getLong("timeout_sec")) : ((Long)this.a.a(b.dN)).longValue();
            int n3 = bundle.getInt("retry_count", ((Integer)this.a.a(b.dO)).intValue());
            long l3 = bundle.containsKey("retry_delay_sec") ? TimeUnit.SECONDS.toMillis(bundle.getLong("retry_delay_sec")) : ((Long)this.a.a(b.dP)).longValue();
            Map<String, String> map4 = BundleUtils.toStringMap(bundle.getBundle("query_params"));
            boolean bl = "GET".equalsIgnoreCase(string);
            long l4 = l3;
            if (bl) {
                if (bundle.getBoolean("include_data_collector_info", true)) {
                    Map<String, Object> map5 = this.a.M() != null ? this.a.M().a(null, false, false) : this.a.K().a(null, false, false);
                    map4.putAll(BundleUtils.toStringMap(CollectionUtils.toBundle(map5)));
                }
                n2 = n3;
                map = null;
            } else {
                map = BundleUtils.toMap(bundle.getBundle("post_body"));
                if (bundle.getBoolean("include_data_collector_info", true)) {
                    Map<String, Object> map6;
                    Map<String, Object> map7;
                    if (this.a.M() != null) {
                        map6 = this.a.M().e();
                        map7 = this.a.M().b();
                    } else {
                        map6 = this.a.K().h();
                        map7 = this.a.K().d();
                    }
                    if (map7.containsKey((Object)"idfv") && map7.containsKey((Object)"idfv_scope")) {
                        Object object = map7.get((Object)"idfv");
                        n2 = n3;
                        String string2 = (String)object;
                        int n4 = (Integer)map7.get((Object)"idfv_scope");
                        map7.remove((Object)"idfv");
                        map7.remove((Object)"idfv_scope");
                        map6.put((Object)"idfv", (Object)string2);
                        map6.put((Object)"idfv_scope", (Object)n4);
                    } else {
                        n2 = n3;
                    }
                    map6.put((Object)"server_installed_at", this.a.a(b.am));
                    map6.put((Object)"sdk_key", (Object)this.a.ax());
                    map.put((Object)"app", map6);
                    map.put((Object)"device", map7);
                } else {
                    n2 = n3;
                }
            }
            Map<String, String> map8 = BundleUtils.toStringMap(bundle.getBundle("headers"));
            c.a a2 = c.a((o)this.a).a(bundle.getString("url")).c(bundle.getString("backup_url")).a(map4).b(string).b(map8);
            JSONObject jSONObject = map != null ? new JSONObject(map) : null;
            c c2 = a2.a(jSONObject).b((int)l2).a(n2).c((int)l4).a((Object)new JSONObject()).d(bundle.getBoolean("is_encoding_enabled", false)).a();
            a a3 = new a(appLovinCommunicatorMessage.getPublisherId(), (c<JSONObject>)c2, this.a);
            this.a.G().a((d)a3, r.b.a);
            return;
        }
        if ("set_ad_request_query_params".equalsIgnoreCase(appLovinCommunicatorMessage.getTopic())) {
            this.a.v().addCustomQueryParams(w.a(BundleUtils.toMap(appLovinCommunicatorMessage.getMessageData())));
            return;
        }
        if ("set_ad_request_post_body".equalsIgnoreCase(appLovinCommunicatorMessage.getTopic())) {
            this.a.v().setCustomPostBody(BundleUtils.toJSONObject(appLovinCommunicatorMessage.getMessageData()));
            return;
        }
        if ("set_mediate_request_post_body_data".equalsIgnoreCase(appLovinCommunicatorMessage.getTopic())) {
            this.a.am().setCustomPostBodyData(BundleUtils.toJSONObject(appLovinCommunicatorMessage.getMessageData()));
        }
    }
}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.bytedance.sdk.component.utils.l
 *  com.bytedance.sdk.openadsdk.core.h
 *  com.bytedance.sdk.openadsdk.utils.s
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.HashSet
 *  java.util.Iterator
 *  java.util.Set
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.core.settings;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.settings.b;
import com.bytedance.sdk.openadsdk.core.settings.d;
import com.bytedance.sdk.openadsdk.core.settings.n;
import com.bytedance.sdk.openadsdk.core.settings.o;
import com.bytedance.sdk.openadsdk.utils.s;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

public class l
extends n {
    static final ArrayList<String> d = new ArrayList((Collection)Arrays.asList((Object[])new String[]{"ja", "en", "ko", "zh", "th", "vi", "id", "ru", "ar", "fr", "de", "it", "es", "hi", "pt", "zh-Hant", "ms", "pl", "tr"}));
    public boolean c;
    private Set<String> e = Collections.synchronizedSet((Set)new HashSet());

    public l() {
        super("tt_sdk_settings.prop");
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public static Set<String> a(Set<String> var0) {
        if (var0 != null) ** GOTO lbl4
        try {
            return new HashSet();
lbl4: // 1 sources:
            var1_1 = new HashSet();
            var2_2 = var0.iterator();
            while (var2_2.hasNext() != false) {
                var3_3 = (String)var2_2.next();
                if (TextUtils.isEmpty((CharSequence)var3_3)) continue;
                var1_1.add((Object)var3_3);
            }
            return var1_1;
        }
        catch (Throwable v0) {
            return new HashSet();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        JSONObject jSONObject5;
        JSONObject jSONObject6;
        d.a a2 = this.a();
        JSONObject jSONObject7 = o.ai().e();
        JSONObject jSONObject8 = jSONObject.optJSONObject("digest");
        boolean bl = jSONObject8 != null && jSONObject7 != null && jSONObject8.toString().equals((Object)jSONObject7.toString());
        this.c = bl;
        if (jSONObject8 != null) {
            a2.a("digest", jSONObject8.toString());
        } else {
            a2.a("digest");
        }
        a2.a("data_time", jSONObject.optLong("data_time"));
        if (jSONObject.has("req_inter_min")) {
            long l2 = 1000L * (60L * jSONObject.optLong("req_inter_min", 10L));
            if (l2 < 0L || l2 > 86400000L) {
                l2 = 600000L;
            }
            a2.a("req_inter_min", l2);
        }
        if (jSONObject.has("lp_new_style")) {
            a2.a("landingpage_new_style", jSONObject.optInt("lp_new_style", Integer.MAX_VALUE));
        }
        if (jSONObject.has("blank_detect_rate")) {
            int n2 = jSONObject.optInt("blank_detect_rate", 30);
            if (n2 < 0 || n2 > 100) {
                n2 = 30;
            }
            a2.a("blank_detect_rate", n2);
        }
        if ((jSONObject4 = jSONObject.optJSONObject("feq_policy")) != null) {
            if (jSONObject4.has("duration")) {
                a2.a("duration", 1000L * jSONObject4.optLong("duration"));
            }
            if (jSONObject4.has("max")) {
                a2.a("max", jSONObject4.optInt("max"));
            }
        }
        if (jSONObject.has("vbtt")) {
            a2.a("vbtt", jSONObject.optInt("vbtt", 5));
        }
        if ((jSONObject5 = jSONObject.optJSONObject("abtest")) != null) {
            if (jSONObject5.has("version")) {
                a2.a("ab_test_version", jSONObject5.optString("version"));
            }
            if (jSONObject5.has("param")) {
                a2.a("ab_test_param", jSONObject5.optString("param"));
            }
        } else {
            o.ai().g();
        }
        if ((jSONObject6 = jSONObject.optJSONObject("log_rate_conf")) != null && jSONObject6.has("global_rate")) {
            a2.a("global_rate", (float)jSONObject6.optDouble("global_rate", 1.0));
        }
        if (jSONObject.has("pyload_h5")) {
            a2.a("pyload_h5", jSONObject.optString("pyload_h5"));
        }
        if (jSONObject.has("pure_pyload_h5")) {
            a2.a("playableLoadH5Url", jSONObject.optString("pure_pyload_h5"));
        }
        if (jSONObject.has("ads_url")) {
            a2.a("ads_url", jSONObject.optString("ads_url"));
        }
        if (jSONObject.has("app_log_url")) {
            a2.a("app_log_url", jSONObject.optString("app_log_url"));
        }
        if (jSONObject.has("apm_url")) {
            a2.a("apm_url", jSONObject.optString("apm_url"));
        }
        if (jSONObject.has("coppa")) {
            int n3 = jSONObject.optInt("coppa", -99);
            h.b().d(n3);
            a2.a("coppa", n3);
        }
        if (jSONObject.has("privacy_url")) {
            a2.a("policy_url", jSONObject.optString("privacy_url"));
        }
        if (jSONObject.has("consent_url")) {
            a2.a("consent_url", jSONObject.optString("consent_url"));
        }
        if (jSONObject.has("ivrv_downward")) {
            a2.a("ivrv_downward", jSONObject.optInt("ivrv_downward", 0));
        }
        if (jSONObject.has("dc")) {
            a2.a("dc", jSONObject.optString("dc"));
        }
        o.ai().a(jSONObject, a2);
        o.ai().b(jSONObject, a2);
        if (jSONObject.has("if_both_open")) {
            a2.a("if_both_open", jSONObject.optInt("if_both_open", 0));
        }
        if (jSONObject.has("support_tnc")) {
            a2.a("support_tnc", jSONObject.optInt("support_tnc", 1));
        }
        if (jSONObject.has("insert_js_config")) {
            a2.a("insert_js_config", jSONObject.optString("insert_js_config", ""));
        }
        if (jSONObject.has("max_tpl_cnts")) {
            a2.a("max_tpl_cnts", jSONObject.optInt("max_tpl_cnts", 100));
        }
        if ((jSONObject2 = jSONObject.optJSONObject("app_common_config")) != null) {
            String string;
            if (jSONObject2.has("force_language") && !TextUtils.isEmpty((CharSequence)(string = jSONObject2.optString("force_language"))) && d.contains((Object)string)) {
                a2.a("force_language", string);
            }
            if (jSONObject2.has("fetch_tpl_timeout_ctrl")) {
                a2.a("fetch_tpl_timeout_ctrl", jSONObject2.optInt("fetch_tpl_timeout_ctrl", 3000));
            }
            if (jSONObject2.has("fetch_tpl_second")) {
                a2.a("fetch_tpl_second", jSONObject2.optInt("fetch_tpl_second", 0));
            }
            if (jSONObject2.has("disable_rotate_banner_on_dislike")) {
                a2.a("disable_rotate_banner_on_dislike", jSONObject2.optInt("disable_rotate_banner_on_dislike", Integer.MAX_VALUE));
            }
            if (jSONObject2.has("support_gzip")) {
                a2.a("support_gzip", jSONObject2.optBoolean("support_gzip", false));
            }
            if (jSONObject2.has("aes_key")) {
                a2.a("aes_key", jSONObject2.optString("aes_key"));
            }
            if (jSONObject2.has("support_rtl")) {
                a2.a("support_rtl", jSONObject2.optBoolean("support_rtl", false));
            }
            if (jSONObject2.has("ad_revenue_enable")) {
                a2.a("ad_revenue_enable", jSONObject2.optBoolean("ad_revenue_enable", false));
            }
            if (jSONObject2.has("gecko_hosts")) {
                try {
                    this.e.clear();
                    JSONArray jSONArray = jSONObject2.optJSONArray("gecko_hosts");
                    if (jSONArray != null && jSONArray.length() != 0) {
                        for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
                            this.e.add((Object)jSONArray.getString(i2));
                        }
                    }
                    this.e = l.a(this.e);
                    a2.a("gecko_hosts", jSONArray.toString());
                }
                catch (Throwable throwable) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("GeckoLog: settings json error ");
                    stringBuilder.append((Object)throwable);
                    com.bytedance.sdk.component.utils.l.d((String)stringBuilder.toString());
                }
            }
        }
        if (jSONObject.has("read_video_from_cache")) {
            a2.a("read_video_from_cache", jSONObject.optInt("read_video_from_cache", 1));
        }
        b.a(jSONObject.optJSONArray("ad_slot_conf_list"));
        JSONObject jSONObject9 = jSONObject.optJSONObject("privacy");
        if (jSONObject9 != null) {
            if (jSONObject9.has("ad_enable")) {
                a2.a("privacy_ad_enable", jSONObject9.optInt("ad_enable", Integer.MAX_VALUE));
            }
            if (jSONObject9.has("personalized_ad")) {
                a2.a("privacy_personalized_ad", jSONObject9.optInt("personalized_ad", Integer.MAX_VALUE));
            }
            if (jSONObject9.has("sladar_enable")) {
                a2.a("privacy_sladar_enable", jSONObject9.optInt("sladar_enable", Integer.MAX_VALUE));
            }
            if (jSONObject9.has("app_log_enable")) {
                a2.a("privacy_app_log_enable", jSONObject9.optInt("app_log_enable", Integer.MAX_VALUE));
            }
            if (jSONObject9.has("debug_unlock")) {
                a2.a("privacy_debug_unlock", jSONObject9.optInt("debug_unlock", Integer.MAX_VALUE));
            }
            if (jSONObject9.has("fields_allowed")) {
                String string = jSONObject9.optString("fields_allowed", "");
                if (!TextUtils.isEmpty((CharSequence)string)) {
                    a2.a("privacy_fields_allowed", string);
                } else {
                    a2.a("privacy_fields_allowed");
                }
            }
        }
        if (jSONObject.has("video_cache_config")) {
            a2.a("video_cache_config", jSONObject.optString("video_cache_config"));
        }
        if (jSONObject.has("loaded_recall_time")) {
            int n4 = jSONObject.optInt("loaded_recall_time", 0);
            if (n4 != 0 && n4 != 1) {
                n4 = 0;
            }
            a2.a("loadedCallbackOpportunity", n4);
        }
        if (jSONObject.has("load_strategy")) {
            int n5 = jSONObject.optInt("load_strategy", 0);
            if (n5 != 0 && n5 != 1) {
                n5 = 0;
            }
            a2.a("load_callback_strategy", n5);
        }
        if (jSONObject.has("support_mem_dynamic")) {
            int n6 = jSONObject.optInt("support_mem_dynamic", 0);
            if (n6 != 0 && n6 != 1) {
                n6 = 0;
            }
            a2.a("support_mem_dynamic", n6);
        }
        if (jSONObject.has("allow_blind_mode_request_ad")) {
            a2.a("allow_blind_mode_request_ad", jSONObject.optBoolean("allow_blind_mode_request_ad", false));
        }
        if ((jSONObject3 = jSONObject.optJSONObject("bus_con")) != null) {
            if (jSONObject3.has("bus_con_send_log_type")) {
                a2.a("bus_con_send_log_type", jSONObject3.optInt("bus_con_send_log_type", 1));
            }
            if (jSONObject3.has("bus_con_sec_type")) {
                a2.a("bus_con_sec_type", jSONObject3.optInt("bus_con_sec_type", Integer.MAX_VALUE));
            }
            if (jSONObject3.has("bus_con_dislike_report_raw")) {
                a2.a("bus_con_dislike_report_raw", jSONObject3.optBoolean("bus_con_dislike_report_raw", false));
            }
        }
        if (jSONObject.has("perf_con")) {
            try {
                JSONObject jSONObject10 = jSONObject.optJSONObject("perf_con");
                if (jSONObject10 != null) {
                    String string;
                    String string2;
                    int n7;
                    if (jSONObject10.has("perf_con_stats_rate") && !TextUtils.isEmpty((CharSequence)(string = jSONObject10.optString("perf_con_stats_rate")))) {
                        a2.a("perf_con_stats_rate", string);
                    }
                    if (jSONObject10.has("perf_con_applog_send") && !TextUtils.isEmpty((CharSequence)(string2 = jSONObject10.optString("perf_con_applog_send")))) {
                        a2.a("perf_con_applog_send", string2);
                    }
                    if (jSONObject10.has("perf_con_apm_native")) {
                        a2.a("perf_con_apm_native", jSONObject10.optInt("perf_con_apm_native"));
                    }
                    if (jSONObject10.has("perf_con_webview_preload_cache")) {
                        a2.a("perf_con_webview_preload_cache", jSONObject10.optInt("perf_con_webview_preload_cache"));
                    }
                    if (jSONObject10.has("perf_con_webview_cache_count")) {
                        a2.a("perf_con_webview_cache_count", jSONObject10.optInt("perf_con_webview_cache_count", 0));
                    }
                    if (jSONObject10.has("perf_con_thread_stack_size") && (n7 = jSONObject10.optInt("perf_con_thread_stack_size")) >= -524288 && n7 <= 0) {
                        a2.a("perf_con_thread_stack_size", n7);
                    }
                    if (jSONObject10.has("perf_con_use_prop")) {
                        s.a((int)jSONObject10.optInt("perf_con_use_prop", 1));
                    }
                }
            }
            catch (Throwable throwable) {
                com.bytedance.sdk.component.utils.l.e((String)"SettingsDefaultRepository", (String)throwable.getMessage());
            }
        }
        a2.a();
        o.ai().D();
    }
}


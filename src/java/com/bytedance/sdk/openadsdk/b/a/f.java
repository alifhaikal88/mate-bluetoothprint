/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.concurrent.atomic.AtomicInteger
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.b.a;

import com.bytedance.sdk.openadsdk.j.b;
import com.bytedance.sdk.openadsdk.multipro.d.a;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

public class f {
    public static AtomicInteger a = new AtomicInteger(0);
    public static AtomicInteger b = new AtomicInteger(0);
    public static AtomicInteger c = new AtomicInteger(0);
    public static AtomicInteger d = new AtomicInteger(0);
    public static AtomicInteger e = new AtomicInteger(0);
    public static AtomicInteger f = new AtomicInteger(0);
    public static AtomicInteger g = new AtomicInteger(0);
    public static AtomicInteger h = new AtomicInteger(0);

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a() {
        try {
            long l2 = a.a("tt_sdk_event_get_ad", "get_ad_event_time_key", 0L);
            if (l2 > 0L && System.currentTimeMillis() - l2 >= 86400000L) {
                f.b();
                a.a("tt_sdk_event_get_ad", "get_ad_event_time_key", (Long)System.currentTimeMillis());
                return;
            }
            if (l2 <= 0L || l2 > System.currentTimeMillis()) {
                a.a("tt_sdk_event_get_ad", "get_ad_event_time_key", (Long)System.currentTimeMillis());
            }
            JSONObject jSONObject = new JSONObject(a.b("tt_sdk_event_get_ad", "get_ad_event_key", ""));
            a.addAndGet(jSONObject.optInt("load_times"));
            b.addAndGet(jSONObject.optInt("load_success"));
            c.addAndGet(jSONObject.optInt("load_fail"));
            d.addAndGet(jSONObject.optInt("load_success_and_parse_success"));
            e.addAndGet(jSONObject.optInt("load_success_and_parse_fail"));
            f.addAndGet(jSONObject.optInt("load_success_and_no_ad"));
            g.addAndGet(jSONObject.optInt("load_fail_by_no_net"));
            h.addAndGet(jSONObject.optInt("load_fail_by_io"));
            return;
        }
        catch (Throwable throwable) {}
    }

    public static void a(int n2, String string) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", n2);
            jSONObject.put("msg", (Object)string);
            b.a().a("pangle_sdk_client_load_error", jSONObject);
        }
        catch (Throwable throwable) {}
    }

    public static void b() {
        try {
            b.a().a("pangle_sdk_get_ad_track", a.b("tt_sdk_event_get_ad", "get_ad_event_key", ""));
            a.a("tt_sdk_event_get_ad");
        }
        catch (Throwable throwable) {}
    }

    public static void c() {
        try {
            a.a("tt_sdk_event_get_ad", "get_ad_event_key", f.d().toString());
        }
        catch (Throwable throwable) {}
    }

    public static JSONObject d() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("load_times", a.get());
            jSONObject.put("load_success", b.get());
            jSONObject.put("load_fail", c.get());
            jSONObject.put("load_success_and_parse_success", d.get());
            jSONObject.put("load_success_and_parse_fail", e.get());
            jSONObject.put("load_success_and_no_ad", f.get());
            jSONObject.put("load_fail_by_no_net", g.get());
            jSONObject.put("load_fail_by_io", h.get());
            return jSONObject;
        }
        catch (Throwable throwable) {
            return new JSONObject();
        }
    }
}


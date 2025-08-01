/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.SystemClock
 *  android.text.TextUtils
 *  com.bykv.vk.openvk.component.video.api.b.a
 *  com.bytedance.sdk.openadsdk.CacheDirFactory
 *  com.bytedance.sdk.openadsdk.j.a
 *  com.bytedance.sdk.openadsdk.j.b
 *  com.bytedance.sdk.openadsdk.utils.r
 *  java.io.File
 *  java.lang.CharSequence
 *  java.lang.Double
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.util.Collections
 *  java.util.Map
 *  java.util.WeakHashMap
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.b.d.a;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.b.c;
import com.bytedance.sdk.openadsdk.b.d.b.d;
import com.bytedance.sdk.openadsdk.b.d.b.e;
import com.bytedance.sdk.openadsdk.b.d.b.f;
import com.bytedance.sdk.openadsdk.b.d.b.h;
import com.bytedance.sdk.openadsdk.b.d.b.i;
import com.bytedance.sdk.openadsdk.b.d.b.j;
import com.bytedance.sdk.openadsdk.b.d.b.k;
import com.bytedance.sdk.openadsdk.b.d.b.m;
import com.bytedance.sdk.openadsdk.b.d.b.n;
import com.bytedance.sdk.openadsdk.b.d.b.o;
import com.bytedance.sdk.openadsdk.b.g;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.j.b;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.bytedance.sdk.openadsdk.utils.r;
import java.io.File;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
import org.json.JSONException;
import org.json.JSONObject;

public class a {
    private static final Map<com.bykv.vk.openvk.component.video.api.b.a, o> a = Collections.synchronizedMap((Map)new WeakHashMap());

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static JSONObject a(q q2, String string, int n2, com.bykv.vk.openvk.component.video.api.c.c c2) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty((CharSequence)string)) {
                jSONObject.put("session_id", (Object)string);
            }
            if (n2 > 0) {
                jSONObject.put("play_type", (Object)String.valueOf((int)n2));
            }
            if (q2 == null) return jSONObject;
            {
                com.bykv.vk.openvk.component.video.api.c.b b2 = q2.K();
                if (b2 != null) {
                    jSONObject.put("video_resolution", (Object)b2.i());
                    jSONObject.put("video_size", (Object)b2.e());
                    jSONObject.put("video_url", (Object)b2.k());
                    jSONObject.put("player_type", c2.o());
                    int n3 = c2.k() ? 1 : 0;
                    jSONObject.put("video_encode_type", n3);
                }
                jSONObject.put("dp_creative_type", q2.be());
                return jSONObject;
            }
        }
        catch (JSONException jSONException) {
            l.c("TTAD.VideoEventManager", "", jSONException);
        }
        return jSONObject;
    }

    public static void a(Context context, com.bykv.vk.openvk.component.video.api.b.a a2, o.a a3, g g2) {
        if (context != null && a2 != null) {
            if (a3 == null) {
                return;
            }
            o o2 = (o)a.get((Object)a2);
            if (o2 == null) {
                return;
            }
            com.bykv.vk.openvk.component.video.api.c.c c2 = o2.d();
            q q2 = o2.e();
            if (c2 != null) {
                if (q2 == null) {
                    return;
                }
                if (!a3.j()) {
                    a.a(q2, c2, a3);
                }
                h h2 = new h();
                h2.a((int)a3.k());
                h2.b(CacheDirFactory.getICacheDir((int)q2.aK()).b(c2));
                h2.a(SystemClock.elapsedRealtime() - o2.a());
                int n2 = o2.c();
                JSONObject jSONObject = a.a(q2, o2.b(), n2, c2);
                if (c2.d > 0) {
                    try {
                        jSONObject.put("play_time", c2.d);
                    }
                    catch (JSONException jSONException) {
                        l.c("TTAD.VideoEventManager", "", jSONException);
                    }
                }
                com.bytedance.sdk.openadsdk.b.d.b.a<h> a4 = new com.bytedance.sdk.openadsdk.b.d.b.a<h>(q2, ac.a(q2), jSONObject, h2);
                a4.a(a3.j());
                a.a(a4, "feed_play", g2);
            }
        }
    }

    public static void a(com.bykv.vk.openvk.component.video.api.b.a a2, o.a a3) {
        if (a2 != null) {
            if (a3 == null) {
                return;
            }
            o o2 = (o)a.get((Object)a2);
            if (o2 == null) {
                return;
            }
            com.bykv.vk.openvk.component.video.api.c.c c2 = o2.d();
            q q2 = o2.e();
            if (c2 != null) {
                if (q2 == null) {
                    return;
                }
                long l2 = a3.a();
                long l3 = a3.c();
                if (l3 > 0L) {
                    if (l2 <= 0L) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.b.d.b.g g2 = new com.bytedance.sdk.openadsdk.b.d.b.g();
                    g2.a(a3.b());
                    g2.b(l3);
                    int n2 = o2.c();
                    JSONObject jSONObject = a.a(q2, o2.b(), n2, c2);
                    if (c2.d > 0) {
                        try {
                            jSONObject.put("play_time", c2.d);
                        }
                        catch (JSONException jSONException) {
                            l.c("TTAD.VideoEventManager", "", jSONException);
                        }
                    }
                    com.bytedance.sdk.openadsdk.b.d.b.a<com.bytedance.sdk.openadsdk.b.d.b.g> a4 = new com.bytedance.sdk.openadsdk.b.d.b.a<com.bytedance.sdk.openadsdk.b.d.b.g>(q2, ac.a(q2), jSONObject, g2);
                    a4.a(a3.j());
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("duration", l2);
                        jSONObject2.put("percent", a3.f());
                        a.a(a4, "feed_pause", jSONObject2);
                        return;
                    }
                    catch (JSONException jSONException) {
                        l.c("TTAD.VideoEventManager", "", jSONException);
                    }
                }
            }
        }
    }

    public static void a(com.bykv.vk.openvk.component.video.api.b.a a2, o.a a3, g g2) {
        if (a2 != null) {
            if (a3 == null) {
                return;
            }
            o o2 = (o)a.get((Object)a2);
            if (o2 == null) {
                return;
            }
            com.bykv.vk.openvk.component.video.api.c.c c2 = o2.d();
            q q2 = o2.e();
            if (c2 != null) {
                if (q2 == null) {
                    return;
                }
                long l2 = a3.a();
                long l3 = a3.c();
                d d2 = new d();
                d2.b(a3.b());
                d2.a(l3);
                d2.a(a3.g());
                d2.b(a3.h());
                int n2 = o2.c();
                JSONObject jSONObject = a.a(q2, o2.b(), n2, c2);
                if (c2.d > 0) {
                    try {
                        jSONObject.put("play_time", c2.d);
                    }
                    catch (JSONException jSONException) {
                        l.c("TTAD.VideoEventManager", "", jSONException);
                    }
                }
                com.bytedance.sdk.openadsdk.b.d.b.a<d> a4 = new com.bytedance.sdk.openadsdk.b.d.b.a<d>(q2, ac.a(q2), jSONObject, d2);
                a4.a(a3.j());
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("duration", l2);
                    jSONObject2.put("percent", a3.f());
                    a.a(a4, "feed_break", jSONObject2, g2);
                    return;
                }
                catch (JSONException jSONException) {
                    l.c("TTAD.VideoEventManager", "", jSONException);
                }
            }
        }
    }

    public static void a(com.bytedance.sdk.openadsdk.b.d.b.a<k> a2) {
        a.a(a2, "load_video_start");
    }

    private static void a(com.bytedance.sdk.openadsdk.b.d.b.a a2, String string) {
        a.a(a2, string, null, null);
    }

    private static void a(com.bytedance.sdk.openadsdk.b.d.b.a a2, String string, g g2) {
        a.a(a2, string, null, g2);
    }

    private static void a(com.bytedance.sdk.openadsdk.b.d.b.a a2, String string, JSONObject jSONObject) {
        a.a(a2, string, jSONObject, null);
    }

    private static void a(final com.bytedance.sdk.openadsdk.b.d.b.a a2, String string, JSONObject jSONObject, final g g2) {
        if (a2 == null) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        JSONObject jSONObject2 = jSONObject;
        if (a2.e() && !TextUtils.isEmpty((CharSequence)a2.b())) {
            String string2 = a2.b();
            string2.hashCode();
            if (string2.equals((Object)"stream") || string2.equals((Object)"embeded_ad")) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("customer_");
                stringBuilder.append(string);
                string = stringBuilder.toString();
            }
        }
        final String string3 = string;
        c.a(System.currentTimeMillis(), a2.a(), a2.b(), string3, jSONObject2, g2, new com.bytedance.sdk.openadsdk.b.b.a(){

            @Override
            public void a(JSONObject jSONObject) throws JSONException {
                g g22;
                JSONObject jSONObject2 = a2.c();
                if (a2.d() != null) {
                    a2.d().a(jSONObject2);
                }
                if (("feed_play".equals((Object)string3) || "feed_over".equals((Object)string3) || "feed_break".equals((Object)string3)) && (g22 = g2) != null) {
                    g22.a(jSONObject2);
                }
                jSONObject.put("ad_extra_data", (Object)jSONObject2.toString());
            }
        });
    }

    public static void a(q q2, com.bykv.vk.openvk.component.video.api.b.a a2, com.bykv.vk.openvk.component.video.api.c.c c2) {
        if (q2 != null && a2 != null) {
            if (c2 == null) {
                return;
            }
            String string = r.a();
            boolean bl = CacheDirFactory.getICacheDir((int)q2.aK()).a(c2);
            boolean bl2 = true;
            int n2 = bl ? 1 : 2;
            o o2 = new o(SystemClock.elapsedRealtime(), string, n2, c2, q2);
            a.put((Object)a2, (Object)o2);
            JSONObject jSONObject = a.a(q2, string, n2, c2);
            String string2 = ac.a(q2);
            if (c2.d > 0) {
                try {
                    jSONObject.put("play_time", c2.d);
                }
                catch (JSONException jSONException) {
                    l.c("TTAD.VideoEventManager", "", jSONException);
                }
            }
            com.bytedance.sdk.openadsdk.b.d.b.a<Object> a3 = new com.bytedance.sdk.openadsdk.b.d.b.a<Object>(q2, string2, jSONObject, null);
            if (c2.o() != -1) {
                bl2 = false;
            }
            a3.a(bl2);
            a.a(a3, "play_start");
        }
    }

    private static void a(final q q2, final com.bykv.vk.openvk.component.video.api.c.c c2, final o.a a2) {
        b.a();
        b.a((String)"pangle_video_play_state", (boolean)false, (com.bytedance.sdk.openadsdk.j.a)new com.bytedance.sdk.openadsdk.j.a(){

            public com.bytedance.sdk.openadsdk.j.a.a getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("service_duration", a.c(c2));
                jSONObject.put("player_duration", a2.c());
                jSONObject.put("cache_path_type", CacheDirFactory.getCacheType());
                jSONObject.put("url", (Object)c2.m());
                jSONObject.put("path", (Object)a.d(c2));
                jSONObject.put("player_type", c2.o());
                com.bytedance.sdk.openadsdk.j.a.b b2 = com.bytedance.sdk.openadsdk.j.a.b.b().a("pangle_video_play_state");
                q q22 = q2;
                int n2 = q22 != null ? q22.aS() : 0;
                return ((com.bytedance.sdk.openadsdk.j.a.b)b2.a(n2)).b(jSONObject.toString());
            }
        });
    }

    public static void b(com.bykv.vk.openvk.component.video.api.b.a a2, o.a a3) {
        if (a2 != null) {
            if (a3 == null) {
                return;
            }
            o o2 = (o)a.get((Object)a2);
            if (o2 == null) {
                return;
            }
            com.bykv.vk.openvk.component.video.api.c.c c2 = o2.d();
            q q2 = o2.e();
            if (c2 != null) {
                if (q2 == null) {
                    return;
                }
                long l2 = a3.a();
                long l3 = a3.c();
                if (l3 > 0L) {
                    if (l2 <= 0L) {
                        return;
                    }
                    e e2 = new e();
                    e2.a(a3.b());
                    e2.b(l3);
                    int n2 = o2.c();
                    JSONObject jSONObject = a.a(q2, o2.b(), n2, c2);
                    if (c2.d > 0) {
                        try {
                            jSONObject.put("play_time", c2.d);
                        }
                        catch (JSONException jSONException) {
                            l.c("TTAD.VideoEventManager", "", jSONException);
                        }
                    }
                    com.bytedance.sdk.openadsdk.b.d.b.a<e> a4 = new com.bytedance.sdk.openadsdk.b.d.b.a<e>(q2, ac.a(q2), jSONObject, e2);
                    a4.a(a3.j());
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("duration", l2);
                        jSONObject2.put("percent", a3.f());
                        a.a(a4, "feed_continue", jSONObject2);
                        return;
                    }
                    catch (JSONException jSONException) {
                        l.c("TTAD.VideoEventManager", "", jSONException);
                    }
                }
            }
        }
    }

    public static void b(com.bykv.vk.openvk.component.video.api.b.a a2, o.a a3, g g2) {
        if (a2 != null) {
            if (a3 == null) {
                return;
            }
            a.e(a2, a3);
            o o2 = (o)a.get((Object)a2);
            if (o2 == null) {
                return;
            }
            com.bykv.vk.openvk.component.video.api.c.c c2 = o2.d();
            q q2 = o2.e();
            if (c2 != null) {
                if (q2 == null) {
                    return;
                }
                long l2 = a3.a();
                long l3 = a3.c();
                f f2 = new f();
                f2.b(a3.b());
                f2.a(l3);
                f2.a(a3.h());
                int n2 = o2.c();
                JSONObject jSONObject = a.a(q2, o2.b(), n2, c2);
                if (c2.d > 0) {
                    try {
                        jSONObject.put("play_time", c2.d);
                    }
                    catch (JSONException jSONException) {
                        l.c("TTAD.VideoEventManager", "", jSONException);
                    }
                }
                com.bytedance.sdk.openadsdk.b.d.b.a<f> a4 = new com.bytedance.sdk.openadsdk.b.d.b.a<f>(q2, ac.a(q2), jSONObject, f2);
                a4.a(a3.j());
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("duration", l2);
                    jSONObject2.put("percent", a3.f());
                    a.a(a4, "feed_over", jSONObject2, g2);
                }
                catch (JSONException jSONException) {
                    l.c("TTAD.VideoEventManager", "", jSONException);
                }
                a.remove((Object)a2);
            }
        }
    }

    public static void b(com.bytedance.sdk.openadsdk.b.d.b.a<com.bytedance.sdk.openadsdk.b.d.b.l> a2) {
        a.a(a2, "load_video_success");
    }

    private static long c(com.bykv.vk.openvk.component.video.api.c.c c2) {
        long l2 = 0L;
        if (c2 == null) {
            return l2;
        }
        com.bykv.vk.openvk.component.video.api.c.b b2 = c2.k() ? c2.u() : c2.t();
        if (b2 != null) {
            l2 = Double.valueOf((double)(1000.0 * b2.f())).longValue();
        }
        return l2;
    }

    public static void c(com.bykv.vk.openvk.component.video.api.b.a a2, o.a a3) {
        if (a2 != null) {
            if (a3 == null) {
                return;
            }
            o o2 = (o)a.get((Object)a2);
            if (o2 == null) {
                return;
            }
            com.bykv.vk.openvk.component.video.api.c.c c2 = o2.d();
            q q2 = o2.e();
            if (c2 != null) {
                if (q2 == null) {
                    return;
                }
                long l2 = a3.a();
                long l3 = a3.c();
                n n2 = new n(a3.l());
                n2.a(a3.b());
                n2.b(l3);
                int n3 = o2.c();
                JSONObject jSONObject = a.a(q2, o2.b(), n3, c2);
                if (c2.d > 0) {
                    try {
                        jSONObject.put("play_time", c2.d);
                    }
                    catch (JSONException jSONException) {
                        l.c("TTAD.VideoEventManager", "", jSONException);
                    }
                }
                com.bytedance.sdk.openadsdk.b.d.b.a<n> a4 = new com.bytedance.sdk.openadsdk.b.d.b.a<n>(q2, ac.a(q2), jSONObject, n2);
                a4.a(a3.j());
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("duration", l2);
                    jSONObject2.put("percent", a3.f());
                    a.a(a4, "play_error", jSONObject2);
                }
                catch (JSONException jSONException) {
                    l.c("TTAD.VideoEventManager", "", jSONException);
                }
                a.remove((Object)a2);
            }
        }
    }

    public static void c(com.bytedance.sdk.openadsdk.b.d.b.a<j> a2) {
        a.a(a2, "load_video_error");
    }

    private static String d(com.bykv.vk.openvk.component.video.api.c.c c2) {
        return new File(c2.b(), c2.n()).getAbsolutePath();
    }

    public static void d(com.bykv.vk.openvk.component.video.api.b.a a2, o.a a3) {
        if (a2 != null) {
            if (a3 == null) {
                return;
            }
            o o2 = (o)a.get((Object)a2);
            if (o2 == null) {
                return;
            }
            com.bykv.vk.openvk.component.video.api.c.c c2 = o2.d();
            q q2 = o2.e();
            if (c2 != null) {
                if (q2 == null) {
                    return;
                }
                long l2 = a3.a();
                long l3 = a3.c();
                com.bytedance.sdk.openadsdk.b.d.b.b b2 = new com.bytedance.sdk.openadsdk.b.d.b.b();
                b2.a(a3.b());
                b2.b(l3);
                b2.a(a3.d());
                b2.b(a3.e());
                int n2 = o2.c();
                JSONObject jSONObject = a.a(q2, o2.b(), n2, c2);
                com.bytedance.sdk.openadsdk.b.d.b.a<com.bytedance.sdk.openadsdk.b.d.b.b> a4 = new com.bytedance.sdk.openadsdk.b.d.b.a<com.bytedance.sdk.openadsdk.b.d.b.b>(q2, ac.a(q2), jSONObject, b2);
                a4.a(a3.j());
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("duration", l2);
                    jSONObject2.put("percent", a3.f());
                    a.a(a4, "endcard_skip", jSONObject2);
                    return;
                }
                catch (JSONException jSONException) {
                    l.c("TTAD.VideoEventManager", "", jSONException);
                }
            }
        }
    }

    public static void d(com.bytedance.sdk.openadsdk.b.d.b.a<i> a2) {
        a.a(a2, "load_video_cancel");
    }

    public static void e(com.bykv.vk.openvk.component.video.api.b.a a2, o.a a3) {
        if (a2 != null) {
            if (a3 == null) {
                return;
            }
            if (a3.i() <= 0) {
                l.c("TTAD.VideoEventManager", "Cancel log report when buffer count is 0");
                return;
            }
            o o2 = (o)a.get((Object)a2);
            if (o2 == null) {
                return;
            }
            com.bykv.vk.openvk.component.video.api.c.c c2 = o2.d();
            q q2 = o2.e();
            if (c2 != null) {
                if (q2 == null) {
                    return;
                }
                long l2 = a3.c();
                m m2 = new m();
                m2.a(a3.b());
                m2.b(l2);
                m2.a(a3.i());
                int n2 = o2.c();
                JSONObject jSONObject = a.a(q2, o2.b(), n2, c2);
                if (c2.d > 0) {
                    try {
                        jSONObject.put("play_time", c2.d);
                    }
                    catch (JSONException jSONException) {
                        l.c("TTAD.VideoEventManager", "", jSONException);
                    }
                }
                com.bytedance.sdk.openadsdk.b.d.b.a<m> a4 = new com.bytedance.sdk.openadsdk.b.d.b.a<m>(q2, ac.a(q2), jSONObject, m2);
                a4.a(a3.j());
                a.a(a4, "play_buffer");
            }
        }
    }

}


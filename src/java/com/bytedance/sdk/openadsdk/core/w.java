/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.SystemClock
 *  android.text.TextUtils
 *  com.bytedance.sdk.component.f.a
 *  com.bytedance.sdk.component.utils.l
 *  com.bytedance.sdk.component.utils.w
 *  com.bytedance.sdk.openadsdk.AdSlot
 *  com.bytedance.sdk.openadsdk.AdSlot$Builder
 *  com.bytedance.sdk.openadsdk.common.a
 *  com.bytedance.sdk.openadsdk.core.h
 *  com.bytedance.sdk.openadsdk.core.j
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.core.u
 *  com.bytedance.sdk.openadsdk.utils.ad
 *  com.bytedance.sdk.openadsdk.utils.t
 *  com.bytedance.sdk.openadsdk.utils.u
 *  com.com.bytedance.overseas.sdk.b.a
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Deprecated
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.lang.reflect.Method
 *  java.util.HashMap
 *  java.util.Map
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.common.a;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.j;
import com.bytedance.sdk.openadsdk.core.l;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.q;
import com.bytedance.sdk.openadsdk.core.settings.c;
import com.bytedance.sdk.openadsdk.core.settings.e;
import com.bytedance.sdk.openadsdk.core.u;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.bytedance.sdk.openadsdk.utils.ad;
import com.bytedance.sdk.openadsdk.utils.t;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

@Deprecated
public class w
implements u {
    private static final Map<Integer, String> e = new HashMap<Integer, String>(12){
        {
            this.put((Object)1, (Object)"abtest");
            this.put((Object)2, (Object)"user_data");
            this.put((Object)3, (Object)"gaid");
            this.put((Object)4, (Object)"apk-sign");
            this.put((Object)5, (Object)"app_set_id_scope");
            this.put((Object)6, (Object)"app_set_id");
            this.put((Object)7, (Object)"installed_source");
            this.put((Object)8, (Object)"app_running_time");
            this.put((Object)9, (Object)"vendor");
            this.put((Object)10, (Object)"model");
            this.put((Object)11, (Object)"user_agent_device");
            this.put((Object)12, (Object)"user_agent_webview");
            this.put((Object)13, (Object)"sys_compiling_time");
            this.put((Object)14, (Object)"sec_did");
            this.put((Object)15, (Object)"url");
            this.put((Object)16, (Object)"X-Argus");
            this.put((Object)17, (Object)"X-Ladon");
            this.put((Object)18, (Object)"X-Khronos");
            this.put((Object)19, (Object)"X-Gorgon");
            this.put((Object)20, (Object)"pangle_m");
            this.put((Object)21, (Object)"screen_height");
            this.put((Object)22, (Object)"screen_width");
            this.put((Object)23, (Object)"rom_version");
            this.put((Object)24, (Object)"carrier_name");
            this.put((Object)25, (Object)"os_version");
            this.put((Object)26, (Object)"conn_type");
            this.put((Object)27, (Object)"boot");
        }
    };
    boolean a = false;
    boolean b = false;
    String c = "com.union_test.internationad";
    String d = "8025677";
    private int f = 0;

    public u a() {
        com.bytedance.sdk.component.utils.l.b();
        com.bytedance.sdk.component.f.a.a();
        return this;
    }

    public u a(int n2) {
        h.b().e(n2);
        return this;
    }

    public /* synthetic */ u a(String string) {
        return this.d(string);
    }

    public u a(boolean bl) {
        h.b().c(bl);
        return this;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean a(String string, int n2, String string2, String string3, String string4) {
        if (!this.c.equals((Object)o.a().getPackageName())) return false;
        if (!this.d.equals((Object)h.b().d())) {
            return false;
        }
        if (TextUtils.isEmpty((CharSequence)string)) {
            return false;
        }
        Class[] arrclass = new Class[]{String.class, Integer.TYPE, String.class, String.class, String.class};
        Method method = com.bytedance.sdk.component.utils.w.a((String)"com.bytedance.sdk.openadsdk.TTC3Proxy", (String)"verityPlayable", (Class[])arrclass);
        if (method == null) return true;
        try {
            Object[] arrobject = new Object[]{string, n2, string2, string3, string4};
            method.invoke(null, arrobject);
            return true;
        }
        catch (Throwable throwable) {
            com.bytedance.sdk.component.utils.l.b((String)"TTAdManagerImpl", (String)"reward component maybe not exist, pls check", (Throwable)throwable);
        }
        return true;
    }

    public int b() {
        return h.b().g();
    }

    public u b(int n2) {
        h.b().b(n2);
        return this;
    }

    public /* synthetic */ u b(String string) {
        return this.e(string);
    }

    public int c() {
        return h.b().h();
    }

    public u c(int n2) {
        h.b().c(n2);
        return this;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public String c(String string) {
        JSONObject jSONObject;
        ac.j("getBiddingToken");
        com.bytedance.sdk.openadsdk.core.e.c.a();
        jSONObject = new JSONObject();
        try {
            int n2;
            JSONObject jSONObject2 = new JSONObject();
            int n3 = l.e() ? 1 : 0;
            jSONObject2.put("is_init", n3);
            String string2 = o.d().j();
            String string3 = o.d().t();
            if (string2 != null && string3 != null) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("version", (Object)string2);
                jSONObject3.put("param", (Object)string3);
                jSONObject2.put("abtest", (Object)jSONObject3);
            }
            jSONObject2.put("ad_sdk_version", (Object)"5.5.0.9");
            jSONObject2.put("package_name", (Object)ac.e());
            AdSlot adSlot = TextUtils.isEmpty((CharSequence)string) ? null : new AdSlot.Builder().setCodeId(string).build();
            jSONObject2.put("user_data", (Object)q.a(adSlot));
            jSONObject2.put("ts", System.currentTimeMillis() / 1000L);
            if (jSONObject2.toString().getBytes().length <= 2680) {
                e e2 = o.d();
                if (e2.A("gaid")) {
                    jSONObject2.put("gaid", (Object)com.com.bytedance.overseas.sdk.b.a.a().b());
                }
                Context context = o.a();
                jSONObject2.put("apk-sign", (Object)a.g());
                jSONObject2.put("app_set_id_scope", (Object)c.b());
                jSONObject2.put("app_set_id", (Object)c.c());
                jSONObject2.put("installed_source", (Object)c.d());
                jSONObject2.put("app_running_time", (System.currentTimeMillis() - l.a()) / 1000L);
                jSONObject2.put("vendor", (Object)Build.MANUFACTURER);
                jSONObject2.put("model", (Object)Build.MODEL);
                jSONObject2.put("user_agent_device", (Object)ac.b());
                jSONObject2.put("user_agent_webview", (Object)ac.c());
                jSONObject2.put("sys_compiling_time", (Object)j.b((Context)context));
                jSONObject2.put("screen_height", ad.d((Context)context));
                jSONObject2.put("screen_width", ad.c((Context)context));
                jSONObject2.put("rom_version", (Object)t.a());
                jSONObject2.put("carrier_name", (Object)com.bytedance.sdk.openadsdk.utils.u.a());
                jSONObject2.put("os_version", (Object)Build.VERSION.RELEASE);
                jSONObject2.put("conn_type", ac.m(context));
                if (e2.A("boot")) {
                    jSONObject2.put("boot", (Object)String.valueOf((long)(System.currentTimeMillis() - SystemClock.elapsedRealtime())));
                }
                com.bytedance.sdk.openadsdk.core.e.c.a(jSONObject2);
                n2 = e.size();
            } else {
                n2 = 2;
            }
            while (n2 >= 1 && jSONObject2.toString().getBytes().length > 2680) {
                jSONObject2.remove((String)e.get((Object)n2));
                --n2;
            }
            jSONObject = com.bytedance.sdk.component.utils.a.a(jSONObject2);
            while (n2 >= 1 && jSONObject.toString().getBytes().length > 4096) {
                jSONObject2.remove((String)e.get((Object)n2));
                jSONObject = com.bytedance.sdk.component.utils.a.a(jSONObject2);
                --n2;
            }
        }
        catch (Throwable throwable) {}
        if (com.bytedance.sdk.component.utils.l.d()) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("bidding token: ");
            stringBuilder.append((Object)jSONObject);
            stringBuilder.append("\nbidding token length: ");
            stringBuilder.append(jSONObject.toString().getBytes().length);
            com.bytedance.sdk.component.utils.l.c((String)"mssdk", (String)stringBuilder.toString());
        }
        com.bytedance.sdk.openadsdk.b.c.a(string);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("bidding token: ");
        stringBuilder.append((Object)jSONObject);
        com.bytedance.sdk.component.utils.l.b((String)"TTAdManagerImpl", (String)stringBuilder.toString());
        return jSONObject.toString();
    }

    public u d(int n2) {
        h.b().f(n2);
        return this;
    }

    public w d(String string) {
        h.b().a(string);
        return this;
    }

    public String d() {
        return "5.5.0.9";
    }

    public u e(int n2) {
        this.f = n2;
        return this;
    }

    public w e(String string) {
        h.b().b(string);
        return this;
    }

    public String e() {
        return this.c(null);
    }

    public int f() {
        return h.b().t();
    }

    public u f(int n2) {
        h.b().a(n2);
        return this;
    }

    public int g() {
        return this.f;
    }

}


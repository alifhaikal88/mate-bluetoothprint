/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.bytedance.sdk.component.e.a.d.a
 *  com.bytedance.sdk.component.e.a.e.c
 *  com.bytedance.sdk.component.e.a.f
 *  com.bytedance.sdk.component.e.a.g
 *  com.bytedance.sdk.component.e.a.h
 *  com.bytedance.sdk.openadsdk.b.a.a
 *  com.bytedance.sdk.openadsdk.b.a.b
 *  com.bytedance.sdk.openadsdk.b.a.g
 *  com.bytedance.sdk.openadsdk.core.a
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.j.a
 *  com.bytedance.sdk.openadsdk.j.b
 *  com.bytedance.sdk.openadsdk.multipro.a.a
 *  com.bytedance.sdk.openadsdk.utils.aa
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.util.concurrent.Executor
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.b.a;

import android.content.Context;
import com.bytedance.sdk.component.e.a.e.c;
import com.bytedance.sdk.component.e.a.f;
import com.bytedance.sdk.component.e.a.h;
import com.bytedance.sdk.openadsdk.b.a.a;
import com.bytedance.sdk.openadsdk.b.a.b;
import com.bytedance.sdk.openadsdk.b.a.g;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.bytedance.sdk.openadsdk.utils.ac;
import java.util.concurrent.Executor;
import org.json.JSONObject;

public class k
implements f {
    private final String a = "[5509]";

    public com.bytedance.sdk.component.e.a.d.a a(JSONObject jSONObject) {
        return null;
    }

    public String a(String string) {
        return com.bytedance.sdk.component.c.a.b(string, com.bytedance.sdk.openadsdk.core.a.a());
    }

    public void a(boolean bl) {
        a.a((b)a.f, (boolean)bl);
    }

    public void a(final boolean bl, final int n2, final String string, final String string2, long l2) {
        a.a((b)a.c, (boolean)bl, (int)n2, (long)l2);
        com.bytedance.sdk.openadsdk.j.a a2 = new com.bytedance.sdk.openadsdk.j.a(){

            public com.bytedance.sdk.openadsdk.j.a.a getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("success", bl);
                jSONObject.put("url", (Object)string2);
                if (!bl) {
                    jSONObject.put("code", n2);
                    jSONObject.putOpt("msg", (Object)string);
                }
                return com.bytedance.sdk.openadsdk.j.a.b.b().a("track_link_result").b(jSONObject.toString());
            }
        };
        com.bytedance.sdk.openadsdk.j.b.a((String)"track_link_result", (boolean)false, (com.bytedance.sdk.openadsdk.j.a)a2);
    }

    public boolean a() {
        return false;
    }

    public boolean a(Context context) {
        return com.bytedance.sdk.component.utils.o.a(context);
    }

    public String b(String string) {
        return com.bytedance.sdk.component.c.a.a(string, com.bytedance.sdk.openadsdk.core.a.a());
    }

    public boolean b() {
        return false;
    }

    public String c() {
        return "[5509]";
    }

    public boolean d() {
        return true;
    }

    public Executor e() {
        return aa.c();
    }

    public Executor f() {
        return aa.g();
    }

    public int g() {
        return 1;
    }

    public boolean h() {
        return false;
    }

    public boolean i() {
        return true;
    }

    public String j() {
        return ac.c();
    }

    public c k() {
        return new g();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public com.bytedance.sdk.component.e.a.g l() {
        k k2 = this;
        synchronized (k2) {
            return com.bytedance.sdk.openadsdk.multipro.a.a.a((Context)o.a());
        }
    }

    public h m() {
        return null;
    }

    public void n() {
        a.a((b)a.f);
    }

    public boolean o() {
        return BinderPoolService.a;
    }

}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  com.ironsource.sdk.g.c
 *  com.ironsource.sdk.j.a.b
 *  com.ironsource.sdk.j.a.c
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.util.Map
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.ironsource.sdk.controller;

import android.app.Activity;
import android.content.Context;
import com.ironsource.environment.thread.a;
import com.ironsource.sdk.controller.h;
import com.ironsource.sdk.controller.n;
import com.ironsource.sdk.g.d;
import com.ironsource.sdk.j.a.b;
import com.ironsource.sdk.j.a.c;
import com.ironsource.sdk.j.e;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public final class s
implements n {
    final String a;
    private final a b;

    s(String string, a a2) {
        this.b = a2;
        this.a = string;
    }

    private void a(Runnable runnable) {
        a a2 = this.b;
        if (a2 != null) {
            a2.c(runnable);
        }
    }

    @Override
    public final void a(Activity activity) {
    }

    @Override
    public final void a(Context context) {
    }

    @Override
    public final void a(h.b b2, n.a a2) {
        this.a(new Runnable(this, a2, b2){
            private /* synthetic */ n.a a;
            private /* synthetic */ h.b b;
            private /* synthetic */ s c;
            {
                this.c = s2;
                this.a = a2;
                this.b = b2;
            }

            public final void run() {
                try {
                    if (this.a == null) {
                        return;
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("success", false);
                    jSONObject.put("reason", (Object)this.c.a);
                    h.a a2 = new h.a(this.b.b(), jSONObject);
                    this.a.onReceive(a2);
                    return;
                }
                catch (JSONException jSONException) {
                    jSONException.printStackTrace();
                    return;
                }
            }
        });
    }

    @Override
    public final void a(com.ironsource.sdk.g.c c2) {
    }

    @Override
    public final void a(com.ironsource.sdk.g.c c2, Map<String, String> map, b b2) {
        if (b2 != null) {
            this.a(new Runnable(this, b2, map){
                private /* synthetic */ b a;
                private /* synthetic */ Map b;
                private /* synthetic */ s c;
                {
                    this.c = s2;
                    this.a = b2;
                    this.b = map;
                }

                public final void run() {
                    this.a.d((String)this.b.get((Object)"demandSourceName"), this.c.a);
                }
            });
        }
    }

    @Override
    public final void a(com.ironsource.sdk.g.c c2, Map<String, String> map, c c3) {
        if (c3 != null) {
            this.a(new Runnable(this, c3, c2){
                private /* synthetic */ c a;
                private /* synthetic */ com.ironsource.sdk.g.c b;
                private /* synthetic */ s c;
                {
                    this.c = s2;
                    this.a = c2;
                    this.b = c3;
                }

                public final void run() {
                    this.a.b(this.b.b, this.c.a);
                }
            });
        }
    }

    @Override
    public final void a(String string, String string2, com.ironsource.sdk.g.c c2, b b2) {
        if (b2 != null) {
            b2.a(d.e.a, c2.b, this.a);
        }
    }

    @Override
    public final void a(String string, String string2, com.ironsource.sdk.g.c c2, c c3) {
        if (c3 != null) {
            this.a(new Runnable(this, c3, c2){
                private /* synthetic */ c a;
                private /* synthetic */ com.ironsource.sdk.g.c b;
                private /* synthetic */ s c;
                {
                    this.c = s2;
                    this.a = c2;
                    this.b = c3;
                }

                public final void run() {
                    this.a.a(d.e.c, this.b.b, this.c.a);
                }
            });
        }
    }

    @Override
    public final void a(String string, String string2, e e2) {
        if (e2 != null) {
            this.a(new Runnable(this, e2){
                private /* synthetic */ e a;
                private /* synthetic */ s b;
                {
                    this.b = s2;
                    this.a = e2;
                }

                public final void run() {
                    this.a.onGetOWCreditsFailed(this.b.a);
                }
            });
        }
    }

    @Override
    public final void a(String string, String string2, Map<String, String> map, e e2) {
        if (e2 != null) {
            this.a(new Runnable(this, e2){
                private /* synthetic */ e a;
                private /* synthetic */ s b;
                {
                    this.b = s2;
                    this.a = e2;
                }

                public final void run() {
                    this.a.onOfferwallInitFail(this.b.a);
                }
            });
        }
    }

    @Override
    public final void a(Map<String, String> map, e e2) {
        if (e2 != null) {
            this.a(new Runnable(this, e2){
                private /* synthetic */ e a;
                private /* synthetic */ s b;
                {
                    this.b = s2;
                    this.a = e2;
                }

                public final void run() {
                    this.a.onOWShowFail(this.b.a);
                    this.a.onOfferwallInitFail(this.b.a);
                }
            });
        }
    }

    @Override
    public final void a(JSONObject jSONObject) {
    }

    @Override
    public final void b(Context context) {
    }

    @Override
    public final void b(com.ironsource.sdk.g.c c2, Map<String, String> map, c c3) {
        if (c3 != null) {
            this.a(new Runnable(this, c3, c2){
                private /* synthetic */ c a;
                private /* synthetic */ com.ironsource.sdk.g.c b;
                private /* synthetic */ s c;
                {
                    this.c = s2;
                    this.a = c2;
                    this.b = c3;
                }

                public final void run() {
                    this.a.c(this.b.b, this.c.a);
                }
            });
        }
    }

    @Override
    public final void b(JSONObject jSONObject) {
    }

    @Override
    public final d.c c() {
        return d.c.b;
    }

    @Override
    public final void d() {
    }

    @Override
    public final void destroy() {
    }

    @Override
    public final void e() {
    }

    @Override
    public final void f() {
    }

    @Override
    public final void g() {
    }

}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.bytedance.sdk.component.g.h
 *  com.bytedance.sdk.openadsdk.b.a.d
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.b.a;

import android.content.Context;
import com.bytedance.sdk.component.e.a.b;
import com.bytedance.sdk.component.g.h;
import com.bytedance.sdk.openadsdk.b.a.d;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.j.a;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.bytedance.sdk.openadsdk.utils.r;
import org.json.JSONObject;

class l
implements com.bytedance.sdk.openadsdk.j.c.a {
    public static final l a = new l();

    private l() {
    }

    private void a(h h2) {
        if (h2 == null) {
            return;
        }
        if (!aa.f()) {
            aa.b(h2, 5);
            return;
        }
        h2.run();
    }

    @Override
    public void a() {
    }

    @Override
    public void a(a a2) {
        this.a(a2, false);
    }

    @Override
    public void a(final a a2, final boolean bl) {
        this.a(new h("uploadLogEvent"){

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            public void run() {
                try {
                    Object t2 = a2.getLogStats();
                    if (t2 == null) {
                        return;
                    }
                    JSONObject jSONObject = t2.a();
                    com.bytedance.sdk.component.e.a.d.a.a a22 = new com.bytedance.sdk.component.e.a.d.a.a(r.a(), jSONObject);
                    a22.c((byte)0);
                    byte by = bl ? (byte)2 : 3;
                    a22.b(by);
                    a22.a((byte)1);
                    if (b.b()) {
                        d.a((Context)o.a(), (boolean)com.bytedance.sdk.openadsdk.multipro.b.c());
                    }
                    b.a(a22);
                    return;
                }
                catch (Throwable throwable) {}
            }
        });
    }

}


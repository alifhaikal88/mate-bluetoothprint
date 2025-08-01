/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bytedance.sdk.component.g.c
 *  com.bytedance.sdk.openadsdk.j.a
 *  com.bytedance.sdk.openadsdk.j.b
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.j.b;

import com.bytedance.sdk.component.g.c;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.j.b;
import org.json.JSONObject;

public class a
implements c {
    public void a(final com.bytedance.sdk.component.g.b.a a2) {
        b.a();
        b.a((String)"stats_sdk_thread_num", (boolean)false, (com.bytedance.sdk.openadsdk.j.a)new com.bytedance.sdk.openadsdk.j.a(){

            public com.bytedance.sdk.openadsdk.j.a.a getLogStats() throws Exception {
                com.bytedance.sdk.component.g.b.a a22;
                if (o.d().W() && (a22 = a2) != null) {
                    if (a22.a() == null) {
                        return null;
                    }
                    return com.bytedance.sdk.openadsdk.j.a.b.b().a("stats_sdk_thread_num").b(a2.a().toString());
                }
                return null;
            }
        });
    }

}


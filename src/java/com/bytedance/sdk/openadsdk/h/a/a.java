/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.ref.WeakReference
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.h.a;

import com.bytedance.sdk.component.a.d;
import com.bytedance.sdk.component.a.f;
import com.bytedance.sdk.component.a.r;
import com.bytedance.sdk.openadsdk.core.x;
import com.bytedance.sdk.openadsdk.i.c;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

public class a
extends d<JSONObject, JSONObject> {
    private final WeakReference<x> a;

    public a(x x2) {
        this.a = new WeakReference((Object)x2);
    }

    public static void a(r r2, final x x2) {
        r2.a("getNetworkData", new d.b(){

            @Override
            public d a() {
                return new a(x2);
            }
        });
    }

    @Override
    protected void a(JSONObject jSONObject, f f2) throws Exception {
        x x2 = (x)this.a.get();
        if (x2 == null) {
            this.c();
            return;
        }
        x2.a(jSONObject, new c(){});
    }

    @Override
    protected void d() {
    }

}


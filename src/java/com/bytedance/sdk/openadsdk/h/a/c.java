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
import java.lang.ref.WeakReference;
import org.json.JSONObject;

public class c
extends d<JSONObject, JSONObject> {
    private final WeakReference<x> a;

    public c(x x2) {
        this.a = new WeakReference((Object)x2);
    }

    public static void a(r r2, final x x2) {
        r2.a("newClickEvent", new d.b(){

            @Override
            public d a() {
                return new c(x2);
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
        x2.c(jSONObject);
    }

    @Override
    protected void d() {
    }

}


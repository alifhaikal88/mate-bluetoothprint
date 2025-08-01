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
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.x;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

public class b
extends d<JSONObject, JSONObject> {
    private final WeakReference<x> a;

    public b(x x2) {
        this.a = new WeakReference((Object)x2);
    }

    public static void a(r r2, final x x2) {
        r2.a("interstitial_webview_close", new d.b(){

            @Override
            public d a() {
                return new b(x2);
            }
        });
    }

    @Override
    protected void a(JSONObject jSONObject, f f2) throws Exception {
        h.b().q();
        x x2 = (x)this.a.get();
        if (x2 == null) {
            l.e("DoInterstitialWebViewCloseMethod", "invoke error");
            this.c();
            return;
        }
        x2.g();
    }

    @Override
    protected void d() {
    }

}


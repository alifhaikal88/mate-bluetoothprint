/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.lang.ref.WeakReference
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.h.a;

import com.bytedance.sdk.component.a.e;
import com.bytedance.sdk.component.a.f;
import com.bytedance.sdk.component.a.r;
import com.bytedance.sdk.component.widget.SSWebView;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

public class g
extends e<JSONObject, JSONObject> {
    private WeakReference<SSWebView> a;

    public g(SSWebView sSWebView) {
        this.a = new WeakReference((Object)sSWebView);
    }

    public static void a(r r2, SSWebView sSWebView) {
        r2.a("preventTouchEvent", new g(sSWebView));
    }

    @Override
    public JSONObject a(JSONObject jSONObject, f f2) throws Exception {
        JSONObject jSONObject2;
        block4 : {
            SSWebView sSWebView;
            boolean bl;
            jSONObject2 = new JSONObject();
            try {
                bl = jSONObject.optBoolean("isPrevent", false);
                sSWebView = (SSWebView)((Object)this.a.get());
                if (sSWebView == null) break block4;
            }
            catch (Throwable throwable) {
                jSONObject2.put("success", false);
                return jSONObject2;
            }
            sSWebView.setIsPreventTouchEvent(bl);
            jSONObject2.put("success", true);
            return jSONObject2;
        }
        jSONObject2.put("success", false);
        return jSONObject2;
    }
}


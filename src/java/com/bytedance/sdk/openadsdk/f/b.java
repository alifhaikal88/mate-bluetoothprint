/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.SystemClock
 *  android.text.TextUtils
 *  com.bytedance.sdk.component.d.k
 *  com.bytedance.sdk.component.d.o
 *  com.bytedance.sdk.openadsdk.b.b.a
 *  com.bytedance.sdk.openadsdk.core.model.q
 *  com.bytedance.sdk.openadsdk.utils.ac
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.lang.Throwable
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.f;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.d.k;
import com.bytedance.sdk.component.d.o;
import com.bytedance.sdk.openadsdk.b.b.a;
import com.bytedance.sdk.openadsdk.b.c;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.utils.ac;
import org.json.JSONException;
import org.json.JSONObject;

public class b<T>
implements o<T> {
    private final long a = SystemClock.elapsedRealtime();
    private final String b;
    private final o<T> c;
    private final q d;

    public b(q q2, String string2, o<T> o2) {
        this.c = o2;
        this.d = q2;
        this.b = string2;
    }

    public void a(final int n2, final String string2, Throwable throwable) {
        String string3;
        q q2;
        o<T> o2 = this.c;
        if (o2 != null) {
            o2.a(n2, string2, throwable);
        }
        if ((q2 = this.d) != null && !TextUtils.isEmpty((CharSequence)(string3 = ac.a((q)q2)))) {
            final long l2 = SystemClock.elapsedRealtime() - this.a;
            long l3 = System.currentTimeMillis();
            q q3 = this.d;
            a a2 = new a(){

                public void a(JSONObject jSONObject) throws JSONException {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("error_code", n2);
                    jSONObject2.put("error_message", (Object)string2);
                    jSONObject2.put("duration", l2);
                    jSONObject2.put("url", (Object)b.this.b);
                    jSONObject.put("ad_extra_data", (Object)jSONObject2.toString());
                    jSONObject.put("duration", l2);
                }
            };
            c.a(l3, q3, string3, "load_image_error", null, null, a2);
        }
    }

    public void a(k<T> k2) {
        o<T> o2 = this.c;
        if (o2 != null) {
            o2.a(k2);
        }
        final long l2 = SystemClock.elapsedRealtime() - this.a;
        String string2 = ac.a((q)this.d);
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            final int n2 = k2.f() / 1024;
            final int n3 = k2.e();
            long l3 = System.currentTimeMillis();
            q q2 = this.d;
            a a2 = new a(){

                public void a(JSONObject jSONObject) throws JSONException {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("duration", l2);
                    jSONObject2.put("url", (Object)b.this.b);
                    jSONObject2.put("preload_size", n2);
                    jSONObject2.put("local_cache", n3);
                    jSONObject.put("ad_extra_data", (Object)jSONObject2.toString());
                    jSONObject.put("duration", l2);
                }
            };
            c.a(l3, q2, string2, "load_image_success", null, null, a2);
        }
    }

}


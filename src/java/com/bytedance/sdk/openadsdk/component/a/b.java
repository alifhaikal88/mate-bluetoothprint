/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.util.SparseArray
 *  android.view.View
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.Map
 */
package com.bytedance.sdk.openadsdk.component.a;

import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.openadsdk.component.a.a;
import com.bytedance.sdk.openadsdk.component.view.PAGAppOpenAdExpressView;
import com.bytedance.sdk.openadsdk.core.b.c;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.model.t;
import com.bytedance.sdk.openadsdk.core.nativeexpress.f;
import com.bytedance.sdk.openadsdk.core.nativeexpress.g;
import com.com.bytedance.overseas.sdk.a.c;
import com.com.bytedance.overseas.sdk.a.d;
import java.util.HashMap;
import java.util.Map;

public class b {
    public static a a(q q2, Activity activity, com.bytedance.sdk.openadsdk.component.h.a a2) {
        a a3 = new a(activity.getApplicationContext(), q2, "open_ad", 4, a2);
        a3.a(activity.findViewById(16908290));
        a3.b(activity.findViewById(520093713));
        b.a(activity.getApplicationContext(), q2, a3);
        b.a(a3, q2);
        return a3;
    }

    public static g a(q q2, Activity activity, final com.bytedance.sdk.openadsdk.component.h.a a2, PAGAppOpenAdExpressView pAGAppOpenAdExpressView) {
        g g2 = new g(activity.getApplicationContext(), q2, "open_ad", 4){

            @Override
            public void a(View view, float f2, float f3, float f4, float f5, SparseArray<c.a> sparseArray, boolean bl) {
                HashMap hashMap = new HashMap();
                hashMap.put((Object)"duration", (Object)a2.b());
                this.a((Map<String, Object>)hashMap);
                super.a(view, f2, f3, f4, f5, sparseArray, bl);
            }
        };
        g2.a((View)pAGAppOpenAdExpressView);
        b.a(activity.getApplicationContext(), q2, g2);
        b.a(g2, q2);
        return g2;
    }

    private static void a(Context context, q q2, com.bytedance.sdk.openadsdk.core.b.b b2) {
        if (q2 != null && q2.M() == 4) {
            b2.a(d.a(context, q2, "open_ad"));
        }
    }

    public static void a(com.bytedance.sdk.openadsdk.core.b.b b2, q q2) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"click_area", (Object)q2.k());
        String string2 = q.c(q2) ? "video_normal_ad" : "image_normal_ad";
        hashMap.put((Object)"openad_creative_type", (Object)string2);
        int n2 = t.k(q2) ? 3 : 1;
        hashMap.put((Object)"click_scence", (Object)n2);
        b2.a((Map<String, Object>)hashMap);
    }

    public static f b(q q2, Activity activity, final com.bytedance.sdk.openadsdk.component.h.a a2, PAGAppOpenAdExpressView pAGAppOpenAdExpressView) {
        f f2 = new f(activity.getApplicationContext(), q2, "open_ad", 4){

            @Override
            public void a(View view, float f2, float f3, float f4, float f5, SparseArray<c.a> sparseArray, boolean bl) {
                HashMap hashMap = new HashMap();
                hashMap.put((Object)"duration", (Object)a2.b());
                this.a((Map<String, Object>)hashMap);
                super.a(view, f2, f3, f4, f5, sparseArray, bl);
            }
        };
        f2.a((View)pAGAppOpenAdExpressView);
        b.a(activity.getApplicationContext(), q2, f2);
        b.a(f2, q2);
        return f2;
    }

}


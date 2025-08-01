/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.util.SparseArray
 *  android.view.View
 *  com.bytedance.sdk.openadsdk.component.h.a
 *  com.bytedance.sdk.openadsdk.core.b.a
 *  com.bytedance.sdk.openadsdk.core.b.c
 *  com.bytedance.sdk.openadsdk.core.b.c$a
 *  com.bytedance.sdk.openadsdk.n.a.e
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.Map
 */
package com.bytedance.sdk.openadsdk.component.a;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.b.c;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.n.a.e;
import java.util.HashMap;
import java.util.Map;

public class a
extends com.bytedance.sdk.openadsdk.core.b.a {
    private final com.bytedance.sdk.openadsdk.component.h.a a;

    public a(Context context, q q2, String string, int n2, com.bytedance.sdk.openadsdk.component.h.a a2) {
        super(context, q2, string, n2);
        this.a = a2;
    }

    public void a(View view, float f2, float f3, float f4, float f5, SparseArray<c.a> sparseArray, boolean bl) {
        if (view.getTag() == "open_ad_click_button_tag") {
            this.a("click_bar");
        } else {
            this.a("click_material");
        }
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"duration", (Object)this.a.b());
        this.a((Map)hashMap);
        super.a(view, f2, f3, f4, f5, sparseArray, bl);
        e.a((q)this.e, (int)9);
    }
}


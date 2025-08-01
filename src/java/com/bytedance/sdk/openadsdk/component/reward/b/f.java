/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 */
package com.bytedance.sdk.openadsdk.component.reward.b;

import com.bytedance.sdk.openadsdk.component.reward.a.a;
import com.bytedance.sdk.openadsdk.component.reward.b.b;
import com.bytedance.sdk.openadsdk.component.reward.b.c;
import com.bytedance.sdk.openadsdk.component.reward.b.d;
import com.bytedance.sdk.openadsdk.component.reward.b.e;
import com.bytedance.sdk.openadsdk.component.reward.b.g;
import com.bytedance.sdk.openadsdk.component.reward.b.h;
import com.bytedance.sdk.openadsdk.component.reward.b.i;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.model.r;
import com.bytedance.sdk.openadsdk.core.model.t;

public class f {
    public static b a(a a2) {
        q q2 = a2.a;
        if (q2 instanceof r && ((r)q2).bw()) {
            return new e(a2);
        }
        if (t.k(q2)) {
            return new i(a2);
        }
        if (g.c(q2)) {
            return new g(a2);
        }
        if (h.a(q2)) {
            return new h(a2);
        }
        if (i.a(q2)) {
            return new i(a2);
        }
        if (c.a(q2)) {
            return new c(a2);
        }
        return new d(a2);
    }
}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.view.ViewGroup
 */
package com.bytedance.sdk.openadsdk.component.h;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.b.d.b.o;
import com.bytedance.sdk.openadsdk.b.g;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.video.c.a;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.e;

public class b
extends a {
    public b(Context context, ViewGroup viewGroup, q q2) {
        super(context, viewGroup, q2, null);
    }

    public void a(o.a a2) {
        com.bytedance.sdk.openadsdk.b.d.a.a.a(this.f, a2, null);
    }

    @Override
    public void r() {
        o.a a2 = new o.a();
        a2.a(this.e());
        a2.c(this.h());
        a2.b(this.f());
        a2.d(this.g());
        com.bytedance.sdk.openadsdk.b.d.a.a.e(this.f, a2);
    }
}


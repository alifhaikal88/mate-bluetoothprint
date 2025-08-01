/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bytedance.sdk.component.d.b
 *  com.bytedance.sdk.component.d.c.f
 *  com.bytedance.sdk.component.d.f
 *  com.bytedance.sdk.component.d.q
 *  com.bytedance.sdk.component.d.u
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.component.d.d;

import com.bytedance.sdk.component.d.b;
import com.bytedance.sdk.component.d.c.c;
import com.bytedance.sdk.component.d.d.a;
import com.bytedance.sdk.component.d.d.i;
import com.bytedance.sdk.component.d.d.l;
import com.bytedance.sdk.component.d.d.m;
import com.bytedance.sdk.component.d.f;
import com.bytedance.sdk.component.d.q;
import com.bytedance.sdk.component.d.u;

public class j
extends a {
    @Override
    public String a() {
        return "memory_cache";
    }

    @Override
    public void a(c c2) {
        u u2 = c2.k();
        Object object = u2 != u.b && u2 != u.a ? null : c2.r().a(c2.s()).a((Object)c2.e());
        if (object == null) {
            c2.a(new l());
            return;
        }
        c2.a(new m<Object>(object, null, false));
    }
}


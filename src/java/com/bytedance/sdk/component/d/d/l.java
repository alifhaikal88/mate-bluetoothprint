/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bytedance.sdk.component.d.b
 *  com.bytedance.sdk.component.d.c.f
 *  com.bytedance.sdk.component.d.f
 *  com.bytedance.sdk.component.d.r
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.component.d.d;

import com.bytedance.sdk.component.d.b;
import com.bytedance.sdk.component.d.c.c;
import com.bytedance.sdk.component.d.d.a;
import com.bytedance.sdk.component.d.d.i;
import com.bytedance.sdk.component.d.f;
import com.bytedance.sdk.component.d.r;

public class l
extends a {
    @Override
    public String a() {
        return "raw_cache";
    }

    @Override
    public void a(c c2) {
        byte[] arrby = (byte[])c2.r().b(c2.s()).a((Object)c2.i());
        if (arrby == null) {
            c2.a(new com.bytedance.sdk.component.d.d.f());
            return;
        }
        c2.a(new com.bytedance.sdk.component.d.d.b(arrby, null));
    }
}


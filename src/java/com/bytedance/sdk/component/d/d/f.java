/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bytedance.sdk.component.d.b
 *  com.bytedance.sdk.component.d.c
 *  com.bytedance.sdk.component.d.c.f
 *  com.bytedance.sdk.component.d.d.k
 *  com.bytedance.sdk.component.d.f
 *  com.bytedance.sdk.component.d.r
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.component.d.d;

import com.bytedance.sdk.component.d.b;
import com.bytedance.sdk.component.d.c;
import com.bytedance.sdk.component.d.d.a;
import com.bytedance.sdk.component.d.d.i;
import com.bytedance.sdk.component.d.d.k;
import com.bytedance.sdk.component.d.r;

public class f
extends a {
    @Override
    public String a() {
        return "disk_cache";
    }

    @Override
    public void a(com.bytedance.sdk.component.d.c.c c2) {
        String string = c2.i();
        c c3 = c2.r().c(c2.s());
        if (c3 == null) {
            c2.a((i)new k());
            return;
        }
        byte[] arrby = (byte[])c3.a((Object)string);
        if (arrby == null) {
            c2.a((i)new k());
            return;
        }
        c2.a(new com.bytedance.sdk.component.d.d.b(arrby, null));
        c2.r().b(c2.s()).a((Object)string, (Object)arrby);
    }
}


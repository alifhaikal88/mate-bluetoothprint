/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bytedance.sdk.component.d.b
 *  com.bytedance.sdk.component.d.d.k
 *  java.lang.String
 */
package com.bytedance.sdk.component.d.d;

import com.bytedance.sdk.component.d.b;
import com.bytedance.sdk.component.d.c.c;
import com.bytedance.sdk.component.d.d.a;
import com.bytedance.sdk.component.d.d.f;
import com.bytedance.sdk.component.d.d.i;
import com.bytedance.sdk.component.d.d.j;
import com.bytedance.sdk.component.d.d.k;

public class d
extends a {
    @Override
    public String a() {
        return "cache_policy";
    }

    @Override
    public void a(c c2) {
        b b2 = c2.s();
        if (b2 != null) {
            if (b2.c()) {
                c2.a(new j());
                return;
            }
            if (b2.d()) {
                c2.a(new f());
                return;
            }
        }
        c2.a((i)new k());
    }
}


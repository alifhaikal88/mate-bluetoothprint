/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 */
package com.bykv.vk.openvk.preload.a;

import com.bykv.vk.openvk.preload.a.b.h;
import com.bykv.vk.openvk.preload.a.k;
import com.bykv.vk.openvk.preload.a.m;

public final class n
extends k {
    public final h<String, k> a = new h();

    public final void a(String string2, k k2) {
        h<String, k> h2 = this.a;
        if (k2 == null) {
            k2 = m.a;
        }
        h2.put(string2, k2);
    }

    public final boolean equals(Object object) {
        return object == this || object instanceof n && ((n)object).a.equals(this.a);
        {
        }
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}


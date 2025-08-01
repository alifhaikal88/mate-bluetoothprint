/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bykv.vk.openvk.preload.a.d.a
 *  com.bykv.vk.openvk.preload.a.d.c
 *  java.io.IOException
 *  java.lang.Boolean
 *  java.lang.NoSuchFieldError
 *  java.lang.Object
 *  java.lang.String
 */
package com.bykv.vk.openvk.preload.geckox.c;

import com.bykv.vk.openvk.preload.a.d.b;
import com.bykv.vk.openvk.preload.a.d.c;
import com.bykv.vk.openvk.preload.a.o;
import com.bykv.vk.openvk.preload.a.t;
import java.io.IOException;

public final class a
extends t<Boolean> {
    @Override
    public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a a2) throws IOException {
        boolean bl;
        b b2 = a2.f();
        boolean bl2 = 1.a[b2.ordinal()];
        if (bl2 != (bl = true)) {
            if (!bl2) {
                if (bl2) {
                    if (a2.n() == 0) {
                        bl = false;
                    }
                    return bl;
                }
                throw new o("Expected BOOLEAN or NUMBER but was ".concat(String.valueOf((Object)((Object)b2))));
            }
            a2.k();
            return null;
        }
        return a2.j();
    }

    @Override
    public final /* synthetic */ void a(c c2, Object object) throws IOException {
        Boolean bl = (Boolean)object;
        if (bl == null) {
            c2.e();
            return;
        }
        c2.a(bl);
    }

}


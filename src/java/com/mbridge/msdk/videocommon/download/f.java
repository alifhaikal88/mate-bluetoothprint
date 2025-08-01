/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  java.lang.Object
 */
package com.mbridge.msdk.videocommon.download;

import android.content.Context;
import com.mbridge.msdk.foundation.controller.b;

public final class f {
    private com.mbridge.msdk.foundation.same.e.b a;

    private f() {
        if (b.d().g() != null) {
            this.a = new com.mbridge.msdk.foundation.same.e.b(b.d().g());
        }
    }

    public final void a(com.mbridge.msdk.foundation.same.e.a a2) {
        com.mbridge.msdk.foundation.same.e.b b2 = this.a;
        if (b2 != null) {
            b2.a(a2);
        }
    }

    private static final class a {
        public static f a = new f();
    }

}


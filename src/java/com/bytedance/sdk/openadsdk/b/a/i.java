/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.b.a;

import com.bytedance.sdk.component.e.a.e.d;
import com.bytedance.sdk.component.f.b;

class i
implements d {
    private final b a;

    public i(b b2) {
        this.a = b2;
    }

    @Override
    public boolean a() {
        b b2 = this.a;
        if (b2 != null) {
            return b2.f();
        }
        return false;
    }

    @Override
    public int b() {
        b b2 = this.a;
        if (b2 != null) {
            return b2.a();
        }
        return -1;
    }

    @Override
    public String c() {
        b b2 = this.a;
        if (b2 != null) {
            return b2.b();
        }
        return "";
    }
}


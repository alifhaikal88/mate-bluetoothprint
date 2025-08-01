/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.bytedance.sdk.openadsdk.component.h;

import com.bytedance.sdk.component.utils.l;

public final class a {
    private float a;
    private long b;

    public float a() {
        return this.a;
    }

    public void a(float f2) {
        Object[] arrobject = new Object[2];
        arrobject[0] = "open_ad";
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("setTotalTime() called with: time = [");
        stringBuilder.append(f2);
        stringBuilder.append("]");
        arrobject[1] = stringBuilder.toString();
        l.a("OpenAdDisplayStat", arrobject);
        this.a = f2;
    }

    public void a(long l2) {
        this.b = l2;
    }

    public long b() {
        return this.b;
    }
}


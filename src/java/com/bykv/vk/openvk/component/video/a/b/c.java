/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Math
 *  java.lang.Object
 */
package com.bykv.vk.openvk.component.video.a.b;

public class c {
    private final long a;
    private final long b;
    private final long c;

    public long a(int n2) {
        if (n2 <= 0) {
            return this.a;
        }
        return Math.min((long)(this.a + this.b * (long)n2), (long)this.c);
    }
}


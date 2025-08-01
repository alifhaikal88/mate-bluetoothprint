/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.component.e.a.d.b;

public class a {
    final int a;
    final int b;

    a(int n2, int n3, long l2) {
        if (n3 >= n2) {
            this.a = n2;
            this.b = n3;
            return;
        }
        throw new IllegalStateException("atMostBatchSendCount should meet a condition (atMostBatchSendCount >= maxCacheCount)");
    }

    public static a c() {
        return new a(1, 100, 172800000L);
    }

    public static a d() {
        return new a(1, 100, -1L);
    }

    public static a e() {
        return new a(3, 100, 172800000L);
    }

    public int a() {
        return this.a;
    }

    public int b() {
        return this.b;
    }
}


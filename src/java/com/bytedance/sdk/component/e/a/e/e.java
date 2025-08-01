/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Comparable
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.util.UUID
 */
package com.bytedance.sdk.component.e.a.e;

import java.util.UUID;

public abstract class e
implements Comparable<e>,
Runnable {
    private int a = 5;
    private String b;
    private String c;

    public e(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(UUID.randomUUID().toString());
        stringBuilder.append("-");
        stringBuilder.append(String.valueOf((long)System.nanoTime()));
        this.b = stringBuilder.toString();
        this.c = string;
    }

    public int a() {
        return this.a;
    }

    public int a(e e2) {
        if (this.a() < e2.a()) {
            return 1;
        }
        if (this.a() >= e2.a()) {
            return -1;
        }
        return 0;
    }

    public void a(int n2) {
        this.a = n2;
    }

    public /* synthetic */ int compareTo(Object object) {
        return this.a((e)object);
    }
}


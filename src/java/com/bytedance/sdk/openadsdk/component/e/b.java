/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.component.e;

import com.bytedance.sdk.openadsdk.core.model.q;

public class b {
    private int a;
    private int b;
    private q c;
    private int d;
    private String e;
    private boolean f;

    public b(int n2, int n3, int n4, String string) {
        this.a = n2;
        this.b = n3;
        this.d = n4;
        this.e = string;
    }

    public b(int n2, int n3, q q2) {
        this.a = n2;
        this.b = n3;
        this.c = q2;
    }

    public void a(boolean bl) {
        this.f = bl;
    }

    public boolean a() {
        return this.f;
    }

    public int b() {
        return this.a;
    }

    public int c() {
        return this.b;
    }

    public q d() {
        return this.c;
    }

    public int e() {
        return this.d;
    }

    public String f() {
        return this.e;
    }
}


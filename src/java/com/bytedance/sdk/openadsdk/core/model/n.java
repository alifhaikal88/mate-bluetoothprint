/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;

public class n {
    private String a;
    private int b;
    private int c;
    private double d;
    private boolean e;
    private String f;

    public String a() {
        return this.a;
    }

    public void a(int n2) {
        this.b = n2;
    }

    public void a(String string) {
        this.a = string;
    }

    public void a(boolean bl) {
        this.e = bl;
    }

    public int b() {
        return this.b;
    }

    public void b(int n2) {
        this.c = n2;
    }

    public void b(String string) {
        this.f = string;
    }

    public int c() {
        return this.c;
    }

    public double d() {
        return this.d;
    }

    public boolean e() {
        return !TextUtils.isEmpty((CharSequence)this.a) && this.b > 0 && this.c > 0;
    }

    public boolean f() {
        return this.e;
    }

    public String g() {
        return this.f;
    }
}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.sdk.o
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.impl.sdk.d;

import com.applovin.impl.sdk.AppLovinAdBase;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.d.e;
import com.applovin.impl.sdk.d.g;
import com.applovin.impl.sdk.o;

public class d {
    private final o a;
    private final g b;

    public d(AppLovinAdImpl appLovinAdImpl, o o2) {
        if (appLovinAdImpl != null) {
            if (o2 != null) {
                this.a = o2;
                this.b = o2.J();
                return;
            }
            throw new IllegalArgumentException("No sdk specified");
        }
        throw new IllegalArgumentException("No ad specified");
    }

    public static void a(long l2, AppLovinAdBase appLovinAdBase, o o2) {
    }

    public static void a(AppLovinAdBase appLovinAdBase, o o2) {
    }

    public static void a(e e2, AppLovinAdBase appLovinAdBase, o o2) {
    }

    public void a() {
    }

    public void a(long l2) {
    }

    public void b() {
    }

    public void b(long l2) {
    }

    public void c() {
    }

    public void c(long l2) {
    }

    public void d() {
    }

    public void d(long l2) {
    }

    public void e() {
    }

    public void f() {
    }

    public void g() {
    }
}


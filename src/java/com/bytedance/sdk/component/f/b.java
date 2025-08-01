/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.File
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Map
 */
package com.bytedance.sdk.component.f;

import java.io.File;
import java.util.Map;

public class b {
    final int a;
    final String b;
    final Map<String, String> c;
    final String d;
    final long e;
    final long f;
    private File g = null;
    private final boolean h;
    private byte[] i = null;

    public b(boolean bl, int n2, String string, Map<String, String> map, String string2, long l2, long l3) {
        this.h = bl;
        this.a = n2;
        this.b = string;
        this.c = map;
        this.d = string2;
        this.e = l2;
        this.f = l3;
    }

    public int a() {
        return this.a;
    }

    public void a(File file) {
        this.g = file;
    }

    public String b() {
        return this.b;
    }

    public Map<String, String> c() {
        return this.c;
    }

    public String d() {
        return this.d;
    }

    public File e() {
        return this.g;
    }

    public boolean f() {
        return this.h;
    }

    public long g() {
        return this.e - this.f;
    }
}


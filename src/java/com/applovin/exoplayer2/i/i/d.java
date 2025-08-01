/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.applovin.exoplayer2.common.base.Ascii
 *  java.lang.CharSequence
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.HashSet
 *  java.util.Set
 */
package com.applovin.exoplayer2.i.i;

import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public final class d {
    private String a = "";
    private String b = "";
    private Set<String> c = Collections.emptySet();
    private String d = "";
    private String e = null;
    private int f;
    private boolean g = false;
    private int h;
    private boolean i = false;
    private int j = -1;
    private int k = -1;
    private int l = -1;
    private int m = -1;
    private int n = -1;
    private float o;
    private int p = -1;
    private boolean q = false;

    private static int a(int n2, String string, String string2, int n3) {
        if (!string.isEmpty()) {
            int n4 = -1;
            if (n2 == n4) {
                return n2;
            }
            if (string.equals((Object)string2)) {
                n4 = n2 + n3;
            }
            return n4;
        }
        return n2;
    }

    public int a() {
        int n2 = this.l;
        if (n2 == -1 && this.m == -1) {
            return -1;
        }
        int n3 = n2 == 1 ? 1 : 0;
        int n4 = this.m;
        int n5 = 0;
        if (n4 == 1) {
            n5 = 2;
        }
        return n3 | n5;
    }

    public int a(String string, String string2, Set<String> set, String string3) {
        if (this.a.isEmpty() && this.b.isEmpty() && this.c.isEmpty() && this.d.isEmpty()) {
            return (int)TextUtils.isEmpty((CharSequence)string2);
        }
        int n2 = d.a(d.a(d.a(0, this.a, string, 1073741824), this.b, string2, 2), this.d, string3, 4);
        if (n2 != -1) {
            if (!set.containsAll(this.c)) {
                return 0;
            }
            return n2 + 4 * this.c.size();
        }
        return 0;
    }

    public d a(float f2) {
        this.o = f2;
        return this;
    }

    public d a(int n2) {
        this.f = n2;
        this.g = true;
        return this;
    }

    public d a(boolean bl) {
        this.k = bl ? 1 : 0;
        return this;
    }

    public void a(String string) {
        this.a = string;
    }

    public void a(String[] arrstring) {
        this.c = new HashSet((Collection)Arrays.asList((Object[])arrstring));
    }

    public d b(int n2) {
        this.h = n2;
        this.i = true;
        return this;
    }

    public d b(boolean bl) {
        this.l = bl ? 1 : 0;
        return this;
    }

    public void b(String string) {
        this.b = string;
    }

    public boolean b() {
        return this.j == 1;
    }

    public d c(int n2) {
        this.n = n2;
        return this;
    }

    public d c(boolean bl) {
        this.m = bl ? 1 : 0;
        return this;
    }

    public void c(String string) {
        this.d = string;
    }

    public boolean c() {
        return this.k == 1;
    }

    public d d(int n2) {
        this.p = n2;
        return this;
    }

    public d d(String string) {
        String string2 = string == null ? null : Ascii.toLowerCase((String)string);
        this.e = string2;
        return this;
    }

    public d d(boolean bl) {
        this.q = bl;
        return this;
    }

    public String d() {
        return this.e;
    }

    public int e() {
        if (this.g) {
            return this.f;
        }
        throw new IllegalStateException("Font color not defined");
    }

    public boolean f() {
        return this.g;
    }

    public int g() {
        if (this.i) {
            return this.h;
        }
        throw new IllegalStateException("Background color not defined.");
    }

    public boolean h() {
        return this.i;
    }

    public int i() {
        return this.n;
    }

    public float j() {
        return this.o;
    }

    public int k() {
        return this.p;
    }

    public boolean l() {
        return this.q;
    }
}


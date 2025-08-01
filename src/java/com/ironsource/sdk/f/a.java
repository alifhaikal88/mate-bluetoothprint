/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashSet
 */
package com.ironsource.sdk.f;

import android.text.TextUtils;
import java.util.HashSet;

public class a {
    private boolean a = false;
    private HashSet<String> b = new HashSet();
    private String c;
    private String d;
    private boolean e = false;
    private int f;
    private boolean g = true;

    public HashSet<String> a() {
        return this.b;
    }

    public void a(int n2) {
        this.f = n2;
    }

    public void a(String string2) {
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            this.b.add((Object)string2);
        }
    }

    public void a(boolean bl) {
        this.a = bl;
    }

    public void b(String string2) {
        this.c = string2;
    }

    public void b(boolean bl) {
        this.e = bl;
    }

    public boolean b() {
        return this.a;
    }

    public String c() {
        return this.c;
    }

    public void c(String string2) {
        this.d = string2;
    }

    public void c(boolean bl) {
        this.g = bl;
    }

    public String d() {
        return this.d;
    }

    public boolean e() {
        return this.e;
    }

    public int f() {
        return this.f;
    }

    public boolean g() {
        return this.g;
    }

    public static final class a {
        public String a;
        public String b;
        public String c;
    }

}


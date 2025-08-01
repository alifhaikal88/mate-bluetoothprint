/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Map
 *  org.json.JSONObject
 */
package com.bytedance.sdk.component.adexpress.b;

import com.bytedance.sdk.component.adexpress.b.e;
import com.bytedance.sdk.component.adexpress.b.i;
import java.util.Map;
import org.json.JSONObject;

public class m {
    private JSONObject a;
    private e b;
    private String c;
    private i d;
    private int e;
    private String f;
    private String g;
    private String h;
    private boolean i;
    private int j;
    private long k;
    private int l;
    private String m;
    private Map<String, String> n;
    private int o;
    private boolean p;
    private String q;
    private int r;
    private int s;
    private int t;
    private int u;
    private String v;
    private double w;
    private int x;
    private boolean y;

    public m(a a2) {
        this.a = a2.a;
        this.b = a2.b;
        this.c = a2.c;
        this.d = a2.d;
        this.e = a2.e;
        this.f = a2.f;
        this.g = a2.g;
        this.h = a2.h;
        this.i = a2.i;
        this.j = a2.j;
        this.k = a2.k;
        this.l = a2.l;
        this.m = a2.m;
        this.n = a2.n;
        this.o = a2.o;
        this.p = a2.p;
        this.q = a2.q;
        this.r = a2.r;
        this.s = a2.s;
        this.t = a2.t;
        this.u = a2.u;
        this.v = a2.v;
        this.w = a2.w;
        this.x = a2.x;
        this.y = a2.y;
    }

    public boolean a() {
        return this.y;
    }

    public double b() {
        return this.w;
    }

    public JSONObject c() {
        e e2;
        if (this.a == null && (e2 = this.b) != null) {
            this.a = e2.a();
        }
        return this.a;
    }

    public String d() {
        return this.c;
    }

    public i e() {
        return this.d;
    }

    public int f() {
        return this.e;
    }

    public int g() {
        return this.x;
    }

    public boolean h() {
        return this.i;
    }

    public long i() {
        return this.k;
    }

    public int j() {
        return this.l;
    }

    public Map<String, String> k() {
        return this.n;
    }

    public int l() {
        return this.o;
    }

    public boolean m() {
        return this.p;
    }

    public String n() {
        return this.q;
    }

    public int o() {
        return this.r;
    }

    public int p() {
        return this.s;
    }

    public int q() {
        return this.t;
    }

    public int r() {
        return this.u;
    }

    public static class a {
        private JSONObject a;
        private e b;
        private String c;
        private i d;
        private int e;
        private String f;
        private String g;
        private String h;
        private boolean i;
        private int j;
        private long k;
        private int l;
        private String m;
        private Map<String, String> n;
        private int o;
        private boolean p;
        private String q;
        private int r;
        private int s;
        private int t;
        private int u;
        private String v;
        private double w;
        private int x;
        private boolean y = true;

        public a a(double d2) {
            this.w = d2;
            return this;
        }

        public a a(int n2) {
            this.e = n2;
            return this;
        }

        public a a(long l2) {
            this.k = l2;
            return this;
        }

        public a a(e e2) {
            this.b = e2;
            return this;
        }

        public a a(i i2) {
            this.d = i2;
            return this;
        }

        public a a(String string) {
            this.c = string;
            return this;
        }

        public a a(Map<String, String> map) {
            this.n = map;
            return this;
        }

        public a a(boolean bl) {
            this.y = bl;
            return this;
        }

        public m a() {
            return new m(this);
        }

        public a b(int n2) {
            this.j = n2;
            return this;
        }

        public a b(String string) {
            this.f = string;
            return this;
        }

        public a b(boolean bl) {
            this.i = bl;
            return this;
        }

        public a c(int n2) {
            this.l = n2;
            return this;
        }

        public a c(String string) {
            this.g = string;
            return this;
        }

        public a c(boolean bl) {
            this.p = bl;
            return this;
        }

        public a d(int n2) {
            this.o = n2;
            return this;
        }

        public a d(String string) {
            this.h = string;
            return this;
        }

        public a e(int n2) {
            this.x = n2;
            return this;
        }

        public a e(String string) {
            this.q = string;
            return this;
        }
    }

}


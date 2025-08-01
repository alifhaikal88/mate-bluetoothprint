/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.o
 *  java.lang.Boolean
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Arrays
 *  java.util.HashMap
 *  java.util.Map
 *  org.json.JSONObject
 */
package com.applovin.impl.sdk.network;

import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.r;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

public class c<T> {
    private String a;
    private String b;
    private Map<String, String> c;
    private Map<String, String> d;
    private final JSONObject e;
    private String f;
    private final T g;
    private final int h;
    private int i;
    private final int j;
    private final int k;
    private final boolean l;
    private final boolean m;
    private final boolean n;
    private final boolean o;
    private final r.a p;
    private final boolean q;
    private final boolean r;

    protected c(a<T> a2) {
        this.a = a2.b;
        this.b = a2.a;
        this.c = a2.d;
        this.d = a2.e;
        this.e = a2.f;
        this.f = a2.c;
        this.g = a2.g;
        this.h = a2.h;
        this.i = a2.h;
        this.j = a2.i;
        this.k = a2.j;
        this.l = a2.k;
        this.m = a2.l;
        this.n = a2.m;
        this.o = a2.n;
        this.p = a2.q;
        this.q = a2.o;
        this.r = a2.p;
    }

    public static <T> a<T> a(o o2) {
        return new a(o2);
    }

    public String a() {
        return this.a;
    }

    public void a(int n2) {
        this.i = n2;
    }

    public void a(String string2) {
        this.a = string2;
    }

    public String b() {
        return this.b;
    }

    public void b(String string2) {
        this.b = string2;
    }

    public Map<String, String> c() {
        return this.c;
    }

    public Map<String, String> d() {
        return this.d;
    }

    public JSONObject e() {
        return this.e;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof c)) {
            return false;
        }
        c c2 = (c)object;
        String string2 = this.a;
        if (string2 != null ? !string2.equals((Object)c2.a) : c2.a != null) {
            return false;
        }
        Map<String, String> map = this.c;
        if (map != null ? !map.equals(c2.c) : c2.c != null) {
            return false;
        }
        Map<String, String> map2 = this.d;
        if (map2 != null ? !map2.equals(c2.d) : c2.d != null) {
            return false;
        }
        String string3 = this.f;
        if (string3 != null ? !string3.equals((Object)c2.f) : c2.f != null) {
            return false;
        }
        String string4 = this.b;
        if (string4 != null ? !string4.equals((Object)c2.b) : c2.b != null) {
            return false;
        }
        JSONObject jSONObject = this.e;
        if (jSONObject != null ? !jSONObject.equals((Object)c2.e) : c2.e != null) {
            return false;
        }
        T t2 = this.g;
        if (t2 != null ? !t2.equals(c2.g) : c2.g != null) {
            return false;
        }
        if (this.h != c2.h) {
            return false;
        }
        if (this.i != c2.i) {
            return false;
        }
        if (this.j != c2.j) {
            return false;
        }
        if (this.k != c2.k) {
            return false;
        }
        if (this.l != c2.l) {
            return false;
        }
        if (this.m != c2.m) {
            return false;
        }
        if (this.n != c2.n) {
            return false;
        }
        if (this.o != c2.o) {
            return false;
        }
        if (this.p != c2.p) {
            return false;
        }
        if (this.q != c2.q) {
            return false;
        }
        return this.r == c2.r;
    }

    public String f() {
        return this.f;
    }

    public T g() {
        return this.g;
    }

    public int h() {
        return this.i;
    }

    public int hashCode() {
        Map<String, String> map;
        JSONObject jSONObject;
        int n2 = 31 * super.hashCode();
        String string2 = this.a;
        int n3 = string2 != null ? string2.hashCode() : 0;
        int n4 = 31 * (n2 + n3);
        String string3 = this.f;
        int n5 = string3 != null ? string3.hashCode() : 0;
        int n6 = 31 * (n4 + n5);
        String string4 = this.b;
        int n7 = string4 != null ? string4.hashCode() : 0;
        int n8 = 31 * (n6 + n7);
        T t2 = this.g;
        int n9 = 0;
        if (t2 != null) {
            n9 = t2.hashCode();
        }
        int n10 = 31 * (31 * (31 * (31 * (31 * (31 * (31 * (31 * (31 * (31 * (31 * (n8 + n9) + this.h) + this.i) + this.j) + this.k) + this.l) + this.m) + this.n) + this.o) + this.p.a()) + this.q) + this.r;
        Map<String, String> map2 = this.c;
        if (map2 != null) {
            n10 = n10 * 31 + map2.hashCode();
        }
        if ((map = this.d) != null) {
            n10 = n10 * 31 + map.hashCode();
        }
        if ((jSONObject = this.e) != null) {
            char[] arrc = jSONObject.toString().toCharArray();
            Arrays.sort((char[])arrc);
            String string5 = new String(arrc);
            n10 = n10 * 31 + string5.hashCode();
        }
        return n10;
    }

    public int i() {
        return this.h - this.i;
    }

    public int j() {
        return this.j;
    }

    public int k() {
        return this.k;
    }

    public boolean l() {
        return this.l;
    }

    public boolean m() {
        return this.m;
    }

    public boolean n() {
        return this.n;
    }

    public boolean o() {
        return this.o;
    }

    public r.a p() {
        return this.p;
    }

    public boolean q() {
        return this.q;
    }

    public boolean r() {
        return this.r;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("HttpRequest {endpoint=");
        stringBuilder.append(this.a);
        stringBuilder.append(", backupEndpoint=");
        stringBuilder.append(this.f);
        stringBuilder.append(", httpMethod=");
        stringBuilder.append(this.b);
        stringBuilder.append(", httpHeaders=");
        stringBuilder.append(this.d);
        stringBuilder.append(", body=");
        stringBuilder.append((Object)this.e);
        stringBuilder.append(", emptyResponse=");
        stringBuilder.append(this.g);
        stringBuilder.append(", initialRetryAttempts=");
        stringBuilder.append(this.h);
        stringBuilder.append(", retryAttemptsLeft=");
        stringBuilder.append(this.i);
        stringBuilder.append(", timeoutMillis=");
        stringBuilder.append(this.j);
        stringBuilder.append(", retryDelayMillis=");
        stringBuilder.append(this.k);
        stringBuilder.append(", exponentialRetries=");
        stringBuilder.append(this.l);
        stringBuilder.append(", retryOnAllErrors=");
        stringBuilder.append(this.m);
        stringBuilder.append(", retryOnNoConnection=");
        stringBuilder.append(this.n);
        stringBuilder.append(", encodingEnabled=");
        stringBuilder.append(this.o);
        stringBuilder.append(", encodingType=");
        stringBuilder.append((Object)this.p);
        stringBuilder.append(", trackConnectionSpeed=");
        stringBuilder.append(this.q);
        stringBuilder.append(", gzipBodyEncoding=");
        stringBuilder.append(this.r);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    public static class a<T> {
        String a;
        String b;
        String c;
        Map<String, String> d;
        Map<String, String> e;
        JSONObject f;
        T g;
        int h = 1;
        int i;
        int j;
        boolean k;
        boolean l;
        boolean m;
        boolean n;
        boolean o;
        boolean p;
        r.a q;

        public a(o o2) {
            this.i = (Integer)o2.a(b.dv);
            this.j = (Integer)o2.a(b.du);
            this.l = (Boolean)o2.a(b.dt);
            this.m = (Boolean)o2.a(b.dT);
            this.n = (Boolean)o2.a(b.fx);
            this.q = r.a.a((Integer)o2.a(b.fy));
            this.p = (Boolean)o2.a(b.fW);
            this.d = new HashMap();
        }

        public a<T> a(int n2) {
            this.h = n2;
            return this;
        }

        public a<T> a(r.a a2) {
            this.q = a2;
            return this;
        }

        public a<T> a(T t2) {
            this.g = t2;
            return this;
        }

        public a<T> a(String string2) {
            this.b = string2;
            return this;
        }

        public a<T> a(Map<String, String> map) {
            this.d = map;
            return this;
        }

        public a<T> a(JSONObject jSONObject) {
            this.f = jSONObject;
            return this;
        }

        public a<T> a(boolean bl) {
            this.k = bl;
            return this;
        }

        public c<T> a() {
            return new c(this);
        }

        public a<T> b(int n2) {
            this.i = n2;
            return this;
        }

        public a<T> b(String string2) {
            this.a = string2;
            return this;
        }

        public a<T> b(Map<String, String> map) {
            this.e = map;
            return this;
        }

        public a<T> b(boolean bl) {
            this.l = bl;
            return this;
        }

        public a<T> c(int n2) {
            this.j = n2;
            return this;
        }

        public a<T> c(String string2) {
            this.c = string2;
            return this;
        }

        public a<T> c(boolean bl) {
            this.m = bl;
            return this;
        }

        public a<T> d(boolean bl) {
            this.n = bl;
            return this;
        }

        public a<T> e(boolean bl) {
            this.o = bl;
            return this;
        }

        public a<T> f(boolean bl) {
            this.p = bl;
            return this;
        }
    }

}


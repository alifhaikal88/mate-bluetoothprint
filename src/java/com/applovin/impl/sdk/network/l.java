/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.network.c
 *  com.applovin.impl.sdk.network.c$a
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.r
 *  com.applovin.impl.sdk.utils.r$a
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Map
 *  org.json.JSONObject
 */
package com.applovin.impl.sdk.network;

import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.network.c;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.r;
import java.util.Map;
import org.json.JSONObject;

public class l<T>
extends c {
    private String a;
    private boolean b;

    protected l(a a2) {
        super((c.a)a2);
        this.a = a2.r;
        this.b = a2.s;
    }

    public static a b(o o2) {
        return new a(o2);
    }

    public boolean s() {
        return this.a != null;
    }

    public String t() {
        return this.a;
    }

    public boolean u() {
        return this.b;
    }

    public static class a<T>
    extends c.a<T> {
        private String r;
        private boolean s;

        public a(o o2) {
            super(o2);
            this.h = (Integer)o2.a(b.dl);
            this.i = (Integer)o2.a(b.dk);
            this.j = (Integer)o2.a(b.du);
        }

        public /* synthetic */ c.a a(int n2) {
            return this.d(n2);
        }

        public /* synthetic */ c.a a(r.a a2) {
            return this.b(a2);
        }

        public /* synthetic */ c.a a(Object object) {
            return this.b(object);
        }

        public /* synthetic */ c.a a(String string) {
            return this.d(string);
        }

        public /* synthetic */ c.a a(Map map) {
            return this.c((Map<String, String>)map);
        }

        public /* synthetic */ c.a a(JSONObject jSONObject) {
            return this.b(jSONObject);
        }

        public /* synthetic */ c a() {
            return this.b();
        }

        public /* synthetic */ c.a b(int n2) {
            return this.e(n2);
        }

        public /* synthetic */ c.a b(String string) {
            return this.f(string);
        }

        public /* synthetic */ c.a b(Map map) {
            return this.d((Map<String, String>)map);
        }

        public a b(r.a a2) {
            this.q = a2;
            return this;
        }

        public a b(T t2) {
            this.g = t2;
            return this;
        }

        public a b(JSONObject jSONObject) {
            this.f = jSONObject;
            return this;
        }

        public l<T> b() {
            return new l(this);
        }

        public /* synthetic */ c.a c(int n2) {
            return this.f(n2);
        }

        public /* synthetic */ c.a c(String string) {
            return this.e(string);
        }

        public a c(Map<String, String> map) {
            this.d = map;
            return this;
        }

        public /* synthetic */ c.a d(boolean bl) {
            return this.g(bl);
        }

        public a d(int n2) {
            this.h = n2;
            return this;
        }

        public a d(String string) {
            this.b = string;
            return this;
        }

        public a d(Map<String, String> map) {
            this.e = map;
            return this;
        }

        public a e(int n2) {
            this.i = n2;
            return this;
        }

        public a e(String string) {
            this.c = string;
            return this;
        }

        public /* synthetic */ c.a f(boolean bl) {
            return this.h(bl);
        }

        public a f(int n2) {
            this.j = n2;
            return this;
        }

        public a f(String string) {
            this.a = string;
            return this;
        }

        public a g(String string) {
            this.r = string;
            return this;
        }

        public a g(boolean bl) {
            this.n = bl;
            return this;
        }

        public a h(boolean bl) {
            this.p = bl;
            return this;
        }

        public a i(boolean bl) {
            this.s = bl;
            return this;
        }
    }

}


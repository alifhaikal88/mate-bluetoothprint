/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bytedance.sdk.component.b.a.j
 *  com.bytedance.sdk.component.b.a.m
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 */
package com.bytedance.sdk.component.b.a;

import com.bytedance.sdk.component.b.a.g;
import com.bytedance.sdk.component.b.a.j;
import com.bytedance.sdk.component.b.a.m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public abstract class l {
    public j a;

    public abstract Object a();

    public void a(j j2) {
        this.a = j2;
    }

    public abstract g b();

    public abstract String c();

    public abstract Map<String, List<String>> d();

    public abstract com.bytedance.sdk.component.b.a.a e();

    public m f() {
        return null;
    }

    public a g() {
        return new a(this);
    }

    public static class a {
        com.bytedance.sdk.component.b.a.a a;
        Map<String, List<String>> b;
        g c;
        String d;
        Object e;
        m f;

        public a() {
            this.b = new HashMap();
        }

        a(l l2) {
            this.c = l2.b();
            this.d = l2.c();
            this.b = l2.d();
            this.e = l2.a();
            this.f = l2.f();
            this.a = l2.e();
        }

        private a a(String string2, m m2) {
            this.d = string2;
            this.f = m2;
            return this;
        }

        public a a() {
            return this.a("GET", (m)null);
        }

        public a a(com.bytedance.sdk.component.b.a.a a2) {
            this.a = a2;
            return this;
        }

        public a a(g g2) {
            this.c = g2;
            return this;
        }

        public a a(m m2) {
            return this.a("POST", m2);
        }

        public a a(Object object) {
            this.e = object;
            return this;
        }

        public a a(String string2) {
            return this.a(g.c(string2));
        }

        public a a(String string2, String string3) {
            return this.b(string2, string3);
        }

        public a b(String string2, String string3) {
            if (!this.b.containsKey((Object)string2)) {
                this.b.put((Object)string2, (Object)new ArrayList());
            }
            ((List)this.b.get((Object)string2)).add((Object)string3);
            return this;
        }

        public l b() {
            return new l(){

                @Override
                public Object a() {
                    return a.this.e;
                }

                @Override
                public g b() {
                    return a.this.c;
                }

                @Override
                public String c() {
                    return a.this.d;
                }

                public Map d() {
                    return a.this.b;
                }

                @Override
                public com.bytedance.sdk.component.b.a.a e() {
                    return a.this.a;
                }

                @Override
                public m f() {
                    return a.this.f;
                }

                public String toString() {
                    return "";
                }
            };
        }

    }

}


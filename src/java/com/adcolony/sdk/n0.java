/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.adcolony.sdk.c0
 *  com.adcolony.sdk.f1
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.List
 *  java.util.Map
 *  org.json.JSONException
 */
package com.adcolony.sdk;

import com.adcolony.sdk.c0;
import com.adcolony.sdk.e1;
import com.adcolony.sdk.f1;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONException;

class n0 {
    private final int a;
    private final List<a> b = new ArrayList();

    n0(f1 f12) throws JSONException {
        this.a = f12.b("version");
        for (f1 f13 : c0.b((e1)f12.c("streams"))) {
            this.b.add((Object)new a(f13));
        }
    }

    static n0 a(f1 f12) {
        try {
            n0 n02 = new n0(f12);
            return n02;
        }
        catch (JSONException jSONException) {
            return null;
        }
    }

    a a(String string) {
        if (string.isEmpty()) {
            return null;
        }
        for (a a2 : this.b) {
            String[] arrstring = a2.d;
            int n2 = arrstring.length;
            int n3 = 0;
            for (int i2 = 0; i2 < n2; ++i2) {
                if (!string.equals((Object)arrstring[i2])) continue;
                return a2;
            }
            String[] arrstring2 = a2.e;
            int n4 = arrstring2.length;
            while (n3 < n4) {
                if (string.equals((Object)arrstring2[n3])) {
                    return a2;
                }
                ++n3;
            }
        }
        return null;
    }

    List<a> a() {
        return this.b;
    }

    int b() {
        return this.a;
    }

    static class a {
        private final String a;
        private final String b;
        private final int c;
        private final String[] d;
        private final String[] e;
        private final List<b> f = new ArrayList();
        private final List<c> g = new ArrayList();
        private final d h;
        private final Map<String, String> i;

        a(f1 f12) throws JSONException {
            this.a = f12.e("stream");
            this.b = f12.e("table_name");
            this.c = f12.a("max_rows", 10000);
            e1 e12 = f12.l("event_types");
            int n2 = 0;
            String[] arrstring = e12 != null ? c0.a((e1)e12) : new String[0];
            this.d = arrstring;
            e1 e13 = f12.l("request_types");
            String[] arrstring2 = e13 != null ? c0.a((e1)e13) : new String[0];
            this.e = arrstring2;
            for (f1 f13 : c0.b((e1)f12.c("columns"))) {
                this.f.add((Object)new b(f13));
            }
            f1[] arrf1 = c0.b((e1)f12.c("indexes"));
            int n3 = arrf1.length;
            while (n2 < n3) {
                f1 f14 = arrf1[n2];
                this.g.add((Object)new c(f14, this.b));
                ++n2;
            }
            f1 f15 = f12.n("ttl");
            d d2 = f15 != null ? new d(f15) : null;
            this.h = d2;
            this.i = f12.m("queries").f();
        }

        List<b> a() {
            return this.f;
        }

        List<c> b() {
            return this.g;
        }

        int c() {
            return this.c;
        }

        String d() {
            return this.a;
        }

        Map<String, String> e() {
            return this.i;
        }

        String f() {
            return this.b;
        }

        d g() {
            return this.h;
        }
    }

    static class b {
        private final String a;
        private final String b;
        private final Object c;

        b(f1 f12) throws JSONException {
            this.a = f12.e("name");
            this.b = f12.e("type");
            this.c = f12.o("default");
        }

        Object a() {
            return this.c;
        }

        String b() {
            return this.a;
        }

        String c() {
            return this.b;
        }
    }

    static class c {
        private final String a;
        private final String[] b;

        c(f1 f12, String string) throws JSONException {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string);
            stringBuilder.append("_");
            stringBuilder.append(f12.e("name"));
            this.a = stringBuilder.toString();
            this.b = c0.a((e1)f12.c("columns"));
        }

        String[] a() {
            return this.b;
        }

        String b() {
            return this.a;
        }
    }

    static class d {
        private final long a;
        private final String b;

        d(f1 f12) throws JSONException {
            this.a = f12.d("seconds");
            this.b = f12.e("column");
        }

        String a() {
            return this.b;
        }

        long b() {
            return this.a;
        }
    }

}


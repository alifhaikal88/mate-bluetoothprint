/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.List
 *  org.json.JSONArray
 */
package com.applovin.impl.mediation.b;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;

public class a {
    private final String a;
    private final String b;
    private final String c;
    private final String d;
    private final String e;
    private final int f;
    private final int g;
    private final String h;
    private final JSONArray i;
    private final List<String> j;
    private final List<String> k;

    a(String string2, String string3, String string4, String string5, String string6, int n2, int n3, String string7, JSONArray jSONArray, List<String> list, List<String> list2) {
        this.a = string2;
        this.b = string3;
        this.c = string4;
        this.d = string5;
        this.e = string6;
        this.f = n2;
        this.g = n3;
        this.h = string7;
        this.i = jSONArray;
        this.j = list;
        this.k = list2;
    }

    public static a a() {
        return new a();
    }

    private static String t() {
        return "";
    }

    private static String u() {
        return "";
    }

    private static String v() {
        return "";
    }

    private static String w() {
        return "";
    }

    private static JSONArray x() {
        return new JSONArray();
    }

    private static List<String> y() {
        return new ArrayList();
    }

    private static List<String> z() {
        return new ArrayList();
    }

    public String b() {
        return this.a;
    }

    public String c() {
        return this.b;
    }

    public String d() {
        return this.c;
    }

    public String e() {
        return this.d;
    }

    public String f() {
        return this.e;
    }

    public int g() {
        return this.f;
    }

    public int h() {
        return this.g;
    }

    public String i() {
        return this.h;
    }

    public JSONArray j() {
        return this.i;
    }

    public List<String> k() {
        return this.j;
    }

    public List<String> l() {
        return this.k;
    }

    public static class a {
        private boolean a;
        private String b;
        private boolean c;
        private String d;
        private boolean e;
        private String f;
        private boolean g;
        private String h;
        private String i;
        private int j;
        private int k;
        private String l;
        private boolean m;
        private JSONArray n;
        private boolean o;
        private List<String> p;
        private boolean q;
        private List<String> r;

        a() {
        }

        public a a(int n2) {
            this.j = n2;
            return this;
        }

        public a a(String string2) {
            this.b = string2;
            this.a = true;
            return this;
        }

        public a a(List<String> list) {
            this.p = list;
            this.o = true;
            return this;
        }

        public a a(JSONArray jSONArray) {
            this.n = jSONArray;
            this.m = true;
            return this;
        }

        public a a() {
            String string2 = this.b;
            if (!this.a) {
                string2 = a.t();
            }
            String string3 = string2;
            String string4 = this.d;
            if (!this.c) {
                string4 = a.u();
            }
            String string5 = string4;
            String string6 = this.f;
            if (!this.e) {
                string6 = a.v();
            }
            String string7 = string6;
            String string8 = this.h;
            if (!this.g) {
                string8 = a.w();
            }
            String string9 = string8;
            JSONArray jSONArray = this.n;
            if (!this.m) {
                jSONArray = a.x();
            }
            JSONArray jSONArray2 = jSONArray;
            List list = this.p;
            if (!this.o) {
                list = a.y();
            }
            List list2 = list;
            List list3 = this.r;
            if (!this.q) {
                list3 = a.z();
            }
            List list4 = list3;
            a a2 = new a(string3, string5, string7, string9, this.i, this.j, this.k, this.l, jSONArray2, (List<String>)list2, (List<String>)list4);
            return a2;
        }

        public a b(int n2) {
            this.k = n2;
            return this;
        }

        public a b(String string2) {
            this.d = string2;
            this.c = true;
            return this;
        }

        public a b(List<String> list) {
            this.r = list;
            this.q = true;
            return this;
        }

        public a c(String string2) {
            this.f = string2;
            this.e = true;
            return this;
        }

        public a d(String string2) {
            this.h = string2;
            this.g = true;
            return this;
        }

        public a e(String string2) {
            this.i = string2;
            return this;
        }

        public a f(String string2) {
            this.l = string2;
            return this;
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("OpenRtbAdConfiguration.Builder(version$value=");
            stringBuilder.append(this.b);
            stringBuilder.append(", title$value=");
            stringBuilder.append(this.d);
            stringBuilder.append(", advertiser$value=");
            stringBuilder.append(this.f);
            stringBuilder.append(", body$value=");
            stringBuilder.append(this.h);
            stringBuilder.append(", mainImageUrl=");
            stringBuilder.append(this.i);
            stringBuilder.append(", mainImageWidth=");
            stringBuilder.append(this.j);
            stringBuilder.append(", mainImageHeight=");
            stringBuilder.append(this.k);
            stringBuilder.append(", clickDestinationUrl=");
            stringBuilder.append(this.l);
            stringBuilder.append(", clickTrackingUrls$value=");
            stringBuilder.append((Object)this.n);
            stringBuilder.append(", jsTrackers$value=");
            stringBuilder.append(this.p);
            stringBuilder.append(", impressionUrls$value=");
            stringBuilder.append(this.r);
            stringBuilder.append(")");
            return stringBuilder.toString();
        }
    }

}


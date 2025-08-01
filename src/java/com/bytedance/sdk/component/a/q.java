/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.bytedance.sdk.component.a;

import android.text.TextUtils;

public class q {
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;

    private q(a a2) {
        this.b = a2.a;
        this.c = a2.b;
        this.d = a2.c;
        this.e = a2.d;
        this.f = a2.e;
        this.g = a2.f;
        this.a = 1;
        this.h = a2.g;
    }

    private q(String string2, int n2) {
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = string2;
        this.g = null;
        this.a = n2;
        this.h = null;
    }

    public static a a() {
        return new a();
    }

    public static q a(String string2, int n2) {
        return new q(string2, n2);
    }

    public static boolean a(q q2) {
        int n2 = 1;
        if (q2 != null && q2.a == n2 && !TextUtils.isEmpty((CharSequence)q2.d)) {
            if (TextUtils.isEmpty((CharSequence)q2.e)) {
                return n2;
            }
            n2 = 0;
        }
        return n2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("methodName: ");
        stringBuilder.append(this.d);
        stringBuilder.append(", params: ");
        stringBuilder.append(this.e);
        stringBuilder.append(", callbackId: ");
        stringBuilder.append(this.f);
        stringBuilder.append(", type: ");
        stringBuilder.append(this.c);
        stringBuilder.append(", version: ");
        stringBuilder.append(this.b);
        stringBuilder.append(", ");
        return stringBuilder.toString();
    }

    public static final class a {
        private String a;
        private String b;
        private String c;
        private String d;
        private String e;
        private String f;
        private String g;

        private a() {
        }

        public a a(String string2) {
            this.a = string2;
            return this;
        }

        public q a() {
            return new q(this);
        }

        public a b(String string2) {
            this.b = string2;
            return this;
        }

        public a c(String string2) {
            this.c = string2;
            return this;
        }

        public a d(String string2) {
            this.d = string2;
            return this;
        }

        public a e(String string2) {
            this.e = string2;
            return this;
        }

        public a f(String string2) {
            this.f = string2;
            return this;
        }

        public a g(String string2) {
            this.g = string2;
            return this;
        }
    }

}


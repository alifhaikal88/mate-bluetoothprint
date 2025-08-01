/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.adcolony.sdk.g0
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.adcolony.sdk;

import com.adcolony.sdk.g0;

class e0 {
    static e0 c;
    static e0 d;
    static e0 e;
    static e0 f;
    static e0 g;
    static e0 h;
    static e0 i;
    private final int a;
    private final boolean b;

    static {
        new e0(3, false);
        c = new e0(3, true);
        d = new e0(2, false);
        e = new e0(2, true);
        f = new e0(1, false);
        g = new e0(1, true);
        h = new e0(0, false);
        i = new e0(0, true);
    }

    e0(int n2, boolean bl) {
        this.a = n2;
        this.b = bl;
    }

    private void a(String string) {
        com.adcolony.sdk.a.b().q().a(this.a, string, this.b);
    }

    static class a {
        StringBuilder a = new StringBuilder();

        a() {
        }

        a a(int n2) {
            this.a.append(n2);
            return this;
        }

        a a(Object object) {
            if (object != null) {
                this.a.append(object.toString());
                return this;
            }
            this.a.append("null");
            return this;
        }

        a a(String string) {
            this.a.append(string);
            return this;
        }

        void a(e0 e02) {
            e02.a(this.a.toString());
        }
    }

}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.mediation.debugger.b.c.b
 *  java.lang.Class
 *  java.lang.Comparable
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.impl.mediation.debugger.b.a;

import com.applovin.impl.mediation.debugger.b.c.b;

public class c
implements Comparable<c> {
    private final String a;
    private final String b;
    private final boolean c;
    private final b d;

    c(String string2, String string3, boolean bl, b b2) {
        this.a = string2;
        this.b = string3;
        this.c = bl;
        this.d = b2;
    }

    public int a(c c2) {
        return this.b.compareToIgnoreCase(c2.b);
    }

    public String a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public b c() {
        return this.d;
    }

    public /* synthetic */ int compareTo(Object object) {
        return this.a((c)object);
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object != null) {
            if (this.getClass() != object.getClass()) {
                return false;
            }
            c c2 = (c)object;
            String string2 = this.a;
            if (string2 != null ? !string2.equals((Object)c2.a) : c2.a != null) {
                return false;
            }
            String string3 = this.b;
            if (string3 != null ? !string3.equals((Object)c2.b) : c2.b != null) {
                return false;
            }
            return this.c == c2.c;
        }
        return false;
    }

    public int hashCode() {
        String string2 = this.a;
        int n2 = string2 != null ? string2.hashCode() : 0;
        int n3 = n2 * 31;
        String string3 = this.b;
        int n4 = 0;
        if (string3 != null) {
            n4 = string3.hashCode();
        }
        return 31 * (n3 + n4) + this.c;
    }
}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.applovin.impl.mediation.debugger.b.b;

public class b {
    private final String a;
    private final String b;
    private final String c;
    private final String d;
    private final String e;
    private final int f;
    private final boolean g;

    public b(String string2) {
        this(string2, -1);
    }

    public b(String string2, int n2) {
        this.e = string2;
        this.f = n2;
        String[] arrstring = string2.split(",");
        boolean bl = arrstring.length == 3 || arrstring.length == 4;
        this.g = bl;
        String string3 = "";
        if (bl) {
            this.a = this.a(arrstring[0]);
            this.b = this.a(arrstring[1]);
            this.c = this.a(arrstring[2]);
            if (arrstring.length == 4) {
                string3 = this.a(arrstring[3]);
            }
            this.d = string3;
            return;
        }
        this.a = string3;
        this.b = string3;
        this.c = string3;
        this.d = string3;
    }

    private String a(String string2) {
        return string2.replace('\u00ad', ' ').trim();
    }

    public boolean a() {
        return this.a.equals((Object)"applovin.com");
    }

    protected boolean a(Object object) {
        return object instanceof b;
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

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof b)) {
            return false;
        }
        b b2 = (b)object;
        if (!b2.a(this)) {
            return false;
        }
        String string2 = this.b();
        String string3 = b2.b();
        if (string2 == null ? string3 != null : !string2.equals((Object)string3)) {
            return false;
        }
        String string4 = this.c();
        String string5 = b2.c();
        if (string4 == null ? string5 != null : !string4.equals((Object)string5)) {
            return false;
        }
        String string6 = this.d();
        String string7 = b2.d();
        if (string6 == null ? string7 != null : !string6.equals((Object)string7)) {
            return false;
        }
        String string8 = this.e();
        String string9 = b2.e();
        return !(string8 == null ? string9 != null : !string8.equals((Object)string9));
    }

    public String f() {
        return this.e;
    }

    public int g() {
        return this.f;
    }

    public boolean h() {
        return this.g;
    }

    public int hashCode() {
        String string2 = this.b();
        int n2 = 43;
        int n3 = string2 == null ? 43 : string2.hashCode();
        int n4 = n3 + 59;
        String string3 = this.c();
        int n5 = n4 * 59;
        int n6 = string3 == null ? 43 : string3.hashCode();
        int n7 = n5 + n6;
        String string4 = this.d();
        int n8 = n7 * 59;
        int n9 = string4 == null ? 43 : string4.hashCode();
        int n10 = n8 + n9;
        String string5 = this.e();
        int n11 = n10 * 59;
        if (string5 != null) {
            n2 = string5.hashCode();
        }
        return n11 + n2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AppAdsTxtEntry(domainName=");
        stringBuilder.append(this.b());
        stringBuilder.append(", publisherId=");
        stringBuilder.append(this.c());
        stringBuilder.append(", relationship=");
        stringBuilder.append(this.d());
        stringBuilder.append(", certificateAuthorityId=");
        stringBuilder.append(this.e());
        stringBuilder.append(", rawValue=");
        stringBuilder.append(this.f());
        stringBuilder.append(", rowNumber=");
        stringBuilder.append(this.g());
        stringBuilder.append(", valid=");
        stringBuilder.append(this.h());
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}


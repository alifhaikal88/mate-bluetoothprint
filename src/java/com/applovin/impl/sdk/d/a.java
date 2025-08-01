/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Map
 */
package com.applovin.impl.sdk.d;

import java.util.Map;

public class a {
    private final String a;
    private final String b;
    private final Map<String, String> c;
    private final boolean d;

    public a(String string2, String string3) {
        this(string2, string3, null, false);
    }

    public a(String string2, String string3, Map<String, String> map, boolean bl) {
        this.a = string2;
        this.b = string3;
        this.c = map;
        this.d = bl;
    }

    public String a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public Map<String, String> c() {
        return this.c;
    }

    public boolean d() {
        return this.d;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AdEventPostback{url='");
        stringBuilder.append(this.a);
        stringBuilder.append('\'');
        stringBuilder.append(", backupUrl='");
        stringBuilder.append(this.b);
        stringBuilder.append('\'');
        stringBuilder.append(", headers='");
        stringBuilder.append(this.c);
        stringBuilder.append('\'');
        stringBuilder.append(", shouldFireInWebView='");
        stringBuilder.append(this.d);
        stringBuilder.append('\'');
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}


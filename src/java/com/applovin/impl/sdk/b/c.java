/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Map
 */
package com.applovin.impl.sdk.b;

import java.util.Map;

public class c {
    private final String a;
    private Map<String, String> b;

    private c(String string2, Map<String, String> map) {
        this.a = string2;
        this.b = map;
    }

    public static c a(String string2) {
        return c.a(string2, null);
    }

    public static c a(String string2, Map<String, String> map) {
        return new c(string2, map);
    }

    public Map<String, String> a() {
        return this.b;
    }

    public String b() {
        return this.a;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PendingReward{result='");
        stringBuilder.append(this.a);
        stringBuilder.append('\'');
        stringBuilder.append("params='");
        stringBuilder.append(this.b);
        stringBuilder.append('\'');
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}


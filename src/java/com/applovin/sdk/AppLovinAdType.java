/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Locale
 */
package com.applovin.sdk;

import java.util.Locale;

public class AppLovinAdType {
    public static final AppLovinAdType AUTO_INCENTIVIZED;
    public static final AppLovinAdType INCENTIVIZED;
    public static final AppLovinAdType NATIVE;
    public static final AppLovinAdType REGULAR;
    private final String a;

    static {
        REGULAR = new AppLovinAdType("REGULAR");
        INCENTIVIZED = new AppLovinAdType("VIDEOA");
        AUTO_INCENTIVIZED = new AppLovinAdType("AUTOREW");
        NATIVE = new AppLovinAdType("NATIVE");
    }

    private AppLovinAdType(String string2) {
        this.a = string2;
    }

    public static AppLovinAdType fromString(String string2) {
        if ("REGULAR".equalsIgnoreCase(string2)) {
            return REGULAR;
        }
        if ("VIDEOA".equalsIgnoreCase(string2)) {
            return INCENTIVIZED;
        }
        if ("AUTOREW".equalsIgnoreCase(string2)) {
            return AUTO_INCENTIVIZED;
        }
        if ("NATIVE".equalsIgnoreCase(string2)) {
            return NATIVE;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unknown Ad Type: ");
        stringBuilder.append(string2);
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    public String getLabel() {
        return this.a.toUpperCase(Locale.ENGLISH);
    }

    public String toString() {
        return this.getLabel();
    }
}


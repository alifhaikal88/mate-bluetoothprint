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

public class AppLovinAdSize {
    public static final AppLovinAdSize BANNER = new AppLovinAdSize(-1, 50, "BANNER");
    public static final AppLovinAdSize CROSS_PROMO;
    public static final AppLovinAdSize INTERSTITIAL;
    public static final AppLovinAdSize LEADER;
    public static final AppLovinAdSize MREC;
    public static final AppLovinAdSize NATIVE;
    public static final int SPAN = -1;
    private final String a;
    private final int b;
    private final int c;

    static {
        LEADER = new AppLovinAdSize(-1, 90, "LEADER");
        MREC = new AppLovinAdSize(300, 250, "MREC");
        INTERSTITIAL = new AppLovinAdSize(-1, -1, "INTER");
        CROSS_PROMO = new AppLovinAdSize(-1, -1, "XPROMO");
        NATIVE = new AppLovinAdSize(-1, -1, "NATIVE");
    }

    private AppLovinAdSize(int n2, int n3, String string) {
        this.b = n2;
        this.c = n3;
        this.a = string;
    }

    public static AppLovinAdSize fromString(String string) {
        if ("BANNER".equalsIgnoreCase(string)) {
            return BANNER;
        }
        if ("MREC".equalsIgnoreCase(string)) {
            return MREC;
        }
        if ("LEADER".equalsIgnoreCase(string)) {
            return LEADER;
        }
        if (!"INTERSTITIAL".equalsIgnoreCase(string) && !"INTER".equalsIgnoreCase(string)) {
            if ("XPROMO".equalsIgnoreCase(string)) {
                return CROSS_PROMO;
            }
            if ("NATIVE".equalsIgnoreCase(string)) {
                return NATIVE;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unknown Ad Size: ");
            stringBuilder.append(string);
            throw new IllegalArgumentException(stringBuilder.toString());
        }
        return INTERSTITIAL;
    }

    public int getHeight() {
        return this.c;
    }

    public String getLabel() {
        return this.a.toUpperCase(Locale.ENGLISH);
    }

    public int getWidth() {
        return this.b;
    }

    public String toString() {
        return this.getLabel();
    }
}


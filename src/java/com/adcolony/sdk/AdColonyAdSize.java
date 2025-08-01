/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 */
package com.adcolony.sdk;

public class AdColonyAdSize {
    public static final AdColonyAdSize BANNER;
    public static final AdColonyAdSize LEADERBOARD;
    public static final AdColonyAdSize MEDIUM_RECTANGLE;
    public static final AdColonyAdSize SKYSCRAPER;
    int a;
    int b;

    static {
        MEDIUM_RECTANGLE = new AdColonyAdSize(300, 250);
        BANNER = new AdColonyAdSize(320, 50);
        LEADERBOARD = new AdColonyAdSize(728, 90);
        SKYSCRAPER = new AdColonyAdSize(160, 600);
    }

    public AdColonyAdSize(int n2, int n3) {
        this.a = n2;
        this.b = n3;
    }

    public int getHeight() {
        return this.b;
    }

    public int getWidth() {
        return this.a;
    }
}


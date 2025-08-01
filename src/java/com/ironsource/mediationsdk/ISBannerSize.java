/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 */
package com.ironsource.mediationsdk;

import com.ironsource.mediationsdk.n;

public class ISBannerSize {
    public static final ISBannerSize BANNER = n.a("BANNER", 320, 50);
    public static final ISBannerSize LARGE = n.a("LARGE", 320, 90);
    public static final ISBannerSize RECTANGLE = n.a("RECTANGLE", 300, 250);
    public static final ISBannerSize SMART;
    protected static final ISBannerSize a;
    private final int b;
    private final int c;
    private final String d;
    private boolean e;

    static {
        a = n.a();
        SMART = n.a("SMART", 0, 0);
    }

    public ISBannerSize(int n2, int n3) {
        this("CUSTOM", n2, n3);
    }

    public ISBannerSize(String string, int n2, int n3) {
        this.d = string;
        this.b = n2;
        this.c = n3;
    }

    public String getDescription() {
        return this.d;
    }

    public int getHeight() {
        return this.c;
    }

    public int getWidth() {
        return this.b;
    }

    public boolean isAdaptive() {
        return this.e;
    }

    public boolean isSmart() {
        return this.d.equals((Object)"SMART");
    }

    public void setAdaptive(boolean bl) {
        this.e = bl;
    }
}


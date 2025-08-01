/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 */
package com.bytedance.sdk.openadsdk.api.banner;

public final class PAGBannerSize {
    public static final PAGBannerSize BANNER_W_300_H_250;
    public static final PAGBannerSize BANNER_W_320_H_50;
    public static final PAGBannerSize BANNER_W_728_H_90;
    private final int a;
    private final int b;

    static {
        BANNER_W_320_H_50 = new PAGBannerSize(320, 50);
        BANNER_W_300_H_250 = new PAGBannerSize(300, 250);
        BANNER_W_728_H_90 = new PAGBannerSize(728, 90);
    }

    public PAGBannerSize(int n2, int n3) {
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


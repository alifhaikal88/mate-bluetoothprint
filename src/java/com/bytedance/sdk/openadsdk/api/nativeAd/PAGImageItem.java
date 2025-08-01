/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.api.nativeAd;

public class PAGImageItem {
    private final int a;
    private final int b;
    private final String c;
    private float d = 0.0f;

    public PAGImageItem(int n2, int n3, String string) {
        this(n2, n3, string, 0.0f);
    }

    public PAGImageItem(int n2, int n3, String string, float f2) {
        this.a = n2;
        this.b = n3;
        this.c = string;
        this.d = f2;
    }

    public float getDuration() {
        return this.d;
    }

    public int getHeight() {
        return this.a;
    }

    public String getImageUrl() {
        return this.c;
    }

    public int getWidth() {
        return this.b;
    }
}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk;

public class TTImage {
    private final int a;
    private final int b;
    private final String c;
    private double d = 0.0;

    public TTImage(int n2, int n3, String string) {
        this(n2, n3, string, 0.0);
    }

    public TTImage(int n2, int n3, String string, double d2) {
        this.a = n2;
        this.b = n3;
        this.c = string;
        this.d = d2;
    }

    public double getDuration() {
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

    public boolean isValid() {
        String string;
        return this.a > 0 && this.b > 0 && (string = this.c) != null && string.length() > 0;
    }
}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Comparable
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.core.settings;

import android.text.TextUtils;

public class g
implements Comparable<g> {
    private final String a;
    private final String b;
    private final int c;
    private final int d;
    private String e;
    private final int f;
    private final int g;
    private final String h;

    public g(String string, String string2, int n2, int n3, String string3, int n4, int n5, String string4) {
        this.a = string;
        this.b = string2;
        this.c = n2;
        this.d = n3;
        this.e = string3;
        if (TextUtils.isEmpty((CharSequence)string3)) {
            this.e = "0";
        }
        this.f = n4;
        this.g = n5;
        this.h = string4;
    }

    public int a() {
        return this.f;
    }

    public int a(g g2) {
        if (this.f < g2.a()) {
            return -1;
        }
        return this.f != g2.a();
    }

    public /* synthetic */ int compareTo(Object object) {
        return this.a((g)object);
    }
}


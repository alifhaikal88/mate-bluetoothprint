/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  java.lang.CharSequence
 *  java.lang.Double
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.util.concurrent.CopyOnWriteArrayList
 */
package com.mbridge.msdk.foundation.b;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.u;
import java.util.concurrent.CopyOnWriteArrayList;

public final class b {
    private String a;
    private String b;
    private String c;
    private CopyOnWriteArrayList<CampaignEx> d;
    private long e;
    private double f;
    private int g;
    private int h;

    public final String a() {
        return this.a;
    }

    public final void a(int n2) {
        this.g = n2;
    }

    public final void a(long l2) {
        this.e = l2;
    }

    public final void a(String string2) {
        this.a = string2;
    }

    public final void a(CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
        this.d = copyOnWriteArrayList;
    }

    public final String b() {
        return this.b;
    }

    public final void b(int n2) {
        this.h = n2;
    }

    public final void b(String string2) {
        this.b = string2;
    }

    public final String c() {
        return this.c;
    }

    public final void c(String string2) {
        this.c = string2;
    }

    public final CopyOnWriteArrayList<CampaignEx> d() {
        return this.d;
    }

    public final void d(String string2) {
        double d2;
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return;
        }
        String string3 = u.b(string2);
        if (TextUtils.isEmpty((CharSequence)string3)) {
            return;
        }
        try {
            d2 = Double.parseDouble((String)string3);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
        if (d2 <= 0.0) {
            return;
        }
        this.f = d2;
    }

    public final long e() {
        return this.e;
    }

    public final double f() {
        return this.f;
    }

    public final int g() {
        return this.g;
    }
}


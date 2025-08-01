/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.util.HashSet
 */
package com.mbridge.msdk.click.a;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashSet;

public final class b {
    public static int a = 0;
    public static int b = 1;
    private String c;
    private int d;
    private HashSet<String> e = new HashSet();
    private long f = System.currentTimeMillis();
    private CampaignEx g;
    private String h;
    private int i;
    private boolean j;
    private boolean k;
    private int l;

    public b(String string, String string2) {
        this.c = string;
        this.b(string2);
    }

    public final void a(int n2) {
        this.l = n2;
    }

    public final void a(CampaignEx campaignEx) {
        this.g = campaignEx;
    }

    public final void a(String string) {
        this.h = string;
    }

    public final void a(boolean bl) {
        this.j = bl;
    }

    public final boolean a() {
        return this.j;
    }

    public final void b(int n2) {
        this.i = n2;
    }

    public final void b(String string) {
        this.d = 1 + this.d;
        this.e.add((Object)string);
    }

    public final void b(boolean bl) {
        this.k = bl;
    }

    public final boolean b() {
        return this.k;
    }

    public final int c() {
        return this.l;
    }

    public final int d() {
        return this.i;
    }

    public final String e() {
        return this.h;
    }

    public final CampaignEx f() {
        return this.g;
    }

    public final String g() {
        return this.c;
    }

    public final int h() {
        return this.d;
    }

    public final HashSet<String> i() {
        return this.e;
    }

    public final long j() {
        return this.f;
    }
}


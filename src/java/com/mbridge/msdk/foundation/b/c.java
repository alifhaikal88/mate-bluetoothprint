/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  java.lang.Object
 *  java.lang.String
 *  java.util.concurrent.CopyOnWriteArrayList
 */
package com.mbridge.msdk.foundation.b;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.concurrent.CopyOnWriteArrayList;

public final class c {
    public static int a = 0;
    public static int b = 1;
    public static int c = 2;
    public static int d = 3;
    private String e;
    private CopyOnWriteArrayList<CampaignEx> f;
    private int g = a;

    public final int a() {
        return this.g;
    }

    public final void a(int n2) {
        this.g = n2;
    }

    public final void a(String string2) {
        this.e = string2;
    }

    public final void a(CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
        this.f = copyOnWriteArrayList;
    }

    public final String b() {
        return this.e;
    }

    public final CopyOnWriteArrayList<CampaignEx> c() {
        return this.f;
    }
}


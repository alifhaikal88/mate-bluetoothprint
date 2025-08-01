/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.String
 */
package com.ironsource.sdk.g;

import com.ironsource.sdk.g.f;

public final class a
extends f {
    private static String e = "type";
    private static String f = "numOfAdUnits";
    private static String g = "firstCampaignCredits";
    private static String h = "totalNumberCredits";
    private static String i = "productType";
    public String a;
    public String b;
    public boolean c;
    private String j;
    private String k;
    private String l;

    public a(String string2) {
        boolean bl;
        super(string2);
        if (this.a(e)) {
            this.j = this.d(e);
        }
        if (this.a(f)) {
            this.b = this.d(f);
            bl = true;
        } else {
            bl = false;
        }
        this.c = bl;
        if (this.a(g)) {
            this.k = this.d(g);
        }
        if (this.a(h)) {
            this.l = this.d(h);
        }
        if (this.a(i)) {
            this.a = this.d(i);
        }
    }
}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.ironsource.sdk.a;

public final class h {
    public static a a = new a(2001, h.a("initsdk"));
    public static a b = new a(2026, h.a("sdkrecoverstart"));
    public static a c = new a(2002, h.a("createcontrollerweb"));
    public static a d = new a(2003, h.a("createcontrollernative"));
    public static a e = new a(2004, h.a("controllerstageready"));
    public static a f = new a(2005, h.a("loadad"));
    public static a g = new a(2006, h.a("loadadfailed"));
    public static a h = new a(2007, h.a("initproduct"));
    public static a i = new a(2008, h.a("initproductfailed"));
    public static a j = new a(2009, h.a("loadproduct"));
    public static a k = new a(2010, h.a("parseadmfailed"));
    public static a l = new a(2011, h.a("loadadsuccess"));
    public static a m = new a(2027, h.a("destroyproduct"));
    public static a n = new a(2030, h.a("registerad"));
    public static a o = new a(2013, h.a("controllerfailed"));
    public static a p = new a(2015, h.a("appendnativefeaturesdatafailed"));
    public static a q = new a(2016, h.a("adunitcouldnotloadtowebview"));
    public static a r = new a(2017, h.a("webviewcleanupfailed"));
    public static a s = new a(2018, h.a("removewebviewfailed"));
    public static a t;
    public static a u;
    public static a v;
    public static a w;
    public static a x;
    public static a y;

    static {
        new a(2020, h.a("banneralreadydestroyed"));
        t = new a(2021, h.a("fialedregactlifecycle"));
        u = new a(2022, h.a("loadcontrollerhtml"));
        v = new a(2023, h.a("controllerhtmlsuccess"));
        w = new a(2024, h.a("controllerhtmlfailed"));
        x = new a(2025, h.a("webviewcrashrpg"));
        y = new a(2031, h.a("getorientationcalled"));
    }

    private static String a(String string2) {
        StringBuilder stringBuilder = new StringBuilder("n_");
        stringBuilder.append(string2);
        return stringBuilder.toString();
    }

    public static final class a {
        String a;
        int b;

        a(int n2, String string2) {
            this.b = n2;
            this.a = string2;
        }
    }

}


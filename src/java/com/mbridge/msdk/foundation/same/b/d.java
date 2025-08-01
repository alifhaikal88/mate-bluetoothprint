/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.List
 */
package com.mbridge.msdk.foundation.same.b;

import com.mbridge.msdk.foundation.same.b.a;
import com.mbridge.msdk.foundation.same.b.b;
import com.mbridge.msdk.foundation.same.b.c;
import java.util.ArrayList;
import java.util.List;

public final class d
extends b {
    public d(String string) {
        super(string);
    }

    @Override
    protected final List<a> b() {
        ArrayList arrayList = new ArrayList();
        this.a((ArrayList<a>)arrayList, c.j, "mb/res");
        this.a((ArrayList<a>)arrayList, c.b, "mb/res/Movies").a(c.c, "mb/res/.MBridge_VC");
        a a2 = this.a((ArrayList<a>)arrayList, c.d, "mb/res/.mbridge700");
        a2.a(c.f, "mb/res/img");
        a2.a(c.m, "mb/res/picasso");
        a2.a(c.e, "mb/res/res");
        a2.a(c.g, "mb/res/html");
        a2.a(c.k, "mb/res/xml");
        a2.a(c.l, "mb/config");
        this.a((ArrayList<a>)arrayList, c.i, "mb/other");
        this.a((ArrayList<a>)arrayList, c.h, "mb/crashinfo");
        this.a((ArrayList<a>)arrayList, c.i, "mb/other");
        return arrayList;
    }
}


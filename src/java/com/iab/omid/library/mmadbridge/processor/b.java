/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 */
package com.iab.omid.library.mmadbridge.processor;

import com.iab.omid.library.mmadbridge.processor.a;
import com.iab.omid.library.mmadbridge.processor.c;
import com.iab.omid.library.mmadbridge.processor.d;

public class b {
    private final d a;
    private final c b;

    public b() {
        d d2;
        this.a = d2 = new d();
        this.b = new c(d2);
    }

    public a a() {
        return this.b;
    }

    public a b() {
        return this.a;
    }
}


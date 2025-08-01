/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.iab.omid.library.ironsrc.adsession.a
 *  java.lang.Object
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Collections
 */
package com.iab.omid.library.ironsrc.internal;

import com.iab.omid.library.ironsrc.adsession.a;
import com.iab.omid.library.ironsrc.internal.h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class c {
    private static c c = new c();
    private final ArrayList<a> a = new ArrayList();
    private final ArrayList<a> b = new ArrayList();

    private c() {
    }

    public static c c() {
        return c;
    }

    public Collection<a> a() {
        return Collections.unmodifiableCollection(this.b);
    }

    public void a(a a2) {
        this.a.add((Object)a2);
    }

    public Collection<a> b() {
        return Collections.unmodifiableCollection(this.a);
    }

    public void b(a a2) {
        boolean bl = this.d();
        this.a.remove((Object)a2);
        this.b.remove((Object)a2);
        if (bl && !this.d()) {
            h.c().e();
        }
    }

    public void c(a a2) {
        boolean bl = this.d();
        this.b.add((Object)a2);
        if (!bl) {
            h.c().d();
        }
    }

    public boolean d() {
        return this.b.size() > 0;
    }
}


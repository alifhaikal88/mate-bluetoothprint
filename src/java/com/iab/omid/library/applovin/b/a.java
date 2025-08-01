/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.iab.omid.library.applovin.adsession.a
 *  com.iab.omid.library.applovin.b.f
 *  java.lang.Object
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Collections
 */
package com.iab.omid.library.applovin.b;

import com.iab.omid.library.applovin.b.f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class a {
    private static a a = new a();
    private final ArrayList<com.iab.omid.library.applovin.adsession.a> b = new ArrayList();
    private final ArrayList<com.iab.omid.library.applovin.adsession.a> c = new ArrayList();

    private a() {
    }

    public static a a() {
        return a;
    }

    public void a(com.iab.omid.library.applovin.adsession.a a2) {
        this.b.add((Object)a2);
    }

    public Collection<com.iab.omid.library.applovin.adsession.a> b() {
        return Collections.unmodifiableCollection(this.b);
    }

    public void b(com.iab.omid.library.applovin.adsession.a a2) {
        boolean bl = this.d();
        this.c.add((Object)a2);
        if (!bl) {
            f.a().b();
        }
    }

    public Collection<com.iab.omid.library.applovin.adsession.a> c() {
        return Collections.unmodifiableCollection(this.c);
    }

    public void c(com.iab.omid.library.applovin.adsession.a a2) {
        boolean bl = this.d();
        this.b.remove((Object)a2);
        this.c.remove((Object)a2);
        if (bl && !this.d()) {
            f.a().c();
        }
    }

    public boolean d() {
        return this.c.size() > 0;
    }
}


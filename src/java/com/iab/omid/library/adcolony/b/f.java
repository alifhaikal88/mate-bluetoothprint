/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Handler
 *  com.iab.omid.library.adcolony.a.a
 *  com.iab.omid.library.adcolony.a.b
 *  com.iab.omid.library.adcolony.a.c
 *  com.iab.omid.library.adcolony.a.d
 *  com.iab.omid.library.adcolony.a.e
 *  com.iab.omid.library.adcolony.adsession.a
 *  com.iab.omid.library.adcolony.publisher.AdSessionStatePublisher
 *  java.lang.Object
 *  java.util.Collection
 *  java.util.Iterator
 */
package com.iab.omid.library.adcolony.b;

import android.content.Context;
import android.os.Handler;
import com.iab.omid.library.adcolony.a.c;
import com.iab.omid.library.adcolony.a.d;
import com.iab.omid.library.adcolony.a.e;
import com.iab.omid.library.adcolony.b.a;
import com.iab.omid.library.adcolony.b.b;
import com.iab.omid.library.adcolony.publisher.AdSessionStatePublisher;
import com.iab.omid.library.adcolony.walking.TreeWalker;
import java.util.Collection;
import java.util.Iterator;

public class f
implements c,
b.a {
    private static f a;
    private float b = 0.0f;
    private final e c;
    private final com.iab.omid.library.adcolony.a.b d;
    private d e;
    private a f;

    public f(e e2, com.iab.omid.library.adcolony.a.b b2) {
        this.c = e2;
        this.d = b2;
    }

    public static f a() {
        if (a == null) {
            com.iab.omid.library.adcolony.a.b b2 = new com.iab.omid.library.adcolony.a.b();
            a = new f(new e(), b2);
        }
        return a;
    }

    private a e() {
        if (this.f == null) {
            this.f = a.a();
        }
        return this.f;
    }

    public void a(float f2) {
        this.b = f2;
        Iterator iterator = this.e().c().iterator();
        while (iterator.hasNext()) {
            ((com.iab.omid.library.adcolony.adsession.a)iterator.next()).getAdSessionStatePublisher().a(f2);
        }
    }

    public void a(Context context) {
        com.iab.omid.library.adcolony.a.a a2 = this.d.a();
        this.e = this.c.a(new Handler(), context, a2, (c)this);
    }

    @Override
    public void a(boolean bl) {
        if (bl) {
            TreeWalker.getInstance().a();
            return;
        }
        TreeWalker.getInstance().c();
    }

    public void b() {
        b.a().a(this);
        b.a().b();
        TreeWalker.getInstance().a();
        this.e.a();
    }

    public void c() {
        TreeWalker.getInstance().b();
        b.a().c();
        this.e.b();
    }

    public float d() {
        return this.b;
    }
}


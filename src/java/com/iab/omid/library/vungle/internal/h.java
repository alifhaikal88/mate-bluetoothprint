/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Handler
 *  com.iab.omid.library.vungle.adsession.a
 *  com.iab.omid.library.vungle.devicevolume.a
 *  com.iab.omid.library.vungle.devicevolume.b
 *  com.iab.omid.library.vungle.devicevolume.c
 *  com.iab.omid.library.vungle.devicevolume.d
 *  com.iab.omid.library.vungle.devicevolume.e
 *  com.iab.omid.library.vungle.publisher.AdSessionStatePublisher
 *  java.lang.Object
 *  java.util.Collection
 *  java.util.Iterator
 */
package com.iab.omid.library.vungle.internal;

import android.content.Context;
import android.os.Handler;
import com.iab.omid.library.vungle.adsession.a;
import com.iab.omid.library.vungle.devicevolume.e;
import com.iab.omid.library.vungle.internal.b;
import com.iab.omid.library.vungle.internal.c;
import com.iab.omid.library.vungle.internal.d;
import com.iab.omid.library.vungle.publisher.AdSessionStatePublisher;
import com.iab.omid.library.vungle.walking.TreeWalker;
import java.util.Collection;
import java.util.Iterator;

public class h
implements d.a,
com.iab.omid.library.vungle.devicevolume.c {
    private static h f;
    private float a = 0.0f;
    private final e b;
    private final com.iab.omid.library.vungle.devicevolume.b c;
    private com.iab.omid.library.vungle.devicevolume.d d;
    private c e;

    public h(e e2, com.iab.omid.library.vungle.devicevolume.b b2) {
        this.b = e2;
        this.c = b2;
    }

    private c a() {
        if (this.e == null) {
            this.e = c.c();
        }
        return this.e;
    }

    public static h c() {
        if (f == null) {
            com.iab.omid.library.vungle.devicevolume.b b2 = new com.iab.omid.library.vungle.devicevolume.b();
            f = new h(new e(), b2);
        }
        return f;
    }

    public void a(float f2) {
        this.a = f2;
        Iterator iterator = this.a().a().iterator();
        while (iterator.hasNext()) {
            ((a)iterator.next()).getAdSessionStatePublisher().a(f2);
        }
    }

    public void a(Context context) {
        com.iab.omid.library.vungle.devicevolume.a a2 = this.c.a();
        this.d = this.b.a(new Handler(), context, a2, (com.iab.omid.library.vungle.devicevolume.c)this);
    }

    @Override
    public void a(boolean bl) {
        if (bl) {
            TreeWalker.getInstance().h();
            return;
        }
        TreeWalker.getInstance().g();
    }

    public float b() {
        return this.a;
    }

    public void d() {
        b.g().a(this);
        b.g().e();
        TreeWalker.getInstance().h();
        this.d.c();
    }

    public void e() {
        TreeWalker.getInstance().j();
        b.g().f();
        this.d.d();
    }
}


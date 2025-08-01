/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.iab.omid.library.vungle.adsession.a
 *  com.iab.omid.library.vungle.publisher.AdSessionStatePublisher
 *  com.iab.omid.library.vungle.utils.f
 *  java.lang.Object
 *  java.util.Collection
 *  java.util.Date
 *  java.util.Iterator
 */
package com.iab.omid.library.vungle.internal;

import android.content.Context;
import com.iab.omid.library.vungle.internal.c;
import com.iab.omid.library.vungle.internal.d;
import com.iab.omid.library.vungle.publisher.AdSessionStatePublisher;
import com.iab.omid.library.vungle.utils.f;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;

public class a
implements d.a {
    private static a f = new a(new d());
    protected f a = new f();
    private Date b;
    private boolean c;
    private d d;
    private boolean e;

    private a(d d2) {
        this.d = d2;
    }

    public static a a() {
        return f;
    }

    private void c() {
        if (this.c) {
            if (this.b == null) {
                return;
            }
            Iterator iterator = c.c().a().iterator();
            while (iterator.hasNext()) {
                ((com.iab.omid.library.vungle.adsession.a)iterator.next()).getAdSessionStatePublisher().a(this.b());
            }
        }
    }

    public void a(Context context) {
        if (!this.c) {
            this.d.a(context);
            this.d.a(this);
            this.d.e();
            this.e = this.d.c();
            this.c = true;
        }
    }

    @Override
    public void a(boolean bl) {
        if (!this.e && bl) {
            this.d();
        }
        this.e = bl;
    }

    public Date b() {
        Date date = this.b;
        if (date != null) {
            return (Date)date.clone();
        }
        return null;
    }

    public void d() {
        Date date = this.a.a();
        Date date2 = this.b;
        if (date2 == null || date.after(date2)) {
            this.b = date;
            this.c();
        }
    }
}


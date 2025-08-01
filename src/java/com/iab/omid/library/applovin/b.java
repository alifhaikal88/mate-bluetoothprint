/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.iab.omid.library.applovin.internal.a
 *  com.iab.omid.library.applovin.internal.b
 *  com.iab.omid.library.applovin.internal.f
 *  com.iab.omid.library.applovin.internal.h
 *  java.lang.Object
 *  java.lang.String
 */
package com.iab.omid.library.applovin;

import android.content.Context;
import com.iab.omid.library.applovin.internal.a;
import com.iab.omid.library.applovin.internal.f;
import com.iab.omid.library.applovin.internal.h;
import com.iab.omid.library.applovin.utils.c;
import com.iab.omid.library.applovin.utils.e;
import com.iab.omid.library.applovin.utils.g;

public class b {
    private boolean a;

    private void b(Context context) {
        g.a((Object)context, "Application Context cannot be null");
    }

    String a() {
        return "1.4.1-Applovin";
    }

    void a(Context context) {
        this.b(context);
        if (!this.b()) {
            this.a(true);
            h.c().a(context);
            com.iab.omid.library.applovin.internal.b.g().a(context);
            com.iab.omid.library.applovin.utils.a.a(context);
            c.a(context);
            e.a(context);
            f.b().a(context);
            a.a().a(context);
        }
    }

    void a(boolean bl) {
        this.a = bl;
    }

    boolean b() {
        return this.a;
    }

    void c() {
        g.a();
        a.a().d();
    }
}


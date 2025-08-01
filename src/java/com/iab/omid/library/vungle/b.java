/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.iab.omid.library.vungle.utils.c
 *  java.lang.Object
 *  java.lang.String
 */
package com.iab.omid.library.vungle;

import android.content.Context;
import com.iab.omid.library.vungle.internal.f;
import com.iab.omid.library.vungle.internal.h;
import com.iab.omid.library.vungle.utils.a;
import com.iab.omid.library.vungle.utils.c;
import com.iab.omid.library.vungle.utils.e;
import com.iab.omid.library.vungle.utils.g;

public class b {
    private boolean a;

    private void b(Context context) {
        g.a((Object)context, "Application Context cannot be null");
    }

    String a() {
        return "1.4.3-Vungle";
    }

    void a(Context context) {
        this.b(context);
        if (!this.b()) {
            this.a(true);
            h.c().a(context);
            com.iab.omid.library.vungle.internal.b.g().a(context);
            a.a(context);
            c.a((Context)context);
            e.a(context);
            f.b().a(context);
            com.iab.omid.library.vungle.internal.a.a().a(context);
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
        com.iab.omid.library.vungle.internal.a.a().d();
    }
}


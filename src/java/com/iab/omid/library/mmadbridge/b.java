/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.iab.omid.library.mmadbridge.internal.a
 *  com.iab.omid.library.mmadbridge.internal.b
 *  com.iab.omid.library.mmadbridge.internal.f
 *  com.iab.omid.library.mmadbridge.internal.h
 *  java.lang.Object
 *  java.lang.String
 */
package com.iab.omid.library.mmadbridge;

import android.content.Context;
import com.iab.omid.library.mmadbridge.internal.a;
import com.iab.omid.library.mmadbridge.internal.f;
import com.iab.omid.library.mmadbridge.internal.h;
import com.iab.omid.library.mmadbridge.utils.c;
import com.iab.omid.library.mmadbridge.utils.e;
import com.iab.omid.library.mmadbridge.utils.g;

public class b {
    private boolean a;

    private void b(Context context) {
        g.a((Object)context, "Application Context cannot be null");
    }

    String a() {
        return "1.4.2-Mmadbridge";
    }

    void a(Context context) {
        this.b(context);
        if (!this.b()) {
            this.a(true);
            h.c().a(context);
            com.iab.omid.library.mmadbridge.internal.b.g().a(context);
            com.iab.omid.library.mmadbridge.utils.a.a(context);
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


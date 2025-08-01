/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.iab.omid.library.adcolony.d.b
 *  java.lang.Object
 *  java.lang.String
 */
package com.iab.omid.library.adcolony;

import android.content.Context;
import com.iab.omid.library.adcolony.b.d;
import com.iab.omid.library.adcolony.b.f;
import com.iab.omid.library.adcolony.d.e;

public class b {
    private boolean a;

    private void b(Context context) {
        e.a((Object)context, "Application Context cannot be null");
    }

    String a() {
        return "1.3.30-Adcolony";
    }

    void a(Context context) {
        this.b(context);
        if (!this.b()) {
            this.a(true);
            f.a().a(context);
            com.iab.omid.library.adcolony.b.b.a().a(context);
            com.iab.omid.library.adcolony.d.b.a((Context)context);
            d.a().a(context);
        }
    }

    void a(boolean bl) {
        this.a = bl;
    }

    boolean b() {
        return this.a;
    }
}


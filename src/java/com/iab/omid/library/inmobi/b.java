/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  java.lang.Object
 *  java.lang.String
 */
package com.iab.omid.library.inmobi;

import android.content.Context;
import com.iab.omid.library.inmobi.b.d;
import com.iab.omid.library.inmobi.b.f;
import com.iab.omid.library.inmobi.d.e;

public class b {
    private boolean a;

    private void b(Context context) {
        e.a((Object)context, "Application Context cannot be null");
    }

    String a() {
        return "1.3.17-Inmobi";
    }

    void a(Context context) {
        this.b(context);
        if (!this.b()) {
            this.a(true);
            f.a().a(context);
            com.iab.omid.library.inmobi.b.b.a().a(context);
            com.iab.omid.library.inmobi.d.b.a(context);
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


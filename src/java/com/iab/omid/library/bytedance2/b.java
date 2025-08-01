/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.iab.omid.library.bytedance2.internal.a
 *  com.iab.omid.library.bytedance2.internal.b
 *  com.iab.omid.library.bytedance2.internal.f
 *  com.iab.omid.library.bytedance2.internal.h
 *  com.iab.omid.library.bytedance2.utils.a
 *  com.iab.omid.library.bytedance2.utils.e
 *  com.iab.omid.library.bytedance2.utils.g
 *  java.lang.Object
 *  java.lang.String
 */
package com.iab.omid.library.bytedance2;

import android.content.Context;
import com.iab.omid.library.bytedance2.internal.a;
import com.iab.omid.library.bytedance2.internal.f;
import com.iab.omid.library.bytedance2.internal.h;
import com.iab.omid.library.bytedance2.utils.c;
import com.iab.omid.library.bytedance2.utils.e;
import com.iab.omid.library.bytedance2.utils.g;

public class b {
    private boolean a;

    private void b(Context context) {
        g.a((Object)context, (String)"Application Context cannot be null");
    }

    String a() {
        return "1.4.4-Bytedance2";
    }

    void a(Context context) {
        this.b(context);
        if (!this.b()) {
            this.a(true);
            h.c().a(context);
            com.iab.omid.library.bytedance2.internal.b.g().a(context);
            com.iab.omid.library.bytedance2.utils.a.a((Context)context);
            c.a(context);
            e.a((Context)context);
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


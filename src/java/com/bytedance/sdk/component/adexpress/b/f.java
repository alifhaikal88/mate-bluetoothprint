/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.view.View
 *  java.lang.Object
 */
package com.bytedance.sdk.component.adexpress.b;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.component.adexpress.b.a;
import com.bytedance.sdk.component.adexpress.b.c;
import com.bytedance.sdk.component.adexpress.b.d;
import com.bytedance.sdk.component.adexpress.b.g;
import com.bytedance.sdk.component.adexpress.b.i;
import com.bytedance.sdk.component.adexpress.b.j;
import com.bytedance.sdk.component.adexpress.b.m;
import com.bytedance.sdk.component.adexpress.b.n;
import com.bytedance.sdk.component.adexpress.b.o;

public class f
implements j {
    private Context a;
    private a b;
    private m c;

    public f(Context context, m m2, a a2) {
        this.a = context;
        this.b = a2;
        this.c = m2;
    }

    @Override
    public void a() {
    }

    public void a(c c2) {
        this.b.a(c2);
    }

    @Override
    public boolean a(final j.a a2) {
        this.c.e().d();
        this.b.a(new g(){

            @Override
            public void a(int n2) {
                o o2 = a2.b();
                if (o2 != null) {
                    o2.a_(n2);
                }
            }

            @Override
            public void a(View view, n n2) {
                if (a2.c()) {
                    return;
                }
                o o2 = a2.b();
                if (o2 != null) {
                    o2.a(f.this.b, n2);
                }
                a2.a(true);
            }
        });
        return true;
    }

    @Override
    public void b() {
    }

    @Override
    public void c() {
    }

}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.view.View
 *  com.bytedance.sdk.component.adexpress.dynamic.a.a
 *  java.lang.Object
 */
package com.bytedance.sdk.component.adexpress.b;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.component.adexpress.b.d;
import com.bytedance.sdk.component.adexpress.b.g;
import com.bytedance.sdk.component.adexpress.b.h;
import com.bytedance.sdk.component.adexpress.b.i;
import com.bytedance.sdk.component.adexpress.b.j;
import com.bytedance.sdk.component.adexpress.b.m;
import com.bytedance.sdk.component.adexpress.b.n;
import com.bytedance.sdk.component.adexpress.b.o;
import com.bytedance.sdk.component.adexpress.dynamic.a.a;
import com.bytedance.sdk.component.adexpress.dynamic.c.f;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;

public class b
implements j {
    private Context a;
    private a b;
    private ThemeStatusBroadcastReceiver c;
    private h d;
    private m e;
    private int f;

    public b(Context context, m m2, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, boolean bl, com.bytedance.sdk.component.adexpress.dynamic.c.g g2, h h2, com.bytedance.sdk.component.adexpress.dynamic.d.a a2, a a3) {
        a a4;
        this.a = context;
        this.e = m2;
        this.c = themeStatusBroadcastReceiver;
        this.d = h2;
        this.b = a3 != null ? a3 : (a4 = new a(context, themeStatusBroadcastReceiver, bl, g2, m2, a2));
        this.b.a(this.d);
        if (g2 instanceof f) {
            this.f = 3;
            return;
        }
        this.f = 2;
    }

    @Override
    public void a() {
        a a2 = this.b;
        if (a2 != null) {
            a2.b();
        }
    }

    @Override
    public boolean a(final j.a a2) {
        this.e.e().b(this.f);
        this.b.a(new g(){

            @Override
            public void a(int n2) {
                b.this.e.e().a(b.this.f, n2, a2.b(b.this));
                if (a2.b(b.this)) {
                    a2.a(b.this);
                    return;
                }
                o o2 = a2.b();
                if (o2 == null) {
                    return;
                }
                o2.a_(n2);
            }

            @Override
            public void a(View view, n n2) {
                if (a2.c()) {
                    return;
                }
                b.this.e.e().f(b.this.f);
                b.this.e.e().g(b.this.f);
                b.this.e.e().h();
                o o2 = a2.b();
                if (o2 == null) {
                    return;
                }
                o2.a((d<? extends View>)b.this.b, n2);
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

    public com.bytedance.sdk.component.adexpress.dynamic.d d() {
        a a2 = this.b;
        if (a2 != null) {
            return a2.d();
        }
        return null;
    }

}


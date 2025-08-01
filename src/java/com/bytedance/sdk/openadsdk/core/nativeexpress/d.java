/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.bytedance.sdk.component.adexpress.b.g
 *  com.bytedance.sdk.component.adexpress.b.m
 *  com.bytedance.sdk.component.adexpress.dynamic.a.a
 *  com.bytedance.sdk.component.adexpress.dynamic.c.g
 *  com.bytedance.sdk.component.adexpress.dynamic.d.a
 *  com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver
 *  com.bytedance.sdk.component.g.h
 *  com.bytedance.sdk.openadsdk.utils.aa
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import com.bytedance.sdk.component.adexpress.b.g;
import com.bytedance.sdk.component.adexpress.b.m;
import com.bytedance.sdk.component.adexpress.dynamic.a.a;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.component.g.h;
import com.bytedance.sdk.openadsdk.core.l;
import com.bytedance.sdk.openadsdk.utils.aa;
import org.json.JSONObject;

public class d
extends a {
    private final m a;
    private g b;
    private final h c = new h("dynamic_render_template"){

        public void run() {
            d.this.a.c();
            l.c().post(d.this.d);
        }
    };
    private final Runnable d = new Runnable(){

        public void run() {
            if (d.this.b != null) {
                d d2 = d.this;
                d.super.a(d2.b);
            }
        }
    };

    public d(Context context, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, boolean bl, com.bytedance.sdk.component.adexpress.dynamic.c.g g2, m m2, com.bytedance.sdk.component.adexpress.dynamic.d.a a2) {
        super(context, themeStatusBroadcastReceiver, bl, g2, m2, a2);
        this.a = m2;
    }

    public void a(g g2) {
        this.b = g2;
        aa.b((h)this.c);
    }

    public void b() {
        super.b();
        l.c().removeCallbacks(this.d);
    }

}


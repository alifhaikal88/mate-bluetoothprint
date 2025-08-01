/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewParent
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.component.adexpress.dynamic.animation.a;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.bytedance.sdk.component.adexpress.dynamic.animation.a.a;
import com.bytedance.sdk.component.adexpress.dynamic.animation.a.d;
import com.bytedance.sdk.component.adexpress.dynamic.animation.a.e;
import com.bytedance.sdk.component.adexpress.dynamic.animation.a.f;
import com.bytedance.sdk.component.adexpress.dynamic.animation.a.g;
import com.bytedance.sdk.component.adexpress.dynamic.animation.a.h;
import com.bytedance.sdk.component.adexpress.dynamic.animation.a.i;
import com.bytedance.sdk.component.adexpress.dynamic.animation.a.j;
import com.bytedance.sdk.component.adexpress.dynamic.animation.a.k;
import com.bytedance.sdk.component.adexpress.dynamic.animation.a.l;
import com.bytedance.sdk.component.adexpress.dynamic.animation.a.m;
import com.bytedance.sdk.component.adexpress.dynamic.animation.a.n;
import com.bytedance.sdk.component.adexpress.dynamic.animation.a.o;

public class c {
    private static volatile c a;

    private c() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static c a() {
        if (a != null) return a;
        Class<c> class_ = c.class;
        synchronized (c.class) {
            if (a != null) return a;
            a = new c();
            // ** MonitorExit[var1] (shouldn't be in output)
            return a;
        }
    }

    public d a(View view, com.bytedance.sdk.component.adexpress.dynamic.b.a a2) {
        if (a2 == null) {
            return null;
        }
        if (view.getParent() != null) {
            ((ViewGroup)view.getParent()).setClipChildren(false);
        }
        if (view.getParent().getParent() != null) {
            ((ViewGroup)view.getParent().getParent()).setClipChildren(false);
        }
        if ("scale".equals((Object)a2.i())) {
            return new j(view, a2);
        }
        if ("translate".equals((Object)a2.i())) {
            return new n(view, a2);
        }
        if ("ripple".equals((Object)a2.i())) {
            return new g(view, a2);
        }
        if ("marquee".equals((Object)a2.i())) {
            return new f(view, a2);
        }
        if ("waggle".equals((Object)a2.i())) {
            return new o(view, a2);
        }
        if ("shine".equals((Object)a2.i())) {
            return new k(view, a2);
        }
        if ("swing".equals((Object)a2.i())) {
            return new m(view, a2);
        }
        if ("fade".equals((Object)a2.i())) {
            return new a(view, a2);
        }
        if ("rubIn".equals((Object)a2.i())) {
            return new i(view, a2);
        }
        if ("rotate".equals((Object)a2.i())) {
            return new h(view, a2);
        }
        if ("cutIn".equals((Object)a2.i())) {
            return new e(view, a2);
        }
        boolean bl = "stretch".equals((Object)a2.i());
        l l2 = null;
        if (bl) {
            l2 = new l(view, a2);
        }
        return l2;
    }
}


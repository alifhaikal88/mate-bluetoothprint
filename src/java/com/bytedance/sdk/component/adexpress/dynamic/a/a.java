/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Handler
 *  android.os.Looper
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.Collections
 *  java.util.Comparator
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.concurrent.ScheduledFuture
 *  java.util.concurrent.TimeUnit
 *  java.util.concurrent.atomic.AtomicBoolean
 *  org.json.JSONObject
 */
package com.bytedance.sdk.component.adexpress.dynamic.a;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.b.d;
import com.bytedance.sdk.component.adexpress.b.i;
import com.bytedance.sdk.component.adexpress.b.k;
import com.bytedance.sdk.component.adexpress.b.m;
import com.bytedance.sdk.component.adexpress.b.n;
import com.bytedance.sdk.component.adexpress.c;
import com.bytedance.sdk.component.adexpress.dynamic.c.g;
import com.bytedance.sdk.component.adexpress.dynamic.d.b;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.e;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.component.g.f;
import com.bytedance.sdk.component.utils.h;
import com.bytedance.sdk.component.utils.l;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

public class a
implements d<DynamicRootView>,
k {
    private DynamicRootView a;
    private g b;
    private Context c;
    private com.bytedance.sdk.component.adexpress.b.g d;
    private com.bytedance.sdk.component.adexpress.b.h e;
    private m f;
    private ScheduledFuture<?> g;
    private AtomicBoolean h = new AtomicBoolean(false);

    public a(Context context, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, boolean bl, g g2, m m2, com.bytedance.sdk.component.adexpress.dynamic.d.a a2) {
        DynamicRootView dynamicRootView;
        this.c = context;
        this.a = dynamicRootView = new DynamicRootView(context, themeStatusBroadcastReceiver, bl, m2, a2);
        this.b = g2;
        this.f = m2;
        dynamicRootView.setRenderListener(this);
        this.f = m2;
    }

    private void a(View view) {
        if (view == null) {
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup;
            for (int i2 = 0; i2 < (viewGroup = (ViewGroup)view).getChildCount(); ++i2) {
                this.a(viewGroup.getChildAt(i2));
            }
        }
        if (view instanceof e) {
            ((e)view).b();
        }
    }

    private void a(com.bytedance.sdk.component.adexpress.dynamic.b.h h2) {
        if (h2 == null) {
            return;
        }
        List<com.bytedance.sdk.component.adexpress.dynamic.b.h> list = h2.k();
        if (list != null) {
            if (list.size() <= 0) {
                return;
            }
            Collections.sort(list, (Comparator)new Comparator<com.bytedance.sdk.component.adexpress.dynamic.b.h>(){

                public int a(com.bytedance.sdk.component.adexpress.dynamic.b.h h2, com.bytedance.sdk.component.adexpress.dynamic.b.h h3) {
                    com.bytedance.sdk.component.adexpress.dynamic.b.f f2 = h2.j().e();
                    com.bytedance.sdk.component.adexpress.dynamic.b.f f3 = h3.j().e();
                    if (f2 != null && f3 != null) {
                        if (f2.am() >= f3.am()) {
                            return 1;
                        }
                        return -1;
                    }
                    return 0;
                }

                public /* synthetic */ int compare(Object object, Object object2) {
                    return this.a((com.bytedance.sdk.component.adexpress.dynamic.b.h)object, (com.bytedance.sdk.component.adexpress.dynamic.b.h)object2);
                }
            });
            for (com.bytedance.sdk.component.adexpress.dynamic.b.h h3 : list) {
                if (h3 == null) continue;
                this.a(h3);
            }
        }
    }

    private void b(com.bytedance.sdk.component.adexpress.dynamic.b.h h2) {
        com.bytedance.sdk.component.adexpress.dynamic.b.h h3;
        float f2;
        if (h2 == null) {
            return;
        }
        List<com.bytedance.sdk.component.adexpress.dynamic.b.h> list = h2.k();
        if (list != null && list.size() > 0) {
            Iterator iterator = list.iterator();
            f2 = 0.0f;
            while (iterator.hasNext()) {
                List<com.bytedance.sdk.component.adexpress.dynamic.b.h> list2;
                float f3;
                com.bytedance.sdk.component.adexpress.dynamic.b.h h4 = (com.bytedance.sdk.component.adexpress.dynamic.b.h)iterator.next();
                if (h4.g() <= h2.g() - h4.i() && (list2 = h4.k()) != null && list2.size() > 0) {
                    Iterator iterator2 = list2.iterator();
                    f3 = 0.0f;
                    while (iterator2.hasNext()) {
                        com.bytedance.sdk.component.adexpress.dynamic.b.h h5 = (com.bytedance.sdk.component.adexpress.dynamic.b.h)iterator2.next();
                        if (!h5.j().b().equals((Object)"logo-union")) continue;
                        f3 = h5.j().f();
                        f2 = -f3 + h2.g() - h4.g() + (float)h4.j().e().as();
                    }
                } else {
                    f3 = 0.0f;
                }
                this.b(h4);
                if (!(f3 <= -15.0f)) continue;
                h4.f(h4.i() - f3);
                h4.d(f3 + h4.g());
                for (com.bytedance.sdk.component.adexpress.dynamic.b.h h6 : h4.k()) {
                    h6.d(h6.g() - f3);
                }
            }
        } else {
            f2 = 0.0f;
        }
        if ((h3 = h2.l()) == null) {
            return;
        }
        float f4 = h2.f() - h3.f();
        float f5 = h2.g() - h3.g();
        h2.c(f4);
        h2.d(f5);
        if (f2 > 0.0f) {
            h2.d(h2.g() - f2);
            h2.f(f2 + h2.i());
            for (com.bytedance.sdk.component.adexpress.dynamic.b.h h7 : h2.k()) {
                h7.d(f2 + h7.g());
            }
        }
    }

    private void c(com.bytedance.sdk.component.adexpress.dynamic.b.h h2) {
        if (h2 == null) {
            int n2 = this.b instanceof com.bytedance.sdk.component.adexpress.dynamic.c.f ? 123 : 113;
            this.a.a(n2);
            return;
        }
        this.f.e().e(this.c());
        try {
            this.a.a(h2, this.c());
            return;
        }
        catch (Exception exception) {
            int n3 = this.b instanceof com.bytedance.sdk.component.adexpress.dynamic.c.f ? 128 : 118;
            this.a.a(n3);
            return;
        }
    }

    private void f() {
        this.f.e().c(this.c());
        if (!com.bytedance.sdk.component.adexpress.a.b.a.a(this.f.c())) {
            int n2 = this.b instanceof com.bytedance.sdk.component.adexpress.dynamic.c.f ? 123 : 113;
            this.a.a(n2);
            return;
        }
        this.b.a(new b(){

            @Override
            public void a(final com.bytedance.sdk.component.adexpress.dynamic.b.h h2) {
                a.this.h();
                a.this.f.e().d(a.this.c());
                a.this.a(h2);
                a.this.b(h2);
                new Handler(Looper.getMainLooper()).post(new Runnable(){

                    public void run() {
                        a.this.c(h2);
                    }
                });
                if (a.this.a != null && h2 != null) {
                    a.this.a.setBgColor(h2.a());
                    a.this.a.setBgMaterialCenterCalcColor(h2.b());
                }
            }

        });
        this.b.a(this.f);
    }

    private boolean g() {
        DynamicRootView dynamicRootView = this.a;
        if (dynamicRootView == null) {
            return false;
        }
        return dynamicRootView.getChildCount() != 0;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void h() {
        try {
            ScheduledFuture<?> scheduledFuture = this.g;
            if (scheduledFuture != null && !scheduledFuture.isCancelled()) {
                this.g.cancel(false);
                this.g = null;
            }
            l.b("DynamicRender", "WebView Render cancel timeout timer");
            return;
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return;
        }
    }

    public DynamicRootView a() {
        return this.d();
    }

    @Override
    public void a(View view, int n2, c c2) {
        com.bytedance.sdk.component.adexpress.b.h h2 = this.e;
        if (h2 != null) {
            h2.a(view, n2, c2);
        }
    }

    @Override
    public void a(com.bytedance.sdk.component.adexpress.b.g g2) {
        this.d = g2;
        int n2 = this.f.f();
        if (n2 < 0) {
            int n3 = this.b instanceof com.bytedance.sdk.component.adexpress.dynamic.c.f ? 127 : 117;
            this.a.a(n3);
            return;
        }
        this.g = f.f().schedule((Runnable)new a(2), (long)n2, TimeUnit.MILLISECONDS);
        h.b().postDelayed(new Runnable(){

            public void run() {
                a.this.f();
            }
        }, this.f.i());
    }

    public void a(com.bytedance.sdk.component.adexpress.b.h h2) {
        this.e = h2;
    }

    @Override
    public void a(n n2) {
        if (this.h.get()) {
            return;
        }
        this.h.set(true);
        if (n2.c() && this.g()) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            this.a.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
            this.d.a((View)this.a(), n2);
            return;
        }
        this.d.a(n2.j());
    }

    public void b() {
        this.a((View)this.a());
    }

    @Override
    public int c() {
        if (this.b instanceof com.bytedance.sdk.component.adexpress.dynamic.c.f) {
            return 3;
        }
        return 2;
    }

    public DynamicRootView d() {
        return this.a;
    }

    @Override
    public /* synthetic */ View e() {
        return this.a();
    }

    private class a
    implements Runnable {
        private int b;

        public a(int n2) {
            this.b = n2;
        }

        public void run() {
            if (this.b == 2) {
                l.b("DynamicRender", "Dynamic parse time out");
                int n2 = a.this.b instanceof com.bytedance.sdk.component.adexpress.dynamic.c.f ? 127 : 117;
                a.this.a.a(n2);
            }
        }
    }

}


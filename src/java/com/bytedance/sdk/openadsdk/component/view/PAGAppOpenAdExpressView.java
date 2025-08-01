/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  com.bykv.vk.openvk.component.video.api.d.c
 *  com.bykv.vk.openvk.component.video.api.d.c$a
 *  com.bytedance.sdk.component.adexpress.b.d
 *  com.bytedance.sdk.component.adexpress.b.m
 *  com.bytedance.sdk.component.adexpress.b.m$a
 *  com.bytedance.sdk.component.adexpress.b.n
 *  com.bytedance.sdk.component.adexpress.c
 *  com.bytedance.sdk.component.adexpress.dynamic.a
 *  com.bytedance.sdk.component.utils.l
 *  com.bytedance.sdk.openadsdk.AdSlot
 *  com.bytedance.sdk.openadsdk.component.f.a
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.utils.aa
 *  com.bytedance.sdk.openadsdk.utils.ad
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.component.view;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bykv.vk.openvk.component.video.api.d.c;
import com.bytedance.sdk.component.adexpress.b.d;
import com.bytedance.sdk.component.adexpress.b.m;
import com.bytedance.sdk.component.adexpress.b.n;
import com.bytedance.sdk.component.adexpress.c;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.component.g.a;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.bytedance.sdk.openadsdk.utils.ad;
import org.json.JSONObject;

public class PAGAppOpenAdExpressView
extends NativeExpressView {
    boolean a = true;
    private FrameLayout b;
    private com.bytedance.sdk.openadsdk.component.f.a c;
    private c.a d;

    public PAGAppOpenAdExpressView(Context context, q q2, AdSlot adSlot, String string) {
        super(context, q2, adSlot, string, true);
    }

    private void c(n n2) {
        if (n2 == null) {
            return;
        }
        if (n2.a() != null) {
            if (this.a) {
                FrameLayout frameLayout;
                n2.a().setTag(com.bytedance.sdk.component.adexpress.dynamic.a.f, (Object)1);
                ((FrameLayout)n2.a()).removeAllViews();
                this.b = frameLayout = (FrameLayout)n2.a();
                ((FrameLayout.LayoutParams)frameLayout.getLayoutParams()).gravity = 17;
                this.a = false;
            }
            return;
        }
        double d2 = n2.f();
        double d3 = n2.g();
        double d4 = n2.h();
        double d5 = n2.i();
        int n3 = ad.b((Context)this.g, (float)((float)d2));
        int n4 = ad.b((Context)this.g, (float)((float)d3));
        int n5 = ad.b((Context)this.g, (float)((float)d4));
        int n6 = ad.b((Context)this.g, (float)((float)d5));
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("vW x vH =");
        stringBuilder.append(d4);
        stringBuilder.append("x");
        stringBuilder.append(d5);
        l.b((String)"ExpressView", (String)stringBuilder.toString());
        if (d5 != 0.0) {
            if (d4 == 0.0) {
                return;
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams)this.b.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(n5, n6);
            }
            layoutParams.width = n5;
            layoutParams.height = n6;
            layoutParams.topMargin = n4;
            layoutParams.leftMargin = n3;
            if (Build.VERSION.SDK_INT >= 17) {
                layoutParams.setMarginStart(layoutParams.leftMargin);
                layoutParams.setMarginEnd(layoutParams.rightMargin);
            }
            this.b.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        }
    }

    @Override
    public void a() {
        com.bytedance.sdk.openadsdk.component.f.a a2 = this.c;
        if (a2 != null) {
            a2.a((View)this);
        }
    }

    @Override
    public void a(int n2) {
        super.a(n2);
    }

    @Override
    public void a(View view, int n2, c c2) {
        if (n2 != -1 && c2 != null && n2 == 3) {
            this.e();
            return;
        }
        super.a(view, n2, c2);
    }

    @Override
    public void a(d<? extends View> d2, n n2) {
        if (n2 != null && n2.c()) {
            this.b(n2);
        }
        super.a(d2, n2);
    }

    @Override
    protected void a(m.a a2) {
        a2.e(a.b());
    }

    @Override
    protected void a(JSONObject jSONObject) {
        int n2 = this.j == null ? 0 : this.j.aZ();
        a.a(jSONObject, n2);
    }

    @Override
    public void b() {
        super.b();
    }

    public void b(final n n2) {
        if (n2 == null) {
            return;
        }
        aa.a((Runnable)new Runnable(){

            public void run() {
                PAGAppOpenAdExpressView.this.c(n2);
            }
        });
    }

    @Override
    public void e() {
        com.bytedance.sdk.openadsdk.component.f.a a2 = this.c;
        if (a2 != null) {
            a2.b((View)this);
        }
    }

    @Override
    protected void g() {
        FrameLayout frameLayout;
        this.m = true;
        this.b = frameLayout = new FrameLayout(this.g);
        this.addView((View)frameLayout, (ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, -1));
        super.g();
    }

    @Override
    public int getDynamicShowType() {
        if (this.w == null) {
            return 1;
        }
        return super.getDynamicShowType();
    }

    @Override
    protected int getRenderTimeout() {
        return a.a(this.j, o.d().g(String.valueOf((int)this.j.aZ())));
    }

    public FrameLayout getVideoFrameLayout() {
        return this.b;
    }

    @Override
    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    public void setExpressVideoListenerProxy(c.a a2) {
        this.d = a2;
    }

    public void setTopListener(com.bytedance.sdk.openadsdk.component.f.a a2) {
        this.c = a2;
    }

}


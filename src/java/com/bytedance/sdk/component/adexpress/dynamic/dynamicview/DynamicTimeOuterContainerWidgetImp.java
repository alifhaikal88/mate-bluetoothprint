/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.text.TextUtils
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  com.bytedance.sdk.component.adexpress.b.m
 *  com.bytedance.sdk.component.adexpress.c.d
 *  com.bytedance.sdk.component.adexpress.c.e
 *  com.bytedance.sdk.component.adexpress.d
 *  com.bytedance.sdk.component.adexpress.dynamic.b.e
 *  com.bytedance.sdk.component.adexpress.dynamic.b.g
 *  com.bytedance.sdk.component.adexpress.dynamic.b.h
 *  com.bytedance.sdk.component.adexpress.dynamic.c
 *  com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp
 *  com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 */
package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.b.m;
import com.bytedance.sdk.component.adexpress.c.e;
import com.bytedance.sdk.component.adexpress.d;
import com.bytedance.sdk.component.adexpress.dynamic.b.g;
import com.bytedance.sdk.component.adexpress.dynamic.b.h;
import com.bytedance.sdk.component.adexpress.dynamic.c;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView;
import java.util.List;

public class DynamicTimeOuterContainerWidgetImp
extends DynamicBaseWidgetImp
implements c {
    int a;
    boolean b;
    private int t;
    private int u = 0;
    private boolean v;

    public DynamicTimeOuterContainerWidgetImp(Context context, DynamicRootView dynamicRootView, h h2) {
        super(context, dynamicRootView, h2);
        this.setTag((Object)this.getClickArea());
        this.a();
        dynamicRootView.setTimeOutListener((c)this);
    }

    private void a() {
        List list = this.m.k();
        if (list != null) {
            if (list.size() <= 0) {
                return;
            }
            for (h h2 : list) {
                if (!TextUtils.equals((CharSequence)"skip-with-time-skip-btn", (CharSequence)h2.j().b())) continue;
                boolean bl = d.b();
                int n2 = 0;
                if (bl) {
                    n2 = h2.m();
                }
                this.t = (int)e.a((Context)this.k, (float)(h2.h() + (float)n2));
                this.a = this.g - this.t;
                break;
            }
            this.u = this.g - this.a;
        }
    }

    public void a(CharSequence charSequence, boolean bl, int n2, boolean bl2) {
        if (bl2 && this.v != bl2) {
            this.v = bl2;
            this.f();
            return;
        }
        if (bl && this.b != bl) {
            this.b = bl;
            this.f();
        }
        this.b = bl;
    }

    public void f() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = this.b ? this.i : this.i + this.u;
        if (this.v && this.l != null) {
            layoutParams.leftMargin = this.i + this.u - (int)e.a((Context)d.a(), (float)this.l.c()) - (int)e.a((Context)d.a(), (float)this.l.d());
        }
        if (d.b()) {
            layoutParams.topMargin = this.j - (int)e.a((Context)d.a(), (float)this.l.b());
        }
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams.setMarginStart(layoutParams.leftMargin);
            layoutParams.setMarginEnd(layoutParams.rightMargin);
        }
        this.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
    }

    protected FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    public boolean i() {
        if (com.bytedance.sdk.component.adexpress.c.d.b((String)this.n.getRenderRequest().d())) {
            return true;
        }
        super.i();
        this.setPadding((int)e.a((Context)d.a(), (float)this.l.c()), (int)e.a((Context)d.a(), (float)this.l.b()), (int)e.a((Context)d.a(), (float)this.l.d()), (int)e.a((Context)d.a(), (float)this.l.a()));
        return true;
    }

    protected void onMeasure(int n2, int n3) {
        super.onMeasure(n2, n3);
        if (this.v && this.l != null) {
            this.setMeasuredDimension(this.t + (int)e.a((Context)d.a(), (float)this.l.c()) + (int)e.a((Context)d.a(), (float)this.l.d()), this.h);
            return;
        }
        if (this.b) {
            this.setMeasuredDimension(this.g, this.h);
            return;
        }
        this.setMeasuredDimension(this.a, this.h);
    }
}


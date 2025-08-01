/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.util.AttributeSet
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  com.bytedance.sdk.component.adexpress.b.m
 *  com.bytedance.sdk.component.adexpress.d
 *  com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp
 *  com.bytedance.sdk.component.adexpress.widget.TTRatingBar2
 *  java.lang.Object
 */
package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.b.m;
import com.bytedance.sdk.component.adexpress.c.e;
import com.bytedance.sdk.component.adexpress.d;
import com.bytedance.sdk.component.adexpress.dynamic.b.g;
import com.bytedance.sdk.component.adexpress.dynamic.b.h;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView;
import com.bytedance.sdk.component.adexpress.widget.TTRatingBar2;

public class DynamicStarView
extends DynamicBaseWidgetImp {
    private int a = 0;

    public DynamicStarView(Context context, DynamicRootView dynamicRootView, h h2) {
        super(context, dynamicRootView, h2);
        this.o = new TTRatingBar2(context, null);
        this.o.setTag((Object)this.getClickArea());
        this.addView(this.o, (ViewGroup.LayoutParams)this.getWidgetLayoutParams());
    }

    public void f() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.g, this.h);
        layoutParams.topMargin = this.j;
        layoutParams.leftMargin = this.i + this.a;
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams.setMarginStart(layoutParams.leftMargin);
            layoutParams.setMarginEnd(layoutParams.rightMargin);
        }
        this.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
    }

    protected FrameLayout.LayoutParams getWidgetLayoutParams() {
        int n2 = (int)(5.0f * e.a(d.a(), this.l.e()) + e.a(d.a(), (float)this.l.c() + e.a(d.a(), this.l.d())));
        if (this.g > n2 && 4 == this.l.h()) {
            this.a = (this.g - n2) / 2;
        }
        this.g = n2;
        return new FrameLayout.LayoutParams(this.g, this.h);
    }

    public boolean i() {
        super.i();
        double d2 = this.l.m();
        if (d.b() && (d2 < 0.0 || d2 > 5.0 || this.n != null && this.n.getRenderRequest() != null && this.n.getRenderRequest().j() != 4)) {
            this.o.setVisibility(8);
            return true;
        }
        double d3 = !(d2 < 0.0) && !(d2 > 5.0) ? d2 : 5.0;
        this.o.setVisibility(0);
        ((TTRatingBar2)this.o).a(d3, this.l.g(), (int)this.l.e(), (int)e.a(this.k, this.l.b()) + (int)e.a(this.k, this.l.a()) + (int)e.a(this.k, this.l.e()));
        return true;
    }
}


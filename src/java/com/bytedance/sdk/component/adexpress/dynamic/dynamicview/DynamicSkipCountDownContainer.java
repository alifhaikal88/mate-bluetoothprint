/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.drawable.Drawable
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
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
 *  java.util.List
 */
package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.c.e;
import com.bytedance.sdk.component.adexpress.d;
import com.bytedance.sdk.component.adexpress.dynamic.b.g;
import com.bytedance.sdk.component.adexpress.dynamic.b.h;
import com.bytedance.sdk.component.adexpress.dynamic.c;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView;
import java.util.List;

public class DynamicSkipCountDownContainer
extends DynamicBaseWidgetImp
implements c {
    private int a;
    private int b;
    private int t;

    public DynamicSkipCountDownContainer(Context context, DynamicRootView dynamicRootView, h h2) {
        super(context, dynamicRootView, h2);
        this.setTag((Object)this.getClickArea());
        dynamicRootView.setTimeOutListener((c)this);
        this.a();
    }

    private void a() {
        List list = this.m.k();
        if (list != null) {
            if (list.size() <= 0) {
                return;
            }
            for (h h2 : list) {
                if (h2.j().a() == 21) {
                    this.a = (int)((float)this.g - e.a((Context)this.k, (float)h2.h()));
                }
                if (h2.j().a() != 20) continue;
                this.b = (int)((float)this.g - e.a((Context)this.k, (float)h2.h()));
            }
        }
    }

    public void a(CharSequence charSequence, boolean bl, int n2, boolean bl2) {
        this.t = n2;
    }

    public void f() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = this.i;
        layoutParams.topMargin = this.j;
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
        if (Build.VERSION.SDK_INT >= 16) {
            this.setBackground(this.getBackgroundDrawable());
        }
        this.setPadding((int)e.a((Context)d.a(), (float)this.l.c()), (int)e.a((Context)d.a(), (float)this.l.b()), (int)e.a((Context)d.a(), (float)this.l.d()), (int)e.a((Context)d.a(), (float)this.l.a()));
        return true;
    }

    protected void onMeasure(int n2, int n3) {
        super.onMeasure(n2, n3);
        if (this.t == 0) {
            this.setMeasuredDimension(this.b, this.h);
            return;
        }
        this.setMeasuredDimension(this.a, this.h);
    }
}


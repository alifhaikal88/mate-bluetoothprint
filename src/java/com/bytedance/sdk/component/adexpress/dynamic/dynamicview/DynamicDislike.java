/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  com.bytedance.sdk.component.adexpress.c.e
 *  com.bytedance.sdk.component.adexpress.dynamic.b.g
 *  com.bytedance.sdk.component.adexpress.dynamic.b.h
 *  com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp
 *  com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView
 *  com.bytedance.sdk.component.adexpress.widget.DislikeView
 *  java.lang.Object
 */
package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.c.e;
import com.bytedance.sdk.component.adexpress.dynamic.b.g;
import com.bytedance.sdk.component.adexpress.dynamic.b.h;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView;
import com.bytedance.sdk.component.adexpress.widget.DislikeView;

public class DynamicDislike
extends DynamicBaseWidgetImp {
    public DynamicDislike(Context context, DynamicRootView dynamicRootView, h h2) {
        super(context, dynamicRootView, h2);
        this.o = new DislikeView(context);
        this.o.setTag((Object)3);
        this.addView(this.o, (ViewGroup.LayoutParams)this.getWidgetLayoutParams());
        dynamicRootView.setDislikeView(this.o);
    }

    public boolean i() {
        super.i();
        int n2 = (int)e.a((Context)this.k, (float)this.l.q());
        if (this.o instanceof DislikeView) {
            ((DislikeView)this.o).setRadius((int)e.a((Context)this.k, (float)this.l.o()));
            ((DislikeView)this.o).setStrokeWidth(n2);
            ((DislikeView)this.o).setStrokeColor(this.l.p());
            ((DislikeView)this.o).setBgColor(this.l.y());
            ((DislikeView)this.o).setDislikeColor(this.l.g());
            ((DislikeView)this.o).setDislikeWidth((int)e.a((Context)this.k, (float)1.0f));
        }
        return true;
    }
}


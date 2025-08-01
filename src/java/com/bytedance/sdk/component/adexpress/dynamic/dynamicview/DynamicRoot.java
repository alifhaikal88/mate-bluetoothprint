/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Bitmap
 *  android.graphics.drawable.GradientDrawable
 *  android.graphics.drawable.GradientDrawable$Orientation
 *  com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp
 */
package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import com.bytedance.sdk.component.adexpress.dynamic.b.h;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.a;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.b;

public class DynamicRoot
extends DynamicBaseWidgetImp {
    public b a;

    public DynamicRoot(Context context, DynamicRootView dynamicRootView, h h2) {
        super(context, dynamicRootView, h2);
    }

    protected GradientDrawable a(GradientDrawable.Orientation orientation, int[] arrn) {
        b b2;
        this.a = b2 = new b(orientation, arrn);
        return b2;
    }

    protected b a(Bitmap bitmap) {
        a a2 = new a(bitmap, this.a);
        this.a = a2;
        return a2;
    }

    protected GradientDrawable getDrawable() {
        b b2;
        this.a = b2 = new b();
        return b2;
    }

    public boolean i() {
        return super.i();
    }
}


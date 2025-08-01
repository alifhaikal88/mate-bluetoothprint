/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 */
package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.b.h;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView;

public class DynamicLeisureWidget
extends DynamicBaseWidgetImp {
    public DynamicLeisureWidget(Context context, DynamicRootView dynamicRootView, h h2) {
        super(context, dynamicRootView, h2);
    }

    @Override
    protected FrameLayout.LayoutParams getWidgetLayoutParams() {
        this.g = 0;
        this.h = 0;
        return super.getWidgetLayoutParams();
    }
}


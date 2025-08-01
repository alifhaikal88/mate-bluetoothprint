/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.PorterDuff
 *  android.graphics.PorterDuff$Mode
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.ImageView
 *  android.widget.ImageView$ScaleType
 *  com.bytedance.sdk.component.adexpress.d
 *  com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp
 *  java.lang.Math
 *  java.lang.Object
 */
package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.d;
import com.bytedance.sdk.component.adexpress.dynamic.b.g;
import com.bytedance.sdk.component.adexpress.dynamic.b.h;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView;
import com.bytedance.sdk.component.utils.s;

public class DynamicLogoUnion
extends DynamicBaseWidgetImp {
    public DynamicLogoUnion(Context context, DynamicRootView dynamicRootView, h h2) {
        super(context, dynamicRootView, h2);
        this.o = new ImageView(context);
        this.o.setTag((Object)this.getClickArea());
        if (d.b()) {
            this.h = Math.max((int)dynamicRootView.getLogoUnionHeight(), (int)this.h);
        }
        this.addView(this.o, (ViewGroup.LayoutParams)this.getWidgetLayoutParams());
    }

    public boolean i() {
        super.i();
        if (d.b()) {
            ((ImageView)this.o).setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            ((ImageView)this.o).setImageResource(s.d(this.getContext(), "tt_ad_logo_reward_full"));
        } else {
            ((ImageView)this.o).setImageResource(s.d(this.getContext(), "tt_ad_logo"));
        }
        ((ImageView)this.o).setColorFilter(this.l.g(), PorterDuff.Mode.SRC_IN);
        return true;
    }
}


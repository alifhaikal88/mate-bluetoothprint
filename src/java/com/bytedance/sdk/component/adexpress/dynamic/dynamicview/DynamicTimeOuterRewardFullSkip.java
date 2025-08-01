/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.drawable.Drawable
 *  android.graphics.drawable.GradientDrawable
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.ImageView
 *  android.widget.ImageView$ScaleType
 *  com.bytedance.sdk.component.adexpress.b.m
 *  com.bytedance.sdk.component.adexpress.dynamic.b.g
 *  com.bytedance.sdk.component.adexpress.dynamic.b.h
 *  com.bytedance.sdk.component.adexpress.dynamic.c
 *  com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp
 *  com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView
 *  com.bytedance.sdk.component.utils.s
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.b.m;
import com.bytedance.sdk.component.adexpress.dynamic.b.g;
import com.bytedance.sdk.component.adexpress.dynamic.b.h;
import com.bytedance.sdk.component.adexpress.dynamic.c;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView;
import com.bytedance.sdk.component.utils.s;

public class DynamicTimeOuterRewardFullSkip
extends DynamicBaseWidgetImp
implements c {
    private boolean a;

    public DynamicTimeOuterRewardFullSkip(Context context, DynamicRootView dynamicRootView, h h2) {
        super(context, dynamicRootView, h2);
        if (dynamicRootView.getRenderRequest() != null) {
            this.a = dynamicRootView.getRenderRequest().m();
        }
        this.g = this.h;
        this.o = new ImageView(context);
        this.o.setTag((Object)this.getClickArea());
        this.addView(this.o, (ViewGroup.LayoutParams)this.getWidgetLayoutParams());
        dynamicRootView.setTimeOutListener((c)this);
    }

    public void a(CharSequence charSequence, boolean bl, int n2, boolean bl2) {
        if (bl) {
            this.setVisibility(0);
            return;
        }
        int n3 = bl2 ? 0 : 8;
        this.setVisibility(n3);
    }

    public boolean i() {
        super.i();
        ((ImageView)this.o).setScaleType(ImageView.ScaleType.CENTER_CROP);
        GradientDrawable gradientDrawable = (GradientDrawable)s.c((Context)this.getContext(), (String)"tt_ad_skip_btn_bg");
        gradientDrawable.setCornerRadius((float)(this.h / 2));
        gradientDrawable.setColor(this.l.y());
        ((ImageView)this.o).setBackgroundDrawable((Drawable)gradientDrawable);
        int n2 = this.a ? s.d((Context)this.getContext(), (String)"tt_close_move_details_normal") : s.d((Context)this.getContext(), (String)"tt_skip_btn_wrapper");
        ((ImageView)this.o).setImageResource(n2);
        this.setVisibility(8);
        return true;
    }
}


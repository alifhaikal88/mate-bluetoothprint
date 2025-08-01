/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.drawable.Drawable
 *  android.graphics.drawable.GradientDrawable
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.ImageView
 *  android.widget.ImageView$ScaleType
 *  com.bytedance.sdk.component.adexpress.b.m
 *  com.bytedance.sdk.component.adexpress.c.d
 *  com.bytedance.sdk.component.adexpress.dynamic.b
 *  com.bytedance.sdk.component.adexpress.dynamic.b.g
 *  com.bytedance.sdk.component.adexpress.dynamic.b.h
 *  com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp
 *  com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView
 *  com.bytedance.sdk.component.utils.s
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.b.m;
import com.bytedance.sdk.component.adexpress.c.d;
import com.bytedance.sdk.component.adexpress.dynamic.b;
import com.bytedance.sdk.component.adexpress.dynamic.b.g;
import com.bytedance.sdk.component.adexpress.dynamic.b.h;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView;
import com.bytedance.sdk.component.utils.s;

public class DynamicMutedView
extends DynamicBaseWidgetImp
implements b {
    public DynamicMutedView(Context context, DynamicRootView dynamicRootView, h h2) {
        super(context, dynamicRootView, h2);
        this.o = new ImageView(context);
        this.o.setTag((Object)5);
        this.addView(this.o, (ViewGroup.LayoutParams)this.getWidgetLayoutParams());
        dynamicRootView.setMuteListener((b)this);
    }

    public boolean e() {
        return true;
    }

    public boolean i() {
        super.i();
        if (d.b((String)this.n.getRenderRequest().d())) {
            ((ImageView)this.o).setScaleType(ImageView.ScaleType.FIT_CENTER);
        } else {
            ((ImageView)this.o).setScaleType(ImageView.ScaleType.CENTER);
        }
        this.setSoundMute(this.n.b);
        GradientDrawable gradientDrawable = (GradientDrawable)s.c((Context)this.getContext(), (String)"tt_ad_skip_btn_bg");
        gradientDrawable.setCornerRadius((float)(this.h / 2));
        gradientDrawable.setColor(this.l.y());
        ((ImageView)this.o).setBackgroundDrawable((Drawable)gradientDrawable);
        return true;
    }

    public void setSoundMute(boolean bl) {
        int n2 = d.b((String)this.n.getRenderRequest().d()) ? (bl ? s.d((Context)this.getContext(), (String)"tt_reward_full_mute") : s.d((Context)this.getContext(), (String)"tt_reward_full_unmute")) : (bl ? s.d((Context)this.getContext(), (String)"tt_mute") : s.d((Context)this.getContext(), (String)"tt_unmute"));
        ((ImageView)this.o).setImageResource(n2);
        if (((ImageView)this.o).getDrawable() != null && Build.VERSION.SDK_INT >= 19) {
            ((ImageView)this.o).getDrawable().setAutoMirrored(true);
        }
    }
}


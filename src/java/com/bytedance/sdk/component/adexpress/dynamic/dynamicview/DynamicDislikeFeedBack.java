/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.drawable.Drawable
 *  android.graphics.drawable.GradientDrawable
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.text.TextUtils
 *  android.text.TextUtils$TruncateAt
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.ImageView
 *  android.widget.ImageView$ScaleType
 *  android.widget.TextView
 *  com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.b.m;
import com.bytedance.sdk.component.adexpress.c.e;
import com.bytedance.sdk.component.adexpress.d;
import com.bytedance.sdk.component.adexpress.dynamic.b.g;
import com.bytedance.sdk.component.adexpress.dynamic.b.h;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView;
import com.bytedance.sdk.component.utils.s;

public class DynamicDislikeFeedBack
extends DynamicBaseWidgetImp {
    public DynamicDislikeFeedBack(Context context, DynamicRootView dynamicRootView, h h2) {
        super(context, dynamicRootView, h2);
        if (d.b()) {
            this.o = new ImageView(context);
            ((ImageView)this.o).setScaleType(ImageView.ScaleType.CENTER_CROP);
            this.g = this.h;
        } else {
            this.o = new TextView(context);
        }
        this.o.setTag((Object)3);
        this.addView(this.o, (ViewGroup.LayoutParams)this.getWidgetLayoutParams());
        dynamicRootView.setDislikeView(this.o);
        if (dynamicRootView.getRenderRequest() != null && !dynamicRootView.getRenderRequest().h()) {
            this.o.setVisibility(8);
            this.setVisibility(8);
        }
    }

    public String getText() {
        return s.a(d.a(), "tt_reward_feedback");
    }

    public boolean i() {
        super.i();
        if (d.b()) {
            GradientDrawable gradientDrawable = (GradientDrawable)s.c(this.getContext(), "tt_ad_skip_btn_bg");
            gradientDrawable.setCornerRadius((float)(this.h / 2));
            gradientDrawable.setColor(this.l.y());
            ((ImageView)this.o).setBackgroundDrawable((Drawable)gradientDrawable);
            ((ImageView)this.o).setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            ((ImageView)this.o).setImageResource(s.d(this.getContext(), "tt_reward_full_feedback"));
            return true;
        }
        ((TextView)this.o).setText((CharSequence)this.getText());
        if (Build.VERSION.SDK_INT >= 17) {
            this.o.setTextAlignment(this.l.h());
        }
        ((TextView)this.o).setTextColor(this.l.g());
        ((TextView)this.o).setTextSize(this.l.e());
        if (Build.VERSION.SDK_INT >= 16) {
            this.o.setBackground(this.getBackgroundDrawable());
        }
        if (!this.l.v()) {
            ((TextView)this.o).setMaxLines(1);
            ((TextView)this.o).setGravity(17);
            ((TextView)this.o).setEllipsize(TextUtils.TruncateAt.END);
        } else {
            int n2 = this.l.w();
            if (n2 > 0) {
                ((TextView)this.o).setLines(n2);
                ((TextView)this.o).setEllipsize(TextUtils.TruncateAt.END);
            }
        }
        this.o.setPadding((int)e.a(d.a(), this.l.c()), (int)e.a(d.a(), this.l.b()), (int)e.a(d.a(), this.l.d()), (int)e.a(d.a(), this.l.a()));
        ((TextView)this.o).setGravity(17);
        return true;
    }
}


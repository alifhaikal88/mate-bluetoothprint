/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.text.TextUtils
 *  android.text.TextUtils$TruncateAt
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.TextView
 *  com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.d;
import com.bytedance.sdk.component.adexpress.dynamic.animation.view.AnimationButton;
import com.bytedance.sdk.component.adexpress.dynamic.b.e;
import com.bytedance.sdk.component.adexpress.dynamic.b.g;
import com.bytedance.sdk.component.adexpress.dynamic.b.h;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView;

public class DynamicButton
extends DynamicBaseWidgetImp {
    public DynamicButton(Context context, DynamicRootView dynamicRootView, h h2) {
        super(context, dynamicRootView, h2);
        this.o = new AnimationButton(context);
        this.o.setTag((Object)this.getClickArea());
        this.addView(this.o, (ViewGroup.LayoutParams)this.getWidgetLayoutParams());
    }

    protected FrameLayout.LayoutParams getWidgetLayoutParams() {
        if (d.b() && "fillButton".equals((Object)this.m.j().b())) {
            ((TextView)this.o).setEllipsize(TextUtils.TruncateAt.END);
            ((TextView)this.o).setMaxLines(1);
            FrameLayout.LayoutParams layoutParams = super.getWidgetLayoutParams();
            layoutParams.width -= 2 * this.l.r();
            layoutParams.height -= 2 * this.l.r();
            layoutParams.topMargin += this.l.r();
            layoutParams.leftMargin += this.l.r();
            if (Build.VERSION.SDK_INT >= 17) {
                layoutParams.setMarginStart(layoutParams.leftMargin);
                layoutParams.setMarginEnd(layoutParams.rightMargin);
            }
            return layoutParams;
        }
        return super.getWidgetLayoutParams();
    }

    public boolean i() {
        super.i();
        if (TextUtils.equals((CharSequence)"download-progress-button", (CharSequence)this.m.j().b()) && TextUtils.isEmpty((CharSequence)this.l.j())) {
            this.o.setVisibility(4);
            return true;
        }
        if (Build.VERSION.SDK_INT >= 17) {
            this.o.setTextAlignment(this.l.h());
        }
        ((TextView)this.o).setText((CharSequence)this.l.j());
        ((TextView)this.o).setTextColor(this.l.g());
        ((TextView)this.o).setTextSize(this.l.e());
        ((TextView)this.o).setGravity(17);
        ((TextView)this.o).setIncludeFontPadding(false);
        if ("fillButton".equals((Object)this.m.j().b())) {
            this.o.setPadding(0, 0, 0, 0);
            return true;
        }
        this.o.setPadding(this.l.c(), this.l.b(), this.l.d(), this.l.a());
        return true;
    }
}


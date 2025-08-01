/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  java.lang.String
 */
package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.c.e;
import com.bytedance.sdk.component.adexpress.dynamic.b.g;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.dynamic.interact.o;
import com.bytedance.sdk.component.adexpress.widget.ClickSlideUpView;
import com.bytedance.sdk.component.adexpress.widget.SlideUpView;

public class c
extends o<ClickSlideUpView> {
    public c(Context context, DynamicBaseWidget dynamicBaseWidget, g g2) {
        super(context, dynamicBaseWidget, g2);
        this.a(g2);
    }

    private void a(g g2) {
        this.a = new ClickSlideUpView(this.b);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = (int)e.a(this.b, g2.N());
        this.a.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        this.a.setSlideText(this.d.R());
        if (this.a instanceof ClickSlideUpView) {
            ((ClickSlideUpView)this.a).setButtonText(this.d.j());
        }
    }

    @Override
    public void a() {
        this.a.a();
    }

    @Override
    public void b() {
        this.a.b();
    }

    @Override
    protected void c() {
    }
}


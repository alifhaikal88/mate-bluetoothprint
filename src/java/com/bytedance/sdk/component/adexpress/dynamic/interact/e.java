/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  com.bytedance.sdk.component.adexpress.dynamic.interact.o
 *  com.bytedance.sdk.component.adexpress.widget.ShakeClickView
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.b.g;
import com.bytedance.sdk.component.adexpress.dynamic.d.a;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.dynamic.interact.o;
import com.bytedance.sdk.component.adexpress.widget.ClickSlideUpShakeView;
import com.bytedance.sdk.component.adexpress.widget.ShakeAnimationView;
import com.bytedance.sdk.component.adexpress.widget.ShakeClickView;
import com.bytedance.sdk.component.adexpress.widget.SlideUpView;

public class e
extends o<ClickSlideUpShakeView> {
    public e(Context context, DynamicBaseWidget dynamicBaseWidget, g g2, int n2, int n3, int n4) {
        super(context, dynamicBaseWidget, g2);
        this.b = context;
        this.d = g2;
        this.c = dynamicBaseWidget;
        this.a(n2, n3, n4, g2);
    }

    private void a(int n2, int n3, int n4, g g2) {
        this.a = new ClickSlideUpShakeView(this.b, n2, n3, n4);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int)com.bytedance.sdk.component.adexpress.c.e.a(this.b, 300.0f));
        layoutParams.gravity = 81;
        Context context = this.b;
        float f2 = g2.N() > 0 ? (float)g2.N() : 0.0f;
        layoutParams.bottomMargin = (int)com.bytedance.sdk.component.adexpress.c.e.a(context, f2);
        this.a.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        this.a.setClipChildren(false);
        this.a.setSlideText(this.d.R());
        if (this.a instanceof ClickSlideUpShakeView) {
            ((ClickSlideUpShakeView)this.a).setShakeText(this.d.T());
            final ShakeClickView shakeClickView = ((ClickSlideUpShakeView)this.a).getShakeView();
            if (shakeClickView != null) {
                shakeClickView.setOnShakeViewListener(new ShakeAnimationView.a(){});
                shakeClickView.setOnClickListener((View.OnClickListener)this.c.getDynamicClickListener());
            }
        }
    }

    protected void c() {
    }

}


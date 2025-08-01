/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.c.e;
import com.bytedance.sdk.component.adexpress.dynamic.b.g;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.dynamic.interact.f;
import com.bytedance.sdk.component.adexpress.widget.DynamicUnlockView;

public class p
implements f<DynamicUnlockView> {
    private final DynamicUnlockView a;

    public p(Context context, DynamicBaseWidget dynamicBaseWidget, g g2) {
        DynamicUnlockView dynamicUnlockView;
        this.a = dynamicUnlockView = new DynamicUnlockView(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 81;
        float f2 = g2.N() > 0 ? (float)g2.N() : 0.0f;
        layoutParams.bottomMargin = (int)e.a(context, f2);
        dynamicUnlockView.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        dynamicUnlockView.setClipChildren(false);
        dynamicUnlockView.setText(g2.R());
    }

    @Override
    public void a() {
        DynamicUnlockView dynamicUnlockView = this.a;
        if (dynamicUnlockView != null) {
            dynamicUnlockView.a();
        }
    }

    @Override
    public void b() {
        DynamicUnlockView dynamicUnlockView = this.a;
        if (dynamicUnlockView != null) {
            dynamicUnlockView.b();
        }
    }

    public DynamicUnlockView c() {
        return this.a;
    }

    @Override
    public /* synthetic */ ViewGroup d() {
        return this.c();
    }
}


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
import com.bytedance.sdk.component.adexpress.widget.DynamicBrushMaskView;

public class a
implements f<DynamicBrushMaskView> {
    private DynamicBrushMaskView a;

    public a(Context context, DynamicBaseWidget dynamicBaseWidget, g g2) {
        this.a = new DynamicBrushMaskView(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 81;
        float f2 = g2.N() > 0 ? (float)g2.N() : 0.0f;
        layoutParams.bottomMargin = (int)e.a(context, f2);
        this.a.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        this.a.setClipChildren(false);
        this.a.setBrushText(g2.R());
    }

    @Override
    public void a() {
        DynamicBrushMaskView dynamicBrushMaskView = this.a;
        if (dynamicBrushMaskView != null) {
            dynamicBrushMaskView.a();
        }
    }

    @Override
    public void b() {
        DynamicBrushMaskView dynamicBrushMaskView = this.a;
        if (dynamicBrushMaskView != null) {
            dynamicBrushMaskView.c();
        }
    }

    public DynamicBrushMaskView c() {
        return this.a;
    }

    @Override
    public /* synthetic */ ViewGroup d() {
        return this.c();
    }
}


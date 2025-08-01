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
 */
package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.b.g;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.dynamic.interact.f;
import com.bytedance.sdk.component.adexpress.widget.PressButtonInteractView;

public class j
implements f {
    private PressButtonInteractView a;

    public j(Context context, DynamicBaseWidget dynamicBaseWidget, g g2) {
        this.a = new PressButtonInteractView(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dynamicBaseWidget.getDynamicHeight(), dynamicBaseWidget.getDynamicHeight());
        layoutParams.gravity = 8388629;
        this.a.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
    }

    @Override
    public void a() {
        this.a.a();
    }

    @Override
    public void b() {
        this.a.b();
    }

    public PressButtonInteractView c() {
        return this.a;
    }

    public /* synthetic */ ViewGroup d() {
        return this.c();
    }
}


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
import com.bytedance.sdk.component.adexpress.widget.PressInteractView;

public class k
implements f<PressInteractView> {
    private PressInteractView a;

    public k(Context context, DynamicBaseWidget dynamicBaseWidget, g g2) {
        this.a = new PressInteractView(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int)e.a(context, 180.0f), (int)e.a(context, 180.0f));
        layoutParams.gravity = 17;
        layoutParams.leftMargin = (int)e.a(context, 20.0f);
        this.a.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        this.a.setGuideText(g2.R());
    }

    @Override
    public void a() {
        this.a.a();
    }

    @Override
    public void b() {
        this.a.b();
    }

    public PressInteractView c() {
        return this.a;
    }

    @Override
    public /* synthetic */ ViewGroup d() {
        return this.c();
    }
}


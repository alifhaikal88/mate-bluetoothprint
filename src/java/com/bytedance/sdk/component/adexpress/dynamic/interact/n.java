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
import com.bytedance.sdk.component.adexpress.widget.SlideUp3DView;

public class n
implements f<SlideUp3DView> {
    private SlideUp3DView a;
    private Context b;
    private DynamicBaseWidget c;
    private g d;

    public n(Context context, DynamicBaseWidget dynamicBaseWidget, g g2) {
        this.b = context;
        this.c = dynamicBaseWidget;
        this.d = g2;
        this.c();
    }

    @Override
    public void a() {
        this.a.b();
    }

    @Override
    public void b() {
        this.a.c();
    }

    protected void c() {
        this.a = new SlideUp3DView(this.b);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int)e.a(this.b, 250.0f));
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = (int)e.a(this.b, 120.0f);
        this.a.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        this.a.setGuideText(this.d.R());
    }

    @Override
    public /* synthetic */ ViewGroup d() {
        return this.e();
    }

    public SlideUp3DView e() {
        return this.a;
    }
}


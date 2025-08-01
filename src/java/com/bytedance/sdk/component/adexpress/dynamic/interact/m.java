/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  com.bytedance.sdk.component.adexpress.widget.SlideRightView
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
import com.bytedance.sdk.component.adexpress.widget.SlideRightView;

public class m
implements f {
    private SlideRightView a;
    private Context b;
    private DynamicBaseWidget c;
    private g d;

    public m(Context context, DynamicBaseWidget dynamicBaseWidget, g g2) {
        this.b = context;
        this.c = dynamicBaseWidget;
        this.d = g2;
        this.c();
    }

    private void c() {
        this.a = new SlideRightView(this.b);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int)e.a(this.b, 120.0f), (int)e.a(this.b, 120.0f));
        layoutParams.gravity = 17;
        this.a.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        this.a.setClipChildren(false);
        this.a.setGuideText(this.d.R());
    }

    @Override
    public void a() {
        this.a.a();
    }

    @Override
    public void b() {
    }

    public ViewGroup d() {
        return this.a;
    }
}


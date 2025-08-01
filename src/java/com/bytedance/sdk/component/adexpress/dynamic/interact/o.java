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
 *  java.lang.Throwable
 */
package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.c.e;
import com.bytedance.sdk.component.adexpress.dynamic.b.g;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.dynamic.interact.f;
import com.bytedance.sdk.component.adexpress.widget.SlideUpView;

public class o<E extends SlideUpView>
implements f<E> {
    protected SlideUpView a;
    protected Context b;
    protected DynamicBaseWidget c;
    protected g d;
    protected int e;

    public o(Context context, DynamicBaseWidget dynamicBaseWidget, g g2) {
        this(context, dynamicBaseWidget, g2, 0);
    }

    public o(Context context, DynamicBaseWidget dynamicBaseWidget, g g2, int n2) {
        this.e = n2;
        this.b = context;
        this.c = dynamicBaseWidget;
        this.d = g2;
        this.c();
    }

    @Override
    public void a() {
        this.a.a();
    }

    @Override
    public void b() {
        this.a.b();
    }

    protected void c() {
        this.a = new SlideUpView(this.b, this.d.K());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int)e.a(this.b, 200.0f));
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = (int)e.a(this.b, 100 - this.e);
        this.a.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        try {
            this.a.setGuideText(this.d.R());
        }
        catch (Throwable throwable) {}
    }

    @Override
    public /* synthetic */ ViewGroup d() {
        return this.e();
    }

    public E e() {
        return (E)((Object)this.a);
    }
}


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
import com.bytedance.sdk.component.adexpress.widget.CircleLongPressView;

public class b
implements f {
    private CircleLongPressView a;

    public b(Context context, DynamicBaseWidget dynamicBaseWidget, g g2) {
        this.a = new CircleLongPressView(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int)e.a(context, 180.0f), (int)e.a(context, 180.0f));
        layoutParams.gravity = 17;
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

    public CircleLongPressView c() {
        return this.a;
    }

    public /* synthetic */ ViewGroup d() {
        return this.c();
    }
}


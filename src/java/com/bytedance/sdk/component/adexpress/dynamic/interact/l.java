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
 *  android.widget.LinearLayout
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.bytedance.sdk.component.adexpress.c.e;
import com.bytedance.sdk.component.adexpress.dynamic.b.g;
import com.bytedance.sdk.component.adexpress.dynamic.d.a;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.dynamic.interact.f;
import com.bytedance.sdk.component.adexpress.layout.TTHandShake;
import com.bytedance.sdk.component.adexpress.layout.TTHandShake16;
import com.bytedance.sdk.component.adexpress.widget.ShakeAnimationView;

public class l
implements f<ShakeAnimationView> {
    private ShakeAnimationView a;
    private Context b;
    private DynamicBaseWidget c;
    private g d;
    private String e;
    private int f;
    private int g;
    private int h;

    public l(Context context, DynamicBaseWidget dynamicBaseWidget, g g2, String string, int n2, int n3, int n4) {
        this.b = context;
        this.c = dynamicBaseWidget;
        this.d = g2;
        this.e = string;
        this.f = n2;
        this.g = n3;
        this.h = n4;
        this.e();
    }

    private void e() {
        if ("16".equals((Object)this.e)) {
            ShakeAnimationView shakeAnimationView;
            this.a = shakeAnimationView = new ShakeAnimationView(this.b, (View)new TTHandShake16(this.b), this.f, this.g, this.h);
            if (shakeAnimationView.getShakeLayout() != null) {
                this.a.getShakeLayout().setOnClickListener((View.OnClickListener)this.c.getDynamicClickListener());
            }
        } else {
            ShakeAnimationView shakeAnimationView;
            this.a = shakeAnimationView = new ShakeAnimationView(this.b, (View)new TTHandShake(this.b), this.f, this.g, this.h);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = (int)e.a(this.b, 80.0f);
        this.a.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        this.a.setShakeText(this.d.R());
        this.a.setClipChildren(false);
        this.a.setOnShakeViewListener(new ShakeAnimationView.a(){});
    }

    @Override
    public void a() {
        this.a.a();
    }

    @Override
    public void b() {
        this.a.clearAnimation();
    }

    public ShakeAnimationView c() {
        return this.a;
    }

    @Override
    public /* synthetic */ ViewGroup d() {
        return this.c();
    }

}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Canvas
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewParent
 *  android.widget.ImageView
 */
package com.bytedance.sdk.component.adexpress.dynamic.animation.view;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.dynamic.animation.view.a;
import com.bytedance.sdk.component.adexpress.dynamic.animation.view.b;
import com.bytedance.sdk.component.adexpress.dynamic.b.g;

public class AnimationImageView
extends ImageView
implements b {
    a a = new a();
    private float b;
    private float c;
    private float d;
    private float e;
    private g f;

    public AnimationImageView(Context context) {
        super(context);
    }

    public g getBrickNativeValue() {
        return this.f;
    }

    @Override
    public float getMarqueeValue() {
        return this.d;
    }

    @Override
    public float getRippleValue() {
        return this.b;
    }

    @Override
    public float getShineValue() {
        return this.c;
    }

    public float getStretchValue() {
        return this.e;
    }

    protected void onDraw(Canvas canvas) {
        g g2;
        super.onDraw(canvas);
        this.a.a(canvas, this, (View)this);
        if (this.getRippleValue() != 0.0f && (g2 = this.f) != null && g2.b() > 0) {
            ((ViewGroup)this.getParent()).setClipChildren(false);
            ((ViewGroup)this.getParent().getParent()).setClipChildren(false);
        }
    }

    protected void onSizeChanged(int n2, int n3, int n4, int n5) {
        super.onSizeChanged(n2, n3, n4, n5);
        this.a.a((View)this, n2, n3);
    }

    public void setBrickNativeValue(g g2) {
        this.f = g2;
    }

    public void setMarqueeValue(float f2) {
        this.d = f2;
        this.postInvalidate();
    }

    public void setRippleValue(float f2) {
        this.b = f2;
        this.postInvalidate();
    }

    public void setShineValue(float f2) {
        this.c = f2;
        this.postInvalidate();
    }

    public void setStretchValue(float f2) {
        this.e = f2;
        this.a.a((View)this, f2);
    }
}


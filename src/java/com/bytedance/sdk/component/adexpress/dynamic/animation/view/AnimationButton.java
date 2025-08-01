/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Canvas
 *  android.view.View
 *  android.widget.TextView
 */
package com.bytedance.sdk.component.adexpress.dynamic.animation.view;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.dynamic.animation.view.a;
import com.bytedance.sdk.component.adexpress.dynamic.animation.view.b;

public class AnimationButton
extends TextView
implements b {
    a a = new a();
    private float b;
    private float c;
    private float d;
    private float e;

    public AnimationButton(Context context) {
        super(context);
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
        super.onDraw(canvas);
        this.a.a(canvas, this, (View)this);
    }

    protected void onSizeChanged(int n2, int n3, int n4, int n5) {
        super.onSizeChanged(n2, n3, n4, n5);
        this.a.a((View)this, n2, n3);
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


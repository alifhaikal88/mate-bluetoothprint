/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Canvas
 *  android.graphics.Color
 *  android.graphics.Paint
 *  android.graphics.Paint$Style
 *  android.graphics.RectF
 *  android.util.AttributeSet
 *  android.view.View
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;

public class TwoSemicirclesView
extends View {
    private final RectF a;
    private int b;
    private int c;
    private Paint d;
    private Paint e;
    private float f = -90.0f;
    private float g = 220.0f;
    private final int h = Color.parseColor((String)"#FFFFFF");
    private final int i = Color.parseColor((String)"#C4C4C4");

    public TwoSemicirclesView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a();
        float f2 = this.g;
        this.a = new RectF(-f2, -f2, f2, f2);
    }

    private void a() {
        Paint paint;
        Paint paint2;
        this.d = paint = new Paint();
        paint.setColor(this.h);
        this.d.setStyle(Paint.Style.STROKE);
        this.d.setStrokeWidth(4.0f);
        this.d.setAlpha(20);
        this.e = paint2 = new Paint(this.d);
        paint2.setColor(this.i);
        this.e.setAlpha(255);
    }

    public Paint getPaintOne() {
        return this.d;
    }

    public Paint getPaintTwo() {
        return this.e;
    }

    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = this.a;
        float f2 = this.g;
        rectF.set(-f2, -f2, f2, f2);
        canvas.translate((float)(this.b / 2), (float)(this.c / 2));
        canvas.drawArc(this.a, this.f, 180.0f, false, this.d);
        canvas.drawArc(this.a, 180.0f + this.f, 180.0f, false, this.e);
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    protected void onSizeChanged(int n2, int n3, int n4, int n5) {
        super.onSizeChanged(n2, n3, n4, n5);
        this.b = n2;
        this.c = n3;
    }

    public void setCurrentStartAngle(float f2) {
        this.f = f2;
        this.postInvalidate();
    }

    public void setPaintOne(Paint paint) {
        this.d = paint;
        this.postInvalidate();
    }

    public void setPaintTwo(Paint paint) {
        this.e = paint;
        this.postInvalidate();
    }

    public void setRadius(float f2) {
        this.g = f2;
        this.postInvalidate();
    }
}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Canvas
 *  android.graphics.Paint
 *  android.graphics.Paint$Style
 *  android.graphics.RectF
 *  android.view.View
 */
package com.bytedance.sdk.component.adexpress.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

public class DislikeView
extends View {
    private int a;
    private int b;
    private RectF c;
    private Paint d;
    private Paint e;
    private int f;
    private Paint g;
    private int h;

    public DislikeView(Context context) {
        super(context);
        this.a();
    }

    private void a() {
        Paint paint;
        Paint paint2;
        Paint paint3;
        this.d = paint = new Paint();
        paint.setAntiAlias(true);
        this.g = paint2 = new Paint();
        paint2.setAntiAlias(true);
        this.e = paint3 = new Paint();
        paint3.setAntiAlias(true);
    }

    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = this.c;
        int n2 = this.f;
        canvas.drawRoundRect(rectF, (float)n2, (float)n2, this.e);
        RectF rectF2 = this.c;
        int n3 = this.f;
        canvas.drawRoundRect(rectF2, (float)n3, (float)n3, this.d);
        int n4 = this.a;
        float f2 = 0.3f * (float)n4;
        int n5 = this.b;
        canvas.drawLine(f2, 0.3f * (float)n5, 0.7f * (float)n4, 0.7f * (float)n5, this.g);
        int n6 = this.a;
        float f3 = 0.7f * (float)n6;
        int n7 = this.b;
        canvas.drawLine(f3, 0.3f * (float)n7, 0.3f * (float)n6, 0.7f * (float)n7, this.g);
    }

    protected void onSizeChanged(int n2, int n3, int n4, int n5) {
        super.onSizeChanged(n2, n3, n4, n5);
        this.a = n2;
        this.b = n3;
        int n6 = this.h;
        this.c = new RectF((float)n6, (float)n6, (float)(this.a - n6), (float)(this.b - n6));
    }

    public void setBgColor(int n2) {
        this.e.setStyle(Paint.Style.FILL);
        this.e.setColor(n2);
    }

    public void setDislikeColor(int n2) {
        this.g.setColor(n2);
    }

    public void setDislikeWidth(int n2) {
        this.g.setStrokeWidth((float)n2);
    }

    public void setRadius(int n2) {
        this.f = n2;
    }

    public void setStrokeColor(int n2) {
        this.d.setStyle(Paint.Style.STROKE);
        this.d.setColor(n2);
    }

    public void setStrokeWidth(int n2) {
        this.d.setStrokeWidth((float)n2);
        this.h = n2;
    }
}


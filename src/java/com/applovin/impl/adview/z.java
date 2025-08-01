/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Canvas
 *  android.graphics.Paint
 *  android.graphics.Paint$Style
 *  com.applovin.impl.adview.j
 *  com.applovin.impl.adview.j$a
 */
package com.applovin.impl.adview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.applovin.impl.adview.j;

public final class z
extends j {
    private static final Paint c = new Paint(1);
    private static final Paint d = new Paint(1);
    private static final Paint e = new Paint(1);

    public z(Context context) {
        super(context);
        c.setColor(-1);
        d.setColor(-16777216);
        Paint paint = e;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
    }

    protected float getCenter() {
        return this.getSize() / 2.0f;
    }

    protected float getCrossOffset() {
        return 10.0f * this.a;
    }

    protected float getInnerCircleOffset() {
        return 2.0f * this.a;
    }

    protected float getInnerCircleRadius() {
        return this.getCenter() - this.getInnerCircleOffset();
    }

    protected float getStrokeWidth() {
        return 3.0f * this.a;
    }

    public j.a getStyle() {
        return j.a.a;
    }

    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f2 = this.getCenter();
        canvas.drawCircle(f2, f2, f2, c);
        canvas.drawCircle(f2, f2, this.getInnerCircleRadius(), d);
        float f3 = this.getCrossOffset();
        float f4 = this.getSize() - f3;
        Paint paint = e;
        paint.setStrokeWidth(this.getStrokeWidth());
        canvas.drawLine(f3, f3, f4, f4, paint);
        canvas.drawLine(f3, f4, f4, f3, paint);
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }
}


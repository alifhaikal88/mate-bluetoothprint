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

public final class s
extends j {
    private static final Paint c = new Paint(1);
    private static final Paint d = new Paint(1);

    public s(Context context) {
        super(context);
        c.setARGB(80, 0, 0, 0);
        Paint paint = d;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
    }

    public void a(int n2) {
        this.setViewScale((float)n2 / 30.0f);
    }

    protected float getCenter() {
        return this.getSize() / 2.0f;
    }

    protected float getCrossOffset() {
        return 8.0f * this.a;
    }

    protected float getStrokeWidth() {
        return 2.0f * this.a;
    }

    public j.a getStyle() {
        return j.a.b;
    }

    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f2 = this.getCenter();
        canvas.drawCircle(f2, f2, f2, c);
        float f3 = this.getCrossOffset();
        float f4 = this.getSize() - f3;
        Paint paint = d;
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


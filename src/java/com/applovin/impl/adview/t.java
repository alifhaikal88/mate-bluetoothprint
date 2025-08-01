/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Canvas
 *  android.graphics.Paint
 *  android.graphics.Paint$Style
 *  android.graphics.Path
 *  com.applovin.impl.adview.j
 *  com.applovin.impl.adview.j$a
 */
package com.applovin.impl.adview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import com.applovin.impl.adview.j;

public final class t
extends j {
    private static final Paint c = new Paint(1);
    private static final Paint d = new Paint(1);
    private final float[] e = new float[]{30.0f, 30.0f, 50.0f, 50.0f, 30.0f, 70.0f, 55.0f, 30.0f, 75.0f, 50.0f, 55.0f, 70.0f};
    private Path f;

    public t(Context context) {
        super(context);
        c.setARGB(80, 0, 0, 0);
        Paint paint = d;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
    }

    private void a() {
        Path path;
        float[] arrf;
        for (int i2 = 0; i2 < (arrf = this.e).length; ++i2) {
            arrf[i2] = 0.3f * arrf[i2] * this.a;
        }
        this.f = path = new Path();
        float[] arrf2 = this.e;
        path.moveTo(arrf2[0], arrf2[1]);
        Path path2 = this.f;
        float[] arrf3 = this.e;
        path2.lineTo(arrf3[2], arrf3[3]);
        Path path3 = this.f;
        float[] arrf4 = this.e;
        path3.lineTo(arrf4[4], arrf4[5]);
        Path path4 = this.f;
        float[] arrf5 = this.e;
        path4.moveTo(arrf5[6], arrf5[7]);
        Path path5 = this.f;
        float[] arrf6 = this.e;
        path5.lineTo(arrf6[8], arrf6[9]);
        Path path6 = this.f;
        float[] arrf7 = this.e;
        path6.lineTo(arrf7[10], arrf7[11]);
    }

    public void a(int n2) {
        this.setViewScale((float)n2 / 30.0f);
        this.a();
    }

    protected float getCenter() {
        return this.getSize() / 2.0f;
    }

    protected float getStrokeWidth() {
        return 2.0f * this.a;
    }

    public j.a getStyle() {
        return j.a.d;
    }

    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f2 = this.getCenter();
        canvas.drawCircle(f2, f2, f2, c);
        Paint paint = d;
        paint.setStrokeWidth(this.getStrokeWidth());
        canvas.drawPath(this.f, paint);
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }
}


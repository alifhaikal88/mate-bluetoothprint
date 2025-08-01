/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.Canvas
 *  android.graphics.Paint
 *  android.graphics.Path
 *  android.graphics.Path$Direction
 *  android.graphics.PorterDuff
 *  android.graphics.PorterDuff$Mode
 *  android.graphics.PorterDuffXfermode
 *  android.graphics.Xfermode
 *  android.graphics.drawable.GradientDrawable
 *  android.graphics.drawable.GradientDrawable$Orientation
 */
package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Xfermode;
import android.graphics.drawable.GradientDrawable;

public class b
extends GradientDrawable {
    protected Path a = new Path();
    private final Paint b;

    public b() {
        Paint paint;
        this.b = paint = new Paint(1);
        paint.setColor(-1);
    }

    public b(GradientDrawable.Orientation orientation, int[] arrn) {
        Paint paint;
        super(orientation, arrn);
        this.b = paint = new Paint(1);
        paint.setColor(-1);
    }

    public void a(int n2, int n3, int n4, int n5) {
        this.a.addRect((float)n2, (float)n3, (float)n4, (float)n5, Path.Direction.CW);
        this.invalidateSelf();
    }

    protected void a(Canvas canvas) {
        super.draw(canvas);
    }

    public void draw(Canvas canvas) {
        Path path = this.a;
        if (path != null && !path.isEmpty()) {
            int n2 = canvas.saveLayer(0.0f, 0.0f, (float)canvas.getWidth(), (float)canvas.getHeight(), this.b, 31);
            this.a(canvas);
            this.b.setXfermode((Xfermode)new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            canvas.drawPath(this.a, this.b);
            this.b.setXfermode(null);
            canvas.restoreToCount(n2);
            return;
        }
        this.a(canvas);
    }
}


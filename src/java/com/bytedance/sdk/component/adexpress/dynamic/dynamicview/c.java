/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.Canvas
 *  android.graphics.ColorFilter
 *  android.graphics.Paint
 *  android.graphics.PorterDuff
 *  android.graphics.PorterDuff$Mode
 *  android.graphics.PorterDuffXfermode
 *  android.graphics.RectF
 *  android.graphics.Xfermode
 *  android.graphics.drawable.Drawable
 */
package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.graphics.drawable.Drawable;

public class c
extends Drawable {
    private Paint a;
    private int b;
    private int c;
    private RectF d;

    public c(int n2, int n3) {
        Paint paint;
        this.c = n2;
        this.b = n3;
        this.a = paint = new Paint();
        paint.setColor(0);
        this.a.setAntiAlias(true);
        this.a.setShadowLayer((float)n3, 0.0f, 0.0f, -16777216);
        this.a.setXfermode((Xfermode)new PorterDuffXfermode(PorterDuff.Mode.DST_ATOP));
    }

    public void draw(Canvas canvas) {
        RectF rectF = this.d;
        int n2 = this.c;
        canvas.drawRoundRect(rectF, (float)n2, (float)n2, this.a);
    }

    public int getOpacity() {
        return -3;
    }

    public void setAlpha(int n2) {
        this.a.setAlpha(n2);
    }

    public void setBounds(int n2, int n3, int n4, int n5) {
        super.setBounds(n2, n3, n4, n5);
        int n6 = this.b;
        this.d = new RectF((float)(n2 + n6), (float)(n3 + n6), (float)(n4 - n6), (float)(n5 - n6));
    }

    public void setColorFilter(ColorFilter colorFilter) {
        this.a.setColorFilter(colorFilter);
    }
}


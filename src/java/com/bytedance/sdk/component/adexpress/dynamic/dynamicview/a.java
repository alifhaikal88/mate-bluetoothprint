/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.Bitmap
 *  android.graphics.Canvas
 *  android.graphics.Paint
 *  android.graphics.Path
 *  android.graphics.Rect
 *  java.lang.Math
 */
package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.b;

public class a
extends b {
    private final Rect b = new Rect();
    private final Bitmap c;
    private final Paint d = new Paint(1);

    public a(Bitmap bitmap, b b2) {
        this.c = bitmap;
        if (b2 != null) {
            this.a = b2.a;
        }
    }

    @Override
    protected void a(Canvas canvas) {
        canvas.drawBitmap(this.c, this.b, this.getBounds(), this.d);
    }

    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        int n2 = rect.height();
        int n3 = rect.width();
        int n4 = this.c.getWidth();
        int n5 = this.c.getHeight();
        this.b.set(0, 0, n4, n5);
        if (n5 >= n2 && n4 >= n3) {
            if (n4 > n3) {
                this.b.left = (n4 - n3) / 2;
                Rect rect2 = this.b;
                rect2.right = n3 + rect2.left;
            }
            if (n5 > n2) {
                this.b.top = (n5 - n2) / 2;
                Rect rect3 = this.b;
                rect3.bottom = n2 + rect3.top;
                return;
            }
        } else {
            float f2 = n2;
            float f3 = f2 * 1.0f;
            float f4 = n5;
            float f5 = f3 / f4;
            float f6 = n3;
            float f7 = 1.0f * f6;
            float f8 = n4;
            if (Math.max((float)f5, (float)(f7 / f8)) > f5) {
                int n6 = (int)(f8 * (f3 / f6));
                this.b.top = (n5 - n6) / 2;
                Rect rect4 = this.b;
                rect4.bottom = n6 + rect4.top;
                return;
            }
            int n7 = (int)(f4 * (f7 / f2));
            this.b.left = (n4 - n7) / 2;
            Rect rect5 = this.b;
            rect5.right = n7 + rect5.left;
        }
    }
}


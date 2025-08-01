/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Bitmap
 *  android.graphics.Bitmap$Config
 *  android.graphics.BitmapShader
 *  android.graphics.Canvas
 *  android.graphics.Matrix
 *  android.graphics.Paint
 *  android.graphics.RectF
 *  android.graphics.Shader
 *  android.graphics.Shader$TileMode
 *  android.graphics.drawable.BitmapDrawable
 *  android.graphics.drawable.Drawable
 *  android.util.AttributeSet
 *  java.lang.Math
 */
package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;

public class TTRoundRectImageView
extends PAGImageView {
    private final Paint a;
    private int b = 25;
    private int c = 25;
    private final Matrix d;
    private final RectF e = new RectF();
    private BitmapShader f;

    public TTRoundRectImageView(Context context) {
        this(context, null);
    }

    public TTRoundRectImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TTRoundRectImageView(Context context, AttributeSet attributeSet, int n2) {
        Paint paint;
        super(context, attributeSet, n2);
        this.a = paint = new Paint();
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        this.d = new Matrix();
    }

    private Bitmap a(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable)drawable).getBitmap();
        }
        int n2 = drawable.getIntrinsicWidth() <= 0 ? this.getWidth() : drawable.getIntrinsicWidth();
        int n3 = drawable.getIntrinsicHeight() <= 0 ? this.getHeight() : drawable.getIntrinsicHeight();
        Bitmap bitmap = Bitmap.createBitmap((int)n2, (int)n3, (Bitmap.Config)Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        drawable.setBounds(0, 0, n2, n3);
        drawable.draw(canvas);
        return bitmap;
    }

    protected void onDraw(Canvas canvas) {
        Bitmap bitmap;
        BitmapShader bitmapShader;
        Drawable drawable = this.getDrawable();
        if (drawable == null) {
            super.onDraw(canvas);
            return;
        }
        if (this.f == null && (bitmap = this.a(drawable)) != null) {
            this.f = new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.REPEAT);
            int n2 = bitmap.getWidth();
            int n3 = this.getWidth();
            float f2 = 1.0f;
            if (n2 != n3 || bitmap.getHeight() != this.getHeight()) {
                f2 = Math.max((float)(f2 * (float)this.getWidth() / (float)bitmap.getWidth()), (float)(f2 * (float)this.getHeight() / (float)bitmap.getHeight()));
            }
            this.d.setScale(f2, f2);
            this.f.setLocalMatrix(this.d);
        }
        if ((bitmapShader = this.f) != null) {
            this.a.setShader((Shader)bitmapShader);
            canvas.drawRoundRect(this.e, (float)this.b, (float)this.c, this.a);
            return;
        }
        super.onDraw(canvas);
    }

    @Override
    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    protected void onSizeChanged(int n2, int n3, int n4, int n5) {
        super.onSizeChanged(n2, n3, n4, n5);
        this.e.set(0.0f, 0.0f, (float)n2, (float)n3);
    }

    public void setXRound(int n2) {
        this.b = n2;
        this.postInvalidate();
    }

    public void setYRound(int n2) {
        this.c = n2;
        this.postInvalidate();
    }

    public void unscheduleDrawable(Drawable drawable) {
        super.unscheduleDrawable(drawable);
        this.f = null;
    }
}


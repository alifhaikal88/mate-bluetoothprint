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
 *  android.widget.ImageView
 *  java.lang.Math
 */
package com.bytedance.sdk.component.adexpress.widget;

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
import android.widget.ImageView;

public class TTRoundRectImageView
extends ImageView {
    private Paint a;
    private int b = 25;
    private int c = 25;
    private Matrix d;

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
        this.a.setFilterBitmap(true);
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
        Drawable drawable = this.getDrawable();
        if (drawable != null) {
            Bitmap bitmap = this.a(drawable);
            if (bitmap != null) {
                BitmapShader bitmapShader = new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.REPEAT);
                int n2 = bitmap.getWidth();
                int n3 = this.getWidth();
                float f2 = 1.0f;
                if (n2 != n3 || bitmap.getHeight() != this.getHeight()) {
                    f2 = Math.max((float)(f2 * (float)this.getWidth() / (float)bitmap.getWidth()), (float)(f2 * (float)this.getHeight() / (float)bitmap.getHeight()));
                }
                this.d.setScale(f2, f2);
                bitmapShader.setLocalMatrix(this.d);
                this.a.setShader((Shader)bitmapShader);
                canvas.drawRoundRect(new RectF(0.0f, 0.0f, (float)this.getWidth(), (float)this.getHeight()), (float)this.b, (float)this.c, this.a);
                return;
            }
            super.onDraw(canvas);
            return;
        }
        super.onDraw(canvas);
    }

    public void setXRound(int n2) {
        this.b = n2;
        this.postInvalidate();
    }

    public void setYRound(int n2) {
        this.c = n2;
        this.postInvalidate();
    }
}


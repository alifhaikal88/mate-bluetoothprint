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
 *  android.graphics.Rect
 *  android.graphics.RectF
 *  android.graphics.Shader
 *  android.graphics.Shader$TileMode
 *  android.graphics.drawable.BitmapDrawable
 *  android.graphics.drawable.Drawable
 *  android.util.AttributeSet
 *  android.view.MotionEvent
 *  android.view.View
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  java.lang.Exception
 *  java.lang.String
 */
package com.mbridge.msdk.dycreator.baseview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.mbridge.msdk.dycreator.baseview.MBImageView;
import com.mbridge.msdk.foundation.tools.aa;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

public class MBRoundRectImageViewC
extends MBImageView {
    private Paint a = new Paint();

    public MBRoundRectImageViewC(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private Bitmap a(Bitmap bitmap) {
        if (bitmap != null) {
            if (bitmap.isRecycled()) {
                return bitmap;
            }
            try {
                int n2 = this.getWidth();
                int n3 = this.getHeight();
                float f2 = (float)n2 / (float)bitmap.getWidth();
                float f3 = (float)n3 / (float)bitmap.getHeight();
                Matrix matrix = new Matrix();
                matrix.postScale(f2, f3);
                Bitmap bitmap2 = Bitmap.createBitmap((Bitmap)bitmap, (int)0, (int)0, (int)bitmap.getWidth(), (int)bitmap.getHeight(), (Matrix)matrix, (boolean)true);
                return bitmap2;
            }
            catch (Exception exception) {
                aa.d("MBRoundRectImageViewC", exception.getMessage());
            }
        }
        return bitmap;
    }

    private Bitmap a(Bitmap bitmap, int n2) {
        if (bitmap != null) {
            if (bitmap.isRecycled()) {
                return bitmap;
            }
            BitmapShader bitmapShader = new BitmapShader(bitmap, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
            Bitmap bitmap2 = Bitmap.createBitmap((int)bitmap.getWidth(), (int)bitmap.getHeight(), (Bitmap.Config)Bitmap.Config.ARGB_4444);
            Canvas canvas = new Canvas(bitmap2);
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setShader((Shader)bitmapShader);
            RectF rectF = new RectF(0.0f, 0.0f, (float)bitmap.getWidth(), (float)bitmap.getHeight());
            float f2 = n2;
            try {
                canvas.drawRoundRect(rectF, f2, f2, paint);
                return bitmap2;
            }
            catch (Exception exception) {
                aa.d("MBRoundRectImageViewC", exception.getMessage());
            }
        }
        return bitmap;
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.viewOnTouch((String)"com.mintegral.msdk", (View)this, (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    protected void onDraw(Canvas canvas) {
        try {
            Drawable drawable2 = this.getDrawable();
            if (drawable2 == null) {
                super.onDraw(canvas);
                return;
            }
            Bitmap bitmap = this.a(((BitmapDrawable)drawable2).getBitmap());
            if (bitmap != null && !bitmap.isRecycled()) {
                Bitmap bitmap2 = this.a(bitmap, 30);
                if (bitmap2 != null && !bitmap2.isRecycled()) {
                    Rect rect = new Rect(0, 0, bitmap2.getWidth(), bitmap2.getHeight());
                    this.a.reset();
                    canvas.drawBitmap(bitmap2, rect, rect, this.a);
                    return;
                }
                super.onDraw(canvas);
                return;
            }
            super.onDraw(canvas);
            return;
        }
        catch (Exception exception) {
            aa.d("MBRoundRectImageViewC", exception.getMessage());
            return;
        }
    }

    @Override
    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }
}


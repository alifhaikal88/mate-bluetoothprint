/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Canvas
 *  android.graphics.Color
 *  android.graphics.Paint
 *  android.graphics.Paint$Style
 *  android.graphics.RectF
 *  android.text.TextPaint
 *  android.util.AttributeSet
 *  java.lang.CharSequence
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.util.AttributeSet;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;

public class ShadowTextView
extends PAGTextView {
    private Paint a;
    private RectF b;
    private int c = 0;

    public ShadowTextView(Context context) {
        this(context, null);
    }

    public ShadowTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ShadowTextView(Context context, AttributeSet attributeSet, int n2) {
        super(context, attributeSet, n2);
        this.a();
    }

    private void a() {
        Paint paint;
        this.setTextColor(-1);
        this.a = paint = new Paint();
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.a.setColor(Color.parseColor((String)"#99333333"));
        this.a.setAntiAlias(true);
        this.a.setStrokeWidth(0.0f);
        this.b = new RectF();
    }

    protected void onDraw(Canvas canvas) {
        RectF rectF = this.b;
        canvas.drawRoundRect(rectF, rectF.bottom / 2.0f, this.b.bottom / 2.0f, this.a);
        float f2 = this.getPaint().measureText(this.getText().toString());
        canvas.translate(this.b.right / 2.0f - f2 / 2.0f, 0.0f);
        super.onDraw(canvas);
    }

    @Override
    protected void onMeasure(int n2, int n3) {
        super.onMeasure(n2, n3);
        int n4 = this.getMeasuredWidth();
        int n5 = this.getMeasuredHeight();
        if (n4 > 0 && n5 > 0) {
            int n6;
            this.c = n6 = (int)this.getPaint().measureText("00");
            if (n4 < n6) {
                n4 = n6;
            }
            int n7 = n4 + 2 * (n5 / 2);
            this.setMeasuredDimension(n7, n5);
            this.b.set(0.0f, 0.0f, (float)n7, (float)n5);
            return;
        }
        this.b.set(0.0f, 0.0f, 0.0f, 0.0f);
    }
}


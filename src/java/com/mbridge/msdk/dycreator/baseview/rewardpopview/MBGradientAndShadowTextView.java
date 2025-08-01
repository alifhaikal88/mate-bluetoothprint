/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Canvas
 *  android.graphics.LinearGradient
 *  android.graphics.Shader
 *  android.graphics.Shader$TileMode
 *  android.graphics.Typeface
 *  android.text.TextPaint
 *  android.util.AttributeSet
 *  android.view.MotionEvent
 *  android.view.View
 *  android.widget.TextView
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.dycreator.baseview.rewardpopview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

public class MBGradientAndShadowTextView
extends TextView {
    private int a = -1043;
    private int b = -17041;
    private int c = -1280767;
    private int d = 40;
    private LinearGradient e;
    public float mShadowDx = 1.5f;
    public float mShadowDy = 1.8f;
    public float mShadowRadius = 3.0f;

    public MBGradientAndShadowTextView(Context context) {
        super(context);
        this.a();
    }

    public MBGradientAndShadowTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public MBGradientAndShadowTextView(Context context, AttributeSet attributeSet, int n2) {
        super(context, attributeSet, n2);
    }

    public MBGradientAndShadowTextView(Context context, AttributeSet attributeSet, int n2, int n3) {
        super(context, attributeSet, n2, n3);
    }

    public MBGradientAndShadowTextView(Context context, GradientAndShadowParameters gradientAndShadowParameters) {
        super(context);
        if (gradientAndShadowParameters != null) {
            this.a = gradientAndShadowParameters.gradientStartColor;
            this.b = gradientAndShadowParameters.gradientEndColor;
            this.c = gradientAndShadowParameters.shadowColor;
            this.d = gradientAndShadowParameters.textSize;
            this.mShadowRadius = gradientAndShadowParameters.shadowRadius;
            this.mShadowDx = gradientAndShadowParameters.shadowDx;
            this.mShadowDy = gradientAndShadowParameters.shadowDy;
        }
        this.a();
    }

    private void a() {
        LinearGradient linearGradient;
        this.setTextSize((float)this.d);
        this.setTypeface(Typeface.defaultFromStyle((int)3));
        this.e = linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, this.getTextSize(), this.a, this.b, Shader.TileMode.CLAMP);
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.viewOnTouch((String)"com.mintegral.msdk", (View)this, (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    protected void onDraw(Canvas canvas) {
        this.getPaint().setShader(null);
        this.getPaint().setShadowLayer(3.0f, 1.5f, 1.8f, this.c);
        super.onDraw(canvas);
        this.getPaint().clearShadowLayer();
        this.getPaint().setShader((Shader)this.e);
        super.onDraw(canvas);
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    public static class GradientAndShadowParameters {
        public int gradientEndColor;
        public int gradientStartColor;
        public int shadowColor;
        public float shadowDx = 1.5f;
        public float shadowDy = 1.8f;
        public float shadowRadius = 3.0f;
        public int textSize = 40;
    }

}


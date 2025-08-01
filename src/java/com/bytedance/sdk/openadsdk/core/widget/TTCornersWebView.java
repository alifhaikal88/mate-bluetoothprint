/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.Canvas
 *  android.graphics.Path
 *  android.graphics.Path$Direction
 *  android.graphics.RectF
 *  android.view.MotionEvent
 *  android.webkit.WebView
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.core.widget;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.webkit.WebView;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

public class TTCornersWebView
extends WebView {
    private int a;
    private int b;
    private int c;
    private int d;
    private final float[] e;

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.webViewOnTouch((String)"com.bytedance.sdk.openadsdk", (WebView)this, (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    public void onDraw(Canvas canvas) {
        this.c = this.getScrollX();
        this.d = this.getScrollY();
        Path path = new Path();
        int n2 = this.d;
        path.addRoundRect(new RectF(0.0f, (float)n2, (float)(this.c + this.a), (float)(n2 + this.b)), this.e, Path.Direction.CW);
        canvas.clipPath(path);
        super.onDraw(canvas);
    }

    protected void onMeasure(int n2, int n3) {
        super.onMeasure(n2, n3);
        this.a = this.getMeasuredWidth();
        this.b = this.getMeasuredHeight();
    }
}


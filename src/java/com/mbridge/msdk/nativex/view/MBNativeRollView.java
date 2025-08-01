/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.util.AttributeSet
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.LinearLayout
 *  android.widget.LinearLayout$LayoutParams
 *  com.mbridge.msdk.nativex.view.RollingBCView
 *  com.mbridge.msdk.out.Frame
 *  com.mbridge.msdk.out.NativeListener
 *  com.mbridge.msdk.out.NativeListener$FilpListener
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  java.lang.Double
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 */
package com.mbridge.msdk.nativex.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.nativex.view.RollingBCView;
import com.mbridge.msdk.out.Frame;
import com.mbridge.msdk.out.NativeListener;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import java.util.List;

public class MBNativeRollView
extends LinearLayout {
    private RollingBCView a;
    private Context b;
    private NativeListener.FilpListener c;

    public MBNativeRollView(Context context) {
        this(context, null);
    }

    public MBNativeRollView(Context context, AttributeSet attributeSet) {
        RollingBCView rollingBCView;
        super(context, attributeSet);
        this.b = context;
        this.a = rollingBCView = new RollingBCView(context);
        this.addView((View)rollingBCView);
        double d2 = af.g(context);
        Double.isNaN((double)d2);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int)(d2 * 0.9), -2);
        this.a.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
        this.setClipChildren(false);
    }

    public MBNativeRollView(Context context, AttributeSet attributeSet, int n2) {
        super(context, attributeSet, n2);
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.viewOnTouch((String)"com.mintegral.msdk", (View)this, (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.a.dispatchTouchEvent(motionEvent);
    }

    public void setData(List<Frame> list, Context context, String string, a a2) {
        this.a.setData(list, context, string, a2);
    }

    public void setFilpListening(NativeListener.FilpListener filpListener) {
        if (filpListener != null) {
            this.c = filpListener;
            this.a.setFilpListening(filpListener);
        }
    }

    public void setFrameWidth(int n2) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(n2, -2);
        this.a.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
    }

    public static interface a {
        public View a(Frame var1, int var2);
    }

}


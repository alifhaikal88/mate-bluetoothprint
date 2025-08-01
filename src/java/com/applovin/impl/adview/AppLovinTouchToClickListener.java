/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.res.Resources
 *  android.graphics.Point
 *  android.graphics.PointF
 *  android.os.SystemClock
 *  android.util.DisplayMetrics
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.View$OnTouchListener
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.o
 *  com.applovin.sdk.AppLovinSdkUtils
 *  java.lang.Enum
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.impl.adview;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.PointF;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.h;
import com.applovin.sdk.AppLovinSdkUtils;

public class AppLovinTouchToClickListener
implements View.OnTouchListener {
    private final long a;
    private final int b;
    private final int c;
    private final ClickRecognitionState d;
    private long e;
    private PointF f;
    private boolean g;
    private final Context h;
    private final OnClickListener i;

    public AppLovinTouchToClickListener(o o2, b<Integer> b2, Context context, OnClickListener onClickListener) {
        this.a = (Long)o2.a(b.aZ);
        this.b = (Integer)o2.a(b.ba);
        this.c = AppLovinSdkUtils.dpToPx((Context)context, (int)((Integer)o2.a(b.bd)));
        int n2 = (Integer)o2.a(b2);
        this.d = ClickRecognitionState.values()[n2];
        this.h = context;
        this.i = onClickListener;
    }

    private float a(float f2) {
        return f2 / this.h.getResources().getDisplayMetrics().density;
    }

    private float a(PointF pointF, PointF pointF2) {
        float f2 = pointF.x - pointF2.x;
        float f3 = pointF.y - pointF2.y;
        return this.a((float)Math.sqrt((double)(f2 * f2 + f3 * f3)));
    }

    private void a(View view, MotionEvent motionEvent) {
        PointF pointF = new PointF(motionEvent.getRawX(), motionEvent.getRawY());
        this.i.onClick(view, pointF);
        this.g = true;
    }

    private boolean a(MotionEvent motionEvent) {
        if (this.c <= 0) {
            return true;
        }
        Point point = h.a(this.h);
        float f2 = motionEvent.getRawX();
        float f3 = motionEvent.getRawY();
        int n2 = this.c;
        return !(f2 < (float)n2 || f3 < (float)n2 || f2 > (float)(point.x - this.c) || f3 > (float)(point.y - this.c));
        {
        }
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        int n2 = motionEvent.getActionMasked();
        if (n2 != 0) {
            if (n2 != 1) {
                if (n2 != 6) {
                    return true;
                }
                if (!this.g && this.d == ClickRecognitionState.ACTION_POINTER_UP) {
                    this.a(view, motionEvent);
                    return true;
                }
            } else {
                if (!this.g && this.d == ClickRecognitionState.ACTION_UP) {
                    this.a(view, motionEvent);
                    return true;
                }
                if (this.d == ClickRecognitionState.DISABLED) {
                    int n3;
                    long l2;
                    long l3 = SystemClock.elapsedRealtime() - this.e;
                    float f2 = this.a(this.f, new PointF(motionEvent.getX(), motionEvent.getY()));
                    if (!(this.g || (l2 = this.a) >= 0L && l3 >= l2 || (n3 = this.b) >= 0 && !(f2 < (float)n3))) {
                        this.a(view, motionEvent);
                        return true;
                    }
                }
            }
        } else if (this.d == ClickRecognitionState.ACTION_DOWN) {
            if (this.a(motionEvent)) {
                this.a(view, motionEvent);
                return true;
            }
        } else {
            this.e = SystemClock.elapsedRealtime();
            this.f = new PointF(motionEvent.getX(), motionEvent.getY());
            this.g = false;
        }
        return true;
    }

    public static final class ClickRecognitionState
    extends Enum<ClickRecognitionState> {
        public static final /* enum */ ClickRecognitionState ACTION_DOWN;
        public static final /* enum */ ClickRecognitionState ACTION_POINTER_UP;
        public static final /* enum */ ClickRecognitionState ACTION_UP;
        public static final /* enum */ ClickRecognitionState DISABLED;
        private static final /* synthetic */ ClickRecognitionState[] a;

        static {
            ClickRecognitionState clickRecognitionState;
            ClickRecognitionState clickRecognitionState2;
            ClickRecognitionState clickRecognitionState3;
            ClickRecognitionState clickRecognitionState4;
            DISABLED = clickRecognitionState4 = new ClickRecognitionState();
            ACTION_DOWN = clickRecognitionState = new ClickRecognitionState();
            ACTION_POINTER_UP = clickRecognitionState2 = new ClickRecognitionState();
            ACTION_UP = clickRecognitionState3 = new ClickRecognitionState();
            a = new ClickRecognitionState[]{clickRecognitionState4, clickRecognitionState, clickRecognitionState2, clickRecognitionState3};
        }

        public static ClickRecognitionState valueOf(String string2) {
            return (ClickRecognitionState)Enum.valueOf(ClickRecognitionState.class, (String)string2);
        }

        public static ClickRecognitionState[] values() {
            return (ClickRecognitionState[])a.clone();
        }
    }

    public static interface OnClickListener {
        public void onClick(View var1, PointF var2);
    }

}


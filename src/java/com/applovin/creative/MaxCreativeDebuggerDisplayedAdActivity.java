/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.MotionEvent
 *  com.applovin.impl.a.a.b.a.c
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  java.lang.String
 */
package com.applovin.creative;

import android.view.MotionEvent;
import com.applovin.impl.a.a.b.a.c;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

public final class MaxCreativeDebuggerDisplayedAdActivity
extends c {
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.activityOnTouch((String)"com.applovin", (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }
}


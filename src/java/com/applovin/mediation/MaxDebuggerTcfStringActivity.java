/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.MotionEvent
 *  com.applovin.impl.mediation.debugger.ui.e.b
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  java.lang.String
 */
package com.applovin.mediation;

import android.view.MotionEvent;
import com.applovin.impl.mediation.debugger.ui.e.b;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

public class MaxDebuggerTcfStringActivity
extends b {
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.activityOnTouch((String)"com.applovin", (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }
}


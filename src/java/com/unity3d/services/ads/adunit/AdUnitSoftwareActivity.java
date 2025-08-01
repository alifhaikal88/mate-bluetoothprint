/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.MotionEvent
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  java.lang.String
 */
package com.unity3d.services.ads.adunit;

import android.view.MotionEvent;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.unity3d.services.ads.adunit.AdUnitActivity;

public class AdUnitSoftwareActivity
extends AdUnitActivity {
    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.activityOnTouch((String)"com.unity3d.ads", (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }
}


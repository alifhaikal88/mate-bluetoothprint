/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.view.MotionEvent
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.activity;

import android.view.MotionEvent;
import com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

public class TTInterstitialExpressActivity
extends TTFullScreenExpressVideoActivity {
    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.activityOnTouch((String)"com.bytedance.sdk.openadsdk", (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }
}


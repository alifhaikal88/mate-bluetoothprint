/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.view.MotionEvent
 *  android.view.View
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  java.lang.String
 */
package com.mbridge.msdk.nativex.view.mbfullview;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.mbridge.msdk.nativex.view.mbfullview.BaseView;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

public class MBridgeFullView
extends BaseView {
    public MBridgeFullView(Context context) {
        super(context);
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.viewOnTouch((String)"com.mintegral.msdk", (View)this, (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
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


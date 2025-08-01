/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.view.MotionEvent
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  java.lang.Exception
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.reflect.Field
 */
package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.os.Build;
import android.view.MotionEvent;
import com.bytedance.sdk.component.utils.l;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import java.lang.reflect.Field;

public class TTBaseActivity
extends Activity {
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.activityOnTouch((String)"com.bytedance.sdk.openadsdk", (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    protected void onResume() {
        if (Build.VERSION.SDK_INT <= 28 && Build.VERSION.SDK_INT >= 24) {
            try {
                super.onResume();
                return;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                l.c("TTBaseActivity", "super.onResume() run fail", illegalArgumentException);
                try {
                    Field field = Activity.class.getDeclaredField("mCalled");
                    field.setAccessible(true);
                    field.set((Object)this, (Object)true);
                    return;
                }
                catch (Exception exception) {
                    l.c("TTBaseActivity", "onResume set mCalled fail", exception);
                    return;
                }
            }
        }
        super.onResume();
    }
}


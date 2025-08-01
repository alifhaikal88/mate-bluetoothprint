/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Intent
 *  android.os.Bundle
 *  android.view.MotionEvent
 *  com.ironsource.sdk.utils.Logger
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  com.safedk.android.utils.Logger
 *  java.lang.String
 */
package com.ironsource.sdk.controller;

import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import com.ironsource.sdk.controller.ControllerActivity;
import com.ironsource.sdk.utils.Logger;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;

public class InterstitialActivity
extends ControllerActivity {
    private static final String a = "InterstitialActivity";

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.activityOnTouch((String)"com.supersonicads", (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    protected void onCreate(Bundle bundle) {
        com.safedk.android.utils.Logger.d((String)"IronSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/InterstitialActivity;->onCreate(Landroid/os/Bundle;)V");
        this.getIntent();
        this.safedk_InterstitialActivity_onCreate_eede4a7637d0335a06af2b18064b5f8c(bundle);
    }

    @Override
    protected void onPause() {
        super.onPause();
        Logger.i((String)a, (String)"onPause");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Logger.i((String)a, (String)"onResume");
    }

    protected void safedk_InterstitialActivity_onCreate_eede4a7637d0335a06af2b18064b5f8c(Bundle bundle) {
        super.onCreate(bundle);
        Logger.i((String)a, (String)"onCreate");
    }
}


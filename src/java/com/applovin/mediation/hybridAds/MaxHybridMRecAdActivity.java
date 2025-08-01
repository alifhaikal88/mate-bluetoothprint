/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Intent
 *  android.os.Bundle
 *  android.view.MotionEvent
 *  android.view.View
 *  com.applovin.impl.sdk.o
 *  com.applovin.mediation.adapter.listeners.MaxAdapterListener
 *  com.applovin.mediation.hybridAds.b
 *  com.applovin.mediation.hybridAds.c
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  com.safedk.android.utils.Logger
 *  java.lang.String
 */
package com.applovin.mediation.hybridAds;

import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import com.applovin.impl.sdk.o;
import com.applovin.mediation.adapter.listeners.MaxAdapterListener;
import com.applovin.mediation.hybridAds.b;
import com.applovin.mediation.hybridAds.c;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.Logger;

public class MaxHybridMRecAdActivity
extends b {
    private View d;

    protected void a(c c2, View view, o o2, MaxAdapterListener maxAdapterListener) {
        super.a(c2, o2, maxAdapterListener);
        this.d = view;
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.activityOnTouch((String)"com.applovin", (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    protected void onCreate(Bundle bundle) {
        Logger.d((String)"AppLovin|SafeDK: Execution> Lcom/applovin/mediation/hybridAds/MaxHybridMRecAdActivity;->onCreate(Landroid/os/Bundle;)V");
        this.getIntent();
        this.safedk_MaxHybridMRecAdActivity_onCreate_38d6353c46d26803a666a0ff09ad0fee(bundle);
    }

    protected void safedk_MaxHybridMRecAdActivity_onCreate_38d6353c46d26803a666a0ff09ad0fee(Bundle bundle) {
        super.onCreate(bundle);
        this.a(this.d, "MaxHybridMRecAdActivity");
    }
}


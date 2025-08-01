/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Intent
 *  android.content.res.Configuration
 *  android.os.Bundle
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewParent
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  com.safedk.android.utils.Logger
 *  java.lang.String
 */
package com.adcolony.sdk;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.adcolony.sdk.AdColonyAdView;
import com.adcolony.sdk.AdColonyAdViewListener;
import com.adcolony.sdk.a;
import com.adcolony.sdk.b;
import com.adcolony.sdk.c;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.Logger;

public class AdColonyAdViewActivity
extends b {
    AdColonyAdView j;

    public AdColonyAdViewActivity() {
        AdColonyAdView adColonyAdView = !a.d() ? null : a.b().k();
        this.j = adColonyAdView;
    }

    void b() {
        ViewParent viewParent = this.a.getParent();
        if (viewParent != null) {
            ((ViewGroup)viewParent).removeView((View)this.a);
        }
        this.j.a();
        a.b().a(null);
        this.finish();
    }

    void c() {
        this.j.b();
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.activityOnTouch((String)"com.jirbo.adcolony", (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public void onBackPressed() {
        this.b();
    }

    @Override
    public void onCreate(Bundle bundle) {
        Logger.d((String)"AdColony|SafeDK: Execution> Lcom/adcolony/sdk/AdColonyAdViewActivity;->onCreate(Landroid/os/Bundle;)V");
        this.getIntent();
        this.safedk_AdColonyAdViewActivity_onCreate_4c8d9d78cc9623fc612f38017101047e(bundle);
    }

    public void safedk_AdColonyAdViewActivity_onCreate_4c8d9d78cc9623fc612f38017101047e(Bundle bundle) {
        AdColonyAdView adColonyAdView;
        if (a.d() && (adColonyAdView = this.j) != null) {
            this.b = adColonyAdView.getOrientation();
            super.onCreate(bundle);
            this.j.b();
            AdColonyAdViewListener adColonyAdViewListener = this.j.getListener();
            if (adColonyAdViewListener != null) {
                adColonyAdViewListener.onOpened(this.j);
            }
            return;
        }
        a.b().a(null);
        this.finish();
    }
}


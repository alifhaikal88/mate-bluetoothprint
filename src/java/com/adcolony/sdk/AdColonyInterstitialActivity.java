/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Intent
 *  android.content.res.Configuration
 *  android.os.Bundle
 *  android.os.Handler
 *  android.os.Looper
 *  android.view.MotionEvent
 *  com.adcolony.sdk.AdColonyInterstitial
 *  com.adcolony.sdk.AdColonyInterstitialListener
 *  com.adcolony.sdk.c0
 *  com.adcolony.sdk.d
 *  com.adcolony.sdk.e1
 *  com.adcolony.sdk.f1
 *  com.adcolony.sdk.h0
 *  com.adcolony.sdk.p0
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  com.safedk.android.utils.Logger
 *  java.lang.Object
 *  java.lang.String
 *  java.util.concurrent.ConcurrentHashMap
 */
package com.adcolony.sdk;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import com.adcolony.sdk.AdColonyInterstitial;
import com.adcolony.sdk.AdColonyInterstitialListener;
import com.adcolony.sdk.a;
import com.adcolony.sdk.b;
import com.adcolony.sdk.c;
import com.adcolony.sdk.c0;
import com.adcolony.sdk.d;
import com.adcolony.sdk.e1;
import com.adcolony.sdk.f1;
import com.adcolony.sdk.h0;
import com.adcolony.sdk.i;
import com.adcolony.sdk.p0;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.Logger;
import java.util.concurrent.ConcurrentHashMap;

public class AdColonyInterstitialActivity
extends b {
    AdColonyInterstitial j;
    private i k;

    public AdColonyInterstitialActivity() {
        AdColonyInterstitial adColonyInterstitial = !a.d() ? null : a.b().j();
        this.j = adColonyInterstitial;
    }

    @Override
    void a(h0 h02) {
        i i2;
        String string2;
        super.a(h02);
        d d2 = a.b().c();
        f1 f12 = c0.f((f1)h02.a(), (String)"v4iap");
        e1 e12 = c0.a((f1)f12, (String)"product_ids");
        AdColonyInterstitial adColonyInterstitial = this.j;
        if (adColonyInterstitial != null && adColonyInterstitial.getListener() != null && (string2 = e12.e(0)) != null) {
            this.j.getListener().onIAPEvent(this.j, string2, c0.d((f1)f12, (String)"engagement_type"));
        }
        d2.a(this.a);
        if (this.j != null) {
            d2.f().remove((Object)this.j.b());
            if (this.j.getListener() != null) {
                this.j.getListener().onClosed(this.j);
                this.j.a(null);
                this.j.setListener(null);
            }
            this.j.o();
            this.j = null;
        }
        if ((i2 = this.k) != null) {
            i2.a();
            this.k = null;
        }
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.activityOnTouch((String)"com.jirbo.adcolony", (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public void onCreate(Bundle bundle) {
        Logger.d((String)"AdColony|SafeDK: Execution> Lcom/adcolony/sdk/AdColonyInterstitialActivity;->onCreate(Landroid/os/Bundle;)V");
        this.getIntent();
        this.safedk_AdColonyInterstitialActivity_onCreate_2820af6b1973079cbfd555f3b89f169c(bundle);
    }

    public void safedk_AdColonyInterstitialActivity_onCreate_2820af6b1973079cbfd555f3b89f169c(Bundle bundle) {
        AdColonyInterstitial adColonyInterstitial = this.j;
        int n2 = adColonyInterstitial == null ? -1 : adColonyInterstitial.f();
        this.b = n2;
        super.onCreate(bundle);
        if (a.d()) {
            AdColonyInterstitial adColonyInterstitial2 = this.j;
            if (adColonyInterstitial2 == null) {
                return;
            }
            p0 p02 = adColonyInterstitial2.e();
            if (p02 != null) {
                p02.a(this.a);
            }
            this.k = new i(new Handler(Looper.getMainLooper()), this.j);
            if (this.j.getListener() != null) {
                this.j.getListener().onOpened(this.j);
            }
        }
    }
}


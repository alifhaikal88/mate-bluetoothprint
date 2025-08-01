/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.content.Intent
 *  android.os.Bundle
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.Window
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.b
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  com.safedk.android.utils.Logger
 *  java.lang.Boolean
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  org.json.JSONObject
 */
package com.applovin.mediation.hybridAds;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.x;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.adapter.listeners.MaxAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener;
import com.applovin.mediation.hybridAds.a;
import com.applovin.mediation.hybridAds.c;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.Logger;
import org.json.JSONObject;

public class b
extends Activity
implements a.a {
    protected o a;
    protected a b;
    protected c c = new c(null);
    private MaxAdapterListener d;

    private void a(String string2) {
        block4 : {
            block3 : {
                MaxAdapterError maxAdapterError;
                MaxAdapterListener maxAdapterListener;
                block2 : {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Null hybrid ad view (");
                    stringBuilder.append(string2);
                    stringBuilder.append(")");
                    maxAdapterError = new MaxAdapterError(-4205, stringBuilder.toString());
                    maxAdapterListener = this.d;
                    if (!(maxAdapterListener instanceof MaxInterstitialAdapterListener)) break block2;
                    ((MaxInterstitialAdapterListener)maxAdapterListener).onInterstitialAdDisplayFailed(maxAdapterError);
                    break block3;
                }
                if (!(maxAdapterListener instanceof MaxAppOpenAdapterListener)) break block4;
                ((MaxAppOpenAdapterListener)maxAdapterListener).onAppOpenAdDisplayFailed(maxAdapterError);
            }
            this.finish();
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Failed to fire display failed callback (");
        stringBuilder.append((Object)this.d);
        stringBuilder.append("): neither interstitial nor app open ad");
        throw new IllegalStateException(stringBuilder.toString());
    }

    protected void a(View view, String string2) {
        if (view == null) {
            this.a(string2);
            return;
        }
        ((ViewGroup)this.findViewById(16908290)).addView(view);
        this.b.bringToFront();
        MaxAdapterListener maxAdapterListener = this.d;
        if (maxAdapterListener instanceof MaxInterstitialAdapterListener) {
            ((MaxInterstitialAdapterListener)maxAdapterListener).onInterstitialAdDisplayed();
            return;
        }
        if (maxAdapterListener instanceof MaxAppOpenAdapterListener) {
            ((MaxAppOpenAdapterListener)maxAdapterListener).onAppOpenAdDisplayed();
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Failed to fire display callback (");
        stringBuilder.append((Object)this.d);
        stringBuilder.append("): neither interstitial nor app open ad");
        throw new IllegalStateException(stringBuilder.toString());
    }

    @Override
    public void a(a a2) {
        if (!this.isFinishing()) {
            this.finish();
        }
    }

    protected void a(c c2, o o2, MaxAdapterListener maxAdapterListener) {
        this.a = o2;
        this.c = c2;
        this.d = maxAdapterListener;
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.activityOnTouch((String)"com.applovin", (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    protected void onCreate(Bundle bundle) {
        Logger.d((String)"AppLovin|SafeDK: Execution> Lcom/applovin/mediation/hybridAds/b;->onCreate(Landroid/os/Bundle;)V");
        this.getIntent();
        this.safedk_b_onCreate_acb510dbe6991c179c2fea5ac238c1dc(bundle);
    }

    protected void onDestroy() {
        MaxAdapterListener maxAdapterListener = this.d;
        if (maxAdapterListener != null) {
            if (maxAdapterListener instanceof MaxInterstitialAdapterListener) {
                ((MaxInterstitialAdapterListener)maxAdapterListener).onInterstitialAdHidden();
            } else if (maxAdapterListener instanceof MaxAppOpenAdapterListener) {
                ((MaxAppOpenAdapterListener)maxAdapterListener).onAppOpenAdHidden();
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Failed to fire hidden callback (");
                stringBuilder.append((Object)this.d);
                stringBuilder.append("): neither interstitial nor app open ad");
                throw new IllegalStateException(stringBuilder.toString());
            }
        }
        super.onDestroy();
    }

    protected void safedk_b_onCreate_acb510dbe6991c179c2fea5ac238c1dc(Bundle bundle) {
        a a2;
        super.onCreate(bundle);
        boolean bl = true;
        this.requestWindowFeature((int)bl);
        this.getWindow().setFlags(1024, 1024);
        this.getWindow().addFlags(16777216);
        this.getWindow().addFlags(128);
        ViewGroup viewGroup = (ViewGroup)this.findViewById(16908290);
        viewGroup.setBackgroundColor(this.c.a());
        o o2 = this.a;
        if (o2 != null) {
            bl = (Boolean)o2.a(com.applovin.impl.sdk.c.b.db);
        }
        com.applovin.impl.sdk.utils.b.a((boolean)bl, (Activity)this);
        this.b = a2 = new a(this.c, (Context)this);
        a2.setListener(this);
        this.b.setVisibility(4);
        viewGroup.addView((View)this.b);
        x.a((View)this.b, this.c.f());
    }
}


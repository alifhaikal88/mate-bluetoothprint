/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.content.Intent
 *  android.os.Bundle
 *  android.view.View
 *  com.applovin.impl.sdk.o
 *  com.safedk.android.analytics.brandsafety.BrandSafetyUtils
 *  com.safedk.android.utils.Logger
 *  java.lang.Class
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.applovin.mediation.hybridAds;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.y;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.adapter.listeners.MaxAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener;
import com.applovin.mediation.hybridAds.MaxHybridMRecAdActivity;
import com.applovin.mediation.hybridAds.MaxHybridNativeAdActivity;
import com.applovin.mediation.hybridAds.c;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import java.util.concurrent.atomic.AtomicBoolean;

public class d {
    private final o a;

    public d(o o2) {
        this.a = o2;
    }

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity activity, Intent intent) {
        Logger.d((String)"SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (intent == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick((Intent)intent, (String)"com.applovin");
        activity.startActivity(intent);
    }

    public void a(com.applovin.impl.mediation.a.c c2, Activity activity, MaxAdapterListener maxAdapterListener) {
        w.j();
        if (activity == null) {
            activity = this.a.E().a();
        }
        if (c2.getNativeAd() != null) {
            this.a.F();
            if (y.a()) {
                this.a.F().b("MaxHybridAdService", "Showing fullscreen native ad...");
            }
            b b2 = new b(c2, this.a, maxAdapterListener);
            this.a.E().a(b2);
            d.safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, new Intent((Context)activity, MaxHybridNativeAdActivity.class));
            return;
        }
        if (c2.w() != null) {
            this.a.F();
            if (y.a()) {
                this.a.F().b("MaxHybridAdService", "Showing fullscreen MREC ad...");
            }
            a a2 = new a(c2, this.a, maxAdapterListener);
            this.a.E().a(a2);
            d.safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, new Intent((Context)activity, MaxHybridMRecAdActivity.class));
            return;
        }
        if (maxAdapterListener instanceof MaxInterstitialAdapterListener) {
            ((MaxInterstitialAdapterListener)maxAdapterListener).onInterstitialAdDisplayFailed(MaxAdapterError.AD_DISPLAY_FAILED);
            return;
        }
        if (maxAdapterListener instanceof MaxAppOpenAdapterListener) {
            ((MaxAppOpenAdapterListener)maxAdapterListener).onAppOpenAdDisplayFailed(MaxAdapterError.AD_DISPLAY_FAILED);
            return;
        }
        throw new IllegalStateException("Failed to display hybrid ad: neither native nor adview ad");
    }

    private static class a
    extends com.applovin.impl.sdk.utils.a {
        private final com.applovin.impl.mediation.a.c a;
        private final o b;
        private final MaxAdapterListener c;

        public a(com.applovin.impl.mediation.a.c c2, o o2, MaxAdapterListener maxAdapterListener) {
            this.a = c2;
            this.b = o2;
            this.c = maxAdapterListener;
        }

        @Override
        public void onActivityCreated(Activity activity, Bundle bundle) {
            if (activity instanceof MaxHybridMRecAdActivity) {
                ((MaxHybridMRecAdActivity)activity).a(this.a.v(), this.a.w(), this.b, this.c);
            }
        }

        @Override
        public void onActivityDestroyed(Activity activity) {
            if (activity instanceof MaxHybridMRecAdActivity && !activity.isChangingConfigurations() && this.a.F().get()) {
                this.b.E().b(this);
            }
        }
    }

    private static class b
    extends com.applovin.impl.sdk.utils.a {
        private final com.applovin.impl.mediation.a.c a;
        private final o b;
        private final MaxAdapterListener c;

        public b(com.applovin.impl.mediation.a.c c2, o o2, MaxAdapterListener maxAdapterListener) {
            this.a = c2;
            this.b = o2;
            this.c = maxAdapterListener;
        }

        @Override
        public void onActivityCreated(Activity activity, Bundle bundle) {
            if (activity instanceof MaxHybridNativeAdActivity) {
                ((MaxHybridNativeAdActivity)activity).a(this.a.v(), this.a.getNativeAd(), this.b, this.c);
            }
        }

        @Override
        public void onActivityDestroyed(Activity activity) {
            if (activity instanceof MaxHybridNativeAdActivity && !activity.isChangingConfigurations() && this.a.F().get()) {
                this.b.E().b(this);
            }
        }
    }

}


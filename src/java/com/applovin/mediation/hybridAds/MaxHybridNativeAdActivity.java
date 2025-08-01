/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.Intent
 *  android.os.Bundle
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.ViewGroup
 *  com.applovin.impl.sdk.e.d
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.e.r$b
 *  com.applovin.impl.sdk.o
 *  com.applovin.mediation.adapter.listeners.MaxAdapterListener
 *  com.applovin.mediation.hybridAds.b
 *  com.applovin.mediation.hybridAds.c
 *  com.applovin.mediation.nativeAds.MaxNativeAdView
 *  com.applovin.mediation.nativeAds.MaxNativeAdViewBinder
 *  com.applovin.mediation.nativeAds.MaxNativeAdViewBinder$Builder
 *  com.applovin.sdk.R
 *  com.applovin.sdk.R$id
 *  com.applovin.sdk.R$layout
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  com.safedk.android.utils.Logger
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.util.List
 */
package com.applovin.mediation.hybridAds;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.applovin.impl.sdk.e.ac;
import com.applovin.impl.sdk.e.d;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.o;
import com.applovin.mediation.adapter.listeners.MaxAdapterListener;
import com.applovin.mediation.hybridAds.b;
import com.applovin.mediation.hybridAds.c;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.mediation.nativeAds.MaxNativeAdViewBinder;
import com.applovin.sdk.R;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.Logger;
import java.util.List;

public class MaxHybridNativeAdActivity
extends b {
    private MaxNativeAdView d;

    protected void a(c c2, final MaxNativeAd maxNativeAd, o o2, MaxAdapterListener maxAdapterListener) {
        MaxNativeAdView maxNativeAdView;
        super.a(c2, o2, maxAdapterListener);
        this.d = maxNativeAdView = new MaxNativeAdView(maxNativeAd, new MaxNativeAdViewBinder.Builder(R.layout.max_hybrid_native_ad_view).setTitleTextViewId(R.id.applovin_native_title_text_view).setBodyTextViewId(R.id.applovin_native_body_text_view).setAdvertiserTextViewId(R.id.applovin_native_advertiser_text_view).setIconImageViewId(R.id.applovin_native_icon_image_view).setMediaContentViewGroupId(R.id.applovin_native_media_content_view).setOptionsContentViewGroupId(R.id.applovin_native_options_view).setCallToActionButtonId(R.id.applovin_native_cta_button).build(), (Context)this);
        maxNativeAdView.renderCustomNativeAdView(maxNativeAd);
        Runnable runnable = new Runnable(){

            public void run() {
                if (!maxNativeAd.prepareForInteraction((List<View>)MaxHybridNativeAdActivity.this.d.getClickableViews(), (ViewGroup)MaxHybridNativeAdActivity.this.d)) {
                    maxNativeAd.prepareViewForInteraction(MaxHybridNativeAdActivity.this.d);
                }
            }
        };
        if (maxNativeAd.shouldPrepareViewForInteractionOnMainThread()) {
            this.runOnUiThread(runnable);
            return;
        }
        o2.G().a((d)new ac(o2, "MaxHybridNativeAdPrepareForInteraction", runnable), r.b.k);
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.activityOnTouch((String)"com.applovin", (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    protected void onCreate(Bundle bundle) {
        Logger.d((String)"AppLovin|SafeDK: Execution> Lcom/applovin/mediation/hybridAds/MaxHybridNativeAdActivity;->onCreate(Landroid/os/Bundle;)V");
        this.getIntent();
        this.safedk_MaxHybridNativeAdActivity_onCreate_e4a97ee14ba04a12ee2a6862907781fc(bundle);
    }

    protected void safedk_MaxHybridNativeAdActivity_onCreate_e4a97ee14ba04a12ee2a6862907781fc(Bundle bundle) {
        super.onCreate(bundle);
        this.a((View)this.d, "MaxHybridNativeAdActivity");
    }

}


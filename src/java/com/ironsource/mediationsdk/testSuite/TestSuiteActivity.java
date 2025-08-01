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
 *  android.view.ViewGroup$LayoutParams
 *  android.view.ViewParent
 *  android.webkit.WebView
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  com.ironsource.mediationsdk.sdk.LevelPlayBannerListener
 *  com.ironsource.mediationsdk.sdk.LevelPlayInterstitialListener
 *  com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoListener
 *  com.ironsource.mediationsdk.testSuite.TestSuiteActivity$
 *  com.ironsource.mediationsdk.testSuite.TestSuiteActivity$$ExternalSyntheticLambda0
 *  com.ironsource.mediationsdk.testSuite.TestSuiteActivity$$ExternalSyntheticLambda1
 *  com.ironsource.mediationsdk.testSuite.c.a
 *  com.ironsource.mediationsdk.testSuite.c.b
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  com.safedk.android.utils.Logger
 *  java.lang.CharSequence
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.util.LinkedHashMap
 *  java.util.Map
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.json.JSONObject
 */
package com.ironsource.mediationsdk.testSuite;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.ironsource.mediationsdk.sdk.LevelPlayBannerListener;
import com.ironsource.mediationsdk.sdk.LevelPlayInterstitialListener;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoBaseListener;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoListener;
import com.ironsource.mediationsdk.testSuite.TestSuiteActivity$;
import com.ironsource.mediationsdk.testSuite.a.a;
import com.ironsource.mediationsdk.testSuite.c.a;
import com.ironsource.mediationsdk.testSuite.d;
import com.ironsource.mediationsdk.testSuite.e.b;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.Logger;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(d1={"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0005\u00a2\u0006\u0002\u0010\u0003J\u0006\u0010\n\u001a\u00020\u0005J\n\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0002J\b\u0010\r\u001a\u00020\u000eH\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0012H\u0016J\u0012\u0010\u0014\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0014J\b\u0010\u0017\u001a\u00020\u0012H\u0014J\b\u0010\u0018\u001a\u00020\u0012H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019"}, d2={"Lcom/ironsource/mediationsdk/testSuite/TestSuiteActivity;", "Landroid/app/Activity;", "Lcom/ironsource/mediationsdk/testSuite/listeners/ITestSuiteUILifeCycleListener;", "()V", "mContainer", "Landroid/widget/RelativeLayout;", "mNativeBridge", "Lcom/ironsource/mediationsdk/testSuite/adBridge/TestSuiteNativeBridge;", "mWebViewWrapper", "Lcom/ironsource/mediationsdk/testSuite/webView/TestSuiteWebViewWrapper;", "getContainer", "getControllerUrl", "", "getJsonData", "Lorg/json/JSONObject;", "getLayoutParams", "Landroid/widget/RelativeLayout$LayoutParams;", "onBackPressed", "", "onClosed", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onUIReady", "mediationsdk_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class TestSuiteActivity
extends Activity
implements a {
    public Map<Integer, View> _$_findViewCache = (Map)new LinkedHashMap();
    private RelativeLayout a;
    private b b;
    private com.ironsource.mediationsdk.testSuite.a.a c;

    public static /* synthetic */ void $r8$lambda$0X5JX81kUX7dlkm0MBNNInnQnYk(TestSuiteActivity testSuiteActivity) {
        TestSuiteActivity.b(testSuiteActivity);
    }

    public static /* synthetic */ void $r8$lambda$WkHbWT-5RafLxVeWEgRI3nNXwbU(TestSuiteActivity testSuiteActivity) {
        TestSuiteActivity.a(testSuiteActivity);
    }

    private static RelativeLayout.LayoutParams a() {
        return new RelativeLayout.LayoutParams(-1, -1);
    }

    private static final void a(TestSuiteActivity testSuiteActivity) {
        Intrinsics.checkNotNullParameter((Object)((Object)testSuiteActivity), (String)"this$0");
        b b2 = testSuiteActivity.b;
        if (b2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException((String)"mWebViewWrapper");
            b2 = null;
        }
        if (b2.c.getParent() == null) {
            b b3;
            b b4;
            b b5;
            RelativeLayout relativeLayout = testSuiteActivity.a;
            if (relativeLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException((String)"mContainer");
                relativeLayout = null;
            }
            if ((b3 = testSuiteActivity.b) == null) {
                Intrinsics.throwUninitializedPropertyAccessException((String)"mWebViewWrapper");
                b3 = null;
            }
            relativeLayout.removeView((View)b3.b);
            RelativeLayout relativeLayout2 = testSuiteActivity.a;
            if (relativeLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException((String)"mContainer");
                relativeLayout2 = null;
            }
            if ((b4 = testSuiteActivity.b) == null) {
                Intrinsics.throwUninitializedPropertyAccessException((String)"mWebViewWrapper");
                b4 = null;
            }
            relativeLayout2.addView((View)b4.c, (ViewGroup.LayoutParams)TestSuiteActivity.a());
            b b6 = testSuiteActivity.b;
            if (b6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException((String)"mWebViewWrapper");
                b5 = null;
            } else {
                b5 = b6;
            }
            b5.a();
        }
    }

    private static final void b(TestSuiteActivity testSuiteActivity) {
        Intrinsics.checkNotNullParameter((Object)((Object)testSuiteActivity), (String)"this$0");
        testSuiteActivity.finish();
    }

    public final void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public final View _$_findCachedViewById(int n2) {
        Map<Integer, View> map = this._$_findViewCache;
        View view = (View)map.get((Object)n2);
        if (view == null) {
            View view2 = this.findViewById(n2);
            if (view2 != null) {
                map.put((Object)n2, (Object)view2);
                return view2;
            }
            view = null;
        }
        return view;
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.activityOnTouch((String)"com.supersonicads", (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    public final RelativeLayout getContainer() {
        RelativeLayout relativeLayout = this.a;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException((String)"mContainer");
            relativeLayout = null;
        }
        return relativeLayout;
    }

    public final void onBackPressed() {
    }

    public final void onClosed() {
        this.runOnUiThread((Runnable)new $ExternalSyntheticLambda0(this));
    }

    protected final void onCreate(Bundle bundle) {
        Logger.d((String)"IronSource|SafeDK: Execution> Lcom/ironsource/mediationsdk/testSuite/TestSuiteActivity;->onCreate(Landroid/os/Bundle;)V");
        this.getIntent();
        this.safedk_TestSuiteActivity_onCreate_ed41abb3eff468105f70bbf32fdee71c(bundle);
    }

    protected final void onDestroy() {
        b b2;
        if (this.c == null) {
            Intrinsics.throwUninitializedPropertyAccessException((String)"mNativeBridge");
        }
        d.a(null);
        d.a(null);
        d.a(null);
        d.e();
        RelativeLayout relativeLayout = this.a;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException((String)"mContainer");
            relativeLayout = null;
        }
        relativeLayout.removeAllViews();
        b b3 = this.b;
        if (b3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException((String)"mWebViewWrapper");
            b2 = null;
        } else {
            b2 = b3;
        }
        b2.a();
        b2.c.destroy();
        super.onDestroy();
    }

    public final void onUIReady() {
        this.runOnUiThread((Runnable)new $ExternalSyntheticLambda1(this));
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    protected void safedk_TestSuiteActivity_onCreate_ed41abb3eff468105f70bbf32fdee71c(Bundle var1_1) {
        super.onCreate(var1_1);
        this.a = var2_2 = new RelativeLayout((Context)this);
        this.setContentView((View)var2_2, (ViewGroup.LayoutParams)TestSuiteActivity.a());
        var3_3 = this;
        if (this.getIntent() == null || this.getIntent().getExtras() == null) ** GOTO lbl-1000
        var15_4 = this.getIntent().getExtras();
        var16_5 = var15_4 != null ? var15_4.getString("dataString") : null;
        var17_6 = var16_5;
        var18_7 = var17_6 == null || var17_6.length() == 0;
        if (!var18_7) {
            var4_8 = new JSONObject(var16_5);
        } else lbl-1000: // 2 sources:
        {
            var4_8 = new JSONObject();
        }
        var5_10 = this.getIntent() != null && this.getIntent().getExtras() != null && (var14_9 = this.getIntent().getExtras()) != null ? var14_9.getString("controllerUrl") : null;
        this.b = var6_11 = new b(this, var3_3, var4_8, var5_10);
        this.c = var7_12 = new com.ironsource.mediationsdk.testSuite.a.a(var6_11);
        d.a(new LevelPlayInterstitialListener(var7_12){
            private /* synthetic */ com.ironsource.mediationsdk.testSuite.a.a a;
            {
                this.a = a2;
            }

            public final void onAdClicked(com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo adInfo) {
                com.ironsource.mediationsdk.testSuite.a.a a2 = this.a;
                com.ironsource.mediationsdk.IronSource$AD_UNIT aD_UNIT = com.ironsource.mediationsdk.IronSource$AD_UNIT.INTERSTITIAL;
                com.ironsource.mediationsdk.testSuite.a.a.a(a2, "onAdClicked", aD_UNIT, com.ironsource.mediationsdk.testSuite.d.a.a((Object[])new Object[]{adInfo}));
            }

            public final void onAdClosed(com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo adInfo) {
                com.ironsource.mediationsdk.testSuite.a.a a2 = this.a;
                com.ironsource.mediationsdk.IronSource$AD_UNIT aD_UNIT = com.ironsource.mediationsdk.IronSource$AD_UNIT.INTERSTITIAL;
                com.ironsource.mediationsdk.testSuite.a.a.a(a2, "onAdClosed", aD_UNIT, com.ironsource.mediationsdk.testSuite.d.a.a((Object[])new Object[]{adInfo}));
            }

            public final void onAdLoadFailed(com.ironsource.mediationsdk.logger.IronSourceError ironSourceError) {
                com.ironsource.mediationsdk.testSuite.a.a a2 = this.a;
                com.ironsource.mediationsdk.IronSource$AD_UNIT aD_UNIT = com.ironsource.mediationsdk.IronSource$AD_UNIT.INTERSTITIAL;
                Object[] arrobject = new Object[1];
                String string2 = ironSourceError != null ? ironSourceError.getErrorMessage() : null;
                arrobject[0] = string2;
                com.ironsource.mediationsdk.testSuite.a.a.a(a2, "onAdLoadFailed", aD_UNIT, com.ironsource.mediationsdk.testSuite.d.a.a((Object[])arrobject));
            }

            public final void onAdOpened(com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo adInfo) {
                com.ironsource.mediationsdk.testSuite.a.a a2 = this.a;
                com.ironsource.mediationsdk.IronSource$AD_UNIT aD_UNIT = com.ironsource.mediationsdk.IronSource$AD_UNIT.INTERSTITIAL;
                com.ironsource.mediationsdk.testSuite.a.a.a(a2, "onAdOpened", aD_UNIT, com.ironsource.mediationsdk.testSuite.d.a.a((Object[])new Object[]{adInfo}));
            }

            public final void onAdReady(com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo adInfo) {
                com.ironsource.mediationsdk.testSuite.a.a a2 = this.a;
                com.ironsource.mediationsdk.IronSource$AD_UNIT aD_UNIT = com.ironsource.mediationsdk.IronSource$AD_UNIT.INTERSTITIAL;
                com.ironsource.mediationsdk.testSuite.a.a.a(a2, "onAdReady", aD_UNIT, com.ironsource.mediationsdk.testSuite.d.a.a((Object[])new Object[]{adInfo}));
            }

            public final void onAdShowFailed(com.ironsource.mediationsdk.logger.IronSourceError ironSourceError, com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo adInfo) {
                com.ironsource.mediationsdk.testSuite.a.a a2 = this.a;
                com.ironsource.mediationsdk.IronSource$AD_UNIT aD_UNIT = com.ironsource.mediationsdk.IronSource$AD_UNIT.INTERSTITIAL;
                Object[] arrobject = new Object[2];
                String string2 = ironSourceError != null ? ironSourceError.getErrorMessage() : null;
                arrobject[0] = string2;
                arrobject[1] = adInfo;
                com.ironsource.mediationsdk.testSuite.a.a.a(a2, "onAdShowFailed", aD_UNIT, com.ironsource.mediationsdk.testSuite.d.a.a((Object[])arrobject));
            }

            public final void onAdShowSucceeded(com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo adInfo) {
                com.ironsource.mediationsdk.testSuite.a.a a2 = this.a;
                com.ironsource.mediationsdk.IronSource$AD_UNIT aD_UNIT = com.ironsource.mediationsdk.IronSource$AD_UNIT.INTERSTITIAL;
                com.ironsource.mediationsdk.testSuite.a.a.a(a2, "onAdShowSucceeded", aD_UNIT, com.ironsource.mediationsdk.testSuite.d.a.a((Object[])new Object[]{adInfo}));
            }
        });
        d.a((LevelPlayRewardedVideoBaseListener)new LevelPlayRewardedVideoListener(var7_12){
            private /* synthetic */ com.ironsource.mediationsdk.testSuite.a.a a;
            {
                this.a = a2;
            }

            public final void onAdAvailable(com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo adInfo) {
                com.ironsource.mediationsdk.testSuite.a.a a2 = this.a;
                com.ironsource.mediationsdk.IronSource$AD_UNIT aD_UNIT = com.ironsource.mediationsdk.IronSource$AD_UNIT.REWARDED_VIDEO;
                com.ironsource.mediationsdk.testSuite.a.a.a(a2, "onAdAvailable", aD_UNIT, com.ironsource.mediationsdk.testSuite.d.a.a((Object[])new Object[]{adInfo}));
            }

            public final void onAdClicked(com.ironsource.mediationsdk.model.Placement placement, com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo adInfo) {
                com.ironsource.mediationsdk.testSuite.a.a a2 = this.a;
                com.ironsource.mediationsdk.IronSource$AD_UNIT aD_UNIT = com.ironsource.mediationsdk.IronSource$AD_UNIT.REWARDED_VIDEO;
                Object[] arrobject = new Object[]{d.a(placement), adInfo};
                com.ironsource.mediationsdk.testSuite.a.a.a(a2, "onAdClicked", aD_UNIT, com.ironsource.mediationsdk.testSuite.d.a.a((Object[])arrobject));
            }

            public final void onAdClosed(com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo adInfo) {
                com.ironsource.mediationsdk.testSuite.a.a a2 = this.a;
                com.ironsource.mediationsdk.IronSource$AD_UNIT aD_UNIT = com.ironsource.mediationsdk.IronSource$AD_UNIT.REWARDED_VIDEO;
                com.ironsource.mediationsdk.testSuite.a.a.a(a2, "onAdClosed", aD_UNIT, com.ironsource.mediationsdk.testSuite.d.a.a((Object[])new Object[]{adInfo}));
            }

            public final void onAdLoadFailed(com.ironsource.mediationsdk.logger.IronSourceError ironSourceError) {
                com.ironsource.mediationsdk.testSuite.a.a a2 = this.a;
                com.ironsource.mediationsdk.IronSource$AD_UNIT aD_UNIT = com.ironsource.mediationsdk.IronSource$AD_UNIT.REWARDED_VIDEO;
                Object[] arrobject = new Object[1];
                String string2 = ironSourceError != null ? ironSourceError.getErrorMessage() : null;
                arrobject[0] = string2;
                com.ironsource.mediationsdk.testSuite.a.a.a(a2, "onAdLoadFailed", aD_UNIT, com.ironsource.mediationsdk.testSuite.d.a.a((Object[])arrobject));
            }

            public final void onAdOpened(com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo adInfo) {
                com.ironsource.mediationsdk.testSuite.a.a a2 = this.a;
                com.ironsource.mediationsdk.IronSource$AD_UNIT aD_UNIT = com.ironsource.mediationsdk.IronSource$AD_UNIT.REWARDED_VIDEO;
                com.ironsource.mediationsdk.testSuite.a.a.a(a2, "onAdOpened", aD_UNIT, com.ironsource.mediationsdk.testSuite.d.a.a((Object[])new Object[]{adInfo}));
            }

            public final void onAdReady(com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo adInfo) {
                com.ironsource.mediationsdk.testSuite.a.a a2 = this.a;
                com.ironsource.mediationsdk.IronSource$AD_UNIT aD_UNIT = com.ironsource.mediationsdk.IronSource$AD_UNIT.REWARDED_VIDEO;
                com.ironsource.mediationsdk.testSuite.a.a.a(a2, "onAdReady", aD_UNIT, com.ironsource.mediationsdk.testSuite.d.a.a((Object[])new Object[]{adInfo}));
            }

            public final void onAdRewarded(com.ironsource.mediationsdk.model.Placement placement, com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo adInfo) {
                com.ironsource.mediationsdk.testSuite.a.a a2 = this.a;
                com.ironsource.mediationsdk.IronSource$AD_UNIT aD_UNIT = com.ironsource.mediationsdk.IronSource$AD_UNIT.REWARDED_VIDEO;
                Object[] arrobject = new Object[]{d.a(placement), adInfo};
                com.ironsource.mediationsdk.testSuite.a.a.a(a2, "onAdRewarded", aD_UNIT, com.ironsource.mediationsdk.testSuite.d.a.a((Object[])arrobject));
            }

            public final void onAdShowFailed(com.ironsource.mediationsdk.logger.IronSourceError ironSourceError, com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo adInfo) {
                com.ironsource.mediationsdk.testSuite.a.a a2 = this.a;
                com.ironsource.mediationsdk.IronSource$AD_UNIT aD_UNIT = com.ironsource.mediationsdk.IronSource$AD_UNIT.REWARDED_VIDEO;
                Object[] arrobject = new Object[2];
                String string2 = ironSourceError != null ? ironSourceError.getErrorMessage() : null;
                arrobject[0] = string2;
                arrobject[1] = adInfo;
                com.ironsource.mediationsdk.testSuite.a.a.a(a2, "onAdShowFailed", aD_UNIT, com.ironsource.mediationsdk.testSuite.d.a.a((Object[])arrobject));
            }

            public final void onAdUnavailable() {
                com.ironsource.mediationsdk.testSuite.a.a a2 = this.a;
                com.ironsource.mediationsdk.IronSource$AD_UNIT aD_UNIT = com.ironsource.mediationsdk.IronSource$AD_UNIT.REWARDED_VIDEO;
                com.ironsource.mediationsdk.testSuite.a.a.a(a2, "onAdUnavailable", aD_UNIT, com.ironsource.mediationsdk.testSuite.d.a.a((Object[])new Object[0]));
            }
        });
        d.a(new LevelPlayBannerListener(var7_12){
            private /* synthetic */ com.ironsource.mediationsdk.testSuite.a.a a;
            {
                this.a = a2;
            }

            public final void onAdClicked(com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo adInfo) {
                com.ironsource.mediationsdk.testSuite.a.a a2 = this.a;
                com.ironsource.mediationsdk.IronSource$AD_UNIT aD_UNIT = com.ironsource.mediationsdk.IronSource$AD_UNIT.BANNER;
                com.ironsource.mediationsdk.testSuite.a.a.a(a2, "onAdClicked", aD_UNIT, com.ironsource.mediationsdk.testSuite.d.a.a((Object[])new Object[]{adInfo}));
            }

            public final void onAdLeftApplication(com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo adInfo) {
                com.ironsource.mediationsdk.testSuite.a.a a2 = this.a;
                com.ironsource.mediationsdk.IronSource$AD_UNIT aD_UNIT = com.ironsource.mediationsdk.IronSource$AD_UNIT.BANNER;
                com.ironsource.mediationsdk.testSuite.a.a.a(a2, "onAdLeftApplication", aD_UNIT, com.ironsource.mediationsdk.testSuite.d.a.a((Object[])new Object[]{adInfo}));
            }

            public final void onAdLoadFailed(com.ironsource.mediationsdk.logger.IronSourceError ironSourceError) {
                com.ironsource.mediationsdk.testSuite.a.a a2 = this.a;
                com.ironsource.mediationsdk.IronSource$AD_UNIT aD_UNIT = com.ironsource.mediationsdk.IronSource$AD_UNIT.BANNER;
                Object[] arrobject = new Object[1];
                String string2 = ironSourceError != null ? ironSourceError.getErrorMessage() : null;
                arrobject[0] = string2;
                com.ironsource.mediationsdk.testSuite.a.a.a(a2, "onAdLoadFailed", aD_UNIT, com.ironsource.mediationsdk.testSuite.d.a.a((Object[])arrobject));
            }

            public final void onAdLoaded(com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo adInfo) {
                com.ironsource.mediationsdk.testSuite.a.a a2 = this.a;
                com.ironsource.mediationsdk.IronSource$AD_UNIT aD_UNIT = com.ironsource.mediationsdk.IronSource$AD_UNIT.BANNER;
                com.ironsource.mediationsdk.testSuite.a.a.a(a2, "onAdLoaded", aD_UNIT, com.ironsource.mediationsdk.testSuite.d.a.a((Object[])new Object[]{adInfo}));
            }

            public final void onAdScreenDismissed(com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo adInfo) {
                com.ironsource.mediationsdk.testSuite.a.a a2 = this.a;
                com.ironsource.mediationsdk.IronSource$AD_UNIT aD_UNIT = com.ironsource.mediationsdk.IronSource$AD_UNIT.BANNER;
                com.ironsource.mediationsdk.testSuite.a.a.a(a2, "onAdScreenDismissed", aD_UNIT, com.ironsource.mediationsdk.testSuite.d.a.a((Object[])new Object[]{adInfo}));
            }

            public final void onAdScreenPresented(com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo adInfo) {
                com.ironsource.mediationsdk.testSuite.a.a a2 = this.a;
                com.ironsource.mediationsdk.IronSource$AD_UNIT aD_UNIT = com.ironsource.mediationsdk.IronSource$AD_UNIT.BANNER;
                com.ironsource.mediationsdk.testSuite.a.a.a(a2, "onAdScreenPresented", aD_UNIT, com.ironsource.mediationsdk.testSuite.d.a.a((Object[])new Object[]{adInfo}));
            }
        });
        var11_13 = this.a;
        if (var11_13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException((String)"mContainer");
            var11_13 = null;
        }
        if ((var12_14 = this.b) == null) {
            Intrinsics.throwUninitializedPropertyAccessException((String)"mWebViewWrapper");
            var13_15 = null;
        } else {
            var13_15 = var12_14;
        }
        var11_13.addView((View)var13_15.b, (ViewGroup.LayoutParams)TestSuiteActivity.a());
    }
}


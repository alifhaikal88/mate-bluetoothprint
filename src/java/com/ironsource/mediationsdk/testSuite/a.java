/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.os.Handler
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.RelativeLayout
 *  android.widget.RelativeLayout$LayoutParams
 *  com.ironsource.mediationsdk.IronSource
 *  com.ironsource.mediationsdk.IronSource$AD_UNIT
 *  com.ironsource.mediationsdk.IronSourceBannerLayout
 *  com.ironsource.mediationsdk.testSuite.a$
 *  com.ironsource.mediationsdk.testSuite.a$$ExternalSyntheticLambda0
 *  com.ironsource.mediationsdk.testSuite.a$$ExternalSyntheticLambda1
 *  java.lang.Double
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.ref.WeakReference
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 */
package com.ironsource.mediationsdk.testSuite;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceBannerLayout;
import com.ironsource.mediationsdk.testSuite.TestSuiteActivity;
import com.ironsource.mediationsdk.testSuite.a$;
import com.ironsource.mediationsdk.testSuite.c;
import com.ironsource.mediationsdk.testSuite.d;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u0010\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0006\u0010\u0016\u001a\u00020\u0010J\n\u0010\u0017\u001a\u0004\u0018\u00010\u0003H\u0002J\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\u0019J&\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020!J\u000e\u0010#\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010$\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001dJ\u0006\u0010%\u001a\u00020\u0010J\u0006\u0010&\u001a\u00020\u0010R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\f\u001a\u0010\u0012\f\u0012\n \u000e*\u0004\u0018\u00010\u00030\u00030\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006'"}, d2={"Lcom/ironsource/mediationsdk/testSuite/TestSuiteAdsManager;", "", "activity", "Lcom/ironsource/mediationsdk/testSuite/TestSuiteActivity;", "handler", "Landroid/os/Handler;", "(Lcom/ironsource/mediationsdk/testSuite/TestSuiteActivity;Landroid/os/Handler;)V", "mBannerContainer", "Landroid/widget/RelativeLayout;", "mBannerLayout", "Lcom/ironsource/mediationsdk/IronSourceBannerLayout;", "mHandler", "mTestSuiteActivityWeakReference", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "addBannerAdToScreen", "", "marginPercentageFromTop", "", "createBannerContainer", "createBannerLayoutParams", "Landroid/widget/FrameLayout$LayoutParams;", "destroyBannerAd", "getActivity", "isInterstitialReady", "", "isRewardedVideoReady", "loadBannerAd", "loadAdConfig", "Lcom/ironsource/mediationsdk/testSuite/TestSuiteLoadAdConfig;", "description", "", "width", "", "height", "loadInterstitialAd", "loadRewardedVideoAd", "showInterstitialAd", "showRewardedVideoAd", "mediationsdk_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class a {
    public final WeakReference<TestSuiteActivity> a;
    private final Handler b;
    private RelativeLayout c;
    private IronSourceBannerLayout d;

    public static /* synthetic */ void $r8$lambda$cCitppeJntIdTkqfcHuALzkG4Ik(a a2) {
        a.a(a2);
    }

    public static /* synthetic */ void $r8$lambda$tE90tHsrOuMt7NBrOqHf_HRBywQ(a a2, TestSuiteActivity testSuiteActivity) {
        a.a(a2, testSuiteActivity);
    }

    public a(TestSuiteActivity testSuiteActivity, Handler handler) {
        Intrinsics.checkNotNullParameter((Object)((Object)testSuiteActivity), (String)"activity");
        Intrinsics.checkNotNullParameter((Object)handler, (String)"handler");
        this.a = new WeakReference((Object)testSuiteActivity);
        this.b = handler;
    }

    private static final void a(a a2) {
        TestSuiteActivity testSuiteActivity;
        RelativeLayout relativeLayout;
        Intrinsics.checkNotNullParameter((Object)a2, (String)"this$0");
        RelativeLayout relativeLayout2 = a2.c;
        if (relativeLayout2 != null) {
            relativeLayout2.removeAllViews();
        }
        if ((testSuiteActivity = a2.b()) != null && (relativeLayout = testSuiteActivity.getContainer()) != null) {
            relativeLayout.removeView((View)a2.c);
        }
        a2.c = null;
    }

    private static final void a(a a2, TestSuiteActivity testSuiteActivity) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"this$0");
        RelativeLayout relativeLayout = a2.c;
        if (relativeLayout != null) {
            relativeLayout.addView((View)a2.d);
        }
        testSuiteActivity.getContainer().addView((View)a2.c);
    }

    private final TestSuiteActivity b() {
        return (TestSuiteActivity)((Object)this.a.get());
    }

    public final void a() {
        if (this.d != null) {
            d.b(this.d);
        }
        this.b.post((Runnable)new $ExternalSyntheticLambda0(this));
        this.d = null;
    }

    public final void a(double d2) {
        if (this.c == null) {
            IronSourceBannerLayout ironSourceBannerLayout = this.d;
            if (ironSourceBannerLayout != null) {
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                double d3 = d.d();
                Double.isNaN((double)d3);
                layoutParams.topMargin = (int)(d3 * d2);
                ironSourceBannerLayout.setLayoutParams((ViewGroup.LayoutParams)layoutParams);
            }
            TestSuiteActivity testSuiteActivity = this.b();
            if (testSuiteActivity != null) {
                RelativeLayout relativeLayout = new RelativeLayout((Context)testSuiteActivity);
                relativeLayout.setLayoutParams((ViewGroup.LayoutParams)new RelativeLayout.LayoutParams(-1, -1));
                this.c = relativeLayout;
                this.b.post((Runnable)new $ExternalSyntheticLambda1(this, testSuiteActivity));
            }
        }
    }

    public final void a(c c2, String string2, int n2, int n3) {
        Intrinsics.checkNotNullParameter((Object)c2, (String)"loadAdConfig");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"description");
        this.a();
        d.a(IronSource.AD_UNIT.BANNER, c2);
        TestSuiteActivity testSuiteActivity = this.b();
        if (testSuiteActivity != null) {
            Activity activity = testSuiteActivity;
            this.d = d.a(activity, d.a(string2, n2, n3));
            d.a(this.d);
        }
    }
}


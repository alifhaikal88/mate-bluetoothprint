/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.adview.AppLovinAdView
 *  com.applovin.adview.AppLovinAdViewDisplayErrorCode
 *  com.applovin.adview.AppLovinAdViewEventListener
 *  com.applovin.impl.sdk.AppLovinError
 *  com.applovin.impl.sdk.ad.f
 *  com.applovin.impl.sdk.ad.h
 *  com.applovin.impl.sdk.nativeAd.AppLovinNativeAd
 *  com.applovin.impl.sdk.nativeAd.AppLovinNativeAdEventListener
 *  com.applovin.impl.sdk.nativeAd.AppLovinNativeAdLoadListener
 *  com.applovin.impl.sdk.o
 *  com.applovin.mediation.MaxAd
 *  com.applovin.mediation.MaxAdListener
 *  com.applovin.mediation.MaxAdRequestListener
 *  com.applovin.mediation.MaxAdRevenueListener
 *  com.applovin.mediation.MaxAdReviewListener
 *  com.applovin.mediation.MaxAdViewAdListener
 *  com.applovin.mediation.MaxError
 *  com.applovin.mediation.MaxReward
 *  com.applovin.mediation.MaxRewardedAdListener
 *  com.applovin.mediation.nativeAds.MaxNativeAdListener
 *  com.applovin.mediation.nativeAds.MaxNativeAdView
 *  com.applovin.sdk.AppLovinAd
 *  com.applovin.sdk.AppLovinAdClickListener
 *  com.applovin.sdk.AppLovinAdDisplayListener
 *  com.applovin.sdk.AppLovinAdRewardListener
 *  com.applovin.sdk.AppLovinAdVideoPlaybackListener
 *  com.applovin.sdk.AppLovinPostbackListener
 *  com.applovin.sdk.AppLovinSdkUtils
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.Map
 */
package com.applovin.impl.sdk.utils;

import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinAdViewDisplayErrorCode;
import com.applovin.adview.AppLovinAdViewEventListener;
import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.ad.f;
import com.applovin.impl.sdk.ad.h;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAd;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdEventListener;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdLoadListener;
import com.applovin.impl.sdk.s;
import com.applovin.impl.sdk.y;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdRequestListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdReviewListener;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.MaxRewardedAdListener;
import com.applovin.mediation.nativeAds.MaxNativeAdListener;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdRewardListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinPostbackListener;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.Map;

public class o {
    private static boolean a = true;
    private static boolean b = true;

    public static void a(AppLovinAdViewEventListener appLovinAdViewEventListener, final AppLovinAd appLovinAd, final AppLovinAdView appLovinAdView) {
        if (appLovinAd != null && appLovinAdViewEventListener != null) {
            AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

                public void run() {
                    try {
                        AppLovinAdViewEventListener.this.adOpenedFullscreen(o.b(appLovinAd), appLovinAdView);
                        return;
                    }
                    catch (Throwable throwable) {
                        y.c("ListenerCallbackInvoker", "Unable to notify ad event listener about fullscreen opened event", throwable);
                        return;
                    }
                }
            });
        }
    }

    public static void a(AppLovinAdViewEventListener appLovinAdViewEventListener, final AppLovinAd appLovinAd, final AppLovinAdView appLovinAdView, final AppLovinAdViewDisplayErrorCode appLovinAdViewDisplayErrorCode) {
        if (appLovinAd != null && appLovinAdViewEventListener != null) {
            AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

                public void run() {
                    try {
                        AppLovinAdViewEventListener.this.adFailedToDisplay(o.b(appLovinAd), appLovinAdView, appLovinAdViewDisplayErrorCode);
                        return;
                    }
                    catch (Throwable throwable) {
                        y.c("ListenerCallbackInvoker", "Unable to notify ad event listener about display failed event", throwable);
                        return;
                    }
                }
            });
        }
    }

    public static void a(AppLovinNativeAdEventListener appLovinNativeAdEventListener, final AppLovinNativeAd appLovinNativeAd) {
        if (appLovinNativeAdEventListener != null) {
            AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

                public void run() {
                    try {
                        AppLovinNativeAdEventListener.this.onNativeAdClicked(appLovinNativeAd);
                        return;
                    }
                    catch (Throwable throwable) {
                        y.c("ListenerCallbackInvoker", "Unable to notify native ad event listener about ad click", throwable);
                        o.d("nativeAdClicked", throwable);
                        return;
                    }
                }
            });
        }
    }

    public static void a(AppLovinNativeAdLoadListener appLovinNativeAdLoadListener, final AppLovinError appLovinError) {
        if (appLovinNativeAdLoadListener != null) {
            AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

                public void run() {
                    try {
                        AppLovinNativeAdLoadListener.this.onNativeAdLoadFailed(appLovinError);
                        return;
                    }
                    catch (Throwable throwable) {
                        y.c("ListenerCallbackInvoker", "Unable to notify native ad event listener about ad failing to load", throwable);
                        o.d("nativeAdLoadFailed", throwable);
                        return;
                    }
                }
            });
        }
    }

    public static void a(MaxAdListener maxAdListener, MaxAd maxAd) {
        o.a(maxAdListener, maxAd, false, false);
    }

    public static void a(MaxAdListener maxAdListener, MaxAd maxAd, MaxError maxError) {
        o.a(maxAdListener, maxAd, maxError, false);
    }

    public static void a(MaxAdListener maxAdListener, MaxAd maxAd, MaxError maxError, boolean bl) {
        o.a(maxAdListener, maxAd, maxError, bl, false);
    }

    public static void a(final MaxAdListener maxAdListener, final MaxAd maxAd, final MaxError maxError, boolean bl, boolean bl2) {
        if (maxAd != null && maxAdListener != null) {
            AppLovinSdkUtils.runOnUiThread((boolean)bl2, (Runnable)new Runnable(){

                public void run() {
                    if (o.d(a)) {
                        try {
                            maxAdListener.onAdDisplayFailed(maxAd, maxError);
                            return;
                        }
                        catch (Throwable throwable) {
                            o.b("onAdDisplayFailed", throwable, a);
                            o.d("maxAdDisplayFailed", throwable);
                            return;
                        }
                    }
                    maxAdListener.onAdDisplayFailed(maxAd, maxError);
                }
            });
        }
    }

    public static void a(MaxAdListener maxAdListener, MaxAd maxAd, MaxReward maxReward) {
        o.a(maxAdListener, maxAd, maxReward, false, false);
    }

    public static void a(final MaxAdListener maxAdListener, final MaxAd maxAd, final MaxReward maxReward, boolean bl, boolean bl2) {
        if (maxAd != null && maxAdListener instanceof MaxRewardedAdListener) {
            AppLovinSdkUtils.runOnUiThread((boolean)bl2, (Runnable)new Runnable(){

                public void run() {
                    if (o.d(a)) {
                        try {
                            ((MaxRewardedAdListener)maxAdListener).onUserRewarded(maxAd, maxReward);
                            return;
                        }
                        catch (Throwable throwable) {
                            o.b("onUserRewarded", throwable, a);
                            o.d("maxRewardedUser", throwable);
                            return;
                        }
                    }
                    ((MaxRewardedAdListener)maxAdListener).onUserRewarded(maxAd, maxReward);
                }
            });
        }
    }

    public static void a(final MaxAdListener maxAdListener, final MaxAd maxAd, boolean bl, boolean bl2) {
        if (maxAd != null && maxAdListener != null) {
            AppLovinSdkUtils.runOnUiThread((boolean)bl2, (Runnable)new Runnable(){

                public void run() {
                    if (o.d(a)) {
                        try {
                            maxAdListener.onAdLoaded(maxAd);
                            return;
                        }
                        catch (Throwable throwable) {
                            o.b("onAdLoaded", throwable, a);
                            o.d("maxAdLoaded", throwable);
                            return;
                        }
                    }
                    maxAdListener.onAdLoaded(maxAd);
                }
            });
        }
    }

    public static void a(MaxAdListener maxAdListener, String string, MaxError maxError) {
        o.a(maxAdListener, string, maxError, false);
    }

    public static void a(MaxAdListener maxAdListener, String string, MaxError maxError, boolean bl) {
        o.a(maxAdListener, string, maxError, bl, false);
    }

    public static void a(final MaxAdListener maxAdListener, final String string, final MaxError maxError, boolean bl, boolean bl2) {
        if (string != null && maxAdListener != null) {
            AppLovinSdkUtils.runOnUiThread((boolean)bl2, (Runnable)new Runnable(){

                public void run() {
                    if (o.d(a)) {
                        try {
                            maxAdListener.onAdLoadFailed(string, maxError);
                            return;
                        }
                        catch (Throwable throwable) {
                            o.b("onAdLoadFailed", throwable, a);
                            o.d("maxAdLoadFailed", throwable);
                            return;
                        }
                    }
                    maxAdListener.onAdLoadFailed(string, maxError);
                }
            });
        }
    }

    public static void a(MaxAdRequestListener maxAdRequestListener, String string) {
        o.a(maxAdRequestListener, string, false, false);
    }

    public static void a(final MaxAdRequestListener maxAdRequestListener, final String string, boolean bl, boolean bl2) {
        if (string != null && maxAdRequestListener != null) {
            AppLovinSdkUtils.runOnUiThread((boolean)bl2, (Runnable)new Runnable(){

                public void run() {
                    if (o.d(a)) {
                        try {
                            maxAdRequestListener.onAdRequestStarted(string);
                            return;
                        }
                        catch (Throwable throwable) {
                            o.b("onAdRequestStarted", throwable, a);
                            o.d("maxAdRequestStarted", throwable);
                            return;
                        }
                    }
                    maxAdRequestListener.onAdRequestStarted(string);
                }
            });
        }
    }

    public static void a(MaxAdRevenueListener maxAdRevenueListener, MaxAd maxAd) {
        o.a(maxAdRevenueListener, maxAd, false);
    }

    public static void a(MaxAdRevenueListener maxAdRevenueListener, MaxAd maxAd, boolean bl) {
        o.a(maxAdRevenueListener, maxAd, bl, false);
    }

    public static void a(final MaxAdRevenueListener maxAdRevenueListener, final MaxAd maxAd, boolean bl, boolean bl2) {
        if (maxAd != null && maxAdRevenueListener != null) {
            AppLovinSdkUtils.runOnUiThread((boolean)bl2, (Runnable)new Runnable(){

                public void run() {
                    if (o.d(a)) {
                        try {
                            maxAdRevenueListener.onAdRevenuePaid(maxAd);
                            return;
                        }
                        catch (Throwable throwable) {
                            o.b("onAdRevenuePaid", throwable, a);
                            o.d("maxAdPaidRevenue", throwable);
                            return;
                        }
                    }
                    maxAdRevenueListener.onAdRevenuePaid(maxAd);
                }
            });
        }
    }

    public static void a(MaxAdReviewListener maxAdReviewListener, String string, MaxAd maxAd) {
        o.a(maxAdReviewListener, string, maxAd, false);
    }

    public static void a(MaxAdReviewListener maxAdReviewListener, final String string, final MaxAd maxAd, boolean bl) {
        if (maxAdReviewListener != null) {
            AppLovinSdkUtils.runOnUiThread((boolean)bl, (Runnable)new Runnable(){

                public void run() {
                    try {
                        MaxAdReviewListener.this.onCreativeIdGenerated(string, maxAd);
                        return;
                    }
                    catch (Throwable throwable) {
                        y.c("ListenerCallbackInvoker", "Unable to notify Ad Review creative id generated", throwable);
                        o.d("adReviewCreativeIdGenerated", throwable);
                        return;
                    }
                }
            });
        }
    }

    public static void a(final MaxNativeAdListener maxNativeAdListener, final MaxAd maxAd, boolean bl, boolean bl2) {
        if (maxAd != null && maxNativeAdListener != null) {
            AppLovinSdkUtils.runOnUiThread((boolean)bl2, (Runnable)new Runnable(){

                public void run() {
                    if (o.d(a)) {
                        try {
                            maxNativeAdListener.onNativeAdClicked(maxAd);
                            return;
                        }
                        catch (Throwable throwable) {
                            o.b("onNativeAdClicked", throwable, a);
                            o.d("maxNativeAdClicked", throwable);
                            return;
                        }
                    }
                    maxNativeAdListener.onNativeAdClicked(maxAd);
                }
            });
        }
    }

    public static void a(final MaxNativeAdListener maxNativeAdListener, final MaxNativeAdView maxNativeAdView, final MaxAd maxAd, boolean bl, boolean bl2) {
        if (maxAd != null && maxNativeAdListener != null) {
            AppLovinSdkUtils.runOnUiThread((boolean)bl2, (Runnable)new Runnable(){

                public void run() {
                    if (o.d(a)) {
                        try {
                            maxNativeAdListener.onNativeAdLoaded(maxNativeAdView, maxAd);
                            return;
                        }
                        catch (Throwable throwable) {
                            o.b("onNativeAdLoaded", throwable, a);
                            o.d("maxNativeAdLoaded", throwable);
                            return;
                        }
                    }
                    maxNativeAdListener.onNativeAdLoaded(maxNativeAdView, maxAd);
                }
            });
        }
    }

    public static void a(final MaxNativeAdListener maxNativeAdListener, final String string, final MaxError maxError, boolean bl, boolean bl2) {
        if (string != null && maxNativeAdListener != null) {
            AppLovinSdkUtils.runOnUiThread((boolean)bl2, (Runnable)new Runnable(){

                public void run() {
                    if (o.d(a)) {
                        try {
                            maxNativeAdListener.onNativeAdLoadFailed(string, maxError);
                            return;
                        }
                        catch (Throwable throwable) {
                            o.b("onNativeAdLoadFailed", throwable, a);
                            o.d("maxNativeAdLoadFailed", throwable);
                            return;
                        }
                    }
                    maxNativeAdListener.onNativeAdLoadFailed(string, maxError);
                }
            });
        }
    }

    public static void a(AppLovinAdClickListener appLovinAdClickListener, final AppLovinAd appLovinAd) {
        if (appLovinAd != null && appLovinAdClickListener != null) {
            AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

                public void run() {
                    try {
                        AppLovinAdClickListener.this.adClicked(o.b(appLovinAd));
                        return;
                    }
                    catch (Throwable throwable) {
                        y.c("ListenerCallbackInvoker", "Unable to notify ad event listener about ad being clicked", throwable);
                        o.d("adClicked", throwable);
                        return;
                    }
                }
            });
        }
    }

    public static void a(AppLovinAdDisplayListener appLovinAdDisplayListener, final AppLovinAd appLovinAd) {
        if (appLovinAd != null && appLovinAdDisplayListener != null) {
            AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

                public void run() {
                    try {
                        AppLovinAdDisplayListener.this.adDisplayed(o.b(appLovinAd));
                        return;
                    }
                    catch (Throwable throwable) {
                        y.c("ListenerCallbackInvoker", "Unable to notify ad event listener about ad being displayed", throwable);
                        o.d("adDisplayed", throwable);
                        return;
                    }
                }
            });
        }
    }

    public static void a(AppLovinAdDisplayListener appLovinAdDisplayListener, final String string) {
        if (appLovinAdDisplayListener instanceof h) {
            AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

                public void run() {
                    ((h)AppLovinAdDisplayListener.this).onAdDisplayFailed(string);
                }
            });
        }
    }

    public static void a(AppLovinAdRewardListener appLovinAdRewardListener, final AppLovinAd appLovinAd, final int n2) {
        if (appLovinAd != null && appLovinAdRewardListener != null) {
            AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

                public void run() {
                    try {
                        AppLovinAdRewardListener.this.validationRequestFailed(o.b(appLovinAd), n2);
                        return;
                    }
                    catch (Throwable throwable) {
                        y.c("ListenerCallbackInvoker", "Unable to notify ad reward listener about reward validation request failing", throwable);
                        return;
                    }
                }
            });
        }
    }

    public static void a(AppLovinAdRewardListener appLovinAdRewardListener, final AppLovinAd appLovinAd, final Map<String, String> map) {
        if (appLovinAd != null && appLovinAdRewardListener != null) {
            AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

                public void run() {
                    try {
                        AppLovinAdRewardListener.this.userRewardVerified(o.b(appLovinAd), map);
                        return;
                    }
                    catch (Throwable throwable) {
                        y.c("ListenerCallbackInvoker", "Unable to notify ad reward listener about successful reward validation request", throwable);
                        return;
                    }
                }
            });
        }
    }

    public static void a(AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, final AppLovinAd appLovinAd) {
        if (appLovinAd != null && appLovinAdVideoPlaybackListener != null) {
            AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

                public void run() {
                    try {
                        AppLovinAdVideoPlaybackListener.this.videoPlaybackBegan(o.b(appLovinAd));
                        return;
                    }
                    catch (Throwable throwable) {
                        y.c("ListenerCallbackInvoker", "Unable to notify ad event listener about ad playback began", throwable);
                        return;
                    }
                }
            });
        }
    }

    public static void a(AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, final AppLovinAd appLovinAd, final double d2, final boolean bl) {
        if (appLovinAd != null && appLovinAdVideoPlaybackListener != null) {
            Runnable runnable = new Runnable(){

                public void run() {
                    try {
                        AppLovinAdVideoPlaybackListener.this.videoPlaybackEnded(o.b(appLovinAd), d2, bl);
                        return;
                    }
                    catch (Throwable throwable) {
                        y.c("ListenerCallbackInvoker", "Unable to notify ad event listener about ad playback ended", throwable);
                        return;
                    }
                }
            };
            AppLovinSdkUtils.runOnUiThread((Runnable)runnable);
        }
    }

    public static void a(AppLovinPostbackListener appLovinPostbackListener, final String string) {
        if (appLovinPostbackListener != null) {
            AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

                public void run() {
                    try {
                        AppLovinPostbackListener.this.onPostbackSuccess(string);
                        return;
                    }
                    catch (Throwable throwable) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Unable to notify AppLovinPostbackListener about postback URL (");
                        stringBuilder.append(string);
                        stringBuilder.append(") executed");
                        y.c("ListenerCallbackInvoker", stringBuilder.toString(), throwable);
                        return;
                    }
                }
            });
        }
    }

    public static void a(AppLovinPostbackListener appLovinPostbackListener, final String string, final int n2) {
        if (appLovinPostbackListener != null) {
            AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

                public void run() {
                    try {
                        AppLovinPostbackListener.this.onPostbackFailure(string, n2);
                        return;
                    }
                    catch (Throwable throwable) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Unable to notify AppLovinPostbackListener about postback URL (");
                        stringBuilder.append(string);
                        stringBuilder.append(") failing to execute with error code (");
                        stringBuilder.append(n2);
                        stringBuilder.append("):");
                        y.c("ListenerCallbackInvoker", stringBuilder.toString(), throwable);
                        return;
                    }
                }
            });
        }
    }

    public static void a(boolean bl) {
        a = bl;
    }

    private static AppLovinAd b(AppLovinAd appLovinAd) {
        AppLovinAdImpl appLovinAdImpl = (AppLovinAdImpl)appLovinAd;
        if (appLovinAdImpl.getDummyAd() != null) {
            appLovinAd = appLovinAdImpl.getDummyAd();
        }
        return appLovinAd;
    }

    public static void b(AppLovinAdViewEventListener appLovinAdViewEventListener, final AppLovinAd appLovinAd, final AppLovinAdView appLovinAdView) {
        if (appLovinAd != null && appLovinAdViewEventListener != null) {
            AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

                public void run() {
                    try {
                        AppLovinAdViewEventListener.this.adClosedFullscreen(o.b(appLovinAd), appLovinAdView);
                        return;
                    }
                    catch (Throwable throwable) {
                        y.c("ListenerCallbackInvoker", "Unable to notify ad event listener about fullscreen closed event", throwable);
                        return;
                    }
                }
            });
        }
    }

    public static void b(MaxAdListener maxAdListener, MaxAd maxAd) {
        o.b(maxAdListener, maxAd, false, false);
    }

    public static void b(final MaxAdListener maxAdListener, final MaxAd maxAd, boolean bl, boolean bl2) {
        if (maxAd != null && maxAdListener != null) {
            AppLovinSdkUtils.runOnUiThread((boolean)bl2, (Runnable)new Runnable(){

                public void run() {
                    if (o.d(a)) {
                        try {
                            maxAdListener.onAdDisplayed(maxAd);
                            return;
                        }
                        catch (Throwable throwable) {
                            o.b("onAdDisplayed", throwable, a);
                            o.d("maxAdDisplayed", throwable);
                            return;
                        }
                    }
                    maxAdListener.onAdDisplayed(maxAd);
                }
            });
        }
    }

    public static void b(final MaxNativeAdListener maxNativeAdListener, final MaxAd maxAd, boolean bl, boolean bl2) {
        if (maxAd != null && maxNativeAdListener != null) {
            AppLovinSdkUtils.runOnUiThread((boolean)bl2, (Runnable)new Runnable(){

                public void run() {
                    if (o.d(a)) {
                        try {
                            maxNativeAdListener.onNativeAdExpired(maxAd);
                            return;
                        }
                        catch (Throwable throwable) {
                            o.b("onNativeAdExpired", throwable, a);
                            o.d("maxNativeAdExpired", throwable);
                            return;
                        }
                    }
                    maxNativeAdListener.onNativeAdExpired(maxAd);
                }
            });
        }
    }

    public static void b(AppLovinAdDisplayListener appLovinAdDisplayListener, final AppLovinAd appLovinAd) {
        if (appLovinAd != null && appLovinAdDisplayListener != null) {
            AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

                public void run() {
                    try {
                        AppLovinAdDisplayListener.this.adHidden(o.b(appLovinAd));
                        return;
                    }
                    catch (Throwable throwable) {
                        y.c("ListenerCallbackInvoker", "Unable to notify ad event listener about ad being hidden", throwable);
                        o.d("adHidden", throwable);
                        return;
                    }
                }
            });
        }
    }

    public static void b(AppLovinAdRewardListener appLovinAdRewardListener, final AppLovinAd appLovinAd, final Map<String, String> map) {
        if (appLovinAd != null && appLovinAdRewardListener != null) {
            AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

                public void run() {
                    try {
                        AppLovinAdRewardListener.this.userOverQuota(o.b(appLovinAd), map);
                        return;
                    }
                    catch (Throwable throwable) {
                        y.c("ListenerCallbackInvoker", "Unable to notify ad reward listener about exceeding quota", throwable);
                        return;
                    }
                }
            });
        }
    }

    private static void b(String string, Throwable throwable) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Error in publisher callback '");
        stringBuilder.append(string);
        stringBuilder.append("'");
        y.c("ListenerCallbackInvoker", stringBuilder.toString(), throwable);
    }

    private static void b(String string, Throwable throwable, boolean bl) {
        if (bl) {
            o.b(string, throwable);
            return;
        }
        o.c(string, throwable);
    }

    public static void b(boolean bl) {
        b = bl;
    }

    public static void c(AppLovinAdViewEventListener appLovinAdViewEventListener, final AppLovinAd appLovinAd, final AppLovinAdView appLovinAdView) {
        if (appLovinAd != null && appLovinAdViewEventListener != null) {
            AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

                public void run() {
                    try {
                        AppLovinAdViewEventListener.this.adLeftApplication(o.b(appLovinAd), appLovinAdView);
                        return;
                    }
                    catch (Throwable throwable) {
                        y.c("ListenerCallbackInvoker", "Unable to notify ad event listener about application leave event", throwable);
                        return;
                    }
                }
            });
        }
    }

    public static void c(MaxAdListener maxAdListener, MaxAd maxAd) {
        o.c(maxAdListener, maxAd, false, false);
    }

    public static void c(final MaxAdListener maxAdListener, final MaxAd maxAd, boolean bl, boolean bl2) {
        if (maxAd != null && maxAdListener != null) {
            AppLovinSdkUtils.runOnUiThread((boolean)bl2, (Runnable)new Runnable(){

                public void run() {
                    if (o.d(a)) {
                        try {
                            maxAdListener.onAdHidden(maxAd);
                            return;
                        }
                        catch (Throwable throwable) {
                            o.b("onAdHidden", throwable, a);
                            o.d("maxAdHidden", throwable);
                            return;
                        }
                    }
                    maxAdListener.onAdHidden(maxAd);
                }
            });
        }
    }

    public static void c(AppLovinAdRewardListener appLovinAdRewardListener, final AppLovinAd appLovinAd, final Map<String, String> map) {
        if (appLovinAd != null && appLovinAdRewardListener != null) {
            AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

                public void run() {
                    try {
                        AppLovinAdRewardListener.this.userRewardRejected(o.b(appLovinAd), map);
                        return;
                    }
                    catch (Throwable throwable) {
                        y.c("ListenerCallbackInvoker", "Unable to notify ad reward listener about reward validation request being rejected", throwable);
                        return;
                    }
                }
            });
        }
    }

    private static void c(String string, Throwable throwable) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Error in internal callback '");
        stringBuilder.append(string);
        stringBuilder.append("'");
        y.d("ListenerCallbackInvoker", stringBuilder.toString(), throwable);
    }

    public static void d(MaxAdListener maxAdListener, MaxAd maxAd) {
        o.d(maxAdListener, maxAd, false, false);
    }

    public static void d(final MaxAdListener maxAdListener, final MaxAd maxAd, boolean bl, boolean bl2) {
        if (maxAd != null && maxAdListener != null) {
            AppLovinSdkUtils.runOnUiThread((boolean)bl2, (Runnable)new Runnable(){

                public void run() {
                    if (o.d(a)) {
                        try {
                            maxAdListener.onAdClicked(maxAd);
                            return;
                        }
                        catch (Throwable throwable) {
                            o.b("onAdClicked", throwable, a);
                            o.d("maxAdClicked", throwable);
                            return;
                        }
                    }
                    maxAdListener.onAdClicked(maxAd);
                }
            });
        }
    }

    private static void d(String string, Throwable throwable) {
        if (com.applovin.impl.sdk.o.a != null) {
            com.applovin.impl.sdk.o.a.ag().a("ListenerCallbackInvoker", string, throwable);
        }
    }

    private static boolean d(boolean bl) {
        if (bl) {
            return a;
        }
        return b;
    }

    public static void e(MaxAdListener maxAdListener, MaxAd maxAd) {
        o.e(maxAdListener, maxAd, false, false);
    }

    public static void e(final MaxAdListener maxAdListener, final MaxAd maxAd, boolean bl, boolean bl2) {
        if (maxAd != null && maxAdListener instanceof MaxRewardedAdListener) {
            AppLovinSdkUtils.runOnUiThread((boolean)bl2, (Runnable)new Runnable(){

                public void run() {
                    if (o.d(a)) {
                        try {
                            ((MaxRewardedAdListener)maxAdListener).onRewardedVideoStarted(maxAd);
                            return;
                        }
                        catch (Throwable throwable) {
                            o.b("onRewardedVideoStarted", throwable, a);
                            return;
                        }
                    }
                    ((MaxRewardedAdListener)maxAdListener).onRewardedVideoStarted(maxAd);
                }
            });
        }
    }

    public static void f(MaxAdListener maxAdListener, MaxAd maxAd) {
        o.f(maxAdListener, maxAd, false, false);
    }

    public static void f(final MaxAdListener maxAdListener, final MaxAd maxAd, boolean bl, boolean bl2) {
        if (maxAd != null && maxAdListener instanceof MaxRewardedAdListener) {
            AppLovinSdkUtils.runOnUiThread((boolean)bl2, (Runnable)new Runnable(){

                public void run() {
                    if (o.d(a)) {
                        try {
                            ((MaxRewardedAdListener)maxAdListener).onRewardedVideoCompleted(maxAd);
                            return;
                        }
                        catch (Throwable throwable) {
                            o.b("onRewardedVideoCompleted", throwable, a);
                            return;
                        }
                    }
                    ((MaxRewardedAdListener)maxAdListener).onRewardedVideoCompleted(maxAd);
                }
            });
        }
    }

    public static void g(MaxAdListener maxAdListener, MaxAd maxAd) {
        o.g(maxAdListener, maxAd, false, false);
    }

    public static void g(final MaxAdListener maxAdListener, final MaxAd maxAd, boolean bl, boolean bl2) {
        if (maxAd != null && maxAdListener instanceof MaxAdViewAdListener) {
            AppLovinSdkUtils.runOnUiThread((boolean)bl2, (Runnable)new Runnable(){

                public void run() {
                    if (o.d(a)) {
                        try {
                            ((MaxAdViewAdListener)maxAdListener).onAdExpanded(maxAd);
                            return;
                        }
                        catch (Throwable throwable) {
                            o.b("onAdExpanded", throwable, a);
                            return;
                        }
                    }
                    ((MaxAdViewAdListener)maxAdListener).onAdExpanded(maxAd);
                }
            });
        }
    }

    public static void h(MaxAdListener maxAdListener, MaxAd maxAd) {
        o.h(maxAdListener, maxAd, false, false);
    }

    public static void h(final MaxAdListener maxAdListener, final MaxAd maxAd, boolean bl, boolean bl2) {
        if (maxAd != null && maxAdListener instanceof MaxAdViewAdListener) {
            AppLovinSdkUtils.runOnUiThread((boolean)bl2, (Runnable)new Runnable(){

                public void run() {
                    if (o.d(a)) {
                        try {
                            ((MaxAdViewAdListener)maxAdListener).onAdCollapsed(maxAd);
                            return;
                        }
                        catch (Throwable throwable) {
                            o.b("onAdCollapsed", throwable, a);
                            return;
                        }
                    }
                    ((MaxAdViewAdListener)maxAdListener).onAdCollapsed(maxAd);
                }
            });
        }
    }

}


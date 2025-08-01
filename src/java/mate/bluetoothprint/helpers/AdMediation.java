/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.ActivityNotFoundException
 *  android.content.Context
 *  android.content.Intent
 *  android.content.res.Resources
 *  android.graphics.Color
 *  android.net.Uri
 *  android.os.Bundle
 *  android.os.Handler
 *  android.view.LayoutInflater
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.ViewParent
 *  android.widget.FrameLayout
 *  android.widget.FrameLayout$LayoutParams
 *  android.widget.LinearLayout
 *  android.widget.RelativeLayout
 *  android.widget.TextView
 *  androidx.multidex.MultiDexApplication
 *  com.applovin.mediation.MaxAd
 *  com.applovin.mediation.MaxAdFormat
 *  com.applovin.mediation.MaxAdListener
 *  com.applovin.mediation.MaxAdRevenueListener
 *  com.applovin.mediation.MaxAdViewAdListener
 *  com.applovin.mediation.MaxError
 *  com.applovin.mediation.ads.MaxAdView
 *  com.applovin.mediation.ads.MaxInterstitialAd
 *  com.applovin.mediation.nativeAds.MaxNativeAdListener
 *  com.applovin.mediation.nativeAds.MaxNativeAdLoader
 *  com.applovin.mediation.nativeAds.MaxNativeAdView
 *  com.applovin.sdk.AppLovinSdk
 *  com.applovin.sdk.AppLovinSdk$SdkInitializationListener
 *  com.applovin.sdk.AppLovinSdkUtils
 *  com.applovin.sdk.AppLovinSdkUtils$Size
 *  com.google.firebase.analytics.FirebaseAnalytics
 *  com.safedk.android.utils.Logger
 *  java.lang.CharSequence
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.util.concurrent.TimeUnit
 */
package mate.bluetoothprint.helpers;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.multidex.MultiDexApplication;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.ads.MaxAdView;
import com.applovin.mediation.ads.MaxInterstitialAd;
import com.applovin.mediation.nativeAds.MaxNativeAdListener;
import com.applovin.mediation.nativeAds.MaxNativeAdLoader;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.sdk.AppLovinPrivacySettings;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.applovin.sdk.AppLovinSdkUtils;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.safedk.android.utils.Logger;
import java.util.concurrent.TimeUnit;
import mate.bluetoothprint.interfaces.AdMed;

public class AdMediation
extends MultiDexApplication {
    static String TAG = "ADMD";
    static Activity activity;
    private static AdMed adMed;
    private static MaxAdView adaptiveBannerAd;
    static String adaptiveBannerId = "5d692832d300f79b";
    private static MaxAdView bannerAd;
    static String bannerId = "9e17f8e842a1d557";
    static boolean bannerRequested = false;
    static Context context;
    private static MaxInterstitialAd interstitialAd;
    static String interstitialAdId = "0cdcf37ddf9f17f3";
    static boolean interstitialRequested = false;
    static boolean isMRECAdReady = false;
    static boolean isNativeMediumAdReady = false;
    private static FirebaseAnalytics mFirebaseAnalytics;
    static MaxAdListener maxAdListener;
    private static MaxNativeAdView maxNativeAdView;
    static MaxAdView mrecAdView;
    static String mrecId = "530bdfaeda568412";
    static boolean nativeMRECAdClickLogged = false;
    private static int nativeMRECReattempt = 0;
    private static MaxAd nativeMediumAd;
    static String nativeMediumId = "3559c6cf75b0cc36";
    static boolean nativeMediumRequested = false;
    static RelativeLayout nativeMediumRlAdView;
    private static MaxAd nativeSmallAd;
    private static MaxNativeAdView nativeSmallAdView;
    static String nativeSmallId = "31d6b2a7f9e69f02";
    static boolean nativeSmallRequested;
    private static NSB nsb;
    private static int retryAttempt;
    static boolean sdkInitialized;

    static {
        maxAdListener = new MaxAdListener(){

            public void onAdClicked(MaxAd maxAd) {
            }

            public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
            }

            public void onAdDisplayed(MaxAd maxAd) {
                interstitialAd.loadAd();
            }

            public void onAdHidden(MaxAd maxAd) {
            }

            public void onAdLoadFailed(String string, MaxError maxError) {
            }

            public void onAdLoaded(MaxAd maxAd) {
                AdMediation.access$008();
                long l = TimeUnit.SECONDS.toMillis((long)Math.pow((double)2.0, (double)Math.min((int)6, (int)retryAttempt)));
                new Handler().postDelayed(new Runnable(){

                    public void run() {
                        interstitialAd.loadAd();
                    }
                }, l);
            }

        };
    }

    static /* synthetic */ int access$008() {
        int n = retryAttempt;
        retryAttempt = n + 1;
        return n;
    }

    public static void initialize(Activity activity, Context context, boolean bl) {
        AdMediation.context = context;
        AdMediation.activity = activity;
        AppLovinSdk.getInstance((Context)context).setMediationProvider("max");
        AppLovinSdk.initializeSdk((Context)AdMediation.context, (AppLovinSdk.SdkInitializationListener)new AppLovinSdk.SdkInitializationListener(){

            public void onSdkInitialized(AppLovinSdkConfiguration appLovinSdkConfiguration) {
                AdMediation.sdkInitialized = true;
                AppLovinPrivacySettings.setHasUserConsent(val$personalization, AdMediation.context);
                AppLovinPrivacySettings.setIsAgeRestrictedUser(false, AdMediation.context);
                if (AdMediation.nativeMediumRequested) {
                    AdMediation.loadNativeMediumAd();
                    AdMediation.nativeMediumRequested = false;
                }
                if (AdMediation.nativeSmallRequested) {
                    AdMediation.loadNativeSmallAd();
                    AdMediation.nativeSmallRequested = false;
                }
                if (AdMediation.bannerRequested) {
                    AdMediation.loadBannerAd();
                    AdMediation.bannerRequested = false;
                }
                if (AdMediation.interstitialRequested) {
                    AdMediation.loadInterstitialAd();
                    AdMediation.interstitialRequested = false;
                }
            }
        });
        nativeMRECAdClickLogged = false;
        mFirebaseAnalytics = FirebaseAnalytics.getInstance((Context)context);
    }

    public static boolean isInterstitialAdReady() {
        MaxInterstitialAd maxInterstitialAd = interstitialAd;
        if (maxInterstitialAd != null) {
            return maxInterstitialAd.isReady();
        }
        return false;
    }

    private static void loadAdaptiveBannerAd() {
        MaxAdView maxAdView = new MaxAdView(adaptiveBannerId, context);
        maxAdView.setListener(new MaxAdViewAdListener(){

            public void onAdClicked(MaxAd maxAd) {
            }

            public void onAdCollapsed(MaxAd maxAd) {
            }

            public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
            }

            public void onAdDisplayed(MaxAd maxAd) {
            }

            public void onAdExpanded(MaxAd maxAd) {
            }

            public void onAdHidden(MaxAd maxAd) {
            }

            public void onAdLoadFailed(String string, MaxError maxError) {
                AdMediation.loadBannerAd();
            }

            public void onAdLoaded(MaxAd maxAd) {
                adaptiveBannerAd = MaxAdView.this;
                if (nsb != null) {
                    nsb.retry();
                }
            }
        });
        int n = MaxAdFormat.BANNER.getAdaptiveSize(activity).getHeight();
        maxAdView.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, AppLovinSdkUtils.dpToPx((Context)context, (int)n)));
        maxAdView.setExtraParameter("adaptive_banner", "true");
        maxAdView.setLocalExtraParameter("adaptive_banner_width", (Object)400);
        maxAdView.setRevenueListener(new MaxAdRevenueListener(){

            public void onAdRevenuePaid(MaxAd maxAd) {
                double d = maxAd.getRevenue();
                mFirebaseAnalytics = FirebaseAnalytics.getInstance((Context)AdMediation.context);
                Bundle bundle = new Bundle();
                bundle.putString("ad_platform", "appLovin");
                bundle.putString("ad_source", maxAd.getNetworkName());
                bundle.putString("ad_format", maxAd.getFormat().getLabel());
                bundle.putString("ad_unit_name", maxAd.getAdUnitId());
                bundle.putDouble("value", d);
                bundle.putString("currency", "USD");
                mFirebaseAnalytics.logEvent("ad_impression", bundle);
            }
        });
        maxAdView.loadAd();
    }

    public static void loadBannerAd() {
        if (sdkInitialized) {
            MaxAdView maxAdView = new MaxAdView(bannerId, context);
            maxAdView.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, context.getResources().getDimensionPixelSize(2131165320)));
            maxAdView.setBackgroundColor(Color.parseColor((String)"#f2f2f2"));
            maxAdView.setListener(new MaxAdViewAdListener(){

                public void onAdClicked(MaxAd maxAd) {
                }

                public void onAdCollapsed(MaxAd maxAd) {
                }

                public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
                }

                public void onAdDisplayed(MaxAd maxAd) {
                }

                public void onAdExpanded(MaxAd maxAd) {
                }

                public void onAdHidden(MaxAd maxAd) {
                }

                public void onAdLoadFailed(String string, MaxError maxError) {
                }

                public void onAdLoaded(MaxAd maxAd) {
                    bannerAd = MaxAdView.this;
                    if (nsb != null) {
                        nsb.retry();
                    }
                }
            });
            maxAdView.setRevenueListener(new MaxAdRevenueListener(){

                public void onAdRevenuePaid(MaxAd maxAd) {
                    double d = maxAd.getRevenue();
                    mFirebaseAnalytics = FirebaseAnalytics.getInstance((Context)AdMediation.context);
                    Bundle bundle = new Bundle();
                    bundle.putString("ad_platform", "appLovin");
                    bundle.putString("ad_source", maxAd.getNetworkName());
                    bundle.putString("ad_format", maxAd.getFormat().getLabel());
                    bundle.putString("ad_unit_name", maxAd.getAdUnitId());
                    bundle.putDouble("value", d);
                    bundle.putString("currency", "USD");
                    mFirebaseAnalytics.logEvent("ad_impression", bundle);
                }
            });
            maxAdView.loadAd();
            return;
        }
        bannerRequested = true;
    }

    public static void loadInterstitialAd() {
        if (interstitialAd == null && sdkInitialized) {
            MaxInterstitialAd maxInterstitialAd;
            interstitialAd = maxInterstitialAd = new MaxInterstitialAd(interstitialAdId, activity);
            maxInterstitialAd.setListener(maxAdListener);
            interstitialAd.setRevenueListener(new MaxAdRevenueListener(){

                public void onAdRevenuePaid(MaxAd maxAd) {
                    double d = maxAd.getRevenue();
                    mFirebaseAnalytics = FirebaseAnalytics.getInstance((Context)AdMediation.context);
                    Bundle bundle = new Bundle();
                    bundle.putString("ad_platform", "appLovin");
                    bundle.putString("ad_source", maxAd.getNetworkName());
                    bundle.putString("ad_format", maxAd.getFormat().getLabel());
                    bundle.putString("ad_unit_name", maxAd.getAdUnitId());
                    bundle.putDouble("value", d);
                    bundle.putString("currency", "USD");
                    mFirebaseAnalytics.logEvent("ad_impression", bundle);
                }
            });
            interstitialAd.loadAd();
        }
        if (!sdkInitialized) {
            interstitialRequested = true;
        }
    }

    public static void loadMRECAd() {
        MaxAdView maxAdView;
        if (nativeMRECReattempt == 3) {
            adMed = null;
            return;
        }
        mrecAdView = maxAdView = new MaxAdView(mrecId, MaxAdFormat.MREC, context);
        maxAdView.setListener(new MaxAdViewAdListener(){

            public void onAdClicked(MaxAd maxAd) {
                if (!AdMediation.nativeMRECAdClickLogged) {
                    AdMediation.nativeMRECAdClickLogged = true;
                    mFirebaseAnalytics.logEvent("nativemrec_adclick", null);
                }
            }

            public void onAdCollapsed(MaxAd maxAd) {
            }

            public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
            }

            public void onAdDisplayed(MaxAd maxAd) {
            }

            public void onAdExpanded(MaxAd maxAd) {
            }

            public void onAdHidden(MaxAd maxAd) {
            }

            public void onAdLoadFailed(String string, MaxError maxError) {
                if (adMed != null && nativeMRECReattempt < 3) {
                    adMed.retryNativeMediumAd();
                }
                nativeMRECReattempt = 2;
            }

            public void onAdLoaded(MaxAd maxAd) {
                AdMediation.isMRECAdReady = true;
                if (AdMediation.nativeMediumRlAdView != null && !AdMediation.isNativeMediumAdReady) {
                    ViewGroup viewGroup = (ViewGroup)AdMediation.mrecAdView.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView((View)AdMediation.mrecAdView);
                    }
                    AdMediation.nativeMediumRlAdView.removeAllViews();
                    AdMediation.nativeMediumRlAdView.addView((View)AdMediation.mrecAdView);
                }
                if (adMed != null && nativeMRECReattempt < 3 && !AdMediation.isNativeMediumAdReady) {
                    adMed.retryNativeMediumAd();
                }
                nativeMRECReattempt = 1;
            }
        });
        int n = AppLovinSdkUtils.dpToPx((Context)context, (int)300);
        int n2 = AppLovinSdkUtils.dpToPx((Context)context, (int)250);
        mrecAdView.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(n, n2));
        mrecAdView.setBackgroundColor(Color.parseColor((String)"#f2f2f2"));
        mrecAdView.loadAd();
        int n3 = nativeMRECReattempt;
        if (n3 == 1 || n3 == 2) {
            nativeMRECReattempt = 3;
        }
    }

    public static void loadNativeMediumAd() {
        if (sdkInitialized) {
            MaxNativeAdLoader maxNativeAdLoader = new MaxNativeAdLoader(nativeMediumId, context);
            maxNativeAdLoader.setNativeAdListener(new MaxNativeAdListener(){

                public void onNativeAdClicked(MaxAd maxAd) {
                    if (!AdMediation.nativeMRECAdClickLogged) {
                        AdMediation.nativeMRECAdClickLogged = true;
                        mFirebaseAnalytics.logEvent("nativemrec_adclick", null);
                    }
                }

                public void onNativeAdLoadFailed(String string, MaxError maxError) {
                    if (nativeMRECReattempt < 3) {
                        AdMediation.loadMRECAd();
                    }
                }

                public void onNativeAdLoaded(MaxNativeAdView maxNativeAdView, MaxAd maxAd) {
                    if (nativeMediumAd != null) {
                        MaxNativeAdLoader.this.destroy(nativeMediumAd);
                    }
                    nativeMediumAd = maxAd;
                    AdMediation.maxNativeAdView = maxNativeAdView;
                    AdMediation.isNativeMediumAdReady = true;
                    if (AdMediation.nativeMediumRlAdView != null) {
                        maxNativeAdView.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(AdMediation.context.getResources().getDimensionPixelSize(2131165739), AdMediation.context.getResources().getDimensionPixelSize(2131165738)));
                        AdMediation.nativeMediumRlAdView.removeAllViews();
                        AdMediation.nativeMediumRlAdView.addView((View)maxNativeAdView);
                        nativeMRECReattempt = 3;
                    }
                }
            });
            maxNativeAdLoader.setRevenueListener(new MaxAdRevenueListener(){

                public void onAdRevenuePaid(MaxAd maxAd) {
                    double d = maxAd.getRevenue();
                    mFirebaseAnalytics = FirebaseAnalytics.getInstance((Context)AdMediation.context);
                    Bundle bundle = new Bundle();
                    bundle.putString("ad_platform", "appLovin");
                    bundle.putString("ad_source", maxAd.getNetworkName());
                    bundle.putString("ad_format", maxAd.getFormat().getLabel());
                    bundle.putString("ad_unit_name", maxAd.getAdUnitId());
                    bundle.putDouble("value", d);
                    bundle.putString("currency", "USD");
                    mFirebaseAnalytics.logEvent("ad_impression", bundle);
                }
            });
            maxNativeAdLoader.loadAd();
            return;
        }
        nativeMediumRequested = true;
    }

    public static void loadNativeSmallAd() {
        if (sdkInitialized) {
            MaxNativeAdLoader maxNativeAdLoader = new MaxNativeAdLoader(nativeSmallId, context);
            maxNativeAdLoader.setNativeAdListener(new MaxNativeAdListener(){

                public void onNativeAdClicked(MaxAd maxAd) {
                }

                public void onNativeAdLoadFailed(String string, MaxError maxError) {
                    AdMediation.loadAdaptiveBannerAd();
                }

                public void onNativeAdLoaded(MaxNativeAdView maxNativeAdView, MaxAd maxAd) {
                    if (nativeSmallAd != null) {
                        MaxNativeAdLoader.this.destroy(nativeSmallAd);
                    }
                    nativeSmallAd = maxAd;
                    maxNativeAdView.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(-1, AdMediation.context.getResources().getDimensionPixelSize(2131165737)));
                    nativeSmallAdView = maxNativeAdView;
                    if (nsb != null) {
                        nsb.retry();
                    }
                }
            });
            maxNativeAdLoader.setRevenueListener(new MaxAdRevenueListener(){

                public void onAdRevenuePaid(MaxAd maxAd) {
                    double d = maxAd.getRevenue();
                    mFirebaseAnalytics = FirebaseAnalytics.getInstance((Context)AdMediation.context);
                    Bundle bundle = new Bundle();
                    bundle.putString("ad_platform", "appLovin");
                    bundle.putString("ad_source", maxAd.getNetworkName());
                    bundle.putString("ad_format", maxAd.getFormat().getLabel());
                    bundle.putString("ad_unit_name", maxAd.getAdUnitId());
                    bundle.putDouble("value", d);
                    bundle.putString("currency", "USD");
                    mFirebaseAnalytics.logEvent("ad_impression", bundle);
                }
            });
            maxNativeAdLoader.loadAd();
            return;
        }
        nativeSmallRequested = true;
    }

    public static void setBillingAd(RelativeLayout relativeLayout) {
        Context context;
        if (relativeLayout != null && (context = AdMediation.context) != null && activity != null) {
            LinearLayout linearLayout = (LinearLayout)LayoutInflater.from((Context)context).inflate(2131558477, (ViewGroup)relativeLayout, false);
            relativeLayout.removeAllViews();
            relativeLayout.addView((View)linearLayout);
            relativeLayout.setVisibility(0);
            ((TextView)linearLayout.findViewById(2131361869)).setText((CharSequence)"Free Retail & Restaurant Billing App");
            ((TextView)linearLayout.findViewById(2131363149)).setText((CharSequence)"Make Billing along with fully customizable thermal printer templates");
            ((LinearLayout)linearLayout.findViewById(2131361867)).setOnClickListener(new View.OnClickListener(){

                public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity activity, Intent intent) {
                    Logger.d((String)"SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
                    if (intent == null) {
                        return;
                    }
                    activity.startActivity(intent);
                }

                public void onClick(View view) {
                    try {
                        10.safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(AdMediation.activity, new Intent("android.intent.action.VIEW", Uri.parse((String)"market://details?id=com.billing.system&referrer=utm_source%3Dappad%26utm_medium%3Dbprint_ad")));
                        return;
                    }
                    catch (ActivityNotFoundException activityNotFoundException) {
                        10.safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(AdMediation.activity, new Intent("android.intent.action.VIEW", Uri.parse((String)"https://play.google.com/store/apps/details?id=com.billing.system&referrer=utm_source%3Dappad%26utm_medium%3Dbprint_ad")));
                        return;
                    }
                }
            });
        }
    }

    public static void setInterface(AdMed adMed) {
        AdMediation.adMed = adMed;
    }

    public static void showInterstitialAd() {
        MaxInterstitialAd maxInterstitialAd = interstitialAd;
        if (maxInterstitialAd != null && maxInterstitialAd.isReady()) {
            interstitialAd.showAd();
        }
    }

    public static void showNativeMediumMRECAd(RelativeLayout relativeLayout) {
        if (isNativeMediumAdReady) {
            ViewGroup viewGroup = (ViewGroup)maxNativeAdView.getParent();
            if (viewGroup != null) {
                viewGroup.removeView((View)maxNativeAdView);
            }
            int n = context.getResources().getDimensionPixelSize(2131165739);
            int n2 = context.getResources().getDimensionPixelSize(2131165738);
            maxNativeAdView.setLayoutParams((ViewGroup.LayoutParams)new FrameLayout.LayoutParams(n, n2));
            relativeLayout.removeAllViews();
            relativeLayout.addView((View)maxNativeAdView);
            return;
        }
        if (isMRECAdReady) {
            ViewGroup viewGroup = (ViewGroup)mrecAdView.getParent();
            if (viewGroup != null) {
                viewGroup.removeView((View)mrecAdView);
            }
            relativeLayout.removeAllViews();
            relativeLayout.addView((View)mrecAdView);
            return;
        }
        nativeMediumRlAdView = relativeLayout;
        AdMediation.setBillingAd(relativeLayout);
    }

    public static void showNativeSmallAd(RelativeLayout relativeLayout, NSB nSB) {
        MaxNativeAdView maxNativeAdView = nativeSmallAdView;
        if (maxNativeAdView != null) {
            ViewGroup viewGroup = (ViewGroup)maxNativeAdView.getParent();
            if (viewGroup != null) {
                viewGroup.removeView((View)nativeSmallAdView);
            }
            relativeLayout.removeAllViews();
            relativeLayout.addView((View)nativeSmallAdView);
            return;
        }
        MaxAdView maxAdView = adaptiveBannerAd;
        if (maxAdView != null) {
            ViewGroup viewGroup = (ViewGroup)maxAdView.getParent();
            if (viewGroup != null) {
                viewGroup.removeView((View)adaptiveBannerAd);
            }
            relativeLayout.removeAllViews();
            relativeLayout.addView((View)adaptiveBannerAd);
            return;
        }
        MaxAdView maxAdView2 = bannerAd;
        if (maxAdView2 != null) {
            ViewGroup viewGroup = (ViewGroup)maxAdView2.getParent();
            if (viewGroup != null) {
                viewGroup.removeView((View)bannerAd);
            }
            relativeLayout.removeAllViews();
            relativeLayout.addView((View)bannerAd);
            return;
        }
        if (nSB != null) {
            nsb = nSB;
        }
    }

    public static interface NSB {
        public void retry();
    }

}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.app.Application
 *  android.content.Context
 *  android.os.Bundle
 *  android.view.View
 *  com.applovin.mediation.MaxAdFormat
 *  com.applovin.mediation.adapter.MaxAdapter
 *  com.applovin.mediation.adapter.MaxAdapter$InitializationStatus
 *  com.applovin.mediation.adapter.MaxAdapter$OnCompletionListener
 *  com.applovin.mediation.adapter.MaxInterstitialAdapter
 *  com.applovin.mediation.adapter.MaxRewardedAdapter
 *  com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener
 *  com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener
 *  com.applovin.mediation.adapter.listeners.MaxSignalCollectionListener
 *  com.applovin.mediation.adapter.parameters.MaxAdapterParameters
 *  com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters
 *  com.applovin.mediation.adapter.parameters.MaxAdapterSignalCollectionParameters
 *  com.applovin.mediation.adapters.MediationAdapterRouter
 *  com.applovin.sdk.AppLovinSdk
 *  com.applovin.sdk.AppLovinSdkUtils
 *  com.ironsource.mediationsdk.ISBannerSize
 *  com.ironsource.mediationsdk.IronSource
 *  com.ironsource.mediationsdk.IronSource$AD_UNIT
 *  com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerLayout
 *  com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerListener
 *  com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener
 *  com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener
 *  com.ironsource.mediationsdk.logger.IronSourceError
 *  com.ironsource.mediationsdk.utils.IronSourceUtils
 *  dalvik.annotation.MethodParameters
 *  java.lang.Boolean
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.applovin.mediation.adapters;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.adapter.MaxAdViewAdapter;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.adapter.MaxInterstitialAdapter;
import com.applovin.mediation.adapter.MaxRewardedAdapter;
import com.applovin.mediation.adapter.MaxSignalProvider;
import com.applovin.mediation.adapter.listeners.MaxAdViewAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxRewardedAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxSignalCollectionListener;
import com.applovin.mediation.adapter.parameters.MaxAdapterInitializationParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterResponseParameters;
import com.applovin.mediation.adapter.parameters.MaxAdapterSignalCollectionParameters;
import com.applovin.mediation.adapters.MediationAdapterBase;
import com.applovin.mediation.adapters.MediationAdapterRouter;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerLayout;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerListener;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import dalvik.annotation.MethodParameters;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

public class IronSourceMediationAdapter
extends MediationAdapterBase
implements MaxSignalProvider,
MaxInterstitialAdapter,
MaxRewardedAdapter,
MaxAdViewAdapter {
    private static final AtomicBoolean INITIALIZED;
    private static final IronSourceRouter ROUTER;
    private ISDemandOnlyBannerLayout adView;
    private String mRouterPlacementIdentifier;

    static {
        ROUTER = new IronSourceRouter();
        INITIALIZED = new AtomicBoolean();
    }

    @MethodParameters(accessFlags={16}, names={"sdk"})
    public IronSourceMediationAdapter(AppLovinSdk appLovinSdk) {
        super(appLovinSdk);
    }

    @MethodParameters(accessFlags={16}, names={"parameters"})
    private IronSource.AD_UNIT[] getAdFormatsToInitialize(MaxAdapterInitializationParameters maxAdapterInitializationParameters) {
        ArrayList arrayList = maxAdapterInitializationParameters.getServerParameters().getStringArrayList("init_ad_formats");
        if (arrayList != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            if (arrayList.contains((Object)"inter")) {
                arrayList2.add((Object)IronSource.AD_UNIT.INTERSTITIAL);
            }
            if (arrayList.contains((Object)"rewarded")) {
                arrayList2.add((Object)IronSource.AD_UNIT.REWARDED_VIDEO);
            }
            if (arrayList.contains((Object)"banner")) {
                arrayList2.add((Object)IronSource.AD_UNIT.BANNER);
            }
            return (IronSource.AD_UNIT[])arrayList2.toArray((Object[])new IronSource.AD_UNIT[arrayList2.size()]);
        }
        IronSource.AD_UNIT[] arraD_UNIT = new IronSource.AD_UNIT[]{IronSource.AD_UNIT.INTERSTITIAL, IronSource.AD_UNIT.REWARDED_VIDEO, IronSource.AD_UNIT.BANNER};
        return arraD_UNIT;
    }

    @MethodParameters(accessFlags={0}, names={"activity"})
    private Context getContext(Activity activity) {
        if (activity != null) {
            return activity.getApplicationContext();
        }
        return this.getApplicationContext();
    }

    @MethodParameters(accessFlags={16}, names={"parameters"})
    private void setPrivacySettings(MaxAdapterParameters maxAdapterParameters) {
        Boolean bl = maxAdapterParameters.hasUserConsent();
        if (bl != null) {
            IronSource.setConsent((boolean)bl);
        }
    }

    @MethodParameters(accessFlags={16}, names={"adFormat"})
    private ISBannerSize toISBannerSize(MaxAdFormat maxAdFormat) {
        if (maxAdFormat == MaxAdFormat.BANNER) {
            return ISBannerSize.BANNER;
        }
        if (maxAdFormat == MaxAdFormat.LEADER) {
            return ISBannerSize.LARGE;
        }
        if (maxAdFormat == MaxAdFormat.MREC) {
            return ISBannerSize.RECTANGLE;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Invalid ad format: ");
        stringBuilder.append((Object)maxAdFormat);
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    @MethodParameters(accessFlags={16, 16, 16}, names={"parameters", "activity", "callback"})
    @Override
    public void collectSignal(MaxAdapterSignalCollectionParameters maxAdapterSignalCollectionParameters, Activity activity, MaxSignalCollectionListener maxSignalCollectionListener) {
        this.log("Collecting signal...");
        this.setPrivacySettings((MaxAdapterParameters)maxAdapterSignalCollectionParameters);
        maxSignalCollectionListener.onSignalCollected(IronSource.getISDemandOnlyBiddingData((Context)this.getContext(activity)));
    }

    public String getAdapterVersion() {
        return "7.5.2.0.0";
    }

    public String getSdkVersion() {
        return IronSourceUtils.getSDKVersion();
    }

    @MethodParameters(accessFlags={16, 16, 16}, names={"parameters", "activity", "onCompletionListener"})
    public void initialize(MaxAdapterInitializationParameters maxAdapterInitializationParameters, Activity activity, MaxAdapter.OnCompletionListener onCompletionListener) {
        if (INITIALIZED.compareAndSet(false, true)) {
            Boolean bl;
            String string2 = maxAdapterInitializationParameters.getServerParameters().getString("app_key");
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Initializing IronSource SDK with app key: ");
            stringBuilder.append(string2);
            stringBuilder.append("...");
            this.log(stringBuilder.toString());
            if (maxAdapterInitializationParameters.getServerParameters().getBoolean("set_mediation_identifier")) {
                IronSource.setMediationType((String)IronSourceMediationAdapter.mediationTag());
            }
            this.setPrivacySettings(maxAdapterInitializationParameters);
            Boolean bl2 = maxAdapterInitializationParameters.isDoNotSell();
            if (bl2 != null) {
                IronSource.setMetaData((String)"do_not_sell", (String)Boolean.toString((boolean)bl2));
            }
            if ((bl = maxAdapterInitializationParameters.isAgeRestrictedUser()) != null) {
                IronSource.setMetaData((String)"is_deviceid_optout", (String)Boolean.toString((boolean)bl));
                IronSource.setMetaData((String)"is_child_directed", (String)Boolean.toString((boolean)bl));
            }
            IronSource.setAdaptersDebug((boolean)maxAdapterInitializationParameters.isTesting());
            IronSourceRouter ironSourceRouter = ROUTER;
            IronSource.setISDemandOnlyInterstitialListener((ISDemandOnlyInterstitialListener)ironSourceRouter);
            IronSource.setISDemandOnlyRewardedVideoListener((ISDemandOnlyRewardedVideoListener)ironSourceRouter);
            Application application = activity != null ? activity.getApplication() : (Application)this.getApplicationContext();
            IronSource.initISDemandOnly((Context)application, (String)string2, (IronSource.AD_UNIT[])this.getAdFormatsToInitialize(maxAdapterInitializationParameters));
        }
        onCompletionListener.onCompletion(MaxAdapter.InitializationStatus.DOES_NOT_APPLY, null);
    }

    @MethodParameters(accessFlags={16, 16, 16, 16}, names={"parameters", "adFormat", "activity", "listener"})
    @Override
    public void loadAdViewAd(MaxAdapterResponseParameters maxAdapterResponseParameters, MaxAdFormat maxAdFormat, Activity activity, MaxAdViewAdapterListener maxAdViewAdapterListener) {
        ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout;
        this.setPrivacySettings((MaxAdapterParameters)maxAdapterResponseParameters);
        String string2 = maxAdapterResponseParameters.getBidResponse();
        boolean bl = AppLovinSdkUtils.isValidString((String)string2);
        String string3 = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Loading ");
        String string4 = bl ? "bidding " : "";
        stringBuilder.append(string4);
        stringBuilder.append(maxAdFormat.getLabel());
        stringBuilder.append(" ad for instance ID: ");
        stringBuilder.append(string3);
        this.log(stringBuilder.toString());
        this.adView = iSDemandOnlyBannerLayout = IronSource.createBannerForDemandOnly((Activity)activity, (ISBannerSize)this.toISBannerSize(maxAdFormat));
        iSDemandOnlyBannerLayout.setBannerDemandOnlyListener((ISDemandOnlyBannerListener)new AdViewListener(maxAdViewAdapterListener));
        if (bl) {
            IronSource.loadISDemandOnlyBannerWithAdm((Activity)activity, (ISDemandOnlyBannerLayout)this.adView, (String)string3, (String)string2);
            return;
        }
        IronSource.loadISDemandOnlyBanner((Activity)activity, (ISDemandOnlyBannerLayout)this.adView, (String)string3);
    }

    @MethodParameters(accessFlags={16, 16, 16}, names={"parameters", "activity", "listener"})
    public void loadInterstitialAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, MaxInterstitialAdapterListener maxInterstitialAdapterListener) {
        String string2;
        this.setPrivacySettings((MaxAdapterParameters)maxAdapterResponseParameters);
        String string3 = maxAdapterResponseParameters.getBidResponse();
        boolean bl = AppLovinSdkUtils.isValidString((String)string3);
        String string4 = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Loading ironSource ");
        String string5 = bl ? "bidding " : "";
        stringBuilder.append(string5);
        stringBuilder.append("interstitial for instance ID: ");
        stringBuilder.append(string4);
        this.log(stringBuilder.toString());
        this.mRouterPlacementIdentifier = string2 = IronSourceRouter.getInterstitialRouterIdentifier(string4);
        IronSourceRouter ironSourceRouter = ROUTER;
        ironSourceRouter.addInterstitialAdapter((MaxAdapter)this, maxInterstitialAdapterListener, string2);
        if (bl) {
            IronSource.loadISDemandOnlyInterstitialWithAdm((Activity)activity, (String)string4, (String)string3);
            return;
        }
        if (IronSource.isISDemandOnlyInterstitialReady((String)string4)) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Ad is available already for instance ID: ");
            stringBuilder2.append(string4);
            this.log(stringBuilder2.toString());
            ironSourceRouter.onAdLoaded(this.mRouterPlacementIdentifier);
            return;
        }
        IronSource.loadISDemandOnlyInterstitial((Activity)activity, (String)string4);
    }

    @MethodParameters(accessFlags={16, 16, 16}, names={"parameters", "activity", "listener"})
    public void loadRewardedAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, MaxRewardedAdapterListener maxRewardedAdapterListener) {
        String string2;
        this.setPrivacySettings((MaxAdapterParameters)maxAdapterResponseParameters);
        String string3 = maxAdapterResponseParameters.getBidResponse();
        boolean bl = AppLovinSdkUtils.isValidString((String)string3);
        String string4 = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Loading ironSource ");
        String string5 = bl ? "bidding " : "";
        stringBuilder.append(string5);
        stringBuilder.append("rewarded for instance ID: ");
        stringBuilder.append(string4);
        this.log(stringBuilder.toString());
        this.mRouterPlacementIdentifier = string2 = IronSourceRouter.getRewardedVideoRouterIdentifier(string4);
        IronSourceRouter ironSourceRouter = ROUTER;
        ironSourceRouter.addRewardedAdapter((MaxAdapter)this, maxRewardedAdapterListener, string2);
        if (bl) {
            IronSource.loadISDemandOnlyRewardedVideoWithAdm((Activity)activity, (String)string4, (String)string3);
            return;
        }
        if (IronSource.isISDemandOnlyRewardedVideoAvailable((String)string4)) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Ad is available already for instance ID: ");
            stringBuilder2.append(string4);
            this.log(stringBuilder2.toString());
            ironSourceRouter.onAdLoaded(this.mRouterPlacementIdentifier);
            return;
        }
        IronSource.loadISDemandOnlyRewardedVideo((Activity)activity, (String)string4);
    }

    public void onDestroy() {
        ROUTER.removeAdapter((MaxAdapter)this, this.mRouterPlacementIdentifier);
    }

    @MethodParameters(accessFlags={16, 16, 16}, names={"parameters", "activity", "listener"})
    public void showInterstitialAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, MaxInterstitialAdapterListener maxInterstitialAdapterListener) {
        String string2 = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Showing ironSource interstitial for instance ID: ");
        stringBuilder.append(string2);
        this.log(stringBuilder.toString());
        IronSourceRouter ironSourceRouter = ROUTER;
        ironSourceRouter.addShowingAdapter((MaxAdapter)this);
        if (IronSource.isISDemandOnlyInterstitialReady((String)string2)) {
            IronSource.showISDemandOnlyInterstitial((String)string2);
            return;
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("Unable to show ironSource interstitial - no ad loaded for instance ID: ");
        stringBuilder2.append(string2);
        this.log(stringBuilder2.toString());
        ironSourceRouter.onAdDisplayFailed(IronSourceRouter.getInterstitialRouterIdentifier(string2), new MaxAdapterError(-4205, "Ad Display Failed", 0, "Interstitial ad not ready"));
    }

    @MethodParameters(accessFlags={16, 16, 16}, names={"parameters", "activity", "listener"})
    public void showRewardedAd(MaxAdapterResponseParameters maxAdapterResponseParameters, Activity activity, MaxRewardedAdapterListener maxRewardedAdapterListener) {
        String string2 = maxAdapterResponseParameters.getThirdPartyAdPlacementId();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Showing ironSource rewarded for instance ID: ");
        stringBuilder.append(string2);
        this.log(stringBuilder.toString());
        IronSourceRouter ironSourceRouter = ROUTER;
        ironSourceRouter.addShowingAdapter((MaxAdapter)this);
        if (IronSource.isISDemandOnlyRewardedVideoAvailable((String)string2)) {
            this.configureReward(maxAdapterResponseParameters);
            IronSource.showISDemandOnlyRewardedVideo((String)string2);
            return;
        }
        this.log("Unable to show ironSource rewarded - no ad loaded...");
        ironSourceRouter.onAdDisplayFailed(IronSourceRouter.getRewardedVideoRouterIdentifier(string2), new MaxAdapterError(-4205, "Ad Display Failed", 0, "Rewarded ad not ready"));
    }

    private class AdViewListener
    implements ISDemandOnlyBannerListener {
        private final MaxAdViewAdapterListener listener;

        @MethodParameters(accessFlags={4112, 16}, names={"this$0", "listener"})
        AdViewListener(MaxAdViewAdapterListener maxAdViewAdapterListener) {
            this.listener = maxAdViewAdapterListener;
        }

        @MethodParameters(accessFlags={0}, names={"instanceId"})
        public void onBannerAdClicked(String string2) {
            IronSourceMediationAdapter ironSourceMediationAdapter = IronSourceMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("AdView ad clicked for instance ID: ");
            stringBuilder.append(string2);
            ironSourceMediationAdapter.log(stringBuilder.toString());
            this.listener.onAdViewAdClicked();
        }

        @MethodParameters(accessFlags={0}, names={"instanceId"})
        public void onBannerAdLeftApplication(String string2) {
            IronSourceMediationAdapter ironSourceMediationAdapter = IronSourceMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("AdView ad left application for instance ID: ");
            stringBuilder.append(string2);
            ironSourceMediationAdapter.log(stringBuilder.toString());
        }

        @MethodParameters(accessFlags={0, 0}, names={"instanceId", "ironSourceError"})
        public void onBannerAdLoadFailed(String string2, IronSourceError ironSourceError) {
            MaxAdapterError maxAdapterError = IronSourceRouter.toMaxError(ironSourceError);
            IronSourceMediationAdapter ironSourceMediationAdapter = IronSourceMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("AdView ad failed to load for instance ID: ");
            stringBuilder.append(string2);
            stringBuilder.append(" with error: ");
            stringBuilder.append((Object)maxAdapterError);
            ironSourceMediationAdapter.log(stringBuilder.toString());
            this.listener.onAdViewAdLoadFailed(maxAdapterError);
        }

        @MethodParameters(accessFlags={16}, names={"instanceId"})
        public void onBannerAdLoaded(String string2) {
            IronSourceMediationAdapter ironSourceMediationAdapter = IronSourceMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("AdView loaded for instance ID: ");
            stringBuilder.append(string2);
            ironSourceMediationAdapter.log(stringBuilder.toString());
            this.listener.onAdViewAdLoaded((View)IronSourceMediationAdapter.this.adView);
        }

        @MethodParameters(accessFlags={0}, names={"instanceId"})
        public void onBannerAdShown(String string2) {
            IronSourceMediationAdapter ironSourceMediationAdapter = IronSourceMediationAdapter.this;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("AdView ad displayed for instance ID: ");
            stringBuilder.append(string2);
            ironSourceMediationAdapter.log(stringBuilder.toString());
            this.listener.onAdViewAdDisplayed();
        }
    }

    private static class IronSourceRouter
    extends MediationAdapterRouter
    implements ISDemandOnlyInterstitialListener,
    ISDemandOnlyRewardedVideoListener {
        private boolean hasGrantedReward;

        private IronSourceRouter() {
        }

        @MethodParameters(accessFlags={16}, names={"instanceId"})
        private static String getInterstitialRouterIdentifier(String string2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append("-");
            stringBuilder.append(IronSource.AD_UNIT.INTERSTITIAL.toString());
            return stringBuilder.toString();
        }

        @MethodParameters(accessFlags={16}, names={"instanceId"})
        private static String getRewardedVideoRouterIdentifier(String string2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append("-");
            stringBuilder.append(IronSource.AD_UNIT.REWARDED_VIDEO.toString());
            return stringBuilder.toString();
        }

        /*
         * Exception decompiling
         */
        @MethodParameters(accessFlags={16}, names={"ironSourceError"})
        private static MaxAdapterError toMaxError(IronSourceError var0) {
            // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
            // org.benf.cfr.reader.util.ConfusedCFRException: Extractable last case doesn't follow previous
            // org.benf.cfr.reader.b.a.a.b.as.a(SwitchReplacer.java:478)
            // org.benf.cfr.reader.b.a.a.b.as.a(SwitchReplacer.java:61)
            // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:372)
            // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
            // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
            // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
            // org.benf.cfr.reader.entities.g.p(Method.java:396)
            // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
            // org.benf.cfr.reader.entities.d.c(ClassFile.java:773)
            // org.benf.cfr.reader.entities.d.e(ClassFile.java:870)
            // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
            // org.benf.cfr.reader.b.a(Driver.java:128)
            // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
            // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
            // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
            // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
            // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
            // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
            // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
            // java.lang.Thread.run(Thread.java:929)
            throw new IllegalStateException("Decompilation failed");
        }

        @MethodParameters(accessFlags={16, 16, 16}, names={"parameters", "activity", "onCompletionListener"})
        void initialize(MaxAdapterInitializationParameters maxAdapterInitializationParameters, Activity activity, MaxAdapter.OnCompletionListener onCompletionListener) {
        }

        @MethodParameters(accessFlags={16}, names={"instanceId"})
        public void onInterstitialAdClicked(String string2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Interstitial ad clicked for instance ID: ");
            stringBuilder.append(string2);
            this.log(stringBuilder.toString());
            this.onAdClicked(IronSourceRouter.getInterstitialRouterIdentifier(string2));
        }

        @MethodParameters(accessFlags={16}, names={"instanceId"})
        public void onInterstitialAdClosed(String string2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Interstitial ad closed for instance ID: ");
            stringBuilder.append(string2);
            this.log(stringBuilder.toString());
            this.onAdHidden(IronSourceRouter.getInterstitialRouterIdentifier(string2));
        }

        @MethodParameters(accessFlags={16, 16}, names={"instanceId", "ironSourceError"})
        public void onInterstitialAdLoadFailed(String string2, IronSourceError ironSourceError) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Interstitial ad failed to load for instance ID: ");
            stringBuilder.append(string2);
            stringBuilder.append(" with error: ");
            stringBuilder.append((Object)ironSourceError);
            this.log(stringBuilder.toString());
            this.onAdLoadFailed(IronSourceRouter.getInterstitialRouterIdentifier(string2), IronSourceRouter.toMaxError(ironSourceError));
        }

        @MethodParameters(accessFlags={16}, names={"instanceId"})
        public void onInterstitialAdOpened(String string2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Interstitial ad displayed for instance ID: ");
            stringBuilder.append(string2);
            this.log(stringBuilder.toString());
            this.onAdDisplayed(IronSourceRouter.getInterstitialRouterIdentifier(string2));
        }

        @MethodParameters(accessFlags={16}, names={"instanceId"})
        public void onInterstitialAdReady(String string2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Interstitial loaded for instance ID: ");
            stringBuilder.append(string2);
            this.log(stringBuilder.toString());
            this.onAdLoaded(IronSourceRouter.getInterstitialRouterIdentifier(string2));
        }

        @MethodParameters(accessFlags={16, 16}, names={"instanceId", "ironSourceError"})
        public void onInterstitialAdShowFailed(String string2, IronSourceError ironSourceError) {
            MaxAdapterError maxAdapterError = new MaxAdapterError(-4205, "Ad Display Failed", ironSourceError.getErrorCode(), ironSourceError.getErrorMessage());
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Interstitial ad failed to show for instance ID: ");
            stringBuilder.append(string2);
            stringBuilder.append(" with error: ");
            stringBuilder.append((Object)maxAdapterError);
            this.log(stringBuilder.toString());
            this.onAdDisplayFailed(IronSourceRouter.getInterstitialRouterIdentifier(string2), maxAdapterError);
        }

        @MethodParameters(accessFlags={16}, names={"instanceId"})
        public void onRewardedVideoAdClicked(String string2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Rewarded ad clicked for instance ID: ");
            stringBuilder.append(string2);
            this.log(stringBuilder.toString());
            this.onAdClicked(IronSourceRouter.getRewardedVideoRouterIdentifier(string2));
        }

        @MethodParameters(accessFlags={16}, names={"instanceId"})
        public void onRewardedVideoAdClosed(String string2) {
            String string3 = IronSourceRouter.getRewardedVideoRouterIdentifier(string2);
            if (this.hasGrantedReward || this.shouldAlwaysRewardUser(string3)) {
                MaxReward maxReward = this.getReward(string3);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Rewarded  ad rewarded user with reward: ");
                stringBuilder.append((Object)maxReward);
                stringBuilder.append(" for instance ID: ");
                stringBuilder.append(string2);
                this.log(stringBuilder.toString());
                this.onUserRewarded(string3, maxReward);
                this.hasGrantedReward = false;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Rewarded ad hidden for instance ID: ");
            stringBuilder.append(string2);
            this.log(stringBuilder.toString());
            this.onAdHidden(string3);
        }

        @MethodParameters(accessFlags={16, 16}, names={"instanceId", "ironSourceError"})
        public void onRewardedVideoAdLoadFailed(String string2, IronSourceError ironSourceError) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Rewarded ad failed to load for instance ID: ");
            stringBuilder.append(string2);
            this.log(stringBuilder.toString());
            this.onAdLoadFailed(IronSourceRouter.getRewardedVideoRouterIdentifier(string2), IronSourceRouter.toMaxError(ironSourceError));
        }

        @MethodParameters(accessFlags={16}, names={"instanceId"})
        public void onRewardedVideoAdLoadSuccess(String string2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Rewarded ad loaded for instance ID: ");
            stringBuilder.append(string2);
            this.log(stringBuilder.toString());
            this.onAdLoaded(IronSourceRouter.getRewardedVideoRouterIdentifier(string2));
        }

        @MethodParameters(accessFlags={16}, names={"instanceId"})
        public void onRewardedVideoAdOpened(String string2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Rewarded ad shown for instance ID: ");
            stringBuilder.append(string2);
            this.log(stringBuilder.toString());
            String string3 = IronSourceRouter.getRewardedVideoRouterIdentifier(string2);
            this.onAdDisplayed(string3);
            this.onRewardedAdVideoStarted(string3);
        }

        @MethodParameters(accessFlags={16}, names={"instanceId"})
        public void onRewardedVideoAdRewarded(String string2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Rewarded ad granted reward for instance ID: ");
            stringBuilder.append(string2);
            this.log(stringBuilder.toString());
            this.onRewardedAdVideoCompleted(IronSourceRouter.getRewardedVideoRouterIdentifier(string2));
            this.hasGrantedReward = true;
        }

        @MethodParameters(accessFlags={16, 16}, names={"instanceId", "ironSourceError"})
        public void onRewardedVideoAdShowFailed(String string2, IronSourceError ironSourceError) {
            MaxAdapterError maxAdapterError = new MaxAdapterError(-4205, "Ad Display Failed", ironSourceError.getErrorCode(), ironSourceError.getErrorMessage());
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Rewarded ad failed to show for instance ID: ");
            stringBuilder.append(string2);
            stringBuilder.append(" with error: ");
            stringBuilder.append((Object)maxAdapterError);
            this.log(stringBuilder.toString());
            this.onAdDisplayFailed(IronSourceRouter.getRewardedVideoRouterIdentifier(string2), maxAdapterError);
        }
    }

}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.vungle.ads.Ad
 *  com.vungle.ads.AdConfig
 *  com.vungle.ads.AnalyticsClient
 *  com.vungle.ads.BaseAd$
 *  com.vungle.ads.BaseAd$$ExternalSyntheticLambda0
 *  com.vungle.ads.BaseAd$$ExternalSyntheticLambda1
 *  com.vungle.ads.BaseAd$$ExternalSyntheticLambda2
 *  com.vungle.ads.BaseAd$adInternal
 *  com.vungle.ads.BaseAd$load
 *  com.vungle.ads.BaseAd$onAdLoaded
 *  com.vungle.ads.BaseAdListener
 *  com.vungle.ads.OneShotTimeIntervalMetric
 *  com.vungle.ads.TimeIntervalMetric
 *  com.vungle.ads.internal.AdInternal
 *  com.vungle.ads.internal.load.AdLoaderCallback
 *  com.vungle.ads.internal.model.AdPayload
 *  com.vungle.ads.internal.util.SuspendableTimer
 *  com.vungle.ads.internal.util.ThreadUtil
 *  java.lang.Boolean
 *  java.lang.Double
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.System
 *  kotlin.Lazy
 *  kotlin.LazyKt
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 */
package com.vungle.ads;

import android.content.Context;
import com.vungle.ads.Ad;
import com.vungle.ads.AdConfig;
import com.vungle.ads.AnalyticsClient;
import com.vungle.ads.BaseAd;
import com.vungle.ads.BaseAd$;
import com.vungle.ads.BaseAdListener;
import com.vungle.ads.OneShotTimeIntervalMetric;
import com.vungle.ads.TimeIntervalMetric;
import com.vungle.ads.VungleError;
import com.vungle.ads.internal.AdInternal;
import com.vungle.ads.internal.load.AdLoaderCallback;
import com.vungle.ads.internal.model.AdPayload;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.SuspendableTimer;
import com.vungle.ads.internal.util.ThreadUtil;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(d1={"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\r\u00105\u001a\u000206H\u0016\u00a2\u0006\u0002\u00107J\u0015\u00108\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\u0003H \u00a2\u0006\u0002\b9J\r\u0010:\u001a\u00020;H\u0000\u00a2\u0006\u0002\b<J\u0012\u0010=\u001a\u00020;2\b\u0010>\u001a\u0004\u0018\u00010\u0005H\u0016J\u0015\u0010?\u001a\u00020;2\u0006\u0010@\u001a\u00020AH\u0010\u00a2\u0006\u0002\bBJ\b\u0010C\u001a\u00020;H\u0002J\u001d\u0010D\u001a\u00020;2\u0006\u0010E\u001a\u00020\u00002\u0006\u0010F\u001a\u00020GH\u0010\u00a2\u0006\u0002\bHJ\u001f\u0010I\u001a\u00020;2\u0006\u0010E\u001a\u00020\u00002\b\u0010>\u001a\u0004\u0018\u00010\u0005H\u0010\u00a2\u0006\u0002\bJR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001b\u0010\u000b\u001a\u00020\f8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\"\u0010\u001a\u001a\u0004\u0018\u00010\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u001eX\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\"\u0010!\u001a\u0004\u0018\u00010\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001cR&\u0010#\u001a\u0004\u0018\u00010$8\u0000@\u0000X\u0081\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001cR\u001c\u0010,\u001a\u00020-8\u0000X\u0081\u0004\u00a2\u0006\u000e\n\u0000\u0012\u0004\b.\u0010&\u001a\u0004\b/\u00100R\u0014\u00101\u001a\u00020-X\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b2\u00100R\u0014\u00103\u001a\u00020-X\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b4\u00100\u00a8\u0006K"}, d2={"Lcom/vungle/ads/BaseAd;", "Lcom/vungle/ads/Ad;", "context", "Landroid/content/Context;", "placementId", "", "adConfig", "Lcom/vungle/ads/AdConfig;", "(Landroid/content/Context;Ljava/lang/String;Lcom/vungle/ads/AdConfig;)V", "getAdConfig", "()Lcom/vungle/ads/AdConfig;", "adInternal", "Lcom/vungle/ads/internal/AdInternal;", "getAdInternal", "()Lcom/vungle/ads/internal/AdInternal;", "adInternal$delegate", "Lkotlin/Lazy;", "adListener", "Lcom/vungle/ads/BaseAdListener;", "getAdListener", "()Lcom/vungle/ads/BaseAdListener;", "setAdListener", "(Lcom/vungle/ads/BaseAdListener;)V", "getContext", "()Landroid/content/Context;", "<set-?>", "creativeId", "getCreativeId", "()Ljava/lang/String;", "displayToClickMetric", "Lcom/vungle/ads/OneShotTimeIntervalMetric;", "getDisplayToClickMetric$vungle_ads_release", "()Lcom/vungle/ads/OneShotTimeIntervalMetric;", "eventId", "getEventId", "expirationMetricTimer", "Lcom/vungle/ads/internal/util/SuspendableTimer;", "getExpirationMetricTimer$vungle_ads_release$annotations", "()V", "getExpirationMetricTimer$vungle_ads_release", "()Lcom/vungle/ads/internal/util/SuspendableTimer;", "setExpirationMetricTimer$vungle_ads_release", "(Lcom/vungle/ads/internal/util/SuspendableTimer;)V", "getPlacementId", "requestToResponseMetric", "Lcom/vungle/ads/TimeIntervalMetric;", "getRequestToResponseMetric$vungle_ads_release$annotations", "getRequestToResponseMetric$vungle_ads_release", "()Lcom/vungle/ads/TimeIntervalMetric;", "responseToShowMetric", "getResponseToShowMetric$vungle_ads_release", "showToDisplayMetric", "getShowToDisplayMetric$vungle_ads_release", "canPlayAd", "", "()Ljava/lang/Boolean;", "constructAdInternal", "constructAdInternal$vungle_ads_release", "disableExpirationTimer", "", "disableExpirationTimer$vungle_ads_release", "load", "adMarkup", "onAdLoaded", "advertisement", "Lcom/vungle/ads/internal/model/AdPayload;", "onAdLoaded$vungle_ads_release", "onLoadEnd", "onLoadFailure", "baseAd", "vungleError", "Lcom/vungle/ads/VungleError;", "onLoadFailure$vungle_ads_release", "onLoadSuccess", "onLoadSuccess$vungle_ads_release", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
public abstract class BaseAd
implements Ad {
    private final AdConfig adConfig;
    private final Lazy adInternal$delegate;
    private BaseAdListener adListener;
    private final Context context;
    private String creativeId;
    private final OneShotTimeIntervalMetric displayToClickMetric;
    private String eventId;
    private SuspendableTimer expirationMetricTimer;
    private final String placementId;
    private final TimeIntervalMetric requestToResponseMetric;
    private final TimeIntervalMetric responseToShowMetric;
    private final TimeIntervalMetric showToDisplayMetric;

    public static /* synthetic */ void $r8$lambda$CDmmA_mwe1WJDBHbpIqfg0WUDQ4(BaseAd baseAd) {
        BaseAd.onLoadSuccess$lambda-1(baseAd);
    }

    public static /* synthetic */ void $r8$lambda$cohxW0yYp3afJwuAq6IhCNWIkCc(BaseAd baseAd, VungleError vungleError) {
        BaseAd.onLoadFailure$lambda-2(baseAd, vungleError);
    }

    public static /* synthetic */ void $r8$lambda$yGlE3G_UmLhNqgbE05OFxxwLV00(BaseAd baseAd) {
        BaseAd.onAdLoaded$lambda-0(baseAd);
    }

    public BaseAd(Context context, String string, AdConfig adConfig) {
        Intrinsics.checkNotNullParameter((Object)context, (String)"context");
        Intrinsics.checkNotNullParameter((Object)string, (String)"placementId");
        Intrinsics.checkNotNullParameter((Object)adConfig, (String)"adConfig");
        this.context = context;
        this.placementId = string;
        this.adConfig = adConfig;
        this.adInternal$delegate = LazyKt.lazy((Function0)((Function0)new Function0<AdInternal>(this){
            final /* synthetic */ BaseAd this$0;
            {
                this.this$0 = baseAd;
                super(0);
            }

            public final AdInternal invoke() {
                BaseAd baseAd = this.this$0;
                return baseAd.constructAdInternal$vungle_ads_release(baseAd.getContext());
            }
        }));
        this.requestToResponseMetric = new TimeIntervalMetric(Sdk.SDKMetric$SDKMetricType.AD_REQUEST_TO_RESPONSE_DURATION_MS);
        this.responseToShowMetric = new TimeIntervalMetric(Sdk.SDKMetric$SDKMetricType.AD_RESPONSE_TO_SHOW_DURATION_MS);
        this.showToDisplayMetric = new TimeIntervalMetric(Sdk.SDKMetric$SDKMetricType.AD_SHOW_TO_DISPLAY_DURATION_MS);
        this.displayToClickMetric = new OneShotTimeIntervalMetric(Sdk.SDKMetric$SDKMetricType.AD_DISPLAY_TO_CLICK_DURATION_MS);
    }

    public static /* synthetic */ void getExpirationMetricTimer$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getRequestToResponseMetric$vungle_ads_release$annotations() {
    }

    private static final void onAdLoaded$lambda-0(BaseAd baseAd) {
        Intrinsics.checkNotNullParameter((Object)baseAd, (String)"this$0");
        SuspendableTimer suspendableTimer = baseAd.expirationMetricTimer;
        if (suspendableTimer != null) {
            suspendableTimer.start();
        }
    }

    private final void onLoadEnd() {
        this.requestToResponseMetric.markEnd();
        AnalyticsClient.logMetric$vungle_ads_release$default((AnalyticsClient)AnalyticsClient.INSTANCE, (TimeIntervalMetric)this.requestToResponseMetric, (String)this.placementId, (String)this.creativeId, (String)this.eventId, null, (int)16, null);
        this.responseToShowMetric.markStart();
    }

    private static final void onLoadFailure$lambda-2(BaseAd baseAd, VungleError vungleError) {
        Intrinsics.checkNotNullParameter((Object)baseAd, (String)"this$0");
        Intrinsics.checkNotNullParameter((Object)((Object)vungleError), (String)"$vungleError");
        BaseAdListener baseAdListener = baseAd.adListener;
        if (baseAdListener != null) {
            baseAdListener.onAdFailedToLoad(baseAd, vungleError);
        }
    }

    private static final void onLoadSuccess$lambda-1(BaseAd baseAd) {
        Intrinsics.checkNotNullParameter((Object)baseAd, (String)"this$0");
        BaseAdListener baseAdListener = baseAd.adListener;
        if (baseAdListener != null) {
            baseAdListener.onAdLoaded(baseAd);
        }
    }

    public Boolean canPlayAd() {
        VungleError vungleError = AdInternal.canPlayAd$default((AdInternal)this.getAdInternal(), (boolean)false, (int)1, null);
        boolean bl = false;
        if (vungleError == null) {
            bl = true;
        }
        return bl;
    }

    public abstract AdInternal constructAdInternal$vungle_ads_release(Context var1);

    public final void disableExpirationTimer$vungle_ads_release() {
        SuspendableTimer suspendableTimer = this.expirationMetricTimer;
        if (suspendableTimer != null) {
            suspendableTimer.cancel();
        }
        this.expirationMetricTimer = null;
    }

    public final AdConfig getAdConfig() {
        return this.adConfig;
    }

    public final AdInternal getAdInternal() {
        return (AdInternal)this.adInternal$delegate.getValue();
    }

    public final BaseAdListener getAdListener() {
        return this.adListener;
    }

    public final Context getContext() {
        return this.context;
    }

    public final String getCreativeId() {
        return this.creativeId;
    }

    public final OneShotTimeIntervalMetric getDisplayToClickMetric$vungle_ads_release() {
        return this.displayToClickMetric;
    }

    public final String getEventId() {
        return this.eventId;
    }

    public final SuspendableTimer getExpirationMetricTimer$vungle_ads_release() {
        return this.expirationMetricTimer;
    }

    public final String getPlacementId() {
        return this.placementId;
    }

    public final TimeIntervalMetric getRequestToResponseMetric$vungle_ads_release() {
        return this.requestToResponseMetric;
    }

    public final TimeIntervalMetric getResponseToShowMetric$vungle_ads_release() {
        return this.responseToShowMetric;
    }

    public final TimeIntervalMetric getShowToDisplayMetric$vungle_ads_release() {
        return this.showToDisplayMetric;
    }

    public void load(String string) {
        this.requestToResponseMetric.markStart();
        this.getAdInternal().loadAd(this.placementId, string, new AdLoaderCallback(this, string){
            final /* synthetic */ String $adMarkup;
            final /* synthetic */ BaseAd this$0;
            {
                this.this$0 = baseAd;
                this.$adMarkup = string;
            }

            public void onFailure(VungleError vungleError) {
                Intrinsics.checkNotNullParameter((Object)((Object)vungleError), (String)"error");
                BaseAd baseAd = this.this$0;
                baseAd.onLoadFailure$vungle_ads_release(baseAd, vungleError);
            }

            public void onSuccess(AdPayload adPayload) {
                Intrinsics.checkNotNullParameter((Object)adPayload, (String)"advertisement");
                this.this$0.onAdLoaded$vungle_ads_release(adPayload);
                BaseAd baseAd = this.this$0;
                baseAd.onLoadSuccess$vungle_ads_release(baseAd, this.$adMarkup);
            }
        });
    }

    public void onAdLoaded$vungle_ads_release(AdPayload adPayload) {
        SuspendableTimer suspendableTimer;
        Intrinsics.checkNotNullParameter((Object)adPayload, (String)"advertisement");
        adPayload.setAdConfig(this.adConfig);
        this.creativeId = adPayload.getCreativeId();
        this.eventId = adPayload.eventId();
        double d = adPayload.getExpiry();
        double d2 = System.currentTimeMillis() / (long)1000;
        Double.isNaN((double)d);
        Double.isNaN((double)d2);
        this.expirationMetricTimer = suspendableTimer = new SuspendableTimer(d - d2, false, null, (Function0)new Function0<Unit>(this){
            final /* synthetic */ BaseAd this$0;
            {
                this.this$0 = baseAd;
                super(0);
            }

            public final void invoke() {
                OneShotTimeIntervalMetric oneShotTimeIntervalMetric = new OneShotTimeIntervalMetric(Sdk.SDKMetric$SDKMetricType.AD_EXPIRED_BEFORE_PLAY);
                AnalyticsClient.logMetric$vungle_ads_release$default((AnalyticsClient)AnalyticsClient.INSTANCE, (OneShotTimeIntervalMetric)oneShotTimeIntervalMetric, (String)this.this$0.getPlacementId(), (String)this.this$0.getCreativeId(), (String)this.this$0.getEventId(), null, (int)16, null);
            }
        }, 4, null);
        ThreadUtil.INSTANCE.runOnUiThread((Runnable)new $ExternalSyntheticLambda1(this));
    }

    public void onLoadFailure$vungle_ads_release(BaseAd baseAd, VungleError vungleError) {
        Intrinsics.checkNotNullParameter((Object)baseAd, (String)"baseAd");
        Intrinsics.checkNotNullParameter((Object)((Object)vungleError), (String)"vungleError");
        ThreadUtil.INSTANCE.runOnUiThread((Runnable)new $ExternalSyntheticLambda2(this, vungleError));
        this.onLoadEnd();
    }

    public void onLoadSuccess$vungle_ads_release(BaseAd baseAd, String string) {
        Intrinsics.checkNotNullParameter((Object)baseAd, (String)"baseAd");
        ThreadUtil.INSTANCE.runOnUiThread((Runnable)new $ExternalSyntheticLambda0(this));
        this.onLoadEnd();
    }

    public final void setAdListener(BaseAdListener baseAdListener) {
        this.adListener = baseAdListener;
    }

    public final void setExpirationMetricTimer$vungle_ads_release(SuspendableTimer suspendableTimer) {
        this.expirationMetricTimer = suspendableTimer;
    }
}


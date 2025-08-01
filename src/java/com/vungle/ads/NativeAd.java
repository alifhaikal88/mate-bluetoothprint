/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Application
 *  android.content.Context
 *  android.graphics.Bitmap
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.widget.FrameLayout
 *  android.widget.ImageView
 *  com.vungle.ads.AnalyticsClient
 *  com.vungle.ads.BaseAdListener
 *  com.vungle.ads.NativeAd$
 *  com.vungle.ads.NativeAd$$ExternalSyntheticLambda0
 *  com.vungle.ads.NativeAd$$ExternalSyntheticLambda1
 *  com.vungle.ads.NativeAd$$ExternalSyntheticLambda2
 *  com.vungle.ads.NativeAd$adPlayCallback
 *  com.vungle.ads.NativeAd$displayImage
 *  com.vungle.ads.NativeAd$imageLoader
 *  com.vungle.ads.NativeAd$impressionTracker
 *  com.vungle.ads.NativeAd$special$
 *  com.vungle.ads.NativeAd$special$$inlined
 *  com.vungle.ads.NativeAd$special$$inlined$inject
 *  com.vungle.ads.NativeAdOptionsView
 *  com.vungle.ads.TimeIntervalMetric
 *  com.vungle.ads.internal.AdInternal
 *  com.vungle.ads.internal.AdInternal$AdState
 *  com.vungle.ads.internal.executor.VungleThreadPoolExecutor
 *  com.vungle.ads.internal.model.AdPayload
 *  com.vungle.ads.internal.model.Placement
 *  com.vungle.ads.internal.presenter.NativeAdPresenter
 *  com.vungle.ads.internal.ui.WatermarkView
 *  com.vungle.ads.internal.util.ImageLoader
 *  dalvik.annotation.SourceDebugExtension
 *  java.lang.CharSequence
 *  java.lang.Double
 *  java.lang.Iterable
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.annotation.Annotation
 *  java.lang.annotation.Retention
 *  java.lang.annotation.RetentionPolicy
 *  java.util.Collection
 *  java.util.Iterator
 *  java.util.Map
 *  java.util.concurrent.Executor
 *  kotlin.Lazy
 *  kotlin.LazyKt
 *  kotlin.LazyThreadSafetyMode
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 */
package com.vungle.ads;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.vungle.ads.AdConfig;
import com.vungle.ads.AnalyticsClient;
import com.vungle.ads.BaseAd;
import com.vungle.ads.BaseAdListener;
import com.vungle.ads.InternalError;
import com.vungle.ads.NativeAd;
import com.vungle.ads.NativeAd$;
import com.vungle.ads.NativeAd$special$;
import com.vungle.ads.NativeAdInternal;
import com.vungle.ads.NativeAdOptionsView;
import com.vungle.ads.SingleValueMetric;
import com.vungle.ads.TimeIntervalMetric;
import com.vungle.ads.VungleError;
import com.vungle.ads.internal.AdInternal;
import com.vungle.ads.internal.ImpressionTracker;
import com.vungle.ads.internal.executor.Executors;
import com.vungle.ads.internal.executor.VungleThreadPoolExecutor;
import com.vungle.ads.internal.model.AdPayload;
import com.vungle.ads.internal.model.Placement;
import com.vungle.ads.internal.presenter.AdEventListener;
import com.vungle.ads.internal.presenter.AdPlayCallback;
import com.vungle.ads.internal.presenter.NativeAdPresenter;
import com.vungle.ads.internal.presenter.NativePresenterDelegate;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.ui.WatermarkView;
import com.vungle.ads.internal.ui.view.MediaView;
import com.vungle.ads.internal.util.ImageLoader;
import dalvik.annotation.SourceDebugExtension;
import java.lang.annotation.Annotation;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@SourceDebugExtension(value="SMAP\nNativeAd.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NativeAd.kt\ncom/vungle/ads/NativeAd\n+ 2 ServiceLocator.kt\ncom/vungle/ads/ServiceLocator$Companion\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,343:1\n179#2:344\n1851#3,2:345\n1851#3,2:347\n*S KotlinDebug\n*F\n+ 1 NativeAd.kt\ncom/vungle/ads/NativeAd\n*L\n49#1:344\n198#1:345,2\n253#1:347,2\n*E\n")
@Metadata(d1={"\u0000\u009d\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b*\u0001\u0019\u0018\u0000 U2\u00020\u0001:\u0002TUB\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006B\u001f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tJ\u0015\u00104\u001a\u0002052\u0006\u0010\u0002\u001a\u00020\u0003H\u0010\u00a2\u0006\u0002\b6J\u001c\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010\u00052\b\u0010:\u001a\u0004\u0018\u00010\rH\u0002J\u0006\u0010;\u001a\u00020\u0005J\u0006\u0010<\u001a\u00020\u0005J\u0006\u0010=\u001a\u00020\u0005J\r\u0010>\u001a\u0004\u0018\u00010?\u00a2\u0006\u0002\u0010@J\u0006\u0010A\u001a\u00020\u0005J\u0006\u0010B\u001a\u00020\u0005J\r\u0010C\u001a\u00020\u0005H\u0000\u00a2\u0006\u0002\bDJ\b\u0010E\u001a\u00020\u0005H\u0002J\r\u0010F\u001a\u00020\u0005H\u0000\u00a2\u0006\u0002\bGJ\r\u0010H\u001a\u00020\u0005H\u0000\u00a2\u0006\u0002\bIJ\u0006\u0010J\u001a\u00020KJ\u0015\u0010L\u001a\u0002082\u0006\u0010M\u001a\u00020NH\u0010\u00a2\u0006\u0002\bOJ0\u0010P\u001a\u0002082\u0006\u0010Q\u001a\u00020\u001c2\u0006\u0010R\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001eJ\u0006\u0010S\u001a\u000208R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R$\u0010\u000e\u001a\u00020\u000f8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u00020\u0019X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u001aR\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001b\u0010 \u001a\u00020!8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\"\u0010#R\u001b\u0010&\u001a\u00020'8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b*\u0010%\u001a\u0004\b(\u0010)R\u001b\u0010+\u001a\u00020,8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b/\u0010%\u001a\u0004\b-\u0010.R\u001c\u00100\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u000101X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000203X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006V"}, d2={"Lcom/vungle/ads/NativeAd;", "Lcom/vungle/ads/BaseAd;", "context", "Landroid/content/Context;", "placementId", "", "(Landroid/content/Context;Ljava/lang/String;)V", "adConfig", "Lcom/vungle/ads/AdConfig;", "(Landroid/content/Context;Ljava/lang/String;Lcom/vungle/ads/AdConfig;)V", "adContentView", "Lcom/vungle/ads/internal/ui/view/MediaView;", "adIconView", "Landroid/widget/ImageView;", "adOptionsPosition", "", "getAdOptionsPosition$annotations", "()V", "getAdOptionsPosition", "()I", "setAdOptionsPosition", "(I)V", "adOptionsView", "Lcom/vungle/ads/NativeAdOptionsView;", "adPlayCallback", "com/vungle/ads/NativeAd$adPlayCallback$1", "Lcom/vungle/ads/NativeAd$adPlayCallback$1;", "adRootView", "Landroid/widget/FrameLayout;", "clickableViews", "", "Landroid/view/View;", "executors", "Lcom/vungle/ads/internal/executor/Executors;", "getExecutors", "()Lcom/vungle/ads/internal/executor/Executors;", "executors$delegate", "Lkotlin/Lazy;", "imageLoader", "Lcom/vungle/ads/internal/util/ImageLoader;", "getImageLoader", "()Lcom/vungle/ads/internal/util/ImageLoader;", "imageLoader$delegate", "impressionTracker", "Lcom/vungle/ads/internal/ImpressionTracker;", "getImpressionTracker", "()Lcom/vungle/ads/internal/ImpressionTracker;", "impressionTracker$delegate", "nativeAdAssetMap", "", "presenter", "Lcom/vungle/ads/internal/presenter/NativeAdPresenter;", "constructAdInternal", "Lcom/vungle/ads/NativeAdInternal;", "constructAdInternal$vungle_ads_release", "displayImage", "", "path", "imageView", "getAdBodyText", "getAdCallToActionText", "getAdSponsoredText", "getAdStarRating", "", "()Ljava/lang/Double;", "getAdTitle", "getAppIcon", "getCtaUrl", "getCtaUrl$vungle_ads_release", "getMainImagePath", "getPrivacyIconUrl", "getPrivacyIconUrl$vungle_ads_release", "getPrivacyUrl", "getPrivacyUrl$vungle_ads_release", "hasCallToAction", "", "onAdLoaded", "advertisement", "Lcom/vungle/ads/internal/model/AdPayload;", "onAdLoaded$vungle_ads_release", "registerViewForInteraction", "rootView", "mediaView", "unregisterView", "AdOptionsPosition", "Companion", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class NativeAd
extends BaseAd {
    public static final int BOTTOM_LEFT = 2;
    public static final int BOTTOM_RIGHT = 3;
    public static final Companion Companion = new Companion(null);
    public static final int TOP_LEFT = 0;
    public static final int TOP_RIGHT = 1;
    private MediaView adContentView;
    private ImageView adIconView;
    private int adOptionsPosition;
    private NativeAdOptionsView adOptionsView;
    private final adPlayCallback.1 adPlayCallback;
    private FrameLayout adRootView;
    private Collection<? extends View> clickableViews;
    private final Lazy executors$delegate;
    private final Lazy imageLoader$delegate;
    private final Lazy impressionTracker$delegate;
    private Map<String, String> nativeAdAssetMap;
    private NativeAdPresenter presenter;

    public static /* synthetic */ void $r8$lambda$GJRsH3ou1ehFkdcmqnor_90IxHs(NativeAd nativeAd, View view) {
        NativeAd.registerViewForInteraction$lambda-3$lambda-2(nativeAd, view);
    }

    public static /* synthetic */ void $r8$lambda$N0BjwFJW14xv3b3ODbbKZYOYFfc(NativeAd nativeAd, View view) {
        NativeAd.registerViewForInteraction$lambda-4(nativeAd, view);
    }

    public static /* synthetic */ void $r8$lambda$WX_WoQFZXFRxq5kevmzTZCQjjPw(NativeAd nativeAd, View view) {
        NativeAd.registerViewForInteraction$lambda-1(nativeAd, view);
    }

    public NativeAd(Context context, String string2) {
        Intrinsics.checkNotNullParameter((Object)context, (String)"context");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"placementId");
        this(context, string2, new AdConfig());
        if (!(context instanceof Application)) {
            return;
        }
        throw new InternalError(-1000, "Activity context is required to create NativeAd instance.");
    }

    private NativeAd(Context context, String string2, AdConfig adConfig) {
        super(context, string2, adConfig);
        this.imageLoader$delegate = LazyKt.lazy((Function0)((Function0)new Function0<ImageLoader>(this){
            final /* synthetic */ NativeAd this$0;
            {
                this.this$0 = nativeAd;
                super(0);
            }

            public final ImageLoader invoke() {
                ImageLoader imageLoader2 = ImageLoader.Companion.getInstance();
                imageLoader2.init((Executor)NativeAd.access$getExecutors(this.this$0).getIoExecutor());
                return imageLoader2;
            }
        }));
        this.executors$delegate = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.SYNCHRONIZED, (Function0)((Function0)new Function0<Executors>(context){
            final /* synthetic */ Context $context;
            {
                this.$context = context;
                super(0);
            }

            public final Executors invoke() {
                return com.vungle.ads.ServiceLocator.Companion.getInstance(this.$context).getOrBuild$vungle_ads_release(Executors.class);
            }
        }));
        this.impressionTracker$delegate = LazyKt.lazy((Function0)((Function0)new Function0<ImpressionTracker>(context){
            final /* synthetic */ Context $context;
            {
                this.$context = context;
                super(0);
            }

            public final ImpressionTracker invoke() {
                return new ImpressionTracker(this.$context);
            }
        }));
        this.adOptionsPosition = 1;
        AdInternal adInternal2 = this.getAdInternal();
        Intrinsics.checkNotNull((Object)adInternal2, (String)"null cannot be cast to non-null type com.vungle.ads.internal.presenter.NativePresenterDelegate");
        this.presenter = new NativeAdPresenter(context, (NativePresenterDelegate)adInternal2, (Executor)this.getExecutors().getJobExecutor());
        this.adOptionsView = new NativeAdOptionsView(context);
        this.adPlayCallback = new AdPlayCallback(this, string2){
            final /* synthetic */ String $placementId;
            final /* synthetic */ NativeAd this$0;

            public static /* synthetic */ void $r8$lambda$0UQ2mZ9GXcQQF8Kh6GKuFhPj9DY(NativeAd nativeAd) {
                adPlayCallback.1.onAdClick$lambda-3(nativeAd);
            }

            public static /* synthetic */ void $r8$lambda$3ohC6MsEynOTc8Go2AkkvD48n2o(NativeAd nativeAd, VungleError vungleError) {
                adPlayCallback.1.onFailure$lambda-5(nativeAd, vungleError);
            }

            public static /* synthetic */ void $r8$lambda$8P19Kuu8qEZis7L-w7Km4FXm37o(NativeAd nativeAd) {
                adPlayCallback.1.onAdEnd$lambda-2(nativeAd);
            }

            public static /* synthetic */ void $r8$lambda$JyJoBj31xwnE4q6WC5aTTMOFpxI(NativeAd nativeAd) {
                adPlayCallback.1.onAdImpression$lambda-1(nativeAd);
            }

            public static /* synthetic */ void $r8$lambda$_dqbHerVQ5a_DYkgLw_4vq7Uo78(NativeAd nativeAd) {
                adPlayCallback.1.onAdStart$lambda-0(nativeAd);
            }

            public static /* synthetic */ void $r8$lambda$vuA458uOqq0VNXKYlPyVyoQkz5g(NativeAd nativeAd) {
                adPlayCallback.1.onAdLeftApplication$lambda-4(nativeAd);
            }
            {
                this.this$0 = nativeAd;
                this.$placementId = string2;
            }

            private static final void onAdClick$lambda-3(NativeAd nativeAd) {
                Intrinsics.checkNotNullParameter((Object)nativeAd, (String)"this$0");
                BaseAdListener baseAdListener = nativeAd.getAdListener();
                if (baseAdListener != null) {
                    baseAdListener.onAdClicked((BaseAd)nativeAd);
                }
            }

            private static final void onAdEnd$lambda-2(NativeAd nativeAd) {
                Intrinsics.checkNotNullParameter((Object)nativeAd, (String)"this$0");
                BaseAdListener baseAdListener = nativeAd.getAdListener();
                if (baseAdListener != null) {
                    baseAdListener.onAdEnd((BaseAd)nativeAd);
                }
            }

            private static final void onAdImpression$lambda-1(NativeAd nativeAd) {
                Intrinsics.checkNotNullParameter((Object)nativeAd, (String)"this$0");
                BaseAdListener baseAdListener = nativeAd.getAdListener();
                if (baseAdListener != null) {
                    baseAdListener.onAdImpression((BaseAd)nativeAd);
                }
            }

            private static final void onAdLeftApplication$lambda-4(NativeAd nativeAd) {
                Intrinsics.checkNotNullParameter((Object)nativeAd, (String)"this$0");
                BaseAdListener baseAdListener = nativeAd.getAdListener();
                if (baseAdListener != null) {
                    baseAdListener.onAdLeftApplication((BaseAd)nativeAd);
                }
            }

            private static final void onAdStart$lambda-0(NativeAd nativeAd) {
                Intrinsics.checkNotNullParameter((Object)nativeAd, (String)"this$0");
                BaseAdListener baseAdListener = nativeAd.getAdListener();
                if (baseAdListener != null) {
                    baseAdListener.onAdStart((BaseAd)nativeAd);
                }
            }

            private static final void onFailure$lambda-5(NativeAd nativeAd, VungleError vungleError) {
                Intrinsics.checkNotNullParameter((Object)nativeAd, (String)"this$0");
                Intrinsics.checkNotNullParameter((Object)((Object)vungleError), (String)"$error");
                BaseAdListener baseAdListener = nativeAd.getAdListener();
                if (baseAdListener != null) {
                    baseAdListener.onAdFailedToPlay((BaseAd)nativeAd, vungleError);
                }
            }

            public void onAdClick(String string2) {
                com.vungle.ads.internal.util.ThreadUtil.INSTANCE.runOnUiThread((java.lang.Runnable)new com.vungle.ads.NativeAd$adPlayCallback$1$$ExternalSyntheticLambda0(this.this$0));
                this.this$0.getDisplayToClickMetric$vungle_ads_release().markEnd();
                AnalyticsClient.logMetric$vungle_ads_release$default((AnalyticsClient)AnalyticsClient.INSTANCE, (com.vungle.ads.OneShotTimeIntervalMetric)this.this$0.getDisplayToClickMetric$vungle_ads_release(), (String)this.$placementId, (String)this.this$0.getCreativeId(), (String)this.this$0.getEventId(), null, (int)16, null);
            }

            public void onAdEnd(String string2) {
                this.this$0.getAdInternal().setAdState(AdInternal.AdState.FINISHED);
                com.vungle.ads.internal.util.ThreadUtil.INSTANCE.runOnUiThread((java.lang.Runnable)new com.vungle.ads.NativeAd$adPlayCallback$1$$ExternalSyntheticLambda1(this.this$0));
            }

            public void onAdImpression(String string2) {
                com.vungle.ads.internal.util.ThreadUtil.INSTANCE.runOnUiThread((java.lang.Runnable)new com.vungle.ads.NativeAd$adPlayCallback$1$$ExternalSyntheticLambda2(this.this$0));
                this.this$0.getShowToDisplayMetric$vungle_ads_release().markEnd();
                AnalyticsClient.logMetric$vungle_ads_release$default((AnalyticsClient)AnalyticsClient.INSTANCE, (TimeIntervalMetric)this.this$0.getShowToDisplayMetric$vungle_ads_release(), (String)this.$placementId, (String)this.this$0.getCreativeId(), (String)this.this$0.getEventId(), null, (int)16, null);
                this.this$0.getDisplayToClickMetric$vungle_ads_release().markStart();
            }

            public void onAdLeftApplication(String string2) {
                com.vungle.ads.internal.util.ThreadUtil.INSTANCE.runOnUiThread((java.lang.Runnable)new com.vungle.ads.NativeAd$adPlayCallback$1$$ExternalSyntheticLambda4(this.this$0));
            }

            public void onAdRewarded(String string2) {
            }

            public void onAdStart(String string2) {
                this.this$0.getAdInternal().setAdState(AdInternal.AdState.PLAYING);
                com.vungle.ads.internal.util.ThreadUtil.INSTANCE.runOnUiThread((java.lang.Runnable)new com.vungle.ads.NativeAd$adPlayCallback$1$$ExternalSyntheticLambda3(this.this$0));
            }

            public void onFailure(VungleError vungleError) {
                Intrinsics.checkNotNullParameter((Object)((Object)vungleError), (String)"error");
                this.this$0.getAdInternal().setAdState(AdInternal.AdState.ERROR);
                com.vungle.ads.internal.util.ThreadUtil.INSTANCE.runOnUiThread((java.lang.Runnable)new com.vungle.ads.NativeAd$adPlayCallback$1$$ExternalSyntheticLambda5(this.this$0, vungleError));
            }
        };
    }

    public static final /* synthetic */ Executors access$getExecutors(NativeAd nativeAd) {
        return nativeAd.getExecutors();
    }

    private final void displayImage(String string2, ImageView imageView) {
        this.getImageLoader().displayImage(string2, (Function1)new Function1<Bitmap, Unit>(imageView){
            final /* synthetic */ ImageView $imageView;

            public static /* synthetic */ void $r8$lambda$HMcuVPtAO7zMQYQi9tH65nY7UMc(ImageView imageView, Bitmap bitmap) {
                displayImage.1.invoke$lambda-0(imageView, bitmap);
            }
            {
                this.$imageView = imageView;
                super(1);
            }

            private static final void invoke$lambda-0(ImageView imageView, Bitmap bitmap) {
                Intrinsics.checkNotNullParameter((Object)bitmap, (String)"$it");
                imageView.setImageBitmap(bitmap);
            }

            public final void invoke(Bitmap bitmap) {
                Intrinsics.checkNotNullParameter((Object)bitmap, (String)"it");
                if (this.$imageView != null) {
                    com.vungle.ads.internal.util.ThreadUtil.INSTANCE.runOnUiThread((java.lang.Runnable)new com.vungle.ads.NativeAd$displayImage$1$$ExternalSyntheticLambda0(this.$imageView, bitmap));
                }
            }
        });
    }

    @AdOptionsPosition
    public static /* synthetic */ void getAdOptionsPosition$annotations() {
    }

    private final Executors getExecutors() {
        return (Executors)this.executors$delegate.getValue();
    }

    private final ImageLoader getImageLoader() {
        return (ImageLoader)this.imageLoader$delegate.getValue();
    }

    private final ImpressionTracker getImpressionTracker() {
        return (ImpressionTracker)this.impressionTracker$delegate.getValue();
    }

    private final String getMainImagePath() {
        String string2;
        Map<String, String> map = this.nativeAdAssetMap;
        if (map == null || (string2 = (String)map.get((Object)"MAIN_IMAGE")) == null) {
            string2 = "";
        }
        return string2;
    }

    private static final void registerViewForInteraction$lambda-1(NativeAd nativeAd, View view) {
        Intrinsics.checkNotNullParameter((Object)nativeAd, (String)"this$0");
        nativeAd.presenter.processCommand("openPrivacy", nativeAd.getPrivacyUrl$vungle_ads_release());
    }

    private static final void registerViewForInteraction$lambda-3$lambda-2(NativeAd nativeAd, View view) {
        Intrinsics.checkNotNullParameter((Object)nativeAd, (String)"this$0");
        nativeAd.presenter.processCommand("download", nativeAd.getCtaUrl$vungle_ads_release());
    }

    private static final void registerViewForInteraction$lambda-4(NativeAd nativeAd, View view) {
        Intrinsics.checkNotNullParameter((Object)nativeAd, (String)"this$0");
        NativeAdPresenter.processCommand$default((NativeAdPresenter)nativeAd.presenter, (String)"videoViewed", null, (int)2, null);
        nativeAd.presenter.processCommand("tpat", "checkpoint.0");
    }

    @Override
    public NativeAdInternal constructAdInternal$vungle_ads_release(Context context) {
        Intrinsics.checkNotNullParameter((Object)context, (String)"context");
        return new NativeAdInternal(context);
    }

    public final String getAdBodyText() {
        String string2;
        Map<String, String> map = this.nativeAdAssetMap;
        if (map == null || (string2 = (String)map.get((Object)"APP_DESCRIPTION")) == null) {
            string2 = "";
        }
        return string2;
    }

    public final String getAdCallToActionText() {
        String string2;
        Map<String, String> map = this.nativeAdAssetMap;
        if (map == null || (string2 = (String)map.get((Object)"CTA_BUTTON_TEXT")) == null) {
            string2 = "";
        }
        return string2;
    }

    public final int getAdOptionsPosition() {
        return this.adOptionsPosition;
    }

    public final String getAdSponsoredText() {
        String string2;
        Map<String, String> map = this.nativeAdAssetMap;
        if (map == null || (string2 = (String)map.get((Object)"SPONSORED_BY")) == null) {
            string2 = "";
        }
        return string2;
    }

    /*
     * Exception decompiling
     */
    public final Double getAdStarRating() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl31 : ALOAD : trying to set 0 previously set to 1
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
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

    public final String getAdTitle() {
        String string2;
        Map<String, String> map = this.nativeAdAssetMap;
        if (map == null || (string2 = (String)map.get((Object)"APP_NAME")) == null) {
            string2 = "";
        }
        return string2;
    }

    public final String getAppIcon() {
        String string2;
        Map<String, String> map = this.nativeAdAssetMap;
        if (map == null || (string2 = (String)map.get((Object)"APP_ICON")) == null) {
            string2 = "";
        }
        return string2;
    }

    public final String getCtaUrl$vungle_ads_release() {
        String string2;
        Map<String, String> map = this.nativeAdAssetMap;
        if (map == null || (string2 = (String)map.get((Object)"CTA_BUTTON_URL")) == null) {
            string2 = "";
        }
        return string2;
    }

    public final String getPrivacyIconUrl$vungle_ads_release() {
        String string2;
        Map<String, String> map = this.nativeAdAssetMap;
        if (map == null || (string2 = (String)map.get((Object)"VUNGLE_PRIVACY_ICON_URL")) == null) {
            string2 = "";
        }
        return string2;
    }

    public final String getPrivacyUrl$vungle_ads_release() {
        String string2;
        Map<String, String> map = this.nativeAdAssetMap;
        if (map == null || (string2 = (String)map.get((Object)"VUNGLE_PRIVACY_URL")) == null) {
            string2 = "";
        }
        return string2;
    }

    public final boolean hasCallToAction() {
        return ((CharSequence)this.getCtaUrl$vungle_ads_release()).length() > 0;
    }

    @Override
    public void onAdLoaded$vungle_ads_release(AdPayload adPayload) {
        Intrinsics.checkNotNullParameter((Object)adPayload, (String)"advertisement");
        super.onAdLoaded$vungle_ads_release(adPayload);
        this.nativeAdAssetMap = adPayload.getMRAIDArgsInMap();
    }

    public final void registerViewForInteraction(FrameLayout frameLayout, MediaView mediaView, ImageView imageView, Collection<? extends View> collection) {
        Intrinsics.checkNotNullParameter((Object)frameLayout, (String)"rootView");
        Intrinsics.checkNotNullParameter((Object)((Object)mediaView), (String)"mediaView");
        AnalyticsClient.logMetric$vungle_ads_release$default((AnalyticsClient)AnalyticsClient.INSTANCE, (SingleValueMetric)new SingleValueMetric(Sdk.SDKMetric.SDKMetricType.PLAY_AD_API), (String)this.getPlacementId(), (String)this.getCreativeId(), (String)this.getEventId(), null, (int)16, null);
        VungleError vungleError = this.getAdInternal().canPlayAd(true);
        if (vungleError != null) {
            BaseAdListener baseAdListener;
            if (this.getAdInternal().isErrorTerminal$vungle_ads_release(vungleError.getCode())) {
                this.getAdInternal().setAdState(AdInternal.AdState.ERROR);
                Map<String, String> map = this.nativeAdAssetMap;
                if (map != null) {
                    map.clear();
                }
            }
            if ((baseAdListener = this.getAdListener()) != null) {
                baseAdListener.onAdFailedToPlay((BaseAd)this, vungleError);
            }
            return;
        }
        this.getResponseToShowMetric$vungle_ads_release().markEnd();
        this.disableExpirationTimer$vungle_ads_release();
        AnalyticsClient.logMetric$vungle_ads_release$default((AnalyticsClient)AnalyticsClient.INSTANCE, (TimeIntervalMetric)this.getResponseToShowMetric$vungle_ads_release(), (String)this.getPlacementId(), (String)this.getCreativeId(), (String)this.getEventId(), null, (int)16, null);
        this.getShowToDisplayMetric$vungle_ads_release().markStart();
        this.adRootView = frameLayout;
        this.adContentView = mediaView;
        this.adIconView = imageView;
        this.clickableViews = collection;
        this.presenter.setEventListener(new AdEventListener(this.adPlayCallback, this.getAdInternal().getPlacement()));
        this.adOptionsView.setOnClickListener((View.OnClickListener)new $ExternalSyntheticLambda1(this));
        if (collection == null) {
            collection = (Collection)CollectionsKt.listOf((Object)((Object)mediaView));
        }
        Iterator iterator = ((Iterable)collection).iterator();
        while (iterator.hasNext()) {
            ((View)iterator.next()).setOnClickListener((View.OnClickListener)new $ExternalSyntheticLambda0(this));
        }
        this.adOptionsView.renderTo(frameLayout, this.adOptionsPosition);
        this.getImpressionTracker().addView((View)frameLayout, (ImpressionTracker.ImpressionListener)new $ExternalSyntheticLambda2(this));
        this.displayImage(this.getMainImagePath(), mediaView.getMainImage$vungle_ads_release());
        this.displayImage(this.getAppIcon(), imageView);
        this.displayImage(this.getPrivacyIconUrl$vungle_ads_release(), this.adOptionsView.getPrivacyIcon$vungle_ads_release());
        String string2 = this.getAdConfig().getWatermark$vungle_ads_release();
        if (string2 != null) {
            Context context = frameLayout.getContext();
            Intrinsics.checkNotNullExpressionValue((Object)context, (String)"rootView.context");
            WatermarkView watermarkView = new WatermarkView(context, string2);
            frameLayout.addView((View)watermarkView);
            watermarkView.bringToFront();
        }
        this.presenter.prepare();
    }

    public final void setAdOptionsPosition(int n) {
        this.adOptionsPosition = n;
    }

    public final void unregisterView() {
        Map<String, String> map;
        if (this.getAdInternal().getAdState() == AdInternal.AdState.FINISHED) {
            return;
        }
        Collection<? extends View> collection = this.clickableViews;
        if (collection != null) {
            Iterator iterator = ((Iterable)collection).iterator();
            while (iterator.hasNext()) {
                ((View)iterator.next()).setOnClickListener(null);
            }
        }
        if ((map = this.nativeAdAssetMap) != null) {
            map.clear();
        }
        this.getImpressionTracker().destroy();
        MediaView mediaView = this.adContentView;
        if (mediaView != null) {
            mediaView.destroy();
        }
        this.adOptionsView.destroy();
        this.presenter.detach();
    }

    @Retention(value=RetentionPolicy.RUNTIME)
    @Metadata(d1={"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0086\u0002\u0018\u00002\u00020\u0001B\u0000\u00a8\u0006\u0002"}, d2={"Lcom/vungle/ads/NativeAd$AdOptionsPosition;", "", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
    public static @interface AdOptionsPosition {
    }

    @Metadata(d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2={"Lcom/vungle/ads/NativeAd$Companion;", "", "()V", "BOTTOM_LEFT", "", "BOTTOM_RIGHT", "TOP_LEFT", "TOP_RIGHT", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

}


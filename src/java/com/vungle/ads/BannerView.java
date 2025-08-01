/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.util.Log
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.ViewParent
 *  android.widget.RelativeLayout
 *  com.vungle.ads.BannerAdSize
 *  com.vungle.ads.BannerView$special$
 *  com.vungle.ads.BannerView$special$$inlined
 *  com.vungle.ads.BannerView$special$$inlined$inject
 *  com.vungle.ads.internal.executor.VungleThreadPoolExecutor
 *  com.vungle.ads.internal.model.AdPayload
 *  com.vungle.ads.internal.model.BidPayload
 *  com.vungle.ads.internal.model.Placement
 *  com.vungle.ads.internal.ui.VungleWebClient
 *  com.vungle.ads.internal.ui.WatermarkView
 *  com.vungle.ads.internal.ui.view.MRAIDAdWidget
 *  com.vungle.ads.internal.ui.view.MRAIDAdWidget$CloseDelegate
 *  com.vungle.ads.internal.util.ViewUtility
 *  dalvik.annotation.SourceDebugExtension
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.concurrent.Executor
 *  java.util.concurrent.ExecutorService
 *  java.util.concurrent.atomic.AtomicBoolean
 *  kotlin.Lazy
 *  kotlin.LazyKt
 *  kotlin.LazyThreadSafetyMode
 *  kotlin.Metadata
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 */
package com.vungle.ads;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.vungle.ads.AdConfig;
import com.vungle.ads.BannerAdSize;
import com.vungle.ads.BannerView$special$;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.executor.Executors;
import com.vungle.ads.internal.executor.VungleThreadPoolExecutor;
import com.vungle.ads.internal.model.AdPayload;
import com.vungle.ads.internal.model.BidPayload;
import com.vungle.ads.internal.model.Placement;
import com.vungle.ads.internal.omsdk.OMTracker;
import com.vungle.ads.internal.omsdk.WebViewObserver;
import com.vungle.ads.internal.presenter.AdEventListener;
import com.vungle.ads.internal.presenter.AdPlayCallback;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import com.vungle.ads.internal.ui.VungleWebClient;
import com.vungle.ads.internal.ui.WatermarkView;
import com.vungle.ads.internal.ui.view.MRAIDAdWidget;
import com.vungle.ads.internal.util.ViewUtility;
import dalvik.annotation.SourceDebugExtension;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@SourceDebugExtension(value="SMAP\nBannerView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BannerView.kt\ncom/vungle/ads/BannerView\n+ 2 ServiceLocator.kt\ncom/vungle/ads/ServiceLocator$Companion\n*L\n1#1,150:1\n179#2:151\n179#2:152\n*S KotlinDebug\n*F\n+ 1 BannerView.kt\ncom/vungle/ads/BannerView\n*L\n119#1:151\n120#1:152\n*E\n")
@Metadata(d1={"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0002\u0010\u0010J\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001bJ\b\u0010!\u001a\u00020\u001fH\u0014J\u0006\u0010\"\u001a\u00020\u001fJ\u0010\u0010#\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020\u0014H\u0014J\b\u0010%\u001a\u00020\u001fH\u0002R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006&\u00b2\u0006\n\u0010'\u001a\u00020(X\u008a\u0084\u0002\u00b2\u0006\n\u0010)\u001a\u00020*X\u008a\u0084\u0002"}, d2={"Lcom/vungle/ads/BannerView;", "Landroid/widget/RelativeLayout;", "context", "Landroid/content/Context;", "placement", "Lcom/vungle/ads/internal/model/Placement;", "advertisement", "Lcom/vungle/ads/internal/model/AdPayload;", "adSize", "Lcom/vungle/ads/BannerAdSize;", "adConfig", "Lcom/vungle/ads/AdConfig;", "adPlayCallback", "Lcom/vungle/ads/internal/presenter/AdPlayCallback;", "bidPayload", "Lcom/vungle/ads/internal/model/BidPayload;", "(Landroid/content/Context;Lcom/vungle/ads/internal/model/Placement;Lcom/vungle/ads/internal/model/AdPayload;Lcom/vungle/ads/BannerAdSize;Lcom/vungle/ads/AdConfig;Lcom/vungle/ads/internal/presenter/AdPlayCallback;Lcom/vungle/ads/internal/model/BidPayload;)V", "adWidget", "Lcom/vungle/ads/internal/ui/view/MRAIDAdWidget;", "calculatedPixelHeight", "", "calculatedPixelWidth", "destroyed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "imageView", "Lcom/vungle/ads/internal/ui/WatermarkView;", "isOnImpressionCalled", "", "presenter", "Lcom/vungle/ads/internal/presenter/MRAIDPresenter;", "finishAdInternal", "", "isFinishedByApi", "onAttachedToWindow", "onImpression", "onWindowVisibilityChanged", "visibility", "renderAd", "vungle-ads_release", "executors", "Lcom/vungle/ads/internal/executor/Executors;", "omTrackerFactory", "Lcom/vungle/ads/internal/omsdk/OMTracker$Factory;"}, k=1, mv={1, 7, 1}, xi=48)
public final class BannerView
extends RelativeLayout {
    private final MRAIDAdWidget adWidget;
    private int calculatedPixelHeight;
    private int calculatedPixelWidth;
    private AtomicBoolean destroyed;
    private WatermarkView imageView;
    private boolean isOnImpressionCalled;
    private final MRAIDPresenter presenter;

    public BannerView(Context context, Placement placement, AdPayload adPayload, BannerAdSize bannerAdSize, AdConfig adConfig, AdPlayCallback adPlayCallback, BidPayload bidPayload) {
        MRAIDAdWidget mRAIDAdWidget;
        MRAIDPresenter mRAIDPresenter;
        Intrinsics.checkNotNullParameter((Object)context, (String)"context");
        Intrinsics.checkNotNullParameter((Object)placement, (String)"placement");
        Intrinsics.checkNotNullParameter((Object)adPayload, (String)"advertisement");
        Intrinsics.checkNotNullParameter((Object)bannerAdSize, (String)"adSize");
        Intrinsics.checkNotNullParameter((Object)adConfig, (String)"adConfig");
        Intrinsics.checkNotNullParameter((Object)adPlayCallback, (String)"adPlayCallback");
        super(context);
        this.destroyed = new AtomicBoolean(false);
        this.calculatedPixelHeight = ViewUtility.INSTANCE.dpToPixels(context, bannerAdSize.getHeight());
        this.calculatedPixelWidth = ViewUtility.INSTANCE.dpToPixels(context, bannerAdSize.getWidth());
        this.adWidget = mRAIDAdWidget = new MRAIDAdWidget(context);
        mRAIDAdWidget.setCloseDelegate(new MRAIDAdWidget.CloseDelegate(){

            public void close() {
                this.finishAdInternal(false);
            }
        });
        Lazy lazy = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.SYNCHRONIZED, (Function0)((Function0)new Function0<Executors>(context){
            final /* synthetic */ Context $context;
            {
                this.$context = context;
                super(0);
            }

            public final Executors invoke() {
                return com.vungle.ads.ServiceLocator.Companion.getInstance(this.$context).getOrBuild$vungle_ads_release(Executors.class);
            }
        }));
        OMTracker.Factory factory = BannerView._init_$lambda-1((Lazy<OMTracker.Factory>)LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.SYNCHRONIZED, (Function0)((Function0)new Function0<OMTracker.Factory>(context){
            final /* synthetic */ Context $context;
            {
                this.$context = context;
                super(0);
            }

            public final OMTracker.Factory invoke() {
                return com.vungle.ads.ServiceLocator.Companion.getInstance(this.$context).getOrBuild$vungle_ads_release(OMTracker.Factory.class);
            }
        })));
        boolean bl = ConfigManager.INSTANCE.omEnabled();
        boolean bl2 = false;
        if (bl) {
            boolean bl3 = adPayload.omEnabled();
            bl2 = false;
            if (bl3) {
                bl2 = true;
            }
        }
        OMTracker oMTracker = factory.make(bl2);
        VungleWebClient vungleWebClient = new VungleWebClient(adPayload, placement, (ExecutorService)BannerView._init_$lambda-0((Lazy<? extends Executors>)lazy).getOffloadExecutor());
        vungleWebClient.setWebViewObserver((WebViewObserver)oMTracker);
        this.presenter = mRAIDPresenter = new MRAIDPresenter(mRAIDAdWidget, adPayload, placement, vungleWebClient, (Executor)BannerView._init_$lambda-0((Lazy<? extends Executors>)lazy).getJobExecutor(), oMTracker, bidPayload);
        mRAIDPresenter.setEventListener(new AdEventListener(adPlayCallback, placement){});
        mRAIDPresenter.prepare();
        String string = adConfig.getWatermark$vungle_ads_release();
        if (string != null) {
            this.imageView = new WatermarkView(context, string);
        }
    }

    private static final Executors _init_$lambda-0(Lazy<? extends Executors> lazy) {
        return (Executors)lazy.getValue();
    }

    private static final OMTracker.Factory _init_$lambda-1(Lazy<OMTracker.Factory> lazy) {
        return (OMTracker.Factory)lazy.getValue();
    }

    private final void renderAd() {
        ViewGroup.LayoutParams layoutParams;
        if (this.getVisibility() != 0) {
            return;
        }
        if (!Intrinsics.areEqual((Object)this.adWidget.getParent(), (Object)((Object)this))) {
            this.addView((View)this.adWidget, this.calculatedPixelWidth, this.calculatedPixelHeight);
            WatermarkView watermarkView = this.imageView;
            if (watermarkView != null) {
                this.addView((View)watermarkView, this.calculatedPixelWidth, this.calculatedPixelHeight);
                WatermarkView watermarkView2 = this.imageView;
                if (watermarkView2 != null) {
                    watermarkView2.bringToFront();
                }
            }
        }
        if ((layoutParams = this.getLayoutParams()) != null) {
            layoutParams.height = this.calculatedPixelHeight;
            layoutParams.width = this.calculatedPixelWidth;
            this.requestLayout();
        }
    }

    public final void finishAdInternal(boolean bl) {
        if (this.destroyed.get()) {
            return;
        }
        this.destroyed.set(true);
        int n2 = bl ? 4 : 0;
        int n3 = n2 | 2;
        this.presenter.stop();
        this.presenter.detach(n3);
        try {
            this.removeAllViews();
            return;
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Removing webView error: ");
            stringBuilder.append((Object)exception);
            Log.d((String)"BannerView", (String)stringBuilder.toString());
            return;
        }
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.renderAd();
    }

    public final void onImpression() {
        this.isOnImpressionCalled = true;
        this.presenter.start();
    }

    protected void onMeasure(int n2, int n3) {
        if (!true) {
            this.setMeasuredDimension(0, 0);
            return;
        }
        super.onMeasure(n2, n3);
    }

    protected void onWindowVisibilityChanged(int n2) {
        super.onWindowVisibilityChanged(n2);
        if (!this.isOnImpressionCalled) {
            return;
        }
        if (!this.destroyed.get()) {
            MRAIDPresenter mRAIDPresenter = this.presenter;
            boolean bl = n2 == 0;
            mRAIDPresenter.setAdVisibility(bl);
        }
    }

}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.Context
 *  android.content.Intent
 *  android.content.res.Configuration
 *  android.os.Bundle
 *  android.util.Log
 *  android.view.MotionEvent
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  android.view.Window
 *  android.widget.FrameLayout
 *  androidx.core.view.WindowCompat
 *  androidx.core.view.WindowInsetsCompat
 *  androidx.core.view.WindowInsetsCompat$Type
 *  androidx.core.view.WindowInsetsControllerCompat
 *  com.safedk.android.analytics.brandsafety.DetectTouchUtils
 *  com.safedk.android.utils.Logger
 *  com.vungle.ads.AdConfig
 *  com.vungle.ads.AnalyticsClient
 *  com.vungle.ads.InternalError
 *  com.vungle.ads.internal.ConfigManager
 *  com.vungle.ads.internal.executor.Executors
 *  com.vungle.ads.internal.executor.VungleThreadPoolExecutor
 *  com.vungle.ads.internal.model.AdPayload
 *  com.vungle.ads.internal.model.BidPayload
 *  com.vungle.ads.internal.model.Placement
 *  com.vungle.ads.internal.presenter.PresenterDelegate
 *  com.vungle.ads.internal.ui.AdActivity$onCreate
 *  com.vungle.ads.internal.ui.AdActivity$onCreate$2
 *  com.vungle.ads.internal.ui.VungleWebClient
 *  com.vungle.ads.internal.ui.WatermarkView
 *  com.vungle.ads.internal.ui.view.MRAIDAdWidget
 *  com.vungle.ads.internal.ui.view.MRAIDAdWidget$CloseDelegate
 *  com.vungle.ads.internal.ui.view.MRAIDAdWidget$OnViewTouchListener
 *  com.vungle.ads.internal.ui.view.MRAIDAdWidget$OrientationDelegate
 *  dalvik.annotation.SourceDebugExtension
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.concurrent.Executor
 *  java.util.concurrent.ExecutorService
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 */
package com.vungle.ads.internal.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.Logger;
import com.vungle.ads.AdConfig;
import com.vungle.ads.AnalyticsClient;
import com.vungle.ads.InternalError;
import com.vungle.ads.ServiceLocator;
import com.vungle.ads.VungleError;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.executor.Executors;
import com.vungle.ads.internal.executor.VungleThreadPoolExecutor;
import com.vungle.ads.internal.model.AdPayload;
import com.vungle.ads.internal.model.BidPayload;
import com.vungle.ads.internal.model.Placement;
import com.vungle.ads.internal.omsdk.OMTracker;
import com.vungle.ads.internal.omsdk.WebViewObserver;
import com.vungle.ads.internal.presenter.AdEventListener;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import com.vungle.ads.internal.presenter.PresenterDelegate;
import com.vungle.ads.internal.ui.AdActivity;
import com.vungle.ads.internal.ui.VungleActivity;
import com.vungle.ads.internal.ui.VungleWebClient;
import com.vungle.ads.internal.ui.WatermarkView;
import com.vungle.ads.internal.ui.view.MRAIDAdWidget;
import dalvik.annotation.SourceDebugExtension;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@SourceDebugExtension(value="SMAP\nAdActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdActivity.kt\ncom/vungle/ads/internal/ui/AdActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,237:1\n1#2:238\n*E\n")
@Metadata(d1={"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\b&\u0018\u0000 /2\u00020\u0001:\u0001/B\u0005\u00a2\u0006\u0002\u0010\u0002J\r\u0010\u0018\u001a\u00020\u0019H\u0011\u00a2\u0006\u0002\b\u001aJ\b\u0010\u001b\u001a\u00020\u001cH\u0002J\b\u0010\u001d\u001a\u00020\u001cH\u0016J\u0012\u0010\u001e\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0012H\u0002J\u0010\u0010 \u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\"H\u0016J\u0012\u0010#\u001a\u00020\u001c2\b\u0010$\u001a\u0004\u0018\u00010%H\u0014J\b\u0010&\u001a\u00020\u001cH\u0014J\u0010\u0010'\u001a\u00020\u001c2\u0006\u0010(\u001a\u00020)H\u0014J\b\u0010*\u001a\u00020\u001cH\u0014J\b\u0010+\u001a\u00020\u001cH\u0014J\u0010\u0010,\u001a\u00020\u001c2\u0006\u0010-\u001a\u00020.H\u0016R&\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0081\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR&\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0000@\u0000X\u0081\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\b\f\u0010\u0002\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R$\u0010\u0011\u001a\u00020\u00128\u0000@\u0000X\u0081\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\b\u0013\u0010\u0002\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017\u00a8\u00060"}, d2={"Lcom/vungle/ads/internal/ui/AdActivity;", "Landroid/app/Activity;", "()V", "mraidAdWidget", "Lcom/vungle/ads/internal/ui/view/MRAIDAdWidget;", "getMraidAdWidget$vungle_ads_release$annotations", "getMraidAdWidget$vungle_ads_release", "()Lcom/vungle/ads/internal/ui/view/MRAIDAdWidget;", "setMraidAdWidget$vungle_ads_release", "(Lcom/vungle/ads/internal/ui/view/MRAIDAdWidget;)V", "mraidPresenter", "Lcom/vungle/ads/internal/presenter/MRAIDPresenter;", "getMraidPresenter$vungle_ads_release$annotations", "getMraidPresenter$vungle_ads_release", "()Lcom/vungle/ads/internal/presenter/MRAIDPresenter;", "setMraidPresenter$vungle_ads_release", "(Lcom/vungle/ads/internal/presenter/MRAIDPresenter;)V", "placementRefId", "", "getPlacementRefId$vungle_ads_release$annotations", "getPlacementRefId$vungle_ads_release", "()Ljava/lang/String;", "setPlacementRefId$vungle_ads_release", "(Ljava/lang/String;)V", "canRotate", "", "canRotate$vungle_ads_release", "hideSystemUi", "", "onBackPressed", "onConcurrentPlaybackError", "placement", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onNewIntent", "intent", "Landroid/content/Intent;", "onPause", "onResume", "setRequestedOrientation", "requestedOrientation", "", "Companion", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
public abstract class AdActivity
extends Activity {
    public static final Companion Companion = new Companion(null);
    public static final String REQUEST_KEY_EVENT_ID_EXTRA = "request_eventId";
    public static final String REQUEST_KEY_EXTRA = "request";
    private static final String TAG = "AdActivity";
    public static AdPayload advertisement;
    private static BidPayload bidPayload;
    private static AdEventListener eventListener;
    private static PresenterDelegate presenterDelegate;
    private MRAIDAdWidget mraidAdWidget;
    private MRAIDPresenter mraidPresenter;
    private String placementRefId = "";

    public static final /* synthetic */ void access$setBidPayload$cp(BidPayload bidPayload) {
        AdActivity.bidPayload = bidPayload;
    }

    public static final /* synthetic */ void access$setEventListener$cp(AdEventListener adEventListener) {
        eventListener = adEventListener;
    }

    public static final /* synthetic */ void access$setPresenterDelegate$cp(PresenterDelegate presenterDelegate) {
        AdActivity.presenterDelegate = presenterDelegate;
    }

    public static /* synthetic */ void getMraidAdWidget$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getMraidPresenter$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getPlacementRefId$vungle_ads_release$annotations() {
    }

    private final void hideSystemUi() {
        WindowInsetsControllerCompat windowInsetsControllerCompat = WindowCompat.getInsetsController((Window)this.getWindow(), (View)this.getWindow().getDecorView());
        Intrinsics.checkNotNullExpressionValue((Object)windowInsetsControllerCompat, (String)"getInsetsController(window, window.decorView)");
        windowInsetsControllerCompat.setSystemBarsBehavior(2);
        windowInsetsControllerCompat.hide(WindowInsetsCompat.Type.systemBars());
    }

    private final void onConcurrentPlaybackError(String string) {
        InternalError internalError = new InternalError(10015, null, 2, null);
        AdEventListener adEventListener = eventListener;
        if (adEventListener != null) {
            adEventListener.onError((VungleError)internalError, string);
        }
        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string);
        stringBuilder.append(" try to play on a fullscreen ad object while another already playing");
        String string2 = stringBuilder.toString();
        String string3 = this.placementRefId;
        Companion companion = Companion;
        analyticsClient.logError$vungle_ads_release(400, string2, string3, companion.getAdvertisement().getCreativeId(), companion.getAdvertisement().eventId());
        String string4 = internalError.getLocalizedMessage();
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("onConcurrentPlaybackError: ");
        stringBuilder2.append(string4);
        Log.e((String)TAG, (String)stringBuilder2.toString());
    }

    public boolean canRotate$vungle_ads_release() {
        return false;
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        DetectTouchUtils.activityOnTouch((String)"com.vungle", (MotionEvent)motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    public final MRAIDAdWidget getMraidAdWidget$vungle_ads_release() {
        return this.mraidAdWidget;
    }

    public final MRAIDPresenter getMraidPresenter$vungle_ads_release() {
        return this.mraidPresenter;
    }

    public final String getPlacementRefId$vungle_ads_release() {
        return this.placementRefId;
    }

    public void onBackPressed() {
        MRAIDPresenter mRAIDPresenter = this.mraidPresenter;
        if (mRAIDPresenter != null) {
            mRAIDPresenter.handleExit();
        }
    }

    public void onConfigurationChanged(Configuration configuration) {
        Intrinsics.checkNotNullParameter((Object)configuration, (String)"newConfig");
        super.onConfigurationChanged(configuration);
        if (configuration.orientation == 2) {
            Log.d((String)TAG, (String)"landscape");
        } else if (configuration.orientation == 1) {
            Log.d((String)TAG, (String)"portrait");
        }
        MRAIDPresenter mRAIDPresenter = this.mraidPresenter;
        if (mRAIDPresenter != null) {
            mRAIDPresenter.onViewConfigurationChanged();
        }
    }

    protected void onCreate(Bundle bundle) {
        Logger.d((String)"Vungle|SafeDK: Execution> Lcom/vungle/ads/internal/ui/AdActivity;->onCreate(Landroid/os/Bundle;)V");
        this.getIntent();
        this.safedk_AdActivity_onCreate_815fd94b3797b55061278e43d7fdaeb6(bundle);
    }

    protected void onDestroy() {
        MRAIDPresenter mRAIDPresenter = this.mraidPresenter;
        if (mRAIDPresenter != null) {
            mRAIDPresenter.detach(2 | this.isChangingConfigurations());
        }
        super.onDestroy();
    }

    protected void onNewIntent(Intent intent) {
        Logger.d((String)"Vungle|SafeDK: Execution> Lcom/vungle/ads/internal/ui/AdActivity;->onNewIntent(Landroid/content/Intent;)V");
        this.safedk_AdActivity_onNewIntent_b261f371ebaa5445b444c8a347941ce9(intent);
    }

    protected void onPause() {
        super.onPause();
        MRAIDPresenter mRAIDPresenter = this.mraidPresenter;
        if (mRAIDPresenter != null) {
            mRAIDPresenter.stop();
        }
    }

    protected void onResume() {
        super.onResume();
        this.hideSystemUi();
        MRAIDPresenter mRAIDPresenter = this.mraidPresenter;
        if (mRAIDPresenter != null) {
            mRAIDPresenter.start();
        }
    }

    protected void safedk_AdActivity_onCreate_815fd94b3797b55061278e43d7fdaeb6(Bundle bundle) {
        String string;
        super.onCreate(bundle);
        boolean bl = true;
        this.requestWindowFeature((int)bl);
        this.getWindow().setFlags(16777216, 16777216);
        Companion companion = Companion;
        Intent intent = this.getIntent();
        Intrinsics.checkNotNullExpressionValue((Object)intent, (String)"intent");
        this.placementRefId = String.valueOf((Object)companion.getPlacement(intent));
        Placement placement = ConfigManager.INSTANCE.getPlacement(this.placementRefId);
        if (placement == null) {
            AdEventListener adEventListener = eventListener;
            if (adEventListener != null) {
                adEventListener.onError((VungleError)new InternalError(10010, null, 2, null), this.placementRefId);
            }
            this.finish();
            return;
        }
        this.getWindow().getDecorView().setBackgroundColor(-16777216);
        Context context = (Context)this;
        MRAIDAdWidget mRAIDAdWidget = new MRAIDAdWidget(context);
        mRAIDAdWidget.setCloseDelegate(new MRAIDAdWidget.CloseDelegate(this){
            final /* synthetic */ AdActivity this$0;
            {
                this.this$0 = adActivity;
            }

            public void close() {
                this.this$0.finish();
            }
        });
        mRAIDAdWidget.setOnViewTouchListener(new MRAIDAdWidget.OnViewTouchListener(this){
            final /* synthetic */ AdActivity this$0;
            {
                this.this$0 = adActivity;
            }

            public boolean onTouch(MotionEvent motionEvent) {
                MRAIDPresenter mRAIDPresenter = this.this$0.getMraidPresenter$vungle_ads_release();
                if (mRAIDPresenter != null) {
                    mRAIDPresenter.onViewTouched(motionEvent);
                }
                return false;
            }
        });
        mRAIDAdWidget.setOrientationDelegate(new MRAIDAdWidget.OrientationDelegate(this){
            final /* synthetic */ AdActivity this$0;
            {
                this.this$0 = adActivity;
            }

            public void setOrientation(int n) {
                this.this$0.setRequestedOrientation(n);
            }
        });
        Executors executors = ServiceLocator.Companion.getInstance(context).getService(Executors.class);
        ExecutorService executorService = (ExecutorService)executors.getOffloadExecutor();
        VungleWebClient vungleWebClient = new VungleWebClient(companion.getAdvertisement(), placement, executorService);
        OMTracker.Factory factory = ServiceLocator.Companion.getInstance(context).getService(OMTracker.Factory.class);
        if (!ConfigManager.INSTANCE.omEnabled() || !companion.getAdvertisement().omEnabled()) {
            bl = false;
        }
        OMTracker oMTracker = factory.make(bl);
        ExecutorService executorService2 = (ExecutorService)executors.getJobExecutor();
        vungleWebClient.setWebViewObserver((WebViewObserver)oMTracker);
        MRAIDPresenter mRAIDPresenter = new MRAIDPresenter(mRAIDAdWidget, companion.getAdvertisement(), placement, vungleWebClient, (Executor)executorService2, oMTracker, bidPayload);
        mRAIDPresenter.setEventListener(eventListener);
        mRAIDPresenter.setPresenterDelegate$vungle_ads_release(presenterDelegate);
        mRAIDPresenter.prepare();
        this.setContentView((View)mRAIDAdWidget, mRAIDAdWidget.getLayoutParams());
        AdConfig adConfig = companion.getAdvertisement().getAdConfig();
        if (adConfig != null && (string = adConfig.getWatermark$vungle_ads_release()) != null) {
            WatermarkView watermarkView = new WatermarkView(context, string);
            ((FrameLayout)this.getWindow().getDecorView().findViewById(16908290)).addView((View)watermarkView);
            watermarkView.bringToFront();
        }
        this.mraidAdWidget = mRAIDAdWidget;
        this.mraidPresenter = mRAIDPresenter;
    }

    protected void safedk_AdActivity_onNewIntent_b261f371ebaa5445b444c8a347941ce9(Intent intent) {
        Intrinsics.checkNotNullParameter((Object)intent, (String)"intent");
        super.onNewIntent(intent);
        Companion companion = Companion;
        Intent intent2 = this.getIntent();
        Intrinsics.checkNotNullExpressionValue((Object)intent2, (String)"getIntent()");
        String string = companion.getPlacement(intent2);
        String string2 = companion.getPlacement(intent);
        Intent intent3 = this.getIntent();
        Intrinsics.checkNotNullExpressionValue((Object)intent3, (String)"getIntent()");
        String string3 = companion.getEventId(intent3);
        String string4 = companion.getEventId(intent);
        if (string != null && string2 != null && !Intrinsics.areEqual((Object)string, (Object)string2) || string3 != null && string4 != null && !Intrinsics.areEqual((Object)string3, (Object)string4)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Tried to play another placement ");
            stringBuilder.append(string2);
            stringBuilder.append(" while playing ");
            stringBuilder.append(string);
            Log.d((String)TAG, (String)stringBuilder.toString());
            this.onConcurrentPlaybackError(string2);
        }
    }

    public final void setMraidAdWidget$vungle_ads_release(MRAIDAdWidget mRAIDAdWidget) {
        this.mraidAdWidget = mRAIDAdWidget;
    }

    public final void setMraidPresenter$vungle_ads_release(MRAIDPresenter mRAIDPresenter) {
        this.mraidPresenter = mRAIDPresenter;
    }

    public final void setPlacementRefId$vungle_ads_release(String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"<set-?>");
        this.placementRefId = string;
    }

    public void setRequestedOrientation(int n) {
        if (this.canRotate$vungle_ads_release()) {
            super.setRequestedOrientation(n);
        }
    }

    @Metadata(d1={"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\"\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010%\u001a\u00020\u00042\b\u0010&\u001a\u0004\u0018\u00010\u0004J\u0010\u0010'\u001a\u0004\u0018\u00010\u00042\u0006\u0010(\u001a\u00020\"J\u0012\u0010)\u001a\u0004\u0018\u00010\u00042\u0006\u0010(\u001a\u00020\"H\u0007R\u0016\u0010\u0003\u001a\u00020\u00048\u0000X\u0081T\u00a2\u0006\b\n\u0000\u0012\u0004\b\u0005\u0010\u0002R\u0016\u0010\u0006\u001a\u00020\u00048\u0000X\u0081T\u00a2\u0006\b\n\u0000\u0012\u0004\b\u0007\u0010\u0002R\u000e\u0010\b\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\nX\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0015\u001a\u0004\u0018\u00010\u00168GX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 \u00a8\u0006*"}, d2={"Lcom/vungle/ads/internal/ui/AdActivity$Companion;", "", "()V", "REQUEST_KEY_EVENT_ID_EXTRA", "", "getREQUEST_KEY_EVENT_ID_EXTRA$vungle_ads_release$annotations", "REQUEST_KEY_EXTRA", "getREQUEST_KEY_EXTRA$vungle_ads_release$annotations", "TAG", "advertisement", "Lcom/vungle/ads/internal/model/AdPayload;", "getAdvertisement", "()Lcom/vungle/ads/internal/model/AdPayload;", "setAdvertisement", "(Lcom/vungle/ads/internal/model/AdPayload;)V", "bidPayload", "Lcom/vungle/ads/internal/model/BidPayload;", "getBidPayload", "()Lcom/vungle/ads/internal/model/BidPayload;", "setBidPayload", "(Lcom/vungle/ads/internal/model/BidPayload;)V", "eventListener", "Lcom/vungle/ads/internal/presenter/AdEventListener;", "getEventListener", "()Lcom/vungle/ads/internal/presenter/AdEventListener;", "setEventListener", "(Lcom/vungle/ads/internal/presenter/AdEventListener;)V", "presenterDelegate", "Lcom/vungle/ads/internal/presenter/PresenterDelegate;", "getPresenterDelegate$vungle_ads_release", "()Lcom/vungle/ads/internal/presenter/PresenterDelegate;", "setPresenterDelegate$vungle_ads_release", "(Lcom/vungle/ads/internal/presenter/PresenterDelegate;)V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "placement", "eventId", "getEventId", "intent", "getPlacement", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getREQUEST_KEY_EVENT_ID_EXTRA$vungle_ads_release$annotations() {
        }

        public static /* synthetic */ void getREQUEST_KEY_EXTRA$vungle_ads_release$annotations() {
        }

        public final Intent createIntent(Context context, String string, String string2) {
            Intrinsics.checkNotNullParameter((Object)string, (String)"placement");
            Intent intent = new Intent(context, VungleActivity.class);
            intent.addFlags(268435456);
            Bundle bundle = new Bundle();
            bundle.putString(AdActivity.REQUEST_KEY_EXTRA, string);
            bundle.putString(AdActivity.REQUEST_KEY_EVENT_ID_EXTRA, string2);
            intent.putExtras(bundle);
            return intent;
        }

        public final AdPayload getAdvertisement() {
            AdPayload adPayload = AdActivity.advertisement;
            if (adPayload != null) {
                return adPayload;
            }
            Intrinsics.throwUninitializedPropertyAccessException((String)"advertisement");
            return null;
        }

        public final BidPayload getBidPayload() {
            return bidPayload;
        }

        public final String getEventId(Intent intent) {
            Intrinsics.checkNotNullParameter((Object)intent, (String)"intent");
            Bundle bundle = intent.getExtras();
            if (bundle != null) {
                return bundle.getString(AdActivity.REQUEST_KEY_EVENT_ID_EXTRA);
            }
            return null;
        }

        public final AdEventListener getEventListener() {
            return eventListener;
        }

        public final String getPlacement(Intent intent) {
            Intrinsics.checkNotNullParameter((Object)intent, (String)"intent");
            Bundle bundle = intent.getExtras();
            if (bundle != null) {
                return bundle.getString(AdActivity.REQUEST_KEY_EXTRA);
            }
            return null;
        }

        public final PresenterDelegate getPresenterDelegate$vungle_ads_release() {
            return presenterDelegate;
        }

        public final void setAdvertisement(AdPayload adPayload) {
            Intrinsics.checkNotNullParameter((Object)adPayload, (String)"<set-?>");
            AdActivity.advertisement = adPayload;
        }

        public final void setBidPayload(BidPayload bidPayload) {
            AdActivity.access$setBidPayload$cp(bidPayload);
        }

        public final void setEventListener(AdEventListener adEventListener) {
            AdActivity.access$setEventListener$cp(adEventListener);
        }

        public final void setPresenterDelegate$vungle_ads_release(PresenterDelegate presenterDelegate) {
            AdActivity.access$setPresenterDelegate$cp(presenterDelegate);
        }
    }

}


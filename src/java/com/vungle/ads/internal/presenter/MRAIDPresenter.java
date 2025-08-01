/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.util.Log
 *  android.view.MotionEvent
 *  android.webkit.WebView
 *  android.webkit.WebViewClient
 *  android.webkit.WebViewRenderProcess
 *  com.vungle.ads.AdConfig
 *  com.vungle.ads.AnalyticsClient
 *  com.vungle.ads.InternalError
 *  com.vungle.ads.SingleValueMetric
 *  com.vungle.ads.VungleError
 *  com.vungle.ads.internal.ClickCoordinateTracker
 *  com.vungle.ads.internal.ConfigManager
 *  com.vungle.ads.internal.model.AdPayload
 *  com.vungle.ads.internal.model.BidPayload
 *  com.vungle.ads.internal.model.CommonRequestBody
 *  com.vungle.ads.internal.model.CommonRequestBody$RequestParam
 *  com.vungle.ads.internal.model.Placement
 *  com.vungle.ads.internal.network.Call
 *  com.vungle.ads.internal.network.Callback
 *  com.vungle.ads.internal.network.VungleApiClient
 *  com.vungle.ads.internal.omsdk.WebViewObserver
 *  com.vungle.ads.internal.presenter.AdEventListener
 *  com.vungle.ads.internal.presenter.MRAIDPresenter$clickCoordinateTracker
 *  com.vungle.ads.internal.presenter.MRAIDPresenter$processCommand
 *  com.vungle.ads.internal.presenter.MRAIDPresenter$processCommand$6
 *  com.vungle.ads.internal.presenter.MRAIDPresenter$scheduler
 *  com.vungle.ads.internal.presenter.MRAIDPresenter$special$
 *  com.vungle.ads.internal.presenter.MRAIDPresenter$special$$inlined
 *  com.vungle.ads.internal.presenter.MRAIDPresenter$special$$inlined$inject
 *  com.vungle.ads.internal.presenter.MRAIDPresenter$suspendableTimer
 *  com.vungle.ads.internal.presenter.PresenterDelegate
 *  com.vungle.ads.internal.privacy.PrivacyManager
 *  com.vungle.ads.internal.ui.VungleWebClient
 *  com.vungle.ads.internal.ui.view.MRAIDAdWidget
 *  com.vungle.ads.internal.ui.view.MRAIDAdWidget$AdStopReason
 *  com.vungle.ads.internal.ui.view.WebViewAPI
 *  com.vungle.ads.internal.ui.view.WebViewAPI$MraidDelegate
 *  com.vungle.ads.internal.ui.view.WebViewAPI$WebClientErrorHandler
 *  com.vungle.ads.internal.util.HandlerScheduler
 *  com.vungle.ads.internal.util.SuspendableTimer
 *  dalvik.annotation.SourceDebugExtension
 *  java.io.File
 *  java.lang.Boolean
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Void
 *  java.util.List
 *  java.util.concurrent.Executor
 *  java.util.concurrent.atomic.AtomicBoolean
 *  kotlin.Lazy
 *  kotlin.LazyKt
 *  kotlin.LazyThreadSafetyMode
 *  kotlin.Metadata
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.serialization.json.JsonObject
 */
package com.vungle.ads.internal.presenter;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebViewRenderProcess;
import com.vungle.ads.AdConfig;
import com.vungle.ads.AnalyticsClient;
import com.vungle.ads.InternalError;
import com.vungle.ads.SingleValueMetric;
import com.vungle.ads.VungleError;
import com.vungle.ads.internal.ClickCoordinateTracker;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.model.AdPayload;
import com.vungle.ads.internal.model.BidPayload;
import com.vungle.ads.internal.model.CommonRequestBody;
import com.vungle.ads.internal.model.Placement;
import com.vungle.ads.internal.network.Call;
import com.vungle.ads.internal.network.Callback;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.omsdk.OMTracker;
import com.vungle.ads.internal.omsdk.WebViewObserver;
import com.vungle.ads.internal.presenter.AdEventListener;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import com.vungle.ads.internal.presenter.MRAIDPresenter$$ExternalSyntheticLambda1;
import com.vungle.ads.internal.presenter.MRAIDPresenter$special$;
import com.vungle.ads.internal.presenter.PresenterDelegate;
import com.vungle.ads.internal.privacy.PrivacyManager;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.ui.VungleWebClient;
import com.vungle.ads.internal.ui.view.MRAIDAdWidget;
import com.vungle.ads.internal.ui.view.WebViewAPI;
import com.vungle.ads.internal.util.HandlerScheduler;
import com.vungle.ads.internal.util.SuspendableTimer;
import dalvik.annotation.SourceDebugExtension;
import java.io.File;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@SourceDebugExtension(value="SMAP\nMRAIDPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MRAIDPresenter.kt\ncom/vungle/ads/internal/presenter/MRAIDPresenter\n+ 2 ServiceLocator.kt\ncom/vungle/ads/ServiceLocator$Companion\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,567:1\n179#2:568\n1851#3,2:569\n1851#3,2:571\n1#4:573\n*S KotlinDebug\n*F\n+ 1 MRAIDPresenter.kt\ncom/vungle/ads/internal/presenter/MRAIDPresenter\n*L\n65#1:568\n223#1:569,2\n259#1:571,2\n*E\n")
@Metadata(d1={"\u0000\u00c6\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 \u0082\u00012\u00020\u00012\u00020\u0002:\u0002\u0082\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0002\u0010\u0011J\b\u0010U\u001a\u00020VH\u0002J\u0010\u0010W\u001a\u00020V2\b\b\u0001\u0010X\u001a\u00020YJ\u0006\u0010Z\u001a\u00020VJ$\u0010[\u001a\u00020V2\u0006\u0010\\\u001a\u00020]2\u0006\u0010^\u001a\u00020\u001c2\n\b\u0002\u0010_\u001a\u0004\u0018\u00010IH\u0002J\u0010\u0010`\u001a\u00020\u001c2\u0006\u0010a\u001a\u00020bH\u0002J\u0010\u0010c\u001a\u00020V2\u0006\u0010\\\u001a\u00020]H\u0002J\u0018\u0010d\u001a\u00020V2\u0006\u0010e\u001a\u00020I2\u0006\u0010f\u001a\u00020\u001cH\u0016J\u001c\u0010g\u001a\u00020V2\b\u0010h\u001a\u0004\u0018\u00010i2\b\u0010j\u001a\u0004\u0018\u00010kH\u0016J\u0006\u0010l\u001a\u00020VJ\u0010\u0010m\u001a\u00020V2\b\u0010n\u001a\u0004\u0018\u00010oJ!\u0010p\u001a\u00020\u001c2\b\u0010q\u001a\u0004\u0018\u00010i2\b\u0010f\u001a\u0004\u0018\u00010\u001cH\u0016\u00a2\u0006\u0002\u0010rJ\u0006\u0010s\u001a\u00020VJ\u0018\u0010t\u001a\u00020\u001c2\u0006\u0010u\u001a\u00020I2\u0006\u0010v\u001a\u00020wH\u0016J\b\u0010x\u001a\u00020VH\u0002J\u0010\u0010y\u001a\u00020V2\u0006\u0010\\\u001a\u00020]H\u0002J\u000e\u0010z\u001a\u00020V2\u0006\u0010{\u001a\u00020\u001cJ\u0010\u0010|\u001a\u00020V2\b\u0010}\u001a\u0004\u0018\u00010$J\u0017\u0010~\u001a\u00020V2\b\u0010:\u001a\u0004\u0018\u00010;H\u0000\u00a2\u0006\u0002\bJ\u0007\u0010\u0001\u001a\u00020VJ\u0007\u0010\u0081\u0001\u001a\u00020VR(\u0010\u0012\u001a\u0004\u0018\u00010\u00138\u0000@\u0000X\u0081\u000e\u00a2\u0006\u0016\n\u0002\u0010\u001a\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R$\u0010\u001d\u001a\u00020\u001c8\u0000@\u0000X\u0081\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\b\u001e\u0010\u0015\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R&\u0010#\u001a\u0004\u0018\u00010$8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\b%\u0010\u0015\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R!\u0010*\u001a\u00020+8@X\u0081\u0084\u0002\u00a2\u0006\u0012\n\u0004\b/\u00100\u0012\u0004\b,\u0010\u0015\u001a\u0004\b-\u0010.R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R$\u00101\u001a\u00020\u001c8\u0000@\u0000X\u0081\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\b2\u0010\u0015\u001a\u0004\b3\u0010 \"\u0004\b4\u0010\"R\u001c\u00105\u001a\u0002068\u0000X\u0081\u0004\u00a2\u0006\u000e\n\u0000\u0012\u0004\b7\u0010\u0015\u001a\u0004\b8\u00109R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010:\u001a\u0004\u0018\u00010;X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001b\u0010<\u001a\u00020=8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b@\u00100\u001a\u0004\b>\u0010?R\u000e\u0010A\u001a\u000206X\u0082\u0004\u00a2\u0006\u0002\n\u0000R!\u0010B\u001a\u00020C8@X\u0081\u0084\u0002\u00a2\u0006\u0012\n\u0004\bG\u00100\u0012\u0004\bD\u0010\u0015\u001a\u0004\bE\u0010FR&\u0010H\u001a\u0004\u0018\u00010I8\u0000@\u0000X\u0081\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\bJ\u0010\u0015\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR!\u0010O\u001a\u00020P8@X\u0081\u0084\u0002\u00a2\u0006\u0012\n\u0004\bT\u00100\u0012\u0004\bQ\u0010\u0015\u001a\u0004\bR\u0010SR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0083\u0001"}, d2={"Lcom/vungle/ads/internal/presenter/MRAIDPresenter;", "Lcom/vungle/ads/internal/ui/view/WebViewAPI$MraidDelegate;", "Lcom/vungle/ads/internal/ui/view/WebViewAPI$WebClientErrorHandler;", "adWidget", "Lcom/vungle/ads/internal/ui/view/MRAIDAdWidget;", "advertisement", "Lcom/vungle/ads/internal/model/AdPayload;", "placement", "Lcom/vungle/ads/internal/model/Placement;", "vungleWebClient", "Lcom/vungle/ads/internal/ui/VungleWebClient;", "executor", "Ljava/util/concurrent/Executor;", "omTracker", "Lcom/vungle/ads/internal/omsdk/OMTracker;", "bidPayload", "Lcom/vungle/ads/internal/model/BidPayload;", "(Lcom/vungle/ads/internal/ui/view/MRAIDAdWidget;Lcom/vungle/ads/internal/model/AdPayload;Lcom/vungle/ads/internal/model/Placement;Lcom/vungle/ads/internal/ui/VungleWebClient;Ljava/util/concurrent/Executor;Lcom/vungle/ads/internal/omsdk/OMTracker;Lcom/vungle/ads/internal/model/BidPayload;)V", "adStartTime", "", "getAdStartTime$vungle_ads_release$annotations", "()V", "getAdStartTime$vungle_ads_release", "()Ljava/lang/Long;", "setAdStartTime$vungle_ads_release", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "adViewed", "", "backEnabled", "getBackEnabled$vungle_ads_release$annotations", "getBackEnabled$vungle_ads_release", "()Z", "setBackEnabled$vungle_ads_release", "(Z)V", "bus", "Lcom/vungle/ads/internal/presenter/AdEventListener;", "getBus$annotations", "getBus", "()Lcom/vungle/ads/internal/presenter/AdEventListener;", "setBus", "(Lcom/vungle/ads/internal/presenter/AdEventListener;)V", "clickCoordinateTracker", "Lcom/vungle/ads/internal/ClickCoordinateTracker;", "getClickCoordinateTracker$vungle_ads_release$annotations", "getClickCoordinateTracker$vungle_ads_release", "()Lcom/vungle/ads/internal/ClickCoordinateTracker;", "clickCoordinateTracker$delegate", "Lkotlin/Lazy;", "heartbeatEnabled", "getHeartbeatEnabled$vungle_ads_release$annotations", "getHeartbeatEnabled$vungle_ads_release", "setHeartbeatEnabled$vungle_ads_release", "isDestroying", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isDestroying$vungle_ads_release$annotations", "isDestroying$vungle_ads_release", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "presenterDelegate", "Lcom/vungle/ads/internal/presenter/PresenterDelegate;", "scheduler", "Lcom/vungle/ads/internal/util/HandlerScheduler;", "getScheduler", "()Lcom/vungle/ads/internal/util/HandlerScheduler;", "scheduler$delegate", "sendReportIncentivized", "suspendableTimer", "Lcom/vungle/ads/internal/util/SuspendableTimer;", "getSuspendableTimer$vungle_ads_release$annotations", "getSuspendableTimer$vungle_ads_release", "()Lcom/vungle/ads/internal/util/SuspendableTimer;", "suspendableTimer$delegate", "userId", "", "getUserId$vungle_ads_release$annotations", "getUserId$vungle_ads_release", "()Ljava/lang/String;", "setUserId$vungle_ads_release", "(Ljava/lang/String;)V", "vungleApiClient", "Lcom/vungle/ads/internal/network/VungleApiClient;", "getVungleApiClient$vungle_ads_release$annotations", "getVungleApiClient$vungle_ads_release", "()Lcom/vungle/ads/internal/network/VungleApiClient;", "vungleApiClient$delegate", "closeView", "", "detach", "stopReason", "", "handleExit", "handleWebViewException", "reason", "Lcom/vungle/ads/VungleError;", "fatal", "errorMessage", "loadMraid", "template", "Ljava/io/File;", "makeBusError", "onReceivedError", "errorDesc", "didCrash", "onRenderProcessUnresponsive", "webView", "Landroid/webkit/WebView;", "webViewRenderProcess", "Landroid/webkit/WebViewRenderProcess;", "onViewConfigurationChanged", "onViewTouched", "event", "Landroid/view/MotionEvent;", "onWebRenderingProcessGone", "view", "(Landroid/webkit/WebView;Ljava/lang/Boolean;)Z", "prepare", "processCommand", "command", "arguments", "Lkotlinx/serialization/json/JsonObject;", "recordPlayAssetMetric", "reportErrorAndCloseAd", "setAdVisibility", "isViewable", "setEventListener", "listener", "setPresenterDelegate", "setPresenterDelegate$vungle_ads_release", "start", "stop", "Companion", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class MRAIDPresenter
implements WebViewAPI.MraidDelegate,
WebViewAPI.WebClientErrorHandler {
    private static final String ACTION = "action";
    public static final String ACTION_WITH_VALUE = "actionWithValue";
    public static final String CLOSE = "close";
    public static final String CONSENT_ACTION = "consentAction";
    public static final String CREATIVE_HEARTBEAT = "creativeHeartbeat";
    public static final Companion Companion = new Companion(null);
    public static final String ERROR = "error";
    private static final double HEARTBEAT_INTERVAL = 6.0;
    public static final String OPEN = "open";
    private static final String OPEN_NON_MRAID = "openNonMraid";
    public static final String OPEN_PRIVACY = "openPrivacy";
    public static final String SET_ORIENTATION_PROPERTIES = "setOrientationProperties";
    public static final String SUCCESSFUL_VIEW = "successfulView";
    private static final String TAG = "MRAIDPresenter";
    public static final String TPAT = "tpat";
    private static final String USE_CUSTOM_CLOSE = "useCustomClose";
    private static final String USE_CUSTOM_PRIVACY = "useCustomPrivacy";
    public static final String VIDEO_LENGTH = "videoLength";
    public static final String VIDEO_VIEWED = "videoViewed";
    private Long adStartTime;
    private boolean adViewed;
    private final MRAIDAdWidget adWidget;
    private final AdPayload advertisement;
    private boolean backEnabled;
    private final BidPayload bidPayload;
    private AdEventListener bus;
    private final Lazy clickCoordinateTracker$delegate;
    private Executor executor;
    private boolean heartbeatEnabled;
    private final AtomicBoolean isDestroying;
    private final OMTracker omTracker;
    private final Placement placement;
    private PresenterDelegate presenterDelegate;
    private final Lazy scheduler$delegate;
    private final AtomicBoolean sendReportIncentivized;
    private final Lazy suspendableTimer$delegate;
    private String userId;
    private final Lazy vungleApiClient$delegate;
    private final VungleWebClient vungleWebClient;

    public static /* synthetic */ void $r8$lambda$NNpvk4L5CYZT0j7PBMDO-PecwxQ(MRAIDPresenter mRAIDPresenter) {
        MRAIDPresenter.processCommand$lambda-6(mRAIDPresenter);
    }

    public static /* synthetic */ void $r8$lambda$Q1RRD9gu9hcg8ZKmieuIAzu8aBU(MRAIDPresenter mRAIDPresenter, boolean bl, String string2, String string3) {
        MRAIDPresenter.processCommand$lambda-7(mRAIDPresenter, bl, string2, string3);
    }

    public static /* synthetic */ void $r8$lambda$cebbPzg2brGwoISFrS8E-CnxD0Q(MRAIDPresenter mRAIDPresenter) {
        MRAIDPresenter.prepare$lambda-11(mRAIDPresenter);
    }

    public static /* synthetic */ void $r8$lambda$fR6YKnSLcqVH4pXIIT2BVEAoHR8(MRAIDPresenter mRAIDPresenter) {
        MRAIDPresenter.processCommand$lambda-4(mRAIDPresenter);
    }

    public static /* synthetic */ void $r8$lambda$nU39mFr3Hb4rV0SZttFTXjxf2Ok(MRAIDPresenter mRAIDPresenter) {
        MRAIDPresenter.processCommand$lambda-3(mRAIDPresenter);
    }

    public static /* synthetic */ void $r8$lambda$uvMDzJ6rtp6x_hPcg0qXut8ARdI(MRAIDPresenter mRAIDPresenter) {
        MRAIDPresenter.processCommand$lambda-8(mRAIDPresenter);
    }

    public MRAIDPresenter(MRAIDAdWidget mRAIDAdWidget, AdPayload adPayload, Placement placement, VungleWebClient vungleWebClient, Executor executor, OMTracker oMTracker, BidPayload bidPayload) {
        Intrinsics.checkNotNullParameter((Object)mRAIDAdWidget, (String)"adWidget");
        Intrinsics.checkNotNullParameter((Object)adPayload, (String)"advertisement");
        Intrinsics.checkNotNullParameter((Object)placement, (String)"placement");
        Intrinsics.checkNotNullParameter((Object)vungleWebClient, (String)"vungleWebClient");
        Intrinsics.checkNotNullParameter((Object)executor, (String)"executor");
        Intrinsics.checkNotNullParameter((Object)oMTracker, (String)"omTracker");
        this.adWidget = mRAIDAdWidget;
        this.advertisement = adPayload;
        this.placement = placement;
        this.vungleWebClient = vungleWebClient;
        this.executor = executor;
        this.omTracker = oMTracker;
        this.bidPayload = bidPayload;
        this.isDestroying = new AtomicBoolean(false);
        this.sendReportIncentivized = new AtomicBoolean(false);
        Context context = mRAIDAdWidget.getContext();
        Intrinsics.checkNotNullExpressionValue((Object)context, (String)"adWidget.context");
        this.vungleApiClient$delegate = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.SYNCHRONIZED, (Function0)((Function0)new Function0<VungleApiClient>(context){
            final /* synthetic */ Context $context;
            {
                this.$context = context;
                super(0);
            }

            public final VungleApiClient invoke() {
                return com.vungle.ads.ServiceLocator.Companion.getInstance(this.$context).getOrBuild$vungle_ads_release(VungleApiClient.class);
            }
        }));
        this.scheduler$delegate = LazyKt.lazy((Function0)scheduler.2.INSTANCE);
        this.suspendableTimer$delegate = LazyKt.lazy((Function0)((Function0)new Function0<SuspendableTimer>(this){
            final /* synthetic */ MRAIDPresenter this$0;
            {
                this.this$0 = mRAIDPresenter;
                super(0);
            }

            public final SuspendableTimer invoke() {
                SuspendableTimer suspendableTimer2 = new SuspendableTimer(6.0, true, null, (Function0)new Function0<kotlin.Unit>(this.this$0){
                    final /* synthetic */ MRAIDPresenter this$0;
                    {
                        this.this$0 = mRAIDPresenter;
                        super(0);
                    }

                    public final void invoke() {
                        AnalyticsClient.INSTANCE.logError$vungle_ads_release(318, "Error ad template missing Heartbeat", MRAIDPresenter.access$getPlacement$p(this.this$0).getReferenceId(), MRAIDPresenter.access$getAdvertisement$p(this.this$0).getCreativeId(), MRAIDPresenter.access$getAdvertisement$p(this.this$0).eventId());
                        MRAIDPresenter.access$reportErrorAndCloseAd(this.this$0, (VungleError)new InternalError(10043, null, 2, null));
                    }
                }, 4, null);
                return suspendableTimer2;
            }
        }));
        this.clickCoordinateTracker$delegate = LazyKt.lazy((Function0)((Function0)new Function0<ClickCoordinateTracker>(this){
            final /* synthetic */ MRAIDPresenter this$0;
            {
                this.this$0 = mRAIDPresenter;
                super(0);
            }

            public final ClickCoordinateTracker invoke() {
                Context context = MRAIDPresenter.access$getAdWidget$p(this.this$0).getContext();
                Intrinsics.checkNotNullExpressionValue((Object)context, (String)"adWidget.context");
                return new ClickCoordinateTracker(context, MRAIDPresenter.access$getAdvertisement$p(this.this$0), MRAIDPresenter.access$getExecutor$p(this.this$0));
            }
        }));
    }

    public static final /* synthetic */ MRAIDAdWidget access$getAdWidget$p(MRAIDPresenter mRAIDPresenter) {
        return mRAIDPresenter.adWidget;
    }

    public static final /* synthetic */ AdPayload access$getAdvertisement$p(MRAIDPresenter mRAIDPresenter) {
        return mRAIDPresenter.advertisement;
    }

    public static final /* synthetic */ Executor access$getExecutor$p(MRAIDPresenter mRAIDPresenter) {
        return mRAIDPresenter.executor;
    }

    public static final /* synthetic */ Placement access$getPlacement$p(MRAIDPresenter mRAIDPresenter) {
        return mRAIDPresenter.placement;
    }

    public static final /* synthetic */ void access$reportErrorAndCloseAd(MRAIDPresenter mRAIDPresenter, VungleError vungleError) {
        mRAIDPresenter.reportErrorAndCloseAd(vungleError);
    }

    private final void closeView() {
        this.adWidget.close();
    }

    public static /* synthetic */ void getAdStartTime$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getBackEnabled$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getBus$annotations() {
    }

    public static /* synthetic */ void getClickCoordinateTracker$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getHeartbeatEnabled$vungle_ads_release$annotations() {
    }

    private final HandlerScheduler getScheduler() {
        return (HandlerScheduler)this.scheduler$delegate.getValue();
    }

    public static /* synthetic */ void getSuspendableTimer$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getUserId$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getVungleApiClient$vungle_ads_release$annotations() {
    }

    private final void handleWebViewException(VungleError vungleError, boolean bl, String string2) {
        String string3 = vungleError.getLocalizedMessage();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("handleWebViewException: ");
        stringBuilder.append(string3);
        stringBuilder.append(", fatal: ");
        stringBuilder.append(bl);
        stringBuilder.append(", errorMsg: ");
        stringBuilder.append(string2);
        Log.e((String)TAG, (String)stringBuilder.toString());
        if (bl) {
            this.makeBusError(vungleError);
            this.closeView();
        }
    }

    static /* synthetic */ void handleWebViewException$default(MRAIDPresenter mRAIDPresenter, VungleError vungleError, boolean bl, String string2, int n, Object object) {
        if ((n & 4) != 0) {
            string2 = null;
        }
        mRAIDPresenter.handleWebViewException(vungleError, bl, string2);
    }

    public static /* synthetic */ void isDestroying$vungle_ads_release$annotations() {
    }

    private final boolean loadMraid(File file) {
        String string2 = file.getParent();
        File file2 = string2 != null ? new File(string2) : null;
        String string3 = null;
        if (file2 != null) {
            string3 = file2.getPath();
        }
        String string4 = File.separator;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string3);
        stringBuilder.append(string4);
        stringBuilder.append("index.html");
        File file3 = new File(stringBuilder.toString());
        if (!file3.exists()) {
            AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
            String string5 = file3.getPath();
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Fail to load html ");
            stringBuilder2.append(string5);
            analyticsClient.logError$vungle_ads_release(310, stringBuilder2.toString(), this.placement.getReferenceId(), this.advertisement.getCreativeId(), this.advertisement.eventId());
            return false;
        }
        MRAIDAdWidget mRAIDAdWidget = this.adWidget;
        String string6 = file3.getPath();
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append("file://");
        stringBuilder3.append(string6);
        mRAIDAdWidget.showWebsite(stringBuilder3.toString());
        return true;
    }

    private final void makeBusError(VungleError vungleError) {
        AdEventListener adEventListener = this.bus;
        if (adEventListener != null) {
            adEventListener.onError(vungleError, this.placement.getReferenceId());
        }
    }

    private static final void prepare$lambda-11(MRAIDPresenter mRAIDPresenter) {
        Intrinsics.checkNotNullParameter((Object)mRAIDPresenter, (String)"this$0");
        mRAIDPresenter.backEnabled = true;
    }

    private static final void processCommand$lambda-3(MRAIDPresenter mRAIDPresenter) {
        Intrinsics.checkNotNullParameter((Object)mRAIDPresenter, (String)"this$0");
        mRAIDPresenter.vungleWebClient.notifyPropertiesChange(true);
    }

    private static final void processCommand$lambda-4(MRAIDPresenter mRAIDPresenter) {
        Intrinsics.checkNotNullParameter((Object)mRAIDPresenter, (String)"this$0");
        mRAIDPresenter.adWidget.setVisibility(0);
    }

    private static final void processCommand$lambda-6(MRAIDPresenter mRAIDPresenter) {
        Intrinsics.checkNotNullParameter((Object)mRAIDPresenter, (String)"this$0");
        String string2 = mRAIDPresenter.placement.getReferenceId();
        String string3 = mRAIDPresenter.advertisement.appId();
        Long l = mRAIDPresenter.adStartTime;
        String string4 = mRAIDPresenter.userId;
        CommonRequestBody.RequestParam requestParam = new CommonRequestBody.RequestParam(null, null, null, l, string3, string2, string4, 7, null);
        Call call = mRAIDPresenter.getVungleApiClient$vungle_ads_release().ri(requestParam);
        if (call == null) {
            Log.e((String)TAG, (String)"Invalid ri call.");
            return;
        }
        call.enqueue((Callback)new Callback<Void>(){

            public void onFailure(Call<Void> call, java.lang.Throwable throwable) {
                Log.d((String)"MRAIDPresenter", (String)"send RI Failure");
            }

            public void onResponse(Call<Void> call, com.vungle.ads.internal.network.Response<Void> response) {
                Log.d((String)"MRAIDPresenter", (String)"send RI success");
            }
        });
    }

    private static final void processCommand$lambda-7(MRAIDPresenter mRAIDPresenter, boolean bl, String string2, String string3) {
        Intrinsics.checkNotNullParameter((Object)mRAIDPresenter, (String)"this$0");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"$errorCode");
        Intrinsics.checkNotNullParameter((Object)string3, (String)"$errorMsg");
        VungleError vungleError = (VungleError)new InternalError(10041, null, 2, null);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" : ");
        stringBuilder.append(string3);
        mRAIDPresenter.handleWebViewException(vungleError, bl, stringBuilder.toString());
    }

    private static final void processCommand$lambda-8(MRAIDPresenter mRAIDPresenter) {
        Intrinsics.checkNotNullParameter((Object)mRAIDPresenter, (String)"this$0");
        mRAIDPresenter.getSuspendableTimer$vungle_ads_release().reset();
    }

    private final void recordPlayAssetMetric() {
        Sdk.SDKMetric.SDKMetricType sDKMetricType = this.advertisement.getAssetsFullyDownloaded() ? Sdk.SDKMetric.SDKMetricType.LOCAL_ASSETS_USED : Sdk.SDKMetric.SDKMetricType.REMOTE_ASSETS_USED;
        SingleValueMetric singleValueMetric = new SingleValueMetric(sDKMetricType);
        AnalyticsClient.logMetric$vungle_ads_release$default((AnalyticsClient)AnalyticsClient.INSTANCE, (SingleValueMetric)singleValueMetric, (String)this.placement.getReferenceId(), (String)this.advertisement.getCreativeId(), (String)this.advertisement.eventId(), null, (int)16, null);
    }

    private final void reportErrorAndCloseAd(VungleError vungleError) {
        this.makeBusError(vungleError);
        this.closeView();
    }

    public final void detach(@MRAIDAdWidget.AdStopReason int n) {
        AdEventListener adEventListener;
        Log.d((String)TAG, (String)"detach()");
        boolean bl = (n & 1) != 0;
        int n2 = n & 2;
        boolean bl2 = false;
        if (n2 != 0) {
            bl2 = true;
        }
        this.vungleWebClient.setWebViewObserver(null);
        this.vungleWebClient.setMraidDelegate(null);
        if (!bl && bl2 && !this.isDestroying.getAndSet(true) && (adEventListener = this.bus) != null) {
            adEventListener.onNext("end", null, this.placement.getReferenceId());
        }
        long l = this.omTracker.stop();
        this.adWidget.destroyWebView(l);
        if (this.heartbeatEnabled) {
            this.getSuspendableTimer$vungle_ads_release().cancel();
        }
    }

    public final Long getAdStartTime$vungle_ads_release() {
        return this.adStartTime;
    }

    public final boolean getBackEnabled$vungle_ads_release() {
        return this.backEnabled;
    }

    public final AdEventListener getBus() {
        return this.bus;
    }

    public final ClickCoordinateTracker getClickCoordinateTracker$vungle_ads_release() {
        return (ClickCoordinateTracker)this.clickCoordinateTracker$delegate.getValue();
    }

    public final boolean getHeartbeatEnabled$vungle_ads_release() {
        return this.heartbeatEnabled;
    }

    public final SuspendableTimer getSuspendableTimer$vungle_ads_release() {
        return (SuspendableTimer)this.suspendableTimer$delegate.getValue();
    }

    public final String getUserId$vungle_ads_release() {
        return this.userId;
    }

    public final VungleApiClient getVungleApiClient$vungle_ads_release() {
        return (VungleApiClient)this.vungleApiClient$delegate.getValue();
    }

    public final void handleExit() {
        if (this.backEnabled) {
            this.adWidget.showWebsite("javascript:window.vungle.mraidBridgeExt.requestMRAIDClose()");
        }
    }

    public final AtomicBoolean isDestroying$vungle_ads_release() {
        return this.isDestroying;
    }

    public void onReceivedError(String string2, boolean bl) {
        Intrinsics.checkNotNullParameter((Object)string2, (String)"errorDesc");
        if (bl) {
            this.reportErrorAndCloseAd((VungleError)new InternalError(10038, null, 2, null));
        }
    }

    public void onRenderProcessUnresponsive(WebView webView, WebViewRenderProcess webViewRenderProcess) {
        MRAIDPresenter.handleWebViewException$default(this, (VungleError)new InternalError(10032, null, 2, null), true, null, 4, null);
    }

    public final void onViewConfigurationChanged() {
        this.vungleWebClient.notifyPropertiesChange(true);
    }

    public final void onViewTouched(MotionEvent motionEvent) {
        if (motionEvent != null) {
            this.getClickCoordinateTracker$vungle_ads_release().trackCoordinate(motionEvent);
        }
    }

    public boolean onWebRenderingProcessGone(WebView webView, Boolean bl) {
        MRAIDPresenter.handleWebViewException$default(this, (VungleError)new InternalError(10031, null, 2, null), true, null, 4, null);
        return true;
    }

    public final void prepare() {
        int n;
        this.isDestroying.set(false);
        this.adWidget.linkWebView((WebViewClient)this.vungleWebClient);
        AdConfig adConfig = this.advertisement.getAdConfig();
        if (adConfig != null && (n = adConfig.getSettings()) > 0) {
            boolean bl = (n & 2) == 2;
            this.backEnabled = bl;
        }
        this.heartbeatEnabled = ConfigManager.INSTANCE.heartbeatEnabled();
        AdConfig adConfig2 = this.advertisement.getAdConfig();
        Integer n2 = adConfig2 != null ? Integer.valueOf((int)adConfig2.getAdOrientation()) : null;
        int n3 = n2 != null && n2 == 0 ? 7 : (n2 != null && n2 == 1 ? 6 : 4);
        this.adWidget.setOrientation(n3);
        this.omTracker.start();
        this.vungleWebClient.setMraidDelegate((WebViewAPI.MraidDelegate)this);
        this.vungleWebClient.setErrorHandler((WebViewAPI.WebClientErrorHandler)this);
        File file = this.advertisement.getAssetDirectory();
        if (file != null && file.exists()) {
            String string2;
            String string3;
            PresenterDelegate presenterDelegate;
            String string4;
            PresenterDelegate presenterDelegate2;
            int n4;
            String string5;
            PresenterDelegate presenterDelegate3;
            String string6 = file.getPath();
            String string7 = File.separator;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string6);
            stringBuilder.append(string7);
            stringBuilder.append("template");
            if (!this.loadMraid(new File(stringBuilder.toString()))) {
                this.reportErrorAndCloseAd((VungleError)new InternalError(10010, null, 2, null));
                return;
            }
            this.adStartTime = System.currentTimeMillis();
            PresenterDelegate presenterDelegate4 = this.presenterDelegate;
            String string8 = presenterDelegate4 != null ? presenterDelegate4.getUserId() : null;
            this.userId = string8;
            PresenterDelegate presenterDelegate5 = this.presenterDelegate;
            if (presenterDelegate5 == null || (string2 = presenterDelegate5.getAlertTitleText()) == null) {
                string2 = "";
            }
            if ((presenterDelegate = this.presenterDelegate) == null || (string4 = presenterDelegate.getAlertBodyText()) == null) {
                string4 = "";
            }
            if ((presenterDelegate2 = this.presenterDelegate) == null || (string5 = presenterDelegate2.getAlertContinueButtonText()) == null) {
                string5 = "";
            }
            if ((presenterDelegate3 = this.presenterDelegate) == null || (string3 = presenterDelegate3.getAlertCloseButtonText()) == null) {
                string3 = "";
            }
            this.advertisement.setIncentivizedText(string2, string4, string5, string3);
            boolean bl = ConfigManager.INSTANCE.getGDPRIsCountryDataProtected();
            boolean bl2 = false;
            if (bl) {
                boolean bl3 = Intrinsics.areEqual((Object)"unknown", (Object)PrivacyManager.INSTANCE.getConsentStatus());
                bl2 = false;
                if (bl3) {
                    bl2 = true;
                }
            }
            VungleWebClient vungleWebClient = this.vungleWebClient;
            String string9 = ConfigManager.INSTANCE.getGDPRConsentTitle();
            String string10 = ConfigManager.INSTANCE.getGDPRConsentMessage();
            String string11 = ConfigManager.INSTANCE.getGDPRButtonAccept();
            String string12 = ConfigManager.INSTANCE.getGDPRButtonDeny();
            vungleWebClient.setConsentStatus(bl2, string9, string10, string11, string12);
            if (bl2) {
                PrivacyManager.INSTANCE.updateGdprConsent("opted_out_by_timeout", "vungle_modal", "");
            }
            if ((n4 = this.advertisement.getShowCloseDelay(Boolean.valueOf((boolean)this.placement.isIncentivized()))) > 0) {
                this.getScheduler().schedule((Runnable)new MRAIDPresenter$$ExternalSyntheticLambda1(this), (long)n4);
            } else {
                this.backEnabled = true;
            }
            AdEventListener adEventListener = this.bus;
            if (adEventListener != null) {
                adEventListener.onNext("start", null, this.placement.getReferenceId());
            }
            if (this.heartbeatEnabled) {
                this.getSuspendableTimer$vungle_ads_release().start();
            }
            return;
        }
        this.reportErrorAndCloseAd((VungleError)new InternalError(10010, null, 2, null));
    }

    /*
     * Exception decompiling
     */
    public boolean processCommand(String var1, JsonObject var2) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl482 : ALOAD_0 : trying to set 1 previously set to 0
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

    public final void setAdStartTime$vungle_ads_release(Long l) {
        this.adStartTime = l;
    }

    public final void setAdVisibility(boolean bl) {
        this.vungleWebClient.setAdVisibility(bl);
    }

    public final void setBackEnabled$vungle_ads_release(boolean bl) {
        this.backEnabled = bl;
    }

    public final void setBus(AdEventListener adEventListener) {
        this.bus = adEventListener;
    }

    public final void setEventListener(AdEventListener adEventListener) {
        this.bus = adEventListener;
    }

    public final void setHeartbeatEnabled$vungle_ads_release(boolean bl) {
        this.heartbeatEnabled = bl;
    }

    public final void setPresenterDelegate$vungle_ads_release(PresenterDelegate presenterDelegate) {
        this.presenterDelegate = presenterDelegate;
    }

    public final void setUserId$vungle_ads_release(String string2) {
        this.userId = string2;
    }

    public final void start() {
        Log.d((String)TAG, (String)"start()");
        this.adWidget.resumeWeb();
        this.setAdVisibility(true);
        if (ConfigManager.INSTANCE.adLoadOptimizationEnabled()) {
            this.recordPlayAssetMetric();
        }
    }

    public final void stop() {
        Log.d((String)TAG, (String)"stop()");
        this.adWidget.pauseWeb();
        this.setAdVisibility(false);
    }

    @Metadata(d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0006\n\u0002\b\u0013\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\u00020\u00048\u0000X\u0081T\u00a2\u0006\b\n\u0000\u0012\u0004\b\u0006\u0010\u0002R\u0016\u0010\u0007\u001a\u00020\u00048\u0000X\u0081T\u00a2\u0006\b\n\u0000\u0012\u0004\b\b\u0010\u0002R\u0016\u0010\t\u001a\u00020\u00048\u0000X\u0081T\u00a2\u0006\b\n\u0000\u0012\u0004\b\n\u0010\u0002R\u0016\u0010\u000b\u001a\u00020\u00048\u0000X\u0081T\u00a2\u0006\b\n\u0000\u0012\u0004\b\f\u0010\u0002R\u0016\u0010\r\u001a\u00020\u00048\u0000X\u0081T\u00a2\u0006\b\n\u0000\u0012\u0004\b\u000e\u0010\u0002R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082T\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\u00020\u00048\u0000X\u0081T\u00a2\u0006\b\n\u0000\u0012\u0004\b\u0012\u0010\u0002R\u000e\u0010\u0013\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\u00020\u00048\u0000X\u0081T\u00a2\u0006\b\n\u0000\u0012\u0004\b\u0015\u0010\u0002R\u0016\u0010\u0016\u001a\u00020\u00048\u0000X\u0081T\u00a2\u0006\b\n\u0000\u0012\u0004\b\u0017\u0010\u0002R\u0016\u0010\u0018\u001a\u00020\u00048\u0000X\u0081T\u00a2\u0006\b\n\u0000\u0012\u0004\b\u0019\u0010\u0002R\u000e\u0010\u001a\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u001b\u001a\u00020\u00048\u0000X\u0081T\u00a2\u0006\b\n\u0000\u0012\u0004\b\u001c\u0010\u0002R\u000e\u0010\u001d\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u001f\u001a\u00020\u00048\u0000X\u0081T\u00a2\u0006\b\n\u0000\u0012\u0004\b \u0010\u0002R\u0016\u0010!\u001a\u00020\u00048\u0000X\u0081T\u00a2\u0006\b\n\u0000\u0012\u0004\b\"\u0010\u0002\u00a8\u0006#"}, d2={"Lcom/vungle/ads/internal/presenter/MRAIDPresenter$Companion;", "", "()V", "ACTION", "", "ACTION_WITH_VALUE", "getACTION_WITH_VALUE$vungle_ads_release$annotations", "CLOSE", "getCLOSE$vungle_ads_release$annotations", "CONSENT_ACTION", "getCONSENT_ACTION$vungle_ads_release$annotations", "CREATIVE_HEARTBEAT", "getCREATIVE_HEARTBEAT$vungle_ads_release$annotations", "ERROR", "getERROR$vungle_ads_release$annotations", "HEARTBEAT_INTERVAL", "", "OPEN", "getOPEN$vungle_ads_release$annotations", "OPEN_NON_MRAID", "OPEN_PRIVACY", "getOPEN_PRIVACY$vungle_ads_release$annotations", "SET_ORIENTATION_PROPERTIES", "getSET_ORIENTATION_PROPERTIES$vungle_ads_release$annotations", "SUCCESSFUL_VIEW", "getSUCCESSFUL_VIEW$vungle_ads_release$annotations", "TAG", "TPAT", "getTPAT$vungle_ads_release$annotations", "USE_CUSTOM_CLOSE", "USE_CUSTOM_PRIVACY", "VIDEO_LENGTH", "getVIDEO_LENGTH$vungle_ads_release$annotations", "VIDEO_VIEWED", "getVIDEO_VIEWED$vungle_ads_release$annotations", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getACTION_WITH_VALUE$vungle_ads_release$annotations() {
        }

        public static /* synthetic */ void getCLOSE$vungle_ads_release$annotations() {
        }

        public static /* synthetic */ void getCONSENT_ACTION$vungle_ads_release$annotations() {
        }

        public static /* synthetic */ void getCREATIVE_HEARTBEAT$vungle_ads_release$annotations() {
        }

        public static /* synthetic */ void getERROR$vungle_ads_release$annotations() {
        }

        public static /* synthetic */ void getOPEN$vungle_ads_release$annotations() {
        }

        public static /* synthetic */ void getOPEN_PRIVACY$vungle_ads_release$annotations() {
        }

        public static /* synthetic */ void getSET_ORIENTATION_PROPERTIES$vungle_ads_release$annotations() {
        }

        public static /* synthetic */ void getSUCCESSFUL_VIEW$vungle_ads_release$annotations() {
        }

        public static /* synthetic */ void getTPAT$vungle_ads_release$annotations() {
        }

        public static /* synthetic */ void getVIDEO_LENGTH$vungle_ads_release$annotations() {
        }

        public static /* synthetic */ void getVIDEO_VIEWED$vungle_ads_release$annotations() {
        }
    }

}


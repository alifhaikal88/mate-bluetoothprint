/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.Intent
 *  com.google.protobuf.ByteString
 *  com.safedk.android.analytics.brandsafety.BrandSafetyUtils
 *  com.safedk.android.utils.Logger
 *  com.unity3d.ads.adplayer.AdPlayer
 *  com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$destroy
 *  com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$displayEventsRouter
 *  com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show
 *  com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$
 *  com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined
 *  com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$$inlined$filter
 *  com.unity3d.ads.adplayer.AndroidShowOptions
 *  com.unity3d.ads.adplayer.AndroidWebViewContainer
 *  com.unity3d.ads.adplayer.FullScreenWebViewDisplay
 *  com.unity3d.ads.adplayer.FullscreenAdPlayer
 *  com.unity3d.ads.adplayer.WebViewAdPlayer
 *  com.unity3d.ads.core.data.model.ShowEvent
 *  com.unity3d.ads.core.data.repository.DeviceInfoRepository
 *  com.unity3d.ads.core.data.repository.SessionRepository
 *  dalvik.annotation.SourceDebugExtension
 *  java.lang.Class
 *  java.lang.IllegalArgumentException
 *  java.lang.IllegalStateException
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CompletableDeferred
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.CoroutineScopeKt
 *  kotlinx.coroutines.Deferred
 *  kotlinx.coroutines.Job
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowKt
 *  kotlinx.coroutines.flow.MutableSharedFlow
 *  kotlinx.coroutines.flow.SharedFlow
 *  kotlinx.coroutines.flow.SharedFlowKt
 *  org.json.JSONObject
 */
package com.unity3d.ads.adplayer;

import android.content.Context;
import android.content.Intent;
import com.google.protobuf.ByteString;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer;
import com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer$show$;
import com.unity3d.ads.adplayer.AndroidShowOptions;
import com.unity3d.ads.adplayer.AndroidWebViewContainer;
import com.unity3d.ads.adplayer.DisplayMessage;
import com.unity3d.ads.adplayer.FullScreenWebViewDisplay;
import com.unity3d.ads.adplayer.FullscreenAdPlayer;
import com.unity3d.ads.adplayer.ShowOptions;
import com.unity3d.ads.adplayer.WebViewAdPlayer;
import com.unity3d.ads.core.data.datasource.VolumeSettingsChange;
import com.unity3d.ads.core.data.model.SessionChange;
import com.unity3d.ads.core.data.model.ShowEvent;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import dalvik.annotation.SourceDebugExtension;
import gateway.v1.AllowedPiiOuterClass;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import org.json.JSONObject;

@SourceDebugExtension(value="SMAP\nAndroidFullscreenWebViewAdPlayer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidFullscreenWebViewAdPlayer.kt\ncom/unity3d/ads/adplayer/AndroidFullscreenWebViewAdPlayer\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,113:1\n20#2:114\n22#2:118\n20#2:119\n22#2:123\n50#3:115\n55#3:117\n50#3:120\n55#3:122\n106#4:116\n106#4:121\n*S KotlinDebug\n*F\n+ 1 AndroidFullscreenWebViewAdPlayer.kt\ncom/unity3d/ads/adplayer/AndroidFullscreenWebViewAdPlayer\n*L\n49#1:114\n49#1:118\n58#1:119\n58#1:123\n49#1:115\n49#1:117\n58#1:120\n58#1:122\n49#1:116\n58#1:121\n*E\n")
@Metadata(d1={"\u0000\u00a8\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 J2\u00020\u00012\u00020\u0002:\u0001JB-\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u00a2\u0006\u0002\u0010\rJ\u0011\u0010#\u001a\u00020\u0010H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010$J\u0010\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0002J\u0019\u0010)\u001a\u00020\u00102\u0006\u0010*\u001a\u00020+H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010,J\u0019\u0010-\u001a\u00020\u00102\u0006\u0010*\u001a\u00020.H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010/J\u0019\u00100\u001a\u00020\u00102\u0006\u00101\u001a\u000202H\u0096A\u00f8\u0001\u0000\u00a2\u0006\u0002\u00103J\u0019\u00104\u001a\u00020\u00102\u0006\u00105\u001a\u000206H\u0096A\u00f8\u0001\u0000\u00a2\u0006\u0002\u00107J\u0011\u00108\u001a\u00020\u0010H\u0096A\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010$J\u0019\u00109\u001a\u00020\u00102\u0006\u0010:\u001a\u00020;H\u0096A\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010<J\u0019\u0010=\u001a\u00020\u00102\u0006\u00101\u001a\u00020 H\u0096A\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010>J\u0019\u0010?\u001a\u00020\u00102\u0006\u00101\u001a\u00020 H\u0096A\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010>J\u0019\u0010@\u001a\u00020\u00102\u0006\u0010A\u001a\u00020;H\u0096A\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010<J\u0019\u0010B\u001a\u00020\u00102\u0006\u0010C\u001a\u00020DH\u0096A\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010EJ\u0010\u0010F\u001a\u00020\u00102\u0006\u0010G\u001a\u00020HH\u0016J\u0011\u0010I\u001a\u00020\u0010H\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010$R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0018\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0096\u0005\u00a2\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u0014X\u0096\u0005\u00a2\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0014X\u0096\u0005\u00a2\u0006\u0006\u001a\u0004\b\u0019\u0010\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0012\u0010\u001a\u001a\u00020\u001bX\u0096\u0005\u00a2\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R$\u0010\u001e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020!0\u001f0\u0014X\u0096\u0005\u00a2\u0006\u0006\u001a\u0004\b\"\u0010\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006K"}, d2={"Lcom/unity3d/ads/adplayer/AndroidFullscreenWebViewAdPlayer;", "Lcom/unity3d/ads/adplayer/AdPlayer;", "Lcom/unity3d/ads/adplayer/FullscreenAdPlayer;", "webViewAdPlayer", "Lcom/unity3d/ads/adplayer/WebViewAdPlayer;", "opportunityId", "", "webViewContainer", "Lcom/unity3d/ads/adplayer/AndroidWebViewContainer;", "deviceInfoRepository", "Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;", "sessionRepository", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "(Lcom/unity3d/ads/adplayer/WebViewAdPlayer;Ljava/lang/String;Lcom/unity3d/ads/adplayer/AndroidWebViewContainer;Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;Lcom/unity3d/ads/core/data/repository/SessionRepository;)V", "loadEvent", "Lkotlinx/coroutines/Deferred;", "", "getLoadEvent", "()Lkotlinx/coroutines/Deferred;", "markCampaignStateAsShown", "Lkotlinx/coroutines/flow/Flow;", "getMarkCampaignStateAsShown", "()Lkotlinx/coroutines/flow/Flow;", "onShowEvent", "Lcom/unity3d/ads/core/data/model/ShowEvent;", "getOnShowEvent", "scope", "Lkotlinx/coroutines/CoroutineScope;", "getScope", "()Lkotlinx/coroutines/CoroutineScope;", "updateCampaignState", "Lkotlin/Pair;", "Lcom/google/protobuf/ByteString;", "", "getUpdateCampaignState", "destroy", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "displayEventsRouter", "Lkotlinx/coroutines/Job;", "displayMessage", "Lcom/unity3d/ads/adplayer/DisplayMessage;", "handleSessionChange", "change", "Lcom/unity3d/ads/core/data/model/SessionChange;", "(Lcom/unity3d/ads/core/data/model/SessionChange;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleVolumeSettingsChange", "Lcom/unity3d/ads/core/data/datasource/VolumeSettingsChange;", "(Lcom/unity3d/ads/core/data/datasource/VolumeSettingsChange;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onAllowedPiiChange", "value", "Lgateway/v1/AllowedPiiOuterClass$AllowedPii;", "(Lgateway/v1/AllowedPiiOuterClass$AllowedPii;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onBroadcastEvent", "event", "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestShow", "sendMuteChange", "isMuted", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendPrivacyFsmChange", "(Lcom/google/protobuf/ByteString;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendUserConsentChange", "sendVisibilityChange", "isVisible", "sendVolumeChange", "volume", "", "(DLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "show", "showOptions", "Lcom/unity3d/ads/adplayer/ShowOptions;", "terminate", "Companion", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class AndroidFullscreenWebViewAdPlayer
implements AdPlayer,
FullscreenAdPlayer {
    public static final Companion Companion = new Companion(null);
    private static final MutableSharedFlow<DisplayMessage> displayMessages = SharedFlowKt.MutableSharedFlow$default((int)0, (int)0, null, (int)7, null);
    private final DeviceInfoRepository deviceInfoRepository;
    private final String opportunityId;
    private final SessionRepository sessionRepository;
    private final WebViewAdPlayer webViewAdPlayer;
    private final AndroidWebViewContainer webViewContainer;

    public AndroidFullscreenWebViewAdPlayer(WebViewAdPlayer webViewAdPlayer, String string2, AndroidWebViewContainer androidWebViewContainer, DeviceInfoRepository deviceInfoRepository, SessionRepository sessionRepository) {
        Intrinsics.checkNotNullParameter((Object)webViewAdPlayer, (String)"webViewAdPlayer");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"opportunityId");
        Intrinsics.checkNotNullParameter((Object)androidWebViewContainer, (String)"webViewContainer");
        Intrinsics.checkNotNullParameter((Object)deviceInfoRepository, (String)"deviceInfoRepository");
        Intrinsics.checkNotNullParameter((Object)sessionRepository, (String)"sessionRepository");
        this.webViewAdPlayer = webViewAdPlayer;
        this.opportunityId = string2;
        this.webViewContainer = androidWebViewContainer;
        this.deviceInfoRepository = deviceInfoRepository;
        this.sessionRepository = sessionRepository;
    }

    public static final /* synthetic */ String access$getOpportunityId$p(AndroidFullscreenWebViewAdPlayer androidFullscreenWebViewAdPlayer) {
        return androidFullscreenWebViewAdPlayer.opportunityId;
    }

    public static final /* synthetic */ WebViewAdPlayer access$getWebViewAdPlayer$p(AndroidFullscreenWebViewAdPlayer androidFullscreenWebViewAdPlayer) {
        return androidFullscreenWebViewAdPlayer.webViewAdPlayer;
    }

    public static final /* synthetic */ AndroidWebViewContainer access$getWebViewContainer$p(AndroidFullscreenWebViewAdPlayer androidFullscreenWebViewAdPlayer) {
        return androidFullscreenWebViewAdPlayer.webViewContainer;
    }

    public static final /* synthetic */ Object access$handleSessionChange(AndroidFullscreenWebViewAdPlayer androidFullscreenWebViewAdPlayer, SessionChange sessionChange, Continuation continuation) {
        return androidFullscreenWebViewAdPlayer.handleSessionChange(sessionChange, (Continuation<? super Unit>)continuation);
    }

    public static final /* synthetic */ Object access$handleVolumeSettingsChange(AndroidFullscreenWebViewAdPlayer androidFullscreenWebViewAdPlayer, VolumeSettingsChange volumeSettingsChange, Continuation continuation) {
        return androidFullscreenWebViewAdPlayer.handleVolumeSettingsChange(volumeSettingsChange, (Continuation<? super Unit>)continuation);
    }

    public static final /* synthetic */ Object access$show$displayEventsRouter(AndroidFullscreenWebViewAdPlayer androidFullscreenWebViewAdPlayer, DisplayMessage displayMessage, Continuation continuation) {
        return AndroidFullscreenWebViewAdPlayer.show$displayEventsRouter(androidFullscreenWebViewAdPlayer, displayMessage, continuation);
    }

    private final Job displayEventsRouter(DisplayMessage displayMessage) {
        return BuildersKt.launch$default((CoroutineScope)this.getScope(), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(displayMessage, this, null){
            final /* synthetic */ DisplayMessage $displayMessage;
            int label;
            final /* synthetic */ AndroidFullscreenWebViewAdPlayer this$0;
            {
                this.$displayMessage = displayMessage;
                this.this$0 = androidFullscreenWebViewAdPlayer;
                super(2, continuation);
            }

            public final Continuation<Unit> create(Object object, Continuation<?> continuation) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return (this.create((Object)coroutineScope, continuation)).invokeSuspend((Object)Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object object) {
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int n2 = this.label;
                if (n2 != 0) {
                    if (n2 != 1 && n2 != 2 && n2 != 3 && n2 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure((Object)object);
                } else {
                    ResultKt.throwOnFailure((Object)object);
                    DisplayMessage displayMessage = this.$displayMessage;
                    if (displayMessage instanceof com.unity3d.ads.adplayer.DisplayMessage$DisplayReady) {
                        WebViewAdPlayer webViewAdPlayer = AndroidFullscreenWebViewAdPlayer.access$getWebViewAdPlayer$p(this.this$0);
                        Continuation continuation = (Continuation)this;
                        this.label = 1;
                        if (webViewAdPlayer.requestShow(continuation) == object2) {
                            return object2;
                        }
                    } else if (displayMessage instanceof com.unity3d.ads.adplayer.DisplayMessage$WebViewInstanceRequest) {
                        MutableSharedFlow<DisplayMessage> mutableSharedFlow = AndroidFullscreenWebViewAdPlayer.Companion.getDisplayMessages();
                        com.unity3d.ads.adplayer.DisplayMessage$WebViewInstanceResponse webViewInstanceResponse = new com.unity3d.ads.adplayer.DisplayMessage$WebViewInstanceResponse(this.$displayMessage.getOpportunityId(), AndroidFullscreenWebViewAdPlayer.access$getWebViewContainer$p(this.this$0).getWebView());
                        Continuation continuation = (Continuation)this;
                        this.label = 2;
                        if (mutableSharedFlow.emit((Object)webViewInstanceResponse, continuation) == object2) {
                            return object2;
                        }
                    } else if (displayMessage instanceof com.unity3d.ads.adplayer.DisplayMessage$VisibilityChanged) {
                        WebViewAdPlayer webViewAdPlayer = AndroidFullscreenWebViewAdPlayer.access$getWebViewAdPlayer$p(this.this$0);
                        boolean bl = ((com.unity3d.ads.adplayer.DisplayMessage$VisibilityChanged)this.$displayMessage).isVisible();
                        Continuation continuation = (Continuation)this;
                        this.label = 3;
                        if (webViewAdPlayer.sendVisibilityChange(bl, continuation) == object2) {
                            return object2;
                        }
                    } else if (displayMessage instanceof com.unity3d.ads.adplayer.DisplayMessage$DisplayError) {
                        AndroidFullscreenWebViewAdPlayer androidFullscreenWebViewAdPlayer = this.this$0;
                        Continuation continuation = (Continuation)this;
                        this.label = 4;
                        if (androidFullscreenWebViewAdPlayer.destroy((Continuation<? super Unit>)continuation) == object2) {
                            return object2;
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        }), (int)3, null);
    }

    private final Object handleSessionChange(SessionChange sessionChange, Continuation<? super Unit> continuation) {
        if (sessionChange instanceof SessionChange.UserConsentChange) {
            Object object = this.webViewAdPlayer.sendUserConsentChange(((SessionChange.UserConsentChange)sessionChange).getValue(), continuation);
            if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return object;
            }
            return Unit.INSTANCE;
        }
        if (sessionChange instanceof SessionChange.PrivacyFsmChange) {
            Object object = this.webViewAdPlayer.sendPrivacyFsmChange(((SessionChange.PrivacyFsmChange)sessionChange).getValue(), continuation);
            if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return object;
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    private final Object handleVolumeSettingsChange(VolumeSettingsChange volumeSettingsChange, Continuation<? super Unit> continuation) {
        if (volumeSettingsChange instanceof VolumeSettingsChange.MuteChange) {
            Object object = this.webViewAdPlayer.sendMuteChange(((VolumeSettingsChange.MuteChange)volumeSettingsChange).isMuted(), continuation);
            if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return object;
            }
            return Unit.INSTANCE;
        }
        if (volumeSettingsChange instanceof VolumeSettingsChange.VolumeChange) {
            Object object = this.webViewAdPlayer.sendVolumeChange(((VolumeSettingsChange.VolumeChange)volumeSettingsChange).getVolume(), continuation);
            if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return object;
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context context, Intent intent) {
        Logger.d((String)"SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (intent == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick((Intent)intent, (String)"com.unity3d.ads");
        context.startActivity(intent);
    }

    private static final /* synthetic */ Object show$displayEventsRouter(AndroidFullscreenWebViewAdPlayer androidFullscreenWebViewAdPlayer, DisplayMessage displayMessage, Continuation continuation) {
        androidFullscreenWebViewAdPlayer.displayEventsRouter(displayMessage);
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    public final Object destroy(Continuation<? super Unit> var1_1) {
        block6 : {
            block7 : {
                block4 : {
                    block5 : {
                        if (!(var1_1 instanceof destroy.1)) ** GOTO lbl-1000
                        var2_2 = var1_1;
                        if ((Integer.MIN_VALUE & var2_2.label) != 0) {
                            var2_2.label += Integer.MIN_VALUE;
                        } else lbl-1000: // 2 sources:
                        {
                            var2_2 = new ContinuationImpl(this, var1_1){
                                Object L$0;
                                int label;
                                /* synthetic */ Object result;
                                final /* synthetic */ AndroidFullscreenWebViewAdPlayer this$0;
                                {
                                    this.this$0 = androidFullscreenWebViewAdPlayer;
                                    super(continuation);
                                }

                                public final Object invokeSuspend(Object object) {
                                    this.result = object;
                                    this.label = Integer.MIN_VALUE | this.label;
                                    return this.this$0.destroy((Continuation<? super Unit>)((Continuation)this));
                                }
                            };
                        }
                        var3_3 = var2_2.result;
                        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        var5_5 = var2_2.label;
                        if (var5_5 == 0) break block4;
                        if (var5_5 == 1) break block5;
                        if (var5_5 != 2) throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        var10_6 = (AndroidFullscreenWebViewAdPlayer)var2_2.L$0;
                        ResultKt.throwOnFailure((Object)var3_3);
                        break block6;
                    }
                    var8_7 = (AndroidFullscreenWebViewAdPlayer)var2_2.L$0;
                    ResultKt.throwOnFailure((Object)var3_3);
                    break block7;
                }
                ResultKt.throwOnFailure((Object)var3_3);
                var6_8 = AndroidFullscreenWebViewAdPlayer.displayMessages;
                var7_9 = new DisplayMessage.DisplayFinishRequest(this.opportunityId);
                var2_2.L$0 = this;
                var2_2.label = 1;
                if (var6_8.emit((Object)var7_9, (Continuation)var2_2) == var4_4) {
                    return var4_4;
                }
                var8_7 = this;
            }
            var9_10 = var8_7.webViewContainer;
            var2_2.L$0 = var8_7;
            var2_2.label = 2;
            if (var9_10.destroy((Continuation)var2_2) == var4_4) {
                return var4_4;
            }
            var10_6 = var8_7;
        }
        CoroutineScopeKt.cancel$default((CoroutineScope)var10_6.getScope(), null, (int)1, null);
        return Unit.INSTANCE;
    }

    public Deferred<Unit> getLoadEvent() {
        return (Deferred)this.webViewAdPlayer.getLoadEvent();
    }

    public Flow<Unit> getMarkCampaignStateAsShown() {
        return this.webViewAdPlayer.getMarkCampaignStateAsShown();
    }

    public Flow<ShowEvent> getOnShowEvent() {
        return this.webViewAdPlayer.getOnShowEvent();
    }

    public CoroutineScope getScope() {
        return this.webViewAdPlayer.getScope();
    }

    public Flow<Pair<ByteString, Integer>> getUpdateCampaignState() {
        return this.webViewAdPlayer.getUpdateCampaignState();
    }

    public Object onAllowedPiiChange(AllowedPiiOuterClass.AllowedPii allowedPii, Continuation<? super Unit> continuation) {
        return this.webViewAdPlayer.onAllowedPiiChange(allowedPii, continuation);
    }

    public Object onBroadcastEvent(JSONObject jSONObject, Continuation<? super Unit> continuation) {
        return this.webViewAdPlayer.onBroadcastEvent(jSONObject, continuation);
    }

    public Object requestShow(Continuation<? super Unit> continuation) {
        return this.webViewAdPlayer.requestShow(continuation);
    }

    public Object sendMuteChange(boolean bl, Continuation<? super Unit> continuation) {
        return this.webViewAdPlayer.sendMuteChange(bl, continuation);
    }

    public Object sendPrivacyFsmChange(ByteString byteString, Continuation<? super Unit> continuation) {
        return this.webViewAdPlayer.sendPrivacyFsmChange(byteString, continuation);
    }

    public Object sendUserConsentChange(ByteString byteString, Continuation<? super Unit> continuation) {
        return this.webViewAdPlayer.sendUserConsentChange(byteString, continuation);
    }

    public Object sendVisibilityChange(boolean bl, Continuation<? super Unit> continuation) {
        return this.webViewAdPlayer.sendVisibilityChange(bl, continuation);
    }

    public Object sendVolumeChange(double d2, Continuation<? super Unit> continuation) {
        return this.webViewAdPlayer.sendVolumeChange(d2, continuation);
    }

    public void show(ShowOptions showOptions) {
        Intrinsics.checkNotNullParameter((Object)showOptions, (String)"showOptions");
        if (showOptions instanceof AndroidShowOptions) {
            Context context = ((AndroidShowOptions)showOptions).getContext();
            Intent intent = new Intent(context, FullScreenWebViewDisplay.class);
            intent.putExtra("opportunityId", this.opportunityId);
            intent.addFlags(268500992);
            FlowKt.launchIn((Flow)FlowKt.onEach((Flow)((Flow)new Flow<DisplayMessage>((Flow)displayMessages, this){
                final /* synthetic */ Flow $this_unsafeTransform$inlined;
                final /* synthetic */ AndroidFullscreenWebViewAdPlayer this$0;
                {
                    this.$this_unsafeTransform$inlined = flow;
                    this.this$0 = androidFullscreenWebViewAdPlayer;
                }

                public Object collect(kotlinx.coroutines.flow.FlowCollector flowCollector, Continuation continuation) {
                    Object object = this.$this_unsafeTransform$inlined.collect(}
            }
        }
        java.lang.IllegalStateException: Inner class got unexpected class file - revert this change
        
        
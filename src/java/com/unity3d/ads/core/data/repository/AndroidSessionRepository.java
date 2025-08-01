/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.protobuf.ByteString
 *  com.google.protobuf.GeneratedMessageLite
 *  com.google.protobuf.GeneratedMessageLite$Builder
 *  com.unity3d.ads.core.data.datasource.ByteStringDataSource
 *  com.unity3d.ads.core.data.repository.AndroidSessionRepository$getGatewayCache
 *  com.unity3d.ads.core.data.repository.AndroidSessionRepository$getPrivacy
 *  com.unity3d.ads.core.data.repository.AndroidSessionRepository$getPrivacyFsm
 *  com.unity3d.ads.core.data.repository.AndroidSessionRepository$setPrivacy
 *  com.unity3d.ads.core.data.repository.AndroidSessionRepository$setPrivacyFsm
 *  com.unity3d.ads.core.data.repository.SessionRepository
 *  com.unity3d.ads.core.extensions.ProtobufExtensionsKt
 *  com.unity3d.services.core.properties.SdkProperties
 *  dalvik.annotation.SourceDebugExtension
 *  gateway.v1.NativeConfigurationOuterClass
 *  gateway.v1.NativeConfigurationOuterClass$DiagnosticEventsConfiguration
 *  gateway.v1.NativeConfigurationOuterClass$FeatureFlags
 *  gateway.v1.NativeConfigurationOuterClass$NativeConfiguration
 *  gateway.v1.SessionCountersKt
 *  gateway.v1.SessionCountersKt$Dsl
 *  gateway.v1.SessionCountersKt$Dsl$Companion
 *  java.lang.Boolean
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 *  java.util.UUID
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.flow.FlowKt
 *  kotlinx.coroutines.flow.MutableSharedFlow
 *  kotlinx.coroutines.flow.MutableStateFlow
 *  kotlinx.coroutines.flow.SharedFlow
 *  kotlinx.coroutines.flow.SharedFlowKt
 *  kotlinx.coroutines.flow.StateFlowKt
 */
package com.unity3d.ads.core.data.repository;

import com.google.protobuf.ByteString;
import com.google.protobuf.GeneratedMessageLite;
import com.unity3d.ads.core.data.datasource.ByteStringDataSource;
import com.unity3d.ads.core.data.model.InitializationState;
import com.unity3d.ads.core.data.model.SessionChange;
import com.unity3d.ads.core.data.repository.AndroidSessionRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.unity3d.services.core.properties.ClientProperties;
import com.unity3d.services.core.properties.SdkProperties;
import dalvik.annotation.SourceDebugExtension;
import gateway.v1.NativeConfigurationOuterClass;
import gateway.v1.SessionCountersKt;
import gateway.v1.SessionCountersOuterClass;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlowKt;

@SourceDebugExtension(value="SMAP\nAndroidSessionRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidSessionRepository.kt\ncom/unity3d/ads/core/data/repository/AndroidSessionRepository\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 3 SessionCountersKt.kt\ngateway/v1/SessionCountersKtKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,113:1\n198#2,5:114\n230#2,5:119\n198#2,5:124\n230#2,5:129\n230#2,3:134\n233#2,2:139\n230#2,3:141\n233#2,2:146\n230#2,5:148\n230#2,5:153\n230#2,5:158\n230#2,5:163\n230#2,5:168\n230#2,5:173\n77#3:137\n77#3:144\n1#4:138\n1#4:145\n*S KotlinDebug\n*F\n+ 1 AndroidSessionRepository.kt\ncom/unity3d/ads/core/data/repository/AndroidSessionRepository\n*L\n29#1:114,5\n30#1:119,5\n41#1:124,5\n46#1:129,5\n49#1:134,3\n49#1:139,2\n55#1:141,3\n55#1:146,2\n63#1:148,5\n68#1:153,5\n73#1:158,5\n78#1:163,5\n83#1:168,5\n112#1:173,5\n50#1:137\n56#1:144\n50#1:138\n56#1:145\n*E\n")
@Metadata(d1={"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0011\u0010O\u001a\u00020\u000bH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010PJ\u0011\u0010Q\u001a\u00020\u000bH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010PJ\u0011\u0010R\u001a\u00020\u000bH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010PJ\b\u0010S\u001a\u00020TH\u0016J\b\u0010U\u001a\u00020TH\u0016J\u0019\u0010V\u001a\u00020T2\u0006\u0010!\u001a\u00020\u000bH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010WJ\u0019\u0010X\u001a\u00020T2\u0006\u0010!\u001a\u00020\u000bH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010WJ\u0019\u0010Y\u001a\u00020T2\u0006\u0010!\u001a\u00020\u000bH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010WR\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\f\u001a\u0010\u0012\f\u0012\n \u000e*\u0004\u0018\u00010\r0\r0\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00130\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\u00020\u001e8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R4\u0010\"\u001a\n \u000e*\u0004\u0018\u00010\r0\r2\u000e\u0010!\u001a\n \u000e*\u0004\u0018\u00010\r0\r8V@VX\u0096\u000e\u00a2\u0006\f\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R$\u0010'\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u000b8V@VX\u0096\u000e\u00a2\u0006\f\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u0010,\u001a\u00020\r2\u0006\u0010!\u001a\u00020\r8V@VX\u0096\u000e\u00a2\u0006\f\u001a\u0004\b-\u0010$\"\u0004\b.\u0010&R$\u0010/\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u00118V@VX\u0096\u000e\u00a2\u0006\f\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0014\u00104\u001a\u00020\u00138VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b4\u00105R\u0014\u00106\u001a\u00020\u00138VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b6\u00105R\u0014\u00107\u001a\u00020\u00138VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b7\u00105R$\u00108\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u00078V@VX\u0096\u000e\u00a2\u0006\f\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00160>X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b?\u0010@R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R$\u0010A\u001a\u00020\u00192\u0006\u0010!\u001a\u00020\u00198V@VX\u0096\u000e\u00a2\u0006\f\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u0014\u0010F\u001a\u00020\u000b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\bG\u0010)R$\u0010H\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u000b8V@VX\u0096\u000e\u00a2\u0006\f\u001a\u0004\bI\u0010)\"\u0004\bJ\u0010+R$\u0010K\u001a\u00020\u00132\u0006\u0010!\u001a\u00020\u00138V@VX\u0096\u000e\u00a2\u0006\f\u001a\u0004\bL\u00105\"\u0004\bM\u0010N\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006Z"}, d2={"Lcom/unity3d/ads/core/data/repository/AndroidSessionRepository;", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "gatewayCacheDataSource", "Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;", "privacyDataSource", "fsmDataSource", "defaultNativeConfiguration", "Lgateway/v1/NativeConfigurationOuterClass$NativeConfiguration;", "(Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;Lgateway/v1/NativeConfigurationOuterClass$NativeConfiguration;)V", "_currentState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/google/protobuf/ByteString;", "_gameId", "", "kotlin.jvm.PlatformType", "_gatewayUrl", "_initializationState", "Lcom/unity3d/ads/core/data/model/InitializationState;", "_isTestModeEnabled", "", "_onChange", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/unity3d/ads/core/data/model/SessionChange;", "_sdkConfiguration", "_sessionCounters", "Lgateway/v1/SessionCountersOuterClass$SessionCounters;", "_sessionId", "_sessionToken", "_shouldInitialize", "featureFlags", "Lgateway/v1/NativeConfigurationOuterClass$FeatureFlags;", "getFeatureFlags", "()Lgateway/v1/NativeConfigurationOuterClass$FeatureFlags;", "value", "gameId", "getGameId", "()Ljava/lang/String;", "setGameId", "(Ljava/lang/String;)V", "gatewayState", "getGatewayState", "()Lcom/google/protobuf/ByteString;", "setGatewayState", "(Lcom/google/protobuf/ByteString;)V", "gatewayUrl", "getGatewayUrl", "setGatewayUrl", "initializationState", "getInitializationState", "()Lcom/unity3d/ads/core/data/model/InitializationState;", "setInitializationState", "(Lcom/unity3d/ads/core/data/model/InitializationState;)V", "isDiagnosticsEnabled", "()Z", "isSdkInitialized", "isTestModeEnabled", "nativeConfiguration", "getNativeConfiguration", "()Lgateway/v1/NativeConfigurationOuterClass$NativeConfiguration;", "setNativeConfiguration", "(Lgateway/v1/NativeConfigurationOuterClass$NativeConfiguration;)V", "onChange", "Lkotlinx/coroutines/flow/SharedFlow;", "getOnChange", "()Lkotlinx/coroutines/flow/SharedFlow;", "sessionCounters", "getSessionCounters", "()Lgateway/v1/SessionCountersOuterClass$SessionCounters;", "setSessionCounters", "(Lgateway/v1/SessionCountersOuterClass$SessionCounters;)V", "sessionId", "getSessionId", "sessionToken", "getSessionToken", "setSessionToken", "shouldInitialize", "getShouldInitialize", "setShouldInitialize", "(Z)V", "getGatewayCache", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPrivacy", "getPrivacyFsm", "incrementLoadRequestAdmCount", "", "incrementLoadRequestCount", "setGatewayCache", "(Lcom/google/protobuf/ByteString;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setPrivacy", "setPrivacyFsm", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class AndroidSessionRepository
implements SessionRepository {
    private final MutableStateFlow<ByteString> _currentState;
    private MutableStateFlow<String> _gameId;
    private final MutableStateFlow<String> _gatewayUrl;
    private final MutableStateFlow<InitializationState> _initializationState;
    private final MutableStateFlow<Boolean> _isTestModeEnabled;
    private MutableSharedFlow<SessionChange> _onChange;
    private final MutableStateFlow<NativeConfigurationOuterClass.NativeConfiguration> _sdkConfiguration;
    private final MutableStateFlow<SessionCountersOuterClass.SessionCounters> _sessionCounters;
    private final MutableStateFlow<ByteString> _sessionId;
    private final MutableStateFlow<ByteString> _sessionToken;
    private final MutableStateFlow<Boolean> _shouldInitialize;
    private final ByteStringDataSource fsmDataSource;
    private final ByteStringDataSource gatewayCacheDataSource;
    private final SharedFlow<SessionChange> onChange;
    private final ByteStringDataSource privacyDataSource;

    public AndroidSessionRepository(ByteStringDataSource byteStringDataSource, ByteStringDataSource byteStringDataSource2, ByteStringDataSource byteStringDataSource3, NativeConfigurationOuterClass.NativeConfiguration nativeConfiguration) {
        MutableSharedFlow mutableSharedFlow;
        Intrinsics.checkNotNullParameter((Object)byteStringDataSource, (String)"gatewayCacheDataSource");
        Intrinsics.checkNotNullParameter((Object)byteStringDataSource2, (String)"privacyDataSource");
        Intrinsics.checkNotNullParameter((Object)byteStringDataSource3, (String)"fsmDataSource");
        Intrinsics.checkNotNullParameter((Object)nativeConfiguration, (String)"defaultNativeConfiguration");
        this.gatewayCacheDataSource = byteStringDataSource;
        this.privacyDataSource = byteStringDataSource2;
        this.fsmDataSource = byteStringDataSource3;
        this._onChange = mutableSharedFlow = SharedFlowKt.MutableSharedFlow$default((int)0, (int)0, null, (int)7, null);
        this.onChange = FlowKt.asSharedFlow((MutableSharedFlow)mutableSharedFlow);
        this._gameId = StateFlowKt.MutableStateFlow((Object)ClientProperties.getGameId());
        UUID uUID = UUID.randomUUID();
        Intrinsics.checkNotNullExpressionValue((Object)uUID, (String)"randomUUID()");
        this._sessionId = StateFlowKt.MutableStateFlow((Object)ProtobufExtensionsKt.toByteString((UUID)uUID));
        this._isTestModeEnabled = StateFlowKt.MutableStateFlow((Object)SdkProperties.isTestMode());
        GeneratedMessageLite generatedMessageLite = SessionCountersOuterClass.SessionCounters.newBuilder().build();
        Intrinsics.checkNotNullExpressionValue((Object)generatedMessageLite, (String)"newBuilder().build()");
        this._sessionCounters = StateFlowKt.MutableStateFlow((Object)generatedMessageLite);
        ByteString byteString = ByteString.EMPTY;
        Intrinsics.checkNotNullExpressionValue((Object)byteString, (String)"EMPTY");
        this._sessionToken = StateFlowKt.MutableStateFlow((Object)byteString);
        ByteString byteString2 = ByteString.EMPTY;
        Intrinsics.checkNotNullExpressionValue((Object)byteString2, (String)"EMPTY");
        this._currentState = StateFlowKt.MutableStateFlow((Object)byteString2);
        this._sdkConfiguration = StateFlowKt.MutableStateFlow((Object)nativeConfiguration);
        this._gatewayUrl = StateFlowKt.MutableStateFlow((Object)"http://gateway.unityads.unity3d.com/v1");
        this._initializationState = StateFlowKt.MutableStateFlow((Object)((Object)InitializationState.NOT_INITIALIZED));
        this._shouldInitialize = StateFlowKt.MutableStateFlow((Object)true);
    }

    public NativeConfigurationOuterClass.FeatureFlags getFeatureFlags() {
        NativeConfigurationOuterClass.FeatureFlags featureFlags = this.getNativeConfiguration().getFeatureFlags();
        Intrinsics.checkNotNullExpressionValue((Object)featureFlags, (String)"nativeConfiguration.featureFlags");
        return featureFlags;
    }

    public String getGameId() {
        String string2;
        Object object;
        MutableStateFlow<String> mutableStateFlow = this._gameId;
        do {
            object = mutableStateFlow.getValue();
            (String)object;
        } while (!mutableStateFlow.compareAndSet(object, (Object)(string2 = ClientProperties.getGameId())));
        return string2;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    public Object getGatewayCache(Continuation<? super ByteString> var1_1) {
        if (!(var1_1 instanceof getGatewayCache.1)) ** GOTO lbl-1000
        var2_2 = var1_1;
        if ((Integer.MIN_VALUE & var2_2.label) != 0) {
            var2_2.label += Integer.MIN_VALUE;
        } else lbl-1000: // 2 sources:
        {
            var2_2 = new ContinuationImpl(this, var1_1){
                int label;
                /* synthetic */ Object result;
                final /* synthetic */ AndroidSessionRepository this$0;
                {
                    this.this$0 = androidSessionRepository;
                    super(continuation);
                }

                public final Object invokeSuspend(Object object) {
                    this.result = object;
                    this.label = Integer.MIN_VALUE | this.label;
                    return this.this$0.getGatewayCache((Continuation<? super ByteString>)((Continuation)this));
                }
            };
        }
        var3_3 = var2_2.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        var5_5 = var2_2.label;
        if (var5_5 != 0) {
            if (var5_5 != 1) throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            ResultKt.throwOnFailure((Object)var3_3);
        } else {
            ResultKt.throwOnFailure((Object)var3_3);
            var6_6 = this.gatewayCacheDataSource;
            var2_2.label = 1;
            var3_3 = var6_6.get((Continuation)var2_2);
            if (var3_3 == var4_4) {
                return var4_4;
            }
        }
        var7_7 = ((ByteStringStoreOuterClass.ByteStringStore)var3_3).getData();
        Intrinsics.checkNotNullExpressionValue((Object)var7_7, (String)"gatewayCacheDataSource.get().data");
        return var7_7;
    }

    public ByteString getGatewayState() {
        return (ByteString)this._currentState.getValue();
    }

    public String getGatewayUrl() {
        return (String)this._gatewayUrl.getValue();
    }

    public InitializationState getInitializationState() {
        return (InitializationState)((Object)this._initializationState.getValue());
    }

    public NativeConfigurationOuterClass.NativeConfiguration getNativeConfiguration() {
        return (NativeConfigurationOuterClass.NativeConfiguration)this._sdkConfiguration.getValue();
    }

    public SharedFlow<SessionChange> getOnChange() {
        return this.onChange;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    public Object getPrivacy(Continuation<? super ByteString> var1_1) {
        if (!(var1_1 instanceof getPrivacy.1)) ** GOTO lbl-1000
        var2_2 = var1_1;
        if ((Integer.MIN_VALUE & var2_2.label) != 0) {
            var2_2.label += Integer.MIN_VALUE;
        } else lbl-1000: // 2 sources:
        {
            var2_2 = new ContinuationImpl(this, var1_1){
                int label;
                /* synthetic */ Object result;
                final /* synthetic */ AndroidSessionRepository this$0;
                {
                    this.this$0 = androidSessionRepository;
                    super(continuation);
                }

                public final Object invokeSuspend(Object object) {
                    this.result = object;
                    this.label = Integer.MIN_VALUE | this.label;
                    return this.this$0.getPrivacy((Continuation<? super ByteString>)((Continuation)this));
                }
            };
        }
        var3_3 = var2_2.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        var5_5 = var2_2.label;
        if (var5_5 != 0) {
            if (var5_5 != 1) throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            ResultKt.throwOnFailure((Object)var3_3);
        } else {
            ResultKt.throwOnFailure((Object)var3_3);
            var6_6 = this.privacyDataSource;
            var2_2.label = 1;
            var3_3 = var6_6.get((Continuation)var2_2);
            if (var3_3 == var4_4) {
                return var4_4;
            }
        }
        var7_7 = ((ByteStringStoreOuterClass.ByteStringStore)var3_3).getData();
        Intrinsics.checkNotNullExpressionValue((Object)var7_7, (String)"privacyDataSource.get().data");
        return var7_7;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    public Object getPrivacyFsm(Continuation<? super ByteString> var1_1) {
        if (!(var1_1 instanceof getPrivacyFsm.1)) ** GOTO lbl-1000
        var2_2 = var1_1;
        if ((Integer.MIN_VALUE & var2_2.label) != 0) {
            var2_2.label += Integer.MIN_VALUE;
        } else lbl-1000: // 2 sources:
        {
            var2_2 = new ContinuationImpl(this, var1_1){
                int label;
                /* synthetic */ Object result;
                final /* synthetic */ AndroidSessionRepository this$0;
                {
                    this.this$0 = androidSessionRepository;
                    super(continuation);
                }

                public final Object invokeSuspend(Object object) {
                    this.result = object;
                    this.label = Integer.MIN_VALUE | this.label;
                    return this.this$0.getPrivacyFsm((Continuation<? super ByteString>)((Continuation)this));
                }
            };
        }
        var3_3 = var2_2.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        var5_5 = var2_2.label;
        if (var5_5 != 0) {
            if (var5_5 != 1) throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            ResultKt.throwOnFailure((Object)var3_3);
        } else {
            ResultKt.throwOnFailure((Object)var3_3);
            var6_6 = this.fsmDataSource;
            var2_2.label = 1;
            var3_3 = var6_6.get((Continuation)var2_2);
            if (var3_3 == var4_4) {
                return var4_4;
            }
        }
        var7_7 = ((ByteStringStoreOuterClass.ByteStringStore)var3_3).getData();
        Intrinsics.checkNotNullExpressionValue((Object)var7_7, (String)"fsmDataSource.get().data");
        return var7_7;
    }

    public SessionCountersOuterClass.SessionCounters getSessionCounters() {
        return (SessionCountersOuterClass.SessionCounters)this._sessionCounters.getValue();
    }

    public ByteString getSessionId() {
        return (ByteString)this._sessionId.getValue();
    }

    public ByteString getSessionToken() {
        return (ByteString)this._sessionToken.getValue();
    }

    public boolean getShouldInitialize() {
        return (Boolean)this._shouldInitialize.getValue();
    }

    public void incrementLoadRequestAdmCount() {
        SessionCountersKt.Dsl dsl;
        Object object;
        MutableStateFlow<SessionCountersOuterClass.SessionCounters> mutableStateFlow = this._sessionCounters;
        do {
            object = mutableStateFlow.getValue();
            SessionCountersOuterClass.SessionCounters sessionCounters = (SessionCountersOuterClass.SessionCounters)object;
            SessionCountersKt.Dsl.Companion companion = SessionCountersKt.Dsl.Companion;
            GeneratedMessageLite.Builder builder = sessionCounters.toBuilder();
            Intrinsics.checkNotNullExpressionValue((Object)builder, (String)"this.toBuilder()");
            dsl = companion._create((SessionCountersOuterClass.SessionCounters.Builder)builder);
            dsl.setLoadRequestsAdm(1 + dsl.getLoadRequestsAdm());
        } while (!mutableStateFlow.compareAndSet(object, (Object)dsl._build()));
    }

    public void incrementLoadRequestCount() {
        SessionCountersKt.Dsl dsl;
        Object object;
        MutableStateFlow<SessionCountersOuterClass.SessionCounters> mutableStateFlow = this._sessionCounters;
        do {
            object = mutableStateFlow.getValue();
            SessionCountersOuterClass.SessionCounters sessionCounters = (SessionCountersOuterClass.SessionCounters)object;
            SessionCountersKt.Dsl.Companion companion = SessionCountersKt.Dsl.Companion;
            GeneratedMessageLite.Builder builder = sessionCounters.toBuilder();
            Intrinsics.checkNotNullExpressionValue((Object)builder, (String)"this.toBuilder()");
            dsl = companion._create((SessionCountersOuterClass.SessionCounters.Builder)builder);
            dsl.setLoadRequests(1 + dsl.getLoadRequests());
        } while (!mutableStateFlow.compareAndSet(object, (Object)dsl._build()));
    }

    public boolean isDiagnosticsEnabled() {
        return this.getNativeConfiguration().getDiagnosticEvents().getEnabled();
    }

    public boolean isSdkInitialized() {
        return this.getInitializationState() == InitializationState.INITIALIZED_SUCCESSFULLY;
    }

    public boolean isTestModeEnabled() {
        Boolean bl;
        Object object;
        MutableStateFlow<Boolean> mutableStateFlow = this._isTestModeEnabled;
        do {
            object = mutableStateFlow.getValue();
            ((Boolean)object).booleanValue();
        } while (!mutableStateFlow.compareAndSet(object, (Object)(bl = Boolean.valueOf((boolean)SdkProperties.isTestMode()))));
        return bl;
    }

    public void setGameId(String string2) {
        Object object;
        MutableStateFlow<String> mutableStateFlow = this._gameId;
        do {
            object = mutableStateFlow.getValue();
            (String)object;
            ClientProperties.setGameId(string2);
        } while (!mutableStateFlow.compareAndSet(object, (Object)string2));
    }

    public Object setGatewayCache(ByteString byteString, Continuation<? super Unit> continuation) {
        Object object = this.gatewayCacheDataSource.set(byteString, continuation);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    public void setGatewayState(ByteString byteString) {
        Object object;
        Intrinsics.checkNotNullParameter((Object)byteString, (String)"value");
        MutableStateFlow<ByteString> mutableStateFlow = this._currentState;
        do {
            object = mutableStateFlow.getValue();
            (ByteString)object;
        } while (!mutableStateFlow.compareAndSet(object, (Object)byteString));
    }

    public void setGatewayUrl(String string2) {
        Object object;
        Intrinsics.checkNotNullParameter((Object)string2, (String)"value");
        MutableStateFlow<String> mutableStateFlow = this._gatewayUrl;
        do {
            object = mutableStateFlow.getValue();
            (String)object;
        } while (!mutableStateFlow.compareAndSet(object, (Object)string2));
    }

    public void setInitializationState(InitializationState initializationState) {
        Object object;
        Intrinsics.checkNotNullParameter((Object)((Object)initializationState), (String)"value");
        MutableStateFlow<InitializationState> mutableStateFlow = this._initializationState;
        do {
            object = mutableStateFlow.getValue();
            (InitializationState)((Object)object);
        } while (!mutableStateFlow.compareAndSet(object, (Object)initializationState));
    }

    public void setNativeConfiguration(NativeConfigurationOuterClass.NativeConfiguration nativeConfiguration) {
        Object object;
        Intrinsics.checkNotNullParameter((Object)nativeConfiguration, (String)"value");
        MutableStateFlow<NativeConfigurationOuterClass.NativeConfiguration> mutableStateFlow = this._sdkConfiguration;
        do {
            object = mutableStateFlow.getValue();
            (NativeConfigurationOuterClass.NativeConfiguration)object;
        } while (!mutableStateFlow.compareAndSet(object, (Object)nativeConfiguration));
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    public Object setPrivacy(ByteString var1_1, Continuation<? super Unit> var2_2) {
        if (!(var2_2 instanceof setPrivacy.1)) ** GOTO lbl-1000
        var3_3 = var2_2;
        if ((Integer.MIN_VALUE & var3_3.label) != 0) {
            var3_3.label += Integer.MIN_VALUE;
        } else lbl-1000: // 2 sources:
        {
            var3_3 = new ContinuationImpl(this, var2_2){
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;
                final /* synthetic */ AndroidSessionRepository this$0;
                {
                    this.this$0 = androidSessionRepository;
                    super(continuation);
                }

                public final Object invokeSuspend(Object object) {
                    this.result = object;
                    this.label = Integer.MIN_VALUE | this.label;
                    return this.this$0.setPrivacy(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        var4_4 = var3_3.result;
        var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        var6_6 = var3_3.label;
        if (var6_6 != 0) {
            if (var6_6 != 1) {
                if (var6_6 != 2) throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                ResultKt.throwOnFailure((Object)var4_4);
                return Unit.INSTANCE;
            }
            var1_1 = (ByteString)var3_3.L$1;
            var8_7 = (AndroidSessionRepository)var3_3.L$0;
            ResultKt.throwOnFailure((Object)var4_4);
        } else {
            ResultKt.throwOnFailure((Object)var4_4);
            var7_8 = this.privacyDataSource;
            var3_3.L$0 = this;
            var3_3.L$1 = var1_1;
            var3_3.label = 1;
            if (var7_8.set(var1_1, (Continuation)var3_3) == var5_5) {
                return var5_5;
            }
            var8_7 = this;
        }
        var9_9 = var8_7._onChange;
        var10_10 = new SessionChange.UserConsentChange(var1_1);
        var3_3.L$0 = null;
        var3_3.L$1 = null;
        var3_3.label = 2;
        if (var9_9.emit((Object)var10_10, (Continuation)var3_3) != var5_5) return Unit.INSTANCE;
        return var5_5;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    public Object setPrivacyFsm(ByteString var1_1, Continuation<? super Unit> var2_2) {
        if (!(var2_2 instanceof setPrivacyFsm.1)) ** GOTO lbl-1000
        var3_3 = var2_2;
        if ((Integer.MIN_VALUE & var3_3.label) != 0) {
            var3_3.label += Integer.MIN_VALUE;
        } else lbl-1000: // 2 sources:
        {
            var3_3 = new ContinuationImpl(this, var2_2){
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;
                final /* synthetic */ AndroidSessionRepository this$0;
                {
                    this.this$0 = androidSessionRepository;
                    super(continuation);
                }

                public final Object invokeSuspend(Object object) {
                    this.result = object;
                    this.label = Integer.MIN_VALUE | this.label;
                    return this.this$0.setPrivacyFsm(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        var4_4 = var3_3.result;
        var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        var6_6 = var3_3.label;
        if (var6_6 != 0) {
            if (var6_6 != 1) {
                if (var6_6 != 2) throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                ResultKt.throwOnFailure((Object)var4_4);
                return Unit.INSTANCE;
            }
            var1_1 = (ByteString)var3_3.L$1;
            var8_7 = (AndroidSessionRepository)var3_3.L$0;
            ResultKt.throwOnFailure((Object)var4_4);
        } else {
            ResultKt.throwOnFailure((Object)var4_4);
            var7_8 = this.fsmDataSource;
            var3_3.L$0 = this;
            var3_3.L$1 = var1_1;
            var3_3.label = 1;
            if (var7_8.set(var1_1, (Continuation)var3_3) == var5_5) {
                return var5_5;
            }
            var8_7 = this;
        }
        var9_9 = var8_7._onChange;
        var10_10 = new SessionChange.PrivacyFsmChange(var1_1);
        var3_3.L$0 = null;
        var3_3.L$1 = null;
        var3_3.label = 2;
        if (var9_9.emit((Object)var10_10, (Continuation)var3_3) != var5_5) return Unit.INSTANCE;
        return var5_5;
    }

    public void setSessionCounters(SessionCountersOuterClass.SessionCounters sessionCounters) {
        Object object;
        Intrinsics.checkNotNullParameter((Object)sessionCounters, (String)"value");
        MutableStateFlow<SessionCountersOuterClass.SessionCounters> mutableStateFlow = this._sessionCounters;
        do {
            object = mutableStateFlow.getValue();
            (SessionCountersOuterClass.SessionCounters)object;
        } while (!mutableStateFlow.compareAndSet(object, (Object)sessionCounters));
    }

    public void setSessionToken(ByteString byteString) {
        Object object;
        Intrinsics.checkNotNullParameter((Object)byteString, (String)"value");
        MutableStateFlow<ByteString> mutableStateFlow = this._sessionToken;
        do {
            object = mutableStateFlow.getValue();
            (ByteString)object;
        } while (!mutableStateFlow.compareAndSet(object, (Object)byteString));
    }

    public void setShouldInitialize(boolean bl) {
        Object object;
        MutableStateFlow<Boolean> mutableStateFlow = this._shouldInitialize;
        do {
            object = mutableStateFlow.getValue();
            ((Boolean)object).booleanValue();
        } while (!mutableStateFlow.compareAndSet(object, (Object)bl));
    }
}


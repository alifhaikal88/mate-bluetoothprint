/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.unity3d.ads.IUnityAdsLoadListener
 *  com.unity3d.ads.UnityAdsShowOptions
 *  com.unity3d.ads.core.configuration.AlternativeFlowReader
 *  com.unity3d.services.UnityAdsSDK$initialize
 *  com.unity3d.services.UnityAdsSDK$load
 *  com.unity3d.services.UnityAdsSDK$show
 *  com.unity3d.services.UnityAdsSDK$special$
 *  com.unity3d.services.UnityAdsSDK$special$$inlined
 *  com.unity3d.services.UnityAdsSDK$special$$inlined$inject
 *  com.unity3d.services.UnityAdsSDK$special$$inlined$inject$default
 *  com.unity3d.services.core.di.IServiceComponent
 *  dalvik.annotation.SourceDebugExtension
 *  java.lang.Object
 *  java.lang.String
 *  kotlin.Lazy
 *  kotlin.LazyKt
 *  kotlin.LazyThreadSafetyMode
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.Job
 */
package com.unity3d.services;

import android.content.Context;
import com.unity3d.ads.IUnityAdsLoadListener;
import com.unity3d.ads.IUnityAdsShowListener;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.ads.UnityAdsShowOptions;
import com.unity3d.ads.core.configuration.AlternativeFlowReader;
import com.unity3d.ads.core.domain.InitializeBoldSDK;
import com.unity3d.ads.core.domain.LegacyShowUseCase;
import com.unity3d.services.UnityAdsSDK;
import com.unity3d.services.UnityAdsSDK$special$;
import com.unity3d.services.core.di.IServiceComponent;
import com.unity3d.services.core.di.IServiceProvider;
import com.unity3d.services.core.domain.task.InitializeSDK;
import dalvik.annotation.SourceDebugExtension;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

@SourceDebugExtension(value="SMAP\nUnityAdsSDK.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UnityAdsSDK.kt\ncom/unity3d/services/UnityAdsSDK\n+ 2 IServiceComponent.kt\ncom/unity3d/services/core/di/IServiceComponentKt\n*L\n1#1,66:1\n29#2,5:67\n29#2,5:72\n29#2,5:77\n29#2,5:82\n29#2,5:87\n29#2,5:92\n*S KotlinDebug\n*F\n+ 1 UnityAdsSDK.kt\ncom/unity3d/services/UnityAdsSDK\n*L\n26#1:67,5\n27#1:72,5\n28#1:77,5\n30#1:82,5\n31#1:87,5\n32#1:92,5\n*E\n")
@Metadata(d1={"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010\"\u001a\u00020#J \u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*J\"\u0010+\u001a\u00020#2\u0006\u0010%\u001a\u00020&2\b\u0010,\u001a\u0004\u0018\u00010-2\b\u0010)\u001a\u0004\u0018\u00010.R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\b\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0017\u0010\b\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0018\u001a\u00020\u00198BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001c\u0010\b\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010\u001d\u001a\u00020\u001e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b!\u0010\b\u001a\u0004\b\u001f\u0010 \u00a8\u0006/"}, d2={"Lcom/unity3d/services/UnityAdsSDK;", "Lcom/unity3d/services/core/di/IServiceComponent;", "()V", "alternativeFlowReader", "Lcom/unity3d/ads/core/configuration/AlternativeFlowReader;", "getAlternativeFlowReader", "()Lcom/unity3d/ads/core/configuration/AlternativeFlowReader;", "alternativeFlowReader$delegate", "Lkotlin/Lazy;", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "context$delegate", "initializeBoldSDK", "Lcom/unity3d/ads/core/domain/InitializeBoldSDK;", "getInitializeBoldSDK", "()Lcom/unity3d/ads/core/domain/InitializeBoldSDK;", "initializeBoldSDK$delegate", "initializeSDK", "Lcom/unity3d/services/core/domain/task/InitializeSDK;", "getInitializeSDK", "()Lcom/unity3d/services/core/domain/task/InitializeSDK;", "initializeSDK$delegate", "sdkScope", "Lkotlinx/coroutines/CoroutineScope;", "getSdkScope", "()Lkotlinx/coroutines/CoroutineScope;", "sdkScope$delegate", "showBoldSDK", "Lcom/unity3d/ads/core/domain/LegacyShowUseCase;", "getShowBoldSDK", "()Lcom/unity3d/ads/core/domain/LegacyShowUseCase;", "showBoldSDK$delegate", "initialize", "Lkotlinx/coroutines/Job;", "load", "placementId", "", "loadOptions", "Lcom/unity3d/ads/UnityAdsLoadOptions;", "listener", "Lcom/unity3d/ads/IUnityAdsLoadListener;", "show", "showOptions", "Lcom/unity3d/ads/UnityAdsShowOptions;", "Lcom/unity3d/ads/IUnityAdsShowListener;", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class UnityAdsSDK
implements IServiceComponent {
    public static final UnityAdsSDK INSTANCE;
    private static final Lazy alternativeFlowReader$delegate;
    private static final Lazy context$delegate;
    private static final Lazy initializeBoldSDK$delegate;
    private static final Lazy initializeSDK$delegate;
    private static final Lazy sdkScope$delegate;
    private static final Lazy showBoldSDK$delegate;

    static {
        UnityAdsSDK unityAdsSDK;
        INSTANCE = unityAdsSDK = new UnityAdsSDK();
        IServiceComponent iServiceComponent = unityAdsSDK;
        sdkScope$delegate = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.NONE, (Function0)((Function0)new Function0<CoroutineScope>(iServiceComponent, "sdk"){
            final /* synthetic */ String $named;
            final /* synthetic */ IServiceComponent $this_inject;
            {
                this.$this_inject = iServiceComponent;
                this.$named = string2;
                super(0);
            }

            public final CoroutineScope invoke() {
                IServiceComponent iServiceComponent = this.$this_inject;
                String string2 = this.$named;
                return iServiceComponent.getServiceProvider().getRegistry().getService(string2, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(CoroutineScope.class));
            }
        }));
        IServiceComponent iServiceComponent2 = unityAdsSDK;
        initializeSDK$delegate = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.NONE, (Function0)((Function0)new Function0<InitializeSDK>(iServiceComponent2, ""){
            final /* synthetic */ String $named;
            final /* synthetic */ IServiceComponent $this_inject;
            {
                this.$this_inject = iServiceComponent;
                this.$named = string2;
                super(0);
            }

            public final InitializeSDK invoke() {
                IServiceComponent iServiceComponent = this.$this_inject;
                String string2 = this.$named;
                return iServiceComponent.getServiceProvider().getRegistry().getService(string2, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(InitializeSDK.class));
            }
        }));
        IServiceComponent iServiceComponent3 = unityAdsSDK;
        alternativeFlowReader$delegate = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.NONE, (Function0)((Function0)new Function0<AlternativeFlowReader>(iServiceComponent3, ""){
            final /* synthetic */ String $named;
            final /* synthetic */ IServiceComponent $this_inject;
            {
                this.$this_inject = iServiceComponent;
                this.$named = string2;
                super(0);
            }

            public final AlternativeFlowReader invoke() {
                IServiceComponent iServiceComponent = this.$this_inject;
                String string2 = this.$named;
                return iServiceComponent.getServiceProvider().getRegistry().getService(string2, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(AlternativeFlowReader.class));
            }
        }));
        IServiceComponent iServiceComponent4 = unityAdsSDK;
        initializeBoldSDK$delegate = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.NONE, (Function0)((Function0)new Function0<InitializeBoldSDK>(iServiceComponent4, ""){
            final /* synthetic */ String $named;
            final /* synthetic */ IServiceComponent $this_inject;
            {
                this.$this_inject = iServiceComponent;
                this.$named = string2;
                super(0);
            }

            public final InitializeBoldSDK invoke() {
                IServiceComponent iServiceComponent = this.$this_inject;
                String string2 = this.$named;
                return iServiceComponent.getServiceProvider().getRegistry().getService(string2, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(InitializeBoldSDK.class));
            }
        }));
        IServiceComponent iServiceComponent5 = unityAdsSDK;
        showBoldSDK$delegate = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.NONE, (Function0)((Function0)new Function0<LegacyShowUseCase>(iServiceComponent5, ""){
            final /* synthetic */ String $named;
            final /* synthetic */ IServiceComponent $this_inject;
            {
                this.$this_inject = iServiceComponent;
                this.$named = string2;
                super(0);
            }

            public final LegacyShowUseCase invoke() {
                IServiceComponent iServiceComponent = this.$this_inject;
                String string2 = this.$named;
                return iServiceComponent.getServiceProvider().getRegistry().getService(string2, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(LegacyShowUseCase.class));
            }
        }));
        IServiceComponent iServiceComponent6 = unityAdsSDK;
        context$delegate = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.NONE, (Function0)((Function0)new Function0<Context>(iServiceComponent6, ""){
            final /* synthetic */ String $named;
            final /* synthetic */ IServiceComponent $this_inject;
            {
                this.$this_inject = iServiceComponent;
                this.$named = string2;
                super(0);
            }

            public final Context invoke() {
                IServiceComponent iServiceComponent = this.$this_inject;
                String string2 = this.$named;
                return iServiceComponent.getServiceProvider().getRegistry().getService(string2, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(Context.class));
            }
        }));
    }

    private UnityAdsSDK() {
    }

    public static final /* synthetic */ AlternativeFlowReader access$getAlternativeFlowReader(UnityAdsSDK unityAdsSDK) {
        return unityAdsSDK.getAlternativeFlowReader();
    }

    public static final /* synthetic */ Context access$getContext(UnityAdsSDK unityAdsSDK) {
        return unityAdsSDK.getContext();
    }

    public static final /* synthetic */ InitializeBoldSDK access$getInitializeBoldSDK(UnityAdsSDK unityAdsSDK) {
        return unityAdsSDK.getInitializeBoldSDK();
    }

    public static final /* synthetic */ InitializeSDK access$getInitializeSDK(UnityAdsSDK unityAdsSDK) {
        return unityAdsSDK.getInitializeSDK();
    }

    public static final /* synthetic */ LegacyShowUseCase access$getShowBoldSDK(UnityAdsSDK unityAdsSDK) {
        return unityAdsSDK.getShowBoldSDK();
    }

    private final AlternativeFlowReader getAlternativeFlowReader() {
        return (AlternativeFlowReader)alternativeFlowReader$delegate.getValue();
    }

    private final Context getContext() {
        return (Context)context$delegate.getValue();
    }

    private final InitializeBoldSDK getInitializeBoldSDK() {
        return (InitializeBoldSDK)initializeBoldSDK$delegate.getValue();
    }

    private final InitializeSDK getInitializeSDK() {
        return (InitializeSDK)initializeSDK$delegate.getValue();
    }

    private final CoroutineScope getSdkScope() {
        return (CoroutineScope)sdkScope$delegate.getValue();
    }

    private final LegacyShowUseCase getShowBoldSDK() {
        return (LegacyShowUseCase)showBoldSDK$delegate.getValue();
    }

    public IServiceProvider getServiceProvider() {
        return IServiceComponent.DefaultImpls.getServiceProvider(this);
    }

    public final Job initialize() {
        return BuildersKt.launch$default((CoroutineScope)this.getSdkScope(), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null){
            int label;

            public final Continuation<Unit> create(Object object, Continuation<?> continuation) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return (this.create((Object)coroutineScope, continuation)).invokeSuspend((Object)Unit.INSTANCE);
            }

            /*
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object object) {
                Object object2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int n2 = this.label;
                if (n2 != 0) {
                    if (n2 != 1) {
                        if (n2 != 2) throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        kotlin.ResultKt.throwOnFailure((Object)object);
                        ((kotlin.Result)object).unbox-impl();
                        return Unit.INSTANCE;
                    } else {
                        kotlin.ResultKt.throwOnFailure((Object)object);
                    }
                    return Unit.INSTANCE;
                } else {
                    kotlin.ResultKt.throwOnFailure((Object)object);
                    if (UnityAdsSDK.access$getAlternativeFlowReader(UnityAdsSDK.INSTANCE).invoke()) {
                        InitializeBoldSDK initializeBoldSDK = UnityAdsSDK.access$getInitializeBoldSDK(UnityAdsSDK.INSTANCE);
                        Continuation continuation = (Continuation)this;
                        this.label = 1;
                        if (initializeBoldSDK.invoke((Continuation<? super Unit>)continuation) != object2) return Unit.INSTANCE;
                        return object2;
                    }
                    InitializeSDK initializeSDK = UnityAdsSDK.access$getInitializeSDK(UnityAdsSDK.INSTANCE);
                    com.unity3d.services.core.domain.task.BaseParams baseParams = com.unity3d.services.core.domain.task.EmptyParams.INSTANCE;
                    Continuation continuation = (Continuation)this;
                    this.label = 2;
                    if (initializeSDK.invoke-gIAlu-s(baseParams, continuation) != object2) return Unit.INSTANCE;
                    return object2;
                }
            }
        }), (int)3, null);
    }

    public final Job load(String string2, UnityAdsLoadOptions unityAdsLoadOptions, IUnityAdsLoadListener iUnityAdsLoadListener) {
        Intrinsics.checkNotNullParameter((Object)string2, (String)"placementId");
        Intrinsics.checkNotNullParameter((Object)((Object)unityAdsLoadOptions), (String)"loadOptions");
        return BuildersKt.launch$default((CoroutineScope)this.getSdkScope(), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(string2, unityAdsLoadOptions, iUnityAdsLoadListener, null){
            final /* synthetic */ IUnityAdsLoadListener $listener;
            final /* synthetic */ UnityAdsLoadOptions $loadOptions;
            final /* synthetic */ String $placementId;
            int label;
            {
                this.$placementId = string2;
                this.$loadOptions = unityAdsLoadOptions;
                this.$listener = iUnityAdsLoadListener;
                super(2, continuation);
            }

            public final Continuation<Unit> create(Object object, Continuation<?> continuation) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return (this.create((Object)coroutineScope, continuation)).invokeSuspend((Object)Unit.INSTANCE);
            }

            /*
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object object) {
                Object object2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int n2 = this.label;
                if (n2 != 0) {
                    if (n2 != 1) throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    kotlin.ResultKt.throwOnFailure((Object)object);
                    return Unit.INSTANCE;
                } else {
                    kotlin.ResultKt.throwOnFailure((Object)object);
                    if (!UnityAdsSDK.access$getAlternativeFlowReader(UnityAdsSDK.INSTANCE).invoke()) return Unit.INSTANCE;
                    com.unity3d.ads.core.domain.LegacyLoadUseCase legacyLoadUseCase = (com.unity3d.ads.core.domain.LegacyLoadUseCase)((IServiceComponent)UnityAdsSDK.INSTANCE).getServiceProvider().getRegistry().getService("", kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.unity3d.ads.core.domain.LegacyLoadUseCase.class));
                    Context context = UnityAdsSDK.access$getContext(UnityAdsSDK.INSTANCE);
                    String string2 = this.$placementId;
                    UnityAdsLoadOptions unityAdsLoadOptions = this.$loadOptions;
                    IUnityAdsLoadListener iUnityAdsLoadListener = this.$listener;
                    Continuation continuation = (Continuation)this;
                    this.label = 1;
                    if (legacyLoadUseCase.invoke(context, string2, unityAdsLoadOptions, iUnityAdsLoadListener, (Continuation<? super Unit>)continuation) != object2) return Unit.INSTANCE;
                    return object2;
                }
            }
        }), (int)3, null);
    }

    public final Job show(String string2, UnityAdsShowOptions unityAdsShowOptions, IUnityAdsShowListener iUnityAdsShowListener) {
        Intrinsics.checkNotNullParameter((Object)string2, (String)"placementId");
        return BuildersKt.launch$default((CoroutineScope)this.getSdkScope(), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(string2, unityAdsShowOptions, iUnityAdsShowListener, null){
            final /* synthetic */ IUnityAdsShowListener $listener;
            final /* synthetic */ String $placementId;
            final /* synthetic */ UnityAdsShowOptions $showOptions;
            int label;
            {
                this.$placementId = string2;
                this.$showOptions = unityAdsShowOptions;
                this.$listener = iUnityAdsShowListener;
                super(2, continuation);
            }

            public final Continuation<Unit> create(Object object, Continuation<?> continuation) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return (this.create((Object)coroutineScope, continuation)).invokeSuspend((Object)Unit.INSTANCE);
            }

            /*
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object object) {
                Object object2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int n2 = this.label;
                if (n2 != 0) {
                    if (n2 != 1) throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    kotlin.ResultKt.throwOnFailure((Object)object);
                    return Unit.INSTANCE;
                } else {
                    kotlin.ResultKt.throwOnFailure((Object)object);
                    if (!UnityAdsSDK.access$getAlternativeFlowReader(UnityAdsSDK.INSTANCE).invoke()) return Unit.INSTANCE;
                    LegacyShowUseCase legacyShowUseCase = UnityAdsSDK.access$getShowBoldSDK(UnityAdsSDK.INSTANCE);
                    Context context = UnityAdsSDK.access$getContext(UnityAdsSDK.INSTANCE);
                    String string2 = this.$placementId;
                    UnityAdsShowOptions unityAdsShowOptions = this.$showOptions;
                    IUnityAdsShowListener iUnityAdsShowListener = this.$listener;
                    Continuation continuation = (Continuation)this;
                    this.label = 1;
                    if (legacyShowUseCase.invoke(context, string2, unityAdsShowOptions, iUnityAdsShowListener, (Continuation<? super Unit>)continuation) != object2) return Unit.INSTANCE;
                    return object2;
                }
            }
        }), (int)3, null);
    }
}


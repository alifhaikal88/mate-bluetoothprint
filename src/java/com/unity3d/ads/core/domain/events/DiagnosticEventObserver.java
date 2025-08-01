/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.ads.core.data.repository.DiagnosticEventRepository
 *  com.unity3d.ads.core.domain.GetUniversalRequestForPayLoad
 *  com.unity3d.ads.core.domain.events.DiagnosticEventObserver$invoke
 *  com.unity3d.ads.core.domain.events.GetDiagnosticEventBatchRequest
 *  com.unity3d.ads.core.domain.work.BackgroundWorker
 *  java.lang.Boolean
 *  java.lang.Object
 *  java.lang.String
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineDispatcher
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.flow.MutableStateFlow
 *  kotlinx.coroutines.flow.StateFlowKt
 */
package com.unity3d.ads.core.domain.events;

import com.unity3d.ads.core.data.datasource.UniversalRequestDataSource;
import com.unity3d.ads.core.data.repository.DiagnosticEventRepository;
import com.unity3d.ads.core.domain.GetUniversalRequestForPayLoad;
import com.unity3d.ads.core.domain.events.DiagnosticEventObserver;
import com.unity3d.ads.core.domain.events.GetDiagnosticEventBatchRequest;
import com.unity3d.ads.core.domain.work.BackgroundWorker;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

@Metadata(d1={"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u00a2\u0006\u0002\u0010\u000eJ\u0011\u0010\u0012\u001a\u00020\u0013H\u0086B\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0014R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0015"}, d2={"Lcom/unity3d/ads/core/domain/events/DiagnosticEventObserver;", "", "getUniversalRequestForPayLoad", "Lcom/unity3d/ads/core/domain/GetUniversalRequestForPayLoad;", "getDiagnosticEventBatchRequest", "Lcom/unity3d/ads/core/domain/events/GetDiagnosticEventBatchRequest;", "defaultDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "diagnosticEventRepository", "Lcom/unity3d/ads/core/data/repository/DiagnosticEventRepository;", "universalRequestDataSource", "Lcom/unity3d/ads/core/data/datasource/UniversalRequestDataSource;", "backgroundWorker", "Lcom/unity3d/ads/core/domain/work/BackgroundWorker;", "(Lcom/unity3d/ads/core/domain/GetUniversalRequestForPayLoad;Lcom/unity3d/ads/core/domain/events/GetDiagnosticEventBatchRequest;Lkotlinx/coroutines/CoroutineDispatcher;Lcom/unity3d/ads/core/data/repository/DiagnosticEventRepository;Lcom/unity3d/ads/core/data/datasource/UniversalRequestDataSource;Lcom/unity3d/ads/core/domain/work/BackgroundWorker;)V", "isRunning", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "invoke", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class DiagnosticEventObserver {
    private final BackgroundWorker backgroundWorker;
    private final CoroutineDispatcher defaultDispatcher;
    private final DiagnosticEventRepository diagnosticEventRepository;
    private final GetDiagnosticEventBatchRequest getDiagnosticEventBatchRequest;
    private final GetUniversalRequestForPayLoad getUniversalRequestForPayLoad;
    private final MutableStateFlow<Boolean> isRunning;
    private final UniversalRequestDataSource universalRequestDataSource;

    public DiagnosticEventObserver(GetUniversalRequestForPayLoad getUniversalRequestForPayLoad, GetDiagnosticEventBatchRequest getDiagnosticEventBatchRequest, CoroutineDispatcher coroutineDispatcher, DiagnosticEventRepository diagnosticEventRepository, UniversalRequestDataSource universalRequestDataSource, BackgroundWorker backgroundWorker) {
        Intrinsics.checkNotNullParameter((Object)getUniversalRequestForPayLoad, (String)"getUniversalRequestForPayLoad");
        Intrinsics.checkNotNullParameter((Object)getDiagnosticEventBatchRequest, (String)"getDiagnosticEventBatchRequest");
        Intrinsics.checkNotNullParameter((Object)coroutineDispatcher, (String)"defaultDispatcher");
        Intrinsics.checkNotNullParameter((Object)diagnosticEventRepository, (String)"diagnosticEventRepository");
        Intrinsics.checkNotNullParameter((Object)universalRequestDataSource, (String)"universalRequestDataSource");
        Intrinsics.checkNotNullParameter((Object)backgroundWorker, (String)"backgroundWorker");
        this.getUniversalRequestForPayLoad = getUniversalRequestForPayLoad;
        this.getDiagnosticEventBatchRequest = getDiagnosticEventBatchRequest;
        this.defaultDispatcher = coroutineDispatcher;
        this.diagnosticEventRepository = diagnosticEventRepository;
        this.universalRequestDataSource = universalRequestDataSource;
        this.backgroundWorker = backgroundWorker;
        this.isRunning = StateFlowKt.MutableStateFlow((Object)false);
    }

    public static final /* synthetic */ BackgroundWorker access$getBackgroundWorker$p(DiagnosticEventObserver diagnosticEventObserver) {
        return diagnosticEventObserver.backgroundWorker;
    }

    public static final /* synthetic */ CoroutineDispatcher access$getDefaultDispatcher$p(DiagnosticEventObserver diagnosticEventObserver) {
        return diagnosticEventObserver.defaultDispatcher;
    }

    public static final /* synthetic */ DiagnosticEventRepository access$getDiagnosticEventRepository$p(DiagnosticEventObserver diagnosticEventObserver) {
        return diagnosticEventObserver.diagnosticEventRepository;
    }

    public static final /* synthetic */ GetDiagnosticEventBatchRequest access$getGetDiagnosticEventBatchRequest$p(DiagnosticEventObserver diagnosticEventObserver) {
        return diagnosticEventObserver.getDiagnosticEventBatchRequest;
    }

    public static final /* synthetic */ GetUniversalRequestForPayLoad access$getGetUniversalRequestForPayLoad$p(DiagnosticEventObserver diagnosticEventObserver) {
        return diagnosticEventObserver.getUniversalRequestForPayLoad;
    }

    public static final /* synthetic */ UniversalRequestDataSource access$getUniversalRequestDataSource$p(DiagnosticEventObserver diagnosticEventObserver) {
        return diagnosticEventObserver.universalRequestDataSource;
    }

    public static final /* synthetic */ MutableStateFlow access$isRunning$p(DiagnosticEventObserver diagnosticEventObserver) {
        return diagnosticEventObserver.isRunning;
    }

    public final Object invoke(Continuation<? super Unit> continuation) {
        Object object = BuildersKt.withContext((CoroutineContext)((CoroutineContext)this.defaultDispatcher), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
            int label;
            final /* synthetic */ DiagnosticEventObserver this$0;
            {
                this.this$0 = diagnosticEventObserver;
                super(2, continuation);
            }

            public final Continuation<Unit> create(Object object, Continuation<?> continuation) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return (this.create((Object)coroutineScope, continuation)).invokeSuspend((Object)Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object object) {
                java.lang.IllegalStateException illegalStateException;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    Boolean bl;
                    Object object2;
                    kotlin.ResultKt.throwOnFailure((Object)object);
                    MutableStateFlow mutableStateFlow = DiagnosticEventObserver.access$isRunning$p(this.this$0);
                    do {
                        object2 = mutableStateFlow.getValue();
                        bl = (Boolean)object2;
                        bl.booleanValue();
                    } while (!mutableStateFlow.compareAndSet(object2, (Object)kotlin.coroutines.jvm.internal.Boxing.boxBoolean((boolean)true)));
                    if (bl.booleanValue()) {
                        return Unit.INSTANCE;
                    }
                    kotlinx.coroutines.flow.FlowKt.launchIn((kotlinx.coroutines.flow.Flow)kotlinx.coroutines.flow.FlowKt.onEach((kotlinx.coroutines.flow.Flow)((kotlinx.coroutines.flow.Flow)DiagnosticEventObserver.access$getDiagnosticEventRepository$p(this.this$0).getDiagnosticEvents()), (Function2)((Function2)new Function2<java.util.List<? extends gateway.v1.DiagnosticEventRequestOuterClass$DiagnosticEvent>, Continuation<? super Unit>, Object>(this.this$0, null){
                        /* synthetic */ Object L$0;
                        int label;
                        final /* synthetic */ DiagnosticEventObserver this$0;
                        {
                            this.this$0 = diagnosticEventObserver;
                            super(2, continuation);
                        }

                        public final Continuation<Unit> create(Object object, Continuation<?> continuation) {
                            Function2<java.util.List<? extends gateway.v1.DiagnosticEventRequestOuterClass$DiagnosticEvent>, Continuation<? super Unit>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                            function2.L$0 = object;
                            return (Continuation)function2;
                        }

                        public final Object invoke(java.util.List<gateway.v1.DiagnosticEventRequestOuterClass$DiagnosticEvent> list, Continuation<? super Unit> continuation) {
                            return (this.create(list, continuation)).invokeSuspend((Object)Unit.INSTANCE);
                        }

                        public final Object invokeSuspend(Object object) {
                            String string;
                            block5 : {
                                Object object2;
                                block6 : {
                                    block2 : {
                                        block3 : {
                                            block4 : {
                                                object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                int n = this.label;
                                                if (n == 0) break block2;
                                                if (n == 1) break block3;
                                                if (n != 2) break block4;
                                                string = (String)this.L$0;
                                                kotlin.ResultKt.throwOnFailure((Object)object);
                                                break block5;
                                            }
                                            throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                        kotlin.ResultKt.throwOnFailure((Object)object);
                                        break block6;
                                    }
                                    kotlin.ResultKt.throwOnFailure((Object)object);
                                    java.util.List list = (java.util.List)this.L$0;
                                    DiagnosticEventObserver diagnosticEventObserver = this.this$0;
                                    gateway.v1.UniversalRequestKt$PayloadKt$Dsl$Companion companion = gateway.v1.UniversalRequestKt$PayloadKt$Dsl.Companion;
                                    gateway.v1.UniversalRequestOuterClass$UniversalRequest$Payload$Builder builder = gateway.v1.UniversalRequestOuterClass$UniversalRequest$Payload.newBuilder();
                                    Intrinsics.checkNotNullExpressionValue((Object)builder, (String)"newBuilder()");
                                    gateway.v1.UniversalRequestKt$PayloadKt$Dsl dsl = companion._create(builder);
                                    dsl.setDiagnosticEventRequest(DiagnosticEventObserver.access$getGetDiagnosticEventBatchRequest$p(diagnosticEventObserver).invoke(list));
                                    gateway.v1.UniversalRequestOuterClass$UniversalRequest$Payload payload = dsl._build();
                                    GetUniversalRequestForPayLoad getUniversalRequestForPayLoad = DiagnosticEventObserver.access$getGetUniversalRequestForPayLoad$p(this.this$0);
                                    Continuation continuation = (Continuation)this;
                                    this.label = 1;
                                    object = getUniversalRequestForPayLoad.invoke(payload, continuation);
                                    if (object == object2) {
                                        return object2;
                                    }
                                }
                                gateway.v1.UniversalRequestOuterClass$UniversalRequest universalRequest = (gateway.v1.UniversalRequestOuterClass$UniversalRequest)object;
                                String string2 = java.util.UUID.randomUUID().toString();
                                Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"randomUUID().toString()");
                                UniversalRequestDataSource universalRequestDataSource = DiagnosticEventObserver.access$getUniversalRequestDataSource$p(this.this$0);
                                byte[] arrby = universalRequest.toByteArray();
                                Intrinsics.checkNotNullExpressionValue((Object)arrby, (String)"fullRequest.toByteArray()");
                                com.google.protobuf.ByteString byteString = com.google.protobuf.kotlin.ByteStringsKt.toByteString((byte[])arrby);
                                Continuation continuation = (Continuation)this;
                                this.L$0 = string2;
                                this.label = 2;
                                if (universalRequestDataSource.set(string2, byteString, (Continuation<? super Unit>)continuation) == object2) {
                                    return object2;
                                }
                                string = string2;
                            }
                            com.unity3d.ads.core.domain.work.UniversalRequestWorkerData universalRequestWorkerData = new com.unity3d.ads.core.domain.work.UniversalRequestWorkerData(string);
                            BackgroundWorker backgroundWorker = DiagnosticEventObserver.access$getBackgroundWorker$p(this.this$0);
                            androidx.work.Constraints constraints = new androidx.work.Constraints$Builder().setRequiredNetworkType(androidx.work.NetworkType.CONNECTED).build();
                            Intrinsics.checkNotNullExpressionValue((Object)constraints, (String)"Builder()\n            .s\u2026TED)\n            .build()");
                            androidx.work.WorkRequest workRequest = ((androidx.work.OneTimeWorkRequest$Builder)((androidx.work.OneTimeWorkRequest$Builder)new androidx.work.OneTimeWorkRequest$Builder(com.unity3d.ads.core.domain.work.DiagnosticEventJob.class).setConstraints(constraints)).setInputData(universalRequestWorkerData.invoke())).build();
                            Intrinsics.checkNotNullExpressionValue((Object)workRequest, (String)"OneTimeWorkRequestBuilde\u2026a())\n            .build()");
                            androidx.work.OneTimeWorkRequest oneTimeWorkRequest = (androidx.work.OneTimeWorkRequest)workRequest;
                            backgroundWorker.getWorkManager().enqueue((androidx.work.WorkRequest)oneTimeWorkRequest);
                            return Unit.INSTANCE;
                        }
                    })), (CoroutineScope)kotlinx.coroutines.CoroutineScopeKt.CoroutineScope((CoroutineContext)((CoroutineContext)DiagnosticEventObserver.access$getDefaultDispatcher$p(this.this$0))));
                    return Unit.INSTANCE;
                }
                illegalStateException = new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw illegalStateException;
            }
        }), continuation);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }
}


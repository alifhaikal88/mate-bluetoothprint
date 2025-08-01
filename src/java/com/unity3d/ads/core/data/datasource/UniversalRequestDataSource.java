/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  UniversalRequestStoreOuterClass
 *  UniversalRequestStoreOuterClass$UniversalRequestStore
 *  androidx.datastore.core.DataStore
 *  com.google.protobuf.ByteString
 *  com.unity3d.ads.core.data.datasource.UniversalRequestDataSource$get
 *  com.unity3d.ads.core.data.datasource.UniversalRequestDataSource$remove
 *  com.unity3d.ads.core.data.datasource.UniversalRequestDataSource$set
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowCollector
 *  kotlinx.coroutines.flow.FlowKt
 */
package com.unity3d.ads.core.data.datasource;

import androidx.datastore.core.DataStore;
import com.google.protobuf.ByteString;
import com.unity3d.ads.core.data.datasource.UniversalRequestDataSource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0002\u0010\u0005J\u0011\u0010\u0006\u001a\u00020\u0004H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0007J\u0019\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\fJ!\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0010R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0011"}, d2={"Lcom/unity3d/ads/core/data/datasource/UniversalRequestDataSource;", "", "universalRequestStore", "Landroidx/datastore/core/DataStore;", "LUniversalRequestStoreOuterClass$UniversalRequestStore;", "(Landroidx/datastore/core/DataStore;)V", "get", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "remove", "", "key", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "set", "data", "Lcom/google/protobuf/ByteString;", "(Ljava/lang/String;Lcom/google/protobuf/ByteString;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class UniversalRequestDataSource {
    private final DataStore<UniversalRequestStoreOuterClass.UniversalRequestStore> universalRequestStore;

    public UniversalRequestDataSource(DataStore<UniversalRequestStoreOuterClass.UniversalRequestStore> dataStore) {
        Intrinsics.checkNotNullParameter(dataStore, (String)"universalRequestStore");
        this.universalRequestStore = dataStore;
    }

    public final Object get(Continuation<? super UniversalRequestStoreOuterClass.UniversalRequestStore> continuation) {
        return FlowKt.first((Flow)FlowKt.catch((Flow)this.universalRequestStore.getData(), (Function3)((Function3)new Function3<FlowCollector<? super UniversalRequestStoreOuterClass.UniversalRequestStore>, Throwable, Continuation<? super Unit>, Object>(null){
            private /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            int label;

            public final Object invoke(FlowCollector<? super UniversalRequestStoreOuterClass.UniversalRequestStore> flowCollector, Throwable throwable, Continuation<? super Unit> continuation) {
                Function3<FlowCollector<? super UniversalRequestStoreOuterClass.UniversalRequestStore>, Throwable, Continuation<? super Unit>, Object> function3 = new /* invalid duplicate definition of identical inner class */;
                function3.L$0 = flowCollector;
                function3.L$1 = throwable;
                return function3.invokeSuspend((Object)Unit.INSTANCE);
            }

            /*
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object object) {
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int n = this.label;
                if (n != 0) {
                    if (n != 1) throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    kotlin.ResultKt.throwOnFailure((Object)object);
                    return Unit.INSTANCE;
                } else {
                    kotlin.ResultKt.throwOnFailure((Object)object);
                    FlowCollector flowCollector = (FlowCollector)this.L$0;
                    Throwable throwable = (Throwable)this.L$1;
                    if (!(throwable instanceof androidx.datastore.core.CorruptionException)) throw throwable;
                    UniversalRequestStoreOuterClass.UniversalRequestStore universalRequestStore = UniversalRequestStoreOuterClass.UniversalRequestStore.getDefaultInstance();
                    Intrinsics.checkNotNullExpressionValue((Object)universalRequestStore, (String)"getDefaultInstance()");
                    Continuation continuation = (Continuation)this;
                    this.L$0 = null;
                    this.label = 1;
                    if (flowCollector.emit((Object)universalRequestStore, continuation) != object2) return Unit.INSTANCE;
                    return object2;
                }
            }
        })), continuation);
    }

    public final Object remove(String string, Continuation<? super Unit> continuation) {
        Object object = this.universalRequestStore.updateData((Function2)new Function2<UniversalRequestStoreOuterClass.UniversalRequestStore, Continuation<? super UniversalRequestStoreOuterClass.UniversalRequestStore>, Object>(string, null){
            final /* synthetic */ String $key;
            /* synthetic */ Object L$0;
            int label;
            {
                this.$key = string;
                super(2, continuation);
            }

            public final Continuation<Unit> create(Object object, Continuation<?> continuation) {
                Function2<UniversalRequestStoreOuterClass.UniversalRequestStore, Continuation<? super UniversalRequestStoreOuterClass.UniversalRequestStore>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                function2.L$0 = object;
                return (Continuation)function2;
            }

            public final Object invoke(UniversalRequestStoreOuterClass.UniversalRequestStore universalRequestStore, Continuation<? super UniversalRequestStoreOuterClass.UniversalRequestStore> continuation) {
                return (this.create((Object)universalRequestStore, continuation)).invokeSuspend((Object)Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object object) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    kotlin.ResultKt.throwOnFailure((Object)object);
                    UniversalRequestStoreOuterClass$UniversalRequestStore$Builder builder = (UniversalRequestStoreOuterClass$UniversalRequestStore$Builder)((UniversalRequestStoreOuterClass.UniversalRequestStore)this.L$0).toBuilder();
                    builder.removeUniversalRequestMap(this.$key);
                    com.google.protobuf.GeneratedMessageLite generatedMessageLite = builder.build();
                    Intrinsics.checkNotNullExpressionValue((Object)generatedMessageLite, (String)"dataBuilder.build()");
                    return generatedMessageLite;
                }
                throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }, continuation);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    public final Object set(String string, ByteString byteString, Continuation<? super Unit> continuation) {
        Object object = this.universalRequestStore.updateData((Function2)new Function2<UniversalRequestStoreOuterClass.UniversalRequestStore, Continuation<? super UniversalRequestStoreOuterClass.UniversalRequestStore>, Object>(string, byteString, null){
            final /* synthetic */ ByteString $data;
            final /* synthetic */ String $key;
            /* synthetic */ Object L$0;
            int label;
            {
                this.$key = string;
                this.$data = byteString;
                super(2, continuation);
            }

            public final Continuation<Unit> create(Object object, Continuation<?> continuation) {
                Function2<UniversalRequestStoreOuterClass.UniversalRequestStore, Continuation<? super UniversalRequestStoreOuterClass.UniversalRequestStore>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                function2.L$0 = object;
                return (Continuation)function2;
            }

            public final Object invoke(UniversalRequestStoreOuterClass.UniversalRequestStore universalRequestStore, Continuation<? super UniversalRequestStoreOuterClass.UniversalRequestStore> continuation) {
                return (this.create((Object)universalRequestStore, continuation)).invokeSuspend((Object)Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object object) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    kotlin.ResultKt.throwOnFailure((Object)object);
                    UniversalRequestStoreOuterClass$UniversalRequestStore$Builder builder = (UniversalRequestStoreOuterClass$UniversalRequestStore$Builder)((UniversalRequestStoreOuterClass.UniversalRequestStore)this.L$0).toBuilder();
                    builder.putUniversalRequestMap(this.$key, this.$data);
                    com.google.protobuf.GeneratedMessageLite generatedMessageLite = builder.build();
                    Intrinsics.checkNotNullExpressionValue((Object)generatedMessageLite, (String)"dataBuilder.build()");
                    return generatedMessageLite;
                }
                throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }, continuation);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }
}


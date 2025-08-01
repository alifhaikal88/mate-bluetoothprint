/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.ads.core.extensions.FlowExtensionsKt$timeoutAfter
 *  java.lang.Object
 *  java.lang.String
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowKt
 */
package com.unity3d.ads.core.extensions;

import com.unity3d.ads.core.extensions.FlowExtensionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(d1={"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u001aT\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u001c\u0010\u0007\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\b\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\f\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\r"}, d2={"timeoutAfter", "Lkotlinx/coroutines/flow/Flow;", "T", "timeoutMillis", "", "active", "", "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "", "(Lkotlinx/coroutines/flow/Flow;JZLkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/flow/Flow;", "unity-ads_release"}, k=2, mv={1, 8, 0}, xi=48)
public final class FlowExtensionsKt {
    public static final <T> Flow<T> timeoutAfter(Flow<? extends T> flow, long l, boolean bl, Function1<? super Continuation<? super Unit>, ? extends Object> function1) {
        Intrinsics.checkNotNullParameter(flow, (String)"<this>");
        Intrinsics.checkNotNullParameter(function1, (String)"block");
        Function2 function2 = new Function2<kotlinx.coroutines.channels.ProducerScope<? super T>, Continuation<? super Unit>, Object>(l, bl, function1, flow, null){
            final /* synthetic */ boolean $active;
            final /* synthetic */ Function1<Continuation<? super Unit>, Object> $block;
            final /* synthetic */ Flow<T> $this_timeoutAfter;
            final /* synthetic */ long $timeoutMillis;
            private /* synthetic */ Object L$0;
            int label;
            {
                this.$timeoutMillis = l;
                this.$active = bl;
                this.$block = function1;
                this.$this_timeoutAfter = flow;
                super(2, continuation);
            }

            public final Continuation<Unit> create(Object object, Continuation<?> continuation) {
                Function2<kotlinx.coroutines.channels.ProducerScope<? super T>, Continuation<? super Unit>, Object> function2 = new /* invalid duplicate definition of identical inner class */;
                function2.L$0 = object;
                return (Continuation)function2;
            }

            public final Object invoke(kotlinx.coroutines.channels.ProducerScope<? super T> producerScope, Continuation<? super Unit> continuation) {
                return (this.create(producerScope, continuation)).invokeSuspend((Object)Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object object) {
                block6 : {
                    Object object2;
                    block7 : {
                        block3 : {
                            block4 : {
                                block5 : {
                                    object2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    int n = this.label;
                                    if (n == 0) break block3;
                                    if (n == 1) break block4;
                                    if (n != 2) break block5;
                                    kotlin.ResultKt.throwOnFailure((Object)object);
                                    break block6;
                                }
                                throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            kotlin.ResultKt.throwOnFailure((Object)object);
                            break block7;
                        }
                        kotlin.ResultKt.throwOnFailure((Object)object);
                        kotlinx.coroutines.channels.ProducerScope producerScope = (kotlinx.coroutines.channels.ProducerScope)this.L$0;
                        kotlinx.coroutines.BuildersKt.launch$default((kotlinx.coroutines.CoroutineScope)((kotlinx.coroutines.CoroutineScope)producerScope), null, null, (Function2)((Function2)new Function2<kotlinx.coroutines.CoroutineScope, Continuation<? super Unit>, Object>(this.$this_timeoutAfter, producerScope, null){
                            final /* synthetic */ kotlinx.coroutines.channels.ProducerScope<T> $$this$channelFlow;
                            final /* synthetic */ Flow<T> $this_timeoutAfter;
                            int label;
                            {
                                this.$this_timeoutAfter = flow;
                                this.$$this$channelFlow = producerScope;
                                super(2, continuation);
                            }

                            public final Continuation<Unit> create(Object object, Continuation<?> continuation) {
                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                            }

                            public final Object invoke(kotlinx.coroutines.CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                return (this.create((Object)coroutineScope, continuation)).invokeSuspend((Object)Unit.INSTANCE);
                            }

                            /*
                             * Enabled force condition propagation
                             * Lifted jumps to return sites
                             */
                            public final Object invokeSuspend(Object object) {
                                Object object2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                int n = this.label;
                                if (n != 0) {
                                    if (n != 1) throw new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    kotlin.ResultKt.throwOnFailure((Object)object);
                                } else {
                                    kotlin.ResultKt.throwOnFailure((Object)object);
                                    Flow<T> flow = this.$this_timeoutAfter;
                                    kotlinx.coroutines.flow.FlowCollector flowCollector = }
                            }
                        }
                    }
                }
            }
            java.lang.IllegalStateException: Inner class got unexpected class file - revert this change
            
            
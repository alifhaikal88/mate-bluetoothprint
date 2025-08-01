/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  dalvik.annotation.SourceDebugExtension
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.Locale
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 */
package com.unity3d.services.core.device.reader.pii;

import dalvik.annotation.SourceDebugExtension;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0007"}, d2={"Lcom/unity3d/services/core/device/reader/pii/NonBehavioralFlag;", "", "(Ljava/lang/String;I)V", "UNKNOWN", "TRUE", "FALSE", "Companion", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class NonBehavioralFlag
extends Enum<NonBehavioralFlag> {
    private static final /* synthetic */ NonBehavioralFlag[] $VALUES;
    public static final Companion Companion;
    public static final /* enum */ NonBehavioralFlag FALSE;
    public static final /* enum */ NonBehavioralFlag TRUE;
    public static final /* enum */ NonBehavioralFlag UNKNOWN;

    static {
        UNKNOWN = new NonBehavioralFlag();
        TRUE = new NonBehavioralFlag();
        FALSE = new NonBehavioralFlag();
        $VALUES = arrnonBehavioralFlag = new NonBehavioralFlag[]{NonBehavioralFlag.UNKNOWN, NonBehavioralFlag.TRUE, NonBehavioralFlag.FALSE};
        Companion = new Companion(null);
    }

    public static NonBehavioralFlag valueOf(String string2) {
        return (NonBehavioralFlag)Enum.valueOf(NonBehavioralFlag.class, (String)string2);
    }

    public static NonBehavioralFlag[] values() {
        return (NonBehavioralFlag[])$VALUES.clone();
    }

    @SourceDebugExtension(value="SMAP\nNonBehavioralFlag.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NonBehavioralFlag.kt\ncom/unity3d/services/core/device/reader/pii/NonBehavioralFlag$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,12:1\n1#2:13\n*E\n")
    @Metadata(d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2={"Lcom/unity3d/services/core/device/reader/pii/NonBehavioralFlag$Companion;", "", "()V", "fromString", "Lcom/unity3d/services/core/device/reader/pii/NonBehavioralFlag;", "value", "", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final NonBehavioralFlag fromString(String string2) {
            Object object;
            Intrinsics.checkNotNullParameter((Object)string2, (String)"value");
            try {
                String string3 = string2.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"this as java.lang.String).toUpperCase(Locale.ROOT)");
                object = Result.constructor-impl((Object)((Object)NonBehavioralFlag.valueOf(string3)));
            }
            catch (Throwable throwable) {
                object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
            }
            NonBehavioralFlag nonBehavioralFlag = NonBehavioralFlag.UNKNOWN;
            if (Result.isFailure-impl((Object)object)) {
                object = nonBehavioralFlag;
            }
            return (NonBehavioralFlag)((Object)object);
        }
    }

}


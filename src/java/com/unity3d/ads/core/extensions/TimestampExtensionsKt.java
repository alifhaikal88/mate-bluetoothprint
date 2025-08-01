/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.protobuf.GeneratedMessageLite
 *  com.google.protobuf.Timestamp
 *  com.google.protobuf.Timestamp$Builder
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 */
package com.unity3d.ads.core.extensions;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Timestamp;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\n\u0010\u0004\u001a\u00020\u0003*\u00020\u0003\u00a8\u0006\u0005"}, d2={"fromMillis", "Lcom/google/protobuf/Timestamp;", "millis", "", "duration", "unity-ads_release"}, k=2, mv={1, 8, 0}, xi=48)
public final class TimestampExtensionsKt {
    public static final long duration(long l) {
        return System.nanoTime() - l;
    }

    public static final Timestamp fromMillis(long l) {
        Timestamp.Builder builder = Timestamp.newBuilder();
        long l2 = 1000;
        GeneratedMessageLite generatedMessageLite = builder.setSeconds(l / l2).setNanos((int)(l % l2 * (long)1000000)).build();
        Intrinsics.checkNotNullExpressionValue((Object)generatedMessageLite, (String)"newBuilder().setSeconds(\u2026000000).toInt())).build()");
        return (Timestamp)generatedMessageLite;
    }
}


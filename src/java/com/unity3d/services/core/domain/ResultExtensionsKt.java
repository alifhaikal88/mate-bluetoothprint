/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Exception
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.jvm.internal.Intrinsics
 */
package com.unity3d.services.core.domain;

import com.unity3d.services.core.domain.task.InitializationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u0000\u001c\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\u000e\b\u0000\u0010\u0001\u0018\u0001*\u00060\u0002j\u0002`\u0003*\u0006\u0012\u0002\b\u00030\u0004H\u0086\b\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0005\u001a)\u0010\u0006\u001a\u0002H\u0001\"\u000e\b\u0000\u0010\u0001\u0018\u0001*\u00060\u0002j\u0002`\u0003*\u0006\u0012\u0002\b\u00030\u0004H\u0086\b\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0005\u001a\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b*\u0006\u0012\u0002\b\u00030\u0004\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\t\u001a\u0016\u0010\n\u001a\u00020\b*\u0006\u0012\u0002\b\u00030\u0004\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u000b"}, d2={"getCustomExceptionOrNull", "E", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Lkotlin/Result;", "(Ljava/lang/Object;)Ljava/lang/Exception;", "getCustomExceptionOrThrow", "getInitializationExceptionOrNull", "Lcom/unity3d/services/core/domain/task/InitializationException;", "(Ljava/lang/Object;)Lcom/unity3d/services/core/domain/task/InitializationException;", "getInitializationExceptionOrThrow", "unity-ads_release"}, k=2, mv={1, 8, 0}, xi=48)
public final class ResultExtensionsKt {
    public static final /* synthetic */ <E extends Exception> E getCustomExceptionOrNull(Object object) {
        Throwable throwable = Result.exceptionOrNull-impl((Object)object);
        Intrinsics.reifiedOperationMarker((int)3, (String)"E");
        if (throwable instanceof Exception) {
            return (E)((Object)((Exception)throwable));
        }
        return null;
    }

    public static final /* synthetic */ <E extends Exception> E getCustomExceptionOrThrow(Object object) {
        Throwable throwable = Result.exceptionOrNull-impl((Object)object);
        Intrinsics.reifiedOperationMarker((int)3, (String)"E");
        if (throwable instanceof Exception) {
            return (E)((Object)((Exception)throwable));
        }
        throw new IllegalArgumentException("Wrong Exception type found");
    }

    public static final InitializationException getInitializationExceptionOrNull(Object object) {
        Throwable throwable = Result.exceptionOrNull-impl((Object)object);
        if (throwable instanceof InitializationException) {
            return (InitializationException)throwable;
        }
        return null;
    }

    public static final InitializationException getInitializationExceptionOrThrow(Object object) {
        Throwable throwable = Result.exceptionOrNull-impl((Object)object);
        if (throwable instanceof InitializationException) {
            return (InitializationException)throwable;
        }
        throw new IllegalArgumentException("Wrong Exception type found");
    }
}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Thread
 *  java.util.Arrays
 *  java.util.Locale
 *  java.util.concurrent.ThreadFactory
 *  java.util.concurrent.atomic.AtomicInteger
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 */
package com.ironsource.environment.thread;

import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2={"Lcom/ironsource/environment/thread/IronSourceThreadFactory;", "Ljava/util/concurrent/ThreadFactory;", "()V", "counter", "Ljava/util/concurrent/atomic/AtomicInteger;", "newThread", "Ljava/lang/Thread;", "r", "Ljava/lang/Runnable;", "environment_release"}, k=1, mv={1, 7, 1}, xi=48)
final class c
implements ThreadFactory {
    private final AtomicInteger a = new AtomicInteger();

    public final Thread newThread(Runnable runnable) {
        Intrinsics.checkNotNullParameter((Object)runnable, (String)"r");
        Locale locale = Locale.ENGLISH;
        Object[] arrobject = new Object[]{"IronSourceThread", this.a.incrementAndGet()};
        String string2 = String.format((Locale)locale, (String)"%s-%d", (Object[])Arrays.copyOf((Object[])arrobject, (int)2));
        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"format(locale, format, *args)");
        return new Thread(runnable, string2);
    }
}


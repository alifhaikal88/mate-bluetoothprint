/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.util.concurrent.CountDownLatch
 */
package com.ironsource.environment.thread;

import com.ironsource.environment.thread.IronSourceThreadManager;
import java.util.concurrent.CountDownLatch;

public final class IronSourceThreadManager$$ExternalSyntheticLambda0
implements Runnable {
    public final /* synthetic */ Runnable f$0;
    public final /* synthetic */ CountDownLatch f$1;

    public /* synthetic */ IronSourceThreadManager$$ExternalSyntheticLambda0(Runnable runnable, CountDownLatch countDownLatch) {
        this.f$0 = runnable;
        this.f$1 = countDownLatch;
    }

    public final void run() {
        IronSourceThreadManager.$r8$lambda$J39jn4CGjPhik5WTaU7w4mmfzTw(this.f$0, this.f$1);
    }
}


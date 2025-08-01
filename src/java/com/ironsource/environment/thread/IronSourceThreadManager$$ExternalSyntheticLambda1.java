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

public final class IronSourceThreadManager$$ExternalSyntheticLambda1
implements Runnable {
    public final /* synthetic */ CountDownLatch f$0;

    public /* synthetic */ IronSourceThreadManager$$ExternalSyntheticLambda1(CountDownLatch countDownLatch) {
        this.f$0 = countDownLatch;
    }

    public final void run() {
        IronSourceThreadManager.$r8$lambda$dP6sSaX7_LanCWgYHE3YnAop4Y4(this.f$0);
    }
}


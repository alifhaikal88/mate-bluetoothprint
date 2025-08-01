/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.dycreator.bus.EventBus
 *  com.mbridge.msdk.dycreator.bus.PendingPost
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.util.concurrent.ExecutorService
 */
package com.mbridge.msdk.dycreator.bus;

import com.mbridge.msdk.dycreator.bus.EventBus;
import com.mbridge.msdk.dycreator.bus.PendingPost;
import com.mbridge.msdk.dycreator.bus.PendingPostQueue;
import com.mbridge.msdk.dycreator.bus.Subscription;
import java.util.concurrent.ExecutorService;

class AsyncPoster
implements Runnable {
    private final PendingPostQueue a;
    private final EventBus b;

    AsyncPoster(EventBus eventBus) {
        this.b = eventBus;
        this.a = new PendingPostQueue();
    }

    public void enqueue(Subscription subscription, Object object) {
        PendingPost pendingPost = PendingPost.a((Subscription)subscription, (Object)object);
        this.a.a(pendingPost);
        EventBus.a.execute((Runnable)this);
    }

    public void run() {
        PendingPost pendingPost = this.a.a();
        if (pendingPost != null) {
            this.b.a(pendingPost);
            return;
        }
        throw new IllegalStateException("No pending post available");
    }
}


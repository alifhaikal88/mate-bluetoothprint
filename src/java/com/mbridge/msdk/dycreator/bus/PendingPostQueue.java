/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.dycreator.bus.PendingPost
 *  java.lang.IllegalStateException
 *  java.lang.InterruptedException
 *  java.lang.NullPointerException
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.dycreator.bus;

import com.mbridge.msdk.dycreator.bus.PendingPost;

final class PendingPostQueue {
    private PendingPost a;
    private PendingPost b;

    PendingPostQueue() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    final PendingPost a() {
        PendingPostQueue pendingPostQueue = this;
        synchronized (pendingPostQueue) {
            PendingPost pendingPost = this.a;
            if (pendingPost != null) {
                PendingPost pendingPost2;
                this.a = pendingPost2 = pendingPost.c;
                if (pendingPost2 == null) {
                    this.b = null;
                }
            }
            return pendingPost;
        }
    }

    final PendingPost a(int n2) throws InterruptedException {
        PendingPostQueue pendingPostQueue = this;
        synchronized (pendingPostQueue) {
            if (this.a == null) {
                this.wait((long)n2);
            }
            PendingPost pendingPost = this.a();
            return pendingPost;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    final void a(PendingPost pendingPost) {
        PendingPostQueue pendingPostQueue = this;
        // MONITORENTER : pendingPostQueue
        if (pendingPost == null) throw new NullPointerException("null cannot be enqueued");
        PendingPost pendingPost2 = this.b;
        if (pendingPost2 != null) {
            pendingPost2.c = pendingPost;
            this.b = pendingPost;
        } else {
            if (this.a != null) throw new IllegalStateException("Head present, but no tail");
            this.b = pendingPost;
            this.a = pendingPost;
        }
        this.notifyAll();
        // MONITOREXIT : pendingPostQueue
        return;
    }
}


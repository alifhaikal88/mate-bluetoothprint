/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.os.Looper
 *  android.os.Message
 *  android.os.SystemClock
 *  com.mbridge.msdk.dycreator.bus.EventBus
 *  com.mbridge.msdk.dycreator.bus.PendingPost
 *  com.mbridge.msdk.dycreator.bus.PendingPostQueue
 *  com.mbridge.msdk.dycreator.bus.Subscription
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.mbridge.msdk.dycreator.bus;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.mbridge.msdk.dycreator.bus.EventBus;
import com.mbridge.msdk.dycreator.bus.EventBusException;
import com.mbridge.msdk.dycreator.bus.PendingPost;
import com.mbridge.msdk.dycreator.bus.PendingPostQueue;
import com.mbridge.msdk.dycreator.bus.Subscription;

final class HandlerPoster
extends Handler {
    private final PendingPostQueue a;
    private final int b;
    private final EventBus c;
    private boolean d;

    HandlerPoster(EventBus eventBus, Looper looper, int n2) {
        super(looper);
        this.c = eventBus;
        this.b = n2;
        this.a = new PendingPostQueue();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    final void a(Subscription subscription, Object object) {
        PendingPost pendingPost = PendingPost.a((Subscription)subscription, (Object)object);
        HandlerPoster handlerPoster = this;
        synchronized (handlerPoster) {
            this.a.a(pendingPost);
            if (!this.d) {
                this.d = true;
                if (!this.sendMessage(this.obtainMessage())) {
                    throw new EventBusException("Could not send handler message");
                }
            }
            return;
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final void handleMessage(Message var1_1) {
        try {
            var3_2 = SystemClock.uptimeMillis();
            do {
                if ((var5_3 = this.a.a()) != null) ** GOTO lbl-1000
                var8_4 = this;
                // MONITORENTER : var8_4
                break;
            } while (true);
        }
        catch (Throwable var2_6) {
            this.d = false;
            throw var2_6;
        }
        {
            var5_3 = this.a.a();
            if (var5_3 == null) {
                this.d = false;
                // MONITOREXIT : var8_4
                this.d = false;
                return;
            }
            // MONITOREXIT : var8_4
lbl-1000: // 2 sources:
            {
                this.c.a(var5_3);
                if (SystemClock.uptimeMillis() - var3_2 < (long)this.b) continue;
            }
        }
        var7_5 = this.sendMessage(this.obtainMessage());
        if (var7_5) {
            this.d = true;
            return;
        }
        throw new EventBusException("Could not send handler message");
    }
}


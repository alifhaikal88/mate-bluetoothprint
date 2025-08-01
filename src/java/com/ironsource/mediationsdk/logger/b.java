/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.mediationsdk.logger.IronSourceLogger
 *  com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.ironsource.mediationsdk.logger;

import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.LogListener;

public final class b
extends IronSourceLogger {
    public LogListener c;
    public boolean d;

    private b() {
        super("publisher");
    }

    public b(LogListener logListener, int n2) {
        super("publisher", 1);
        this.c = null;
        this.d = false;
    }

    public final void log(IronSourceLogger.IronSourceTag ironSourceTag, String string, int n2) {
        Runnable runnable = new Runnable(this, string, ironSourceTag, n2){
            private /* synthetic */ String a;
            private /* synthetic */ IronSourceLogger.IronSourceTag b;
            private /* synthetic */ int c;
            private /* synthetic */ b d;
            {
                this.d = b2;
                this.a = string;
                this.b = ironSourceTag;
                this.c = n2;
            }

            public final void run() {
                if (this.d.c != null && this.a != null) {
                    this.d.c.onLog(this.b, this.a, this.c);
                }
            }
        };
        if (this.d) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(runnable);
            return;
        }
        IronSourceThreadManager.INSTANCE.postPublisherCallback(runnable);
    }

    public final void logException(IronSourceLogger.IronSourceTag ironSourceTag, String string, Throwable throwable) {
        if (throwable != null) {
            this.log(ironSourceTag, throwable.getMessage(), 3);
        }
    }

}


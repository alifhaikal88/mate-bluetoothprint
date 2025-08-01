/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Process
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.util.concurrent.ThreadFactory
 */
package com.mbridge.msdk.foundation.download.core;

import android.os.Process;
import java.util.concurrent.ThreadFactory;

public class PriorityThreadFactory
implements ThreadFactory {
    private final int threadPriority;

    PriorityThreadFactory(int n2) {
        this.threadPriority = n2;
    }

    public Thread newThread(final Runnable runnable) {
        Thread thread = new Thread(new Runnable(){

            public void run() {
                try {
                    Process.setThreadPriority((int)PriorityThreadFactory.this.threadPriority);
                }
                catch (Throwable throwable) {}
                runnable.run();
            }
        });
        thread.setName("mb_download_thread");
        return thread;
    }

}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.Thread
 *  java.util.concurrent.ExecutorService
 *  java.util.concurrent.Executors
 *  java.util.concurrent.ThreadFactory
 */
package com.splunk.mint;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

class SequentialExecutor {
    private ExecutorService executor = Executors.newFixedThreadPool((int)1, (ThreadFactory)new LowPriorityThreadFactory());

    SequentialExecutor() {
    }

    public ExecutorService getExecutor() {
        return this.executor;
    }

    class LowPriorityThreadFactory
    implements ThreadFactory {
        LowPriorityThreadFactory() {
        }

        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setPriority(1);
            return thread;
        }
    }

}


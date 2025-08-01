/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Thread
 *  java.lang.ThreadGroup
 *  java.util.concurrent.ThreadFactory
 *  java.util.concurrent.atomic.AtomicInteger
 */
package com.bytedance.sdk.component.d.a;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public class a
implements ThreadFactory {
    private final ThreadGroup a;
    private final AtomicInteger b = new AtomicInteger(1);

    public a(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("tt_img_");
        stringBuilder.append(string);
        this.a = new ThreadGroup(stringBuilder.toString());
    }

    public Thread newThread(Runnable runnable) {
        ThreadGroup threadGroup = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("tt_img_");
        stringBuilder.append(this.b.getAndIncrement());
        Thread thread = new Thread(threadGroup, runnable, stringBuilder.toString());
        if (thread.isDaemon()) {
            thread.setDaemon(false);
        }
        return thread;
    }
}


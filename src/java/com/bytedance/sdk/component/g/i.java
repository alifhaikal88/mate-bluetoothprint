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
package com.bytedance.sdk.component.g;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public class i
implements ThreadFactory {
    public static final String THREAD_GROUP_NAME_PRE = "csj_g_";
    public static final String THREAD_NAME_PRE = "csj_";
    protected final ThreadGroup a;
    protected final String b;
    protected int c;
    private final AtomicInteger d = new AtomicInteger(1);

    public i(int n2, String string2) {
        this.c = n2;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(THREAD_GROUP_NAME_PRE);
        stringBuilder.append(string2);
        this.a = new ThreadGroup(stringBuilder.toString());
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(THREAD_NAME_PRE);
        stringBuilder2.append(string2);
        this.b = stringBuilder2.toString();
    }

    public i(String string2) {
        this(5, string2);
    }

    protected Thread a(ThreadGroup threadGroup, Runnable runnable, String string2) {
        return new Thread(threadGroup, runnable, string2);
    }

    public Thread newThread(Runnable runnable) {
        int n2;
        ThreadGroup threadGroup = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.b);
        stringBuilder.append(this.d.getAndIncrement());
        Thread thread = this.a(threadGroup, runnable, stringBuilder.toString());
        if (thread.isDaemon()) {
            thread.setDaemon(false);
        }
        if ((n2 = this.c) > 10 || n2 < 1) {
            this.c = 5;
        }
        thread.setPriority(this.c);
        return thread;
    }
}


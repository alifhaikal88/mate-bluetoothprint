/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.util.concurrent.Executor
 *  java.util.concurrent.ExecutorService
 */
package com.bykv.vk.openvk.preload.geckox.utils;

import com.bykv.vk.openvk.preload.geckox.b;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

public class e
implements Executor {
    private static volatile e a;
    private ExecutorService b = b.a();

    private e() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static e a() {
        if (a != null) return a;
        Class<e> class_ = e.class;
        synchronized (e.class) {
            if (a != null) return a;
            a = new e();
            // ** MonitorExit[var1] (shouldn't be in output)
            return a;
        }
    }

    public void execute(Runnable runnable) {
        this.b.execute(runnable);
    }
}


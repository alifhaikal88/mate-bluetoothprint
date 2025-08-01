/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.Thread
 *  java.lang.Thread$UncaughtExceptionHandler
 *  java.lang.Throwable
 */
package com.pgl.ssdk;

public class m
implements Thread.UncaughtExceptionHandler {
    private static volatile m c;
    private final Thread.UncaughtExceptionHandler a = Thread.getDefaultUncaughtExceptionHandler();
    private volatile boolean b = false;

    private m() {
        Thread.setDefaultUncaughtExceptionHandler((Thread.UncaughtExceptionHandler)this);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static m b() {
        if (c != null) return c;
        Class<m> class_ = m.class;
        synchronized (m.class) {
            if (c != null) return c;
            c = new m();
            // ** MonitorExit[var1] (shouldn't be in output)
            return c;
        }
    }

    public boolean a() {
        return this.b;
    }

    public void uncaughtException(Thread thread, Throwable throwable) {
        this.b = true;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.a;
        if (uncaughtExceptionHandler != null && uncaughtExceptionHandler != this) {
            uncaughtExceptionHandler.uncaughtException(thread, throwable);
        }
    }
}


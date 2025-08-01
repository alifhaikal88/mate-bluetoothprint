/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Thread
 *  java.lang.Throwable
 */
package com.apm.insight;

public interface ICrashFilter {
    public boolean onJavaCrashFilter(Throwable var1, Thread var2);

    public boolean onNativeCrashFilter(String var1, String var2);
}


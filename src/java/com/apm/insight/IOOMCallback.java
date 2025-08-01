/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.Thread
 *  java.lang.Throwable
 */
package com.apm.insight;

import com.apm.insight.CrashType;

public interface IOOMCallback {
    public void onCrash(CrashType var1, Throwable var2, Thread var3, long var4);
}


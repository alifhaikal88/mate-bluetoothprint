/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Thread
 */
package com.apm.insight;

import com.apm.insight.CrashType;

public interface ICrashCallback {
    public void onCrash(CrashType var1, String var2, Thread var3);
}


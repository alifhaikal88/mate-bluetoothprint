/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.lang.reflect.Method
 */
package com.google.mlkit.common.sdkinternal.model;

import java.lang.reflect.Method;

public final class zzb {
    public static /* synthetic */ void zza(Throwable throwable, Throwable throwable2) {
        try {
            Throwable.class.getDeclaredMethod("addSuppressed", new Class[]{Throwable.class}).invoke((Object)throwable, new Object[]{throwable2});
        }
        catch (Exception exception) {}
    }
}


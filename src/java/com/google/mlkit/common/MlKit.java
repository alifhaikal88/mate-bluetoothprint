/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.google.mlkit.common.sdkinternal.MlKitContext
 *  java.lang.Object
 */
package com.google.mlkit.common;

import android.content.Context;
import com.google.mlkit.common.sdkinternal.MlKitContext;

public class MlKit {
    private MlKit() {
    }

    public static void initialize(Context context) {
        MlKitContext.zza((Context)context);
    }
}


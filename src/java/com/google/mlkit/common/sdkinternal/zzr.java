/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Log
 *  com.google.android.gms.tasks.OnFailureListener
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.google.mlkit.common.sdkinternal;

import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;

public final class zzr
implements OnFailureListener {
    public static final /* synthetic */ zzr zza;

    static /* synthetic */ {
        zza = new zzr();
    }

    private /* synthetic */ zzr() {
    }

    public final void onFailure(Exception exception) {
        Log.e((String)"OptionalModuleUtils", (String)"Failed to request modules install request", (Throwable)exception);
    }
}


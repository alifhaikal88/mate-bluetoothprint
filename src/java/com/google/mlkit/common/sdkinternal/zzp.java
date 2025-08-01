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

public final class zzp
implements OnFailureListener {
    public static final /* synthetic */ zzp zza;

    static /* synthetic */ {
        zza = new zzp();
    }

    private /* synthetic */ zzp() {
    }

    public final void onFailure(Exception exception) {
        Log.e((String)"OptionalModuleUtils", (String)"Failed to check feature availability", (Throwable)exception);
    }
}


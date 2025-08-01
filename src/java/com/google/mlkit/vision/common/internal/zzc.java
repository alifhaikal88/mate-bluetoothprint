/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.android.gms.tasks.OnFailureListener
 *  java.lang.Exception
 *  java.lang.Object
 */
package com.google.mlkit.vision.common.internal;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.mlkit.vision.common.internal.MobileVisionBase;

public final class zzc
implements OnFailureListener {
    public static final /* synthetic */ zzc zza;

    static /* synthetic */ {
        zza = new zzc();
    }

    private /* synthetic */ zzc() {
    }

    public final void onFailure(Exception exception) {
        MobileVisionBase.zzc(exception);
    }
}


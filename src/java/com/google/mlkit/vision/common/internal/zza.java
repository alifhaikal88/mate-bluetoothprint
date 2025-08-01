/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.util.concurrent.Callable
 */
package com.google.mlkit.vision.common.internal;

import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.common.internal.MobileVisionBase;
import java.util.concurrent.Callable;

public final class zza
implements Callable {
    public final /* synthetic */ MobileVisionBase zza;
    public final /* synthetic */ InputImage zzb;

    public /* synthetic */ zza(MobileVisionBase mobileVisionBase, InputImage inputImage) {
        this.zza = mobileVisionBase;
        this.zzb = inputImage;
    }

    public final Object call() {
        return this.zza.zza(this.zzb);
    }
}


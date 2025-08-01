/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.android.odml.image.MlImage
 *  java.lang.Object
 *  java.util.concurrent.Callable
 */
package com.google.mlkit.vision.common.internal;

import com.google.android.odml.image.MlImage;
import com.google.mlkit.vision.common.internal.MobileVisionBase;
import java.util.concurrent.Callable;

public final class zzd
implements Callable {
    public final /* synthetic */ MobileVisionBase zza;
    public final /* synthetic */ MlImage zzb;

    public /* synthetic */ zzd(MobileVisionBase mobileVisionBase, MlImage mlImage) {
        this.zza = mobileVisionBase;
        this.zzb = mlImage;
    }

    public final Object call() {
        return this.zza.zzb(this.zzb);
    }
}


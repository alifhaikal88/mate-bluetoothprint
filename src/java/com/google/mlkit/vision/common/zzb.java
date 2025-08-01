/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.media.Image
 *  android.media.Image$Plane
 *  java.lang.Object
 */
package com.google.mlkit.vision.common;

import android.media.Image;

final class zzb {
    private final Image zza;

    zzb(Image image) {
        this.zza = image;
    }

    final Image zza() {
        return this.zza;
    }

    final Image.Plane[] zzb() {
        return this.zza.getPlanes();
    }
}


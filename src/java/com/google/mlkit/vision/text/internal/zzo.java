/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzmv
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzqs
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzrc
 *  java.lang.Object
 */
package com.google.mlkit.vision.text.internal;

import com.google.android.gms.internal.mlkit_vision_text_common.zzmv;
import com.google.android.gms.internal.mlkit_vision_text_common.zzqs;
import com.google.android.gms.internal.mlkit_vision_text_common.zzrc;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.text.internal.TextRecognizerTaskWithResource;

public final class zzo
implements zzrc {
    public final /* synthetic */ TextRecognizerTaskWithResource zza;
    public final /* synthetic */ long zzb;
    public final /* synthetic */ zzmv zzc;
    public final /* synthetic */ InputImage zzd;

    public /* synthetic */ zzo(TextRecognizerTaskWithResource textRecognizerTaskWithResource, long l, zzmv zzmv2, InputImage inputImage) {
        this.zza = textRecognizerTaskWithResource;
        this.zzb = l;
        this.zzc = zzmv2;
        this.zzd = inputImage;
    }

    public final zzqs zza() {
        return this.zza.zzc(this.zzb, this.zzc, this.zzd);
    }
}


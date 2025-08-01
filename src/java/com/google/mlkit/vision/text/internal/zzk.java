/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzmu
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzmv
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzmx
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzpb
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzpd
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzqs
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzrc
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzrg
 *  java.lang.Object
 */
package com.google.mlkit.vision.text.internal;

import com.google.android.gms.internal.mlkit_vision_text_common.zzmu;
import com.google.android.gms.internal.mlkit_vision_text_common.zzmv;
import com.google.android.gms.internal.mlkit_vision_text_common.zzmx;
import com.google.android.gms.internal.mlkit_vision_text_common.zzpb;
import com.google.android.gms.internal.mlkit_vision_text_common.zzpd;
import com.google.android.gms.internal.mlkit_vision_text_common.zzqs;
import com.google.android.gms.internal.mlkit_vision_text_common.zzrc;
import com.google.android.gms.internal.mlkit_vision_text_common.zzrg;

public final class zzk
implements zzrc {
    public final /* synthetic */ boolean zza;
    public final /* synthetic */ zzmv zzb;

    public /* synthetic */ zzk(boolean bl, zzmv zzmv2) {
        this.zza = bl;
        this.zzb = zzmv2;
    }

    public final zzqs zza() {
        boolean bl = this.zza;
        zzmv zzmv2 = this.zzb;
        zzmx zzmx2 = new zzmx();
        zzmu zzmu2 = bl ? zzmu.zzc : zzmu.zzb;
        zzmx2.zze(zzmu2);
        zzpb zzpb2 = new zzpb();
        zzpb2.zzb(zzmv2);
        zzmx2.zzg(zzpb2.zzc());
        return zzrg.zzf((zzmx)zzmx2);
    }
}


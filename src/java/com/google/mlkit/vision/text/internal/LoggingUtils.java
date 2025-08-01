/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzmv
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzmw
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzpi
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzrc
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzrd
 *  java.lang.Object
 */
package com.google.mlkit.vision.text.internal;

import com.google.android.gms.internal.mlkit_vision_text_common.zzmv;
import com.google.android.gms.internal.mlkit_vision_text_common.zzmw;
import com.google.android.gms.internal.mlkit_vision_text_common.zzpi;
import com.google.android.gms.internal.mlkit_vision_text_common.zzrc;
import com.google.android.gms.internal.mlkit_vision_text_common.zzrd;
import com.google.mlkit.vision.text.internal.zzk;

public final class LoggingUtils {
    private LoggingUtils() {
    }

    static zzpi zza(int n) {
        switch (n) {
            default: {
                return zzpi.zza;
            }
            case 7: {
                return zzpi.zzh;
            }
            case 6: {
                return zzpi.zzg;
            }
            case 5: {
                return zzpi.zzf;
            }
            case 4: {
                return zzpi.zze;
            }
            case 3: {
                return zzpi.zzd;
            }
            case 2: {
                return zzpi.zzc;
            }
            case 1: 
        }
        return zzpi.zzb;
    }

    static void zzb(zzrd zzrd2, boolean bl, zzmv zzmv2) {
        zzrd2.zzf((zzrc)new zzk(bl, zzmv2), zzmw.zzi);
    }
}


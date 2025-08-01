/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.Matrix
 *  android.graphics.Rect
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzab
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzbx
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzf
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzl
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzr
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzu
 *  com.google.mlkit.vision.text.Text
 *  com.google.mlkit.vision.text.Text$Line
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Arrays
 *  java.util.List
 */
package com.google.mlkit.vision.text.internal;

import android.graphics.Matrix;
import android.graphics.Rect;
import com.google.android.gms.internal.mlkit_vision_text_common.zzab;
import com.google.android.gms.internal.mlkit_vision_text_common.zzbx;
import com.google.android.gms.internal.mlkit_vision_text_common.zzf;
import com.google.android.gms.internal.mlkit_vision_text_common.zzl;
import com.google.android.gms.internal.mlkit_vision_text_common.zzr;
import com.google.android.gms.internal.mlkit_vision_text_common.zzu;
import com.google.mlkit.vision.text.Text;
import com.google.mlkit.vision.text.internal.zza;
import com.google.mlkit.vision.text.internal.zzh;
import java.util.Arrays;
import java.util.List;

public final class zze
implements zzu {
    public final /* synthetic */ Matrix zza;

    public /* synthetic */ zze(Matrix matrix) {
        this.zza = matrix;
    }

    public final Object zza(Object object) {
        Matrix matrix = this.zza;
        zzl zzl2 = (zzl)object;
        List list = zza.zzb(zzl2.zzb);
        String string = zzab.zzb((String)zzl2.zze) ? "" : zzl2.zze;
        String string2 = string;
        Rect rect = zza.zza(list);
        String string3 = zzab.zzb((String)zzl2.zzg) ? "und" : zzl2.zzg;
        Text.Line line = new Text.Line(string2, rect, list, string3, matrix, zzbx.zza((List)Arrays.asList((Object[])zzl2.zza), (zzu)new zzh(matrix)), zzl2.zzf, zzl2.zzb.zze);
        return line;
    }
}


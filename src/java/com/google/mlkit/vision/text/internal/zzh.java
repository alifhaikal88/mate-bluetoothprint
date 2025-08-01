/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.Matrix
 *  android.graphics.Rect
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzab
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzbn
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzf
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzr
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzu
 *  com.google.mlkit.vision.text.Text
 *  com.google.mlkit.vision.text.Text$Element
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 */
package com.google.mlkit.vision.text.internal;

import android.graphics.Matrix;
import android.graphics.Rect;
import com.google.android.gms.internal.mlkit_vision_text_common.zzab;
import com.google.android.gms.internal.mlkit_vision_text_common.zzbn;
import com.google.android.gms.internal.mlkit_vision_text_common.zzf;
import com.google.android.gms.internal.mlkit_vision_text_common.zzr;
import com.google.android.gms.internal.mlkit_vision_text_common.zzu;
import com.google.mlkit.vision.text.Text;
import com.google.mlkit.vision.text.internal.zza;
import java.util.List;

public final class zzh
implements zzu {
    public final /* synthetic */ Matrix zza;

    public /* synthetic */ zzh(Matrix matrix) {
        this.zza = matrix;
    }

    public final Object zza(Object object) {
        Matrix matrix = this.zza;
        zzr zzr2 = (zzr)object;
        List list = zza.zzb(zzr2.zzb);
        String string = zzab.zzb((String)zzr2.zzd) ? "" : zzr2.zzd;
        String string2 = string;
        Rect rect = zza.zza(list);
        String string3 = zzab.zzb((String)zzr2.zzf) ? "und" : zzr2.zzf;
        Text.Element element = new Text.Element(string2, rect, list, string3, matrix, zzr2.zze, zzr2.zzb.zze, (List)zzbn.zzh());
        return element;
    }
}


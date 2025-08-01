/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.Matrix
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzse
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzu
 *  java.lang.Object
 */
package com.google.mlkit.vision.text;

import android.graphics.Matrix;
import com.google.android.gms.internal.mlkit_vision_text_common.zzse;
import com.google.android.gms.internal.mlkit_vision_text_common.zzu;
import com.google.mlkit.vision.text.Text;

public final class zzd
implements zzu {
    public final /* synthetic */ Matrix zza;

    public /* synthetic */ zzd(Matrix matrix) {
        this.zza = matrix;
    }

    public final Object zza(Object object) {
        Matrix matrix = this.zza;
        zzse zzse2 = (zzse)object;
        return new Text.Line(zzse2, matrix, zzse2.zzb(), zzse2.zza());
    }
}


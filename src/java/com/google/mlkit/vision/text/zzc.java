/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.Matrix
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzsc
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzu
 *  java.lang.Object
 */
package com.google.mlkit.vision.text;

import android.graphics.Matrix;
import com.google.android.gms.internal.mlkit_vision_text_common.zzsc;
import com.google.android.gms.internal.mlkit_vision_text_common.zzu;
import com.google.mlkit.vision.text.Text;

public final class zzc
implements zzu {
    public final /* synthetic */ Matrix zza;

    public /* synthetic */ zzc(Matrix matrix) {
        this.zza = matrix;
    }

    public final Object zza(Object object) {
        Matrix matrix = this.zza;
        return new Text.Element((zzsc)object, matrix);
    }
}


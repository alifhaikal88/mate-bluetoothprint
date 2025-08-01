/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.Matrix
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzsa
 *  com.google.android.gms.internal.mlkit_vision_text_common.zzu
 *  java.lang.Object
 */
package com.google.mlkit.vision.text;

import android.graphics.Matrix;
import com.google.android.gms.internal.mlkit_vision_text_common.zzsa;
import com.google.android.gms.internal.mlkit_vision_text_common.zzu;
import com.google.mlkit.vision.text.Text;

public final class zza
implements zzu {
    public final /* synthetic */ Matrix zza;

    public /* synthetic */ zza(Matrix matrix) {
        this.zza = matrix;
    }

    public final Object zza(Object object) {
        Matrix matrix = this.zza;
        return new Text.TextBlock((zzsa)object, matrix);
    }
}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.android.gms.tasks.OnCompleteListener
 *  com.google.android.gms.tasks.Task
 *  com.google.android.odml.image.MlImage
 *  java.lang.Object
 */
package com.google.mlkit.vision.common.internal;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.odml.image.MlImage;

public final class zze
implements OnCompleteListener {
    public final /* synthetic */ MlImage zza;

    public /* synthetic */ zze(MlImage mlImage) {
        this.zza = mlImage;
    }

    public final void onComplete(Task task) {
        MlImage mlImage = this.zza;
        mlImage.close();
    }
}


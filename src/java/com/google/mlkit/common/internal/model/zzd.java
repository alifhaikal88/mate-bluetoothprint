/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.android.gms.tasks.OnCompleteListener
 *  com.google.android.gms.tasks.Task
 *  java.lang.Object
 */
package com.google.mlkit.common.internal.model;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.common.internal.model.zzg;

public final class zzd
implements OnCompleteListener {
    public final /* synthetic */ zzg zza;

    public /* synthetic */ zzd(zzg zzg2) {
        this.zza = zzg2;
    }

    public final void onComplete(Task task) {
        this.zza.zzc(task);
    }
}


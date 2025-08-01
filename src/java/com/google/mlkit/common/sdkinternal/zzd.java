/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.ref.PhantomReference
 *  java.lang.ref.ReferenceQueue
 *  java.util.Set
 */
package com.google.mlkit.common.sdkinternal;

import com.google.mlkit.common.sdkinternal.Cleaner;
import com.google.mlkit.common.sdkinternal.zzc;
import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

final class zzd
extends PhantomReference
implements Cleaner.Cleanable {
    private final Set zza;
    private final Runnable zzb;

    /* synthetic */ zzd(Object object, ReferenceQueue referenceQueue, Set set, Runnable runnable, zzc zzc2) {
        super(object, referenceQueue);
        this.zza = set;
        this.zzb = runnable;
    }

    @Override
    public final void clean() {
        if (!this.zza.remove((Object)this)) {
            return;
        }
        this.clear();
        this.zzb.run();
    }
}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.mlkit.common.sdkinternal.zza
 *  com.google.mlkit.common.sdkinternal.zzb
 *  com.google.mlkit.common.sdkinternal.zzc
 *  com.google.mlkit.common.sdkinternal.zzd
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Thread
 *  java.lang.ref.ReferenceQueue
 *  java.util.Collections
 *  java.util.HashSet
 *  java.util.Set
 */
package com.google.mlkit.common.sdkinternal;

import com.google.mlkit.common.sdkinternal.zza;
import com.google.mlkit.common.sdkinternal.zzb;
import com.google.mlkit.common.sdkinternal.zzc;
import com.google.mlkit.common.sdkinternal.zzd;
import java.lang.ref.ReferenceQueue;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class Cleaner {
    private final ReferenceQueue zza = new ReferenceQueue();
    private final Set zzb = Collections.synchronizedSet((Set)new HashSet());

    private Cleaner() {
    }

    public static Cleaner create() {
        Cleaner cleaner = new Cleaner();
        cleaner.register(cleaner, (Runnable)zzb.zza);
        Thread thread = new Thread((Runnable)new zza(cleaner.zza, cleaner.zzb), "MlKitCleaner");
        thread.setDaemon(true);
        thread.start();
        return cleaner;
    }

    public Cleanable register(Object object, Runnable runnable) {
        zzd zzd2 = new zzd(object, this.zza, this.zzb, runnable, null);
        this.zzb.add((Object)zzd2);
        return zzd2;
    }

    public static interface Cleanable {
        public void clean();
    }

}


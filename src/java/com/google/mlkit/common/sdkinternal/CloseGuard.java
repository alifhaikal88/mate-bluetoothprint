/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Log
 *  com.google.android.gms.internal.mlkit_common.zzla
 *  com.google.android.gms.internal.mlkit_common.zzlb
 *  com.google.android.gms.internal.mlkit_common.zzld
 *  com.google.android.gms.internal.mlkit_common.zzlf
 *  com.google.android.gms.internal.mlkit_common.zzlg
 *  com.google.android.gms.internal.mlkit_common.zzpi
 *  com.google.android.gms.internal.mlkit_common.zzpr
 *  com.google.android.gms.internal.mlkit_common.zzpu
 *  com.google.android.gms.internal.mlkit_common.zzqc
 *  com.google.mlkit.common.sdkinternal.Cleaner
 *  com.google.mlkit.common.sdkinternal.Cleaner$Cleanable
 *  com.google.mlkit.common.sdkinternal.zze
 *  java.io.Closeable
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.util.Locale
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.google.mlkit.common.sdkinternal;

import android.util.Log;
import com.google.android.gms.internal.mlkit_common.zzla;
import com.google.android.gms.internal.mlkit_common.zzlb;
import com.google.android.gms.internal.mlkit_common.zzld;
import com.google.android.gms.internal.mlkit_common.zzlf;
import com.google.android.gms.internal.mlkit_common.zzlg;
import com.google.android.gms.internal.mlkit_common.zzpi;
import com.google.android.gms.internal.mlkit_common.zzpr;
import com.google.android.gms.internal.mlkit_common.zzpu;
import com.google.android.gms.internal.mlkit_common.zzqc;
import com.google.mlkit.common.sdkinternal.Cleaner;
import com.google.mlkit.common.sdkinternal.zze;
import java.io.Closeable;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;

public class CloseGuard
implements Closeable {
    public static final int API_TRANSLATE = 1;
    private final AtomicBoolean zza = new AtomicBoolean();
    private final String zzb;
    private final Cleaner.Cleanable zzc;

    CloseGuard(Object object, int n2, Cleaner cleaner, Runnable runnable, zzpr zzpr2) {
        this.zzb = object.toString();
        this.zzc = cleaner.register(object, (Runnable)new zze(this, n2, zzpr2, runnable));
    }

    public final void close() {
        this.zza.set(true);
        this.zzc.clean();
    }

    final /* synthetic */ void zza(int n2, zzpr zzpr2, Runnable runnable) {
        if (!this.zza.get()) {
            Locale locale = Locale.ENGLISH;
            Object[] arrobject = new Object[]{this.zzb};
            Log.e((String)"MlKitCloseGuard", (String)String.format((Locale)locale, (String)"%s has not been closed", (Object[])arrobject));
            zzlg zzlg2 = new zzlg();
            zzlb zzlb2 = new zzlb();
            zzlb2.zzb(zzla.zzb((int)n2));
            zzlg2.zzh(zzlb2.zzc());
            zzpr2.zzd(zzpu.zzf((zzlg)zzlg2), zzlf.zzbE);
        }
        runnable.run();
    }

    public static class Factory {
        private final Cleaner zza;

        public Factory(Cleaner cleaner) {
            this.zza = cleaner;
        }

        public CloseGuard create(Object object, int n2, Runnable runnable) {
            zzpr zzpr2 = zzqc.zzb((String)"common");
            CloseGuard closeGuard = new CloseGuard(object, n2, this.zza, runnable, zzpr2);
            return closeGuard;
        }
    }

}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.SystemClock
 *  androidx.lifecycle.Lifecycle
 *  androidx.lifecycle.Lifecycle$Event
 *  androidx.lifecycle.OnLifecycleEvent
 *  com.google.android.gms.common.Feature
 *  com.google.android.gms.common.internal.Preconditions
 *  com.google.android.gms.internal.mlkit_language_id_common.zzhm
 *  com.google.android.gms.internal.mlkit_language_id_common.zzho
 *  com.google.android.gms.internal.mlkit_language_id_common.zzhs
 *  com.google.android.gms.internal.mlkit_language_id_common.zzhu
 *  com.google.android.gms.internal.mlkit_language_id_common.zzhw
 *  com.google.android.gms.internal.mlkit_language_id_common.zzhx
 *  com.google.android.gms.internal.mlkit_language_id_common.zzhy
 *  com.google.android.gms.internal.mlkit_language_id_common.zzhz
 *  com.google.android.gms.internal.mlkit_language_id_common.zziu
 *  com.google.android.gms.internal.mlkit_language_id_common.zziv
 *  com.google.android.gms.internal.mlkit_language_id_common.zzix
 *  com.google.android.gms.internal.mlkit_language_id_common.zziy
 *  com.google.android.gms.internal.mlkit_language_id_common.zzja
 *  com.google.android.gms.internal.mlkit_language_id_common.zzjb
 *  com.google.android.gms.internal.mlkit_language_id_common.zzjd
 *  com.google.android.gms.internal.mlkit_language_id_common.zzjf
 *  com.google.android.gms.internal.mlkit_language_id_common.zzla
 *  com.google.android.gms.internal.mlkit_language_id_common.zzli
 *  com.google.android.gms.internal.mlkit_language_id_common.zzlk
 *  com.google.android.gms.internal.mlkit_language_id_common.zzll
 *  com.google.android.gms.internal.mlkit_language_id_common.zzlt
 *  com.google.android.gms.internal.mlkit_language_id_common.zzr
 *  com.google.android.gms.internal.mlkit_language_id_common.zzu
 *  com.google.android.gms.tasks.CancellationToken
 *  com.google.android.gms.tasks.CancellationTokenSource
 *  com.google.android.gms.tasks.Task
 *  com.google.mlkit.common.sdkinternal.ExecutorSelector
 *  com.google.mlkit.common.sdkinternal.MlKitContext
 *  com.google.mlkit.common.sdkinternal.OptionalModuleUtils
 *  com.google.mlkit.nl.languageid.IdentifiedLanguage
 *  com.google.mlkit.nl.languageid.LanguageIdentificationOptions
 *  com.google.mlkit.nl.languageid.internal.zzd
 *  com.google.mlkit.nl.languageid.internal.zze
 *  com.google.mlkit.nl.languageid.internal.zzf
 *  com.google.mlkit.nl.languageid.internal.zzg
 *  java.lang.Boolean
 *  java.lang.Exception
 *  java.lang.Float
 *  java.lang.Long
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.System
 *  java.util.Iterator
 *  java.util.List
 *  java.util.concurrent.Callable
 *  java.util.concurrent.Executor
 *  java.util.concurrent.atomic.AtomicReference
 */
package com.google.mlkit.nl.languageid.internal;

import android.content.Context;
import android.os.SystemClock;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.mlkit_language_id_common.zzhm;
import com.google.android.gms.internal.mlkit_language_id_common.zzho;
import com.google.android.gms.internal.mlkit_language_id_common.zzhs;
import com.google.android.gms.internal.mlkit_language_id_common.zzhu;
import com.google.android.gms.internal.mlkit_language_id_common.zzhw;
import com.google.android.gms.internal.mlkit_language_id_common.zzhx;
import com.google.android.gms.internal.mlkit_language_id_common.zzhy;
import com.google.android.gms.internal.mlkit_language_id_common.zzhz;
import com.google.android.gms.internal.mlkit_language_id_common.zziu;
import com.google.android.gms.internal.mlkit_language_id_common.zziv;
import com.google.android.gms.internal.mlkit_language_id_common.zzix;
import com.google.android.gms.internal.mlkit_language_id_common.zziy;
import com.google.android.gms.internal.mlkit_language_id_common.zzja;
import com.google.android.gms.internal.mlkit_language_id_common.zzjb;
import com.google.android.gms.internal.mlkit_language_id_common.zzjd;
import com.google.android.gms.internal.mlkit_language_id_common.zzjf;
import com.google.android.gms.internal.mlkit_language_id_common.zzla;
import com.google.android.gms.internal.mlkit_language_id_common.zzli;
import com.google.android.gms.internal.mlkit_language_id_common.zzlk;
import com.google.android.gms.internal.mlkit_language_id_common.zzll;
import com.google.android.gms.internal.mlkit_language_id_common.zzlt;
import com.google.android.gms.internal.mlkit_language_id_common.zzr;
import com.google.android.gms.internal.mlkit_language_id_common.zzu;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.common.sdkinternal.ExecutorSelector;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import com.google.mlkit.nl.languageid.IdentifiedLanguage;
import com.google.mlkit.nl.languageid.LanguageIdentificationOptions;
import com.google.mlkit.nl.languageid.LanguageIdentifier;
import com.google.mlkit.nl.languageid.internal.zzd;
import com.google.mlkit.nl.languageid.internal.zze;
import com.google.mlkit.nl.languageid.internal.zzf;
import com.google.mlkit.nl.languageid.internal.zzg;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

public class LanguageIdentifierImpl
implements LanguageIdentifier {
    private final LanguageIdentificationOptions zza;
    private final zzli zzb;
    private final zzlk zzc;
    private final Executor zzd;
    private final AtomicReference zze;
    private final CancellationTokenSource zzf;
    private final zzhw zzg;

    private LanguageIdentifierImpl(LanguageIdentificationOptions languageIdentificationOptions, zzg zzg2, zzli zzli2, Executor executor) {
        this.zza = languageIdentificationOptions;
        this.zzb = zzli2;
        this.zzd = executor;
        this.zze = new AtomicReference((Object)zzg2);
        this.zzf = new CancellationTokenSource();
        zzhw zzhw2 = zzg2.zzf() ? zzhw.zzc : zzhw.zzb;
        this.zzg = zzhw2;
        this.zzc = zzlk.zza((Context)MlKitContext.getInstance().getApplicationContext());
    }

    public static LanguageIdentifier zza(LanguageIdentificationOptions languageIdentificationOptions, zzg zzg2, zzli zzli2, ExecutorSelector executorSelector) {
        LanguageIdentifierImpl languageIdentifierImpl = new LanguageIdentifierImpl(languageIdentificationOptions, zzg2, zzli2, executorSelector.getExecutorToUse(languageIdentificationOptions.getExecutor()));
        zzli zzli3 = languageIdentifierImpl.zzb;
        zzhz zzhz2 = new zzhz();
        zzhz2.zzc(languageIdentifierImpl.zzg);
        zziu zziu2 = new zziu();
        zziu2.zzf(LanguageIdentifierImpl.zzf(languageIdentifierImpl.zza.getConfidenceThreshold()));
        zzhz2.zze(zziu2.zzi());
        zzli3.zzc(zzll.zzg((zzhz)zzhz2, (int)1), zzhy.zzx);
        ((zzg)languageIdentifierImpl.zze.get()).pin();
        return languageIdentifierImpl;
    }

    private final void zze(long l2, boolean bl, zzjd zzjd2, zzja zzja2, zzhx zzhx2) {
        long l3 = SystemClock.elapsedRealtime() - l2;
        zzf zzf2 = new zzf(this, l3, bl, zzhx2, zzjd2, zzja2);
        this.zzb.zze(zzf2, zzhy.zzw);
        long l4 = System.currentTimeMillis();
        zzlk zzlk2 = this.zzc;
        int n2 = this.zzg == zzhw.zzc ? 24603 : 24602;
        zzlk2.zzc(n2, zzhx2.zza(), l4 - l3, l4);
    }

    private static final zzhu zzf(Float f2) {
        zzhs zzhs2 = new zzhs();
        float f3 = f2 == null ? -1.0f : f2.floatValue();
        zzhs2.zza(Float.valueOf((float)f3));
        return zzhs2.zzb();
    }

    @OnLifecycleEvent(value=Lifecycle.Event.ON_DESTROY)
    @Override
    public void close() {
        zzg zzg2 = (zzg)this.zze.getAndSet(null);
        if (zzg2 == null) {
            return;
        }
        this.zzf.cancel();
        zzg2.unpin(this.zzd);
        zzli zzli2 = this.zzb;
        zzhz zzhz2 = new zzhz();
        zzhz2.zzc(this.zzg);
        zziu zziu2 = new zziu();
        zziu2.zzf(LanguageIdentifierImpl.zzf(this.zza.getConfidenceThreshold()));
        zzhz2.zze(zziu2.zzi());
        zzli2.zzc(zzll.zzg((zzhz)zzhz2, (int)1), zzhy.zzz);
    }

    public final Feature[] getOptionalFeatures() {
        if (this.zzg == zzhw.zzc) {
            return OptionalModuleUtils.EMPTY_FEATURES;
        }
        Feature[] arrfeature = new Feature[]{OptionalModuleUtils.FEATURE_LANGID};
        return arrfeature;
    }

    @Override
    public final Task<String> identifyLanguage(String string2) {
        Preconditions.checkNotNull((Object)string2, (Object)"Text can not be null");
        zzg zzg2 = (zzg)this.zze.get();
        boolean bl = zzg2 != null;
        Preconditions.checkState((boolean)bl, (Object)"LanguageIdentification has been closed");
        boolean bl2 = zzg2.isLoaded();
        return zzg2.callAfterLoad(this.zzd, (Callable)new zze(this, zzg2, string2, true ^ bl2), this.zzf.getToken());
    }

    @Override
    public final Task<List<IdentifiedLanguage>> identifyPossibleLanguages(String string2) {
        Preconditions.checkNotNull((Object)string2, (Object)"Text can not be null");
        zzg zzg2 = (zzg)this.zze.get();
        boolean bl = zzg2 != null;
        Preconditions.checkState((boolean)bl, (Object)"LanguageIdentification has been closed");
        boolean bl2 = zzg2.isLoaded();
        return zzg2.callAfterLoad(this.zzd, (Callable)new zzd(this, zzg2, string2, true ^ bl2), this.zzf.getToken());
    }

    final /* synthetic */ zzla zzb(long l2, boolean bl, zzhx zzhx2, zzjd zzjd2, zzja zzja2) {
        zziu zziu2 = new zziu();
        zziu2.zzf(LanguageIdentifierImpl.zzf(this.zza.getConfidenceThreshold()));
        zzhm zzhm2 = new zzhm();
        zzhm2.zza(Long.valueOf((long)l2));
        zzhm2.zzc(Boolean.valueOf((boolean)bl));
        zzhm2.zzb(zzhx2);
        zziu2.zze(zzhm2.zzd());
        if (zzjd2 != null) {
            zziu2.zzd(zzjd2);
        }
        if (zzja2 != null) {
            zziu2.zzc(zzja2);
        }
        zzhz zzhz2 = new zzhz();
        zzhz2.zzc(this.zzg);
        zzhz2.zze(zziu2.zzi());
        return zzll.zzf((zzhz)zzhz2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    final /* synthetic */ String zzc(zzg zzg2, String string2, boolean bl) throws Exception {
        String string3;
        zzja zzja2;
        Float f2 = this.zza.getConfidenceThreshold();
        long l2 = SystemClock.elapsedRealtime();
        try {
            String string4 = string2.substring(0, Math.min((int)string2.length(), (int)200));
            float f3 = f2 != null ? f2.floatValue() : 0.5f;
            string3 = zzg2.zzc(string4, f3);
            if (string3 == null) {
                zzja2 = null;
            } else {
                zziy zziy2 = new zziy();
                zziv zziv2 = new zziv();
                zziv2.zzb(string3);
                zziy2.zzb(zziv2.zzc());
                zzja2 = zziy2.zzc();
            }
        }
        catch (RuntimeException runtimeException) {
            this.zze(l2, bl, null, null, zzhx.zzV);
            throw runtimeException;
        }
        zzja zzja3 = zzja2;
        this.zze(l2, bl, null, zzja3, zzhx.zza);
        return string3;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    final /* synthetic */ List zzd(zzg zzg2, String string2, boolean bl) throws Exception {
        Float f2 = this.zza.getConfidenceThreshold();
        long l2 = SystemClock.elapsedRealtime();
        try {
            String string3 = string2.substring(0, Math.min((int)string2.length(), (int)200));
            float f3 = f2 != null ? f2.floatValue() : 0.01f;
            List list = zzg2.zzd(string3, f3);
            zzr zzr2 = new zzr();
            Iterator iterator = list.iterator();
            do {
                if (!iterator.hasNext()) {
                    zzjb zzjb2 = new zzjb();
                    zzjb2.zzb(zzr2.zzc());
                    this.zze(l2, bl, zzjb2.zzc(), null, zzhx.zza);
                    return list;
                }
                IdentifiedLanguage identifiedLanguage = (IdentifiedLanguage)iterator.next();
                zziv zziv2 = new zziv();
                zziv2.zzb(identifiedLanguage.getLanguageTag());
                zziv2.zza(Float.valueOf((float)identifiedLanguage.getConfidence()));
                zzr2.zzb((Object)zziv2.zzc());
            } while (true);
        }
        catch (RuntimeException runtimeException) {
            this.zze(l2, bl, null, null, zzhx.zzV);
            throw runtimeException;
        }
    }

    public static final class Factory {
        private final zzli zza;
        private final zzg zzb;
        private final ExecutorSelector zzc;

        public Factory(zzg zzg2, ExecutorSelector executorSelector) {
            this.zzb = zzg2;
            this.zzc = executorSelector;
            String string2 = true != zzg2.zzf() ? "play-services-mlkit-language-id" : "language-id";
            this.zza = zzlt.zzb((String)string2);
        }

        public LanguageIdentifier create(LanguageIdentificationOptions languageIdentificationOptions) {
            this.zzb.zze(languageIdentificationOptions);
            return LanguageIdentifierImpl.zza(languageIdentificationOptions, this.zzb, this.zza, this.zzc);
        }
    }

}


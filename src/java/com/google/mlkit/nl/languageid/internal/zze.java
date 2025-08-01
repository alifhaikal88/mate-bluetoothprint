/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.mlkit.nl.languageid.internal.zzg
 *  java.lang.Object
 *  java.lang.String
 *  java.util.concurrent.Callable
 */
package com.google.mlkit.nl.languageid.internal;

import com.google.mlkit.nl.languageid.internal.LanguageIdentifierImpl;
import com.google.mlkit.nl.languageid.internal.zzg;
import java.util.concurrent.Callable;

public final class zze
implements Callable {
    public final /* synthetic */ LanguageIdentifierImpl zza;
    public final /* synthetic */ zzg zzb;
    public final /* synthetic */ String zzc;
    public final /* synthetic */ boolean zzd;

    public /* synthetic */ zze(LanguageIdentifierImpl languageIdentifierImpl, zzg zzg2, String string, boolean bl) {
        this.zza = languageIdentifierImpl;
        this.zzb = zzg2;
        this.zzc = string;
        this.zzd = bl;
    }

    public final Object call() {
        return this.zza.zzc(this.zzb, this.zzc, this.zzd);
    }
}


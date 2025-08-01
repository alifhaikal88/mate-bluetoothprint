/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.google.android.gms.common.internal.Preconditions
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.List
 */
package com.google.mlkit.nl.languageid.internal;

import android.content.Context;
import com.google.android.gms.common.internal.Preconditions;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.sdkinternal.ModelResource;
import com.google.mlkit.common.sdkinternal.TaskQueue;
import com.google.mlkit.nl.languageid.IdentifiedLanguage;
import com.google.mlkit.nl.languageid.LanguageIdentificationOptions;
import com.google.mlkit.nl.languageid.internal.LanguageIdentifierCreatorDelegate;
import com.google.mlkit.nl.languageid.internal.LanguageIdentifierDelegate;
import java.util.ArrayList;
import java.util.List;

public final class zzg
extends ModelResource {
    private LanguageIdentifierDelegate zza;
    private LanguageIdentificationOptions zzb;
    private final Context zzc;
    private final LanguageIdentifierCreatorDelegate zzd;
    private final boolean zze;

    public zzg(Context context, LanguageIdentifierCreatorDelegate languageIdentifierCreatorDelegate) {
        this.zzc = context;
        this.zzd = languageIdentifierCreatorDelegate;
        boolean bl = languageIdentifierCreatorDelegate.getPriority() == 100;
        this.zze = bl;
    }

    @Override
    public final void load() throws MlKitException {
        this.taskQueue.checkIsRunningOnCurrentThread();
        if (this.zza == null) {
            LanguageIdentifierDelegate languageIdentifierDelegate;
            this.zza = languageIdentifierDelegate = this.zzd.create(this.zzc, this.zzb);
            languageIdentifierDelegate.init();
        }
    }

    @Override
    public final void release() {
        this.taskQueue.checkIsRunningOnCurrentThread();
        LanguageIdentifierDelegate languageIdentifierDelegate = this.zza;
        if (languageIdentifierDelegate != null) {
            languageIdentifierDelegate.release();
            this.zza = null;
        }
    }

    public final String zzc(String string2, float f2) throws MlKitException {
        String string3;
        block5 : {
            if (this.zza == null) {
                this.load();
            }
            if (string2.isEmpty()) {
                return "und";
            }
            for (IdentifiedLanguage identifiedLanguage : ((LanguageIdentifierDelegate)Preconditions.checkNotNull((Object)this.zza)).identifyPossibleLanguages(string2, f2)) {
                if ("unknown".equals((Object)identifiedLanguage.getLanguageTag())) continue;
                string3 = identifiedLanguage.getLanguageTag();
                break block5;
            }
            string3 = "";
        }
        if (string3.isEmpty()) {
            return "und";
        }
        if ("iw".equals((Object)string3)) {
            string3 = "he";
        }
        return string3;
    }

    public final List zzd(String string2, float f2) throws MlKitException {
        if (this.zza == null) {
            this.load();
        }
        ArrayList arrayList = new ArrayList();
        if (string2.isEmpty()) {
            arrayList.add((Object)new IdentifiedLanguage("und", 1.0f));
            return arrayList;
        }
        for (IdentifiedLanguage identifiedLanguage : ((LanguageIdentifierDelegate)Preconditions.checkNotNull((Object)this.zza)).identifyPossibleLanguages(string2, f2)) {
            if ("unknown".equals((Object)identifiedLanguage.getLanguageTag())) continue;
            String string3 = "iw".equals((Object)identifiedLanguage.getLanguageTag()) ? "he" : identifiedLanguage.getLanguageTag();
            arrayList.add((Object)new IdentifiedLanguage(string3, identifiedLanguage.getConfidence()));
        }
        if (arrayList.isEmpty()) {
            arrayList.add((Object)new IdentifiedLanguage("und", 1.0f));
        }
        return arrayList;
    }

    final void zze(LanguageIdentificationOptions languageIdentificationOptions) {
        this.zzb = languageIdentificationOptions;
    }

    public final boolean zzf() {
        return this.zze;
    }
}


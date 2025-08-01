/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.mlkit.nl.languageid.internal.LanguageIdentifierCreatorDelegate
 *  java.lang.Object
 *  java.util.Comparator
 */
package com.google.mlkit.nl.languageid.internal;

import com.google.mlkit.nl.languageid.internal.LanguageIdentifierCreatorDelegate;
import java.util.Comparator;

public final class zzc
implements Comparator {
    public static final /* synthetic */ zzc zza;

    static /* synthetic */ {
        zza = new zzc();
    }

    private /* synthetic */ zzc() {
    }

    public final int compare(Object object, Object object2) {
        LanguageIdentifierCreatorDelegate languageIdentifierCreatorDelegate = (LanguageIdentifierCreatorDelegate)object;
        LanguageIdentifierCreatorDelegate languageIdentifierCreatorDelegate2 = (LanguageIdentifierCreatorDelegate)object2;
        return languageIdentifierCreatorDelegate2.getPriority() - languageIdentifierCreatorDelegate.getPriority();
    }
}


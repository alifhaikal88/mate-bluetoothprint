/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  java.lang.Object
 */
package com.google.mlkit.nl.languageid.thin.internal;

import android.content.Context;
import com.google.mlkit.nl.languageid.LanguageIdentificationOptions;
import com.google.mlkit.nl.languageid.internal.LanguageIdentifierCreatorDelegate;
import com.google.mlkit.nl.languageid.internal.LanguageIdentifierDelegate;
import com.google.mlkit.nl.languageid.thin.internal.zzb;

public class ThinLanguageIdentifierCreator
implements LanguageIdentifierCreatorDelegate {
    @Override
    public final LanguageIdentifierDelegate create(Context context, LanguageIdentificationOptions languageIdentificationOptions) {
        return new zzb(context, languageIdentificationOptions);
    }

    @Override
    public final int getPriority() {
        return 0;
    }
}


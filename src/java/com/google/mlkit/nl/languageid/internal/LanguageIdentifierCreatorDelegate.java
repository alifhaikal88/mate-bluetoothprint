/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.google.mlkit.nl.languageid.internal.LanguageIdentifierDelegate
 *  java.lang.Object
 */
package com.google.mlkit.nl.languageid.internal;

import android.content.Context;
import com.google.mlkit.nl.languageid.LanguageIdentificationOptions;
import com.google.mlkit.nl.languageid.internal.LanguageIdentifierDelegate;

public interface LanguageIdentifierCreatorDelegate {
    public LanguageIdentifierDelegate create(Context var1, LanguageIdentificationOptions var2);

    public int getPriority();
}


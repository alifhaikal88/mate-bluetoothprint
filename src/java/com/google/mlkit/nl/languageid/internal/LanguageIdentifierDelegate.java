/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 */
package com.google.mlkit.nl.languageid.internal;

import com.google.mlkit.common.MlKitException;
import com.google.mlkit.nl.languageid.IdentifiedLanguage;
import java.util.List;

public interface LanguageIdentifierDelegate {
    public List<IdentifiedLanguage> identifyPossibleLanguages(String var1, float var2) throws MlKitException;

    public void init() throws MlKitException;

    public void release();
}


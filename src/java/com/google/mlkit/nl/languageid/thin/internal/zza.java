/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.firebase.components.ComponentContainer
 *  com.google.firebase.components.ComponentFactory
 *  com.google.mlkit.nl.languageid.thin.internal.ThinLanguageIdentifierCreator
 *  java.lang.Object
 */
package com.google.mlkit.nl.languageid.thin.internal;

import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.mlkit.nl.languageid.thin.internal.ThinLanguageIdentifierCreator;

public final class zza
implements ComponentFactory {
    public static final /* synthetic */ zza zza;

    static /* synthetic */ {
        zza = new zza();
    }

    private /* synthetic */ zza() {
    }

    public final Object create(ComponentContainer componentContainer) {
        return new ThinLanguageIdentifierCreator();
    }
}


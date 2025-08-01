/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.firebase.components.ComponentContainer
 *  com.google.firebase.components.ComponentFactory
 *  com.google.mlkit.common.sdkinternal.ExecutorSelector
 *  com.google.mlkit.nl.languageid.internal.zzg
 *  java.lang.Class
 *  java.lang.Object
 */
package com.google.mlkit.nl.languageid.internal;

import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.mlkit.common.sdkinternal.ExecutorSelector;
import com.google.mlkit.nl.languageid.internal.LanguageIdentifierImpl;
import com.google.mlkit.nl.languageid.internal.zzg;

public final class zzb
implements ComponentFactory {
    public static final /* synthetic */ zzb zza;

    static /* synthetic */ {
        zza = new zzb();
    }

    private /* synthetic */ zzb() {
    }

    public final Object create(ComponentContainer componentContainer) {
        return new LanguageIdentifierImpl.Factory((zzg)componentContainer.get(zzg.class), (ExecutorSelector)componentContainer.get(ExecutorSelector.class));
    }
}


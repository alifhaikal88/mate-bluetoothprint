/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.firebase.components.ComponentContainer
 *  com.google.firebase.components.ComponentFactory
 *  com.google.mlkit.common.sdkinternal.Cleaner
 *  java.lang.Object
 */
package com.google.mlkit.common.internal;

import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.mlkit.common.sdkinternal.Cleaner;

public final class zze
implements ComponentFactory {
    public static final /* synthetic */ zze zza;

    static /* synthetic */ {
        zza = new zze();
    }

    private /* synthetic */ zze() {
    }

    public final Object create(ComponentContainer componentContainer) {
        return Cleaner.create();
    }
}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.firebase.components.ComponentContainer
 *  com.google.firebase.components.ComponentFactory
 *  com.google.mlkit.common.internal.model.zzg
 *  com.google.mlkit.common.sdkinternal.MlKitContext
 *  java.lang.Class
 *  java.lang.Object
 */
package com.google.mlkit.common.internal;

import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.mlkit.common.sdkinternal.MlKitContext;

public final class zzg
implements ComponentFactory {
    public static final /* synthetic */ zzg zza;

    static /* synthetic */ {
        zza = new zzg();
    }

    private /* synthetic */ zzg() {
    }

    public final Object create(ComponentContainer componentContainer) {
        return new com.google.mlkit.common.internal.model.zzg((MlKitContext)componentContainer.get(MlKitContext.class));
    }
}


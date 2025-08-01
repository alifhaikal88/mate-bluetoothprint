/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.firebase.components.ComponentContainer
 *  com.google.firebase.components.ComponentFactory
 *  com.google.mlkit.common.sdkinternal.MlKitContext
 *  com.google.mlkit.common.sdkinternal.model.ModelFileHelper
 *  java.lang.Class
 *  java.lang.Object
 */
package com.google.mlkit.common.internal;

import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.model.ModelFileHelper;

public final class zza
implements ComponentFactory {
    public static final /* synthetic */ zza zza;

    static /* synthetic */ {
        zza = new zza();
    }

    private /* synthetic */ zza() {
    }

    public final Object create(ComponentContainer componentContainer) {
        return new ModelFileHelper((MlKitContext)componentContainer.get(MlKitContext.class));
    }
}


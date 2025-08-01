/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.firebase.components.ComponentContainer
 *  com.google.firebase.components.ComponentFactory
 *  com.google.mlkit.common.sdkinternal.MlKitContext
 *  java.lang.Class
 *  java.lang.Object
 */
package com.google.mlkit.vision.text.internal;

import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.vision.text.internal.zzn;

public final class zzq
implements ComponentFactory {
    public static final /* synthetic */ zzq zza;

    static /* synthetic */ {
        zza = new zzq();
    }

    private /* synthetic */ zzq() {
    }

    public final Object create(ComponentContainer componentContainer) {
        return new zzn((MlKitContext)componentContainer.get(MlKitContext.class));
    }
}


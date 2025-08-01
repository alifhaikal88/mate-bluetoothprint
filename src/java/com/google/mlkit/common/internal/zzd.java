/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.firebase.components.ComponentContainer
 *  com.google.firebase.components.ComponentFactory
 *  com.google.firebase.inject.Provider
 *  com.google.mlkit.common.sdkinternal.ExecutorSelector
 *  com.google.mlkit.common.sdkinternal.MlKitThreadPool
 *  java.lang.Class
 *  java.lang.Object
 */
package com.google.mlkit.common.internal;

import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.inject.Provider;
import com.google.mlkit.common.sdkinternal.ExecutorSelector;
import com.google.mlkit.common.sdkinternal.MlKitThreadPool;

public final class zzd
implements ComponentFactory {
    public static final /* synthetic */ zzd zza;

    static /* synthetic */ {
        zza = new zzd();
    }

    private /* synthetic */ zzd() {
    }

    public final Object create(ComponentContainer componentContainer) {
        return new ExecutorSelector(componentContainer.getProvider(MlKitThreadPool.class));
    }
}


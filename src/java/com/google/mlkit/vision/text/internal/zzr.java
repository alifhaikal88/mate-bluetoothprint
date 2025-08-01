/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.firebase.components.ComponentContainer
 *  com.google.firebase.components.ComponentFactory
 *  com.google.mlkit.common.sdkinternal.ExecutorSelector
 *  java.lang.Class
 *  java.lang.Object
 */
package com.google.mlkit.vision.text.internal;

import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.mlkit.common.sdkinternal.ExecutorSelector;
import com.google.mlkit.vision.text.internal.zzm;
import com.google.mlkit.vision.text.internal.zzn;

public final class zzr
implements ComponentFactory {
    public static final /* synthetic */ zzr zza;

    static /* synthetic */ {
        zza = new zzr();
    }

    private /* synthetic */ zzr() {
    }

    public final Object create(ComponentContainer componentContainer) {
        return new zzm((zzn)((Object)componentContainer.get(zzn.class)), (ExecutorSelector)componentContainer.get(ExecutorSelector.class));
    }
}


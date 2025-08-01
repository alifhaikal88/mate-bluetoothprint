/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.firebase.components.ComponentContainer
 *  com.google.firebase.components.ComponentFactory
 *  java.lang.Class
 *  java.lang.Object
 *  java.util.Set
 */
package com.google.mlkit.vision.common.internal;

import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.mlkit.vision.common.internal.MultiFlavorDetectorCreator;
import java.util.Set;

public final class zzf
implements ComponentFactory {
    public static final /* synthetic */ zzf zza;

    static /* synthetic */ {
        zza = new zzf();
    }

    private /* synthetic */ zzf() {
    }

    public final Object create(ComponentContainer componentContainer) {
        return new MultiFlavorDetectorCreator(componentContainer.setOf(MultiFlavorDetectorCreator.Registration.class));
    }
}


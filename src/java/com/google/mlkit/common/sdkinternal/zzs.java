/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.google.firebase.components.ComponentContainer
 *  com.google.firebase.components.ComponentFactory
 *  com.google.mlkit.common.sdkinternal.SharedPrefManager
 *  java.lang.Class
 *  java.lang.Object
 */
package com.google.mlkit.common.sdkinternal;

import android.content.Context;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;

public final class zzs
implements ComponentFactory {
    public static final /* synthetic */ zzs zza;

    static /* synthetic */ {
        zza = new zzs();
    }

    private /* synthetic */ zzs() {
    }

    public final Object create(ComponentContainer componentContainer) {
        return new SharedPrefManager((Context)componentContainer.get(Context.class));
    }
}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.android.gms.internal.mlkit_common.zzar
 *  com.google.firebase.components.Component
 *  com.google.firebase.components.Component$Builder
 *  com.google.firebase.components.ComponentFactory
 *  com.google.firebase.components.ComponentRegistrar
 *  com.google.firebase.components.Dependency
 *  com.google.mlkit.common.internal.model.zzg
 *  com.google.mlkit.common.sdkinternal.Cleaner
 *  com.google.mlkit.common.sdkinternal.ExecutorSelector
 *  com.google.mlkit.common.sdkinternal.MlKitContext
 *  com.google.mlkit.common.sdkinternal.MlKitThreadPool
 *  com.google.mlkit.common.sdkinternal.SharedPrefManager
 *  com.google.mlkit.common.sdkinternal.model.ModelFileHelper
 *  java.lang.Object
 *  java.util.List
 */
package com.google.mlkit.common.internal;

import com.google.android.gms.internal.mlkit_common.zzar;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.Dependency;
import com.google.mlkit.common.internal.model.zzg;
import com.google.mlkit.common.internal.zza;
import com.google.mlkit.common.internal.zzb;
import com.google.mlkit.common.internal.zzc;
import com.google.mlkit.common.internal.zzd;
import com.google.mlkit.common.internal.zze;
import com.google.mlkit.common.internal.zzf;
import com.google.mlkit.common.internal.zzh;
import com.google.mlkit.common.model.RemoteModelManager;
import com.google.mlkit.common.sdkinternal.Cleaner;
import com.google.mlkit.common.sdkinternal.CloseGuard;
import com.google.mlkit.common.sdkinternal.ExecutorSelector;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.MlKitThreadPool;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;
import com.google.mlkit.common.sdkinternal.model.ModelFileHelper;
import java.util.List;

public class CommonComponentRegistrar
implements ComponentRegistrar {
    public static final /* synthetic */ int zza;

    public final List getComponents() {
        return zzar.zzi((Object)SharedPrefManager.COMPONENT, (Object)Component.builder(ModelFileHelper.class).add(Dependency.required(MlKitContext.class)).factory((ComponentFactory)zza.zza).build(), (Object)Component.builder(MlKitThreadPool.class).factory((ComponentFactory)zzb.zza).build(), (Object)Component.builder(RemoteModelManager.class).add(Dependency.setOf(RemoteModelManager.RemoteModelManagerRegistration.class)).factory((ComponentFactory)zzc.zza).build(), (Object)Component.builder(ExecutorSelector.class).add(Dependency.requiredProvider(MlKitThreadPool.class)).factory((ComponentFactory)zzd.zza).build(), (Object)Component.builder(Cleaner.class).factory((ComponentFactory)zze.zza).build(), (Object)Component.builder(CloseGuard.Factory.class).add(Dependency.required(Cleaner.class)).factory((ComponentFactory)zzf.zza).build(), (Object)Component.builder(zzg.class).add(Dependency.required(MlKitContext.class)).factory((ComponentFactory)com.google.mlkit.common.internal.zzg.zza).build(), (Object)Component.intoSetBuilder(RemoteModelManager.RemoteModelManagerRegistration.class).add(Dependency.requiredProvider(zzg.class)).factory((ComponentFactory)zzh.zza).build());
    }
}


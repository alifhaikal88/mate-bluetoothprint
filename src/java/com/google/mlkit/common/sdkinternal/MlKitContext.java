/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.google.android.gms.common.internal.Preconditions
 *  com.google.android.gms.tasks.TaskExecutors
 *  com.google.firebase.components.Component
 *  com.google.firebase.components.ComponentDiscovery
 *  com.google.firebase.components.ComponentRegistrar
 *  com.google.firebase.components.ComponentRuntime
 *  com.google.firebase.components.ComponentRuntime$Builder
 *  java.lang.Class
 *  java.lang.Iterable
 *  java.lang.Object
 *  java.util.Collection
 *  java.util.List
 *  java.util.concurrent.Executor
 */
package com.google.mlkit.common.sdkinternal;

import android.content.Context;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.TaskExecutors;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentDiscovery;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.ComponentRuntime;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Executor;

public class MlKitContext {
    private static final Object zza = new Object();
    private static MlKitContext zzb;
    private ComponentRuntime zzc;

    private MlKitContext() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static MlKitContext getInstance() {
        Object object;
        Object object2 = object = zza;
        synchronized (object2) {
            boolean bl = zzb != null;
            Preconditions.checkState((boolean)bl, (Object)"MlKitContext has not been initialized");
            return (MlKitContext)Preconditions.checkNotNull((Object)zzb);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static MlKitContext initialize(Context context, List<ComponentRegistrar> list) {
        Object object;
        Object object2 = object = zza;
        synchronized (object2) {
            ComponentRuntime componentRuntime;
            MlKitContext mlKitContext;
            boolean bl = zzb == null;
            Preconditions.checkState((boolean)bl, (Object)"MlKitContext is already initialized");
            zzb = mlKitContext = new MlKitContext();
            Context context2 = MlKitContext.zzb(context);
            Executor executor = TaskExecutors.MAIN_THREAD;
            Component[] arrcomponent = new Component[]{Component.of((Object)context2, Context.class, (Class[])new Class[0]), Component.of((Object)mlKitContext, MlKitContext.class, (Class[])new Class[0])};
            mlKitContext.zzc = componentRuntime = new ComponentRuntime(executor, list, arrcomponent);
            componentRuntime.initializeEagerComponents(true);
            return zzb;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static MlKitContext initializeIfNeeded(Context context) {
        Object object;
        Object object2 = object = zza;
        synchronized (object2) {
            MlKitContext mlKitContext = zzb;
            if (mlKitContext == null) return MlKitContext.zza(context);
            return mlKitContext;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static MlKitContext zza(Context context) {
        Object object;
        Object object2 = object = zza;
        synchronized (object2) {
            ComponentRuntime componentRuntime;
            MlKitContext mlKitContext;
            boolean bl = zzb == null;
            Preconditions.checkState((boolean)bl, (Object)"MlKitContext is already initialized");
            zzb = mlKitContext = new MlKitContext();
            Context context2 = MlKitContext.zzb(context);
            List list = ComponentDiscovery.forContext((Context)context2, MlKitComponentDiscoveryService.class).discoverLazy();
            mlKitContext.zzc = componentRuntime = ComponentRuntime.builder((Executor)TaskExecutors.MAIN_THREAD).addLazyComponentRegistrars((Collection)list).addComponent(Component.of((Object)context2, Context.class, (Class[])new Class[0])).addComponent(Component.of((Object)mlKitContext, MlKitContext.class, (Class[])new Class[0])).build();
            componentRuntime.initializeEagerComponents(true);
            return zzb;
        }
    }

    private static Context zzb(Context context) {
        Context context2 = context.getApplicationContext();
        if (context2 != null) {
            return context2;
        }
        return context;
    }

    public <T> T get(Class<T> class_) {
        boolean bl = zzb == this;
        Preconditions.checkState((boolean)bl, (Object)"MlKitContext has been deleted");
        Preconditions.checkNotNull((Object)this.zzc);
        return (T)this.zzc.get(class_);
    }

    public Context getApplicationContext() {
        return this.get(Context.class);
    }
}


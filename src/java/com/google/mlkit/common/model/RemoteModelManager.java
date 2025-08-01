/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.android.gms.common.internal.Preconditions
 *  com.google.android.gms.tasks.Task
 *  com.google.android.gms.tasks.Tasks
 *  com.google.firebase.inject.Provider
 *  com.google.mlkit.common.model.RemoteModel
 *  com.google.mlkit.common.sdkinternal.MlKitContext
 *  com.google.mlkit.common.sdkinternal.model.RemoteModelManagerInterface
 *  java.lang.Boolean
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Void
 *  java.util.HashMap
 *  java.util.Map
 *  java.util.Set
 */
package com.google.mlkit.common.model;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.inject.Provider;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.model.DownloadConditions;
import com.google.mlkit.common.model.RemoteModel;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.model.RemoteModelManagerInterface;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class RemoteModelManager {
    private final Map zza = new HashMap();

    public RemoteModelManager(Set<RemoteModelManagerRegistration> set) {
        for (RemoteModelManagerRegistration remoteModelManagerRegistration : set) {
            this.zza.put((Object)remoteModelManagerRegistration.zzb(), (Object)remoteModelManagerRegistration.zza());
        }
    }

    public static RemoteModelManager getInstance() {
        Class<RemoteModelManager> class_ = RemoteModelManager.class;
        synchronized (RemoteModelManager.class) {
            RemoteModelManager remoteModelManager = (RemoteModelManager)MlKitContext.getInstance().get(RemoteModelManager.class);
            // ** MonitorExit[var2] (shouldn't be in output)
            return remoteModelManager;
        }
    }

    private final RemoteModelManagerInterface zza(Class class_) {
        return (RemoteModelManagerInterface)((Provider)Preconditions.checkNotNull((Object)((Provider)this.zza.get((Object)class_)))).get();
    }

    public Task<Void> deleteDownloadedModel(RemoteModel remoteModel) {
        Preconditions.checkNotNull((Object)remoteModel, (Object)"RemoteModel cannot be null");
        return this.zza(remoteModel.getClass()).deleteDownloadedModel(remoteModel);
    }

    public Task<Void> download(RemoteModel remoteModel, DownloadConditions downloadConditions) {
        Preconditions.checkNotNull((Object)remoteModel, (Object)"RemoteModel cannot be null");
        Preconditions.checkNotNull((Object)downloadConditions, (Object)"DownloadConditions cannot be null");
        if (this.zza.containsKey((Object)remoteModel.getClass())) {
            return this.zza(remoteModel.getClass()).download(remoteModel, downloadConditions);
        }
        String string = remoteModel.getClass().getSimpleName();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Feature model '");
        stringBuilder.append(string);
        stringBuilder.append("' doesn't have a corresponding modelmanager registered.");
        return Tasks.forException((Exception)new MlKitException(stringBuilder.toString(), 13));
    }

    public <T extends RemoteModel> Task<Set<T>> getDownloadedModels(Class<T> class_) {
        return ((RemoteModelManagerInterface)((Provider)Preconditions.checkNotNull((Object)((Provider)this.zza.get(class_)))).get()).getDownloadedModels();
    }

    public Task<Boolean> isModelDownloaded(RemoteModel remoteModel) {
        Preconditions.checkNotNull((Object)remoteModel, (Object)"RemoteModel cannot be null");
        return this.zza(remoteModel.getClass()).isModelDownloaded(remoteModel);
    }

    public static class RemoteModelManagerRegistration {
        private final Class zza;
        private final Provider zzb;

        public <RemoteT extends RemoteModel> RemoteModelManagerRegistration(Class<RemoteT> class_, Provider<? extends RemoteModelManagerInterface<RemoteT>> provider) {
            this.zza = class_;
            this.zzb = provider;
        }

        final Provider zza() {
            return this.zzb;
        }

        final Class zzb() {
            return this.zza;
        }
    }

}


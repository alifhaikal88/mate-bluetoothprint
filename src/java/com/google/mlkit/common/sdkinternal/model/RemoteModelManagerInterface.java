/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.android.gms.tasks.Task
 *  java.lang.Boolean
 *  java.lang.Object
 *  java.lang.Void
 *  java.util.Set
 */
package com.google.mlkit.common.sdkinternal.model;

import com.google.android.gms.tasks.Task;
import com.google.mlkit.common.model.DownloadConditions;
import com.google.mlkit.common.model.RemoteModel;
import java.util.Set;

public interface RemoteModelManagerInterface<RemoteT extends RemoteModel> {
    public Task<Void> deleteDownloadedModel(RemoteT var1);

    public Task<Void> download(RemoteT var1, DownloadConditions var2);

    public Task<Set<RemoteT>> getDownloadedModels();

    public Task<Boolean> isModelDownloaded(RemoteT var1);
}


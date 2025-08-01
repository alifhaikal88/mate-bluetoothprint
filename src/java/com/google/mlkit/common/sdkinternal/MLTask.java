/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.mlkit.common.sdkinternal.ModelResource
 *  com.google.mlkit.common.sdkinternal.TaskQueue
 *  java.lang.Object
 */
package com.google.mlkit.common.sdkinternal;

import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.sdkinternal.MLTaskInput;
import com.google.mlkit.common.sdkinternal.ModelResource;
import com.google.mlkit.common.sdkinternal.TaskQueue;

public abstract class MLTask<T, S extends MLTaskInput>
extends ModelResource {
    public MLTask() {
    }

    protected MLTask(TaskQueue taskQueue) {
        super(taskQueue);
    }

    public abstract T run(S var1) throws MlKitException;
}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.mlkit.common.model.RemoteModel
 *  java.lang.Object
 */
package com.google.mlkit.common.sdkinternal.model;

import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.model.RemoteModel;
import com.google.mlkit.common.sdkinternal.ModelInfo;

public interface ModelInfoRetrieverInterop {
    public ModelInfo retrieveRemoteModelInfo(RemoteModel var1) throws MlKitException;
}


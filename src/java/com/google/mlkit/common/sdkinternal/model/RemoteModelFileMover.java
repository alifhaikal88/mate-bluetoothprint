/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.File
 *  java.lang.Object
 */
package com.google.mlkit.common.sdkinternal.model;

import com.google.mlkit.common.MlKitException;
import java.io.File;

public interface RemoteModelFileMover {
    public File getModelFileDestination() throws MlKitException;

    public File moveAllFilesFromPrivateTempToPrivateDestination(File var1) throws MlKitException;
}


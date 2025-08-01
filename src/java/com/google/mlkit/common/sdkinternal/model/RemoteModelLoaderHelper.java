/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.nio.MappedByteBuffer
 */
package com.google.mlkit.common.sdkinternal.model;

import com.google.mlkit.common.MlKitException;
import java.nio.MappedByteBuffer;

public interface RemoteModelLoaderHelper {
    public MappedByteBuffer loadModelAtPath(String var1) throws MlKitException;
}


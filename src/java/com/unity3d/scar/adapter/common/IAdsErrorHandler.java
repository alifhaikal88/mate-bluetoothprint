/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 */
package com.unity3d.scar.adapter.common;

import com.unity3d.scar.adapter.common.IUnityAdsError;

public interface IAdsErrorHandler<T extends IUnityAdsError> {
    public void handleError(T var1);
}


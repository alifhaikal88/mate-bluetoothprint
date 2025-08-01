/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.ads.operation.show.ShowOperationState
 *  java.lang.Object
 */
package com.unity3d.services.ads.operation.show;

import com.unity3d.ads.IUnityAdsShowListener;
import com.unity3d.services.ads.operation.IAdOperation;
import com.unity3d.services.ads.operation.show.ShowOperationState;

public interface IShowOperation
extends IAdOperation,
IUnityAdsShowListener {
    public ShowOperationState getShowOperationState();
}


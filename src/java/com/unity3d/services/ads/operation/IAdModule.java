/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.request.metrics.SDKMetricsSender
 *  java.lang.Object
 */
package com.unity3d.services.ads.operation;

import com.unity3d.services.core.request.metrics.SDKMetricsSender;
import com.unity3d.services.core.webview.bridge.IWebViewBridgeInvoker;
import com.unity3d.services.core.webview.bridge.IWebViewBridgeSharedObjectStore;
import com.unity3d.services.core.webview.bridge.IWebViewSharedObject;

public interface IAdModule<T extends IWebViewSharedObject, T2>
extends IWebViewBridgeSharedObjectStore<T> {
    public void executeAdOperation(IWebViewBridgeInvoker var1, T2 var2);

    public SDKMetricsSender getMetricSender();
}


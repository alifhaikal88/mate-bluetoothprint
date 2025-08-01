/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.core.webview.bridge.invocation;

import com.unity3d.services.core.webview.bridge.CallbackStatus;

public interface IWebViewBridgeInvocationCallback {
    public void onFailure(String var1, CallbackStatus var2);

    public void onSuccess();

    public void onTimeout();
}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.core.webview.bridge;

import com.unity3d.services.core.webview.bridge.IWebViewSharedObject;

public interface IWebViewBridgeSharedObjectStore<T extends IWebViewSharedObject> {
    public T get(String var1);

    public void remove(String var1);

    public void set(T var1);
}


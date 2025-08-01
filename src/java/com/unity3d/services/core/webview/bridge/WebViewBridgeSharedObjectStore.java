/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.webview.bridge.IWebViewBridgeSharedObjectStore
 *  java.lang.Object
 *  java.lang.String
 *  java.util.concurrent.ConcurrentHashMap
 */
package com.unity3d.services.core.webview.bridge;

import com.unity3d.services.core.webview.bridge.IWebViewBridgeSharedObjectStore;
import com.unity3d.services.core.webview.bridge.IWebViewSharedObject;
import java.util.concurrent.ConcurrentHashMap;

public abstract class WebViewBridgeSharedObjectStore<T extends IWebViewSharedObject>
implements IWebViewBridgeSharedObjectStore<T> {
    private ConcurrentHashMap<String, T> _sharedObjects = new ConcurrentHashMap();

    public T get(String string) {
        if (string == null) {
            return null;
        }
        return (T)((IWebViewSharedObject)this._sharedObjects.get((Object)string));
    }

    public void remove(T t) {
        if (t == null) {
            return;
        }
        this.remove(t.getId());
    }

    public void remove(String string) {
        this._sharedObjects.remove((Object)string);
    }

    public void set(T t) {
        if (t == null) {
            return;
        }
        this._sharedObjects.put((Object)t.getId(), t);
    }
}


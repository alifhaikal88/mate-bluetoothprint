/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.webview.WebViewApp
 *  com.unity3d.services.core.webview.bridge.IWebViewBridgeInvoker
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.reflect.Method
 */
package com.unity3d.services.core.webview.bridge;

import com.unity3d.services.core.webview.WebViewApp;
import com.unity3d.services.core.webview.bridge.IWebViewBridgeInvoker;
import java.lang.reflect.Method;

public class WebViewBridgeInvoker
implements IWebViewBridgeInvoker {
    public /* varargs */ boolean invokeMethod(String string, String string2, Method method, Object ... arrobject) {
        return WebViewApp.getCurrentApp().invokeMethod(string, string2, method, arrobject);
    }
}


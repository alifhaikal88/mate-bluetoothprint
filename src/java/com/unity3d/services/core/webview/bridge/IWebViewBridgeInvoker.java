/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.reflect.Method
 */
package com.unity3d.services.core.webview.bridge;

import java.lang.reflect.Method;

public interface IWebViewBridgeInvoker {
    public /* varargs */ boolean invokeMethod(String var1, String var2, Method var3, Object ... var4);
}


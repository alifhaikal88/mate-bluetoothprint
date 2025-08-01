/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.webview.bridge.invocation.IWebViewBridgeInvocation
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.util.concurrent.ExecutorService
 *  java.util.concurrent.Future
 */
package com.unity3d.services.core.webview.bridge.invocation;

import com.unity3d.services.core.webview.bridge.IWebViewBridgeInvoker;
import com.unity3d.services.core.webview.bridge.invocation.IWebViewBridgeInvocation;
import com.unity3d.services.core.webview.bridge.invocation.IWebViewBridgeInvocationCallback;
import com.unity3d.services.core.webview.bridge.invocation.WebViewBridgeInvocationRunnable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

public class WebViewBridgeInvocation
implements IWebViewBridgeInvocation {
    private static IWebViewBridgeInvocationCallback invocationCallback;
    private ExecutorService _executorService;
    private IWebViewBridgeInvoker _webViewBridgeInvoker;

    public WebViewBridgeInvocation(ExecutorService executorService, IWebViewBridgeInvoker iWebViewBridgeInvoker, IWebViewBridgeInvocationCallback iWebViewBridgeInvocationCallback) {
        this._executorService = executorService;
        invocationCallback = iWebViewBridgeInvocationCallback;
        if (iWebViewBridgeInvoker != null) {
            this._webViewBridgeInvoker = iWebViewBridgeInvoker;
            return;
        }
        throw new IllegalArgumentException("webViewBridgeInvoker cannot be null");
    }

    public /* varargs */ void invoke(String string2, String string3, int n2, Object ... arrobject) {
        WebViewBridgeInvocation webViewBridgeInvocation = this;
        synchronized (webViewBridgeInvocation) {
            ExecutorService executorService = this._executorService;
            WebViewBridgeInvocationRunnable webViewBridgeInvocationRunnable = new WebViewBridgeInvocationRunnable(invocationCallback, this._webViewBridgeInvoker, string2, string3, n2, arrobject);
            executorService.submit((Runnable)webViewBridgeInvocationRunnable);
            return;
        }
    }
}


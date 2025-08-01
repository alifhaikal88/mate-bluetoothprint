/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.ConditionVariable
 *  com.unity3d.services.core.webview.bridge.IWebViewBridgeInvoker
 *  com.unity3d.services.core.webview.bridge.invocation.IWebViewBridgeInvocationCallback
 *  java.lang.Class
 *  java.lang.IllegalArgumentException
 *  java.lang.NoSuchMethodException
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Throwable
 *  java.lang.reflect.Method
 */
package com.unity3d.services.core.webview.bridge.invocation;

import android.os.ConditionVariable;
import com.unity3d.services.core.webview.bridge.CallbackStatus;
import com.unity3d.services.core.webview.bridge.IWebViewBridgeInvoker;
import com.unity3d.services.core.webview.bridge.invocation.IWebViewBridgeInvocationCallback;
import java.lang.reflect.Method;

public class WebViewBridgeInvocationRunnable
implements Runnable {
    private static CallbackStatus _callbackStatus;
    private static ConditionVariable _responseTimeout;
    private String _className;
    private IWebViewBridgeInvocationCallback _invocationCallback;
    private Object[] _invocationParameters;
    private String _methodName;
    private int _timeoutLengthInMilliSeconds;
    private Method _webViewBridgeCallbackMethod;
    private IWebViewBridgeInvoker _webViewBridgeInvoker;

    public /* varargs */ WebViewBridgeInvocationRunnable(IWebViewBridgeInvocationCallback iWebViewBridgeInvocationCallback, IWebViewBridgeInvoker iWebViewBridgeInvoker, String string, String string2, int n, Object ... arrobject) {
        try {
            this._webViewBridgeCallbackMethod = WebViewBridgeInvocationRunnable.class.getMethod("onInvocationComplete", new Class[]{CallbackStatus.class});
        }
        catch (NoSuchMethodException noSuchMethodException) {
            throw new IllegalArgumentException("WebViewBridgeInvocation callback method cannot be found", (Throwable)noSuchMethodException);
        }
        this._invocationCallback = iWebViewBridgeInvocationCallback;
        this._webViewBridgeInvoker = iWebViewBridgeInvoker;
        this._className = string;
        this._methodName = string2;
        this._timeoutLengthInMilliSeconds = n;
        this._invocationParameters = arrobject;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void onInvocationComplete(CallbackStatus callbackStatus) {
        Class<WebViewBridgeInvocationRunnable> class_ = WebViewBridgeInvocationRunnable.class;
        synchronized (WebViewBridgeInvocationRunnable.class) {
            _callbackStatus = callbackStatus;
            ConditionVariable conditionVariable = _responseTimeout;
            if (conditionVariable != null) {
                conditionVariable.open();
            }
            // ** MonitorExit[var3_1] (shouldn't be in output)
            return;
        }
    }

    public void run() {
        _callbackStatus = null;
        _responseTimeout = new ConditionVariable();
        boolean bl = this._webViewBridgeInvoker.invokeMethod(this._className, this._methodName, this._webViewBridgeCallbackMethod, this._invocationParameters);
        IWebViewBridgeInvocationCallback iWebViewBridgeInvocationCallback = this._invocationCallback;
        if (iWebViewBridgeInvocationCallback == null) {
            return;
        }
        if (!bl) {
            iWebViewBridgeInvocationCallback.onFailure("WebViewBridgeInvocationRunnable:run: invokeMethod failure", null);
            return;
        }
        if (_responseTimeout.block((long)this._timeoutLengthInMilliSeconds)) {
            if (_callbackStatus == CallbackStatus.OK) {
                this._invocationCallback.onSuccess();
                return;
            }
            this._invocationCallback.onFailure("WebViewBridgeInvocationRunnable:run CallbackStatus.Error", _callbackStatus);
            return;
        }
        this._invocationCallback.onTimeout();
    }
}


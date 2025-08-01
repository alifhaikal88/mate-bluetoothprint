/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.webview.bridge.INativeCallbackSubject
 *  com.unity3d.services.core.webview.bridge.IWebViewBridge
 *  com.unity3d.services.core.webview.bridge.NativeCallback
 *  com.unity3d.services.core.webview.bridge.SharedInstances
 *  com.unity3d.services.core.webview.bridge.WebViewBridgeError
 *  com.unity3d.services.core.webview.bridge.WebViewCallback
 *  com.unity3d.services.core.webview.bridge.WebViewExposed
 *  java.lang.Class
 *  java.lang.Enum
 *  java.lang.Exception
 *  java.lang.IllegalAccessException
 *  java.lang.IllegalArgumentException
 *  java.lang.Integer
 *  java.lang.NoSuchMethodException
 *  java.lang.Object
 *  java.lang.Package
 *  java.lang.String
 *  java.lang.System
 *  java.lang.annotation.Annotation
 *  java.lang.reflect.InvocationTargetException
 *  java.lang.reflect.Method
 *  java.util.Arrays
 *  java.util.HashMap
 *  org.json.JSONException
 */
package com.unity3d.services.core.webview.bridge;

import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.webview.bridge.INativeCallbackSubject;
import com.unity3d.services.core.webview.bridge.IWebViewBridge;
import com.unity3d.services.core.webview.bridge.NativeCallback;
import com.unity3d.services.core.webview.bridge.SharedInstances;
import com.unity3d.services.core.webview.bridge.WebViewBridgeError;
import com.unity3d.services.core.webview.bridge.WebViewCallback;
import com.unity3d.services.core.webview.bridge.WebViewExposed;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import org.json.JSONException;

public class WebViewBridge
implements IWebViewBridge {
    private static IWebViewBridge _instance;
    private HashMap<String, HashMap<String, HashMap<Integer, Method>>> _classTable;
    private final INativeCallbackSubject nativeCallbackSubject;

    private WebViewBridge(Class[] arrclass, INativeCallbackSubject iNativeCallbackSubject) {
        this.nativeCallbackSubject = iNativeCallbackSubject;
        if (arrclass == null) {
            return;
        }
        this._classTable = new HashMap();
        for (Class class_ : arrclass) {
            if (class_ == null || !class_.getPackage().getName().startsWith("com.unity3d.services") && !class_.getPackage().getName().startsWith("com.unity3d.ads.test")) continue;
            HashMap hashMap = new HashMap();
            for (Method method : class_.getMethods()) {
                if (method.getAnnotation(WebViewExposed.class) == null) continue;
                String string = method.getName();
                HashMap hashMap2 = hashMap.containsKey((Object)string) ? (HashMap)hashMap.get((Object)string) : new HashMap();
                hashMap2.put((Object)Arrays.deepHashCode((Object[])method.getParameterTypes()), (Object)method);
                hashMap.put((Object)string, (Object)hashMap2);
            }
            this._classTable.put((Object)class_.getName(), (Object)hashMap);
        }
    }

    private Method findMethod(String string, String string2, Object[] arrobject) throws JSONException, NoSuchMethodException {
        if (this._classTable.containsKey((Object)string)) {
            HashMap hashMap = (HashMap)this._classTable.get((Object)string);
            if (hashMap.containsKey((Object)string2)) {
                return (Method)((HashMap)hashMap.get((Object)string2)).get((Object)Arrays.deepHashCode((Object[])this.getTypes(arrobject)));
            }
            throw new NoSuchMethodException();
        }
        throw new NoSuchMethodException();
    }

    public static IWebViewBridge getInstance() {
        return _instance;
    }

    private Class<?>[] getTypes(Object[] arrobject) throws JSONException {
        Class[] arrclass = arrobject == null ? new Class[1] : new Class[1 + arrobject.length];
        if (arrobject != null) {
            for (int i2 = 0; i2 < arrobject.length; ++i2) {
                arrclass[i2] = arrobject[i2].getClass();
            }
        }
        arrclass[arrclass.length - 1] = WebViewCallback.class;
        return arrclass;
    }

    private Object[] getValues(Object[] arrobject, WebViewCallback webViewCallback) throws JSONException {
        Object[] arrobject2;
        if (arrobject == null) {
            if (webViewCallback == null) {
                return null;
            }
            arrobject2 = new Object[1];
        } else {
            int n2 = arrobject.length;
            int n3 = webViewCallback != null ? 1 : 0;
            arrobject2 = new Object[n2 + n3];
        }
        if (arrobject != null) {
            System.arraycopy((Object)arrobject, (int)0, (Object)arrobject2, (int)0, (int)arrobject.length);
        }
        if (webViewCallback != null) {
            arrobject2[arrobject2.length - 1] = webViewCallback;
        }
        return arrobject2;
    }

    public static void setClassTable(Class[] arrclass) {
        _instance = new WebViewBridge(arrclass, SharedInstances.INSTANCE.getWebViewAppNativeCallbackSubject());
    }

    public void handleCallback(String string, String string2, Object[] arrobject) throws Exception {
        void var5_9;
        NativeCallback nativeCallback = this.nativeCallbackSubject.getCallback(string);
        try {
            nativeCallback.invoke(string2, this.getValues(arrobject, null));
            return;
        }
        catch (IllegalArgumentException illegalArgumentException) {
        }
        catch (JSONException jSONException) {
        }
        catch (IllegalAccessException illegalAccessException) {
        }
        catch (InvocationTargetException invocationTargetException) {
            // empty catch block
        }
        DeviceLog.error("Error while invoking method");
        throw var5_9;
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public void handleInvocation(String string, String string2, Object[] arrobject, WebViewCallback webViewCallback) throws Exception {
        void var7_10;
        void var5_15;
        Method method = this.findMethod(string, string2, arrobject);
        try {
            method.invoke(null, this.getValues(arrobject, webViewCallback));
            return;
        }
        catch (IllegalArgumentException illegalArgumentException) {
        }
        catch (IllegalAccessException illegalAccessException) {
        }
        catch (InvocationTargetException invocationTargetException) {
        }
        catch (JSONException jSONException) {
            // empty catch block
        }
        if (webViewCallback == null) throw var7_10;
        WebViewBridgeError webViewBridgeError = WebViewBridgeError.INVOCATION_FAILED;
        Object[] arrobject2 = new Object[]{string, string2, arrobject, var7_10.getMessage()};
        webViewCallback.error((Enum)webViewBridgeError, arrobject2);
        throw var7_10;
        catch (NoSuchMethodException noSuchMethodException) {
        }
        catch (JSONException jSONException) {
            // empty catch block
        }
        webViewCallback.error((Enum)WebViewBridgeError.METHOD_NOT_FOUND, new Object[]{string, string2, arrobject});
        throw var5_15;
    }
}


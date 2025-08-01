/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.webview.bridge.INativeCallbackSubject
 *  com.unity3d.services.core.webview.bridge.SharedInstances
 *  java.lang.Exception
 *  java.lang.IllegalAccessException
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.reflect.InvocationTargetException
 *  java.lang.reflect.Method
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.Locale
 *  java.util.concurrent.atomic.AtomicInteger
 */
package com.unity3d.services.core.webview.bridge;

import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.webview.bridge.CallbackStatus;
import com.unity3d.services.core.webview.bridge.INativeCallbackSubject;
import com.unity3d.services.core.webview.bridge.SharedInstances;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;

public class NativeCallback {
    private static AtomicInteger _callbackCount = new AtomicInteger(0);
    private Method _callback;
    private String _id;
    private final INativeCallbackSubject _nativeCallbackSubject;

    public NativeCallback(Method method) {
        this(method, SharedInstances.INSTANCE.getWebViewAppNativeCallbackSubject());
    }

    public NativeCallback(Method method, INativeCallbackSubject iNativeCallbackSubject) {
        this._callback = method;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this._callback.getName().toUpperCase(Locale.US));
        stringBuilder.append("_");
        stringBuilder.append(_callbackCount.getAndIncrement());
        this._id = stringBuilder.toString();
        this._nativeCallbackSubject = iNativeCallbackSubject;
    }

    public String getId() {
        return this._id;
    }

    public /* varargs */ void invoke(String string, Object ... arrobject) throws InvocationTargetException, IllegalAccessException, IllegalArgumentException {
        Object[] arrobject2;
        block3 : {
            CallbackStatus callbackStatus;
            block2 : {
                try {
                    callbackStatus = CallbackStatus.valueOf(string);
                    if (arrobject != null) break block2;
                }
                catch (Exception exception) {
                    DeviceLog.error("Illegal status");
                    this._nativeCallbackSubject.remove(this);
                    throw exception;
                }
                arrobject2 = new Object[]{callbackStatus};
                break block3;
            }
            ArrayList arrayList = new ArrayList((Collection)Arrays.asList((Object[])arrobject));
            arrayList.add(0, (Object)callbackStatus);
            arrobject2 = arrayList.toArray();
        }
        this._callback.invoke(null, arrobject2);
        this._nativeCallbackSubject.remove(this);
    }
}


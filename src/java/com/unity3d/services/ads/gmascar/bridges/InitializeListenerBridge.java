/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Class
 *  java.lang.ClassLoader
 *  java.lang.ClassNotFoundException
 *  java.lang.Error
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.reflect.InvocationHandler
 *  java.lang.reflect.Method
 *  java.lang.reflect.Proxy
 *  java.util.HashMap
 *  java.util.Map
 */
package com.unity3d.services.ads.gmascar.bridges;

import com.unity3d.services.ads.gmascar.listeners.IInitializationStatusListener;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.reflection.GenericBridge;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.Map;

public class InitializeListenerBridge
extends GenericBridge {
    private static final String initializationCompleteMethodName = "onInitializationComplete";
    private IInitializationStatusListener _initializationStatusListener;

    public InitializeListenerBridge() {
        super((Map<String, Class<?>[]>)new HashMap<String, Class<?>[]>(){
            {
                try {
                    Class[] arrclass = new Class[]{Class.forName((String)"com.google.android.gms.ads.initialization.InitializationStatus")};
                    this.put((Object)InitializeListenerBridge.initializationCompleteMethodName, (Object)arrclass);
                    return;
                }
                catch (ClassNotFoundException classNotFoundException) {
                    Object[] arrobject = new Object[]{classNotFoundException.getLocalizedMessage()};
                    DeviceLog.debug("Could not find class \"com.google.android.gms.ads.initialization.InitializationStatus\" %s", arrobject);
                    return;
                }
            }
        });
    }

    public Object createInitializeListenerProxy() {
        try {
            ClassLoader classLoader = this.classForName().getClassLoader();
            Class[] arrclass = new Class[]{this.classForName()};
            Object object = Proxy.newProxyInstance((ClassLoader)classLoader, (Class[])arrclass, (InvocationHandler)new InvocationHandler(){

                public Object invoke(Object object, Method method, Object[] arrobject) {
                    if (method.getName().equals((Object)InitializeListenerBridge.initializationCompleteMethodName) && InitializeListenerBridge.this._initializationStatusListener != null) {
                        InitializeListenerBridge.this._initializationStatusListener.onInitializationComplete(arrobject[0]);
                    }
                    return null;
                }
            });
            return object;
        }
        catch (Exception exception) {
            DeviceLog.debug("ERROR: Could not create InitializeCompletionListener");
            return null;
        }
    }

    @Override
    public String getClassName() {
        return "com.google.android.gms.ads.initialization.OnInitializationCompleteListener";
    }

    public void setStatusListener(IInitializationStatusListener iInitializationStatusListener) {
        this._initializationStatusListener = iInitializationStatusListener;
    }

}


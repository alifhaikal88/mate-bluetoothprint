/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Class
 *  java.lang.ClassLoader
 *  java.lang.ClassNotFoundException
 *  java.lang.Object
 *  java.lang.Throwable
 *  java.lang.reflect.InvocationHandler
 *  java.lang.reflect.Method
 *  java.lang.reflect.Proxy
 */
package com.unity3d.services.core.reflection;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

public abstract class GenericListenerProxy
implements InvocationHandler {
    public abstract Class<?> getProxyClass() throws ClassNotFoundException;

    public Object getProxyInstance() throws ClassNotFoundException {
        ClassLoader classLoader = this.getProxyClass().getClassLoader();
        Class[] arrclass = new Class[]{this.getProxyClass()};
        return Proxy.newProxyInstance((ClassLoader)classLoader, (Class[])arrclass, (InvocationHandler)this);
    }

    public Object invoke(Object object, Method method, Object[] arrobject) throws Throwable {
        return method.invoke((Object)this, arrobject);
    }
}


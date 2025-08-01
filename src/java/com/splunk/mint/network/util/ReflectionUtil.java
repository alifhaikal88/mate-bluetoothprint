/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.ClassNotFoundException
 *  java.lang.Object
 *  java.lang.StackTraceElement
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.lang.reflect.Constructor
 *  java.lang.reflect.Method
 *  java.util.Collection
 *  java.util.HashSet
 *  java.util.Iterator
 *  java.util.Set
 */
package com.splunk.mint.network.util;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public final class ReflectionUtil {
    public static final boolean includeObject;

    public static boolean callingClassAnyOf(String[] arrstring) {
        StackTraceElement[] arrstackTraceElement = new Throwable().getStackTrace();
        int n = arrstackTraceElement.length;
        for (int i = 0; i < n; ++i) {
            if (!ReflectionUtil.contains(arrstackTraceElement[i].getClassName(), arrstring)) continue;
            return true;
        }
        return false;
    }

    public static final boolean contains(String string2, String[] arrstring) {
        int n = arrstring.length;
        for (int i = 0; i < n; ++i) {
            if (!string2.contains((CharSequence)arrstring[i])) continue;
            return true;
        }
        return false;
    }

    public static String extractCallingMethod(String[] arrstring) {
        for (StackTraceElement stackTraceElement : new Throwable().getStackTrace()) {
            if (ReflectionUtil.inExcluded(stackTraceElement.getClassName(), arrstring)) continue;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(stackTraceElement.getClassName());
            stringBuilder.append(".");
            stringBuilder.append(stackTraceElement.getMethodName());
            stringBuilder.append(":");
            stringBuilder.append(stackTraceElement.getLineNumber());
            return stringBuilder.toString();
        }
        return null;
    }

    public static Constructor<?> findConstructor(String string2, Class<?>[] arrclass) throws ClassNotFoundException {
        for (Constructor constructor : Class.forName((String)string2).getDeclaredConstructors()) {
            Class[] arrclass2 = constructor.getParameterTypes();
            if (arrclass2.length != arrclass.length) continue;
            boolean bl = true;
            for (int i = 0; i < arrclass2.length; ++i) {
                if (arrclass2[i].equals(arrclass[i])) continue;
                bl = false;
            }
            if (!bl) continue;
            return constructor;
        }
        return null;
    }

    public static Set<Method> getAllMethods(Class<?> class_) {
        HashSet hashSet = new HashSet();
        Iterator iterator = ReflectionUtil.getAllSuperTypes(class_).iterator();
        while (iterator.hasNext()) {
            Method[] arrmethod = ((Class)iterator.next()).getDeclaredMethods();
            int n = arrmethod.length;
            for (int i = 0; i < n; ++i) {
                hashSet.add((Object)arrmethod[i]);
            }
        }
        return hashSet;
    }

    public static Set<Class<?>> getAllSuperTypes(Class<?> class_) {
        HashSet hashSet = new HashSet();
        if (class_ != null && !class_.equals(Object.class)) {
            hashSet.add(class_);
            hashSet.addAll(ReflectionUtil.getAllSuperTypes(class_.getSuperclass()));
            Class[] arrclass = class_.getInterfaces();
            int n = arrclass.length;
            for (int i = 0; i < n; ++i) {
                hashSet.addAll(ReflectionUtil.getAllSuperTypes(arrclass[i]));
            }
        }
        return hashSet;
    }

    private static final boolean inExcluded(String string2, String[] arrstring) {
        int n = arrstring.length;
        for (int i = 0; i < n; ++i) {
            if (!string2.startsWith(arrstring[i])) continue;
            return true;
        }
        return false;
    }
}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Class
 *  java.lang.ClassNotFoundException
 *  java.lang.IllegalAccessException
 *  java.lang.NoSuchMethodException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.reflect.InvocationTargetException
 *  java.lang.reflect.Method
 */
package com.splunk.mint;

import com.splunk.mint.InstrumentationEnvironment;
import com.splunk.mint.Logger;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class InstrumentationEnvironmentUtils {
    public static final String className = "com.splunk.mint.instrumentation.Environment";
    public static final String getInstanceMethodName = "getInstance";

    public static InstrumentationEnvironment getInstance() {
        Method method;
        Class class_;
        Object object;
        try {
            class_ = Class.forName((String)className);
        }
        catch (ClassNotFoundException classNotFoundException) {
            Logger.logInfo("Instrumentation Environment object can not be located in this runtime");
            return null;
        }
        try {
            method = class_.getMethod(getInstanceMethodName, new Class[0]);
        }
        catch (NoSuchMethodException noSuchMethodException) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Instrumentation Environment object is not implementing method:getInstance e: ");
            stringBuilder.append((Object)noSuchMethodException);
            Logger.logWarning(stringBuilder.toString());
            noSuchMethodException.printStackTrace();
            return null;
        }
        try {
            object = method.invoke(null, new Object[0]);
        }
        catch (IllegalAccessException illegalAccessException) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Instrumentation Environment object:getInstance invocation failed e: ");
            stringBuilder.append((Object)illegalAccessException);
            Logger.logWarning(stringBuilder.toString());
            illegalAccessException.printStackTrace();
            return null;
        }
        catch (InvocationTargetException invocationTargetException) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Instrumentation Environment:getInstance invocation failed e: ");
            stringBuilder.append((Object)invocationTargetException);
            Logger.logWarning(stringBuilder.toString());
            invocationTargetException.printStackTrace();
            return null;
        }
        if (object instanceof InstrumentationEnvironment) {
            return (InstrumentationEnvironment)object;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Instrumentation Environment object is not implementing interface:");
        stringBuilder.append(InstrumentationEnvironment.class.toString());
        Logger.logWarning(stringBuilder.toString());
        return null;
    }
}


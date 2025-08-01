/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.ClassLoader
 *  java.lang.ClassNotFoundException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.lang.reflect.Method
 */
package com.bytedance.sdk.component.utils;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.l;
import java.lang.reflect.Method;

public class w {
    public static Class<?> a(String string) {
        try {
            Class class_ = Class.forName((String)string, (boolean)true, (ClassLoader)w.a());
            return class_;
        }
        catch (ClassNotFoundException classNotFoundException) {
            try {
                Class class_ = Class.forName((String)string, (boolean)true, (ClassLoader)w.class.getClassLoader());
                return class_;
            }
            catch (ClassNotFoundException classNotFoundException2) {
                try {
                    Class class_ = Class.forName((String)string);
                    return class_;
                }
                catch (ClassNotFoundException classNotFoundException3) {
                    return null;
                }
            }
        }
    }

    private static ClassLoader a() {
        ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
        if (classLoader == null) {
            classLoader = w.class.getClassLoader();
        }
        return classLoader;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static /* varargs */ Method a(String string, String string2, Class<?> ... arrclass) {
        if (TextUtils.isEmpty((CharSequence)string)) return null;
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return null;
        }
        Class<?> class_ = w.a(string);
        if (class_ == null) return null;
        try {
            return class_.getMethod(string2, arrclass);
        }
        catch (Throwable throwable) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("get method: ");
            stringBuilder.append(string);
            stringBuilder.append(", ");
            stringBuilder.append(string2);
            l.a("TTClassLoader", stringBuilder.toString(), throwable);
        }
        return null;
    }
}


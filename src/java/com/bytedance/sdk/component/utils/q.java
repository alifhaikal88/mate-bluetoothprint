/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.ActivityManager
 *  android.app.ActivityManager$RunningAppProcessInfo
 *  android.app.Application
 *  android.content.Context
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Process
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.ClassLoader
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.lang.reflect.Method
 *  java.util.List
 */
package com.bytedance.sdk.component.utils;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import java.lang.reflect.Method;
import java.util.List;

public class q {
    private static String a;

    private static String a() {
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                String string = Application.getProcessName();
                return string;
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        return null;
    }

    public static boolean a(Context context) {
        if (context != null && context.getApplicationContext() != null) {
            return TextUtils.equals((CharSequence)context.getApplicationContext().getPackageName(), (CharSequence)q.b(context));
        }
        return false;
    }

    private static String b() {
        try {
            Method method = Class.forName((String)"android.app.ActivityThread", (boolean)false, (ClassLoader)Application.class.getClassLoader()).getDeclaredMethod("currentProcessName", new Class[0]);
            method.setAccessible(true);
            Object object = method.invoke(null, new Object[0]);
            if (object instanceof String) {
                String string = (String)object;
                return string;
            }
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
        return null;
    }

    public static String b(Context context) {
        String string;
        String string2;
        String string3;
        if (!TextUtils.isEmpty((CharSequence)a)) {
            return a;
        }
        a = string3 = q.a();
        if (!TextUtils.isEmpty((CharSequence)string3)) {
            return a;
        }
        a = string2 = q.b();
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            return a;
        }
        a = string = q.c(context);
        return string;
    }

    private static String c(Context context) {
        List list;
        if (context == null) {
            return null;
        }
        int n2 = Process.myPid();
        ActivityManager activityManager = (ActivityManager)context.getSystemService("activity");
        if (activityManager != null && (list = activityManager.getRunningAppProcesses()) != null) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : list) {
                if (runningAppProcessInfo.pid != n2) continue;
                return runningAppProcessInfo.processName;
            }
        }
        return null;
    }
}


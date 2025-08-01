/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.ActivityManager
 *  android.app.ActivityManager$RunningAppProcessInfo
 *  android.app.Application
 *  android.content.Context
 *  android.content.pm.ApplicationInfo
 *  android.content.pm.PackageInfo
 *  android.content.pm.PackageManager
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Process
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
package com.bykv.vk.openvk.preload.geckox.utils;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Process;
import com.bykv.vk.openvk.preload.geckox.h.b;
import java.lang.reflect.Method;
import java.util.List;

public final class a {
    public static String a;

    public static String a() {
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

    public static String a(Context context) {
        try {
            String string = context.getPackageManager().getPackageInfo((String)context.getPackageName(), (int)0).versionName;
            return string;
        }
        catch (Exception exception) {
            b.a("gecko-debug-tag", "getVersion:", exception);
            return "null";
        }
    }

    public static String b() {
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
        ApplicationInfo applicationInfo;
        PackageManager packageManager;
        block3 : {
            try {
                packageManager = context.getPackageManager();
                applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 0);
                if (applicationInfo != null) break block3;
                return "";
            }
            catch (Throwable throwable) {
                b.a("gecko-debug-tag", "getApplicationName:", throwable);
                return "";
            }
        }
        String string = applicationInfo.loadLabel(packageManager).toString();
        return string;
    }

    public static String c(Context context) {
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


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.ActivityManager
 *  android.app.ActivityManager$RunningAppProcessInfo
 *  android.app.Application
 *  android.content.ComponentCallbacks
 *  android.content.ComponentCallbacks2
 *  android.content.res.Configuration
 *  android.os.Build
 *  android.os.Build$VERSION
 *  com.splunk.mint.ActionMemoryTrim
 *  java.lang.Double
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runtime
 *  java.lang.String
 *  java.text.DecimalFormat
 */
package com.splunk.mint;

import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Build;
import com.splunk.mint.ActionMemoryTrim;
import com.splunk.mint.ForegroundHandler;
import java.text.DecimalFormat;

class MemoryTrimHandler
implements ComponentCallbacks2 {
    private static MemoryTrimHandler handler = new MemoryTrimHandler();

    private MemoryTrimHandler() {
    }

    public static void initialize(Application application) {
        try {
            application.unregisterComponentCallbacks((ComponentCallbacks)handler);
        }
        catch (Exception exception) {}
        application.registerComponentCallbacks((ComponentCallbacks)handler);
    }

    String getLevel(int n) {
        if (n != 5) {
            if (n != 10) {
                if (n != 15) {
                    if (n != 20) {
                        if (n != 40) {
                            if (n != 60) {
                                if (n != 80) {
                                    return "NA";
                                }
                                return "TRIM_MEMORY_COMPLETE";
                            }
                            return "TRIM_MEMORY_MODERATE";
                        }
                        return "TRIM_MEMORY_BACKGROUND";
                    }
                    return "TRIM_MEMORY_UI_HIDDEN";
                }
                return "TRIM_MEMORY_RUNNING_CRITICAL";
            }
            return "TRIM_MEMORY_RUNNING_LOW";
        }
        return "TRIM_MEMORY_RUNNING_MODERATE";
    }

    public void onConfigurationChanged(Configuration configuration) {
    }

    public void onLowMemory() {
    }

    public void onTrimMemory(int n) {
        DecimalFormat decimalFormat;
        long l;
        if (n == 20) {
            ForegroundHandler.applicationMovedToBackground();
        }
        int n2 = -1;
        try {
            if (Build.VERSION.SDK_INT >= 16) {
                n2 = new ActivityManager.RunningAppProcessInfo().lastTrimLevel;
            }
            decimalFormat = new DecimalFormat("#.##");
            l = Runtime.getRuntime().totalMemory();
        }
        catch (Exception exception) {}
        double d2 = l;
        Double.isNaN((double)d2);
        double d3 = d2 / 1024.0 / 1024.0;
        String string2 = String.valueOf((Object)decimalFormat.format(d3));
        ActionMemoryTrim.createMemoryTrim((String)this.getLevel(n), (String)this.getLevel(n2), (String)string2).save();
    }
}


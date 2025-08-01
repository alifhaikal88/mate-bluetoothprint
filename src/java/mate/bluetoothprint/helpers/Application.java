/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Application
 *  android.content.Context
 *  android.content.SharedPreferences
 *  android.support.multidex.MultiDex
 *  androidx.multidex.MultiDexApplication
 *  com.google.android.play.core.splitcompat.SplitCompat
 *  com.safedk.android.internal.DexBridge
 *  com.safedk.android.utils.Logger
 *  java.lang.String
 */
package mate.bluetoothprint.helpers;

import android.content.Context;
import android.content.SharedPreferences;
import android.support.multidex.MultiDex;
import androidx.multidex.MultiDexApplication;
import com.google.android.play.core.splitcompat.SplitCompat;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

public class Application
extends MultiDexApplication {
    public static boolean adBlockerFound = false;
    public static String connectedDeviceAddress = "";
    public static String connectedDeviceName = "";
    public static boolean gdprUser = false;
    public static String interstitalCondition = "84600s10";
    public static int interstitialGap = 180;
    private static SharedPreferences pref;
    public static String sharedText = "";

    public static String getInterstitalCondition() {
        return interstitalCondition;
    }

    public static int getInterstitialGap() {
        return interstitialGap;
    }

    public static boolean isAdblockerFound() {
        return adBlockerFound;
    }

    public static boolean isGDPRUser() {
        return gdprUser;
    }

    public static void safedk_Application_onCreate_42b3d57171cf85aaddce83a044bdb687(Application application) {
        super.onCreate();
    }

    public static void setAdBlockerFound(boolean bl) {
        adBlockerFound = bl;
    }

    public static void setConnectedDeviceAddress(String string) {
        connectedDeviceAddress = string;
    }

    public static void setConnectedDeviceName(String string) {
        connectedDeviceName = string;
    }

    public static void setGDPRUser(boolean bl) {
        gdprUser = bl;
    }

    public static void setInterstitialCondition(String string) {
        interstitalCondition = string;
    }

    public static void setInterstitialGap(int n) {
        interstitialGap = n;
    }

    public static void setSharedText(String string) {
        sharedText = string;
    }

    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        SplitCompat.install((Context)this);
        MultiDex.install((Context)this);
    }

    public void onCreate() {
        Logger.d((String)"SafeDK|SafeDK: App> Lmate/bluetoothprint/helpers/Application;->onCreate()V");
        DexBridge.appClassOnCreateBefore((android.app.Application)this);
        Application.safedk_Application_onCreate_42b3d57171cf85aaddce83a044bdb687(this);
    }
}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.app.Application
 *  android.content.Context
 *  android.content.pm.ApplicationInfo
 *  android.content.pm.PackageInfo
 *  android.content.pm.PackageManager
 *  android.content.pm.PackageManager$NameNotFoundException
 *  android.content.pm.Signature
 *  java.io.ByteArrayInputStream
 *  java.io.InputStream
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.ref.WeakReference
 *  java.security.cert.Certificate
 *  java.security.cert.CertificateException
 *  java.security.cert.CertificateFactory
 *  java.security.cert.X509Certificate
 *  javax.security.auth.x500.X500Principal
 */
package com.unity3d.services.core.properties;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import com.unity3d.services.core.log.DeviceLog;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import javax.security.auth.x500.X500Principal;

public class ClientProperties {
    private static final X500Principal DEBUG_CERT = new X500Principal("CN=Android Debug,O=Android,C=US");
    private static WeakReference<Activity> _activity;
    private static Application _application;
    private static Context _applicationContext;
    private static String _gameId;

    public static Activity getActivity() {
        return (Activity)_activity.get();
    }

    public static String getAppName() {
        Context context = _applicationContext;
        if (context == null) {
            return "";
        }
        return context.getPackageName();
    }

    public static String getAppVersion() {
        PackageManager packageManager;
        String string;
        block3 : {
            string = ClientProperties.getApplicationContext().getPackageName();
            packageManager = ClientProperties.getApplicationContext().getPackageManager();
            try {
                if (packageManager.getPackageInfo((String)string, (int)0).versionName != null) break block3;
                return "FakeVersionName";
            }
            catch (PackageManager.NameNotFoundException nameNotFoundException) {
                DeviceLog.exception("Error getting package info", (Exception)((Object)nameNotFoundException));
                return null;
            }
        }
        String string2 = packageManager.getPackageInfo((String)string, (int)0).versionName;
        return string2;
    }

    public static Application getApplication() {
        return _application;
    }

    public static Context getApplicationContext() {
        return _applicationContext;
    }

    public static String getGameId() {
        return _gameId;
    }

    public static boolean isAppDebuggable() {
        Context context = ClientProperties.getApplicationContext();
        int n2 = 0;
        if (context != null) {
            boolean bl;
            PackageManager packageManager = ClientProperties.getApplicationContext().getPackageManager();
            String string = ClientProperties.getApplicationContext().getPackageName();
            boolean bl2 = true;
            try {
                int n3;
                ApplicationInfo applicationInfo = packageManager.getApplicationInfo(string, 0);
                applicationInfo.flags = n3 = 2 & applicationInfo.flags;
                if (n3 == 0) {
                    bl2 = false;
                }
                bl = bl2;
                bl2 = false;
            }
            catch (PackageManager.NameNotFoundException nameNotFoundException) {
                DeviceLog.exception("Could not find name", (Exception)((Object)nameNotFoundException));
                bl = false;
            }
            if (bl2) {
                Signature[] arrsignature = packageManager.getPackageInfo((String)string, (int)64).signatures;
                int n4 = arrsignature.length;
                while (n2 < n4) {
                    block10 : {
                        try {
                            Signature signature = arrsignature[n2];
                            bl = ((X509Certificate)CertificateFactory.getInstance((String)"X.509").generateCertificate((InputStream)new ByteArrayInputStream(signature.toByteArray()))).getSubjectX500Principal().equals((Object)DEBUG_CERT);
                            if (!bl) break block10;
                            return bl;
                        }
                        catch (CertificateException certificateException) {
                            DeviceLog.exception("Certificate exception", (Exception)((Object)certificateException));
                            return bl;
                        }
                        catch (PackageManager.NameNotFoundException nameNotFoundException) {
                            DeviceLog.exception("Could not find name", (Exception)((Object)nameNotFoundException));
                            break;
                        }
                    }
                    ++n2;
                }
            }
            return bl;
        }
        return false;
    }

    public static void setActivity(Activity activity) {
        _activity = new WeakReference((Object)activity);
    }

    public static void setApplication(Application application) {
        _application = application;
    }

    public static void setApplicationContext(Context context) {
        _applicationContext = context;
    }

    public static void setGameId(String string) {
        _gameId = string;
    }
}


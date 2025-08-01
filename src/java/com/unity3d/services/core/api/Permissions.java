/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.pm.PackageInfo
 *  android.content.pm.PackageManager
 *  com.unity3d.services.ads.adunit.AdUnitError
 *  com.unity3d.services.ads.api.AdUnit
 *  com.unity3d.services.core.api.PermissionsError
 *  com.unity3d.services.core.webview.bridge.WebViewCallback
 *  java.lang.Enum
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  org.json.JSONArray
 */
package com.unity3d.services.core.api;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.unity3d.services.ads.adunit.AdUnitError;
import com.unity3d.services.ads.api.AdUnit;
import com.unity3d.services.core.api.PermissionsError;
import com.unity3d.services.core.device.DeviceError;
import com.unity3d.services.core.properties.ClientProperties;
import com.unity3d.services.core.webview.bridge.WebViewCallback;
import com.unity3d.services.core.webview.bridge.WebViewExposed;
import java.util.ArrayList;
import org.json.JSONArray;

public class Permissions {
    @WebViewExposed
    public static void checkPermission(String string, WebViewCallback webViewCallback) {
        if (ClientProperties.getApplicationContext() == null) {
            webViewCallback.error((Enum)DeviceError.APPLICATION_CONTEXT_NULL, new Object[0]);
            return;
        }
        try {
            Context context = ClientProperties.getApplicationContext();
            int n2 = context.getPackageManager().checkPermission(string, context.getPackageName());
            Object[] arrobject = new Object[]{n2};
            webViewCallback.invoke(arrobject);
            return;
        }
        catch (Exception exception) {
            PermissionsError permissionsError = PermissionsError.ERROR_CHECKING_PERMISSION;
            Object[] arrobject = new Object[]{exception.getMessage()};
            webViewCallback.error((Enum)permissionsError, arrobject);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @WebViewExposed
    public static void getPermissions(WebViewCallback webViewCallback) {
        if (ClientProperties.getApplicationContext() == null) {
            webViewCallback.error((Enum)DeviceError.APPLICATION_CONTEXT_NULL, new Object[0]);
            return;
        }
        try {
            int n2;
            String[] arrstring;
            JSONArray jSONArray = new JSONArray();
            Context context = ClientProperties.getApplicationContext();
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096);
            if (packageInfo.requestedPermissions != null) {
                arrstring = packageInfo.requestedPermissions;
                n2 = arrstring.length;
            } else {
                webViewCallback.error((Enum)PermissionsError.NO_REQUESTED_PERMISSIONS, new Object[0]);
                return;
            }
            for (int i2 = 0; i2 < n2; ++i2) {
                jSONArray.put((Object)arrstring[i2]);
            }
            webViewCallback.invoke(new Object[]{jSONArray});
            return;
        }
        catch (Exception exception) {
            PermissionsError permissionsError = PermissionsError.COULDNT_GET_PERMISSIONS;
            Object[] arrobject = new Object[]{exception.getMessage()};
            webViewCallback.error((Enum)permissionsError, arrobject);
            return;
        }
    }

    @WebViewExposed
    public static void requestPermissions(JSONArray jSONArray, Integer n2, WebViewCallback webViewCallback) {
        if (AdUnit.getAdUnitActivity() == null) {
            webViewCallback.error((Enum)AdUnitError.ADUNIT_NULL, new Object[0]);
            return;
        }
        if (jSONArray != null && jSONArray.length() >= 1) {
            ArrayList arrayList = new ArrayList();
            int n3 = 0;
            do {
                if (n3 >= jSONArray.length()) break;
                arrayList.add((Object)jSONArray.getString(n3));
                ++n3;
            } while (true);
            try {
                Object[] arrobject = new String[arrayList.size()];
                AdUnit.getAdUnitActivity().requestPermissions((String[])arrayList.toArray(arrobject), n2);
                webViewCallback.invoke(new Object[0]);
                return;
            }
            catch (Exception exception) {
                PermissionsError permissionsError = PermissionsError.ERROR_REQUESTING_PERMISSIONS;
                Object[] arrobject = new Object[]{exception.getMessage()};
                webViewCallback.error((Enum)permissionsError, arrobject);
                return;
            }
        }
        webViewCallback.error((Enum)PermissionsError.NO_REQUESTED_PERMISSIONS, new Object[0]);
    }
}


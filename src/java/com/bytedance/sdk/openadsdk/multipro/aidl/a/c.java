/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.IInterface
 *  android.os.RemoteCallbackList
 *  android.os.RemoteException
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.HashMap
 */
package com.bytedance.sdk.openadsdk.multipro.aidl.a;

import android.os.IInterface;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.ICommonPermissionListener;
import com.bytedance.sdk.openadsdk.multipro.aidl.a.a;
import java.util.HashMap;

public class c
extends a {
    private static final HashMap<String, RemoteCallbackList<ICommonPermissionListener>> a = new HashMap();
    private static volatile c b;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static c a() {
        if (b != null) return b;
        Class<c> class_ = c.class;
        synchronized (c.class) {
            if (b != null) return b;
            b = new c();
            // ** MonitorExit[var1] (shouldn't be in output)
            return b;
        }
    }

    @Override
    public void broadcastPermissionListener(String string, String string2) throws RemoteException {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("00000 CommonPermissionListenerManagerImpl broadcastDialogListener: 00000");
        stringBuilder.append(string);
        stringBuilder.append(", ");
        stringBuilder.append(string2);
        l.b("MultiProcess", stringBuilder.toString());
        RemoteCallbackList remoteCallbackList = (RemoteCallbackList)a.remove((Object)string);
        if (remoteCallbackList == null) {
            return;
        }
        int n2 = remoteCallbackList.beginBroadcast();
        for (int i2 = 0; i2 < n2; ++i2) {
            ICommonPermissionListener iCommonPermissionListener = (ICommonPermissionListener)remoteCallbackList.getBroadcastItem(i2);
            if (iCommonPermissionListener == null) continue;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("CommonPermissionListenerManagerImpl broadcastDialogListener: ");
            stringBuilder2.append(string);
            stringBuilder2.append(", ");
            stringBuilder2.append(string2);
            l.b("MultiProcess", stringBuilder2.toString());
            if (string2 == null) {
                iCommonPermissionListener.onGranted();
                continue;
            }
            iCommonPermissionListener.onDenied(string2);
        }
        remoteCallbackList.finishBroadcast();
        remoteCallbackList.kill();
    }

    @Override
    public void registerPermissionListener(String string, ICommonPermissionListener iCommonPermissionListener) throws RemoteException {
        if (iCommonPermissionListener == null) {
            return;
        }
        l.b("MultiProcess", "CommonPermissionListenerManagerImpl registerPermissionListener");
        RemoteCallbackList remoteCallbackList = new RemoteCallbackList();
        remoteCallbackList.register((IInterface)iCommonPermissionListener);
        a.put((Object)string, (Object)remoteCallbackList);
    }
}


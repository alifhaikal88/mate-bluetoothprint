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
 *  java.lang.Throwable
 *  java.util.Collections
 *  java.util.HashMap
 *  java.util.Map
 */
package com.bytedance.sdk.openadsdk.multipro.aidl.a;

import android.os.IInterface;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener;
import com.bytedance.sdk.openadsdk.multipro.aidl.a.a;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class e
extends a {
    private static final Map<String, RemoteCallbackList<IFullScreenVideoAdInteractionListener>> a = Collections.synchronizedMap((Map)new HashMap());
    private static volatile e b;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static e a() {
        if (b != null) return b;
        Class<e> class_ = e.class;
        synchronized (e.class) {
            if (b != null) return b;
            b = new e();
            // ** MonitorExit[var1] (shouldn't be in output)
            return b;
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    private void a(String var1_1, String var2_2) {
        var19_3 = this;
        // MONITORENTER : var19_3
        var9_4 = e.a;
        if (var9_4 == null || (var10_5 = "recycleRes".equals((Object)var2_2) != false ? (RemoteCallbackList)var9_4.remove((Object)var1_1) : (RemoteCallbackList)var9_4.get((Object)var1_1)) == null) ** GOTO lbl45
        var11_6 = var10_5.beginBroadcast();
        var12_7 = 0;
        do {
            block17 : {
                if (var12_7 >= var11_6) ** GOTO lbl34
                try {
                    var18_8 = (IFullScreenVideoAdInteractionListener)var10_5.getBroadcastItem(var12_7);
                    if (var18_8 == null) break block17;
                    if ("onAdShow".equals((Object)var2_2)) {
                        var18_8.onAdShow();
                    } else if ("onAdClose".equals((Object)var2_2)) {
                        var18_8.onAdClose();
                    } else if ("onAdVideoBarClick".equals((Object)var2_2)) {
                        var18_8.onAdVideoBarClick();
                    } else if ("recycleRes".equals((Object)var2_2)) {
                        var18_8.onDestroy();
                    }
                }
                catch (Throwable var13_9) {
                    try {
                        var14_10 = new StringBuilder();
                        var14_10.append("fullScreen2 method ");
                        var14_10.append(var2_2);
                        var14_10.append(" throws Exception :");
                        l.c("MultiProcess", var14_10.toString(), var13_9);
lbl34: // 1 sources:
                        var10_5.finishBroadcast();
                        if (!"recycleRes".equals((Object)var2_2)) return;
                        {
                            var10_5.kill();
                            return;
                        }
                    }
                    catch (Throwable var3_11) {
                        var4_12 = new StringBuilder();
                        var4_12.append("fullScreen1 method ");
                        var4_12.append(var2_2);
                        var4_12.append(" throws Exception :");
                        l.c("MultiProcess", var4_12.toString(), var3_11);
lbl45: // 2 sources:
                        // MONITOREXIT : var19_3
                        return;
                    }
                }
            }
            ++var12_7;
        } while (true);
    }

    @Override
    public void executeFullVideoCallback(String string, String string2) throws RemoteException {
        this.a(string, string2);
    }

    @Override
    public void registerFullVideoListener(String string, IFullScreenVideoAdInteractionListener iFullScreenVideoAdInteractionListener) throws RemoteException {
        e e2 = this;
        synchronized (e2) {
            RemoteCallbackList remoteCallbackList = new RemoteCallbackList();
            remoteCallbackList.register((IInterface)iFullScreenVideoAdInteractionListener);
            a.put((Object)string, (Object)remoteCallbackList);
            return;
        }
    }
}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.IInterface
 *  android.os.RemoteCallbackList
 *  android.os.RemoteException
 *  com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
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
import com.bytedance.sdk.openadsdk.IRewardAdInteractionListener;
import com.bytedance.sdk.openadsdk.multipro.aidl.a.a;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class g
extends a {
    private static final Map<String, RemoteCallbackList<IRewardAdInteractionListener>> a = Collections.synchronizedMap((Map)new HashMap());
    private static volatile g b;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static g a() {
        if (b != null) return b;
        Class<g> class_ = g.class;
        synchronized (g.class) {
            if (b != null) return b;
            b = new g();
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
    private void a(String var1_1, String var2_2, boolean var3_3, int var4_4, String var5_5, int var6_6, String var7_7) {
        var25_8 = this;
        // MONITORENTER : var25_8
        var14_9 = g.a;
        if (var14_9 == null || (var16_11 = (var15_10 = "recycleRes".equals((Object)var2_2) != false ? (RemoteCallbackList)var14_9.remove((Object)var1_1) : (RemoteCallbackList)var14_9.get((Object)var1_1))) == null) ** GOTO lbl48
        var17_12 = var16_11.beginBroadcast();
        var18_13 = 0;
        do {
            block19 : {
                if (var18_13 >= var17_12) ** GOTO lbl37
                try {
                    var24_16 = (IRewardAdInteractionListener)var16_11.getBroadcastItem(var18_13);
                    if (var24_16 == null) break block19;
                    if ("onAdShow".equals((Object)var2_2)) {
                        var24_16.onAdShow();
                    } else if ("onAdClose".equals((Object)var2_2)) {
                        var24_16.onAdClose();
                    } else if ("onAdVideoBarClick".equals((Object)var2_2)) {
                        var24_16.onAdVideoBarClick();
                    } else if ("onRewardVerify".equals((Object)var2_2)) {
                        var24_16.onRewardVerify(var3_3, var4_4, var5_5, var6_6, var7_7);
                    } else if ("recycleRes".equals((Object)var2_2)) {
                        var24_16.onDestroy();
                    }
                }
                catch (Throwable var19_14) {
                    try {
                        var20_15 = new StringBuilder();
                        var20_15.append("reward1 '");
                        var20_15.append(var2_2);
                        var20_15.append("'  throws Exception :");
                        l.c("MultiProcess", var20_15.toString(), var19_14);
lbl37: // 1 sources:
                        var16_11.finishBroadcast();
                        if (!"recycleRes".equals((Object)var2_2)) return;
                        {
                            var16_11.kill();
                            return;
                        }
                    }
                    catch (Throwable var8_17) {
                        var9_18 = new StringBuilder();
                        var9_18.append("reward2 '");
                        var9_18.append(var2_2);
                        var9_18.append("'  throws Exception :");
                        l.c("MultiProcess", var9_18.toString(), var8_17);
lbl48: // 2 sources:
                        // MONITOREXIT : var25_8
                        return;
                    }
                }
            }
            ++var18_13;
        } while (true);
    }

    @Override
    public void executeRewardVideoCallback(String string, String string2, boolean bl, int n2, String string3, int n3, String string4) throws RemoteException {
        this.a(string, string2, bl, n2, string3, n3, string4);
    }

    @Override
    public void registerRewardVideoListener(String string, IRewardAdInteractionListener iRewardAdInteractionListener) throws RemoteException {
        g g2 = this;
        synchronized (g2) {
            RemoteCallbackList remoteCallbackList = new RemoteCallbackList();
            remoteCallbackList.register((IInterface)iRewardAdInteractionListener);
            a.put((Object)string, (Object)remoteCallbackList);
            return;
        }
    }
}


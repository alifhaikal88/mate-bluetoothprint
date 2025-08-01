/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.IInterface
 *  android.os.RemoteCallbackList
 *  android.os.RemoteException
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.concurrent.ConcurrentHashMap
 */
package com.bytedance.sdk.openadsdk.multipro.aidl.a;

import android.os.IInterface;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.IDislikeClosedListener;
import com.bytedance.sdk.openadsdk.multipro.aidl.a.a;
import java.util.concurrent.ConcurrentHashMap;

public class d
extends a {
    public static ConcurrentHashMap<String, RemoteCallbackList<IDislikeClosedListener>> a = new ConcurrentHashMap();
    private static volatile d b;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static d a() {
        if (b != null) return b;
        Class<d> class_ = d.class;
        synchronized (d.class) {
            if (b != null) return b;
            b = new d();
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
        var9_4 = d.a;
        if (var9_4 == null || (var10_5 = (RemoteCallbackList)var9_4.get((Object)var1_1)) == null) ** GOTO lbl35
        var11_6 = var10_5.beginBroadcast();
        var12_7 = 0;
        do {
            if (var12_7 >= var11_6) ** GOTO lbl19
            try {
                var18_8 = (IDislikeClosedListener)var10_5.getBroadcastItem(var12_7);
                if (var18_8 != null && "onItemClickClosed".equals((Object)var2_2)) {
                    var18_8.onItemClickClosed();
                }
            }
            catch (Throwable var13_9) {
                try {
                    block10 : {
                        break block10;
lbl19: // 1 sources:
                        var10_5.finishBroadcast();
                        return;
                    }
                    var14_10 = new StringBuilder();
                    var14_10.append("dislike '");
                    var14_10.append(var2_2);
                    var14_10.append("'  throws Exception :");
                    l.c("MultiProcess", var14_10.toString(), var13_9);
                }
                catch (Throwable var3_11) {
                    var4_12 = new StringBuilder();
                    var4_12.append("dislike '");
                    var4_12.append(var2_2);
                    var4_12.append("'  throws Exception :");
                    l.c("MultiProcess", var4_12.toString(), var3_11);
lbl35: // 2 sources:
                    // MONITOREXIT : var19_3
                    return;
                }
            }
            ++var12_7;
        } while (true);
    }

    @Override
    public void executeDisLikeClosedCallback(String string, String string2) throws RemoteException {
        this.a(string, string2);
    }

    @Override
    public void registerDisLikeClosedListener(String string, IDislikeClosedListener iDislikeClosedListener) throws RemoteException {
        d d2 = this;
        synchronized (d2) {
            RemoteCallbackList remoteCallbackList = new RemoteCallbackList();
            remoteCallbackList.register((IInterface)iDislikeClosedListener);
            a.put((Object)string, (Object)remoteCallbackList);
            return;
        }
    }

    @Override
    public void unregisterDisLikeClosedListener(String string) throws RemoteException {
        if (!TextUtils.isEmpty((CharSequence)string)) {
            a.remove((Object)string);
        }
    }
}


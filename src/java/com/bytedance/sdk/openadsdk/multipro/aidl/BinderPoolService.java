/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Service
 *  android.content.Context
 *  android.content.Intent
 *  android.os.Binder
 *  android.os.IBinder
 *  android.os.RemoteException
 *  com.bytedance.sdk.openadsdk.IBinderPool
 *  com.bytedance.sdk.openadsdk.IBinderPool$Stub
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.multipro.aidl.a.b
 *  com.bytedance.sdk.openadsdk.multipro.aidl.a.c
 *  com.bytedance.sdk.openadsdk.multipro.aidl.a.d
 *  com.bytedance.sdk.openadsdk.multipro.aidl.a.e
 *  com.bytedance.sdk.openadsdk.multipro.aidl.a.f
 *  com.bytedance.sdk.openadsdk.multipro.aidl.a.g
 *  com.safedk.android.utils.Logger
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.bytedance.sdk.openadsdk.multipro.aidl;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.os.RemoteException;
import com.bytedance.sdk.component.utils.h;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.IBinderPool;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.multipro.aidl.a.b;
import com.bytedance.sdk.openadsdk.multipro.aidl.a.c;
import com.bytedance.sdk.openadsdk.multipro.aidl.a.d;
import com.bytedance.sdk.openadsdk.multipro.aidl.a.e;
import com.bytedance.sdk.openadsdk.multipro.aidl.a.f;
import com.bytedance.sdk.openadsdk.multipro.aidl.a.g;
import com.safedk.android.utils.Logger;

public class BinderPoolService
extends Service {
    public static volatile boolean a;
    private static boolean c;
    private final Binder b = new a();

    public IBinder onBind(Intent intent) {
        Logger.d((String)"Pangle|SafeDK: Execution> Lcom/bytedance/sdk/openadsdk/multipro/aidl/BinderPoolService;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;");
        return this.safedk_BinderPoolService_onBind_9e6f04332c1778f78f6ad908c0552850(intent);
    }

    public void onCreate() {
        super.onCreate();
        l.b("TTAD.BinderPoolService", "BinderPoolService has been created ! ");
        o.a((Context)this.getApplicationContext());
        a = true;
        if (!c) {
            h.b().post(new Runnable(){

                public void run() {
                    com.bytedance.sdk.openadsdk.core.settings.o.ai().a(BinderPoolService.this.getApplicationContext());
                }
            });
        }
        c = true;
    }

    public void onDestroy() {
        super.onDestroy();
        l.b("TTAD.BinderPoolService", "BinderPoolService is destroy ! ");
    }

    public IBinder safedk_BinderPoolService_onBind_9e6f04332c1778f78f6ad908c0552850(Intent intent) {
        l.b("TTAD.BinderPoolService", "BinderPoolService onBind ! ");
        return this.b;
    }

    public static class a
    extends IBinderPool.Stub {
        public IBinder queryBinder(int n2) throws RemoteException {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("queryBinder...........binderCode=");
            stringBuilder.append(n2);
            l.c("MultiProcess", stringBuilder.toString());
            if (n2 != 0) {
                if (n2 != 1) {
                    if (n2 != 4) {
                        if (n2 != 5) {
                            if (n2 != 6) {
                                if (n2 != 7) {
                                    return null;
                                }
                                return b.a();
                            }
                            return d.a();
                        }
                        return f.b();
                    }
                    return c.a();
                }
                return e.a();
            }
            return g.a();
        }
    }

}


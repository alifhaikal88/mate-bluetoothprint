/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.RemoteException
 *  com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener
 *  com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener$Stub
 *  com.bytedance.sdk.openadsdk.apiImpl.b.b
 *  com.bytedance.sdk.openadsdk.utils.aa
 *  java.lang.Object
 *  java.lang.Runnable
 */
package com.bytedance.sdk.openadsdk.multipro.aidl.b;

import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener;
import com.bytedance.sdk.openadsdk.apiImpl.b.b;
import com.bytedance.sdk.openadsdk.utils.aa;

public class c
extends IFullScreenVideoAdInteractionListener.Stub {
    private b a;

    public c(b b2) {
        this.a = b2;
    }

    private void a() {
        this.a = null;
    }

    public void onAdClose() throws RemoteException {
        if (this.a == null) {
            return;
        }
        aa.a((Runnable)new Runnable(){

            public void run() {
                if (c.this.a != null) {
                    c.this.a.c();
                }
                c.this.a();
            }
        });
    }

    public void onAdShow() throws RemoteException {
        if (this.a == null) {
            return;
        }
        aa.a((Runnable)new Runnable(){

            public void run() {
                if (c.this.a != null) {
                    c.this.a.a();
                }
            }
        });
    }

    public void onAdVideoBarClick() throws RemoteException {
        if (this.a == null) {
            return;
        }
        aa.a((Runnable)new Runnable(){

            public void run() {
                if (c.this.a != null) {
                    c.this.a.b();
                }
            }
        });
    }

    public void onDestroy() throws RemoteException {
    }

}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.RemoteException
 *  com.bytedance.sdk.openadsdk.utils.aa
 *  java.lang.Object
 *  java.lang.Runnable
 */
package com.bytedance.sdk.openadsdk.multipro.aidl.b;

import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener;
import com.bytedance.sdk.openadsdk.apiImpl.c.b;
import com.bytedance.sdk.openadsdk.utils.aa;

public class a
extends IAppOpenAdInteractionListener.Stub {
    private b a;

    public a(b b2) {
        this.a = b2;
    }

    private void a() {
        this.a = null;
    }

    @Override
    public void onAdClicked() throws RemoteException {
        if (this.a == null) {
            return;
        }
        aa.a((Runnable)new Runnable(){

            public void run() {
                if (a.this.a != null) {
                    a.this.a.b();
                }
            }
        });
    }

    @Override
    public void onAdShow() throws RemoteException {
        if (this.a == null) {
            return;
        }
        aa.a((Runnable)new Runnable(){

            public void run() {
                if (a.this.a != null) {
                    a.this.a.a();
                }
            }
        });
    }

    @Override
    public void onAdSkip() throws RemoteException {
        if (this.a == null) {
            return;
        }
        aa.a((Runnable)new Runnable(){

            public void run() {
                if (a.this.a != null) {
                    a.this.a.c();
                }
            }
        });
    }

    @Override
    public void onAdTimeOver() throws RemoteException {
        if (this.a == null) {
            return;
        }
        aa.a((Runnable)new Runnable(){

            public void run() {
                if (a.this.a != null) {
                    a.this.a.d();
                }
            }
        });
    }

    @Override
    public void onDestroy() throws RemoteException {
        this.a();
    }

}


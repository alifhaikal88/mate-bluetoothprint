/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.RemoteException
 *  com.bytedance.sdk.openadsdk.IRewardAdInteractionListener
 *  com.bytedance.sdk.openadsdk.IRewardAdInteractionListener$Stub
 *  com.bytedance.sdk.openadsdk.apiImpl.d.a
 *  com.bytedance.sdk.openadsdk.utils.aa
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.multipro.aidl.b;

import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.IRewardAdInteractionListener;
import com.bytedance.sdk.openadsdk.apiImpl.d.a;
import com.bytedance.sdk.openadsdk.utils.aa;

public class d
extends IRewardAdInteractionListener.Stub {
    private a a;

    public d(a a2) {
        this.a = a2;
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
                if (d.this.a != null) {
                    d.this.a.c();
                }
                d.this.a();
            }
        });
    }

    public void onAdShow() throws RemoteException {
        if (this.a == null) {
            return;
        }
        aa.a((Runnable)new Runnable(){

            public void run() {
                if (d.this.a != null) {
                    d.this.a.a();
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
                if (d.this.a != null) {
                    d.this.a.b();
                }
            }
        });
    }

    public void onDestroy() throws RemoteException {
    }

    public void onRewardVerify(final boolean bl, final int n2, final String string, final int n3, final String string2) throws RemoteException {
        if (this.a == null) {
            return;
        }
        Runnable runnable = new Runnable(){

            public void run() {
                if (d.this.a != null) {
                    d.this.a.a(bl, n2, string, n3, string2);
                }
            }
        };
        aa.a((Runnable)runnable);
    }

}


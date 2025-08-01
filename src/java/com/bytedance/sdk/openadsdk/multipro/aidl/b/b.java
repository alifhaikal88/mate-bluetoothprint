/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.RemoteException
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.multipro.aidl.b;

import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.IDislikeClosedListener;
import com.bytedance.sdk.openadsdk.core.bannerexpress.a;
import com.bytedance.sdk.openadsdk.dislike.TTDislikeListView;
import com.bytedance.sdk.openadsdk.utils.aa;

public class b
extends IDislikeClosedListener.Stub {
    private final a.a a;
    private final String b;

    public b(String string2, a.a a2) {
        this.b = string2;
        this.a = a2;
    }

    @Override
    public void onItemClickClosed() throws RemoteException {
        aa.a(new Runnable(){

            public void run() {
                if (b.this.a != null) {
                    b.this.a.a();
                    TTDislikeListView.a(6, b.this.b);
                }
            }
        });
    }

}


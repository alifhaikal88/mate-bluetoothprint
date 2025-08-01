/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.google.android.gms.appset.AppSet
 *  com.google.android.gms.appset.AppSetIdInfo
 *  com.google.android.gms.tasks.OnSuccessListener
 *  com.google.android.gms.tasks.Task
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Thread
 *  java.lang.Throwable
 */
package com.applovin.impl.sdk.utils;

import android.content.Context;
import com.applovin.impl.sdk.p;
import com.applovin.impl.sdk.r;
import com.applovin.impl.sdk.utils.d;
import com.applovin.impl.sdk.utils.w;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;

public class j {
    public static void a(Context context) {
        new Thread(new Runnable(){

            public void run() {
                d.a a2 = d.a(Context.this);
                r.a(a2);
                p.a(a2);
                if (!w.b("com.google.android.gms.appset.AppSet")) {
                    return;
                }
                try {
                    AppSet.getClient((Context)Context.this).getAppSetIdInfo().addOnSuccessListener((OnSuccessListener)new OnSuccessListener<AppSetIdInfo>(){

                        public void a(AppSetIdInfo appSetIdInfo) {
                            r.a(new r.b(appSetIdInfo.getId(), appSetIdInfo.getScope()));
                            p.a(new p.a(appSetIdInfo.getId(), appSetIdInfo.getScope()));
                        }

                        public /* synthetic */ void onSuccess(Object object) {
                            this.a((AppSetIdInfo)object);
                        }
                    });
                }
                catch (Throwable throwable) {}
            }

        }).start();
    }

}


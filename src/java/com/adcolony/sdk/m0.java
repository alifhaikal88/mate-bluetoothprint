/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.net.ConnectivityManager
 *  android.net.NetworkInfo
 *  com.adcolony.sdk.c0
 *  com.adcolony.sdk.f1
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.SecurityException
 *  java.lang.String
 *  java.util.concurrent.Executors
 *  java.util.concurrent.RejectedExecutionException
 *  java.util.concurrent.ScheduledExecutorService
 *  java.util.concurrent.ScheduledFuture
 *  java.util.concurrent.TimeUnit
 */
package com.adcolony.sdk;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.adcolony.sdk.c0;
import com.adcolony.sdk.e0;
import com.adcolony.sdk.f1;
import com.adcolony.sdk.h0;
import com.adcolony.sdk.j0;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

class m0 {
    private ScheduledExecutorService a;
    private ScheduledFuture<?> b;
    private String c;

    m0() {
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private String a() {
        ConnectivityManager connectivityManager;
        int n2;
        block7 : {
            Context context = com.adcolony.sdk.a.a();
            if (context == null) {
                return "none";
            }
            connectivityManager = (ConnectivityManager)context.getApplicationContext().getSystemService("connectivity");
            if (connectivityManager != null) break block7;
            return "none";
        }
        try {
            NetworkInfo networkInfo = connectivityManager.getActiveNetworkInfo();
            if (networkInfo == null) return "none";
            n2 = networkInfo.getType();
            if (n2 == 1) {
                return "wifi";
            }
        }
        catch (Exception exception) {
            new e0.a().a("Exception occurred when retrieving activeNetworkInfo in ").a("ADCNetwork.getConnectivityStatus(): ").a(exception.toString()).a(e0.i);
            return "none";
        }
        catch (SecurityException securityException) {
            new e0.a().a("SecurityException - please ensure you added the ").a("ACCESS_NETWORK_STATE permission: ").a(securityException.toString()).a(e0.h);
            return "none";
        }
        if (n2 == 0) return "cell";
        if (n2 < 2) return "none";
        return "cell";
    }

    private void c() {
        if (this.a == null) {
            this.a = Executors.newSingleThreadScheduledExecutor();
        }
        if (this.b == null) {
            try {
                this.b = this.a.scheduleAtFixedRate(new Runnable(){

                    public void run() {
                        m0.this.d();
                    }
                }, 0L, 1000L, TimeUnit.MILLISECONDS);
            }
            catch (RejectedExecutionException rejectedExecutionException) {
                new e0.a().a("Error when scheduling network checks: ").a(rejectedExecutionException.toString()).a(e0.i);
            }
            this.d();
        }
    }

    private void d() {
        String string = this.e();
        if (!string.equals((Object)this.c)) {
            this.c = string;
            f1 f12 = c0.b();
            c0.a((f1)f12, (String)"network_type", (String)string);
            new h0("Network.on_status_change", 1, f12).c();
        }
    }

    private void f() {
        ScheduledFuture<?> scheduledFuture = this.b;
        if (scheduledFuture != null) {
            if (!scheduledFuture.isCancelled()) {
                this.b.cancel(false);
            }
            this.b = null;
        }
    }

    void b() {
        this.c = this.e();
        com.adcolony.sdk.a.a("Network.start_notifications", new j0(){

            @Override
            public void a(h0 h02) {
                m0.this.c();
            }
        });
        com.adcolony.sdk.a.a("Network.stop_notifications", new j0(){

            @Override
            public void a(h0 h02) {
                m0.this.f();
            }
        });
    }

    String e() {
        return this.a();
    }

}


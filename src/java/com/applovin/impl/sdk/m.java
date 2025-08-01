/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.app.AlertDialog
 *  android.app.AlertDialog$Builder
 *  android.content.Context
 *  android.content.DialogInterface
 *  android.content.DialogInterface$OnClickListener
 *  android.content.Intent
 *  android.content.IntentFilter
 *  com.applovin.sdk.AppLovinSdkUtils
 *  java.lang.CharSequence
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Map
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.applovin.impl.sdk;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.n;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.i;
import com.applovin.impl.sdk.utils.t;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

class m
implements AppLovinBroadcastManager.Receiver {
    private static AlertDialog b;
    private static final AtomicBoolean c;
    private final n a;
    private t d;

    static {
        c = new AtomicBoolean();
    }

    m(n n2, o o2) {
        this.a = n2;
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.application_paused"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.application_resumed"));
    }

    public void a(long l2, final o o2, final a a2) {
        if (l2 <= 0L) {
            return;
        }
        AlertDialog alertDialog = b;
        if (alertDialog != null && alertDialog.isShowing()) {
            return;
        }
        if (c.getAndSet(true)) {
            if (l2 < this.d.a()) {
                o2.F();
                if (y.a()) {
                    y y2 = o2.F();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Scheduling consent alert earlier (");
                    stringBuilder.append(l2);
                    stringBuilder.append("ms) than remaining scheduled time (");
                    stringBuilder.append(this.d.a());
                    stringBuilder.append("ms)");
                    y2.b("ConsentAlertManager", stringBuilder.toString());
                }
                this.d.d();
            } else {
                o2.F();
                if (y.a()) {
                    y y3 = o2.F();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Skip scheduling consent alert - one scheduled already with remaining time of ");
                    stringBuilder.append(this.d.a());
                    stringBuilder.append(" milliseconds");
                    y3.d("ConsentAlertManager", stringBuilder.toString());
                }
                return;
            }
        }
        o2.F();
        if (y.a()) {
            y y4 = o2.F();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Scheduling consent alert for ");
            stringBuilder.append(l2);
            stringBuilder.append(" milliseconds");
            y4.b("ConsentAlertManager", stringBuilder.toString());
        }
        this.d = t.a(l2, o2, new Runnable(){

            public void run() {
                if (m.this.a.d()) {
                    o2.F();
                    if (y.a()) {
                        o2.F().e("ConsentAlertManager", "Consent dialog already showing, skip showing of consent alert");
                    }
                    return;
                }
                Activity activity = o2.E().a();
                if (activity != null && i.a(o.au())) {
                    AppLovinSdkUtils.runOnUiThread((Runnable)new Runnable(){

                        public void run() {
                            b = new AlertDialog.Builder((Context)o2.E().a()).setTitle((CharSequence)o2.a(b.aV)).setMessage((CharSequence)o2.a(b.aW)).setCancelable(false).setPositiveButton((CharSequence)o2.a(b.aX), new DialogInterface.OnClickListener(){

                                public void onClick(DialogInterface dialogInterface, int n2) {
                                    a2.a();
                                    dialogInterface.dismiss();
                                    c.set(false);
                                }
                            }).setNegativeButton((CharSequence)o2.a(b.aY), new DialogInterface.OnClickListener(){

                                public void onClick(DialogInterface dialogInterface, int n2) {
                                    a2.b();
                                    dialogInterface.dismiss();
                                    c.set(false);
                                    long l2 = o2.a(b.aT);
                                    m.this.a(l2, o2, a2);
                                }
                            }).create();
                            b.show();
                        }

                    });
                    return;
                }
                if (activity == null) {
                    o2.F();
                    if (y.a()) {
                        o2.F().e("ConsentAlertManager", "No parent Activity found - rescheduling consent alert...");
                    }
                } else {
                    o2.F();
                    if (y.a()) {
                        o2.F().e("ConsentAlertManager", "No internet available - rescheduling consent alert...");
                    }
                }
                c.set(false);
                long l2 = o2.a(b.aU);
                m.this.a(l2, o2, a2);
            }

        });
    }

    @Override
    public void onReceive(Intent intent, Map<String, Object> map) {
        if (this.d == null) {
            return;
        }
        String string2 = intent.getAction();
        if ("com.applovin.application_paused".equals((Object)string2)) {
            this.d.b();
            return;
        }
        if ("com.applovin.application_resumed".equals((Object)string2)) {
            this.d.c();
        }
    }

    public static interface a {
        public void a();

        public void b();
    }

}


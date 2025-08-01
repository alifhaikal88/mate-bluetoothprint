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
 *  com.applovin.impl.sdk.ad.e
 *  com.applovin.sdk.AppLovinSdkUtils
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 */
package com.applovin.impl.sdk.b;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import com.applovin.impl.sdk.ad.e;
import com.applovin.impl.sdk.n;
import com.applovin.sdk.AppLovinSdkUtils;

public class b {
    private final n a;
    private final Activity b;
    private AlertDialog c;
    private a d;

    public b(Activity activity, n n2) {
        this.a = n2;
        this.b = activity;
    }

    public void a() {
        this.b.runOnUiThread(new Runnable(){

            public void run() {
                if (b.this.c != null) {
                    b.this.c.dismiss();
                }
            }
        });
    }

    public void a(final e e2, final Runnable runnable) {
        this.b.runOnUiThread(new Runnable(){

            public void run() {
                AlertDialog.Builder builder = new AlertDialog.Builder((Context)b.this.b);
                builder.setTitle((CharSequence)e2.al());
                String string = e2.am();
                if (AppLovinSdkUtils.isValidString((String)string)) {
                    builder.setMessage((CharSequence)string);
                }
                builder.setPositiveButton((CharSequence)e2.an(), new DialogInterface.OnClickListener(){

                    public void onClick(DialogInterface dialogInterface, int n2) {
                        if (runnable != null) {
                            runnable.run();
                        }
                    }
                });
                builder.setCancelable(false);
                b.this.c = builder.show();
            }

        });
    }

    public void a(a a2) {
        this.d = a2;
    }

    public void b() {
        this.b.runOnUiThread(new Runnable(){

            public void run() {
                b b2 = b.this;
                b2.c = new AlertDialog.Builder((Context)b2.b).setTitle((CharSequence)b.this.a.a(com.applovin.impl.sdk.c.b.bu)).setMessage((CharSequence)b.this.a.a(com.applovin.impl.sdk.c.b.bv)).setCancelable(false).setPositiveButton((CharSequence)b.this.a.a(com.applovin.impl.sdk.c.b.bx), new DialogInterface.OnClickListener(){

                    public void onClick(DialogInterface dialogInterface, int n2) {
                        b.this.d.a();
                    }
                }).setNegativeButton((CharSequence)b.this.a.a(com.applovin.impl.sdk.c.b.bw), new DialogInterface.OnClickListener(){

                    public void onClick(DialogInterface dialogInterface, int n2) {
                        b.this.d.b();
                    }
                }).show();
            }

        });
    }

    public boolean c() {
        AlertDialog alertDialog = this.c;
        if (alertDialog != null) {
            return alertDialog.isShowing();
        }
        return false;
    }

    public static interface a {
        public void a();

        public void b();
    }

}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.app.AlertDialog
 *  android.app.AlertDialog$Builder
 *  android.content.Context
 *  android.content.DialogInterface
 *  android.content.DialogInterface$OnCancelListener
 *  android.content.DialogInterface$OnClickListener
 *  android.os.Build
 *  android.os.Build$VERSION
 *  com.adcolony.sdk.c0
 *  com.adcolony.sdk.e0
 *  com.adcolony.sdk.e0$a
 *  com.adcolony.sdk.f1
 *  com.adcolony.sdk.h0
 *  com.adcolony.sdk.j0
 *  com.adcolony.sdk.z0
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 */
package com.adcolony.sdk;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import com.adcolony.sdk.c0;
import com.adcolony.sdk.e0;
import com.adcolony.sdk.f1;
import com.adcolony.sdk.h0;
import com.adcolony.sdk.j0;
import com.adcolony.sdk.z0;

class r {
    private h0 a;
    private AlertDialog b;
    private boolean c;

    r() {
        com.adcolony.sdk.a.a("Alert.show", new j0(){

            public void a(h0 h02) {
                if (com.adcolony.sdk.a.c() && com.adcolony.sdk.a.a() instanceof Activity) {
                    if (c0.b((f1)h02.a(), (String)"on_resume")) {
                        r.this.a = h02;
                        return;
                    }
                    r.this.a(h02);
                    return;
                }
                new e0.a().a("Missing Activity reference, can't build AlertDialog.").a(e0.i);
            }
        });
    }

    private void a(final h0 h02) {
        Context context = com.adcolony.sdk.a.a();
        if (context == null) {
            return;
        }
        final AlertDialog.Builder builder = Build.VERSION.SDK_INT >= 21 ? new AlertDialog.Builder(context, 16974374) : new AlertDialog.Builder(context, 16974126);
        f1 f12 = h02.a();
        String string2 = c0.h((f1)f12, (String)"message");
        String string3 = c0.h((f1)f12, (String)"title");
        String string4 = c0.h((f1)f12, (String)"positive");
        String string5 = c0.h((f1)f12, (String)"negative");
        builder.setMessage((CharSequence)string2);
        builder.setTitle((CharSequence)string3);
        builder.setPositiveButton((CharSequence)string4, new DialogInterface.OnClickListener(){

            public void onClick(DialogInterface dialogInterface, int n2) {
                r.this.b = null;
                dialogInterface.dismiss();
                f1 f12 = c0.b();
                c0.b((f1)f12, (String)"positive", (boolean)true);
                r.this.c = false;
                h02.a(f12).c();
            }
        });
        if (!string5.equals((Object)"")) {
            builder.setNegativeButton((CharSequence)string5, new DialogInterface.OnClickListener(){

                public void onClick(DialogInterface dialogInterface, int n2) {
                    r.this.b = null;
                    dialogInterface.dismiss();
                    f1 f12 = c0.b();
                    c0.b((f1)f12, (String)"positive", (boolean)false);
                    r.this.c = false;
                    h02.a(f12).c();
                }
            });
        }
        builder.setOnCancelListener(new DialogInterface.OnCancelListener(){

            public void onCancel(DialogInterface dialogInterface) {
                r.this.b = null;
                r.this.c = false;
                f1 f12 = c0.b();
                c0.b((f1)f12, (String)"positive", (boolean)false);
                h02.a(f12).c();
            }
        });
        z0.b((Runnable)new Runnable(){

            public void run() {
                r.this.c = true;
                r.this.b = builder.show();
            }
        });
    }

    AlertDialog a() {
        return this.b;
    }

    void a(AlertDialog alertDialog) {
        this.b = alertDialog;
    }

    boolean b() {
        return this.c;
    }

    void c() {
        h0 h02 = this.a;
        if (h02 != null) {
            this.a(h02);
            this.a = null;
        }
    }

}


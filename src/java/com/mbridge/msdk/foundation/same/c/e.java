/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.mbridge.msdk.MBridgeConstans
 *  com.mbridge.msdk.foundation.same.e.a
 *  com.mbridge.msdk.foundation.same.f.b
 *  com.mbridge.msdk.foundation.same.net.a.a
 *  com.mbridge.msdk.foundation.same.net.e
 *  com.mbridge.msdk.foundation.same.net.f
 *  com.mbridge.msdk.foundation.same.net.g.b
 *  com.mbridge.msdk.foundation.same.net.k
 *  java.io.File
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.OutOfMemoryError
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Void
 */
package com.mbridge.msdk.foundation.same.c;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.same.c.h;
import com.mbridge.msdk.foundation.same.f.b;
import com.mbridge.msdk.foundation.same.net.f;
import com.mbridge.msdk.foundation.same.net.k;
import java.io.File;

public final class e
extends com.mbridge.msdk.foundation.same.e.a {
    private String a;
    private String e;
    private String f;
    private boolean g = false;
    private a h;
    private boolean i = false;

    public e(String string2, String string3, String string4) {
        this.a = string2;
        this.e = string3;
        this.f = string4;
    }

    public e(String string2, String string3, String string4, h h2) {
        this.a = string2;
        this.e = string3;
        this.f = string4;
        this.i = true;
    }

    private void a(String string2, String string3) {
        a a2 = this.h;
        if (a2 != null) {
            a2.b(string2, string3);
        }
    }

    private void e() {
        try {
            File file = new File(this.f);
            if (!file.exists()) {
                file.mkdirs();
            }
            if (file.exists()) {
                file.delete();
            }
            com.mbridge.msdk.foundation.same.net.g.b.downloadFile((File)file, (String)this.e, (com.mbridge.msdk.foundation.same.net.e)new f<Void>(){

                public final void onError(final com.mbridge.msdk.foundation.same.net.a.a a2) {
                    Runnable runnable = new Runnable(){

                        public final void run() {
                            e e2 = e.this;
                            String string2 = e.this.e;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("load image from http faild because http return code: ");
                            stringBuilder.append(a2.a);
                            stringBuilder.append(".image url is ");
                            stringBuilder.append(e.this.e);
                            e2.a(string2, stringBuilder.toString());
                        }
                    };
                    if (e.this.i) {
                        b.f().execute(runnable);
                        return;
                    }
                    runnable.run();
                }

                public final void onFinish() {
                }

                public final void onProgressChange(long l2, long l3) {
                }

                public final void onSuccess(k k2) {
                    Runnable runnable = new Runnable(){

                        public final void run() {
                            e.this.f;
                            e.this.c();
                        }
                    };
                    if (e.this.i) {
                        b.f().execute(runnable);
                        return;
                    }
                    runnable.run();
                }

            });
            return;
        }
        catch (OutOfMemoryError outOfMemoryError) {
            this.a(this.e, outOfMemoryError.getMessage());
            return;
        }
        catch (Exception exception) {
            this.a(this.e, exception.getMessage());
            if (MBridgeConstans.DEBUG) {
                exception.printStackTrace();
            }
            return;
        }
    }

    public final void a() {
        if (!this.g) {
            if (TextUtils.isEmpty((CharSequence)this.f)) {
                this.a(this.e, "save path is null.");
                return;
            }
            File file = new File(this.f);
            if (file.exists() && file.length() > 0L) {
                this.c();
                return;
            }
            this.e();
            return;
        }
        this.e();
    }

    public final void a(a a2) {
        this.h = a2;
    }

    public final void a(boolean bl) {
        this.g = bl;
    }

    public final void b() {
    }

    protected final void c() {
        if (new File(this.f).exists()) {
            String string2 = this.e;
            String string3 = this.f;
            a a2 = this.h;
            if (a2 != null) {
                a2.a(string2, string3);
                return;
            }
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("load image faild.because file[");
            stringBuilder.append(this.f);
            stringBuilder.append("] is not exist!");
            String string4 = stringBuilder.toString();
            this.a(this.e, string4);
        }
    }

    public static interface a {
        public void a(String var1, String var2);

        public void b(String var1, String var2);
    }

}


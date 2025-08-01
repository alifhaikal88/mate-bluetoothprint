/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.StatFs
 *  com.adcolony.sdk.k
 *  java.io.File
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.adcolony.sdk;

import android.content.Context;
import android.os.Build;
import android.os.StatFs;
import com.adcolony.sdk.a;
import com.adcolony.sdk.c0;
import com.adcolony.sdk.e0;
import com.adcolony.sdk.f1;
import com.adcolony.sdk.k;
import java.io.File;

class v0 {
    private String a;
    private String b;
    private String c;
    private String d;
    private File e;
    private File f;
    private File g;

    v0() {
    }

    private long a(StatFs statFs) {
        if (Build.VERSION.SDK_INT >= 18) {
            return this.b(statFs);
        }
        return statFs.getAvailableBlocks();
    }

    private long b(StatFs statFs) {
        return statFs.getAvailableBlocksLong();
    }

    private long c(StatFs statFs) {
        if (Build.VERSION.SDK_INT >= 18) {
            return this.d(statFs);
        }
        return statFs.getBlockSize();
    }

    private long d(StatFs statFs) {
        return statFs.getBlockSizeLong();
    }

    double a(String string) {
        long l2;
        long l3;
        try {
            StatFs statFs = new StatFs(string);
            l2 = this.a(statFs);
            l3 = this.c(statFs);
        }
        catch (RuntimeException runtimeException) {
            return 0.0;
        }
        return l2 * l3;
    }

    String a() {
        return this.a;
    }

    void a(f1 f12) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.a());
        stringBuilder.append("AppVersion");
        c0.j(f12, stringBuilder.toString());
    }

    String b() {
        return this.c;
    }

    String c() {
        return this.b;
    }

    String d() {
        return this.d;
    }

    boolean e() {
        File file;
        File file2;
        File file3;
        k k2 = a.b();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.f());
        stringBuilder.append("/adc3/");
        this.a = stringBuilder.toString();
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(this.a);
        stringBuilder2.append("media/");
        this.b = stringBuilder2.toString();
        this.e = file2 = new File(this.b);
        if (!file2.isDirectory()) {
            this.e.delete();
            this.e.mkdirs();
        }
        if (!this.e.isDirectory()) {
            k2.b(true);
            return false;
        }
        if (this.a(this.b) < 2.097152E7) {
            new e0.a().a("Not enough memory available at media path, disabling AdColony.").a(e0.f);
            k2.b(true);
            return false;
        }
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(this.f());
        stringBuilder3.append("/adc3/data/");
        this.c = stringBuilder3.toString();
        this.f = file3 = new File(this.c);
        if (!file3.isDirectory()) {
            this.f.delete();
        }
        this.f.mkdirs();
        StringBuilder stringBuilder4 = new StringBuilder();
        stringBuilder4.append(this.a);
        stringBuilder4.append("tmp/");
        this.d = stringBuilder4.toString();
        this.g = file = new File(this.d);
        if (!file.isDirectory()) {
            this.g.delete();
            this.g.mkdirs();
        }
        return true;
    }

    String f() {
        Context context = a.a();
        if (context == null) {
            return "";
        }
        return context.getFilesDir().getAbsolutePath();
    }

    f1 g() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.a());
        stringBuilder.append("AppVersion");
        if (new File(stringBuilder.toString()).exists()) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(this.a());
            stringBuilder2.append("AppVersion");
            return c0.c(stringBuilder2.toString());
        }
        return c0.b();
    }

    boolean h() {
        File file = this.e;
        if (file != null && this.f != null && this.g != null) {
            if (!file.isDirectory()) {
                this.e.delete();
            }
            if (!this.f.isDirectory()) {
                this.f.delete();
            }
            if (!this.g.isDirectory()) {
                this.g.delete();
            }
            this.e.mkdirs();
            this.f.mkdirs();
            this.g.mkdirs();
            return true;
        }
        return false;
    }
}


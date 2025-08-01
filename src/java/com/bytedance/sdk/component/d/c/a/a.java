/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Environment
 *  android.os.StatFs
 *  com.bytedance.sdk.component.d.b
 *  java.io.File
 *  java.lang.Cloneable
 *  java.lang.Long
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runtime
 *  java.lang.String
 */
package com.bytedance.sdk.component.d.c.a;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import com.bytedance.sdk.component.d.b;
import java.io.File;

public class a
implements b,
Cloneable {
    private static volatile b f;
    private long a;
    private int b;
    private boolean c;
    private boolean d;
    private File e;

    public a(int n2, long l2, File file) {
        boolean bl = n2 != 0;
        boolean bl2 = l2 != 0L;
        this(n2, l2, bl, bl2, file);
    }

    public a(int n2, long l2, boolean bl, boolean bl2, File file) {
        this.a = l2;
        this.b = n2;
        this.c = bl;
        this.d = bl2;
        this.e = file;
    }

    public static b a(File file) {
        long l2;
        int n2;
        file.mkdirs();
        if (f == null) {
            n2 = Math.min((int)(Long.valueOf((long)Runtime.getRuntime().maxMemory()).intValue() / 16), (int)31457280);
            l2 = Math.min((long)(a.g() / 16L), (long)41943040L);
        } else {
            n2 = Math.min((int)(f.b() / 2), (int)31457280);
            l2 = Math.min((long)(f.a() / 2L), (long)41943040L);
        }
        long l3 = Math.max((long)l2, (long)20971520L);
        return new a(Math.max((int)n2, (int)26214400), l3, file);
    }

    public static void a(Context context, b b2) {
        if (b2 != null) {
            f = b2;
            return;
        }
        f = a.a(new File(context.getCacheDir(), "image"));
    }

    public static b f() {
        return f;
    }

    private static long g() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return (long)statFs.getBlockSize() * (long)statFs.getAvailableBlocks();
    }

    public long a() {
        return this.a;
    }

    public int b() {
        return this.b;
    }

    public boolean c() {
        return this.c;
    }

    public boolean d() {
        return this.d;
    }

    public File e() {
        return this.e;
    }
}


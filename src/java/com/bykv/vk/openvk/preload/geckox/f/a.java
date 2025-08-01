/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bykv.vk.openvk.preload.geckox.f.a.a
 *  com.bykv.vk.openvk.preload.geckox.f.a.b
 *  com.bykv.vk.openvk.preload.geckox.f.a.c
 *  com.bykv.vk.openvk.preload.geckox.utils.j
 *  java.io.File
 *  java.io.FileNotFoundException
 *  java.lang.Exception
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.bykv.vk.openvk.preload.geckox.f;

import com.bykv.vk.openvk.preload.geckox.f.a.b;
import com.bykv.vk.openvk.preload.geckox.f.a.c;
import com.bykv.vk.openvk.preload.geckox.utils.j;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;

public final class a {
    public String a;
    public String b;
    public volatile File c;
    volatile Long d;
    public AtomicBoolean e = new AtomicBoolean(false);
    private volatile com.bykv.vk.openvk.preload.geckox.f.a.a f;

    a(String string, String string2) {
        this.a = string;
        this.b = string2;
    }

    public static String a(String string, String string2) {
        return string2.substring(1 + string.length());
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private File c(String string) throws Exception {
        a a2 = this;
        synchronized (a2) {
            long l2;
            if (this.c != null) {
                return this.c;
            }
            if (this.d != null && (l2 = this.d.longValue()) == -1L) {
                return null;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.a);
            stringBuilder.append(File.separator);
            stringBuilder.append(string);
            stringBuilder.append(File.separator);
            stringBuilder.append("select.lock");
            com.bykv.vk.openvk.preload.geckox.g.b b2 = com.bykv.vk.openvk.preload.geckox.g.b.a(stringBuilder.toString());
            try {
                if (this.d == null) {
                    this.d = j.a((File)new File(this.a, string));
                }
                if (this.d == null) {
                    this.d = -1L;
                    return null;
                }
                String string2 = this.a;
                stringBuilder = new StringBuilder();
                stringBuilder.append(File.separator);
                stringBuilder.append(string);
                stringBuilder.append(File.separator);
                stringBuilder.append((Object)this.d);
                stringBuilder.append(File.separator);
                stringBuilder.append("using.lock");
                File file = new File(string2, stringBuilder.toString());
                this.c = file.getParentFile();
                com.bykv.vk.openvk.preload.geckox.g.c.a(file.getAbsolutePath());
                File file2 = this.c;
                return file2;
            }
            finally {
                b2.a();
            }
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final com.bykv.vk.openvk.preload.geckox.f.a.a a(String string) throws Exception {
        a a2 = this;
        synchronized (a2) {
            File file;
            block8 : {
                block7 : {
                    if (this.f == null) break block7;
                    return this.f;
                }
                file = this.c(string);
                if (file == null) throw new FileNotFoundException("channel no exist\uff0cchannel:".concat(String.valueOf((Object)string)));
                File file2 = new File(file, "res.macv");
                File file3 = new File(file, "res");
                if (file3.exists() && file3.isDirectory()) {
                    this.f = new c(file);
                    return this.f;
                }
                if (!file2.exists() || !file2.isFile()) break block8;
                this.f = new b(file);
                return this.f;
            }
            StringBuilder stringBuilder = new StringBuilder("can not find res, dir:");
            stringBuilder.append(file.getAbsolutePath());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final int b(String string) {
        int n2;
        try {
            File file = new File(this.c(string), "res");
            if (!file.exists() || !file.isDirectory() || (n2 = file.listFiles().length) <= 0) return 0;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return n2 - 1;
        return 0;
    }
}


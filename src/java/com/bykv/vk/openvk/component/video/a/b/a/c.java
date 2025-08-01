/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Handler
 *  android.os.Looper
 *  android.text.TextUtils
 *  com.bytedance.sdk.component.g.f
 *  com.bytedance.sdk.component.g.h
 *  java.io.File
 *  java.io.IOException
 *  java.lang.CharSequence
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Collections
 *  java.util.Comparator
 *  java.util.HashMap
 *  java.util.HashSet
 *  java.util.Iterator
 *  java.util.LinkedHashMap
 *  java.util.List
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  java.util.concurrent.ConcurrentHashMap
 *  java.util.concurrent.locks.ReentrantReadWriteLock
 *  java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock
 *  java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock
 */
package com.bykv.vk.openvk.component.video.a.b.a;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.bykv.vk.openvk.component.video.a.b.d;
import com.bykv.vk.openvk.component.video.a.b.e;
import com.bytedance.sdk.component.g.f;
import com.bytedance.sdk.component.g.h;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class c
extends com.bykv.vk.openvk.component.video.a.b.a.a {
    public final File a;
    private final LinkedHashMap<String, File> b = new LinkedHashMap(0, 0.75f, true);
    private final ReentrantReadWriteLock c;
    private final ReentrantReadWriteLock.ReadLock d;
    private final ReentrantReadWriteLock.WriteLock e;
    private final Set<a> f;
    private volatile long g;
    private volatile float h;
    private final b i;
    private final Runnable j;
    private final Handler k;

    public c(File file) throws IOException {
        String string;
        ReentrantReadWriteLock reentrantReadWriteLock;
        this.c = reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.d = reentrantReadWriteLock.readLock();
        this.e = reentrantReadWriteLock.writeLock();
        this.f = Collections.newSetFromMap((Map)new ConcurrentHashMap());
        this.g = 104857600L;
        this.h = 0.5f;
        this.i = new b();
        this.j = new Runnable(){

            public void run() {
                f.b((h)new h("cleanupCmd", 1){

                    public void run() {
                        c.this.b(c.this.g);
                    }
                });
            }

        };
        this.k = new Handler(Looper.getMainLooper());
        if (file != null && file.exists() && file.isDirectory() && file.canRead() && file.canWrite()) {
            this.a = file;
            f.b((h)new h("DiskLruCache", 5){

                public void run() {
                    c.this.b();
                }
            });
            return;
        }
        if (file == null) {
            string = " dir null";
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("exists: ");
            stringBuilder.append(file.exists());
            stringBuilder.append(", isDirectory: ");
            stringBuilder.append(file.isDirectory());
            stringBuilder.append(", canRead: ");
            stringBuilder.append(file.canRead());
            stringBuilder.append(", canWrite: ");
            stringBuilder.append(file.canWrite());
            string = stringBuilder.toString();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("dir error!  ");
        stringBuilder.append(string);
        throw new IOException(stringBuilder.toString());
    }

    private String a(File file) {
        return file.getName();
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private void b() {
        this.e.lock();
        try {
            var2_1 = this.a.listFiles();
            if (var2_1 != null && var2_1.length > 0) {
                var3_2 = new HashMap(var2_1.length);
                var4_3 = new ArrayList(var2_1.length);
                var5_4 = var2_1.length;
                var6_5 = 0;
            }
            ** GOTO lbl25
        }
        catch (Throwable var1_9) {
            this.e.unlock();
            throw var1_9;
        }
        do {
            if (var6_5 < var5_4) {
                var7_6 = var2_1[var6_5];
                if (var7_6.isFile()) {
                    var4_3.add((Object)var7_6);
                    var3_2.put((Object)var7_6, (Object)var7_6.lastModified());
                }
            } else {
                Collections.sort((List)var4_3, (Comparator)new Comparator<File>(){

                    public int a(File file, File file2) {
                        long l2 = (Long)var3_2.get((Object)file) - (Long)var3_2.get((Object)file2);
                        if (l2 < 0L) {
                            return -1;
                        }
                        return l2 > 0L;
                    }

                    public /* synthetic */ int compare(Object object, Object object2) {
                        return this.a((File)object, (File)object2);
                    }
                });
                for (File var11_8 : var4_3) {
                    this.b.put((Object)this.a(var11_8), (Object)var11_8);
                }
lbl25: // 2 sources:
                this.e.unlock();
                this.c();
                return;
            }
            ++var6_5;
        } while (true);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private void b(long l2) {
        block23 : {
            block21 : {
                block20 : {
                    block19 : {
                        block18 : {
                            hashSet = new HashSet();
                            this.e.lock();
                            l3 = 0L;
                            hashSet3 = null;
                            iterator = this.b.entrySet().iterator();
                            while (iterator.hasNext()) {
                                l4 = ((File)((Map.Entry)iterator.next()).getValue()).length();
                                l3 += l4;
                            }
                            if (l3 > l2) break block18;
                            this.e.unlock();
                            return;
                        }
                        f2 = l2;
                        l5 = (long)(f2 * this.h);
                        hashSet2 = new HashSet();
                        try {
                            block22 : {
                                iterator = this.b.entrySet().iterator();
                                break block22;
                                catch (Throwable throwable) {
                                    // empty catch block
                                }
                                break block19;
                            }
lbl26: // 2 sources:
                            while (iterator.hasNext()) {
                                entry = (Map.Entry)iterator.next();
                                file = (File)entry.getValue();
                                if (file != null && file.exists()) {
                                    if (!this.i.c(this.a(file))) {
                                        l6 = file.length();
                                        stringBuilder = new StringBuilder();
                                        stringBuilder.append(file.getAbsolutePath());
                                        stringBuilder.append("-tmp");
                                        file2 = new File(stringBuilder.toString());
                                        if (file.renameTo(file2)) {
                                            hashSet.add((Object)file2);
                                            l3 -= l6;
                                            hashSet2.add(entry.getKey());
                                        }
                                    }
                                } else {
                                    hashSet2.add(entry.getKey());
                                }
                                break block20;
                            }
                            break block21;
                        }
                        catch (Throwable throwable) {
                            hashSet3 = hashSet2;
                        }
                    }
                    var7_20.printStackTrace();
                    hashSet2 = hashSet3;
                    break block23;
                    finally {
                        this.e.unlock();
                    }
                }
                if (l3 > l5) ** GOTO lbl26
            }
            for (String string : hashSet2) {
                this.b.remove((Object)string);
            }
            this.e.unlock();
        }
        iterator = this.f.iterator();
        do {
            if (!iterator.hasNext()) {
                f.b((h)new h("trimSize", 1){

                    /*
                     * Exception decompiling
                     */
                    public void run() {
                        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl5 : ALOAD_1 : trying to set 1 previously set to 0
                        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
                        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
                        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
                        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
                        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
                        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
                        // org.benf.cfr.reader.entities.g.p(Method.java:396)
                        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
                        // org.benf.cfr.reader.entities.d.c(ClassFile.java:773)
                        // org.benf.cfr.reader.entities.d.e(ClassFile.java:870)
                        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
                        // org.benf.cfr.reader.b.a(Driver.java:128)
                        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
                        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
                        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
                        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
                        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
                        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
                        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
                        // java.lang.Thread.run(Thread.java:929)
                        throw new IllegalStateException("Decompilation failed");
                    }
                });
                return;
            }
            ((a)iterator.next()).a((Set<String>)hashSet2);
        } while (true);
    }

    private void c() {
        this.k.removeCallbacks(this.j);
        this.k.postDelayed(this.j, 10000L);
    }

    public void a() {
        d.c().d();
        Context context = e.a();
        if (context != null) {
            com.bykv.vk.openvk.component.video.a.b.b.c.a(context).a(0);
        }
        this.k.removeCallbacks(this.j);
        f.b((h)new h("clear", 1){

            public void run() {
                c.this.b(0L);
            }
        });
    }

    public void a(long l2) {
        this.g = l2;
        this.c();
    }

    public void a(a a2) {
        if (a2 != null) {
            this.f.add((Object)a2);
        }
    }

    @Override
    public void a(String string) {
        if (!TextUtils.isEmpty((CharSequence)string)) {
            this.i.a(string);
        }
    }

    @Override
    public void b(String string) {
        if (!TextUtils.isEmpty((CharSequence)string)) {
            this.i.b(string);
        }
    }

    @Override
    public File c(String string) {
        this.d.lock();
        File file = (File)this.b.get((Object)string);
        this.d.unlock();
        if (file != null) {
            return file;
        }
        File file2 = new File(this.a, string);
        this.e.lock();
        this.b.put((Object)string, (Object)file2);
        this.e.unlock();
        Iterator iterator = this.f.iterator();
        while (iterator.hasNext()) {
            ((a)iterator.next()).a(string);
        }
        this.c();
        return file2;
    }

    @Override
    public File d(String string) {
        if (this.d.tryLock()) {
            File file = (File)this.b.get((Object)string);
            this.d.unlock();
            return file;
        }
        return null;
    }

    public static interface a {
        public void a(String var1);

        public void a(Set<String> var1);
    }

    private static final class b {
        private final Map<String, Integer> a = new HashMap();

        private b() {
        }

        void a(String string) {
            b b2 = this;
            synchronized (b2) {
                if (!TextUtils.isEmpty((CharSequence)string)) {
                    Integer n2 = (Integer)this.a.get((Object)string);
                    if (n2 == null) {
                        this.a.put((Object)string, (Object)1);
                    } else {
                        this.a.put((Object)string, (Object)(1 + n2));
                    }
                }
                return;
            }
        }

        void b(String string) {
            b b2 = this;
            synchronized (b2) {
                Integer n2;
                if (!TextUtils.isEmpty((CharSequence)string) && (n2 = (Integer)this.a.get((Object)string)) != null) {
                    if (n2 == 1) {
                        this.a.remove((Object)string);
                    } else {
                        this.a.put((Object)string, (Object)(n2 - 1));
                    }
                }
                return;
            }
        }

        boolean c(String string) {
            b b2 = this;
            synchronized (b2) {
                if (!TextUtils.isEmpty((CharSequence)string)) {
                    boolean bl = this.a.containsKey((Object)string);
                    return bl;
                }
                return false;
            }
        }
    }

}


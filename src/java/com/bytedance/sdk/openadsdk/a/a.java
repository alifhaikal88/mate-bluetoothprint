/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.File
 *  java.io.IOException
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Throwable
 *  java.lang.Void
 *  java.util.Iterator
 *  java.util.List
 *  java.util.concurrent.Callable
 *  java.util.concurrent.ExecutorService
 *  java.util.concurrent.Executors
 *  java.util.concurrent.Future
 */
package com.bytedance.sdk.openadsdk.a;

import com.bytedance.sdk.component.utils.f;
import com.bytedance.sdk.component.utils.l;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public abstract class a {
    private final ExecutorService a = Executors.newSingleThreadExecutor();

    private void b(File file) throws IOException {
        try {
            f.b(file);
        }
        catch (Throwable throwable) {
            l.a("LruDiskFile", "setLastModifiedNowError", throwable);
        }
        this.a(f.a(file.getParentFile()));
    }

    public void a(File file) throws IOException {
        this.a.submit((Callable)new a(file));
    }

    protected abstract void a(List<File> var1);

    protected abstract boolean a(long var1, int var3);

    protected abstract boolean a(File var1, long var2, int var4);

    long b(List<File> list) {
        Iterator iterator = list.iterator();
        long l2 = 0L;
        while (iterator.hasNext()) {
            l2 += ((File)iterator.next()).length();
        }
        return l2;
    }

    private class a
    implements Callable<Void> {
        private final File b;

        private a(File file) {
            this.b = file;
        }

        public Void a() throws Exception {
            a.this.b(this.b);
            return null;
        }

        public /* synthetic */ Object call() throws Exception {
            return this.a();
        }
    }

}


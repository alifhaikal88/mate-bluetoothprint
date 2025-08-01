/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bykv.vk.openvk.preload.geckox.utils.FileLock
 *  com.bykv.vk.openvk.preload.geckox.utils.b
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.HashMap
 *  java.util.Map
 *  java.util.concurrent.locks.Lock
 *  java.util.concurrent.locks.ReentrantLock
 */
package com.bykv.vk.openvk.preload.geckox.g;

import com.bykv.vk.openvk.preload.geckox.utils.FileLock;
import com.bykv.vk.openvk.preload.geckox.utils.b;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public final class a {
    private static final Map<String, Lock> a = new HashMap();
    private FileLock b;
    private String c;

    private a(String string, FileLock fileLock) {
        this.c = string;
        this.b = fileLock;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static a a(String string) throws Exception {
        Map<String, Lock> map;
        Map<String, Lock> map2 = map = a;
        synchronized (map2) {
            Lock lock = (Lock)map.get((Object)string);
            if (lock == null) {
                lock = new ReentrantLock();
                map.put((Object)string, (Object)lock);
            }
            if (!lock.tryLock()) {
                return null;
            }
            try {
                FileLock fileLock = FileLock.c((String)string);
                if (fileLock != null) return new a(string, fileLock);
            }
            catch (Exception exception) {
                lock.lock();
                b.a((Throwable)new RuntimeException((Throwable)exception));
                return null;
            }
            lock.unlock();
            return null;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a() {
        Map<String, Lock> map;
        Map<String, Lock> map2 = map = a;
        synchronized (map2) {
            try {
                this.b.a();
                this.b.b();
            }
            catch (Throwable throwable) {
                ((Lock)a.get((Object)this.c)).unlock();
                throw throwable;
            }
            ((Lock)map.get((Object)this.c)).unlock();
            return;
        }
    }
}


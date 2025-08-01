/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bykv.vk.openvk.preload.geckox.utils.FileLock
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.Map
 *  java.util.concurrent.locks.Lock
 *  java.util.concurrent.locks.ReentrantLock
 */
package com.bykv.vk.openvk.preload.geckox.g;

import com.bykv.vk.openvk.preload.geckox.utils.FileLock;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public final class b {
    private static final Map<String, Lock> a = new HashMap();
    private static ReentrantLock b = new ReentrantLock();
    private String c;
    private FileLock d;

    private b(String string, FileLock fileLock) {
        this.c = string;
        this.d = fileLock;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static b a(String string) throws Exception {
        b.lock();
        try {
            FileLock fileLock = FileLock.a((String)string);
            Map<String, Lock> map = a;
            Lock lock = (Lock)map.get((Object)string);
            if (lock == null) {
                lock = new ReentrantLock();
                map.put((Object)string, (Object)lock);
            }
            lock.lock();
            return new b(string, fileLock);
        }
        catch (Exception exception) {
            b.unlock();
            throw exception;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a() {
        try {
            this.d.a();
            this.d.b();
            Lock lock = (Lock)a.get((Object)this.c);
            if (lock == null) return;
            lock.unlock();
            return;
        }
        finally {
            b.unlock();
        }
    }
}


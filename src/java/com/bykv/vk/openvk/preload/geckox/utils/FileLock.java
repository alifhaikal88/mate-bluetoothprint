/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Process
 *  java.io.File
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.util.HashMap
 *  java.util.Map
 */
package com.bykv.vk.openvk.preload.geckox.utils;

import android.os.Process;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class FileLock {
    private static final Map<String, Integer> a = new HashMap();
    private final int b;
    private final String c;

    static {
        System.loadLibrary((String)"file_lock_pg");
    }

    private FileLock(String string, int n2) {
        this.c = string;
        this.b = n2;
    }

    public static FileLock a(String string) {
        int n2;
        try {
            n2 = FileLock.d(string);
            FileLock.nLockFile(n2);
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder("lock failed, file:");
            stringBuilder.append(string);
            stringBuilder.append(", pid:");
            stringBuilder.append(Process.myPid());
            stringBuilder.append(" caused by:");
            stringBuilder.append(exception.getMessage());
            throw new RuntimeException(stringBuilder.toString());
        }
        return new FileLock(string, n2);
    }

    public static FileLock a(String string, int n2) {
        int n3;
        try {
            n3 = FileLock.d(string);
            FileLock.nLockFileSegment(n3, n2);
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder("lock segment failed, file:");
            stringBuilder.append(string);
            stringBuilder.append(" caused by:");
            stringBuilder.append(exception.getMessage());
            throw new RuntimeException(stringBuilder.toString());
        }
        return new FileLock(string, n3);
    }

    public static FileLock b(String string) {
        int n2;
        block2 : {
            try {
                n2 = FileLock.d(string);
                boolean bl = FileLock.nTryLock(n2);
                if (bl) break block2;
                return null;
            }
            catch (Exception exception) {
                StringBuilder stringBuilder = new StringBuilder("try lock failed, file:");
                stringBuilder.append(string);
                stringBuilder.append(" caused by:");
                stringBuilder.append(exception.getMessage());
                throw new RuntimeException(stringBuilder.toString());
            }
        }
        return new FileLock(string, n2);
    }

    public static FileLock c(String string) throws Exception {
        int n2;
        block2 : {
            try {
                n2 = FileLock.d(string);
                boolean bl = FileLock.nTryLock(n2);
                if (bl) break block2;
            }
            catch (Exception exception) {
                StringBuilder stringBuilder = new StringBuilder("try lock failed, file:");
                stringBuilder.append(string);
                stringBuilder.append(" caused by:");
                stringBuilder.append(exception.getMessage());
                throw new RuntimeException(stringBuilder.toString());
            }
            new FileLock(string, n2).b();
            return null;
        }
        return new FileLock(string, n2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static int d(String string) throws Exception {
        Map<String, Integer> map;
        Map<String, Integer> map2 = map = a;
        synchronized (map2) {
            Integer n2 = (Integer)map.get((Object)string);
            if (n2 == null) {
                new File(string).getParentFile().mkdirs();
                n2 = FileLock.nGetFD(string);
                map.put((Object)string, (Object)n2);
            }
            return n2;
        }
    }

    private static native int nGetFD(String var0) throws Exception;

    private static native void nLockFile(int var0) throws Exception;

    private static native void nLockFileSegment(int var0, int var1) throws Exception;

    private static native void nRelease(int var0) throws Exception;

    private static native boolean nTryLock(int var0) throws Exception;

    private static native void nUnlockFile(int var0) throws Exception;

    public final void a() {
        try {
            FileLock.nUnlockFile(this.b);
            return;
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder("release lock failed\uff0cpath:");
            stringBuilder.append(this.c);
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void b() {
        Integer n2;
        Map<String, Integer> map;
        Map<String, Integer> map2 = map = a;
        synchronized (map2) {
            n2 = (Integer)map.remove((Object)this.c);
        }
        try {
            FileLock.nRelease(n2);
            return;
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder("release lock failed, file:");
            stringBuilder.append(this.c);
            stringBuilder.append(" caused by:");
            stringBuilder.append(exception.getMessage());
            throw new RuntimeException(stringBuilder.toString());
        }
    }
}


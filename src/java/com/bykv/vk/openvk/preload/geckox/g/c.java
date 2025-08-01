/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Process
 *  android.util.Pair
 *  com.bykv.vk.openvk.preload.geckox.utils.FileLock
 *  com.bykv.vk.openvk.preload.geckox.utils.c
 *  com.bykv.vk.openvk.preload.geckox.utils.e
 *  java.io.File
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.HashMap
 *  java.util.Map
 *  java.util.concurrent.atomic.AtomicLong
 */
package com.bykv.vk.openvk.preload.geckox.g;

import android.os.Process;
import android.util.Pair;
import com.bykv.vk.openvk.preload.geckox.utils.FileLock;
import com.bykv.vk.openvk.preload.geckox.utils.e;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

public final class c {
    private static final Map<String, Pair<FileLock, AtomicLong>> a = new HashMap();

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(String string) throws Exception {
        Map<String, Pair<FileLock, AtomicLong>> map;
        Map<String, Pair<FileLock, AtomicLong>> map2 = map = a;
        synchronized (map2) {
            Pair pair = (Pair)map.get((Object)string);
            if (pair == null) {
                Pair pair2 = new Pair((Object)FileLock.a((String)string, (int)Process.myPid()), (Object)new AtomicLong(0L));
                map.put((Object)string, (Object)pair2);
                pair = pair2;
            }
            ((AtomicLong)pair.second).incrementAndGet();
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void b(String string) throws Exception {
        Map<String, Pair<FileLock, AtomicLong>> map;
        Map<String, Pair<FileLock, AtomicLong>> map2 = map = a;
        synchronized (map2) {
            Pair pair = (Pair)map.get((Object)string);
            if (pair == null) {
                throw new RuntimeException("using.lock illegal state");
            }
            long l2 = ((AtomicLong)pair.second).decrementAndGet();
            if (l2 < 0L) {
                throw new RuntimeException("using.lock count illegal");
            }
            if (l2 == 0L) {
                ((FileLock)pair.first).a();
                map.remove((Object)string);
            }
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void c(String string) throws Exception {
        Map<String, Pair<FileLock, AtomicLong>> map;
        Map<String, Pair<FileLock, AtomicLong>> map2 = map = a;
        synchronized (map2) {
            FileLock fileLock = FileLock.b((String)string);
            if (fileLock == null) {
                return;
            }
            Pair pair = (Pair)map.get((Object)string);
            if (pair != null && ((AtomicLong)pair.second).get() != 0L) {
                fileLock.a();
                FileLock.a((String)string, (int)Process.myPid());
                return;
            }
            File file = new File(string).getParentFile();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(file.getAbsolutePath());
            stringBuilder.append("--pending-delete");
            final File file2 = new File(stringBuilder.toString());
            if (file.renameTo(file2)) {
                fileLock.a();
                fileLock.b();
                e.a().execute(new Runnable(){

                    public final void run() {
                        com.bykv.vk.openvk.preload.geckox.utils.c.a((File)file2);
                    }
                });
            }
            return;
        }
    }

}


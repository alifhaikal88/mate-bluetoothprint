/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Build
 *  android.os.Build$VERSION
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.util.concurrent.ConcurrentHashMap
 */
package com.bykv.vk.openvk.component.video.a.a.b;

import android.content.Context;
import android.os.Build;
import com.bykv.vk.openvk.component.video.a.a.b.b;
import com.bykv.vk.openvk.component.video.api.e.a;
import java.util.concurrent.ConcurrentHashMap;

public class c {
    public static final ConcurrentHashMap<String, b> a = new ConcurrentHashMap();

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Context context, com.bykv.vk.openvk.component.video.api.c.c c2, a.a a2) {
        Class<c> class_ = c.class;
        synchronized (c.class) {
            if (c2 == null) {
                com.bykv.vk.openvk.component.video.api.f.c.b(" url\u3001dir and hash is must property   in VideoInfoModel");
                // ** MonitorExit[var9_3] (shouldn't be in output)
                return;
            }
            if (Build.VERSION.SDK_INT >= 23) {
                ConcurrentHashMap<String, b> concurrentHashMap = a;
                b b2 = (b)concurrentHashMap.get((Object)c2.n());
                if (b2 == null) {
                    b2 = new b(context, c2);
                    concurrentHashMap.put((Object)c2.n(), (Object)b2);
                    Object[] arrobject = new Object[]{"preloadVideo:  cache size = ", c2.c(), c2.n()};
                    com.bykv.vk.openvk.component.video.api.f.c.b("VideoFileManager", arrobject);
                }
                b2.a(a2);
            }
            Object[] arrobject = new Object[]{"preloadVideo:  cache size = ", c2.c(), c2.n()};
            com.bykv.vk.openvk.component.video.api.f.c.b("VideoFileManager", arrobject);
            // ** MonitorExit[var9_3] (shouldn't be in output)
            return;
        }
    }

    public static void a(com.bykv.vk.openvk.component.video.api.c.c c2) {
        Class<c> class_ = c.class;
        synchronized (c.class) {
            if (Build.VERSION.SDK_INT >= 23) {
                b b2 = (b)a.remove((Object)c2.n());
                if (b2 != null) {
                    b2.a(true);
                }
                Object[] arrobject = new Object[]{"removePreload:  cache size = ", c2.c(), c2.n()};
                com.bykv.vk.openvk.component.video.api.f.c.b("VideoFileManager", arrobject);
            }
            return;
        }
    }
}


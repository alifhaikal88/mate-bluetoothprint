/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  java.io.File
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Queue
 *  java.util.Set
 *  java.util.concurrent.LinkedBlockingQueue
 */
package com.bykv.vk.openvk.preload.geckox;

import android.content.Context;
import android.text.TextUtils;
import com.bykv.vk.openvk.preload.geckox.d.a.a.b;
import com.bykv.vk.openvk.preload.geckox.d.a.a.c;
import com.bykv.vk.openvk.preload.geckox.d.b.b.f;
import com.bykv.vk.openvk.preload.geckox.d.d;
import com.bykv.vk.openvk.preload.geckox.d.e;
import com.bykv.vk.openvk.preload.geckox.model.CheckRequestBodyModel;
import com.bykv.vk.openvk.preload.geckox.statistic.b;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;

public final class a {
    com.bykv.vk.openvk.preload.geckox.e.b a = new com.bykv.vk.openvk.preload.geckox.e.b();
    Queue<String> b = new LinkedBlockingQueue();
    com.bykv.vk.openvk.preload.geckox.b c;
    File d;
    private final List<String> e = new ArrayList();

    a(com.bykv.vk.openvk.preload.geckox.b b2) {
        File file;
        this.c = b2;
        this.d = file = b2.p;
        file.mkdirs();
        com.bykv.vk.openvk.preload.geckox.b b3 = this.c;
        this.a(e.class, com.bykv.vk.openvk.preload.geckox.statistic.b.a(b3));
        this.a(d.class, com.bykv.vk.openvk.preload.geckox.statistic.b.a(b3));
        this.a(com.bykv.vk.openvk.preload.geckox.d.a.b.c.class, com.bykv.vk.openvk.preload.geckox.statistic.b.b(b3.a));
        this.a(com.bykv.vk.openvk.preload.geckox.d.a.b.b.class, new com.bykv.vk.openvk.preload.b.b.a(){

            public final <T> void a(com.bykv.vk.openvk.preload.b.b<T> b2, com.bykv.vk.openvk.preload.b.d d2, java.lang.Throwable throwable) {
                super.a(b2, d2, throwable);
                android.util.Pair pair = (android.util.Pair)b2.b(com.bykv.vk.openvk.preload.geckox.d.h.class);
                com.bykv.vk.openvk.preload.geckox.statistic.model.a a2 = com.bykv.vk.openvk.preload.geckox.statistic.a.a(d2.f).a(((com.bykv.vk.openvk.preload.geckox.model.UpdatePackage)pair.second).getChannel());
                a2.i = false;
                a2.l = android.os.SystemClock.uptimeMillis();
                a2.s = throwable.getMessage();
            }

            public final <T> void b(com.bykv.vk.openvk.preload.b.b<T> b2, com.bykv.vk.openvk.preload.b.d d2) {
                super.b(b2, d2);
                android.util.Pair pair = (android.util.Pair)b2.b(com.bykv.vk.openvk.preload.geckox.d.h.class);
                com.bykv.vk.openvk.preload.geckox.statistic.a.a((long)d2.f).a((String)((com.bykv.vk.openvk.preload.geckox.model.UpdatePackage)pair.second).getChannel()).i = true;
            }
        });
        this.a(com.bykv.vk.openvk.preload.geckox.d.a.b.d.class, new com.bykv.vk.openvk.preload.b.b.a(){

            public final <T> void a(com.bykv.vk.openvk.preload.b.b<T> b2, com.bykv.vk.openvk.preload.b.d d2, java.lang.Throwable throwable) {
                super.a(b2, d2, throwable);
                android.util.Pair pair = (android.util.Pair)b2.b(com.bykv.vk.openvk.preload.geckox.d.h.class);
                com.bykv.vk.openvk.preload.geckox.statistic.model.a a2 = com.bykv.vk.openvk.preload.geckox.statistic.a.a(d2.f).a(((com.bykv.vk.openvk.preload.geckox.model.UpdatePackage)pair.second).getChannel());
                a2.j = false;
                a2.m = android.os.SystemClock.uptimeMillis();
                a2.t = throwable.getMessage();
            }

            public final <T> void b(com.bykv.vk.openvk.preload.b.b<T> b2, com.bykv.vk.openvk.preload.b.d d2) {
                super.b(b2, d2);
                android.util.Pair pair = (android.util.Pair)b2.b(com.bykv.vk.openvk.preload.geckox.d.h.class);
                com.bykv.vk.openvk.preload.geckox.statistic.model.a a2 = com.bykv.vk.openvk.preload.geckox.statistic.a.a(d2.f).a(((com.bykv.vk.openvk.preload.geckox.model.UpdatePackage)pair.second).getChannel());
                a2.j = true;
                a2.m = android.os.SystemClock.uptimeMillis();
            }
        });
        this.a(com.bykv.vk.openvk.preload.geckox.d.a.b.a.class, new com.bykv.vk.openvk.preload.b.b.a(){

            public final <T> void a(com.bykv.vk.openvk.preload.b.b<T> b2, com.bykv.vk.openvk.preload.b.d d2, java.lang.Throwable throwable) {
                super.a(b2, d2, throwable);
                android.util.Pair pair = (android.util.Pair)b2.b(com.bykv.vk.openvk.preload.geckox.d.h.class);
                com.bykv.vk.openvk.preload.geckox.statistic.model.a a2 = com.bykv.vk.openvk.preload.geckox.statistic.a.a(d2.f).a(((com.bykv.vk.openvk.preload.geckox.model.UpdatePackage)pair.second).getChannel());
                a2.j = false;
                a2.n = android.os.SystemClock.uptimeMillis();
                a2.t = throwable.getMessage();
            }

            public final <T> void b(com.bykv.vk.openvk.preload.b.b<T> b2, com.bykv.vk.openvk.preload.b.d d2) {
                super.b(b2, d2);
                android.util.Pair pair = (android.util.Pair)b2.b(com.bykv.vk.openvk.preload.geckox.d.h.class);
                com.bykv.vk.openvk.preload.geckox.statistic.model.a a2 = com.bykv.vk.openvk.preload.geckox.statistic.a.a(d2.f).a(((com.bykv.vk.openvk.preload.geckox.model.UpdatePackage)pair.second).getChannel());
                a2.j = true;
                a2.n = android.os.SystemClock.uptimeMillis();
            }
        });
        this.a(com.bykv.vk.openvk.preload.geckox.d.a.b.e.class, new com.bykv.vk.openvk.preload.b.b.a(){

            public final <T> void a(com.bykv.vk.openvk.preload.b.b<T> b2, com.bykv.vk.openvk.preload.b.d d2, java.lang.Throwable throwable) {
                super.a(b2, d2, throwable);
                android.util.Pair pair = (android.util.Pair)b2.b(com.bykv.vk.openvk.preload.geckox.d.h.class);
                com.bykv.vk.openvk.preload.geckox.statistic.model.a a2 = com.bykv.vk.openvk.preload.geckox.statistic.a.a(d2.f).a(((com.bykv.vk.openvk.preload.geckox.model.UpdatePackage)pair.second).getChannel());
                a2.k = false;
                a2.u = throwable.getMessage();
                a2.o = android.os.SystemClock.uptimeMillis();
            }

            public final <T> void b(com.bykv.vk.openvk.preload.b.b<T> b2, com.bykv.vk.openvk.preload.b.d d2) {
                super.b(b2, d2);
                android.util.Pair pair = (android.util.Pair)b2.b(com.bykv.vk.openvk.preload.geckox.d.h.class);
                com.bykv.vk.openvk.preload.geckox.statistic.model.a a2 = com.bykv.vk.openvk.preload.geckox.statistic.a.a(d2.f).a(((com.bykv.vk.openvk.preload.geckox.model.UpdatePackage)pair.second).getChannel());
                a2.k = true;
                a2.o = android.os.SystemClock.uptimeMillis();
            }
        });
        this.a(b.class, com.bykv.vk.openvk.preload.geckox.statistic.b.a(b3.a));
        this.a(com.bykv.vk.openvk.preload.geckox.d.a.a.a.class, new com.bykv.vk.openvk.preload.b.b.a(){

            public final <T> void a(com.bykv.vk.openvk.preload.b.b<T> b2, com.bykv.vk.openvk.preload.b.d d2, java.lang.Throwable throwable) {
                super.a(b2, d2, throwable);
                android.util.Pair pair = (android.util.Pair)b2.b(com.bykv.vk.openvk.preload.geckox.d.g.class);
                com.bykv.vk.openvk.preload.geckox.statistic.model.a a2 = com.bykv.vk.openvk.preload.geckox.statistic.a.a(d2.f).a(((com.bykv.vk.openvk.preload.geckox.model.UpdatePackage)pair.second).getChannel());
                a2.C = false;
                a2.z = android.os.SystemClock.uptimeMillis();
                a2.E = throwable.getMessage();
            }

            public final <T> void b(com.bykv.vk.openvk.preload.b.b<T> b2, com.bykv.vk.openvk.preload.b.d d2) {
                super.b(b2, d2);
                android.util.Pair pair = (android.util.Pair)b2.b(com.bykv.vk.openvk.preload.geckox.d.g.class);
                com.bykv.vk.openvk.preload.geckox.statistic.model.a a2 = com.bykv.vk.openvk.preload.geckox.statistic.a.a(d2.f).a(((com.bykv.vk.openvk.preload.geckox.model.UpdatePackage)pair.second).getChannel());
                a2.C = true;
                a2.z = android.os.SystemClock.uptimeMillis();
            }
        });
        this.a(c.class, new com.bykv.vk.openvk.preload.b.b.a(){

            public final <T> void a(com.bykv.vk.openvk.preload.b.b<T> b2, com.bykv.vk.openvk.preload.b.d d2, java.lang.Throwable throwable) {
                super.a(b2, d2, throwable);
                android.util.Pair pair = (android.util.Pair)b2.b(com.bykv.vk.openvk.preload.geckox.d.g.class);
                com.bykv.vk.openvk.preload.geckox.statistic.model.a a2 = com.bykv.vk.openvk.preload.geckox.statistic.a.a(d2.f).a(((com.bykv.vk.openvk.preload.geckox.model.UpdatePackage)pair.second).getChannel());
                a2.D = false;
                a2.A = android.os.SystemClock.uptimeMillis();
                a2.F = throwable.getMessage();
            }

            public final <T> void b(com.bykv.vk.openvk.preload.b.b<T> b2, com.bykv.vk.openvk.preload.b.d d2) {
                super.b(b2, d2);
                android.util.Pair pair = (android.util.Pair)b2.b(com.bykv.vk.openvk.preload.geckox.d.g.class);
                com.bykv.vk.openvk.preload.geckox.statistic.model.a a2 = com.bykv.vk.openvk.preload.geckox.statistic.a.a(d2.f).a(((com.bykv.vk.openvk.preload.geckox.model.UpdatePackage)pair.second).getChannel());
                a2.D = true;
                a2.A = android.os.SystemClock.uptimeMillis();
            }
        });
        this.a(com.bykv.vk.openvk.preload.geckox.d.b.b.c.class, com.bykv.vk.openvk.preload.geckox.statistic.b.b(b3.a));
        this.a(com.bykv.vk.openvk.preload.geckox.d.b.b.b.class, new /* invalid duplicate definition of identical inner class */);
        this.a(com.bykv.vk.openvk.preload.geckox.d.b.b.d.class, new /* invalid duplicate definition of identical inner class */);
        this.a(com.bykv.vk.openvk.preload.geckox.d.b.b.a.class, new /* invalid duplicate definition of identical inner class */);
        this.a(f.class, new com.bykv.vk.openvk.preload.b.b.a(){

            public final <T> void a(com.bykv.vk.openvk.preload.b.b<T> b2, com.bykv.vk.openvk.preload.b.d d2, java.lang.Throwable throwable) {
                super.a(b2, d2, throwable);
                android.util.Pair pair = (android.util.Pair)b2.b(com.bykv.vk.openvk.preload.geckox.d.h.class);
                com.bykv.vk.openvk.preload.geckox.statistic.model.a a2 = com.bykv.vk.openvk.preload.geckox.statistic.a.a(d2.f).a(((com.bykv.vk.openvk.preload.geckox.model.UpdatePackage)pair.second).getChannel());
                a2.k = false;
                a2.o = android.os.SystemClock.uptimeMillis();
                a2.u = throwable.getMessage();
            }

            public final <T> void b(com.bykv.vk.openvk.preload.b.b<T> b2, com.bykv.vk.openvk.preload.b.d d2) {
                super.b(b2, d2);
            }

            public final <T> void b(com.bykv.vk.openvk.preload.b.b<T> b2, com.bykv.vk.openvk.preload.b.d d2, java.lang.Throwable throwable) {
                super.b(b2, d2, throwable);
                android.util.Pair pair = (android.util.Pair)b2.b(com.bykv.vk.openvk.preload.geckox.d.h.class);
                com.bykv.vk.openvk.preload.geckox.statistic.model.a a2 = com.bykv.vk.openvk.preload.geckox.statistic.a.a(d2.f).a(((com.bykv.vk.openvk.preload.geckox.model.UpdatePackage)pair.second).getChannel());
                a2.k = false;
                a2.o = android.os.SystemClock.uptimeMillis();
                a2.F = throwable.getMessage();
            }

            public final <T> void c(com.bykv.vk.openvk.preload.b.b<T> b2, com.bykv.vk.openvk.preload.b.d d2) {
                super.c(b2, d2);
                android.util.Pair pair = (android.util.Pair)b2.b(com.bykv.vk.openvk.preload.geckox.d.h.class);
                com.bykv.vk.openvk.preload.geckox.statistic.model.a a2 = com.bykv.vk.openvk.preload.geckox.statistic.a.a(d2.f).a(((com.bykv.vk.openvk.preload.geckox.model.UpdatePackage)pair.second).getChannel());
                a2.k = true;
                a2.o = android.os.SystemClock.uptimeMillis();
            }
        });
        this.a(com.bykv.vk.openvk.preload.geckox.d.b.a.b.class, com.bykv.vk.openvk.preload.geckox.statistic.b.a(b3.a));
        this.a(com.bykv.vk.openvk.preload.geckox.d.b.a.a.class, new /* invalid duplicate definition of identical inner class */);
        this.a(com.bykv.vk.openvk.preload.geckox.d.b.a.d.class, new com.bykv.vk.openvk.preload.b.b.a(){

            public final <T> void a(com.bykv.vk.openvk.preload.b.b<T> b2, com.bykv.vk.openvk.preload.b.d d2, java.lang.Throwable throwable) {
                super.a(b2, d2, throwable);
                android.util.Pair pair = (android.util.Pair)b2.b(com.bykv.vk.openvk.preload.geckox.d.g.class);
                com.bykv.vk.openvk.preload.geckox.statistic.model.a a2 = com.bykv.vk.openvk.preload.geckox.statistic.a.a(d2.f).a(((com.bykv.vk.openvk.preload.geckox.model.UpdatePackage)pair.second).getChannel());
                a2.D = false;
                a2.A = android.os.SystemClock.uptimeMillis();
                a2.F = throwable.getMessage();
            }

            public final <T> void b(com.bykv.vk.openvk.preload.b.b<T> b2, com.bykv.vk.openvk.preload.b.d d2, java.lang.Throwable throwable) {
                super.b(b2, d2, throwable);
                android.util.Pair pair = (android.util.Pair)b2.b(com.bykv.vk.openvk.preload.geckox.d.g.class);
                com.bykv.vk.openvk.preload.geckox.statistic.model.a a2 = com.bykv.vk.openvk.preload.geckox.statistic.a.a(d2.f).a(((com.bykv.vk.openvk.preload.geckox.model.UpdatePackage)pair.second).getChannel());
                a2.D = false;
                a2.A = android.os.SystemClock.uptimeMillis();
                a2.F = throwable.getMessage();
            }

            public final <T> void c(com.bykv.vk.openvk.preload.b.b<T> b2, com.bykv.vk.openvk.preload.b.d d2) {
                super.c(b2, d2);
                android.util.Pair pair = (android.util.Pair)b2.b(com.bykv.vk.openvk.preload.geckox.d.g.class);
                com.bykv.vk.openvk.preload.geckox.statistic.model.a a2 = com.bykv.vk.openvk.preload.geckox.statistic.a.a(d2.f).a(((com.bykv.vk.openvk.preload.geckox.model.UpdatePackage)pair.second).getChannel());
                a2.D = true;
                a2.A = android.os.SystemClock.uptimeMillis();
            }
        });
    }

    private void a(Class<? extends com.bykv.vk.openvk.preload.b.d<?, ?>> class_, com.bykv.vk.openvk.preload.b.b.a a2) {
        this.a.a(class_, a2);
    }

    final boolean a() {
        List<String> list = this.c.h;
        List<String> list2 = this.c.g;
        if (list != null) {
            if (list.isEmpty()) {
                return false;
            }
            if (list2 != null) {
                if (list2.isEmpty()) {
                    return false;
                }
                for (String string2 : list2) {
                    Iterator iterator = list.iterator();
                    boolean bl = false;
                    while (iterator.hasNext()) {
                        if (!TextUtils.equals((CharSequence)string2, (CharSequence)((String)iterator.next()))) continue;
                        bl = true;
                    }
                    if (bl) continue;
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    final boolean a(Map<String, List<CheckRequestBodyModel.TargetChannel>> map) {
        if (map.isEmpty()) {
            return true;
        }
        List<String> list = this.c.g;
        for (Map.Entry entry : map.entrySet()) {
            Iterator iterator = list.iterator();
            boolean bl = false;
            while (iterator.hasNext()) {
                if (!TextUtils.equals((CharSequence)((String)iterator.next()), (CharSequence)((CharSequence)entry.getKey()))) continue;
                bl = true;
            }
            if (bl) continue;
            return false;
        }
        return true;
    }

}


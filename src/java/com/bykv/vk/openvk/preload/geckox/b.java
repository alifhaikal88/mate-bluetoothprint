/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  com.bykv.vk.openvk.preload.geckox.a.a.a
 *  com.bykv.vk.openvk.preload.geckox.net.INetWork
 *  com.bykv.vk.openvk.preload.geckox.utils.a
 *  java.io.File
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.IllegalArgumentException
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Thread
 *  java.util.List
 *  java.util.concurrent.BlockingQueue
 *  java.util.concurrent.Executor
 *  java.util.concurrent.LinkedBlockingQueue
 *  java.util.concurrent.ThreadFactory
 *  java.util.concurrent.ThreadPoolExecutor
 *  java.util.concurrent.TimeUnit
 *  org.json.JSONObject
 */
package com.bykv.vk.openvk.preload.geckox;

import android.content.Context;
import android.text.TextUtils;
import com.bykv.vk.openvk.preload.geckox.net.INetWork;
import com.bykv.vk.openvk.preload.geckox.statistic.IStatisticMonitor;
import java.io.File;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

public class b {
    private static ThreadPoolExecutor s;
    public final Context a;
    public final Executor b;
    final Executor c;
    final com.bykv.vk.openvk.preload.geckox.j.a d;
    public final IStatisticMonitor e;
    public final INetWork f;
    public final List<String> g;
    public final List<String> h;
    final com.bykv.vk.openvk.preload.geckox.a.a.a i;
    public final Long j;
    public final String k;
    public final String l;
    public final String m;
    public final String n;
    public final String o;
    public final File p;
    public final boolean q;
    public JSONObject r;

    private b(a a2) {
        Context context;
        this.a = context = a2.d;
        if (context != null) {
            String string2;
            Long l2;
            String string3;
            List<String> list = a2.b;
            this.g = list;
            this.h = a2.c;
            this.d = a2.g;
            this.i = a2.j;
            this.j = l2 = a2.k;
            this.k = TextUtils.isEmpty((CharSequence)a2.l) ? com.bykv.vk.openvk.preload.geckox.utils.a.a((Context)context) : a2.l;
            this.l = string3 = a2.m;
            this.n = a2.p;
            this.o = a2.q;
            this.p = a2.o == null ? new File(context.getFilesDir(), "gecko_offline_res_x") : a2.o;
            this.m = string2 = a2.n;
            if (!TextUtils.isEmpty((CharSequence)string2)) {
                if (list != null && !list.isEmpty()) {
                    if (l2 != null) {
                        if (!TextUtils.isEmpty((CharSequence)string3)) {
                            if (a2.e == null) {
                                ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 30L, TimeUnit.SECONDS, (BlockingQueue)new LinkedBlockingQueue(), new ThreadFactory(){

                                    public final Thread newThread(Runnable runnable) {
                                        Thread thread = new Thread(runnable);
                                        thread.setName("csj_gecko_update");
                                        thread.setPriority(3);
                                        return thread;
                                    }
                                });
                                threadPoolExecutor.allowCoreThreadTimeOut(true);
                                this.b = threadPoolExecutor;
                            } else {
                                this.b = a2.e;
                            }
                            if (a2.f == null) {
                                ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 30L, TimeUnit.SECONDS, (BlockingQueue)new LinkedBlockingQueue(), new ThreadFactory(){

                                    public final Thread newThread(Runnable runnable) {
                                        Thread thread = new Thread(runnable);
                                        thread.setName("csj_gecko_check_update");
                                        thread.setPriority(3);
                                        return thread;
                                    }
                                });
                                threadPoolExecutor.allowCoreThreadTimeOut(true);
                                this.c = threadPoolExecutor;
                            } else {
                                this.c = a2.f;
                            }
                            this.f = a2.a;
                            this.e = a2.h;
                            this.q = a2.i;
                            return;
                        }
                        throw new IllegalArgumentException("deviceId key empty");
                    }
                    throw new IllegalArgumentException("appId == null");
                }
                throw new IllegalArgumentException("access key empty");
            }
            throw new IllegalArgumentException("host == null");
        }
        throw new IllegalArgumentException("context == null");
    }

    /* synthetic */ b(a a2, byte by) {
        this(a2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static ThreadPoolExecutor a() {
        if (s != null) return s;
        Class<b> class_ = b.class;
        synchronized (b.class) {
            ThreadPoolExecutor threadPoolExecutor;
            if (s != null) return s;
            s = threadPoolExecutor = new ThreadPoolExecutor(2, 2, 20L, TimeUnit.SECONDS, (BlockingQueue)new LinkedBlockingQueue());
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            // ** MonitorExit[var2] (shouldn't be in output)
            return s;
        }
    }

    public static void a(ThreadPoolExecutor threadPoolExecutor) {
        s = threadPoolExecutor;
    }

    public static final class a {
        INetWork a;
        List<String> b;
        List<String> c;
        Context d;
        Executor e;
        Executor f;
        com.bykv.vk.openvk.preload.geckox.j.a g;
        IStatisticMonitor h;
        boolean i = true;
        com.bykv.vk.openvk.preload.geckox.a.a.a j;
        Long k;
        String l;
        String m;
        String n;
        File o;
        String p;
        String q;

        public a(Context context) {
            this.d = context.getApplicationContext();
        }
    }

}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bykv.vk.openvk.preload.b.a.a
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.List
 *  java.util.concurrent.CopyOnWriteArrayList
 *  java.util.concurrent.CountDownLatch
 *  java.util.concurrent.Executor
 */
package com.bykv.vk.openvk.preload.b;

import com.bykv.vk.openvk.preload.b.a.a;
import com.bykv.vk.openvk.preload.b.b;
import com.bykv.vk.openvk.preload.b.d;
import com.bykv.vk.openvk.preload.b.i;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;

public class g<T>
extends d<List<T>, T> {
    private Executor g;

    @Override
    public final /* synthetic */ Object a(final b b2, Object object) throws Throwable {
        a a2;
        List list = (List)object;
        CountDownLatch countDownLatch = new CountDownLatch(list.size());
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        CopyOnWriteArrayList copyOnWriteArrayList2 = new CopyOnWriteArrayList();
        for (final Object object2 : list) {
            Executor executor = this.g;
            Runnable runnable = new Runnable((List)copyOnWriteArrayList, (List)copyOnWriteArrayList2, countDownLatch){
                final /* synthetic */ List c;
                final /* synthetic */ List d;
                final /* synthetic */ CountDownLatch e;
                {
                    this.c = list;
                    this.d = list2;
                    this.e = countDownLatch;
                }

                /*
                 * Loose catch block
                 * Enabled aggressive block sorting
                 * Enabled unnecessary exception pruning
                 * Enabled aggressive exception aggregation
                 * Lifted jumps to return sites
                 */
                public final void run() {
                    try {
                        Object object = b2.a(object2);
                        this.c.add(object);
                        return;
                    }
                    catch (Throwable throwable) {
                        try {
                            this.d.add((Object)throwable);
                            g.this.b(throwable);
                            return;
                            catch (i.a a2) {
                                Throwable throwable2 = a2.getCause();
                                this.d.add((Object)throwable2);
                                g.this.b(throwable2);
                                return;
                            }
                        }
                        finally {
                            this.e.countDown();
                        }
                    }
                }
            };
            executor.execute(runnable);
        }
        countDownLatch.await();
        if (copyOnWriteArrayList2.isEmpty()) {
            return copyOnWriteArrayList;
        }
        a2 = new a((List)copyOnWriteArrayList2);
        throw a2;
    }

    @Override
    protected final /* varargs */ void a(Object ... arrobject) {
        super.a(arrobject);
        if (arrobject != null) {
            if (arrobject.length == 1) {
                if (arrobject[0] instanceof Executor) {
                    this.g = (Executor)arrobject[0];
                    return;
                }
                throw new IllegalArgumentException("ParallelInterceptor args must be instance of Executor");
            }
            throw new IllegalArgumentException("ParallelInterceptor only need one param");
        }
        this.g = com.bykv.vk.openvk.preload.geckox.b.a();
    }

}


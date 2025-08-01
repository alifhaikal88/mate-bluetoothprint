/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bytedance.sdk.component.e.a.d.a
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.List
 *  java.util.Queue
 *  java.util.concurrent.ConcurrentLinkedQueue
 */
package com.bytedance.sdk.component.e.a.a.b;

import com.bytedance.sdk.component.e.a.c.c;
import com.bytedance.sdk.component.e.a.d.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

public abstract class d<T extends a> {
    private com.bytedance.sdk.component.e.a.d.b.a a;
    private Queue<T> b = new ConcurrentLinkedQueue();
    private Queue<String> c;
    private String d = "EventMemoryCacheManager";

    public d(com.bytedance.sdk.component.e.a.d.b.a a2, Queue<String> queue, String string) {
        this.a = a2;
        this.c = queue;
        this.d = string;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public List<a> a(int n2, int n3) {
        d d2 = this;
        synchronized (d2) {
            int n4;
            int n5;
            if (!this.b(n2, n3)) return null;
            ArrayList arrayList = new ArrayList(this.a.a());
            do {
                a a2;
                if ((a2 = (a)this.b.poll()) == null) return arrayList;
                arrayList.add((Object)a2);
            } while ((n5 = arrayList.size()) != (n4 = this.a.b()));
            return arrayList;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(int n2, List<T> list) {
        d d2 = this;
        synchronized (d2) {
            if (n2 != -1 && n2 != 200 && n2 != 509) {
                this.b.addAll(list);
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(this.d);
                stringBuilder.append(" memory size\uff1a");
                stringBuilder.append(this.b.size());
                c.c(stringBuilder.toString());
            }
            return;
        }
    }

    public void a(T t2) {
        Queue<T> queue = this.b;
        if (queue != null && t2 != null) {
            queue.offer(t2);
        }
    }

    public boolean b(int n2, int n3) {
        d d2 = this;
        synchronized (d2) {
            int n4;
            int n5;
            block7 : {
                boolean bl;
                block8 : {
                    block5 : {
                        boolean bl2;
                        block6 : {
                            n5 = this.b.size();
                            n4 = this.a.a();
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append(this.d);
                            stringBuilder.append(" size:");
                            stringBuilder.append(n5);
                            stringBuilder.append(" cacheCount:");
                            stringBuilder.append(n4);
                            stringBuilder.append(" message:");
                            stringBuilder.append(n2);
                            c.c(stringBuilder.toString());
                            if (n2 == 2 || n2 == 1) break block5;
                            bl2 = false;
                            if (n5 < n4) break block6;
                            bl2 = true;
                        }
                        return bl2;
                    }
                    boolean bl3 = com.bytedance.sdk.component.e.a.c.a.b();
                    if (!bl3) break block7;
                    bl = false;
                    if (n5 < 1) break block8;
                    bl = true;
                }
                return bl;
            }
            boolean bl = false;
            if (n5 >= n4) {
                bl = true;
            }
            return bl;
        }
    }
}


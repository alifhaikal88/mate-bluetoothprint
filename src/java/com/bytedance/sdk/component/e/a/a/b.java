/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  com.bytedance.sdk.component.e.a.b.d
 *  com.bytedance.sdk.component.e.a.d.a
 *  com.bytedance.sdk.component.e.a.f
 *  com.bytedance.sdk.component.e.a.i
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Queue
 *  java.util.Set
 *  java.util.concurrent.ConcurrentLinkedQueue
 *  java.util.concurrent.atomic.AtomicLong
 */
package com.bytedance.sdk.component.e.a.a;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.e.a.a.a;
import com.bytedance.sdk.component.e.a.a.c;
import com.bytedance.sdk.component.e.a.a.d;
import com.bytedance.sdk.component.e.a.a.f;
import com.bytedance.sdk.component.e.a.i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;

public class b
extends a {
    private final d a;
    private final c b;
    private final Queue<String> c;

    public b() {
        ConcurrentLinkedQueue concurrentLinkedQueue;
        this.c = concurrentLinkedQueue = new ConcurrentLinkedQueue();
        this.a = new f((Queue<String>)concurrentLinkedQueue);
        this.b = new c();
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    @Override
    public List<com.bytedance.sdk.component.e.a.d.a> a(int var1_1, int var2_2, List<String> var3_3) {
        block20 : {
            block22 : {
                var48_4 = this;
                // MONITORENTER : var48_4
                var5_5 = this.a.a(var1_1, var2_2, var3_3);
                if (var5_5 == null || var5_5.size() == 0) break block22;
                var6_6 = new StringBuilder();
                var6_6.append("memory get ");
                var6_6.append(var5_5.size());
                com.bytedance.sdk.component.e.a.c.c.a(var6_6.toString());
                if ((var1_1 == 1 || var1_1 == 2) && (var9_7 = this.b.b((com.bytedance.sdk.component.e.a.d.a)var5_5.get(0), var5_5.size())) != null && var9_7.size() != 0) {
                    var10_8 = new StringBuilder();
                    var10_8.append("db get ");
                    var10_8.append(var9_7.size());
                    com.bytedance.sdk.component.e.a.c.c.a(var10_8.toString());
                    var13_9 = new HashMap();
                    for (com.bytedance.sdk.component.e.a.d.a var31_11 : var9_7) {
                        var13_9.put((Object)var31_11.c(), (Object)var31_11);
                    }
                    var15_12 = new ArrayList(this.c);
                    var16_13 = var9_7.iterator();
                    break block20;
                }
                ** GOTO lbl71
            }
            var33_21 = new ArrayList(this.c);
            if (var3_3 != null && !var3_3.isEmpty()) {
                var33_21.addAll(var3_3);
            }
            if ((var34_22 = this.b.a(var1_1, var2_2, (List<String>)var33_21)) != null && var34_22.size() != 0) {
                var35_23 = new HashMap();
                for (com.bytedance.sdk.component.e.a.d.a var45_25 : var34_22) {
                    var35_23.put((Object)var45_25.c(), (Object)var45_25);
                }
                var37_26 = new StringBuilder();
                var37_26.append("allSendingQueue:");
                var37_26.append(var33_21.size());
                com.bytedance.sdk.component.e.a.c.c.a(var37_26.toString());
                if (var33_21.size() != 0) {
                    for (String var43_28 : var33_21) {
                        if (var35_23.get((Object)var43_28) == null) continue;
                        com.bytedance.sdk.component.e.a.c.c.a("db duplicate delete");
                        var35_23.remove((Object)var43_28);
                    }
                }
                var34_22.clear();
                var40_29 = var35_23.keySet().iterator();
                while (var40_29.hasNext()) {
                    var34_22.add(var35_23.get((Object)((String)var40_29.next())));
                }
            }
            var5_5 = var34_22;
            ** GOTO lbl71
        }
        do {
            block21 : {
                if (var16_13.hasNext()) {
                    var26_14 = (com.bytedance.sdk.component.e.a.d.a)var16_13.next();
                    for (String var30_17 : var15_12) {
                        if (!TextUtils.equals((CharSequence)var26_14.c(), (CharSequence)var30_17)) continue;
                        com.bytedance.sdk.component.e.a.c.c.a(" duplicate delete ");
                        var28_16 = true;
                        break block21;
                    }
                } else {
                    for (com.bytedance.sdk.component.e.a.d.a var24_19 : var5_5) {
                        var13_9.put((Object)var24_19.c(), (Object)var24_19);
                    }
                    var5_5.clear();
                    var18_20 = var13_9.keySet().iterator();
                    while (var18_20.hasNext()) {
                        var5_5.add(var13_9.get((Object)((String)var18_20.next())));
                    }
lbl71: // 3 sources:
                    if (var5_5 != null && !var5_5.isEmpty()) {
                        var20_30 = var5_5.iterator();
                        do {
                            if (!var20_30.hasNext()) {
                                // MONITOREXIT : var48_4
                                return var5_5;
                            }
                            var21_31 = (com.bytedance.sdk.component.e.a.d.a)var20_30.next();
                            this.c.offer((Object)var21_31.c());
                        } while (true);
                    }
                    var19_32 = new ArrayList();
                    // MONITOREXIT : var48_4
                    return var19_32;
                }
                var28_16 = false;
            }
            if (!var28_16) continue;
            var13_9.remove((Object)var26_14.c());
        } while (true);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(int n2, List<com.bytedance.sdk.component.e.a.d.a> list) {
        b b2 = this;
        synchronized (b2) {
            c c2;
            for (com.bytedance.sdk.component.e.a.d.a a2 : list) {
                this.c.remove((Object)a2.c());
            }
            d d2 = this.a;
            if (d2 != null) {
                d2.a(n2, list);
            }
            if ((c2 = this.b) == null) return;
            c2.a(n2, list);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(com.bytedance.sdk.component.e.a.d.a a2, int n2) {
        b b2 = this;
        synchronized (b2) {
            c c2;
            d d2;
            if (n2 != 5 && i.e().m().a(i.e().d()) && (d2 = this.a) != null && a2 != null) {
                d2.a(a2, n2);
            }
            if ((c2 = this.b) != null && a2 != null) {
                c2.a(a2, n2);
            }
            return;
        }
    }

    @Override
    public boolean a(int n2, boolean bl) {
        b b2 = this;
        synchronized (b2) {
            block6 : {
                if (this.a.a(n2, bl)) {
                    com.bytedance.sdk.component.e.a.c.c.c("memory meet");
                    com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.d.E(), 1);
                    return true;
                }
                if (n2 != 1 && n2 != 2) break block6;
                if (!this.b.a(n2, bl)) break block6;
                com.bytedance.sdk.component.e.a.c.c.c("db meet");
                com.bytedance.sdk.component.e.a.c.b.a(com.bytedance.sdk.component.e.a.b.d.d.F(), 1);
                return true;
            }
            return false;
            finally {
            }
        }
    }
}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Handler
 *  android.os.Handler$Callback
 *  android.os.HandlerThread
 *  android.os.Looper
 *  android.os.Message
 *  com.bytedance.sdk.component.e.a.b
 *  com.bytedance.sdk.component.e.a.b.b
 *  com.bytedance.sdk.component.e.a.b.c
 *  com.bytedance.sdk.component.e.a.b.c.a
 *  com.bytedance.sdk.component.e.a.b.c.b
 *  com.bytedance.sdk.component.e.a.b.d
 *  com.bytedance.sdk.component.e.a.d.a
 *  com.bytedance.sdk.component.e.a.d.b
 *  com.bytedance.sdk.component.e.a.e
 *  com.bytedance.sdk.component.e.a.e.e
 *  com.bytedance.sdk.component.e.a.f
 *  com.bytedance.sdk.component.e.a.h
 *  com.bytedance.sdk.component.e.a.i
 *  java.lang.Exception
 *  java.lang.InterruptedException
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Iterator
 *  java.util.List
 *  java.util.concurrent.Executor
 *  java.util.concurrent.PriorityBlockingQueue
 *  java.util.concurrent.TimeUnit
 *  java.util.concurrent.atomic.AtomicInteger
 *  java.util.concurrent.atomic.AtomicLong
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.bytedance.sdk.component.e.a.b.c;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.bytedance.sdk.component.e.a.b.c.a;
import com.bytedance.sdk.component.e.a.b.c.b;
import com.bytedance.sdk.component.e.a.b.d;
import com.bytedance.sdk.component.e.a.e;
import com.bytedance.sdk.component.e.a.f;
import com.bytedance.sdk.component.e.a.h;
import com.bytedance.sdk.component.e.a.i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import org.json.JSONObject;

public class c
extends HandlerThread
implements Handler.Callback {
    private static int q = 10;
    private static int r = 200;
    protected com.bytedance.sdk.component.e.a.a.d a;
    private volatile boolean b = true;
    private final Object c = new Object();
    private com.bytedance.sdk.component.e.a.b.c d;
    private final PriorityBlockingQueue<com.bytedance.sdk.component.e.a.d.a> e;
    private volatile int f;
    private volatile long g = 0L;
    private volatile long h = 0L;
    private final AtomicInteger i = new AtomicInteger(0);
    private final long j = 5000L;
    private final long k = 5000000000L;
    private final AtomicInteger l = new AtomicInteger(0);
    private volatile Handler m;
    private final List<com.bytedance.sdk.component.e.a.d.a> n = new ArrayList();
    private final AtomicInteger o = new AtomicInteger(0);
    private final AtomicInteger p = new AtomicInteger(0);
    private final int s = 1;
    private final int t = 2;
    private final int u = 3;

    public c(PriorityBlockingQueue<com.bytedance.sdk.component.e.a.d.a> priorityBlockingQueue) {
        super("csj_log");
        this.e = priorityBlockingQueue;
        this.a = new com.bytedance.sdk.component.e.a.a.b();
    }

    public static void a(int n2) {
        q = n2;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("config size=");
        stringBuilder.append(n2);
        com.bytedance.sdk.component.e.a.c.c.b("PADLT", stringBuilder.toString());
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    private void a(int var1_1, List<com.bytedance.sdk.component.e.a.d.a> var2_2, long var3_3) {
        block21 : {
            block20 : {
                var16_5 = var5_4 = this.c;
                // MONITORENTER : var16_5
                if (var2_2 == null) {
                    // MONITOREXIT : var16_5
                    return;
                }
                if (this.m == null) {
                    return;
                }
                com.bytedance.sdk.component.e.a.c.a.a(var1_1, var2_2, var3_3);
                this.a.a(var1_1, var2_2);
                var7_6 = i.e().m();
                if (var7_6 != null && (var8_7 = var7_6.m()) != null) {
                    var8_7.a(var1_1, var2_2);
                }
                if (var1_1 == -2) break block20;
                if (var1_1 == -1) ** GOTO lbl-1000
                if (var1_1 != 0) {
                    ** if (var1_1 == 200) goto lbl-1000
lbl-1000: // 1 sources:
                    {
                        if (var1_1 == 509) {
                            d.a.b = true;
                            d.a.c = false;
                            com.bytedance.sdk.component.e.a.c.c.a((String)"-----------------  server busy start---------------- ");
                            if (this.m.hasMessages((int)2)) {
                                com.bytedance.sdk.component.e.a.c.c.a((String)"already server busy message");
                                // MONITOREXIT : var16_5
                                return;
                            } else {
                                ** GOTO lbl25
                            }
lbl25: // 2 sources:
                            if (System.currentTimeMillis() - this.g < 30000L) {
                                com.bytedance.sdk.component.e.a.c.c.a((String)"already server busy\uff0ctoo short");
                                // MONITOREXIT : var16_5
                                return;
                            } else {
                                ** GOTO lbl29
                            }
lbl29: // 2 sources:
                            this.g = System.currentTimeMillis();
                            com.bytedance.sdk.component.e.a.c.c.a((String)"-----------------  server busy send---------------- ");
                            if (this.m.hasMessages((int)3)) {
                                this.m.removeMessages((int)3);
                            } else {
                                ** GOTO lbl33
                            }
lbl33: // 3 sources:
                            this.a((int)2, (long)30000L);
                        } else {
                            ** GOTO lbl34
                        }
lbl34: // 3 sources:
                        ** GOTO lbl66
                    }
                }
                break block20;
lbl-1000: // 2 sources:
                {
                    if (d.a.b || d.a.c) {
                        d.a.b = false;
                        d.a.c = false;
                        if (this.m.hasMessages(2)) {
                            this.m.removeMessages(2);
                        }
                        if (this.m.hasMessages(3)) {
                            this.m.removeMessages(3);
                        }
                        this.h = 0L;
                        this.g = 0L;
                        this.o.set(0);
                        this.p.set(0);
                        com.bytedance.sdk.component.e.a.c.c.a("--dispatchResult flush--");
                        com.bytedance.sdk.component.e.a.c.b.a(d.d.L(), 1);
                        this.c(2);
                    }
                }
                break block21;
            }
            d.a.b = false;
            d.a.c = true;
            if (this.m.hasMessages(3)) {
                com.bytedance.sdk.component.e.a.c.c.a("already routine error message");
                // MONITOREXIT : var16_5
                return;
            }
            if (System.currentTimeMillis() - this.h < 15000L) {
                com.bytedance.sdk.component.e.a.c.c.a("already routine error,too short");
                // MONITOREXIT : var16_5
                return;
            }
            this.h = System.currentTimeMillis();
            if (this.m.hasMessages(2)) {
                this.m.removeMessages(2);
            }
            this.a(3, 15000L);
        }
        if (this.f == 2) {
            com.bytedance.sdk.component.e.a.c.c.a("send notify");
            this.c.notify();
        }
        // MONITOREXIT : var16_5
        var9_8 = new StringBuilder();
        var9_8.append("upload thread reuse or close: ");
        var9_8.append(this.b);
        var9_8.append(" queue:");
        var9_8.append(this.e.size());
        var9_8.append(" ");
        var9_8.append(this.f);
        com.bytedance.sdk.component.e.a.c.c.b(var9_8.toString());
    }

    private void a(b b2, List<com.bytedance.sdk.component.e.a.d.a> list) {
        if (b2 != null && b2.a) {
            List list2 = com.bytedance.sdk.component.e.a.b.a();
            if (list != null && list2 != null && list2.size() != 0) {
                for (com.bytedance.sdk.component.e.a.d.a a2 : list) {
                    if (a2.e() != 1) continue;
                    String string = com.bytedance.sdk.component.e.a.c.a.a(a2);
                    String string2 = com.bytedance.sdk.component.e.a.c.a.e(a2);
                    for (e e2 : list2) {
                        if (e2 == null) continue;
                        e2.a(string, string2);
                    }
                }
            }
        }
    }

    private void a(com.bytedance.sdk.component.e.a.d.a a2) {
        this.i.set(0);
        this.f = d.a.b ? 5 : (d.a.c ? 7 : 4);
        com.bytedance.sdk.component.e.a.c.b.a(d.d.U(), 1);
        this.a.a(a2, this.f);
        com.bytedance.sdk.component.e.a.c.a.g(a2);
    }

    private void a(com.bytedance.sdk.component.e.a.d.a a2, int n2) {
        this.i.set(0);
        com.bytedance.sdk.component.e.a.c.c.a("handleThreadMessage()");
        if (n2 == 0) {
            this.f = ((com.bytedance.sdk.component.e.a.d.b)a2).j();
            if (this.f != 6) {
                com.bytedance.sdk.component.e.a.c.b.a(d.d.N(), 1);
                this.b(a2);
                return;
            }
        } else {
            com.bytedance.sdk.component.e.a.d.b b2 = (com.bytedance.sdk.component.e.a.d.b)a2;
            if (b2.j() == 1) {
                this.f = 1;
                this.b(a2);
                return;
            }
            if (b2.j() == 2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("before size:");
                stringBuilder.append(n2);
                com.bytedance.sdk.component.e.a.c.c.a(stringBuilder.toString());
                this.f();
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("after size :");
                stringBuilder2.append(n2);
                com.bytedance.sdk.component.e.a.c.c.a(stringBuilder2.toString());
                this.f = 2;
                this.b(a2);
            }
        }
    }

    private void a(String string) {
        if (this.m.hasMessages(11)) {
            this.m.removeMessages(11);
        }
        if (this.n.size() != 0) {
            ArrayList arrayList = new ArrayList(this.n);
            this.n.clear();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("before_");
            stringBuilder.append(string);
            this.a((List<com.bytedance.sdk.component.e.a.d.a>)arrayList, false, stringBuilder.toString());
            this.i();
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("applog batch reporting size = ");
            stringBuilder2.append(arrayList.size());
            com.bytedance.sdk.component.e.a.c.c.c("PADLT", stringBuilder2.toString());
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ensureUploadOptBatch empty\uff1a");
        stringBuilder.append(string);
        com.bytedance.sdk.component.e.a.c.c.a(stringBuilder.toString());
    }

    private void a(List<com.bytedance.sdk.component.e.a.d.a> list) {
        if (list.size() != 0) {
            com.bytedance.sdk.component.e.a.c.a.a(list, this.e.size());
            if (list.size() <= 1 && !com.bytedance.sdk.component.e.a.c.a.b()) {
                com.bytedance.sdk.component.e.a.d.a a2 = (com.bytedance.sdk.component.e.a.d.a)list.get(0);
                if (a2 != null) {
                    if (a2.e() == 1) {
                        this.a(list, "highPriority");
                        com.bytedance.sdk.component.e.a.c.c.b("PADLT", "Single high priority \uff08 applog \uff09");
                        return;
                    }
                    if (a2.d() == 0 && a2.e() == 2) {
                        if (a2.b() == 3) {
                            this.a(list, "version_v3");
                            return;
                        }
                        this.b(list);
                        return;
                    }
                    if (a2.d() == 1) {
                        com.bytedance.sdk.component.e.a.c.c.b("PADLT", "Stats batch report \uff08 stats \uff09");
                        this.a(list, "stats");
                        return;
                    }
                    if (a2.d() == 3) {
                        this.a(list, "adType_v3");
                        return;
                    }
                    if (a2.d() == 2) {
                        com.bytedance.sdk.component.e.a.c.c.b("PADLT", "Single high priority \uff08 stats \uff09");
                        this.a(list, "other");
                        return;
                    }
                    com.bytedance.sdk.component.e.a.c.c.a("upload adLogEvent adType error");
                    return;
                }
                com.bytedance.sdk.component.e.a.c.c.a("upload adLogEvent is null");
                return;
            }
            com.bytedance.sdk.component.e.a.c.c.b("PADLT", "Batch report\uff08 local or stats \uff09");
            this.a(list, "batchRead");
            return;
        }
        this.h();
        com.bytedance.sdk.component.e.a.c.c.a("upload list is empty");
    }

    private void a(List<com.bytedance.sdk.component.e.a.d.a> list, String string) {
        this.a(string);
        this.a(list, false, string);
        this.i();
    }

    private void a(final List<com.bytedance.sdk.component.e.a.d.a> list, final boolean bl, final long l2) {
        f f2 = i.e().m();
        if (f2 != null) {
            Executor executor = f2.f();
            if (((com.bytedance.sdk.component.e.a.d.a)list.get(0)).e() == 1) {
                executor = f2.e();
            }
            if (executor == null) {
                return;
            }
            this.l.incrementAndGet();
            com.bytedance.sdk.component.e.a.e.e e2 = new com.bytedance.sdk.component.e.a.e.e("csj_log_upload"){

                public void run() {
                    c c2 = c.this;
                    c2.a((List<com.bytedance.sdk.component.e.a.d.a>)list, bl, l2, c2.f);
                }
            };
            executor.execute((Runnable)e2);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(List<com.bytedance.sdk.component.e.a.d.a> list, boolean bl, long l2, int n2) {
        b b2;
        block7 : {
            try {
                com.bytedance.sdk.component.e.a.d.a a2 = (com.bytedance.sdk.component.e.a.d.a)list.get(0);
                com.bytedance.sdk.component.e.a.c.b.a(d.d.ad(), 1);
                if (a2.d() == 0) {
                    b2 = i.c().a(list);
                    this.a(b2, list);
                    if (b2 != null) {
                        com.bytedance.sdk.component.e.a.c.a.a(list, b2.d);
                    }
                    break block7;
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONArray jSONArray = new JSONArray();
                    Iterator iterator = list.iterator();
                    while (iterator.hasNext()) {
                        jSONArray.put((Object)((com.bytedance.sdk.component.e.a.d.a)iterator.next()).g());
                    }
                    jSONObject.put("stats_list", (Object)jSONArray);
                }
                catch (Exception exception) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("json exception:");
                    stringBuilder.append(exception.getMessage());
                    com.bytedance.sdk.component.e.a.c.c.d(stringBuilder.toString());
                }
                b2 = i.c().a(jSONObject);
            }
            catch (Throwable throwable) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("inner exception:");
                stringBuilder.append(throwable.getMessage());
                com.bytedance.sdk.component.e.a.c.c.d(stringBuilder.toString());
                com.bytedance.sdk.component.e.a.c.b.a(d.d.K(), 1);
                this.l.decrementAndGet();
                return;
            }
        }
        b b3 = b2;
        this.l.decrementAndGet();
        this.a(bl, b3, list, l2);
    }

    private void a(List<com.bytedance.sdk.component.e.a.d.a> list, boolean bl, String string) {
        com.bytedance.sdk.component.e.a.b.c c2;
        long l2 = System.currentTimeMillis();
        com.bytedance.sdk.component.e.a.c.a.a(list, this.f, string);
        this.d = c2 = i.e().f();
        if (c2 != null) {
            this.b(list, bl, l2);
            return;
        }
        this.a(list, bl, l2);
    }

    private void a(boolean bl, b b2, List<com.bytedance.sdk.component.e.a.d.a> list, long l2) {
        if (!bl && b2 != null) {
            int n2 = b2.b;
            boolean bl2 = b2.e;
            int n3 = -2;
            if (bl2) {
                n2 = -1;
            } else if (n2 < 0) {
                n2 = -2;
            }
            if (n2 == 510 || n2 == 511) {
                n2 = -2;
            }
            if (b2.a || (n2 < 500 || n2 >= 509) && n2 <= 513) {
                n3 = n2;
            }
            if (list != null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("preprocessResult code is ");
                stringBuilder.append(n3);
                stringBuilder.append(" sz:");
                stringBuilder.append(list.size());
                stringBuilder.append("  count:");
                stringBuilder.append(this.l.get());
                com.bytedance.sdk.component.e.a.c.c.a(stringBuilder.toString());
            }
            this.a(n3, list, l2);
        }
    }

    private void b() {
        com.bytedance.sdk.component.e.a.c.c.a("sendServerBusyOrRoutineErrorRetryMessage");
        this.c();
        com.bytedance.sdk.component.e.a.c.b.a(d.d.I(), 1);
        this.c(1);
    }

    public static void b(int n2) {
        r = n2;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("applog_interval=");
        stringBuilder.append(n2);
        com.bytedance.sdk.component.e.a.c.c.b("PADLT", stringBuilder.toString());
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void b(com.bytedance.sdk.component.e.a.d.a a2) {
        boolean bl;
        boolean bl2 = this.g();
        int n2 = 0;
        if (bl2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("upload cancel:");
            stringBuilder.append(com.bytedance.sdk.component.e.a.c.a.a(this.f));
            com.bytedance.sdk.component.e.a.c.c.c(stringBuilder.toString());
            com.bytedance.sdk.component.e.a.c.b.a(d.d.l(), 1);
            if (this.e.size() != 0) return;
            if (!this.m.hasMessages(2)) {
                d.a.b = false;
                this.h = 0L;
                this.g = 0L;
                this.o.set(0);
                this.p.set(0);
                n2 = 0;
            } else {
                this.a(false);
                return;
            }
        }
        do {
            bl = this.a(this.f, d.a.b);
            com.bytedance.sdk.component.e.a.c.a.a(bl, this.f, a2);
            com.bytedance.sdk.component.e.a.c.b.a(d.d.m(), 1);
            if (bl) {
                List<com.bytedance.sdk.component.e.a.d.a> list = this.a.a(this.f, -1, null);
                if (list != null) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("upload size=");
                    stringBuilder.append(list.size());
                    stringBuilder.append("  times=");
                    stringBuilder.append(n2);
                    com.bytedance.sdk.component.e.a.c.c.c(stringBuilder.toString());
                    this.a(list);
                } else {
                    com.bytedance.sdk.component.e.a.c.c.b("no need upload");
                    this.h();
                }
            } else {
                this.h();
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("times=");
            stringBuilder.append(++n2);
            com.bytedance.sdk.component.e.a.c.c.b(stringBuilder.toString());
        } while (bl && n2 <= 6);
    }

    private void b(List<com.bytedance.sdk.component.e.a.d.a> list) {
        this.n.addAll(list);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("a batch applog generation cur=");
        stringBuilder.append(this.n.size());
        com.bytedance.sdk.component.e.a.c.c.b("PADLT", stringBuilder.toString());
        f f2 = i.e().m();
        if (f2 != null && f2.m() != null) {
            q = f2.m().b();
        }
        if (this.n.size() >= q) {
            if (this.m.hasMessages(11)) {
                this.m.removeMessages(11);
            }
            ArrayList arrayList = new ArrayList(this.n);
            this.n.clear();
            this.a((List<com.bytedance.sdk.component.e.a.d.a>)arrayList, false, "max_size_dispatch");
            this.i();
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("batch applog report ( size ) ");
            stringBuilder2.append(q);
            com.bytedance.sdk.component.e.a.c.c.b("PADLT", stringBuilder2.toString());
            return;
        }
        if (this.e.size() == 0) {
            this.a(false);
            if (this.m.hasMessages(11)) {
                this.m.removeMessages(11);
            }
            if (this.m.hasMessages(1)) {
                this.m.removeMessages(1);
            }
            long l2 = r;
            if (f2 != null && f2.m() != null) {
                l2 = f2.m().a();
            }
            this.m.sendEmptyMessageDelayed(11, l2);
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("batch applog report delay ( time )");
            stringBuilder3.append(l2);
            com.bytedance.sdk.component.e.a.c.c.b("PADLT", stringBuilder3.toString());
            return;
        }
        StringBuilder stringBuilder4 = new StringBuilder();
        stringBuilder4.append("uploadBatchOptimize nothing\uff1a");
        stringBuilder4.append(this.e.size());
        stringBuilder4.append("  ");
        stringBuilder4.append(this.b);
        com.bytedance.sdk.component.e.a.c.c.a(stringBuilder4.toString());
    }

    private void b(List<com.bytedance.sdk.component.e.a.d.a> list, final boolean bl, final long l2) {
        this.l.incrementAndGet();
        com.bytedance.sdk.component.e.a.c.b.a(d.d.ad(), 1);
        try {
            this.d.a(list, new com.bytedance.sdk.component.e.a.b.b(){

                /*
                 * Enabled force condition propagation
                 * Lifted jumps to return sites
                 */
                public void a(List<a> list) {
                    c.this.l.decrementAndGet();
                    if (list == null) return;
                    if (list.size() == 0) return;
                    int n2 = list.size();
                    for (int i2 = 0; i2 < n2; ++i2) {
                        a a2;
                        try {
                            a2 = (a)list.get(i2);
                            if (a2 == null) continue;
                        }
                        catch (Exception exception) {
                            exception.printStackTrace();
                            return;
                        }
                        b b2 = a2.a();
                        List list2 = a2.b();
                        c.this.a(bl, b2, (List<com.bytedance.sdk.component.e.a.d.a>)list2, l2);
                    }
                }
            });
            return;
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("outer exception\uff1a");
            stringBuilder.append(exception.getMessage());
            com.bytedance.sdk.component.e.a.c.c.d(stringBuilder.toString());
            com.bytedance.sdk.component.e.a.c.b.a(d.d.K(), 1);
            this.l.decrementAndGet();
            return;
        }
    }

    private void c() {
        if (!this.isAlive()) {
            com.bytedance.sdk.component.e.a.c.c.a("th dead");
            d.a.d();
            return;
        }
        if (!this.a()) {
            com.bytedance.sdk.component.e.a.c.c.a("monitor  mLogThread ");
            this.c(6);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void d() {
        do {
            int n2;
            block7 : {
                if (!this.a()) {
                    return;
                }
                try {
                    com.bytedance.sdk.component.e.a.c.b.a(d.d.h(), 1);
                    com.bytedance.sdk.component.e.a.d.a a2 = (com.bytedance.sdk.component.e.a.d.a)this.e.poll(60000L, TimeUnit.MILLISECONDS);
                    int n3 = this.e.size();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("poll size:");
                    stringBuilder.append(n3);
                    com.bytedance.sdk.component.e.a.c.c.a(stringBuilder.toString());
                    if (a2 instanceof com.bytedance.sdk.component.e.a.d.b) {
                        this.a(a2, n3);
                        continue;
                    }
                    if (a2 == null) {
                        n2 = this.i.incrementAndGet();
                        com.bytedance.sdk.component.e.a.c.b.a(d.d.O(), 1);
                        if (this.d(n2)) {
                            this.e();
                            return;
                        }
                        break block7;
                    }
                    this.a(a2);
                    this.b(a2);
                }
                catch (Throwable throwable) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("run exception:");
                    stringBuilder.append(throwable.getMessage());
                    com.bytedance.sdk.component.e.a.c.c.d(stringBuilder.toString());
                    com.bytedance.sdk.component.e.a.c.b.a(d.d.K(), 1);
                }
                continue;
            }
            if (n2 >= 4) continue;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("timeoutCount:");
            stringBuilder.append(n2);
            com.bytedance.sdk.component.e.a.c.c.a(stringBuilder.toString());
            this.f = 1;
            this.b((com.bytedance.sdk.component.e.a.d.a)null);
        } while (true);
    }

    private boolean d(int n2) {
        return n2 >= 4 && this.l.get() == 0 && !d.a.b && !d.a.c;
    }

    private void e() {
        com.bytedance.sdk.component.e.a.c.b.a(d.d.v(), 1);
        this.a(false);
        d.a.c();
        com.bytedance.sdk.component.e.a.c.c.c("exit log thread");
    }

    private void e(int n2) {
        if (!this.a()) {
            if (this.m == null) {
                return;
            }
            com.bytedance.sdk.component.e.a.c.b.a(d.d.c(), 1);
            if (!this.m.hasMessages(1)) {
                if (n2 == 1) {
                    com.bytedance.sdk.component.e.a.c.b.a(d.d.f(), 1);
                } else if (n2 == 2) {
                    com.bytedance.sdk.component.e.a.c.b.a(d.d.d(), 1);
                } else if (n2 == 3) {
                    com.bytedance.sdk.component.e.a.c.b.a(d.d.e(), 1);
                }
                this.m.sendEmptyMessage(1);
                return;
            }
        } else {
            com.bytedance.sdk.component.e.a.c.b.a(d.d.a(), 1);
        }
    }

    private void f() {
        if (this.e.size() >= 100) {
            for (int i2 = 0; i2 < 100; ++i2) {
                com.bytedance.sdk.component.e.a.d.a a2 = (com.bytedance.sdk.component.e.a.d.a)this.e.poll();
                if (a2 instanceof com.bytedance.sdk.component.e.a.d.b) {
                    com.bytedance.sdk.component.e.a.c.c.a("ignore tm");
                    continue;
                }
                if (a2 != null) {
                    this.a(a2);
                    continue;
                }
                com.bytedance.sdk.component.e.a.c.c.d("event == null");
            }
        }
    }

    private boolean g() {
        return d.a.b && (this.f == 4 || this.f == 7 || this.f == 6 || this.f == 5 || this.f == 2);
    }

    private void h() {
        try {
            if (this.e.size() == 0 && this.m.hasMessages(11) && this.a()) {
                this.a(false);
                return;
            }
        }
        catch (Exception exception) {
            com.bytedance.sdk.component.e.a.c.c.d(exception.getMessage());
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    private void i() {
        if (this.m.hasMessages(11)) {
            this.h();
        } else {
            this.e(1);
        }
        var1_1 = new StringBuilder();
        var1_1.append("afterUpload message:");
        var1_1.append(this.f);
        com.bytedance.sdk.component.e.a.c.c.a(var1_1.toString());
        com.bytedance.sdk.component.e.a.c.b.a(d.d.b(), 1);
        if (this.f != 2) return;
        com.bytedance.sdk.component.e.a.c.b.a(d.d.g(), 1);
        var22_3 = var4_2 = this.c;
        // MONITORENTER : var22_3
        var10_4 = System.nanoTime();
        this.c.wait(5000L);
        var12_5 = System.nanoTime() - var10_4;
        var14_6 = new StringBuilder();
        var14_6.append("afterUpload delta:");
        var14_6.append(var12_5);
        var14_6.append(" start:");
        var14_6.append(var10_4);
        var14_6.append(" condition:");
        var20_7 = d.a.b || d.a.c;
        var14_6.append(var20_7);
        com.bytedance.sdk.component.e.a.c.c.a(var14_6.toString());
        if (var12_5 >= 5000000000L || 5000000000L - var12_5 < 50000000L) ** GOTO lbl39
        try {
            if (!d.a.b && !d.a.c) {
                com.bytedance.sdk.component.e.a.c.c.c("afterUpload meet notifyRunOnce again");
                com.bytedance.sdk.component.e.a.c.b.a(d.d.J(), 1);
                this.c(2);
                return;
            }
            com.bytedance.sdk.component.e.a.c.b.a(d.d.k(), 1);
            com.bytedance.sdk.component.e.a.c.c.d("afterUpload wait serverBusy");
            // MONITOREXIT : var22_3
            return;
lbl39: // 1 sources:
            com.bytedance.sdk.component.e.a.c.c.d("afterUpload wait timeout");
            com.bytedance.sdk.component.e.a.c.b.a(d.d.j(), 1);
            // MONITOREXIT : var22_3
            return;
        }
        catch (InterruptedException var5_8) {
            var6_9 = new StringBuilder();
            var6_9.append("wait exception:");
            var6_9.append(var5_8.getMessage());
            com.bytedance.sdk.component.e.a.c.c.d(var6_9.toString());
        }
        return;
    }

    public void a(int n2, long l2) {
        if (this.m == null) {
            com.bytedance.sdk.component.e.a.c.c.d("mHandler == null");
            return;
        }
        Message message = Message.obtain();
        message.what = n2;
        if (n2 == 2) {
            int n3 = this.o.incrementAndGet();
            long l3 = l2 * (long)(1 + (n3 - 1) % 4);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("sendMonitorMessage:");
            stringBuilder.append(n2);
            stringBuilder.append("  busy:");
            stringBuilder.append(n3);
            stringBuilder.append("  l:");
            stringBuilder.append(l3);
            com.bytedance.sdk.component.e.a.c.c.a(stringBuilder.toString());
            this.m.sendMessageDelayed(message, l3);
            return;
        }
        if (n2 == 3) {
            int n4 = this.p.incrementAndGet();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("sendMonitorMessage:");
            stringBuilder.append(n2);
            stringBuilder.append("  error:");
            stringBuilder.append(n4);
            com.bytedance.sdk.component.e.a.c.c.a(stringBuilder.toString());
            this.m.sendMessageDelayed(message, l2 * (long)(1 + (n4 - 1) % 4));
            return;
        }
        com.bytedance.sdk.component.e.a.c.c.d("sendMonitorMessage error state");
    }

    public void a(com.bytedance.sdk.component.e.a.d.a a2, boolean bl) {
        if (a2 == null) {
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ignore result : ");
        stringBuilder.append(bl);
        stringBuilder.append(":");
        stringBuilder.append(this.b);
        stringBuilder.append(" adType: ");
        stringBuilder.append((int)a2.d());
        com.bytedance.sdk.component.e.a.c.c.a(stringBuilder.toString());
        if (bl) {
            if (this.m != null) {
                ArrayList arrayList = new ArrayList(1);
                arrayList.add((Object)a2);
                this.a((List<com.bytedance.sdk.component.e.a.d.a>)arrayList, true, "ignore_result_dispatch");
                return;
            }
            com.bytedance.sdk.component.e.a.c.c.d("handler is null\uff0cignore is true");
            return;
        }
        this.e.add((Object)a2);
        this.e(2);
    }

    public void a(boolean bl) {
        this.b = bl;
    }

    public boolean a() {
        return this.b;
    }

    public boolean a(int n2, boolean bl) {
        f f2 = i.e().m();
        if (f2 != null && f2.a(i.e().d())) {
            return this.a.a(n2, bl);
        }
        com.bytedance.sdk.component.e.a.c.c.d("AdThread NET IS NOT AVAILABLE!!!");
        return false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void c(int n2) {
        boolean bl = this.a(n2, d.a.b);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("notify flush : ");
        stringBuilder.append(bl);
        stringBuilder.append(" ");
        stringBuilder.append(n2);
        com.bytedance.sdk.component.e.a.c.c.c(stringBuilder.toString());
        if (n2 != 6 && !bl) return;
        try {
            com.bytedance.sdk.component.e.a.d.b b2 = new com.bytedance.sdk.component.e.a.d.b();
            b2.a(n2);
            this.e.add((Object)b2);
            this.e(3);
            return;
        }
        catch (Throwable throwable) {
            com.bytedance.sdk.component.e.a.c.c.d(throwable.getMessage());
        }
    }

    public boolean handleMessage(Message message) {
        int n2 = message.what;
        if (n2 != 1) {
            if (n2 != 2 && n2 != 3) {
                if (n2 != 11) {
                    return true;
                }
                com.bytedance.sdk.component.e.a.c.c.a("opt upload");
                ArrayList arrayList = new ArrayList(this.n);
                this.n.clear();
                this.a((List<com.bytedance.sdk.component.e.a.d.a>)arrayList, false, "timeout_dispatch");
                this.i();
                return true;
            }
            com.bytedance.sdk.component.e.a.c.c.a("-----------------server busy handleMessage---------------- ");
            this.b();
            return true;
        }
        try {
            com.bytedance.sdk.component.e.a.c.c.a("HANDLER_MESSAGE_INIT");
            com.bytedance.sdk.component.e.a.c.b.a(d.d.i(), 1);
            this.a(true);
            this.d();
            return true;
        }
        catch (Throwable throwable) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("error:");
            stringBuilder.append(throwable.getMessage());
            com.bytedance.sdk.component.e.a.c.c.d(stringBuilder.toString());
            return true;
        }
    }

    protected void onLooperPrepared() {
        super.onLooperPrepared();
        this.m = new Handler(this.getLooper(), (Handler.Callback)this);
        d.a.a(this.m);
        this.m.sendEmptyMessage(1);
        com.bytedance.sdk.component.e.a.c.c.a("onLooperPrepared");
    }

}


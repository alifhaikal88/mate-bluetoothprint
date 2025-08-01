/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.os.HandlerThread
 *  android.os.Looper
 *  android.os.Message
 *  android.util.Log
 *  com.mbridge.msdk.e.a
 *  com.mbridge.msdk.e.c
 *  com.mbridge.msdk.e.d
 *  java.lang.Exception
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.concurrent.atomic.AtomicInteger
 *  org.json.JSONObject
 */
package com.mbridge.msdk.e;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.mbridge.msdk.e.c;
import com.mbridge.msdk.e.d;
import com.mbridge.msdk.e.e;
import com.mbridge.msdk.e.i;
import com.mbridge.msdk.e.k;
import com.mbridge.msdk.e.m;
import com.mbridge.msdk.e.n;
import com.mbridge.msdk.e.q;
import com.mbridge.msdk.e.s;
import com.mbridge.msdk.e.y;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

final class r {
    private final c a;
    private final int b;
    private final int c;
    private final int d;
    private final k e;
    private Handler f;
    private boolean g = true;
    private final AtomicInteger h = new AtomicInteger(0);
    private volatile boolean i = false;
    private volatile boolean j = false;
    private final AtomicInteger k = new AtomicInteger(0);
    private final Object l = new Object();

    public r(k k2) {
        this.a = k2.f();
        this.b = k2.k();
        this.c = k2.l();
        this.d = k2.m();
        this.e = k2;
    }

    static /* synthetic */ void a(r r2, List list) {
        if (y.a(list)) {
            return;
        }
        r2.a.b(list);
    }

    static /* synthetic */ void b(r r2) {
        int n2 = r2.a.b();
        if (com.mbridge.msdk.e.a.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("\u5220\u9664\u65e0\u6548\u6570\u636e\u7684\u6570\u91cf = ");
            stringBuilder.append(n2);
            stringBuilder.append(" \u5f53\u524d\u5269\u4f59\u4e8b\u4ef6\u6570 = ");
            stringBuilder.append(r2.k.get());
            stringBuilder.append(" \u6570\u636e\u5e93\u4e2d\u5269\u4f59\u4e8b\u4ef6\u6570 = ");
            stringBuilder.append(r2.a.a());
            Log.d((String)"TrackManager", (String)stringBuilder.toString());
        }
    }

    static /* synthetic */ void b(r r2, List list) {
        if (y.a(list)) {
            return;
        }
        Iterator iterator = list.iterator();
        int n2 = 0;
        while (iterator.hasNext()) {
            i i2 = (i)iterator.next();
            if (y.a(i2)) continue;
            boolean bl = !i2.b() && i2.d() >= r2.d;
            boolean bl2 = !i2.a() && i2.g() < System.currentTimeMillis();
            if (!bl && !bl2) {
                i2.a(1 + i2.d());
                i2.b(3);
                ++n2;
                continue;
            }
            i2.b(-1);
        }
        r2.a.c(list);
        AtomicInteger atomicInteger = r2.k;
        atomicInteger.set(n2 + atomicInteger.get());
    }

    static /* synthetic */ void e(r r2) {
        List list = r2.a.a(r2.b);
        if (y.a(list)) {
            if (com.mbridge.msdk.e.a.a) {
                Log.d((String)"TrackManager", (String)"report: \u6ca1\u6709\u53ef\u4ee5\u4e0a\u62a5\u7684\u6570\u636e");
                return;
            }
        } else {
            boolean bl;
            block11 : {
                r2.a.a(list);
                AtomicInteger atomicInteger = r2.k;
                atomicInteger.set(atomicInteger.get() - list.size());
                if (com.mbridge.msdk.e.a.a) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("report: \u4e0a\u62a5\u7684\u6570\u91cf = ");
                    stringBuilder.append(list.size());
                    stringBuilder.append(" \u5f53\u524d\u5269\u4f59\u4e8b\u4ef6\u6570 = ");
                    stringBuilder.append(r2.k.get());
                    stringBuilder.append(" \u6570\u636e\u5e93\u4e2d\u5269\u4f59\u4e8b\u4ef6\u6570 = ");
                    stringBuilder.append(r2.a.a());
                    Log.d((String)"TrackManager", (String)stringBuilder.toString());
                }
                try {
                    bl = r2.e.o();
                }
                catch (IllegalStateException illegalStateException) {
                    boolean bl2 = com.mbridge.msdk.e.a.a;
                    bl = false;
                    if (!bl2) break block11;
                    Log.e((String)"TrackManager", (String)"report environment check failed ", (Throwable)illegalStateException);
                }
            }
            if (!bl) {
                if (com.mbridge.msdk.e.a.a) {
                    Log.e((String)"TrackManager", (String)"report \u5931\u8d25\uff0c\u8bf7\u68c0\u67e5 TrackConfig \u914d\u7f6e\u662f\u5426\u6b63\u786e");
                    return;
                }
            } else {
                HashMap hashMap;
                n n2;
                block12 : {
                    n2 = r2.e.p();
                    n2.a(new a(r2.f, r2));
                    hashMap = new HashMap();
                    try {
                        hashMap = r2.e.i().a(r2.e.j(), list, r2.e.e());
                    }
                    catch (Exception exception) {
                        if (!com.mbridge.msdk.e.a.a) break block12;
                        Log.e((String)"TrackManager", (String)"report decorate request params failed ", (Throwable)exception);
                    }
                }
                n2.a(new s((List<i>)list), (Map<String, String>)hashMap, y.b((List<i>)list));
            }
        }
    }

    public final void a() {
        HandlerThread handlerThread = new HandlerThread("report_timer");
        handlerThread.start();
        b b2 = new b(handlerThread.getLooper(), this);
        this.f = b2;
        b2.sendMessageDelayed(Message.obtain((Handler)b2, (int)5), 5000L);
        Handler handler = this.f;
        handler.sendMessageDelayed(Message.obtain((Handler)handler, (int)1), (long)this.c);
        this.g = false;
    }

    public final void a(e e2) {
        Handler handler = this.f;
        handler.sendMessage(Message.obtain((Handler)handler, (int)6, (Object)e2));
    }

    public final void b() {
        this.f.removeMessages(1);
        Handler handler = this.f;
        handler.sendMessage(Message.obtain((Handler)handler, (int)7));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void c() {
        Object object;
        Object object2 = object = this.l;
        synchronized (object2) {
            if (!this.i) {
                this.i = true;
                this.a.c();
            }
            if (!this.j) {
                this.j = true;
                this.k.set(this.a.a());
            }
            return;
        }
    }

    protected final boolean d() {
        return this.k.get() >= this.b;
    }

    final boolean e() {
        return this.g;
    }

    private static final class a
    implements q {
        private final Handler a;
        private final r b;

        public a(Handler handler, r r2) {
            this.a = handler;
            this.b = r2;
        }

        @Override
        public final void a(s s2) {
            r.a(this.b, s2.a());
            this.b.h.set(0);
            Handler handler = this.a;
            handler.sendMessage(Message.obtain((Handler)handler, (int)2));
            if (com.mbridge.msdk.e.a.a) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("report success ");
                stringBuilder.append(s2.a().size());
                stringBuilder.append(" \u5269\u4f59\u4e8b\u4ef6\u6570\uff1a");
                stringBuilder.append(this.b.k.get());
                stringBuilder.append(" \u4e2a\uff0c\u6570\u636e\u5e93\u8bb0\u5f55\u6570\uff1a");
                stringBuilder.append(this.b.a.a());
                stringBuilder.append(" \u4e2a");
                Log.d((String)"TrackManager", (String)stringBuilder.toString());
            }
        }

        @Override
        public final void a(s s2, int n2, String string2) {
            r.b(this.b, s2.a());
            int n3 = this.b.h.getAndIncrement();
            Handler handler = this.a;
            handler.sendMessageDelayed(Message.obtain((Handler)handler, (int)3), 1000L * (long)n3);
            if (com.mbridge.msdk.e.a.a) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("report failed ");
                stringBuilder.append(s2.a().size());
                stringBuilder.append(" \u5269\u4f59\u4e8b\u4ef6\u6570\uff1a");
                stringBuilder.append(this.b.k.get());
                stringBuilder.append(" \u4e2a\uff0c\u6570\u636e\u5e93\u8bb0\u5f55\u6570\uff1a");
                stringBuilder.append(this.b.a.a());
                stringBuilder.append(" \u4e2a");
                Log.d((String)"TrackManager", (String)stringBuilder.toString());
            }
        }
    }

    private static final class b
    extends Handler {
        private final r a;

        public b(Looper looper, r r2) {
            super(looper);
            this.a = r2;
        }

        private void a() {
            try {
                r.e(this.a);
                return;
            }
            catch (Exception exception) {
                if (com.mbridge.msdk.e.a.a) {
                    Log.e((String)"TrackManager", (String)"report failed ", (Throwable)exception);
                }
                return;
            }
        }

        private void a(String string2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(this.a.k.get());
            stringBuilder.append(" \u6570\u636e\u5e93\u8bb0\u5f55\u6570\uff1a");
            stringBuilder.append(this.a.a.a());
            Log.d((String)"TrackManager", (String)stringBuilder.toString());
        }

        private void b() {
            block6 : {
                block5 : {
                    try {
                        this.removeMessages(1);
                    }
                    catch (Exception exception) {
                        if (!com.mbridge.msdk.e.a.a) break block5;
                        Log.e((String)"TrackManager", (String)"removeMessages failed ", (Throwable)exception);
                    }
                }
                if (!this.a.e()) {
                    try {
                        this.sendMessageDelayed(Message.obtain((Handler)this, (int)1), (long)this.a.c);
                        return;
                    }
                    catch (Exception exception) {
                        if (!com.mbridge.msdk.e.a.a) break block6;
                        Log.e((String)"TrackManager", (String)"sendMessageDelayed failed ", (Throwable)exception);
                    }
                }
            }
        }

        /*
         * Enabled force condition propagation
         * Lifted jumps to return sites
         */
        public final void dispatchMessage(Message message) {
            super.dispatchMessage(message);
            int n2 = message.what;
            if (n2 != 2 && n2 != 3) {
                if (n2 != 5) {
                    if (n2 != 6) {
                        if (n2 != 7) {
                            this.b();
                            if (com.mbridge.msdk.e.a.a) {
                                this.a("\u89e6\u53d1\u4e0a\u62a5\uff08timer\uff09\u5f53\u524d Event \u6570\u91cf\uff1a");
                            }
                            this.a();
                            return;
                        }
                        this.a.c();
                        this.b();
                        if (com.mbridge.msdk.e.a.a) {
                            this.a("\u89e6\u53d1\u4e0a\u62a5\uff08flush\uff09\u5f53\u524d Event \u6570\u91cf\uff1a");
                        }
                        this.a();
                        return;
                    }
                    this.a.k.incrementAndGet();
                    e e2 = message.obj instanceof e ? (e)message.obj : null;
                    if (com.mbridge.msdk.e.a.a && !y.a(e2)) {
                        Object[] arrobject = new Object[]{e2.a()};
                        this.a(String.format((String)"\u6536\u5230 Event( %s )\uff0c\u5f53\u524d Event \u6570\u91cf\uff1a", (Object[])arrobject));
                    }
                    boolean bl = y.b(e2);
                    boolean bl2 = false;
                    if (bl) {
                        int n3 = e2.c();
                        bl2 = false;
                        if (n3 == 1) {
                            bl2 = true;
                        }
                    }
                    if (!bl2 && !this.a.d()) return;
                    this.b();
                    if (com.mbridge.msdk.e.a.a) {
                        this.a("\u89e6\u53d1\u4e0a\u62a5\uff08notice check\uff09\u5f53\u524d Event \u6570\u91cf\uff1a");
                    }
                    this.a();
                    return;
                }
                if (com.mbridge.msdk.e.a.a) {
                    this.a("\u89e6\u53d1\u5220\u9664 \u5f53\u524d Event \u6570\u91cf\uff1a");
                }
                r.b(this.a);
                this.sendMessageDelayed(Message.obtain((Handler)this, (int)5), 120000L);
                return;
            }
            this.b();
            if (com.mbridge.msdk.e.a.a) {
                this.a("\u89e6\u53d1\u4e0a\u62a5\uff08report result\uff09\u5f53\u524d Event \u6570\u91cf\uff1a");
            }
            this.a();
        }
    }

}


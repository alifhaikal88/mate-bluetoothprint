/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.os.Message
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.util.ArrayList
 *  java.util.List
 */
package com.applovin.exoplayer2.l;

import android.os.Handler;
import android.os.Message;
import com.applovin.exoplayer2.l.o;
import java.util.ArrayList;
import java.util.List;

final class ae
implements o {
    private static final List<a> a = new ArrayList(50);
    private final Handler b;

    public ae(Handler handler) {
        this.b = handler;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static a a() {
        List<a> list;
        List<a> list2 = list = a;
        synchronized (list2) {
            if (!list.isEmpty()) return (a)list.remove(-1 + list.size());
            return new a();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void b(a a2) {
        List<a> list;
        List<a> list2 = list = a;
        synchronized (list2) {
            if (list.size() < 50) {
                list.add((Object)a2);
            }
            return;
        }
    }

    @Override
    public o.a a(int n2, int n3, int n4) {
        return ae.a().a(this.b.obtainMessage(n2, n3, n4), this);
    }

    @Override
    public o.a a(int n2, int n3, int n4, Object object) {
        return ae.a().a(this.b.obtainMessage(n2, n3, n4, object), this);
    }

    @Override
    public o.a a(int n2, Object object) {
        return ae.a().a(this.b.obtainMessage(n2, object), this);
    }

    @Override
    public void a(Object object) {
        this.b.removeCallbacksAndMessages(object);
    }

    @Override
    public boolean a(int n2) {
        return this.b.hasMessages(n2);
    }

    @Override
    public boolean a(int n2, long l2) {
        return this.b.sendEmptyMessageAtTime(n2, l2);
    }

    @Override
    public boolean a(o.a a2) {
        return ((a)a2).a(this.b);
    }

    @Override
    public boolean a(Runnable runnable) {
        return this.b.post(runnable);
    }

    @Override
    public o.a b(int n2) {
        return ae.a().a(this.b.obtainMessage(n2), this);
    }

    @Override
    public boolean c(int n2) {
        return this.b.sendEmptyMessage(n2);
    }

    @Override
    public void d(int n2) {
        this.b.removeMessages(n2);
    }

    private static final class a
    implements o.a {
        private Message a;
        private ae b;

        private a() {
        }

        private void b() {
            this.a = null;
            this.b = null;
            ae.b(this);
        }

        public a a(Message message, ae ae2) {
            this.a = message;
            this.b = ae2;
            return this;
        }

        @Override
        public void a() {
            com.applovin.exoplayer2.l.a.b(this.a).sendToTarget();
            this.b();
        }

        public boolean a(Handler handler) {
            boolean bl = handler.sendMessageAtFrontOfQueue(com.applovin.exoplayer2.l.a.b(this.a));
            this.b();
            return bl;
        }
    }

}


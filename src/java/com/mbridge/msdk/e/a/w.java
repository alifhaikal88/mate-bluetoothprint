/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.concurrent.BlockingQueue
 */
package com.mbridge.msdk.e.a;

import com.mbridge.msdk.e.a.a;
import com.mbridge.msdk.e.a.b;
import com.mbridge.msdk.e.a.m;
import com.mbridge.msdk.e.a.n;
import com.mbridge.msdk.e.a.o;
import com.mbridge.msdk.e.a.q;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;

final class w
implements m.a {
    private final Map<String, List<m<?>>> a = new HashMap();
    private final q b;
    private final n c = null;
    private final b d;
    private final BlockingQueue<m<?>> e;

    w(b b2, BlockingQueue<m<?>> blockingQueue, q q2) {
        this.b = q2;
        this.d = b2;
        this.e = blockingQueue;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public final void a(m<?> m2) {
        w w2 = this;
        synchronized (w2) {
            BlockingQueue<m<?>> blockingQueue;
            m m3;
            block9 : {
                String string = m2.i();
                List list = (List)this.a.remove((Object)string);
                if (list == null || list.isEmpty()) return;
                m3 = (m)list.remove(0);
                this.a.put((Object)string, (Object)list);
                m3.a(this);
                n n2 = this.c;
                if (n2 == null) break block9;
                n2.c(m3);
                return;
            }
            if (this.d == null || (blockingQueue = this.e) == null) return;
            {
                blockingQueue.put((Object)m3);
            }
            return;
            finally {
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    @Override
    public final void a(m<?> m2, o<?> o2) {
        if (o2.b != null && !o2.b.a(System.currentTimeMillis())) {
            String string = m2.i();
            w w2 = this;
            // MONITORENTER : w2
            List list = (List)this.a.remove((Object)string);
            // MONITOREXIT : w2
            if (list == null) return;
            Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                m m3 = (m)iterator.next();
                this.b.a(m3, o2);
            }
            return;
        }
        this.a(m2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    final boolean b(m<?> m2) {
        w w2 = this;
        synchronized (w2) {
            String string = m2.i();
            if (!this.a.containsKey((Object)string)) {
                this.a.put((Object)string, null);
                m2.a(this);
                return false;
            }
            List list = (List)this.a.get((Object)string);
            if (list == null) {
                list = new ArrayList();
            }
            list.add(m2);
            this.a.put((Object)string, (Object)list);
            return true;
        }
    }
}


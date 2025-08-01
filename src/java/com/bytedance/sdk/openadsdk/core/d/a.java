/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Handler
 *  android.os.Looper
 *  java.lang.Class
 *  java.lang.Integer
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.LinkedList
 *  java.util.Queue
 *  java.util.Set
 */
package com.bytedance.sdk.openadsdk.core.d;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.core.settings.e;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;

public class a {
    private static volatile a a;
    private static volatile boolean b;
    private static volatile long c;
    private final Queue<a> d = new LinkedList();
    private Handler e;
    private final e f = o.d();

    private a() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static a a() {
        if (a != null) return a;
        Class<a> class_ = a.class;
        synchronized (a.class) {
            if (a != null) return a;
            a = new a();
            // ** MonitorExit[var1] (shouldn't be in output)
            return a;
        }
    }

    private void a(long l2) {
        a a2 = this;
        synchronized (a2) {
            if (this.e == null) {
                this.e = new Handler(Looper.getMainLooper());
            }
            this.e.postDelayed(new Runnable(){

                public void run() {
                    a.this.a(false);
                }
            }, l2);
            return;
        }
    }

    private void a(boolean bl) {
        a a2 = this;
        synchronized (a2) {
            b = bl;
            return;
        }
    }

    private void b(long l2) {
        a a2 = this;
        synchronized (a2) {
            c = l2;
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean b(String string2) {
        a a2 = this;
        synchronized (a2) {
            long l2 = System.currentTimeMillis();
            int n2 = this.f.x();
            long l3 = this.f.w();
            if (this.d.size() > 0 && this.d.size() >= n2) {
                long l4 = Math.abs((long)(l2 - ((a)this.d.peek()).a));
                if (l4 <= l3) {
                    this.b(l3 - l4);
                    return true;
                }
                this.d.poll();
                this.d.offer((Object)new a(l2, string2));
            } else {
                this.d.offer((Object)new a(l2, string2));
            }
            return false;
        }
    }

    public boolean a(String string2) {
        a a2 = this;
        synchronized (a2) {
            if (this.b(string2)) {
                this.a(true);
                this.a(c);
            } else {
                this.a(false);
            }
            boolean bl = b;
            return bl;
        }
    }

    public boolean b() {
        a a2 = this;
        synchronized (a2) {
            boolean bl = b;
            return bl;
        }
    }

    public String c() {
        a a2 = this;
        synchronized (a2) {
            int n2;
            String string2;
            HashMap hashMap;
            Iterator iterator;
            try {
                hashMap = new HashMap();
                for (a a3 : this.d) {
                    if (hashMap.containsKey((Object)a3.b)) {
                        hashMap.put((Object)a3.b, (Object)(1 + (Integer)hashMap.get((Object)a3.b)));
                        continue;
                    }
                    hashMap.put((Object)a3.b, (Object)1);
                }
                iterator = hashMap.keySet().iterator();
                n2 = Integer.MIN_VALUE;
                string2 = "";
            }
            catch (Throwable throwable) {
                throw throwable;
            }
            do {
                if (!iterator.hasNext()) break;
                String string3 = (String)iterator.next();
                int n3 = (Integer)hashMap.get((Object)string3);
                if (n2 >= n3) continue;
                string2 = string3;
                n2 = n3;
                continue;
                break;
            } while (true);
            return string2;
        }
    }

    private static class a {
        private final long a;
        private final String b;

        private a(long l2, String string2) {
            this.a = l2;
            this.b = string2;
        }
    }

}


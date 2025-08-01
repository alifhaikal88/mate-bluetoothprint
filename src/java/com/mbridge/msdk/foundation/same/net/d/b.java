/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.File
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Void
 *  java.util.Iterator
 *  java.util.LinkedList
 */
package com.mbridge.msdk.foundation.same.net.d;

import com.mbridge.msdk.foundation.same.net.e;
import com.mbridge.msdk.foundation.same.net.f;
import com.mbridge.msdk.foundation.same.net.i;
import com.mbridge.msdk.foundation.same.net.j;
import com.mbridge.msdk.foundation.same.net.k;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedList;

public final class b {
    private j a;
    private int b;
    private LinkedList<a> c = new LinkedList();

    public b(j j2, int n2) {
        this.a = j2;
        this.b = n2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    private void a() {
        b b2 = this;
        // MONITORENTER : b2
        int n2 = 0;
        Iterator iterator = this.c.iterator();
        while (iterator.hasNext()) {
            if (!((a)iterator.next()).a()) continue;
            ++n2;
        }
        if (n2 >= this.b) {
            // MONITOREXIT : b2
            return;
        }
        Iterator iterator2 = this.c.iterator();
        do {
            if (!iterator2.hasNext()) return;
        } while (!a.a((a)iterator2.next()) || ++n2 != this.b);
        // MONITOREXIT : b2
        return;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static /* synthetic */ void a(b b2, a a2) {
        b b3 = b2;
        synchronized (b3) {
            b2.c.remove((Object)a2);
        }
        b2.a();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final a a(File file, String string2, e<Void> e2) {
        a a2 = new a(file, string2, e2);
        b b2 = this;
        synchronized (b2) {
            this.c.add((Object)a2);
        }
        this.a();
        return a2;
    }

    public final class a {
        private String b;
        private File c;
        private e<Void> d;
        private com.mbridge.msdk.foundation.same.net.d.a e;
        private int f;

        private a(File file, String string2, e<Void> e2) {
            this.c = file;
            this.d = e2;
            this.b = string2;
        }

        static /* synthetic */ boolean a(a a2) {
            com.mbridge.msdk.foundation.same.net.d.a a3;
            if (a2.f != 0) {
                return false;
            }
            a2.e = a3 = new com.mbridge.msdk.foundation.same.net.d.a(a2.c, a2.b);
            a3.a(new f<Void>(){
                boolean a;

                @Override
                public final void onCancel() {
                    a.this.d.onCancel();
                    this.a = true;
                }

                @Override
                public final void onError(com.mbridge.msdk.foundation.same.net.a.a a2) {
                    if (!this.a) {
                        a.this.d.onError(a2);
                    }
                }

                @Override
                public final void onFinish() {
                    if (!this.a) {
                        a.this.f = 3;
                        a.this.d.onFinish();
                        b.a(b.this, a.this);
                    }
                }

                @Override
                public final void onPreExecute() {
                    a.this.d.onPreExecute();
                }

                @Override
                public final void onProgressChange(long l2, long l3) {
                    a.this.d.onProgressChange(l2, l3);
                }

                @Override
                public final void onSuccess(k k2) {
                    if (!this.a) {
                        a.this.d.onSuccess(k2);
                    }
                }
            });
            a2.f = 1;
            a2.b.this.a.a(a2.e);
            return true;
        }

        public final boolean a() {
            return this.f == 1;
        }

    }

}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.HandlerThread
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 */
package com.pgl.ssdk;

import android.os.HandlerThread;
import com.pgl.ssdk.m;
import com.pgl.ssdk.q;
import com.pgl.ssdk.r;
import com.pgl.ssdk.s;
import com.pgl.ssdk.t;
import com.pgl.ssdk.v;
import com.pgl.ssdk.w;
import com.pgl.ssdk.x;

public class u {
    private final x a = x.a(1);
    private r b;

    private u() {
    }

    /* synthetic */ u(s s2) {
        this();
    }

    public static u a() {
        return t.a();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public r b() {
        if (this.b != null) return this.b;
        Class<u> class_ = u.class;
        // MONITORENTER : com.pgl.ssdk.u.class
        r r2 = this.b;
        if (r2 == null) {
            v v2 = (v)this.a.a();
            if (v2 != null) {
                v2.a((q)null);
                v2.a("ssdk_io_handler");
            } else if (!m.b().a()) {
                HandlerThread handlerThread = new HandlerThread("ssdk_io_handler");
                handlerThread.start();
                v2 = new v(handlerThread, null);
            } else {
                v2 = null;
            }
            this.b = v2;
        }
        // MONITOREXIT : class_
        return this.b;
    }
}


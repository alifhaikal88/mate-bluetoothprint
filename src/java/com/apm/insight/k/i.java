/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Handler
 *  com.apm.insight.entity.b
 *  com.apm.insight.i
 *  com.apm.insight.l.a
 *  com.apm.insight.l.p
 *  com.apm.insight.l.q
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.Map
 *  org.json.JSONArray
 */
package com.apm.insight.k;

import android.content.Context;
import android.os.Handler;
import com.apm.insight.b.g;
import com.apm.insight.j.d;
import com.apm.insight.k.b;
import com.apm.insight.l.a;
import com.apm.insight.l.p;
import com.apm.insight.l.q;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.runtime.s;
import java.util.Map;
import org.json.JSONArray;

public final class i
implements Runnable {
    private Context a;

    private i(Context context) {
        this.a = context;
    }

    public static void a(Context context) {
        i.a(context, 0);
    }

    public static void a(Context context, int n2) {
        com.apm.insight.runtime.p.b().a((Runnable)new i(context), (long)n2);
    }

    public static boolean a() {
        return b.a().c() || !a.b((Context)com.apm.insight.i.g());
        {
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public void run() {
        try {
            g.a(this.a).a().f();
            ** GOTO lbl-1000
        }
        catch (Throwable v0) {
            block8 : {
                try lbl-1000: // 2 sources:
                {
                    if (a.b((Context)this.a)) {
                        b.a().a(p.b((Context)this.a));
                        break block8;
                    }
                    NativeImpl.i();
                }
                catch (Throwable var2_1) {
                    try {
                        q.b((Throwable)var2_1);
                    }
                    finally {
                        s.a().a(com.apm.insight.i.a().b(), com.apm.insight.entity.b.b());
                        if (com.apm.insight.runtime.p.b().a() == null) return;
                    }
                }
            }
            s.a().a(com.apm.insight.i.a().b(), com.apm.insight.entity.b.b());
            if (com.apm.insight.runtime.p.b().a() == null) return;
        }
        d.a(com.apm.insight.runtime.p.b().a(), this.a).a();
    }
}


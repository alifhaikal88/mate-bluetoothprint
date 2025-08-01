/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Class
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 */
package com.bytedance.sdk.component.b.a.b;

import com.bytedance.sdk.component.b.a.b.e;

final class f {
    static e a;
    static long b;

    private f() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static e a() {
        Class<f> class_ = f.class;
        synchronized (f.class) {
            e e2 = a;
            if (e2 != null) {
                a = e2.f;
                e2.f = null;
                b -= 8192L;
                // ** MonitorExit[var2] (shouldn't be in output)
                return e2;
            }
            // ** MonitorExit[var2] (shouldn't be in output)
            return new e();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static void a(e e2) {
        if (e2.f == null && e2.g == null) {
            if (e2.d) {
                return;
            }
            Class<f> class_ = f.class;
            synchronized (f.class) {
                long l2 = b;
                if (l2 + 8192L > 65536L) {
                    // ** MonitorExit[var4_1] (shouldn't be in output)
                    return;
                }
                b = l2 + 8192L;
                e2.f = a;
                e2.c = 0;
                e2.b = 0;
                a = e2;
                // ** MonitorExit[var4_1] (shouldn't be in output)
                return;
            }
        }
        throw new IllegalArgumentException();
    }
}


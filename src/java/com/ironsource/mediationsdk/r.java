/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.lifecycle.f
 *  com.ironsource.mediationsdk.logger.IronLog
 *  java.lang.Double
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Calendar
 *  java.util.Date
 *  java.util.concurrent.TimeUnit
 */
package com.ironsource.mediationsdk;

import com.ironsource.lifecycle.f;
import com.ironsource.mediationsdk.b;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.Calendar;
import java.util.Date;
import java.util.concurrent.TimeUnit;

public final class r {
    b a;
    private Runnable b;
    private int c = 0;
    private f d;

    public r(int n2, b b2) {
        this.a = b2;
        this.c = n2;
        this.b = new Runnable(this){
            private /* synthetic */ r a;
            {
                this.a = r2;
            }

            public final void run() {
                IronLog.INTERNAL.verbose("loaded ads are expired");
                if (this.a.a != null) {
                    this.a.a.a();
                }
            }
        };
    }

    private boolean b() {
        return this.c > 0;
    }

    public final void a() {
        if (this.b() && this.d != null) {
            IronLog.INTERNAL.verbose("canceling expiration timer");
            this.d.c();
            this.d = null;
        }
    }

    public final void a(long l2) {
        if (this.b()) {
            long l3 = Math.max((long)0L, (long)0L);
            long l4 = TimeUnit.MINUTES.toMillis((long)this.c) - l3;
            if (l4 > 0L) {
                this.a();
                this.d = new f(l4, this.b, true);
                Calendar calendar = Calendar.getInstance();
                calendar.add(14, (int)l4);
                IronLog ironLog = IronLog.INTERNAL;
                StringBuilder stringBuilder = new StringBuilder("loaded ads will expire on: ");
                stringBuilder.append((Object)calendar.getTime());
                stringBuilder.append(" in ");
                Object[] arrobject = new Object[1];
                double d2 = l4;
                Double.isNaN((double)d2);
                arrobject[0] = d2 / 1000.0 / 60.0;
                stringBuilder.append(String.format((String)"%.2f", (Object[])arrobject));
                stringBuilder.append(" minutes");
                ironLog.verbose(stringBuilder.toString());
                return;
            }
            IronLog.INTERNAL.verbose("no delay - onAdExpired called");
            this.a.a();
        }
    }

}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.ContentValues
 *  com.adcolony.sdk.f1
 *  com.adcolony.sdk.z0
 *  java.lang.Boolean
 *  java.lang.Class
 *  java.lang.Double
 *  java.lang.InterruptedException
 *  java.lang.Long
 *  java.lang.NullPointerException
 *  java.lang.Number
 *  java.lang.NumberFormatException
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.List
 *  java.util.concurrent.CountDownLatch
 *  java.util.concurrent.ExecutorService
 */
package com.adcolony.sdk;

import android.content.ContentValues;
import com.adcolony.sdk.e0;
import com.adcolony.sdk.f1;
import com.adcolony.sdk.h0;
import com.adcolony.sdk.n0;
import com.adcolony.sdk.o;
import com.adcolony.sdk.v;
import com.adcolony.sdk.x;
import com.adcolony.sdk.z0;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;

class o0 {
    private static o0 e;
    private n0 a;
    private final ExecutorService b = z0.h();
    private o.b c = null;
    private boolean d = false;

    o0() {
    }

    static ContentValues a(f1 f12, n0.a a2) throws NumberFormatException, NullPointerException {
        ContentValues contentValues = new ContentValues();
        for (n0.b b2 : a2.a()) {
            Object object = f12.o(b2.b());
            if (object == null) continue;
            if (object instanceof Boolean) {
                contentValues.put(b2.b(), (Boolean)object);
                continue;
            }
            if (object instanceof Long) {
                contentValues.put(b2.b(), (Long)object);
                continue;
            }
            if (object instanceof Double) {
                contentValues.put(b2.b(), (Double)object);
                continue;
            }
            if (object instanceof Number) {
                Number number = (Number)object;
                if (number.doubleValue() == (double)number.longValue() && "INTEGER".equalsIgnoreCase(b2.c())) {
                    contentValues.put(b2.b(), Long.valueOf((long)number.longValue()));
                    continue;
                }
                contentValues.put(b2.b(), Double.valueOf((double)number.doubleValue()));
                continue;
            }
            if (!(object instanceof String)) continue;
            contentValues.put(b2.b(), (String)object);
        }
        return contentValues;
    }

    private void a(String string, f1 f12, n0.a a2) {
        void var4_7;
        try {
            ContentValues contentValues = o0.a(f12, a2);
            v.a().a(a2.f(), contentValues);
            v.a().a(a2, contentValues);
            this.d();
            return;
        }
        catch (NullPointerException nullPointerException) {
        }
        catch (NumberFormatException numberFormatException) {
            // empty catch block
        }
        var4_7.printStackTrace();
        e0.a a3 = new e0.a();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Error parsing event:");
        stringBuilder.append(string);
        stringBuilder.append(" ");
        e0.a a4 = a3.a(stringBuilder.toString()).a(f12.toString());
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("Schema version: ");
        stringBuilder2.append(this.a.b());
        stringBuilder2.append(" ");
        a4.a(stringBuilder2.toString()).a(" e: ").a(var4_7.toString()).a(e0.g);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static o0 c() {
        if (e != null) return e;
        Class<o0> class_ = o0.class;
        synchronized (o0.class) {
            if (e != null) return e;
            e = new o0();
            // ** MonitorExit[var1] (shouldn't be in output)
            return e;
        }
    }

    o.b a(long l2) {
        o.b[] arrb;
        arrb = new o.b[1];
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        this.a(new x<o.b>(this){

            @Override
            public void a(o.b b2) {
                arrb[0] = b2;
                countDownLatch.countDown();
            }
        }, l2);
        try {
            countDownLatch.await();
        }
        catch (InterruptedException interruptedException) {}
        return arrb[0];
    }

    void a() {
        this.a(new x<o.b>(this){

            @Override
            public void a(o.b b2) {
            }
        });
    }

    void a(h0 h02) {
        if (this.a == null) {
            return;
        }
        f1 f12 = h02.a();
        if (f12 == null) {
            return;
        }
        f1 f13 = f12.n("payload");
        if (f13 == null) {
            return;
        }
        String string = f13.p("request_type");
        n0.a a2 = this.a.a(string);
        if (a2 != null) {
            this.a(string, f13, a2);
        }
    }

    void a(n0 n02) {
        this.a = n02;
    }

    void a(o.b b2) {
        this.c = b2;
        this.d = true;
    }

    void a(x<o.b> x2) {
        this.a(x2, -1L);
    }

    void a(final x<o.b> x2, final long l2) {
        if (this.a == null) {
            x2.a(null);
            return;
        }
        if (this.d) {
            x2.a(this.c);
            return;
        }
        if (!z0.a((ExecutorService)this.b, (Runnable)new Runnable(){

            public void run() {
                x x22 = x2;
                o.b b2 = o0.this.d ? o0.this.c : v.a().a(o0.this.a, l2);
                x22.a(b2);
            }
        })) {
            new e0.a().a("Execute ADCOdtEventsListener.calculateFeatureVectors failed").a(e0.i);
        }
    }

    o.b b() {
        return this.c;
    }

    void d() {
        this.d = false;
    }

}


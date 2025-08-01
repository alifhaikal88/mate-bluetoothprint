/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.ContentValues
 *  android.content.Context
 *  android.database.sqlite.SQLiteDatabase
 *  android.database.sqlite.SQLiteDatabase$CursorFactory
 *  android.database.sqlite.SQLiteException
 *  com.adcolony.sdk.e0
 *  com.adcolony.sdk.e0$a
 *  com.adcolony.sdk.f1
 *  com.adcolony.sdk.n0
 *  com.adcolony.sdk.n0$a
 *  com.adcolony.sdk.n0$d
 *  java.lang.Class
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.HashSet
 *  java.util.Set
 *  java.util.concurrent.Executor
 *  java.util.concurrent.Executors
 *  java.util.concurrent.RejectedExecutionException
 */
package com.adcolony.sdk;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import com.adcolony.sdk.e0;
import com.adcolony.sdk.f1;
import com.adcolony.sdk.n;
import com.adcolony.sdk.n0;
import com.adcolony.sdk.o;
import com.adcolony.sdk.p;
import com.adcolony.sdk.x;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;

class v {
    private static v f;
    private final Executor a = Executors.newSingleThreadExecutor();
    private SQLiteDatabase b;
    private boolean c = false;
    private c d;
    private Set<String> e = new HashSet();

    v() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static v a() {
        if (f != null) return f;
        Class<v> class_ = v.class;
        synchronized (v.class) {
            if (f != null) return f;
            f = new v();
            // ** MonitorExit[var1] (shouldn't be in output)
            return f;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(n0 n02, x<n0> x2, Context context) {
        v v2 = this;
        synchronized (v2) {
            try {
                try {
                    SQLiteDatabase sQLiteDatabase = this.b;
                    if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
                        this.b = context.openOrCreateDatabase("adc_events_db", 0, null);
                    }
                    if (this.b.needUpgrade(n02.b())) {
                        boolean bl = this.a(n02);
                        boolean bl2 = false;
                        if (bl) {
                            c c2 = this.d;
                            bl2 = false;
                            if (c2 != null) {
                                bl2 = true;
                            }
                        }
                        this.c = bl2;
                        if (bl2) {
                            this.d.a();
                        }
                    } else {
                        this.c = true;
                    }
                    if (this.c) {
                        x2.a(n02);
                    }
                }
                catch (SQLiteException sQLiteException) {
                    new e0.a().a("Database cannot be opened").a(sQLiteException.toString()).a(e0.g);
                }
                return;
            }
            catch (Throwable throwable2) {}
            throw throwable2;
        }
    }

    private boolean a(n0 n02) {
        return new n(this.b, n02).b();
    }

    private void b(String string2, ContentValues contentValues) {
        v v2 = this;
        synchronized (v2) {
            p.a(string2, contentValues, this.b);
            return;
        }
    }

    o.b a(n0 n02, long l2) {
        if (this.c) {
            return o.a(n02, this.b, this.a, l2);
        }
        return null;
    }

    void a(final f1 f12, final x<n0> x2) {
        final Context context = com.adcolony.sdk.a.c() ? com.adcolony.sdk.a.a().getApplicationContext() : null;
        if (context != null && f12 != null) {
            try {
                this.a.execute(new Runnable(){

                    public void run() {
                        n0 n02 = n0.a((f1)f12);
                        if (n02 != null) {
                            v.this.a(n02, x2, context);
                        }
                    }
                });
                return;
            }
            catch (RejectedExecutionException rejectedExecutionException) {
                e0.a a2 = new e0.a();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("ADCEventsRepository.open failed with: ");
                stringBuilder.append(rejectedExecutionException.toString());
                a2.a(stringBuilder.toString()).a(e0.i);
            }
        }
    }

    void a(n0.a a2, ContentValues contentValues) {
        if (a2 != null && !this.e.contains((Object)a2.f())) {
            String string2;
            this.e.add((Object)a2.f());
            int n2 = a2.c();
            long l2 = -1L;
            n0.d d2 = a2.g();
            if (d2 != null) {
                l2 = contentValues.getAsLong(d2.a()) - d2.b();
                string2 = d2.a();
            } else {
                string2 = null;
            }
            p.a(n2, l2, string2, a2.f(), this.b);
        }
    }

    void a(c c2) {
        this.d = c2;
    }

    void a(final String string2, final ContentValues contentValues) {
        if (this.c) {
            try {
                this.a.execute(new Runnable(){

                    public void run() {
                        v.this.b(string2, contentValues);
                    }
                });
                return;
            }
            catch (RejectedExecutionException rejectedExecutionException) {
                e0.a a2 = new e0.a();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("ADCEventsRepository.saveEvent failed with: ");
                stringBuilder.append(rejectedExecutionException.toString());
                a2.a(stringBuilder.toString()).a(e0.i);
            }
        }
    }

    void b() {
        this.e.clear();
    }

    static interface c {
        public void a();
    }

}


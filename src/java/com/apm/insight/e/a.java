/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.database.sqlite.SQLiteDatabase
 *  com.apm.insight.e.b.b
 *  com.apm.insight.i
 *  com.apm.insight.l.q
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.apm.insight.e;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.apm.insight.e.b;
import com.apm.insight.i;
import com.apm.insight.l.q;

public class a {
    private static volatile a a;
    private com.apm.insight.e.b.b b;
    private SQLiteDatabase c;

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

    private void b() {
        if (this.b == null) {
            this.a(i.g());
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Context context) {
        a a2 = this;
        synchronized (a2) {
            try {
                this.c = new b(context).getWritableDatabase();
            }
            catch (Throwable throwable) {
                q.b((Throwable)throwable);
            }
            this.b = new com.apm.insight.e.b.b();
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(com.apm.insight.e.a.a a2) {
        a a3 = this;
        synchronized (a3) {
            this.b();
            com.apm.insight.e.b.b b2 = this.b;
            if (b2 != null) {
                b2.a(this.c, a2);
            }
            return;
        }
    }

    public boolean a(String string) {
        a a2 = this;
        synchronized (a2) {
            block4 : {
                this.b();
                com.apm.insight.e.b.b b2 = this.b;
                if (b2 == null) break block4;
                boolean bl = b2.a(this.c, string);
                return bl;
            }
            return false;
        }
    }
}


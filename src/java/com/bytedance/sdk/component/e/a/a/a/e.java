/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.database.sqlite.SQLiteDatabase
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.component.e.a.a.a;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.bytedance.sdk.component.e.a.a.a.d;
import com.bytedance.sdk.component.e.a.c.c;

public class e
implements com.bytedance.sdk.component.e.a.a.e {
    public static final e a = new e();
    private volatile SQLiteDatabase b;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public SQLiteDatabase a(Context context) {
        if (this.b != null) return this.b;
        e e2 = this;
        synchronized (e2) {
            if (this.b != null) return this.b;
            this.b = new d(context).getWritableDatabase();
            c.a("---------------DB CREATE  SUCCESS------------");
            return this.b;
        }
    }

    @Override
    public String a() {
        return "loghighpriority";
    }

    @Override
    public String b() {
        return "adevent";
    }

    @Override
    public String c() {
        return null;
    }

    @Override
    public String d() {
        return "logstats";
    }

    @Override
    public String e() {
        return "logstatsbatch";
    }

    @Override
    public String f() {
        return null;
    }
}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.database.sqlite.SQLiteDatabase
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.b.a;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.bytedance.sdk.component.e.a.c.c;
import com.bytedance.sdk.openadsdk.core.e;
import com.bytedance.sdk.openadsdk.core.f;

public class h
implements com.bytedance.sdk.component.e.a.a.e {
    public static final h a = new h();
    private volatile SQLiteDatabase b;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public SQLiteDatabase a(Context context) {
        if (this.b != null) return this.b;
        h h2 = this;
        synchronized (h2) {
            if (this.b != null) return this.b;
            this.b = e.a(context).a().a();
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


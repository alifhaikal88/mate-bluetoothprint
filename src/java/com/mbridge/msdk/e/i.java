/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.Serializable
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.e;

import com.mbridge.msdk.e.e;
import java.io.Serializable;

public final class i
implements Serializable {
    static String a = "CREATE TABLE IF NOT EXISTS %s (id INTEGER PRIMARY KEY,uuid TEXT,name TEXT,type INTEGER,time_stamp INTEGER,duration INTEGER,properties TEXT,priority INTEGER,state INTEGER,invalid_time INTEGER,ignore_max_timeout INTEGER,ignore_max_retry_times INTEGER,report_count INTEGER)";
    static String b = "DROP TABLE IF EXISTS %s";
    private final e c;
    private int d;
    private int e;
    private final String f;
    private long g;
    private boolean h = false;
    private boolean i = false;

    public i(e e2) {
        this.c = e2;
        this.f = e2.e();
    }

    public final void a(int n2) {
        this.d = n2;
    }

    public final void a(long l2) {
        this.g = l2;
    }

    public final void a(boolean bl) {
        this.h = bl;
    }

    public final boolean a() {
        return this.h;
    }

    public final void b(int n2) {
        this.e = n2;
    }

    public final void b(boolean bl) {
        this.i = bl;
    }

    public final boolean b() {
        return this.i;
    }

    public final e c() {
        return this.c;
    }

    public final int d() {
        return this.d;
    }

    public final int e() {
        return this.e;
    }

    public final String f() {
        return this.f;
    }

    public final long g() {
        return this.g;
    }
}


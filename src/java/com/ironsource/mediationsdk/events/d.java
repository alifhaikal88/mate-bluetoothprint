/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.mediationsdk.logger.IronSourceLogger
 *  com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag
 *  com.ironsource.mediationsdk.logger.IronSourceLoggerManager
 *  com.ironsource.mediationsdk.model.d
 *  com.ironsource.mediationsdk.utils.c
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.ironsource.mediationsdk.events;

import com.ironsource.mediationsdk.events.a;
import com.ironsource.mediationsdk.events.f;
import com.ironsource.mediationsdk.events.g;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.utils.c;

public class d {
    private String a;
    private String b;
    private com.ironsource.mediationsdk.model.d c;

    public d(String string, String string2, com.ironsource.mediationsdk.model.d d2) {
        this.a = string;
        this.b = string2;
        this.c = d2;
    }

    static a a(String string, int n2) {
        if ("ironbeast".equals((Object)string)) {
            return new f(n2);
        }
        if ("outcome".equals((Object)string)) {
            return new g(n2);
        }
        if (n2 == 2) {
            return new f(n2);
        }
        if (n2 == 3) {
            return new g(n2);
        }
        IronSourceLoggerManager ironSourceLoggerManager = IronSourceLoggerManager.getLogger();
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.NATIVE;
        StringBuilder stringBuilder = new StringBuilder("EventsFormatterFactory failed to instantiate a formatter (type: ");
        stringBuilder.append(string);
        stringBuilder.append(", adUnit: ");
        stringBuilder.append(n2);
        stringBuilder.append(")");
        ironSourceLoggerManager.log(ironSourceTag, stringBuilder.toString(), 2);
        return null;
    }

    public String a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public boolean c() {
        return this.c.i.c > 0;
    }

    public long d() {
        return this.c.i.g;
    }

    public int e() {
        return this.c.h;
    }

    public long f() {
        return this.c.c;
    }

    public int g() {
        return this.c.g;
    }

    public c h() {
        return this.c.i;
    }

    public com.ironsource.mediationsdk.model.d i() {
        return this.c;
    }

    public boolean j() {
        return this.c.k;
    }

    public long k() {
        return this.c.l;
    }
}


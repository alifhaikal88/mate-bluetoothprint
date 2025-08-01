/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.apm.insight.l.j
 *  java.lang.Object
 *  java.lang.StackTraceElement
 *  java.lang.String
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.util.Map
 */
package com.apm.insight;

import com.apm.insight.f.a;
import com.apm.insight.f.b;
import com.apm.insight.i;
import com.apm.insight.l.j;
import com.apm.insight.runtime.m;
import java.util.Map;

public class d {
    public d() {
        a.a();
    }

    public void a(String string) {
        this.a(string, "EnsureNotReachHere", null);
    }

    public void a(String string, String string2, Map<String, String> map) {
        if (!i.i().isEnsureEnable()) {
            return;
        }
        b.a(Thread.currentThread().getStackTrace(), 5, string, string2, map);
    }

    public void a(String string, Throwable throwable) {
        m.a(throwable, string);
    }

    public void a(Throwable throwable, String string) {
        if (!this.a(throwable)) {
            return;
        }
        b.a(throwable, string, true);
    }

    public boolean a(Throwable throwable) {
        return i.i().isEnsureEnable() && !j.a((Throwable)throwable);
    }
}


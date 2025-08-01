/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Exception
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 */
package com.bytedance.sdk.component.a;

import com.bytedance.sdk.component.a.f;
import com.bytedance.sdk.component.a.i;

public abstract class d<P, R>
extends com.bytedance.sdk.component.a.b<P, R> {
    private boolean a = true;
    private a b;
    private f c;

    private boolean g() {
        if (!this.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Jsb async call already finished: ");
            stringBuilder.append(this.a());
            stringBuilder.append(", hashcode: ");
            stringBuilder.append(this.hashCode());
            i.a((RuntimeException)((Object)new IllegalStateException(stringBuilder.toString())));
            return false;
        }
        return true;
    }

    protected abstract void a(P var1, f var2) throws Exception;

    void a(P p2, f f2, a a2) throws Exception {
        this.c = f2;
        this.b = a2;
        this.a(p2, f2);
    }

    protected final void a(Throwable throwable) {
        if (this.g()) {
            this.b.a(throwable);
            this.e();
        }
    }

    protected final void c() {
        this.a(null);
    }

    protected abstract void d();

    protected void e() {
        this.a = false;
        this.c = null;
    }

    void f() {
        this.d();
        this.e();
    }

    static interface a {
        public void a(Throwable var1);
    }

    public static interface b {
        public d a();
    }

}


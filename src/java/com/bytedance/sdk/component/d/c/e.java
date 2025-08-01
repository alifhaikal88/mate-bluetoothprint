/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  java.lang.Object
 *  java.util.concurrent.ExecutorService
 */
package com.bytedance.sdk.component.d.c;

import android.content.Context;
import com.bytedance.sdk.component.d.b;
import com.bytedance.sdk.component.d.c;
import com.bytedance.sdk.component.d.d;
import com.bytedance.sdk.component.d.l;
import com.bytedance.sdk.component.d.m;
import com.bytedance.sdk.component.d.p;
import com.bytedance.sdk.component.d.q;
import com.bytedance.sdk.component.d.r;
import java.util.concurrent.ExecutorService;

public class e
implements m {
    private l a;
    private ExecutorService b;
    private d c;
    private q d;
    private r e;
    private c f;
    private p g;
    private b h;

    private e(a a2) {
        this.a = a2.a;
        this.b = a2.b;
        this.c = a2.c;
        this.d = a2.d;
        this.e = a2.e;
        this.f = a2.f;
        this.h = a2.h;
        this.g = a2.g;
    }

    public static e a(Context context) {
        return new a().a();
    }

    @Override
    public l a() {
        return this.a;
    }

    @Override
    public ExecutorService b() {
        return this.b;
    }

    @Override
    public d c() {
        return this.c;
    }

    @Override
    public q d() {
        return this.d;
    }

    @Override
    public r e() {
        return this.e;
    }

    @Override
    public c f() {
        return this.f;
    }

    @Override
    public p g() {
        return this.g;
    }

    @Override
    public b h() {
        return this.h;
    }

    public static class a {
        private l a;
        private ExecutorService b;
        private d c;
        private q d;
        private r e;
        private c f;
        private p g;
        private b h;

        public a a(b b2) {
            this.h = b2;
            return this;
        }

        public a a(d d2) {
            this.c = d2;
            return this;
        }

        public a a(ExecutorService executorService) {
            this.b = executorService;
            return this;
        }

        public e a() {
            return new e(this);
        }
    }

}


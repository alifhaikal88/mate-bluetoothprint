/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.nio.Buffer
 *  java.nio.ByteBuffer
 *  java.nio.ByteOrder
 */
package com.applovin.exoplayer2.b;

import com.applovin.exoplayer2.b.f;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public abstract class l
implements f {
    protected f.a b = f.a.a;
    protected f.a c = f.a.a;
    private f.a d = f.a.a;
    private f.a e = f.a.a;
    private ByteBuffer f = a;
    private ByteBuffer g = a;
    private boolean h;

    @Override
    public final f.a a(f.a a2) throws f.b {
        this.d = a2;
        this.e = this.b(a2);
        if (this.a()) {
            return this.e;
        }
        return f.a.a;
    }

    protected final ByteBuffer a(int n2) {
        ByteBuffer byteBuffer;
        if (this.f.capacity() < n2) {
            this.f = ByteBuffer.allocateDirect((int)n2).order(ByteOrder.nativeOrder());
        } else {
            this.f.clear();
        }
        this.g = byteBuffer = this.f;
        return byteBuffer;
    }

    @Override
    public boolean a() {
        return this.e != f.a.a;
    }

    protected f.a b(f.a a2) throws f.b {
        return f.a.a;
    }

    @Override
    public final void b() {
        this.h = true;
        this.h();
    }

    @Override
    public ByteBuffer c() {
        ByteBuffer byteBuffer = this.g;
        this.g = a;
        return byteBuffer;
    }

    @Override
    public boolean d() {
        return this.h && this.g == a;
    }

    @Override
    public final void e() {
        this.g = a;
        this.h = false;
        this.b = this.d;
        this.c = this.e;
        this.i();
    }

    @Override
    public final void f() {
        this.e();
        this.f = a;
        this.d = f.a.a;
        this.e = f.a.a;
        this.b = f.a.a;
        this.c = f.a.a;
        this.j();
    }

    protected final boolean g() {
        return this.g.hasRemaining();
    }

    protected void h() {
    }

    protected void i() {
    }

    protected void j() {
    }
}


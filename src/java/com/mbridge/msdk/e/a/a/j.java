/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.ByteArrayOutputStream
 *  java.io.IOException
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.System
 */
package com.mbridge.msdk.e.a.a;

import com.mbridge.msdk.e.a.a.c;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

public final class j
extends ByteArrayOutputStream {
    private final c a;

    public j(c c2, int n2) {
        this.a = c2;
        this.buf = c2.a(Math.max((int)n2, (int)256));
    }

    private void a(int n2) {
        if (n2 + this.count <= this.buf.length) {
            return;
        }
        byte[] arrby = this.a.a(2 * (n2 + this.count));
        System.arraycopy((Object)this.buf, (int)0, (Object)arrby, (int)0, (int)this.count);
        this.a.a(this.buf);
        this.buf = arrby;
    }

    public final void close() throws IOException {
        this.a.a(this.buf);
        this.buf = null;
        super.close();
    }

    public final void finalize() {
        this.a.a(this.buf);
    }

    public final void write(int n2) {
        j j2 = this;
        synchronized (j2) {
            this.a(1);
            super.write(n2);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void write(byte[] arrby, int n2, int n3) {
        j j2 = this;
        synchronized (j2) {
            this.a(n3);
            if (arrby != null) {
                super.write(arrby, n2, n3);
            }
            return;
        }
    }
}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.am
 *  com.applovin.exoplayer2.v
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.nio.ByteBuffer
 */
package com.applovin.exoplayer2.b;

import com.applovin.exoplayer2.am;
import com.applovin.exoplayer2.b.k;
import com.applovin.exoplayer2.v;
import java.nio.ByteBuffer;

public interface h {
    public long a(boolean var1);

    public void a();

    public void a(float var1);

    public void a(int var1);

    public void a(am var1);

    public void a(com.applovin.exoplayer2.b.d var1);

    public void a(c var1);

    public void a(k var1);

    public void a(v var1, int var2, int[] var3) throws a;

    public boolean a(v var1);

    public boolean a(ByteBuffer var1, long var2, int var4) throws b, e;

    public int b(v var1);

    public void b();

    public void b(boolean var1);

    public void c() throws e;

    public boolean d();

    public boolean e();

    public am f();

    public void g();

    public void h();

    public void i();

    public void j();

    public void k();

    public void l();

    public static final class a
    extends Exception {
        public final v a;

        public a(String string, v v2) {
            super(string);
            this.a = v2;
        }

        public a(Throwable throwable, v v2) {
            super(throwable);
            this.a = v2;
        }
    }

    public static final class b
    extends Exception {
        public final int a;
        public final boolean b;
        public final v c;

        public b(int n2, int n3, int n4, int n5, v v2, boolean bl, Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("AudioTrack init failed ");
            stringBuilder.append(n2);
            stringBuilder.append(" ");
            stringBuilder.append("Config(");
            stringBuilder.append(n3);
            stringBuilder.append(", ");
            stringBuilder.append(n4);
            stringBuilder.append(", ");
            stringBuilder.append(n5);
            stringBuilder.append(")");
            String string = bl ? " (recoverable)" : "";
            stringBuilder.append(string);
            super(stringBuilder.toString(), (Throwable)exception);
            this.a = n2;
            this.b = bl;
            this.c = v2;
        }
    }

    public static interface c {
        public void a();

        public void a(int var1, long var2, long var4);

        public void a(long var1);

        public void a(Exception var1);

        public void a(boolean var1);

        public void b();

        public void b(long var1);
    }

    public static final class d
    extends Exception {
        public final long a;
        public final long b;

        public d(long l2, long l3) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unexpected audio track timestamp discontinuity: expected ");
            stringBuilder.append(l3);
            stringBuilder.append(", got ");
            stringBuilder.append(l2);
            super(stringBuilder.toString());
            this.a = l2;
            this.b = l3;
        }
    }

    public static final class e
    extends Exception {
        public final int a;
        public final boolean b;
        public final v c;

        public e(int n2, v v2, boolean bl) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("AudioTrack write failed: ");
            stringBuilder.append(n2);
            super(stringBuilder.toString());
            this.b = bl;
            this.a = n2;
            this.c = v2;
        }
    }

}


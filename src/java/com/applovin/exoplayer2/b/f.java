/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.l.ai
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.nio.ByteBuffer
 *  java.nio.ByteOrder
 */
package com.applovin.exoplayer2.b;

import com.applovin.exoplayer2.l.ai;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public interface f {
    public static final ByteBuffer a = ByteBuffer.allocateDirect((int)0).order(ByteOrder.nativeOrder());

    public a a(a var1) throws b;

    public void a(ByteBuffer var1);

    public boolean a();

    public void b();

    public ByteBuffer c();

    public boolean d();

    public void e();

    public void f();

    public static final class a {
        public static final a a = new a(-1, -1, -1);
        public final int b;
        public final int c;
        public final int d;
        public final int e;

        public a(int n2, int n3, int n4) {
            this.b = n2;
            this.c = n3;
            this.d = n4;
            int n5 = ai.d((int)n4) ? ai.c((int)n4, (int)n3) : -1;
            this.e = n5;
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("AudioFormat[sampleRate=");
            stringBuilder.append(this.b);
            stringBuilder.append(", channelCount=");
            stringBuilder.append(this.c);
            stringBuilder.append(", encoding=");
            stringBuilder.append(this.d);
            stringBuilder.append(']');
            return stringBuilder.toString();
        }
    }

    public static final class b
    extends Exception {
        public b(a a2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unhandled format: ");
            stringBuilder.append((Object)a2);
            super(stringBuilder.toString());
        }
    }

}


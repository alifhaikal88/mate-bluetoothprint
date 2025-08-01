/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.applovin.exoplayer2.e;

import com.applovin.exoplayer2.e.w;

public interface v {
    public a a(long var1);

    public boolean a();

    public long b();

    public static final class a {
        public final w a;
        public final w b;

        public a(w w2) {
            this(w2, w2);
        }

        public a(w w2, w w3) {
            this.a = com.applovin.exoplayer2.l.a.b(w2);
            this.b = com.applovin.exoplayer2.l.a.b(w3);
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (object != null) {
                if (this.getClass() != object.getClass()) {
                    return false;
                }
                a a2 = (a)object;
                return this.a.equals(a2.a) && this.b.equals(a2.b);
            }
            return false;
        }

        public int hashCode() {
            return 31 * this.a.hashCode() + this.b.hashCode();
        }

        public String toString() {
            String string2;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("[");
            stringBuilder.append((Object)this.a);
            if (this.a.equals(this.b)) {
                string2 = "";
            } else {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(", ");
                stringBuilder2.append((Object)this.b);
                string2 = stringBuilder2.toString();
            }
            stringBuilder.append(string2);
            stringBuilder.append("]");
            return stringBuilder.toString();
        }
    }

    public static class b
    implements v {
        private final long a;
        private final a b;

        public b(long l2) {
            this(l2, 0L);
        }

        public b(long l2, long l3) {
            this.a = l2;
            w w2 = l3 == 0L ? w.a : new w(0L, l3);
            this.b = new a(w2);
        }

        @Override
        public a a(long l2) {
            return this.b;
        }

        @Override
        public boolean a() {
            return false;
        }

        @Override
        public long b() {
            return this.a;
        }
    }

}


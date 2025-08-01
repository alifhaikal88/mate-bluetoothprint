/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.SparseBooleanArray
 *  com.applovin.exoplayer2.l.ai
 *  java.lang.Object
 */
package com.applovin.exoplayer2.l;

import android.util.SparseBooleanArray;
import com.applovin.exoplayer2.l.ai;

public final class m {
    private final SparseBooleanArray a;

    private m(SparseBooleanArray sparseBooleanArray) {
        this.a = sparseBooleanArray;
    }

    public int a() {
        return this.a.size();
    }

    public boolean a(int n2) {
        return this.a.get(n2);
    }

    public /* varargs */ boolean a(int ... arrn) {
        int n2 = arrn.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!this.a(arrn[i2])) continue;
            return true;
        }
        return false;
    }

    public int b(int n2) {
        com.applovin.exoplayer2.l.a.a(n2, 0, this.a());
        return this.a.keyAt(n2);
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof m)) {
            return false;
        }
        m m2 = (m)object;
        if (ai.a < 24) {
            if (this.a() != m2.a()) {
                return false;
            }
            for (int i2 = 0; i2 < this.a(); ++i2) {
                if (this.b(i2) == m2.b(i2)) continue;
                return false;
            }
            return true;
        }
        return this.a.equals((Object)m2.a);
    }

    public int hashCode() {
        if (ai.a < 24) {
            int n2 = this.a();
            for (int i2 = 0; i2 < this.a(); ++i2) {
                n2 = n2 * 31 + this.b(i2);
            }
            return n2;
        }
        return this.a.hashCode();
    }

    public static final class a {
        private final SparseBooleanArray a = new SparseBooleanArray();
        private boolean b;

        public a a(int n2) {
            com.applovin.exoplayer2.l.a.b(true ^ this.b);
            this.a.append(n2, true);
            return this;
        }

        public a a(int n2, boolean bl) {
            if (bl) {
                return this.a(n2);
            }
            return this;
        }

        public a a(m m2) {
            for (int i2 = 0; i2 < m2.a(); ++i2) {
                this.a(m2.b(i2));
            }
            return this;
        }

        public /* varargs */ a a(int ... arrn) {
            int n2 = arrn.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                this.a(arrn[i2]);
            }
            return this;
        }

        public m a() {
            com.applovin.exoplayer2.l.a.b(true ^ this.b);
            this.b = true;
            return new m(this.a);
        }
    }

}


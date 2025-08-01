/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Log
 *  com.mbridge.msdk.e.a
 *  com.mbridge.msdk.e.d
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.e;

import android.util.Log;
import com.mbridge.msdk.e.d;
import com.mbridge.msdk.e.f;
import com.mbridge.msdk.e.o;
import com.mbridge.msdk.e.v;
import com.mbridge.msdk.e.y;

public final class w {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final o g;
    public final d h;
    public final v i;
    public final f j;

    private w(a a2) {
        this.a = a2.a;
        this.b = a2.b;
        this.c = a2.c;
        this.d = a2.e;
        this.e = a2.f;
        this.f = a2.g;
        this.g = a2.d;
        this.h = a2.h;
        this.i = a2.i;
        this.j = a2.j;
    }

    public static final class a {
        private int a = 50;
        private int b = 15000;
        private int c = 0;
        private o d;
        private int e = 2;
        private int f = 50;
        private int g = 604800000;
        private d h;
        private v i;
        private f j;

        public final a a(int n2) {
            if (n2 <= 0) {
                this.a = 50;
                return this;
            }
            this.a = n2;
            return this;
        }

        public final a a(int n2, o o2) {
            this.c = n2;
            this.d = o2;
            return this;
        }

        public final a a(d d2) {
            this.h = d2;
            return this;
        }

        public final a a(f f2) {
            this.j = f2;
            return this;
        }

        public final a a(v v2) {
            this.i = v2;
            return this;
        }

        public final w a() {
            if (y.a((Object)this.h) && com.mbridge.msdk.e.a.a) {
                Log.e((String)"TrackManager", (String)"decorate can not be null");
            }
            if (y.a(this.i) && com.mbridge.msdk.e.a.a) {
                Log.e((String)"TrackManager", (String)"responseHandler can not be null");
            }
            if ((y.a(this.d) || y.a(this.d.c())) && com.mbridge.msdk.e.a.a) {
                Log.e((String)"TrackManager", (String)"networkStackConfig or stack can not be null");
            }
            return new w(this);
        }

        public final a b(int n2) {
            if (n2 < 0) {
                this.b = 15000;
                return this;
            }
            this.b = n2;
            return this;
        }

        public final a c(int n2) {
            if (n2 <= 0) {
                this.e = 2;
                return this;
            }
            this.e = n2;
            return this;
        }

        public final a d(int n2) {
            if (n2 < 0) {
                this.f = 50;
                return this;
            }
            this.f = n2;
            return this;
        }

        public final a e(int n2) {
            if (n2 < 0) {
                this.g = 604800000;
                return this;
            }
            this.g = n2;
            return this;
        }
    }

}


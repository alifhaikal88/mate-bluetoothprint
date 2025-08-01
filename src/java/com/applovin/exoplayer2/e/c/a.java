/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.ai
 *  com.applovin.exoplayer2.v
 *  com.applovin.exoplayer2.v$a
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Collections
 *  java.util.List
 */
package com.applovin.exoplayer2.e.c;

import com.applovin.exoplayer2.ai;
import com.applovin.exoplayer2.b.a;
import com.applovin.exoplayer2.e.c.d;
import com.applovin.exoplayer2.e.x;
import com.applovin.exoplayer2.l.y;
import com.applovin.exoplayer2.v;
import java.util.Collections;
import java.util.List;

final class a
extends d {
    private static final int[] b = new int[]{5512, 11025, 22050, 44100};
    private boolean c;
    private boolean d;
    private int e;

    public a(x x2) {
        super(x2);
    }

    @Override
    protected boolean a(y y2) throws d.a {
        if (!this.c) {
            int n2;
            int n3 = y2.h();
            this.e = n2 = 15 & n3 >> 4;
            if (n2 == 2) {
                int n4 = 3 & n3 >> 2;
                int n5 = b[n4];
                v v2 = new v.a().f("audio/mpeg").k(1).l(n5).a();
                this.a.a(v2);
                this.d = true;
            } else if (n2 != 7 && n2 != 8) {
                if (n2 != 10) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Audio format not supported: ");
                    stringBuilder.append(this.e);
                    throw new d.a(stringBuilder.toString());
                }
            } else {
                String string = n2 == 7 ? "audio/g711-alaw" : "audio/g711-mlaw";
                v v3 = new v.a().f(string).k(1).l(8000).a();
                this.a.a(v3);
                this.d = true;
            }
            this.c = true;
            return true;
        }
        y2.e(1);
        return true;
    }

    @Override
    protected boolean a(y y2, long l2) throws ai {
        if (this.e == 2) {
            int n2 = y2.a();
            this.a.a(y2, n2);
            this.a.a(l2, 1, n2, 0, null);
            return true;
        }
        int n3 = y2.h();
        if (n3 == 0 && !this.d) {
            int n4 = y2.a();
            byte[] arrby = new byte[n4];
            y2.a(arrby, 0, n4);
            a.a a2 = com.applovin.exoplayer2.b.a.a(arrby);
            v v2 = new v.a().f("audio/mp4a-latm").d(a2.c).k(a2.b).l(a2.a).a(Collections.singletonList((Object)arrby)).a();
            this.a.a(v2);
            this.d = true;
            return false;
        }
        if (this.e == 10 && n3 != 1) {
            return false;
        }
        int n5 = y2.a();
        this.a.a(y2, n5);
        this.a.a(l2, 1, n5, 0, null);
        return true;
    }
}


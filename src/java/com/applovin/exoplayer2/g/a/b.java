/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.common.base.Charsets
 *  com.applovin.exoplayer2.l.x
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.nio.ByteBuffer
 *  java.nio.charset.Charset
 *  java.util.ArrayList
 *  java.util.List
 */
package com.applovin.exoplayer2.g.a;

import com.applovin.exoplayer2.common.base.Charsets;
import com.applovin.exoplayer2.g.a;
import com.applovin.exoplayer2.g.d;
import com.applovin.exoplayer2.g.g;
import com.applovin.exoplayer2.l.x;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;

public final class b
extends g {
    private static a a(x x2) {
        x2.b(12);
        int n2 = x2.c(12) + x2.c() - 4;
        x2.b(44);
        x2.e(x2.c(12));
        x2.b(16);
        ArrayList arrayList = new ArrayList();
        do {
            int n3 = x2.c();
            String string = null;
            if (n3 >= n2) break;
            x2.b(48);
            int n4 = x2.c(8);
            x2.b(4);
            int n5 = x2.c(12) + x2.c();
            String string2 = null;
            while (x2.c() < n5) {
                int n6 = x2.c(8);
                int n7 = x2.c(8);
                int n8 = n7 + x2.c();
                if (n6 == 2) {
                    int n9 = x2.c(16);
                    x2.b(8);
                    if (n9 == 3) {
                        while (x2.c() < n8) {
                            string = x2.a(x2.c(8), Charsets.US_ASCII);
                            int n10 = x2.c(8);
                            for (int i2 = 0; i2 < n10; ++i2) {
                                x2.e(x2.c(8));
                            }
                        }
                    }
                } else if (n6 == 21) {
                    string2 = x2.a(n7, Charsets.US_ASCII);
                }
                x2.a(n8 * 8);
            }
            x2.a(n5 * 8);
            if (string == null || string2 == null) continue;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string);
            stringBuilder.append(string2);
            arrayList.add((Object)new com.applovin.exoplayer2.g.a.a(n4, stringBuilder.toString()));
        } while (true);
        if (arrayList.isEmpty()) {
            return null;
        }
        return new a((List<? extends a.a>)arrayList);
    }

    @Override
    protected a a(d d2, ByteBuffer byteBuffer) {
        if (byteBuffer.get() == 116) {
            return b.a(new x(byteBuffer.array(), byteBuffer.limit()));
        }
        return null;
    }
}


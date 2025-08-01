/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.ai
 *  com.applovin.exoplayer2.l.v
 *  com.applovin.exoplayer2.l.v$b
 *  java.lang.ArrayIndexOutOfBoundsException
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.List
 */
package com.applovin.exoplayer2.m;

import com.applovin.exoplayer2.ai;
import com.applovin.exoplayer2.l.e;
import com.applovin.exoplayer2.l.v;
import com.applovin.exoplayer2.l.y;
import java.util.ArrayList;
import java.util.List;

public final class a {
    public final List<byte[]> a;
    public final int b;
    public final int c;
    public final int d;
    public final float e;
    public final String f;

    private a(List<byte[]> list, int n2, int n3, int n4, float f2, String string) {
        this.a = list;
        this.b = n2;
        this.c = n3;
        this.d = n4;
        this.e = f2;
        this.f = string;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public static a a(y var0) throws ai {
        try {
            var0.e(4);
            var3_1 = 1 + (3 & var0.h());
            if (var3_1 == 3) throw new IllegalStateException();
            var4_2 = new ArrayList();
            var5_3 = 31 & var0.h();
            for (var6_4 = 0; var6_4 < var5_3; ++var6_4) {
                var4_2.add((Object)a.b(var0));
            }
            var8_5 = var0.h();
            for (var9_6 = 0; var9_6 < var8_5; ++var9_6) {
                var4_2.add((Object)a.b(var0));
            }
            var11_7 = -1;
            ** if (var5_3 <= 0) goto lbl-1000
        }
        catch (ArrayIndexOutOfBoundsException var1_17) {
            var2_18 = ai.b((String)"Error parsing AVC config", (Throwable)var1_17);
            throw var2_18;
        }
lbl-1000: // 1 sources:
        {
            var12_8 = (byte[])var4_2.get(0);
            var13_9 = v.a((byte[])((byte[])var4_2.get(0)), (int)var3_1, (int)var12_8.length);
            var14_10 = var13_9.e;
            var15_11 = var13_9.f;
            var16_12 = var13_9.g;
            var17_13 = e.a(var13_9.a, var13_9.b, var13_9.c);
            var11_7 = var14_10;
            var18_14 = var15_11;
            var19_15 = var16_12;
            return new a((List<byte[]>)var4_2, var3_1, var11_7, var18_14, var19_15, var17_13);
        }
lbl-1000: // 1 sources:
        {
        }
        var18_14 = -1;
        var19_15 = 1.0f;
        var17_13 = null;
        return new a((List<byte[]>)var4_2, var3_1, var11_7, var18_14, var19_15, var17_13);
    }

    private static byte[] b(y y2) {
        int n2 = y2.i();
        int n3 = y2.c();
        y2.e(n2);
        return e.a(y2.d(), n3, n2);
    }
}


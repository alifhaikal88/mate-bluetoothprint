/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.ai
 *  com.applovin.exoplayer2.l.v
 *  java.lang.ArrayIndexOutOfBoundsException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.Collections
 *  java.util.List
 */
package com.applovin.exoplayer2.m;

import com.applovin.exoplayer2.ai;
import com.applovin.exoplayer2.l.e;
import com.applovin.exoplayer2.l.v;
import com.applovin.exoplayer2.l.y;
import com.applovin.exoplayer2.l.z;
import java.util.Collections;
import java.util.List;

public final class f {
    public final List<byte[]> a;
    public final int b;
    public final String c;

    private f(List<byte[]> list, int n2, String string) {
        this.a = list;
        this.b = n2;
        this.c = string;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public static f a(y var0) throws ai {
        try {
            var0.e(21);
            var3_1 = 3 & var0.h();
            var4_2 = var0.h();
            var5_3 = var0.c();
            var6_4 = 0;
            var7_5 = 0;
            do {
                if (var6_4 < var4_2) {
                    var0.e(1);
                    var8_6 = var0.i();
                } else {
                    var0.d(var5_3);
                    var11_9 = new byte[var7_5];
                    var12_10 = 0;
                    var13_11 = null;
                    var14_12 = 0;
                    break;
                }
                for (var9_7 = 0; var9_7 < var8_6; var7_5 += var10_8 + 4, ++var9_7) {
                    var10_8 = var0.i();
                    var0.e(var10_8);
                }
                ++var6_4;
            } while (true);
lbl25: // 2 sources:
            do {
                if (var12_10 < var4_2) {
                    var15_13 = 127 & var0.h();
                    var16_14 = var0.i();
                    break;
                }
                var20_18 = var7_5 == 0 ? null : Collections.singletonList((Object)var11_9);
                return new f((List<byte[]>)var20_18, var3_1 + 1, var13_11);
                break;
            } while (true);
        }
        catch (ArrayIndexOutOfBoundsException var1_20) {
            var2_21 = ai.b((String)"Error parsing HEVC config", (Throwable)var1_20);
            throw var2_21;
        }
        for (var17_15 = 0; var17_15 < var16_14; ++var17_15) {
            var18_16 = var0.i();
            System.arraycopy((Object)v.a, (int)0, (Object)var11_9, (int)var14_12, (int)v.a.length);
            var19_17 = var14_12 + v.a.length;
            System.arraycopy((Object)var0.d(), (int)var0.c(), (Object)var11_9, (int)var19_17, (int)var18_16);
            if (var15_13 == 33 && var17_15 == 0) {
                var13_11 = e.a(new z(var11_9, var19_17, var19_17 + var18_16));
            }
            var14_12 = var19_17 + var18_16;
            var0.e(var18_16);
        }
        ++var12_10;
        ** while (true)
    }
}


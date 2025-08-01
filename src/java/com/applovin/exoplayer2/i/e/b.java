/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.applovin.exoplayer2.common.base.Ascii
 *  com.applovin.exoplayer2.l.a
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.exoplayer2.i.e;

import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Ascii;
import com.applovin.exoplayer2.l.a;

final class b {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    private b(int n2, int n3, int n4, int n5, int n6) {
        this.a = n2;
        this.b = n3;
        this.c = n4;
        this.d = n5;
        this.e = n6;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    public static b a(String var0) {
        a.a((boolean)var0.startsWith("Format:"));
        var1_1 = TextUtils.split((String)var0.substring(7), (String)",");
        var2_2 = 0;
        var3_3 = -1;
        var4_4 = -1;
        var5_5 = -1;
        var6_6 = -1;
        do {
            block14 : {
                if (var2_2 >= var1_1.length) {
                    if (var3_3 == -1) return null;
                    if (var4_4 == -1) return null;
                    if (var6_6 == -1) return null;
                    return new b(var3_3, var4_4, var5_5, var6_6, var1_1.length);
                }
                var8_7 = Ascii.toLowerCase((String)var1_1[var2_2].trim());
                var8_7.hashCode();
                switch (var8_7.hashCode()) {
                    case 109780401: {
                        if (!var8_7.equals((Object)"style")) break;
                        var10_8 = 3;
                        ** break;
                    }
                    case 109757538: {
                        if (!var8_7.equals((Object)"start")) break;
                        var10_8 = 2;
                        ** break;
                    }
                    case 3556653: {
                        if (!var8_7.equals((Object)"text")) break;
                        var10_8 = 1;
                        ** break;
                    }
                    case 100571: {
                        if (var8_7.equals((Object)"end")) break block14;
                    }
                }
                var10_8 = -1;
                ** break;
            }
            var10_8 = 0;
lbl35: // 5 sources:
            switch (var10_8) {
                default: {
                    ** break;
                }
                case 3: {
                    var5_5 = var2_2;
                    ** break;
                }
                case 2: {
                    var3_3 = var2_2;
                    ** break;
                }
                case 1: {
                    var6_6 = var2_2;
                    ** break;
                }
                case 0: 
            }
            var4_4 = var2_2;
lbl49: // 5 sources:
            ++var2_2;
        } while (true);
    }
}


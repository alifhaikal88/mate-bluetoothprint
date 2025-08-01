/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.CollectionUtils
 *  java.lang.CharSequence
 *  java.lang.IllegalArgumentException
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.List
 *  java.util.Map
 *  java.util.concurrent.TimeUnit
 */
package com.applovin.impl.c;

import com.applovin.impl.c.e;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.s;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.aa;
import com.applovin.impl.sdk.y;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public class k {
    private String a;
    private String b;
    private String c;
    private long d = -1L;
    private int e = -1;

    private k() {
    }

    private static int a(String string2, e e2) {
        if ("start".equalsIgnoreCase(string2)) {
            return 0;
        }
        if ("firstQuartile".equalsIgnoreCase(string2)) {
            return 25;
        }
        if ("midpoint".equalsIgnoreCase(string2)) {
            return 50;
        }
        if ("thirdQuartile".equalsIgnoreCase(string2)) {
            return 75;
        }
        if ("complete".equalsIgnoreCase(string2)) {
            if (e2 != null) {
                return e2.h();
            }
            return 95;
        }
        return -1;
    }

    /*
     * Unable to fully structure code
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static k a(aa var0, e var1_1, o var2_2) {
        block12 : {
            block14 : {
                block15 : {
                    block10 : {
                        block11 : {
                            if (var0 == null) break block15;
                            if (var2_2 == null) throw new IllegalArgumentException("No sdk specified.");
                            var6_3 = var0.c();
                            if (!StringUtils.isValidString(var6_3)) break block10;
                            var7_4 = new k();
                            var7_4.c = var6_3;
                            var7_4.a = (String)var0.b().get((Object)"id");
                            var7_4.b = (String)var0.b().get((Object)"event");
                            var7_4.e = k.a(var7_4.a(), var1_1);
                            var8_5 = (String)var0.b().get((Object)"offset");
                            if (!StringUtils.isValidString(var8_5)) return var7_4;
                            var9_6 = var8_5.trim();
                            if (!var9_6.contains((CharSequence)"%")) break block11;
                            var7_4.e = StringUtils.parseInt(var9_6.substring(0, -1 + var9_6.length()));
                            return var7_4;
                        }
                        if (!var9_6.contains((CharSequence)":") || (var11_8 = (var10_7 = CollectionUtils.explode((String)var9_6, (String)":")).size()) <= 0) return var7_4;
                        var12_9 = 0L;
                        var15_11 = var14_10 = var11_8 - 1;
lbl22: // 2 sources:
                        do {
                            block13 : {
                                if (var15_11 < 0) ** GOTO lbl40
                                var16_12 = (String)var10_7.get(var15_11);
                                if (!StringUtils.isNumeric(var16_12)) break block12;
                                var17_13 = Integer.parseInt((String)var16_12);
                                if (var15_11 != var14_10) break block13;
                                var18_14 = var17_13;
                                break block14;
                            }
                            if (var15_11 == var11_8 - 2) {
                                var18_14 = TimeUnit.MINUTES.toSeconds((long)var17_13);
                                break block14;
                            }
                            if (var15_11 != var11_8 - 3) break block12;
                            var18_14 = TimeUnit.HOURS.toSeconds((long)var17_13);
                            break block14;
lbl40: // 1 sources:
                            var7_4.d = var12_9;
                            var7_4.e = -1;
                            return var7_4;
                            break;
                        } while (true);
                    }
                    try {
                        var2_2.F();
                        if (!y.a()) return null;
                        var2_2.F().e("VastTracker", "Unable to create tracker. Could not find URL.");
                        return null;
                    }
                    catch (Throwable var4_15) {
                        var2_2.F();
                        if (y.a()) {
                            var2_2.F().b("VastTracker", "Error occurred while initializing", var4_15);
                        }
                        var2_2.ag().a("VastTracker", var4_15);
                    }
                    return null;
                }
                var3_16 = new IllegalArgumentException("No node specified.");
                throw var3_16;
            }
            var12_9 += var18_14;
        }
        --var15_11;
        ** while (true)
    }

    public String a() {
        return this.b;
    }

    public boolean a(long l2, int n2) {
        long l3 = this.d;
        boolean bl = true;
        boolean bl2 = l3 >= 0L;
        boolean bl3 = l2 >= l3;
        int n3 = this.e;
        boolean bl4 = n3 >= 0;
        boolean bl5 = n2 >= n3;
        if (!bl2 || !bl3) {
            if (bl4 && bl5) {
                return bl;
            }
            bl = false;
        }
        return bl;
    }

    public String b() {
        return this.c;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof k)) {
            return false;
        }
        k k2 = (k)object;
        if (this.d != k2.d) {
            return false;
        }
        if (this.e != k2.e) {
            return false;
        }
        String string2 = this.a;
        if (string2 != null ? !string2.equals((Object)k2.a) : k2.a != null) {
            return false;
        }
        String string3 = this.b;
        if (string3 != null ? !string3.equals((Object)k2.b) : k2.b != null) {
            return false;
        }
        return this.c.equals((Object)k2.c);
    }

    public int hashCode() {
        String string2 = this.a;
        int n2 = string2 != null ? string2.hashCode() : 0;
        int n3 = n2 * 31;
        String string3 = this.b;
        int n4 = 0;
        if (string3 != null) {
            n4 = string3.hashCode();
        }
        int n5 = 31 * (31 * (n3 + n4) + this.c.hashCode());
        long l2 = this.d;
        return 31 * (n5 + (int)(l2 ^ l2 >>> 32)) + this.e;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("VastTracker{identifier='");
        stringBuilder.append(this.a);
        stringBuilder.append('\'');
        stringBuilder.append(", event='");
        stringBuilder.append(this.b);
        stringBuilder.append('\'');
        stringBuilder.append(", uriString='");
        stringBuilder.append(this.c);
        stringBuilder.append('\'');
        stringBuilder.append(", offsetSeconds=");
        stringBuilder.append(this.d);
        stringBuilder.append(", offsetPercent=");
        stringBuilder.append(this.e);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}


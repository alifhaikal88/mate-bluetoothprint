/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.sdk.utils.r
 *  com.applovin.impl.sdk.w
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
package com.applovin.impl.a;

import com.applovin.impl.a.e;
import com.applovin.impl.sdk.n;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.r;
import com.applovin.impl.sdk.w;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public class j {
    private String a;
    private String b;
    private String c;
    private long d = -1L;
    private int e = -1;

    private j() {
    }

    private static int a(String string, e e2) {
        if ("start".equalsIgnoreCase(string)) {
            return 0;
        }
        if ("firstQuartile".equalsIgnoreCase(string)) {
            return 25;
        }
        if ("midpoint".equalsIgnoreCase(string)) {
            return 50;
        }
        if ("thirdQuartile".equalsIgnoreCase(string)) {
            return 75;
        }
        if ("complete".equalsIgnoreCase(string)) {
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
    public static j a(r var0, e var1_1, n var2_2) {
        block13 : {
            block15 : {
                block16 : {
                    block11 : {
                        block12 : {
                            if (var0 == null) break block16;
                            if (var2_2 == null) throw new IllegalArgumentException("No sdk specified.");
                            var5_3 = var0.c();
                            if (!StringUtils.isValidString(var5_3)) break block11;
                            var6_4 = new j();
                            var6_4.c = var5_3;
                            var6_4.a = (String)var0.b().get((Object)"id");
                            var6_4.b = (String)var0.b().get((Object)"event");
                            var6_4.e = j.a(var6_4.a(), var1_1);
                            var7_5 = (String)var0.b().get((Object)"offset");
                            if (!StringUtils.isValidString(var7_5)) return var6_4;
                            var8_6 = var7_5.trim();
                            if (!var8_6.contains((CharSequence)"%")) break block12;
                            var6_4.e = StringUtils.parseInt(var8_6.substring(0, -1 + var8_6.length()));
                            return var6_4;
                        }
                        if (!var8_6.contains((CharSequence)":") || (var10_8 = (var9_7 = CollectionUtils.explode(var8_6, ":")).size()) <= 0) return var6_4;
                        var11_9 = 0L;
                        var14_11 = var13_10 = var10_8 - 1;
lbl22: // 2 sources:
                        do {
                            block14 : {
                                if (var14_11 < 0) ** GOTO lbl-1000
                                var15_12 = (String)var9_7.get(var14_11);
                                if (!StringUtils.isNumeric(var15_12)) break block13;
                                var16_13 = Integer.parseInt((String)var15_12);
                                if (var14_11 != var13_10) break block14;
                                var18_15 = var16_13;
                                break block15;
                            }
                            if (var14_11 == var10_8 - 2) {
                                var17_14 = TimeUnit.MINUTES;
lbl35: // 2 sources:
                                do {
                                    var18_15 = var17_14.toSeconds((long)var16_13);
                                    break block15;
                                    break;
                                } while (true);
                            }
                            if (var14_11 == var10_8 - 3) {
                                var17_14 = TimeUnit.HOURS;
                                ** continue;
                            }
                            break block13;
lbl-1000: // 1 sources:
                            {
                                var6_4.d = var11_9;
                                var6_4.e = -1;
                                return var6_4;
                            }
                            break;
                        } while (true);
                    }
                    try {
                        if (!w.a()) return null;
                        var2_2.A().e("VastTracker", "Unable to create tracker. Could not find URL.");
                        return null;
                    }
                    catch (Throwable var4_16) {
                        if (!w.a()) return null;
                        var2_2.A().b("VastTracker", "Error occurred while initializing", var4_16);
                    }
                    return null;
                }
                var3_17 = new IllegalArgumentException("No node specified.");
                throw var3_17;
            }
            var11_9 += var18_15;
        }
        --var14_11;
        ** while (true)
    }

    public String a() {
        return this.b;
    }

    public boolean a(long l2, int n2) {
        long l3 = this.d;
        boolean bl = true;
        boolean bl2 = l3 >= 0L;
        boolean bl3 = l2 >= this.d;
        boolean bl4 = this.e >= 0;
        boolean bl5 = n2 >= this.e;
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
        if (!(object instanceof j)) {
            return false;
        }
        j j2 = (j)object;
        if (this.d != j2.d) {
            return false;
        }
        if (this.e != j2.e) {
            return false;
        }
        String string = this.a;
        if (string != null ? !string.equals((Object)j2.a) : j2.a != null) {
            return false;
        }
        String string2 = this.b;
        if (string2 != null ? !string2.equals((Object)j2.b) : j2.b != null) {
            return false;
        }
        return this.c.equals((Object)j2.c);
    }

    public int hashCode() {
        String string = this.a;
        int n2 = string != null ? string.hashCode() : 0;
        int n3 = n2 * 31;
        String string2 = this.b;
        int n4 = 0;
        if (string2 != null) {
            n4 = string2.hashCode();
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


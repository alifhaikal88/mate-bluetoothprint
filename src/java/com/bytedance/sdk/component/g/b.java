/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.SystemClock
 *  java.lang.Comparable
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Thread
 */
package com.bytedance.sdk.component.g;

import android.os.SystemClock;
import com.bytedance.sdk.component.g.a;
import com.bytedance.sdk.component.g.d;
import com.bytedance.sdk.component.g.h;
import com.bytedance.sdk.component.utils.l;

class b
implements Comparable,
Runnable {
    private h a = null;
    private a b = null;
    private long c = 0L;
    private Thread d = null;

    public b(h h2, a a2) {
        this.a = h2;
        this.b = a2;
        this.c = SystemClock.uptimeMillis();
    }

    private void a(String string2, String string3, long l2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("pool is ");
        stringBuilder.append(string2);
        stringBuilder.append("  name is ");
        stringBuilder.append(string3);
        stringBuilder.append("is timeout,cost ");
        stringBuilder.append(l2);
        l.e("DelegateRunnable", stringBuilder.toString());
    }

    public h a() {
        return this.a;
    }

    public int compareTo(Object object) {
        if (object instanceof b) {
            return this.a.compareTo(((b)object).a());
        }
        return 0;
    }

    public boolean equals(Object object) {
        h h2;
        return object instanceof b && (h2 = this.a) != null && h2.equals((Object)((b)object).a());
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    public void run() {
        block19 : {
            var1_1 = SystemClock.uptimeMillis();
            var3_2 = var1_1 - this.c;
            this.d = Thread.currentThread();
            var5_3 = this.a;
            if (var5_3 != null) {
                var5_3.run();
            }
            var6_4 = SystemClock.uptimeMillis() - var1_1;
            if (this.b != null) {
                d.a();
            }
            if (l.a() == false) return;
            var8_5 = new Object[8];
            var8_5[0] = "run: pool  = ";
            var9_6 = this.b;
            var10_7 = "null";
            var11_8 = var9_6 != null ? var9_6.a() : var10_7;
            var8_5[1] = var11_8;
            var8_5[2] = " waitTime =";
            var8_5[3] = var3_2;
            var8_5[4] = " taskCost = ";
            var8_5[5] = var6_4;
            var8_5[6] = " name=";
            var12_9 = this.a;
            var13_10 = var12_9 != null ? var12_9.getName() : var10_7;
            var8_5[7] = var13_10;
            l.b("DelegateRunnable", var8_5);
            var14_11 = this.b.a();
            var14_11.hashCode();
            switch (var14_11.hashCode()) {
                case 212371911: {
                    if (!var14_11.equals((Object)"computation")) break;
                    var17_12 = 4;
                    ** break;
                }
                case 3237136: {
                    if (!var14_11.equals((Object)"init")) break;
                    var17_12 = 3;
                    ** break;
                }
                case 107332: {
                    if (!var14_11.equals((Object)"log")) break;
                    var17_12 = 2;
                    ** break;
                }
                case 3366: {
                    if (!var14_11.equals((Object)"io")) break;
                    var17_12 = 1;
                    ** break;
                }
                case 3107: {
                    var16_13 = var14_11.equals((Object)"ad");
                    var17_12 = 0;
                    if (var16_13) break block19;
                }
            }
            var17_12 = -1;
            ** break;
        }
        switch (var17_12) {
            default: {
                return;
            }
            case 4: {
                if (var6_4 <= 1000L) return;
                var27_14 = this.b;
                var28_15 = var27_14 != null ? var27_14.a() : var10_7;
                var29_16 = this.a;
                if (var29_16 != null) {
                    var10_7 = var29_16.getName();
                }
                this.a(var28_15, var10_7, var6_4);
                return;
            }
            case 2: {
                if (var6_4 <= 3000L) return;
                var24_17 = this.b;
                var25_18 = var24_17 != null ? var24_17.a() : var10_7;
                var26_19 = this.a;
                if (var26_19 != null) {
                    var10_7 = var26_19.getName();
                }
                this.a(var25_18, var10_7, var6_4);
                return;
            }
            case 1: {
                if (var6_4 <= 5000L) return;
                var21_20 = this.b;
                var22_21 = var21_20 != null ? var21_20.a() : var10_7;
                var23_22 = this.a;
                if (var23_22 != null) {
                    var10_7 = var23_22.getName();
                }
                this.a(var22_21, var10_7, var6_4);
                return;
            }
            case 0: 
            case 3: 
        }
        if (var6_4 <= 2000L) return;
        var18_23 = this.b;
        var19_24 = var18_23 != null ? var18_23.a() : var10_7;
        var20_25 = this.a;
        if (var20_25 != null) {
            var10_7 = var20_25.getName();
        }
        this.a(var19_24, var10_7, var6_4);
    }
}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.sdk.o
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Iterator
 *  java.util.List
 */
package com.applovin.impl.c;

import com.applovin.impl.c.b;
import com.applovin.impl.c.e;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.s;
import com.applovin.impl.sdk.utils.aa;
import com.applovin.impl.sdk.y;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class c {
    private final List<b> a;

    private c(List<b> list) {
        this.a = list;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public static c a(aa var0, c var1_1, e var2_2, o var3_3) {
        if (var1_1 == null) ** GOTO lbl5
        try {
            block5 : {
                var4_4 = var1_1.a();
                break block5;
lbl5: // 1 sources:
                var4_4 = new ArrayList();
            }
            var7_5 = var0.a("Verification").iterator();
            do {
                if (!var7_5.hasNext()) {
                    return new c((List<b>)var4_4);
                }
                var9_6 = b.a((aa)var7_5.next(), var2_2, var3_3);
                if (var9_6 == null) continue;
                var4_4.add((Object)var9_6);
            } while (true);
        }
        catch (Throwable var5_8) {
            var3_3.F();
            if (y.a()) {
                var3_3.F().b("VastAdVerifications", "Error occurred while initializing", var5_8);
            }
            var3_3.ag().a("VastAdVerifications", var5_8);
            return null;
        }
    }

    public List<b> a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof c)) {
            return false;
        }
        c c2 = (c)object;
        return this.a.equals(c2.a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("VastAdVerification{verifications='");
        stringBuilder.append(this.a);
        stringBuilder.append('\'');
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}


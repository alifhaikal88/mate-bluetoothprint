/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.sdk.utils.r
 *  com.applovin.impl.sdk.w
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Iterator
 *  java.util.List
 */
package com.applovin.impl.a;

import com.applovin.impl.a.b;
import com.applovin.impl.a.e;
import com.applovin.impl.sdk.n;
import com.applovin.impl.sdk.utils.r;
import com.applovin.impl.sdk.w;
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
    public static c a(r var0, c var1_1, e var2_2, n var3_3) {
        if (var1_1 == null) ** GOTO lbl5
        try {
            block4 : {
                var4_4 = var1_1.a();
                break block4;
lbl5: // 1 sources:
                var4_4 = new ArrayList();
            }
            var6_5 = var0.a("Verification").iterator();
            do {
                if (!var6_5.hasNext()) {
                    return new c((List<b>)var4_4);
                }
                var8_6 = b.a((r)var6_5.next(), var2_2, var3_3);
                if (var8_6 == null) continue;
                var4_4.add((Object)var8_6);
            } while (true);
        }
        catch (Throwable var5_8) {
            if (w.a() == false) return null;
            var3_3.A().b("VastAdVerifications", "Error occurred while initializing", var5_8);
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


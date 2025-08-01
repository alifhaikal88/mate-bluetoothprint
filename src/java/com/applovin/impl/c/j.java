/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.impl.sdk.o
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.Map
 */
package com.applovin.impl.c;

import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.s;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.aa;
import com.applovin.impl.sdk.y;
import java.util.Map;

public class j {
    private String a;
    private String b;

    private j() {
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public static j a(aa var0, j var1_1, o var2_2) {
        if (var0 == null) throw new IllegalArgumentException("No node specified.");
        if (var2_2 == null) throw new IllegalArgumentException("No sdk specified.");
        if (var1_1 != null) ** GOTO lbl6
        try {
            var1_1 = new j();
lbl6: // 2 sources:
            if (!StringUtils.isValidString(var1_1.a) && StringUtils.isValidString(var6_3 = var0.c())) {
                var1_1.a = var6_3;
            }
            if (StringUtils.isValidString(var1_1.b) != false) return var1_1;
            var5_4 = (String)var0.b().get((Object)"version");
            if (StringUtils.isValidString(var5_4) == false) return var1_1;
            var1_1.b = var5_4;
            return var1_1;
        }
        catch (Throwable var3_5) {
            var2_2.F();
            if (y.a()) {
                var2_2.F().b("VastSystemInfo", "Error occurred while initializing", var3_5);
            }
            var2_2.ag().a("VastSystemInfo", var3_5);
            return null;
        }
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof j)) {
            return false;
        }
        j j2 = (j)object;
        String string2 = this.a;
        if (string2 != null ? !string2.equals((Object)j2.a) : j2.a != null) {
            return false;
        }
        String string3 = this.b;
        String string4 = j2.b;
        if (string3 != null) {
            return string3.equals((Object)string4);
        }
        return string4 == null;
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
        return n3 + n4;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("VastSystemInfo{name='");
        stringBuilder.append(this.a);
        stringBuilder.append('\'');
        stringBuilder.append(", version='");
        stringBuilder.append(this.b);
        stringBuilder.append('\'');
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}


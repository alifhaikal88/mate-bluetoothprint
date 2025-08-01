/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  android.webkit.URLUtil
 *  com.applovin.impl.sdk.o
 *  java.lang.Enum
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 */
package com.applovin.impl.c;

import android.net.Uri;
import android.webkit.URLUtil;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.s;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.aa;
import com.applovin.impl.sdk.y;

public class i {
    private a a;
    private Uri b;
    private String c;

    private i() {
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    static i a(aa var0, i var1_1, o var2_2) {
        if (var0 == null) throw new IllegalArgumentException("No node specified.");
        if (var2_2 == null) throw new IllegalArgumentException("No sdk specified.");
        if (var1_1 != null) ** GOTO lbl6
        try {
            var1_1 = new i();
lbl6: // 2 sources:
            if (var1_1.b != null) return var1_1;
            if (StringUtils.isValidString(var1_1.c) != false) return var1_1;
            var5_3 = i.a(var0, "StaticResource");
            if (URLUtil.isValidUrl((String)var5_3)) {
                var1_1.b = Uri.parse((String)var5_3);
                var1_1.a = a.b;
                return var1_1;
            }
            var6_4 = i.a(var0, "IFrameResource");
            if (StringUtils.isValidString(var6_4)) {
                var1_1.a = a.c;
                if (URLUtil.isValidUrl((String)var6_4)) {
                    var1_1.b = Uri.parse((String)var6_4);
                    return var1_1;
                }
                var1_1.c = var6_4;
                return var1_1;
            }
            var7_5 = i.a(var0, "HTMLResource");
            if (StringUtils.isValidString(var7_5) == false) return var1_1;
            var1_1.a = a.d;
            if (URLUtil.isValidUrl((String)var7_5)) {
                var1_1.b = Uri.parse((String)var7_5);
                return var1_1;
            }
            var1_1.c = var7_5;
            return var1_1;
        }
        catch (Throwable var3_6) {
            var2_2.F();
            if (y.a()) {
                var2_2.F().b("VastNonVideoResource", "Error occurred while initializing", var3_6);
            }
            var2_2.ag().a("VastNonVideoResource", var3_6);
            return null;
        }
    }

    private static String a(aa aa2, String string2) {
        aa aa3 = aa2.b(string2);
        if (aa3 != null) {
            return aa3.c();
        }
        return null;
    }

    public a a() {
        return this.a;
    }

    public void a(Uri uri) {
        this.b = uri;
    }

    public void a(String string2) {
        this.c = string2;
    }

    public Uri b() {
        return this.b;
    }

    public String c() {
        return this.c;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof i)) {
            return false;
        }
        i i2 = (i)object;
        if (this.a != i2.a) {
            return false;
        }
        Uri uri = this.b;
        if (uri != null ? !uri.equals((Object)i2.b) : i2.b != null) {
            return false;
        }
        String string2 = this.c;
        String string3 = i2.c;
        if (string2 != null) {
            return string2.equals((Object)string3);
        }
        return string3 == null;
    }

    public int hashCode() {
        a a2 = this.a;
        int n2 = a2 != null ? a2.hashCode() : 0;
        int n3 = n2 * 31;
        Uri uri = this.b;
        int n4 = uri != null ? uri.hashCode() : 0;
        int n5 = 31 * (n3 + n4);
        String string2 = this.c;
        int n6 = 0;
        if (string2 != null) {
            n6 = string2.hashCode();
        }
        return n5 + n6;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("VastNonVideoResource{type=");
        stringBuilder.append((Object)this.a);
        stringBuilder.append(", resourceUri=");
        stringBuilder.append((Object)this.b);
        stringBuilder.append(", resourceContents='");
        stringBuilder.append(this.c);
        stringBuilder.append('\'');
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a;
        public static final /* enum */ a b;
        public static final /* enum */ a c;
        public static final /* enum */ a d;
        private static final /* synthetic */ a[] e;

        static {
            a a2;
            a a3;
            a a4;
            a a5;
            a = a3 = new a();
            b = a2 = new a();
            c = a5 = new a();
            d = a4 = new a();
            e = new a[]{a3, a2, a5, a4};
        }

        public static a valueOf(String string2) {
            return (a)Enum.valueOf(a.class, (String)string2);
        }

        public static a[] values() {
            return (a[])e.clone();
        }
    }

}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Enum
 *  java.lang.NoSuchFieldError
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.List
 */
package com.applovin.impl.b.b;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class b {
    public static boolean a(String string2) {
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return false;
        }
        String[] arrstring = string2.split("\\.");
        int n2 = arrstring.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (b.b(arrstring[i2])) continue;
            return false;
        }
        return true;
    }

    public static boolean a(String string2, int n2) {
        boolean bl = false;
        if (string2 != null) {
            bl = false;
            if (n2 >= 0) {
                if (string2.length() <= n2) {
                    return false;
                }
                char c2 = string2.charAt(n2);
                bl = false;
                if (c2 == '1') {
                    bl = true;
                }
            }
        }
        return bl;
    }

    private static boolean b(String string2) {
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            return string2.matches("^[a-zA-Z\\d_-]*$");
        }
        return false;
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
            b = a5 = new a();
            c = a2 = new a();
            d = a4 = new a();
            e = new a[]{a3, a5, a2, a4};
        }

        public static a valueOf(String string2) {
            return (a)Enum.valueOf(a.class, (String)string2);
        }

        public static a[] values() {
            return (a[])e.clone();
        }

        public String toString() {
            int n2 = 1.c[this.ordinal()];
            if (n2 != 1) {
                if (n2 != 2) {
                    if (n2 != 3) {
                        if (n2 != 4) {
                            return "";
                        }
                        return "Dropped Ad Requests";
                    }
                    return "Limited Ads";
                }
                return "Non-personalized Ads";
            }
            return "Personalized Ads";
        }
    }

    public static final class b
    extends Enum<b> {
        public static final /* enum */ b a;
        public static final /* enum */ b b;
        public static final /* enum */ b c;
        public static final /* enum */ b d;
        public static final /* enum */ b e;
        public static final /* enum */ b f;
        public static final /* enum */ b g;
        public static final /* enum */ b h;
        public static final /* enum */ b i;
        public static final /* enum */ b j;
        public static final /* enum */ b k;
        private static final /* synthetic */ b[] m;
        public final int l;

        static {
            b b2;
            b b3;
            b b4;
            b b5;
            b b6;
            b b7;
            b b8;
            b b9;
            b b10;
            b b11;
            b b12;
            a = b3 = new b(1);
            b = b4 = new b(2);
            c = b5 = new b(3);
            d = b8 = new b(4);
            e = b12 = new b(5);
            f = b2 = new b(6);
            g = b9 = new b(7);
            h = b7 = new b(8);
            i = b6 = new b(9);
            j = b11 = new b(10);
            k = b10 = new b(11);
            m = new b[]{b3, b4, b5, b8, b12, b2, b9, b7, b6, b11, b10};
        }

        private b(int n3) {
            this.l = n3;
        }

        public static b valueOf(String string2) {
            return (b)Enum.valueOf(b.class, (String)string2);
        }

        public static b[] values() {
            return (b[])m.clone();
        }
    }

    public static final class c
    extends Enum<c> {
        public static final /* enum */ c a;
        public static final /* enum */ c b;
        public static final /* enum */ c c;
        public static final /* enum */ c d;
        private static final /* synthetic */ c[] e;

        static {
            c c2;
            c c3;
            c c4;
            c c5;
            a = c2 = new c();
            b = c3 = new c();
            c = c5 = new c();
            d = c4 = new c();
            e = new c[]{c2, c3, c5, c4};
        }

        public static c a(int n2) {
            if (n2 != 1) {
                if (n2 != 2) {
                    if (n2 != 3) {
                        return a;
                    }
                    return d;
                }
                return c;
            }
            return b;
        }

        public static c valueOf(String string2) {
            return (c)Enum.valueOf(c.class, (String)string2);
        }

        public static c[] values() {
            return (c[])e.clone();
        }
    }

    public static final class d
    extends Enum<d> {
        public static final /* enum */ d a;
        public static final /* enum */ d b;
        public static final /* enum */ d c;
        public static final /* enum */ d d;
        private static final /* synthetic */ d[] e;

        static {
            d d2;
            d d3;
            d d4;
            d d5;
            a = d3 = new d();
            b = d2 = new d();
            c = d5 = new d();
            d = d4 = new d();
            e = new d[]{d3, d2, d5, d4};
        }

        public static d a(boolean bl, boolean bl2) {
            if (bl && bl2) {
                return c;
            }
            if (bl) {
                return a;
            }
            if (bl2) {
                return b;
            }
            return d;
        }

        public static d valueOf(String string2) {
            return (d)Enum.valueOf(d.class, (String)string2);
        }

        public static d[] values() {
            return (d[])e.clone();
        }

        public String toString() {
            int n2 = 1.b[this.ordinal()];
            if (n2 != 1) {
                if (n2 != 2) {
                    if (n2 != 3) {
                        if (n2 != 4) {
                            return "";
                        }
                        return "No Consent / Legitimate Interest";
                    }
                    return "Consent and Legitimate Interest";
                }
                return "Legitimate Interest";
            }
            return "Consent";
        }
    }

    public static final class e
    extends Enum<e> {
        public static final /* enum */ e a;
        public static final /* enum */ e b;
        public static final /* enum */ e c;
        public static final /* enum */ e d;
        private static final /* synthetic */ e[] f;
        public final List<c> e;

        static {
            e e2;
            e e3;
            e e4;
            e e5;
            a = e3 = new e((List<c>)new ArrayList());
            c[] arrc = new c[]{c.a, c.c};
            b = e5 = new e((List<c>)Arrays.asList((Object[])arrc));
            c[] arrc2 = new c[]{c.a, c.b};
            c = e2 = new e((List<c>)Arrays.asList((Object[])arrc2));
            c[] arrc3 = new c[]{c.a};
            d = e4 = new e((List<c>)Arrays.asList((Object[])arrc3));
            f = new e[]{e3, e5, e2, e4};
        }

        private e(List<c> list) {
            this.e = list;
        }

        public static e valueOf(String string2) {
            return (e)Enum.valueOf(e.class, (String)string2);
        }

        public static e[] values() {
            return (e[])f.clone();
        }

        public String toString() {
            int n2 = 1.a[this.ordinal()];
            if (n2 != 1) {
                if (n2 != 2) {
                    if (n2 != 3) {
                        if (n2 != 4) {
                            return "";
                        }
                        return "Consent or legitimate Interest";
                    }
                    return "Legitimate Interest";
                }
                return "Consent";
            }
            return "Not declared as required by vendor";
        }
    }

}


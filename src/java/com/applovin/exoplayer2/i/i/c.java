/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.applovin.exoplayer2.common.base.Ascii
 *  com.applovin.exoplayer2.l.ai
 *  com.applovin.exoplayer2.l.q
 *  java.lang.CharSequence
 *  java.lang.Float
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.List
 *  java.util.regex.Matcher
 *  java.util.regex.Pattern
 */
package com.applovin.exoplayer2.i.i;

import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Ascii;
import com.applovin.exoplayer2.i.i.d;
import com.applovin.exoplayer2.l.a;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.f;
import com.applovin.exoplayer2.l.q;
import com.applovin.exoplayer2.l.y;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

final class c {
    private static final Pattern a = Pattern.compile((String)"\\[voice=\"([^\"]*)\"\\]");
    private static final Pattern b = Pattern.compile((String)"^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");
    private final y c = new y();
    private final StringBuilder d = new StringBuilder();

    private static char a(y y2, int n2) {
        return (char)y2.d()[n2];
    }

    static String a(y y2, StringBuilder stringBuilder) {
        c.b(y2);
        if (y2.a() == 0) {
            return null;
        }
        String string = c.d(y2, stringBuilder);
        if (!"".equals((Object)string)) {
            return string;
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("");
        stringBuilder2.append((char)y2.h());
        return stringBuilder2.toString();
    }

    private void a(d d2, String string) {
        Object[] arrobject;
        String string2;
        int n2;
        if ("".equals((Object)string)) {
            return;
        }
        int n3 = string.indexOf(91);
        if (n3 != -1) {
            Matcher matcher = a.matcher((CharSequence)string.substring(n3));
            if (matcher.matches()) {
                d2.c(a.b(matcher.group(1)));
            }
            string = string.substring(0, n3);
        }
        if ((n2 = (string2 = (arrobject = ai.a((String)string, (String)"\\."))[0]).indexOf(35)) != -1) {
            d2.b(string2.substring(0, n2));
            d2.a(string2.substring(n2 + 1));
        } else {
            d2.b(string2);
        }
        if (arrobject.length > 1) {
            d2.a((String[])ai.a((Object[])arrobject, (int)1, (int)arrobject.length));
        }
    }

    private static void a(y y2, d d2, StringBuilder stringBuilder) {
        block25 : {
            String string;
            String string2;
            block26 : {
                c.b(y2);
                string = c.d(y2, stringBuilder);
                if ("".equals((Object)string)) {
                    return;
                }
                if (!":".equals((Object)c.a(y2, stringBuilder))) {
                    return;
                }
                c.b(y2);
                string2 = c.c(y2, stringBuilder);
                if (string2 == null) break block25;
                if ("".equals((Object)string2)) {
                    return;
                }
                int n2 = y2.c();
                String string3 = c.a(y2, stringBuilder);
                if (";".equals((Object)string3)) break block26;
                if (!"}".equals((Object)string3)) break block25;
                y2.d(n2);
            }
            if ("color".equals((Object)string)) {
                d2.a(f.b(string2));
                return;
            }
            if ("background-color".equals((Object)string)) {
                d2.b(f.b(string2));
                return;
            }
            boolean bl = "ruby-position".equals((Object)string);
            boolean bl2 = true;
            if (bl) {
                if ("over".equals((Object)string2)) {
                    d2.d((int)bl2);
                    return;
                }
                if ("under".equals((Object)string2)) {
                    d2.d(2);
                    return;
                }
            } else {
                if ("text-combine-upright".equals((Object)string)) {
                    if (!"all".equals((Object)string2) && !string2.startsWith("digits")) {
                        bl2 = false;
                    }
                    d2.d(bl2);
                    return;
                }
                if ("text-decoration".equals((Object)string)) {
                    if ("underline".equals((Object)string2)) {
                        d2.a(bl2);
                        return;
                    }
                } else {
                    if ("font-family".equals((Object)string)) {
                        d2.d(string2);
                        return;
                    }
                    if ("font-weight".equals((Object)string)) {
                        if ("bold".equals((Object)string2)) {
                            d2.b(bl2);
                            return;
                        }
                    } else if ("font-style".equals((Object)string)) {
                        if ("italic".equals((Object)string2)) {
                            d2.c(bl2);
                            return;
                        }
                    } else if ("font-size".equals((Object)string)) {
                        c.a(string2, d2);
                    }
                }
            }
        }
    }

    private static void a(String string, d d2) {
        Matcher matcher = b.matcher((CharSequence)Ascii.toLowerCase((String)string));
        if (!matcher.matches()) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Invalid font-size: '");
            stringBuilder.append(string);
            stringBuilder.append("'.");
            q.c((String)"WebvttCssParser", (String)stringBuilder.toString());
            return;
        }
        String string2 = a.b(matcher.group(2));
        string2.hashCode();
        int n2 = -1;
        switch (string2.hashCode()) {
            default: {
                break;
            }
            case 3592: {
                if (!string2.equals((Object)"px")) break;
                n2 = 2;
                break;
            }
            case 3240: {
                if (!string2.equals((Object)"em")) break;
                n2 = 1;
                break;
            }
            case 37: {
                if (!string2.equals((Object)"%")) break;
                n2 = 0;
            }
        }
        switch (n2) {
            default: {
                throw new IllegalStateException();
            }
            case 2: {
                d2.c(1);
                break;
            }
            case 1: {
                d2.c(2);
                break;
            }
            case 0: {
                d2.c(3);
            }
        }
        d2.a(Float.parseFloat((String)a.b(matcher.group(1))));
    }

    private static String b(y y2, StringBuilder stringBuilder) {
        c.b(y2);
        if (y2.a() < 5) {
            return null;
        }
        if (!"::cue".equals((Object)y2.f(5))) {
            return null;
        }
        int n2 = y2.c();
        String string = c.a(y2, stringBuilder);
        if (string == null) {
            return null;
        }
        if ("{".equals((Object)string)) {
            y2.d(n2);
            return "";
        }
        String string2 = "(".equals((Object)string) ? c.d(y2) : null;
        if (!")".equals((Object)c.a(y2, stringBuilder))) {
            return null;
        }
        return string2;
    }

    static void b(y y2) {
        block0 : do {
            boolean bl = true;
            while (y2.a() > 0 && bl) {
                if (c.e(y2) || c.f(y2)) continue block0;
                bl = false;
            }
            break;
        } while (true);
    }

    private static String c(y y2, StringBuilder stringBuilder) {
        StringBuilder stringBuilder2 = new StringBuilder();
        boolean bl = false;
        while (!bl) {
            int n2 = y2.c();
            String string = c.a(y2, stringBuilder);
            if (string == null) {
                return null;
            }
            if (!"}".equals((Object)string) && !";".equals((Object)string)) {
                stringBuilder2.append(string);
                continue;
            }
            y2.d(n2);
            bl = true;
        }
        return stringBuilder2.toString();
    }

    static void c(y y2) {
        while (!TextUtils.isEmpty((CharSequence)y2.C())) {
        }
    }

    private static String d(y y2) {
        int n2 = y2.c();
        int n3 = y2.b();
        boolean bl = false;
        while (n2 < n3 && !bl) {
            byte[] arrby = y2.d();
            int n4 = n2 + 1;
            bl = (char)arrby[n2] == ')';
            n2 = n4;
        }
        return y2.f(n2 - 1 - y2.c()).trim();
    }

    private static String d(y y2, StringBuilder stringBuilder) {
        boolean bl = false;
        stringBuilder.setLength(0);
        int n2 = y2.c();
        int n3 = y2.b();
        while (n2 < n3 && !bl) {
            char c2 = (char)y2.d()[n2];
            if (!(c2 >= 'A' && c2 <= 'Z' || c2 >= 'a' && c2 <= 'z' || c2 >= '0' && c2 <= '9' || c2 == '#' || c2 == '-' || c2 == '.' || c2 == '_')) {
                bl = true;
                continue;
            }
            ++n2;
            stringBuilder.append(c2);
        }
        y2.e(n2 - y2.c());
        return stringBuilder.toString();
    }

    private static boolean e(y y2) {
        char c2 = c.a(y2, y2.c());
        if (c2 != '\t' && c2 != '\n' && c2 != '\f' && c2 != '\r' && c2 != ' ') {
            return false;
        }
        y2.e(1);
        return true;
    }

    private static boolean f(y y2) {
        int n2 = y2.c();
        int n3 = y2.b();
        byte[] arrby = y2.d();
        if (n2 + 2 <= n3) {
            int n4 = n2 + 1;
            if (arrby[n2] == 47) {
                int n5 = n4 + 1;
                if (arrby[n4] == 42) {
                    int n6;
                    while ((n6 = n5 + 1) < n3) {
                        if ((char)arrby[n5] == '*' && (char)arrby[n6] == '/') {
                            n3 = n5 = n6 + 1;
                            continue;
                        }
                        n5 = n6;
                    }
                    y2.e(n3 - y2.c());
                    return true;
                }
            }
        }
        return false;
    }

    public List<d> a(y y2) {
        String string;
        this.d.setLength(0);
        int n2 = y2.c();
        c.c(y2);
        this.c.a(y2.d(), y2.c());
        this.c.d(n2);
        ArrayList arrayList = new ArrayList();
        while ((string = c.b(this.c, this.d)) != null) {
            if (!"{".equals((Object)c.a(this.c, this.d))) {
                return arrayList;
            }
            d d2 = new d();
            this.a(d2, string);
            String string2 = null;
            boolean bl = false;
            while (!bl) {
                int n3 = this.c.c();
                String string3 = c.a(this.c, this.d);
                boolean bl2 = string3 == null || "}".equals((Object)string3);
                if (!bl2) {
                    this.c.d(n3);
                    c.a(this.c, d2, this.d);
                }
                string2 = string3;
                bl = bl2;
            }
            if (!"}".equals(string2)) continue;
            arrayList.add((Object)d2);
        }
        return arrayList;
    }
}


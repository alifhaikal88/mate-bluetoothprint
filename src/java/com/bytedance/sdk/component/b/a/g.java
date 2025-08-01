/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bytedance.sdk.component.b.a.b.a
 *  com.bytedance.sdk.component.b.a.b.i
 *  java.lang.Character
 *  java.lang.Enum
 *  java.lang.IllegalArgumentException
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.net.MalformedURLException
 *  java.net.URL
 *  java.nio.charset.Charset
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.List
 *  java.util.Objects
 */
package com.bytedance.sdk.component.b.a;

import com.bytedance.sdk.component.b.a.b.i;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public final class g {
    private static final char[] d = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    final String a;
    final String b;
    final int c;
    private final String e;
    private final String f;
    private final List<String> g;
    private final List<String> h;
    private final String i;
    private final String j;

    g(a a2) {
        this.a = a2.a;
        this.e = g.a(a2.b, false);
        this.f = g.a(a2.c, false);
        this.b = a2.d;
        this.c = a2.a();
        this.g = this.a(a2.f, false);
        List<String> list = a2.g != null ? this.a(a2.g, true) : null;
        this.h = list;
        String string2 = a2.h;
        String string3 = null;
        if (string2 != null) {
            string3 = g.a(a2.h, false);
        }
        this.i = string3;
        this.j = a2.toString();
    }

    public static int a(String string2) {
        if (string2.equals((Object)"http")) {
            return 80;
        }
        if (string2.equals((Object)"https")) {
            return 443;
        }
        return -1;
    }

    static String a(String string2, int n2, int n3, String string3, boolean bl, boolean bl2, boolean bl3, boolean bl4, Charset charset) {
        int n4;
        for (int j = n2; j < n3; j += Character.charCount((int)n4)) {
            n4 = string2.codePointAt(j);
            if (!(n4 < 32 || n4 == 127 || n4 >= 128 && bl4 || string3.indexOf(n4) != -1 || n4 == 37 && (!bl || bl2 && !g.a(string2, j, n3)) || n4 == 43 && bl3)) {
                continue;
            }
            com.bytedance.sdk.component.b.a.b.a a2 = new com.bytedance.sdk.component.b.a.b.a();
            a2.a(string2, n2, j);
            g.a(a2, string2, j, n3, string3, bl, bl2, bl3, bl4, charset);
            return a2.c();
        }
        return string2.substring(n2, n3);
    }

    static String a(String string2, int n2, int n3, boolean bl) {
        for (int j = n2; j < n3; ++j) {
            char c2 = string2.charAt(j);
            if (!(c2 == '%' || c2 == '+' && bl)) {
                continue;
            }
            com.bytedance.sdk.component.b.a.b.a a2 = new com.bytedance.sdk.component.b.a.b.a();
            a2.a(string2, n2, j);
            g.a(a2, string2, j, n3, bl);
            return a2.c();
        }
        return string2.substring(n2, n3);
    }

    static String a(String string2, String string3, boolean bl, boolean bl2, boolean bl3, boolean bl4) {
        return g.a(string2, 0, string2.length(), string3, bl, bl2, bl3, bl4, null);
    }

    static String a(String string2, boolean bl) {
        return g.a(string2, 0, string2.length(), bl);
    }

    private List<String> a(List<String> list, boolean bl) {
        int n2 = list.size();
        ArrayList arrayList = new ArrayList(n2);
        for (int j = 0; j < n2; ++j) {
            String string2 = (String)list.get(j);
            String string3 = string2 != null ? g.a(string2, bl) : null;
            arrayList.add((Object)string3);
        }
        return Collections.unmodifiableList((List)arrayList);
    }

    static void a(com.bytedance.sdk.component.b.a.b.a a2, String string2, int n2, int n3, String string3, boolean bl, boolean bl2, boolean bl3, boolean bl4, Charset charset) {
        com.bytedance.sdk.component.b.a.b.a a3 = null;
        while (n2 < n3) {
            int n4 = string2.codePointAt(n2);
            if (!bl || n4 != 9 && n4 != 10 && n4 != 12 && n4 != 13) {
                if (n4 == 43 && bl3) {
                    String string4 = bl ? "+" : "%2B";
                    a2.a(string4);
                } else if (!(n4 < 32 || n4 == 127 || n4 >= 128 && bl4 || string3.indexOf(n4) != -1 || n4 == 37 && (!bl || bl2 && !g.a(string2, n2, n3)))) {
                    a2.a(n4);
                } else {
                    if (a3 == null) {
                        a3 = new com.bytedance.sdk.component.b.a.b.a();
                    }
                    if (charset != null && !charset.equals((Object)i.a)) {
                        a3.a(string2, n2, n2 + Character.charCount((int)n4), charset);
                    } else {
                        a3.a(n4);
                    }
                    while (!a3.a()) {
                        int n5 = 255 & a3.b();
                        a2.b(37);
                        char[] arrc = d;
                        a2.b((int)arrc[15 & n5 >> 4]);
                        a2.b((int)arrc[n5 & 15]);
                    }
                }
            }
            n2 += Character.charCount((int)n4);
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    static void a(com.bytedance.sdk.component.b.a.b.a var0, String var1_1, int var2_2, int var3_3, boolean var4_4) {
        while (var2_2 < var3_3) {
            block4 : {
                block3 : {
                    var5_5 = var1_1.codePointAt(var2_2);
                    if (var5_5 != 37 || (var8_6 = var2_2 + 2) >= var3_3) break block3;
                    var9_7 = i.a((char)var1_1.charAt(var2_2 + 1));
                    var10_8 = i.a((char)var1_1.charAt(var8_6));
                    if (var9_7 == -1 || var10_8 == -1) ** GOTO lbl-1000
                    var0.b(var10_8 + (var9_7 << 4));
                    var2_2 = var8_6;
                    break block4;
                }
                if (var5_5 == 43 && var4_4) {
                    var0.b(32);
                } else lbl-1000: // 2 sources:
                {
                    var0.a(var5_5);
                }
            }
            var2_2 += Character.charCount((int)var5_5);
        }
    }

    static void a(StringBuilder stringBuilder, List<String> list) {
        int n2 = list.size();
        for (int j = 0; j < n2; ++j) {
            stringBuilder.append('/');
            stringBuilder.append((String)list.get(j));
        }
    }

    static boolean a(String string2, int n2, int n3) {
        int n4 = n2 + 2;
        return n4 < n3 && string2.charAt(n2) == '%' && i.a((char)string2.charAt(n2 + 1)) != -1 && i.a((char)string2.charAt(n4)) != -1;
    }

    static List<String> b(String string2) {
        ArrayList arrayList = new ArrayList();
        int n2 = 0;
        while (n2 <= string2.length()) {
            int n3;
            int n4 = string2.indexOf(38, n2);
            if (n4 == -1) {
                n4 = string2.length();
            }
            if ((n3 = string2.indexOf(61, n2)) != -1 && n3 <= n4) {
                arrayList.add((Object)string2.substring(n2, n3));
                arrayList.add((Object)string2.substring(n3 + 1, n4));
            } else {
                arrayList.add((Object)string2.substring(n2, n4));
                arrayList.add(null);
            }
            n2 = n4 + 1;
        }
        return arrayList;
    }

    static void b(StringBuilder stringBuilder, List<String> list) {
        int n2 = list.size();
        for (int j = 0; j < n2; j += 2) {
            String string2 = (String)list.get(j);
            String string3 = (String)list.get(j + 1);
            if (j > 0) {
                stringBuilder.append('&');
            }
            stringBuilder.append(string2);
            if (string3 == null) continue;
            stringBuilder.append('=');
            stringBuilder.append(string3);
        }
    }

    public static g c(String string2) {
        a a2 = new a();
        a.a a3 = a2.a((g)null, string2);
        a.a a4 = a.a.a;
        g g2 = null;
        if (a3 == a4) {
            g2 = a2.b();
        }
        return g2;
    }

    public URL a() {
        try {
            URL uRL = new URL(this.j);
            return uRL;
        }
        catch (MalformedURLException malformedURLException) {
            throw new RuntimeException((Throwable)malformedURLException);
        }
    }

    public String b() {
        if (this.e.isEmpty()) {
            return "";
        }
        int n2 = 3 + this.a.length();
        String string2 = this.j;
        int n3 = i.a((String)string2, (int)n2, (int)string2.length(), (String)":@");
        return this.j.substring(n2, n3);
    }

    public String c() {
        if (this.f.isEmpty()) {
            return "";
        }
        int n2 = 1 + this.j.indexOf(58, 3 + this.a.length());
        int n3 = this.j.indexOf(64);
        return this.j.substring(n2, n3);
    }

    public List<String> d() {
        int n2 = this.j.indexOf(47, 3 + this.a.length());
        String string2 = this.j;
        int n3 = i.a((String)string2, (int)n2, (int)string2.length(), (String)"?#");
        ArrayList arrayList = new ArrayList();
        while (n2 < n3) {
            int n4 = n2 + 1;
            int n5 = i.a((String)this.j, (int)n4, (int)n3, (char)'/');
            arrayList.add((Object)this.j.substring(n4, n5));
            n2 = n5;
        }
        return arrayList;
    }

    public String e() {
        if (this.h == null) {
            return null;
        }
        int n2 = 1 + this.j.indexOf(63);
        String string2 = this.j;
        int n3 = i.a((String)string2, (int)n2, (int)string2.length(), (char)'#');
        return this.j.substring(n2, n3);
    }

    public boolean equals(Object object) {
        return object instanceof g && ((g)object).j.equals((Object)this.j);
    }

    public int hashCode() {
        return this.j.hashCode();
    }

    public String toString() {
        return this.j;
    }

    public static final class com.bytedance.sdk.component.b.a.g$a {
        String a;
        String b = "";
        String c = "";
        String d;
        int e = -1;
        final List<String> f;
        List<String> g;
        String h;

        public com.bytedance.sdk.component.b.a.g$a() {
            ArrayList arrayList;
            this.f = arrayList = new ArrayList();
            arrayList.add((Object)"");
        }

        private com.bytedance.sdk.component.b.a.g$a a(String string2, boolean bl) {
            int n2;
            int n3 = 0;
            do {
                boolean bl2 = (n2 = i.a((String)string2, (int)n3, (int)string2.length(), (String)"/\\")) < string2.length();
                this.a(string2, n3, n2, bl2, bl);
            } while ((n3 = n2 + 1) <= string2.length());
            return this;
        }

        private void a(String string2, int n2, int n3) {
            int n4;
            if (n2 == n3) {
                return;
            }
            char c2 = string2.charAt(n2);
            if (c2 != '/' && c2 != '\\') {
                List<String> list = this.f;
                list.set(list.size() - 1, (Object)"");
            } else {
                this.f.clear();
                this.f.add((Object)"");
            }
            while ((n4 = ++n2) < n3) {
                n2 = i.a((String)string2, (int)n4, (int)n3, (String)"/\\");
                boolean bl = n2 < n3;
                this.a(string2, n4, n2, bl, true);
                if (!bl) continue;
            }
        }

        private void a(String string2, int n2, int n3, boolean bl, boolean bl2) {
            String string3 = g.a(string2, n2, n3, " \"<>^`{}|/\\?#", bl2, false, false, true, null);
            if (this.e(string3)) {
                return;
            }
            if (this.f(string3)) {
                this.c();
                return;
            }
            List<String> list = this.f;
            if (((String)list.get(-1 + list.size())).isEmpty()) {
                List<String> list2 = this.f;
                list2.set(-1 + list2.size(), (Object)string3);
            } else {
                this.f.add((Object)string3);
            }
            if (bl) {
                this.f.add((Object)"");
            }
        }

        /*
         * Enabled force condition propagation
         * Lifted jumps to return sites
         */
        private static int b(String string2, int n2, int n3) {
            if (n3 - n2 < 2) {
                return -1;
            }
            char c2 = string2.charAt(n2);
            if (c2 < 'a' || c2 > 'z') {
                if (c2 < 'A') return -1;
                if (c2 > 'Z') {
                    return -1;
                }
            }
            while (++n2 < n3) {
                char c3 = string2.charAt(n2);
                if (c3 >= 'a' && c3 <= 'z' || c3 >= 'A' && c3 <= 'Z' || c3 >= '0' && c3 <= '9' || c3 == '+' || c3 == '-' || c3 == '.') continue;
                if (c3 != ':') return -1;
                return n2;
            }
            return -1;
        }

        private static int c(String string2, int n2, int n3) {
            char c2;
            int n4 = 0;
            while (n2 < n3 && ((c2 = string2.charAt(n2)) == '\\' || c2 == '/')) {
                ++n4;
                ++n2;
            }
            return n4;
        }

        private void c() {
            List<String> list = this.f;
            if (((String)list.remove(-1 + list.size())).isEmpty() && !this.f.isEmpty()) {
                List<String> list2 = this.f;
                list2.set(-1 + list2.size(), (Object)"");
                return;
            }
            this.f.add((Object)"");
        }

        private static int d(String string2, int n2, int n3) {
            while (n2 < n3) {
                char c2 = string2.charAt(n2);
                if (c2 != ':') {
                    if (c2 == '[') {
                        while (++n2 < n3 && string2.charAt(n2) != ']') {
                        }
                    }
                    ++n2;
                    continue;
                }
                return n2;
            }
            return n3;
        }

        private static String e(String string2, int n2, int n3) {
            return i.a((String)g.a(string2, n2, n3, false));
        }

        private boolean e(String string2) {
            return string2.equals((Object)".") || string2.equalsIgnoreCase("%2e");
            {
            }
        }

        /*
         * Exception decompiling
         */
        private static int f(String var0, int var1, int var2) {
            // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
            // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl20.1 : ICONST_M1 : trying to set 1 previously set to 0
            // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
            // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
            // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
            // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
            // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
            // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
            // org.benf.cfr.reader.entities.g.p(Method.java:396)
            // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
            // org.benf.cfr.reader.entities.d.c(ClassFile.java:773)
            // org.benf.cfr.reader.entities.d.e(ClassFile.java:870)
            // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
            // org.benf.cfr.reader.b.a(Driver.java:128)
            // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
            // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
            // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
            // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
            // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
            // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
            // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
            // java.lang.Thread.run(Thread.java:929)
            throw new IllegalStateException("Decompilation failed");
        }

        private boolean f(String string2) {
            return string2.equals((Object)"..") || string2.equalsIgnoreCase("%2e.") || string2.equalsIgnoreCase(".%2e") || string2.equalsIgnoreCase("%2e%2e");
            {
            }
        }

        int a() {
            int n2 = this.e;
            if (n2 != -1) {
                return n2;
            }
            return g.a(this.a);
        }

        a a(g g2, String string2) {
            block22 : {
                int n2;
                int n3;
                block20 : {
                    block18 : {
                        block21 : {
                            block19 : {
                                n2 = i.a((String)string2, (int)0, (int)string2.length());
                                if (com.bytedance.sdk.component.b.a.g$a.b(string2, n2, n3 = i.b((String)string2, (int)n2, (int)string2.length())) == -1) break block18;
                                if (!string2.regionMatches(true, n2, "https:", 0, 6)) break block19;
                                this.a = "https";
                                n2 += 6;
                                break block20;
                            }
                            if (!string2.regionMatches(true, n2, "http:", 0, 5)) break block21;
                            this.a = "http";
                            n2 += 5;
                            break block20;
                        }
                        return a.c;
                    }
                    if (g2 == null) break block22;
                    this.a = g2.a;
                }
                int n4 = com.bytedance.sdk.component.b.a.g$a.c(string2, n2, n3);
                int n5 = 63;
                int n6 = 35;
                if (n4 < 2 && g2 != null && g2.a.equals((Object)this.a)) {
                    this.b = g2.b();
                    this.c = g2.c();
                    this.d = g2.b;
                    this.e = g2.c;
                    this.f.clear();
                    this.f.addAll(g2.d());
                    if (n2 == n3 || string2.charAt(n2) == n6) {
                        this.d(g2.e());
                    }
                } else {
                    int n7;
                    int n8;
                    int n9 = n2 + n4;
                    boolean bl = false;
                    boolean bl2 = false;
                    while ((n7 = (n8 = i.a((String)string2, (int)n9, (int)n3, (String)"@/\\?#")) != n3 ? (int)string2.charAt(n8) : -1) != -1 && n7 != n6 && n7 != 47 && n7 != 92 && n7 != n5) {
                        if (n7 == 64) {
                            int n10;
                            if (!bl) {
                                int n11 = i.a((String)string2, (int)n9, (int)n8, (char)':');
                                n10 = n8;
                                String string3 = g.a(string2, n9, n11, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                                if (bl2) {
                                    StringBuilder stringBuilder = new StringBuilder();
                                    stringBuilder.append(this.b);
                                    stringBuilder.append("%40");
                                    stringBuilder.append(string3);
                                    string3 = stringBuilder.toString();
                                }
                                this.b = string3;
                                if (n11 != n10) {
                                    this.c = g.a(string2, n11 + 1, n10, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                                    bl = true;
                                }
                                bl2 = true;
                            } else {
                                n10 = n8;
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append(this.c);
                                stringBuilder.append("%40");
                                stringBuilder.append(g.a(string2, n9, n10, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null));
                                this.c = stringBuilder.toString();
                            }
                            n9 = n10 + 1;
                        }
                        n5 = 63;
                        n6 = 35;
                    }
                    int n12 = com.bytedance.sdk.component.b.a.g$a.d(string2, n9, n8);
                    int n13 = n12 + 1;
                    if (n13 < n8) {
                        int n14;
                        this.d = com.bytedance.sdk.component.b.a.g$a.e(string2, n9, n12);
                        this.e = n14 = com.bytedance.sdk.component.b.a.g$a.f(string2, n13, n8);
                        if (n14 == -1) {
                            return a.d;
                        }
                    } else {
                        this.d = com.bytedance.sdk.component.b.a.g$a.e(string2, n9, n12);
                        this.e = g.a(this.a);
                    }
                    if (this.d == null) {
                        return a.e;
                    }
                    n2 = n8;
                }
                int n15 = i.a((String)string2, (int)n2, (int)n3, (String)"?#");
                this.a(string2, n2, n15);
                if (n15 < n3 && string2.charAt(n15) == '?') {
                    int n16 = i.a((String)string2, (int)n15, (int)n3, (char)'#');
                    this.g = g.b(g.a(string2, n15 + 1, n16, " \"'<>#", true, false, true, true, null));
                    n15 = n16;
                }
                if (n15 < n3 && string2.charAt(n15) == '#') {
                    this.h = g.a(string2, 1 + n15, n3, "", true, false, false, false, null);
                }
                return a.a;
            }
            return a.b;
        }

        public com.bytedance.sdk.component.b.a.g$a a(String string2) {
            Objects.requireNonNull((Object)string2, (String)"scheme == null");
            if (string2.equalsIgnoreCase("http")) {
                this.a = "http";
                return this;
            }
            if (string2.equalsIgnoreCase("https")) {
                this.a = "https";
                return this;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("unexpected scheme: ");
            stringBuilder.append(string2);
            throw new IllegalArgumentException(stringBuilder.toString());
        }

        public com.bytedance.sdk.component.b.a.g$a a(String string2, String string3) {
            Objects.requireNonNull((Object)string2, (String)"encodedName == null");
            if (this.g == null) {
                this.g = new ArrayList();
            }
            this.g.add((Object)g.a(string2, " \"'<>#&=", true, false, true, true));
            List<String> list = this.g;
            String string4 = string3 != null ? g.a(string3, " \"'<>#&=", true, false, true, true) : null;
            list.add(string4);
            return this;
        }

        public com.bytedance.sdk.component.b.a.g$a b(String string2) {
            Objects.requireNonNull((Object)string2, (String)"host == null");
            String string3 = com.bytedance.sdk.component.b.a.g$a.e(string2, 0, string2.length());
            if (string3 != null) {
                this.d = string3;
                return this;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("unexpected host: ");
            stringBuilder.append(string2);
            throw new IllegalArgumentException(stringBuilder.toString());
        }

        public g b() {
            if (this.a != null) {
                if (this.d != null) {
                    return new g(this);
                }
                throw new IllegalStateException("host == null");
            }
            throw new IllegalStateException("scheme == null");
        }

        public com.bytedance.sdk.component.b.a.g$a c(String string2) {
            Objects.requireNonNull((Object)string2, (String)"encodedPathSegments == null");
            return this.a(string2, true);
        }

        public com.bytedance.sdk.component.b.a.g$a d(String string2) {
            List<String> list = string2 != null ? g.b(g.a(string2, " \"'<>#", true, false, true, true)) : null;
            this.g = list;
            return this;
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.a);
            stringBuilder.append("://");
            if (!this.b.isEmpty() || !this.c.isEmpty()) {
                stringBuilder.append(this.b);
                if (!this.c.isEmpty()) {
                    stringBuilder.append(':');
                    stringBuilder.append(this.c);
                }
                stringBuilder.append('@');
            }
            if (this.d.indexOf(58) != -1) {
                stringBuilder.append('[');
                stringBuilder.append(this.d);
                stringBuilder.append(']');
            } else {
                stringBuilder.append(this.d);
            }
            int n2 = this.a();
            if (n2 != g.a(this.a)) {
                stringBuilder.append(':');
                stringBuilder.append(n2);
            }
            g.a(stringBuilder, this.f);
            if (this.g != null) {
                stringBuilder.append('?');
                g.b(stringBuilder, this.g);
            }
            if (this.h != null) {
                stringBuilder.append('#');
                stringBuilder.append(this.h);
            }
            return stringBuilder.toString();
        }

        static final class a
        extends Enum<a> {
            public static final /* enum */ a a;
            public static final /* enum */ a b;
            public static final /* enum */ a c;
            public static final /* enum */ a d;
            public static final /* enum */ a e;
            private static final /* synthetic */ a[] f;

            static {
                a a2;
                a a3;
                a a4;
                a a5;
                a a6;
                a = a6 = new a();
                b = a3 = new a();
                c = a4 = new a();
                d = a5 = new a();
                e = a2 = new a();
                f = new a[]{a6, a3, a4, a5, a2};
            }

            public static a valueOf(String string2) {
                return (a)Enum.valueOf(a.class, (String)string2);
            }

            public static a[] values() {
                return (a[])f.clone();
            }
        }

    }

}


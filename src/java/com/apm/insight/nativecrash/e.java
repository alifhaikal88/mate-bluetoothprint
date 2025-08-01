/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.apm.insight.c
 *  com.apm.insight.l.k
 *  com.apm.insight.l.o
 *  java.io.BufferedReader
 *  java.io.Closeable
 *  java.io.File
 *  java.io.FileReader
 *  java.io.Reader
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.HashMap
 *  java.util.Map
 *  java.util.regex.Matcher
 *  java.util.regex.Pattern
 */
package com.apm.insight.nativecrash;

import com.apm.insight.c;
import com.apm.insight.l.k;
import com.apm.insight.l.o;
import com.apm.insight.nativecrash.NativeImpl;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileReader;
import java.io.Reader;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class e {
    private static final Pattern i = Pattern.compile((String)"^pid:\\s(.*),\\stid:\\s(.*),\\sname:\\s(.*)\\s+>>>\\s(.*)\\s<<<$");
    private static final Pattern j = Pattern.compile((String)"^signal\\s(.*),\\scode\\s(.*),\\sfault\\saddr\\s(.*)$");
    private static final Pattern k = Pattern.compile((String)"^Abort message: (.*)$");
    private static final Pattern l = Pattern.compile((String)"^Crash message: (.*)$");
    private static final Pattern m = Pattern.compile((String)"^    \\/(\\w*)\\/.*\\/(.*\\.so)\\s\\(BuildId: ([a-f0-9]*)\\)$");
    private String a;
    private String b;
    private String c;
    private String d;
    private String e;
    private String f;
    private String g;
    private Map<String, String> h = new HashMap();

    public e(File file) {
        this.c(o.b((File)file));
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private void c(File file) {
        BufferedReader bufferedReader;
        block22 : {
            BufferedReader bufferedReader2;
            int n2;
            if (!file.exists()) return;
            if (file.length() == 0L) {
                return;
            }
            bufferedReader = null;
            try {
                bufferedReader2 = new BufferedReader((Reader)new FileReader(file));
                n2 = 0;
            }
            catch (Throwable throwable) {
                // empty catch block
                break block22;
            }
            do {
                block23 : {
                    String string2;
                    String string;
                    block26 : {
                        String string3;
                        block25 : {
                            block24 : {
                                string2 = bufferedReader2.readLine();
                                if (string2 == null || n2 >= 64) break;
                                if (this.a == null && string2.startsWith("pid: ")) {
                                    Matcher matcher = i.matcher((CharSequence)string2);
                                    if (matcher.find() && matcher.groupCount() == 4) {
                                        this.a = matcher.group(1);
                                        this.b = matcher.group(2);
                                        this.d = matcher.group(3);
                                        this.c = matcher.group(4);
                                    }
                                    break block23;
                                }
                                String string4 = this.e;
                                if (string4 == null && string2.startsWith("signal ")) {
                                    Matcher matcher = j.matcher((CharSequence)string2);
                                    if (matcher.find() && matcher.groupCount() == 3) {
                                        String string5 = matcher.group(1).replace((CharSequence)" ", (CharSequence)"");
                                        String string6 = matcher.group(2).replace((CharSequence)" ", (CharSequence)"");
                                        int n3 = string6.indexOf("frompid");
                                        if (n3 > 0) {
                                            StringBuilder stringBuilder = new StringBuilder();
                                            stringBuilder.append(string6.substring(0, n3));
                                            stringBuilder.append(")");
                                            string6 = stringBuilder.toString();
                                        }
                                        StringBuilder stringBuilder = new StringBuilder();
                                        stringBuilder.append("Signal ");
                                        stringBuilder.append(string5);
                                        stringBuilder.append(", Code ");
                                        stringBuilder.append(string6);
                                        stringBuilder.append("\n");
                                        this.e = stringBuilder.toString();
                                    }
                                    break block23;
                                }
                                if (this.f != null || !string2.startsWith("Abort ")) break block24;
                                Matcher matcher = k.matcher((CharSequence)string2);
                                if (!matcher.find() || matcher.groupCount() != 1) break block23;
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("abort message: ");
                                stringBuilder.append(matcher.group(1));
                                stringBuilder.append("\n");
                                string3 = stringBuilder.toString();
                                break block25;
                            }
                            if (this.f != null || !string2.startsWith("Crash ")) break block26;
                            Matcher matcher = l.matcher((CharSequence)string2);
                            if (!matcher.find() || matcher.groupCount() != 1) break block23;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("crash message: ");
                            stringBuilder.append(matcher.group(1));
                            stringBuilder.append("\n");
                            string3 = stringBuilder.toString();
                        }
                        this.f = string3;
                        break block23;
                    }
                    if (this.g == null && string2.startsWith("backtrace:")) {
                        String string7;
                        StringBuilder stringBuilder = new StringBuilder();
                        while ((string7 = bufferedReader2.readLine()) != null && string7.startsWith("    #")) {
                            stringBuilder.append(string7.substring(4));
                            stringBuilder.append('\n');
                        }
                        ++n2;
                        this.g = stringBuilder.toString();
                        break block23;
                    }
                    if (!this.h.isEmpty() || !string2.startsWith("build id:")) break block23;
                    while ((string = bufferedReader2.readLine()) != null && string.contains((CharSequence)"BuildId:")) {
                        Matcher matcher = m.matcher((CharSequence)string);
                        if (!matcher.find()) continue;
                        String string8 = matcher.group(1);
                        String string9 = matcher.group(2);
                        String string10 = matcher.group(3);
                        if (!string8.equals((Object)"data")) continue;
                        this.h.put((Object)string9, (Object)string10);
                    }
                    break;
                }
                ++n2;
            } while (true);
            k.a((Closeable)bufferedReader2);
            return;
            catch (Throwable throwable) {
                bufferedReader = bufferedReader2;
            }
        }
        try {
            void var5_28;
            c.a().a("NPTH_CATCH", (Throwable)var5_28);
            return;
        }
        finally {
            k.a(bufferedReader);
        }
    }

    public String a() {
        return this.g;
    }

    public void a(File file) {
        File file2 = o.b((File)file);
        if (file2.exists()) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((Object)file2.getAbsoluteFile());
            stringBuilder.append(".old");
            file2.renameTo(new File(stringBuilder.toString()));
        }
        NativeImpl.a(file);
        this.c(o.b((File)file));
    }

    public Map<String, String> b() {
        return this.h;
    }

    public void b(File file) {
        this.c(o.b((File)file));
    }

    public String c() {
        String string;
        String string2;
        StringBuilder stringBuilder = new StringBuilder();
        String string3 = this.e;
        if (string3 != null) {
            stringBuilder.append(string3);
        }
        if ((string = this.f) != null) {
            stringBuilder.append(string);
        }
        if ((string2 = this.g) != null) {
            stringBuilder.append(string2);
        }
        return stringBuilder.toString();
    }
}


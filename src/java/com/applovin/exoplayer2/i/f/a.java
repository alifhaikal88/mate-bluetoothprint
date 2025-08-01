/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.Spanned
 *  java.lang.CharSequence
 *  java.lang.IllegalArgumentException
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.regex.Matcher
 *  java.util.regex.Pattern
 */
package com.applovin.exoplayer2.i.f;

import android.text.Spanned;
import com.applovin.exoplayer2.i.a;
import com.applovin.exoplayer2.i.d;
import com.applovin.exoplayer2.i.f;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class a
extends d {
    private static final Pattern a = Pattern.compile((String)"\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*");
    private static final Pattern b = Pattern.compile((String)"\\{\\\\.*?\\}");
    private final StringBuilder c = new StringBuilder();
    private final ArrayList<String> d = new ArrayList();

    public a() {
        super("SubripDecoder");
    }

    private static long a(Matcher matcher, int n2) {
        String string = matcher.group(n2 + 1);
        long l2 = string != null ? 1000L * (60L * (60L * Long.parseLong((String)string))) : 0L;
        long l3 = l2 + 1000L * (60L * Long.parseLong((String)com.applovin.exoplayer2.l.a.b(matcher.group(n2 + 2)))) + 1000L * Long.parseLong((String)com.applovin.exoplayer2.l.a.b(matcher.group(n2 + 3)));
        String string2 = matcher.group(n2 + 4);
        if (string2 != null) {
            l3 += Long.parseLong((String)string2);
        }
        return l3 * 1000L;
    }

    private com.applovin.exoplayer2.i.a a(Spanned spanned, String string) {
        int n2;
        a.a a2;
        block32 : {
            int n3;
            block31 : {
                a2 = new a.a().a((CharSequence)spanned);
                if (string == null) {
                    return a2.e();
                }
                switch (string.hashCode()) {
                    default: {
                        break;
                    }
                    case -685620462: {
                        if (!string.equals((Object)"{\\an9}")) break;
                        n3 = 5;
                        break block31;
                    }
                    case -685620493: {
                        if (!string.equals((Object)"{\\an8}")) break;
                        n3 = 8;
                        break block31;
                    }
                    case -685620524: {
                        if (!string.equals((Object)"{\\an7}")) break;
                        n3 = 2;
                        break block31;
                    }
                    case -685620555: {
                        if (!string.equals((Object)"{\\an6}")) break;
                        n3 = 4;
                        break block31;
                    }
                    case -685620586: {
                        if (!string.equals((Object)"{\\an5}")) break;
                        n3 = 7;
                        break block31;
                    }
                    case -685620617: {
                        if (!string.equals((Object)"{\\an4}")) break;
                        n3 = 1;
                        break block31;
                    }
                    case -685620648: {
                        if (!string.equals((Object)"{\\an3}")) break;
                        n3 = 3;
                        break block31;
                    }
                    case -685620679: {
                        if (!string.equals((Object)"{\\an2}")) break;
                        n3 = 6;
                        break block31;
                    }
                    case -685620710: {
                        if (!string.equals((Object)"{\\an1}")) break;
                        n3 = 0;
                        break block31;
                    }
                }
                n3 = -1;
            }
            if (n3 != 0 && n3 != 1 && n3 != 2) {
                if (n3 != 3 && n3 != 4 && n3 != 5) {
                    a2.b(1);
                } else {
                    a2.b(2);
                }
            } else {
                a2.b(0);
            }
            switch (string.hashCode()) {
                default: {
                    break;
                }
                case -685620462: {
                    if (!string.equals((Object)"{\\an9}")) break;
                    n2 = 5;
                    break block32;
                }
                case -685620493: {
                    if (!string.equals((Object)"{\\an8}")) break;
                    n2 = 4;
                    break block32;
                }
                case -685620524: {
                    if (!string.equals((Object)"{\\an7}")) break;
                    n2 = 3;
                    break block32;
                }
                case -685620555: {
                    if (!string.equals((Object)"{\\an6}")) break;
                    n2 = 8;
                    break block32;
                }
                case -685620586: {
                    if (!string.equals((Object)"{\\an5}")) break;
                    n2 = 7;
                    break block32;
                }
                case -685620617: {
                    if (!string.equals((Object)"{\\an4}")) break;
                    n2 = 6;
                    break block32;
                }
                case -685620648: {
                    if (!string.equals((Object)"{\\an3}")) break;
                    n2 = 2;
                    break block32;
                }
                case -685620679: {
                    if (!string.equals((Object)"{\\an2}")) break;
                    n2 = 1;
                    break block32;
                }
                case -685620710: {
                    if (!string.equals((Object)"{\\an1}")) break;
                    n2 = 0;
                    break block32;
                }
            }
            n2 = -1;
        }
        if (n2 != 0 && n2 != 1 && n2 != 2) {
            if (n2 != 3 && n2 != 4 && n2 != 5) {
                a2.a(1);
            } else {
                a2.a(0);
            }
        } else {
            a2.a(2);
        }
        return a2.a(a.b(a2.c())).a(a.b(a2.b()), 0).e();
    }

    private String a(String string, ArrayList<String> arrayList) {
        String string2 = string.trim();
        StringBuilder stringBuilder = new StringBuilder(string2);
        Matcher matcher = b.matcher((CharSequence)string2);
        int n2 = 0;
        while (matcher.find()) {
            String string3 = matcher.group();
            arrayList.add((Object)string3);
            int n3 = matcher.start() - n2;
            int n4 = string3.length();
            stringBuilder.replace(n3, n3 + n4, "");
            n2 += n4;
        }
        return stringBuilder.toString();
    }

    static float b(int n2) {
        if (n2 != 0) {
            if (n2 != 1) {
                if (n2 == 2) {
                    return 0.92f;
                }
                throw new IllegalArgumentException();
            }
            return 0.5f;
        }
        return 0.08f;
    }

    /*
     * Exception decompiling
     */
    @Override
    protected f a(byte[] var1, int var2, boolean var3) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl15 : ALOAD : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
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
}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mbridge.msdk.e.a.g
 *  com.mbridge.msdk.e.a.k
 *  java.lang.Object
 *  java.lang.String
 *  java.text.ParseException
 *  java.text.SimpleDateFormat
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Comparator
 *  java.util.Date
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Locale
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  java.util.TimeZone
 *  java.util.TreeSet
 */
package com.mbridge.msdk.e.a.a;

import com.mbridge.msdk.e.a.a;
import com.mbridge.msdk.e.a.g;
import com.mbridge.msdk.e.a.k;
import com.mbridge.msdk.e.a.v;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.TreeSet;

public final class e {
    private static long a(String string) {
        long l2;
        block4 : {
            Date date;
            l2 = 0L;
            try {
                date = e.b("EEE, dd MMM yyyy HH:mm:ss zzz").parse(string);
                if (date == null) break block4;
            }
            catch (ParseException parseException) {
                if (!"0".equals((Object)string) && !"-1".equals((Object)string)) {
                    v.a(parseException, "Unable to parse dateStr: %s, falling back to 0", string);
                    return l2;
                }
                v.a("Unable to parse dateStr: %s, falling back to 0", string);
                return l2;
            }
            l2 = date.getTime();
        }
        return l2;
    }

    /*
     * Exception decompiling
     */
    public static a.a a(k var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Underrun type stack
        // org.benf.cfr.reader.b.a.c.e.a(StackSim.java:35)
        // org.benf.cfr.reader.b.b.af.a(OperationFactoryPop.java:20)
        // org.benf.cfr.reader.b.b.e.a(JVMInstr.java:315)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:195)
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

    static String a(long l2) {
        return e.b("EEE, dd MMM yyyy HH:mm:ss 'GMT'").format(new Date(l2));
    }

    public static String a(Map<String, String> map, String string) {
        if (map == null) {
            return string;
        }
        String string2 = (String)map.get((Object)"Content-Type");
        if (string2 != null) {
            String[] arrstring = string2.split(";", 0);
            for (int i2 = 1; i2 < arrstring.length; ++i2) {
                String[] arrstring2 = arrstring[i2].trim().split("=", 0);
                if (arrstring2.length != 2 || !arrstring2[0].equals((Object)"charset")) continue;
                return arrstring2[1];
            }
        }
        return string;
    }

    static List<g> a(List<g> list, a.a a2) {
        ArrayList arrayList;
        block6 : {
            TreeSet treeSet;
            block5 : {
                treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
                if (!list.isEmpty()) {
                    Iterator iterator = list.iterator();
                    while (iterator.hasNext()) {
                        treeSet.add((Object)((g)iterator.next()).a());
                    }
                }
                arrayList = new ArrayList(list);
                if (a2.h == null) break block5;
                if (a2.h.isEmpty()) break block6;
                for (g g2 : a2.h) {
                    if (treeSet.contains((Object)g2.a())) continue;
                    arrayList.add((Object)g2);
                }
                break block6;
            }
            if (!a2.g.isEmpty()) {
                for (Map.Entry entry : a2.g.entrySet()) {
                    if (treeSet.contains(entry.getKey())) continue;
                    arrayList.add((Object)new g((String)entry.getKey(), (String)entry.getValue()));
                }
            }
        }
        return arrayList;
    }

    private static SimpleDateFormat b(String string) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(string, Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone((String)"GMT"));
        return simpleDateFormat;
    }
}


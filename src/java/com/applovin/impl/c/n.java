/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  android.webkit.MimeTypeMap
 *  java.lang.Boolean
 *  java.lang.Enum
 *  java.lang.IllegalArgumentException
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.Comparator
 *  java.util.HashMap
 *  java.util.HashSet
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.Set
 */
package com.applovin.impl.c;

import android.net.Uri;
import android.webkit.MimeTypeMap;
import com.applovin.impl.c.e;
import com.applovin.impl.c.g;
import com.applovin.impl.c.k;
import com.applovin.impl.c.m;
import com.applovin.impl.c.o;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.s;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.aa;
import com.applovin.impl.sdk.y;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class n {
    private List<o> a = Collections.emptyList();
    private List<String> b = Collections.emptyList();
    private int c;
    private Uri d;
    private final Set<k> e = new HashSet();
    private g f;
    private final Map<String, Set<k>> g = new HashMap();

    private n() {
    }

    private n(e e2) {
        this.b = e2.g();
    }

    /*
     * Exception decompiling
     */
    private static int a(String var0, com.applovin.impl.sdk.o var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl74 : ICONST_0 : trying to set 1 previously set to 0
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

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public static n a(aa var0, n var1_1, e var2_2, com.applovin.impl.sdk.o var3_3) {
        if (var0 == null) throw new IllegalArgumentException("No node specified.");
        if (var2_2 == null) throw new IllegalArgumentException("No context specified.");
        if (var3_3 == null) throw new IllegalArgumentException("No sdk specified.");
        if (var1_1 != null) ** GOTO lbl7
        try {
            var1_1 = new n(var2_2);
lbl7: // 2 sources:
            if (var1_1.c == 0 && (var19_4 = var0.b("Duration")) != null && (var20_5 = n.a(var19_4.c(), var3_3)) > 0) {
                var1_1.c = var20_5;
            }
            if ((var6_6 = var0.b("MediaFiles")) != null && (var7_7 = n.a(var6_6, var3_3)) != null && var7_7.size() > 0) {
                var17_8 = var1_1.a;
                if (var17_8 != null) {
                    var7_7.addAll(var17_8);
                }
                var1_1.a = var7_7;
            }
            if ((var8_9 = var0.b("VideoClicks")) != null) {
                if (var1_1.d == null && (var15_10 = var8_9.b("ClickThrough")) != null && StringUtils.isValidString(var16_11 = var15_10.c())) {
                    var1_1.d = Uri.parse((String)var16_11);
                }
                m.a(var8_9.a("ClickTracking"), var1_1.e, var2_2, var3_3);
            }
            if ((var9_12 = var0.b("Icons")) != null && (var11_14 = g.a(var10_13 = var9_12.b("Icon"), var3_3)) != null) {
                var12_15 = var10_13.b("IconClicks");
                if (var12_15 != null && (var13_16 = var12_15.a("IconClickTracking")) != null) {
                    m.a(var13_16, var11_14.a, var2_2, var3_3);
                }
                if ((var14_17 = var10_13.a("IconViewTracking")) != null) {
                    m.a(var14_17, var11_14.b, var2_2, var3_3);
                }
                var1_1.f = var11_14;
            }
            m.a(var0, var1_1.g, var2_2, var3_3);
            return var1_1;
        }
        catch (Throwable var4_18) {
            var3_3.F();
            if (y.a()) {
                var3_3.F().b("VastVideoCreative", "Error occurred while initializing", var4_18);
            }
            var3_3.ag().a("VastVideoCreative", var4_18);
            return null;
        }
    }

    private static List<o> a(aa aa2, com.applovin.impl.sdk.o o2) {
        List<aa> list = aa2.a("MediaFile");
        ArrayList arrayList = new ArrayList(list.size());
        List<String> list2 = CollectionUtils.explode(o2.a(b.fi));
        List<String> list3 = CollectionUtils.explode(o2.a(b.fh));
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            o o3 = o.a((aa)iterator.next(), o2);
            if (o3 == null) continue;
            try {
                String string2;
                String string3 = o3.c();
                if (StringUtils.isValidString(string3) && !list2.contains((Object)string3)) {
                    arrayList.add((Object)o3);
                    continue;
                }
                if (o2.a(b.fj).booleanValue() && StringUtils.isValidString(string2 = MimeTypeMap.getFileExtensionFromUrl((String)o3.b().toString())) && !list3.contains((Object)string2)) {
                    arrayList.add((Object)o3);
                    continue;
                }
                o2.F();
                if (!y.a()) continue;
                y y2 = o2.F();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Video file not supported: ");
                stringBuilder.append((Object)o3);
                y2.d("VastVideoCreative", stringBuilder.toString());
            }
            catch (Throwable throwable) {
                o2.F();
                if (!y.a()) continue;
                y y3 = o2.F();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Failed to validate video file: ");
                stringBuilder.append((Object)o3);
                y3.b("VastVideoCreative", stringBuilder.toString(), throwable);
            }
        }
        return arrayList;
    }

    public o a(a a2, long l2) {
        List<o> list = this.a;
        o o2 = null;
        if (list != null) {
            if (list.size() == 0) {
                return null;
            }
            List<o> list2 = new List<o>(3);
            for (String string2 : this.b) {
                for (o o3 : this.a) {
                    String string3 = o3.c();
                    if (!StringUtils.isValidString(string3) || !string2.equalsIgnoreCase(string3)) continue;
                    list2.add((Object)o3);
                }
                if (list2.isEmpty()) continue;
            }
            if (list2.isEmpty()) {
                list2 = this.a;
            }
            Collections.sort(list2, (Comparator)new Comparator<o>(){

                public int a(o o2, o o3) {
                    return Long.compare((long)o2.d(), (long)o3.d());
                }

                public /* synthetic */ int compare(Object object, Object object2) {
                    return this.a((o)object, (o)object2);
                }
            });
            if (a2 == a.e) {
                o o4;
                Iterator iterator = list2.iterator();
                while (iterator.hasNext() && (o4 = (o)iterator.next()).d() <= l2) {
                    o2 = o4;
                }
                if (o2 != null) {
                    return o2;
                }
                return (o)list2.get(0);
            }
            if (a2 == a.b) {
                return (o)list2.get(0);
            }
            if (a2 == a.c) {
                return (o)list2.get(list2.size() / 2);
            }
            return (o)list2.get(-1 + list2.size());
        }
        return null;
    }

    public List<o> a() {
        return this.a;
    }

    public int b() {
        return this.c;
    }

    public Uri c() {
        return this.d;
    }

    public Set<k> d() {
        return this.e;
    }

    public Map<String, Set<k>> e() {
        return this.g;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof n)) {
            return false;
        }
        n n2 = (n)object;
        if (this.c != n2.c) {
            return false;
        }
        List<o> list = this.a;
        if (list != null ? !list.equals(n2.a) : n2.a != null) {
            return false;
        }
        Uri uri = this.d;
        if (uri != null ? !uri.equals((Object)n2.d) : n2.d != null) {
            return false;
        }
        Set<k> set = this.e;
        if (set != null ? !set.equals(n2.e) : n2.e != null) {
            return false;
        }
        Map<String, Set<k>> map = this.g;
        Map<String, Set<k>> map2 = n2.g;
        if (map != null) {
            return map.equals(map2);
        }
        return map2 == null;
    }

    public g f() {
        return this.f;
    }

    public int hashCode() {
        List<o> list = this.a;
        int n2 = list != null ? list.hashCode() : 0;
        int n3 = 31 * (n2 * 31 + this.c);
        Uri uri = this.d;
        int n4 = uri != null ? uri.hashCode() : 0;
        int n5 = 31 * (n3 + n4);
        Set<k> set = this.e;
        int n6 = set != null ? set.hashCode() : 0;
        int n7 = 31 * (n5 + n6);
        Map<String, Set<k>> map = this.g;
        int n8 = 0;
        if (map != null) {
            n8 = map.hashCode();
        }
        return n7 + n8;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("VastVideoCreative{videoFiles=");
        stringBuilder.append(this.a);
        stringBuilder.append(", durationSeconds=");
        stringBuilder.append(this.c);
        stringBuilder.append(", destinationUri=");
        stringBuilder.append((Object)this.d);
        stringBuilder.append(", clickTrackers=");
        stringBuilder.append(this.e);
        stringBuilder.append(", eventTrackers=");
        stringBuilder.append(this.g);
        stringBuilder.append(", industryIcon=");
        stringBuilder.append((Object)this.f);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    public static final class a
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
            a = a5 = new a();
            b = a4 = new a();
            c = a6 = new a();
            d = a2 = new a();
            e = a3 = new a();
            f = new a[]{a5, a4, a6, a2, a3};
        }

        public static a valueOf(String string2) {
            return (a)Enum.valueOf(a.class, (String)string2);
        }

        public static a[] values() {
            return (a[])f.clone();
        }
    }

}


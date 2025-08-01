/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  android.webkit.MimeTypeMap
 *  com.applovin.impl.sdk.utils.r
 *  com.applovin.impl.sdk.w
 *  java.lang.Boolean
 *  java.lang.Enum
 *  java.lang.IllegalArgumentException
 *  java.lang.Integer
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
package com.applovin.impl.a;

import android.net.Uri;
import android.webkit.MimeTypeMap;
import com.applovin.impl.a.e;
import com.applovin.impl.a.j;
import com.applovin.impl.a.l;
import com.applovin.impl.a.n;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.g;
import com.applovin.impl.sdk.utils.r;
import com.applovin.impl.sdk.w;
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

public class m {
    private List<n> a = Collections.emptyList();
    private List<String> b = Collections.emptyList();
    private int c;
    private Uri d;
    private final Set<j> e = new HashSet();
    private final Map<String, Set<j>> f = new HashMap();

    private m() {
    }

    private m(e e2) {
        this.b = e2.g();
    }

    /*
     * Exception decompiling
     */
    private static int a(String var0, com.applovin.impl.sdk.n var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl71 : ICONST_0 : trying to set 1 previously set to 0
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
    public static m a(r var0, m var1_1, e var2_2, com.applovin.impl.sdk.n var3_3) {
        if (var0 == null) throw new IllegalArgumentException("No node specified.");
        if (var2_2 == null) throw new IllegalArgumentException("No context specified.");
        if (var3_3 == null) throw new IllegalArgumentException("No sdk specified.");
        if (var1_1 != null) ** GOTO lbl7
        try {
            var1_1 = new m(var2_2);
lbl7: // 2 sources:
            if (var1_1.c == 0 && (var11_4 = var0.b("Duration")) != null && (var12_5 = m.a(var11_4.c(), var3_3)) > 0) {
                var1_1.c = var12_5;
            }
            if ((var5_6 = var0.b("MediaFiles")) != null && (var6_7 = m.a(var5_6, var3_3)) != null && var6_7.size() > 0) {
                if (var1_1.a != null) {
                    var6_7.addAll(var1_1.a);
                }
                var1_1.a = var6_7;
            }
            if ((var7_8 = var0.b("VideoClicks")) != null) {
                if (var1_1.d == null && (var8_9 = var7_8.b("ClickThrough")) != null && StringUtils.isValidString(var9_10 = var8_9.c())) {
                    var1_1.d = Uri.parse((String)var9_10);
                }
                l.a((List<r>)var7_8.a("ClickTracking"), var1_1.e, var2_2, var3_3);
            }
            l.a(var0, var1_1.f, var2_2, var3_3);
            return var1_1;
        }
        catch (Throwable var4_11) {
            if (w.a() == false) return null;
            var3_3.A().b("VastVideoCreative", "Error occurred while initializing", var4_11);
            return null;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static List<n> a(r r2, com.applovin.impl.sdk.n n2) {
        List list = r2.a("MediaFile");
        ArrayList arrayList = new ArrayList(list.size());
        List<String> list2 = CollectionUtils.explode(n2.a(b.ej));
        List<String> list3 = CollectionUtils.explode(n2.a(b.ei));
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            n n3 = n.a((r)iterator.next(), n2);
            if (n3 == null) continue;
            try {
                String string;
                String string2 = n3.c();
                if (StringUtils.isValidString(string2) && !list2.contains((Object)string2) || n2.a(b.ek).booleanValue() && StringUtils.isValidString(string = MimeTypeMap.getFileExtensionFromUrl((String)n3.b().toString())) && !list3.contains((Object)string)) {
                    arrayList.add((Object)n3);
                    continue;
                }
                if (!w.a()) continue;
                w w2 = n2.A();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Video file not supported: ");
                stringBuilder.append((Object)n3);
                w2.d("VastVideoCreative", stringBuilder.toString());
            }
            catch (Throwable throwable) {
                if (!w.a()) continue;
                w w3 = n2.A();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Failed to validate video file: ");
                stringBuilder.append((Object)n3);
                w3.b("VastVideoCreative", stringBuilder.toString(), throwable);
                continue;
            }
            break;
        }
        return arrayList;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public n a(a a2) {
        int n2;
        List<n> list = this.a;
        if (list == null || list.size() == 0) return null;
        List<n> list2 = new List<n>(3);
        for (String string : this.b) {
            for (n n3 : this.a) {
                String string2 = n3.c();
                if (!StringUtils.isValidString(string2) || !string.equalsIgnoreCase(string2)) continue;
                list2.add((Object)n3);
            }
            if (list2.isEmpty()) continue;
        }
        if (list2.isEmpty()) {
            list2 = this.a;
        }
        if (g.c()) {
            Collections.sort(list2, (Comparator)new Comparator<n>(){

                public int a(n n2, n n3) {
                    return Integer.compare((int)n2.d(), (int)n3.d());
                }

                public /* synthetic */ int compare(Object object, Object object2) {
                    return this.a((n)object, (n)object2);
                }
            });
        }
        if (a2 == a.b) {
            n2 = 0;
            do {
                return (n)list2.get(n2);
                break;
            } while (true);
        }
        if (a2 == a.c) {
            n2 = list2.size() / 2;
            return (n)list2.get(n2);
        }
        n2 = -1 + list2.size();
        return (n)list2.get(n2);
    }

    public List<n> a() {
        return this.a;
    }

    public int b() {
        return this.c;
    }

    public Uri c() {
        return this.d;
    }

    public Set<j> d() {
        return this.e;
    }

    public Map<String, Set<j>> e() {
        return this.f;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof m)) {
            return false;
        }
        m m2 = (m)object;
        if (this.c != m2.c) {
            return false;
        }
        List<n> list = this.a;
        if (list != null ? !list.equals(m2.a) : m2.a != null) {
            return false;
        }
        Uri uri = this.d;
        if (uri != null ? !uri.equals((Object)m2.d) : m2.d != null) {
            return false;
        }
        Set<j> set = this.e;
        if (set != null ? !set.equals(m2.e) : m2.e != null) {
            return false;
        }
        Map<String, Set<j>> map = this.f;
        Map<String, Set<j>> map2 = m2.f;
        if (map != null) {
            return map.equals(map2);
        }
        return map2 == null;
    }

    public int hashCode() {
        List<n> list = this.a;
        int n2 = list != null ? list.hashCode() : 0;
        int n3 = 31 * (n2 * 31 + this.c);
        Uri uri = this.d;
        int n4 = uri != null ? uri.hashCode() : 0;
        int n5 = 31 * (n3 + n4);
        Set<j> set = this.e;
        int n6 = set != null ? set.hashCode() : 0;
        int n7 = 31 * (n5 + n6);
        Map<String, Set<j>> map = this.f;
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
        stringBuilder.append(this.f);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a = new a();
        public static final /* enum */ a b = new a();
        public static final /* enum */ a c = new a();
        public static final /* enum */ a d = new a();
        private static final /* synthetic */ a[] e;

        static {
            a[] arra = new a[]{a, b, c, d};
            e = arra;
        }

        public static a valueOf(String string) {
            return (a)Enum.valueOf(a.class, (String)string);
        }

        public static a[] values() {
            return (a[])e.clone();
        }
    }

}


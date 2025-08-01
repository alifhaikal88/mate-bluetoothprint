/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.pm.ApplicationInfo
 *  java.lang.Double
 *  java.lang.Enum
 *  java.lang.Integer
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.Set
 *  org.json.JSONObject
 */
package com.ironsource.environment;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import com.ironsource.environment.h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

public class k {
    private static final String a = "k";
    private static final ArrayList<String> b = new ArrayList<String>(){
        {
            this.add((Object)"com.google.market");
            this.add((Object)"com.android.vending");
        }
    };

    /*
     * Exception decompiling
     */
    private static JSONObject a(Context var0, ArrayList<String> var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl35 : ALOAD_2 : trying to set 1 previously set to 0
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

    public static boolean a(Context context) {
        JSONObject jSONObject = k.a(context, b);
        Iterator iterator = jSONObject.keys();
        while (iterator.hasNext()) {
            JSONObject jSONObject2 = jSONObject.optJSONObject((String)iterator.next());
            if (jSONObject2 == null || !jSONObject2.optBoolean("isInstalled")) continue;
            return true;
        }
        return false;
    }

    public static Integer b(Context context) {
        JSONObject jSONObject = k.a(context, (ArrayList<String>)a.a());
        a[] arra = a.values();
        int n2 = arra.length;
        int n3 = 0;
        block0 : for (int i2 = 0; i2 < n2; ++i2) {
            a a2 = arra[i2];
            String[] arrstring = a2.g;
            int n4 = arrstring.length;
            for (int i3 = 0; i3 < n4; ++i3) {
                JSONObject jSONObject2 = jSONObject.optJSONObject(arrstring[i3]);
                if (jSONObject2 == null || !jSONObject2.optBoolean("isInstalled")) continue;
                double d2 = n3;
                double d3 = Math.pow((double)2.0, (double)(-1 + a2.f));
                Double.isNaN((double)d2);
                n3 = (int)(d2 + d3);
                continue block0;
            }
        }
        return n3;
    }

    private static ArrayList<String> c(Context context) {
        List<ApplicationInfo> list = h.p(context);
        ArrayList arrayList = new ArrayList();
        for (ApplicationInfo applicationInfo : list) {
            if (applicationInfo == null) continue;
            arrayList.add((Object)applicationInfo.packageName.toLowerCase());
        }
        return arrayList;
    }

    static final class a
    extends Enum<a> {
        private static /* enum */ a a;
        private static /* enum */ a b;
        private static /* enum */ a c;
        private static /* enum */ a d;
        private static /* enum */ a e;
        private static final Map<String, a> h;
        private static final /* synthetic */ a[] i;
        private final int f;
        private final String[] g;

        static {
            a a2;
            a = new a(2, new String[]{"com.android.vending"});
            b = new a(4, new String[]{"com.google.market"});
            c = new a(5, new String[]{"com.sec.android.app.samsungapps"});
            d = new a(6, new String[]{"com.amazon.venezia"});
            e = a2 = new a(7, new String[]{"com.huawei.appmarket"});
            a[] arra = new a[]{a, b, c, d, a2};
            i = arra;
            h = new HashMap();
            for (a a3 : a.values()) {
                for (String string2 : a3.g) {
                    h.put((Object)string2, (Object)a3);
                }
            }
        }

        private a(int n3, String[] arrstring) {
            this.f = n3;
            this.g = arrstring;
        }

        static /* synthetic */ ArrayList a() {
            return new ArrayList((Collection)h.keySet());
        }

        public static a valueOf(String string2) {
            return (a)Enum.valueOf(a.class, (String)string2);
        }

        public static a[] values() {
            return (a[])i.clone();
        }
    }

}


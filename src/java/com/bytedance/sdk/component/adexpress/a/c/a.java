/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  android.util.Pair
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Iterator
 *  java.util.List
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.bytedance.sdk.component.adexpress.a.c;

import android.text.TextUtils;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

public class a {
    private String a;
    private String b;
    private String c;
    private List<a> d;
    private b e;

    public static a a(JSONObject jSONObject) {
        JSONObject jSONObject2;
        if (jSONObject == null) {
            return null;
        }
        a a2 = new a();
        a2.a(jSONObject.optString("name"));
        a2.b(jSONObject.optString("version"));
        a2.c(jSONObject.optString("main"));
        JSONArray jSONArray = jSONObject.optJSONArray("resources");
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null && jSONArray.length() > 0) {
            for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
                JSONObject jSONObject3 = jSONArray.optJSONObject(i2);
                a a3 = new a();
                a3.a(jSONObject3.optString("url"));
                a3.b(jSONObject3.optString("md5"));
                a3.a(jSONObject3.optInt("level"));
                arrayList.add((Object)a3);
            }
        }
        a2.a((List<a>)arrayList);
        if (jSONObject.has("resources_archive") && (jSONObject2 = jSONObject.optJSONObject("resources_archive")) != null) {
            b b2 = new b();
            b2.a(jSONObject2.optString("url"));
            b2.b(jSONObject2.optString("md5"));
            JSONObject jSONObject4 = jSONObject2.optJSONObject("map");
            if (jSONObject4 != null) {
                Iterator iterator = jSONObject4.keys();
                ArrayList arrayList2 = new ArrayList();
                while (iterator.hasNext()) {
                    String string = (String)iterator.next();
                    arrayList2.add((Object)new Pair((Object)string, (Object)jSONObject4.optString(string)));
                }
                b2.a((List<Pair<String, String>>)arrayList2);
            }
            a2.a(b2);
        }
        if (!a2.f()) {
            return null;
        }
        return a2;
    }

    public static a d(String string) {
        if (string == null) {
            return null;
        }
        try {
            a a2 = a.a(new JSONObject(string));
            return a2;
        }
        catch (Exception exception) {
            return null;
        }
    }

    public String a() {
        return this.a;
    }

    public void a(b b2) {
        this.e = b2;
    }

    public void a(String string) {
        this.a = string;
    }

    public void a(List<a> arrayList) {
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        this.d = arrayList;
    }

    public String b() {
        return this.b;
    }

    public void b(String string) {
        this.b = string;
    }

    public String c() {
        return this.c;
    }

    public void c(String string) {
        this.c = string;
    }

    public b d() {
        return this.e;
    }

    public List<a> e() {
        if (this.d == null) {
            this.d = new ArrayList();
        }
        return this.d;
    }

    public boolean f() {
        return !TextUtils.isEmpty((CharSequence)this.c()) && !TextUtils.isEmpty((CharSequence)this.b()) && !TextUtils.isEmpty((CharSequence)this.a());
    }

    /*
     * Exception decompiling
     */
    public String g() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl143.1 : ACONST_NULL : trying to set 0 previously set to 1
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

    public static class a {
        private String a;
        private String b;
        private int c;

        public String a() {
            return this.a;
        }

        public void a(int n2) {
            this.c = n2;
        }

        public void a(String string) {
            this.a = string;
        }

        public String b() {
            return this.b;
        }

        public void b(String string) {
            this.b = string;
        }

        public int c() {
            return this.c;
        }

        public boolean equals(Object object) {
            if (object instanceof a) {
                String string = this.a;
                return string != null && string.equals((Object)((a)object).a());
            }
            return super.equals(object);
        }
    }

    public static class b {
        private String a;
        private String b;
        private List<Pair<String, String>> c;

        static /* synthetic */ String a(b b2) {
            return b2.a;
        }

        static /* synthetic */ String b(b b2) {
            return b2.b;
        }

        public String a() {
            return this.a;
        }

        public void a(String string) {
            this.a = string;
        }

        public void a(List<Pair<String, String>> list) {
            this.c = list;
        }

        public List<Pair<String, String>> b() {
            return this.c;
        }

        public void b(String string) {
            this.b = string;
        }
    }

}


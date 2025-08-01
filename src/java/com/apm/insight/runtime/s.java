/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  com.apm.insight.c
 *  com.apm.insight.d
 *  com.apm.insight.entity.Header
 *  com.apm.insight.i
 *  com.apm.insight.l.i
 *  com.apm.insight.l.o
 *  com.apm.insight.l.q
 *  java.io.File
 *  java.io.FilenameFilter
 *  java.io.IOException
 *  java.lang.CharSequence
 *  java.lang.Long
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Iterator
 *  java.util.Map
 *  java.util.regex.Matcher
 *  java.util.regex.Pattern
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.apm.insight.runtime;

import android.content.Context;
import android.text.TextUtils;
import com.apm.insight.c;
import com.apm.insight.d;
import com.apm.insight.entity.Header;
import com.apm.insight.i;
import com.apm.insight.l.o;
import com.apm.insight.l.q;
import com.apm.insight.runtime.a.b;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class s {
    private static s a;
    private File b;
    private File c;
    private File d;
    private Context e;
    private a f = null;

    private s(Context context) {
        File file = o.c((Context)context);
        if (!file.exists() || !file.isDirectory() && file.delete()) {
            file.mkdirs();
            b.a();
        }
        this.b = file;
        this.c = new File(file, "did");
        this.d = new File(file, "device_uuid");
        this.e = context;
    }

    public static int a(JSONObject jSONObject, JSONObject jSONObject2) {
        if (Header.c((JSONObject)jSONObject)) {
            return 2;
        }
        if (Header.c((JSONObject)jSONObject2)) {
            return 0;
        }
        if (String.valueOf((Object)jSONObject2.opt("update_version_code")).equals((Object)String.valueOf((Object)jSONObject.opt("update_version_code"))) && Header.d((JSONObject)jSONObject)) {
            return 1;
        }
        return 2;
    }

    public static s a() {
        if (a == null) {
            a = new s(i.g());
        }
        return a;
    }

    private void a(long l2, long l3, JSONObject jSONObject, JSONArray jSONArray) {
        File file = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("");
        stringBuilder.append(l2);
        stringBuilder.append("-");
        stringBuilder.append(l3);
        stringBuilder.append(".ctx");
        File file2 = new File(file, stringBuilder.toString());
        File file3 = this.b;
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("");
        stringBuilder2.append(l2);
        stringBuilder2.append("-");
        stringBuilder2.append(l3);
        stringBuilder2.append(".allData");
        File file4 = new File(file3, stringBuilder2.toString());
        try {
            com.apm.insight.l.i.a((File)file2, (JSONObject)jSONObject, (boolean)false);
            com.apm.insight.l.i.a((File)file4, (JSONArray)jSONArray, (boolean)false);
            this.f = new a(file2);
            return;
        }
        catch (IOException iOException) {
            c.a().a("NPTH_CATCH", (Throwable)iOException);
            return;
        }
    }

    private a c() {
        if (this.f == null) {
            this.d(".ctx");
        }
        return this.f;
    }

    private void c(long l2) {
        try {
            ArrayList<a> arrayList = this.d("");
            if (arrayList.size() <= 6) {
                return;
            }
            for (a a2 : arrayList) {
                if (!a2.b(l2)) continue;
                a2.c();
            }
        }
        catch (Throwable throwable) {
            c.a().a("NPTH_CATCH", throwable);
        }
    }

    private File d(long l2) {
        for (a a2 : this.d(".ctx")) {
            if (l2 < a2.a || l2 > a2.b) continue;
            return a2.c;
        }
        return null;
    }

    private ArrayList<a> d(final String string2) {
        File[] arrfile = this.b.listFiles(new FilenameFilter(){

            public boolean accept(File file, String string22) {
                return string22.endsWith(string2) && Pattern.compile((String)"^\\d{1,13}-\\d{1,13}.*").matcher((CharSequence)string22).matches();
            }
        });
        ArrayList arrayList = new ArrayList();
        if (arrfile == null) {
            return arrayList;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("foundRuntimeContextFiles ");
        stringBuilder.append(arrfile.length);
        q.a((Object)stringBuilder.toString());
        int n2 = arrfile.length;
        a a2 = null;
        for (int i2 = 0; i2 < n2; ++i2) {
            a a3;
            block6 : {
                File file = arrfile[i2];
                a3 = new a(file);
                arrayList.add((Object)a3);
                if (this.f != null || !".ctx".equals((Object)string2)) continue;
                if (a2 == null) break block6;
                try {
                    long l2 = a3.b;
                    long l3 = a2.b;
                    if (l2 < l3) continue;
                }
                catch (Throwable throwable) {
                    c.a().a("NPTH_CATCH", throwable);
                }
            }
            a2 = a3;
            continue;
        }
        if (this.f == null && a2 != null) {
            this.f = a2;
        }
        return arrayList;
    }

    private File e(long l2) {
        for (a a2 : this.d(".allData")) {
            if (l2 < a2.a || l2 > a2.b) continue;
            return a2.c;
        }
        return null;
    }

    private File f(long l2) {
        Iterator iterator = this.d(".ctx").iterator();
        a a2 = null;
        while (iterator.hasNext()) {
            a a3 = (a)iterator.next();
            if (a2 != null && Math.abs((long)(a2.b - l2)) <= Math.abs((long)(a3.b - l2))) continue;
            a2 = a3;
        }
        if (a2 == null) {
            return null;
        }
        return a2.c;
    }

    private File g(long l2) {
        Iterator iterator = this.d(".allData").iterator();
        a a2 = null;
        while (iterator.hasNext()) {
            a a3 = (a)iterator.next();
            if (a2 != null && Math.abs((long)(a2.b - l2)) <= Math.abs((long)(a3.b - l2))) continue;
            a2 = a3;
        }
        if (a2 == null) {
            return null;
        }
        return a2.c;
    }

    public String a(String string2) {
        try {
            string2 = com.apm.insight.l.i.c((String)this.d.getAbsolutePath());
        }
        catch (Throwable throwable) {}
        return string2;
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public JSONObject a(long l2) {
        boolean bl;
        JSONObject jSONObject;
        block9 : {
            File file = this.d(l2);
            if (file == null) {
                file = this.f(l2);
                bl = true;
            } else {
                bl = false;
            }
            jSONObject = null;
            if (file != null) {
                String string2;
                void var8_9;
                block10 : {
                    string2 = com.apm.insight.l.i.c((String)file.getAbsolutePath());
                    try {
                        JSONObject jSONObject2;
                        jSONObject = jSONObject2 = new JSONObject(string2);
                        break block9;
                    }
                    catch (Throwable throwable) {
                        break block10;
                    }
                    catch (Throwable throwable) {
                        string2 = null;
                    }
                }
                d d2 = c.a();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("content :");
                stringBuilder.append(string2);
                d2.a("NPTH_CATCH", (Throwable)new IOException(stringBuilder.toString(), (Throwable)var8_9));
            }
        }
        if (jSONObject == null) return jSONObject;
        if (!bl) return jSONObject;
        try {
            jSONObject.put("unauthentic_version", 1);
            return jSONObject;
        }
        catch (JSONException jSONException) {
            c.a().a("NPTH_CATCH", (Throwable)jSONException);
        }
        return jSONObject;
    }

    public void a(Map<String, Object> map, JSONArray jSONArray) {
        JSONObject jSONObject = Header.a((Context)this.e).a(map);
        if (Header.c((JSONObject)jSONObject)) {
            return;
        }
        long l2 = System.currentTimeMillis();
        a a2 = this.c();
        if (a2 == null) {
            this.a(l2, l2, jSONObject, jSONArray);
            return;
        }
        int n2 = s.a(a2.b(), jSONObject);
        if (n2 != 1) {
            if (n2 != 2) {
                if (n2 == 3) {
                    a2.a(l2);
                }
            } else {
                this.a(l2, l2, jSONObject, jSONArray);
            }
        } else {
            this.a(a2.a, l2, jSONObject, jSONArray);
            com.apm.insight.l.i.a((File)a2.c);
        }
        this.c(l2);
    }

    protected String b() {
        try {
            String string2 = com.apm.insight.l.i.c((String)this.c.getAbsolutePath());
            return string2;
        }
        catch (Throwable throwable) {
            return "0";
        }
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public JSONArray b(long l2) {
        void var4_7;
        String string2;
        block5 : {
            File file = this.e(l2);
            if (file == null) {
                file = this.g(l2);
            }
            if (file == null) return null;
            string2 = com.apm.insight.l.i.c((String)file.getAbsolutePath());
            try {
                return new JSONArray(string2);
            }
            catch (Throwable throwable) {
                break block5;
            }
            catch (Throwable throwable) {
                string2 = null;
            }
        }
        d d2 = c.a();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("content :");
        stringBuilder.append(string2);
        d2.a("NPTH_CATCH", (Throwable)new IOException(stringBuilder.toString(), (Throwable)var4_7));
        return null;
    }

    protected void b(String string2) {
        try {
            com.apm.insight.l.i.a((File)this.c, (String)string2, (boolean)false);
        }
        catch (Throwable throwable) {}
    }

    public void c(String string2) {
        try {
            com.apm.insight.l.i.a((File)this.d, (String)string2, (boolean)false);
        }
        catch (Throwable throwable) {}
    }

    private static class a {
        private long a;
        private long b;
        private File c;
        private JSONObject d;

        /*
         * Enabled aggressive block sorting
         */
        private a(File file) {
            block4 : {
                long l2;
                block3 : {
                    String string2;
                    block2 : {
                        this.d = null;
                        this.c = file;
                        String[] arrstring = file.getName().split("-|\\.");
                        if (arrstring.length < 2) break block2;
                        this.a = Long.parseLong((String)arrstring[0]);
                        l2 = Long.parseLong((String)arrstring[1]);
                        break block3;
                    }
                    String string3 = file.getName();
                    if (TextUtils.isEmpty((CharSequence)string3) || string3.length() < 13 || !TextUtils.isDigitsOnly((CharSequence)(string2 = string3.substring(0, 13)))) break block4;
                    this.a = l2 = Long.parseLong((String)string2);
                }
                this.b = l2;
                return;
            }
        }

        private String a() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.a);
            stringBuilder.append("-");
            stringBuilder.append(this.b);
            stringBuilder.append(".ctx");
            return stringBuilder.toString();
        }

        private void a(long l2) {
            this.b = l2;
            File file = new File(this.c.getParent(), this.a());
            this.c.renameTo(file);
        }

        /*
         * Exception decompiling
         */
        private JSONObject b() {
            // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
            // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl14.1 : ALOAD_0 : trying to set 1 previously set to 0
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

        private boolean b(long l2) {
            long l3;
            long l4 = this.a;
            return l4 > l2 && l4 - l2 > 604800000L || (l3 = this.b) < l2 && l2 - l3 > 604800000L || this.c.lastModified() < l2 && l2 - this.c.lastModified() > 604800000L;
        }

        private void c() {
            this.c.delete();
        }
    }

}


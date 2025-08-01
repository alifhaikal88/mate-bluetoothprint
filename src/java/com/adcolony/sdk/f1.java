/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Boolean
 *  java.lang.Class
 *  java.lang.Integer
 *  java.lang.NullPointerException
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.Map
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.adcolony.sdk;

import com.adcolony.sdk.e1;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

class f1 {
    private final JSONObject a;

    f1() {
        this(new JSONObject());
    }

    f1(String string) throws JSONException {
        this(new JSONObject(string));
    }

    f1(Map<?, ?> map) {
        this(new JSONObject(map));
    }

    f1(JSONObject jSONObject) throws NullPointerException {
        jSONObject.getClass();
        this.a = jSONObject;
    }

    private Iterator<String> c() {
        return this.a.keys();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    double a(String string, double d2) {
        JSONObject jSONObject;
        JSONObject jSONObject2 = jSONObject = this.a;
        synchronized (jSONObject2) {
            return this.a.optDouble(string, d2);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    int a(String string, int n2) {
        JSONObject jSONObject;
        JSONObject jSONObject2 = jSONObject = this.a;
        synchronized (jSONObject2) {
            return this.a.optInt(string, n2);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    long a(String string, long l2) {
        JSONObject jSONObject;
        JSONObject jSONObject2 = jSONObject = this.a;
        synchronized (jSONObject2) {
            return this.a.optLong(string, l2);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    f1 a(String string, e1 e12) throws JSONException {
        JSONObject jSONObject;
        JSONObject jSONObject2 = jSONObject = this.a;
        synchronized (jSONObject2) {
            this.a.put(string, (Object)e12.a());
            return this;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    f1 a(String string, f1 f12) throws JSONException {
        JSONObject jSONObject;
        JSONObject jSONObject2 = jSONObject = this.a;
        synchronized (jSONObject2) {
            this.a.put(string, (Object)f12.a());
            return this;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    f1 a(String string, String string2) throws JSONException {
        JSONObject jSONObject;
        JSONObject jSONObject2 = jSONObject = this.a;
        synchronized (jSONObject2) {
            this.a.put(string, (Object)string2);
            return this;
        }
    }

    JSONObject a() {
        return this.a;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    void a(e1 e12) {
        JSONObject jSONObject;
        JSONObject jSONObject2 = jSONObject = this.a;
        synchronized (jSONObject2) {
            Iterator<String> iterator = this.c();
            while (iterator.hasNext()) {
                if (e12.a((String)iterator.next())) continue;
                iterator.remove();
            }
            return;
        }
    }

    /*
     * Exception decompiling
     */
    void a(f1 var1) {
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

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    void a(String[] arrstring) {
        JSONObject jSONObject;
        JSONObject jSONObject2 = jSONObject = this.a;
        synchronized (jSONObject2) {
            for (String string : arrstring) {
                this.a.remove(string);
            }
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    boolean a(String string) {
        JSONObject jSONObject;
        JSONObject jSONObject2 = jSONObject = this.a;
        synchronized (jSONObject2) {
            Iterator<String> iterator = this.c();
            do {
                if (!iterator.hasNext()) return false;
            } while (!string.equals(iterator.next()));
            return true;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    boolean a(String string, boolean bl) {
        JSONObject jSONObject;
        JSONObject jSONObject2 = jSONObject = this.a;
        synchronized (jSONObject2) {
            return this.a.optBoolean(string, bl);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    int b(String string) throws JSONException {
        JSONObject jSONObject;
        JSONObject jSONObject2 = jSONObject = this.a;
        synchronized (jSONObject2) {
            return this.a.getInt(string);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    f1 b(String string, double d2) throws JSONException {
        JSONObject jSONObject;
        JSONObject jSONObject2 = jSONObject = this.a;
        synchronized (jSONObject2) {
            this.a.put(string, d2);
            return this;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    f1 b(String string, int n2) throws JSONException {
        JSONObject jSONObject;
        JSONObject jSONObject2 = jSONObject = this.a;
        synchronized (jSONObject2) {
            this.a.put(string, n2);
            return this;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    f1 b(String string, long l2) throws JSONException {
        JSONObject jSONObject;
        JSONObject jSONObject2 = jSONObject = this.a;
        synchronized (jSONObject2) {
            this.a.put(string, l2);
            return this;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    f1 b(String string, boolean bl) throws JSONException {
        JSONObject jSONObject;
        JSONObject jSONObject2 = jSONObject = this.a;
        synchronized (jSONObject2) {
            this.a.put(string, bl);
            return this;
        }
    }

    boolean b() {
        return this.d() == 0;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    e1 c(String string) throws JSONException {
        JSONObject jSONObject;
        JSONObject jSONObject2 = jSONObject = this.a;
        synchronized (jSONObject2) {
            return new e1(this.a.getJSONArray(string));
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    boolean c(String string, int n2) throws JSONException {
        JSONObject jSONObject;
        JSONObject jSONObject2 = jSONObject = this.a;
        synchronized (jSONObject2) {
            if (!this.a.has(string)) {
                this.a.put(string, n2);
                return true;
            }
            return false;
        }
    }

    int d() {
        return this.a.length();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    long d(String string) throws JSONException {
        JSONObject jSONObject;
        JSONObject jSONObject2 = jSONObject = this.a;
        synchronized (jSONObject2) {
            return this.a.getLong(string);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    String e(String string) throws JSONException {
        JSONObject jSONObject;
        JSONObject jSONObject2 = jSONObject = this.a;
        synchronized (jSONObject2) {
            return this.a.getString(string);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    void e() {
        JSONObject jSONObject;
        JSONObject jSONObject2 = jSONObject = this.a;
        synchronized (jSONObject2) {
            Iterator<String> iterator = this.c();
            while (iterator.hasNext()) {
                Object object = this.o((String)iterator.next());
                if (!(object == null || object instanceof JSONArray && ((JSONArray)object).length() == 0 || object instanceof JSONObject && ((JSONObject)object).length() == 0) && !object.equals((Object)"")) continue;
                iterator.remove();
            }
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    Map<String, String> f() {
        JSONObject jSONObject;
        HashMap hashMap = new HashMap();
        JSONObject jSONObject2 = jSONObject = this.a;
        synchronized (jSONObject2) {
            Iterator<String> iterator = this.c();
            while (iterator.hasNext()) {
                String string = (String)iterator.next();
                hashMap.put((Object)string, (Object)this.p(string));
            }
            return hashMap;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    boolean f(String string) {
        JSONObject jSONObject;
        JSONObject jSONObject2 = jSONObject = this.a;
        synchronized (jSONObject2) {
            return this.a.optBoolean(string);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    Boolean g(String string) {
        try {
            JSONObject jSONObject;
            JSONObject jSONObject2 = jSONObject = this.a;
            // MONITORENTER : jSONObject2
        }
        catch (JSONException jSONException) {
            return null;
        }
        Boolean bl = this.a.getBoolean(string);
        // MONITOREXIT : jSONObject2
        return bl;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    double h(String string) {
        JSONObject jSONObject;
        JSONObject jSONObject2 = jSONObject = this.a;
        synchronized (jSONObject2) {
            return this.a.optDouble(string);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    Integer i(String string) {
        try {
            JSONObject jSONObject;
            JSONObject jSONObject2 = jSONObject = this.a;
            // MONITORENTER : jSONObject2
        }
        catch (JSONException jSONException) {
            return null;
        }
        Integer n2 = this.a.getInt(string);
        // MONITOREXIT : jSONObject2
        return n2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    int j(String string) {
        JSONObject jSONObject;
        JSONObject jSONObject2 = jSONObject = this.a;
        synchronized (jSONObject2) {
            return this.a.optInt(string);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    e1 k(String string) {
        JSONObject jSONObject;
        JSONObject jSONObject2 = jSONObject = this.a;
        synchronized (jSONObject2) {
            JSONArray jSONArray = this.a.optJSONArray(string);
            if (jSONArray == null) return new e1();
            return new e1(jSONArray);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    e1 l(String string) {
        JSONObject jSONObject;
        JSONObject jSONObject2 = jSONObject = this.a;
        synchronized (jSONObject2) {
            JSONArray jSONArray = this.a.optJSONArray(string);
            if (jSONArray == null) return null;
            return new e1(jSONArray);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    f1 m(String string) {
        JSONObject jSONObject;
        JSONObject jSONObject2 = jSONObject = this.a;
        synchronized (jSONObject2) {
            JSONObject jSONObject3 = this.a.optJSONObject(string);
            if (jSONObject3 == null) return new f1();
            return new f1(jSONObject3);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    f1 n(String string) {
        JSONObject jSONObject;
        JSONObject jSONObject2 = jSONObject = this.a;
        synchronized (jSONObject2) {
            JSONObject jSONObject3 = this.a.optJSONObject(string);
            if (jSONObject3 == null) return null;
            return new f1(jSONObject3);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    Object o(String string) {
        JSONObject jSONObject;
        JSONObject jSONObject2 = jSONObject = this.a;
        synchronized (jSONObject2) {
            if (!this.a.isNull(string)) return this.a.opt(string);
            return null;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    String p(String string) {
        JSONObject jSONObject;
        JSONObject jSONObject2 = jSONObject = this.a;
        synchronized (jSONObject2) {
            return this.a.optString(string);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    String q(String string) {
        JSONObject jSONObject;
        JSONObject jSONObject2 = jSONObject = this.a;
        synchronized (jSONObject2) {
            if (this.a.isNull(string)) return null;
            Object object = this.a.opt(string);
            if (object instanceof String) {
                return (String)object;
            }
            if (object == null) return null;
            return String.valueOf((Object)object);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    void r(String string) {
        JSONObject jSONObject;
        JSONObject jSONObject2 = jSONObject = this.a;
        synchronized (jSONObject2) {
            this.a.remove(string);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public String toString() {
        JSONObject jSONObject;
        JSONObject jSONObject2 = jSONObject = this.a;
        synchronized (jSONObject2) {
            return this.a.toString();
        }
    }
}


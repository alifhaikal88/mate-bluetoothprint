/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.SharedPreferences
 *  android.content.SharedPreferences$Editor
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.CollectionUtils
 *  com.applovin.mediation.MaxAdFormat
 *  java.lang.Boolean
 *  java.lang.Class
 *  java.lang.Float
 *  java.lang.IllegalArgumentException
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.applovin.impl.sdk.c;

import android.content.Context;
import android.content.SharedPreferences;
import com.applovin.impl.sdk.c.a;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.s;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.y;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.sdk.AppLovinSdkSettings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public class c {
    protected final o a;
    protected final Context b;
    protected final SharedPreferences c;
    private final Map<String, Object> d = new HashMap();
    private final Object e = new Object();

    public c(o o2) {
        Context context;
        this.a = o2;
        this.b = context = o.au();
        this.c = context.getSharedPreferences("com.applovin.sdk.1", 0);
        try {
            Class.forName((String)b.class.getName());
            Class.forName((String)a.class.getName());
        }
        catch (Throwable throwable) {}
        this.b();
    }

    private static Object a(String string2, JSONObject jSONObject, Object object) throws JSONException {
        if (object instanceof Boolean) {
            return jSONObject.getBoolean(string2);
        }
        if (object instanceof Float) {
            return Float.valueOf((float)((float)jSONObject.getDouble(string2)));
        }
        if (object instanceof Integer) {
            return jSONObject.getInt(string2);
        }
        if (object instanceof Long) {
            return jSONObject.getLong(string2);
        }
        if (object instanceof String) {
            return jSONObject.getString(string2);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SDK Error: unknown value type: ");
        stringBuilder.append((Object)object.getClass());
        throw new RuntimeException(stringBuilder.toString());
    }

    private String e() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("com.applovin.sdk.");
        stringBuilder.append(w.a(this.a.ax()));
        stringBuilder.append(".");
        return stringBuilder.toString();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public <T> b<T> a(String string2, b<T> b2) {
        Object object;
        Object object2 = object = this.e;
        synchronized (object2) {
            b b3;
            Iterator iterator = b.c().iterator();
            do {
                if (!iterator.hasNext()) return b2;
            } while (!(b3 = (b)iterator.next()).a().equals((Object)string2));
            return b3;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public <T> T a(b<T> b2) {
        Object object;
        if (b2 == null) {
            throw new IllegalArgumentException("No setting type specified");
        }
        Object object2 = object = this.e;
        synchronized (object2) {
            Object object3 = this.d.get((Object)b2.a());
            if (object3 == null) {
                T t2 = b2.b();
                return t2;
            }
            T t3 = b2.a(object3);
            return t3;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a() {
        Object object;
        String string2 = this.e();
        Object object2 = object = this.e;
        synchronized (object2) {
            SharedPreferences.Editor editor = this.c.edit();
            Iterator iterator = b.c().iterator();
            do {
                if (!iterator.hasNext()) {
                    editor.apply();
                    return;
                }
                b b2 = (b)iterator.next();
                Object object3 = this.d.get((Object)b2.a());
                if (object3 == null) continue;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string2);
                stringBuilder.append(b2.a());
                String string3 = stringBuilder.toString();
                this.a.a(string3, object3, editor);
            } while (true);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public <T> void a(b<?> b2, Object object) {
        if (b2 == null) {
            throw new IllegalArgumentException("No setting type specified");
        }
        if (object != null) {
            Object object2;
            Object object3 = object2 = this.e;
            synchronized (object3) {
                this.d.put((Object)b2.a(), object);
                return;
            }
        }
        throw new IllegalArgumentException("No new value specified");
    }

    /*
     * Exception decompiling
     */
    public void a(JSONObject var1_1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 7[WHILELOOP]
        // org.benf.cfr.reader.b.a.a.j.a(Op04StructuredStatement.java:432)
        // org.benf.cfr.reader.b.a.a.j.d(Op04StructuredStatement.java:484)
        // org.benf.cfr.reader.b.a.a.i.a(Op03SimpleStatement.java:607)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:692)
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

    public List<String> b(b<String> b2) {
        return CollectionUtils.explode((String)this.a(b2));
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public void b() {
        var1_1 = this.e();
        var19_3 = var2_2 = this.e;
        // MONITORENTER : var19_3
        ** for (var5_5 : b.c())
lbl-1000: // 1 sources:
        {
            try {
                var11_8 = var5_5.a();
                var12_9 = new StringBuilder();
                var12_9.append(var1_1);
                var12_9.append(var11_8);
                var15_10 = var12_9.toString();
                var17_12 = this.a.a(var15_10, null, (var16_11 = var5_5.b()).getClass(), this.c);
                if (var17_12 == null) continue;
                this.d.put((Object)var5_5.a(), var17_12);
            }
            catch (Throwable var6_6) {
                try {
                    var7_7 = new StringBuilder();
                    var7_7.append("Unable to load \"");
                    var7_7.append(var5_5.a());
                    var7_7.append("\"");
                    y.c("SettingsManager", var7_7.toString(), var6_6);
                    this.a.ag().a("SettingsManager", "initSettings", var6_6);
                    continue;
                }
                catch (Throwable var3_13) {
                    // MONITOREXIT : var19_3
                    throw var3_13;
lbl28: // 1 sources:
                    return;
                }
            }
        }
    }

    public List<MaxAdFormat> c(b<String> b2) {
        ArrayList arrayList = new ArrayList(6);
        Iterator iterator = this.b(b2).iterator();
        while (iterator.hasNext()) {
            arrayList.add((Object)MaxAdFormat.formatFromString((String)((String)iterator.next())));
        }
        return arrayList;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void c() {
        Object object;
        Object object2 = object = this.e;
        synchronized (object2) {
            this.d.clear();
        }
        this.a.a(this.c);
    }

    public boolean d() {
        return this.a.ay().isVerboseLoggingEnabled() || this.a(b.ai).booleanValue();
        {
        }
    }
}


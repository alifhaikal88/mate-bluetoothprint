/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.mediationsdk.impressionData.ImpressionDataListener
 *  com.ironsource.mediationsdk.logger.IronLog
 *  java.lang.Boolean
 *  java.lang.Byte
 *  java.lang.Character
 *  java.lang.Class
 *  java.lang.Double
 *  java.lang.Enum
 *  java.lang.Exception
 *  java.lang.Float
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.Package
 *  java.lang.Short
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.HashMap
 *  java.util.HashSet
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.concurrent.ConcurrentHashMap
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.ironsource.mediationsdk.d;

import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class c {
    private static c a;
    private final HashSet<ImpressionDataListener> b = new HashSet();
    private ConcurrentHashMap<String, List<String>> c = new ConcurrentHashMap();

    c() {
    }

    public static c a() {
        Class<c> class_ = c.class;
        synchronized (c.class) {
            if (a == null) {
                a = new c();
            }
            c c2 = a;
            // ** MonitorExit[var2] (shouldn't be in output)
            return c2;
        }
    }

    private static Object a(Object list) {
        if (list instanceof JSONObject) {
            return c.a((JSONObject)list);
        }
        if (list instanceof JSONArray) {
            list = c.b((JSONArray)list);
        }
        return list;
    }

    public static List<String> a(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
            arrayList.add((Object)jSONArray.getString(i2));
        }
        return arrayList;
    }

    public static Map<String, Object> a(JSONObject jSONObject) {
        HashMap hashMap = new HashMap();
        if (jSONObject == null) {
            return hashMap;
        }
        Iterator iterator = jSONObject.keys();
        while (iterator.hasNext()) {
            String string = (String)iterator.next();
            try {
                hashMap.put((Object)string, c.a(jSONObject.get(string)));
            }
            catch (JSONException jSONException) {
                IronLog ironLog = IronLog.INTERNAL;
                Object[] arrobject = new Object[]{string, jSONException.getMessage()};
                ironLog.error(String.format((String)"Could not put value in map: %s, %s", (Object[])arrobject));
            }
        }
        return hashMap;
    }

    /*
     * Exception decompiling
     */
    public static JSONObject a(Map<String, Object> var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl11 : ALOAD_2 : trying to set 1 previously set to 0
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

    public static /* varargs */ JSONObject a(JSONObject ... arrjSONObject) {
        JSONObject jSONObject = new JSONObject();
        for (int i2 = 0; i2 < 2; ++i2) {
            JSONObject jSONObject2 = arrjSONObject[i2];
            if (jSONObject2 == null) continue;
            Iterator iterator = jSONObject2.keys();
            while (iterator.hasNext()) {
                String string = (String)iterator.next();
                try {
                    jSONObject.put(string, jSONObject2.get(string));
                }
                catch (JSONException jSONException) {
                    IronLog.INTERNAL.error(jSONException.getMessage());
                }
            }
        }
        return jSONObject;
    }

    public static boolean a(String string) {
        try {
            new JSONObject(string);
            return true;
        }
        catch (JSONException jSONException) {
            return false;
        }
    }

    private static Object b(Object object) {
        if (object == null) {
            return null;
        }
        if (!(object instanceof JSONArray)) {
            block13 : {
                block12 : {
                    if (object instanceof JSONObject) {
                        return object;
                    }
                    if (object.equals(JSONObject.NULL)) {
                        return object;
                    }
                    try {
                        if (object instanceof Collection) {
                            return new JSONArray((Collection)object);
                        }
                        if (object.getClass().isArray()) {
                            return new JSONArray((Collection)Arrays.asList((Object[])new Object[]{object}));
                        }
                        if (!(object instanceof Map)) break block12;
                        JSONObject jSONObject = new JSONObject((Map)object);
                        return jSONObject;
                    }
                    catch (Exception exception) {
                        return null;
                    }
                }
                if (!(object instanceof Boolean || object instanceof Byte || object instanceof Character || object instanceof Double || object instanceof Float || object instanceof Integer || object instanceof Long || object instanceof Short)) {
                    if (object instanceof String) {
                        return object;
                    }
                    if (object instanceof Enum) {
                        return object.toString();
                    }
                    if (!object.getClass().getPackage().getName().startsWith("java.")) break block13;
                    object = object.toString();
                }
            }
            return object;
        }
        return object;
    }

    private static List<Object> b(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
            try {
                arrayList.add(c.a(jSONArray.get(i2)));
                continue;
            }
            catch (JSONException jSONException) {
                IronLog ironLog = IronLog.INTERNAL;
                Object[] arrobject = new Object[]{jSONException.getMessage()};
                ironLog.error(String.format((String)"Could not put value into list: %s", (Object[])arrobject));
            }
        }
        return arrayList;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(ImpressionDataListener impressionDataListener) {
        c c2 = this;
        synchronized (c2) {
            this.b.add((Object)impressionDataListener);
            return;
        }
    }

    public void a(String string, List<String> list) {
        this.c.put((Object)string, list);
    }

    public HashSet<ImpressionDataListener> b() {
        return this.b;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(ImpressionDataListener impressionDataListener) {
        c c2 = this;
        synchronized (c2) {
            this.b.remove((Object)impressionDataListener);
            return;
        }
    }

    public ConcurrentHashMap<String, List<String>> c() {
        return this.c;
    }
}


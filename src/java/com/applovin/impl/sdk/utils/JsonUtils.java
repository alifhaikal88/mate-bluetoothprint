/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Bundle
 *  android.text.TextUtils
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Double
 *  java.lang.Exception
 *  java.lang.Float
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.applovin.impl.sdk.utils;

import android.os.Bundle;
import android.text.TextUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.y;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class JsonUtils {
    public static final String EMPTY_JSON = "{}";

    private static Object a(Object list) throws JSONException {
        if (list == JSONObject.NULL) {
            return null;
        }
        if (list instanceof JSONObject) {
            return JsonUtils.toStringObjectMap((JSONObject)list);
        }
        if (list instanceof JSONArray) {
            list = JsonUtils.toList((JSONArray)list);
        }
        return list;
    }

    private static <T> List<T> a(JSONArray jSONArray, List<T> list) throws JSONException {
        if (jSONArray == null) {
            return list;
        }
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
            arrayList.add(JsonUtils.a(jSONArray.get(i2)));
        }
        return arrayList;
    }

    /*
     * Exception decompiling
     */
    public static boolean containsCaseInsensitiveString(String var0, JSONArray var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl25.1 : ICONST_0 : trying to set 1 previously set to 0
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
     * Exception decompiling
     */
    public static JSONArray deepCopy(JSONArray var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl63 : IINC : trying to set 1 previously set to 0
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
     * Exception decompiling
     */
    public static JSONObject deepCopy(JSONObject var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl8 : ALOAD_2 : trying to set 1 previously set to 0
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

    public static JSONObject deserialize(String string2) {
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(string2);
            return jSONObject;
        }
        catch (Throwable throwable) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Failed to deserialize into JSON: ");
            stringBuilder.append(string2);
            y.d("JsonUtils", stringBuilder.toString(), throwable);
            return null;
        }
    }

    public static Boolean getBoolean(JSONObject jSONObject, String string2, Boolean bl) {
        if (jSONObject != null && jSONObject.has(string2)) {
            try {
                Boolean bl2 = jSONObject.getBoolean(string2);
                return bl2;
            }
            catch (JSONException jSONException) {
                boolean bl3 = true;
                int n2 = bl != null && bl != false ? 1 : 0;
                if (JsonUtils.getInt(jSONObject, string2, n2) <= 0) {
                    bl3 = false;
                }
                return bl3;
            }
        }
        return bl;
    }

    public static double getDouble(JSONObject jSONObject, String string2, double d2) {
        if (jSONObject != null && jSONObject.has(string2)) {
            try {
                double d3 = jSONObject.getDouble(string2);
                return d3;
            }
            catch (JSONException jSONException) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Failed to retrieve double property for key = ");
                stringBuilder.append(string2);
                y.d("JsonUtils", stringBuilder.toString(), jSONException);
            }
        }
        return d2;
    }

    public static float getFloat(JSONObject jSONObject, String string2, float f2) {
        if (jSONObject != null && jSONObject.has(string2)) {
            double d2;
            try {
                d2 = jSONObject.getDouble(string2);
            }
            catch (JSONException jSONException) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Failed to retrieve float property for key = ");
                stringBuilder.append(string2);
                y.d("JsonUtils", stringBuilder.toString(), jSONException);
            }
            if (-3.4028234663852886E38 < d2 && d2 < 3.4028234663852886E38) {
                return (float)d2;
            }
        }
        return f2;
    }

    public static Float getFloat(JSONObject jSONObject, String string2, Float f2) {
        if (jSONObject != null && jSONObject.has(string2)) {
            double d2;
            try {
                d2 = jSONObject.getDouble(string2);
            }
            catch (JSONException jSONException) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Failed to retrieve float property for key = ");
                stringBuilder.append(string2);
                y.d("JsonUtils", stringBuilder.toString(), jSONException);
            }
            if (-3.4028234663852886E38 < d2 && d2 < 3.4028234663852886E38) {
                Float f3 = Float.valueOf((float)((float)d2));
                return f3;
            }
        }
        return f2;
    }

    public static int getInt(JSONObject jSONObject, String string2, int n2) {
        if (jSONObject != null && jSONObject.has(string2)) {
            try {
                int n3 = jSONObject.getInt(string2);
                return n3;
            }
            catch (JSONException jSONException) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Failed to retrieve int property for key = ");
                stringBuilder.append(string2);
                y.d("JsonUtils", stringBuilder.toString(), jSONException);
            }
        }
        return n2;
    }

    public static List<Integer> getIntegerList(JSONObject jSONObject, String string2, List<Integer> list) {
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, string2, null);
        if (jSONArray != null) {
            list = JsonUtils.toIntegerList(jSONArray);
        }
        return list;
    }

    public static JSONArray getJSONArray(Object object) {
        if (object == null) {
            return new JSONArray();
        }
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(object);
        return jSONArray;
    }

    public static JSONArray getJSONArray(JSONObject jSONObject, String string2, JSONArray jSONArray) {
        if (jSONObject != null && jSONObject.has(string2)) {
            try {
                JSONArray jSONArray2 = jSONObject.getJSONArray(string2);
                return jSONArray2;
            }
            catch (JSONException jSONException) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Failed to retrieve JSON array for key = ");
                stringBuilder.append(string2);
                y.d("JsonUtils", stringBuilder.toString(), jSONException);
            }
        }
        return jSONArray;
    }

    public static JSONObject getJSONObject(JSONArray jSONArray, int n2, JSONObject jSONObject) {
        if (jSONArray != null && n2 < jSONArray.length()) {
            try {
                JSONObject jSONObject2 = jSONArray.getJSONObject(n2);
                return jSONObject2;
            }
            catch (JSONException jSONException) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Failed to retrieve JSON object from array for index = ");
                stringBuilder.append(n2);
                y.d("JsonUtils", stringBuilder.toString(), jSONException);
            }
        }
        return jSONObject;
    }

    public static JSONObject getJSONObject(JSONObject jSONObject, String string2) {
        return JsonUtils.getJSONObject(jSONObject, string2, null);
    }

    public static JSONObject getJSONObject(JSONObject jSONObject, String string2, JSONObject jSONObject2) {
        if (jSONObject != null && jSONObject.has(string2)) {
            try {
                JSONObject jSONObject3 = jSONObject.getJSONObject(string2);
                return jSONObject3;
            }
            catch (JSONException jSONException) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Failed to retrieve JSON property for key = ");
                stringBuilder.append(string2);
                y.d("JsonUtils", stringBuilder.toString(), jSONException);
            }
        }
        return jSONObject2;
    }

    /*
     * Exception decompiling
     */
    public static List getList(JSONObject var0, String var1, List var2) {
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

    public static long getLong(JSONObject jSONObject, String string2, long l2) {
        if (jSONObject != null && jSONObject.has(string2)) {
            try {
                long l3 = jSONObject.getLong(string2);
                return l3;
            }
            catch (JSONException jSONException) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Failed to retrieve long property for key = ");
                stringBuilder.append(string2);
                y.d("JsonUtils", stringBuilder.toString(), jSONException);
            }
        }
        return l2;
    }

    public static Object getObject(JSONObject jSONObject, String string2, Object object) {
        if (jSONObject != null && jSONObject.has(string2)) {
            try {
                Object object2 = jSONObject.get(string2);
                if (object2 != null) {
                    return object2;
                }
            }
            catch (JSONException jSONException) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Failed to retrieve Object for key = ");
                stringBuilder.append(string2);
                y.d("JsonUtils", stringBuilder.toString(), jSONException);
            }
        }
        return object;
    }

    public static Object getObjectAtIndex(JSONArray jSONArray, int n2, Object object) {
        if (jSONArray != null && jSONArray.length() > n2) {
            try {
                Object object2 = jSONArray.get(n2);
                return object2;
            }
            catch (JSONException jSONException) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Failed to retrieve object at index ");
                stringBuilder.append(n2);
                stringBuilder.append(" for JSON array");
                y.d("JsonUtils", stringBuilder.toString(), jSONException);
            }
        }
        return object;
    }

    public static String getString(JSONObject jSONObject, String string2, String string3) {
        if (jSONObject != null) {
            try {
                if (jSONObject.has(string2)) {
                    String string4 = jSONObject.getString(string2);
                    return string4;
                }
            }
            catch (Exception exception) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Failed to retrieve string property for key = ");
                stringBuilder.append(string2);
                y.d("JsonUtils", stringBuilder.toString(), exception);
            }
        }
        return string3;
    }

    public static JSONObject jsonObjectFromJsonString(String string2, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject(string2);
            return jSONObject2;
        }
        catch (JSONException jSONException) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Failed to convert JSON string '");
            stringBuilder.append(string2);
            stringBuilder.append("' to JSONObject");
            y.d("JsonUtils", stringBuilder.toString(), jSONException);
            return jSONObject;
        }
    }

    public static String maybeConvertToIndentedString(String string2, int n2) {
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return string2;
        }
        try {
            string2 = new JSONObject(string2).toString(n2);
        }
        catch (JSONException jSONException) {}
        return string2;
    }

    public static String maybeConvertToIndentedString(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            String string2 = jSONObject.toString(4);
            return string2;
        }
        catch (JSONException jSONException) {
            return jSONObject.toString();
        }
    }

    public static <T> List<T> optList(JSONArray jSONArray, List<T> list) {
        try {
            List<T> list2 = JsonUtils.a(jSONArray, list);
            return list2;
        }
        catch (JSONException jSONException) {
            return list;
        }
    }

    public static void putAll(JSONObject jSONObject, Map<String, ?> map) {
        if (jSONObject != null) {
            if (map == null) {
                return;
            }
            for (Map.Entry entry : map.entrySet()) {
                String string2 = (String)entry.getKey();
                Object object = entry.getValue();
                if (object == null) continue;
                JsonUtils.putObject(jSONObject, string2, object);
            }
        }
    }

    public static void putAll(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject != null) {
            if (jSONObject2 == null) {
                return;
            }
            Iterator iterator = jSONObject2.keys();
            while (iterator.hasNext()) {
                String string2 = (String)iterator.next();
                Object object = JsonUtils.getObject(jSONObject2, string2, null);
                if (object == null) continue;
                JsonUtils.putObject(jSONObject, string2, object);
            }
        }
    }

    public static void putBoolean(JSONObject jSONObject, String string2, boolean bl) {
        if (jSONObject != null) {
            try {
                jSONObject.put(string2, bl);
                return;
            }
            catch (JSONException jSONException) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Failed to put boolean property for key = ");
                stringBuilder.append(string2);
                y.d("JsonUtils", stringBuilder.toString(), jSONException);
            }
        }
    }

    public static void putDouble(JSONObject jSONObject, String string2, double d2) {
        if (jSONObject != null) {
            try {
                jSONObject.put(string2, d2);
                return;
            }
            catch (JSONException jSONException) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Failed to put double property for key = ");
                stringBuilder.append(string2);
                y.d("JsonUtils", stringBuilder.toString(), jSONException);
            }
        }
    }

    public static void putInt(JSONObject jSONObject, String string2, int n2) {
        if (jSONObject != null) {
            try {
                jSONObject.put(string2, n2);
                return;
            }
            catch (JSONException jSONException) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Failed to put int property for key = ");
                stringBuilder.append(string2);
                y.d("JsonUtils", stringBuilder.toString(), jSONException);
            }
        }
    }

    public static void putJSONObject(JSONObject jSONObject, String string2, JSONObject jSONObject2) {
        if (jSONObject != null) {
            try {
                jSONObject.put(string2, (Object)jSONObject2);
                return;
            }
            catch (JSONException jSONException) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Failed to put JSON property for key = ");
                stringBuilder.append(string2);
                y.d("JsonUtils", stringBuilder.toString(), jSONException);
            }
        }
    }

    public static void putJSONObjectIfValid(JSONObject jSONObject, String string2, JSONObject jSONObject2) {
        if (jSONObject2 != null) {
            if (jSONObject2.length() == 0) {
                return;
            }
            JsonUtils.putJSONObject(jSONObject, string2, jSONObject2);
        }
    }

    public static void putJsonArray(JSONObject jSONObject, String string2, JSONArray jSONArray) {
        if (jSONObject != null) {
            try {
                jSONObject.put(string2, (Object)jSONArray);
                return;
            }
            catch (JSONException jSONException) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Failed to put JSONArray property for key = ");
                stringBuilder.append(string2);
                y.d("JsonUtils", stringBuilder.toString(), jSONException);
            }
        }
    }

    public static void putJsonArrayIfValid(JSONObject jSONObject, String string2, JSONArray jSONArray) {
        if (jSONArray != null) {
            if (jSONArray.length() == 0) {
                return;
            }
            JsonUtils.putJsonArray(jSONObject, string2, jSONArray);
        }
    }

    public static void putLong(JSONObject jSONObject, String string2, long l2) {
        if (jSONObject != null) {
            try {
                jSONObject.put(string2, l2);
                return;
            }
            catch (JSONException jSONException) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Failed to put long property for key = ");
                stringBuilder.append(string2);
                y.d("JsonUtils", stringBuilder.toString(), jSONException);
            }
        }
    }

    public static void putObject(JSONObject jSONObject, String string2, Object object) {
        if (jSONObject != null) {
            try {
                jSONObject.put(string2, object);
                return;
            }
            catch (JSONException jSONException) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Failed to put Object property for key = ");
                stringBuilder.append(string2);
                y.d("JsonUtils", stringBuilder.toString(), jSONException);
            }
        }
    }

    public static void putString(JSONObject jSONObject, String string2, String string3) {
        if (jSONObject != null) {
            try {
                jSONObject.put(string2, (Object)string3);
                return;
            }
            catch (JSONException jSONException) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Failed to put String property for key = ");
                stringBuilder.append(string2);
                y.d("JsonUtils", stringBuilder.toString(), jSONException);
            }
        }
    }

    public static void putStringIfValid(JSONObject jSONObject, String string2, String string3) {
        if (StringUtils.isValidString(string2) && StringUtils.isValidString(string3)) {
            JsonUtils.putString(jSONObject, string2, string3);
        }
    }

    public static void removeObjectsForKeys(JSONObject jSONObject, String[] arrstring) {
        int n2 = arrstring.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            jSONObject.remove(arrstring[i2]);
        }
    }

    /*
     * Exception decompiling
     */
    public static JSONObject shallowCopy(JSONObject var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl8 : ALOAD_2 : trying to set 1 previously set to 0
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
     * Exception decompiling
     */
    public static Bundle toBundle(Object var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl24 : ALOAD_1 : trying to set 1 previously set to 0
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

    public static Bundle toBundle(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.length() != 0) {
            Bundle bundle = new Bundle();
            Iterator iterator = jSONObject.keys();
            while (iterator.hasNext()) {
                String string2 = (String)iterator.next();
                if (jSONObject.isNull(string2)) {
                    bundle.putString(string2, null);
                    continue;
                }
                Object object = jSONObject.opt(string2);
                if (object instanceof JSONObject) {
                    bundle.putBundle(string2, JsonUtils.toBundle((JSONObject)object));
                    continue;
                }
                if (object instanceof JSONArray) {
                    JSONArray jSONArray = (JSONArray)object;
                    int n2 = jSONArray.length();
                    if (n2 == 0) {
                        bundle.putStringArrayList(string2, new ArrayList(0));
                        continue;
                    }
                    if (JsonUtils.getObjectAtIndex(jSONArray, 0, null) instanceof String) {
                        ArrayList arrayList = new ArrayList(jSONArray.length());
                        for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
                            arrayList.add((Object)((String)JsonUtils.getObjectAtIndex(jSONArray, i2, null)));
                        }
                        bundle.putStringArrayList(string2, arrayList);
                        continue;
                    }
                    bundle.putParcelableArrayList(string2, JsonUtils.toBundle(jSONArray));
                    continue;
                }
                if (object instanceof Boolean) {
                    bundle.putBoolean(string2, ((Boolean)object).booleanValue());
                    continue;
                }
                if (object instanceof String) {
                    bundle.putString(string2, (String)object);
                    continue;
                }
                if (object instanceof Integer) {
                    bundle.putInt(string2, ((Integer)object).intValue());
                    continue;
                }
                if (object instanceof Long) {
                    bundle.putLong(string2, ((Long)object).longValue());
                    continue;
                }
                if (!(object instanceof Double)) continue;
                bundle.putDouble(string2, ((Double)object).doubleValue());
            }
            return bundle;
        }
        return new Bundle();
    }

    public static ArrayList<Bundle> toBundle(JSONArray jSONArray) {
        if (jSONArray != null && jSONArray.length() != 0) {
            ArrayList arrayList = new ArrayList(jSONArray.length());
            for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
                arrayList.add((Object)JsonUtils.toBundle(jSONArray.optJSONObject(i2)));
            }
            return arrayList;
        }
        return new ArrayList();
    }

    public static List<Integer> toIntegerList(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
            try {
                arrayList.add((Object)((Integer)jSONArray.get(i2)));
                continue;
            }
            catch (Throwable throwable) {}
        }
        return arrayList;
    }

    public static <T> List<T> toList(JSONArray jSONArray) throws JSONException {
        return JsonUtils.a(jSONArray, new ArrayList());
    }

    public static Map<String, String> toStringMap(JSONObject jSONObject) throws JSONException {
        HashMap hashMap = new HashMap();
        Iterator iterator = jSONObject.keys();
        while (iterator.hasNext()) {
            String string2 = (String)iterator.next();
            hashMap.put((Object)string2, (Object)JsonUtils.a(jSONObject.get(string2)).toString());
        }
        return hashMap;
    }

    public static Map<String, Object> toStringObjectMap(String string2) {
        try {
            Map<String, Object> map = JsonUtils.toStringObjectMap(new JSONObject(string2));
            return map;
        }
        catch (JSONException jSONException) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Failed to convert json string '");
            stringBuilder.append(string2);
            stringBuilder.append("' to map");
            y.d("JsonUtils", stringBuilder.toString(), jSONException);
            return new HashMap();
        }
    }

    public static Map<String, Object> toStringObjectMap(JSONObject jSONObject) throws JSONException {
        HashMap hashMap = new HashMap();
        Iterator iterator = jSONObject.keys();
        while (iterator.hasNext()) {
            String string2 = (String)iterator.next();
            hashMap.put((Object)string2, JsonUtils.a(jSONObject.get(string2)));
        }
        return hashMap;
    }

    /*
     * Exception decompiling
     */
    public static Map<String, String> tryToStringMap(JSONObject var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl8 : ALOAD_2 : trying to set 1 previously set to 0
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

    public static boolean valueExists(JSONArray jSONArray, Object object) {
        if (jSONArray != null) {
            if (object == null) {
                return false;
            }
            for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
                if (!object.equals(JsonUtils.getObjectAtIndex(jSONArray, i2, null))) continue;
                return true;
            }
        }
        return false;
    }

    public static boolean valueExists(JSONObject jSONObject, String string2) {
        return jSONObject != null && jSONObject.has(string2);
    }
}


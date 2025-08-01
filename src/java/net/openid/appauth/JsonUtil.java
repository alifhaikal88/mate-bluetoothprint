/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  dalvik.annotation.MethodParameters
 *  java.lang.Boolean
 *  java.lang.IllegalStateException
 *  java.lang.Iterable
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.LinkedHashMap
 *  java.util.List
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package net.openid.appauth;

import android.net.Uri;
import dalvik.annotation.MethodParameters;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.openid.appauth.Preconditions;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

final class JsonUtil {
    private JsonUtil() {
        throw new IllegalStateException("This type is not intended to be instantiated");
    }

    @MethodParameters(accessFlags={0, 0}, names={"json", "field"})
    public static <T> T get(JSONObject jSONObject, Field<T> field) {
        T t2;
        try {
            if (!jSONObject.has(field.key)) {
                return field.defaultValue;
            }
            t2 = field.convert(jSONObject.getString(field.key));
        }
        catch (JSONException jSONException) {
            throw new IllegalStateException("unexpected JSONException", (Throwable)jSONException);
        }
        return t2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @MethodParameters(accessFlags={0, 0}, names={"json", "field"})
    public static <T> List<T> get(JSONObject jSONObject, ListField<T> listField) {
        block6 : {
            if (!jSONObject.has(listField.key)) {
                return listField.defaultValue;
            }
            Object object = jSONObject.get(listField.key);
            if (!(object instanceof JSONArray)) break block6;
            JSONArray jSONArray = (JSONArray)object;
            ArrayList arrayList = new ArrayList();
            int n2 = 0;
            do {
                if (n2 >= jSONArray.length()) return arrayList;
                arrayList.add(listField.convert(jSONArray.getString(n2)));
                ++n2;
            } while (true);
        }
        try {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(listField.key);
            stringBuilder.append(" does not contain the expected JSON array");
            throw new IllegalStateException(stringBuilder.toString());
        }
        catch (JSONException jSONException) {
            IllegalStateException illegalStateException = new IllegalStateException("unexpected JSONException", (Throwable)jSONException);
            throw illegalStateException;
        }
    }

    @MethodParameters(accessFlags={0, 0}, names={"json", "field"})
    public static JSONObject getJsonObjectIfDefined(JSONObject jSONObject, String string2) throws JSONException {
        Preconditions.checkNotNull(jSONObject, "json must not be null");
        Preconditions.checkNotNull(string2, "field must not be null");
        if (!jSONObject.has(string2)) {
            return null;
        }
        JSONObject jSONObject2 = jSONObject.optJSONObject(string2);
        if (jSONObject2 != null) {
            return jSONObject2;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("field \"");
        stringBuilder.append(string2);
        stringBuilder.append("\" is mapped to a null value");
        throw new JSONException(stringBuilder.toString());
    }

    /*
     * Exception decompiling
     */
    @MethodParameters(accessFlags={0, 0}, names={"json", "field"})
    public static Long getLongIfDefined(JSONObject var0, String var1) throws JSONException {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl26.1 : ACONST_NULL : trying to set 0 previously set to 1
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

    @MethodParameters(accessFlags={0, 0}, names={"json", "field"})
    public static String getString(JSONObject jSONObject, String string2) throws JSONException {
        Preconditions.checkNotNull(jSONObject, "json must not be null");
        Preconditions.checkNotNull(string2, "field must not be null");
        if (jSONObject.has(string2)) {
            String string3 = jSONObject.getString(string2);
            if (string3 != null) {
                return string3;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("field \"");
            stringBuilder.append(string2);
            stringBuilder.append("\" is mapped to a null value");
            throw new JSONException(stringBuilder.toString());
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("field \"");
        stringBuilder.append(string2);
        stringBuilder.append("\" not found in json object");
        throw new JSONException(stringBuilder.toString());
    }

    @MethodParameters(accessFlags={0, 0}, names={"json", "field"})
    public static String getStringIfDefined(JSONObject jSONObject, String string2) throws JSONException {
        Preconditions.checkNotNull(jSONObject, "json must not be null");
        Preconditions.checkNotNull(string2, "field must not be null");
        if (!jSONObject.has(string2)) {
            return null;
        }
        String string3 = jSONObject.getString(string2);
        if (string3 != null) {
            return string3;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("field \"");
        stringBuilder.append(string2);
        stringBuilder.append("\" is mapped to a null value");
        throw new JSONException(stringBuilder.toString());
    }

    @MethodParameters(accessFlags={0, 0}, names={"json", "field"})
    public static List<String> getStringList(JSONObject jSONObject, String string2) throws JSONException {
        Preconditions.checkNotNull(jSONObject, "json must not be null");
        Preconditions.checkNotNull(string2, "field must not be null");
        if (jSONObject.has(string2)) {
            return JsonUtil.toStringList(jSONObject.getJSONArray(string2));
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("field \"");
        stringBuilder.append(string2);
        stringBuilder.append("\" not found in json object");
        throw new JSONException(stringBuilder.toString());
    }

    @MethodParameters(accessFlags={0, 0}, names={"json", "field"})
    public static List<String> getStringListIfDefined(JSONObject jSONObject, String string2) throws JSONException {
        Preconditions.checkNotNull(jSONObject, "json must not be null");
        Preconditions.checkNotNull(string2, "field must not be null");
        if (!jSONObject.has(string2)) {
            return null;
        }
        JSONArray jSONArray = jSONObject.getJSONArray(string2);
        if (jSONArray != null) {
            return JsonUtil.toStringList(jSONArray);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("field \"");
        stringBuilder.append(string2);
        stringBuilder.append("\" is mapped to a null value");
        throw new JSONException(stringBuilder.toString());
    }

    @MethodParameters(accessFlags={0, 0}, names={"json", "field"})
    public static Map<String, String> getStringMap(JSONObject jSONObject, String string2) throws JSONException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Preconditions.checkNotNull(jSONObject, "json must not be null");
        Preconditions.checkNotNull(string2, "field must not be null");
        if (!jSONObject.has(string2)) {
            return linkedHashMap;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject(string2);
        Iterator iterator = jSONObject2.keys();
        while (iterator.hasNext()) {
            String string3 = (String)iterator.next();
            linkedHashMap.put((Object)string3, (Object)Preconditions.checkNotNull(jSONObject2.getString(string3), "additional parameter values must not be null"));
        }
        return linkedHashMap;
    }

    @MethodParameters(accessFlags={0, 0}, names={"json", "field"})
    public static Uri getUri(JSONObject jSONObject, String string2) throws JSONException {
        Preconditions.checkNotNull(jSONObject, "json must not be null");
        Preconditions.checkNotNull(string2, "field must not be null");
        String string3 = jSONObject.getString(string2);
        if (string3 != null) {
            return Uri.parse((String)string3);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("field \"");
        stringBuilder.append(string2);
        stringBuilder.append("\" is mapped to a null value");
        throw new JSONException(stringBuilder.toString());
    }

    @MethodParameters(accessFlags={0, 0}, names={"json", "field"})
    public static Uri getUriIfDefined(JSONObject jSONObject, String string2) throws JSONException {
        Preconditions.checkNotNull(jSONObject, "json must not be null");
        Preconditions.checkNotNull(string2, "field must not be null");
        if (!jSONObject.has(string2)) {
            return null;
        }
        String string3 = jSONObject.getString(string2);
        if (string3 != null) {
            return Uri.parse((String)string3);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("field \"");
        stringBuilder.append(string2);
        stringBuilder.append("\" is mapped to a null value");
        throw new JSONException(stringBuilder.toString());
    }

    @MethodParameters(accessFlags={0, 0}, names={"json", "field"})
    public static List<Uri> getUriList(JSONObject jSONObject, String string2) throws JSONException {
        Preconditions.checkNotNull(jSONObject, "json must not be null");
        Preconditions.checkNotNull(string2, "field must not be null");
        if (jSONObject.has(string2)) {
            return JsonUtil.toUriList(jSONObject.getJSONArray(string2));
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("field \"");
        stringBuilder.append(string2);
        stringBuilder.append("\" not found in json object");
        throw new JSONException(stringBuilder.toString());
    }

    @MethodParameters(accessFlags={0}, names={"map"})
    public static JSONObject mapToJsonObject(Map<String, String> map) {
        Preconditions.checkNotNull(map);
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            Preconditions.checkNotNull((String)entry.getKey(), "map entries must not have null keys");
            Preconditions.checkNotNull((String)entry.getValue(), "map entries must not have null values");
            JsonUtil.put(jSONObject, (String)entry.getKey(), (String)entry.getValue());
        }
        return jSONObject;
    }

    @MethodParameters(accessFlags={0, 0, 0}, names={"json", "field", "value"})
    public static void put(JSONObject jSONObject, String string2, int n2) {
        Preconditions.checkNotNull(jSONObject, "json must not be null");
        Preconditions.checkNotNull(string2, "field must not be null");
        Preconditions.checkNotNull(n2, "value must not be null");
        try {
            jSONObject.put(string2, n2);
            return;
        }
        catch (JSONException jSONException) {
            throw new IllegalStateException("JSONException thrown in violation of contract, ex");
        }
    }

    @MethodParameters(accessFlags={0, 0, 0}, names={"json", "field", "value"})
    public static void put(JSONObject jSONObject, String string2, String string3) {
        Preconditions.checkNotNull(jSONObject, "json must not be null");
        Preconditions.checkNotNull(string2, "field must not be null");
        Preconditions.checkNotNull(string3, "value must not be null");
        try {
            jSONObject.put(string2, (Object)string3);
            return;
        }
        catch (JSONException jSONException) {
            throw new IllegalStateException("JSONException thrown in violation of contract", (Throwable)jSONException);
        }
    }

    @MethodParameters(accessFlags={0, 0, 0}, names={"json", "field", "value"})
    public static void put(JSONObject jSONObject, String string2, JSONArray jSONArray) {
        Preconditions.checkNotNull(jSONObject, "json must not be null");
        Preconditions.checkNotNull(string2, "field must not be null");
        Preconditions.checkNotNull(jSONArray, "value must not be null");
        try {
            jSONObject.put(string2, (Object)jSONArray);
            return;
        }
        catch (JSONException jSONException) {
            throw new IllegalStateException("JSONException thrown in violation of contract", (Throwable)jSONException);
        }
    }

    @MethodParameters(accessFlags={0, 0, 0}, names={"json", "field", "value"})
    public static void put(JSONObject jSONObject, String string2, JSONObject jSONObject2) {
        Preconditions.checkNotNull(jSONObject, "json must not be null");
        Preconditions.checkNotNull(string2, "field must not be null");
        Preconditions.checkNotNull(jSONObject2, "value must not be null");
        try {
            jSONObject.put(string2, (Object)jSONObject2);
            return;
        }
        catch (JSONException jSONException) {
            throw new IllegalStateException("JSONException thrown in violation of contract", (Throwable)jSONException);
        }
    }

    @MethodParameters(accessFlags={0, 0, 0}, names={"json", "field", "value"})
    public static void putIfNotNull(JSONObject jSONObject, String string2, Uri uri) {
        Preconditions.checkNotNull(jSONObject, "json must not be null");
        Preconditions.checkNotNull(string2, "field must not be null");
        if (uri == null) {
            return;
        }
        try {
            jSONObject.put(string2, (Object)uri.toString());
            return;
        }
        catch (JSONException jSONException) {
            throw new IllegalStateException("JSONException thrown in violation of contract", (Throwable)jSONException);
        }
    }

    @MethodParameters(accessFlags={0, 0, 0}, names={"json", "field", "value"})
    public static void putIfNotNull(JSONObject jSONObject, String string2, Long l2) {
        Preconditions.checkNotNull(jSONObject, "json must not be null");
        Preconditions.checkNotNull(string2, "field must not be null");
        if (l2 == null) {
            return;
        }
        try {
            jSONObject.put(string2, (Object)l2);
            return;
        }
        catch (JSONException jSONException) {
            throw new IllegalStateException("JSONException thrown in violation of contract", (Throwable)jSONException);
        }
    }

    @MethodParameters(accessFlags={0, 0, 0}, names={"json", "field", "value"})
    static void putIfNotNull(JSONObject jSONObject, String string2, Object object) {
        Preconditions.checkNotNull(jSONObject, "json must not be null");
        Preconditions.checkNotNull(string2, "field must not be null");
        if (object == null) {
            return;
        }
        try {
            if (object instanceof Collection) {
                jSONObject.put(string2, (Object)new JSONArray((Collection)object));
                return;
            }
            if (object instanceof Map) {
                Map map = (Map)object;
                JSONObject jSONObject2 = new JSONObject();
                for (String string3 : map.keySet()) {
                    JsonUtil.putIfNotNull(jSONObject2, string3, map.get((Object)string3));
                }
                jSONObject.put(string2, (Object)jSONObject2);
                return;
            }
            jSONObject.put(string2, object);
            return;
        }
        catch (JSONException jSONException) {
            IllegalStateException illegalStateException;
            illegalStateException = new IllegalStateException("JSONException thrown in violation of contract", (Throwable)jSONException);
            throw illegalStateException;
        }
    }

    @MethodParameters(accessFlags={0, 0, 0}, names={"json", "field", "value"})
    public static void putIfNotNull(JSONObject jSONObject, String string2, String string3) {
        Preconditions.checkNotNull(jSONObject, "json must not be null");
        Preconditions.checkNotNull(string2, "field must not be null");
        if (string3 == null) {
            return;
        }
        try {
            jSONObject.put(string2, (Object)string3);
            return;
        }
        catch (JSONException jSONException) {
            throw new IllegalStateException("JSONException thrown in violation of contract", (Throwable)jSONException);
        }
    }

    @MethodParameters(accessFlags={0, 0, 0}, names={"json", "field", "value"})
    public static void putIfNotNull(JSONObject jSONObject, String string2, JSONObject jSONObject2) {
        Preconditions.checkNotNull(jSONObject, "json must not be null");
        Preconditions.checkNotNull(string2, "field must not be null");
        if (jSONObject2 == null) {
            return;
        }
        try {
            jSONObject.put(string2, (Object)jSONObject2);
            return;
        }
        catch (JSONException jSONException) {
            throw new IllegalStateException("JSONException thrown in violation of contract", (Throwable)jSONException);
        }
    }

    @MethodParameters(accessFlags={0}, names={"objects"})
    public static JSONArray toJsonArray(Iterable<?> iterable) {
        Preconditions.checkNotNull(iterable, "objects cannot be null");
        JSONArray jSONArray = new JSONArray();
        Iterator iterator = iterable.iterator();
        while (iterator.hasNext()) {
            jSONArray.put((Object)iterator.next().toString());
        }
        return jSONArray;
    }

    @MethodParameters(accessFlags={0}, names={"jsonArray"})
    public static List<Object> toList(JSONArray jSONArray) throws JSONException {
        Preconditions.checkNotNull(jSONArray, "jsonArray must not be null");
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
            List<Object> list = jSONArray.get(i2);
            if (list instanceof JSONArray) {
                list = JsonUtil.toList((JSONArray)list);
            } else if (list instanceof JSONObject) {
                list = JsonUtil.toMap((JSONObject)list);
            }
            arrayList.add(list);
        }
        return arrayList;
    }

    @MethodParameters(accessFlags={0}, names={"json"})
    public static Map<String, Object> toMap(JSONObject jSONObject) throws JSONException {
        Preconditions.checkNotNull(jSONObject, "json must not be null");
        HashMap hashMap = new HashMap();
        Iterator iterator = jSONObject.keys();
        while (iterator.hasNext()) {
            String string2 = (String)iterator.next();
            List<Object> list = jSONObject.get(string2);
            if (list instanceof JSONArray) {
                list = JsonUtil.toList((JSONArray)list);
            } else if (list instanceof JSONObject) {
                list = JsonUtil.toMap((JSONObject)list);
            }
            hashMap.put((Object)string2, list);
        }
        return hashMap;
    }

    @MethodParameters(accessFlags={0}, names={"jsonArray"})
    public static List<String> toStringList(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
                arrayList.add((Object)Preconditions.checkNotNull(jSONArray.get(i2)).toString());
            }
        }
        return arrayList;
    }

    @MethodParameters(accessFlags={0}, names={"jsonArray"})
    public static List<Uri> toUriList(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i2 = 0; i2 < jSONArray.length(); ++i2) {
                arrayList.add((Object)Uri.parse((String)Preconditions.checkNotNull(jSONArray.get(i2)).toString()));
            }
        }
        return arrayList;
    }

    static final class BooleanField
    extends Field<Boolean> {
        @MethodParameters(accessFlags={0, 0}, names={"key", "defaultValue"})
        BooleanField(String string2, boolean bl) {
            super(string2, bl);
        }

        @MethodParameters(accessFlags={0}, names={"value"})
        @Override
        Boolean convert(String string2) {
            return Boolean.parseBoolean((String)string2);
        }
    }

    static abstract class Field<T> {
        public final T defaultValue;
        public final String key;

        @MethodParameters(accessFlags={0, 0}, names={"key", "defaultValue"})
        Field(String string2, T t2) {
            this.key = string2;
            this.defaultValue = t2;
        }

        @MethodParameters(accessFlags={0}, names={"value"})
        abstract T convert(String var1);
    }

    static abstract class ListField<T> {
        public final List<T> defaultValue;
        public final String key;

        @MethodParameters(accessFlags={0, 0}, names={"key", "defaultValue"})
        ListField(String string2, List<T> list) {
            this.key = string2;
            this.defaultValue = list;
        }

        @MethodParameters(accessFlags={0}, names={"value"})
        abstract T convert(String var1);
    }

    static final class StringField
    extends Field<String> {
        @MethodParameters(accessFlags={0}, names={"key"})
        StringField(String string2) {
            this(string2, null);
        }

        @MethodParameters(accessFlags={0, 0}, names={"key", "defaultValue"})
        StringField(String string2, String string3) {
            super(string2, string3);
        }

        @MethodParameters(accessFlags={0}, names={"value"})
        @Override
        String convert(String string2) {
            return string2;
        }
    }

    static final class StringListField
    extends ListField<String> {
        @MethodParameters(accessFlags={0}, names={"key"})
        StringListField(String string2) {
            super(string2, null);
        }

        @MethodParameters(accessFlags={0, 0}, names={"key", "defaultValue"})
        StringListField(String string2, List<String> list) {
            super(string2, list);
        }

        @MethodParameters(accessFlags={0}, names={"value"})
        @Override
        String convert(String string2) {
            return string2;
        }
    }

    static final class UriField
    extends Field<Uri> {
        @MethodParameters(accessFlags={0}, names={"key"})
        UriField(String string2) {
            this(string2, null);
        }

        @MethodParameters(accessFlags={0, 0}, names={"key", "defaultValue"})
        UriField(String string2, Uri uri) {
            super(string2, uri);
        }

        @MethodParameters(accessFlags={0}, names={"value"})
        @Override
        Uri convert(String string2) {
            return Uri.parse((String)string2);
        }
    }

}


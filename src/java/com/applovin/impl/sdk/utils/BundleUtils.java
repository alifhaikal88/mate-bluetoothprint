/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Bundle
 *  android.os.Parcelable
 *  android.text.TextUtils
 *  com.applovin.sdk.AppLovinSdkUtils
 *  java.lang.Boolean
 *  java.lang.Byte
 *  java.lang.CharSequence
 *  java.lang.Character
 *  java.lang.Double
 *  java.lang.Float
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Number
 *  java.lang.Object
 *  java.lang.Short
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.Map
 *  java.util.Set
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.applovin.impl.sdk.utils;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class BundleUtils {
    public static boolean containsAtLeastOneKey(Set<String> set, Bundle bundle) {
        if (set != null) {
            if (set.isEmpty()) {
                return false;
            }
            Iterator iterator = set.iterator();
            while (iterator.hasNext()) {
                if (!bundle.containsKey((String)iterator.next())) continue;
                return true;
            }
        }
        return false;
    }

    public static boolean getBoolean(String string, Bundle bundle) {
        return BundleUtils.getBoolean(string, false, bundle);
    }

    public static boolean getBoolean(String string, boolean bl, Bundle bundle) {
        if (!TextUtils.isEmpty((CharSequence)string) && bundle != null) {
            if (!bundle.containsKey(string)) {
                return bl;
            }
            Object object = bundle.get(string);
            if (object instanceof Boolean) {
                return (Boolean)object;
            }
            if (object instanceof Number) {
                return ((Number)object).intValue() != 0;
            }
            if (object instanceof String) {
                String string2 = (String)object;
                if (!string2.equalsIgnoreCase("true")) {
                    if (string2.equalsIgnoreCase("1")) {
                        return true;
                    }
                    if (!string2.equalsIgnoreCase("false")) {
                        if (string2.equalsIgnoreCase("0")) {
                            return false;
                        }
                        return bl;
                    }
                    return false;
                }
                return true;
            }
        }
        return bl;
    }

    public static Bundle getBundle(String string, Bundle bundle) {
        return BundleUtils.getBundle(string, null, bundle);
    }

    public static Bundle getBundle(String string, Bundle bundle, Bundle bundle2) {
        if (!TextUtils.isEmpty((CharSequence)string)) {
            if (bundle2 == null) {
                return bundle;
            }
            Bundle bundle3 = bundle2.getBundle(string);
            if (bundle3 != null) {
                bundle = bundle3;
            }
        }
        return bundle;
    }

    /*
     * Exception decompiling
     */
    public static int getInt(String var0, int var1, Bundle var2) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl32.1 : ILOAD_1 : trying to set 0 previously set to 1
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

    public static int getInt(String string, Bundle bundle) {
        return BundleUtils.getInt(string, 0, bundle);
    }

    /*
     * Exception decompiling
     */
    public static long getLong(String var0, long var1, Bundle var3) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl32.1 : LLOAD_1 : trying to set 0 previously set to 1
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

    public static long getLong(String string, Bundle bundle) {
        return BundleUtils.getLong(string, 0L, bundle);
    }

    public static String getString(String string, Bundle bundle) {
        return BundleUtils.getString(string, null, bundle);
    }

    public static String getString(String string, String string2, Bundle bundle) {
        if (!TextUtils.isEmpty((CharSequence)string) && bundle != null) {
            if (!bundle.containsKey(string)) {
                return string2;
            }
            Object object = bundle.get(string);
            if (object instanceof String) {
                return (String)object;
            }
            return String.valueOf((Object)object);
        }
        return string2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void put(String string, Object object, Bundle bundle) {
        if (object != null) {
            ArrayList arrayList;
            if (object instanceof String) {
                BundleUtils.putString(string, (String)object, bundle);
                return;
            }
            if (object instanceof Boolean) {
                BundleUtils.putBoolean(string, (Boolean)object, bundle);
                return;
            }
            if (object instanceof Integer) {
                BundleUtils.putInt(string, (Integer)object, bundle);
                return;
            }
            if (object instanceof Long) {
                BundleUtils.putLong(string, (Long)object, bundle);
                return;
            }
            if (object instanceof Double) {
                BundleUtils.putDouble(string, (Double)object, bundle);
                return;
            }
            if (object instanceof Byte) {
                BundleUtils.putByte(string, (Byte)object, bundle);
                return;
            }
            if (object instanceof Character) {
                BundleUtils.putChar(string, (Character)object, bundle);
                return;
            }
            if (object instanceof Float) {
                BundleUtils.putFloat(string, (Float)object, bundle);
                return;
            }
            if (object instanceof Short) {
                BundleUtils.putShort(string, (Short)object, bundle);
                return;
            }
            if (object instanceof CharSequence) {
                BundleUtils.putCharSequence(string, (CharSequence)object, bundle);
                return;
            }
            if (object instanceof String[]) {
                BundleUtils.putStringArray(string, (String[])object, bundle);
                return;
            }
            if (object instanceof boolean[]) {
                BundleUtils.putBooleanArray(string, (boolean[])object, bundle);
                return;
            }
            if (object instanceof int[]) {
                BundleUtils.putIntArray(string, (int[])object, bundle);
                return;
            }
            if (object instanceof long[]) {
                BundleUtils.putLongArray(string, (long[])object, bundle);
                return;
            }
            if (object instanceof double[]) {
                BundleUtils.putDoubleArray(string, (double[])object, bundle);
                return;
            }
            if (object instanceof byte[]) {
                BundleUtils.putByteArray(string, (byte[])object, bundle);
                return;
            }
            if (object instanceof char[]) {
                BundleUtils.putCharArray(string, (char[])object, bundle);
                return;
            }
            if (object instanceof float[]) {
                BundleUtils.putFloatArray(string, (float[])object, bundle);
                return;
            }
            if (object instanceof short[]) {
                BundleUtils.putShortArray(string, (short[])object, bundle);
                return;
            }
            if (object instanceof CharSequence[]) {
                BundleUtils.putCharSequenceArray(string, (CharSequence[])object, bundle);
                return;
            }
            if (object instanceof ArrayList && (arrayList = (ArrayList)object).size() > 0) {
                if (arrayList.get(0) instanceof String) {
                    BundleUtils.putStringArrayList(string, (ArrayList<String>)arrayList, bundle);
                    return;
                }
                if (arrayList.get(0) instanceof Integer) {
                    BundleUtils.putIntegerArrayList(string, (ArrayList<Integer>)arrayList, bundle);
                    return;
                }
                if (!(arrayList.get(0) instanceof CharSequence)) return;
                BundleUtils.putCharSequenceArrayList(string, (ArrayList<CharSequence>)arrayList, bundle);
                return;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Skipped insertion of ");
            stringBuilder.append(object);
            stringBuilder.append(" into Bundle");
            y.j("AppLovinSdk", stringBuilder.toString());
            return;
        }
        y.j("AppLovinSdk", "Skipped insertion into Bundle because value is null.");
    }

    public static void putBoolean(String string, Boolean bl, Bundle bundle) {
        if (bl != null) {
            bundle.putBoolean(string, bl.booleanValue());
        }
    }

    public static void putBooleanArray(String string, boolean[] arrbl, Bundle bundle) {
        if (arrbl != null) {
            bundle.putBooleanArray(string, arrbl);
        }
    }

    public static void putByte(String string, Byte by, Bundle bundle) {
        if (by != null) {
            bundle.putByte(string, by.byteValue());
        }
    }

    public static void putByteArray(String string, byte[] arrby, Bundle bundle) {
        if (arrby != null) {
            bundle.putByteArray(string, arrby);
        }
    }

    public static void putChar(String string, Character c2, Bundle bundle) {
        if (c2 != null) {
            bundle.putChar(string, c2.charValue());
        }
    }

    public static void putCharArray(String string, char[] arrc, Bundle bundle) {
        if (arrc != null) {
            bundle.putCharArray(string, arrc);
        }
    }

    public static void putCharSequence(String string, CharSequence charSequence, Bundle bundle) {
        if (charSequence != null) {
            bundle.putCharSequence(string, charSequence);
        }
    }

    public static void putCharSequenceArray(String string, CharSequence[] arrcharSequence, Bundle bundle) {
        if (arrcharSequence != null) {
            bundle.putCharSequenceArray(string, arrcharSequence);
        }
    }

    public static void putCharSequenceArrayList(String string, ArrayList<CharSequence> arrayList, Bundle bundle) {
        if (arrayList != null) {
            bundle.putCharSequenceArrayList(string, arrayList);
        }
    }

    public static void putDouble(String string, Double d2, Bundle bundle) {
        if (d2 != null) {
            bundle.putDouble(string, d2.doubleValue());
        }
    }

    public static void putDoubleArray(String string, double[] arrd, Bundle bundle) {
        if (arrd != null) {
            bundle.putDoubleArray(string, arrd);
        }
    }

    public static void putFloat(String string, Float f2, Bundle bundle) {
        if (f2 != null) {
            bundle.putFloat(string, f2.floatValue());
        }
    }

    public static void putFloatArray(String string, float[] arrf, Bundle bundle) {
        if (arrf != null) {
            bundle.putFloatArray(string, arrf);
        }
    }

    public static void putInt(String string, Integer n2, Bundle bundle) {
        if (n2 != null) {
            bundle.putInt(string, n2.intValue());
        }
    }

    public static void putIntArray(String string, int[] arrn, Bundle bundle) {
        if (arrn != null) {
            bundle.putIntArray(string, arrn);
        }
    }

    public static void putIntegerArrayList(String string, ArrayList<Integer> arrayList, Bundle bundle) {
        if (arrayList != null) {
            bundle.putIntegerArrayList(string, arrayList);
        }
    }

    public static void putLong(String string, Long l2, Bundle bundle) {
        if (l2 != null) {
            bundle.putLong(string, l2.longValue());
        }
    }

    public static void putLongArray(String string, long[] arrl, Bundle bundle) {
        if (arrl != null) {
            bundle.putLongArray(string, arrl);
        }
    }

    public static void putShort(String string, Short s2, Bundle bundle) {
        if (s2 != null) {
            bundle.putShort(string, s2.shortValue());
        }
    }

    public static void putShortArray(String string, short[] arrs, Bundle bundle) {
        if (arrs != null) {
            bundle.putShortArray(string, arrs);
        }
    }

    public static void putString(String string, String string2, Bundle bundle) {
        if (string2 != null) {
            bundle.putString(string, string2);
        }
    }

    public static void putStringArray(String string, String[] arrstring, Bundle bundle) {
        if (arrstring != null) {
            bundle.putStringArray(string, arrstring);
        }
    }

    public static void putStringArrayList(String string, ArrayList<String> arrayList, Bundle bundle) {
        if (arrayList != null) {
            bundle.putStringArrayList(string, arrayList);
        }
    }

    public static void putStringIfValid(String string, String string2, Bundle bundle) {
        if (AppLovinSdkUtils.isValidString((String)string2)) {
            bundle.putString(string, string2);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static JSONObject toJSONObject(Bundle bundle) {
        if (bundle == null) {
            return new JSONObject();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            for (String string : bundle.keySet()) {
                Object object = bundle.get(string);
                if (object == null) continue;
                if (object instanceof Bundle) {
                    jSONObject.put(string, (Object)BundleUtils.toJSONObject((Bundle)object));
                    continue;
                }
                if (!(object instanceof Collection) && !(object instanceof Parcelable[])) {
                    jSONObject.put(string, object);
                    continue;
                }
                Object object2 = object instanceof Collection ? (Collection)object : Arrays.asList((Object[])((Parcelable[])object));
                JSONArray jSONArray = new JSONArray();
                for (Object object3 : object2) {
                    if (object3 instanceof Bundle) {
                        jSONArray.put((Object)BundleUtils.toJSONObject((Bundle)object3));
                        continue;
                    }
                    jSONArray.put(object3);
                }
                jSONObject.put(string, (Object)jSONArray);
            }
            return jSONObject;
        }
        catch (JSONException jSONException) {
            y.c("AppLovinSdk", "Failed to convert Bundle to JSONObject", jSONException);
        }
        return jSONObject;
    }

    public static Map<String, Object> toMap(Bundle bundle) {
        if (bundle == null) {
            return new HashMap();
        }
        HashMap hashMap = new HashMap(bundle.size());
        for (String string : bundle.keySet()) {
            Object object = bundle.get(string);
            if (object == null) continue;
            if (object instanceof Bundle) {
                hashMap.put((Object)string, BundleUtils.toMap((Bundle)object));
                continue;
            }
            boolean bl = object instanceof Collection;
            if (!bl && !(object instanceof Parcelable[])) {
                hashMap.put((Object)string, object);
                continue;
            }
            Object object2 = bl ? (Collection)object : Arrays.asList((Object[])((Parcelable[])object));
            ArrayList arrayList = new ArrayList();
            for (Object object3 : object2) {
                if (object3 instanceof Bundle) {
                    arrayList.add(BundleUtils.toMap((Bundle)object3));
                    continue;
                }
                arrayList.add(object3);
            }
            hashMap.put((Object)string, (Object)arrayList);
        }
        return hashMap;
    }

    public static Map<String, String> toStringMap(Bundle bundle) {
        if (bundle == null) {
            return new HashMap(0);
        }
        HashMap hashMap = new HashMap(bundle.size());
        for (String string : bundle.keySet()) {
            hashMap.put((Object)string, (Object)String.valueOf((Object)bundle.get(string)));
        }
        return hashMap;
    }
}


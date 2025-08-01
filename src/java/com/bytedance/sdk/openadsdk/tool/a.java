/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Iterator
 *  java.util.List
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.bytedance.sdk.openadsdk.tool;

import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.FilterWord;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class a {
    private static FilterWord a(JSONObject jSONObject) {
        FilterWord filterWord;
        block7 : {
            int n2;
            if (jSONObject == null) {
                return null;
            }
            filterWord = new FilterWord();
            filterWord.setId(jSONObject.optString("id"));
            filterWord.setName(jSONObject.optString("name"));
            filterWord.setIsSelected(jSONObject.optBoolean("is_selected"));
            JSONArray jSONArray = jSONObject.optJSONArray("options");
            if (jSONArray == null) break block7;
            try {
                if (jSONArray.length() <= 0) break block7;
                n2 = 0;
            }
            catch (Throwable throwable) {
                return null;
            }
            do {
                block8 : {
                    if (n2 >= jSONArray.length()) break;
                    FilterWord filterWord2 = a.a(jSONArray.optJSONObject(n2));
                    if (filterWord2 == null) break block8;
                    if (!filterWord2.isValid()) break block8;
                    filterWord.addOption(filterWord2);
                }
                ++n2;
            } while (true);
        }
        return filterWord;
    }

    public static String a(List<FilterWord> list) {
        if (list != null) {
            JSONArray jSONArray = new JSONArray();
            Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                JSONObject jSONObject = a.a((FilterWord)iterator.next());
                if (jSONObject == null) continue;
                jSONArray.put((Object)jSONObject);
            }
            return jSONArray.toString();
        }
        return null;
    }

    public static List<FilterWord> a(String string) {
        ArrayList arrayList;
        block5 : {
            JSONArray jSONArray;
            int n2;
            arrayList = new ArrayList();
            try {
                jSONArray = new JSONArray(string);
                n2 = 0;
            }
            catch (JSONException jSONException) {
                l.e("MaterialMetaTools", jSONException.getMessage());
            }
            do {
                block6 : {
                    if (n2 >= jSONArray.length()) break block5;
                    FilterWord filterWord = a.a(jSONArray.optJSONObject(n2));
                    if (filterWord == null) break block6;
                    if (!filterWord.isValid()) break block6;
                    arrayList.add((Object)filterWord);
                }
                ++n2;
            } while (true);
        }
        return arrayList;
    }

    /*
     * Exception decompiling
     */
    private static JSONObject a(FilterWord var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl62.1 : ACONST_NULL : trying to set 1 previously set to 0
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
}


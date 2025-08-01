/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.database.Cursor
 *  android.text.TextUtils
 *  android.util.LruCache
 *  com.bytedance.sdk.component.adexpress.a.a.a
 *  com.bytedance.sdk.component.adexpress.a.a.b
 *  com.bytedance.sdk.component.adexpress.a.c.b
 *  com.bytedance.sdk.component.utils.l
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Collections
 *  java.util.HashSet
 *  java.util.List
 *  java.util.Set
 */
package com.bytedance.sdk.component.adexpress.a.b;

import android.database.Cursor;
import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.sdk.component.adexpress.a.a.a;
import com.bytedance.sdk.component.adexpress.a.c.b;
import com.bytedance.sdk.component.utils.l;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class d {
    public static int a = 20;
    private static volatile d b;
    private Set<String> c = Collections.synchronizedSet((Set)new HashSet());
    private final Object d = new Object();
    private LruCache<String, b> e = new LruCache<String, b>(a){

        protected int a(String string, b b2) {
            return 1;
        }

        protected /* synthetic */ int sizeOf(Object object, Object object2) {
            return this.a((String)object, (b)object2);
        }
    };

    private d() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static d a() {
        if (b != null) return b;
        Class<d> class_ = d.class;
        synchronized (d.class) {
            if (b != null) return b;
            b = new d();
            // ** MonitorExit[var1] (shouldn't be in output)
            return b;
        }
    }

    public static void a(int n2) {
        a = n2;
    }

    public static String c() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CREATE TABLE IF NOT EXISTS ");
        stringBuilder.append("template_diff_new");
        stringBuilder.append(" (_id INTEGER PRIMARY KEY AUTOINCREMENT,");
        stringBuilder.append("rit");
        stringBuilder.append(" TEXT ,");
        stringBuilder.append("id");
        stringBuilder.append(" TEXT UNIQUE,");
        stringBuilder.append("md5");
        stringBuilder.append(" TEXT ,");
        stringBuilder.append("url");
        stringBuilder.append(" TEXT , ");
        stringBuilder.append("data");
        stringBuilder.append(" TEXT , ");
        stringBuilder.append("version");
        stringBuilder.append(" TEXT , ");
        stringBuilder.append("update_time");
        stringBuilder.append(" TEXT");
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void c(String string) {
        Object object;
        if (TextUtils.isEmpty((CharSequence)string)) {
            return;
        }
        LruCache<String, b> lruCache = this.e;
        if (lruCache == null) {
            return;
        }
        if (lruCache.size() <= 0) {
            return;
        }
        Object object2 = object = this.d;
        synchronized (object2) {
            this.e.remove((Object)string);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    b a(String string) {
        String string2;
        b b2;
        Object object;
        if (TextUtils.isEmpty((CharSequence)string)) return null;
        if (a.a().b() == null) {
            return null;
        }
        Object object2 = object = this.d;
        // MONITORENTER : object2
        b b3 = (b)this.e.get((Object)String.valueOf((Object)string));
        // MONITOREXIT : object2
        if (b3 != null) {
            return b3;
        }
        Cursor cursor = a.a().b().a("template_diff_new", null, "id=?", new String[]{string}, null, null, null);
        if (cursor == null) return null;
        try {
            if (!cursor.moveToFirst()) return null;
            do {
                Object object3;
                String string3 = cursor.getString(cursor.getColumnIndex("rit"));
                string2 = cursor.getString(cursor.getColumnIndex("id"));
                String string4 = cursor.getString(cursor.getColumnIndex("md5"));
                String string5 = cursor.getString(cursor.getColumnIndex("url"));
                String string6 = cursor.getString(cursor.getColumnIndex("data"));
                String string7 = cursor.getString(cursor.getColumnIndex("version"));
                Long l2 = cursor.getLong(cursor.getColumnIndex("update_time"));
                b2 = new b().a(string3).b(string2).c(string4).d(string5).e(string6).f(string7).a(l2);
                Object object4 = object3 = this.d;
                // MONITORENTER : object4
                break;
            } while (true);
        }
        catch (Throwable throwable) {
            try {
                l.c((String)"TmplDbHelper", (String)"getTemplate error", (Throwable)throwable);
                return null;
            }
            finally {
                cursor.close();
            }
        }
        {
            boolean bl;
            this.e.put((Object)string2, (Object)b2);
            // MONITOREXIT : object4
            this.c.add((Object)string2);
            if (bl = cursor.moveToNext()) continue;
        }
        cursor.close();
        return b2;
    }

    /*
     * Exception decompiling
     */
    void a(b var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl48.1 : NEW : trying to set 1 previously set to 0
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

    void a(Set<String> set) {
        if (set != null && !set.isEmpty()) {
            if (a.a().b() == null) {
                return;
            }
            String[] arrstring = (String[])set.toArray((Object[])new String[set.size()]);
            if (arrstring.length > 0) {
                for (int i2 = 0; i2 < arrstring.length; ++i2) {
                    this.c(arrstring[i2]);
                    com.bytedance.sdk.component.adexpress.a.a.b b2 = a.a().b();
                    String[] arrstring2 = new String[]{arrstring[i2]};
                    b2.a("template_diff_new", "id=?", arrstring2);
                }
            }
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    List<b> b() {
        if (a.a().b() == null) {
            return null;
        }
        var1_1 = new ArrayList();
        var2_2 = a.a().b().a("template_diff_new", null, null, null, null, null, null);
        if (var2_2 == null) return var1_1;
        do {
            if (!var2_2.moveToNext()) break;
            var5_4 = var2_2.getString(var2_2.getColumnIndex("rit"));
            var6_5 = var2_2.getString(var2_2.getColumnIndex("id"));
            var7_6 = var2_2.getString(var2_2.getColumnIndex("md5"));
            var8_7 = var2_2.getString(var2_2.getColumnIndex("url"));
            var9_8 = var2_2.getString(var2_2.getColumnIndex("data"));
            var10_9 = var2_2.getString(var2_2.getColumnIndex("version"));
            var11_10 = var2_2.getLong(var2_2.getColumnIndex("update_time"));
            var1_1.add((Object)new b().a(var5_4).b(var6_5).c(var7_6).d(var8_7).e(var9_8).f(var10_9).a(var11_10));
            var17_3 = var13_11 = this.d;
            // MONITORENTER : var17_3
            this.e.put((Object)var6_5, var1_1.get(-1 + var1_1.size()));
            // MONITOREXIT : var17_3
            this.c.add((Object)var6_5);
            continue;
            break;
        } while (true);
        if (var2_2 == null) return var1_1;
        ** GOTO lbl34
        catch (Throwable var3_12) {
            try {
                l.c((String)"TmplDbHelper", (String)"getTemplate error", (Throwable)var3_12);
                if (var2_2 == null) return var1_1;
            }
            catch (Throwable var4_13) {
                if (var2_2 == null) throw var4_13;
                var2_2.close();
                throw var4_13;
            }
lbl34: // 2 sources:
            var2_2.close();
            return var1_1;
        }
    }

    /*
     * Exception decompiling
     */
    Set<String> b(String var1_1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 6[SIMPLE_IF_TAKEN]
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

}


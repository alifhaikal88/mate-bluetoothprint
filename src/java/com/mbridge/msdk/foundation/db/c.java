/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.ContentValues
 *  android.database.sqlite.SQLiteDatabase
 *  android.text.TextUtils
 *  com.mbridge.msdk.c.c
 *  com.mbridge.msdk.c.d
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.Iterator
 *  java.util.List
 *  org.json.JSONArray
 */
package com.mbridge.msdk.foundation.db;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.mbridge.msdk.c.d;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.db.a;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.aa;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;

public class c
extends a {
    private static volatile c a;
    private static final String b = "com.mbridge.msdk.foundation.db.c";

    private c(g g2) {
        super(g2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static c a(g g2) {
        if (a != null) return a;
        Class<c> class_ = c.class;
        synchronized (c.class) {
            if (a != null) return a;
            a = new c(g2);
            // ** MonitorExit[var2_1] (shouldn't be in output)
            return a;
        }
    }

    /*
     * Exception decompiling
     */
    private boolean c(String var1, String var2, String var3) {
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

    public final long a(String string2, String string3, String string4, int n2) {
        if (this.c(string2, string3, string4)) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("state", Integer.valueOf((int)n2));
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("rid='");
            stringBuilder.append(string2);
            stringBuilder.append("' AND ");
            stringBuilder.append("lrid");
            stringBuilder.append("='");
            stringBuilder.append(string3);
            stringBuilder.append("' AND ");
            stringBuilder.append("unitid");
            stringBuilder.append(" = '");
            stringBuilder.append(string4);
            stringBuilder.append("' AND ");
            stringBuilder.append("state");
            stringBuilder.append(" = 0");
            String string5 = stringBuilder.toString();
            return this.getWritableDatabase().update("CacheCampaign", contentValues, string5, null);
        }
        return -1L;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final long a(List<CampaignEx> list, String string2) {
        if (list == null) return 0L;
        try {
            if (list.size() == 0) return 0L;
            if (TextUtils.isEmpty((CharSequence)string2)) {
                return 0L;
            }
            CampaignEx campaignEx = (CampaignEx)list.get(0);
            if (campaignEx == null) {
                return 0L;
            }
            if (this.getWritableDatabase() == null) {
                return -1L;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("rid", campaignEx.getRequestId());
            contentValues.put("lrid", campaignEx.getLocalRequestId());
            contentValues.put("unitid", string2);
            JSONArray jSONArray = new JSONArray();
            Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                jSONArray.put((Object)CampaignEx.campaignToJsonObject((CampaignEx)((CampaignEx)iterator.next())));
            }
            contentValues.put("campaigns", jSONArray.toString());
            contentValues.put("ts", Long.valueOf((long)campaignEx.getTimestamp()));
            long l2 = campaignEx.getPlctb();
            if (l2 == 0L) {
                com.mbridge.msdk.c.c c2 = d.a().b(b.d().h());
                if (c2 == null) {
                    c2 = d.a().b();
                }
                l2 = c2.Q();
            }
            contentValues.put("interval_ts", Long.valueOf((long)(l2 * 1000L)));
            contentValues.put("ecppv", campaignEx.getEcppv());
            contentValues.put("show_count", Integer.valueOf((int)campaignEx.getShowCount()));
            contentValues.put("state", Integer.valueOf((int)0));
            boolean bl = this.c(campaignEx.getRequestId(), campaignEx.getLocalRequestId(), string2);
            if (!bl) return this.getWritableDatabase().insert("CacheCampaign", null, contentValues);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("rid='");
            stringBuilder.append(campaignEx.getRequestId());
            stringBuilder.append("' AND ");
            stringBuilder.append("lrid");
            stringBuilder.append("='");
            stringBuilder.append(campaignEx.getLocalRequestId());
            stringBuilder.append("' AND ");
            stringBuilder.append("unitid");
            stringBuilder.append(" = '");
            stringBuilder.append(string2);
            stringBuilder.append("' AND ");
            stringBuilder.append("state");
            stringBuilder.append(" = 1");
            String string3 = stringBuilder.toString();
            return this.getWritableDatabase().update("CacheCampaign", contentValues, string3, null);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return -1L;
        }
    }

    /*
     * Exception decompiling
     */
    public final List<com.mbridge.msdk.foundation.b.b> a(String var1) {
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
     * Loose catch block
     * Enabled aggressive exception aggregation
     */
    public final void a(String string2, int n2) {
        c c2 = this;
        synchronized (c2) {
            Throwable throwable2;
            block11 : {
                block12 : {
                    SQLiteDatabase sQLiteDatabase;
                    String string3;
                    block10 : {
                        if (n2 <= 0) {
                            n2 = 1;
                        }
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("unitid = ");
                        stringBuilder.append(string2);
                        stringBuilder.append(" AND ( (");
                        stringBuilder.append("ts");
                        stringBuilder.append(" + ");
                        stringBuilder.append("interval_ts");
                        stringBuilder.append(") < ");
                        stringBuilder.append(System.currentTimeMillis());
                        stringBuilder.append(" OR ");
                        stringBuilder.append("show_count");
                        stringBuilder.append(" >= ");
                        stringBuilder.append(n2);
                        stringBuilder.append(" )");
                        string3 = stringBuilder.toString();
                        sQLiteDatabase = this.getWritableDatabase();
                        if (sQLiteDatabase != null) break block10;
                        return;
                    }
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("delete from ");
                    stringBuilder.append("CacheCampaign");
                    stringBuilder.append(" where ");
                    stringBuilder.append(string3);
                    try {
                        sQLiteDatabase.execSQL(stringBuilder.toString());
                    }
                    catch (Exception exception) {
                        exception.printStackTrace();
                    }
                    break block12;
                    catch (Throwable throwable2) {
                        break block11;
                    }
                    {
                        catch (Exception exception) {
                            aa.d("CacheCampaignDao", exception.getLocalizedMessage());
                        }
                    }
                }
                return;
            }
            throw throwable2;
        }
    }

    /*
     * Exception decompiling
     */
    public final void a(String var1_1, String var2_2, String var3_3) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [1[TRYBLOCK]], but top level block is 6[CATCHBLOCK]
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

    public final void b(String string2, String string3, String string4) {
        if (this.c(string2, string3, string4)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("rid='");
            stringBuilder.append(string2);
            stringBuilder.append("' AND ");
            stringBuilder.append("lrid");
            stringBuilder.append("='");
            stringBuilder.append(string3);
            stringBuilder.append("' AND ");
            stringBuilder.append("unitid");
            stringBuilder.append(" = '");
            stringBuilder.append(string4);
            stringBuilder.append("' AND ");
            stringBuilder.append("state");
            stringBuilder.append(" = 1");
            String string5 = stringBuilder.toString();
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("UPDATE CacheCampaign SET show_count = show_count + 1 WHERE ");
            stringBuilder2.append(string5);
            String string6 = stringBuilder2.toString();
            this.getWritableDatabase().execSQL(string6);
        }
    }
}


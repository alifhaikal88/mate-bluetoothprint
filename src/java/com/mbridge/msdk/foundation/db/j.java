/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.ContentValues
 *  android.database.Cursor
 *  android.database.sqlite.SQLiteDatabase
 *  com.mbridge.msdk.foundation.entity.f
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 */
package com.mbridge.msdk.foundation.db;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.mbridge.msdk.foundation.db.a;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.entity.f;

public final class j
extends a<f> {
    private static j a;

    private j(g g2) {
        super(g2);
    }

    public static j a(g g2) {
        Class<j> class_ = j.class;
        synchronized (j.class) {
            if (a == null) {
                a = new j(g2);
            }
            j j2 = a;
            // ** MonitorExit[var3_1] (shouldn't be in output)
            return j2;
        }
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    private boolean a(String string2, String string3) {
        j j2 = this;
        // MONITORENTER : j2
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("select id from fq_info where unitId='");
        stringBuilder.append(string2);
        stringBuilder.append("' and ");
        stringBuilder.append("id");
        stringBuilder.append("='");
        stringBuilder.append(string3);
        stringBuilder.append("'");
        String string4 = stringBuilder.toString();
        Cursor cursor = this.getReadableDatabase().rawQuery(string4, null);
        if (cursor != null && cursor.getCount() > 0) {
            cursor.close();
            // MONITOREXIT : j2
            return true;
        }
        if (cursor != null) {
            cursor.close();
        }
        // MONITOREXIT : j2
        return false;
        catch (Exception exception) {
            exception.printStackTrace();
            // MONITOREXIT : j2
            return false;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(f f2) {
        j j2 = this;
        synchronized (j2) {
            Throwable throwable2;
            block10 : {
                block9 : {
                    try {
                        SQLiteDatabase sQLiteDatabase = this.getWritableDatabase();
                        if (sQLiteDatabase != null) break block9;
                    }
                    catch (Throwable throwable2) {
                        break block10;
                    }
                    catch (Exception exception) {
                        exception.printStackTrace();
                    }
                    return;
                }
                if (f2 != null) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("id", f2.a());
                    contentValues.put("time", Long.valueOf((long)f2.d()));
                    contentValues.put("unitId", f2.b());
                    contentValues.put("type", Integer.valueOf((int)f2.c()));
                    if (this.a(f2.b(), f2.a())) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("id = ");
                        stringBuilder.append(f2.a());
                        stringBuilder.append(" AND ");
                        stringBuilder.append("unitId");
                        stringBuilder.append(" = ");
                        stringBuilder.append(f2.b());
                        String string2 = stringBuilder.toString();
                        this.getWritableDatabase().update("fq_info", contentValues, string2, null);
                    } else {
                        this.getWritableDatabase().insert("fq_info", null, contentValues);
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
    public final void a(String var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl59.1 : ALOAD : trying to set 1 previously set to 0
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


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.ContentValues
 *  android.database.Cursor
 *  android.database.sqlite.SQLiteDatabase
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.List
 */
package com.mbridge.msdk.foundation.db;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.mbridge.msdk.foundation.db.a;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.entity.l;
import java.util.ArrayList;
import java.util.List;

public class n
extends a {
    private static n a;

    private n(g g2) {
        super(g2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static n a(g g2) {
        if (a != null) return a;
        Class<n> class_ = n.class;
        synchronized (n.class) {
            if (a != null) return a;
            a = new n(g2);
            // ** MonitorExit[var2_1] (shouldn't be in output)
            return a;
        }
    }

    private int b(int n2) {
        n n3 = this;
        synchronized (n3) {
            try {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("DELETE from reporterror where count >= ");
                stringBuilder.append(n2);
                String string2 = stringBuilder.toString();
                int n4 = this.getWritableDatabase().rawQuery(string2, null).getCount();
                return n4;
            }
            catch (Exception exception) {
                return -1;
            }
            finally {
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    private boolean b(String string2, String string3, long l2) {
        boolean bl;
        block8 : {
            block7 : {
                n n2 = this;
                // MONITORENTER : n2
                if (string2 == null) {
                    string2 = "";
                }
                SQLiteDatabase sQLiteDatabase = this.getWritableDatabase();
                if (sQLiteDatabase != null) break block7;
                // MONITOREXIT : n2
                return false;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("select * from reporterror where url='");
            stringBuilder.append(string3);
            stringBuilder.append("' and ");
            stringBuilder.append("data");
            stringBuilder.append("='");
            stringBuilder.append(string2);
            stringBuilder.append("' and ");
            stringBuilder.append("time_stamp");
            stringBuilder.append("=");
            stringBuilder.append(l2);
            String string4 = stringBuilder.toString();
            int n3 = this.getReadableDatabase().rawQuery(string4, null).getCount();
            bl = false;
            if (n3 <= 0) break block8;
            bl = true;
        }
        // MONITOREXIT : n2
        return bl;
        {
            catch (Throwable throwable22) {
                throw throwable22;
            }
            catch (Exception exception) {}
            {
                exception.printStackTrace();
                // MONITOREXIT : n2
                return false;
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final int a() {
        block13 : {
            block14 : {
                var9_1 = this;
                // MONITORENTER : var9_1
                var1_2 = new String[]{" count(*) "};
                var2_3 = null;
                var2_3 = this.getReadableDatabase().query("reporterror", var1_2, null, null, null, null, null);
                var4_4 = 0;
                if (var2_3 != null) {
                    var7_5 = var2_3.moveToFirst();
                    var4_4 = 0;
                    if (var7_5) {
                        var4_4 = var8_6 = var2_3.getInt(0);
                    }
                }
                if (var2_3 == null) return var4_4;
lbl-1000: // 2 sources:
                {
                    do {
                        var2_3.close();
                        return var4_4;
                        break;
                    } while (true);
                }
                {
                    catch (Throwable var6_7) {
                        break block13;
                    }
                    catch (Exception var3_8) {}
                    {
                        var3_8.printStackTrace();
                        var4_4 = 0;
                        if (var2_3 == null) break block14;
                        var4_4 = 0;
                        ** continue;
                    }
                }
            }
            // MONITOREXIT : var9_1
            return var4_4;
        }
        if (var2_3 == null) throw var6_7;
        var2_3.close();
        throw var6_7;
    }

    public final int a(String string2) {
        n n2 = this;
        synchronized (n2) {
            String[] arrstring;
            block6 : {
                arrstring = new String[]{string2};
                SQLiteDatabase sQLiteDatabase = this.getWritableDatabase();
                if (sQLiteDatabase != null) break block6;
                return -1;
            }
            try {
                int n3 = this.getWritableDatabase().delete("reporterror", "url=?", arrstring);
                return n3;
            }
            catch (Throwable throwable) {
                throw throwable;
            }
            catch (Exception exception) {
                return -1;
            }
            finally {
            }
        }
    }

    public final long a(l l2) {
        n n2 = this;
        synchronized (n2) {
            ContentValues contentValues;
            block8 : {
                block7 : {
                    contentValues = new ContentValues();
                    contentValues.put("url", l2.b());
                    contentValues.put("method", l2.c());
                    contentValues.put("data", l2.d());
                    contentValues.put("unitId", l2.a());
                    contentValues.put("time_stamp", Long.valueOf((long)l2.f()));
                    SQLiteDatabase sQLiteDatabase = this.getWritableDatabase();
                    if (sQLiteDatabase != null) break block7;
                    return -1L;
                }
                if (!this.b(l2.d(), l2.b(), l2.f())) break block8;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("UPDATE reporterror SET count = ");
                stringBuilder.append(l2.e());
                stringBuilder.append(" where ");
                stringBuilder.append("url");
                stringBuilder.append("='");
                stringBuilder.append(l2.b());
                stringBuilder.append("' and ");
                stringBuilder.append("data");
                stringBuilder.append("='");
                stringBuilder.append(l2.d());
                stringBuilder.append("' and ");
                stringBuilder.append("time_stamp");
                stringBuilder.append("=");
                stringBuilder.append(l2.f());
                String string2 = stringBuilder.toString();
                int n3 = this.getWritableDatabase().rawQuery(string2, null).getCount();
                long l3 = n3;
                return l3;
            }
            try {
                contentValues.put("count", Integer.valueOf((int)l2.e()));
                long l4 = this.getWritableDatabase().insert("reporterror", null, contentValues);
                return l4;
            }
            catch (Throwable throwable) {
                throw throwable;
            }
            catch (Exception exception) {
                return -1L;
            }
            finally {
            }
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
    public final List<l> a(int n2) {
        void var6_21;
        Cursor cursor;
        block19 : {
            Cursor cursor2;
            ArrayList arrayList;
            ArrayList arrayList2;
            block20 : {
                Exception exception;
                block18 : {
                    block17 : {
                        n n3 = this;
                        // MONITORENTER : n3
                        this.b(5);
                        SQLiteDatabase sQLiteDatabase = this.getReadableDatabase();
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(n2);
                        stringBuilder.append("");
                        cursor2 = sQLiteDatabase.query("reporterror", null, null, null, null, null, null, stringBuilder.toString());
                        arrayList = null;
                        if (cursor2 == null) break block17;
                        int n4 = cursor2.getCount();
                        arrayList = null;
                        if (n4 <= 0) break block17;
                        arrayList2 = new ArrayList();
                        try {
                            while (cursor2.moveToNext()) {
                                String string2 = cursor2.getString(cursor2.getColumnIndex("url"));
                                String string3 = cursor2.getString(cursor2.getColumnIndex("data"));
                                String string4 = cursor2.getString(cursor2.getColumnIndex("method"));
                                String string5 = cursor2.getString(cursor2.getColumnIndex("unitId"));
                                int n5 = cursor2.getInt(cursor2.getColumnIndex("count"));
                                long l2 = cursor2.getLong(cursor2.getColumnIndex("time_stamp"));
                                l l3 = new l(string2, string4, string3, string5);
                                l3.a(n5 + 1);
                                l3.a(l2);
                                arrayList2.add((Object)l3);
                            }
                            arrayList = arrayList2;
                            break block17;
                        }
                        catch (Exception exception2) {
                            break block18;
                        }
                        catch (Exception exception3) {
                            exception = exception3;
                            arrayList2 = null;
                            break block18;
                        }
                    }
                    if (cursor2 == null) return arrayList;
                    {
                        cursor2.close();
                        return arrayList;
                    }
                    catch (Throwable throwable) {
                        cursor = null;
                        break block19;
                    }
                    catch (Exception exception4) {
                        arrayList2 = null;
                        exception = exception4;
                        cursor2 = null;
                    }
                }
                exception.printStackTrace();
                if (cursor2 == null) break block20;
                cursor2.close();
            }
            arrayList = arrayList2;
            // MONITOREXIT : n3
            return arrayList;
            catch (Throwable throwable) {
                cursor = cursor2;
            }
        }
        if (cursor == null) throw var6_21;
        cursor.close();
        throw var6_21;
    }

    /*
     * Exception decompiling
     */
    public final void a(String var1, String var2, long var3) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl86.1 : ALOAD : trying to set 1 previously set to 0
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
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final int b() {
        block11 : {
            block12 : {
                var7_1 = this;
                // MONITORENTER : var7_1
                var1_2 = null;
                var2_3 = new String[]{" count(*) "};
                var1_2 = this.getReadableDatabase().query("reporterror", var2_3, null, null, null, null, null, null);
                var4_4 = var1_2.getCount();
                if (var1_2 == null) return var4_4;
lbl-1000: // 2 sources:
                {
                    do {
                        var1_2.close();
                        return var4_4;
                        break;
                    } while (true);
                }
                {
                    catch (Throwable var6_5) {
                        break block11;
                    }
                    catch (Exception var3_6) {}
                    {
                        var3_6.printStackTrace();
                        var4_4 = 0;
                        if (var1_2 == null) break block12;
                        var4_4 = 0;
                        ** continue;
                    }
                }
            }
            // MONITOREXIT : var7_1
            return var4_4;
        }
        if (var1_2 == null) throw var6_5;
        var1_2.close();
        throw var6_5;
    }
}


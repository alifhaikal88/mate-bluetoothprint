/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.database.Cursor
 *  android.database.sqlite.SQLiteDatabase
 *  android.database.sqlite.SQLiteStatement
 *  android.text.TextUtils
 *  android.util.SparseArray
 *  com.bytedance.sdk.component.g.i
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.Collection
 *  java.util.Map
 *  java.util.concurrent.BlockingQueue
 *  java.util.concurrent.ConcurrentHashMap
 *  java.util.concurrent.Executor
 *  java.util.concurrent.LinkedBlockingDeque
 *  java.util.concurrent.ThreadFactory
 *  java.util.concurrent.ThreadPoolExecutor
 *  java.util.concurrent.TimeUnit
 */
package com.bykv.vk.openvk.component.video.a.b.b;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.text.TextUtils;
import android.util.SparseArray;
import com.bykv.vk.openvk.component.video.a.b.b.a;
import com.bykv.vk.openvk.component.video.a.b.b.d;
import com.bytedance.sdk.component.g.i;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class c {
    private static volatile c b;
    private final SparseArray<Map<String, a>> a;
    private final d c;
    private final Executor d;
    private volatile SQLiteStatement e;

    private c(Context context) {
        SparseArray sparseArray;
        this.a = sparseArray = new SparseArray(2);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, (BlockingQueue)new LinkedBlockingDeque(), (ThreadFactory)new i(5, "video_proxy_db"));
        this.d = threadPoolExecutor;
        this.c = new d(context.getApplicationContext());
        sparseArray.put(0, (Object)new ConcurrentHashMap());
        sparseArray.put(1, (Object)new ConcurrentHashMap());
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static c a(Context context) {
        if (b != null) return b;
        Class<c> class_ = c.class;
        synchronized (c.class) {
            if (b != null) return b;
            b = new c(context);
            // ** MonitorExit[var2_1] (shouldn't be in output)
            return b;
        }
    }

    private String b(int n2) {
        if (n2 <= 0) {
            return "";
        }
        StringBuilder stringBuilder = new StringBuilder(n2 << 1);
        stringBuilder.append("?");
        for (int i2 = 1; i2 < n2; ++i2) {
            stringBuilder.append(",?");
        }
        return stringBuilder.toString();
    }

    public a a(String string, int n2) {
        a a2;
        Map map;
        block8 : {
            Cursor cursor;
            if (TextUtils.isEmpty((CharSequence)string)) {
                return null;
            }
            map = (Map)this.a.get(n2);
            a2 = map == null ? null : (a)map.get((Object)string);
            if (a2 != null) {
                return a2;
            }
            try {
                SQLiteDatabase sQLiteDatabase = this.c.getReadableDatabase();
                String[] arrstring = new String[]{string, String.valueOf((int)n2)};
                cursor = sQLiteDatabase.query("video_http_header_t", null, "key=? AND flag=?", arrstring, null, null, null, "1");
                if (cursor == null) break block8;
            }
            catch (Throwable throwable) {
                return null;
            }
            if (cursor.getCount() > 0 && cursor.moveToNext()) {
                String string2 = cursor.getString(cursor.getColumnIndex("key"));
                String string3 = cursor.getString(cursor.getColumnIndex("mime"));
                int n3 = cursor.getInt(cursor.getColumnIndex("contentLength"));
                String string4 = cursor.getString(cursor.getColumnIndex("extra"));
                a2 = new a(string2, string3, n3, n2, string4);
            }
            cursor.close();
        }
        if (a2 != null && map != null) {
            map.put((Object)string, (Object)a2);
        }
        return a2;
    }

    public void a(final int n2) {
        Map map = (Map)this.a.get(n2);
        if (map != null) {
            map.clear();
        }
        this.d.execute(new Runnable(){

            public void run() {
                try {
                    SQLiteDatabase sQLiteDatabase = c.this.c.getWritableDatabase();
                    String[] arrstring = new String[]{String.valueOf((int)n2)};
                    sQLiteDatabase.delete("video_http_header_t", "flag=?", arrstring);
                }
                catch (Throwable throwable) {}
            }
        });
    }

    public void a(final a a2) {
        if (a2 != null) {
            Map map = (Map)this.a.get(a2.d);
            if (map != null) {
                map.put((Object)a2.a, (Object)a2);
            }
            this.d.execute(new Runnable(){

                public void run() {
                    try {
                        if (c.this.e == null) {
                            c c2 = c.this;
                            c2.e = c2.c.getWritableDatabase().compileStatement("INSERT INTO video_http_header_t (key,mime,contentLength,flag,extra) VALUES(?,?,?,?,?)");
                        } else {
                            c.this.e.clearBindings();
                        }
                        c.this.e.bindString(1, a2.a);
                        c.this.e.bindString(2, a2.b);
                        c.this.e.bindLong(3, (long)a2.c);
                        c.this.e.bindLong(4, (long)a2.d);
                        c.this.e.bindString(5, a2.e);
                        c.this.e.executeInsert();
                    }
                    catch (Throwable throwable) {}
                }
            });
        }
    }

    /*
     * Exception decompiling
     */
    public void a(Collection<String> var1, int var2) {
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

}


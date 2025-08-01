/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.ContentValues
 *  android.content.Context
 *  android.database.Cursor
 *  android.database.sqlite.SQLiteDatabase
 *  android.os.Handler
 *  com.mbridge.msdk.MBridgeConstans
 *  com.mbridge.msdk.foundation.download.core.GlobalComponent
 *  com.mbridge.msdk.foundation.download.database.DownloadModel
 *  com.mbridge.msdk.foundation.download.database.IDatabaseHelper
 *  com.mbridge.msdk.foundation.download.database.IDatabaseHelper$IDatabaseListener
 *  com.mbridge.msdk.foundation.download.database.IDatabaseOpenHelper
 *  com.mbridge.msdk.foundation.download.utils.Objects
 *  com.mbridge.msdk.foundation.tools.aa
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.List
 */
package com.mbridge.msdk.foundation.download.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Handler;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.GlobalComponent;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.foundation.download.database.IDatabaseHelper;
import com.mbridge.msdk.foundation.download.database.IDatabaseOpenHelper;
import com.mbridge.msdk.foundation.download.utils.Objects;
import com.mbridge.msdk.foundation.tools.aa;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper
implements IDatabaseHelper {
    private volatile SQLiteDatabase database;
    private final IDatabaseOpenHelper databaseOpenHelper;
    private final Handler handler;
    private final String tableName;

    public DatabaseHelper(Context context, Handler handler, IDatabaseOpenHelper iDatabaseOpenHelper) {
        this.handler = handler;
        this.databaseOpenHelper = iDatabaseOpenHelper;
        this.tableName = GlobalComponent.getInstance().getDatabaseTableName();
    }

    public void clear() {
        this.handler.post(new Runnable(){

            /*
             * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
             * Loose catch block
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             * Lifted jumps to return sites
             */
            public void run() {
                Throwable throwable3222;
                if (Objects.isNull((Object)DatabaseHelper.this.database)) {
                    DatabaseHelper databaseHelper = DatabaseHelper.this;
                    databaseHelper.database = databaseHelper.databaseOpenHelper.getWritableDatabase();
                }
                if (Objects.isNull((Object)DatabaseHelper.this.database)) return;
                if (!DatabaseHelper.this.database.isOpen()) {
                    return;
                }
                DatabaseHelper.this.database.beginTransaction();
                DatabaseHelper.this.database.delete(DatabaseHelper.this.tableName, null, null);
                DatabaseHelper.this.database.setTransactionSuccessful();
                DatabaseHelper.this.database.endTransaction();
                return;
                {
                    block11 : {
                        catch (Throwable throwable2) {
                            aa.d((String)"DatabaseHelper", (String)throwable2.getMessage());
                            return;
                        }
                        catch (Throwable throwable3222) {
                        }
                        catch (Exception exception) {}
                        {
                            if (!MBridgeConstans.DEBUG) break block11;
                            exception.printStackTrace();
                        }
                    }
                    DatabaseHelper.this.database.endTransaction();
                    return;
                }
                try {
                    DatabaseHelper.this.database.endTransaction();
                    throw throwable3222;
                }
                catch (Throwable throwable4) {
                    aa.d((String)"DatabaseHelper", (String)throwable4.getMessage());
                }
                throw throwable3222;
            }
        });
    }

    public void find(final String string2, final String string3, final IDatabaseHelper.IDatabaseListener iDatabaseListener) {
        this.handler.post(new Runnable(){

            /*
             * Loose catch block
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             * Lifted jumps to return sites
             */
            public void run() {
                block15 : {
                    Cursor cursor;
                    IDatabaseHelper.IDatabaseListener iDatabaseListener3;
                    void var4_13;
                    block13 : {
                        DownloadModel downloadModel;
                        IDatabaseHelper.IDatabaseListener iDatabaseListener2;
                        block16 : {
                            block14 : {
                                block12 : {
                                    block11 : {
                                        if (Objects.isNull((Object)DatabaseHelper.this.database)) {
                                            DatabaseHelper databaseHelper = DatabaseHelper.this;
                                            databaseHelper.database = databaseHelper.databaseOpenHelper.getWritableDatabase();
                                        }
                                        if (Objects.isNull((Object)DatabaseHelper.this.database) || !DatabaseHelper.this.database.isOpen()) break block15;
                                        StringBuilder stringBuilder = new StringBuilder();
                                        stringBuilder.append("SELECT * FROM ");
                                        stringBuilder.append(DatabaseHelper.this.tableName);
                                        stringBuilder.append(" WHERE ");
                                        stringBuilder.append("download_id");
                                        stringBuilder.append(" = '");
                                        stringBuilder.append(string2);
                                        stringBuilder.append("' AND ");
                                        stringBuilder.append("director_path");
                                        stringBuilder.append(" = '");
                                        stringBuilder.append(string3);
                                        stringBuilder.append("'");
                                        String string22 = stringBuilder.toString();
                                        cursor = DatabaseHelper.this.database.rawQuery(string22, null);
                                        downloadModel = null;
                                        if (cursor == null) break block11;
                                        try {
                                            boolean bl = cursor.moveToFirst();
                                            downloadModel = null;
                                            if (!bl) break block11;
                                            downloadModel = DownloadModel.create((Cursor)cursor);
                                        }
                                        catch (Exception exception) {
                                            break block12;
                                        }
                                    }
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    if ((iDatabaseListener2 = iDatabaseListener) == null) return;
                                    break block16;
                                    catch (Throwable throwable) {
                                        cursor = null;
                                        break block13;
                                    }
                                    catch (Exception exception) {
                                        cursor = null;
                                    }
                                }
                                try {
                                    if (MBridgeConstans.DEBUG) {
                                        void var2_9;
                                        var2_9.printStackTrace();
                                    }
                                    if (cursor == null) break block14;
                                }
                                catch (Throwable throwable) {
                                    // empty catch block
                                }
                                cursor.close();
                            }
                            iDatabaseListener2 = iDatabaseListener;
                            downloadModel = null;
                            if (iDatabaseListener2 == null) return;
                        }
                        iDatabaseListener2.onDatabase(downloadModel);
                        return;
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                    if ((iDatabaseListener3 = iDatabaseListener) == null) throw var4_13;
                    iDatabaseListener3.onDatabase(null);
                    throw var4_13;
                }
                if (!Objects.isNotNull((Object)iDatabaseListener)) return;
                iDatabaseListener.onDatabase(null);
            }
        });
    }

    /*
     * Exception decompiling
     */
    public List<DownloadModel> findAll() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // java.lang.IllegalStateException: Backjump on non jumping statement [3] lbl27 : af: try { 1[TRYBLOCK]

        // org.benf.cfr.reader.b.a.a.b.g$1.a(Cleaner.java:44)
        // org.benf.cfr.reader.b.a.a.b.g$1.a(Cleaner.java:22)
        // org.benf.cfr.reader.util.d.c.d(GraphVisitorDFS.java:68)
        // org.benf.cfr.reader.b.a.a.b.g.a(Cleaner.java:54)
        // org.benf.cfr.reader.b.a.a.b.ao.a(RemoveDeterministicJumps.java:38)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:443)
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

    public void findByDownloadUrl(final String string2, final IDatabaseHelper.IDatabaseListener iDatabaseListener) {
        this.handler.post(new Runnable(){

            /*
             * Loose catch block
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             * Lifted jumps to return sites
             */
            public void run() {
                block15 : {
                    Cursor cursor;
                    IDatabaseHelper.IDatabaseListener iDatabaseListener3;
                    void var4_13;
                    block13 : {
                        DownloadModel downloadModel;
                        IDatabaseHelper.IDatabaseListener iDatabaseListener2;
                        block16 : {
                            block14 : {
                                block12 : {
                                    block11 : {
                                        if (Objects.isNull((Object)DatabaseHelper.this.database)) {
                                            DatabaseHelper databaseHelper = DatabaseHelper.this;
                                            databaseHelper.database = databaseHelper.databaseOpenHelper.getWritableDatabase();
                                        }
                                        if (Objects.isNull((Object)DatabaseHelper.this.database) || !DatabaseHelper.this.database.isOpen()) break block15;
                                        StringBuilder stringBuilder = new StringBuilder();
                                        stringBuilder.append("SELECT * FROM ");
                                        stringBuilder.append(DatabaseHelper.this.tableName);
                                        stringBuilder.append(" WHERE ");
                                        stringBuilder.append("download_url");
                                        stringBuilder.append(" = '");
                                        stringBuilder.append(string2);
                                        stringBuilder.append("'");
                                        String string22 = stringBuilder.toString();
                                        cursor = DatabaseHelper.this.database.rawQuery(string22, null);
                                        downloadModel = null;
                                        if (cursor == null) break block11;
                                        try {
                                            boolean bl = cursor.moveToFirst();
                                            downloadModel = null;
                                            if (!bl) break block11;
                                            downloadModel = DownloadModel.create((Cursor)cursor);
                                        }
                                        catch (Exception exception) {
                                            break block12;
                                        }
                                    }
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    if ((iDatabaseListener2 = iDatabaseListener) == null) return;
                                    break block16;
                                    catch (Throwable throwable) {
                                        cursor = null;
                                        break block13;
                                    }
                                    catch (Exception exception) {
                                        cursor = null;
                                    }
                                }
                                try {
                                    if (MBridgeConstans.DEBUG) {
                                        void var2_9;
                                        var2_9.printStackTrace();
                                    }
                                    if (cursor == null) break block14;
                                }
                                catch (Throwable throwable) {
                                    // empty catch block
                                }
                                cursor.close();
                            }
                            iDatabaseListener2 = iDatabaseListener;
                            downloadModel = null;
                            if (iDatabaseListener2 == null) return;
                        }
                        iDatabaseListener2.onDatabase(downloadModel);
                        return;
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                    if ((iDatabaseListener3 = iDatabaseListener) == null) throw var4_13;
                    iDatabaseListener3.onDatabase(null);
                    throw var4_13;
                }
                if (!Objects.isNotNull((Object)iDatabaseListener)) return;
                iDatabaseListener.onDatabase(null);
            }
        });
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public List<DownloadModel> getUnwantedModels(long l2) {
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            try {
                boolean bl = Objects.isNull((Object)this.database);
                cursor = null;
                if (bl) {
                    this.database = this.databaseOpenHelper.getWritableDatabase();
                }
                boolean bl2 = Objects.isNull((Object)this.database);
                cursor = null;
                if (bl2) return arrayList;
                if (!this.database.isOpen()) {
                    return arrayList;
                }
                long l3 = System.currentTimeMillis() - l2;
                SQLiteDatabase sQLiteDatabase = this.database;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("SELECT * FROM ");
                stringBuilder.append(this.tableName);
                stringBuilder.append(" WHERE ");
                stringBuilder.append("last_modified_time");
                stringBuilder.append(" <= ");
                stringBuilder.append(l3);
                cursor = sQLiteDatabase.rawQuery(stringBuilder.toString(), null);
                if (cursor != null && cursor.moveToFirst()) {
                    boolean bl3;
                    do {
                        arrayList.add((Object)DownloadModel.create((Cursor)cursor));
                    } while (bl3 = cursor.moveToNext());
                }
                if (cursor == null) return arrayList;
            }
            catch (Exception exception) {
                if (MBridgeConstans.DEBUG) {
                    exception.printStackTrace();
                }
                if (cursor == null) return arrayList;
            }
        }
        catch (Throwable throwable2) {}
        cursor.close();
        return arrayList;
        if (cursor == null) throw throwable2;
        cursor.close();
        throw throwable2;
    }

    public void insert(final DownloadModel downloadModel) {
        this.handler.postAtFrontOfQueue(new Runnable(){

            /*
             * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
             * Loose catch block
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             * Lifted jumps to return sites
             */
            public void run() {
                Throwable throwable3222;
                if (Objects.isNull((Object)DatabaseHelper.this.database)) {
                    DatabaseHelper databaseHelper = DatabaseHelper.this;
                    databaseHelper.database = databaseHelper.databaseOpenHelper.getWritableDatabase();
                }
                if (Objects.isNull((Object)DatabaseHelper.this.database)) return;
                if (!DatabaseHelper.this.database.isOpen()) {
                    return;
                }
                DatabaseHelper.this.database.beginTransaction();
                DatabaseHelper.this.database.insert(DatabaseHelper.this.tableName, null, DownloadModel.create((DownloadModel)downloadModel));
                DatabaseHelper.this.database.setTransactionSuccessful();
                DatabaseHelper.this.database.endTransaction();
                return;
                {
                    block11 : {
                        catch (Throwable throwable2) {
                            aa.d((String)"DatabaseHelper", (String)throwable2.getMessage());
                            return;
                        }
                        catch (Throwable throwable3222) {
                        }
                        catch (Exception exception) {}
                        {
                            if (!MBridgeConstans.DEBUG) break block11;
                            exception.printStackTrace();
                        }
                    }
                    DatabaseHelper.this.database.endTransaction();
                    return;
                }
                try {
                    DatabaseHelper.this.database.endTransaction();
                    throw throwable3222;
                }
                catch (Throwable throwable4) {
                    aa.d((String)"DatabaseHelper", (String)throwable4.getMessage());
                }
                throw throwable3222;
            }
        });
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public Cursor rawQuery(String string2, String[] arrstring) {
        Throwable throwable4222;
        block13 : {
            if (Objects.isNull((Object)this.database)) {
                this.database = this.databaseOpenHelper.getWritableDatabase();
            }
            if (Objects.isNull((Object)this.database) || !this.database.isOpen()) break block13;
            this.database.beginTransaction();
            Cursor cursor = this.database.rawQuery(string2, arrstring);
            this.database.setTransactionSuccessful();
            try {
                this.database.endTransaction();
                return cursor;
            }
            catch (Throwable throwable2) {
                if (!MBridgeConstans.DEBUG) return cursor;
                throwable2.printStackTrace();
                return cursor;
            }
        }
        try {
            this.database.endTransaction();
            return null;
        }
        catch (Throwable throwable3) {
            if (!MBridgeConstans.DEBUG) return null;
            throwable3.printStackTrace();
            return null;
        }
        {
            block14 : {
                catch (Throwable throwable4222) {
                }
                catch (Exception exception) {}
                {
                    if (!MBridgeConstans.DEBUG) break block14;
                    exception.printStackTrace();
                }
            }
            try {
                this.database.endTransaction();
                return null;
            }
            catch (Throwable throwable5) {
                if (!MBridgeConstans.DEBUG) return null;
                throwable5.printStackTrace();
                return null;
            }
        }
        try {
            this.database.endTransaction();
            throw throwable4222;
        }
        catch (Throwable throwable6) {
            if (!MBridgeConstans.DEBUG) throw throwable4222;
            throwable6.printStackTrace();
        }
        throw throwable4222;
    }

    public void remove(final String string2) {
        this.handler.post(new Runnable(){

            public void run() {
                block5 : {
                    if (Objects.isNull((Object)DatabaseHelper.this.database)) {
                        DatabaseHelper databaseHelper = DatabaseHelper.this;
                        databaseHelper.database = databaseHelper.databaseOpenHelper.getWritableDatabase();
                    }
                    if (!Objects.isNull((Object)DatabaseHelper.this.database)) {
                        if (!DatabaseHelper.this.database.isOpen()) {
                            return;
                        }
                        try {
                            SQLiteDatabase sQLiteDatabase = DatabaseHelper.this.database;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("DELETE FROM ");
                            stringBuilder.append(DatabaseHelper.this.tableName);
                            stringBuilder.append(" WHERE ");
                            stringBuilder.append("download_id");
                            stringBuilder.append(" = '");
                            stringBuilder.append(string2);
                            stringBuilder.append("'");
                            sQLiteDatabase.execSQL(stringBuilder.toString());
                            return;
                        }
                        catch (Exception exception) {
                            if (!MBridgeConstans.DEBUG) break block5;
                            exception.printStackTrace();
                        }
                    }
                }
            }
        });
    }

    public void remove(final String string2, final String string3) {
        this.handler.post(new Runnable(){

            public void run() {
                block5 : {
                    if (Objects.isNull((Object)DatabaseHelper.this.database)) {
                        DatabaseHelper databaseHelper = DatabaseHelper.this;
                        databaseHelper.database = databaseHelper.databaseOpenHelper.getWritableDatabase();
                    }
                    if (!Objects.isNull((Object)DatabaseHelper.this.database)) {
                        if (!DatabaseHelper.this.database.isOpen()) {
                            return;
                        }
                        try {
                            SQLiteDatabase sQLiteDatabase = DatabaseHelper.this.database;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("DELETE FROM ");
                            stringBuilder.append(DatabaseHelper.this.tableName);
                            stringBuilder.append(" WHERE ");
                            stringBuilder.append("download_id");
                            stringBuilder.append(" = '");
                            stringBuilder.append(string2);
                            stringBuilder.append("' AND ");
                            stringBuilder.append("director_path");
                            stringBuilder.append(" = '");
                            stringBuilder.append(string3);
                            stringBuilder.append("'");
                            sQLiteDatabase.execSQL(stringBuilder.toString());
                            return;
                        }
                        catch (Exception exception) {
                            if (!MBridgeConstans.DEBUG) break block5;
                            exception.printStackTrace();
                        }
                    }
                }
            }
        });
    }

    public void update(final DownloadModel downloadModel, final String string2) {
        this.handler.post(new Runnable(){

            public void run() {
                block5 : {
                    if (Objects.isNull((Object)DatabaseHelper.this.database)) {
                        DatabaseHelper databaseHelper = DatabaseHelper.this;
                        databaseHelper.database = databaseHelper.databaseOpenHelper.getWritableDatabase();
                    }
                    if (!Objects.isNull((Object)DatabaseHelper.this.database)) {
                        if (!DatabaseHelper.this.database.isOpen()) {
                            return;
                        }
                        try {
                            SQLiteDatabase sQLiteDatabase = DatabaseHelper.this.database;
                            String string22 = DatabaseHelper.this.tableName;
                            ContentValues contentValues = DownloadModel.create((DownloadModel)downloadModel);
                            String[] arrstring = new String[]{downloadModel.getDownloadId(), string2};
                            sQLiteDatabase.update(string22, contentValues, "download_id = ? AND director_path = ?", arrstring);
                            return;
                        }
                        catch (Exception exception) {
                            if (!MBridgeConstans.DEBUG) break block5;
                            exception.printStackTrace();
                        }
                    }
                }
            }
        });
    }

    public void updateProgress(final String string2, final String string3, final DownloadModel downloadModel) {
        this.handler.post(new Runnable(){

            public void run() {
                block5 : {
                    if (Objects.isNull((Object)DatabaseHelper.this.database)) {
                        DatabaseHelper databaseHelper = DatabaseHelper.this;
                        databaseHelper.database = databaseHelper.databaseOpenHelper.getWritableDatabase();
                    }
                    if (!Objects.isNull((Object)DatabaseHelper.this.database)) {
                        if (!DatabaseHelper.this.database.isOpen()) {
                            return;
                        }
                        try {
                            SQLiteDatabase sQLiteDatabase = DatabaseHelper.this.database;
                            String string22 = DatabaseHelper.this.tableName;
                            ContentValues contentValues = DownloadModel.create((DownloadModel)downloadModel);
                            String[] arrstring = new String[]{string2, string3};
                            sQLiteDatabase.update(string22, contentValues, "download_id = ? AND director_path = ?", arrstring);
                            return;
                        }
                        catch (Exception exception) {
                            if (!MBridgeConstans.DEBUG) break block5;
                            exception.printStackTrace();
                        }
                    }
                }
            }
        });
    }

    public void updateUnzipResource(final String string2, String string3, long l2) {
        this.handler.post(new Runnable(){

            public void run() {
                block5 : {
                    if (Objects.isNull((Object)DatabaseHelper.this.database)) {
                        DatabaseHelper databaseHelper = DatabaseHelper.this;
                        databaseHelper.database = databaseHelper.databaseOpenHelper.getWritableDatabase();
                    }
                    if (!Objects.isNull((Object)DatabaseHelper.this.database)) {
                        if (!DatabaseHelper.this.database.isOpen()) {
                            return;
                        }
                        try {
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("download_id", string2);
                            SQLiteDatabase sQLiteDatabase = DatabaseHelper.this.database;
                            String string22 = DatabaseHelper.this.tableName;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("download_id = '");
                            stringBuilder.append(string2);
                            stringBuilder.append("'");
                            sQLiteDatabase.update(string22, contentValues, stringBuilder.toString(), null);
                            return;
                        }
                        catch (Exception exception) {
                            if (!MBridgeConstans.DEBUG) break block5;
                            exception.printStackTrace();
                        }
                    }
                }
            }
        });
    }

}


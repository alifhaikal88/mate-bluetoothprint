/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.ContentValues
 *  android.content.Context
 *  android.database.Cursor
 *  android.database.sqlite.SQLiteDatabase
 *  com.mbridge.msdk.foundation.db.a
 *  com.mbridge.msdk.foundation.db.g
 *  com.mbridge.msdk.foundation.db.h
 *  java.io.Serializable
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
 *  java.util.ArrayList
 *  java.util.UUID
 */
package com.mbridge.msdk.foundation.db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.mbridge.msdk.foundation.db.a;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.db.h;
import com.mbridge.msdk.foundation.same.report.BatchReportMessage;
import com.mbridge.msdk.system.NoProGuard;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.UUID;

public class BatchReportDao
extends a<BatchReportMessage>
implements NoProGuard,
Serializable {
    private static volatile BatchReportDao instance;

    protected BatchReportDao(g g2) {
        super(g2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static BatchReportDao getInstance(Context context) {
        if (instance != null) return instance;
        Class<BatchReportDao> class_ = BatchReportDao.class;
        synchronized (BatchReportDao.class) {
            if (instance != null) return instance;
            instance = new BatchReportDao((g)h.a((Context)context));
            // ** MonitorExit[var2_1] (shouldn't be in output)
            return instance;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static BatchReportDao getInstance(g g2) {
        if (instance != null) return instance;
        Class<BatchReportDao> class_ = BatchReportDao.class;
        synchronized (BatchReportDao.class) {
            if (instance != null) return instance;
            instance = new BatchReportDao(g2);
            // ** MonitorExit[var2_1] (shouldn't be in output)
            return instance;
        }
    }

    public void addReportMessage(String string, int n2) {
        SQLiteDatabase sQLiteDatabase = this.getWritableDatabase();
        if (sQLiteDatabase == null) {
            return;
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("report_message", string);
            contentValues.put("time", Long.valueOf((long)System.currentTimeMillis()));
            contentValues.put("uuid", UUID.randomUUID().toString().replace((CharSequence)"-", (CharSequence)""));
            contentValues.put("report_state", Integer.valueOf((int)0));
            contentValues.put("type", Integer.valueOf((int)n2));
            sQLiteDatabase.insert("batch_report", null, contentValues);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    public void deleteBatchReportMessagesByTimestamp(long l2) {
        SQLiteDatabase sQLiteDatabase = this.getReadableDatabase();
        if (sQLiteDatabase == null) {
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("delete from ");
        stringBuilder.append("batch_report");
        stringBuilder.append(" where ");
        stringBuilder.append("time");
        stringBuilder.append(" <= ");
        stringBuilder.append(l2);
        try {
            sQLiteDatabase.execSQL(stringBuilder.toString());
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public ArrayList<BatchReportMessage> getBatchReportMessages(long l2, int n2) {
        void var32_10;
        Cursor cursor;
        block12 : {
            SQLiteDatabase sQLiteDatabase;
            ArrayList arrayList;
            block13 : {
                Cursor cursor2;
                sQLiteDatabase = this.getReadableDatabase();
                if (sQLiteDatabase == null) {
                    return null;
                }
                arrayList = new ArrayList();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("SELECT * FROM ");
                stringBuilder.append("batch_report");
                stringBuilder.append(" WHERE ");
                stringBuilder.append("time");
                stringBuilder.append(" <= ");
                stringBuilder.append(l2);
                stringBuilder.append(" AND ");
                stringBuilder.append("report_state");
                stringBuilder.append(" = 0");
                stringBuilder.append(" AND ");
                stringBuilder.append("type");
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(" = ");
                stringBuilder2.append(n2);
                stringBuilder.append(stringBuilder2.toString());
                stringBuilder.append(" ORDER BY ");
                stringBuilder.append("time");
                stringBuilder.append(" ASC ");
                try {
                    block11 : {
                        cursor2 = sQLiteDatabase.rawQuery(stringBuilder.toString(), null);
                        if (cursor2 == null) break block11;
                        try {
                            while (cursor2.moveToNext()) {
                                arrayList.add((Object)new BatchReportMessage(cursor2.getString(cursor2.getColumnIndex("uuid")), cursor2.getString(cursor2.getColumnIndex("report_message")), cursor2.getLong(cursor2.getColumnIndex("time"))));
                            }
                        }
                        catch (Throwable throwable) {
                            cursor = cursor2;
                            break block12;
                        }
                    }
                    if (cursor2 == null) break block13;
                }
                catch (Exception exception) {
                    try {
                        exception.printStackTrace();
                    }
                    catch (Throwable throwable) {
                        cursor = null;
                        break block12;
                    }
                }
                cursor2.close();
            }
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put("report_state", Integer.valueOf((int)1));
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("time <= ");
                stringBuilder.append(l2);
                sQLiteDatabase.update("batch_report", contentValues, stringBuilder.toString(), null);
                return arrayList;
            }
            catch (Exception exception) {
                exception.printStackTrace();
                return arrayList;
            }
        }
        if (cursor == null) throw var32_10;
        cursor.close();
        throw var32_10;
    }

    public void updateMessagesReportState(ArrayList<BatchReportMessage> arrayList) {
        SQLiteDatabase sQLiteDatabase = this.getWritableDatabase();
        if (arrayList != null && arrayList.size() != 0) {
            if (sQLiteDatabase == null) {
                return;
            }
            for (BatchReportMessage batchReportMessage : arrayList) {
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("report_state", Integer.valueOf((int)0));
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("uuid = '");
                    stringBuilder.append(batchReportMessage.getUuid());
                    stringBuilder.append("'");
                    sQLiteDatabase.update("batch_report", contentValues, stringBuilder.toString(), null);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
            }
        }
    }
}


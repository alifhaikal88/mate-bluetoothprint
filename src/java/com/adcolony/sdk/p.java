/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.ContentValues
 *  android.database.Cursor
 *  android.database.SQLException
 *  android.database.sqlite.SQLiteDatabase
 *  com.adcolony.sdk.e0
 *  com.adcolony.sdk.e0$a
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 */
package com.adcolony.sdk;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.adcolony.sdk.e0;

class p {
    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    static void a(int n2, long l2, String string2, String string3, SQLiteDatabase sQLiteDatabase) {
        block10 : {
            try {
                sQLiteDatabase.beginTransaction();
                if (string2 == null) {
                    string2 = "rowid";
                    l2 = -1L;
                }
                if (n2 >= 0) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("select ");
                    stringBuilder.append(string2);
                    stringBuilder.append(" from ");
                    stringBuilder.append(string3);
                    stringBuilder.append(" order by ");
                    stringBuilder.append(string2);
                    stringBuilder.append(" desc limit 1 offset ");
                    stringBuilder.append(n2);
                    cursor = sQLiteDatabase.rawQuery(stringBuilder.toString(), null);
                    if (cursor.moveToFirst()) {
                        l2 = Math.max((long)l2, (long)cursor.getLong(0));
                    }
                    cursor.close();
                }
                if (l2 >= 0L) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("delete from ");
                    stringBuilder.append(string3);
                    stringBuilder.append(" where ");
                    stringBuilder.append(string2);
                    stringBuilder.append(" <= ");
                    stringBuilder.append(l2);
                    sQLiteDatabase.execSQL(stringBuilder.toString());
                }
                sQLiteDatabase.setTransactionSuccessful();
                break block10;
            }
            catch (Throwable throwable2) {
                ** GOTO lbl40
            }
            catch (SQLException sQLException) {
                new e0.a().a("Exception on deleting excessive rows:").a(sQLException.toString()).a(e0.g);
            }
        }
        try {
            sQLiteDatabase.endTransaction();
            return;
lbl40: // 1 sources:
            sQLiteDatabase.endTransaction();
            throw throwable2;
        }
        catch (Throwable throwable3) {
            new e0.a().a("Error on deleting excessive rows:").a(throwable3.toString()).a(e0.i);
            return;
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    static void a(String string2, ContentValues contentValues, SQLiteDatabase sQLiteDatabase) {
        block6 : {
            try {
                sQLiteDatabase.beginTransaction();
                sQLiteDatabase.insertOrThrow(string2, null, contentValues);
                sQLiteDatabase.setTransactionSuccessful();
                break block6;
            }
            catch (Throwable throwable2) {
                ** GOTO lbl25
            }
            catch (SQLException sQLException) {
                a2 = new e0.a();
                stringBuilder = new StringBuilder();
                stringBuilder.append("Exception on insert to ");
                stringBuilder.append(string2);
                stringBuilder.append(", db version:");
                a3 = a2.a(stringBuilder.toString()).a(sQLiteDatabase.getVersion());
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append(". Values: ");
                stringBuilder2.append(contentValues.toString());
                stringBuilder2.append(" caused: ");
                a3.a(stringBuilder2.toString()).a(sQLException.toString()).a(e0.g);
            }
        }
        try {
            sQLiteDatabase.endTransaction();
            return;
lbl25: // 1 sources:
            sQLiteDatabase.endTransaction();
            throw throwable2;
        }
        catch (Throwable throwable3) {
            a4 = new e0.a();
            stringBuilder = new StringBuilder();
            stringBuilder.append("Error on insert to ");
            stringBuilder.append(string2);
            stringBuilder.append(", db version:");
            a5 = a4.a(stringBuilder.toString()).a(sQLiteDatabase.getVersion());
            stringBuilder3 = new StringBuilder();
            stringBuilder3.append(". Values: ");
            stringBuilder3.append(contentValues.toString());
            stringBuilder3.append(" caused: ");
            a5.a(stringBuilder3.toString()).a(throwable3.toString()).a(e0.i);
            return;
        }
    }
}


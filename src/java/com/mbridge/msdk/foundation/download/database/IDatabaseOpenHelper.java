/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.database.sqlite.SQLiteDatabase
 *  java.lang.Object
 */
package com.mbridge.msdk.foundation.download.database;

import android.database.sqlite.SQLiteDatabase;

public interface IDatabaseOpenHelper {
    public SQLiteDatabase getReadableDatabase();

    public SQLiteDatabase getWritableDatabase();
}


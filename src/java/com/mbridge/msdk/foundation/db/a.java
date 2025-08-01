/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.database.sqlite.SQLiteDatabase
 *  java.lang.Object
 */
package com.mbridge.msdk.foundation.db;

import android.database.sqlite.SQLiteDatabase;
import com.mbridge.msdk.foundation.db.g;

public class a<T> {
    protected g mHelper = null;

    public a(g g2) {
        this.mHelper = g2;
    }

    protected SQLiteDatabase getReadableDatabase() {
        a a2 = this;
        synchronized (a2) {
            SQLiteDatabase sQLiteDatabase = this.mHelper.a();
            return sQLiteDatabase;
        }
    }

    protected SQLiteDatabase getWritableDatabase() {
        a a2 = this;
        synchronized (a2) {
            SQLiteDatabase sQLiteDatabase = this.mHelper.b();
            return sQLiteDatabase;
        }
    }
}


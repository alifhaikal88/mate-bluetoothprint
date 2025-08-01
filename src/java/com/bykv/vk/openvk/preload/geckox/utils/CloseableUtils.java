/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.database.Cursor
 *  android.database.sqlite.SQLiteDatabase
 *  java.io.Closeable
 *  java.io.IOException
 *  java.lang.Exception
 *  java.lang.Object
 */
package com.bykv.vk.openvk.preload.geckox.utils;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.bykv.vk.openvk.preload.geckox.h.b;
import java.io.Closeable;
import java.io.IOException;

public class CloseableUtils {
    public static boolean close(Cursor cursor) {
        if (cursor == null) {
            return true;
        }
        try {
            cursor.close();
            return true;
        }
        catch (Exception exception) {
            b.b("gecko-debug-tag", "close:", exception);
            return false;
        }
    }

    public static boolean close(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase == null) {
            return true;
        }
        try {
            sQLiteDatabase.close();
            return true;
        }
        catch (Exception exception) {
            b.b("gecko-debug-tag", "close:", exception);
            return false;
        }
    }

    public static boolean close(Closeable closeable) {
        if (closeable == null) {
            return true;
        }
        try {
            closeable.close();
            return true;
        }
        catch (IOException iOException) {
            b.b("gecko-debug-tag", "close:", iOException);
            return false;
        }
    }
}


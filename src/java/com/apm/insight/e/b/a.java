/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.ContentValues
 *  android.database.sqlite.SQLiteDatabase
 *  com.apm.insight.c
 *  com.apm.insight.l.q
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.HashMap
 *  java.util.Set
 */
package com.apm.insight.e.b;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.apm.insight.c;
import com.apm.insight.l.q;
import java.util.HashMap;
import java.util.Set;

public abstract class a<T> {
    protected final String a = "_id";
    protected final String b;

    protected a(String string) {
        this.b = string;
    }

    protected abstract ContentValues a(T var1);

    protected abstract HashMap<String, String> a();

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void a(SQLiteDatabase sQLiteDatabase) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CREATE TABLE ");
        stringBuilder.append(this.b);
        stringBuilder.append(" (_id INTEGER PRIMARY KEY AUTOINCREMENT, ");
        HashMap<String, String> hashMap = this.a();
        if (hashMap == null) return;
        try {
            for (String string : hashMap.keySet()) {
                stringBuilder.append(string);
                stringBuilder.append(" ");
                stringBuilder.append((String)hashMap.get((Object)string));
                stringBuilder.append(",");
            }
            stringBuilder.delete(-1 + stringBuilder.length(), stringBuilder.length());
            stringBuilder.append(")");
            sQLiteDatabase.execSQL(stringBuilder.toString());
            return;
        }
        catch (Throwable throwable) {
            c.a().a("NPTH_CATCH", throwable);
        }
    }

    public void a(SQLiteDatabase sQLiteDatabase, T t2) {
        if (sQLiteDatabase != null && t2 != null) {
            try {
                sQLiteDatabase.insert(this.b, null, this.a(t2));
                return;
            }
            catch (Throwable throwable) {
                q.b((Throwable)throwable);
            }
        }
    }
}


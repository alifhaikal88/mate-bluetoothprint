/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.ContentValues
 *  android.database.Cursor
 *  android.database.sqlite.SQLiteDatabase
 *  android.text.TextUtils
 *  com.apm.insight.l.q
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.HashMap
 */
package com.apm.insight.e.b;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.apm.insight.e.b.a;
import com.apm.insight.l.q;
import java.util.HashMap;

public class b
extends a<com.apm.insight.e.a.a> {
    public b() {
        super("duplicatelog");
    }

    @Override
    protected ContentValues a(com.apm.insight.e.a.a a2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("path", a2.a);
        contentValues.put("insert_time", Long.valueOf((long)a2.b));
        return contentValues;
    }

    @Override
    protected HashMap<String, String> a() {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"path", (Object)"TEXT");
        hashMap.put((Object)"insert_time", (Object)"INTEGER");
        hashMap.put((Object)"ext1", (Object)"TEXT");
        hashMap.put((Object)"ext2", (Object)"TEXT");
        return hashMap;
    }

    @Override
    public void a(SQLiteDatabase sQLiteDatabase, com.apm.insight.e.a.a a2) {
        if (a2 != null) {
            if (this.a(sQLiteDatabase, a2.a)) {
                return;
            }
            super.a(sQLiteDatabase, a2);
            try {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("delete from ");
                stringBuilder.append(this.b);
                stringBuilder.append(" where ");
                stringBuilder.append("_id");
                stringBuilder.append(" in (select ");
                stringBuilder.append("_id");
                stringBuilder.append(" from ");
                stringBuilder.append(this.b);
                stringBuilder.append(" order by ");
                stringBuilder.append("insert_time");
                stringBuilder.append(" desc limit 1000 offset ");
                stringBuilder.append(500);
                stringBuilder.append(")");
                sQLiteDatabase.execSQL(stringBuilder.toString());
                return;
            }
            catch (Exception exception) {
                q.b((Throwable)exception);
            }
        }
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public boolean a(SQLiteDatabase sQLiteDatabase, String string) {
        boolean bl;
        int n2;
        block5 : {
            void var4_8;
            block6 : {
                bl = false;
                if (sQLiteDatabase == null) return bl;
                if (TextUtils.isEmpty((CharSequence)string)) {
                    return false;
                }
                Cursor cursor = sQLiteDatabase.query(this.b, null, "path=?", new String[]{string}, null, null, null);
                n2 = cursor.getCount();
                try {
                    cursor.close();
                    break block5;
                }
                catch (Throwable throwable) {
                    break block6;
                }
                catch (Throwable throwable) {
                    n2 = 0;
                }
            }
            q.b((Throwable)var4_8);
        }
        bl = false;
        if (n2 <= 0) return bl;
        return true;
    }
}


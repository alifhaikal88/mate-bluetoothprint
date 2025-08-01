/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.ContentValues
 *  android.content.Context
 *  android.database.Cursor
 *  android.database.sqlite.SQLiteDatabase
 *  android.database.sqlite.SQLiteDatabase$CursorFactory
 *  android.database.sqlite.SQLiteOpenHelper
 *  android.os.SystemClock
 *  android.util.Log
 *  com.ironsource.environment.c.a
 *  java.lang.Class
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.List
 *  org.json.JSONObject
 */
package com.ironsource.b;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.SystemClock;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

public final class a
extends SQLiteOpenHelper {
    private static a a;
    private final int b = 4;
    private final int c = 400;
    private final String d = "DROP TABLE IF EXISTS events";
    private final String e = "CREATE TABLE events (_id INTEGER PRIMARY KEY,eventid INTEGER,timestamp INTEGER,type TEXT,data TEXT )";

    private a(Context context, String string2, int n2) {
        super(context, string2, null, n2);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    private SQLiteDatabase a(boolean var1_1) {
        var9_2 = this;
        // MONITORENTER : var9_2
        var2_3 = 0;
        do {
            if (!var1_1) ** GOTO lbl10
            try {
                var8_6 = this.getWritableDatabase();
                // MONITOREXIT : var9_2
                return var8_6;
lbl10: // 1 sources:
                var7_7 = this.getReadableDatabase();
                // MONITOREXIT : var9_2
                return var7_7;
            }
            catch (Throwable var3_4) {
                if (++var2_3 >= 4) throw var3_4;
                var5_5 = var2_3 * 400;
                SystemClock.sleep((long)var5_5);
            }
        } while (true);
    }

    public static a a(Context context, String string2, int n2) {
        Class<a> class_ = a.class;
        synchronized (a.class) {
            if (a == null) {
                a = new a(context, string2, 5);
            }
            a a2 = a;
            // ** MonitorExit[var5_3] (shouldn't be in output)
            return a2;
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final ArrayList<com.ironsource.environment.c.a> a(String var1_1) {
        block17 : {
            block19 : {
                block18 : {
                    var14_2 = this;
                    // MONITORENTER : var14_2
                    var2_3 = new ArrayList();
                    var3_4 = null;
                    var5_5 = this.a(false);
                    var10_6 = new String[]{var1_1};
                    var3_4 = var5_5.query("events", null, "type = ?", var10_6, null, null, "timestamp ASC");
                    if (var3_4.getCount() > 0) {
                        var3_4.moveToFirst();
                        while (!var3_4.isAfterLast()) {
                            var2_3.add((Object)new com.ironsource.environment.c.a(var3_4.getInt(var3_4.getColumnIndex("eventid")), var3_4.getLong(var3_4.getColumnIndex("timestamp")), new JSONObject(var3_4.getString(var3_4.getColumnIndex("data")))));
                            var3_4.moveToNext();
                        }
                        var3_4.close();
                    }
                    if (var3_4 == null) ** GOTO lbl24
                    {
                        catch (Throwable var4_7) {
                            break block18;
                        }
                    }
                    if (!var3_4.isClosed()) {
                        var3_4.close();
                    }
lbl24: // 4 sources:
                    if (var5_5 == null || !var5_5.isOpen()) break block17;
                    break block19;
                    catch (Throwable var4_8) {
                        var5_5 = null;
                    }
                }
                Log.e((String)"IronSource", (String)"Exception while loading events: ", (Throwable)var4_9);
                if (var3_4 == null) ** GOTO lbl35
                if (!var3_4.isClosed()) {
                    var3_4.close();
                }
lbl35: // 4 sources:
                if (var5_5 == null || !(var9_10 = var5_5.isOpen())) break block17;
            }
            var5_5.close();
            return var2_3;
        }
        // MONITOREXIT : var14_2
        return var2_3;
        catch (Throwable var6_11) {
            if (var3_4 == null) ** GOTO lbl47
            if (!var3_4.isClosed()) {
                var3_4.close();
            }
lbl47: // 4 sources:
            if (var5_5 == null) throw var6_11;
            if (var5_5.isOpen() == false) throw var6_11;
            var5_5.close();
            throw var6_11;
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
    public final void a(List<com.ironsource.environment.c.a> list, String string2) {
        SQLiteDatabase sQLiteDatabase;
        block17 : {
            a a2 = this;
            // MONITORENTER : a2
            if (list == null) {
                // MONITOREXIT : a2
                return;
            }
            boolean bl = list.isEmpty();
            if (bl) {
                return;
            }
            sQLiteDatabase = null;
            SQLiteDatabase sQLiteDatabase2 = this.a(true);
            try {
                for (com.ironsource.environment.c.a a3 : list) {
                    ContentValues contentValues;
                    if (a3 != null) {
                        contentValues = new ContentValues(4);
                        contentValues.put("eventid", Integer.valueOf((int)a3.a()));
                        contentValues.put("timestamp", Long.valueOf((long)a3.b()));
                        contentValues.put("type", string2);
                        contentValues.put("data", a3.c());
                    } else {
                        contentValues = null;
                    }
                    if (sQLiteDatabase2 == null || contentValues == null) continue;
                    sQLiteDatabase2.insert("events", null, contentValues);
                }
            }
            catch (Throwable throwable) {
                sQLiteDatabase = sQLiteDatabase2;
                break block17;
            }
            if (sQLiteDatabase2 == null || !sQLiteDatabase2.isOpen()) return;
            {
                sQLiteDatabase2.close();
                // MONITOREXIT : a2
                return;
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        try {
            void var6_12;
            Log.e((String)"IronSource", (String)"Exception while saving events: ", (Throwable)var6_12);
        }
        catch (Throwable throwable) {
            if (sQLiteDatabase == null) throw throwable;
            if (!sQLiteDatabase.isOpen()) throw throwable;
            sQLiteDatabase.close();
            throw throwable;
        }
        if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
            sQLiteDatabase.close();
            // MONITOREXIT : a2
            return;
        }
        // MONITOREXIT : a2
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final void b(String string2) {
        a a2 = this;
        // MONITORENTER : a2
        SQLiteDatabase sQLiteDatabase = null;
        String[] arrstring = new String[]{string2};
        try {
            sQLiteDatabase = this.a(true);
            sQLiteDatabase.delete("events", "type = ?", arrstring);
        }
        catch (Throwable throwable) {
            try {
                Log.e((String)"IronSource", (String)"Exception while clearing events: ", (Throwable)throwable);
                return;
            }
            finally {
                if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
                    // MONITOREXIT : a2
                    return;
                }
                sQLiteDatabase.close();
            }
        }
        if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) return;
        {
            sQLiteDatabase.close();
            // MONITOREXIT : a2
            return;
        }
    }

    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE events (_id INTEGER PRIMARY KEY,eventid INTEGER,timestamp INTEGER,type TEXT,data TEXT )");
    }

    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int n2, int n3) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS events");
        this.onCreate(sQLiteDatabase);
    }
}


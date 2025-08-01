/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.ContentValues
 *  android.database.Cursor
 *  android.database.sqlite.SQLiteDatabase
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  org.json.JSONObject
 */
package com.mbridge.msdk.foundation.db;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.db.a;
import com.mbridge.msdk.foundation.db.f;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.tools.aa;
import org.json.JSONObject;

public final class m
extends a {
    private static String a = "ReplaceTempDao";
    private static m b;

    private m(g g2) {
        super(g2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static m a(g g2) {
        if (b != null) return b;
        Class<f> class_ = f.class;
        synchronized (f.class) {
            if (b != null) return b;
            b = new m(g2);
            // ** MonitorExit[var2_1] (shouldn't be in output)
            return b;
        }
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public final JSONObject a() {
        JSONObject jSONObject;
        Cursor cursor;
        block14 : {
            Throwable throwable;
            JSONObject jSONObject2;
            block15 : {
                block13 : {
                    long l2 = 604800000;
                    long l3 = System.currentTimeMillis() - l2;
                    try {
                        if (this.getWritableDatabase() != null) {
                            SQLiteDatabase sQLiteDatabase = this.getWritableDatabase();
                            String[] arrstring = new String[]{String.valueOf((long)l3)};
                            sQLiteDatabase.delete("c_replace_temp", "time<?", arrstring);
                        }
                    }
                    catch (Exception exception) {
                        exception.printStackTrace();
                    }
                    cursor = this.getReadableDatabase().rawQuery("SELECT * FROM c_replace_temp", null);
                    if (cursor != null) {
                        if (cursor.getCount() <= 0) break block13;
                        jSONObject2 = new JSONObject();
                        try {
                            while (cursor.moveToNext()) {
                                jSONObject2.put(cursor.getString(cursor.getColumnIndex("d_key")), (Object)new JSONObject(cursor.getString(cursor.getColumnIndex("d_value"))));
                            }
                            jSONObject = jSONObject2;
                            break block14;
                        }
                        catch (Throwable throwable2) {
                            break block15;
                        }
                    }
                }
                jSONObject = null;
                if (cursor != null) {
                    cursor.close();
                    jSONObject = null;
                }
                break block14;
                catch (Throwable throwable3) {
                    throwable = throwable3;
                    jSONObject2 = null;
                }
            }
            try {
                aa.d(a, throwable.getMessage());
                if (cursor == null) return jSONObject2;
            }
            catch (Throwable throwable4) {
                if (cursor == null) throw throwable4;
                cursor.close();
                throw throwable4;
            }
            cursor.close();
            return jSONObject2;
        }
        if (cursor == null) return jSONObject;
        cursor.close();
        return jSONObject;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public final JSONObject a(String var1_1) {
        block9 : {
            var2_2 = TextUtils.isEmpty((CharSequence)var1_1);
            var3_3 = null;
            if (var2_2) {
                return null;
            }
            var4_4 = new StringBuilder();
            var4_4.append("SELECT * FROM c_replace_temp WHERE d_key = '");
            var4_4.append(var1_1);
            var4_4.append("'");
            var8_5 = var4_4.toString();
            var9_6 = this.getReadableDatabase().rawQuery(var8_5, null);
            if (var9_6 == null) ** GOTO lbl-1000
            try {
                var12_7 = var9_6.getCount();
                var3_3 = null;
                if (var12_7 > 0) {
                    var3_3 = new JSONObject();
                    while (var9_6.moveToNext()) {
                        var3_3 = new JSONObject(var9_6.getString(var9_6.getColumnIndex("d_value")));
                    }
                } else lbl-1000: // 2 sources:
                {
                    var3_3 = null;
                    if (var9_6 != null) {
                        var9_6.close();
                        var3_3 = null;
                    }
                }
                if (var9_6 == null) return var3_3;
                break block9;
            }
            catch (Throwable var10_8) {}
            try {
                aa.d(m.a, var10_8.getMessage());
                if (var9_6 == null) return var3_3;
            }
            catch (Throwable var11_9) {
                if (var9_6 == null) throw var11_9;
                var9_6.close();
                throw var11_9;
            }
        }
        var9_6.close();
        return var3_3;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(String string2, JSONObject jSONObject) {
        try {
            boolean bl;
            if (this.getWritableDatabase() == null) {
                return;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("d_key", string2);
            contentValues.put("d_value", jSONObject.toString());
            contentValues.put("time", Long.valueOf((long)System.currentTimeMillis()));
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("SELECT d_value FROM c_replace_temp WHERE d_key='");
            stringBuilder.append(string2);
            stringBuilder.append("'");
            String string3 = stringBuilder.toString();
            Cursor cursor = this.getReadableDatabase().rawQuery(string3, null);
            if (cursor != null && cursor.getCount() > 0) {
                cursor.close();
                bl = true;
            } else {
                if (cursor != null) {
                    cursor.close();
                }
                bl = false;
            }
            if (!bl) {
                this.getWritableDatabase().insert("c_replace_temp", null, contentValues);
                return;
            }
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("d_key = '");
            stringBuilder2.append(string2);
            stringBuilder2.append("'");
            String string4 = stringBuilder2.toString();
            this.getWritableDatabase().update("c_replace_temp", contentValues, string4, null);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }
}


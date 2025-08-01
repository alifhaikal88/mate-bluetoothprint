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
 *  android.text.TextUtils
 *  com.bykv.vk.openvk.preload.geckox.h.b
 *  com.bykv.vk.openvk.preload.geckox.statistic.model.StatisticModel
 *  com.bykv.vk.openvk.preload.geckox.statistic.model.StatisticModel$PackageStatisticModel
 *  com.bykv.vk.openvk.preload.geckox.utils.CloseableUtils
 *  com.bykv.vk.openvk.preload.geckox.utils.a
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.List
 */
package com.bykv.vk.openvk.preload.geckox.a;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import com.bykv.vk.openvk.preload.geckox.statistic.model.StatisticModel;
import com.bykv.vk.openvk.preload.geckox.utils.CloseableUtils;
import com.bykv.vk.openvk.preload.geckox.utils.a;
import java.util.ArrayList;
import java.util.List;

public class b
extends SQLiteOpenHelper {
    private static volatile b a;

    private b(Context context, String string2) {
        super(context, string2, null, 1);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static b a(Context context) {
        if (a != null) return a;
        Class<b> class_ = b.class;
        synchronized (b.class) {
            String string2;
            if (a != null) return a;
            Context context2 = context.getApplicationContext();
            StringBuilder stringBuilder = new StringBuilder("geckox_clean_statistic");
            if (!TextUtils.isEmpty((CharSequence)a.a)) {
                string2 = a.a;
            } else {
                String string3;
                a.a = string3 = a.a();
                if (!TextUtils.isEmpty((CharSequence)string3)) {
                    string2 = a.a;
                } else {
                    String string4;
                    a.a = string4 = a.b();
                    if (!TextUtils.isEmpty((CharSequence)string4)) {
                        string2 = a.a;
                    } else {
                        a.a = string2 = a.c((Context)context);
                    }
                }
            }
            stringBuilder.append(string2);
            stringBuilder.append(".db");
            a = new b(context2, stringBuilder.toString());
            // ** MonitorExit[var9_1] (shouldn't be in output)
            return a;
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public final List<StatisticModel.PackageStatisticModel> a() {
        block7 : {
            block6 : {
                block5 : {
                    arrayList = new ArrayList();
                    cursor2 = null;
                    cursor = this.getWritableDatabase().query("geckox_clean_statistic", null, null, null, null, null, null);
                    if (cursor != null) break block5;
                    return arrayList;
                }
                ** try [egrp 1[TRYBLOCK] [1 : 34->339)] { 
lbl9: // 1 sources:
                ** GOTO lbl13
                catch (Exception exception) {
                    // empty catch block
                }
                {
                    break block6;
lbl13: // 2 sources:
                    while (cursor.moveToNext()) {
                        string2 = cursor.getString(cursor.getColumnIndex("access_key"));
                        string3 = cursor.getString(cursor.getColumnIndex("channel"));
                        n2 = cursor.getInt(cursor.getColumnIndex("clean_type"));
                        n3 = cursor.getInt(cursor.getColumnIndex("status"));
                        l2 = cursor.getInt(cursor.getColumnIndex("pkg_id"));
                        n4 = cursor.getInt(cursor.getColumnIndex("err_code"));
                        string4 = cursor.getString(cursor.getColumnIndex("err_msg"));
                        n5 = cursor.getInt(cursor.getColumnIndex("clean_strategy"));
                        l3 = cursor.getLong(cursor.getColumnIndex("clean_duration"));
                        packageStatisticModel = new StatisticModel.PackageStatisticModel();
                        packageStatisticModel.accessKey = string2;
                        packageStatisticModel.channel = string3;
                        packageStatisticModel.statsType = n3;
                        packageStatisticModel.id = l2;
                        string5 = n4 == 0 ? null : String.valueOf((int)n4);
                        packageStatisticModel.errCode = string5;
                        packageStatisticModel.errMsg = string4;
                        packageStatisticModel.cleanType = n2;
                        packageStatisticModel.cleanDuration = l3;
                        packageStatisticModel.cleanStrategy = n5;
                        arrayList.add((Object)packageStatisticModel);
                    }
                    this.getWritableDatabase().delete("geckox_clean_statistic", null, null);
                    break block7;
                }
lbl38: // 1 sources:
                catch (Exception exception) {
                    cursor2 = cursor;
                }
            }
            com.bykv.vk.openvk.preload.geckox.h.b.a((String)"clean-channel", (String)"get all statistic failed!", (Throwable)var3_17);
            cursor = cursor2;
        }
        CloseableUtils.close(cursor);
        return arrayList;
    }

    final void a(String string2, String string3, int n2, int n3, long l2, int n4, String string4, long l3) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("access_key", string2);
        contentValues.put("channel", string3);
        contentValues.put("clean_type", Integer.valueOf((int)n2));
        contentValues.put("status", Integer.valueOf((int)n3));
        contentValues.put("pkg_id", Long.valueOf((long)l2));
        contentValues.put("err_code", Integer.valueOf((int)n4));
        contentValues.put("err_msg", string4);
        contentValues.put("clean_duration", Long.valueOf((long)l3));
        contentValues.put("clean_strategy", Integer.valueOf((int)1));
        try {
            this.getWritableDatabase().insert("geckox_clean_statistic", null, contentValues);
            return;
        }
        catch (Exception exception) {
            com.bykv.vk.openvk.preload.geckox.h.b.a((String)"clean-channel", (String)"insert failed", (Throwable)exception);
            return;
        }
    }

    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("create table if not exists geckox_clean_statistic (id integer primary key autoincrement,access_key text,channel text,clean_type integer,status integer,pkg_id integer,err_code integer,clean_strategy integer,clean_duration integer,err_msg text)");
    }

    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int n2, int n3) {
    }
}


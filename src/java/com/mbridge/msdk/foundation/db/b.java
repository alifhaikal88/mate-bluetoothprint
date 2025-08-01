/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.ContentValues
 *  android.content.Context
 *  android.database.Cursor
 *  android.database.sqlite.SQLiteDatabase
 *  android.text.TextUtils
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.foundation.entity.c
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.List
 */
package com.mbridge.msdk.foundation.db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.db.a;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.db.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.c;
import com.mbridge.msdk.foundation.tools.aa;
import java.util.ArrayList;
import java.util.List;

public class b
extends a {
    private static volatile b a;

    private b(g g2) {
        super(g2);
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
            if (a != null) return a;
            a = new b(h.a(context));
            // ** MonitorExit[var2_1] (shouldn't be in output)
            return a;
        }
    }

    public final int a() {
        SQLiteDatabase sQLiteDatabase;
        block3 : {
            try {
                sQLiteDatabase = this.getWritableDatabase();
                if (sQLiteDatabase != null) break block3;
                return 0;
            }
            catch (Exception exception) {
                aa.d("BidReplaceCampaignDao", exception.getLocalizedMessage());
                return 0;
            }
        }
        int n2 = sQLiteDatabase.delete("bid_replace_campaign", "is_replace = 0", null);
        return n2;
    }

    public final int a(String string2) {
        SQLiteDatabase sQLiteDatabase;
        String string3;
        block3 : {
            try {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("real_request_id = '");
                stringBuilder.append(string2);
                stringBuilder.append("' AND ");
                stringBuilder.append("is_replace");
                stringBuilder.append(" = ");
                stringBuilder.append(1);
                string3 = stringBuilder.toString();
                sQLiteDatabase = this.getWritableDatabase();
                if (sQLiteDatabase != null) break block3;
                return 0;
            }
            catch (Exception exception) {
                aa.d("BidReplaceCampaignDao", exception.getLocalizedMessage());
                return 0;
            }
        }
        int n2 = sQLiteDatabase.delete("bid_replace_campaign", string3, null);
        return n2;
    }

    public final int a(String string2, String string3) {
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return 0;
        }
        if (TextUtils.isEmpty((CharSequence)string3)) {
            return 0;
        }
        if (this.getWritableDatabase() == null) {
            return 0;
        }
        try {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("bid_unit_id");
            stringBuilder.append(" = '");
            stringBuilder.append(string3);
            stringBuilder.append("' AND ");
            stringBuilder.append("expect_bid_token");
            stringBuilder.append(" = '");
            stringBuilder.append(string2);
            stringBuilder.append("'");
            ContentValues contentValues = new ContentValues();
            contentValues.put("is_replace", Integer.valueOf((int)1));
            int n2 = this.getWritableDatabase().update("bid_replace_campaign", contentValues, stringBuilder.toString(), null);
            return n2;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return 0;
        }
    }

    public final int a(String string2, String string3, String string4) {
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return 0;
        }
        if (TextUtils.isEmpty((CharSequence)string3)) {
            return 0;
        }
        if (TextUtils.isEmpty((CharSequence)string4)) {
            return 0;
        }
        if (this.getWritableDatabase() == null) {
            return 0;
        }
        try {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("bid_unit_id");
            stringBuilder.append(" = '");
            stringBuilder.append(string3);
            stringBuilder.append("' AND ");
            stringBuilder.append("expect_bid_token");
            stringBuilder.append(" = '");
            stringBuilder.append(string2);
            stringBuilder.append("'");
            ContentValues contentValues = new ContentValues();
            contentValues.put("expect_encrypt_price", string4);
            int n2 = this.getWritableDatabase().update("bid_replace_campaign", contentValues, stringBuilder.toString(), null);
            return n2;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return 0;
        }
    }

    public final void a(String string2, List<CampaignEx> list) {
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return;
        }
        if (list != null && list.size() > 0) {
            String string3;
            String string4;
            SQLiteDatabase sQLiteDatabase;
            String string5;
            block5 : {
                string4 = ((CampaignEx)list.get(0)).getRequestId();
                string5 = ((CampaignEx)list.get(0)).getEncryptPrice();
                string3 = ((CampaignEx)list.get(0)).getCampaignUnitId();
                sQLiteDatabase = this.getWritableDatabase();
                if (sQLiteDatabase != null) break block5;
                return;
            }
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put("bid_unit_id", string3);
                contentValues.put("expect_bid_token", string2);
                contentValues.put("expect_encrypt_price", "");
                contentValues.put("real_request_id", string4);
                contentValues.put("real_encrypt_price", string5);
                contentValues.put("real_token_rule", Integer.valueOf((int)1));
                contentValues.put("is_replace", Integer.valueOf((int)0));
                sQLiteDatabase.insert("bid_replace_campaign", null, contentValues);
                return;
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final List<c> b(String string2, String string3) {
        Throwable throwable2;
        Cursor cursor;
        block14 : {
            ArrayList arrayList;
            block13 : {
                arrayList = new ArrayList();
                if (TextUtils.isEmpty((CharSequence)string2)) {
                    return arrayList;
                }
                if (TextUtils.isEmpty((CharSequence)string3)) {
                    return arrayList;
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("SELECT * FROM bid_replace_campaign WHERE ");
                stringBuilder.append("bid_unit_id");
                stringBuilder.append(" = '");
                stringBuilder.append(string2);
                stringBuilder.append("' AND ");
                stringBuilder.append("real_request_id");
                stringBuilder.append(" = '");
                stringBuilder.append(string3);
                stringBuilder.append("'");
                cursor = null;
                try {
                    Object object;
                    Object object2 = object = new Object();
                    // MONITORENTER : object2
                }
                catch (Throwable throwable2) {
                    break block14;
                }
                catch (Exception exception) {
                    aa.d("BidReplaceCampaignDao", exception.getLocalizedMessage());
                    if (cursor == null) return arrayList;
                }
                cursor = this.getReadableDatabase().rawQuery(stringBuilder.toString(), null);
                // MONITOREXIT : object2
                if (cursor != null) {
                    if (cursor.getCount() <= 0) break block13;
                    while (cursor.moveToNext()) {
                        c c2 = new c();
                        String string4 = cursor.getString(cursor.getColumnIndex("bid_unit_id"));
                        String string5 = cursor.getString(cursor.getColumnIndex("expect_bid_token"));
                        String string6 = cursor.getString(cursor.getColumnIndex("expect_encrypt_price"));
                        String string7 = cursor.getString(cursor.getColumnIndex("real_request_id"));
                        String string8 = cursor.getString(cursor.getColumnIndex("real_encrypt_price"));
                        int n2 = cursor.getInt(cursor.getColumnIndex("real_token_rule"));
                        int n3 = cursor.getInt(cursor.getColumnIndex("is_replace"));
                        c2.a(string4);
                        c2.b(string5);
                        c2.c(string6);
                        c2.d(string7);
                        c2.e(string8);
                        c2.a(n2);
                        c2.b(n3);
                        arrayList.add((Object)c2);
                    }
                }
            }
            if (cursor == null) return arrayList;
            cursor.close();
            return arrayList;
        }
        if (cursor == null) throw throwable2;
        cursor.close();
        throw throwable2;
    }
}


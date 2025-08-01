/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.ContentValues
 *  android.database.Cursor
 *  android.database.sqlite.SQLiteDatabase
 *  android.text.TextUtils
 *  com.mbridge.msdk.c.c
 *  com.mbridge.msdk.c.d
 *  com.mbridge.msdk.click.CommonJumpLoader
 *  com.mbridge.msdk.click.CommonJumpLoader$JumpLoaderResult
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 */
package com.mbridge.msdk.foundation.db;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.mbridge.msdk.c.c;
import com.mbridge.msdk.click.CommonJumpLoader;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.db.a;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ag;

public class d
extends a<CommonJumpLoader.JumpLoaderResult> {
    public static final String a = "d";
    private static d b;

    private d(g g2) {
        super(g2);
    }

    public static d a(g g2) {
        Class<d> class_ = d.class;
        synchronized (d.class) {
            if (b == null) {
                b = new d(g2);
            }
            d d2 = b;
            // ** MonitorExit[var3_1] (shouldn't be in output)
            return d2;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c(String string2, String string3) {
        d d2 = this;
        synchronized (d2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("SELECT id FROM campaignclick WHERE id='");
            stringBuilder.append(string2);
            stringBuilder.append("' AND ");
            stringBuilder.append("unitid");
            stringBuilder.append("= '");
            stringBuilder.append(string3);
            stringBuilder.append("'");
            String string4 = stringBuilder.toString();
            Cursor cursor = this.getReadableDatabase().rawQuery(string4, null);
            if (cursor != null && cursor.getCount() > 0) {
                cursor.close();
                return true;
            }
            if (cursor != null) {
                cursor.close();
            }
            return false;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final long a(CampaignEx campaignEx, String string2) {
        d d2 = this;
        synchronized (d2) {
            ContentValues contentValues;
            block8 : {
                String string3;
                block9 : {
                    if (campaignEx == null) {
                        return 0L;
                    }
                    try {
                        String string4 = ag.a((Object)campaignEx.getJumpResult());
                        contentValues = new ContentValues();
                        contentValues.put("id", campaignEx.getId());
                        contentValues.put("unitid", string2);
                        contentValues.put("result", string4);
                        contentValues.put("cti", Integer.valueOf((int)(1000 * campaignEx.getClickInterval())));
                        contentValues.put("package_name", campaignEx.getPackageName());
                        c c2 = com.mbridge.msdk.c.d.a().b(b.d().h());
                        contentValues.put("ts", Long.valueOf((long)System.currentTimeMillis()));
                        if (c2 != null && c2.ab() > 0) {
                            contentValues.put("cpei", Integer.valueOf((int)(1000 * c2.ab())));
                        }
                        if (c2 != null && c2.ac() > 0) {
                            contentValues.put("cpoci", Integer.valueOf((int)(1000 * c2.ac())));
                        }
                        if (!this.c(campaignEx.getId(), string2)) break block8;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("id = ");
                        stringBuilder.append(campaignEx.getId());
                        stringBuilder.append(" AND ");
                        stringBuilder.append("unitid");
                        stringBuilder.append(" = ");
                        stringBuilder.append(string2);
                        string3 = stringBuilder.toString();
                        SQLiteDatabase sQLiteDatabase = this.getWritableDatabase();
                        if (sQLiteDatabase != null) break block9;
                    }
                    catch (Exception exception) {
                        return -1L;
                    }
                    return -1L;
                }
                int n2 = this.getWritableDatabase().update("campaignclick", contentValues, string3, null);
                return n2;
            }
            return this.getWritableDatabase().insert("campaignclick", null, contentValues);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a() {
        d d2 = this;
        synchronized (d2) {
            try {
                try {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(" ( ");
                    stringBuilder.append(System.currentTimeMillis());
                    stringBuilder.append(" - ");
                    stringBuilder.append("ts");
                    stringBuilder.append(") > ");
                    stringBuilder.append("cti");
                    String string2 = stringBuilder.toString();
                    this.getWritableDatabase().delete("campaignclick", string2, null);
                }
                catch (Exception exception) {
                    aa.d(a, exception.getMessage());
                }
                return;
            }
            catch (Throwable throwable2) {}
            throw throwable2;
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
    public final boolean a(String string2, String string3) {
        d d2 = this;
        // MONITORENTER : d2
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SELECT id FROM campaignclick WHERE id='");
        stringBuilder.append(string2);
        stringBuilder.append("' AND ");
        stringBuilder.append("unitid");
        stringBuilder.append("='");
        stringBuilder.append(string3);
        stringBuilder.append("' AND ");
        stringBuilder.append("cti");
        stringBuilder.append(" + ");
        stringBuilder.append("ts");
        stringBuilder.append(" > ");
        stringBuilder.append(System.currentTimeMillis());
        String string4 = stringBuilder.toString();
        Cursor cursor = this.getReadableDatabase().rawQuery(string4, null);
        if (cursor != null && cursor.getCount() > 0) {
            cursor.close();
            // MONITOREXIT : d2
            return true;
        }
        if (cursor != null) {
            cursor.close();
        }
        // MONITOREXIT : d2
        return false;
        catch (Exception exception) {
            aa.d(a, exception.getMessage());
            // MONITOREXIT : d2
            return false;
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
    public final CommonJumpLoader.JumpLoaderResult b(String var1_1, String var2_2) {
        block13 : {
            block12 : {
                block14 : {
                    block11 : {
                        var10_3 = this;
                        // MONITORENTER : var10_3
                        var4_4 = this.getReadableDatabase().query("campaignclick", null, "id=? AND unitid=?", new String[]{var1_1, var2_2}, null, null, null, null);
                        if (var4_4 == null) ** GOTO lbl16
                        if (var4_4.getCount() <= 0 || !var4_4.moveToFirst() || TextUtils.isEmpty((CharSequence)(var8_5 = var4_4.getString(var4_4.getColumnIndex("result"))))) ** GOTO lbl16
                        var9_6 = (CommonJumpLoader.JumpLoaderResult)ag.a(var8_5);
                        if (var4_4 == null) ** GOTO lbl12
                        var4_4.close();
lbl12: // 2 sources:
                        // MONITOREXIT : var10_3
                        return var9_6;
                        catch (Exception var3_7) {
                            break block11;
                        }
lbl16: // 2 sources:
                        if (var4_4 == null) break block12;
                        break block14;
                        catch (Throwable var5_10) {
                            var6_13 = null;
                            break block13;
                        }
                        catch (Exception var3_8) {
                            var4_4 = null;
                        }
                    }
                    var3_9.printStackTrace();
                    if (var4_4 == null) break block12;
                }
                var4_4.close();
                return null;
            }
            // MONITOREXIT : var10_3
            return null;
            catch (Throwable var5_11) {
                var6_13 = var4_4;
            }
        }
        if (var6_13 == null) throw var5_12;
        var6_13.close();
        throw var5_12;
    }
}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.database.Cursor
 *  android.database.sqlite.SQLiteDatabase
 *  com.mbridge.msdk.foundation.entity.d
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.List
 */
package com.mbridge.msdk.foundation.db;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.mbridge.msdk.foundation.db.a;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.entity.d;
import java.util.ArrayList;
import java.util.List;

public final class e
extends a<d> {
    private static e a;

    private e(g g2) {
        super(g2);
    }

    public static e a(g g2) {
        Class<e> class_ = e.class;
        synchronized (e.class) {
            if (a == null) {
                a = new e(g2);
            }
            e e2 = a;
            // ** MonitorExit[var3_1] (shouldn't be in output)
            return e2;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public final int a() {
        block12 : {
            block13 : {
                var7_1 = this;
                // MONITORENTER : var7_1
                var1_2 = null;
                var1_2 = this.getReadableDatabase().rawQuery("select count(*) from click_time", null);
                var3_3 = 0;
                if (var1_2 != null) {
                    var6_4 = var1_2.moveToFirst();
                    var3_3 = 0;
                    if (var6_4) {
                        var3_3 = var1_2.getInt(0);
                    }
                }
                if (var1_2 == null) return var3_3;
lbl-1000: // 2 sources:
                {
                    do {
                        var1_2.close();
                        return var3_3;
                        break;
                    } while (true);
                }
                {
                    catch (Throwable var5_5) {
                        break block12;
                    }
                    catch (Exception var2_6) {}
                    {
                        var2_6.printStackTrace();
                        var3_3 = 0;
                        if (var1_2 == null) break block13;
                        var3_3 = 0;
                        ** continue;
                    }
                }
            }
            // MONITOREXIT : var7_1
            return var3_3;
        }
        if (var1_2 == null) throw var5_5;
        var1_2.close();
        throw var5_5;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive exception aggregation
     */
    public final List<d> a(int var1_1) {
        var41_2 = this;
        synchronized (var41_2) {
            block19 : {
                block18 : {
                    block17 : {
                        block16 : {
                            var2_3 = new StringBuilder();
                            var2_3.append("select * from click_time LIMIT ");
                            var2_3.append(var1_1);
                            var6_4 = var2_3.toString();
                            var7_5 = this.getWritableDatabase();
                            if (var7_5 != null) break block16;
                            return null;
                        }
                        var9_6 = this.getWritableDatabase().rawQuery(var6_4, null);
                        if (var9_6 == null) ** GOTO lbl55
                        if (var9_6.getCount() <= 0) ** GOTO lbl55
                        var12_7 = new ArrayList();
                        ** for (var13_8 = 0;
                        ; var9_6.moveToNext() && var13_8 < var1_1; ++var13_8)
lbl-1000: // 1 sources:
                        {
                            var14_9 = var9_6.getInt(var9_6.getColumnIndex("id"));
                            var15_10 = var9_6.getString(var9_6.getColumnIndex("campaignId"));
                            var16_11 = var9_6.getInt(var9_6.getColumnIndex("click_type"));
                            var17_12 = var9_6.getString(var9_6.getColumnIndex("click_duration"));
                            var18_13 = var9_6.getString(var9_6.getColumnIndex("last_url"));
                            var19_14 = var9_6.getInt(var9_6.getColumnIndex("type"));
                            var20_15 = var9_6.getInt(var9_6.getColumnIndex("code"));
                            var21_16 = var9_6.getString(var9_6.getColumnIndex("header"));
                            var22_17 = var9_6.getString(var9_6.getColumnIndex("exception"));
                            var23_18 = var9_6.getString(var9_6.getColumnIndex("content"));
                            var24_19 = var9_6.getString(var9_6.getColumnIndex("unit_id"));
                            var25_20 = var9_6.getString(var9_6.getColumnIndex("rid"));
                            var26_21 = var9_6.getString(var9_6.getColumnIndex("rid_n"));
                            var27_22 = var9_6.getInt(var9_6.getColumnIndex("landing_type"));
                            var28_23 = var9_6.getInt(var9_6.getColumnIndex("link_type"));
                            var29_24 = var9_6.getInt(var9_6.getColumnIndex("network_type"));
                            var30_25 = var9_6.getString(var9_6.getColumnIndex("network_str"));
                            var31_26 = var9_6.getInt(var9_6.getColumnIndex("market_result"));
                            var32_27 = var9_6.getString(var9_6.getColumnIndex("click_time"));
                            var33_28 = new d(var25_20, var26_21, var15_10, var17_12, var18_13, var20_15, var22_17, var21_16, var23_18, var19_14, var16_11, var24_19, var27_22, var28_23, var32_27, var29_24, var31_26, var30_25);
                            var12_7.add((Object)var33_28);
                            var35_29 = this.getWritableDatabase();
                            var36_30 = new String[1];
                            var37_31 = new StringBuilder();
                            var37_31.append(var14_9);
                            var37_31.append("");
                            var36_30[0] = var37_31.toString();
                            var35_29.delete("click_time", "id = ?", var36_30);
                            continue;
                        }
lbl49: // 1 sources:
                        if (var9_6 == null) ** GOTO lbl52
                        var9_6.close();
lbl52: // 2 sources:
                        return var12_7;
                        catch (Exception var8_32) {
                            break block17;
                        }
lbl55: // 2 sources:
                        if (var9_6 != null) {
                            do {
                                var9_6.close();
                                ** GOTO lbl69
                                break;
                            } while (true);
                        }
                        break block18;
                        catch (Throwable var10_35) {
                            var11_38 = null;
                            break block19;
                        }
                        catch (Exception var8_33) {
                            var9_6 = null;
                        }
                    }
                    try {
                        var8_34.printStackTrace();
                        if (var9_6 != null) ** continue;
                    }
                    catch (Throwable var10_36) {
                        var11_38 = var9_6;
                    }
                }
                return null;
            }
            if (var11_38 == null) ** GOTO lbl77
            try {
                var11_38.close();
lbl77: // 2 sources:
                throw var10_37;
            }
            catch (Throwable var3_39) {
                throw var3_39;
            }
        }
    }
}


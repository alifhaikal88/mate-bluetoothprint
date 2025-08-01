/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Dialog
 *  android.content.ContentValues
 *  android.content.Context
 *  android.content.DialogInterface
 *  android.content.Intent
 *  android.content.SharedPreferences
 *  android.content.SharedPreferences$Editor
 *  android.database.Cursor
 *  android.database.sqlite.SQLiteConstraintException
 *  android.database.sqlite.SQLiteDatabase
 *  android.graphics.drawable.ColorDrawable
 *  android.graphics.drawable.Drawable
 *  android.os.Bundle
 *  android.text.Editable
 *  android.text.Html
 *  android.text.InputFilter
 *  android.text.InputFilter$LengthFilter
 *  android.util.Log
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.Window
 *  android.widget.Button
 *  android.widget.CheckBox
 *  android.widget.EditText
 *  android.widget.LinearLayout
 *  android.widget.RelativeLayout
 *  android.widget.TableRow
 *  android.widget.TextView
 *  android.widget.Toast
 *  androidx.appcompat.app.AppCompatActivity
 *  androidx.appcompat.widget.AppCompatImageView
 *  androidx.recyclerview.widget.ItemTouchHelper
 *  androidx.recyclerview.widget.ItemTouchHelper$Callback
 *  androidx.recyclerview.widget.LinearLayoutManager
 *  androidx.recyclerview.widget.RecyclerView
 *  androidx.recyclerview.widget.RecyclerView$Adapter
 *  androidx.recyclerview.widget.RecyclerView$LayoutManager
 *  androidx.recyclerview.widget.RecyclerView$ViewHolder
 *  java.lang.CharSequence
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  mate.bluetoothprint.TabularData$10
 *  mate.bluetoothprint.TabularData$11
 *  mate.bluetoothprint.TabularData$12
 *  mate.bluetoothprint.TabularData$13
 *  mate.bluetoothprint.TabularData$14
 *  mate.bluetoothprint.TabularData$15
 *  mate.bluetoothprint.TabularData$16
 *  mate.bluetoothprint.TabularData$17
 *  mate.bluetoothprint.TabularData$18
 *  mate.bluetoothprint.TabularData$4
 *  mate.bluetoothprint.adapters.EntriesAdapter$OnStartDragListener
 *  mate.bluetoothprint.background.DragItemTouchHelper
 *  mate.bluetoothprint.background.DragItemTouchHelper$MoveHelperAdapter
 *  mate.bluetoothprint.background.PlainPrint
 *  mate.bluetoothprint.background.PlainPrintFields
 *  mate.bluetoothprint.helpers.AdMediation
 *  mate.bluetoothprint.helpers.AdMediation$NSB
 *  mate.bluetoothprint.helpers.MyHelper
 *  mate.bluetoothprint.interfaces.AlertMagnatic
 *  mate.bluetoothprint.interfaces.RecycleViewEntries
 */
package mate.bluetoothprint;

import android.app.Dialog;
import android.content.ContentValues;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.Html;
import android.text.InputFilter;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import mate.bluetoothprint.TabularData;
import mate.bluetoothprint.adapters.EntriesAdapter;
import mate.bluetoothprint.background.DragItemTouchHelper;
import mate.bluetoothprint.background.PlainPrint;
import mate.bluetoothprint.background.PlainPrintFields;
import mate.bluetoothprint.helpers.AdMediation;
import mate.bluetoothprint.helpers.MyHelper;
import mate.bluetoothprint.interfaces.AlertMagnatic;
import mate.bluetoothprint.interfaces.RecycleViewEntries;

public class TabularData
extends AppCompatActivity
implements RecycleViewEntries {
    private static SharedPreferences pref;
    boolean activityRunning = false;
    boolean appPurchased = false;
    int cols = 1;
    boolean currentSelectionBold = false;
    int doubleColIndex = 0;
    boolean doubleColSet = false;
    boolean enableDragNDrop = true;
    boolean firstRowAdded = false;
    ArrayList<String> itemsList = new ArrayList();
    int largestSort = 0;
    boolean lastColumnRightAligned = false;
    private ItemTouchHelper mItemTouchHelper;
    int minchars = 8;
    Cursor myCursor;
    SQLiteDatabase myDatabase = null;
    PlainPrint pp;
    PlainPrintFields ppp;
    String prDesc = "";
    String purchaseKey = "bpactive";

    static /* synthetic */ void access$100(TabularData tabularData, int n2, int n3) {
        tabularData.moveItemEntry(n2, n3);
    }

    public static String clean(String string2) {
        if (string2.contains((CharSequence)"'")) {
            string2 = string2.replaceAll("'", "''");
        }
        return string2;
    }

    private void enableAdvertisements() {
        ((LinearLayout)this.findViewById(2131362446)).setVisibility(0);
        AdMediation.loadNativeSmallAd();
        AdMediation.showNativeSmallAd((RelativeLayout)((RelativeLayout)this.findViewById(2131362934)), (AdMediation.NSB)new 4(this));
    }

    public static String getTwoDigitsNo(int n2) {
        if (n2 < 10) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("0");
            stringBuilder.append(n2);
            return stringBuilder.toString();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(n2);
        stringBuilder.append("");
        return stringBuilder.toString();
    }

    private void moveItemEntry(int n2, int n3) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SELECT _id FROM tabentries WHERE sort=");
        stringBuilder.append(n2);
        String string2 = stringBuilder.toString();
        Cursor cursor = this.myDatabase.rawQuery(string2, null);
        if (cursor.getCount() > 0) {
            cursor.moveToFirst();
            int n4 = cursor.getInt(0);
            if (n3 <= this.largestSort) {
                if (n2 < n3) {
                    SQLiteDatabase sQLiteDatabase = this.myDatabase;
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("UPDATE tabentries SET sort=sort-1 WHERE sort>");
                    stringBuilder2.append(n2);
                    stringBuilder2.append(" AND sort<=");
                    stringBuilder2.append(n3);
                    sQLiteDatabase.execSQL(stringBuilder2.toString());
                    SQLiteDatabase sQLiteDatabase2 = this.myDatabase;
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("UPDATE tabentries SET sort=");
                    stringBuilder3.append(n3);
                    stringBuilder3.append(" WHERE _id=");
                    stringBuilder3.append(n4);
                    sQLiteDatabase2.execSQL(stringBuilder3.toString());
                    this.updateListing();
                } else if (n2 > n3) {
                    SQLiteDatabase sQLiteDatabase = this.myDatabase;
                    StringBuilder stringBuilder4 = new StringBuilder();
                    stringBuilder4.append("UPDATE tabentries SET sort=sort+1 WHERE sort<");
                    stringBuilder4.append(n2);
                    stringBuilder4.append(" AND sort>=");
                    stringBuilder4.append(n3);
                    sQLiteDatabase.execSQL(stringBuilder4.toString());
                    SQLiteDatabase sQLiteDatabase3 = this.myDatabase;
                    StringBuilder stringBuilder5 = new StringBuilder();
                    stringBuilder5.append("UPDATE tabentries SET sort=");
                    stringBuilder5.append(n3);
                    stringBuilder5.append(" WHERE _id=");
                    stringBuilder5.append(n4);
                    sQLiteDatabase3.execSQL(stringBuilder5.toString());
                    this.updateListing();
                }
            } else {
                Toast.makeText((Context)this.getApplicationContext(), (CharSequence)this.getString(2131820915), (int)0).show();
            }
        } else {
            Toast.makeText((Context)this.getApplicationContext(), (CharSequence)this.getString(2131820915), (int)0).show();
        }
        cursor.close();
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    private void updateHTMLContentEntry(long var1_1, int var3_2, int var4_3, boolean var5_4) {
        block60 : {
            block82 : {
                block81 : {
                    block80 : {
                        block78 : {
                            block72 : {
                                block83 : {
                                    block71 : {
                                        block70 : {
                                            block66 : {
                                                block64 : {
                                                    block63 : {
                                                        block76 : {
                                                            block79 : {
                                                                block77 : {
                                                                    block74 : {
                                                                        block75 : {
                                                                            block73 : {
                                                                                block67 : {
                                                                                    block68 : {
                                                                                        block69 : {
                                                                                            block65 : {
                                                                                                block61 : {
                                                                                                    block62 : {
                                                                                                        var6_5 = var4_3;
                                                                                                        var7_6 = new StringBuilder();
                                                                                                        var7_6.append("noOfRows ");
                                                                                                        var7_6.append(var3_2);
                                                                                                        var7_6.append(" maxColumnsPerRow ");
                                                                                                        var7_6.append(var6_5);
                                                                                                        var7_6.append(" cols ");
                                                                                                        var7_6.append(this.cols);
                                                                                                        var7_6.append(" doubleColSet ");
                                                                                                        var7_6.append(this.doubleColSet);
                                                                                                        var7_6.append(" doubleColIndex ");
                                                                                                        var7_6.append(this.doubleColIndex);
                                                                                                        Log.v((String)"updateHTMLContentEntry", (String)var7_6.toString());
                                                                                                        var19_7 = "";
                                                                                                        if (var3_2 != 1 || (var413_8 = this.cols) <= 1) break block61;
                                                                                                        100 / var413_8;
                                                                                                        var415_9 = new StringBuilder();
                                                                                                        var415_9.append(var19_7);
                                                                                                        var415_9.append("<table width=\"100%\" cellspacing=\"0\" cellpadding=\"0\"><tr>");
                                                                                                        var418_10 = var415_9.toString();
                                                                                                        var419_11 = this.doubleColSet;
                                                                                                        if (!var419_11) break block62;
                                                                                                        var429_13 = 100 / (1 + this.cols);
                                                                                                        var430_14 = var429_13 * 2;
                                                                                                        break block63;
                                                                                                    }
                                                                                                    for (var420_12 = 0; var420_12 < this.itemsList.size(); ++var420_12) {
                                                                                                        var421_17 = new StringBuilder();
                                                                                                        var421_17.append(var418_10);
                                                                                                        var421_17.append("<td>");
                                                                                                        var421_17.append((String)this.itemsList.get(var420_12));
                                                                                                        var421_17.append("</td>");
                                                                                                        var418_10 = var421_17.toString();
                                                                                                    }
                                                                                                    break block64;
                                                                                                }
                                                                                                if (var3_2 != 1 || this.cols != 1) break block65;
                                                                                                var408_19 = new StringBuilder();
                                                                                                var408_19.append(var19_7);
                                                                                                var408_19.append("<table width=\"100%\" cellspacing=\"0\" cellpadding=\"0\"><tr><td>");
                                                                                                var408_19.append((String)this.itemsList.get(0));
                                                                                                var408_19.append("</td></tr></table>");
                                                                                                var19_7 = var408_19.toString();
                                                                                                break block66;
                                                                                            }
                                                                                            if (var3_2 != 2) break block67;
                                                                                            if (!this.doubleColSet) break block68;
                                                                                            var300_21 = 100 / var6_5;
                                                                                            var301_22 = var300_21 * 2;
                                                                                            var302_23 = this.doubleColIndex;
                                                                                            var303_24 = var6_5 - 1;
                                                                                            if (var302_23 >= var303_24) break block69;
                                                                                            var304_25 = new StringBuilder();
                                                                                            var304_25.append(var19_7);
                                                                                            var304_25.append("<table width=\"100%\" cellspacing=\"0\" cellpadding=\"0\"><tr>");
                                                                                            var307_26 = var304_25.toString();
                                                                                            break block70;
                                                                                        }
                                                                                        var353_38 = new StringBuilder();
                                                                                        var353_38.append(var19_7);
                                                                                        var353_38.append("<table width=\"100%\" cellspacing=\"0\" cellpadding=\"0\"><tr>");
                                                                                        var356_39 = var353_38.toString();
                                                                                        for (var357_40 = 0; var357_40 < var6_5; ++var357_40) {
                                                                                            var358_41 = new StringBuilder();
                                                                                            var358_41.append(var356_39);
                                                                                            var358_41.append("<td width=\"");
                                                                                            var358_41.append(var300_21);
                                                                                            var358_41.append("%\">");
                                                                                            var358_41.append((String)this.itemsList.get(var357_40));
                                                                                            var358_41.append("</td>");
                                                                                            var356_39 = var358_41.toString();
                                                                                        }
                                                                                        var365_42 = new StringBuilder();
                                                                                        var365_42.append(var356_39);
                                                                                        var365_42.append("</tr></table><table width=\"100%\" cellspacing=\"0\" cellpadding=\"0\"><tr>");
                                                                                        var368_43 = var365_42.toString();
                                                                                        break block71;
                                                                                    }
                                                                                    var260_51 = new StringBuilder();
                                                                                    var260_51.append(var19_7);
                                                                                    var260_51.append("<table width=\"100%\" cellspacing=\"0\" cellpadding=\"0\"><tr>");
                                                                                    var263_52 = var260_51.toString();
                                                                                    var264_53 = 100 / var6_5;
                                                                                    for (var265_54 = 0; var265_54 < var6_5; ++var265_54) {
                                                                                        var266_55 = new StringBuilder();
                                                                                        var266_55.append(var263_52);
                                                                                        var266_55.append("<td>");
                                                                                        var266_55.append((String)this.itemsList.get(var265_54));
                                                                                        var266_55.append("</td>");
                                                                                        var263_52 = var266_55.toString();
                                                                                    }
                                                                                    var271_56 = new StringBuilder();
                                                                                    var271_56.append(var263_52);
                                                                                    var271_56.append("</tr></table><table width=\"100%\" cellspacing=\"0\" cellpadding=\"0\"><tr>");
                                                                                    var274_57 = var271_56.toString();
                                                                                    break block72;
                                                                                }
                                                                                if (var3_2 != 3) break block66;
                                                                                var20_63 = 100 / var6_5;
                                                                                var21_64 = var20_63 * 2;
                                                                                var22_65 = this.doubleColIndex;
                                                                                var23_66 = var6_5 - 1;
                                                                                if (var22_65 == var23_66) break block73;
                                                                                var259_67 = var6_5 * 2;
                                                                                var24_20 = "updateHTMLContentEntry";
                                                                                if (var22_65 != var259_67 - 1) break block74;
                                                                                break block75;
                                                                            }
                                                                            var24_20 = "updateHTMLContentEntry";
                                                                        }
                                                                        this.doubleColSet = false;
                                                                    }
                                                                    if (!this.doubleColSet) break block76;
                                                                    if (var22_65 >= var23_66) break block77;
                                                                    var86_68 = new StringBuilder();
                                                                    var86_68.append(var19_7);
                                                                    var86_68.append("<table width=\"100%\" cellspacing=\"0\" cellpadding=\"0\"><tr>");
                                                                    var89_69 = var86_68.toString();
                                                                    break block78;
                                                                }
                                                                var146_84 = var6_5 * 2;
                                                                var147_85 = var146_84 - 1;
                                                                if (var22_65 >= var147_85) break block79;
                                                                var148_86 = new StringBuilder();
                                                                var148_86.append(var19_7);
                                                                var148_86.append("<table width=\"100%\" cellspacing=\"0\" cellpadding=\"0\"><tr>");
                                                                var151_87 = var148_86.toString();
                                                                for (var152_88 = 0; var152_88 < var6_5; ++var152_88) {
                                                                    var153_89 = new StringBuilder();
                                                                    var153_89.append(var151_87);
                                                                    var153_89.append("<td width=\"");
                                                                    var153_89.append(var20_63);
                                                                    var153_89.append("%\">");
                                                                    var153_89.append((String)this.itemsList.get(var152_88));
                                                                    var153_89.append("</td>");
                                                                    var151_87 = var153_89.toString();
                                                                }
                                                                var160_90 = new StringBuilder();
                                                                var160_90.append(var151_87);
                                                                var160_90.append("</tr></table><table width=\"100%\" cellspacing=\"0\" cellpadding=\"0\"><tr>");
                                                                var163_91 = var160_90.toString();
                                                                break block80;
                                                            }
                                                            if (var22_65 >= this.cols) break block60;
                                                            var207_101 = new StringBuilder();
                                                            var207_101.append(var19_7);
                                                            var207_101.append("<table width=\"100%\" cellspacing=\"0\" cellpadding=\"0\"><tr>");
                                                            var210_102 = var207_101.toString();
                                                            for (var211_103 = 0; var211_103 < var6_5; ++var211_103) {
                                                                var212_104 = new StringBuilder();
                                                                var212_104.append(var210_102);
                                                                var212_104.append("<td width=\"");
                                                                var212_104.append(var20_63);
                                                                var212_104.append("%\">");
                                                                var212_104.append((String)this.itemsList.get(var211_103));
                                                                var212_104.append("</td>");
                                                                var210_102 = var212_104.toString();
                                                            }
                                                            var219_105 = new StringBuilder();
                                                            var219_105.append(var210_102);
                                                            var219_105.append("</tr></table><table width=\"100%\" cellspacing=\"0\" cellpadding=\"0\"><tr>");
                                                            var222_106 = var219_105.toString();
                                                            while (var6_5 < var146_84) {
                                                                var223_107 = new StringBuilder();
                                                                var223_107.append(var222_106);
                                                                var223_107.append("<td width=\"");
                                                                var223_107.append(var20_63);
                                                                var223_107.append("%\">");
                                                                var223_107.append((String)this.itemsList.get(var6_5));
                                                                var223_107.append("</td>");
                                                                var222_106 = var223_107.toString();
                                                                ++var6_5;
                                                            }
                                                            var230_108 = new StringBuilder();
                                                            var230_108.append(var222_106);
                                                            var230_108.append("</tr></table><table width=\"100%\" cellspacing=\"0\" cellpadding=\"0\"><tr>");
                                                            var233_109 = var230_108.toString();
                                                            break block81;
                                                        }
                                                        var25_115 = new StringBuilder();
                                                        var25_115.append(var19_7);
                                                        var25_115.append("<table width=\"100%\" cellspacing=\"0\" cellpadding=\"0\"><tr>");
                                                        var28_116 = var25_115.toString();
                                                        for (var29_117 = 0; var29_117 < var6_5; ++var29_117) {
                                                            var30_118 = new StringBuilder();
                                                            var30_118.append(var28_116);
                                                            var30_118.append("<td width=\"");
                                                            var30_118.append(var20_63);
                                                            var30_118.append("%\">");
                                                            var30_118.append((String)this.itemsList.get(var29_117));
                                                            var30_118.append("</td>");
                                                            var28_116 = var30_118.toString();
                                                        }
                                                        var37_119 = new StringBuilder();
                                                        var37_119.append(var28_116);
                                                        var37_119.append("</tr></table><table width=\"100%\" cellspacing=\"0\" cellpadding=\"0\"><tr>");
                                                        var40_120 = var37_119.toString();
                                                        for (var41_121 = var6_5; var41_121 < (var42_122 = var6_5 * 2); ++var41_121) {
                                                            var43_123 = new StringBuilder();
                                                            var43_123.append(var40_120);
                                                            var43_123.append("<td width=\"");
                                                            var43_123.append(var20_63);
                                                            var43_123.append("%\">");
                                                            var43_123.append((String)this.itemsList.get(var41_121));
                                                            var43_123.append("</td>");
                                                            var40_120 = var43_123.toString();
                                                        }
                                                        var50_124 = new StringBuilder();
                                                        var50_124.append(var40_120);
                                                        var50_124.append("</tr></table><table width=\"100%\" cellspacing=\"0\" cellpadding=\"0\"><tr>");
                                                        var53_125 = var50_124.toString();
                                                        break block82;
                                                    }
                                                    while (var420_12 < this.itemsList.size()) {
                                                        if (var420_12 == this.doubleColIndex) {
                                                            var431_15 = new StringBuilder();
                                                            var431_15.append(var418_10);
                                                            var431_15.append("<td width=\"");
                                                            var431_15.append(var430_14);
                                                            var431_15.append("%\">");
                                                            var431_15.append((String)this.itemsList.get(var420_12));
                                                            var431_15.append("</td>");
                                                            var418_10 = var431_15.toString();
                                                        } else {
                                                            var438_16 = new StringBuilder();
                                                            var438_16.append(var418_10);
                                                            var438_16.append("<td width=\"");
                                                            var438_16.append(var429_13);
                                                            var438_16.append("%\">");
                                                            var438_16.append((String)this.itemsList.get(var420_12));
                                                            var438_16.append("</td>");
                                                            var418_10 = var438_16.toString();
                                                        }
                                                        ++var420_12;
                                                    }
                                                }
                                                var426_18 = new StringBuilder();
                                                var426_18.append(var418_10);
                                                var426_18.append("</tr></table>");
                                                var19_7 = var426_18.toString();
                                            }
lbl241: // 3 sources:
                                            do {
                                                var24_20 = "updateHTMLContentEntry";
                                                break block60;
                                                break;
                                            } while (true);
                                        }
                                        for (var308_27 = 0; var308_27 < var303_24; ++var308_27) {
                                            if (var308_27 == this.doubleColIndex) {
                                                var339_28 = new StringBuilder();
                                                var339_28.append(var307_26);
                                                var339_28.append("<td width=\"");
                                                var339_28.append(var301_22);
                                                var339_28.append("%\">");
                                                var339_28.append((String)this.itemsList.get(var308_27));
                                                var339_28.append("</td>");
                                                var307_26 = var339_28.toString();
                                                continue;
                                            }
                                            var346_29 = new StringBuilder();
                                            var346_29.append(var307_26);
                                            var346_29.append("<td width=\"");
                                            var346_29.append(var300_21);
                                            var346_29.append("%\">");
                                            var346_29.append((String)this.itemsList.get(var308_27));
                                            var346_29.append("</td>");
                                            var307_26 = var346_29.toString();
                                        }
                                        var309_30 = new StringBuilder();
                                        var309_30.append(var307_26);
                                        var309_30.append("</tr></table><table width=\"100%\" cellspacing=\"0\" cellpadding=\"0\"><tr>");
                                        var312_31 = var309_30.toString();
                                        while (var303_24 < (var313_34 = this.cols)) {
                                            if (this.lastColumnRightAligned) {
                                                if (var303_24 == var313_34 - 1) {
                                                    var325_32 = new StringBuilder();
                                                    var325_32.append(var312_31);
                                                    var325_32.append("<td align=\"right\" width=\"");
                                                    var325_32.append(var300_21);
                                                    var325_32.append("%\">");
                                                    var325_32.append((String)this.itemsList.get(var303_24));
                                                    var325_32.append("</td>");
                                                    var312_31 = var325_32.toString();
                                                } else {
                                                    var332_33 = new StringBuilder();
                                                    var332_33.append(var312_31);
                                                    var332_33.append("<td width=\"");
                                                    var332_33.append(var300_21);
                                                    var332_33.append("%\">");
                                                    var332_33.append((String)this.itemsList.get(var303_24));
                                                    var332_33.append("</td>");
                                                    var312_31 = var332_33.toString();
                                                }
                                            } else {
                                                var318_35 = new StringBuilder();
                                                var318_35.append(var312_31);
                                                var318_35.append("<td width=\"");
                                                var318_35.append(var300_21);
                                                var318_35.append("%\">");
                                                var318_35.append((String)this.itemsList.get(var303_24));
                                                var318_35.append("</td>");
                                                var312_31 = var318_35.toString();
                                            }
                                            ++var303_24;
                                        }
                                        var314_36 = new StringBuilder();
                                        var314_36.append(var312_31);
                                        var314_36.append("</tr></table>");
                                        var317_37 = var314_36.toString();
                                        break block83;
                                    }
                                    while (var6_5 < (var369_47 = this.cols)) {
                                        if (this.lastColumnRightAligned) {
                                            if (var6_5 == var369_47 - 1) {
                                                var387_44 = new StringBuilder();
                                                var387_44.append(var368_43);
                                                var387_44.append("<td align=\"right\" width=\"");
                                                var387_44.append(var300_21);
                                                var387_44.append("%\">");
                                                var387_44.append((String)this.itemsList.get(var6_5));
                                                var387_44.append("</td>");
                                                var368_43 = var387_44.toString();
                                            } else if (var6_5 == this.doubleColIndex) {
                                                var394_45 = new StringBuilder();
                                                var394_45.append(var368_43);
                                                var394_45.append("<td width=\"");
                                                var394_45.append(var301_22);
                                                var394_45.append("%\">");
                                                var394_45.append((String)this.itemsList.get(var6_5));
                                                var394_45.append("</td>");
                                                var368_43 = var394_45.toString();
                                            } else {
                                                var401_46 = new StringBuilder();
                                                var401_46.append(var368_43);
                                                var401_46.append("<td width=\"");
                                                var401_46.append(var300_21);
                                                var401_46.append("%\">");
                                                var401_46.append((String)this.itemsList.get(var6_5));
                                                var401_46.append("</td>");
                                                var368_43 = var401_46.toString();
                                            }
                                        } else if (var6_5 == this.doubleColIndex) {
                                            var373_48 = new StringBuilder();
                                            var373_48.append(var368_43);
                                            var373_48.append("<td width=\"");
                                            var373_48.append(var301_22);
                                            var373_48.append("%\">");
                                            var373_48.append((String)this.itemsList.get(var6_5));
                                            var373_48.append("</td>");
                                            var368_43 = var373_48.toString();
                                        } else {
                                            var380_49 = new StringBuilder();
                                            var380_49.append(var368_43);
                                            var380_49.append("<td width=\"");
                                            var380_49.append(var300_21);
                                            var380_49.append("%\">");
                                            var380_49.append((String)this.itemsList.get(var6_5));
                                            var380_49.append("</td>");
                                            var368_43 = var380_49.toString();
                                        }
                                        ++var6_5;
                                    }
                                    var370_50 = new StringBuilder();
                                    var370_50.append(var368_43);
                                    var370_50.append("</tr></table>");
                                    var317_37 = var370_50.toString();
                                }
                                var19_7 = var317_37;
                                ** GOTO lbl241
                            }
                            while (var6_5 < (var275_59 = this.cols)) {
                                if (this.lastColumnRightAligned) {
                                    if (var6_5 == var275_59 - 1) {
                                        var286_61 = new StringBuilder();
                                        var286_61.append(var274_57);
                                        var286_61.append("<td align=\"right\" width=\"");
                                        var286_61.append(var264_53);
                                        var286_61.append("%\">");
                                        var286_61.append((String)this.itemsList.get(var6_5));
                                        var286_61.append("</td>");
                                        var274_57 = var286_61.toString();
                                    } else {
                                        var293_58 = new StringBuilder();
                                        var293_58.append(var274_57);
                                        var293_58.append("<td width=\"");
                                        var293_58.append(var264_53);
                                        var293_58.append("%\">");
                                        var293_58.append((String)this.itemsList.get(var6_5));
                                        var293_58.append("</td>");
                                        var274_57 = var293_58.toString();
                                    }
                                } else {
                                    var279_60 = new StringBuilder();
                                    var279_60.append(var274_57);
                                    var279_60.append("<td width=\"");
                                    var279_60.append(var264_53);
                                    var279_60.append("%\">");
                                    var279_60.append((String)this.itemsList.get(var6_5));
                                    var279_60.append("</td>");
                                    var274_57 = var279_60.toString();
                                }
                                ++var6_5;
                            }
                            var276_62 = new StringBuilder();
                            var276_62.append(var274_57);
                            var276_62.append("</tr></table>");
                            var19_7 = var276_62.toString();
                            ** while (true)
                        }
                        for (var90_70 = 0; var90_70 < var23_66; ++var90_70) {
                            if (var90_70 == this.doubleColIndex) {
                                var132_71 = new StringBuilder();
                                var132_71.append(var89_69);
                                var132_71.append("<td width=\"");
                                var132_71.append(var21_64);
                                var132_71.append("%\">");
                                var132_71.append((String)this.itemsList.get(var90_70));
                                var132_71.append("</td>");
                                var89_69 = var132_71.toString();
                                continue;
                            }
                            var139_72 = new StringBuilder();
                            var139_72.append(var89_69);
                            var139_72.append("<td width=\"");
                            var139_72.append(var20_63);
                            var139_72.append("%\">");
                            var139_72.append((String)this.itemsList.get(var90_70));
                            var139_72.append("</td>");
                            var89_69 = var139_72.toString();
                        }
                        var91_73 = new StringBuilder();
                        var91_73.append(var89_69);
                        var91_73.append("</tr></table><table width=\"100%\" cellspacing=\"0\" cellpadding=\"0\"><tr>");
                        var94_74 = var91_73.toString();
                        while (var23_66 < (var95_76 = var6_5 * 2 - 1)) {
                            var96_75 = new StringBuilder();
                            var96_75.append(var94_74);
                            var96_75.append("<td width=\"");
                            var96_75.append(var20_63);
                            var96_75.append("%\">");
                            var96_75.append((String)this.itemsList.get(var23_66));
                            var96_75.append("</td>");
                            var94_74 = var96_75.toString();
                            ++var23_66;
                        }
                        var103_77 = new StringBuilder();
                        var103_77.append(var94_74);
                        var103_77.append("</tr></table><table width=\"100%\" cellspacing=\"0\" cellpadding=\"0\"><tr>");
                        var106_78 = var103_77.toString();
                        while (var95_76 < (var107_79 = this.cols)) {
                            if (this.lastColumnRightAligned) {
                                if (var95_76 == var107_79 - 1) {
                                    var118_81 = new StringBuilder();
                                    var118_81.append(var106_78);
                                    var118_81.append("<td align=\"right\" width=\"");
                                    var118_81.append(var20_63);
                                    var118_81.append("%\">");
                                    var118_81.append((String)this.itemsList.get(var95_76));
                                    var118_81.append("</td>");
                                    var106_78 = var118_81.toString();
                                } else {
                                    var125_82 = new StringBuilder();
                                    var125_82.append(var106_78);
                                    var125_82.append("<td width=\"");
                                    var125_82.append(var20_63);
                                    var125_82.append("%\">");
                                    var125_82.append((String)this.itemsList.get(var95_76));
                                    var125_82.append("</td>");
                                    var106_78 = var125_82.toString();
                                }
                            } else {
                                var111_80 = new StringBuilder();
                                var111_80.append(var106_78);
                                var111_80.append("<td width=\"");
                                var111_80.append(var20_63);
                                var111_80.append("%\">");
                                var111_80.append((String)this.itemsList.get(var95_76));
                                var111_80.append("</td>");
                                var106_78 = var111_80.toString();
                            }
                            ++var95_76;
                        }
                        var108_83 = new StringBuilder();
                        var108_83.append(var106_78);
                        var108_83.append("</tr></table>");
                        var19_7 = var108_83.toString();
                        break block60;
                    }
                    while (var6_5 < var147_85) {
                        if (var6_5 == this.doubleColIndex) {
                            var193_92 = new StringBuilder();
                            var193_92.append(var163_91);
                            var193_92.append("<td width=\"");
                            var193_92.append(var21_64);
                            var193_92.append("%\">");
                            var193_92.append((String)this.itemsList.get(var6_5));
                            var193_92.append("</td>");
                            var163_91 = var193_92.toString();
                        } else {
                            var200_93 = new StringBuilder();
                            var200_93.append(var163_91);
                            var200_93.append("<td width=\"");
                            var200_93.append(var20_63);
                            var200_93.append("%\">");
                            var200_93.append((String)this.itemsList.get(var6_5));
                            var200_93.append("</td>");
                            var163_91 = var200_93.toString();
                        }
                        ++var6_5;
                    }
                    var164_94 = new StringBuilder();
                    var164_94.append(var163_91);
                    var164_94.append("</tr></table><table width=\"100%\" cellspacing=\"0\" cellpadding=\"0\"><tr>");
                    var167_95 = var164_94.toString();
                    while (var147_85 < (var168_96 = this.cols)) {
                        if (this.lastColumnRightAligned) {
                            if (var147_85 == var168_96 - 1) {
                                var179_98 = new StringBuilder();
                                var179_98.append(var167_95);
                                var179_98.append("<td align=\"right\" width=\"");
                                var179_98.append(var20_63);
                                var179_98.append("%\">");
                                var179_98.append((String)this.itemsList.get(var147_85));
                                var179_98.append("</td>");
                                var167_95 = var179_98.toString();
                            } else {
                                var186_99 = new StringBuilder();
                                var186_99.append(var167_95);
                                var186_99.append("<td width=\"");
                                var186_99.append(var20_63);
                                var186_99.append("%\">");
                                var186_99.append((String)this.itemsList.get(var147_85));
                                var186_99.append("</td>");
                                var167_95 = var186_99.toString();
                            }
                        } else {
                            var172_97 = new StringBuilder();
                            var172_97.append(var167_95);
                            var172_97.append("<td width=\"");
                            var172_97.append(var20_63);
                            var172_97.append("%\">");
                            var172_97.append((String)this.itemsList.get(var147_85));
                            var172_97.append("</td>");
                            var167_95 = var172_97.toString();
                        }
                        ++var147_85;
                    }
                    var169_100 = new StringBuilder();
                    var169_100.append(var167_95);
                    var169_100.append("</tr></table>");
                    var19_7 = var169_100.toString();
                    break block60;
                }
                while (var146_84 < (var234_110 = this.cols)) {
                    if (this.lastColumnRightAligned) {
                        if (var146_84 == var234_110 - 1) {
                            var245_112 = new StringBuilder();
                            var245_112.append(var233_109);
                            var245_112.append("<td align=\"right\" width=\"");
                            var245_112.append(var20_63);
                            var245_112.append("%\">");
                            var245_112.append((String)this.itemsList.get(var146_84));
                            var245_112.append("</td>");
                            var233_109 = var245_112.toString();
                        } else {
                            var252_113 = new StringBuilder();
                            var252_113.append(var233_109);
                            var252_113.append("<td width=\"");
                            var252_113.append(var20_63);
                            var252_113.append("%\">");
                            var252_113.append((String)this.itemsList.get(var146_84));
                            var252_113.append("</td>");
                            var233_109 = var252_113.toString();
                        }
                    } else {
                        var238_111 = new StringBuilder();
                        var238_111.append(var233_109);
                        var238_111.append("<td width=\"");
                        var238_111.append(var20_63);
                        var238_111.append("%\">");
                        var238_111.append((String)this.itemsList.get(var146_84));
                        var238_111.append("</td>");
                        var233_109 = var238_111.toString();
                    }
                    ++var146_84;
                }
                var235_114 = new StringBuilder();
                var235_114.append(var233_109);
                var235_114.append("</tr></table>");
                var19_7 = var235_114.toString();
                break block60;
            }
            while (var42_122 < (var54_129 = this.cols)) {
                if (this.lastColumnRightAligned) {
                    if (var42_122 == var54_129 - 1) {
                        var72_127 = new StringBuilder();
                        var72_127.append(var53_125);
                        var72_127.append("<td align=\"right\" width=\"");
                        var72_127.append(var20_63);
                        var72_127.append("%\">");
                        var72_127.append((String)this.itemsList.get(var42_122));
                        var72_127.append("</td>");
                        var53_125 = var72_127.toString();
                    } else {
                        var79_128 = new StringBuilder();
                        var79_128.append(var53_125);
                        var79_128.append("<td width=\"");
                        var79_128.append(var20_63);
                        var79_128.append("%\">");
                        var79_128.append((String)this.itemsList.get(var42_122));
                        var79_128.append("</td>");
                        var53_125 = var79_128.toString();
                    }
                } else {
                    var65_126 = new StringBuilder();
                    var65_126.append(var53_125);
                    var65_126.append("<td width=\"");
                    var65_126.append(var20_63);
                    var65_126.append("%\">");
                    var65_126.append((String)this.itemsList.get(var42_122));
                    var65_126.append("</td>");
                    var53_125 = var65_126.toString();
                }
                ++var42_122;
            }
            var55_130 = new StringBuilder();
            var55_130.append(var53_125);
            var55_130.append("</tr></table>");
            var19_7 = var55_130.toString();
        }
        if (var5_4) {
            var19_7 = var19_7.replaceAll("<td", "<td style=\"font-weight:bold\"");
        }
        Log.v((String)var24_20, (String)var19_7);
        var59_131 = this.myDatabase;
        var60_132 = new StringBuilder();
        var60_132.append("UPDATE tabentries SET htmlcontent='");
        var60_132.append(var19_7.replaceAll("'", "''"));
        var60_132.append("' WHERE _id=");
        var60_132.append(var1_1);
        var59_131.execSQL(var60_132.toString());
    }

    public void OnItemEntryClickCalled(int n2) {
        this.myCursor.moveToPosition(n2);
        Cursor cursor = this.myCursor;
        int n3 = cursor.getInt(cursor.getColumnIndexOrThrow("type"));
        Cursor cursor2 = this.myCursor;
        int n4 = cursor2.getInt(cursor2.getColumnIndexOrThrow("_id"));
        Cursor cursor3 = this.myCursor;
        int n5 = cursor3.getInt(cursor3.getColumnIndexOrThrow("sort"));
        Cursor cursor4 = this.myCursor;
        this.selectEntryAction(n4, n5, cursor4.getString(cursor4.getColumnIndexOrThrow("content")), n3);
    }

    public void OnItemEntryLongClickCalled(int n2) {
        this.myCursor.moveToPosition(n2);
        Cursor cursor = this.myCursor;
        this.deleteEntry(cursor.getInt(cursor.getColumnIndexOrThrow("_id")));
    }

    protected void addEntry(final int n2) {
        final Dialog dialog = new Dialog((Context)this);
        dialog.getWindow().requestFeature(1);
        dialog.getWindow().setBackgroundDrawable((Drawable)new ColorDrawable(0));
        dialog.setContentView(2131558531);
        dialog.show();
        TextView textView = (TextView)dialog.findViewById(2131363151);
        TextView textView2 = (TextView)dialog.findViewById(2131363149);
        final EditText editText = (EditText)dialog.findViewById(2131362225);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getString(2131820581));
        stringBuilder.append(" ");
        stringBuilder.append(this.getString(2131820863));
        textView.setText((CharSequence)stringBuilder.toString());
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(this.getString(2131820863));
        stringBuilder2.append(" ");
        stringBuilder2.append(n2);
        stringBuilder2.append("/");
        stringBuilder2.append(this.cols);
        textView2.setText((CharSequence)Html.fromHtml((String)stringBuilder2.toString()));
        InputFilter[] arrinputFilter = new InputFilter[]{new InputFilter.LengthFilter(100)};
        editText.setFilters(arrinputFilter);
        TableRow tableRow = (TableRow)dialog.findViewById(2131363042);
        TableRow tableRow2 = (TableRow)dialog.findViewById(2131363044);
        final CheckBox checkBox = (CheckBox)dialog.findViewById(2131362107);
        if (n2 == 1) {
            tableRow.setVisibility(0);
        }
        if (n2 == 1 && !this.firstRowAdded) {
            tableRow2.setVisibility(0);
        }
        TableRow tableRow3 = (TableRow)dialog.findViewById(2131363043);
        final CheckBox checkBox2 = (CheckBox)dialog.findViewById(2131362099);
        final CheckBox checkBox3 = (CheckBox)dialog.findViewById(2131362106);
        if (!this.firstRowAdded && !this.doubleColSet) {
            tableRow3.setVisibility(0);
        }
        ((Button)dialog.findViewById(2131361984)).setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                dialog.dismiss();
            }
        });
        Button button = (Button)dialog.findViewById(2131362018);
        View.OnClickListener onClickListener = new View.OnClickListener(){

            public void onClick(View view) {
                String string2;
                dialog.dismiss();
                if (n2 == 1 && checkBox.isChecked()) {
                    TabularData.this.currentSelectionBold = true;
                }
                if ((string2 = editText.getText().toString()) == null || string2.equals((Object)"")) {
                    string2 = " ";
                }
                if (checkBox3.isChecked()) {
                    TabularData.this.pp.setLastColRightAlign();
                    TabularData.this.lastColumnRightAligned = true;
                }
                if (checkBox2.isChecked()) {
                    TabularData.this.doubleColSet = true;
                    TabularData.this.doubleColIndex = n2 - 1;
                    TabularData.this.pp.prepareTabularForm(-1 + TabularData.this.cols, -1 + n2, false, 10000, 10000, 10000, true);
                }
                TabularData.this.itemsList.add((Object)string2);
                if (n2 == TabularData.this.cols) {
                    TabularData.this.entriesAdded();
                    return;
                }
                if (n2 < TabularData.this.cols) {
                    TabularData.this.addEntry(1 + n2);
                }
            }
        };
        button.setOnClickListener(onClickListener);
    }

    protected void addRow() {
        this.itemsList.clear();
        this.currentSelectionBold = false;
        this.ppp.startAddingContent4printFields();
        this.pp.startAddingContent4printFields();
        this.addEntry(1);
    }

    protected void clearEntries() {
        String string2 = this.getString(2131820745);
        MyHelper.getConfirmDialog((Context)this, (String)this.getString(2131820746), (String)string2, (String)this.getString(2131821435), (String)this.getString(2131821076), (boolean)true, (AlertMagnatic)new AlertMagnatic(){

            public void NegativeMethod(DialogInterface dialogInterface, int n2) {
            }

            public void PositiveMethod(DialogInterface dialogInterface, int n2) {
                TabularData.this.myDatabase.execSQL("DELETE FROM tabentries");
                TabularData.this.updateListing();
            }
        });
    }

    protected void deleteEntry(int n2) {
        SQLiteDatabase sQLiteDatabase = this.myDatabase;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SELECT sort FROM tabentries WHERE _id=");
        stringBuilder.append(n2);
        Cursor cursor = sQLiteDatabase.rawQuery(stringBuilder.toString(), null);
        boolean bl = cursor.moveToFirst();
        int n3 = 0;
        if (bl) {
            n3 = cursor.getInt(0);
        }
        cursor.close();
        String string2 = this.getString(2131821162);
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(this.getString(2131821163));
        stringBuilder2.append(" ");
        stringBuilder2.append(TabularData.getTwoDigitsNo(n3));
        stringBuilder2.append(" ?");
        MyHelper.getConfirmDialog((Context)this, (String)string2, (String)stringBuilder2.toString(), (String)this.getString(2131821435), (String)this.getString(2131821076), (boolean)true, (AlertMagnatic)new 17(this, n2));
    }

    protected void doneAdding() {
        String string2 = this.getString(2131820785);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getString(2131821245));
        stringBuilder.append("?");
        MyHelper.getConfirmDialog((Context)this, (String)stringBuilder.toString(), (String)string2, (String)this.getString(2131821435), (String)this.getString(2131821076), (boolean)true, (AlertMagnatic)new AlertMagnatic(){

            public void NegativeMethod(DialogInterface dialogInterface, int n2) {
            }

            public void PositiveMethod(DialogInterface dialogInterface, int n2) {
                Intent intent = new Intent();
                TabularData.this.setResult(-1, intent);
                TabularData.this.finish();
            }
        });
    }

    protected void editContent(int n2, String string2) {
        Dialog dialog = new Dialog((Context)this);
        dialog.getWindow().requestFeature(1);
        dialog.getWindow().setBackgroundDrawable((Drawable)new ColorDrawable(0));
        dialog.setContentView(2131558674);
        dialog.show();
        TextView textView = (TextView)dialog.findViewById(2131363151);
        TextView textView2 = (TextView)dialog.findViewById(2131363149);
        EditText editText = (EditText)dialog.findViewById(2131362225);
        textView.setText((CharSequence)this.getString(2131820842));
        editText.setText((CharSequence)string2);
        editText.setGravity(3);
        textView2.setVisibility(8);
        ((Button)dialog.findViewById(2131361984)).setOnClickListener((View.OnClickListener)new 15(this, dialog));
        ((Button)dialog.findViewById(2131362018)).setOnClickListener((View.OnClickListener)new 16(this, editText, dialog, n2));
    }

    protected void entriesAdded() {
        this.firstRowAdded = true;
        this.pp.addItemTiles(this.itemsList);
        this.ppp.prepareTabularForm(this.cols, this.doubleColSet, this.doubleColIndex, this.lastColumnRightAligned);
        this.ppp.addItemTiles(this.itemsList);
        int n2 = this.ppp.getMaxColsPerRow();
        int n3 = this.ppp.getMultiRowCount();
        String string2 = this.ppp.getContent4PrintFields();
        int n4 = this.currentSelectionBold;
        Log.v((String)"TABENTRY", (String)string2);
        ContentValues contentValues = new ContentValues();
        contentValues.put("boldstatus", Integer.valueOf((int)n4));
        contentValues.put("type", Integer.valueOf((int)0));
        contentValues.put("sort", Integer.valueOf((int)0));
        contentValues.put("content", string2);
        try {
            long l2 = this.myDatabase.insertOrThrow("tabentries", null, contentValues);
            this.updateListing();
            this.updateHTMLContentEntry(l2, n3, n2, this.currentSelectionBold);
        }
        catch (SQLiteConstraintException sQLiteConstraintException) {}
    }

    public String getTwoDigitsStr(int n2) {
        if (n2 < 10) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("0");
            stringBuilder.append(n2);
            return stringBuilder.toString();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(n2);
        stringBuilder.append("");
        return stringBuilder.toString();
    }

    public void illegalStateExceptionThrown() {
        SharedPreferences.Editor editor = pref.edit();
        editor.putBoolean("dragndrop", false).apply();
        editor.putBoolean("dragndroperror", false).apply();
        this.enableDragNDrop = false;
        this.updateListing();
    }

    public void invalidTabularContentFound(int n2) {
    }

    public void itemDropped() {
    }

    public void itemMoved(int n2, int n3) {
        this.moveItemEntry(n2 + 1, n3 + 1);
    }

    protected void moveEntry(int n2) {
        Dialog dialog = new Dialog((Context)this);
        dialog.getWindow().requestFeature(1);
        dialog.getWindow().setBackgroundDrawable((Drawable)new ColorDrawable(0));
        dialog.setContentView(2131558674);
        dialog.show();
        TextView textView = (TextView)dialog.findViewById(2131363151);
        TextView textView2 = (TextView)dialog.findViewById(2131363149);
        EditText editText = (EditText)dialog.findViewById(2131362225);
        textView.setText((CharSequence)this.getString(2131821027));
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getString(2131820861));
        stringBuilder.append(" ");
        stringBuilder.append(this.getTwoDigitsStr(n2));
        textView2.setText((CharSequence)Html.fromHtml((String)stringBuilder.toString()));
        editText.setInputType(2);
        InputFilter[] arrinputFilter = new InputFilter[]{new InputFilter.LengthFilter(5)};
        editText.setFilters(arrinputFilter);
        ((Button)dialog.findViewById(2131361984)).setOnClickListener((View.OnClickListener)new 13(this, dialog));
        ((Button)dialog.findViewById(2131362018)).setOnClickListener((View.OnClickListener)new 14(this, editText, dialog, n2));
    }

    public void onBackPressed() {
        Cursor cursor = this.myCursor;
        if (cursor == null) {
            this.finish();
            return;
        }
        if (cursor.getCount() == 0) {
            this.finish();
            return;
        }
        MyHelper.getConfirmDialog((Context)this, (String)this.getString(2131821427), (String)"Do you really want to discard current tabular content?", (String)this.getString(2131821435), (String)this.getString(2131821076), (boolean)true, (AlertMagnatic)new 18(this));
    }

    /*
     * Exception decompiling
     */
    protected void onCreate(Bundle var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl132 : ALOAD_0 : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    public void onPause() {
        super.onPause();
        this.activityRunning = false;
    }

    public void onResume() {
        super.onResume();
        this.activityRunning = true;
    }

    public void recognitionLanguageChanged(String string2, String string3) {
    }

    public void refreshEntries() {
        Cursor cursor = this.myDatabase.rawQuery("SELECT * FROM tabentries WHERE sort>0 ORDER BY sort ASC", null);
        int n2 = cursor.getCount();
        int n3 = 1;
        if (n2 > 0) {
            cursor.moveToFirst();
            int n4 = 1;
            do {
                int n5 = cursor.getInt(cursor.getColumnIndexOrThrow("_id"));
                SQLiteDatabase sQLiteDatabase = this.myDatabase;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("UPDATE tabentries SET sort=");
                stringBuilder.append(n4);
                stringBuilder.append(" WHERE _id=");
                stringBuilder.append(n5);
                sQLiteDatabase.execSQL(stringBuilder.toString());
                n4 += n3;
            } while (cursor.moveToNext());
            n3 = n4;
        }
        SQLiteDatabase sQLiteDatabase = this.myDatabase;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UPDATE tabentries SET sort=");
        stringBuilder.append(n3);
        stringBuilder.append(" WHERE _id IN (SELECT _id FROM tabentries WHERE sort=0 LIMIT 1)");
        sQLiteDatabase.execSQL(stringBuilder.toString());
        cursor.close();
    }

    protected void selectEntryAction(int n2, int n3, String string2, int n4) {
        Dialog dialog = new Dialog((Context)this);
        dialog.getWindow().requestFeature(1);
        dialog.getWindow().setBackgroundDrawable((Drawable)new ColorDrawable(0));
        dialog.setContentView(2131558517);
        AppCompatImageView appCompatImageView = (AppCompatImageView)dialog.findViewById(2131362355);
        AppCompatImageView appCompatImageView2 = (AppCompatImageView)dialog.findViewById(2131362376);
        AppCompatImageView appCompatImageView3 = (AppCompatImageView)dialog.findViewById(2131362357);
        ArrayList arrayList = new ArrayList();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getString(2131820864));
        stringBuilder.append(" : <font color=''>");
        stringBuilder.append(n3);
        stringBuilder.append("</font><br />");
        stringBuilder.append(this.getString(2131821200));
        String string3 = stringBuilder.toString();
        if (n4 != 3 && n4 != 7 && n4 != 8 && n4 != 9) {
            arrayList.add((Object)this.getString(2131820837));
        } else {
            appCompatImageView3.setVisibility(8);
        }
        TextView textView = (TextView)dialog.findViewById(2131363174);
        TextView textView2 = (TextView)dialog.findViewById(2131363149);
        textView.setText((CharSequence)this.getString(2131821201));
        textView2.setVisibility(0);
        textView2.setText((CharSequence)Html.fromHtml((String)string3));
        dialog.show();
        appCompatImageView3.setOnClickListener((View.OnClickListener)new 10(this, dialog, n2, string2));
        appCompatImageView2.setOnClickListener((View.OnClickListener)new 11(this, dialog, n3));
        appCompatImageView.setOnClickListener((View.OnClickListener)new 12(this, dialog, n2));
    }

    protected void updateListing() {
        Cursor cursor;
        ItemTouchHelper itemTouchHelper;
        RecyclerView recyclerView = (RecyclerView)this.findViewById(2131362437);
        this.refreshEntries();
        TextView textView = (TextView)this.findViewById(2131363173);
        textView.setText((CharSequence)this.getString(2131820596));
        this.myCursor = cursor = this.myDatabase.rawQuery("SELECT * FROM tabentries ORDER BY sort ASC", null);
        this.largestSort = cursor.getCount();
        if (cursor.getCount() == 0) {
            textView.setVisibility(0);
            recyclerView.setVisibility(8);
        } else {
            textView.setVisibility(8);
            recyclerView.setVisibility(0);
        }
        EntriesAdapter entriesAdapter = new EntriesAdapter(this.getApplicationContext(), cursor, true, this, 1, this.enableDragNDrop, 0);
        recyclerView.setAdapter((RecyclerView.Adapter)entriesAdapter);
        recyclerView.setLayoutManager((RecyclerView.LayoutManager)new LinearLayoutManager((Context)this));
        entriesAdapter.setDragListener(new EntriesAdapter.OnStartDragListener(){

            public void onStartDrag(RecyclerView.ViewHolder viewHolder) {
                TabularData.this.mItemTouchHelper.startDrag(viewHolder);
            }
        });
        this.mItemTouchHelper = itemTouchHelper = new ItemTouchHelper((ItemTouchHelper.Callback)new DragItemTouchHelper((DragItemTouchHelper.MoveHelperAdapter)entriesAdapter, (RecycleViewEntries)this));
        itemTouchHelper.attachToRecyclerView(recyclerView);
    }

}


/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Dialog
 *  android.content.Context
 *  android.content.Intent
 *  android.content.SharedPreferences
 *  android.content.SharedPreferences$Editor
 *  android.database.Cursor
 *  android.database.sqlite.SQLiteDatabase
 *  android.graphics.drawable.ColorDrawable
 *  android.graphics.drawable.Drawable
 *  android.os.Bundle
 *  android.text.Editable
 *  android.text.Html
 *  android.view.KeyEvent
 *  android.view.LayoutInflater
 *  android.view.Menu
 *  android.view.MenuInflater
 *  android.view.MenuItem
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.ViewGroup
 *  android.view.Window
 *  android.widget.AdapterView
 *  android.widget.AdapterView$OnItemClickListener
 *  android.widget.Button
 *  android.widget.CheckBox
 *  android.widget.CompoundButton
 *  android.widget.CompoundButton$OnCheckedChangeListener
 *  android.widget.EditText
 *  android.widget.LinearLayout
 *  android.widget.ListAdapter
 *  android.widget.ListView
 *  android.widget.RadioButton
 *  android.widget.RadioGroup
 *  android.widget.RadioGroup$OnCheckedChangeListener
 *  android.widget.RelativeLayout
 *  android.widget.TableRow
 *  android.widget.TextView
 *  androidx.appcompat.app.AppCompatActivity
 *  androidx.appcompat.widget.AppCompatImageButton
 *  androidx.appcompat.widget.AppCompatImageView
 *  androidx.appcompat.widget.PopupMenu
 *  androidx.appcompat.widget.PopupMenu$OnMenuItemClickListener
 *  androidx.cardview.widget.CardView
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.Iterator
 *  mate.bluetoothprint.ShortCodes$10
 *  mate.bluetoothprint.ShortCodes$11
 *  mate.bluetoothprint.ShortCodes$12
 *  mate.bluetoothprint.ShortCodes$13
 *  mate.bluetoothprint.ShortCodes$14
 *  mate.bluetoothprint.ShortCodes$15
 *  mate.bluetoothprint.ShortCodes$16
 *  mate.bluetoothprint.ShortCodes$17
 *  mate.bluetoothprint.ShortCodes$18
 *  mate.bluetoothprint.ShortCodes$19
 *  mate.bluetoothprint.ShortCodes$20
 *  mate.bluetoothprint.ShortCodes$21
 *  mate.bluetoothprint.ShortCodes$22
 *  mate.bluetoothprint.ShortCodes$23
 *  mate.bluetoothprint.ShortCodes$24
 *  mate.bluetoothprint.ShortCodes$25
 *  mate.bluetoothprint.ShortCodes$26
 *  mate.bluetoothprint.ShortCodes$27
 *  mate.bluetoothprint.ShortCodes$28
 *  mate.bluetoothprint.ShortCodes$29
 *  mate.bluetoothprint.ShortCodes$30
 *  mate.bluetoothprint.ShortCodes$31
 *  mate.bluetoothprint.ShortCodes$32
 *  mate.bluetoothprint.ShortCodes$33
 *  mate.bluetoothprint.ShortCodes$34
 *  mate.bluetoothprint.ShortCodes$35
 *  mate.bluetoothprint.ShortCodes$36
 *  mate.bluetoothprint.ShortCodes$37
 *  mate.bluetoothprint.ShortCodes$38
 *  mate.bluetoothprint.ShortCodes$39
 *  mate.bluetoothprint.ShortCodes$40
 *  mate.bluetoothprint.ShortCodes$41
 *  mate.bluetoothprint.ShortCodes$42
 *  mate.bluetoothprint.ShortCodes$43
 *  mate.bluetoothprint.ShortCodes$44
 *  mate.bluetoothprint.adapters.MenuItemsAdapter
 *  mate.bluetoothprint.interfaces.TextBoxInputs
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package mate.bluetoothprint;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.Html;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.TableRow;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.PopupMenu;
import androidx.cardview.widget.CardView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import mate.bluetoothprint.ShortCodes;
import mate.bluetoothprint.adapters.MenuItemsAdapter;
import mate.bluetoothprint.helpers.MyHelper;
import mate.bluetoothprint.interfaces.TextBoxInputs;
import mate.bluetoothprint.model.ShortCodeFields;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class ShortCodes
extends AppCompatActivity {
    private static SharedPreferences pref;
    Button btnAddAmountRuntTime;
    Button btnAddCAmountRuntTime;
    Button btnAddTextRuntTime;
    CheckBox cbAmtAutoSuggestPreviousValue;
    CheckBox cbAmtSetPreviousValue;
    CheckBox cbEnable;
    CheckBox cbTextAutoSuggestPreviousValue;
    CheckBox cbTextSetPreviousValue;
    CardView cdvAmountRuntTime;
    CardView cdvCAmountRuntTime;
    CardView cdvPredefined;
    CardView cdvTextRuntTime;
    String dayAlias = "";
    boolean enableShortCodes = false;
    AppCompatImageButton imgMore;
    ArrayList<ShortCodeFields> listAmountRunTime = new ArrayList();
    ArrayList<ShortCodeFields> listCalcAmountRunTime = new ArrayList();
    ArrayList<ShortCodeFields> listTextRunTime = new ArrayList();
    LinearLayout lloutAmountRunTime;
    LinearLayout lloutCAmountRunTime;
    LinearLayout lloutPredefined;
    LinearLayout lloutTextRunTime;
    int maxRuntTimeShortCodesAllowed = 40;
    SQLiteDatabase myDatabase = null;
    String mynoshortcode = "myno";
    ArrayList<ShortCodeFields> predefinedShortCodes = new ArrayList();
    TextView txtStatus;

    static /* synthetic */ void access$000(ShortCodes shortCodes) {
        shortCodes.onFinishCall();
    }

    static /* synthetic */ String access$1000(ShortCodes shortCodes, ArrayList arrayList) {
        return shortCodes.getFormulaString((ArrayList<String>)arrayList);
    }

    static /* synthetic */ boolean access$400(ShortCodes shortCodes, String string) {
        return shortCodes.isCodeUnique(string);
    }

    static /* synthetic */ void access$500(ShortCodes shortCodes) {
        shortCodes.loadlistTextRunTime();
    }

    static /* synthetic */ void access$600(ShortCodes shortCodes, boolean bl, long l, String string) {
        shortCodes.enterAmountShortCode(bl, l, string);
    }

    static /* synthetic */ void access$700(ShortCodes shortCodes) {
        shortCodes.loadAmountShortCodes();
    }

    static /* synthetic */ void access$800(ShortCodes shortCodes) {
        shortCodes.loadCalculatedAmountShortCodes();
    }

    static /* synthetic */ void access$900(ShortCodes shortCodes, boolean bl, long l, String string) {
        shortCodes.enterCalculatedAmountShortCode(bl, l, string);
    }

    private void checkRunTimeCodesLimit() {
        if (0 + this.listTextRunTime.size() + this.listAmountRunTime.size() + this.listCalcAmountRunTime.size() > this.maxRuntTimeShortCodesAllowed) {
            this.btnAddTextRuntTime.setVisibility(8);
            this.btnAddAmountRuntTime.setVisibility(8);
            this.btnAddCAmountRuntTime.setVisibility(8);
        }
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private void dayAlias() {
        AppCompatImageView appCompatImageView;
        EditText editText2;
        EditText editText3;
        EditText editText5;
        EditText editText4;
        EditText editText6;
        EditText editText7;
        Dialog dialog;
        EditText editText;
        block5 : {
            void var15_24;
            block6 : {
                dialog = new Dialog((Context)this);
                dialog.getWindow().requestFeature(1);
                dialog.getWindow().setBackgroundDrawable((Drawable)new ColorDrawable(0));
                dialog.setContentView(2131558509);
                dialog.setCancelable(true);
                dialog.show();
                ((TextView)dialog.findViewById(2131363151)).setText((CharSequence)this.getString(2131820802));
                AppCompatImageView appCompatImageView2 = (AppCompatImageView)dialog.findViewById(2131362150);
                appCompatImageView = (AppCompatImageView)dialog.findViewById(2131362385);
                appCompatImageView2.setOnClickListener((View.OnClickListener)new 44(this, dialog));
                editText6 = (EditText)dialog.findViewById(2131362247);
                editText3 = (EditText)dialog.findViewById(2131362239);
                editText2 = (EditText)dialog.findViewById(2131362257);
                editText7 = (EditText)dialog.findViewById(2131362261);
                editText4 = (EditText)dialog.findViewById(2131362254);
                editText5 = (EditText)dialog.findViewById(2131362235);
                editText = (EditText)dialog.findViewById(2131362243);
                if (this.dayAlias.trim().length() == 0) break block5;
                EditText editText8 = editText;
                JSONObject jSONObject = new JSONObject(this.dayAlias);
                boolean bl = jSONObject.has("0");
                String string = "";
                String string2 = bl ? jSONObject.getString("0") : string;
                editText6.setText((CharSequence)string2);
                String string3 = jSONObject.has("1") ? jSONObject.getString("1") : string;
                editText3.setText((CharSequence)string3);
                String string4 = jSONObject.has("2") ? jSONObject.getString("2") : string;
                editText2.setText((CharSequence)string4);
                String string5 = jSONObject.has("3") ? jSONObject.getString("3") : string;
                editText7.setText((CharSequence)string5);
                String string6 = jSONObject.has("4") ? jSONObject.getString("4") : string;
                editText4.setText((CharSequence)string6);
                String string7 = jSONObject.has("5") ? jSONObject.getString("5") : string;
                editText5.setText((CharSequence)string7);
                if (jSONObject.has("6")) {
                    string = jSONObject.getString("6");
                }
                editText = editText8;
                String string8 = string;
                editText.setText((CharSequence)string8);
                break block5;
                catch (JSONException jSONException) {
                    editText = editText8;
                }
                break block6;
                catch (JSONException jSONException) {
                    // empty catch block
                }
            }
            var15_24.printStackTrace();
        }
        View.OnClickListener onClickListener = new View.OnClickListener(){

            public void onClick(View view) {
                dialog.dismiss();
                SharedPreferences.Editor editor = pref.edit();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("0", (Object)MyHelper.getValue(editText6.getText().toString()));
                    jSONObject.put("1", (Object)MyHelper.getValue(editText3.getText().toString()));
                    jSONObject.put("2", (Object)MyHelper.getValue(editText2.getText().toString()));
                    jSONObject.put("3", (Object)MyHelper.getValue(editText7.getText().toString()));
                    jSONObject.put("4", (Object)MyHelper.getValue(editText4.getText().toString()));
                    jSONObject.put("5", (Object)MyHelper.getValue(editText5.getText().toString()));
                    jSONObject.put("6", (Object)MyHelper.getValue(editText.getText().toString()));
                    ShortCodes.this.dayAlias = jSONObject.toString();
                    ShortCodes.this.loadPredefinedShortCodes();
                    editor.putString("dayalias", ShortCodes.this.dayAlias).apply();
                    return;
                }
                catch (JSONException jSONException) {
                    jSONException.printStackTrace();
                    return;
                }
            }
        };
        appCompatImageView.setOnClickListener(onClickListener);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    private void enterAmountShortCode(boolean var1_1, long var2_2, String var4_3) {
        block12 : {
            block10 : {
                block11 : {
                    block9 : {
                        var5_4 = new Dialog((Context)this);
                        var5_4.getWindow().requestFeature(1);
                        var5_4.getWindow().setBackgroundDrawable((Drawable)new ColorDrawable(0));
                        var5_4.setContentView(2131558508);
                        var5_4.setCancelable(true);
                        var5_4.show();
                        var7_5 = (AppCompatImageView)var5_4.findViewById(2131362150);
                        var8_6 = (AppCompatImageView)var5_4.findViewById(2131362385);
                        var9_7 = (EditText)var5_4.findViewById(2131362222);
                        var10_8 = (EditText)var5_4.findViewById(2131362263);
                        var11_9 = (TextView)var5_4.findViewById(2131363151);
                        var12_10 = (TextView)var5_4.findViewById(2131363169);
                        var13_11 = (RadioGroup)var5_4.findViewById(2131362914);
                        var14_12 = (RadioButton)var5_4.findViewById(2131362876);
                        var15_13 = (RadioButton)var5_4.findViewById(2131362885);
                        var16_14 = (TextView)var5_4.findViewById(2131363215);
                        var17_15 = (TextView)var5_4.findViewById(2131363194);
                        var18_16 = (LinearLayout)var5_4.findViewById(2131362470);
                        var19_17 = (RadioButton)var5_4.findViewById(2131362897);
                        var20_18 = (RadioButton)var5_4.findViewById(2131362898);
                        var21_19 = (RadioButton)var5_4.findViewById(2131362899);
                        var22_20 = (RadioButton)var5_4.findViewById(2131362900);
                        var10_8.setHint((CharSequence)"Max 10");
                        var10_8.setText((CharSequence)"10");
                        var23_21 = new StringBuilder();
                        var23_21.append(this.getString(2131821414));
                        var23_21.append(":-");
                        var16_14.setText((CharSequence)var23_21.toString());
                        var26_22 = new StringBuilder();
                        var26_22.append(this.getString(2131821414));
                        var26_22.append(" 1");
                        var19_17.setText((CharSequence)var26_22.toString());
                        var29_23 = new StringBuilder();
                        var29_23.append(this.getString(2131821414));
                        var29_23.append(" 2");
                        var20_18.setText((CharSequence)var29_23.toString());
                        var32_24 = new StringBuilder();
                        var32_24.append(this.getString(2131821414));
                        var32_24.append(" 3");
                        var21_19.setText((CharSequence)var32_24.toString());
                        var35_25 = new StringBuilder();
                        var35_25.append(this.getString(2131821414));
                        var35_25.append(" 4");
                        var22_20.setText((CharSequence)var35_25.toString());
                        var12_10.setText((CharSequence)this.getString(2131820738));
                        var13_11.setVisibility(0);
                        var38_26 = new StringBuilder();
                        var38_26.append(this.getString(2131821170));
                        var38_26.append(":- \n");
                        var38_26.append(this.getString(2131821414));
                        var38_26.append(" 1: e.g. 12.3488~12.3488 & 12.6768~12.6768 \n");
                        var38_26.append(this.getString(2131821414));
                        var38_26.append(" 2: e.g. 12.3488~12.35 & 12.6768~12.68 \n");
                        var38_26.append(this.getString(2131821414));
                        var38_26.append(" 3: e.g. 12.3488~12.00 & 12.6768~13.00 \n");
                        var38_26.append(this.getString(2131821414));
                        var38_26.append(" 4: e.g. 12.3488~12.40 & 12.6768~12.70");
                        var17_15.setText((CharSequence)var38_26.toString());
                        var14_12.setChecked(true);
                        var49_27 = false;
                        var18_16.setVisibility(0);
                        var13_11.setOnCheckedChangeListener((RadioGroup.OnCheckedChangeListener)new 13(this, var14_12, var18_16));
                        var11_9.setText((CharSequence)this.getString(2131820583));
                        var7_5.setOnClickListener((View.OnClickListener)new 14(this, var5_4));
                        if (!var1_1) break block10;
                        for (var54_28 = 0; var54_28 < this.listAmountRunTime.size(); ++var54_28) {
                            if (var2_2 != ((ShortCodeFields)this.listAmountRunTime.get((int)var54_28)).id) continue;
                            var63_29 = ((ShortCodeFields)this.listAmountRunTime.get((int)var54_28)).length;
                            var64_30 = ((ShortCodeFields)this.listAmountRunTime.get((int)var54_28)).numberType;
                            var65_31 = ((ShortCodeFields)this.listAmountRunTime.get((int)var54_28)).format;
                            var57_32 = var64_30;
                            var56_33 = var65_31;
                            var55_34 = var63_29;
                            var49_27 = true;
                            break block9;
                        }
                        var55_34 = 0;
                        var56_33 = 0;
                        var57_32 = BADBOOL 2;
                    }
                    if (!var49_27) break block10;
                    var11_9.setText(2131820838);
                    var58_35 = new StringBuilder();
                    var58_35.append(var55_34);
                    var58_35.append("");
                    var61_36 = var58_35.toString();
                    var52_37 = var10_8;
                    var52_37.setText((CharSequence)var61_36);
                    var51_38 = var9_7;
                    var51_38.setText((CharSequence)var4_3);
                    if (var57_32 != 2) break block11;
                    var62_39 = true;
                    var14_12.setChecked(var62_39);
                    ** GOTO lbl-1000
                }
                var62_39 = true;
                if (var57_32 == var62_39) {
                    var50_40 = var15_13;
                    var50_40.setChecked(var62_39);
                } else lbl-1000: // 2 sources:
                {
                    var50_40 = var15_13;
                }
                if (var56_33 == 4) {
                    var22_20.setChecked(var62_39);
                } else if (var56_33 == 3) {
                    var21_19.setChecked(var62_39);
                } else if (var56_33 == 2) {
                    var20_18.setChecked(var62_39);
                } else {
                    var19_17.setChecked(var62_39);
                }
                break block12;
            }
            var50_40 = var15_13;
            var51_38 = var9_7;
            var52_37 = var10_8;
        }
        var53_41 = new 15(this, var51_38, var1_1, var4_3, var52_37, var5_4, var50_40, var20_18, var21_19, var22_20, var2_2);
        var8_6.setOnClickListener((View.OnClickListener)var53_41);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private void enterCalculatedAmountShortCode(boolean var1_1, long var2_2, String var4_3) {
        block35 : {
            block34 : {
                block28 : {
                    block27 : {
                        block26 : {
                            var5_4 = new Dialog((Context)this);
                            var5_4.getWindow().requestFeature(1);
                            var5_4.getWindow().setBackgroundDrawable((Drawable)new ColorDrawable(0));
                            var5_4.setContentView(2131558508);
                            var5_4.setCancelable(true);
                            var5_4.show();
                            var7_5 = (AppCompatImageView)var5_4.findViewById(2131362150);
                            var8_6 = (AppCompatImageView)var5_4.findViewById(2131362385);
                            var9_7 = (EditText)var5_4.findViewById(2131362222);
                            var10_8 = (EditText)var5_4.findViewById(2131362263);
                            var11_9 = (TextView)var5_4.findViewById(2131363151);
                            var12_10 = (TextView)var5_4.findViewById(2131363169);
                            var13_11 = (RadioGroup)var5_4.findViewById(2131362914);
                            var14_12 = (RadioButton)var5_4.findViewById(2131362876);
                            var15_13 = (RadioButton)var5_4.findViewById(2131362885);
                            var16_14 = (TextView)var5_4.findViewById(2131363215);
                            var17_15 = (TextView)var5_4.findViewById(2131363194);
                            var18_16 = (LinearLayout)var5_4.findViewById(2131362470);
                            ((LinearLayout)var5_4.findViewById(2131362459)).setVisibility(0);
                            ((TableRow)var5_4.findViewById(2131363104)).setVisibility(8);
                            var19_17 = (RadioButton)var5_4.findViewById(2131362897);
                            var20_18 = (RadioButton)var5_4.findViewById(2131362898);
                            var21_19 = "#";
                            var22_20 = (RadioButton)var5_4.findViewById(2131362899);
                            var23_21 = (RadioButton)var5_4.findViewById(2131362900);
                            var24_22 = (EditText)var5_4.findViewById(2131362234);
                            var25_23 = (AppCompatImageView)var5_4.findViewById(2131362334);
                            var26_24 = (AppCompatImageView)var5_4.findViewById(2131362337);
                            var27_25 = (Button)var5_4.findViewById(2131362031);
                            var28_26 = (Button)var5_4.findViewById(2131362032);
                            var29_27 = (Button)var5_4.findViewById(2131362033);
                            var30_28 = (Button)var5_4.findViewById(2131362034);
                            var31_29 = (Button)var5_4.findViewById(2131362035);
                            var32_30 = (Button)var5_4.findViewById(2131362036);
                            var33_31 = (Button)var5_4.findViewById(2131362037);
                            var34_32 = (Button)var5_4.findViewById(2131362038);
                            var35_33 = (Button)var5_4.findViewById(2131362039);
                            var36_34 = (Button)var5_4.findViewById(2131362040);
                            var37_35 = (Button)var5_4.findViewById(2131362041);
                            var38_36 = (Button)var5_4.findViewById(2131362043);
                            var39_37 = (Button)var5_4.findViewById(2131362044);
                            var40_38 = (Button)var5_4.findViewById(2131362048);
                            var41_39 = (Button)var5_4.findViewById(2131362047);
                            var42_40 = (Button)var5_4.findViewById(2131362045);
                            var43_41 = (Button)var5_4.findViewById(2131362046);
                            var44_42 = (Button)var5_4.findViewById(2131362042);
                            var45_43 = new ArrayList();
                            var46_44 = new ArrayList();
                            var25_23.setOnClickListener((View.OnClickListener)new 17(this, var45_43, var46_44, var24_22));
                            var26_24.setOnClickListener((View.OnClickListener)new 18(this, var45_43, var24_22, var46_44));
                            var27_25.setOnClickListener((View.OnClickListener)new 19(this, var46_44, var45_43, var24_22));
                            var28_26.setOnClickListener((View.OnClickListener)new 20(this, var46_44, var45_43, var24_22));
                            var29_27.setOnClickListener((View.OnClickListener)new 21(this, var46_44, var45_43, var24_22));
                            var30_28.setOnClickListener((View.OnClickListener)new 22(this, var46_44, var45_43, var24_22));
                            var31_29.setOnClickListener((View.OnClickListener)new 23(this, var46_44, var45_43, var24_22));
                            var32_30.setOnClickListener((View.OnClickListener)new 24(this, var46_44, var45_43, var24_22));
                            var33_31.setOnClickListener((View.OnClickListener)new 25(this, var46_44, var45_43, var24_22));
                            var34_32.setOnClickListener((View.OnClickListener)new 26(this, var46_44, var45_43, var24_22));
                            var35_33.setOnClickListener((View.OnClickListener)new 27(this, var46_44, var45_43, var24_22));
                            var36_34.setOnClickListener((View.OnClickListener)new 28(this, var46_44, var45_43, var24_22));
                            var37_35.setOnClickListener((View.OnClickListener)new 29(this, var45_43, var24_22));
                            var38_36.setOnClickListener((View.OnClickListener)new 30(this, var46_44, var45_43, var24_22));
                            var39_37.setOnClickListener((View.OnClickListener)new 31(this, var46_44, var45_43, var24_22));
                            var40_38.setOnClickListener((View.OnClickListener)new 32(this, var46_44, var45_43, var24_22));
                            var41_39.setOnClickListener((View.OnClickListener)new 33(this, var46_44, var45_43, var24_22));
                            var42_40.setOnClickListener((View.OnClickListener)new 34(this, var46_44, var45_43, var24_22));
                            var43_41.setOnClickListener((View.OnClickListener)new 35(this, var46_44, var45_43, var24_22));
                            var44_42.setOnClickListener((View.OnClickListener)new 36(this, var46_44, var45_43, var24_22));
                            var10_8.setHint((CharSequence)"Max 10");
                            var10_8.setText((CharSequence)"10");
                            var47_45 = new StringBuilder();
                            var47_45.append(this.getString(2131821414));
                            var47_45.append(":-");
                            var16_14.setText((CharSequence)var47_45.toString());
                            var50_46 = new StringBuilder();
                            var50_46.append(this.getString(2131821414));
                            var50_46.append(" 1");
                            var19_17.setText((CharSequence)var50_46.toString());
                            var53_47 = new StringBuilder();
                            var53_47.append(this.getString(2131821414));
                            var53_47.append(" 2");
                            var20_18.setText((CharSequence)var53_47.toString());
                            var56_48 = new StringBuilder();
                            var56_48.append(this.getString(2131821414));
                            var56_48.append(" 3");
                            var22_20.setText((CharSequence)var56_48.toString());
                            var59_49 = new StringBuilder();
                            var59_49.append(this.getString(2131821414));
                            var59_49.append(" 4");
                            var23_21.setText((CharSequence)var59_49.toString());
                            var12_10.setText((CharSequence)this.getString(2131820738));
                            var13_11.setVisibility(0);
                            var62_50 = new StringBuilder();
                            var62_50.append(this.getString(2131821170));
                            var62_50.append(":- \n");
                            var62_50.append(this.getString(2131821414));
                            var62_50.append(" 1: e.g. 12.34~12.34 & 12.68~12.68 \n");
                            var62_50.append(this.getString(2131821414));
                            var62_50.append(" 2: e.g. 12.34~12.00 & 12.68~13.00 \n");
                            var62_50.append(this.getString(2131821414));
                            var62_50.append(" 3: e.g. 12.34~12.30 & 12.68~12.70");
                            var17_15.setText((CharSequence)var62_50.toString());
                            var14_12.setChecked(true);
                            var18_16.setVisibility(0);
                            var13_11.setOnCheckedChangeListener((RadioGroup.OnCheckedChangeListener)new 37(this, var14_12, var18_16));
                            var11_9.setText((CharSequence)this.getString(2131820583));
                            var7_5.setOnClickListener((View.OnClickListener)new 38(this, var5_4));
                            if (!var1_1) ** GOTO lbl167
                            var75_51 = 0;
                            do {
                                var76_52 = this.listCalcAmountRunTime.size();
                                var77_53 = "";
                                if (var75_51 >= var76_52) break;
                                var109_55 = (ShortCodeFields)this.listCalcAmountRunTime.get(var75_51);
                                var78_54 = var24_22;
                                if (var2_2 == var109_55.id) {
                                    var80_56 = ((ShortCodeFields)this.listCalcAmountRunTime.get((int)var75_51)).numberType;
                                    var81_57 = ((ShortCodeFields)this.listCalcAmountRunTime.get((int)var75_51)).format;
                                    var79_58 = MyHelper.getValue(((ShortCodeFields)this.listCalcAmountRunTime.get((int)var75_51)).formula);
                                    var82_59 = true;
                                    break block26;
                                }
                                ++var75_51;
                                var24_22 = var78_54;
                            } while (true);
                            var78_54 = var24_22;
                            var79_58 = var77_53;
                            var80_56 = 2;
                            var81_57 = 0;
                            var82_59 = false;
                        }
                        if (var82_59) {
                            var11_9.setText(2131820838);
                            var72_60 = var9_7;
                            var72_60.setText((CharSequence)var4_3);
                            if (var80_56 == 2) {
                                var83_61 = 1;
                                var14_12.setChecked((boolean)var83_61);
                                var71_62 = var15_13;
                            } else {
                                var83_61 = 1;
                                var71_62 = var15_13;
                                if (var80_56 == var83_61) {
                                    var71_62.setChecked((boolean)var83_61);
                                }
                            }
                            if (var81_57 == 4) {
                                var23_21.setChecked((boolean)var83_61);
                            } else if (var81_57 == 3) {
                                var22_20.setChecked((boolean)var83_61);
                            } else if (var81_57 == 2) {
                                var20_18.setChecked((boolean)var83_61);
                            } else {
                                var19_17.setChecked((boolean)var83_61);
                            }
                            if (!var79_58.equals((Object)var77_53)) {
                                try {
                                    var84_63 = new JSONArray(var79_58);
                                    var85_64 = var77_53;
                                    var86_65 = 0;
                                    break block27;
                                }
                                catch (JSONException var87_84) {
                                    var73_66 = var46_44;
                                    break block28;
                                }
                            }
                            var73_66 = var46_44;
                            var24_22 = var78_54;
                        } else {
                            var24_22 = var78_54;
lbl167: // 2 sources:
                            var71_62 = var15_13;
                            var72_60 = var9_7;
                            var73_66 = var46_44;
                        }
                        break block35;
                    }
                    block11 : do {
                        block32 : {
                            block31 : {
                                block30 : {
                                    block29 : {
                                        block33 : {
                                            try {
                                                if (var86_65 >= var84_63.length()) break block29;
                                                var88_67 = var84_63.getString(var86_65);
                                                var89_68 = new StringBuilder();
                                                var89_68.append(var85_64);
                                                var89_68.append(var88_67);
                                                var92_69 = var89_68.toString();
                                            }
                                            catch (JSONException var87_83) {
                                                var73_66 = var46_44;
                                                var77_53 = var85_64;
                                                break block28;
                                            }
                                            var46_44.add((Object)var88_67);
                                            var95_71 = var21_19;
                                            if (!var88_67.startsWith(var95_71)) break block30;
                                            var96_72 = var84_63;
                                            var97_73 = new StringBuilder();
                                            var98_74 = var88_67.length();
                                            var93_70 = var92_69;
                                            var99_75 = var98_74 - 1;
                                            try {
                                                var97_73.append(var88_67.charAt(var99_75));
                                                var97_73.append(var77_53);
                                                if (!var97_73.toString().equals((Object)var95_71)) break block31;
                                                var45_43.add((Object)var88_67);
                                                break block32;
                                            }
                                            catch (JSONException var87_80) {
                                                break block33;
                                            }
                                            catch (JSONException var87_81) {
                                                var93_70 = var92_69;
                                            }
                                        }
                                        var73_66 = var46_44;
                                        break;
                                    }
                                    var73_66 = var46_44;
                                    break block34;
                                }
                                var96_72 = var84_63;
                                var93_70 = var92_69;
                            }
                            for (var102_76 = 0; var102_76 < var88_67.length(); ++var102_76) {
                                var103_77 = new StringBuilder();
                                var73_66 = var46_44;
                                try {
                                    var103_77.append(var88_67.charAt(var102_76));
                                    var103_77.append(var77_53);
                                    var45_43.add((Object)var103_77.toString());
                                    var46_44 = var73_66;
                                    continue;
                                }
                                catch (JSONException var87_79) {
                                    break block11;
                                }
                            }
                        }
                        var107_78 = var46_44;
                        ++var86_65;
                        var84_63 = var96_72;
                        var46_44 = var107_78;
                        var85_64 = var93_70;
                        var21_19 = var95_71;
                    } while (true);
                    var77_53 = var93_70;
                }
                var87_82.printStackTrace();
                var85_64 = var77_53;
            }
            var24_22 = var78_54;
            var24_22.setText((CharSequence)var85_64);
        }
        var74_85 = new 39(this, var24_22, var73_66, var72_60, var1_1, var4_3, var5_4, var71_62, var20_18, var22_20, var23_21, var2_2);
        var8_6.setOnClickListener((View.OnClickListener)var74_85);
    }

    private void enterTextShortCode(boolean bl, long l, String string) {
        Dialog dialog = new Dialog((Context)this);
        Window window = dialog.getWindow();
        boolean bl2 = true;
        window.requestFeature((int)bl2);
        Window window2 = dialog.getWindow();
        int n = 0;
        window2.setBackgroundDrawable((Drawable)new ColorDrawable(0));
        dialog.setContentView(2131558508);
        dialog.setCancelable(bl2);
        dialog.show();
        AppCompatImageView appCompatImageView = (AppCompatImageView)dialog.findViewById(2131362150);
        AppCompatImageView appCompatImageView2 = (AppCompatImageView)dialog.findViewById(2131362385);
        EditText editText = (EditText)dialog.findViewById(2131362222);
        EditText editText2 = (EditText)dialog.findViewById(2131362263);
        TextView textView = (TextView)dialog.findViewById(2131363151);
        editText2.setHint((CharSequence)"<=3000");
        textView.setText((CharSequence)this.getString(2131820583));
        appCompatImageView.setOnClickListener((View.OnClickListener)new 10(this, dialog));
        if (bl) {
            block3 : {
                for (int i = 0; i < this.listTextRunTime.size(); ++i) {
                    if (l != ((ShortCodeFields)this.listTextRunTime.get((int)i)).id) continue;
                    n = ((ShortCodeFields)this.listTextRunTime.get((int)i)).length;
                    break block3;
                }
                bl2 = false;
            }
            if (bl2) {
                textView.setText(2131820838);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(n);
                stringBuilder.append("");
                editText2.setText((CharSequence)stringBuilder.toString());
                editText.setText((CharSequence)string);
            }
        }
        11 var16_16 = new 11(this, editText, bl, string, editText2, dialog, l);
        appCompatImageView2.setOnClickListener((View.OnClickListener)var16_16);
    }

    private String getFormulaString(ArrayList<String> arrayList) {
        String string = "";
        for (int i = 0; i < arrayList.size(); ++i) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string);
            stringBuilder.append((String)arrayList.get(i));
            string = stringBuilder.toString();
        }
        return string;
    }

    private void howToUse() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getString(2131821182));
        stringBuilder.append(this.getString(2131821183));
        stringBuilder.append("\n\n");
        stringBuilder.append(this.getString(2131821184));
        stringBuilder.append("\n1.\t<b>PREDEFINED:</b> ");
        stringBuilder.append(this.getString(2131821185));
        stringBuilder.append("\n2.\t<b>RUN TIME:</b> ");
        stringBuilder.append(this.getString(2131821186));
        stringBuilder.append("\n1.\t<b>TEXT:</b> ");
        stringBuilder.append(this.getString(2131821188));
        stringBuilder.append("\n2.\t<b>AMOUNT:</b> ");
        stringBuilder.append(this.getString(2131821189));
        stringBuilder.append("\n3.\t<b>CALCULATED AMOUNT:</b> ");
        stringBuilder.append(this.getString(2131821190));
        stringBuilder.append("\n");
        String string = stringBuilder.toString();
        MyHelper.showDialog((Context)this, this.getString(2131820897), string.replaceAll("\n", "<br />"));
    }

    private void inflateList(LinearLayout linearLayout, ArrayList<ShortCodeFields> arrayList) {
        linearLayout.removeAllViews();
        for (int i = 0; i < arrayList.size(); ++i) {
            RelativeLayout relativeLayout = (RelativeLayout)LayoutInflater.from((Context)this).inflate(2131558692, (ViewGroup)linearLayout, false);
            TextView textView = (TextView)relativeLayout.findViewById(2131363135);
            TextView textView2 = (TextView)relativeLayout.findViewById(2131363136);
            AppCompatImageView appCompatImageView = (AppCompatImageView)relativeLayout.findViewById(2131362396);
            View view = relativeLayout.findViewById(2131363243);
            AppCompatImageView appCompatImageView2 = (AppCompatImageView)relativeLayout.findViewById(2131362354);
            (RelativeLayout)relativeLayout.findViewById(2131362945);
            long l = ((ShortCodeFields)arrayList.get((int)i)).id;
            int n = ((ShortCodeFields)arrayList.get((int)i)).type;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("#");
            stringBuilder.append(MyHelper.getValue(((ShortCodeFields)arrayList.get((int)i)).code));
            stringBuilder.append("#");
            String string = stringBuilder.toString();
            String string2 = MyHelper.getValue(((ShortCodeFields)arrayList.get((int)i)).code);
            String string3 = MyHelper.getValue(((ShortCodeFields)arrayList.get((int)i)).description);
            boolean bl = ((ShortCodeFields)arrayList.get((int)i)).changeSettings;
            textView.setText((CharSequence)string);
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("<small>");
            stringBuilder2.append(string3);
            stringBuilder2.append("</small>");
            textView2.setText((CharSequence)Html.fromHtml((String)stringBuilder2.toString()));
            if (bl) {
                view.setVisibility(0);
                appCompatImageView.setVisibility(0);
            } else {
                view.setVisibility(8);
                appCompatImageView.setVisibility(8);
            }
            40 var26_18 = new 40(this, n, l, string2);
            appCompatImageView.setOnClickListener((View.OnClickListener)var26_18);
            appCompatImageView2.setOnClickListener((View.OnClickListener)new 41(this, string));
            linearLayout.addView((View)relativeLayout);
        }
    }

    private boolean isCodeUnique(String string) {
        boolean bl;
        block7 : {
            Iterator iterator = this.predefinedShortCodes.iterator();
            while (iterator.hasNext()) {
                if (!((ShortCodeFields)iterator.next()).getCode().contains((CharSequence)string)) continue;
                bl = false;
                break block7;
            }
            bl = true;
        }
        if (bl) {
            Iterator iterator = this.listTextRunTime.iterator();
            while (iterator.hasNext()) {
                if (!((ShortCodeFields)iterator.next()).getCode().contains((CharSequence)string)) continue;
                bl = false;
                break;
            }
        }
        if (bl) {
            Iterator iterator = this.listAmountRunTime.iterator();
            while (iterator.hasNext()) {
                if (!((ShortCodeFields)iterator.next()).getCode().contains((CharSequence)string)) continue;
                bl = false;
                break;
            }
        }
        if (bl) {
            Iterator iterator = this.listCalcAmountRunTime.iterator();
            while (iterator.hasNext()) {
                if (!((ShortCodeFields)iterator.next()).getCode().contains((CharSequence)string)) continue;
                return false;
            }
        }
        return bl;
    }

    private void loadAmountShortCodes() {
        ShortCodes shortCodes;
        ShortCodes shortCodes2 = this;
        shortCodes2.listAmountRunTime.clear();
        Cursor cursor = shortCodes2.myDatabase.rawQuery("SELECT * FROM shortcodesamount WHERE entrytype=2", null);
        int n = cursor.getCount();
        if (n > 0) {
            cursor.moveToFirst();
            do {
                int n2 = cursor.getInt(cursor.getColumnIndexOrThrow("numbertype"));
                int n3 = cursor.getInt(cursor.getColumnIndexOrThrow("length"));
                int n4 = cursor.getInt(cursor.getColumnIndexOrThrow("format"));
                String string = cursor.getString(cursor.getColumnIndexOrThrow("code"));
                int n5 = cursor.getInt(cursor.getColumnIndexOrThrow("_id"));
                String string2 = shortCodes2.getString(2131820658);
                ArrayList<ShortCodeFields> arrayList = shortCodes2.listAmountRunTime;
                ShortCodeFields shortCodeFields = new ShortCodeFields(2, n5, string, string2, n3, n2, n4, "", true);
                arrayList.add((Object)shortCodeFields);
                if (!cursor.moveToNext()) break;
                shortCodes2 = this;
            } while (true);
        }
        cursor.close();
        if (n == 0) {
            shortCodes = this;
            shortCodes.cdvAmountRuntTime.setVisibility(8);
        } else {
            shortCodes = this;
            shortCodes.cdvAmountRuntTime.setVisibility(0);
            shortCodes.inflateList(shortCodes.lloutAmountRunTime, shortCodes.listAmountRunTime);
        }
        shortCodes.btnAddAmountRuntTime.setOnClickListener((View.OnClickListener)new 12(shortCodes));
        this.checkRunTimeCodesLimit();
    }

    private void loadCalculatedAmountShortCodes() {
        this.listCalcAmountRunTime.clear();
        Cursor cursor = this.myDatabase.rawQuery("SELECT * FROM shortcodesamount WHERE entrytype=3", null);
        int n = cursor.getCount();
        if (n > 0) {
            cursor.moveToFirst();
            do {
                String string;
                int n2 = cursor.getInt(cursor.getColumnIndexOrThrow("numbertype"));
                int n3 = cursor.getInt(cursor.getColumnIndexOrThrow("length"));
                int n4 = cursor.getInt(cursor.getColumnIndexOrThrow("format"));
                String string2 = cursor.getString(cursor.getColumnIndexOrThrow("code"));
                String string3 = cursor.getString(cursor.getColumnIndexOrThrow("formula"));
                int n5 = cursor.getInt(cursor.getColumnIndexOrThrow("_id"));
                String string4 = this.getString(2131820879);
                JSONArray jSONArray = new JSONArray(string3);
                String string5 = "";
                int n6 = 0;
                do {
                    if (n6 >= jSONArray.length()) break;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(string5);
                    stringBuilder.append(jSONArray.getString(n6));
                    string5 = stringBuilder.toString();
                    ++n6;
                } while (true);
                try {
                    String string6;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(string4);
                    stringBuilder.append(":- ");
                    stringBuilder.append(string5);
                    string = string6 = stringBuilder.toString();
                }
                catch (JSONException jSONException) {
                    jSONException.printStackTrace();
                    string = string4;
                }
                ArrayList<ShortCodeFields> arrayList = this.listCalcAmountRunTime;
                ShortCodeFields shortCodeFields = new ShortCodeFields(3, n5, string2, string, n3, n2, n4, string3, true);
                arrayList.add((Object)shortCodeFields);
            } while (cursor.moveToNext());
        }
        cursor.close();
        if (n == 0) {
            this.cdvCAmountRuntTime.setVisibility(8);
        } else {
            this.cdvCAmountRuntTime.setVisibility(0);
            this.inflateList(this.lloutCAmountRunTime, this.listCalcAmountRunTime);
        }
        this.btnAddCAmountRuntTime.setOnClickListener((View.OnClickListener)new 16(this));
        this.checkRunTimeCodesLimit();
    }

    private void loadPredefinedShortCodes() {
        this.predefinedShortCodes.clear();
        MyHelper.setDayAlias(this.dayAlias);
        ArrayList<ShortCodeFields> arrayList = this.predefinedShortCodes;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("e.g. ");
        stringBuilder.append(MyHelper.getShortCode(15));
        ShortCodeFields shortCodeFields = new ShortCodeFields(0, -1L, "day_no", stringBuilder.toString(), 0, 0, 0, "", false);
        arrayList.add((Object)shortCodeFields);
        ArrayList<ShortCodeFields> arrayList2 = this.predefinedShortCodes;
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("e.g. ");
        stringBuilder2.append(MyHelper.getShortCode(16));
        ShortCodeFields shortCodeFields2 = new ShortCodeFields(0, -1L, "month", stringBuilder2.toString(), 0, 0, 0, "", false);
        arrayList2.add((Object)shortCodeFields2);
        ArrayList<ShortCodeFields> arrayList3 = this.predefinedShortCodes;
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append("e.g. ");
        stringBuilder3.append(MyHelper.getShortCode(17));
        ShortCodeFields shortCodeFields3 = new ShortCodeFields(0, -1L, "year", stringBuilder3.toString(), 0, 0, 0, "", false);
        arrayList3.add((Object)shortCodeFields3);
        ArrayList<ShortCodeFields> arrayList4 = this.predefinedShortCodes;
        StringBuilder stringBuilder4 = new StringBuilder();
        stringBuilder4.append("e.g. ");
        stringBuilder4.append(MyHelper.getShortCode(1));
        ShortCodeFields shortCodeFields4 = new ShortCodeFields(0, -1L, "date1", stringBuilder4.toString(), 0, 0, 0, "", false);
        arrayList4.add((Object)shortCodeFields4);
        ArrayList<ShortCodeFields> arrayList5 = this.predefinedShortCodes;
        StringBuilder stringBuilder5 = new StringBuilder();
        stringBuilder5.append("e.g. ");
        stringBuilder5.append(MyHelper.getShortCode(2));
        ShortCodeFields shortCodeFields5 = new ShortCodeFields(0, -1L, "date2", stringBuilder5.toString(), 0, 0, 0, "", false);
        arrayList5.add((Object)shortCodeFields5);
        ArrayList<ShortCodeFields> arrayList6 = this.predefinedShortCodes;
        StringBuilder stringBuilder6 = new StringBuilder();
        stringBuilder6.append("e.g. ");
        stringBuilder6.append(MyHelper.getShortCode(3));
        ShortCodeFields shortCodeFields6 = new ShortCodeFields(0, -1L, "date3", stringBuilder6.toString(), 0, 0, 0, "", false);
        arrayList6.add((Object)shortCodeFields6);
        ArrayList<ShortCodeFields> arrayList7 = this.predefinedShortCodes;
        StringBuilder stringBuilder7 = new StringBuilder();
        stringBuilder7.append("e.g. ");
        stringBuilder7.append(MyHelper.getShortCode(6));
        ShortCodeFields shortCodeFields7 = new ShortCodeFields(0, -1L, "date4", stringBuilder7.toString(), 0, 0, 0, "", false);
        arrayList7.add((Object)shortCodeFields7);
        ArrayList<ShortCodeFields> arrayList8 = this.predefinedShortCodes;
        StringBuilder stringBuilder8 = new StringBuilder();
        stringBuilder8.append("e.g. ");
        stringBuilder8.append(MyHelper.getShortCode(7));
        ShortCodeFields shortCodeFields8 = new ShortCodeFields(0, -1L, "date5", stringBuilder8.toString(), 0, 0, 0, "", false);
        arrayList8.add((Object)shortCodeFields8);
        ArrayList<ShortCodeFields> arrayList9 = this.predefinedShortCodes;
        StringBuilder stringBuilder9 = new StringBuilder();
        stringBuilder9.append("e.g. ");
        stringBuilder9.append(MyHelper.getShortCode(8));
        ShortCodeFields shortCodeFields9 = new ShortCodeFields(0, -1L, "date6", stringBuilder9.toString(), 0, 0, 0, "", false);
        arrayList9.add((Object)shortCodeFields9);
        ArrayList<ShortCodeFields> arrayList10 = this.predefinedShortCodes;
        StringBuilder stringBuilder10 = new StringBuilder();
        stringBuilder10.append("e.g. ");
        stringBuilder10.append(MyHelper.getShortCode(10));
        ShortCodeFields shortCodeFields10 = new ShortCodeFields(0, -1L, "date7", stringBuilder10.toString(), 0, 0, 0, "", false);
        arrayList10.add((Object)shortCodeFields10);
        ArrayList<ShortCodeFields> arrayList11 = this.predefinedShortCodes;
        StringBuilder stringBuilder11 = new StringBuilder();
        stringBuilder11.append("e.g. ");
        stringBuilder11.append(MyHelper.getShortCode(11));
        ShortCodeFields shortCodeFields11 = new ShortCodeFields(0, -1L, "date8", stringBuilder11.toString(), 0, 0, 0, "", false);
        arrayList11.add((Object)shortCodeFields11);
        ArrayList<ShortCodeFields> arrayList12 = this.predefinedShortCodes;
        StringBuilder stringBuilder12 = new StringBuilder();
        stringBuilder12.append("e.g. ");
        stringBuilder12.append(MyHelper.getShortCode(12));
        ShortCodeFields shortCodeFields12 = new ShortCodeFields(0, -1L, "date9", stringBuilder12.toString(), 0, 0, 0, "", false);
        arrayList12.add((Object)shortCodeFields12);
        ArrayList<ShortCodeFields> arrayList13 = this.predefinedShortCodes;
        StringBuilder stringBuilder13 = new StringBuilder();
        stringBuilder13.append("e.g. ");
        stringBuilder13.append(MyHelper.getShortCode(4));
        ShortCodeFields shortCodeFields13 = new ShortCodeFields(0, -1L, "time12", stringBuilder13.toString(), 0, 0, 0, "", false);
        arrayList13.add((Object)shortCodeFields13);
        ArrayList<ShortCodeFields> arrayList14 = this.predefinedShortCodes;
        StringBuilder stringBuilder14 = new StringBuilder();
        stringBuilder14.append("e.g. ");
        stringBuilder14.append(MyHelper.getShortCode(5));
        ShortCodeFields shortCodeFields14 = new ShortCodeFields(0, -1L, "time24", stringBuilder14.toString(), 0, 0, 0, "", false);
        arrayList14.add((Object)shortCodeFields14);
        ArrayList<ShortCodeFields> arrayList15 = this.predefinedShortCodes;
        StringBuilder stringBuilder15 = new StringBuilder();
        stringBuilder15.append("e.g. ");
        stringBuilder15.append(MyHelper.getShortCode(13));
        ShortCodeFields shortCodeFields15 = new ShortCodeFields(0, -1L, "time1", stringBuilder15.toString(), 0, 0, 0, "", false);
        arrayList15.add((Object)shortCodeFields15);
        ArrayList<ShortCodeFields> arrayList16 = this.predefinedShortCodes;
        StringBuilder stringBuilder16 = new StringBuilder();
        stringBuilder16.append("e.g. ");
        stringBuilder16.append(MyHelper.getShortCode(14));
        ShortCodeFields shortCodeFields16 = new ShortCodeFields(0, -1L, "time2", stringBuilder16.toString(), 0, 0, 0, "", false);
        arrayList16.add((Object)shortCodeFields16);
        ArrayList<ShortCodeFields> arrayList17 = this.predefinedShortCodes;
        ShortCodeFields shortCodeFields17 = new ShortCodeFields(0, -1L, "rdm1", this.getString(2131821146), 0, 0, 0, "", true);
        arrayList17.add((Object)shortCodeFields17);
        ArrayList<ShortCodeFields> arrayList18 = this.predefinedShortCodes;
        ShortCodeFields shortCodeFields18 = new ShortCodeFields(0, -1L, "rdm2", this.getString(2131821146), 0, 0, 0, "", true);
        arrayList18.add((Object)shortCodeFields18);
        ArrayList<ShortCodeFields> arrayList19 = this.predefinedShortCodes;
        StringBuilder stringBuilder17 = new StringBuilder();
        stringBuilder17.append("e.g. ");
        stringBuilder17.append(MyHelper.getShortCode(9));
        ShortCodeFields shortCodeFields19 = new ShortCodeFields(0, -1L, "day", stringBuilder17.toString(), 0, 0, 0, "", true);
        arrayList19.add((Object)shortCodeFields19);
        ArrayList<ShortCodeFields> arrayList20 = this.predefinedShortCodes;
        ShortCodeFields shortCodeFields20 = new ShortCodeFields(0, -1L, "myno", this.getString(2131820578), 0, 0, 0, "", true);
        arrayList20.add((Object)shortCodeFields20);
        this.inflateList(this.lloutPredefined, this.predefinedShortCodes);
    }

    private void loadlistTextRunTime() {
        ShortCodes shortCodes;
        ShortCodes shortCodes2 = this;
        shortCodes2.listTextRunTime.clear();
        Cursor cursor = shortCodes2.myDatabase.rawQuery("SELECT * FROM shortcodestext", null);
        int n = cursor.getCount();
        if (n > 0) {
            cursor.moveToFirst();
            do {
                int n2 = cursor.getInt(cursor.getColumnIndexOrThrow("length"));
                String string = cursor.getString(cursor.getColumnIndexOrThrow("code"));
                int n3 = cursor.getInt(cursor.getColumnIndexOrThrow("_id"));
                String string2 = shortCodes2.getString(2131820659);
                ArrayList<ShortCodeFields> arrayList = shortCodes2.listTextRunTime;
                ShortCodeFields shortCodeFields = new ShortCodeFields(1, n3, string, string2, n2, 0, 0, "", true);
                arrayList.add((Object)shortCodeFields);
                if (!cursor.moveToNext()) break;
                shortCodes2 = this;
            } while (true);
        }
        cursor.close();
        if (n == 0) {
            shortCodes = this;
            shortCodes.cdvTextRuntTime.setVisibility(8);
        } else {
            shortCodes = this;
            shortCodes.cdvTextRuntTime.setVisibility(0);
            shortCodes.inflateList(shortCodes.lloutTextRunTime, shortCodes.listTextRunTime);
        }
        shortCodes.btnAddTextRuntTime.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                ShortCodes.this.enterTextShortCode(false, 0L, "");
            }
        });
        this.checkRunTimeCodesLimit();
    }

    private void myNumberSettings() {
        String string = this.getString(2131821099);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(pref.getInt(this.mynoshortcode, 1));
        stringBuilder.append("");
        MyHelper.getInputDialog((Context)this, string, "", 1, 5, stringBuilder.toString(), this.getString(2131821107), this.getString(2131820727), true, new TextBoxInputs(){

            public void NegativeMethod() {
            }

            public void PositiveMethod(String string) {
                int n = MyHelper.getValueInteger(string);
                if (n <= 0) {
                    n = 1;
                }
                pref.edit().putInt(ShortCodes.this.mynoshortcode, n).apply();
                ShortCodes.this.loadPredefinedShortCodes();
            }
        });
    }

    private void onFinishCall() {
        this.setResult(-1, new Intent());
        this.finish();
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private void randomStringSettings(final String string) {
        int n2;
        AppCompatImageView appCompatImageView2;
        int n;
        CheckBox checkBox;
        Dialog dialog;
        AppCompatImageView appCompatImageView;
        CheckBox checkBox3;
        CheckBox checkBox2;
        int n3;
        EditText editText;
        int n4;
        block11 : {
            block10 : {
                void var24_24;
                block12 : {
                    dialog = new Dialog((Context)this);
                    dialog.getWindow().requestFeature(1);
                    dialog.getWindow().setBackgroundDrawable((Drawable)new ColorDrawable(0));
                    dialog.setContentView(2131558510);
                    dialog.setCancelable(true);
                    dialog.show();
                    ((TextView)dialog.findViewById(2131363151)).setText((CharSequence)this.getString(2131821146));
                    TextView textView = (TextView)dialog.findViewById(2131363170);
                    appCompatImageView2 = (AppCompatImageView)dialog.findViewById(2131362150);
                    appCompatImageView = (AppCompatImageView)dialog.findViewById(2131362385);
                    editText = (EditText)dialog.findViewById(2131362263);
                    TextView textView2 = (TextView)dialog.findViewById(2131363163);
                    TextView textView3 = (TextView)dialog.findViewById(2131363135);
                    checkBox = (CheckBox)dialog.findViewById(2131362097);
                    checkBox2 = (CheckBox)dialog.findViewById(2131362113);
                    checkBox3 = (CheckBox)dialog.findViewById(2131362108);
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(this.getString(2131820907));
                    stringBuilder.append(":-");
                    textView2.setText((CharSequence)stringBuilder.toString());
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("#");
                    stringBuilder2.append(string);
                    stringBuilder2.append("#");
                    textView3.setText((CharSequence)stringBuilder2.toString());
                    checkBox.setText((CharSequence)"A....Z");
                    checkBox2.setText((CharSequence)"a....z");
                    checkBox3.setText((CharSequence)"0....9");
                    textView.setText((CharSequence)"Max 25");
                    String string2 = string.equals((Object)"rdm1") ? "rdm1settings" : (string.equals((Object)"rdm2") ? "rdm2settings" : "");
                    n3 = 10;
                    String string3 = pref.getString(string2, "");
                    JSONObject jSONObject = new JSONObject(string3);
                    if (jSONObject.has("sclength")) {
                        n3 = jSONObject.getInt("sclength");
                    }
                    n2 = jSONObject.has("sccapital") ? jSONObject.getInt("sccapital") : 1;
                    try {
                        n = jSONObject.has("scsmall") ? jSONObject.getInt("scsmall") : 1;
                    }
                    catch (JSONException jSONException) {
                        n = 1;
                        break block12;
                    }
                    try {
                        if (!jSONObject.has("scnumber")) break block10;
                        n4 = jSONObject.getInt("scnumber");
                        break block11;
                    }
                    catch (JSONException jSONException) {
                        break block12;
                    }
                    catch (JSONException jSONException) {
                        n = 1;
                        n2 = 1;
                    }
                }
                var24_24.printStackTrace();
            }
            n4 = 1;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(n3);
        stringBuilder.append("");
        editText.setText((CharSequence)stringBuilder.toString());
        if (n2 == 1) {
            checkBox.setChecked(true);
        }
        if (n == 1) {
            checkBox2.setChecked(true);
        }
        if (n4 == 1) {
            checkBox3.setChecked(true);
        }
        appCompatImageView2.setOnClickListener(new View.OnClickListener(){

            public void onClick(View view) {
                dialog.dismiss();
            }
        });
        View.OnClickListener onClickListener = new View.OnClickListener(){

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            public void onClick(View view) {
                JSONObject jSONObject;
                SharedPreferences.Editor editor;
                int n;
                block12 : {
                    block11 : {
                        int n2 = MyHelper.getValueInteger(editText.getText().toString());
                        if (n2 >= (n = 1) && n2 <= 25) {
                            if (!(checkBox.isChecked() || checkBox2.isChecked() || checkBox3.isChecked())) {
                                ShortCodes shortCodes = ShortCodes.this;
                                MyHelper.showShortToast((Context)shortCodes, shortCodes.getString(2131820915));
                                return;
                            }
                            dialog.dismiss();
                            editor = pref.edit();
                            jSONObject = new JSONObject();
                            if (string.equals((Object)"rdm1")) {
                                try {
                                    jSONObject.put("sclength", n2);
                                    int n3 = checkBox.isChecked() ? 1 : 0;
                                    jSONObject.put("sccapital", n3);
                                    int n4 = checkBox2.isChecked() ? 1 : 0;
                                    jSONObject.put("scsmall", n4);
                                    if (checkBox3.isChecked()) {
                                    }
                                    break block11;
                                }
                                catch (JSONException jSONException) {
                                    jSONException.printStackTrace();
                                    return;
                                }
                            }
                            if (string.equals((Object)"rdm2")) {
                                try {
                                    jSONObject.put("sclength", n2);
                                    int n5 = checkBox.isChecked() ? 1 : 0;
                                    jSONObject.put("sccapital", n5);
                                    int n6 = checkBox2.isChecked() ? 1 : 0;
                                    jSONObject.put("scsmall", n6);
                                    if (checkBox3.isChecked()) {
                                    }
                                    break block12;
                                }
                                catch (JSONException jSONException) {
                                    jSONException.printStackTrace();
                                    return;
                                }
                            }
                        } else {
                            ShortCodes shortCodes = ShortCodes.this;
                            MyHelper.showShortToast((Context)shortCodes, shortCodes.getString(2131820915));
                        }
                        return;
                    }
                    n = 0;
                    jSONObject.put("scnumber", n);
                    editor.putString("rdm1settings", jSONObject.toString()).apply();
                    return;
                }
                n = 0;
                jSONObject.put("scnumber", n);
                editor.putString("rdm2settings", jSONObject.toString()).apply();
            }
        };
        appCompatImageView.setOnClickListener(onClickListener);
    }

    private void reload() {
        this.loadPredefinedShortCodes();
        this.loadlistTextRunTime();
        this.loadAmountShortCodes();
        this.loadCalculatedAmountShortCodes();
    }

    private void showSettings(int n, long l, String string) {
        Dialog dialog = new Dialog((Context)this);
        dialog.getWindow().requestFeature(1);
        dialog.getWindow().setBackgroundDrawable((Drawable)new ColorDrawable(0));
        dialog.setContentView(2131558656);
        ListView listView = (ListView)dialog.findViewById(2131362722);
        ((TextView)dialog.findViewById(2131363174)).setText((CharSequence)this.getString(2131821201));
        ArrayList arrayList = new ArrayList();
        arrayList.add((Object)this.getString(2131820837));
        arrayList.add((Object)this.getString(2131821155));
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll((Collection)Arrays.asList((Object[])((String[])arrayList.toArray((Object[])new String[arrayList.size()]))));
        listView.setAdapter((ListAdapter)new MenuItemsAdapter((Context)this, arrayList2));
        42 var13_8 = new 42(this, dialog, arrayList, n, l, string);
        listView.setOnItemClickListener((AdapterView.OnItemClickListener)var13_8);
        dialog.show();
        ((AppCompatImageView)dialog.findViewById(2131362150)).setOnClickListener((View.OnClickListener)new 43(this, dialog));
    }

    public void onBackPressed() {
        this.onFinishCall();
    }

    /*
     * Exception decompiling
     */
    protected void onCreate(Bundle var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl62 : ALOAD_0 : trying to set 1 previously set to 0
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

    public boolean onKeyDown(int n, KeyEvent keyEvent) {
        if (n == 4) {
            this.onFinishCall();
        }
        return super.onKeyDown(n, keyEvent);
    }

    public void viewSettings(int n, long l, String string) {
        if (string.equals((Object)"myno")) {
            this.myNumberSettings();
            return;
        }
        if (!string.equals((Object)"rdm1") && !string.equals((Object)"rdm2")) {
            if (string.equals((Object)"day")) {
                this.dayAlias();
                return;
            }
            this.showSettings(n, l, string);
            return;
        }
        this.randomStringSettings(string);
    }

}


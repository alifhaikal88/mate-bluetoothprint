/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.app.Dialog
 *  android.content.Context
 *  android.content.Intent
 *  android.content.SharedPreferences
 *  android.graphics.drawable.ColorDrawable
 *  android.graphics.drawable.Drawable
 *  android.os.Bundle
 *  android.preference.PreferenceManager
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.Window
 *  android.widget.CheckBox
 *  android.widget.CompoundButton
 *  android.widget.CompoundButton$OnCheckedChangeListener
 *  android.widget.EditText
 *  android.widget.LinearLayout
 *  android.widget.SeekBar
 *  android.widget.SeekBar$OnSeekBarChangeListener
 *  android.widget.TableLayout
 *  android.widget.TextView
 *  androidx.appcompat.app.AppCompatActivity
 *  androidx.appcompat.widget.AppCompatImageButton
 *  androidx.appcompat.widget.AppCompatImageView
 *  androidx.recyclerview.widget.LinearLayoutManager
 *  androidx.recyclerview.widget.RecyclerView
 *  androidx.recyclerview.widget.RecyclerView$Adapter
 *  androidx.recyclerview.widget.RecyclerView$LayoutManager
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package mate.bluetoothprint;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.View;
import android.view.Window;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TableLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import mate.bluetoothprint.BorderProperties;
import mate.bluetoothprint.adapters.BorderSelectAdapter;
import mate.bluetoothprint.interfaces.BorderSelected;
import mate.bluetoothprint.model.Borders;
import org.json.JSONException;
import org.json.JSONObject;

public class BorderProperties
extends AppCompatActivity
implements BorderSelected {
    private static SharedPreferences pref;
    BorderSelectAdapter adapter;
    CheckBox cbWrapContent;
    String currentBorderRadius = "";
    String currentPadding = "";
    int currentThickness = 1;
    AppCompatImageView imgClose;
    AppCompatImageView imgPadding;
    AppCompatImageView imgRadius;
    AppCompatImageView imgResize;
    LinearLayout lloutResize;
    ArrayList<Borders> myBorders;
    RecyclerView myList;
    SeekBar seekbar;
    TextView txtProgress;
    int wrapContent = 0;

    static /* synthetic */ void access$000(BorderProperties borderProperties) {
        borderProperties.padding();
    }

    static /* synthetic */ void access$100(BorderProperties borderProperties) {
        borderProperties.borderRadius();
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private void borderRadius() {
        block52 : {
            block53 : {
                block55 : {
                    block56 : {
                        block57 : {
                            block58 : {
                                block54 : {
                                    block51 : {
                                        block50 : {
                                            block49 : {
                                                block48 : {
                                                    block47 : {
                                                        block46 : {
                                                            block45 : {
                                                                block44 : {
                                                                    block43 : {
                                                                        block42 : {
                                                                            block41 : {
                                                                                block40 : {
                                                                                    block39 : {
                                                                                        block38 : {
                                                                                            block37 : {
                                                                                                block36 : {
                                                                                                    var1_1 = new Dialog((Context)this);
                                                                                                    var1_1.getWindow().requestFeature(1);
                                                                                                    var1_1.getWindow().setBackgroundDrawable((Drawable)new ColorDrawable(0));
                                                                                                    var1_1.setContentView(2131558458);
                                                                                                    var1_1.show();
                                                                                                    var3_2 = (AppCompatImageView)var1_1.findViewById(2131362269);
                                                                                                    var4_3 = (AppCompatImageView)var1_1.findViewById(2131362278);
                                                                                                    var5_4 = (CheckBox)var1_1.findViewById(2131362030);
                                                                                                    var6_5 = (LinearLayout)var1_1.findViewById(2131362386);
                                                                                                    var7_6 = (AppCompatImageButton)var1_1.findViewById(2131362308);
                                                                                                    var8_7 = (EditText)var1_1.findViewById(2131362148);
                                                                                                    var9_8 = (AppCompatImageButton)var1_1.findViewById(2131362309);
                                                                                                    var10_9 = (TableLayout)var1_1.findViewById(2131362794);
                                                                                                    var11_10 = (TextView)var1_1.findViewById(2131362889);
                                                                                                    var12_11 = (EditText)var1_1.findViewById(2131362154);
                                                                                                    var13_12 = (EditText)var1_1.findViewById(2131362153);
                                                                                                    var14_13 = (EditText)var1_1.findViewById(2131362156);
                                                                                                    var15_14 = (EditText)var1_1.findViewById(2131362155);
                                                                                                    var16_15 = (EditText)var1_1.findViewById(2131362124);
                                                                                                    var17_16 = (EditText)var1_1.findViewById(2131362125);
                                                                                                    var18_17 = (EditText)var1_1.findViewById(2131362126);
                                                                                                    var19_18 = (EditText)var1_1.findViewById(2131362127);
                                                                                                    var5_4.setChecked(true);
                                                                                                    var11_10.setVisibility(8);
                                                                                                    var6_5.setVisibility(0);
                                                                                                    var10_9.setVisibility(8);
                                                                                                    if (this.currentBorderRadius.trim().length() == 0) break block54;
                                                                                                    var39_19 = new JSONObject(this.currentBorderRadius);
                                                                                                    var41_20 = var39_19.has("0") != false ? var39_19.getInt("0") : 0;
                                                                                                    var42_22 = var39_19.has("1") != false ? (var94_21 = var39_19.getInt("1")) : 1;
                                                                                                    if (var42_22 != 0) ** GOTO lbl169
                                                                                                    var5_4.setChecked(false);
                                                                                                    var11_10.setVisibility(0);
                                                                                                    var6_5.setVisibility(8);
                                                                                                    var10_9.setVisibility(0);
                                                                                                    var47_23 = var39_19.has("2");
                                                                                                    if (!var47_23) break block36;
                                                                                                    var48_24 = var39_19.getInt("2");
                                                                                                    break block37;
                                                                                                }
                                                                                                var48_24 = 0;
                                                                                            }
                                                                                            var49_25 = var39_19.has("3");
                                                                                            if (!var49_25) break block38;
                                                                                            var50_26 = var39_19.getInt("3");
                                                                                            break block39;
                                                                                        }
                                                                                        var50_26 = 0;
                                                                                    }
                                                                                    var51_27 = var39_19.has("4");
                                                                                    if (!var51_27) break block40;
                                                                                    var52_28 = var39_19.getInt("4");
                                                                                    break block41;
                                                                                }
                                                                                var52_28 = 0;
                                                                            }
                                                                            var53_29 = var39_19.has("5");
                                                                            if (!var53_29) break block42;
                                                                            var54_30 = var39_19.getInt("5");
                                                                            break block43;
                                                                        }
                                                                        var54_30 = 0;
                                                                    }
                                                                    var55_31 = var39_19.has("7");
                                                                    if (!var55_31) break block44;
                                                                    var56_32 = var39_19.getInt("7");
                                                                    break block45;
                                                                }
                                                                var56_32 = 0;
                                                            }
                                                            var57_33 = var39_19.has("6");
                                                            if (!var57_33) break block46;
                                                            var58_34 = var39_19.getInt("6");
                                                            break block47;
                                                        }
                                                        var58_34 = 0;
                                                    }
                                                    var59_35 = var39_19.has("9");
                                                    if (!var59_35) break block48;
                                                    var60_36 = var39_19.getInt("9");
                                                    break block49;
                                                }
                                                var60_36 = 0;
                                            }
                                            var61_37 = var39_19.has("8");
                                            if (!var61_37) break block50;
                                            var62_38 = var39_19.getInt("8");
                                            break block51;
                                        }
                                        var62_38 = 0;
                                    }
                                    var63_39 = new StringBuilder();
                                    var63_39.append(var50_26);
                                    var63_39.append("");
                                    var66_40 = var63_39.toString();
                                    var22_41 = var13_12;
                                    var22_41.setText((CharSequence)var66_40);
                                    var67_42 = new StringBuilder();
                                    var67_42.append(var48_24);
                                    var67_42.append("");
                                    var70_43 = var67_42.toString();
                                    var21_44 = var12_11;
                                    try {
                                        var21_44.setText((CharSequence)var70_43);
                                        var71_45 = new StringBuilder();
                                        var71_45.append(var52_28);
                                        var71_45.append("");
                                        var74_46 = var71_45.toString();
                                        var23_47 = var14_13;
                                    }
                                    catch (JSONException var40_72) {}
                                    try {
                                        var23_47.setText((CharSequence)var74_46);
                                        var75_48 = new StringBuilder();
                                        var75_48.append(var54_30);
                                        var75_48.append("");
                                        var78_49 = var75_48.toString();
                                        var24_50 = var15_14;
                                    }
                                    catch (JSONException var40_71) {}
                                    try {
                                        var24_50.setText((CharSequence)var78_49);
                                        var79_51 = new StringBuilder();
                                        var79_51.append(var56_32);
                                        var79_51.append("");
                                        var82_52 = var79_51.toString();
                                        var26_53 = var17_16;
                                    }
                                    catch (JSONException var40_70) {}
                                    var26_53.setText((CharSequence)var82_52);
                                    var83_54 = new StringBuilder();
                                    var83_54.append(var58_34);
                                    var83_54.append("");
                                    var86_55 = var83_54.toString();
                                    var25_56 = var16_15;
                                    try {
                                        var25_56.setText((CharSequence)var86_55);
                                        var87_57 = new StringBuilder();
                                        var87_57.append(var62_38);
                                        var87_57.append("");
                                        var18_17.setText((CharSequence)var87_57.toString());
                                        var90_58 = new StringBuilder();
                                        var90_58.append(var60_36);
                                        var90_58.append("");
                                        var93_59 = var90_58.toString();
                                        var27_60 = var19_18;
                                    }
                                    catch (JSONException var40_68) {}
                                    var27_60.setText((CharSequence)var93_59);
                                    var20_61 = var8_7;
                                    break block52;
lbl169: // 1 sources:
                                    var21_44 = var12_11;
                                    var22_41 = var13_12;
                                    var23_47 = var14_13;
                                    var24_50 = var15_14;
                                    var25_56 = var16_15;
                                    var26_53 = var17_16;
                                    var27_60 = var19_18;
                                    var43_62 = new StringBuilder();
                                    var43_62.append(var41_20);
                                    var43_62.append("");
                                    var46_63 = var43_62.toString();
                                    var20_61 = var8_7;
                                    try {
                                        var20_61.setText((CharSequence)var46_63);
                                        break block52;
                                    }
                                    catch (JSONException var40_64) {
                                        break block53;
                                    }
                                    catch (JSONException var40_65) {}
                                    ** GOTO lbl-1000
                                    catch (JSONException var40_67) {
                                        var20_61 = var8_7;
                                        var21_44 = var12_11;
                                        var22_41 = var13_12;
                                        var23_47 = var14_13;
                                        var24_50 = var15_14;
                                        var25_56 = var16_15;
                                        var26_53 = var17_16;
                                        var27_60 = var19_18;
                                    }
                                    break block53;
                                }
                                var20_61 = var8_7;
                                var21_44 = var12_11;
                                var22_41 = var13_12;
                                var23_47 = var14_13;
                                var24_50 = var15_14;
                                var25_56 = var16_15;
                                var26_53 = var17_16;
                                var27_60 = var19_18;
                                break block52;
                                break block55;
                                catch (JSONException var40_69) {
                                    var25_56 = var16_15;
                                }
                                break block55;
                                break block56;
                                break block57;
                                break block58;
                                catch (JSONException var40_73) {
                                    var21_44 = var12_11;
                                }
                                break block58;
                                catch (JSONException var40_74) {
                                    var21_44 = var12_11;
                                    var22_41 = var13_12;
                                }
                            }
                            var23_47 = var14_13;
                        }
                        var24_50 = var15_14;
                    }
                    var25_56 = var16_15;
                    var26_53 = var17_16;
                }
                var27_60 = var19_18;
lbl-1000: // 2 sources:
                {
                    var20_61 = var8_7;
                }
            }
            var40_66.printStackTrace();
        }
        var28_75 = var25_56;
        var29_76 = var26_53;
        var30_77 = var24_50;
        var31_78 = var23_47;
        var32_79 = var21_44;
        var33_80 = var22_41;
        var34_81 = var20_61;
        var35_82 = var20_61;
        var36_83 = var27_60;
        var37_84 = new CompoundButton.OnCheckedChangeListener(this, var5_4, var6_5, var10_9, var11_10, var34_81, var32_79, var30_77, var33_80, var31_78, var29_76, var28_75, var18_17, var36_83){
            final /* synthetic */ BorderProperties this$0;
            final /* synthetic */ CheckBox val$cbRadiusForAll;
            final /* synthetic */ EditText val$etBLBottom;
            final /* synthetic */ EditText val$etBLLeft;
            final /* synthetic */ EditText val$etBRBottom;
            final /* synthetic */ EditText val$etBRRight;
            final /* synthetic */ EditText val$etRadius;
            final /* synthetic */ EditText val$etTLLeft;
            final /* synthetic */ EditText val$etTLTop;
            final /* synthetic */ EditText val$etTRRight;
            final /* synthetic */ EditText val$etTRTop;
            final /* synthetic */ TableLayout val$lloutMultipleRadius;
            final /* synthetic */ LinearLayout val$lloutSingleRadius;
            final /* synthetic */ TextView val$txtValuesinPX;
            {
                this.this$0 = borderProperties;
                this.val$cbRadiusForAll = checkBox;
                this.val$lloutSingleRadius = linearLayout;
                this.val$lloutMultipleRadius = tableLayout;
                this.val$txtValuesinPX = textView;
                this.val$etRadius = editText;
                this.val$etTLTop = editText2;
                this.val$etTRRight = editText3;
                this.val$etTLLeft = editText4;
                this.val$etTRTop = editText5;
                this.val$etBLLeft = editText6;
                this.val$etBLBottom = editText7;
                this.val$etBRBottom = editText8;
                this.val$etBRRight = editText9;
            }

            public void onCheckedChanged(CompoundButton compoundButton, boolean bl) {
                if (this.val$cbRadiusForAll.isChecked()) {
                    this.val$lloutSingleRadius.setVisibility(0);
                    this.val$lloutMultipleRadius.setVisibility(8);
                    this.val$txtValuesinPX.setVisibility(8);
                    return;
                }
                this.val$lloutSingleRadius.setVisibility(8);
                this.val$lloutMultipleRadius.setVisibility(0);
                this.val$txtValuesinPX.setVisibility(0);
                if (this.this$0.currentBorderRadius.trim().length() == 0) {
                    int n = mate.bluetoothprint.helpers.MyHelper.getValueInteger(this.val$etRadius.getText().toString());
                    EditText editText = this.val$etTLTop;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(n);
                    stringBuilder.append("");
                    editText.setText((CharSequence)stringBuilder.toString());
                    EditText editText2 = this.val$etTRRight;
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(n);
                    stringBuilder2.append("");
                    editText2.setText((CharSequence)stringBuilder2.toString());
                    EditText editText3 = this.val$etTLLeft;
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append(n);
                    stringBuilder3.append("");
                    editText3.setText((CharSequence)stringBuilder3.toString());
                    EditText editText4 = this.val$etTRTop;
                    StringBuilder stringBuilder4 = new StringBuilder();
                    stringBuilder4.append(n);
                    stringBuilder4.append("");
                    editText4.setText((CharSequence)stringBuilder4.toString());
                    EditText editText5 = this.val$etBLLeft;
                    StringBuilder stringBuilder5 = new StringBuilder();
                    stringBuilder5.append(n);
                    stringBuilder5.append("");
                    editText5.setText((CharSequence)stringBuilder5.toString());
                    EditText editText6 = this.val$etBLBottom;
                    StringBuilder stringBuilder6 = new StringBuilder();
                    stringBuilder6.append(n);
                    stringBuilder6.append("");
                    editText6.setText((CharSequence)stringBuilder6.toString());
                    EditText editText7 = this.val$etBRBottom;
                    StringBuilder stringBuilder7 = new StringBuilder();
                    stringBuilder7.append(n);
                    stringBuilder7.append("");
                    editText7.setText((CharSequence)stringBuilder7.toString());
                    EditText editText8 = this.val$etBRRight;
                    StringBuilder stringBuilder8 = new StringBuilder();
                    stringBuilder8.append(n);
                    stringBuilder8.append("");
                    editText8.setText((CharSequence)stringBuilder8.toString());
                }
            }
        };
        var5_4.setOnCheckedChangeListener(var37_84);
        var7_6.setOnClickListener(new View.OnClickListener(this, var35_82){
            final /* synthetic */ BorderProperties this$0;
            final /* synthetic */ EditText val$etRadius;
            {
                this.this$0 = borderProperties;
                this.val$etRadius = editText;
            }

            public void onClick(View view) {
                int n = mate.bluetoothprint.helpers.MyHelper.getValueInteger(this.val$etRadius.getText().toString());
                if (n > 0) {
                    EditText editText = this.val$etRadius;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(n - 1);
                    stringBuilder.append("");
                    editText.setText((CharSequence)stringBuilder.toString());
                }
            }
        });
        var9_8.setOnClickListener(new View.OnClickListener(this, var35_82){
            final /* synthetic */ BorderProperties this$0;
            final /* synthetic */ EditText val$etRadius;
            {
                this.this$0 = borderProperties;
                this.val$etRadius = editText;
            }

            public void onClick(View view) {
                int n = mate.bluetoothprint.helpers.MyHelper.getValueInteger(this.val$etRadius.getText().toString());
                if (n < 200) {
                    EditText editText = this.val$etRadius;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(n + 1);
                    stringBuilder.append("");
                    editText.setText((CharSequence)stringBuilder.toString());
                }
            }
        });
        var3_2.setOnClickListener(new View.OnClickListener(this, var1_1){
            final /* synthetic */ BorderProperties this$0;
            final /* synthetic */ Dialog val$dialog;
            {
                this.this$0 = borderProperties;
                this.val$dialog = dialog;
            }

            public void onClick(View view) {
                this.val$dialog.dismiss();
            }
        });
        var38_85 = new View.OnClickListener(this, var1_1, var5_4, var35_82, var32_79, var33_80, var31_78, var30_77, var29_76, var28_75, var18_17, var36_83){
            final /* synthetic */ BorderProperties this$0;
            final /* synthetic */ CheckBox val$cbRadiusForAll;
            final /* synthetic */ Dialog val$dialog;
            final /* synthetic */ EditText val$etBLBottom;
            final /* synthetic */ EditText val$etBLLeft;
            final /* synthetic */ EditText val$etBRBottom;
            final /* synthetic */ EditText val$etBRRight;
            final /* synthetic */ EditText val$etRadius;
            final /* synthetic */ EditText val$etTLLeft;
            final /* synthetic */ EditText val$etTLTop;
            final /* synthetic */ EditText val$etTRRight;
            final /* synthetic */ EditText val$etTRTop;
            {
                this.this$0 = borderProperties;
                this.val$dialog = dialog;
                this.val$cbRadiusForAll = checkBox;
                this.val$etRadius = editText;
                this.val$etTLTop = editText2;
                this.val$etTLLeft = editText3;
                this.val$etTRTop = editText4;
                this.val$etTRRight = editText5;
                this.val$etBLLeft = editText6;
                this.val$etBLBottom = editText7;
                this.val$etBRBottom = editText8;
                this.val$etBRRight = editText9;
            }

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            public void onClick(View view) {
                this.val$dialog.dismiss();
                try {
                    JSONObject jSONObject = new JSONObject();
                    boolean bl = this.val$cbRadiusForAll.isChecked();
                    if (bl) {
                        jSONObject.put("0", mate.bluetoothprint.helpers.MyHelper.getValueInteger(this.val$etRadius.getText().toString()));
                        jSONObject.put("1", 1);
                        this.this$0.currentBorderRadius = jSONObject.toString();
                    } else {
                        int n = mate.bluetoothprint.helpers.MyHelper.getValueInteger(this.val$etTLTop.getText().toString());
                        int n2 = mate.bluetoothprint.helpers.MyHelper.getValueInteger(this.val$etTLLeft.getText().toString());
                        int n3 = mate.bluetoothprint.helpers.MyHelper.getValueInteger(this.val$etTRTop.getText().toString());
                        int n4 = mate.bluetoothprint.helpers.MyHelper.getValueInteger(this.val$etTRRight.getText().toString());
                        int n5 = mate.bluetoothprint.helpers.MyHelper.getValueInteger(this.val$etBLLeft.getText().toString());
                        int n6 = mate.bluetoothprint.helpers.MyHelper.getValueInteger(this.val$etBLBottom.getText().toString());
                        int n7 = mate.bluetoothprint.helpers.MyHelper.getValueInteger(this.val$etBRBottom.getText().toString());
                        int n8 = mate.bluetoothprint.helpers.MyHelper.getValueInteger(this.val$etBRRight.getText().toString());
                        jSONObject.put("0", 0);
                        jSONObject.put("1", 0);
                        jSONObject.put("2", n);
                        jSONObject.put("3", n2);
                        jSONObject.put("4", n3);
                        jSONObject.put("5", n4);
                        jSONObject.put("6", n6);
                        jSONObject.put("7", n5);
                        jSONObject.put("8", n7);
                        jSONObject.put("9", n8);
                        this.this$0.currentBorderRadius = jSONObject.toString();
                    }
                    if (this.this$0.adapter == null) return;
                    this.this$0.adapter.changeBorderRadius(this.this$0.currentBorderRadius);
                    return;
                }
                catch (JSONException jSONException) {
                    jSONException.printStackTrace();
                }
            }
        };
        var4_3.setOnClickListener(var38_85);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void checkPreviousSettings() {
        int n;
        CheckBox checkBox;
        block8 : {
            block7 : {
                block6 : {
                    Intent intent = this.getIntent();
                    if (intent != null && intent.hasExtra("properties")) {
                        try {
                            JSONObject jSONObject = new JSONObject(intent.getStringExtra("properties"));
                            if (jSONObject.has("1")) {
                                this.currentThickness = jSONObject.getInt("1");
                            }
                            if (jSONObject.has("3")) {
                                this.currentBorderRadius = jSONObject.getString("3");
                            }
                            if (jSONObject.has("4")) {
                                this.currentPadding = jSONObject.getString("4");
                            }
                            if (!jSONObject.has("5")) break block6;
                            this.wrapContent = jSONObject.getInt("5");
                            checkBox = this.cbWrapContent;
                            int n2 = this.wrapContent;
                            n = 1;
                            if (n2 != n) break block7;
                            break block8;
                        }
                        catch (JSONException jSONException) {
                            jSONException.printStackTrace();
                        }
                    }
                }
                return;
            }
            n = 0;
        }
        checkBox.setChecked((boolean)n);
    }

    private void loadBorders() {
        if (this.adapter == null) {
            BorderSelectAdapter borderSelectAdapter;
            this.myBorders.clear();
            this.addPredefinedBorders();
            this.checkPreviousSettings();
            this.adapter = borderSelectAdapter = new BorderSelectAdapter((Activity)this, (Context)this, this.myBorders, this.currentThickness, this.currentBorderRadius, this.currentPadding, this.wrapContent, this);
            this.myList.setLayoutManager((RecyclerView.LayoutManager)new LinearLayoutManager((Context)this));
            this.myList.setHasFixedSize(true);
            this.myList.setAdapter((RecyclerView.Adapter)this.adapter);
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private void padding() {
        block24 : {
            block25 : {
                block26 : {
                    block23 : {
                        block22 : {
                            block21 : {
                                block20 : {
                                    block19 : {
                                        block18 : {
                                            block17 : {
                                                block16 : {
                                                    var1_1 = new Dialog((Context)this);
                                                    var1_1.getWindow().requestFeature(1);
                                                    var1_1.getWindow().setBackgroundDrawable((Drawable)new ColorDrawable(0));
                                                    var1_1.setContentView(2131558620);
                                                    var1_1.show();
                                                    var3_2 = (TextView)var1_1.findViewById(2131362886);
                                                    var4_3 = (AppCompatImageView)var1_1.findViewById(2131362269);
                                                    var5_4 = (AppCompatImageView)var1_1.findViewById(2131362278);
                                                    var6_5 = (CheckBox)var1_1.findViewById(2131362031);
                                                    var7_6 = (LinearLayout)var1_1.findViewById(2131362385);
                                                    var8_7 = (AppCompatImageButton)var1_1.findViewById(2131362296);
                                                    var9_8 = (EditText)var1_1.findViewById(2131362152);
                                                    var10_9 = (AppCompatImageButton)var1_1.findViewById(2131362301);
                                                    var11_10 = (TableLayout)var1_1.findViewById(2131362793);
                                                    var12_11 = (TextView)var1_1.findViewById(2131362889);
                                                    var13_12 = (EditText)var1_1.findViewById(2131362145);
                                                    var14_13 = (EditText)var1_1.findViewById(2131362159);
                                                    var15_14 = (EditText)var1_1.findViewById(2131362149);
                                                    var16_15 = (EditText)var1_1.findViewById(2131362128);
                                                    var3_2.setText((CharSequence)this.getString(2131820969));
                                                    var6_5.setChecked(true);
                                                    var12_11.setVisibility(8);
                                                    var7_6.setVisibility(0);
                                                    var11_10.setVisibility(8);
                                                    if (this.currentPadding.trim().length() == 0) break block26;
                                                    var22_16 = new JSONObject(this.currentPadding);
                                                    var24_17 = var22_16.has("0") != false ? var22_16.getInt("0") : 0;
                                                    var25_19 = var22_16.has("1") != false ? (var51_18 = var22_16.getInt("1")) : 1;
                                                    if (var25_19 != 0) ** GOTO lbl93
                                                    var6_5.setChecked(false);
                                                    var12_11.setVisibility(0);
                                                    var7_6.setVisibility(8);
                                                    var11_10.setVisibility(0);
                                                    var30_20 = var22_16.has("2");
                                                    if (!var30_20) break block16;
                                                    var31_21 = var22_16.getInt("2");
                                                    break block17;
                                                }
                                                var31_21 = 0;
                                            }
                                            var32_22 = var22_16.has("3");
                                            if (!var32_22) break block18;
                                            var33_23 = var22_16.getInt("3");
                                            break block19;
                                        }
                                        var33_23 = 0;
                                    }
                                    var34_24 = var22_16.has("4");
                                    if (!var34_24) break block20;
                                    var35_25 = var22_16.getInt("4");
                                    break block21;
                                }
                                var35_25 = 0;
                            }
                            var36_26 = var22_16.has("5");
                            if (!var36_26) break block22;
                            var37_27 = var22_16.getInt("5");
                            break block23;
                        }
                        var37_27 = 0;
                    }
                    var38_28 = new StringBuilder();
                    var38_28.append(var31_21);
                    var38_28.append("");
                    var13_12.setText((CharSequence)var38_28.toString());
                    var41_29 = new StringBuilder();
                    var41_29.append(var33_23);
                    var41_29.append("");
                    var15_14.setText((CharSequence)var41_29.toString());
                    var44_30 = new StringBuilder();
                    var44_30.append(var35_25);
                    var44_30.append("");
                    var47_31 = var44_30.toString();
                    var18_32 = var14_13;
                    var18_32.setText((CharSequence)var47_31);
                    var48_33 = new StringBuilder();
                    var48_33.append(var37_27);
                    var48_33.append("");
                    var16_15.setText((CharSequence)var48_33.toString());
                    var17_34 = var9_8;
                    break block24;
lbl93: // 1 sources:
                    var18_32 = var14_13;
                    var26_35 = new StringBuilder();
                    var26_35.append(var24_17);
                    var26_35.append("");
                    var29_36 = var26_35.toString();
                    var17_34 = var9_8;
                    try {
                        var17_34.setText((CharSequence)var29_36);
                        break block24;
                    }
                    catch (JSONException var23_37) {
                        break block25;
                    }
                    catch (JSONException var23_38) {}
                    ** GOTO lbl-1000
                    catch (JSONException var23_40) {
                        var17_34 = var9_8;
                        var18_32 = var14_13;
                    }
                    break block25;
                }
                var17_34 = var9_8;
                var18_32 = var14_13;
                break block24;
                catch (JSONException var23_41) {
                    var18_32 = var14_13;
                }
lbl-1000: // 2 sources:
                {
                    var17_34 = var9_8;
                }
            }
            var23_39.printStackTrace();
        }
        var19_42 = var17_34;
        var20_43 = new CompoundButton.OnCheckedChangeListener(this, var6_5, var7_6, var11_10, var12_11, var19_42, var16_15, var15_14, var13_12, var18_32){
            final /* synthetic */ BorderProperties this$0;
            final /* synthetic */ CheckBox val$cbSameForAll;
            final /* synthetic */ EditText val$etBottom;
            final /* synthetic */ EditText val$etLeft;
            final /* synthetic */ EditText val$etRight;
            final /* synthetic */ EditText val$etSingle;
            final /* synthetic */ EditText val$etTop;
            final /* synthetic */ LinearLayout val$lloutSingle;
            final /* synthetic */ TableLayout val$tloutMultiple;
            final /* synthetic */ TextView val$txtValuesinPX;
            {
                this.this$0 = borderProperties;
                this.val$cbSameForAll = checkBox;
                this.val$lloutSingle = linearLayout;
                this.val$tloutMultiple = tableLayout;
                this.val$txtValuesinPX = textView;
                this.val$etSingle = editText;
                this.val$etBottom = editText2;
                this.val$etRight = editText3;
                this.val$etLeft = editText4;
                this.val$etTop = editText5;
            }

            public void onCheckedChanged(CompoundButton compoundButton, boolean bl) {
                if (this.val$cbSameForAll.isChecked()) {
                    this.val$lloutSingle.setVisibility(0);
                    this.val$tloutMultiple.setVisibility(8);
                    this.val$txtValuesinPX.setVisibility(8);
                    return;
                }
                this.val$lloutSingle.setVisibility(8);
                this.val$tloutMultiple.setVisibility(0);
                this.val$txtValuesinPX.setVisibility(0);
                if (this.this$0.currentPadding.trim().length() == 0) {
                    int n = mate.bluetoothprint.helpers.MyHelper.getValueInteger(this.val$etSingle.getText().toString());
                    EditText editText = this.val$etBottom;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(n);
                    stringBuilder.append("");
                    editText.setText((CharSequence)stringBuilder.toString());
                    EditText editText2 = this.val$etRight;
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(n);
                    stringBuilder2.append("");
                    editText2.setText((CharSequence)stringBuilder2.toString());
                    EditText editText3 = this.val$etLeft;
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append(n);
                    stringBuilder3.append("");
                    editText3.setText((CharSequence)stringBuilder3.toString());
                    EditText editText4 = this.val$etTop;
                    StringBuilder stringBuilder4 = new StringBuilder();
                    stringBuilder4.append(n);
                    stringBuilder4.append("");
                    editText4.setText((CharSequence)stringBuilder4.toString());
                }
            }
        };
        var6_5.setOnCheckedChangeListener(var20_43);
        var8_7.setOnClickListener(new View.OnClickListener(this, var19_42){
            final /* synthetic */ BorderProperties this$0;
            final /* synthetic */ EditText val$etSingle;
            {
                this.this$0 = borderProperties;
                this.val$etSingle = editText;
            }

            public void onClick(View view) {
                int n = mate.bluetoothprint.helpers.MyHelper.getValueInteger(this.val$etSingle.getText().toString());
                if (n > 0) {
                    EditText editText = this.val$etSingle;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(n - 1);
                    stringBuilder.append("");
                    editText.setText((CharSequence)stringBuilder.toString());
                }
            }
        });
        var10_9.setOnClickListener(new View.OnClickListener(this, var19_42){
            final /* synthetic */ BorderProperties this$0;
            final /* synthetic */ EditText val$etSingle;
            {
                this.this$0 = borderProperties;
                this.val$etSingle = editText;
            }

            public void onClick(View view) {
                int n = mate.bluetoothprint.helpers.MyHelper.getValueInteger(this.val$etSingle.getText().toString());
                if (n < 200) {
                    EditText editText = this.val$etSingle;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(n + 1);
                    stringBuilder.append("");
                    editText.setText((CharSequence)stringBuilder.toString());
                }
            }
        });
        var4_3.setOnClickListener(new View.OnClickListener(this, var1_1){
            final /* synthetic */ BorderProperties this$0;
            final /* synthetic */ Dialog val$dialog;
            {
                this.this$0 = borderProperties;
                this.val$dialog = dialog;
            }

            public void onClick(View view) {
                this.val$dialog.dismiss();
            }
        });
        var21_44 = new View.OnClickListener(this, var1_1, var6_5, var19_42, var15_14, var13_12, var18_32, var16_15){
            final /* synthetic */ BorderProperties this$0;
            final /* synthetic */ CheckBox val$cbSameForAll;
            final /* synthetic */ Dialog val$dialog;
            final /* synthetic */ EditText val$etBottom;
            final /* synthetic */ EditText val$etLeft;
            final /* synthetic */ EditText val$etRight;
            final /* synthetic */ EditText val$etSingle;
            final /* synthetic */ EditText val$etTop;
            {
                this.this$0 = borderProperties;
                this.val$dialog = dialog;
                this.val$cbSameForAll = checkBox;
                this.val$etSingle = editText;
                this.val$etRight = editText2;
                this.val$etLeft = editText3;
                this.val$etTop = editText4;
                this.val$etBottom = editText5;
            }

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            public void onClick(View view) {
                this.val$dialog.dismiss();
                try {
                    JSONObject jSONObject = new JSONObject();
                    boolean bl = this.val$cbSameForAll.isChecked();
                    if (bl) {
                        int n = mate.bluetoothprint.helpers.MyHelper.getValueInteger(this.val$etSingle.getText().toString());
                        jSONObject.put("0", n);
                        jSONObject.put("1", 1);
                        this.this$0.currentPadding = n == 0 ? "" : jSONObject.toString();
                    } else {
                        int n = mate.bluetoothprint.helpers.MyHelper.getValueInteger(this.val$etRight.getText().toString());
                        int n2 = mate.bluetoothprint.helpers.MyHelper.getValueInteger(this.val$etLeft.getText().toString());
                        int n3 = mate.bluetoothprint.helpers.MyHelper.getValueInteger(this.val$etTop.getText().toString());
                        int n4 = mate.bluetoothprint.helpers.MyHelper.getValueInteger(this.val$etBottom.getText().toString());
                        jSONObject.put("0", 0);
                        jSONObject.put("1", 0);
                        jSONObject.put("4", n3);
                        jSONObject.put("2", n2);
                        jSONObject.put("3", n);
                        jSONObject.put("5", n4);
                        this.this$0.currentPadding = jSONObject.toString();
                    }
                    if (this.this$0.adapter == null) return;
                    this.this$0.adapter.changePadding(this.this$0.currentPadding);
                    return;
                }
                catch (JSONException jSONException) {
                    jSONException.printStackTrace();
                }
            }
        };
        var5_4.setOnClickListener(var21_44);
    }

    public void addPredefinedBorders() {
        this.myBorders.add((Object)new Borders(10, "An invisible border"));
        this.myBorders.add((Object)new Borders(1, "A dotted border"));
        this.myBorders.add((Object)new Borders(2, "A dashed border"));
        this.myBorders.add((Object)new Borders(3, "A solid border"));
        this.myBorders.add((Object)new Borders(4, "A double border"));
        this.myBorders.add((Object)new Borders(5, "A groove border"));
        this.myBorders.add((Object)new Borders(6, "A ridge border"));
        this.myBorders.add((Object)new Borders(7, "An inset border"));
        this.myBorders.add((Object)new Borders(8, "A outset border"));
        this.myBorders.add((Object)new Borders(9, "A mixed border"));
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.requestWindowFeature(1);
        pref = PreferenceManager.getDefaultSharedPreferences((Context)this);
        this.setContentView(2131558429);
        this.setFinishOnTouchOutside(false);
        this.myBorders = new ArrayList();
        this.myList = (RecyclerView)this.findViewById(2131362510);
        this.imgResize = (AppCompatImageView)this.findViewById(2131362311);
        this.imgRadius = (AppCompatImageView)this.findViewById(2131362307);
        this.lloutResize = (LinearLayout)this.findViewById(2131362383);
        this.txtProgress = (TextView)this.findViewById(2131362866);
        this.imgPadding = (AppCompatImageView)this.findViewById(2131362300);
        this.imgClose = (AppCompatImageView)this.findViewById(2131362273);
        this.cbWrapContent = (CheckBox)this.findViewById(2131362038);
        this.seekbar = (SeekBar)this.findViewById(2131362700);
        ((TextView)this.findViewById(2131361998)).setText((CharSequence)this.getString(2131821055));
        ((AppCompatImageView)this.findViewById(2131362262)).setOnClickListener(new View.OnClickListener(this){
            final /* synthetic */ BorderProperties this$0;
            {
                this.this$0 = borderProperties;
            }

            public void onClick(View view) {
                this.this$0.finish();
            }
        });
        AppCompatImageView appCompatImageView = (AppCompatImageView)this.findViewById(2131362311);
        appCompatImageView.setVisibility(0);
        appCompatImageView.setOnClickListener(new View.OnClickListener(this){
            final /* synthetic */ BorderProperties this$0;
            {
                this.this$0 = borderProperties;
            }

            public void onClick(View view) {
                this.this$0.lloutResize.setVisibility(0);
                this.this$0.seekbar.setProgress(-1 + this.this$0.currentThickness);
                TextView textView = this.this$0.txtProgress;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(this.this$0.currentThickness);
                stringBuilder.append("");
                textView.setText((CharSequence)stringBuilder.toString());
                this.this$0.seekbar.setMax(49);
            }
        });
        this.imgPadding.setOnClickListener(new View.OnClickListener(this){
            final /* synthetic */ BorderProperties this$0;
            {
                this.this$0 = borderProperties;
            }

            public void onClick(View view) {
                BorderProperties.access$000(this.this$0);
            }
        });
        this.imgRadius.setVisibility(0);
        this.imgRadius.setOnClickListener(new View.OnClickListener(this){
            final /* synthetic */ BorderProperties this$0;
            {
                this.this$0 = borderProperties;
            }

            public void onClick(View view) {
                BorderProperties.access$100(this.this$0);
            }
        });
        this.imgClose.setOnClickListener(new View.OnClickListener(this){
            final /* synthetic */ BorderProperties this$0;
            {
                this.this$0 = borderProperties;
            }

            public void onClick(View view) {
                this.this$0.lloutResize.setVisibility(8);
            }
        });
        this.seekbar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(this){
            final /* synthetic */ BorderProperties this$0;
            {
                this.this$0 = borderProperties;
            }

            public void onProgressChanged(SeekBar seekBar, int n, boolean bl) {
                BorderProperties borderProperties = this.this$0;
                borderProperties.currentThickness = n + 1;
                TextView textView = borderProperties.txtProgress;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(this.this$0.currentThickness);
                stringBuilder.append("");
                textView.setText((CharSequence)stringBuilder.toString());
            }

            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            public void onStopTrackingTouch(SeekBar seekBar) {
                this.this$0.currentThickness = 1 + seekBar.getProgress();
                if (this.this$0.adapter != null) {
                    this.this$0.adapter.changeThickness(this.this$0.currentThickness);
                }
            }
        });
        this.cbWrapContent.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this){
            final /* synthetic */ BorderProperties this$0;
            {
                this.this$0 = borderProperties;
            }

            public void onCheckedChanged(CompoundButton compoundButton, boolean bl) {
                BorderProperties borderProperties = this.this$0;
                borderProperties.wrapContent = borderProperties.cbWrapContent.isChecked() ? 1 : 0;
                if (this.this$0.adapter != null) {
                    this.this$0.adapter.changeWrapContent(this.this$0.wrapContent);
                }
            }
        });
        this.loadBorders();
    }

    @Override
    public void selected(int n) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("0", n);
            jSONObject.put("1", this.currentThickness);
            jSONObject.put("3", (Object)this.currentBorderRadius);
            jSONObject.put("4", (Object)this.currentPadding);
            jSONObject.put("5", this.wrapContent);
            String string2 = jSONObject.toString();
            Intent intent = new Intent();
            intent.putExtra("properties", string2);
            this.setResult(-1, intent);
            this.finish();
            return;
        }
        catch (JSONException jSONException) {
            jSONException.printStackTrace();
            return;
        }
    }
}


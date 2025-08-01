/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.SharedPreferences
 *  android.preference.PreferenceManager
 *  android.util.Log
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.ArrayList
 */
package mate.bluetoothprint.background;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.util.Log;
import java.util.ArrayList;

public class PlainPrintFields {
    private static SharedPreferences pref;
    int columnsCount = 1;
    String content = "";
    Context context;
    int dbColIndex = 0;
    boolean dbColIndexExists = false;
    int equalCharacters = 1;
    boolean lastColumnRightAligned = false;
    int leftHalfMaxChars = 25;
    int maxChars = 50;
    int maxColumnsPerRow = 1;
    int minCharsPerFieldEntry = 8;
    int noOfRows = 1;
    int rightHalfMaxChars = 25;
    String space = " ";

    public PlainPrintFields(Context context, int n) {
        pref = PreferenceManager.getDefaultSharedPreferences((Context)context);
        int n2 = pref.getInt("pwidth", 48);
        this.context = context;
        this.minCharsPerFieldEntry = n;
        this.maxChars = n2 * 67 / 100;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.maxChars);
        stringBuilder.append(" maxChars");
        Log.v((String)"ppp", (String)stringBuilder.toString());
        int n3 = this.maxChars;
        if (n3 > 0) {
            if (n3 % 2 == 0) {
                this.leftHalfMaxChars = n3 / 2;
                this.rightHalfMaxChars = n3 / 2;
            } else {
                this.leftHalfMaxChars = (n3 - 1) / 2;
                this.rightHalfMaxChars = n3 - this.leftHalfMaxChars;
            }
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(this.maxChars);
        stringBuilder2.append(" minCharsPerFieldEntry ");
        stringBuilder2.append(this.minCharsPerFieldEntry);
        stringBuilder2.append(" paperWidth ");
        stringBuilder2.append(n2);
        stringBuilder2.append(" leftHalfMaxChars ");
        stringBuilder2.append(this.leftHalfMaxChars);
        stringBuilder2.append(" rightHalfMaxChars ");
        stringBuilder2.append(this.rightHalfMaxChars);
        Log.v((String)"plaintext maxChars ", (String)stringBuilder2.toString());
    }

    private void addWhiteSpaces(int n) {
        for (int i = 0; i < n; ++i) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.content);
            stringBuilder.append(this.space);
            this.content = stringBuilder.toString();
        }
    }

    public void addItemTiles(ArrayList<String> arrayList) {
        block43 : {
            int n;
            block44 : {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(arrayList.size());
                stringBuilder.append(" ");
                stringBuilder.append(this.columnsCount);
                Log.v((String)"addItemTiles", (String)stringBuilder.toString());
                int n2 = arrayList.size();
                int n3 = this.columnsCount;
                if (n2 < n3) break block43;
                if (this.noOfRows == 1 && n3 > 1) {
                    this.addItemTilesSingleLine(arrayList);
                    return;
                }
                if (this.noOfRows != 1) break block44;
                int n4 = this.columnsCount;
                if (n4 != 1) break block44;
                for (int i = 0; i < arrayList.size(); ++i) {
                    this.addTextLeftAlign((String)arrayList.get(i), true);
                }
                break block43;
            }
            if ((n = this.noOfRows) == 2) {
                int n5;
                Log.v((String)"noofrows 2", (String)"PPP");
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                if (this.dbColIndexExists) {
                    int n6;
                    if (this.dbColIndex < this.maxColumnsPerRow - 1) {
                        int n7;
                        for (int i = 0; i < (n7 = this.maxColumnsPerRow) - 1; ++i) {
                            arrayList2.add(arrayList.get(i));
                        }
                        for (int i = n7 - 1; i < this.columnsCount; ++i) {
                            arrayList3.add(arrayList.get(i));
                        }
                        for (int i = 0; i < arrayList2.size(); ++i) {
                            Log.v((String)"noofrows 2 lst 1 dc", (String)((String)arrayList2.get(i)));
                        }
                        for (int i = 0; i < arrayList3.size(); ++i) {
                            Log.v((String)"noofrows 2 lst 2 dc", (String)((String)arrayList3.get(i)));
                        }
                        boolean bl = this.lastColumnRightAligned;
                        this.lastColumnRightAligned = false;
                        this.addItemTilesSingleLine((ArrayList<String>)arrayList2);
                        this.lastColumnRightAligned = bl;
                        this.addNewLine();
                        this.dbColIndex = 1000;
                        this.addItemTilesSingleLine((ArrayList<String>)arrayList3);
                        return;
                    }
                    for (int i = 0; i < (n6 = this.maxColumnsPerRow); ++i) {
                        arrayList2.add(arrayList.get(i));
                    }
                    while (n6 < this.columnsCount) {
                        arrayList3.add(arrayList.get(n6));
                        ++n6;
                    }
                    for (int i = 0; i < arrayList2.size(); ++i) {
                        Log.v((String)"noofrows 2 lst 1", (String)((String)arrayList2.get(i)));
                    }
                    for (int i = 0; i < arrayList3.size(); ++i) {
                        Log.v((String)"noofrows 2 lst 2", (String)((String)arrayList3.get(i)));
                    }
                    boolean bl = this.lastColumnRightAligned;
                    this.lastColumnRightAligned = false;
                    int n8 = this.dbColIndex;
                    this.dbColIndex = 1000;
                    this.addItemTilesSingleLine((ArrayList<String>)arrayList2);
                    this.lastColumnRightAligned = bl;
                    this.addNewLine();
                    this.dbColIndex = n8 - arrayList2.size();
                    this.addItemTilesSingleLine((ArrayList<String>)arrayList3);
                    return;
                }
                for (int i = 0; i < (n5 = this.maxColumnsPerRow); ++i) {
                    arrayList2.add(arrayList.get(i));
                }
                while (n5 < this.columnsCount) {
                    arrayList3.add(arrayList.get(n5));
                    ++n5;
                }
                boolean bl = this.lastColumnRightAligned;
                this.lastColumnRightAligned = false;
                this.addItemTilesSingleLine((ArrayList<String>)arrayList2);
                this.lastColumnRightAligned = bl;
                this.addNewLine();
                this.addItemTilesSingleLine((ArrayList<String>)arrayList3);
                return;
            }
            if (n != 3) break block43;
            Log.v((String)"noofrows 3", (String)"PPP");
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = new ArrayList();
            ArrayList arrayList6 = new ArrayList();
            int n9 = this.dbColIndex;
            int n10 = this.maxColumnsPerRow;
            if (n9 == n10 - 1 || n9 == n10 * 2 - 1) {
                this.dbColIndexExists = false;
            }
            if (this.dbColIndexExists) {
                int n11 = this.dbColIndex;
                int n12 = this.maxColumnsPerRow;
                if (n11 < n12 - 1) {
                    int n13;
                    int n14;
                    for (int i = 0; i < (n13 = this.maxColumnsPerRow) - 1; ++i) {
                        arrayList4.add(arrayList.get(i));
                    }
                    for (int i = n13 - 1; i < (n14 = this.maxColumnsPerRow) * 2 - 1; ++i) {
                        arrayList5.add(arrayList.get(i));
                    }
                    for (int i = n14 * 2 - 1; i < this.columnsCount; ++i) {
                        arrayList6.add(arrayList.get(i));
                    }
                    boolean bl = this.lastColumnRightAligned;
                    this.lastColumnRightAligned = false;
                    this.addItemTilesSingleLine((ArrayList<String>)arrayList4);
                    this.addNewLine();
                    this.dbColIndex = 1000;
                    this.addItemTilesSingleLine((ArrayList<String>)arrayList5);
                    this.lastColumnRightAligned = bl;
                    this.addNewLine();
                    this.addItemTilesSingleLine((ArrayList<String>)arrayList6);
                } else if (n11 == n12 - 1) {
                    int n15;
                    int n16;
                    for (int i = 0; i < (n15 = this.maxColumnsPerRow) - 1; ++i) {
                        arrayList4.add(arrayList.get(i));
                    }
                    for (int i = n15 - 1; i < (n16 = this.maxColumnsPerRow) * 2 - 1; ++i) {
                        arrayList5.add(arrayList.get(i));
                    }
                    for (int i = n16 * 2 - 1; i < this.columnsCount; ++i) {
                        arrayList6.add(arrayList.get(i));
                    }
                    boolean bl = this.lastColumnRightAligned;
                    this.lastColumnRightAligned = false;
                    this.addItemTilesSingleLine((ArrayList<String>)arrayList4);
                    this.addNewLine();
                    this.dbColIndex = 1000;
                    this.addItemTilesSingleLine((ArrayList<String>)arrayList5);
                    this.lastColumnRightAligned = bl;
                    this.addNewLine();
                    this.addItemTilesSingleLine((ArrayList<String>)arrayList6);
                } else if (n11 < n12 * 2 - 1) {
                    int n17;
                    int n18;
                    for (int i = 0; i < (n17 = this.maxColumnsPerRow); ++i) {
                        arrayList4.add(arrayList.get(i));
                    }
                    while (n17 < (n18 = this.maxColumnsPerRow) * 2 - 1) {
                        arrayList5.add(arrayList.get(n17));
                        ++n17;
                    }
                    for (int i = n18 * 2 - 1; i < this.columnsCount; ++i) {
                        arrayList6.add(arrayList.get(i));
                    }
                    int n19 = this.dbColIndex;
                    this.dbColIndex = 1000;
                    boolean bl = this.lastColumnRightAligned;
                    this.lastColumnRightAligned = false;
                    this.addItemTilesSingleLine((ArrayList<String>)arrayList4);
                    this.addNewLine();
                    this.dbColIndex = n19;
                    this.addItemTilesSingleLine((ArrayList<String>)arrayList5);
                    this.lastColumnRightAligned = bl;
                    this.addNewLine();
                    this.dbColIndex = 1000;
                    this.addItemTilesSingleLine((ArrayList<String>)arrayList6);
                } else if (n11 < this.columnsCount) {
                    int n20;
                    int n21;
                    for (int i = 0; i < (n21 = this.maxColumnsPerRow); ++i) {
                        arrayList4.add(arrayList.get(i));
                    }
                    while (n21 < (n20 = this.maxColumnsPerRow) * 2) {
                        arrayList5.add(arrayList.get(n21));
                        ++n21;
                    }
                    for (int i = n20 * 2; i < this.columnsCount; ++i) {
                        arrayList6.add(arrayList.get(i));
                    }
                    int n22 = this.dbColIndex;
                    this.dbColIndex = 1000;
                    boolean bl = this.lastColumnRightAligned;
                    this.lastColumnRightAligned = false;
                    this.addItemTilesSingleLine((ArrayList<String>)arrayList4);
                    this.addNewLine();
                    this.addItemTilesSingleLine((ArrayList<String>)arrayList5);
                    this.lastColumnRightAligned = bl;
                    this.addNewLine();
                    this.dbColIndex = n22;
                    this.addItemTilesSingleLine((ArrayList<String>)arrayList6);
                }
            } else {
                int n23;
                int n24;
                for (int i = 0; i < (n23 = this.maxColumnsPerRow); ++i) {
                    arrayList4.add(arrayList.get(i));
                }
                while (n23 < (n24 = this.maxColumnsPerRow) * 2) {
                    arrayList5.add(arrayList.get(n23));
                    ++n23;
                }
                for (int i = n24 * 2; i < this.columnsCount; ++i) {
                    arrayList6.add(arrayList.get(i));
                }
                boolean bl = this.lastColumnRightAligned;
                this.lastColumnRightAligned = false;
                this.addItemTilesSingleLine((ArrayList<String>)arrayList4);
                this.addNewLine();
                this.addItemTilesSingleLine((ArrayList<String>)arrayList5);
                this.addNewLine();
                this.lastColumnRightAligned = bl;
                this.addItemTilesSingleLine((ArrayList<String>)arrayList6);
            }
            for (int i = 0; i < arrayList4.size(); ++i) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(i);
                stringBuilder.append(" :: ");
                stringBuilder.append((String)arrayList4.get(i));
                Log.v((String)"PPP", (String)stringBuilder.toString());
            }
            int n25 = 0;
            do {
                int n26 = arrayList5.size();
                if (n25 >= n26) break;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(n25);
                stringBuilder.append(" :: ");
                stringBuilder.append((String)arrayList5.get(n25));
                Log.v((String)"PPP1", (String)stringBuilder.toString());
                ++n25;
            } while (true);
            for (int i = 0; i < arrayList6.size(); ++i) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(i);
                stringBuilder.append(" :: ");
                stringBuilder.append((String)arrayList6.get(i));
                Log.v((String)"PPP2", (String)stringBuilder.toString());
            }
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    public void addItemTilesSingleLine(ArrayList<String> var1_1) {
        block28 : {
            block29 : {
                block27 : {
                    block24 : {
                        block25 : {
                            block26 : {
                                block23 : {
                                    var2_2 = this.dbColIndexExists;
                                    var3_3 = "";
                                    if (!var2_2 || !this.lastColumnRightAligned) break block23;
                                    var41_4 = this.dbColIndex;
                                    var42_5 = -1 + var1_1.size();
                                    var43_6 = 0;
                                    if (var41_4 != var42_5) break block24;
                                    break block25;
                                }
                                if (!this.dbColIndexExists) break block26;
                                var29_21 = this.lastColumnRightAligned;
                                var30_22 = 0;
                                if (!var29_21) break block27;
                            }
                            if (this.dbColIndexExists) break block28;
                            var15_27 = this.lastColumnRightAligned;
                            var16_28 = 0;
                            if (var15_27) break block29;
                            break block28;
                        }
                        do {
                            if (var43_6 >= var1_1.size()) {
                                var60_12 = new StringBuilder();
                                var60_12.append(this.content);
                                var60_12.append(var3_3);
                                this.content = var60_12.toString();
                                return;
                            }
                            if (var43_6 == this.dbColIndex) {
                                var66_7 = var3_3.length();
                                if (var66_7 < (var67_8 = this.maxChars)) {
                                    var68_9 = var67_8 - var66_7;
                                    var69_10 = new StringBuilder();
                                    var69_10.append(var3_3);
                                    var69_10.append(this.getTextRightAligned((String)var1_1.get(var43_6), var68_9));
                                    var3_3 = var69_10.toString();
                                }
                            } else {
                                var63_11 = new StringBuilder();
                                var63_11.append(var3_3);
                                var63_11.append(this.getText((String)var1_1.get(var43_6), this.equalCharacters));
                                var3_3 = var63_11.toString();
                            }
                            ++var43_6;
                        } while (true);
                    }
                    do {
                        block30 : {
                            if (var43_6 >= var1_1.size()) {
                                var44_20 = new StringBuilder();
                                var44_20.append(this.content);
                                var44_20.append(var3_3);
                                this.content = var44_20.toString();
                                return;
                            }
                            if (var43_6 != this.dbColIndex) break block30;
                            var47_13 = new StringBuilder();
                            var47_13.append(var3_3);
                            var47_13.append(this.getText((String)var1_1.get(var43_6), 2 * this.equalCharacters));
                            var50_14 = var47_13.toString();
                            ** GOTO lbl71
                        }
                        if (var43_6 == -1 + var1_1.size()) {
                            var54_16 = var3_3.length();
                            if (var54_16 < (var55_17 = this.maxChars)) {
                                var56_18 = var55_17 - var54_16;
                                var57_19 = new StringBuilder();
                                var57_19.append(var3_3);
                                var57_19.append(this.getTextRightAligned((String)var1_1.get(var43_6), var56_18));
                                var3_3 = var57_19.toString();
                            }
                        } else {
                            var51_15 = new StringBuilder();
                            var51_15.append(var3_3);
                            var51_15.append(this.getText((String)var1_1.get(var43_6), this.equalCharacters));
                            var50_14 = var51_15.toString();
lbl71: // 2 sources:
                            var3_3 = var50_14;
                        }
                        ++var43_6;
                    } while (true);
                }
                do {
                    if (var30_22 >= var1_1.size()) {
                        var31_26 = new StringBuilder();
                        var31_26.append(this.content);
                        var31_26.append(var3_3);
                        this.content = var31_26.toString();
                        return;
                    }
                    if (var30_22 == this.dbColIndex) {
                        var34_23 = new StringBuilder();
                        var34_23.append(var3_3);
                        var34_23.append(this.getText((String)var1_1.get(var30_22), 2 * this.equalCharacters));
                        var37_24 = var34_23.toString();
                    } else {
                        var38_25 = new StringBuilder();
                        var38_25.append(var3_3);
                        var38_25.append(this.getText((String)var1_1.get(var30_22), this.equalCharacters));
                        var37_24 = var38_25.toString();
                    }
                    var3_3 = var37_24;
                    ++var30_22;
                } while (true);
            }
            do {
                if (var16_28 >= var1_1.size()) {
                    var17_34 = new StringBuilder();
                    var17_34.append(this.content);
                    var17_34.append(var3_3);
                    this.content = var17_34.toString();
                    return;
                }
                if (var16_28 == -1 + var1_1.size()) {
                    var23_30 = var3_3.length();
                    if (var23_30 < (var24_31 = this.maxChars)) {
                        var25_32 = var24_31 - var23_30;
                        var26_33 = new StringBuilder();
                        var26_33.append(var3_3);
                        var26_33.append(this.getTextRightAligned((String)var1_1.get(var16_28), var25_32));
                        var3_3 = var26_33.toString();
                    }
                } else {
                    var20_29 = new StringBuilder();
                    var20_29.append(var3_3);
                    var20_29.append(this.getText((String)var1_1.get(var16_28), this.equalCharacters));
                    var3_3 = var20_29.toString();
                }
                ++var16_28;
            } while (true);
        }
        var4_35 = 0;
        do {
            if (var4_35 >= var1_1.size()) {
                var5_39 = new StringBuilder();
                var5_39.append(this.content);
                var5_39.append(var3_3);
                this.content = var5_39.toString();
                return;
            }
            if (((String)var1_1.get(var4_35)).length() <= this.equalCharacters) {
                var8_36 = new StringBuilder();
                var8_36.append(var3_3);
                var8_36.append(this.getText((String)var1_1.get(var4_35), this.equalCharacters));
                var3_3 = var8_36.toString();
            } else {
                var11_37 = ((String)var1_1.get(var4_35)).substring(0, this.equalCharacters);
                var12_38 = new StringBuilder();
                var12_38.append(var3_3);
                var12_38.append(this.getText(var11_37, this.equalCharacters));
                var3_3 = var12_38.toString();
            }
            ++var4_35;
        } while (true);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void addLeftRightText(String string2, String string3, boolean bl) {
        int n;
        String string4 = string2.replaceAll("\n", " ");
        String string5 = string3.replaceAll("\n", " ");
        int n2 = string4.length();
        int n3 = string5.length();
        if (n2 <= 0 && n3 <= 0) return;
        if (bl) {
            this.addNewLine();
        }
        if (n2 == this.leftHalfMaxChars && n3 == this.rightHalfMaxChars) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string4);
            stringBuilder.append(string5);
            this.addTextLeftAlign(stringBuilder.toString(), false);
            return;
        }
        if (n2 == this.leftHalfMaxChars && n3 < this.rightHalfMaxChars) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string4);
            stringBuilder.append(string5);
            this.addTextLeftAlign(stringBuilder.toString(), false);
            return;
        }
        if (n2 == this.leftHalfMaxChars && n3 > (n = this.rightHalfMaxChars)) {
            String string6 = string5.substring(0, n);
            String string7 = string5.substring(this.rightHalfMaxChars);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string4);
            stringBuilder.append(string6);
            this.addTextLeftAlign(stringBuilder.toString(), false);
            if (string7.trim().length() == 0) return;
            this.addLeftRightText("", string6, true);
            return;
        }
        int n4 = this.leftHalfMaxChars;
        if (n2 < n4 && n3 == this.rightHalfMaxChars) {
            int n5 = n4 - n2;
            this.addTextLeftAlign(string4, false);
            this.addWhiteSpaces(n5);
            this.addTextLeftAlign(string5, false);
            return;
        }
        int n6 = this.leftHalfMaxChars;
        if (n2 < n6 && n3 < this.rightHalfMaxChars) {
            int n7 = n6 - n2;
            this.addTextLeftAlign(string4, false);
            this.addWhiteSpaces(n7);
            this.addTextLeftAlign(string5, false);
            return;
        }
        int n8 = this.leftHalfMaxChars;
        if (n2 < n8 && n3 > this.rightHalfMaxChars) {
            int n9 = n8 - n2;
            String string8 = "";
            for (int i = 0; i < n9; ++i) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string8);
                stringBuilder.append(" ");
                string8 = stringBuilder.toString();
            }
            String string9 = string5.substring(0, this.rightHalfMaxChars);
            String string10 = string5.substring(this.rightHalfMaxChars);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string4);
            stringBuilder.append(string8);
            this.addLeftRightText(stringBuilder.toString(), string9, false);
            if (string10.trim().length() == 0) return;
            this.addLeftRightText("", string9, true);
            return;
        }
        int n10 = this.leftHalfMaxChars;
        if (n2 > n10 && n3 == this.rightHalfMaxChars) {
            String string11 = string4.substring(0, n10);
            String string12 = string4.substring(this.leftHalfMaxChars);
            this.addLeftRightText(string11, string5, false);
            this.addLeftRightText(string12, "", true);
            return;
        }
        int n11 = this.leftHalfMaxChars;
        if (n2 > n11 && n3 < this.rightHalfMaxChars) {
            String string13 = string4.substring(0, n11);
            String string14 = string4.substring(this.leftHalfMaxChars);
            this.addLeftRightText(string13, string5, false);
            this.addLeftRightText(string14, "", true);
            return;
        }
        int n12 = this.leftHalfMaxChars;
        if (n2 <= n12 || n3 <= this.rightHalfMaxChars) return;
        String string15 = string4.substring(0, n12);
        String string16 = string4.substring(this.leftHalfMaxChars);
        String string17 = string5.substring(0, this.rightHalfMaxChars);
        String string18 = string5.substring(this.rightHalfMaxChars);
        this.addLeftRightText(string15, string17, false);
        this.addLeftRightText(string16, string18, true);
        return;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void addLeftRightTextJustified(String string2, String string3, boolean bl) {
        int n;
        String string4 = string2.replaceAll("\n", " ");
        String string5 = string3.replaceAll("\n", " ");
        int n2 = string4.length();
        int n3 = string5.length();
        if (n2 <= 0 && n3 <= 0) return;
        if (bl) {
            this.addNewLine();
        }
        if (string4.contains((CharSequence)"\n")) return;
        if (string5.contains((CharSequence)"\n")) {
            return;
        }
        int n4 = n2 + n3;
        int n5 = this.maxChars;
        if (n4 <= n5) {
            int n6 = n5 - n4;
            this.addTextLeftAlign(string4, false);
            this.addWhiteSpaces(n6);
            this.addTextLeftAlign(string5, false);
            return;
        }
        int n7 = this.leftHalfMaxChars;
        if (n2 > n7 && n3 > this.rightHalfMaxChars) {
            String string6 = string4.substring(0, n7);
            String string7 = string4.substring(this.leftHalfMaxChars);
            String string8 = string5.substring(0, this.rightHalfMaxChars);
            String string9 = string5.substring(this.rightHalfMaxChars);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string6);
            stringBuilder.append(string8);
            this.addTextLeftAlign(stringBuilder.toString(), false);
            this.addLeftRightTextJustified(string7, string9, false);
            return;
        }
        int n8 = this.leftHalfMaxChars;
        if (n2 > n8 && n3 <= this.rightHalfMaxChars) {
            String string10 = string4.substring(0, n8);
            String string11 = string4.substring(this.leftHalfMaxChars);
            this.addLeftRightTextJustified(string10, string5, false);
            this.addLeftRightTextJustified(string11, "", true);
            return;
        }
        if (n2 > this.leftHalfMaxChars || n3 <= (n = this.rightHalfMaxChars)) return;
        String string12 = string5.substring(0, n);
        String string13 = string5.substring(this.rightHalfMaxChars);
        this.addLeftRightTextJustified(string4, string12, false);
        this.addLeftRightTextJustified("", string13, false);
        return;
    }

    public void addNewLine() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.content);
        stringBuilder.append("\n");
        this.content = stringBuilder.toString();
    }

    public void addTextCenterAlign(String string2, boolean bl) {
        int n;
        if (string2 == null) {
            string2 = "";
        }
        if ((n = string2.length()) > 0) {
            if (bl) {
                this.addNewLine();
            }
            if (string2.contains((CharSequence)"\n")) {
                String[] arrstring = string2.split("\n");
                for (int i = 0; i < arrstring.length; ++i) {
                    if (arrstring[i].length() == 0) {
                        this.addNewLine();
                        continue;
                    }
                    if (i != 0) {
                        this.addNewLine();
                    }
                    this.addTextCenterAlign(arrstring[i], false);
                }
            } else {
                int n2 = this.maxChars;
                if (n == n2) {
                    this.addTextLeftAlign(string2, false);
                    return;
                }
                if (n < n2) {
                    int n3 = n2 - n;
                    if (n3 == 1) {
                        this.addTextLeftAlign(string2, false);
                        return;
                    }
                    int n4 = n3 % 2 == 0 ? n3 / 2 : (n3 - 1) / 2;
                    this.addWhiteSpaces(n4);
                    this.addTextLeftAlign(string2, false);
                    return;
                }
                if (n > n2) {
                    int n5 = string2.substring(0, n2).lastIndexOf(" ");
                    if (n5 != -1) {
                        String string3 = string2.substring(0, n5);
                        String string4 = string2.substring(n5 + 1);
                        this.addTextCenterAlign(string3, false);
                        this.addTextCenterAlign(string4, true);
                        return;
                    }
                    this.addTextLeftAlign(string2, false);
                }
            }
        }
    }

    public void addTextDoubleWidthCenterAlign(String string2, boolean bl) {
        int n;
        if (string2 == null) {
            string2 = "";
        }
        if ((n = 2 * string2.length()) > 0) {
            if (bl) {
                this.addNewLine();
            }
            if (string2.contains((CharSequence)"\n")) {
                String[] arrstring = string2.split("\n");
                for (int i = 0; i < arrstring.length; ++i) {
                    if (arrstring[i].length() == 0) {
                        this.addNewLine();
                        continue;
                    }
                    if (i != 0) {
                        this.addNewLine();
                    }
                    this.addTextDoubleWidthCenterAlign(arrstring[i], false);
                }
            } else {
                int n2 = this.maxChars;
                if (n == n2) {
                    this.addTextDoubleWidthCenterAlign(string2, false);
                    return;
                }
                if (n < n2) {
                    int n3 = n2 - n;
                    if (n3 == 1) {
                        this.addTextLeftAlign(string2, false);
                        return;
                    }
                    int n4 = n3 % 2 == 0 ? n3 / 2 : (n3 - 1) / 2;
                    this.addWhiteSpaces(n4 / 2);
                    this.addTextLeftAlign(string2, false);
                    return;
                }
                if (n > n2) {
                    int n5 = string2.substring(0, n2).lastIndexOf(" ");
                    if (n5 != -1) {
                        String string3 = string2.substring(0, n5);
                        String string4 = string2.substring(n5 + 1);
                        this.addTextDoubleWidthCenterAlign(string3, false);
                        this.addTextDoubleWidthCenterAlign(string4, true);
                        return;
                    }
                    this.addTextLeftAlign(string2, false);
                }
            }
        }
    }

    public void addTextDoubleWidthRightAlign(String string2, boolean bl) {
        int n;
        if (string2 == null) {
            string2 = "";
        }
        if ((n = 2 * string2.length()) > 0) {
            if (bl) {
                this.addNewLine();
            }
            if (string2.contains((CharSequence)"\n")) {
                String[] arrstring = string2.split("\n");
                for (int i = 0; i < arrstring.length; ++i) {
                    if (arrstring[i].length() == 0) {
                        this.addNewLine();
                        continue;
                    }
                    if (i != 0) {
                        this.addNewLine();
                    }
                    this.addTextDoubleWidthRightAlign(arrstring[i], false);
                }
            } else {
                int n2 = this.maxChars;
                if (n == n2) {
                    this.addTextDoubleWidthRightAlign(string2, false);
                    return;
                }
                if (n < n2) {
                    int n3 = n2 - n;
                    if (n3 == 1) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(" ");
                        stringBuilder.append(this.content);
                        this.content = stringBuilder.toString();
                        return;
                    }
                    int n4 = n3 % 2 == 0 ? n3 / 2 : (n3 - 1) / 2;
                    this.addWhiteSpaces(n4);
                    this.addTextLeftAlign(string2, false);
                    return;
                }
                if (n > n2) {
                    int n5 = string2.substring(0, n2).lastIndexOf(" ");
                    if (n5 != -1) {
                        String string3 = string2.substring(0, n5);
                        String string4 = string2.substring(n5 + 1);
                        this.addTextDoubleWidthRightAlign(string3, false);
                        this.addTextDoubleWidthRightAlign(string4, true);
                        return;
                    }
                    this.addTextLeftAlign(string2, false);
                }
            }
        }
    }

    public void addTextLeftAlign(String string2, boolean bl) {
        if (string2 == null) {
            string2 = "";
        }
        if (string2.length() > 0) {
            if (bl) {
                this.addNewLine();
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.content);
            stringBuilder.append(string2);
            this.content = stringBuilder.toString();
        }
    }

    public String getContent4PrintFields() {
        return this.content;
    }

    public String getDashesFullLine() {
        String string2 = "";
        for (int i = 0; i < this.maxChars; ++i) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append("-");
            string2 = stringBuilder.toString();
        }
        return string2;
    }

    public int getMaxColsPerRow() {
        return this.maxColumnsPerRow;
    }

    public int getMultiRowCount() {
        return this.noOfRows;
    }

    public String getStarsFullLine() {
        String string2 = "";
        for (int i = 0; i < this.maxChars; ++i) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append("*");
            string2 = stringBuilder.toString();
        }
        return string2;
    }

    public String getText(String string2, int n) {
        int n2 = string2.length();
        if (n2 <= n) {
            int n3 = n - string2.length();
            for (int i = 0; i < n3; ++i) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string2);
                stringBuilder.append(" ");
                string2 = stringBuilder.toString();
            }
        } else {
            string2 = string2.substring(0, n);
        }
        return string2;
    }

    public String getTextRightAligned(String string2, int n) {
        int n2 = string2.length();
        if (n2 <= n) {
            int n3 = n - string2.length();
            String string3 = "";
            for (int i = 0; i < n3; ++i) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string3);
                stringBuilder.append(" ");
                string3 = stringBuilder.toString();
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string3);
            stringBuilder.append(string2);
            return stringBuilder.toString();
        }
        return string2.substring(0, n);
    }

    public void prepareTabularForm(int n, boolean bl, int n2, boolean bl2) {
        if (n <= 15) {
            int n3;
            this.columnsCount = n;
            this.lastColumnRightAligned = bl2;
            if (bl && n2 < n) {
                this.dbColIndex = n2;
                this.dbColIndexExists = true;
                n3 = this.maxChars / (n + 1);
            } else {
                n3 = this.maxChars / n;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("columnsCount ");
            stringBuilder.append(this.columnsCount);
            stringBuilder.append(" eqCharacters ");
            stringBuilder.append(n3);
            stringBuilder.append(" minCharsPerFieldEntry ");
            stringBuilder.append(this.minCharsPerFieldEntry);
            Log.v((String)"PPP", (String)stringBuilder.toString());
            int n4 = this.minCharsPerFieldEntry;
            if (n3 >= n4) {
                this.noOfRows = 1;
                this.equalCharacters = n3;
                this.maxColumnsPerRow = this.columnsCount;
            } else {
                int n5;
                this.dbColIndexExists = false;
                this.maxColumnsPerRow = this.maxChars / n4;
                if (bl && n2 < n) {
                    n5 = 2 * this.maxColumnsPerRow - 1;
                    this.dbColIndexExists = true;
                } else {
                    n5 = 2 * this.maxColumnsPerRow;
                }
                this.equalCharacters = this.minCharsPerFieldEntry;
                int n6 = this.columnsCount;
                if (n5 >= n6) {
                    this.noOfRows = 2;
                } else {
                    this.noOfRows = 3;
                    if (bl && n2 < n) {
                        int n7 = 3 * this.maxColumnsPerRow - 1;
                        if (n7 < n6) {
                            this.columnsCount = n7;
                        }
                    } else {
                        int n8 = this.maxColumnsPerRow;
                        int n9 = n8 * 3;
                        int n10 = this.columnsCount;
                        if (n9 <= n10) {
                            n10 = n8 * 3;
                        }
                        this.columnsCount = n10;
                    }
                }
            }
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("columnsCount ");
            stringBuilder2.append(this.columnsCount);
            stringBuilder2.append(" lastColumnRightAligned ");
            stringBuilder2.append(this.lastColumnRightAligned);
            stringBuilder2.append(" noOfRows ");
            stringBuilder2.append(this.noOfRows);
            Log.v((String)"PPP", (String)stringBuilder2.toString());
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("maxColumnsPerRow ");
            stringBuilder3.append(this.maxColumnsPerRow);
            stringBuilder3.append(" dbColIndexExists ");
            stringBuilder3.append(this.dbColIndexExists);
            stringBuilder3.append(" ");
            stringBuilder3.append(this.dbColIndex);
            stringBuilder3.append(" equalCharacters ");
            stringBuilder3.append(this.equalCharacters);
            Log.v((String)"PPP", (String)stringBuilder3.toString());
        }
    }

    public void setSpace(String string2) {
        this.space = string2;
    }

    public void startAddingContent4printFields() {
        this.content = "";
    }
}


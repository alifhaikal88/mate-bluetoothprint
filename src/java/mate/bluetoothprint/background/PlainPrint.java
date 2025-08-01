/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.SharedPreferences
 *  android.preference.PreferenceManager
 *  android.util.Log
 *  java.lang.CharSequence
 *  java.lang.Double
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
import mate.bluetoothprint.constants.CodePages;
import mate.bluetoothprint.helpers.MyHelper;

public class PlainPrint {
    private static SharedPreferences pref;
    ArrayList<String> columnEntries = new ArrayList();
    int columnsCount = 0;
    String content = "";
    Context context;
    int doubleColRank = 0;
    boolean doubleColumnPresent = false;
    int equalCharacters = 10;
    String fullContent = "";
    int itemColumnCharacters = 15;
    int itemColumnRank = 0;
    boolean itemColumnsSet = false;
    boolean lastColRightAligned = false;
    int leftHalfMaxChars = 25;
    int maxChars = 32;
    int maxCharsDWidth = 16;
    int maxCharsSmall = 42;
    int maxColumnsPerRow = 2;
    int minCharsPerFieldEntry = 8;
    boolean multiRowEntries = false;
    int multiRowEntriesCount = 2;
    boolean oddColumnsEntries = false;
    int pageWidth = 53;
    int qtyColumnCharacters = 10;
    int qtyCoulmnRank = 0;
    int rateCoulmnRank = 0;
    int rightHalfMaxChars = 25;
    int serialColumnCharacters = 15;
    int serialColumnRank = 0;
    boolean showSerialNo = false;
    String space = " ";
    int tttequalCharactersNoItem = 10;

    public PlainPrint(Context context, int n) {
        pref = PreferenceManager.getDefaultSharedPreferences((Context)context);
        int n2 = pref.getInt("pwidth", 48);
        this.context = context;
        this.content = "";
        this.fullContent = "";
        this.minCharsPerFieldEntry = n;
        this.multiRowEntries = false;
        double d2 = n2;
        Double.isNaN((double)d2);
        double d3 = 0.67 * d2;
        this.maxChars = (int)d3;
        Double.isNaN((double)d2);
        this.maxCharsSmall = (int)(d2 * 0.875);
        this.maxCharsDWidth = (int)(d3 / 2.0);
        int n3 = this.maxChars;
        if (n3 > 0) {
            if (n3 % 2 == 0) {
                this.leftHalfMaxChars = n3 / 2;
                this.rightHalfMaxChars = n3 / 2;
                return;
            }
            this.leftHalfMaxChars = (n3 - 1) / 2;
            this.rightHalfMaxChars = n3 - this.leftHalfMaxChars;
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private void addItemContentSingleColumn(ArrayList<String> arrayList) {
        ArrayList arrayList2 = new ArrayList();
        String string2 = "";
        for (int i = 0; i < arrayList.size(); ++i) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append((String)arrayList.get(i));
            string2 = stringBuilder.toString();
        }
        arrayList2.clear();
        boolean bl = this.itemColumnsSet;
        boolean bl2 = this.occurenceCount(string2, this.space) != string2.length();
        if (bl & bl2) {
            String string3 = "";
            boolean bl3 = false;
            int n = 0;
            for (int i = 0; i < arrayList.size(); ++i) {
                String string4 = (String)arrayList.get(i);
                if (i > 1 && i != this.itemColumnRank && this.equalCharacters < 6) {
                    string4 = string4.replaceAll("\\.00", "");
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(i);
                stringBuilder.append(" equalCharacters ");
                stringBuilder.append(this.equalCharacters);
                Log.v((String)"pt i", (String)stringBuilder.toString());
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(" wowad item ");
                stringBuilder2.append(string4);
                Log.v((String)"pt colcm", (String)stringBuilder2.toString());
                boolean bl4 = i != this.itemColumnRank && i != this.serialColumnRank && i != this.qtyCoulmnRank && (i == this.rateCoulmnRank || i == this.columnsCount - 1) && this.lastColRightAligned;
                int n2 = this.doubleColumnPresent && i == this.itemColumnRank ? this.itemColumnCharacters : this.equalCharacters;
                if (string4.length() <= n2) {
                    Log.v((String)"pt mycol", (String)"item column1");
                    String string5 = this.getStringWhiteSpacesSingleLine(string4, n2, bl4, true);
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append(string3);
                    stringBuilder3.append(string5);
                    string3 = stringBuilder3.toString();
                    String string6 = "";
                    for (int j = 0; j < n2; ++j) {
                        StringBuilder stringBuilder4 = new StringBuilder();
                        stringBuilder4.append(string6);
                        stringBuilder4.append(this.space);
                        string6 = stringBuilder4.toString();
                    }
                    StringBuilder stringBuilder5 = new StringBuilder();
                    int n3 = n + 1;
                    stringBuilder5.append(n);
                    stringBuilder5.append(" ad");
                    Log.v((String)"pt rk", (String)stringBuilder5.toString());
                    arrayList2.add((Object)string6);
                    n = n3;
                    continue;
                }
                Log.v((String)"pt mycol", (String)"item column2");
                String string7 = string4.substring(0, n2);
                String string8 = string4.substring(n2);
                if (string7.substring(string7.length() - 1).equals((Object)" ")) {
                    StringBuilder stringBuilder6 = new StringBuilder();
                    stringBuilder6.append(string3);
                    stringBuilder6.append(string7);
                    string3 = stringBuilder6.toString();
                    arrayList2.add((Object)string8);
                } else {
                    int n4 = string7.lastIndexOf(" ");
                    if (n4 != -1) {
                        String string9 = string7.substring(0, n4);
                        StringBuilder stringBuilder7 = new StringBuilder();
                        stringBuilder7.append(string9);
                        stringBuilder7.append(" len ");
                        stringBuilder7.append(string9.length());
                        Log.v((String)"newstr", (String)stringBuilder7.toString());
                        StringBuilder stringBuilder8 = new StringBuilder();
                        stringBuilder8.append(string3);
                        stringBuilder8.append(string9);
                        string3 = stringBuilder8.toString();
                        for (int j = 0; j < n2 - string9.length(); ++j) {
                            StringBuilder stringBuilder9 = new StringBuilder();
                            stringBuilder9.append(string3);
                            stringBuilder9.append(this.space);
                            string3 = stringBuilder9.toString();
                        }
                        StringBuilder stringBuilder10 = new StringBuilder();
                        stringBuilder10.append(string7.substring(n4 + 1));
                        stringBuilder10.append(string8);
                        String string10 = stringBuilder10.toString();
                        StringBuilder stringBuilder11 = new StringBuilder();
                        int n5 = n + 1;
                        stringBuilder11.append(n);
                        stringBuilder11.append(" ad2");
                        Log.v((String)"pt rk", (String)stringBuilder11.toString());
                        arrayList2.add((Object)string10);
                        n = n5;
                    } else {
                        StringBuilder stringBuilder12 = new StringBuilder();
                        stringBuilder12.append(string3);
                        stringBuilder12.append(string7);
                        String string11 = stringBuilder12.toString();
                        arrayList2.add((Object)string8);
                        string3 = string11;
                    }
                }
                bl3 = true;
            }
            if (!string3.equals((Object)"")) {
                this.addNewLine();
                this.addText(string3);
            }
            if (bl3) {
                this.addItemContentSingleColumn((ArrayList<String>)arrayList2);
            }
        }
    }

    private void addItemTitlesSingleColumn(ArrayList<String> arrayList) {
        this.itemColumnsSet = true;
        String string2 = "";
        for (int i = 0; i < arrayList.size(); ++i) {
            Log.v((String)"plainText columns", (String)((String)arrayList.get(i)));
            boolean bl = i != this.serialColumnRank && i != this.itemColumnRank && i != this.qtyCoulmnRank && (i == this.rateCoulmnRank || i == this.columnsCount - 1) && this.lastColRightAligned;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.doubleColumnPresent);
            stringBuilder.append(" i:");
            stringBuilder.append(i);
            stringBuilder.append(" doubleColRank:");
            stringBuilder.append(this.doubleColRank);
            stringBuilder.append(" itemColumnCharacters:");
            stringBuilder.append(this.itemColumnCharacters);
            Log.v((String)"pl itcon", (String)stringBuilder.toString());
            int n = this.doubleColumnPresent && i == this.itemColumnRank ? this.itemColumnCharacters : this.equalCharacters;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("myCharsCount: ");
            stringBuilder2.append(n);
            Log.v((String)"pl itcon1", (String)stringBuilder2.toString());
            boolean bl2 = bl || i != arrayList.size() - 1;
            String string3 = this.getStringWhiteSpacesSingleLine((String)arrayList.get(i), n, bl, bl2);
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(string3.length());
            stringBuilder3.append(" len");
            Log.v((String)"pl itemTitles", (String)stringBuilder3.toString());
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append(string2);
            stringBuilder4.append(string3);
            string2 = stringBuilder4.toString();
        }
        if (!string2.equals((Object)"")) {
            this.addNewLine();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.content);
            stringBuilder.append(string2);
            this.content = stringBuilder.toString();
            StringBuilder stringBuilder5 = new StringBuilder();
            stringBuilder5.append(this.fullContent);
            stringBuilder5.append(string2);
            this.fullContent = stringBuilder5.toString();
        }
    }

    private void addWhiteSpaces(int n) {
        for (int i = 0; i < n; ++i) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.content);
            stringBuilder.append(this.space);
            this.content = stringBuilder.toString();
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(this.fullContent);
            stringBuilder2.append(this.space);
            this.fullContent = stringBuilder2.toString();
        }
    }

    private String getStringWhiteSpacesSingleLine(String string2, int n, boolean bl, boolean bl2) {
        Log.v((String)"plaintext setStringWhiteSpacesSingleLine", (String)string2);
        int n2 = string2.length();
        if (n2 == n) {
            return string2;
        }
        if (n2 < n) {
            int n3 = n - n2;
            if (bl) {
                String string3 = "";
                for (int i = 0; i < n3; ++i) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(string3);
                    stringBuilder.append(this.space);
                    string3 = stringBuilder.toString();
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string3);
                stringBuilder.append(string2);
                return stringBuilder.toString();
            }
            if (bl2) {
                for (int i = 0; i < n3; ++i) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(string2);
                    stringBuilder.append(this.space);
                    string2 = stringBuilder.toString();
                }
            }
        } else {
            string2 = string2.substring(0, n);
        }
        return string2;
    }

    public void addDashesFullLine() {
        this.addNewLine();
        for (int i = 0; i < this.maxChars; ++i) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.content);
            stringBuilder.append("-");
            this.content = stringBuilder.toString();
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(this.fullContent);
            stringBuilder2.append("-");
            this.fullContent = stringBuilder2.toString();
        }
    }

    public void addItemContent(ArrayList<String> arrayList) {
        if (this.columnsCount == 0) {
            return;
        }
        if (this.multiRowEntries) {
            int n;
            int n2 = this.multiRowEntriesCount;
            if (n2 == 2) {
                int n3 = -1 + this.maxColumnsPerRow;
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                for (int i = 0; i < n3; ++i) {
                    arrayList2.add(arrayList.get(i));
                }
                while (n3 < this.columnsCount) {
                    arrayList3.add(arrayList.get(n3));
                    ++n3;
                }
                this.addItemTitlesSingleColumn((ArrayList<String>)arrayList2);
                int n4 = this.equalCharacters;
                int n5 = this.itemColumnRank;
                int n6 = this.serialColumnRank;
                int n7 = this.qtyCoulmnRank;
                int n8 = this.rateCoulmnRank;
                this.itemColumnRank = 100;
                this.serialColumnRank = 150;
                this.qtyCoulmnRank = 140;
                this.rateCoulmnRank = 140;
                while (n < 7) {
                    int n9;
                    int n10 = arrayList3.size();
                    if (n10 * ((n9 = this.equalCharacters) + 1) <= this.maxChars) {
                        this.equalCharacters = n9 + 1;
                    }
                    ++n;
                }
                this.addItemTitlesSingleColumn((ArrayList<String>)arrayList3);
                this.itemColumnRank = n5;
                this.serialColumnRank = n6;
                this.qtyCoulmnRank = n7;
                this.rateCoulmnRank = n8;
                this.equalCharacters = n4;
                return;
            }
            if (n2 == 3) {
                int n11 = this.maxColumnsPerRow;
                int n12 = n11 - 1;
                int n13 = n11 + n12;
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                for (n = 0; n < n12; ++n) {
                    arrayList4.add(arrayList.get(n));
                }
                while (n12 < n13) {
                    arrayList5.add(arrayList.get(n12));
                    ++n12;
                }
                while (n13 < this.columnsCount) {
                    arrayList6.add(arrayList.get(n13));
                    ++n13;
                }
                this.addItemTitlesSingleColumn((ArrayList<String>)arrayList4);
                int n14 = this.equalCharacters;
                int n15 = this.itemColumnRank;
                int n16 = this.serialColumnRank;
                int n17 = this.qtyCoulmnRank;
                int n18 = this.rateCoulmnRank;
                this.itemColumnRank = 100;
                this.serialColumnRank = 150;
                this.qtyCoulmnRank = 150;
                this.rateCoulmnRank = 150;
                if (arrayList5.size() != this.maxColumnsPerRow) {
                    int n19;
                    int n20;
                    int n21;
                    int n22;
                    int n23;
                    int n24 = arrayList5.size();
                    if (n24 * ((n20 = this.equalCharacters) + 1) <= this.maxChars) {
                        this.equalCharacters = n20 + 1;
                    }
                    if ((n23 = arrayList5.size()) * ((n21 = this.equalCharacters) + 2) <= this.maxChars) {
                        this.equalCharacters = n21 + 2;
                    }
                    if ((n19 = arrayList5.size()) * ((n22 = this.equalCharacters) + 3) <= this.maxChars) {
                        this.equalCharacters = n22 + 3;
                    }
                }
                this.addItemTitlesSingleColumn((ArrayList<String>)arrayList5);
                this.equalCharacters = n14;
                if (arrayList6.size() != this.maxColumnsPerRow) {
                    int n25;
                    int n26;
                    int n27;
                    int n28;
                    int n29;
                    int n30 = arrayList6.size();
                    if (n30 * ((n28 = this.equalCharacters) + 1) <= this.maxChars) {
                        this.equalCharacters = n28 + 1;
                    }
                    if ((n25 = arrayList6.size()) * ((n27 = this.equalCharacters) + 2) <= this.maxChars) {
                        this.equalCharacters = n27 + 2;
                    }
                    if ((n29 = arrayList6.size()) * ((n26 = this.equalCharacters) + 3) <= this.maxChars) {
                        this.equalCharacters = n26 + 3;
                    }
                }
                this.addItemTitlesSingleColumn((ArrayList<String>)arrayList6);
                this.itemColumnRank = n15;
                this.serialColumnRank = n16;
                this.qtyCoulmnRank = n17;
                this.rateCoulmnRank = n18;
                this.equalCharacters = n14;
                return;
            }
        } else {
            this.addItemContentSingleColumn(arrayList);
        }
    }

    public void addItemTiles(ArrayList<String> arrayList) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(" multiRowEntries ");
        stringBuilder.append(this.multiRowEntries);
        stringBuilder.append(" multiRowEntriesCount ");
        stringBuilder.append(this.multiRowEntriesCount);
        Log.v((String)"PlainPrint addItemTiles", (String)stringBuilder.toString());
        if (this.columnsCount == 0) {
            return;
        }
        if (this.multiRowEntries) {
            int n;
            int n2 = this.multiRowEntriesCount;
            if (n2 == 2) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("equalCharacters ");
                stringBuilder2.append(this.equalCharacters);
                stringBuilder2.append(" maxColumnsPerRow ");
                stringBuilder2.append(this.maxColumnsPerRow);
                stringBuilder2.append(" itemColumnCharacters ");
                stringBuilder2.append(this.itemColumnCharacters);
                Log.v((String)"PlainPrint itemTitles", (String)stringBuilder2.toString());
                int n3 = -1 + this.maxColumnsPerRow;
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                for (int i = 0; i < n3; ++i) {
                    arrayList2.add(arrayList.get(i));
                }
                while (n3 < this.columnsCount) {
                    arrayList3.add(arrayList.get(n3));
                    ++n3;
                }
                this.addItemTitlesSingleColumn((ArrayList<String>)arrayList2);
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append(arrayList2.size());
                stringBuilder3.append("");
                Log.v((String)"plainText myList size ", (String)stringBuilder3.toString());
                int n4 = this.equalCharacters;
                int n5 = this.itemColumnRank;
                int n6 = this.serialColumnRank;
                int n7 = this.qtyCoulmnRank;
                int n8 = this.rateCoulmnRank;
                this.itemColumnRank = 100;
                this.serialColumnRank = 150;
                this.qtyCoulmnRank = 140;
                this.rateCoulmnRank = 140;
                while (n < 7) {
                    int n9;
                    int n10 = arrayList3.size();
                    if (n10 * ((n9 = this.equalCharacters) + 1) <= this.maxChars) {
                        this.equalCharacters = n9 + 1;
                    }
                    ++n;
                }
                this.addItemTitlesSingleColumn((ArrayList<String>)arrayList3);
                this.itemColumnRank = n5;
                this.serialColumnRank = n6;
                this.qtyCoulmnRank = n7;
                this.rateCoulmnRank = n8;
                this.equalCharacters = n4;
                return;
            }
            if (n2 == 3) {
                int n11 = this.maxColumnsPerRow;
                int n12 = n11 - 1;
                int n13 = n11 + n12;
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                for (n = 0; n < n12; ++n) {
                    arrayList4.add(arrayList.get(n));
                }
                while (n12 < n13) {
                    arrayList5.add(arrayList.get(n12));
                    ++n12;
                }
                while (n13 < this.columnsCount) {
                    arrayList6.add(arrayList.get(n13));
                    ++n13;
                }
                this.addItemTitlesSingleColumn((ArrayList<String>)arrayList4);
                int n14 = this.equalCharacters;
                int n15 = this.itemColumnRank;
                int n16 = this.serialColumnRank;
                int n17 = this.qtyCoulmnRank;
                int n18 = this.rateCoulmnRank;
                this.itemColumnRank = 100;
                this.serialColumnRank = 150;
                this.qtyCoulmnRank = 150;
                this.rateCoulmnRank = 150;
                if (arrayList5.size() != this.maxColumnsPerRow) {
                    int n19;
                    int n20;
                    int n21;
                    int n22;
                    int n23;
                    int n24 = arrayList5.size();
                    if (n24 * ((n22 = this.equalCharacters) + 1) <= this.maxChars) {
                        this.equalCharacters = n22 + 1;
                    }
                    if ((n21 = arrayList5.size()) * ((n19 = this.equalCharacters) + 2) <= this.maxChars) {
                        this.equalCharacters = n19 + 2;
                    }
                    if ((n23 = arrayList5.size()) * ((n20 = this.equalCharacters) + 3) <= this.maxChars) {
                        this.equalCharacters = n20 + 3;
                    }
                }
                this.addItemTitlesSingleColumn((ArrayList<String>)arrayList5);
                this.equalCharacters = n14;
                if (arrayList6.size() != this.maxColumnsPerRow) {
                    int n25;
                    int n26;
                    int n27;
                    int n28;
                    int n29;
                    int n30 = arrayList6.size();
                    if (n30 * ((n29 = this.equalCharacters) + 1) <= this.maxChars) {
                        this.equalCharacters = n29 + 1;
                    }
                    if ((n26 = arrayList6.size()) * ((n25 = this.equalCharacters) + 2) <= this.maxChars) {
                        this.equalCharacters = n25 + 2;
                    }
                    if ((n28 = arrayList6.size()) * ((n27 = this.equalCharacters) + 3) <= this.maxChars) {
                        this.equalCharacters = n27 + 3;
                    }
                }
                this.addItemTitlesSingleColumn((ArrayList<String>)arrayList6);
                this.itemColumnRank = n15;
                this.serialColumnRank = n16;
                this.qtyCoulmnRank = n17;
                this.rateCoulmnRank = n18;
                this.equalCharacters = n14;
                return;
            }
        } else {
            this.addItemTitlesSingleColumn(arrayList);
        }
    }

    public void addLeftRightText(String string2, String string3, boolean bl) {
        String string4 = string2.replaceAll("\n", " ");
        String string5 = string3.replaceAll("\n", " ");
        int n = string4.length();
        int n2 = string5.length();
        if (n > 0 || n2 > 0) {
            if (bl) {
                this.addNewLine();
            }
            if (!string4.contains((CharSequence)"\n")) {
                if (string5.contains((CharSequence)"\n")) {
                    return;
                }
                int n3 = this.leftHalfMaxChars;
                if (n <= n3 && n2 <= this.rightHalfMaxChars) {
                    int n4 = n3 - n;
                    this.addText(string4);
                    this.addWhiteSpaces(n4);
                    this.addText(string5);
                    return;
                }
                int n5 = this.leftHalfMaxChars;
                if (n > n5 && n2 <= this.rightHalfMaxChars) {
                    if (n2 == 0) {
                        this.addText(string4);
                        return;
                    }
                    String string6 = string4.substring(0, n5);
                    String string7 = string4.substring(this.leftHalfMaxChars);
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(string6);
                    stringBuilder.append(string5);
                    this.addText(stringBuilder.toString());
                    if (string7.trim().length() != 0) {
                        this.addLeftRightText(string7, "", true);
                        return;
                    }
                } else {
                    int n6;
                    int n7 = this.leftHalfMaxChars;
                    if (n <= n7 && n2 > (n6 = this.rightHalfMaxChars)) {
                        int n8 = n7 - n;
                        String string8 = string5.substring(0, n6);
                        String string9 = string5.substring(this.rightHalfMaxChars);
                        this.addText(string4);
                        this.addWhiteSpaces(n8);
                        this.addText(string8);
                        if (string9.trim().length() != 0) {
                            this.addLeftRightText("", string9, true);
                            return;
                        }
                    } else {
                        int n9 = this.leftHalfMaxChars;
                        if (n > n9 && n2 > this.rightHalfMaxChars) {
                            String string10 = string4.substring(0, n9);
                            String string11 = string4.substring(this.leftHalfMaxChars);
                            String string12 = string5.substring(0, this.rightHalfMaxChars);
                            String string13 = string5.substring(this.rightHalfMaxChars);
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append(string10);
                            stringBuilder.append(string12);
                            this.addText(stringBuilder.toString());
                            if (string11.trim().length() != 0 || string13.trim().length() != 0) {
                                this.addLeftRightText(string11, string13, true);
                            }
                        }
                    }
                }
            }
        }
    }

    public void addLeftRightTextJustified(String string2, String string3, boolean bl) {
        String string4 = string2.replaceAll("\n", " ");
        String string5 = string3.replaceAll("\n", " ");
        int n = string4.length();
        int n2 = string5.length();
        if (n > 0 || n2 > 0) {
            if (bl) {
                this.addNewLine();
            }
            if (!string4.contains((CharSequence)"\n")) {
                if (string5.contains((CharSequence)"\n")) {
                    return;
                }
                int n3 = n + n2;
                int n4 = this.maxChars;
                if (n3 <= n4) {
                    int n5 = n4 - n3;
                    this.addText(string4);
                    this.addWhiteSpaces(n5);
                    this.addText(string5);
                    return;
                }
                this.addText(string5);
            }
        }
    }

    public void addNewLine() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.content);
        stringBuilder.append("\n");
        this.content = stringBuilder.toString();
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(this.fullContent);
        stringBuilder2.append("\n");
        this.fullContent = stringBuilder2.toString();
    }

    public void addText(String string2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.content);
        stringBuilder.append(string2);
        this.content = stringBuilder.toString();
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(this.fullContent);
        stringBuilder2.append(string2);
        this.fullContent = stringBuilder2.toString();
    }

    public void addTextCenterAlign(int n, String string2, boolean bl) {
        int n2;
        int n3 = this.maxChars;
        if (n == 11) {
            n3 = this.maxCharsSmall;
        }
        if (string2 == null) {
            string2 = "";
        }
        if ((n2 = string2.replaceAll("&nbsp;", " ").length()) > 0) {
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
                    this.addTextCenterAlign(n3, arrstring[i], false);
                }
            } else {
                if (n2 == n3) {
                    this.addText(string2);
                    return;
                }
                if (n2 < n3) {
                    int n4 = n3 - n2;
                    if (n4 == 1) {
                        this.addText(string2);
                        return;
                    }
                    int n5 = n4 % 2 == 0 ? n4 / 2 : n4 / 2 - 1;
                    this.addWhiteSpaces(n5 + 1);
                    this.addText(string2);
                    return;
                }
                String string3 = string2.substring(0, n3);
                String string4 = string2.substring(n3);
                this.addText(string3);
                this.addTextCenterAlign(n3, string4, true);
            }
        }
    }

    public void addTextCenterAlign(String string2, boolean bl) {
        int n;
        if (string2 == null) {
            string2 = "";
        }
        if ((n = string2.replaceAll("&nbsp;", " ").length()) > 0) {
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
                    this.addText(string2);
                    return;
                }
                if (n < n2) {
                    int n3 = n2 - n;
                    if (n3 == 1) {
                        this.addText(string2);
                        return;
                    }
                    int n4 = n3 % 2 == 0 ? n3 / 2 : n3 / 2 - 1;
                    this.addWhiteSpaces(n4 + 1);
                    this.addText(string2);
                    return;
                }
                String string3 = string2.substring(0, n2);
                String string4 = string2.substring(this.maxChars);
                this.addText(string3);
                this.addTextCenterAlign(string4, true);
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
                    this.addText(string2);
                    return;
                }
                if (n < n2) {
                    int n3 = n2 - n;
                    if (n3 == 1) {
                        this.addText(string2);
                        return;
                    }
                    int n4 = n3 % 2 == 0 ? n3 / 2 : (n3 - 1) / 2;
                    this.addWhiteSpaces(n4 / 2);
                    this.addText(string2);
                    return;
                }
                int n5 = n2 % 2 == 0 ? n2 / 2 : (n2 - 1) / 2;
                String string3 = string2.substring(0, n5);
                String string4 = string2.substring(n5);
                if (string3.substring(string3.length() - 1).equals((Object)" ")) {
                    this.addText(string3);
                    this.addTextDoubleWidthCenterAlign(string4, true);
                    return;
                }
                int n6 = string3.lastIndexOf(" ");
                if (n6 != -1) {
                    String string5 = string3.substring(0, n6);
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(string3.substring(n6 + 1));
                    stringBuilder.append(string4);
                    String string6 = stringBuilder.toString();
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(string5);
                    stringBuilder2.append("\n");
                    stringBuilder2.append(string6);
                    this.addTextDoubleWidthCenterAlign(stringBuilder2.toString(), false);
                    return;
                }
                this.addText(string3);
                this.addTextDoubleWidthCenterAlign(string4, true);
            }
        }
    }

    public void addTextLeftAlign(String string2) {
        if (string2 == null) {
            string2 = "";
        }
        if (string2.length() > 0) {
            this.addNewLine();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.content);
            stringBuilder.append(string2);
            this.content = stringBuilder.toString();
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(this.fullContent);
            stringBuilder2.append(string2);
            this.fullContent = stringBuilder2.toString();
        }
    }

    public void addTextRTL(String string2) {
        if (!this.isCp437Text(string2)) {
            if (string2.contains((CharSequence)" ")) {
                String[] arrstring = string2.split(" ");
                String string3 = "";
                for (int i = -1 + arrstring.length; i >= 0; --i) {
                    if (i == -1 + arrstring.length) {
                        if (this.isCp437Text(arrstring[i])) {
                            string3 = arrstring[i];
                            continue;
                        }
                        string3 = new StringBuilder(arrstring[i]).reverse().toString();
                        continue;
                    }
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(string3);
                    stringBuilder.append(" ");
                    String string4 = this.isCp437Text(arrstring[i]) ? arrstring[i] : new StringBuilder(arrstring[i]).reverse().toString();
                    stringBuilder.append(string4);
                    string3 = stringBuilder.toString();
                }
                string2 = string3;
            } else if (!this.isCp437Text(string2)) {
                string2 = new StringBuilder(string2).reverse().toString();
            }
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.content);
        stringBuilder.append(string2);
        this.content = stringBuilder.toString();
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(this.fullContent);
        stringBuilder2.append(string2);
        this.fullContent = stringBuilder2.toString();
    }

    public void addTextRTLWithSeparator(String string2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("addTextRTLWithSeparator ");
        stringBuilder.append(string2);
        Log.v((String)"CodePages", (String)stringBuilder.toString());
        if (string2.contains((CharSequence)"h4sFw8Uj")) {
            Log.v((String)"CodePages", (String)"addTextRTLWithSeparator contains separator");
            String[] arrstring = string2.split("h4sFw8Uj");
            String string3 = "";
            for (int i = 0; i < arrstring.length; ++i) {
                String string4 = arrstring[i];
                if (!this.isCp437Text(string4)) {
                    if (string4.contains((CharSequence)" ")) {
                        String[] arrstring2 = string4.split(" ");
                        String string5 = "";
                        for (int j = -1 + arrstring2.length; j >= 0; --j) {
                            if (j == -1 + arrstring2.length) {
                                if (this.isCp437Text(arrstring2[j])) {
                                    string5 = arrstring2[j];
                                    continue;
                                }
                                string5 = new StringBuilder(arrstring2[j]).reverse().toString();
                                continue;
                            }
                            StringBuilder stringBuilder2 = new StringBuilder();
                            stringBuilder2.append(string5);
                            stringBuilder2.append(" ");
                            String string6 = this.isCp437Text(arrstring2[j]) ? arrstring2[j] : new StringBuilder(arrstring2[j]).reverse().toString();
                            stringBuilder2.append(string6);
                            string5 = stringBuilder2.toString();
                        }
                        string4 = string5;
                    } else if (!this.isCp437Text(string4)) {
                        string4 = new StringBuilder(string4).reverse().toString();
                    }
                }
                if (i == 0) {
                    string3 = string4;
                    continue;
                }
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append(string3);
                stringBuilder3.append(" ");
                stringBuilder3.append(string4);
                string3 = stringBuilder3.toString();
            }
            Log.v((String)"CodePages addtextres", (String)string3);
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append(this.content);
            stringBuilder4.append(string3);
            this.content = stringBuilder4.toString();
            StringBuilder stringBuilder5 = new StringBuilder();
            stringBuilder5.append(this.fullContent);
            stringBuilder5.append(string3);
            this.fullContent = stringBuilder5.toString();
            return;
        }
        this.addTextRTL(string2);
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

    public String getFinalFullText() {
        return this.fullContent;
    }

    public int getMaxChars() {
        return this.maxChars;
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

    public String getTextCenterAlign(int n, String string2, int n2, String string3, String string4) {
        String string5 = MyHelper.getValue(string2);
        int n3 = string5.length();
        if (n != 4 && n != 2) {
            if (n == 11) {
                double d2 = n3;
                Double.isNaN((double)d2);
                n3 = (int)(d2 * 0.761);
            }
        } else {
            n3 *= 2;
        }
        if (n3 != 0 && n3 != n2) {
            int n4 = n2 - n3;
            if (n4 == 1) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(" ");
                stringBuilder.append(string3);
                stringBuilder.append(string5);
                stringBuilder.append(string4);
                return stringBuilder.toString();
            }
            int n5 = n4 % 2 == 0 ? n4 / 2 : (n == 11 ? 1 + n4 / 2 : n4 / 2 - 1);
            String string6 = "";
            for (int i = 0; i < n5; ++i) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string6);
                stringBuilder.append("&nbsp;");
                string6 = stringBuilder.toString();
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string6);
            stringBuilder.append(string3);
            stringBuilder.append(string5);
            stringBuilder.append(string4);
            return stringBuilder.toString();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string3);
        stringBuilder.append(string5.replaceAll(" ", "&nbsp;"));
        stringBuilder.append(string4);
        return stringBuilder.toString();
    }

    public String getTextRightAlign(int n, String string2, int n2, String string3, String string4) {
        String string5 = MyHelper.getValue(string2);
        int n3 = string5.length();
        if (n != 4 && n != 2) {
            if (n == 11) {
                double d2 = n3;
                Double.isNaN((double)d2);
                n3 = (int)(d2 * 0.761);
            }
        } else {
            n3 *= 2;
        }
        if (n3 != 0 && n3 != n2) {
            int n4 = n2 - n3;
            if (n4 == 1) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("&nbsp;");
                stringBuilder.append(string3);
                stringBuilder.append(string5);
                stringBuilder.append(string4);
                return stringBuilder.toString();
            }
            String string6 = "";
            for (int i = 0; i < n4; ++i) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string6);
                stringBuilder.append("&nbsp;");
                string6 = stringBuilder.toString();
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string6);
            stringBuilder.append(string3);
            stringBuilder.append(string5);
            stringBuilder.append(string4);
            return stringBuilder.toString();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string3);
        stringBuilder.append(string5);
        stringBuilder.append(string4);
        return stringBuilder.toString();
    }

    public void getTextRightAlign(int n, String string2, boolean bl) {
        int n2;
        if (string2 == null) {
            string2 = "";
        }
        if ((n2 = string2.replaceAll("&nbsp;", " ").length()) > 0) {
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
                    this.getTextRightAlign(n, arrstring[i], false);
                }
            } else {
                int n3 = n + 1;
                if (n2 == n3) {
                    this.addText(string2);
                    return;
                }
                if (n2 < n3) {
                    int n4 = n3 - n2;
                    if (n4 == 1) {
                        this.addWhiteSpaces(1);
                        this.addText(string2);
                        return;
                    }
                    this.addWhiteSpaces(n4);
                    this.addText(string2);
                    return;
                }
                int n5 = this.maxChars;
                if (n2 > n5 + 1) {
                    String string3 = string2.substring(0, n5 + 1);
                    String string4 = string2.substring(1 + this.maxChars);
                    this.addText(string3);
                    this.getTextRightAlign(n, string4, true);
                }
            }
        }
    }

    public void getTextRightAlign(String string2, boolean bl) {
        int n;
        if (string2 == null) {
            string2 = "";
        }
        if ((n = string2.replaceAll("&nbsp;", " ").length()) > 0) {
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
                    this.getTextRightAlign(arrstring[i], false);
                }
            } else {
                int n2 = this.maxChars;
                if (n == n2) {
                    this.addText(string2);
                    return;
                }
                if (n < n2) {
                    int n3 = n2 - n;
                    if (n3 == 1) {
                        this.addWhiteSpaces(1);
                        this.addText(string2);
                        return;
                    }
                    this.addWhiteSpaces(n3);
                    this.addText(string2);
                    return;
                }
                if (n > n2) {
                    String string3 = string2.substring(0, n2);
                    String string4 = string2.substring(this.maxChars);
                    this.addText(string3);
                    this.getTextRightAlign(string4, true);
                }
            }
        }
    }

    public void getTextRightAlignRTL(String string2, boolean bl) {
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
                    this.getTextRightAlignRTL(arrstring[i], false);
                }
            } else {
                int n2 = this.maxChars;
                if (n <= n2) {
                    this.addTextRTL(string2);
                    return;
                }
                if (n > n2) {
                    String string3 = string2.substring(0, n2);
                    String string4 = string2.substring(this.maxChars);
                    if (string3.substring(string3.length() - 1).equals((Object)" ")) {
                        this.addTextRTL(string3);
                        this.getTextRightAlignRTL(string4, true);
                        return;
                    }
                    int n3 = string3.lastIndexOf(" ");
                    if (n3 != -1) {
                        this.addTextRTL(string3.substring(0, n3));
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(string3.substring(n3 + 1));
                        stringBuilder.append(string4);
                        this.getTextRightAlignRTL(stringBuilder.toString(), true);
                        return;
                    }
                    this.addTextRTL(string3);
                    this.getTextRightAlignRTL(string4, true);
                }
            }
        }
    }

    public void getTextRightAlignRTLWithSeparator(String string2, boolean bl) {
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
                    this.getTextRightAlignRTLWithSeparator(arrstring[i], false);
                }
            } else {
                int n2 = this.maxChars;
                if (n <= n2) {
                    this.addTextRTLWithSeparator(string2);
                    return;
                }
                if (n > n2) {
                    String string3 = string2.substring(0, n2);
                    String string4 = string2.substring(this.maxChars);
                    if (string3.substring(string3.length() - 1).equals((Object)" ")) {
                        this.addTextRTLWithSeparator(string3);
                        return;
                    }
                    int n3 = string3.lastIndexOf(" ");
                    if (n3 != -1) {
                        String string5 = string3.substring(0, n3);
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(string5);
                        stringBuilder.append(" len ");
                        stringBuilder.append(string5.length());
                        Log.v((String)"newstr", (String)stringBuilder.toString());
                        this.addTextRTLWithSeparator(string5);
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append(string3.substring(n3 + 1));
                        stringBuilder2.append(string4);
                        this.getTextRightAlignRTLWithSeparator(stringBuilder2.toString(), true);
                        return;
                    }
                    this.addTextRTLWithSeparator(string3);
                    this.getTextRightAlignRTLWithSeparator(string4, true);
                }
            }
        }
    }

    public boolean isCp437Text(String string2) {
        if (string2 == null) {
            string2 = "";
        }
        return CodePages.remove437(string2).trim().length() == 0;
    }

    public int occurenceCount(String string2, String string3) {
        int n = 0;
        for (int i = 0; i < string2.length(); ++i) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2.charAt(i));
            stringBuilder.append("");
            if (!stringBuilder.toString().equals((Object)string3)) continue;
            ++n;
        }
        return n;
    }

    public void prepareTabularForm(int n, int n2, boolean bl, int n3, int n4, int n5, boolean bl2) {
        this.columnsCount = n;
        this.itemColumnRank = n2;
        this.qtyCoulmnRank = n4;
        this.rateCoulmnRank = n5;
        this.maxColumnsPerRow = 2;
        if (!bl2) {
            this.equalCharacters = this.maxChars / this.columnsCount;
        } else {
            this.equalCharacters = this.maxChars / (1 + this.columnsCount);
            this.doubleColumnPresent = true;
            this.doubleColRank = this.itemColumnRank;
        }
        int n6 = this.maxChars;
        int n7 = this.equalCharacters;
        this.itemColumnCharacters = n6 - n7 * (this.columnsCount - 1);
        if (n7 < this.minCharsPerFieldEntry) {
            this.multiRowEntries = true;
        }
        if (this.multiRowEntries) {
            this.oddColumnsEntries = false;
            if (this.columnsCount % 2 != 0) {
                this.oddColumnsEntries = true;
            }
            int n8 = this.columnsCount;
            int n9 = this.maxChars;
            int n10 = this.oddColumnsEntries ? (n8 + 1) / 2 : (n8 + 2) / 2;
            int n11 = n9 / n10;
            if (n11 < this.minCharsPerFieldEntry) {
                this.multiRowEntriesCount = 3;
                int n12 = this.columnsCount;
                if (n12 % 3 == 0) {
                    n12 += 3;
                } else if (n12 % 3 == 1) {
                    n12 += 2;
                }
                int n13 = this.columnsCount;
                if (n13 % 3 == 2) {
                    n12 = n13 + 1;
                }
                this.maxColumnsPerRow = n12 / 3;
                int n14 = this.maxChars;
                int n15 = this.maxColumnsPerRow;
                this.equalCharacters = n14 / n15;
                this.itemColumnCharacters = n14 - this.equalCharacters * (n15 - 2);
            } else {
                this.multiRowEntriesCount = 2;
                this.equalCharacters = n11;
                this.maxColumnsPerRow = n10;
                this.itemColumnCharacters = n9 - this.equalCharacters * (n10 - 2);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("equalCharacters ");
                stringBuilder.append(this.equalCharacters);
                stringBuilder.append(" maxColumnsPerRow ");
                stringBuilder.append(this.maxColumnsPerRow);
                stringBuilder.append(" itemColumnCharacters ");
                stringBuilder.append(this.itemColumnCharacters);
                Log.v((String)"PlainPrint", (String)stringBuilder.toString());
            }
        } else {
            this.maxColumnsPerRow = this.columnsCount;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.multiRowEntries);
        stringBuilder.append(" eq ");
        stringBuilder.append(this.equalCharacters);
        stringBuilder.append(" itc ");
        stringBuilder.append(this.itemColumnCharacters);
        stringBuilder.append(" showSerial ");
        stringBuilder.append(bl);
        stringBuilder.append(" se ");
        stringBuilder.append(this.serialColumnCharacters);
        stringBuilder.append(" qtyColumnCharacters ");
        stringBuilder.append(this.qtyColumnCharacters);
        Log.v((String)"plaintext prepare table", (String)stringBuilder.toString());
    }

    public void setLastColRightAlign() {
        this.lastColRightAligned = true;
    }

    public void setSpace(String string2) {
        this.space = string2;
    }

    public void startAddingContent4printFields() {
        this.content = "";
    }
}


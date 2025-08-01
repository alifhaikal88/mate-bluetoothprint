/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  mate.bluetoothprint.helpers.MyHelper
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package mate.bluetoothprint.model;

import java.util.ArrayList;
import mate.bluetoothprint.helpers.MyHelper;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class TabularItems {
    private final String SAddChars;
    private final String SAddRCharsLastCol;
    private final String SAlign;
    private final String SBold;
    private final String SColProperties;
    private final String SContent;
    private final String SFormat;
    private final String SHRLine;
    private final String SMaxChars;
    private final String SNoOfChars;
    private final String SRCColpPosition;
    private final String SRCContent;
    private final String SRContents;
    private final String SRowProperties;
    private final String SType;
    private final String SUnderline;
    public boolean addRCharsLastCol;
    public ArrayList<ColProperties> colProperties;
    public int maxChars;
    public ArrayList<RowProperties> rowProperties;

    public TabularItems() {
        this.colProperties = new ArrayList();
        this.rowProperties = new ArrayList();
        this.addRCharsLastCol = true;
        this.maxChars = 32;
        this.SAddRCharsLastCol = "0";
        this.SMaxChars = "1";
        this.SRowProperties = "2";
        this.SColProperties = "3";
        this.SType = "0";
        this.SBold = "1";
        this.SUnderline = "2";
        this.SFormat = "3";
        this.SHRLine = "4";
        this.SRContents = "5";
        this.SContent = "6";
        this.SRCColpPosition = "0";
        this.SRCContent = "1";
        this.SAlign = "0";
        this.SNoOfChars = "1";
        this.SAddChars = "2";
    }

    /*
     * Exception decompiling
     */
    public TabularItems(String var1_1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 20[UNCONDITIONALDOLOOP]
        // org.benf.cfr.reader.b.a.a.j.a(Op04StructuredStatement.java:432)
        // org.benf.cfr.reader.b.a.a.j.d(Op04StructuredStatement.java:484)
        // org.benf.cfr.reader.b.a.a.i.a(Op03SimpleStatement.java:607)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:692)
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

    public boolean addRemainingCharsLastColumn() {
        return this.addRCharsLastCol;
    }

    public ArrayList<ColProperties> getColProperties() {
        return this.colProperties;
    }

    public int getMaxChars() {
        return this.maxChars;
    }

    public ArrayList<RowProperties> getRowProperties() {
        return this.rowProperties;
    }

    public String getStringImplementation() {
        JSONArray jSONArray;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("0", this.addRCharsLastCol);
        jSONObject.put("1", this.maxChars);
        JSONArray jSONArray2 = new JSONArray();
        int n2 = 0;
        int n3 = 0;
        do {
            JSONArray jSONArray3;
            JSONObject jSONObject2;
            block11 : {
                int n4 = this.rowProperties.size();
                if (n3 >= n4) break;
                jSONObject2 = new JSONObject();
                jSONObject2.put("0", ((RowProperties)this.rowProperties.get((int)n3)).type);
                jSONObject2.put("1", ((RowProperties)this.rowProperties.get((int)n3)).bold);
                jSONObject2.put("2", ((RowProperties)this.rowProperties.get((int)n3)).underline);
                jSONObject2.put("3", ((RowProperties)this.rowProperties.get((int)n3)).format);
                jSONObject2.put("4", (Object)((RowProperties)this.rowProperties.get((int)n3)).horizontalLineChar);
                jSONObject2.put("6", (Object)((RowProperties)this.rowProperties.get((int)n3)).content);
                ArrayList<RowContent> arrayList = ((RowProperties)this.rowProperties.get((int)n3)).rowContents;
                jSONArray3 = new JSONArray();
                if (arrayList == null) break block11;
                int n5 = 0;
                do {
                    if (n5 >= arrayList.size()) break;
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("0", ((RowContent)arrayList.get((int)n5)).colPosition);
                    jSONObject3.put("1", (Object)MyHelper.getValue((String)((RowContent)arrayList.get((int)n5)).content));
                    jSONArray3.put((Object)jSONObject3);
                    ++n5;
                } while (true);
            }
            jSONObject2.put("5", (Object)jSONArray3);
            jSONArray2.put((Object)jSONObject2);
            ++n3;
        } while (true);
        try {
            jSONObject.put("2", (Object)jSONArray2);
            jSONArray = new JSONArray();
            while (n2 < this.colProperties.size()) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("0", ((ColProperties)this.colProperties.get((int)n2)).align);
                jSONObject4.put("1", ((ColProperties)this.colProperties.get((int)n2)).noOfChars);
                jSONObject4.put("2", ((ColProperties)this.colProperties.get((int)n2)).addChars);
                jSONArray.put((Object)jSONObject4);
            }
        }
        catch (JSONException jSONException) {
            jSONException.printStackTrace();
            return "";
        }
        {
            ++n2;
            continue;
        }
        jSONObject.put("3", (Object)jSONArray);
        return jSONObject.toString();
    }

    public void setColProperties(ArrayList<ColProperties> arrayList) {
        this.colProperties = arrayList;
    }

    public void setMaxChars(int n2) {
        this.maxChars = n2;
    }

    public void setRemainingCharsLastColumn(boolean bl) {
        this.addRCharsLastCol = bl;
    }

    public void setRowProperties(ArrayList<RowProperties> arrayList) {
        this.rowProperties = arrayList;
    }

    public class ColProperties {
        public int addChars = 0;
        public int align;
        public int noOfChars;

        public ColProperties(int n2, int n3) {
            this.align = n2;
            this.noOfChars = n3;
        }

        public ColProperties(int n2, int n3, int n4) {
            this.align = n2;
            this.noOfChars = n3;
            this.addChars = n4;
        }

        public void addMoreChars(int n2) {
            this.addChars = n2;
        }
    }

    public class RowContent {
        public int colPosition;
        public String content;

        public RowContent(int n2, String string2) {
            this.colPosition = n2;
            this.content = string2;
        }

        public void setColPosition(int n2) {
            this.colPosition = n2;
        }
    }

    public class RowProperties {
        public int bold;
        public String content;
        public int format;
        public String horizontalLineChar;
        public ArrayList<RowContent> rowContents;
        public int type;
        public int underline;

        public RowProperties(int n2, int n3, int n4, int n5, String string2, ArrayList<RowContent> arrayList) {
            this.type = n2;
            this.bold = n3;
            this.underline = n4;
            this.format = n5;
            this.horizontalLineChar = string2;
            this.rowContents = arrayList;
        }

        public RowProperties(int n2, int n3, int n4, int n5, String string2, ArrayList<RowContent> arrayList, String string3) {
            this.type = n2;
            this.bold = n3;
            this.underline = n4;
            this.format = n5;
            this.horizontalLineChar = string2;
            this.rowContents = arrayList;
            this.content = string3;
        }

        public void setContent(String string2) {
            this.content = string2;
        }

        public void setFormats(int n2, int n3, int n4) {
            this.bold = n2;
            this.underline = n3;
            this.format = n4;
        }

        public void setRowContents(ArrayList<RowContent> arrayList) {
            this.rowContents = arrayList;
        }
    }

}


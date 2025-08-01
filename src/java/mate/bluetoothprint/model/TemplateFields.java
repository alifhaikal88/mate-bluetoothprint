/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 */
package mate.bluetoothprint.model;

public class TemplateFields {
    public int categoryId;
    public int entriesCount;
    public int iconType;
    public long id;
    public String imgPath;
    public boolean isNativeAd = false;
    public int sort = 0;
    public int templateType;
    public String title;

    public TemplateFields() {
        this.isNativeAd = true;
    }

    public TemplateFields(long l2, int n2, int n3, int n4, String string2, String string3) {
        this.id = l2;
        this.templateType = n2;
        this.entriesCount = n3;
        this.iconType = n4;
        this.title = string2;
        this.imgPath = string3;
    }

    public void setCategoryId(int n2) {
        this.categoryId = n2;
    }

    public void setSort(int n2) {
        this.sort = n2;
    }
}


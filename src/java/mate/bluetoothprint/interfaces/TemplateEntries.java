/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 */
package mate.bluetoothprint.interfaces;

public interface TemplateEntries {
    public void cloneTemplateRequested(long var1);

    public void removedCategory(long var1);

    public void setTemplateCat(long var1, long var3);

    public void templateEntrySelected(long var1, String var3);

    public void unsetTemplateCategory(long var1);
}


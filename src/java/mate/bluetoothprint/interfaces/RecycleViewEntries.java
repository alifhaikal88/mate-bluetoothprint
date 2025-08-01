/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 */
package mate.bluetoothprint.interfaces;

public interface RecycleViewEntries {
    public void OnItemEntryClickCalled(int var1);

    public void OnItemEntryLongClickCalled(int var1);

    public void illegalStateExceptionThrown();

    public void invalidTabularContentFound(int var1);

    public void itemDropped();

    public void itemMoved(int var1, int var2);

    public void recognitionLanguageChanged(String var1, String var2);
}


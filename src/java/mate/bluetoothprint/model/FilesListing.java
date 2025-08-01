/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 */
package mate.bluetoothprint.model;

public class FilesListing {
    public boolean isDirectory;
    public String name;

    public FilesListing(boolean bl, String string2) {
        this.isDirectory = bl;
        this.name = string2;
    }

    public boolean isDirectory() {
        return this.isDirectory;
    }
}


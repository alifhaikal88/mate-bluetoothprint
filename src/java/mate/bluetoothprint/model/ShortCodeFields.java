/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.Serializable
 *  java.lang.Object
 *  java.lang.String
 */
package mate.bluetoothprint.model;

import java.io.Serializable;

public class ShortCodeFields
implements Serializable {
    public boolean changeSettings;
    public String code;
    public String description;
    public int format;
    public String formula;
    public long id;
    public int length;
    public int numberType;
    public int type;

    public ShortCodeFields(int n2, long l2, String string2, String string3, int n3, int n4, int n5, String string4, boolean bl) {
        this.type = n2;
        this.id = l2;
        this.code = string2;
        this.description = string3;
        this.length = n3;
        this.numberType = n4;
        this.format = n5;
        this.formula = string4;
        this.changeSettings = bl;
    }

    public String getCode() {
        return this.code;
    }
}


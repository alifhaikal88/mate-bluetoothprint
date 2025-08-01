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

public class RunTimeShortCodeFields
implements Serializable {
    public String code;
    public int countInContent = 0;
    public int delId;
    public int format;
    public String formula;
    public long id;
    public int length;
    public int numberType;
    public int type;
    public String value;

    public RunTimeShortCodeFields(long l, int n, String string2, int n2, int n3, int n4) {
        this.type = n;
        this.id = l;
        this.code = string2;
        this.length = n2;
        this.numberType = n3;
        this.format = n4;
    }

    public RunTimeShortCodeFields(long l, int n, String string2, int n2, int n3, int n4, String string3) {
        this.type = n;
        this.id = l;
        this.code = string2;
        this.length = n2;
        this.numberType = n3;
        this.format = n4;
        this.formula = string3;
    }

    public String getCode() {
        return this.code;
    }

    public int getCountInContent() {
        return this.countInContent;
    }

    public int getDeleteId() {
        return this.delId;
    }

    public String getValue() {
        return this.value;
    }

    public void incrementCountInContent() {
        this.countInContent = 1 + this.countInContent;
    }

    public void setDeleteId(int n) {
        this.delId = n;
    }

    public void setValue(String string2) {
        this.value = string2;
    }
}


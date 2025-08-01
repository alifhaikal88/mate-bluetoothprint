/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.IOException
 *  java.lang.Object
 *  java.lang.String
 */
package au.com.bytecode.opencsv.bean;

import au.com.bytecode.opencsv.CSVReader;
import au.com.bytecode.opencsv.bean.HeaderColumnNameMappingStrategy;
import java.io.IOException;

public class ColumnPositionMappingStrategy<T>
extends HeaderColumnNameMappingStrategy<T> {
    private String[] columnMapping = new String[0];

    @Override
    public void captureHeader(CSVReader cSVReader) throws IOException {
    }

    public String[] getColumnMapping() {
        String[] arrstring = this.columnMapping;
        if (arrstring != null) {
            return (String[])arrstring.clone();
        }
        return null;
    }

    @Override
    protected String getColumnName(int n2) {
        String[] arrstring = this.columnMapping;
        if (arrstring != null && n2 < arrstring.length) {
            return arrstring[n2];
        }
        return null;
    }

    public void setColumnMapping(String[] arrstring) {
        String[] arrstring2 = arrstring != null ? (String[])arrstring.clone() : null;
        this.columnMapping = arrstring2;
    }
}


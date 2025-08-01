/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.Map
 *  java.util.Set
 */
package au.com.bytecode.opencsv.bean;

import au.com.bytecode.opencsv.bean.HeaderColumnNameMappingStrategy;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class HeaderColumnNameTranslateMappingStrategy<T>
extends HeaderColumnNameMappingStrategy<T> {
    private Map<String, String> columnMapping = new HashMap();

    public Map<String, String> getColumnMapping() {
        return this.columnMapping;
    }

    @Override
    protected String getColumnName(int n2) {
        if (n2 < this.header.length) {
            return (String)this.columnMapping.get((Object)this.header[n2].toUpperCase());
        }
        return null;
    }

    public void setColumnMapping(Map<String, String> map) {
        for (String string2 : map.keySet()) {
            this.columnMapping.put((Object)string2.toUpperCase(), map.get((Object)string2));
        }
    }
}


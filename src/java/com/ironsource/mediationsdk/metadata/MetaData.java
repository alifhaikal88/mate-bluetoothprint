/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.List
 */
package com.ironsource.mediationsdk.metadata;

import java.util.ArrayList;
import java.util.List;

public class MetaData {
    private String a;
    private List<String> b;
    private List<MetaDataValueTypes> c;

    public MetaData(String string, List<String> list) {
        this.a = string;
        this.b = list;
        this.c = new ArrayList();
        for (int i2 = 0; i2 < list.size(); ++i2) {
            this.c.add((Object)MetaDataValueTypes.META_DATA_VALUE_STRING);
        }
    }

    public MetaData(String string, List<String> list, List<MetaDataValueTypes> list2) {
        this.a = string;
        this.b = list;
        this.c = list2;
    }

    public String getMetaDataKey() {
        return this.a;
    }

    public List<String> getMetaDataValue() {
        return this.b;
    }

    public List<MetaDataValueTypes> getMetaDataValueType() {
        return this.c;
    }

    public static final class MetaDataValueTypes
    extends Enum<MetaDataValueTypes> {
        public static final /* enum */ MetaDataValueTypes META_DATA_VALUE_BOOLEAN;
        public static final /* enum */ MetaDataValueTypes META_DATA_VALUE_DOUBLE;
        public static final /* enum */ MetaDataValueTypes META_DATA_VALUE_FLOAT;
        public static final /* enum */ MetaDataValueTypes META_DATA_VALUE_INT;
        public static final /* enum */ MetaDataValueTypes META_DATA_VALUE_LONG;
        public static final /* enum */ MetaDataValueTypes META_DATA_VALUE_STRING;
        private static final /* synthetic */ MetaDataValueTypes[] a;

        static {
            MetaDataValueTypes metaDataValueTypes;
            MetaDataValueTypes metaDataValueTypes2;
            MetaDataValueTypes metaDataValueTypes3;
            MetaDataValueTypes metaDataValueTypes4;
            MetaDataValueTypes metaDataValueTypes5;
            MetaDataValueTypes metaDataValueTypes6;
            META_DATA_VALUE_STRING = metaDataValueTypes2 = new MetaDataValueTypes();
            META_DATA_VALUE_BOOLEAN = metaDataValueTypes4 = new MetaDataValueTypes();
            META_DATA_VALUE_INT = metaDataValueTypes6 = new MetaDataValueTypes();
            META_DATA_VALUE_LONG = metaDataValueTypes = new MetaDataValueTypes();
            META_DATA_VALUE_DOUBLE = metaDataValueTypes3 = new MetaDataValueTypes();
            META_DATA_VALUE_FLOAT = metaDataValueTypes5 = new MetaDataValueTypes();
            a = new MetaDataValueTypes[]{metaDataValueTypes2, metaDataValueTypes4, metaDataValueTypes6, metaDataValueTypes, metaDataValueTypes3, metaDataValueTypes5};
        }

        public static MetaDataValueTypes valueOf(String string) {
            return (MetaDataValueTypes)Enum.valueOf(MetaDataValueTypes.class, (String)string);
        }

        public static MetaDataValueTypes[] values() {
            return (MetaDataValueTypes[])a.clone();
        }
    }

}


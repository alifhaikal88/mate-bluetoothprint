/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package org.checkerframework.framework.qual;

public final class TypeKind
extends Enum<TypeKind> {
    private static final /* synthetic */ TypeKind[] $VALUES;
    public static final /* enum */ TypeKind ARRAY;
    public static final /* enum */ TypeKind BOOLEAN;
    public static final /* enum */ TypeKind BYTE;
    public static final /* enum */ TypeKind CHAR;
    public static final /* enum */ TypeKind DECLARED;
    public static final /* enum */ TypeKind DOUBLE;
    public static final /* enum */ TypeKind ERROR;
    public static final /* enum */ TypeKind EXECUTABLE;
    public static final /* enum */ TypeKind FLOAT;
    public static final /* enum */ TypeKind INT;
    public static final /* enum */ TypeKind INTERSECTION;
    public static final /* enum */ TypeKind LONG;
    public static final /* enum */ TypeKind NONE;
    public static final /* enum */ TypeKind NULL;
    public static final /* enum */ TypeKind OTHER;
    public static final /* enum */ TypeKind PACKAGE;
    public static final /* enum */ TypeKind SHORT;
    public static final /* enum */ TypeKind TYPEVAR;
    public static final /* enum */ TypeKind UNION;
    public static final /* enum */ TypeKind VOID;
    public static final /* enum */ TypeKind WILDCARD;

    static {
        TypeKind typeKind;
        TypeKind typeKind2;
        TypeKind typeKind3;
        TypeKind typeKind4;
        TypeKind typeKind5;
        TypeKind typeKind6;
        TypeKind typeKind7;
        TypeKind typeKind8;
        TypeKind typeKind9;
        TypeKind typeKind10;
        TypeKind typeKind11;
        TypeKind typeKind12;
        TypeKind typeKind13;
        TypeKind typeKind14;
        TypeKind typeKind15;
        TypeKind typeKind16;
        TypeKind typeKind17;
        TypeKind typeKind18;
        TypeKind typeKind19;
        TypeKind typeKind20;
        TypeKind typeKind21;
        BOOLEAN = typeKind13 = new TypeKind();
        BYTE = typeKind14 = new TypeKind();
        SHORT = typeKind5 = new TypeKind();
        INT = typeKind8 = new TypeKind();
        LONG = typeKind19 = new TypeKind();
        CHAR = typeKind4 = new TypeKind();
        FLOAT = typeKind9 = new TypeKind();
        DOUBLE = typeKind21 = new TypeKind();
        VOID = typeKind11 = new TypeKind();
        NONE = typeKind3 = new TypeKind();
        NULL = typeKind17 = new TypeKind();
        ARRAY = typeKind16 = new TypeKind();
        DECLARED = typeKind12 = new TypeKind();
        ERROR = typeKind6 = new TypeKind();
        TYPEVAR = typeKind2 = new TypeKind();
        WILDCARD = typeKind10 = new TypeKind();
        PACKAGE = typeKind20 = new TypeKind();
        EXECUTABLE = typeKind15 = new TypeKind();
        OTHER = typeKind = new TypeKind();
        UNION = typeKind7 = new TypeKind();
        INTERSECTION = typeKind18 = new TypeKind();
        $VALUES = new TypeKind[]{typeKind13, typeKind14, typeKind5, typeKind8, typeKind19, typeKind4, typeKind9, typeKind21, typeKind11, typeKind3, typeKind17, typeKind16, typeKind12, typeKind6, typeKind2, typeKind10, typeKind20, typeKind15, typeKind, typeKind7, typeKind18};
    }

    public static TypeKind valueOf(String string2) {
        return (TypeKind)Enum.valueOf(TypeKind.class, (String)string2);
    }

    public static TypeKind[] values() {
        return (TypeKind[])$VALUES.clone();
    }
}


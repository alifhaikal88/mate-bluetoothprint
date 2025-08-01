/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package org.checkerframework.framework.qual;

public final class TypeUseLocation
extends Enum<TypeUseLocation> {
    private static final /* synthetic */ TypeUseLocation[] $VALUES;
    public static final /* enum */ TypeUseLocation ALL;
    public static final /* enum */ TypeUseLocation CONSTRUCTOR_RESULT;
    public static final /* enum */ TypeUseLocation EXCEPTION_PARAMETER;
    public static final /* enum */ TypeUseLocation EXPLICIT_LOWER_BOUND;
    public static final /* enum */ TypeUseLocation EXPLICIT_UPPER_BOUND;
    public static final /* enum */ TypeUseLocation FIELD;
    public static final /* enum */ TypeUseLocation IMPLICIT_LOWER_BOUND;
    public static final /* enum */ TypeUseLocation IMPLICIT_UPPER_BOUND;
    public static final /* enum */ TypeUseLocation LOCAL_VARIABLE;
    public static final /* enum */ TypeUseLocation LOWER_BOUND;
    public static final /* enum */ TypeUseLocation OTHERWISE;
    public static final /* enum */ TypeUseLocation PARAMETER;
    public static final /* enum */ TypeUseLocation RECEIVER;
    public static final /* enum */ TypeUseLocation RESOURCE_VARIABLE;
    public static final /* enum */ TypeUseLocation RETURN;
    public static final /* enum */ TypeUseLocation UPPER_BOUND;

    static {
        TypeUseLocation typeUseLocation;
        TypeUseLocation typeUseLocation2;
        TypeUseLocation typeUseLocation3;
        TypeUseLocation typeUseLocation4;
        TypeUseLocation typeUseLocation5;
        TypeUseLocation typeUseLocation6;
        TypeUseLocation typeUseLocation7;
        TypeUseLocation typeUseLocation8;
        TypeUseLocation typeUseLocation9;
        TypeUseLocation typeUseLocation10;
        TypeUseLocation typeUseLocation11;
        TypeUseLocation typeUseLocation12;
        TypeUseLocation typeUseLocation13;
        TypeUseLocation typeUseLocation14;
        TypeUseLocation typeUseLocation15;
        TypeUseLocation typeUseLocation16;
        FIELD = typeUseLocation16 = new TypeUseLocation();
        LOCAL_VARIABLE = typeUseLocation12 = new TypeUseLocation();
        RESOURCE_VARIABLE = typeUseLocation3 = new TypeUseLocation();
        EXCEPTION_PARAMETER = typeUseLocation10 = new TypeUseLocation();
        RECEIVER = typeUseLocation5 = new TypeUseLocation();
        PARAMETER = typeUseLocation13 = new TypeUseLocation();
        RETURN = typeUseLocation8 = new TypeUseLocation();
        CONSTRUCTOR_RESULT = typeUseLocation6 = new TypeUseLocation();
        LOWER_BOUND = typeUseLocation15 = new TypeUseLocation();
        EXPLICIT_LOWER_BOUND = typeUseLocation7 = new TypeUseLocation();
        IMPLICIT_LOWER_BOUND = typeUseLocation2 = new TypeUseLocation();
        UPPER_BOUND = typeUseLocation11 = new TypeUseLocation();
        EXPLICIT_UPPER_BOUND = typeUseLocation9 = new TypeUseLocation();
        IMPLICIT_UPPER_BOUND = typeUseLocation4 = new TypeUseLocation();
        OTHERWISE = typeUseLocation = new TypeUseLocation();
        ALL = typeUseLocation14 = new TypeUseLocation();
        $VALUES = new TypeUseLocation[]{typeUseLocation16, typeUseLocation12, typeUseLocation3, typeUseLocation10, typeUseLocation5, typeUseLocation13, typeUseLocation8, typeUseLocation6, typeUseLocation15, typeUseLocation7, typeUseLocation2, typeUseLocation11, typeUseLocation9, typeUseLocation4, typeUseLocation, typeUseLocation14};
    }

    public static TypeUseLocation valueOf(String string2) {
        return (TypeUseLocation)Enum.valueOf(TypeUseLocation.class, (String)string2);
    }

    public static TypeUseLocation[] values() {
        return (TypeUseLocation[])$VALUES.clone();
    }
}

